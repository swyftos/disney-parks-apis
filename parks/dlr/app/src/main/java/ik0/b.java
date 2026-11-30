package ik0;

import com.snap.camerakit.internal.n36;
import java.io.Closeable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u001a\u0010\u0005\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Ljava/io/Closeable;", "a", "Ljava/io/Closeable;", "c", "()Ljava/io/Closeable;", "EMPTY_CLOSEABLE", "camera-kit-support-permissions_release"}, k = 2, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class b {

    @NotNull
    private static final Closeable a = new Closeable() { // from class: ik0.a
        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            b.b();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b() {
    }

    @NotNull
    public static final Closeable c() {
        return a;
    }
}
