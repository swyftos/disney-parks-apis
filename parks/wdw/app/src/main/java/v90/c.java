package v90;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes30.dex */
public class c {

    public interface a {
        void a(Context context, String[] strArr, String str, File file, v90.d dVar);
    }

    public interface b {
        String a(String str);

        String[] b();

        void c(String str);

        String d(String str);

        void loadLibrary(String str);
    }

    /* JADX INFO: renamed from: v90.c$c, reason: collision with other inner class name */
    public interface InterfaceC0047c {
    }

    public interface d {
        void log(String str);
    }

    public static v90.d a(d dVar) {
        return new v90.d().h(dVar);
    }
}
