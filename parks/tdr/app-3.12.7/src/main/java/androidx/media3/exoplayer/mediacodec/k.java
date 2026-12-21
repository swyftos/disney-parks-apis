package androidx.media3.exoplayer.mediacodec;

import M0.G;
import android.media.MediaCodecInfo;
import java.util.List;

/* JADX INFO: compiled from: MediaCodecPerformancePointCoverageProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f20304a;

    /* JADX INFO: compiled from: MediaCodecPerformancePointCoverageProvider.java */
    private static final class a {
        public static int a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
            List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
            if (supportedPerformancePoints == null || supportedPerformancePoints.isEmpty()) {
                return 0;
            }
            int iB = b(supportedPerformancePoints, new MediaCodecInfo.VideoCapabilities.PerformancePoint(i10, i11, (int) d10));
            if (iB == 1 && k.f20304a == null) {
                Boolean unused = k.f20304a = Boolean.valueOf(c());
                if (k.f20304a.booleanValue()) {
                    return 0;
                }
            }
            return iB;
        }

        private static int b(List<MediaCodecInfo.VideoCapabilities.PerformancePoint> list, MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (list.get(i10).covers(performancePoint)) {
                    return 2;
                }
            }
            return 1;
        }

        private static boolean c() {
            List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints;
            if (G.f7399a >= 35) {
                return false;
            }
            try {
                J0.r rVarK = new J0.r.b().o0("video/avc").K();
                if (rVarK.f3463n != null) {
                    List<j> listV = MediaCodecUtil.v(l.f20305a, rVarK, false, false);
                    for (int i10 = 0; i10 < listV.size(); i10++) {
                        if (listV.get(i10).f20296d != null && listV.get(i10).f20296d.getVideoCapabilities() != null && (supportedPerformancePoints = listV.get(i10).f20296d.getVideoCapabilities().getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                            return b(supportedPerformancePoints, new MediaCodecInfo.VideoCapabilities.PerformancePoint(1280, 720, 60)) == 1;
                        }
                    }
                }
            } catch (MediaCodecUtil.DecoderQueryException unused) {
            }
            return true;
        }
    }

    public static int c(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
        if (G.f7399a < 29) {
            return 0;
        }
        Boolean bool = f20304a;
        if (bool == null || !bool.booleanValue()) {
            return a.a(videoCapabilities, i10, i11, d10);
        }
        return 0;
    }
}
