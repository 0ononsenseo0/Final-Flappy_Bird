package io.game.flappydemo.states;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import io.game.flappydemo.Main;
import io.game.flappydemo.sprites.Bird;
import io.game.flappydemo.sprites.Tube;

public class PlayModState extends State {

    private static final int TUBE_SPACING = 125;
    private static final int TUBE_COUNT = 4;
    private static final int GROUND_Y_OFFSET = -65;
    private Bird bird;
    private Texture bg;
    private Texture ground;
    private Vector2 groundPos1, groundPos2;
    private Array<Tube> tubes;
    private int score;
    private Sound ding;
    private Sound oof;
    private Sound boom;
    private int soundFlag;

    public PlayModState(GameStateManager gsm) {
        super(gsm);
        bird = new Bird(50, 200);
        bg = new Texture("bg.png");
        ground = new Texture("ground.png");
        groundPos1 = new Vector2(cam.position.x - cam.viewportWidth / 2, GROUND_Y_OFFSET);
        groundPos2 = new Vector2((cam.position.x - cam.viewportWidth / 2) + ground.getWidth(), GROUND_Y_OFFSET);
        cam.setToOrtho(false, Main.WIDTH / 2, Main.HEIGHT / 2);
        ding = Gdx.audio.newSound(Gdx.files.internal("Duolingo.ogg"));
        tubes = new Array<Tube>();
        for (int i = 1; i <= TUBE_COUNT; i++) {
            tubes.add(new Tube((i * (TUBE_SPACING + Tube.TUBE_WIDTH))+50));
        }
        bird.setFat();
        oof = Gdx.audio.newSound(Gdx.files.internal("oof.ogg"));
        boom = Gdx.audio.newSound(Gdx.files.internal("boom.ogg"));
        soundFlag = 0;
    }

    @Override
    protected void handleInput() {
        if(Gdx.input.justTouched()){
            bird.jump();
        }

    }

    @Override
    public void update(float dt) {
        handleInput();
        updateGround();
        bird.update(dt);
        cam.position.x = bird.getPosition().x + 80;


        for (Tube tube: tubes){
            // 檢查鳥是否經過水管
            if (bird.getPosition().x > tube.getPosTopTube().x + tube.getTopTube().getWidth() / 2 && !tube.isScored()) {
                score++;
                ding.play(0.5f);
                tube.setScored(true); // 標記為已加分
            }

            if (cam.position.x - (cam.viewportWidth / 2) > tube.getPosTopTube().x + tube.getTopTube().getWidth()){
                tube.reposition(tube.getPosTopTube().x + ((Tube.TUBE_WIDTH + TUBE_SPACING) * TUBE_COUNT));
                tube.setScored(false); // 重置加分標記
                soundFlag = 0;
                tube.resettube();
            }
            if (tube.fatCollides(bird.getBounds())){
                if (soundFlag == 0) {
                    boom.play(0.5f);
                    soundFlag = 1;
                }
            }
        }

        if (bird.getPosition().y <= ground.getHeight() + GROUND_Y_OFFSET){
            oof.play(0.5f);
            gsm.set(new DeadState(gsm, score));
            return;
        }
        cam.update();


    }

    @Override
    public void render(SpriteBatch sb) {
        sb.setProjectionMatrix(cam.combined);
        sb.begin();
        sb.draw(bg, cam.position.x - (cam.viewportWidth / 2), 0);
        sb.draw(bird.getTexture(), bird.getPosition().x, bird.getPosition().y);
        for (Tube tube: tubes) {
            sb.draw(tube.getTopTube(), tube.getPosTopTube().x, tube.getPosTopTube().y);
            sb.draw(tube.getButtonTube(), tube.getPosBotTube().x, tube.getPosBotTube().y);
        }
        sb.draw(ground, groundPos1.x, groundPos1.y);
        sb.draw(ground, groundPos2.x, groundPos2.y);

        sb.end();

    }

    @Override
    public void dispose() {
        bg.dispose();
        bird.dispose();
        ground.dispose();
        ding.dispose();
        oof.dispose();
        boom.dispose();
        for (Tube tube: tubes){
            tube.dispose();
        }
    }

    private void updateGround(){
        if (cam.position.x - (cam.viewportWidth / 2) > groundPos1.x + ground.getWidth()){
            groundPos1.add(ground.getWidth() * 2, 0);
        }
        if (cam.position.x - (cam.viewportWidth / 2) > groundPos2.x + ground.getWidth()){
            groundPos2.add(ground.getWidth() * 2, 0);
        }
    }
}
