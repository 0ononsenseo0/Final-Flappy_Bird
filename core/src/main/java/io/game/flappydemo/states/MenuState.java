package io.game.flappydemo.states;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

import io.game.flappydemo.Main;

public class MenuState extends State{

    private Texture background;
    private Table table;
    private Stage stage;
    private Skin skin;
    private Button playBtn;
    private Button playBtn2;
    public MenuState(GameStateManager gsm) {
        super(gsm);
        cam.setToOrtho(false, Main.WIDTH / 2, Main.HEIGHT / 2);
        background = new Texture("bg.png");
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);
        skin = new Skin(Gdx.files.internal("pixthulhuui/pixthulhu-ui.json"));

        table = new Table();
        table.setFillParent(true); // 填滿整個舞台
        stage.addActor(table);

        playBtn = new TextButton("Normal Mod", skin);
        playBtn2 = new TextButton("Fat Bird Mod", skin);

        // 將按鈕添加到表格中
        table.add(playBtn).padBottom(20).row();
        table.add(playBtn2);

    }

    @Override
    public void handleInput() {
        if (Gdx.input.justTouched()) {
            if (playBtn.isPressed()) {
                gsm.set(new PlayState(gsm));
            } else if (playBtn2.isPressed()) {
                gsm.set(new PlayModState(gsm));
            }
        }
    }

    @Override
    public void update(float dt) {
        handleInput();
        stage.act(dt);
    }

    @Override
    public void render(SpriteBatch sb) {
        sb.setProjectionMatrix(cam.combined);
        sb.begin();
        sb.draw(background, 0, 0);
        sb.end();
        stage.draw();
    }

    @Override
    public void dispose() {
        background.dispose();
        skin.dispose();
        stage.dispose();
    }
}
