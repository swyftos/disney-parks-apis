package androidx.media3.exoplayer.mediacodec;

import N0.G;
import android.media.MediaCodecInfo;
import java.util.List;

/* JADX INFO: compiled from: MediaCodecPerformancePointCoverageProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f10952a;

    /* JADX INFO: compiled from: MediaCodecPerformancePointCoverageProvider.java */
    private static final class a {
        public static int a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i5, int i6, double d5) {
            List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
            if (supportedPerformancePoints == null || supportedPerformancePoints.isEmpty()) {
                return 0;
            }
            int iB = b(supportedPerformancePoints, new MediaCodecInfo.VideoCapabilities.PerformancePoint(i5, i6, (int) d5));
            if (iB == 1 && k.f10952a == null) {
                Boolean unused = k.f10952a = Boolean.valueOf(c());
                if (k.f10952a.booleanValue()) {
                    return 0;
                }
            }
            return iB;
        }

        private static int b(List<MediaCodecInfo.VideoCapabilities.PerformancePoint> list, MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint) {
            for (int i5 = 0; i5 < list.size(); i5++) {
                if (list.get(i5).covers(performancePoint)) {
                    return 2;
                }
            }
            return 1;
        }

        private static boolean c() {
            List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints;
            if (G.f3052a >= 35) {
                return false;
            }
            try {
                K0.r rVarK = new K0.r.b().o0("video/avc").K();
                if (rVarK.f1908n != null) {
                    List<j> listV = MediaCodecUtil.v(l.f10953a, rVarK, false, false);
                    for (int i5 = 0; i5 < listV.size(); i5++) {
                        if (listV.get(i5).f10944d != null && listV.get(i5).f10944d.getVideoCapabilities() != null && (supportedPerformancePoints = listV.get(i5).f10944d.getVideoCapabilities().getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                            return b(supportedPerformancePoints, new MediaCodecInfo.VideoCapabilities.PerformancePoint(1280, 720, 60)) == 1;
                        }
                    }
                }
            } catch (MediaCodecUtil.DecoderQueryException unused) {
            }
            return true;
        }
    }

    public static int c(MediaCodecInfo.VideoCapabilities videoCapabilities, int i5, int i6, double d5) {
        if (G.f3052a < 29) {
            return 0;
        }
        Boolean bool = f10952a;
        if (bool == null || !bool.booleanValue()) {
            return a.a(videoCapabilities, i5, i6, d5);
        }
        return 0;
    }
}
