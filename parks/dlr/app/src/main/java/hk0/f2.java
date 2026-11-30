package hk0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f2 extends Lambda implements Function0 {
    public final /* synthetic */ long l;
    public final /* synthetic */ int p;
    public final /* synthetic */ int q;
    public final /* synthetic */ zn r;
    public final /* synthetic */ Ref.IntRef s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(long j, int i, int i2, zn znVar, Ref.IntRef intRef) {
        super(0);
        this.l = j;
        this.p = i;
        this.q = i2;
        this.r = znVar;
        this.s = intRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return "Compensate audio frame, totalAudioDurationMs: " + this.l + ", totalAudioBufferSize: " + this.p + ", bytesRead: " + this.q + ", totalBytesSent: " + this.r.j + ", paddingBufferSize: " + this.s.element + ", compensateCount: " + (this.s.element / 2048);
    }
}
