package androidx.loader.app;

import androidx.view.e0;
import androidx.view.x1;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class a {
    public static <T extends e0 & x1> a b(T t) {
        return new b(t, t.getViewModelStore());
    }

    @Deprecated
    public abstract void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract void c();
}
