package androidx.profileinstaller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class ProfileInstallerInitializer implements v9.a<b> {

    private static class a {
        public static Handler a(Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    public static class b {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(final Context context) {
        new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new Runnable() { // from class: androidx.profileinstaller.l
            @Override // java.lang.Runnable
            public final void run() {
                i.h(context);
            }
        });
    }

    @Override // v9.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b create(Context context) {
        final Context applicationContext = context.getApplicationContext();
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: androidx.profileinstaller.j
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                this.a.e(applicationContext);
            }
        });
        return new b();
    }

    @Override // v9.a
    public List<Class<? extends v9.a<?>>> dependencies() {
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(final Context context) {
        a.a(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: androidx.profileinstaller.k
            @Override // java.lang.Runnable
            public final void run() {
                ProfileInstallerInitializer.f(context);
            }
        }, new Random().nextInt(Math.max(ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT, 1)) + ReaderConnectionParams.DEFAULT_CONNECTION_TIMEOUT);
    }
}
