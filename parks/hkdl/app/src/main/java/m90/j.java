package m90;

import android.annotation.SuppressLint;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
abstract class j {
    @Singleton
    @SuppressLint({"ThreadPoolCreation"})
    static Executor a() {
        return new m(Executors.newSingleThreadExecutor());
    }
}
