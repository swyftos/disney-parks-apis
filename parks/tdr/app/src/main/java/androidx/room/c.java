package androidx.room;

import androidx.p005lifecycle.LiveData;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: InvalidationLiveDataContainer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Set<LiveData> f12577a = Collections.newSetFromMap(new IdentityHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f12578b;

    c(f fVar) {
        this.f12578b = fVar;
    }

    <T> LiveData<T> a(String[] strArr, boolean z4, Callable<T> callable) {
        return new j(this.f12578b, this, z4, callable, strArr);
    }

    void b(LiveData liveData) {
        this.f12577a.add(liveData);
    }

    void c(LiveData liveData) {
        this.f12577a.remove(liveData);
    }
}
