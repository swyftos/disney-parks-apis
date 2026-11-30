package hk0;

import java.util.concurrent.locks.Lock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y9 extends Lambda implements Function0 {
    public final /* synthetic */ Ref.IntRef l;
    public final /* synthetic */ zn p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y9(Ref.IntRef intRef, zn znVar) {
        super(0);
        this.l = intRef;
        this.p = znVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder sb = new StringBuilder("isFirstFrameReached is false. bytesRead:");
        sb.append(this.l.element);
        sb.append(", FirstVideoFrameArrivalTimeInMs:");
        dg dgVar = this.p.a;
        Lock lock = dgVar.d.readLock();
        Intrinsics.checkNotNullExpressionValue(lock, "readWriteLock.readLock()");
        lock.lock();
        try {
            Long l = (Long) dgVar.e.get(xa.FIRST_VIDEO_FRAME);
            lock.unlock();
            sb.append(l);
            return sb.toString();
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }
}
