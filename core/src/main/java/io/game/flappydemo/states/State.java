package io.game.flappydemo.states;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;




public abstract class State {
    protected OrthographicCamera cam;                                                               //Every state need a camera to locate a position in the world
    protected Vector3 mouse;                                                                        //Vector3 is a xyz coordinate system
    protected GameStateManager gsm;                                                                   //a way to manage the state.

    protected State(GameStateManager gsm){
        this.gsm = gsm;
        cam = new OrthographicCamera();
        mouse = new Vector3();
    }

    protected abstract void handleInput();
    public abstract void update(float dt);                                                          //dt(delta time) = different between a frame rendered and the next frame rendered
    public abstract void render(SpriteBatch sb);                                                    //sb is a container for everything we need to render
    public abstract void dispose();

}
