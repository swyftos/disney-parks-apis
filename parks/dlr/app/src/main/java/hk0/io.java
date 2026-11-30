package hk0;

import android.media.MediaCodec;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class io extends Lambda implements Function0 {
    public final /* synthetic */ MediaCodec.BufferInfo l;
    public final /* synthetic */ yi p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io(MediaCodec.BufferInfo bufferInfo, yi yiVar) {
        super(0);
        this.l = bufferInfo;
        this.p = yiVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return "Special flags onOutputBufferAvailable. flags:" + this.l.flags + " size:" + this.l.size + " pts:" + this.l.presentationTimeUs + "us firstFrameTimestampUs:" + this.p.q;
    }
}
