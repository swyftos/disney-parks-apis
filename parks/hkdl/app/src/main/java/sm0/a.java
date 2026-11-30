package sm0;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;
import qm0.k;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class a {
    private static final k a = rm0.a.d(new CallableC0166a());

    /* JADX INFO: renamed from: sm0.a$a, reason: collision with other inner class name */
    static class CallableC0166a implements Callable<k> {
        CallableC0166a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k call() throws Exception {
            return b.a;
        }
    }

    private static final class b {
        static final k a = new sm0.b(new Handler(Looper.getMainLooper()), false);
    }

    public static k a() {
        return rm0.a.e(a);
    }
}
