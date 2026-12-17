package io.game.flappydemo.states;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import java.util.Stack;

// ex.
// when press the pause button, a pause state popup ahead a play state,
// after press resume, the pause state will be remove, left play state.
// works great with stack(Last-In, First-Out) =D
public class GameStateManager {

    private Stack<State> states;

    public GameStateManager() {
        states = new Stack<State>();
    }

    public void push(State state){
        states.push(state);
    }

    public void pop(){
        states.pop();

    }

    public void set(State state){
        states.pop().dispose();
        states.push(state);
    }

    public void update(float dt){
        states.peek().update(dt);
    }

    public void render(SpriteBatch sb){
        states.peek().render(sb);
    }
}
