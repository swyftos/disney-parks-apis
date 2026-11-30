package kotlin.concurrent.atomics;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final /* synthetic */ class a {
    public static /* synthetic */ boolean a(AtomicReferenceArray atomicReferenceArray, int i, Object obj, Object obj2) {
        while (!atomicReferenceArray.compareAndSet(i, obj, obj2)) {
            if (atomicReferenceArray.get(i) != obj) {
                return false;
            }
        }
        return true;
    }
}
