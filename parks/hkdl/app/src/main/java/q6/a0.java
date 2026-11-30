package q6;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.google.common.collect.j0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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
        boolean a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        MediaCodecInfo b(int i);

        boolean c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        int d();

        boolean e();
    }

    private static final class e implements d {
        private final int a;
        private MediaCodecInfo[] b;

        public e(boolean z, boolean z2, boolean z3) {
            this.a = (z || z2 || z3) ? 1 : 0;
        }

        private void f() {
            if (this.b == null) {
                this.b = new MediaCodecList(this.a).getCodecInfos();
            }
        }

        @Override // q6.a0.d
        public boolean a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // q6.a0.d
        public MediaCodecInfo b(int i) {
            f();
            return this.b[i];
        }

        @Override // q6.a0.d
        public boolean c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // q6.a0.d
        public int d() {
            f();
            return this.b.length;
        }

        @Override // q6.a0.d
        public boolean e() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface f<T> {
        int a(T t);
    }

    private static <T> void A(List<T> list, final f<T> fVar) {
        Collections.sort(list, new Comparator() { // from class: q6.z
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return a0.a(fVar, obj, obj2);
            }
        });
    }

    public static /* synthetic */ int a(f fVar, Object obj, Object obj2) {
        return fVar.a(obj2) - fVar.a(obj);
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
            A(list, new f() { // from class: q6.x
                @Override // q6.a0.f
                public final int a(Object obj) {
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
        Pair pairU;
        if ("audio/eac3-joc".equals(aVar.o)) {
            return "audio/eac3";
        }
        if ("video/dolby-vision".equals(aVar.o) && (pairU = z5.j.u(aVar)) != null) {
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
        return strG == null ? j0.w() : vVar.getDecoderInfos(strG, z, z2);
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
            j0 j0VarQ = j0.q(arrayListL);
            map.put(bVar, j0VarQ);
            return j0VarQ;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    private static ArrayList<p> l(b bVar, d dVar) throws c {
        String strI;
        String str;
        int i;
        d dVar2 = dVar;
        try {
            ArrayList<p> arrayList = new ArrayList<>();
            String str2 = bVar.a;
            int iD = dVar2.d();
            boolean zE = dVar2.e();
            int i2 = 0;
            while (i2 < iD) {
                MediaCodecInfo mediaCodecInfoB = dVar2.b(i2);
                if (r(mediaCodecInfoB)) {
                    i = i2;
                } else {
                    int i3 = i2;
                    String name = mediaCodecInfoB.getName();
                    if (t(mediaCodecInfoB, name, zE, str2) && (strI = i(mediaCodecInfoB, name, str2)) != null) {
                        try {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoB.getCapabilitiesForType(strI);
                            boolean zC = dVar2.c("tunneled-playback", strI, capabilitiesForType);
                            boolean zA = dVar2.a("tunneled-playback", strI, capabilitiesForType);
                            boolean z = bVar.c;
                            if ((z || !zA) && (!z || zC)) {
                                boolean zC2 = dVar2.c("secure-playback", strI, capabilitiesForType);
                                boolean zA2 = dVar2.a("secure-playback", strI, capabilitiesForType);
                                boolean z2 = bVar.b;
                                if ((z2 || !zA2) && (!z2 || zC2)) {
                                    try {
                                        boolean zU = u(mediaCodecInfoB, str2);
                                        boolean zW = w(mediaCodecInfoB, str2);
                                        boolean zY = y(mediaCodecInfoB);
                                        try {
                                            if (zE) {
                                                if (bVar.b != zC2) {
                                                }
                                                str = strI;
                                                i = i3;
                                                arrayList.add(p.E(name, str2, str, capabilitiesForType, zU, zW, zY, false, false));
                                            }
                                            arrayList.add(p.E(name, str2, str, capabilitiesForType, zU, zW, zY, false, false));
                                        } catch (Exception e2) {
                                            e = e2;
                                            z5.v.c("MediaCodecUtil", "Failed to query codec " + name + " (" + str + ")");
                                            throw e;
                                        }
                                        if (zE || bVar.b) {
                                            str = strI;
                                            i = i3;
                                            if (!zE && zC2) {
                                                try {
                                                    try {
                                                        arrayList.add(p.E(name + ".secure", str2, str, capabilitiesForType, zU, zW, zY, false, true));
                                                        return arrayList;
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        name = name;
                                                        z5.v.c("MediaCodecUtil", "Failed to query codec " + name + " (" + str + ")");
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
                        } catch (Exception e6) {
                            e = e6;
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
        } catch (Exception e10) {
            throw new c(e10);
        }
    }

    public static List<p> m(v vVar, androidx.media3.common.a aVar, boolean z, boolean z2) throws c {
        List<p> decoderInfos = vVar.getDecoderInfos(aVar.o, z, z2);
        return j0.m().k(decoderInfos).k(h(vVar, aVar, z, z2)).m();
    }

    public static List<p> n(final Context context, List<p> list, final androidx.media3.common.a aVar) {
        ArrayList arrayList = new ArrayList(list);
        A(arrayList, new f() { // from class: q6.w
            @Override // q6.a0.f
            public final int a(Object obj) {
                return a0.c(context, aVar, (p) obj);
            }
        });
        return arrayList;
    }

    public static List<p> o(List<p> list) {
        ArrayList arrayList = new ArrayList(list);
        A(arrayList, new f() { // from class: q6.y
            @Override // q6.a0.f
            public final int a(Object obj) {
                return a0.b((p) obj);
            }
        });
        return j0.q(arrayList);
    }

    public static p p() throws c {
        return j("audio/raw", false, false);
    }

    public static Pair<Integer, Integer> q(androidx.media3.common.a aVar) {
        String strH = a6.g.h(aVar.r);
        if (strH == null) {
            return null;
        }
        return z5.j.x(strH, t0.v1(strH.trim(), "\\."), aVar.E);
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
