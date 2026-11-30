package x6;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import androidx.media3.common.DrmInitData;
import androidx.media3.exoplayer.upstream.o;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.google.common.base.p;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import x5.w;
import y7.s;
import y7.x;
import z5.j;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b implements o.a<x6.a> {
    private final XmlPullParserFactory a;

    private static abstract class a {
        private final String a;
        private final String b;
        private final a c;
        private final List<Pair<String, Object>> d = new LinkedList();

        public a(a aVar, String str, String str2) {
            this.c = aVar;
            this.a = str;
            this.b = str2;
        }

        private a e(a aVar, String str, String str2) {
            if ("QualityLevel".equals(str)) {
                return new d(aVar, str2);
            }
            if ("Protection".equals(str)) {
                return new c(aVar, str2);
            }
            if ("StreamIndex".equals(str)) {
                return new f(aVar, str2);
            }
            return null;
        }

        protected void a(Object obj) {
        }

        protected abstract Object b();

        protected final Object c(String str) {
            for (int i = 0; i < this.d.size(); i++) {
                Pair<String, Object> pair = this.d.get(i);
                if (((String) pair.first).equals(str)) {
                    return pair.second;
                }
            }
            a aVar = this.c;
            if (aVar == null) {
                return null;
            }
            return aVar.c(str);
        }

        protected boolean d(String str) {
            return false;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        public final Object f(XmlPullParser xmlPullParser) throws XmlPullParserException, w, IOException {
            boolean z = false;
            int i = 0;
            while (true) {
                int eventType = xmlPullParser.getEventType();
                if (eventType == 1) {
                    return null;
                }
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (this.b.equals(name)) {
                        n(xmlPullParser);
                        z = true;
                    } else if (z) {
                        if (i > 0) {
                            i++;
                        } else if (d(name)) {
                            n(xmlPullParser);
                        } else {
                            a aVarE = e(this, name, this.a);
                            if (aVarE == null) {
                                i = 1;
                            } else {
                                a(aVarE.f(xmlPullParser));
                            }
                        }
                    }
                } else if (eventType != 3) {
                    if (eventType == 4 && z && i == 0) {
                        o(xmlPullParser);
                    }
                } else if (!z) {
                    continue;
                } else if (i > 0) {
                    i--;
                } else {
                    String name2 = xmlPullParser.getName();
                    h(xmlPullParser);
                    if (!d(name2)) {
                        return b();
                    }
                }
                xmlPullParser.next();
            }
        }

        protected final boolean g(XmlPullParser xmlPullParser, String str, boolean z) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            return attributeValue != null ? Boolean.parseBoolean(attributeValue) : z;
        }

        protected void h(XmlPullParser xmlPullParser) {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        protected final int i(XmlPullParser xmlPullParser, String str, int i) throws w {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                return i;
            }
            try {
                return Integer.parseInt(attributeValue);
            } catch (NumberFormatException e) {
                throw w.c((String) null, e);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        protected final long j(XmlPullParser xmlPullParser, String str, long j) throws w {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                return j;
            }
            try {
                return Long.parseLong(attributeValue);
            } catch (NumberFormatException e) {
                throw w.c((String) null, e);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        protected final int k(XmlPullParser xmlPullParser, String str) throws w {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                throw new C0303b(str);
            }
            try {
                return Integer.parseInt(attributeValue);
            } catch (NumberFormatException e) {
                throw w.c((String) null, e);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        protected final long l(XmlPullParser xmlPullParser, String str) throws w {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                throw new C0303b(str);
            }
            try {
                return Long.parseLong(attributeValue);
            } catch (NumberFormatException e) {
                throw w.c((String) null, e);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [x6.b$b] */
        protected final String m(XmlPullParser xmlPullParser, String str) throws w {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                return attributeValue;
            }
            throw new C0303b(str);
        }

        protected abstract void n(XmlPullParser xmlPullParser) throws w;

        protected void o(XmlPullParser xmlPullParser) {
        }

        protected final void p(String str, Object obj) {
            this.d.add(Pair.create(str, obj));
        }
    }

    /* JADX INFO: renamed from: x6.b$b, reason: collision with other inner class name */
    public static class C0303b extends w {
        public C0303b(String str) {
            super("Missing required field: " + str, (Throwable) null, true, 4);
        }
    }

    private static class c extends a {
        private boolean e;
        private UUID f;
        private byte[] g;

        public c(a aVar, String str) {
            super(aVar, str, "Protection");
        }

        private static x[] q(byte[] bArr) {
            return new x[]{new x(true, null, 8, r(bArr), 0, 0, null)};
        }

        private static byte[] r(byte[] bArr) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < bArr.length; i += 2) {
                sb.append((char) bArr[i]);
            }
            String string = sb.toString();
            byte[] bArrDecode = Base64.decode(string.substring(string.indexOf("<KID>") + 5, string.indexOf("</KID>")), 0);
            t(bArrDecode, 0, 3);
            t(bArrDecode, 1, 2);
            t(bArrDecode, 4, 5);
            t(bArrDecode, 6, 7);
            return bArrDecode;
        }

        private static String s(String str) {
            return (str.charAt(0) == '{' && str.charAt(str.length() - 1) == '}') ? str.substring(1, str.length() - 1) : str;
        }

        private static void t(byte[] bArr, int i, int i2) {
            byte b = bArr[i];
            bArr[i] = bArr[i2];
            bArr[i2] = b;
        }

        @Override // x6.b.a
        public Object b() {
            UUID uuid = this.f;
            return new x6.a.C0302a(uuid, s.a(uuid, this.g), q(this.g));
        }

        @Override // x6.b.a
        public boolean d(String str) {
            return "ProtectionHeader".equals(str);
        }

        @Override // x6.b.a
        public void h(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.e = false;
            }
        }

        @Override // x6.b.a
        public void n(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.e = true;
                this.f = UUID.fromString(s(xmlPullParser.getAttributeValue(null, "SystemID")));
            }
        }

        @Override // x6.b.a
        public void o(XmlPullParser xmlPullParser) {
            if (this.e) {
                this.g = Base64.decode(xmlPullParser.getText(), 0);
            }
        }
    }

    private static class d extends a {
        private androidx.media3.common.a e;

        public d(a aVar, String str) {
            super(aVar, str, "QualityLevel");
        }

        private static List<byte[]> q(String str) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                byte[] bArrR = t0.R(str);
                byte[][] bArrG = j.G(bArrR);
                if (bArrG == null) {
                    arrayList.add(bArrR);
                    return arrayList;
                }
                Collections.addAll(arrayList, bArrG);
            }
            return arrayList;
        }

        private static String r(String str) {
            if (str.equalsIgnoreCase("H264") || str.equalsIgnoreCase("X264") || str.equalsIgnoreCase("AVC1") || str.equalsIgnoreCase("DAVC")) {
                return "video/avc";
            }
            if (str.equalsIgnoreCase("AAC") || str.equalsIgnoreCase("AACL") || str.equalsIgnoreCase("AACH") || str.equalsIgnoreCase("AACP")) {
                return "audio/mp4a-latm";
            }
            if (str.equalsIgnoreCase("TTML") || str.equalsIgnoreCase("DFXP")) {
                return "application/ttml+xml";
            }
            if (str.equalsIgnoreCase("ac-3") || str.equalsIgnoreCase("dac3")) {
                return "audio/ac3";
            }
            if (str.equalsIgnoreCase("ec-3") || str.equalsIgnoreCase("dec3")) {
                return "audio/eac3";
            }
            if (str.equalsIgnoreCase("dtsc")) {
                return "audio/vnd.dts";
            }
            if (str.equalsIgnoreCase("dtsh") || str.equalsIgnoreCase("dtsl")) {
                return "audio/vnd.dts.hd";
            }
            if (str.equalsIgnoreCase("dtse")) {
                return "audio/vnd.dts.hd;profile=lbr";
            }
            if (str.equalsIgnoreCase("opus")) {
                return "audio/opus";
            }
            return null;
        }

        @Override // x6.b.a
        public Object b() {
            return this.e;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        /* JADX WARN: Code duplicated, block: B:27:0x00b0  */
        @Override // x6.b.a
        public void n(XmlPullParser xmlPullParser) throws w {
            int i;
            androidx.media3.common.a.b bVar = new androidx.media3.common.a.b();
            String strR = r(m(xmlPullParser, "FourCC"));
            int iIntValue = ((Integer) c("Type")).intValue();
            if (iIntValue == 2) {
                bVar.W("video/mp4").F0(k(xmlPullParser, "MaxWidth")).h0(k(xmlPullParser, "MaxHeight")).k0(q(xmlPullParser.getAttributeValue(null, "CodecPrivateData")));
            } else if (iIntValue == 1) {
                if (strR == null) {
                    strR = "audio/mp4a-latm";
                }
                int iK = k(xmlPullParser, "Channels");
                int iK2 = k(xmlPullParser, "SamplingRate");
                List<byte[]> listQ = q(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
                if (listQ.isEmpty() && "audio/mp4a-latm".equals(strR)) {
                    listQ = Collections.singletonList(e7.a.a(iK2, iK));
                }
                bVar.W("audio/mp4").T(iK).z0(iK2).k0(listQ);
            } else if (iIntValue == 3) {
                String str = (String) c("Subtype");
                if (str == null) {
                    i = 0;
                } else if (str.equals("CAPT")) {
                    i = 64;
                } else if (str.equals("DESC")) {
                    i = BmLocated.HALF_TOP;
                } else {
                    i = 0;
                }
                bVar.W("application/mp4").w0(i);
            } else {
                bVar.W("application/mp4");
            }
            this.e = bVar.j0(xmlPullParser.getAttributeValue(null, "Index")).l0((String) c("Name")).y0(strR).S(k(xmlPullParser, "Bitrate")).n0((String) c("Language")).P();
        }
    }

    private static class e extends a {
        private final List<x6.a.b> e;
        private int f;
        private int g;
        private long h;
        private long i;
        private long j;
        private int k;
        private boolean l;
        private x6.a.C0302a m;

        public e(a aVar, String str) {
            super(aVar, str, "SmoothStreamingMedia");
            this.k = -1;
            this.m = null;
            this.e = new LinkedList();
        }

        @Override // x6.b.a
        public void a(Object obj) {
            if (obj instanceof x6.a.b) {
                this.e.add((x6.a.b) obj);
            } else if (obj instanceof x6.a.C0302a) {
                p.y(this.m == null);
                this.m = (x6.a.C0302a) obj;
            }
        }

        @Override // x6.b.a
        public Object b() {
            int size = this.e.size();
            x6.a.b[] bVarArr = new x6.a.b[size];
            this.e.toArray(bVarArr);
            if (this.m != null) {
                x6.a.C0302a c0302a = this.m;
                DrmInitData drmInitData = new DrmInitData(new DrmInitData.SchemeData[]{new DrmInitData.SchemeData(c0302a.a, "video/mp4", c0302a.b)});
                for (int i = 0; i < size; i++) {
                    x6.a.b bVar = bVarArr[i];
                    int i2 = bVar.a;
                    if (i2 == 2 || i2 == 1) {
                        androidx.media3.common.a[] aVarArr = bVar.j;
                        for (int i3 = 0; i3 < aVarArr.length; i3++) {
                            aVarArr[i3] = aVarArr[i3].b().c0(drmInitData).P();
                        }
                    }
                }
            }
            return new x6.a(this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, bVarArr);
        }

        @Override // x6.b.a
        public void n(XmlPullParser xmlPullParser) throws w {
            this.f = k(xmlPullParser, "MajorVersion");
            this.g = k(xmlPullParser, "MinorVersion");
            this.h = j(xmlPullParser, "TimeScale", 10000000L);
            this.i = l(xmlPullParser, "Duration");
            this.j = j(xmlPullParser, "DVRWindowLength", 0L);
            this.k = i(xmlPullParser, "LookaheadCount", -1);
            this.l = g(xmlPullParser, "IsLive", false);
            p("TimeScale", Long.valueOf(this.h));
        }
    }

    private static class f extends a {
        private final String e;
        private final List<androidx.media3.common.a> f;
        private int g;
        private String h;
        private long i;
        private String j;
        private String k;
        private int l;
        private int m;
        private int n;
        private int o;
        private String p;
        private ArrayList<Long> q;
        private long r;

        public f(a aVar, String str) {
            super(aVar, str, "StreamIndex");
            this.e = str;
            this.f = new LinkedList();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        private void q(XmlPullParser xmlPullParser) throws w {
            int iS = s(xmlPullParser);
            this.g = iS;
            p("Type", Integer.valueOf(iS));
            if (this.g == 3) {
                this.h = m(xmlPullParser, "Subtype");
            } else {
                this.h = xmlPullParser.getAttributeValue(null, "Subtype");
            }
            p("Subtype", this.h);
            String attributeValue = xmlPullParser.getAttributeValue(null, "Name");
            this.j = attributeValue;
            p("Name", attributeValue);
            this.k = m(xmlPullParser, "Url");
            this.l = i(xmlPullParser, "MaxWidth", -1);
            this.m = i(xmlPullParser, "MaxHeight", -1);
            this.n = i(xmlPullParser, "DisplayWidth", -1);
            this.o = i(xmlPullParser, "DisplayHeight", -1);
            String attributeValue2 = xmlPullParser.getAttributeValue(null, "Language");
            this.p = attributeValue2;
            p("Language", attributeValue2);
            long jI = i(xmlPullParser, "TimeScale", -1);
            this.i = jI;
            if (jI == -1) {
                this.i = ((Long) c("TimeScale")).longValue();
            }
            this.q = new ArrayList<>();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        private void r(XmlPullParser xmlPullParser) throws w {
            int size = this.q.size();
            long j = j(xmlPullParser, "t", -9223372036854775807L);
            int i = 1;
            if (j == -9223372036854775807L) {
                if (size == 0) {
                    j = 0;
                } else {
                    if (this.r == -1) {
                        throw w.c("Unable to infer start time", (Throwable) null);
                    }
                    j = this.r + this.q.get(size - 1).longValue();
                }
            }
            this.q.add(Long.valueOf(j));
            this.r = j(xmlPullParser, com.baidu.mapsdkplatform.comapi.d.a, -9223372036854775807L);
            long j2 = j(xmlPullParser, "r", 1L);
            if (j2 > 1 && this.r == -9223372036854775807L) {
                throw w.c("Repeated chunk with unspecified duration", (Throwable) null);
            }
            while (true) {
                long j3 = i;
                if (j3 >= j2) {
                    return;
                }
                this.q.add(Long.valueOf((this.r * j3) + j));
                i++;
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        private int s(XmlPullParser xmlPullParser) throws w {
            String attributeValue = xmlPullParser.getAttributeValue(null, "Type");
            if (attributeValue == null) {
                throw new C0303b("Type");
            }
            if ("audio".equalsIgnoreCase(attributeValue)) {
                return 1;
            }
            if ("video".equalsIgnoreCase(attributeValue)) {
                return 2;
            }
            if ("text".equalsIgnoreCase(attributeValue)) {
                return 3;
            }
            throw w.c("Invalid key value[" + attributeValue + "]", (Throwable) null);
        }

        @Override // x6.b.a
        public void a(Object obj) {
            if (obj instanceof androidx.media3.common.a) {
                this.f.add((androidx.media3.common.a) obj);
            }
        }

        @Override // x6.b.a
        public Object b() {
            androidx.media3.common.a[] aVarArr = new androidx.media3.common.a[this.f.size()];
            this.f.toArray(aVarArr);
            return new x6.a.b(this.e, this.k, this.g, this.h, this.i, this.j, this.l, this.m, this.n, this.o, this.p, aVarArr, this.q, this.r);
        }

        @Override // x6.b.a
        public boolean d(String str) {
            return "c".equals(str);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        @Override // x6.b.a
        public void n(XmlPullParser xmlPullParser) throws w {
            if ("c".equals(xmlPullParser.getName())) {
                r(xmlPullParser);
            } else {
                q(xmlPullParser);
            }
        }
    }

    public b() {
        try {
            this.a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e2) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e2);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // androidx.media3.exoplayer.upstream.o.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public x6.a parse(Uri uri, InputStream inputStream) throws w, IOException {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.a.newPullParser();
            xmlPullParserNewPullParser.setInput(inputStream, null);
            return (x6.a) new e(null, uri.toString()).f(xmlPullParserNewPullParser);
        } catch (XmlPullParserException e2) {
            if (e2.getDetail() instanceof IOException) {
                throw ((IOException) e2.getDetail());
            }
            throw w.c((String) null, e2);
        }
    }
}
