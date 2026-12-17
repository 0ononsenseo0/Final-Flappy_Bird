package io.game.flappydemo.states;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

import io.game.flappydemo.Main;

public class DeadState extends State{
    private Texture bg;
    private Skin skin;
    private Stage stage;
    private int score;
    private Label gameOverLabel;
    private Label scoreLabel;
    private Label tapToPlayLabel;
    private Table table;



    public DeadState(GameStateManager gsm, int score){
        super(gsm);
        this.score = score;
        cam.setToOrtho(false, Main.WIDTH / 2, Main.HEIGHT / 2);
        bg = new Texture("bg.png");
        skin = new Skin(Gdx.files.internal("Craftacular_UI_Skin/craftacular-ui.json"));
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);
        gameOverLabel = new Label("Game Over", skin, "default");
        scoreLabel = new Label("Score: " + score, skin, "default");
        tapToPlayLabel = new Label("Tap to Play Again", skin, "default");

        table = new Table();
        table.setFillParent(true); // 填滿整個舞台

        table.add(gameOverLabel).padBottom(20f).row();
        table.add(scoreLabel).padBottom(20f).row();
        table.add(tapToPlayLabel);

        // 將 Table 加入 Stage
        stage.addActor(table);

    }

    @Override
    protected void handleInput() {
        if (Gdx.input.justTouched()) {
            gsm.set(new MenuState(gsm));
        }

    }

    @Override
    public void update(float dt) {
        handleInput();
    }

    @Override
    public void render(SpriteBatch sb) {
        sb.setProjectionMatrix(cam.combined);
        sb.begin();
        sb.draw(bg, cam.position.x - (cam.viewportWidth / 2), 0);
        sb.end();
        stage.act(Gdx.graphics.getDeltaTime());
        stage.draw();
    }

    @Override
    public void dispose() {
        bg.dispose();
        skin.dispose();
        stage.dispose();
    }

}
