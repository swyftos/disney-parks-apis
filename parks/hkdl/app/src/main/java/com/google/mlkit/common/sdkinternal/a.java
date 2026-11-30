package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class a {
    private final ReferenceQueue a = new ReferenceQueue();
    private final Set b = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: com.google.mlkit.common.sdkinternal.a$a, reason: collision with other inner class name */
    public interface InterfaceC0034a {
        @KeepForSdk
        void a();
    }

    private a() {
    }

    @KeepForSdk
    public static a a() {
        a aVar = new a();
        aVar.b(aVar, new Runnable() { // from class: com.google.mlkit.common.sdkinternal.p
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
        final ReferenceQueue referenceQueue = aVar.a;
        final Set set = aVar.b;
        Thread thread = new Thread(new Runnable() { // from class: com.google.mlkit.common.sdkinternal.q
            @Override // java.lang.Runnable
            public final void run() {
                ReferenceQueue referenceQueue2 = referenceQueue;
                while (!set.isEmpty()) {
                    try {
                        ((s) referenceQueue2.remove()).a();
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }, "MlKitCleaner");
        thread.setDaemon(true);
        thread.start();
        return aVar;
    }

    @KeepForSdk
    public InterfaceC0034a b(Object obj, Runnable runnable) {
        s sVar = new s(obj, this.a, this.b, runnable, null);
        this.b.add(sVar);
        return sVar;
    }
}
