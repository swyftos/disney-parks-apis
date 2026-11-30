package ik0;

import android.os.Handler;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import java.io.Closeable;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", Utils.Str.EMPTY_STRING, "close"}, k = 3, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
@SourceDebugExtension({"SMAP\nPermisssions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Permisssions.kt\ncom/snap/camerakit/support/permissions/PermisssionsKt$runOnMainThread$1\n*L\n1#1,150:1\n*E\n"})
public final class e implements Closeable {
    final /* synthetic */ Handler a;
    final /* synthetic */ Runnable b;
    final /* synthetic */ Ref.ObjectRef<Closeable> c;

    public e(Handler handler, Runnable runnable, Ref.ObjectRef<Closeable> objectRef) {
        this.a = handler;
        this.b = runnable;
        this.c = objectRef;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.removeCallbacks(this.b);
        this.c.element.close();
    }
}
