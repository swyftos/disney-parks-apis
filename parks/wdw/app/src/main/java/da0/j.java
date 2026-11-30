package da0;

import android.annotation.SuppressLint;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes30.dex */
abstract class j {
    @Singleton
    @SuppressLint({"ThreadPoolCreation"})
    static Executor a() {
        return new m(Executors.newSingleThreadExecutor());
    }
}
