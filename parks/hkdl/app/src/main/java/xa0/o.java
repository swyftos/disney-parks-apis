package xa0;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public abstract class o implements Closeable {
    public abstract long a();

    protected abstract InputStream b(long j, long j2) throws IOException;

    public final synchronized InputStream f() throws IOException {
        return b(0L, a());
    }
}
