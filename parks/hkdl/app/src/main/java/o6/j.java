package o6;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.media3.common.DrmInitData;
import androidx.media3.exoplayer.upstream.o;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.google.common.base.p;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import x5.u;
import x5.v;
import x5.w;
import y7.s;
import z5.q0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class j implements o.a<i> {
    private final h a;
    private final f b;
    private static final Pattern c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
    private static final Pattern d = Pattern.compile("VIDEO=\"((?:.|\f)+?)\"");
    private static final Pattern e = Pattern.compile("AUDIO=\"((?:.|\f)+?)\"");
    private static final Pattern f = Pattern.compile("SUBTITLES=\"((?:.|\f)+?)\"");
    private static final Pattern g = Pattern.compile("CLOSED-CAPTIONS=\"((?:.|\f)+?)\"");
    private static final Pattern h = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");
    private static final Pattern i = Pattern.compile("CHANNELS=\"((?:.|\f)+?)\"");
    private static final Pattern j = Pattern.compile("VIDEO-RANGE=(SDR|PQ|HLG)");
    private static final Pattern k = Pattern.compile("CODECS=\"((?:.|\f)+?)\"");
    private static final Pattern l = Pattern.compile("SUPPLEMENTAL-CODECS=\"((?:.|\f)+?)\"");
    private static final Pattern m = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
    private static final Pattern n = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");
    private static final Pattern o = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
    private static final Pattern p = Pattern.compile("DURATION=([\\d\\.]+)\\b");
    private static final Pattern q = Pattern.compile("[:,]DURATION=([\\d\\.]+)\\b");
    private static final Pattern r = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");
    private static final Pattern s = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    private static final Pattern t = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
    private static final Pattern u = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");
    private static final Pattern v = b("CAN-SKIP-DATERANGES");
    private static final Pattern w = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");
    private static final Pattern x = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");
    private static final Pattern y = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");
    private static final Pattern z = b("CAN-BLOCK-RELOAD");
    private static final Pattern A = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
    private static final Pattern B = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
    private static final Pattern C = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");
    private static final Pattern D = Pattern.compile("LAST-MSN=(\\d+)\\b");
    private static final Pattern E = Pattern.compile("LAST-PART=(\\d+)\\b");
    private static final Pattern F = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
    private static final Pattern G = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    private static final Pattern H = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    private static final Pattern I = Pattern.compile("BYTERANGE-START=(\\d+)\\b");
    private static final Pattern J = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");
    private static final Pattern K = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");
    private static final Pattern L = Pattern.compile("KEYFORMAT=\"((?:.|\f)+?)\"");
    private static final Pattern M = Pattern.compile("KEYFORMATVERSIONS=\"((?:.|\f)+?)\"");
    private static final Pattern N = Pattern.compile("URI=\"((?:.|\f)+?)\"");
    private static final Pattern O = Pattern.compile("IV=([^,.*]+)");
    private static final Pattern P = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    private static final Pattern Q = Pattern.compile("TYPE=(PART|MAP)");
    private static final Pattern R = Pattern.compile("LANGUAGE=\"((?:.|\f)+?)\"");
    private static final Pattern S = Pattern.compile("NAME=\"((?:.|\f)+?)\"");
    private static final Pattern T = Pattern.compile("GROUP-ID=\"((?:.|\f)+?)\"");
    private static final Pattern U = Pattern.compile("CHARACTERISTICS=\"((?:.|\f)+?)\"");
    private static final Pattern V = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    private static final Pattern W = b("AUTOSELECT");
    private static final Pattern X = b("DEFAULT");
    private static final Pattern Y = b("FORCED");
    private static final Pattern Z = b("INDEPENDENT");
    private static final Pattern a0 = b("GAP");
    private static final Pattern b0 = b("PRECISE");
    private static final Pattern c0 = Pattern.compile("VALUE=\"((?:.|\f)+?)\"");
    private static final Pattern d0 = Pattern.compile("IMPORT=\"((?:.|\f)+?)\"");
    private static final Pattern e0 = Pattern.compile("[:,]ID=\"((?:.|\f)+?)\"");
    private static final Pattern f0 = Pattern.compile("CLASS=\"((?:.|\f)+?)\"");
    private static final Pattern g0 = Pattern.compile("START-DATE=\"((?:.|\f)+?)\"");
    private static final Pattern h0 = Pattern.compile("CUE=\"((?:.|\f)+?)\"");
    private static final Pattern i0 = Pattern.compile("END-DATE=\"((?:.|\f)+?)\"");
    private static final Pattern j0 = Pattern.compile("PLANNED-DURATION=([\\d\\.]+)\\b");
    private static final Pattern k0 = b("END-ON-NEXT");
    private static final Pattern l0 = Pattern.compile("X-ASSET-URI=\"((?:.|\f)+?)\"");
    private static final Pattern m0 = Pattern.compile("X-ASSET-LIST=\"((?:.|\f)+?)\"");
    private static final Pattern n0 = Pattern.compile("X-RESUME-OFFSET=(-?[\\d\\.]+)\\b");
    private static final Pattern B0 = Pattern.compile("X-PLAYOUT-LIMIT=([\\d\\.]+)\\b");
    private static final Pattern C0 = Pattern.compile("X-SNAP=\"((?:.|\f)+?)\"");
    private static final Pattern D0 = Pattern.compile("X-RESTRICT=\"((?:.|\f)+?)\"");
    private static final Pattern E0 = Pattern.compile("X-CONTENT-MAY-VARY=\"((?:.|\f)+?)\"");
    private static final Pattern F0 = Pattern.compile("X-TIMELINE-OCCUPIES=\"((?:.|\f)+?)\"");
    private static final Pattern G0 = Pattern.compile("X-TIMELINE-STYLE=\"((?:.|\f)+?)\"");
    private static final Pattern H0 = Pattern.compile("X-SKIP-CONTROL-OFFSET=([\\d\\.]+)\\b");
    private static final Pattern I0 = Pattern.compile("X-SKIP-CONTROL-DURATION=([\\d\\.]+)\\b");
    private static final Pattern J0 = Pattern.compile("X-SKIP-CONTROL-LABEL-ID=\"((?:.|\f)+?)\"");
    private static final Pattern K0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");
    private static final Pattern L0 = Pattern.compile("\\b(X-[A-Z0-9-]+)=");

    public static final class a extends IOException {
    }

    private static class b {
        private final BufferedReader a;
        private final Queue<String> b;
        private String c;

        public b(Queue<String> queue, BufferedReader bufferedReader) {
            this.b = queue;
            this.a = bufferedReader;
        }

        public boolean a() throws IOException {
            String strTrim;
            if (this.c != null) {
                return true;
            }
            if (!this.b.isEmpty()) {
                this.c = (String) p.s(this.b.poll());
                return true;
            }
            do {
                String line = this.a.readLine();
                this.c = line;
                if (line == null) {
                    return false;
                }
                strTrim = line.trim();
                this.c = strTrim;
            } while (strTrim.isEmpty());
            return true;
        }

        public String b() throws IOException {
            if (!a()) {
                throw new NoSuchElementException();
            }
            String str = this.c;
            this.c = null;
            return str;
        }
    }

    public j() {
        this(h.n, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static String A(String str, Pattern pattern, Map<String, String> map) throws w {
        String strW = w(str, pattern, map);
        if (strW != null) {
            return strW;
        }
        throw w.c("Couldn't match " + pattern.pattern() + " in " + str, (Throwable) null);
    }

    private static long B(String str, Pattern pattern) throws w {
        return new BigDecimal(A(str, pattern, Collections.EMPTY_MAP)).multiply(new BigDecimal(1000000L)).longValue();
    }

    private static String C(String str, Map<String, String> map) {
        Matcher matcher = K0.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (map.containsKey(strGroup)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(map.get(strGroup)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    private static int D(BufferedReader bufferedReader, boolean z2, int i2) throws IOException {
        while (i2 != -1 && Character.isWhitespace(i2) && (z2 || !t0.L0(i2))) {
            i2 = bufferedReader.read();
        }
        return i2;
    }

    private static boolean a(BufferedReader bufferedReader) throws IOException {
        int i2 = bufferedReader.read();
        if (i2 == 239) {
            if (bufferedReader.read() != 187 || bufferedReader.read() != 191) {
                return false;
            }
            i2 = bufferedReader.read();
        }
        int iD = D(bufferedReader, true, i2);
        for (int i3 = 0; i3 < 7; i3++) {
            if (iD != "#EXTM3U".charAt(i3)) {
                return false;
            }
            iD = bufferedReader.read();
        }
        return t0.L0(D(bufferedReader, false, iD));
    }

    private static Pattern b(String str) {
        return Pattern.compile(str + "=(NO|YES)");
    }

    private static DrmInitData c(String str, DrmInitData.SchemeData[] schemeDataArr) {
        DrmInitData.SchemeData[] schemeDataArr2 = new DrmInitData.SchemeData[schemeDataArr.length];
        for (int i2 = 0; i2 < schemeDataArr.length; i2++) {
            schemeDataArr2[i2] = schemeDataArr[i2].b((byte[]) null);
        }
        return new DrmInitData(str, schemeDataArr2);
    }

    private static String d(long j2, String str, String str2) {
        if (str == null) {
            return null;
        }
        return str2 != null ? str2 : Long.toHexString(j2);
    }

    private static h.b e(ArrayList<h.b> arrayList, String str) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            h.b bVar = arrayList.get(i2);
            if (str.equals(bVar.d)) {
                return bVar;
            }
        }
        return null;
    }

    private static h.b f(ArrayList<h.b> arrayList, String str) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            h.b bVar = arrayList.get(i2);
            if (str.equals(bVar.e)) {
                return bVar;
            }
        }
        return null;
    }

    private static h.b g(ArrayList<h.b> arrayList, String str) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            h.b bVar = arrayList.get(i2);
            if (str.equals(bVar.c)) {
                return bVar;
            }
        }
        return null;
    }

    private static boolean h(String str, String str2, String str3, String str4) {
        if (!v.p(str2, str3)) {
            return false;
        }
        if (str3 == null) {
            return true;
        }
        if (str == null || str4 == null) {
            return false;
        }
        return (!str.equals("PQ") || str4.equals("db1p")) && (!str.equals("SDR") || str4.equals("db2g")) && (!str.equals("HLG") || str4.startsWith("db4"));
    }

    private static f.b j(String str, String str2, Map<String, String> map) throws w {
        String str3 = str2 + "=";
        int iIndexOf = str.indexOf(str3) + str3.length();
        String strSubstring = str.substring(iIndexOf, (str.length() == iIndexOf + 1 ? 1 : 2) + iIndexOf);
        if (strSubstring.startsWith("\"")) {
            return new f.b(str2, A(str, Pattern.compile(str2 + "=\"((?:.|\f)+?)\""), map), 0);
        }
        if (strSubstring.equals("0x") || strSubstring.equals("0X")) {
            return new f.b(str2, A(str, Pattern.compile(str2 + "=(0[xX][A-F0-9]+)"), map), 1);
        }
        return new f.b(str2, k(str, Pattern.compile(str2 + "=([\\d\\.]+)\\b")));
    }

    private static double k(String str, Pattern pattern) throws w {
        return Double.parseDouble(A(str, pattern, Collections.EMPTY_MAP));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static DrmInitData.SchemeData l(String str, String str2, Map<String, String> map) throws w {
        String strV = v(str, M, "1", map);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String strA = A(str, N, map);
            return new DrmInitData.SchemeData(x5.f.d, "video/mp4", Base64.decode(strA.substring(strA.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            return new DrmInitData.SchemeData(x5.f.d, "hls", t0.x0(str));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(strV)) {
            return null;
        }
        String strA2 = A(str, N, map);
        byte[] bArrDecode = Base64.decode(strA2.substring(strA2.indexOf(44)), 0);
        UUID uuid = x5.f.e;
        return new DrmInitData.SchemeData(uuid, "video/mp4", s.a(uuid, bArrDecode));
    }

    private static String m(String str) {
        return ("SAMPLE-AES-CENC".equals(str) || "SAMPLE-AES-CTR".equals(str)) ? "cenc" : "cbcs";
    }

    private static int n(String str, Pattern pattern) throws w {
        return Integer.parseInt(A(str, pattern, Collections.EMPTY_MAP));
    }

    private static long o(String str, Pattern pattern) throws w {
        return Long.parseLong(A(str, pattern, Collections.EMPTY_MAP));
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 31001. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    private static o6.f p(o6.h r96, o6.f r97, o6.j.b r98, java.lang.String r99) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 3100
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o6.j.p(o6.h, o6.f, o6.j$b, java.lang.String):o6.f");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:168:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0152 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0155  */
    /* JADX WARN: Code duplicated, block: B:47:0x015c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0170  */
    /* JADX WARN: Code duplicated, block: B:51:0x0179  */
    /* JADX WARN: Code duplicated, block: B:56:0x0195  */
    /* JADX WARN: Code duplicated, block: B:58:0x019c  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:67:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:69:0x01da  */
    /* JADX WARN: Code duplicated, block: B:72:0x022c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0366  */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x015c, please report this as an issue */
    private static h q(b bVar, String str) throws w, IOException {
        ArrayList arrayList;
        String strG;
        ArrayList arrayList2;
        int i2;
        String str2;
        String strG2;
        int i3;
        String str3;
        String str4;
        String strT;
        String strW;
        int i4;
        int i5;
        String strW2;
        float f2;
        Uri uriG;
        Uri uri;
        ArrayList arrayList3;
        int i10;
        int i11;
        int i12;
        String strU;
        String str5 = str;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            ArrayList arrayList12 = arrayList8;
            if (!bVar.a()) {
                ArrayList arrayList13 = arrayList9;
                ArrayList arrayList14 = arrayList5;
                ArrayList arrayList15 = arrayList6;
                ArrayList arrayList16 = arrayList7;
                ArrayList arrayList17 = arrayList11;
                ArrayList arrayList18 = arrayList10;
                boolean z4 = z3;
                ArrayList arrayList19 = new ArrayList();
                HashSet hashSet = new HashSet();
                for (int i13 = 0; i13 < arrayList4.size(); i13++) {
                    h.b bVar2 = (h.b) arrayList4.get(i13);
                    if (hashSet.add(bVar2.a)) {
                        p.y(bVar2.b.l == null);
                        arrayList19.add(bVar2.a(bVar2.b.b().r0(new u(new u.a[]{new m6.i(null, null, (List) p.s((ArrayList) map.get(bVar2.a)))})).P()));
                    }
                }
                ArrayList arrayList20 = null;
                androidx.media3.common.a aVarP = null;
                int i14 = 0;
                while (i14 < arrayList13.size()) {
                    ArrayList arrayList21 = arrayList13;
                    String str6 = (String) arrayList21.get(i14);
                    String strA = A(str6, T, map2);
                    String strA2 = A(str6, S, map2);
                    androidx.media3.common.a.b bVar3 = new androidx.media3.common.a.b();
                    StringBuilder sb = new StringBuilder();
                    sb.append(strA);
                    ArrayList arrayList22 = arrayList20;
                    sb.append(":");
                    sb.append(strA2);
                    androidx.media3.common.a.b bVarN0 = bVar3.j0(sb.toString()).l0(strA2).W("application/x-mpegURL").A0(y(str6)).w0(x(str6, map2)).n0(w(str6, R, map2));
                    String strW3 = w(str6, N, map2);
                    Uri uriG2 = strW3 == null ? null : q0.g(str5, strW3);
                    ArrayList arrayList23 = arrayList19;
                    u uVar = new u(new u.a[]{new m6.i(strA, strA2, Collections.EMPTY_LIST)});
                    String strA3 = A(str6, P, map2);
                    strA3.getClass();
                    switch (strA3) {
                        case "SUBTITLES":
                            arrayList = arrayList15;
                            h.b bVarF = f(arrayList4, strA);
                            if (bVarF != null) {
                                String strT2 = t0.T(bVarF.b.k, 3);
                                bVarN0.U(strT2);
                                strG = v.g(strT2);
                            } else {
                                strG = null;
                            }
                            if (strG == null) {
                                strG = "text/vtt";
                            }
                            bVarN0.y0(strG).r0(uVar);
                            if (uriG2 != null) {
                                arrayList2 = arrayList16;
                                arrayList2.add(new h.a(uriG2, bVarN0.P(), strA, strA2));
                            } else {
                                arrayList2 = arrayList16;
                                z5.v.h("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                            }
                            arrayList20 = arrayList22;
                            break;
                        case "CLOSED-CAPTIONS":
                            arrayList = arrayList15;
                            String strA4 = A(str6, V, map2);
                            if (strA4.startsWith("CC")) {
                                i2 = Integer.parseInt(strA4.substring(2));
                                str2 = "application/cea-608";
                            } else {
                                i2 = Integer.parseInt(strA4.substring(7));
                                str2 = "application/cea-708";
                            }
                            ArrayList arrayList24 = arrayList22 == null ? new ArrayList() : arrayList22;
                            bVarN0.y0(str2).Q(i2);
                            arrayList24.add(bVarN0.P());
                            arrayList20 = arrayList24;
                            arrayList2 = arrayList16;
                            break;
                        case "AUDIO":
                            arrayList14 = arrayList14;
                            h.b bVarE = e(arrayList4, strA);
                            if (bVarE != null) {
                                String strT3 = t0.T(bVarE.b.k, 1);
                                bVarN0.U(strT3);
                                strG2 = v.g(strT3);
                            } else {
                                strG2 = null;
                            }
                            String strW4 = w(str6, i, map2);
                            if (strW4 != null) {
                                bVarN0.T(Integer.parseInt(t0.w1(strW4, "/")[0]));
                                if ("audio/eac3".equals(strG2) && strW4.endsWith("/JOC")) {
                                    bVarN0.U("ec+3");
                                    strG2 = "audio/eac3-joc";
                                }
                            }
                            bVarN0.y0(strG2);
                            if (uriG2 != null) {
                                bVarN0.r0(uVar);
                                arrayList = arrayList15;
                                arrayList.add(new h.a(uriG2, bVarN0.P(), strA, strA2));
                            } else {
                                arrayList = arrayList15;
                                if (bVarE != null) {
                                    aVarP = bVarN0.P();
                                }
                            }
                            arrayList2 = arrayList16;
                            arrayList20 = arrayList22;
                            break;
                        case "VIDEO":
                            h.b bVarG = g(arrayList4, strA);
                            if (bVarG != null) {
                                androidx.media3.common.a aVar = bVarG.b;
                                String strT4 = t0.T(aVar.k, 2);
                                bVarN0.U(strT4).y0(v.g(strT4)).F0(aVar.v).h0(aVar.w).f0(aVar.z);
                            }
                            if (uriG2 != null) {
                                bVarN0.r0(uVar);
                                arrayList14.add(new h.a(uriG2, bVarN0.P(), strA, strA2));
                                break;
                            }
                        default:
                            arrayList2 = arrayList16;
                            arrayList = arrayList15;
                            arrayList20 = arrayList22;
                            break;
                    }
                    i14++;
                    str5 = str;
                    arrayList15 = arrayList;
                    arrayList13 = arrayList21;
                    arrayList16 = arrayList2;
                    arrayList19 = arrayList23;
                }
                return new h(str, arrayList17, arrayList19, arrayList14, arrayList15, arrayList16, arrayList12, aVarP, z2 ? Collections.EMPTY_LIST : arrayList20, z4, map2, arrayList18);
            }
            String strB = bVar.b();
            if (strB.startsWith("#EXT")) {
                arrayList11.add(strB);
            }
            boolean zStartsWith = strB.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            if (strB.startsWith("#EXT-X-DEFINE")) {
                map2.put(A(strB, S, map2), A(strB, c0, map2));
            } else {
                if (strB.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                    arrayList9 = arrayList9;
                    arrayList5 = arrayList5;
                    z3 = true;
                } else if (strB.startsWith("#EXT-X-MEDIA")) {
                    arrayList9.add(strB);
                } else if (strB.startsWith("#EXT-X-SESSION-KEY")) {
                    DrmInitData.SchemeData schemeDataL = l(strB, v(strB, L, "identity", map2), map2);
                    if (schemeDataL != null) {
                        arrayList10.add(new DrmInitData(m(A(strB, K, map2)), new DrmInitData.SchemeData[]{schemeDataL}));
                    }
                } else if (strB.startsWith("#EXT-X-STREAM-INF") || zStartsWith) {
                    boolean zContains = z2 | strB.contains("CLOSED-CAPTIONS=NONE");
                    int i15 = zStartsWith ? 16384 : 0;
                    int iN = n(strB, h);
                    int iT = t(strB, c, -1);
                    String strW5 = w(strB, j, map2);
                    boolean z5 = z3;
                    String strW6 = w(strB, k, map2);
                    String strW7 = w(strB, l, map2);
                    if (strW7 != null) {
                        String[] strArrV1 = t0.v1(t0.w1(strW7, ",")[0], "/");
                        String str7 = strArrV1[0];
                        if (strArrV1.length > 1) {
                            str4 = strArrV1[1];
                            arrayList9 = arrayList9;
                            arrayList5 = arrayList5;
                            str3 = str7;
                            i3 = 2;
                        } else {
                            str3 = str7;
                            i3 = 2;
                        }
                        strT = t0.T(strW6, i3);
                        if (h(strW5, strT, str3, str4)) {
                            if (str3 == null) {
                                str3 = strT;
                            }
                            strU = t0.U(strW6, i3);
                            if (strU != null) {
                                strW6 = str3 + "," + strU;
                            } else {
                                strW6 = str3;
                            }
                        }
                        strW = w(strB, m, map2);
                        if (strW != null) {
                            String[] strArrV2 = t0.v1(strW, "x");
                            i10 = Integer.parseInt(strArrV2[0]);
                            i11 = Integer.parseInt(strArrV2[1]);
                            if (i10 > 0 || i11 <= 0) {
                                i11 = -1;
                                i12 = -1;
                            } else {
                                i12 = i10;
                            }
                            i5 = i11;
                            i4 = i12;
                        } else {
                            i4 = -1;
                            i5 = -1;
                        }
                        strW2 = w(strB, n, map2);
                        if (strW2 != null) {
                            f2 = Float.parseFloat(strW2);
                        } else {
                            f2 = -1.0f;
                        }
                        String strW8 = w(strB, d, map2);
                        String strW9 = w(strB, e, map2);
                        String strW10 = w(strB, f, map2);
                        String strW11 = w(strB, g, map2);
                        if (zStartsWith) {
                            uriG = q0.g(str5, A(strB, N, map2));
                        } else {
                            if (bVar.a()) {
                                throw w.c("#EXT-X-STREAM-INF must be followed by another line", (Throwable) null);
                            }
                            uriG = q0.g(str5, C(bVar.b(), map2));
                        }
                        uri = uriG;
                        arrayList4.add(new h.b(uri, new androidx.media3.common.a.b().i0(arrayList4.size()).W("application/x-mpegURL").U(strW6).S(iT).t0(iN).F0(i4).h0(i5).f0(f2).w0(i15).P(), strW8, strW9, strW10, strW11));
                        arrayList3 = (ArrayList) map.get(uri);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            map.put(uri, arrayList3);
                        }
                        arrayList3.add(new m6.i.a(iT, iN, strW8, strW9, strW10, strW11));
                        z2 = zContains;
                        z3 = z5;
                    } else {
                        i3 = 2;
                        str3 = null;
                    }
                    str4 = null;
                    strT = t0.T(strW6, i3);
                    if (h(strW5, strT, str3, str4)) {
                        if (str3 == null) {
                            str3 = strT;
                        }
                        strU = t0.U(strW6, i3);
                        if (strU != null) {
                            strW6 = str3 + "," + strU;
                        } else {
                            strW6 = str3;
                        }
                    }
                    strW = w(strB, m, map2);
                    if (strW != null) {
                        String[] strArrV3 = t0.v1(strW, "x");
                        i10 = Integer.parseInt(strArrV3[0]);
                        i11 = Integer.parseInt(strArrV3[1]);
                        if (i10 > 0) {
                            i11 = -1;
                            i12 = -1;
                        } else {
                            i11 = -1;
                            i12 = -1;
                        }
                        i5 = i11;
                        i4 = i12;
                    } else {
                        i4 = -1;
                        i5 = -1;
                    }
                    strW2 = w(strB, n, map2);
                    if (strW2 != null) {
                        f2 = Float.parseFloat(strW2);
                    } else {
                        f2 = -1.0f;
                    }
                    String strW12 = w(strB, d, map2);
                    String strW13 = w(strB, e, map2);
                    String strW14 = w(strB, f, map2);
                    String strW15 = w(strB, g, map2);
                    if (zStartsWith) {
                        uriG = q0.g(str5, A(strB, N, map2));
                    } else {
                        if (bVar.a()) {
                            throw w.c("#EXT-X-STREAM-INF must be followed by another line", (Throwable) null);
                        }
                        uriG = q0.g(str5, C(bVar.b(), map2));
                    }
                    uri = uriG;
                    arrayList4.add(new h.b(uri, new androidx.media3.common.a.b().i0(arrayList4.size()).W("application/x-mpegURL").U(strW6).S(iT).t0(iN).F0(i4).h0(i5).f0(f2).w0(i15).P(), strW12, strW13, strW14, strW15));
                    arrayList3 = (ArrayList) map.get(uri);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        map.put(uri, arrayList3);
                    }
                    arrayList3.add(new m6.i.a(iT, iN, strW12, strW13, strW14, strW15));
                    z2 = zContains;
                    z3 = z5;
                }
                arrayList8 = arrayList12;
                arrayList11 = arrayList11;
                arrayList10 = arrayList10;
                arrayList7 = arrayList7;
                arrayList6 = arrayList6;
                arrayList5 = arrayList5;
                arrayList9 = arrayList9;
            }
            arrayList9 = arrayList9;
            arrayList5 = arrayList5;
            arrayList8 = arrayList12;
            arrayList11 = arrayList11;
            arrayList10 = arrayList10;
            arrayList7 = arrayList7;
            arrayList6 = arrayList6;
            arrayList5 = arrayList5;
            arrayList9 = arrayList9;
        }
    }

    private static boolean r(String str, Pattern pattern, boolean z2) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? "YES".equals(matcher.group(1)) : z2;
    }

    private static double s(String str, Pattern pattern, double d2) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Double.parseDouble((String) p.s(matcher.group(1))) : d2;
    }

    private static int t(String str, Pattern pattern, int i2) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Integer.parseInt((String) p.s(matcher.group(1))) : i2;
    }

    private static long u(String str, Pattern pattern, long j2) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Long.parseLong((String) p.s(matcher.group(1))) : j2;
    }

    private static String v(String str, Pattern pattern, String str2, Map<String, String> map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = (String) p.s(matcher.group(1));
        }
        return (map.isEmpty() || str2 == null) ? str2 : C(str2, map);
    }

    private static String w(String str, Pattern pattern, Map<String, String> map) {
        return v(str, pattern, null, map);
    }

    private static int x(String str, Map<String, String> map) {
        String strW = w(str, U, map);
        if (TextUtils.isEmpty(strW)) {
            return 0;
        }
        String[] strArrV1 = t0.v1(strW, ",");
        int i2 = t0.r(strArrV1, "public.accessibility.describes-video") ? 512 : 0;
        if (t0.r(strArrV1, "public.accessibility.transcribes-spoken-dialog")) {
            i2 |= 4096;
        }
        if (t0.r(strArrV1, "public.accessibility.describes-music-and-sound")) {
            i2 |= BmLocated.HALF_TOP;
        }
        return t0.r(strArrV1, "public.easy-to-read") ? i2 | BmLocated.HALF_RIGHT : i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    private static int y(String str) {
        boolean zR = r(str, X, false);
        ?? r0 = zR;
        if (r(str, Y, false)) {
            r0 = (zR ? 1 : 0) | 2;
        }
        return r(str, W, false) ? r0 | 4 : r0;
    }

    private static f.h z(String str) {
        double dS = s(str, u, -9.223372036854776E18d);
        long j2 = dS == -9.223372036854776E18d ? -9223372036854775807L : (long) (dS * 1000000.0d);
        boolean zR = r(str, v, false);
        double dS2 = s(str, x, -9.223372036854776E18d);
        long j3 = dS2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dS2 * 1000000.0d);
        double dS3 = s(str, y, -9.223372036854776E18d);
        return new f.h(j2, zR, j3, dS3 != -9.223372036854776E18d ? (long) (dS3 * 1000000.0d) : -9223372036854775807L, r(str, z, false));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // androidx.media3.exoplayer.upstream.o.a
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public i parse(Uri uri, InputStream inputStream) throws w, IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (!a(bufferedReader)) {
                throw w.c("Input does not start with the #EXTM3U header.", (Throwable) null);
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    t0.m(bufferedReader);
                    throw w.c("Failed to parse the playlist, could not identify any tags.", (Throwable) null);
                }
                String strTrim = line.trim();
                if (!strTrim.isEmpty()) {
                    if (strTrim.startsWith("#EXT-X-STREAM-INF")) {
                        arrayDeque.add(strTrim);
                        h hVarQ = q(new b(arrayDeque, bufferedReader), uri.toString());
                        t0.m(bufferedReader);
                        return hVarQ;
                    }
                    if (!strTrim.startsWith("#EXT-X-TARGETDURATION") && !strTrim.startsWith("#EXT-X-MEDIA-SEQUENCE") && !strTrim.startsWith("#EXTINF") && !strTrim.startsWith("#EXT-X-KEY") && !strTrim.startsWith("#EXT-X-BYTERANGE") && !strTrim.equals("#EXT-X-DISCONTINUITY") && !strTrim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") && !strTrim.equals("#EXT-X-ENDLIST")) {
                        arrayDeque.add(strTrim);
                    }
                    arrayDeque.add(strTrim);
                    f fVarP = p(this.a, this.b, new b(arrayDeque, bufferedReader), uri.toString());
                    t0.m(bufferedReader);
                    return fVarP;
                }
            }
        } catch (Throwable th2) {
            t0.m(bufferedReader);
            throw th2;
        }
    }

    public j(h hVar, f fVar) {
        this.a = hVar;
        this.b = fVar;
    }
}
