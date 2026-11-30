package v80;

import android.annotation.SuppressLint;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
abstract class j {
    @Singleton
    @SuppressLint({"ThreadPoolCreation"})
    static Executor a() {
        return new m(Executors.newSingleThreadExecutor());
    }
}
