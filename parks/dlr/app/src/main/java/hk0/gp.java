package hk0;

import android.media.MediaCodec;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gp extends Lambda implements Function0 {
    public final /* synthetic */ MediaCodec.BufferInfo l;
    public final /* synthetic */ yi p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp(MediaCodec.BufferInfo bufferInfo, yi yiVar) {
        super(0);
        this.l = bufferInfo;
        this.p = yiVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return "Skip the frame, flags:" + this.l.flags + " size:" + this.l.size + " pts:" + this.l.presentationTimeUs + "us, skip frame count: " + this.p.u;
    }
}
