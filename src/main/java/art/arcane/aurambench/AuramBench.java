package art.arcane.aurambench;

import net.minecraftforge.fml.common.Mod;

import java.nio.file.Path;

@Mod("aurambench")
public final class AuramBench {
    public AuramBench() {
        String directory = System.getProperty("aurambench.dir");
        if (directory != null) new Bench(Path.of(directory));
    }
}
