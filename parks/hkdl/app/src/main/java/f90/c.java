package f90;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class c {

    public interface a {
        void a(Context context, String[] strArr, String str, File file, f90.d dVar);
    }

    public interface b {
        String a(String str);

        String[] b();

        void c(String str);

        void d(String str);

        String e(String str);
    }

    /* JADX INFO: renamed from: f90.c$c, reason: collision with other inner class name */
    public interface InterfaceC0025c {
    }

    public interface d {
        void log(String str);
    }

    public static f90.d a(d dVar) {
        return new f90.d().h(dVar);
    }
}
