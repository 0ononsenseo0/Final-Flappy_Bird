package io.game.flappydemo.sprites;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;

public class Bird {
    private static final int GRAVITY = -15;
    private static final int MOVEMENT = 100;
    private Vector3 position;
    private Vector3 velocity;
    private Rectangle bounds;
    private Animation birdAnimation;
    private Animation birdAnimationN;
    private Animation birdAnimationF;
    private Texture textureN;
    private Texture textureF;
    private Sound flap;
    private Sound weee;
    private int fat;

    public Vector3 getPosition() {
        return position;
    }

    public TextureRegion getTexture() {
        return birdAnimation.getFrame();
    }

    public Bird(int x, int y) {
        position = new Vector3(x, y, 0);
        velocity = new Vector3(0, 0, 0);
        textureN = new Texture("birdanimation.png");
        textureF = new Texture("fatbirdanimation.png");
        birdAnimationN = new Animation(new TextureRegion(textureN), 3, 0.5f);
        birdAnimationF = new Animation(new TextureRegion(textureF), 3, 0.5f);
        birdAnimation = birdAnimationN;
        bounds = new Rectangle(x, y, textureN.getWidth() / 3, textureN.getHeight());
        flap = Gdx.audio.newSound(Gdx.files.internal("sfx_wing.ogg"));
        weee = Gdx.audio.newSound(Gdx.files.internal("Weee.ogg"));
        fat = 0;
    }

    public void update(float dt) {
        birdAnimation.update(dt);
        if (position.y > 0) {
            if (fat == 0) {
                velocity.add(0, GRAVITY, 0);
            }
            if (fat == 1) {
                velocity.add(0, GRAVITY*3, 0);
            }
        }
        velocity.scl(dt);
        position.add(MOVEMENT * dt, velocity.y, 0);
        if (position.y < 0)
            position.y = 0;

        velocity.scl(1 / dt);
        bounds.setPosition(position.x, position.y);
    }

    public void jump() {
        velocity.y = 250;
        weee.play(0.5f);
    }
    public void setFat() {
        fat = 1;
        birdAnimation = birdAnimationF;
        weee = flap;
    }
    public Rectangle getBounds(){
        return bounds;
    }

    public void dispose(){
        textureN.dispose();
        textureF.dispose();
        flap.dispose();
        if (weee != flap) {
            weee.dispose();
        }
    }
}
