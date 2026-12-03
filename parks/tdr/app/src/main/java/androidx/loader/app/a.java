package androidx.loader.app;

import androidx.p005lifecycle.InterfaceC0867m;
import androidx.p005lifecycle.N;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: LoaderManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class a {
    public static <T extends InterfaceC0867m & N> a b(T t5) {
        return new b(t5, t5.getViewModelStore());
    }

    @Deprecated
    public abstract void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract void c();
}
