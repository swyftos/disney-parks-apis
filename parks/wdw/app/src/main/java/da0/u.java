package da0;

import android.content.Context;
import java.io.Closeable;
import java.io.IOException;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes30.dex */
@Singleton
abstract class u implements Closeable {

    interface a {
        u build();

        a setApplicationContext(Context context);
    }

    u() {
    }

    abstract la0.d b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        b().close();
    }

    abstract t n();
}
