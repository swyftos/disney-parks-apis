package androidx.media3.exoplayer.mediacodec;

import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import java.util.List;

/* JADX INFO: compiled from: MediaCodecSelector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f10953a = new l() { // from class: W0.d
        @Override // androidx.media3.exoplayer.mediacodec.l
        public final List a(String str, boolean z4, boolean z5) {
            return MediaCodecUtil.t(str, z4, z5);
        }
    };

    List<j> a(String str, boolean z4, boolean z5) throws MediaCodecUtil.DecoderQueryException;
}
