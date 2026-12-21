package p045d4;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: ReLinker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b {

    /* JADX INFO: compiled from: ReLinker.java */
    public interface a {
        void a(Context context, String[] strArr, String str, File file, p045d4.c cVar);
    }

    /* JADX INFO: renamed from: d4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ReLinker.java */
    public interface InterfaceC0320b {
        void a(String str);

        String b(String str);

        String c(String str);

        String[] d();

        void e(String str);
    }

    /* JADX INFO: compiled from: ReLinker.java */
    public interface c {
    }

    public static void a(Context context, String str, String str2) {
        b(context, str, str2, null);
    }

    public static void b(Context context, String str, String str2, c cVar) {
        new p045d4.c().f(context, str, str2, cVar);
    }
}
