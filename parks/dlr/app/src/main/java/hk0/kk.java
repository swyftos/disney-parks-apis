package hk0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kk {
    public final MediaFormat a;

    public kk(MediaFormat mediaFormat) {
        this.a = mediaFormat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(uh uhVar) {
        uhVar.a(this.a, null, null, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(final uh uhVar) throws in {
        try {
            Object[] args = {uhVar.getName()};
            Intrinsics.checkNotNullParameter(args, "args");
            Runnable runnable = new Runnable() { // from class: hk0.jk
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d(uhVar);
                }
            };
            yh.a("MediaCodecConfigurer#configureCodec");
            runnable.run();
        } catch (IllegalStateException e) {
            if (e instanceof MediaCodec.CodecException) {
                MediaCodec.CodecException codecException = (MediaCodec.CodecException) e;
                Object[] args2 = {codecException.getDiagnosticInfo(), Integer.valueOf(codecException.getErrorCode()), Boolean.valueOf(codecException.isRecoverable()), Boolean.valueOf(codecException.isTransient())};
                Intrinsics.checkNotNullParameter(args2, "args");
            }
            String str = String.format(Locale.US, "Failed to configure codec: %s format:%s, surface:%s, crypto:%s, flags:%d, codecName:{%s}", e, this.a, null, null, 1, uhVar.getName());
            Object[] args3 = new Object[0];
            Intrinsics.checkNotNullParameter(args3, "args");
            throw new in(dd.ENCODER, str, e, uhVar.getName(), null, il.CODEC_CONFIG);
        }
    }

    public final void c(final uh uhVar) {
        i1 i1Var = new i1() { // from class: hk0.ik
            @Override // hk0.i1
            public final void run() throws in {
                this.a.e(uhVar);
            }
        };
        yh.a("MediaCodecConfigurer#configureCodec");
        i1Var.run();
    }
}
