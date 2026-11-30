package hk0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o5 extends Lambda implements Function0 {
    public final /* synthetic */ g9 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(g9 g9Var) {
        super(0);
        this.l = g9Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int size;
        StringBuilder sb = new StringBuilder("Timeout in ");
        g9 g9Var = this.l;
        k8 muxer = (k8) g9Var.f.getValue();
        Intrinsics.checkNotNullExpressionValue(muxer, "muxer");
        ((w3) muxer).getClass();
        sb.append("EncoderToMuxerBridge(" + g9Var.a.a() + "-Muxer)");
        sb.append(", videoTrackFormatFrameReceived: ");
        sb.append(this.l.g);
        sb.append(", audioTrackFormatFrameReceived: ");
        sb.append(this.l.h);
        sb.append(", num of total received: ");
        sb.append(this.l.i);
        sb.append(", num of total processed: ");
        sb.append(this.l.j);
        sb.append(", recent ");
        k5 k5Var = this.l.k;
        synchronized (k5Var) {
            size = k5Var.b.size();
        }
        sb.append(size);
        sb.append(" received: ");
        sb.append(this.l.k);
        sb.append(", recent ");
        sb.append(this.l.l.d());
        sb.append(" processed: ");
        sb.append(this.l.l);
        return sb.toString();
    }
}
