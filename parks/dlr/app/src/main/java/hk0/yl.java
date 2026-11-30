package hk0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.view.Surface;
import java.util.Collections;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yl extends yi {
    public final Lazy A;
    public final jf v;
    public final boolean w;
    public final Surface x;
    public l3 y;
    public final vn z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yl(jf mediaTransaction, go encoderConfiguration, Handler codecHandler, boolean z, je outputTimestampModifier) {
        super(mediaTransaction, encoderConfiguration, codecHandler, outputTimestampModifier);
        Intrinsics.checkNotNullParameter(mediaTransaction, "mediaTransaction");
        Intrinsics.checkNotNullParameter(encoderConfiguration, "encoderConfiguration");
        Intrinsics.checkNotNullParameter(codecHandler, "codecHandler");
        Intrinsics.checkNotNullParameter(outputTimestampModifier, "outputTimestampModifier");
        this.v = mediaTransaction;
        this.w = z;
        this.x = null;
        n nVar = n.c;
        e2.a(nVar.a("AsyncVideoEncoder"));
        this.z = nVar.a("AsyncVideoEncoder");
        this.A = LazyKt.lazy(new xk(this));
    }

    public static final kg i(yl ylVar) {
        z zVar;
        uh b1Var;
        ylVar.getClass();
        yh.a.d("AsyncVideoEncoder#createCodec");
        MediaFormat mediaFormat = ylVar.b.b;
        String[] strArr = q1.a;
        Intrinsics.checkNotNullParameter(mediaFormat, "<this>");
        Intrinsics.checkNotNullParameter(mediaFormat, "<this>");
        Intrinsics.checkNotNullParameter(mediaFormat, "<this>");
        String string = mediaFormat.getString("mime");
        boolean z = false;
        if ((string != null ? StringsKt.startsWith$default(string, "video/", false, 2, (Object) null) : false) && mediaFormat.containsKey("width") && mediaFormat.containsKey("height")) {
            z = true;
        }
        if (!z) {
            throw new IllegalStateException(("Invalid video format: " + mediaFormat).toString());
        }
        int i = xj.a[ylVar.v.a.ordinal()];
        if (i == 1) {
            zVar = z.RECORDING;
        } else if (i == 2) {
            zVar = z.TRANSCODING;
        } else if (i != 3) {
            zVar = i != 4 ? z.UNKNOWN : z.THUMBNAIL_GENERATION;
        } else {
            zVar = z.PLAYING;
        }
        Object value = ylVar.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-codecLeasingEngine>(...)");
        id idVar = new id(zVar, ylVar.z, Collections.singletonList(new sm(sl.VIDEO_ENCODER, mediaFormat.getInteger("width"), mediaFormat.getInteger("height"))), a9.a());
        ((ql) value).getClass();
        bn bnVar = new bn(idVar);
        bl leaseStatus = bl.GRANTED;
        Intrinsics.checkNotNullParameter(leaseStatus, "leaseStatus");
        bnVar.a = leaseStatus;
        bnVar.c.add(new em(bnVar, leaseStatus));
        ylVar.g = bnVar;
        MediaCodec androidCodec = pl.a.b(ylVar.b);
        if (ylVar.w) {
            Intrinsics.checkNotNullExpressionValue(androidCodec, "androidCodec");
            b1Var = new mg(androidCodec);
        } else {
            Intrinsics.checkNotNullExpressionValue(androidCodec, "androidCodec");
            b1Var = new b1(androidCodec);
        }
        return new kg(ylVar.v, b1Var, dd.ENCODER, new kk(mediaFormat), 0);
    }

    public static final void j(yl this$0) throws in {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        yh.a.d("AsyncVideoEncoder#createInputSurface");
        if (this$0.y == null) {
            Surface nativeSurface = this$0.x;
            boolean z = false;
            if (nativeSurface != null) {
                this$0.e().c.f(nativeSurface);
            } else {
                kg kgVarE = this$0.e();
                kgVarE.a.getClass();
                m3.b("touching codec at createInputSurface", new Object[0]);
                try {
                    nativeSurface = kgVarE.c.d();
                    z = true;
                } catch (Exception e) {
                    throw kgVarE.e(il.CODEC_OTHER_OPERATIONS, e.getMessage(), e);
                }
            }
            Intrinsics.checkNotNullExpressionValue(nativeSurface, "nativeSurface");
            this$0.y = new ri(nativeSurface, z);
        }
        Unit unit = Unit.INSTANCE;
    }

    @Override // hk0.zi
    public final String a() {
        return "AsyncVideoEncoder";
    }

    @Override // hk0.yi
    public final kg e() {
        return (kg) this.A.getValue();
    }

    public final j6 k() {
        j6 j6VarO = g.o(new p5() { // from class: hk0.xl
            @Override // hk0.p5
            public final void run() throws in {
                yl.j(this.a);
            }
        });
        Intrinsics.checkNotNullExpressionValue(j6VarO, "fromAction {\n           …}\n            }\n        }");
        return j6VarO;
    }
}
