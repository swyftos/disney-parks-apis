package hk0;

import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g2 extends Lambda implements Function0 {
    public final /* synthetic */ a8 l;
    public final /* synthetic */ f6 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(a8 a8Var, f6 f6Var) {
        super(0);
        this.l = a8Var;
        this.p = f6Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws in, InterruptedException, wj {
        a8 a8Var = this.l;
        if (a8Var.i) {
            yh.a.c("AudioRecordingSourceToEncoderBridge#setupAudioFrameProcessingPass");
            m3 m3Var = a8Var.g;
            h1 message = h1.l;
            m3Var.getClass();
            Intrinsics.checkNotNullParameter(message, "message");
            a8Var.i = false;
            va vaVar = a8Var.d;
            if (vaVar != null) {
                a8Var.e.getClass();
                a8Var.e.getClass();
                x9 audioFormat = new x9(1, 2);
                ad adVar = (ad) vaVar;
                Intrinsics.checkNotNullParameter(audioFormat, "audioFormat");
                adVar.c = adVar.a.connectInput(new wb(audioFormat, adVar));
                Unit unit = Unit.INSTANCE;
            }
        }
        f6 f6Var = this.p;
        int i = f6Var.c;
        if (i > 0) {
            byte[] pcmBuffer = new byte[i];
            f6Var.a.b().get(pcmBuffer);
            a8 a8Var2 = this.l;
            f6 f6Var2 = this.p;
            long j = f6Var2.d;
            int i2 = f6Var2.e;
            a8Var2.getClass();
            va vaVar2 = a8Var2.d;
            if (vaVar2 != null) {
                Intrinsics.checkNotNullParameter(pcmBuffer, "pcmBuffer");
                ((ad) vaVar2).b.accept(dk0.a.a(pcmBuffer, i / 2));
            }
            while (i > 0) {
                ap apVar = a8Var2.h;
                apVar.b.acquire();
                bk bkVar = (bk) apVar.a.remove();
                kg kgVar = bkVar.a;
                int i3 = bkVar.b;
                kgVar.getClass();
                try {
                    int iC = kgVar.c(i3);
                    ByteBuffer byteBufferC = iC < 0 ? null : kgVar.c.c(iC);
                    if (byteBufferC == null) {
                        throw new wj("Null input buffer");
                    }
                    int iMin = Math.min(i, byteBufferC.remaining());
                    byteBufferC.position(0);
                    byteBufferC.put(pcmBuffer, iMin - i, iMin);
                    kgVar.i(bkVar.b, iMin, j, i2);
                    i -= iMin;
                } catch (Exception e) {
                    throw kgVar.e(il.CODEC_GET_INPUT_BUFFER, e.getMessage(), e);
                }
            }
            ei eiVar = this.l.f;
            ByteBuffer buffer = this.p.a.b();
            int i4 = this.p.c;
            ((hh) eiVar).getClass();
            Intrinsics.checkNotNullParameter(buffer, "buffer");
        }
        this.p.a.a();
        return Unit.INSTANCE;
    }
}
