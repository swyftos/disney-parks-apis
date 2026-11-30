package n80;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class c {

    public interface a {
        void a(Context context, String[] strArr, String str, File file, n80.d dVar);
    }

    public interface b {
        String a(String str);

        String[] b();

        void c(String str);

        String d(String str);

        void loadLibrary(String str);
    }

    /* JADX INFO: renamed from: n80.c$c, reason: collision with other inner class name */
    public interface InterfaceC0002c {
    }

    public interface d {
        void log(String str);
    }

    public static n80.d a(d dVar) {
        return new n80.d().h(dVar);
    }
}
