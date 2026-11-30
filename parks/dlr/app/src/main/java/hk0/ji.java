package hk0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.util.Collections;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ji extends Lambda implements Function0 {
    public final /* synthetic */ hj l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji(hj hjVar) {
        super(0);
        this.l = hjVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        z zVar;
        uh b1Var;
        hj hjVar = this.l;
        hjVar.getClass();
        yh.a.d("AsyncAudioEncoder#createCodec");
        MediaFormat mediaFormat = hjVar.b.b;
        if (!q1.h(mediaFormat)) {
            throw new IllegalStateException(("Invalid audio format: " + mediaFormat).toString());
        }
        int i = mh.a[hjVar.v.a.ordinal()];
        if (i == 1) {
            zVar = z.RECORDING;
        } else if (i == 2) {
            zVar = z.TRANSCODING;
        } else if (i != 3) {
            zVar = i != 4 ? z.UNKNOWN : z.THUMBNAIL_GENERATION;
        } else {
            zVar = z.PLAYING;
        }
        Object value = hjVar.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-codecLeasingEngine>(...)");
        id idVar = new id(zVar, hjVar.x, Collections.singletonList(new sm(sl.AUDIO_ENCODER, 0, 0)), a9.a());
        ((ql) value).getClass();
        bn bnVar = new bn(idVar);
        bl leaseStatus = bl.GRANTED;
        Intrinsics.checkNotNullParameter(leaseStatus, "leaseStatus");
        bnVar.a = leaseStatus;
        bnVar.c.add(new em(bnVar, leaseStatus));
        hjVar.g = bnVar;
        MediaCodec androidCodec = pl.a.b(hjVar.b);
        if (hjVar.w) {
            Intrinsics.checkNotNullExpressionValue(androidCodec, "androidCodec");
            b1Var = new mg(androidCodec);
        } else {
            Intrinsics.checkNotNullExpressionValue(androidCodec, "androidCodec");
            b1Var = new b1(androidCodec);
        }
        return new kg(hjVar.v, b1Var, dd.ENCODER, new kk(mediaFormat), 0);
    }
}
