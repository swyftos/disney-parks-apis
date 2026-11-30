package androidx.loader.app;

import android.os.Bundle;
import androidx.p001lifecycle.e0;
import androidx.p001lifecycle.x1;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: androidx.loader.app.a$a, reason: collision with other inner class name */
    public interface InterfaceC0118a<D> {
        androidx.loader.content.b<D> onCreateLoader(int i6, Bundle bundle);

        void onLoadFinished(androidx.loader.content.b<D> bVar, D d7);

        void onLoaderReset(androidx.loader.content.b<D> bVar);
    }

    public static <T extends e0 & x1> a b(T t6) {
        return new b(t6, t6.getViewModelStore());
    }

    @Deprecated
    public abstract void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract <D> androidx.loader.content.b<D> c(int i6, Bundle bundle, InterfaceC0118a<D> interfaceC0118a);

    public abstract void d();
}
