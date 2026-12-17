package io.game.flappydemo.sprites;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

import java.util.Random;

public class Tube {
    public static final int TUBE_WIDTH = 52;
    private static final int FLUCTUATION = 130;
    private static final int TUBE_GAP = 100;
    private static final int LOWEST_OPENING = 120;
    private Texture topTube, buttonTube;
    private Texture topTubeN, buttonTubeN;
    private Texture topTubeB, buttonTubeB;
    private Vector2 posTopTube, posBotTube;
    private Rectangle boundsTop, boundsBot;
    private Random rand;
    private boolean scored = false;

    public Tube(float x){
        topTubeN = new Texture("toptube.png");
        buttonTubeN = new Texture("bottomtube.png");
        topTubeB = new Texture("toptubeBroke.png");
        buttonTubeB = new Texture("bottomtubeBroke.png");
        topTube = topTubeN;
        buttonTube = buttonTubeN;
        rand = new Random();

        posTopTube = new Vector2(x, rand.nextInt(FLUCTUATION) + TUBE_GAP + LOWEST_OPENING);
        posBotTube = new Vector2(x, posTopTube.y - TUBE_GAP - buttonTube.getHeight());

        boundsBot = new Rectangle(posBotTube.x, posBotTube.y, buttonTube.getWidth(), buttonTube.getHeight());
        boundsTop = new Rectangle(posTopTube.x, posTopTube.y, topTube.getWidth(), topTube.getHeight());
    }

    public Texture getTopTube() {
        return topTube;
    }

    public Texture getButtonTube() {
        return buttonTube;
    }

    public Vector2 getPosTopTube() {
        return posTopTube;
    }

    public Vector2 getPosBotTube() {
        return posBotTube;
    }

    public Rectangle getTopBounds() {
        return boundsTop;
    }

    public Rectangle getBottomBounds() {
        return boundsBot;
    }


    public void reposition(float x){
        posTopTube.set(x, rand.nextInt(FLUCTUATION) + TUBE_GAP + LOWEST_OPENING);
        posBotTube.set(x, posTopTube.y - TUBE_GAP - buttonTube.getHeight());
        boundsBot.setPosition(posBotTube.x, posBotTube.y);
        boundsTop.setPosition(posTopTube.x, posTopTube.y);
    }

    public boolean collides(Rectangle player){
        return player.overlaps(boundsTop) || player.overlaps(boundsBot);
    }

    public boolean fatCollides(Rectangle player){
        if (player.overlaps(boundsTop)){
            topTube = topTubeB;
        }
        if (player.overlaps(boundsBot)){
            buttonTube = buttonTubeB;
        }
        return player.overlaps(boundsTop) || player.overlaps(boundsBot);
    }

    public void resettube(){
        topTube = topTubeN;
        buttonTube = buttonTubeN;
    }

    public void dispose(){
        topTubeN.dispose();
        buttonTubeN.dispose();
        topTubeB.dispose();
        buttonTubeB.dispose();
    }

    public boolean isScored() {
        return scored;
    }

    public void setScored(boolean scored) {
        this.scored = scored;
    }


}
