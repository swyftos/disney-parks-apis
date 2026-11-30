package hk0;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final /* synthetic */ class jc extends FunctionReferenceImpl implements Function0 {
    public jc(bm bmVar) {
        super(0, bmVar, bm.class, "processFrame", "processFrame()Lcom/snapchat/mediaengine/pipeline/Stage$ProcessResult;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws in, y3 {
        int iA;
        boolean z;
        bm bmVar = (bm) this.receiver;
        if (!bmVar.n) {
            return uj.NO_OP;
        }
        bmVar.v.getClass();
        com.google.common.base.s.t(bmVar.i, "Cannot process frame. Already released.");
        com.google.common.base.s.z(!bmVar.q, "Cannot process frame. Already stopped.");
        if (!bmVar.o) {
            return bmVar.k();
        }
        if (bmVar.l == 0 && bmVar.i.f()) {
            bg bgVar = bmVar.i;
            byte[] bArr = bmVar.k;
            iA = bgVar.b(bArr, bArr.length);
            z = false;
        } else {
            bg bgVar2 = bmVar.i;
            byte[] bArr2 = bmVar.k;
            iA = bgVar2.a(bArr2, bArr2.length);
            z = true;
        }
        if (iA < 0) {
            if (iA == -2) {
                throw new y3("ERROR_BAD_VALUE. the parameters don't resolve to valid data and indexes");
            }
            if (iA != -3) {
                throw new y3("unknown exception in AudioRecorder, bytesRead: " + iA);
            }
            throw new y3("ERROR_INVALID_OPERATION. the object wasn't properly initialized. firstFrameReached: " + bmVar.r + ", state: " + bmVar.i.d());
        }
        bmVar.v.getClass();
        if (!bmVar.r && (z || iA > 0)) {
            dg dgVar = bmVar.u;
            bg bgVar3 = bmVar.i;
            ym ymVar = bmVar.h;
            dgVar.getClass();
            Long lE = dg.e(bgVar3, ymVar);
            if (lE != null) {
                bmVar.u.f.d = lE.longValue();
            }
            bmVar.i(iA);
            bmVar.r = true;
            bmVar.u.f.c = TimeUnit.MICROSECONDS.toMillis(bmVar.h.a(bmVar.m));
        }
        if (iA == 0) {
            uj ujVarK = bmVar.k();
            bmVar.d.getClass();
            m3.b("Read 0 byte from AudioRecorder, compensate silent buffer with result %s", ujVarK);
            return ujVarK;
        }
        if (bmVar.r) {
            va vaVar = bmVar.g;
            if (vaVar != null) {
                byte[] pcmBuffer = bmVar.k;
                Intrinsics.checkNotNullParameter(pcmBuffer, "pcmBuffer");
                ((ad) vaVar).b.accept(dk0.a.a(pcmBuffer, iA / 2));
            }
            bmVar.g(bmVar.k, iA);
            return uj.FRAME_PROCESSED;
        }
        m3 m3Var = bmVar.d;
        dg dgVar2 = bmVar.u;
        Lock lock = dgVar2.d.readLock();
        Intrinsics.checkNotNullExpressionValue(lock, "readWriteLock.readLock()");
        lock.lock();
        try {
            Long l = (Long) dgVar2.e.get(xa.FIRST_VIDEO_FRAME);
            lock.unlock();
            m3Var.getClass();
            m3.b("Wait video first frame. %d", l);
            return uj.NO_OP;
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }
}
