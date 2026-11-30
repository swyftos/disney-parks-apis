package u6;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.google.common.collect.v0;
import h6.q0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@SuppressLint({"InlinedApi"})
public final class a0 {
    private static final HashMap<b, List<p>> a = new HashMap<>();
    private static int b = -1;

    private static final class b {
        public final String a;
        public final boolean b;
        public final boolean c;

        public b(String str, boolean z, boolean z2) {
            this.a = str;
            this.b = z;
            this.c = z2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && obj.getClass() == b.class) {
                b bVar = (b) obj;
                if (TextUtils.equals(this.a, bVar.a) && this.b == bVar.b && this.c == bVar.c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((this.a.hashCode() + 31) * 31) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
        }
    }

    public static class c extends Exception {
        private c(Throwable th2) {
            super("Failed to query underlying media codecs", th2);
        }
    }

    private interface d {
        int getCodecCount();

        MediaCodecInfo getCodecInfoAt(int i);

        boolean isFeatureRequired(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean isFeatureSupported(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean secureDecodersExplicit();
    }

    private static final class e implements d {
        private final int a;
        private MediaCodecInfo[] b;

        public e(boolean z, boolean z2, boolean z3) {
            this.a = (z || z2 || z3) ? 1 : 0;
        }

        private void a() {
            if (this.b == null) {
                this.b = new MediaCodecList(this.a).getCodecInfos();
            }
        }

        @Override // u6.a0.d
        public int getCodecCount() {
            a();
            return this.b.length;
        }

        @Override // u6.a0.d
        public MediaCodecInfo getCodecInfoAt(int i) {
            a();
            return this.b[i];
        }

        @Override // u6.a0.d
        public boolean isFeatureRequired(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // u6.a0.d
        public boolean isFeatureSupported(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // u6.a0.d
        public boolean secureDecodersExplicit() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface f<T> {
        int getScore(T t);
    }

    private static <T> void A(List<T> list, final f<T> fVar) {
        Collections.sort(list, new Comparator() { // from class: u6.z
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return a0.a(fVar, obj, obj2);
            }
        });
    }

    public static /* synthetic */ int a(f fVar, Object obj, Object obj2) {
        return fVar.getScore(obj2) - fVar.getScore(obj);
    }

    public static /* synthetic */ int b(p pVar) {
        return (pVar.i ? 2 : 0) + (!pVar.j ? 1 : 0);
    }

    public static /* synthetic */ int c(Context context, androidx.media3.common.a aVar, p pVar) {
        return pVar.p(context, aVar) ? 1 : 0;
    }

    public static /* synthetic */ int d(p pVar) {
        String str = pVar.a;
        return (str.startsWith("OMX.google") || str.startsWith("c2.android")) ? 1 : 0;
    }

    private static void e(String str, List<p> list) {
        if ("audio/raw".equals(str)) {
            A(list, new f() { // from class: u6.x
                @Override // u6.a0.f
                public final int getScore(Object obj) {
                    return a0.d((p) obj);
                }
            });
        }
        if (Build.VERSION.SDK_INT >= 32 || list.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(list.get(0).a)) {
            return;
        }
        list.add(list.remove(0));
    }

    public static MediaCodecInfo.CodecProfileLevel f(int i, int i2) {
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = i;
        codecProfileLevel.level = i2;
        return codecProfileLevel;
    }

    public static String g(androidx.media3.common.a aVar) {
        Pair<Integer, Integer> pairU;
        if ("audio/eac3-joc".equals(aVar.o)) {
            return "audio/eac3";
        }
        if ("video/dolby-vision".equals(aVar.o) && (pairU = h6.h.u(aVar)) != null) {
            int iIntValue = ((Integer) pairU.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                return "video/hevc";
            }
            if (iIntValue == 512) {
                return "video/avc";
            }
            if (iIntValue == 1024) {
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(aVar.o)) {
            return "video/hevc";
        }
        return null;
    }

    public static List<p> h(v vVar, androidx.media3.common.a aVar, boolean z, boolean z2) throws c {
        String strG = g(aVar);
        return strG == null ? v0.y() : vVar.getDecoderInfos(strG, z, z2);
    }

    private static String i(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("video/mv-hevc")) {
            if ("c2.qti.mvhevc.decoder".equals(str) || "c2.qti.mvhevc.decoder.secure".equals(str)) {
                return "video/x-mvhevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    public static p j(String str, boolean z, boolean z2) throws c {
        List<p> listK = k(str, z, z2);
        if (listK.isEmpty()) {
            return null;
        }
        return listK.get(0);
    }

    public static synchronized List<p> k(String str, boolean z, boolean z2) throws c {
        try {
            b bVar = new b(str, z, z2);
            HashMap<b, List<p>> map = a;
            List<p> list = map.get(bVar);
            if (list != null) {
                return list;
            }
            ArrayList<p> arrayListL = l(bVar, new e(z, z2, str.equals("video/mv-hevc")));
            if (z) {
                arrayListL.isEmpty();
            }
            e(str, arrayListL);
            v0 v0VarR = v0.r(arrayListL);
            map.put(bVar, v0VarR);
            return v0VarR;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0055  */
    private static ArrayList<p> l(b bVar, d dVar) throws c {
        String strI;
        String str;
        int i;
        d dVar2 = dVar;
        try {
            ArrayList<p> arrayList = new ArrayList<>();
            String str2 = bVar.a;
            int codecCount = dVar2.getCodecCount();
            boolean zSecureDecodersExplicit = dVar2.secureDecodersExplicit();
            int i2 = 0;
            while (i2 < codecCount) {
                MediaCodecInfo codecInfoAt = dVar2.getCodecInfoAt(i2);
                if (r(codecInfoAt)) {
                    i = i2;
                } else {
                    int i3 = i2;
                    String name = codecInfoAt.getName();
                    if (t(codecInfoAt, name, zSecureDecodersExplicit, str2) && (strI = i(codecInfoAt, name, str2)) != null) {
                        try {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(strI);
                            boolean zIsFeatureSupported = dVar2.isFeatureSupported("tunneled-playback", strI, capabilitiesForType);
                            boolean zIsFeatureRequired = dVar2.isFeatureRequired("tunneled-playback", strI, capabilitiesForType);
                            boolean z = bVar.c;
                            if ((z || !zIsFeatureRequired) && (!z || zIsFeatureSupported)) {
                                boolean zIsFeatureSupported2 = dVar2.isFeatureSupported("secure-playback", strI, capabilitiesForType);
                                boolean zIsFeatureRequired2 = dVar2.isFeatureRequired("secure-playback", strI, capabilitiesForType);
                                boolean z2 = bVar.b;
                                if ((z2 || !zIsFeatureRequired2) && (!z2 || zIsFeatureSupported2)) {
                                    try {
                                        boolean zU = u(codecInfoAt, str2);
                                        boolean zW = w(codecInfoAt, str2);
                                        boolean zY = y(codecInfoAt);
                                        try {
                                            if (zSecureDecodersExplicit) {
                                                if (bVar.b != zIsFeatureSupported2) {
                                                }
                                                str = strI;
                                                i = i3;
                                                arrayList.add(p.E(name, str2, str, capabilitiesForType, zU, zW, zY, false, false));
                                            }
                                            arrayList.add(p.E(name, str2, str, capabilitiesForType, zU, zW, zY, false, false));
                                        } catch (Exception e2) {
                                            e = e2;
                                            h6.t.c("MediaCodecUtil", "Failed to query codec " + name + " (" + str + ")");
                                            throw e;
                                        }
                                        if (zSecureDecodersExplicit || bVar.b) {
                                            str = strI;
                                            i = i3;
                                            if (!zSecureDecodersExplicit && zIsFeatureSupported2) {
                                                try {
                                                    try {
                                                        arrayList.add(p.E(name + ".secure", str2, str, capabilitiesForType, zU, zW, zY, false, true));
                                                        return arrayList;
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        name = name;
                                                        h6.t.c("MediaCodecUtil", "Failed to query codec " + name + " (" + str + ")");
                                                        throw e;
                                                    }
                                                } catch (Exception e4) {
                                                    e = e4;
                                                }
                                            }
                                        }
                                        str = strI;
                                        i = i3;
                                    } catch (Exception e5) {
                                        e = e5;
                                        str = strI;
                                    }
                                } else {
                                    i = i3;
                                }
                            } else {
                                i = i3;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            str = strI;
                        }
                    } else {
                        i = i3;
                    }
                }
                i2 = i + 1;
                dVar2 = dVar;
            }
            return arrayList;
        } catch (Exception e11) {
            throw new c(e11);
        }
    }

    public static List<p> m(v vVar, androidx.media3.common.a aVar, boolean z, boolean z2) throws c {
        List<p> decoderInfos = vVar.getDecoderInfos(aVar.o, z, z2);
        return v0.m().k(decoderInfos).k(h(vVar, aVar, z, z2)).m();
    }

    public static List<p> n(final Context context, List<p> list, final androidx.media3.common.a aVar) {
        ArrayList arrayList = new ArrayList(list);
        A(arrayList, new f() { // from class: u6.w
            @Override // u6.a0.f
            public final int getScore(Object obj) {
                return a0.c(context, aVar, (p) obj);
            }
        });
        return arrayList;
    }

    public static List<p> o(List<p> list) {
        ArrayList arrayList = new ArrayList(list);
        A(arrayList, new f() { // from class: u6.y
            @Override // u6.a0.f
            public final int getScore(Object obj) {
                return a0.b((p) obj);
            }
        });
        return v0.r(arrayList);
    }

    public static p p() throws c {
        return j("audio/raw", false, false);
    }

    public static Pair<Integer, Integer> q(androidx.media3.common.a aVar) {
        String strH = i6.g.h(aVar.r);
        if (strH == null) {
            return null;
        }
        return h6.h.x(strH, q0.s1(strH.trim(), "\\."), aVar.E);
    }

    private static boolean r(MediaCodecInfo mediaCodecInfo) {
        return s(mediaCodecInfo);
    }

    private static boolean s(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    private static boolean t(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder()) {
            return false;
        }
        return z || !str.endsWith(".secure");
    }

    private static boolean u(MediaCodecInfo mediaCodecInfo, String str) {
        return v(mediaCodecInfo);
    }

    private static boolean v(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    private static boolean w(MediaCodecInfo mediaCodecInfo, String str) {
        return x(mediaCodecInfo);
    }

    private static boolean x(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    private static boolean y(MediaCodecInfo mediaCodecInfo) {
        return z(mediaCodecInfo);
    }

    private static boolean z(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }
}
