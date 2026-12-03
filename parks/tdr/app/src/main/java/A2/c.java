package A2;

import android.util.Log;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: LogcatLogger.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c implements p072o2.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f72a = new HashSet();

    @Override // p072o2.h
    public void a(String str) {
        d(str, null);
    }

    @Override // p072o2.h
    public void b(String str, Throwable th) {
        if (p072o2.c.f19138a) {
            Log.d("LOTTIE", str, th);
        }
    }

    @Override // p072o2.h
    public void c(String str) {
        e(str, null);
    }

    @Override // p072o2.h
    public void d(String str, Throwable th) {
        Set<String> set = f72a;
        if (set.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, th);
        set.add(str);
    }

    public void e(String str, Throwable th) {
        if (p072o2.c.f19138a) {
            Log.d("LOTTIE", str, th);
        }
    }
}
