package fe;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public interface d extends Closeable {
    String Z();

    String a1();

    InputStream d1() throws IOException;

    boolean isSuccessful();
}
