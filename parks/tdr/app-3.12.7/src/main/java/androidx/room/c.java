package androidx.room;

import androidx.p013lifecycle.LiveData;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: InvalidationLiveDataContainer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Set<LiveData> f21929a = Collections.newSetFromMap(new IdentityHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f21930b;

    c(f fVar) {
        this.f21930b = fVar;
    }

    <T> LiveData<T> a(String[] strArr, boolean z10, Callable<T> callable) {
        return new j(this.f21930b, this, z10, callable, strArr);
    }

    void b(LiveData liveData) {
        this.f21929a.add(liveData);
    }

    void c(LiveData liveData) {
        this.f21929a.remove(liveData);
    }
}
