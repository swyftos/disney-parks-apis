package androidx.media3.exoplayer.mediacodec;

import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import java.util.List;

/* JADX INFO: compiled from: MediaCodecSelector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f20305a = new l() { // from class: V0.d
        @Override // androidx.media3.exoplayer.mediacodec.l
        public final List a(String str, boolean z10, boolean z11) {
            return MediaCodecUtil.t(str, z10, z11);
        }
    };

    List<j> a(String str, boolean z10, boolean z11) throws MediaCodecUtil.DecoderQueryException;
}
