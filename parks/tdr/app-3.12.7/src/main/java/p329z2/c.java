package p329z2;

import android.util.Log;
import java.util.HashSet;
import java.util.Set;
import p173n2.h;

/* JADX INFO: compiled from: LogcatLogger.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f61252a = new HashSet();

    @Override // p173n2.h
    public void a(String str) {
        d(str, null);
    }

    @Override // p173n2.h
    public void b(String str, Throwable th) {
        if (p173n2.c.f48732a) {
            Log.d("LOTTIE", str, th);
        }
    }

    @Override // p173n2.h
    public void c(String str) {
        e(str, null);
    }

    @Override // p173n2.h
    public void d(String str, Throwable th) {
        Set<String> set = f61252a;
        if (set.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, th);
        set.add(str);
    }

    public void e(String str, Throwable th) {
        if (p173n2.c.f48732a) {
            Log.d("LOTTIE", str, th);
        }
    }
}
