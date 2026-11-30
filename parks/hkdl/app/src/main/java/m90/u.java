package m90;

import android.content.Context;
import java.io.Closeable;
import java.io.IOException;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Singleton
abstract class u implements Closeable {

    interface a {
        u build();

        a setApplicationContext(Context context);
    }

    u() {
    }

    abstract u90.d a();

    abstract t b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        a().close();
    }
}
