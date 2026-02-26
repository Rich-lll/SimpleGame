import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.lwjgl3.audio.Mp3;
import com.badlogic.gdx.graphics.Texture;

public class Main implements ApplicationListener {
    Texture backgroundTexture;
    Texture bucketTexture;
    Texture dropTexture;
    Mp3.Sound dropSound;
    Mp3.Music music;

    @Override
    public void create() {
        backgroundTexture = new Texture("background.pmg");
        bucketTexture = new Texture("bucket.png");
        dropTexture = new Texture("drop.png");
    }

    @Override
    public void create() {
        ...

        dropSound = Gdx.audio.newSound(Gdx.files.internal("drop.mp3"));
        music = Gdx.audio.newMusic(Gdx.files.internal("music.mp3"));

    }

    

}
