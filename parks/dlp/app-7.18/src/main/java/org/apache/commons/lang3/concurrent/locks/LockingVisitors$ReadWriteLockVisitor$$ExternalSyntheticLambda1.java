package org.apache.commons.lang3.concurrent.locks;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.function.Supplier;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public final /* synthetic */ class LockingVisitors$ReadWriteLockVisitor$$ExternalSyntheticLambda1 implements Supplier {
    public final /* synthetic */ ReadWriteLock f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.f$0.writeLock();
    }
}
