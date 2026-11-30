package j6;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.Xml;
import androidx.media3.common.DrmInitData;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.baidu.mapapi.UIMsg;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.google.common.base.p;
import com.google.common.base.t;
import com.google.common.collect.j0;
import com.google.common.collect.u0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;
import x5.q;
import x5.w;
import y7.s;
import z5.e1;
import z5.q0;
import z5.t0;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class d extends DefaultHandler implements androidx.media3.exoplayer.upstream.o.a<c> {
    private static final Pattern b = Pattern.compile("(\\d+)(?:/(\\d+))?");
    private static final Pattern c = Pattern.compile("CC([1-4])=.*");
    private static final Pattern d = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");
    private static final int[] e = {2, 1, 2, 2, 2, 2, 1, 2, 2, 1, 1, 1, 1, 2, 1, 1, 2, 2, 2};
    private static final int[] f = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};
    private final XmlPullParserFactory a;

    protected static final class a {
        public final androidx.media3.common.a a;
        public final j0<b> b;
        public final k c;
        public final String d;
        public final ArrayList<DrmInitData.SchemeData> e;
        public final ArrayList<e> f;
        public final long g;
        public final List<e> h;
        public final List<e> i;

        public a(androidx.media3.common.a aVar, List<b> list, k kVar, String str, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<e> arrayList2, List<e> list2, List<e> list3, long j) {
            this.a = aVar;
            this.b = j0.q(list);
            this.c = kVar;
            this.d = str;
            this.e = arrayList;
            this.f = arrayList2;
            this.h = list2;
            this.i = list3;
            this.g = j;
        }
    }

    public d() {
        try {
            this.a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e2) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e2);
        }
    }

    protected static int C(List<e> list) {
        String str;
        for (int i = 0; i < list.size(); i++) {
            e eVar = list.get(i);
            if ("urn:scte:dash:cc:cea-608:2015".equals(eVar.a) && (str = eVar.b) != null) {
                Matcher matcher = c.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                v.h("MpdParser", "Unable to parse CEA-608 channel number from: " + eVar.b);
            }
        }
        return -1;
    }

    protected static int D(List<e> list) {
        String str;
        for (int i = 0; i < list.size(); i++) {
            e eVar = list.get(i);
            if ("urn:scte:dash:cc:cea-708:2015".equals(eVar.a) && (str = eVar.b) != null) {
                Matcher matcher = d.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                v.h("MpdParser", "Unable to parse CEA-708 service block number from: " + eVar.b);
            }
        }
        return -1;
    }

    protected static long G(XmlPullParser xmlPullParser, String str, long j) throws w {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : t0.c1(attributeValue);
    }

    protected static e H(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String strT0 = t0(xmlPullParser, "schemeIdUri", "");
        String strT1 = t0(xmlPullParser, "value", null);
        String strT2 = t0(xmlPullParser, "id", null);
        do {
            xmlPullParser.next();
        } while (!e1.d(xmlPullParser, str));
        return new e(strT0, strT1, strT2);
    }

    protected static int I(XmlPullParser xmlPullParser, String str) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null || attributeValue.length() != 6) {
            return -1;
        }
        int i = Integer.parseInt(attributeValue, 16);
        return (8388608 & i) != 0 ? K(str) : J(i);
    }

    private static int J(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int[] iArr = e;
            if (i2 >= iArr.length) {
                break;
            }
            i3 += ((i >> i2) & 1) * iArr[i2];
            i2++;
        }
        if (i3 == 0) {
            return -1;
        }
        return i3;
    }

    private static int K(String str) {
        String[] strArrX1 = t0.x1(str);
        if (strArrX1.length == 0) {
            return -1;
        }
        List listI = t.e('.').i(com.google.common.base.c.f(strArrX1[0].trim()));
        if (listI.size() != 4 || !((String) listI.get(0)).equals("ac-4")) {
            return -1;
        }
        String str2 = (String) listI.get(3);
        str2.getClass();
        if (str2.equals("03")) {
            return 18;
        }
        return !str2.equals("04") ? -1 : 21;
    }

    protected static int L(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null) {
            return -1;
        }
        String strF = com.google.common.base.c.f(attributeValue);
        strF.getClass();
        switch (strF) {
            case "4000":
                return 1;
            case "a000":
                return 2;
            case "f800":
                return 5;
            case "f801":
                return 6;
            case "fa01":
                return 8;
            default:
                return -1;
        }
    }

    protected static int M(XmlPullParser xmlPullParser) {
        int iW = W(xmlPullParser, "value", -1);
        if (iW <= 0 || iW >= 33) {
            return -1;
        }
        return iW;
    }

    protected static int N(XmlPullParser xmlPullParser) {
        int iBitCount;
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null || (iBitCount = Integer.bitCount(Integer.parseInt(attributeValue, 16))) == 0) {
            return -1;
        }
        return iBitCount;
    }

    protected static long O(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : t0.d1(attributeValue);
    }

    protected static String P(List<e> list) {
        for (int i = 0; i < list.size(); i++) {
            e eVar = list.get(i);
            String str = eVar.a;
            if ("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str) && "JOC".equals(eVar.b)) {
                return "audio/eac3-joc";
            }
            if ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str) && "ec+3".equals(eVar.b)) {
                return "audio/eac3-joc";
            }
        }
        return "audio/eac3";
    }

    protected static float T(XmlPullParser xmlPullParser, String str, float f2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? f2 : Float.parseFloat(attributeValue);
    }

    protected static float U(XmlPullParser xmlPullParser, float f2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue != null) {
            Matcher matcher = b.matcher(attributeValue);
            if (matcher.matches()) {
                int i = Integer.parseInt(matcher.group(1));
                String strGroup = matcher.group(2);
                return !TextUtils.isEmpty(strGroup) ? i / Integer.parseInt(strGroup) : i;
            }
        }
        return f2;
    }

    protected static int W(XmlPullParser xmlPullParser, String str, int i) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? i : Integer.parseInt(attributeValue);
    }

    protected static long Y(List<e> list) {
        for (int i = 0; i < list.size(); i++) {
            e eVar = list.get(i);
            if (com.google.common.base.c.a("http://dashif.org/guidelines/last-segment-number", eVar.a)) {
                return Long.parseLong(eVar.b);
            }
        }
        return -1L;
    }

    protected static long Z(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : Long.parseLong(attributeValue);
    }

    private long a(List<k.d> list, long j, long j2, int i, long j3) {
        int iL = i >= 0 ? i + 1 : (int) t0.l(j3 - j, j2);
        for (int i2 = 0; i2 < iL; i2++) {
            list.add(l(j, j2));
            j += j2;
        }
        return j;
    }

    protected static int b0(XmlPullParser xmlPullParser) {
        int iW = W(xmlPullParser, "value", -1);
        if (iW >= 0) {
            int[] iArr = f;
            if (iW < iArr.length) {
                return iArr[iW];
            }
        }
        return -1;
    }

    private static int o(int i, int i2) {
        if (i == -1) {
            return i2;
        }
        if (i2 == -1) {
            return i;
        }
        p.y(i == i2);
        return i;
    }

    private static String p(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        p.y(str.equals(str2));
        return str;
    }

    private static void q(ArrayList<DrmInitData.SchemeData> arrayList) {
        String str;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                str = null;
                break;
            }
            DrmInitData.SchemeData schemeData = arrayList.get(i);
            if (x5.f.c.equals(schemeData.b) && (str = schemeData.c) != null) {
                arrayList.remove(i);
                break;
            }
            i++;
        }
        if (str == null) {
            return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            DrmInitData.SchemeData schemeData2 = arrayList.get(i2);
            if (x5.f.b.equals(schemeData2.b) && schemeData2.c == null) {
                arrayList.set(i2, new DrmInitData.SchemeData(x5.f.c, str, schemeData2.d, schemeData2.e));
            }
        }
    }

    private static void r(ArrayList<DrmInitData.SchemeData> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            DrmInitData.SchemeData schemeData = arrayList.get(size);
            if (!schemeData.c()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (arrayList.get(i).a(schemeData)) {
                        arrayList.remove(size);
                        break;
                    }
                }
            }
        }
    }

    private static long s(long j, long j2) {
        if (j2 != -9223372036854775807L) {
            j = j2;
        }
        if (j == Long.MAX_VALUE) {
            return -9223372036854775807L;
        }
        return j;
    }

    private static String t(String str, String str2) {
        if (x5.v.o(str)) {
            return x5.v.c(str2);
        }
        if (x5.v.t(str)) {
            return x5.v.n(str2);
        }
        if (x5.v.s(str) || x5.v.q(str)) {
            return str;
        }
        if (!"application/mp4".equals(str)) {
            return null;
        }
        String strG = x5.v.g(str2);
        return "text/vtt".equals(strG) ? "application/x-mp4-vtt" : strG;
    }

    protected static String t0(XmlPullParser xmlPullParser, String str, String str2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? str2 : attributeValue;
    }

    private boolean u(String[] strArr) {
        for (String str : strArr) {
            if (str.startsWith("urn:dvb:dash:profile:dvb-dash:")) {
                return true;
            }
        }
        return false;
    }

    protected static String u0(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String text = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                text = xmlPullParser.getText();
            } else {
                v(xmlPullParser);
            }
        } while (!e1.d(xmlPullParser, str));
        return text;
    }

    public static void v(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (e1.e(xmlPullParser)) {
            int i = 1;
            while (i != 0) {
                xmlPullParser.next();
                if (e1.e(xmlPullParser)) {
                    i++;
                } else if (e1.c(xmlPullParser)) {
                    i--;
                }
            }
        }
    }

    protected long A(XmlPullParser xmlPullParser, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        if (attributeValue == null) {
            return j;
        }
        if ("INF".equals(attributeValue)) {
            return Long.MAX_VALUE;
        }
        return (long) (Float.parseFloat(attributeValue) * 1000000.0f);
    }

    protected List<b> B(XmlPullParser xmlPullParser, List<b> list, boolean z) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "dvb:priority");
        int i = attributeValue != null ? Integer.parseInt(attributeValue) : z ? 1 : LinearLayoutManager.INVALID_OFFSET;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "dvb:weight");
        int i2 = attributeValue2 != null ? Integer.parseInt(attributeValue2) : 1;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "serviceLocation");
        String strU0 = u0(xmlPullParser, "BaseURL");
        if (q0.c(strU0)) {
            if (attributeValue3 == null) {
                attributeValue3 = strU0;
            }
            return u0.k(new b[]{new b(strU0, attributeValue3, i, i2)});
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            b bVar = list.get(i3);
            String strF = q0.f(bVar.a, strU0);
            String str = attributeValue3 == null ? strF : attributeValue3;
            if (z) {
                i = bVar.c;
                i2 = bVar.d;
                str = bVar.b;
            }
            arrayList.add(new b(strF, str, i, i2));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0099  */
    /* JADX WARN: Code duplicated, block: B:69:0x0119  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v4, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v9 */
    protected Pair<String, DrmInitData.SchemeData> E(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String attributeValue;
        UUID uuid;
        UUID uuid2;
        ?? text;
        ?? B;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue2 != null) {
            String strF = com.google.common.base.c.f(attributeValue2);
            strF.getClass();
            switch (strF) {
                case "urn:uuid:e2719d58-a985-b3c9-781a-b030af78d30e":
                    uuid = x5.f.c;
                    attributeValue = null;
                    uuid2 = null;
                    text = uuid2;
                    B = uuid2;
                    break;
                case "urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95":
                    uuid = x5.f.e;
                    attributeValue = null;
                    uuid2 = null;
                    text = uuid2;
                    B = uuid2;
                    break;
                case "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed":
                    uuid = x5.f.d;
                    attributeValue = null;
                    uuid2 = null;
                    text = uuid2;
                    B = uuid2;
                    break;
                case "urn:mpeg:dash:mp4protection:2011":
                    attributeValue = xmlPullParser.getAttributeValue(null, "value");
                    String strB = e1.b(xmlPullParser, "default_KID");
                    if (!TextUtils.isEmpty(strB) && !"00000000-0000-0000-0000-000000000000".equals(strB)) {
                        String[] strArrSplit = strB.split("\\s+");
                        UUID[] uuidArr = new UUID[strArrSplit.length];
                        for (int i = 0; i < strArrSplit.length; i++) {
                            uuidArr[i] = UUID.fromString(strArrSplit[i]);
                        }
                        uuid = x5.f.b;
                        text = 0;
                        B = s.b(uuid, uuidArr, null);
                        break;
                    } else {
                        v.h("MpdParser", "Ignoring <ContentProtection> with schemeIdUri=\"urn:mpeg:dash:mp4protection:2011\" (ClearKey) due to missing required default_KID attribute.");
                        uuid = null;
                        uuid2 = uuid;
                        text = uuid2;
                        B = uuid2;
                        break;
                    }
                    break;
                default:
                    attributeValue = null;
                    uuid = null;
                    uuid2 = uuid;
                    text = uuid2;
                    B = uuid2;
                    break;
            }
        } else {
            attributeValue = null;
            uuid = null;
            uuid2 = uuid;
            text = uuid2;
            B = uuid2;
        }
        do {
            xmlPullParser.next();
            if ((e1.f(xmlPullParser, "clearkey:Laurl") || e1.f(xmlPullParser, "dashif:Laurl")) && xmlPullParser.next() == 4) {
                B = B;
                text = xmlPullParser.getText();
            } else if (e1.f(xmlPullParser, "ms:laurl")) {
                B = B;
                text = xmlPullParser.getAttributeValue(null, "licenseUrl");
            } else if (B == 0 && e1.g(xmlPullParser, "pssh") && xmlPullParser.next() == 4) {
                byte[] bArrDecode = Base64.decode(xmlPullParser.getText(), 0);
                UUID uuidF = s.f(bArrDecode);
                if (uuidF == null) {
                    v.h("MpdParser", "Skipping malformed cenc:pssh data");
                    uuid = uuidF;
                    B = 0;
                    text = text;
                } else {
                    B = bArrDecode;
                    uuid = uuidF;
                    text = text;
                }
            } else if (B == 0) {
                UUID uuid3 = x5.f.e;
                if (uuid3.equals(uuid) && e1.f(xmlPullParser, "mspr:pro") && xmlPullParser.next() == 4) {
                    B = s.a(uuid3, Base64.decode(xmlPullParser.getText(), 0));
                    text = text;
                } else {
                    v(xmlPullParser);
                    B = B;
                    text = text;
                }
            } else {
                v(xmlPullParser);
                B = B;
                text = text;
            }
        } while (!e1.d(xmlPullParser, "ContentProtection"));
        return Pair.create(attributeValue, uuid != null ? new DrmInitData.SchemeData(uuid, (String) text, "video/mp4", (byte[]) B) : null);
    }

    protected int F(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "contentType");
        if (TextUtils.isEmpty(attributeValue)) {
            return -1;
        }
        if ("audio".equals(attributeValue)) {
            return 1;
        }
        if ("video".equals(attributeValue)) {
            return 2;
        }
        if ("text".equals(attributeValue)) {
            return 3;
        }
        return "image".equals(attributeValue) ? 4 : -1;
    }

    protected Pair<Long, p7.a> Q(XmlPullParser xmlPullParser, String str, String str2, long j, long j2, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        long jZ = Z(xmlPullParser, "id", 0L);
        long jZ2 = Z(xmlPullParser, "duration", -9223372036854775807L);
        long jZ3 = Z(xmlPullParser, "presentationTime", 0L);
        long jK1 = t0.k1(jZ2, 1000L, j);
        long jK2 = t0.k1(jZ3 - j2, 1000000L, j);
        String strT0 = t0(xmlPullParser, "messageData", null);
        byte[] bArrR = R(xmlPullParser, byteArrayOutputStream);
        Long lValueOf = Long.valueOf(jK2);
        if (strT0 != null) {
            bArrR = t0.x0(strT0);
        }
        return Pair.create(lValueOf, c(str, str2, jZ, jK1, bArrR));
    }

    protected byte[] R(XmlPullParser xmlPullParser, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        byteArrayOutputStream.reset();
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        xmlSerializerNewSerializer.setOutput(byteArrayOutputStream, StandardCharsets.UTF_8.name());
        xmlPullParser.nextToken();
        while (!e1.d(xmlPullParser, "Event")) {
            switch (xmlPullParser.getEventType()) {
                case 0:
                    xmlSerializerNewSerializer.startDocument(null, Boolean.FALSE);
                    break;
                case 1:
                    xmlSerializerNewSerializer.endDocument();
                    break;
                case 2:
                    xmlSerializerNewSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
                        xmlSerializerNewSerializer.attribute(xmlPullParser.getAttributeNamespace(i), xmlPullParser.getAttributeName(i), xmlPullParser.getAttributeValue(i));
                    }
                    break;
                case 3:
                    xmlSerializerNewSerializer.endTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    break;
                case 4:
                    xmlSerializerNewSerializer.text(xmlPullParser.getText());
                    break;
                case 5:
                    xmlSerializerNewSerializer.cdsect(xmlPullParser.getText());
                    break;
                case 6:
                    xmlSerializerNewSerializer.entityRef(xmlPullParser.getText());
                    break;
                case 7:
                    xmlSerializerNewSerializer.ignorableWhitespace(xmlPullParser.getText());
                    break;
                case 8:
                    xmlSerializerNewSerializer.processingInstruction(xmlPullParser.getText());
                    break;
                case 9:
                    xmlSerializerNewSerializer.comment(xmlPullParser.getText());
                    break;
                case 10:
                    xmlSerializerNewSerializer.docdecl(xmlPullParser.getText());
                    break;
            }
            xmlPullParser.nextToken();
        }
        xmlSerializerNewSerializer.flush();
        return byteArrayOutputStream.toByteArray();
    }

    protected f S(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        d dVar;
        long j;
        String str;
        String str2;
        XmlPullParser xmlPullParser2;
        String strT0 = t0(xmlPullParser, "schemeIdUri", "");
        String strT1 = t0(xmlPullParser, "value", "");
        long jZ = Z(xmlPullParser, "timescale", 1L);
        long jZ2 = Z(xmlPullParser, "presentationTimeOffset", 0L);
        ArrayList arrayList = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        while (true) {
            xmlPullParser.next();
            if (e1.f(xmlPullParser, "Event")) {
                dVar = this;
                j = jZ;
                str = strT1;
                str2 = strT0;
                xmlPullParser2 = xmlPullParser;
                arrayList.add(dVar.Q(xmlPullParser2, str2, str, j, jZ2, byteArrayOutputStream));
            } else {
                dVar = this;
                j = jZ;
                str = strT1;
                str2 = strT0;
                xmlPullParser2 = xmlPullParser;
                v(xmlPullParser2);
            }
            if (e1.d(xmlPullParser2, "EventStream")) {
                break;
            }
            this = dVar;
            xmlPullParser = xmlPullParser2;
            strT0 = str2;
            strT1 = str;
            jZ = j;
        }
        long[] jArr = new long[arrayList.size()];
        p7.a[] aVarArr = new p7.a[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            Pair pair = (Pair) arrayList.get(i);
            jArr[i] = ((Long) pair.first).longValue();
            aVarArr[i] = (p7.a) pair.second;
        }
        return dVar.d(str2, str, j, jArr, aVarArr);
    }

    protected i V(XmlPullParser xmlPullParser) {
        return f0(xmlPullParser, "sourceURL", "range");
    }

    protected q X(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return new q(xmlPullParser.getAttributeValue(null, "lang"), u0(xmlPullParser, "Label"));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    /* JADX WARN: Code duplicated, block: B:67:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:77:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e0 A[LOOP:0: B:24:0x00a5->B:81:0x01e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x019c A[SYNTHETIC] */
    protected c a0(XmlPullParser xmlPullParser, Uri uri) throws XmlPullParserException, w, IOException {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        long j;
        ArrayList arrayList5;
        long j2;
        Throwable th2;
        long j3;
        d dVar = this;
        boolean zU = dVar.u(dVar.d0(xmlPullParser, "profiles", new String[0]));
        long jG = G(xmlPullParser, "availabilityStartTime", -9223372036854775807L);
        long jO = O(xmlPullParser, "mediaPresentationDuration", -9223372036854775807L);
        long jO2 = O(xmlPullParser, "minBufferTime", -9223372036854775807L);
        boolean zEquals = "dynamic".equals(xmlPullParser.getAttributeValue(null, "type"));
        long jO3 = zEquals ? O(xmlPullParser, "minimumUpdatePeriod", -9223372036854775807L) : -9223372036854775807L;
        long jO4 = zEquals ? O(xmlPullParser, "timeShiftBufferDepth", -9223372036854775807L) : -9223372036854775807L;
        long jO5 = zEquals ? O(xmlPullParser, "suggestedPresentationDelay", -9223372036854775807L) : -9223372036854775807L;
        long jG2 = G(xmlPullParser, "publishTime", -9223372036854775807L);
        long j4 = zEquals ? 0L : -9223372036854775807L;
        ArrayList arrayListK = u0.k(new b[]{new b(uri.toString(), uri.toString(), zU ? 1 : LinearLayoutManager.INVALID_OFFSET, 1)});
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        long j5 = zEquals ? -9223372036854775807L : 0L;
        ArrayList arrayList8 = arrayListK;
        long jA = j4;
        boolean z = false;
        boolean z2 = false;
        h hVarE0 = null;
        o oVarY0 = null;
        Uri uriG = null;
        l lVarS0 = null;
        while (true) {
            xmlPullParser.next();
            if (e1.f(xmlPullParser, "BaseURL")) {
                if (!z2) {
                    jA = dVar.A(xmlPullParser, jA);
                    z2 = true;
                }
                arrayList = arrayList8;
                arrayList2 = arrayList6;
                arrayList7.addAll(dVar.B(xmlPullParser, arrayList, zU));
            } else {
                arrayList = arrayList8;
                arrayList2 = arrayList6;
                if (e1.f(xmlPullParser, "ProgramInformation")) {
                    hVarE0 = e0(xmlPullParser);
                } else if (e1.f(xmlPullParser, "UTCTiming")) {
                    oVarY0 = y0(xmlPullParser);
                } else if (e1.f(xmlPullParser, "Location")) {
                    uriG = q0.g(uri.toString(), xmlPullParser.nextText());
                } else {
                    if (e1.f(xmlPullParser, "ServiceDescription")) {
                        lVarS0 = s0(xmlPullParser);
                    } else if (!e1.f(xmlPullParser, "Period") || z) {
                        arrayList3 = arrayList7;
                        arrayList8 = arrayList;
                        long j10 = j5;
                        long j11 = jA;
                        arrayList4 = arrayList2;
                        v(xmlPullParser);
                        j5 = j10;
                        j = j11;
                    } else {
                        if (arrayList7.isEmpty()) {
                            arrayList3 = arrayList7;
                            arrayList5 = arrayList;
                            arrayList4 = arrayList2;
                            arrayList8 = arrayList5;
                        } else {
                            arrayList5 = arrayList7;
                            arrayList3 = arrayList5;
                            arrayList8 = arrayList;
                            arrayList4 = arrayList2;
                        }
                        Pair<g, Long> pairC0 = c0(xmlPullParser, arrayList5, j5, jA, jG, jO4, zU);
                        g gVar = (g) pairC0.first;
                        if (gVar.b != -9223372036854775807L) {
                            long jLongValue = ((Long) pairC0.second).longValue();
                            j2 = jLongValue == -9223372036854775807L ? -9223372036854775807L : gVar.b + jLongValue;
                            arrayList4.add(gVar);
                        } else {
                            if (!zEquals) {
                                throw w.c("Unable to determine start of period " + arrayList4.size(), (Throwable) null);
                            }
                            j2 = j5;
                            z = true;
                        }
                        j = jA;
                        j5 = j2;
                    }
                    if (e1.d(xmlPullParser, "MPD")) {
                        if (jO != -9223372036854775807L) {
                            th2 = null;
                            j3 = jO;
                        } else if (j5 != -9223372036854775807L) {
                            j3 = j5;
                            th2 = null;
                        } else {
                            if (!zEquals) {
                                throw w.c("Unable to determine duration of static manifest.", (Throwable) null);
                            }
                            th2 = null;
                            j3 = jO;
                        }
                        if (arrayList4.isEmpty()) {
                            throw w.c("No periods found.", th2);
                        }
                        return f(jG, j3, jO2, zEquals, jO3, jO4, jO5, jG2, hVarE0, oVarY0, lVarS0, uriG, arrayList4);
                    }
                    long j12 = jO4;
                    long j13 = jO2;
                    ArrayList arrayList9 = arrayList4;
                    dVar = this;
                    zEquals = zEquals;
                    jO3 = jO3;
                    jA = j;
                    arrayList6 = arrayList9;
                    arrayList7 = arrayList3;
                    jO2 = j13;
                    jO4 = j12;
                    jO = jO;
                }
            }
            arrayList3 = arrayList7;
            j = jA;
            arrayList4 = arrayList2;
            arrayList8 = arrayList;
            if (e1.d(xmlPullParser, "MPD")) {
                if (jO != -9223372036854775807L) {
                    th2 = null;
                    j3 = jO;
                } else if (j5 != -9223372036854775807L) {
                    j3 = j5;
                    th2 = null;
                } else {
                    if (!zEquals) {
                        throw w.c("Unable to determine duration of static manifest.", (Throwable) null);
                    }
                    th2 = null;
                    j3 = jO;
                }
                if (arrayList4.isEmpty()) {
                    return f(jG, j3, jO2, zEquals, jO3, jO4, jO5, jG2, hVarE0, oVarY0, lVarS0, uriG, arrayList4);
                }
                throw w.c("No periods found.", th2);
            }
            long j14 = jO4;
            long j15 = jO2;
            ArrayList arrayList10 = arrayList4;
            dVar = this;
            zEquals = zEquals;
            jO3 = jO3;
            jA = j;
            arrayList6 = arrayList10;
            arrayList7 = arrayList3;
            jO2 = j15;
            jO4 = j14;
            jO = jO;
        }
    }

    protected j6.a b(long j, int i, List<j> list, List<e> list2, List<e> list3, List<e> list4) {
        return new j6.a(j, i, list, list2, list3, list4);
    }

    protected p7.a c(String str, String str2, long j, long j2, byte[] bArr) {
        return new p7.a(str, str2, j2, j, bArr);
    }

    protected Pair<g, Long> c0(XmlPullParser xmlPullParser, List<b> list, long j, long j2, long j3, long j4, boolean z) throws XmlPullParserException, IOException {
        long jA;
        ArrayList arrayList;
        ArrayList arrayList2;
        long j5;
        Object obj;
        long j10;
        k kVarN0;
        long j11;
        long j12;
        k kVar;
        ArrayList arrayList3;
        boolean z2;
        long j13;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        List list2;
        ArrayList arrayList7;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        String attributeValue = xmlPullParser2.getAttributeValue(null, "id");
        long jO = O(xmlPullParser2, "start", j);
        long j14 = j3 != -9223372036854775807L ? j3 + jO : -9223372036854775807L;
        long jO2 = O(xmlPullParser2, "duration", -9223372036854775807L);
        ArrayList arrayList8 = new ArrayList();
        long j15 = -9223372036854775807L;
        ArrayList arrayList9 = new ArrayList();
        boolean z3 = false;
        e eVarH = null;
        long jA2 = j2;
        ArrayList arrayList10 = arrayList8;
        k kVar2 = null;
        long j16 = -9223372036854775807L;
        ArrayList arrayList11 = new ArrayList();
        while (true) {
            xmlPullParser2.next();
            if (e1.f(xmlPullParser2, "BaseURL")) {
                if (!z3) {
                    jA2 = A(xmlPullParser2, jA2);
                    z3 = true;
                }
                arrayList11.addAll(B(xmlPullParser2, list, z));
                arrayList2 = arrayList10;
                j11 = jA2;
                arrayList = arrayList9;
                z2 = z3;
                j5 = j15;
                obj = null;
                jO2 = jO2;
                arrayList7 = arrayList11;
                eVarH = eVarH;
                xmlPullParser2 = xmlPullParser2;
                kVar = kVar2;
                j13 = j16;
                j14 = j14;
            } else {
                ArrayList arrayList12 = arrayList10;
                if (e1.f(xmlPullParser2, "AdaptationSet")) {
                    if (arrayList11.isEmpty()) {
                        arrayList6 = arrayList11;
                        list2 = list;
                    } else {
                        ArrayList arrayList13 = arrayList11;
                        arrayList6 = arrayList13;
                        list2 = arrayList13;
                    }
                    ArrayList arrayList14 = arrayList9;
                    long j17 = jA2;
                    long j18 = j14;
                    long j19 = jO2;
                    j6.a aVarX = x(xmlPullParser2, list2, kVar2, j19, j17, j16, j18, j4, z);
                    j14 = j18;
                    jA = j16;
                    arrayList12.add(aVarX);
                    jO2 = j19;
                    arrayList = arrayList14;
                    obj = null;
                    j10 = j17;
                    arrayList2 = arrayList12;
                    j5 = -9223372036854775807L;
                    arrayList5 = arrayList6;
                } else {
                    ArrayList arrayList15 = arrayList11;
                    ArrayList arrayList16 = arrayList9;
                    long j20 = jA2;
                    jA = j16;
                    if (e1.f(xmlPullParser2, "EventStream")) {
                        arrayList16.add(S(xmlPullParser));
                        jO2 = jO2;
                        arrayList = arrayList16;
                        arrayList2 = arrayList12;
                        j5 = -9223372036854775807L;
                        obj = null;
                        j10 = j20;
                        arrayList5 = arrayList15;
                    } else {
                        if (e1.f(xmlPullParser2, "SegmentBase")) {
                            kVarN0 = l0(xmlPullParser2, null);
                            j11 = j20;
                            obj = null;
                            arrayList = arrayList16;
                            arrayList2 = arrayList12;
                            j5 = -9223372036854775807L;
                        } else if (e1.f(xmlPullParser2, "SegmentList")) {
                            long j21 = j14;
                            long j22 = jO2;
                            long jA3 = A(xmlPullParser2, -9223372036854775807L);
                            arrayList = arrayList16;
                            arrayList2 = arrayList12;
                            j5 = -9223372036854775807L;
                            k.b bVarM0 = m0(xmlPullParser2, null, j21, j22, j20, jA3, j4);
                            j11 = j20;
                            obj = null;
                            j14 = j21;
                            jO2 = j22;
                            eVarH = eVarH;
                            xmlPullParser2 = xmlPullParser2;
                            j12 = jA3;
                            kVar = bVarM0;
                            arrayList3 = arrayList15;
                        } else {
                            kVar2 = kVar2;
                            arrayList = arrayList16;
                            arrayList2 = arrayList12;
                            j5 = -9223372036854775807L;
                            if (e1.f(xmlPullParser2, "SegmentTemplate")) {
                                jA = A(xmlPullParser2, -9223372036854775807L);
                                obj = null;
                                kVarN0 = n0(xmlPullParser2, null, j0.w(), j14, jO2, j20, jA, j4);
                                j11 = j20;
                            } else {
                                obj = null;
                                jO2 = jO2;
                                xmlPullParser2 = xmlPullParser2;
                                j10 = j20;
                                j14 = j14;
                                if (e1.f(xmlPullParser2, "AssetIdentifier")) {
                                    eVarH = H(xmlPullParser2, "AssetIdentifier");
                                    arrayList4 = arrayList15;
                                } else {
                                    v(xmlPullParser2);
                                    arrayList4 = arrayList15;
                                }
                                j11 = j10;
                                eVarH = eVarH;
                                j12 = jA;
                                kVar = kVar2;
                                arrayList3 = arrayList4;
                            }
                        }
                        j12 = jA;
                        kVar = kVarN0;
                        arrayList3 = arrayList15;
                    }
                    z2 = z3;
                    j13 = j12;
                    arrayList7 = arrayList3;
                }
                j14 = j14;
                arrayList4 = arrayList5;
                j11 = j10;
                eVarH = eVarH;
                j12 = jA;
                kVar = kVar2;
                arrayList3 = arrayList4;
                z2 = z3;
                j13 = j12;
                arrayList7 = arrayList3;
            }
            if (e1.d(xmlPullParser2, "Period")) {
                return Pair.create(g(attributeValue, jO, arrayList2, arrayList, eVarH), Long.valueOf(jO2));
            }
            xmlPullParser2 = xmlPullParser2;
            j14 = j14;
            kVar2 = kVar;
            j16 = j13;
            arrayList11 = arrayList7;
            arrayList10 = arrayList2;
            eVarH = eVarH;
            z3 = z2;
            jO2 = jO2;
            j15 = j5;
            jA2 = j11;
            arrayList9 = arrayList;
        }
    }

    protected f d(String str, String str2, long j, long[] jArr, p7.a[] aVarArr) {
        return new f(str, str2, j, jArr, aVarArr);
    }

    protected String[] d0(XmlPullParser xmlPullParser, String str, String[] strArr) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? strArr : attributeValue.split(",");
    }

    protected androidx.media3.common.a e(String str, String str2, int i, int i2, float f2, int i3, int i4, int i5, String str3, List<e> list, List<e> list2, String str4, String str5, String str6, List<e> list3, List<e> list4) {
        String str7 = str5;
        String str8 = str4;
        String strT = t(str2, str8);
        if ("audio/eac3".equals(strT)) {
            strT = P(list4);
            if ("audio/eac3-joc".equals(strT)) {
                str8 = "ec+3";
            }
        }
        if (x5.v.p(str8, str7)) {
            if (str7 == null) {
                str7 = str8;
            }
            strT = "video/dolby-vision";
            str8 = str7;
        }
        int iR0 = r0(list);
        int iK0 = k0(list) | h0(list2) | j0(list3) | j0(list4);
        Pair<Integer, Integer> pairV0 = v0(list3);
        androidx.media3.common.a.b bVarN0 = new androidx.media3.common.a.b().j0(str).W(str2).y0(strT).U(str8).t0(i5).A0(iR0).w0(iK0).n0(str3);
        int iD = -1;
        androidx.media3.common.a.b bVarE0 = bVarN0.D0(pairV0 != null ? ((Integer) pairV0.first).intValue() : -1).E0(pairV0 != null ? ((Integer) pairV0.second).intValue() : -1);
        if (x5.v.t(strT)) {
            bVarE0.F0(i).h0(i2).f0(f2);
        } else if (x5.v.o(strT)) {
            bVarE0.T(i3).z0(i4);
        } else if (x5.v.s(strT)) {
            if ("application/cea-608".equals(strT)) {
                iD = C(list2);
            } else if ("application/cea-708".equals(strT)) {
                iD = D(list2);
            }
            bVarE0.Q(iD);
        } else if (x5.v.q(strT)) {
            bVarE0.F0(i).h0(i2);
        }
        return bVarE0.P();
    }

    protected h e0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String strNextText = null;
        String strT0 = t0(xmlPullParser, "moreInformationURL", null);
        String strT1 = t0(xmlPullParser, "lang", null);
        String strNextText2 = null;
        String strNextText3 = null;
        while (true) {
            xmlPullParser.next();
            if (e1.f(xmlPullParser, "Title")) {
                strNextText = xmlPullParser.nextText();
            } else if (e1.f(xmlPullParser, "Source")) {
                strNextText2 = xmlPullParser.nextText();
            } else if (e1.f(xmlPullParser, "Copyright")) {
                strNextText3 = xmlPullParser.nextText();
            } else {
                v(xmlPullParser);
            }
            String str = strNextText2;
            String str2 = strNextText;
            String str3 = strNextText3;
            if (e1.d(xmlPullParser, "ProgramInformation")) {
                return new h(str2, str, str3, strT0, strT1);
            }
            strNextText = str2;
            strNextText2 = str;
            strNextText3 = str3;
        }
    }

    protected c f(long j, long j2, long j3, boolean z, long j4, long j5, long j10, long j11, h hVar, o oVar, l lVar, Uri uri, List<g> list) {
        return new c(j, j2, j3, z, j4, j5, j10, j11, hVar, oVar, lVar, uri, list);
    }

    protected i f0(XmlPullParser xmlPullParser, String str, String str2) {
        long j;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        long j2 = -1;
        if (attributeValue2 != null) {
            String[] strArrSplit = attributeValue2.split("-");
            j = Long.parseLong(strArrSplit[0]);
            if (strArrSplit.length == 2) {
                j2 = (Long.parseLong(strArrSplit[1]) - j) + 1;
            }
        } else {
            j = 0;
        }
        return h(attributeValue, j, j2);
    }

    protected g g(String str, long j, List<j6.a> list, List<f> list2, e eVar) {
        return new g(str, j, list, list2, eVar);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x025f A[LOOP:0: B:3:0x007a->B:56:0x025f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x0204 A[EDGE_INSN: B:57:0x0204->B:46:0x0204 BREAK  A[LOOP:0: B:3:0x007a->B:56:0x025f], SYNTHETIC] */
    protected a g0(XmlPullParser xmlPullParser, List<b> list, String str, String str2, String str3, String str4, int i, int i2, float f2, int i3, int i4, String str5, List<e> list2, List<e> list3, List<e> list4, List<e> list5, k kVar, long j, long j2, long j3, long j4, long j5, boolean z) throws XmlPullParserException, IOException {
        ArrayList arrayList;
        String str6;
        long j10;
        int iZ;
        k kVarL0;
        ArrayList arrayList2;
        ArrayList arrayList3;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        String attributeValue = xmlPullParser2.getAttributeValue(null, "id");
        int iW = W(xmlPullParser2, "bandwidth", -1);
        String strT0 = t0(xmlPullParser2, "mimeType", str);
        String strT1 = t0(xmlPullParser2, "codecs", str2);
        String strT2 = t0(xmlPullParser2, "scte214:supplementalCodecs", str3);
        String strT3 = t0(xmlPullParser2, "scte214:supplementalProfiles", str4);
        int iW2 = W(xmlPullParser2, "width", i);
        int iW3 = W(xmlPullParser2, "height", i2);
        float fU = U(xmlPullParser2, f2);
        int iW4 = W(xmlPullParser2, "audioSamplingRate", i4);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList(list4);
        ArrayList arrayList7 = new ArrayList(list5);
        int i5 = i3;
        long j11 = j4;
        String str7 = null;
        boolean z2 = false;
        k kVar2 = kVar;
        long jA = j3;
        ArrayList arrayList8 = new ArrayList();
        while (true) {
            xmlPullParser2.next();
            arrayList = arrayList4;
            if (e1.f(xmlPullParser2, "BaseURL")) {
                if (!z2) {
                    jA = A(xmlPullParser2, jA);
                    z2 = true;
                }
                str6 = attributeValue;
                arrayList8.addAll(B(xmlPullParser2, list, z));
                iZ = i5;
                z2 = z2;
                kVarL0 = kVar2;
            } else {
                k kVar3 = kVar2;
                str6 = attributeValue;
                if (e1.f(xmlPullParser2, "AudioChannelConfiguration")) {
                    kVarL0 = kVar3;
                    iZ = z(xmlPullParser2, strT1);
                    z2 = z2;
                } else if (e1.f(xmlPullParser2, "SegmentBase")) {
                    arrayList = arrayList;
                    xmlPullParser2 = xmlPullParser2;
                    arrayList6 = arrayList6;
                    arrayList3 = arrayList8;
                    j11 = j11;
                    strT1 = strT1;
                    iW = iW;
                    iZ = i5;
                    str7 = str7;
                    z2 = z2;
                    kVarL0 = l0(xmlPullParser2, (k.e) kVar3);
                    arrayList7 = arrayList7;
                    j10 = jA;
                    arrayList2 = arrayList3;
                } else if (e1.f(xmlPullParser2, "SegmentList")) {
                    long j12 = jA;
                    long jA2 = A(xmlPullParser2, j11);
                    arrayList = arrayList;
                    arrayList2 = arrayList8;
                    iW = iW;
                    arrayList5 = arrayList5;
                    k.b bVarM0 = m0(xmlPullParser2, (k.b) kVar3, j, j2, j12, jA2, j5);
                    xmlPullParser2 = xmlPullParser2;
                    strT1 = strT1;
                    str7 = str7;
                    z2 = z2;
                    arrayList7 = arrayList7;
                    j10 = j12;
                    iZ = i5;
                    kVarL0 = bVarM0;
                    arrayList6 = arrayList6;
                    j11 = jA2;
                } else {
                    arrayList = arrayList;
                    ArrayList arrayList9 = arrayList6;
                    ArrayList arrayList10 = arrayList7;
                    ArrayList arrayList11 = arrayList8;
                    j10 = jA;
                    iW = iW;
                    arrayList5 = arrayList5;
                    if (e1.f(xmlPullParser2, "SegmentTemplate")) {
                        long jA3 = A(xmlPullParser2, j11);
                        strT1 = strT1;
                        k.c cVarN0 = n0(xmlPullParser2, (k.c) kVar3, list5, j, j2, j10, jA3, j5);
                        xmlPullParser2 = xmlPullParser2;
                        str7 = str7;
                        z2 = z2;
                        arrayList7 = arrayList10;
                        j10 = j10;
                        iZ = i5;
                        kVarL0 = cVarN0;
                        arrayList6 = arrayList9;
                        j11 = jA3;
                        arrayList2 = arrayList11;
                    } else {
                        xmlPullParser2 = xmlPullParser2;
                        strT1 = strT1;
                        if (e1.f(xmlPullParser2, "ContentProtection")) {
                            Pair<String, DrmInitData.SchemeData> pairE = E(xmlPullParser);
                            Object obj = pairE.first;
                            if (obj != null) {
                                str7 = (String) obj;
                            }
                            Object obj2 = pairE.second;
                            if (obj2 != null) {
                                arrayList.add((DrmInitData.SchemeData) obj2);
                            }
                            str7 = str7;
                            arrayList6 = arrayList9;
                            arrayList7 = arrayList10;
                        } else {
                            if (e1.f(xmlPullParser2, "InbandEventStream")) {
                                arrayList5.add(H(xmlPullParser2, "InbandEventStream"));
                                arrayList6 = arrayList9;
                            } else {
                                if (e1.f(xmlPullParser2, "EssentialProperty")) {
                                    arrayList6 = arrayList9;
                                    arrayList6.add(H(xmlPullParser2, "EssentialProperty"));
                                } else {
                                    arrayList6 = arrayList9;
                                    if (e1.f(xmlPullParser2, "SupplementalProperty")) {
                                        arrayList7 = arrayList10;
                                        arrayList7.add(H(xmlPullParser2, "SupplementalProperty"));
                                    } else {
                                        arrayList7 = arrayList10;
                                        v(xmlPullParser2);
                                    }
                                }
                                str7 = str7;
                            }
                            arrayList7 = arrayList10;
                            str7 = str7;
                        }
                        iZ = i5;
                        kVarL0 = kVar3;
                        arrayList2 = arrayList11;
                    }
                }
                if (e1.d(xmlPullParser2, "Representation")) {
                    break;
                }
                int i10 = iW2;
                ArrayList arrayList12 = arrayList5;
                String str8 = strT3;
                iW2 = i10;
                arrayList5 = arrayList12;
                arrayList6 = arrayList6;
                arrayList7 = arrayList7;
                arrayList4 = arrayList;
                kVar2 = kVarL0;
                jA = j10;
                j11 = j11;
                arrayList8 = arrayList2;
                strT1 = strT1;
                z2 = z2;
                str7 = str7;
                i5 = iZ;
                strT2 = strT2;
                strT3 = str8;
                attributeValue = str6;
                iW = iW;
                xmlPullParser2 = xmlPullParser2;
            }
            arrayList3 = arrayList8;
            j10 = jA;
            arrayList2 = arrayList3;
            if (e1.d(xmlPullParser2, "Representation")) {
                break;
                break;
            }
            int i11 = iW2;
            ArrayList arrayList13 = arrayList5;
            String str9 = strT3;
            iW2 = i11;
            arrayList5 = arrayList13;
            arrayList6 = arrayList6;
            arrayList7 = arrayList7;
            arrayList4 = arrayList;
            kVar2 = kVarL0;
            jA = j10;
            j11 = j11;
            arrayList8 = arrayList2;
            strT1 = strT1;
            z2 = z2;
            str7 = str7;
            i5 = iZ;
            strT2 = strT2;
            strT3 = str9;
            attributeValue = str6;
            iW = iW;
            xmlPullParser2 = xmlPullParser2;
        }
        ArrayList arrayList14 = arrayList5;
        String str10 = strT3;
        ArrayList arrayList15 = arrayList;
        String str11 = strT2;
        List<e> list6 = arrayList7;
        List<e> list7 = arrayList6;
        androidx.media3.common.a aVarE = e(str6, strT0, iW2, iW3, fU, iZ, iW4, iW, str5, list2, list3, strT1, str11, str10, list7, list6);
        if (kVarL0 == null) {
            kVarL0 = new k.e();
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        List list8 = arrayList2;
        if (zIsEmpty) {
            list8 = list;
        }
        return new a(aVarE, list8, kVarL0, str7, arrayList15, arrayList14, list7, list6, -1L);
    }

    protected i h(String str, long j, long j2) {
        return new i(str, j, j2);
    }

    protected int h0(List<e> list) {
        int iW0;
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            e eVar = list.get(i2);
            if (com.google.common.base.c.a("urn:mpeg:dash:role:2011", eVar.a)) {
                iW0 = i0(eVar.b);
            } else {
                if (com.google.common.base.c.a("urn:tva:metadata:cs:AudioPurposeCS:2007", eVar.a)) {
                    iW0 = w0(eVar.b);
                }
            }
            i |= iW0;
        }
        return i;
    }

    protected j i(a aVar, String str, List<q> list, String str2, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<e> arrayList2) {
        androidx.media3.common.a.b bVarB = aVar.a.b();
        if (str == null || !list.isEmpty()) {
            bVarB.m0(list);
        } else {
            bVarB.l0(str);
        }
        String str3 = aVar.d;
        if (str3 != null) {
            str2 = str3;
        }
        ArrayList<DrmInitData.SchemeData> arrayList3 = aVar.e;
        arrayList3.addAll(arrayList);
        if (!arrayList3.isEmpty()) {
            q(arrayList3);
            r(arrayList3);
            bVarB.c0(new DrmInitData(str2, arrayList3));
        }
        ArrayList<e> arrayList4 = aVar.f;
        arrayList4.addAll(arrayList2);
        return j.o(aVar.g, bVarB.P(), aVar.b, aVar.c, arrayList4, aVar.h, aVar.i, null);
    }

    protected int i0(String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
            case "subtitle":
            case "forced_subtitle":
            case "forced-subtitle":
                return BmTrackAnimation.TRACK_MOVE_FORWARD;
            case "description":
                return 512;
            case "enhanced-audio-intelligibility":
                return 2048;
            case "alternate":
                return 2;
            case "dub":
                return 16;
            case "main":
                return 1;
            case "sign":
                return 256;
            case "caption":
                return 64;
            case "commentary":
                return 8;
            case "emergency":
                return 32;
            case "supplementary":
                return 4;
            default:
                return 0;
        }
    }

    protected k.b j(i iVar, long j, long j2, long j3, long j4, List<k.d> list, long j5, List<i> list2, long j10, long j11) {
        return new k.b(iVar, j, j2, j3, j4, list, j5, list2, t0.U0(j10), t0.U0(j11));
    }

    protected int j0(List<e> list) {
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (com.google.common.base.c.a("http://dashif.org/guidelines/trickmode", list.get(i2).a)) {
                i = 16384;
            }
        }
        return i;
    }

    protected k.c k(i iVar, long j, long j2, long j3, long j4, long j5, List<k.d> list, long j10, n nVar, n nVar2, long j11, long j12) {
        return new k.c(iVar, j, j2, j3, j4, j5, list, j10, nVar, nVar2, t0.U0(j11), t0.U0(j12));
    }

    protected int k0(List<e> list) {
        int iI0 = 0;
        for (int i = 0; i < list.size(); i++) {
            e eVar = list.get(i);
            if (com.google.common.base.c.a("urn:mpeg:dash:role:2011", eVar.a)) {
                iI0 |= i0(eVar.b);
            }
        }
        return iI0;
    }

    protected k.d l(long j, long j2) {
        return new k.d(j, j2);
    }

    protected k.e l0(XmlPullParser xmlPullParser, k.e eVar) throws XmlPullParserException, IOException {
        long jZ = Z(xmlPullParser, "timescale", eVar != null ? eVar.b : 1L);
        long jZ2 = Z(xmlPullParser, "presentationTimeOffset", eVar != null ? eVar.c : 0L);
        long j = eVar != null ? eVar.d : 0L;
        long j2 = eVar != null ? eVar.e : 0L;
        String attributeValue = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue != null) {
            String[] strArrSplit = attributeValue.split("-");
            j = Long.parseLong(strArrSplit[0]);
            j2 = (Long.parseLong(strArrSplit[1]) - j) + 1;
        }
        long j3 = j2;
        i iVarV = eVar != null ? eVar.a : null;
        while (true) {
            xmlPullParser.next();
            if (e1.f(xmlPullParser, "Initialization")) {
                iVarV = V(xmlPullParser);
            } else {
                v(xmlPullParser);
            }
            i iVar = iVarV;
            if (e1.d(xmlPullParser, "SegmentBase")) {
                return m(iVar, jZ, jZ2, j, j3);
            }
            iVarV = iVar;
        }
    }

    protected k.e m(i iVar, long j, long j2, long j3, long j4) {
        return new k.e(iVar, j, j2, j3, j4);
    }

    protected k.b m0(XmlPullParser xmlPullParser, k.b bVar, long j, long j2, long j3, long j4, long j5) throws XmlPullParserException, IOException {
        long j10;
        long jZ = Z(xmlPullParser, "timescale", bVar != null ? bVar.b : 1L);
        long jZ2 = Z(xmlPullParser, "presentationTimeOffset", bVar != null ? bVar.c : 0L);
        long jZ3 = Z(xmlPullParser, "duration", bVar != null ? bVar.e : -9223372036854775807L);
        long jZ4 = Z(xmlPullParser, "startNumber", bVar != null ? bVar.d : 1L);
        long jS = s(j3, j4);
        List<i> arrayList = null;
        i iVarV = null;
        List<k.d> listO0 = null;
        while (true) {
            xmlPullParser.next();
            if (e1.f(xmlPullParser, "Initialization")) {
                iVarV = V(xmlPullParser);
                j10 = jZ;
            } else if (e1.f(xmlPullParser, "SegmentTimeline")) {
                j10 = jZ;
                listO0 = o0(xmlPullParser, j10, j2);
            } else {
                j10 = jZ;
                if (e1.f(xmlPullParser, "SegmentURL")) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(p0(xmlPullParser));
                } else {
                    v(xmlPullParser);
                }
            }
            if (e1.d(xmlPullParser, "SegmentList")) {
                break;
            }
            jZ = j10;
        }
        if (bVar != null) {
            if (iVarV == null) {
                iVarV = bVar.a;
            }
            if (listO0 == null) {
                listO0 = bVar.f;
            }
            if (arrayList == null) {
                arrayList = bVar.j;
            }
        }
        return j(iVarV, j10, jZ2, jZ4, jZ3, listO0, jS, arrayList, j5, j);
    }

    protected o n(String str, String str2) {
        return new o(str, str2);
    }

    protected k.c n0(XmlPullParser xmlPullParser, k.c cVar, List<e> list, long j, long j2, long j3, long j4, long j5) throws XmlPullParserException, IOException {
        long j10;
        d dVar = this;
        long jZ = Z(xmlPullParser, "timescale", cVar != null ? cVar.b : 1L);
        long jZ2 = Z(xmlPullParser, "presentationTimeOffset", cVar != null ? cVar.c : 0L);
        long jZ3 = Z(xmlPullParser, "duration", cVar != null ? cVar.e : -9223372036854775807L);
        long jZ4 = Z(xmlPullParser, "startNumber", cVar != null ? cVar.d : 1L);
        long jY = Y(list);
        long jS = s(j3, j4);
        n nVarX0 = dVar.x0(xmlPullParser, "media", cVar != null ? cVar.k : null);
        n nVarX1 = dVar.x0(xmlPullParser, "initialization", cVar != null ? cVar.j : null);
        i iVarV = null;
        List<k.d> listO0 = null;
        while (true) {
            xmlPullParser.next();
            if (e1.f(xmlPullParser, "Initialization")) {
                iVarV = V(xmlPullParser);
                j10 = jZ;
            } else if (e1.f(xmlPullParser, "SegmentTimeline")) {
                j10 = jZ;
                listO0 = dVar.o0(xmlPullParser, j10, j2);
            } else {
                j10 = jZ;
                v(xmlPullParser);
            }
            if (e1.d(xmlPullParser, "SegmentTemplate")) {
                break;
            }
            dVar = this;
            jS = jS;
            jY = jY;
            jZ4 = jZ4;
            jZ2 = jZ2;
            jZ = j10;
        }
        if (cVar != null) {
            if (iVarV == null) {
                iVarV = cVar.a;
            }
            if (listO0 == null) {
                listO0 = cVar.f;
            }
        }
        return k(iVarV, j10, jZ2, jZ4, jY, jZ3, listO0, jS, nVarX1, nVarX0, j5, j);
    }

    protected List<k.d> o0(XmlPullParser xmlPullParser, long j, long j2) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        long jA = 0;
        long jZ = -9223372036854775807L;
        boolean z = false;
        int iW = 0;
        do {
            xmlPullParser.next();
            if (e1.f(xmlPullParser, "S")) {
                long jZ2 = Z(xmlPullParser, "t", -9223372036854775807L);
                if (z) {
                    ArrayList arrayList2 = arrayList;
                    jA = a(arrayList2, jA, jZ, iW, jZ2);
                    arrayList = arrayList2;
                }
                if (jZ2 != -9223372036854775807L) {
                    jA = jZ2;
                }
                jZ = Z(xmlPullParser, com.baidu.mapsdkplatform.comapi.d.a, -9223372036854775807L);
                iW = W(xmlPullParser, "r", 0);
                z = true;
            } else {
                v(xmlPullParser);
            }
        } while (!e1.d(xmlPullParser, "SegmentTimeline"));
        if (z) {
            a(arrayList, jA, jZ, iW, t0.k1(j2, j, 1000L));
        }
        return arrayList;
    }

    protected i p0(XmlPullParser xmlPullParser) {
        return f0(xmlPullParser, "media", "mediaRange");
    }

    protected int q0(String str) {
        if (str == null) {
            return 0;
        }
        return (str.equals("forced_subtitle") || str.equals("forced-subtitle")) ? 2 : 0;
    }

    protected int r0(List<e> list) {
        int iQ0 = 0;
        for (int i = 0; i < list.size(); i++) {
            e eVar = list.get(i);
            if (com.google.common.base.c.a("urn:mpeg:dash:role:2011", eVar.a)) {
                iQ0 |= q0(eVar.b);
            }
        }
        return iQ0;
    }

    protected l s0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        long jZ = -9223372036854775807L;
        long jZ2 = -9223372036854775807L;
        long jZ3 = -9223372036854775807L;
        float fT = -3.4028235E38f;
        float fT2 = -3.4028235E38f;
        while (true) {
            xmlPullParser.next();
            if (e1.f(xmlPullParser, "Latency")) {
                jZ = Z(xmlPullParser, "target", -9223372036854775807L);
                jZ2 = Z(xmlPullParser, "min", -9223372036854775807L);
                jZ3 = Z(xmlPullParser, "max", -9223372036854775807L);
            } else if (e1.f(xmlPullParser, "PlaybackRate")) {
                fT = T(xmlPullParser, "min", -3.4028235E38f);
                fT2 = T(xmlPullParser, "max", -3.4028235E38f);
            }
            long j = jZ;
            long j2 = jZ2;
            long j3 = jZ3;
            float f2 = fT;
            float f3 = fT2;
            if (e1.d(xmlPullParser, "ServiceDescription")) {
                return new l(j, j2, j3, f2, f3);
            }
            jZ = j;
            jZ2 = j2;
            jZ3 = j3;
            fT = f2;
            fT2 = f3;
        }
    }

    protected Pair<Integer, Integer> v0(List<e> list) {
        String str;
        char c2 = 0;
        for (int i = 0; i < list.size(); i++) {
            e eVar = list.get(i);
            if ((com.google.common.base.c.a("http://dashif.org/thumbnail_tile", eVar.a) || com.google.common.base.c.a("http://dashif.org/guidelines/thumbnail_tile", eVar.a)) && (str = eVar.b) != null) {
                String[] strArrV1 = t0.v1(str, "x");
                if (strArrV1.length != 2) {
                    continue;
                } else {
                    try {
                        return Pair.create(Integer.valueOf(Integer.parseInt(strArrV1[c2])), Integer.valueOf(Integer.parseInt(strArrV1[1])));
                    } catch (NumberFormatException unused) {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // androidx.media3.exoplayer.upstream.o.a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public c parse(Uri uri, InputStream inputStream) throws w, IOException {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.a.newPullParser();
            xmlPullParserNewPullParser.setInput(inputStream, null);
            if (xmlPullParserNewPullParser.next() == 2 && "MPD".equals(xmlPullParserNewPullParser.getName())) {
                return a0(xmlPullParserNewPullParser, uri);
            }
            throw w.c("inputStream does not contain a valid media presentation description", (Throwable) null);
        } catch (XmlPullParserException e2) {
            if (e2.getDetail() instanceof IOException) {
                throw ((IOException) e2.getDetail());
            }
            throw w.c((String) null, e2);
        }
    }

    protected int w0(String str) {
        if (str == null) {
            return 0;
        }
        byte b2 = -1;
        switch (str.hashCode()) {
            case UIMsg.k_event.V_WM_STREET_JUMP /* 49 */:
                if (str.equals("1")) {
                    b2 = 0;
                }
                break;
            case com.baidu.platform.comapi.UIMsg.MsgDefine.V_WM_BASEINDOORMAPMODE /* 50 */:
                if (str.equals("2")) {
                    b2 = 1;
                }
                break;
            case com.baidu.platform.comapi.UIMsg.MsgDefine.V_WM_LONGLINKNETSTATE /* 51 */:
                if (str.equals("3")) {
                    b2 = 2;
                }
                break;
            case 52:
                if (str.equals("4")) {
                    b2 = 3;
                }
                break;
            case 54:
                if (str.equals("6")) {
                    b2 = 4;
                }
                break;
        }
        switch (b2) {
            case 0:
                return 512;
            case 1:
                return 2048;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 1;
            default:
                return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x03cb A[LOOP:0: B:3:0x00a2->B:75:0x03cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:76:0x037b A[EDGE_INSN: B:76:0x037b->B:69:0x037b BREAK  A[LOOP:0: B:3:0x00a2->B:75:0x03cb], SYNTHETIC] */
    protected j6.a x(XmlPullParser xmlPullParser, List<b> list, k kVar, long j, long j2, long j3, long j4, long j5, boolean z) throws XmlPullParserException, IOException {
        String str;
        int i;
        int iO;
        long j10;
        ArrayList arrayList;
        String str2;
        long j11;
        int i2;
        List<q> list2;
        ArrayList arrayList2;
        List<b> list3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        long jZ = Z(xmlPullParser2, "id", -1L);
        int iF = F(xmlPullParser);
        String attributeValue = xmlPullParser2.getAttributeValue(null, "mimeType");
        String attributeValue2 = xmlPullParser2.getAttributeValue(null, "codecs");
        String attributeValue3 = xmlPullParser2.getAttributeValue(null, "scte214:supplementalCodecs");
        String attributeValue4 = xmlPullParser2.getAttributeValue(null, "scte214:supplementalProfiles");
        int iW = W(xmlPullParser2, "width", -1);
        int iW2 = W(xmlPullParser2, "height", -1);
        float fU = U(xmlPullParser2, -1.0f);
        int iW3 = W(xmlPullParser2, "audioSamplingRate", -1);
        String str3 = "lang";
        String attributeValue5 = xmlPullParser2.getAttributeValue(null, "lang");
        String attributeValue6 = xmlPullParser2.getAttributeValue(null, "label");
        List<q> arrayList9 = new ArrayList<>();
        ArrayList<DrmInitData.SchemeData> arrayList10 = new ArrayList<>();
        ArrayList<e> arrayList11 = new ArrayList<>();
        List<q> list4 = arrayList9;
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList<e> arrayList15 = arrayList11;
        ArrayList arrayList16 = new ArrayList();
        String str4 = attributeValue;
        ArrayList arrayList17 = new ArrayList();
        long j12 = j3;
        String str5 = attributeValue4;
        int i3 = iW;
        int i4 = iW2;
        float f2 = fU;
        int iO2 = iF;
        String str6 = attributeValue5;
        boolean z2 = false;
        int iZ = -1;
        String str7 = null;
        k kVarN0 = kVar;
        String str8 = attributeValue3;
        long jA = j2;
        ArrayList arrayList18 = new ArrayList();
        while (true) {
            xmlPullParser2.next();
            iZ = iZ;
            if (e1.f(xmlPullParser2, "BaseURL")) {
                if (!z2) {
                    jA = A(xmlPullParser2, jA);
                    z2 = true;
                }
                arrayList18.addAll(B(xmlPullParser2, list, z));
                List<q> list5 = list4;
                arrayList14 = arrayList14;
                list2 = list5;
                iZ = iZ;
                jA = jA;
                arrayList7 = arrayList18;
                arrayList10 = arrayList10;
                str3 = str3;
                arrayList12 = arrayList12;
                kVarN0 = kVarN0;
                arrayList17 = arrayList17;
                arrayList16 = arrayList16;
                iW3 = iW3;
                arrayList15 = arrayList15;
            } else {
                jA = jA;
                if (e1.f(xmlPullParser2, "ContentProtection")) {
                    Pair<String, DrmInitData.SchemeData> pairE = E(xmlPullParser);
                    arrayList6 = arrayList18;
                    Object obj = pairE.first;
                    if (obj != null) {
                        str7 = (String) obj;
                    }
                    Object obj2 = pairE.second;
                    if (obj2 != null) {
                        arrayList10.add((DrmInitData.SchemeData) obj2);
                    }
                    List<q> list6 = list4;
                    arrayList14 = arrayList14;
                    list2 = list6;
                    iZ = iZ;
                } else {
                    ArrayList arrayList19 = arrayList18;
                    if (e1.f(xmlPullParser2, "ContentComponent")) {
                        String strP = p(str6, xmlPullParser2.getAttributeValue(null, str3));
                        iO2 = o(iO2, F(xmlPullParser));
                        list2 = list4;
                        iZ = iZ;
                        str6 = strP;
                    } else {
                        if (e1.f(xmlPullParser2, "Role")) {
                            arrayList13.add(H(xmlPullParser2, "Role"));
                        } else {
                            if (e1.f(xmlPullParser2, "AudioChannelConfiguration")) {
                                list2 = list4;
                                iZ = z(xmlPullParser2, attributeValue2);
                            } else if (e1.f(xmlPullParser2, "Accessibility")) {
                                arrayList12.add(H(xmlPullParser2, "Accessibility"));
                            } else if (e1.f(xmlPullParser2, "EssentialProperty")) {
                                arrayList14.add(H(xmlPullParser2, "EssentialProperty"));
                            } else if (e1.f(xmlPullParser2, "SupplementalProperty")) {
                                arrayList16.add(H(xmlPullParser2, "SupplementalProperty"));
                            } else {
                                if (e1.f(xmlPullParser2, "Representation")) {
                                    if (arrayList19.isEmpty()) {
                                        list3 = list;
                                        arrayList3 = arrayList19;
                                    } else {
                                        ArrayList arrayList20 = arrayList19;
                                        arrayList3 = arrayList20;
                                        list3 = arrayList20;
                                    }
                                    a aVarG0 = g0(xmlPullParser2, list3, str4, attributeValue2, str8, str5, i3, i4, f2, iZ, iW3, str6, arrayList13, arrayList12, arrayList14, arrayList16, kVarN0, j4, j, jA, j12, j5, z);
                                    str4 = str4;
                                    str8 = str8;
                                    str5 = str5;
                                    i4 = i4;
                                    f2 = f2;
                                    kVarN0 = kVarN0;
                                    arrayList13 = arrayList13;
                                    arrayList14 = arrayList14;
                                    str2 = attributeValue2;
                                    arrayList12 = arrayList12;
                                    iW3 = iW3;
                                    i3 = i3;
                                    iO = o(iO2, x5.v.k(aVarG0.a.o));
                                    ArrayList arrayList21 = arrayList17;
                                    arrayList21.add(aVarG0);
                                    xmlPullParser2 = xmlPullParser2;
                                    jA = jA;
                                    arrayList17 = arrayList21;
                                    arrayList16 = arrayList16;
                                    str6 = str6;
                                    arrayList2 = arrayList3;
                                } else {
                                    str3 = str3;
                                    arrayList12 = arrayList12;
                                    list4 = list4;
                                    arrayList15 = arrayList15;
                                    ArrayList arrayList22 = arrayList16;
                                    arrayList14 = arrayList14;
                                    str = str6;
                                    iW3 = iW3;
                                    ArrayList arrayList23 = arrayList17;
                                    i = iZ;
                                    XmlPullParser xmlPullParser3 = xmlPullParser2;
                                    iO = iO2;
                                    j10 = jA;
                                    arrayList10 = arrayList10;
                                    kVarN0 = kVarN0;
                                    arrayList = arrayList19;
                                    arrayList13 = arrayList13;
                                    str2 = attributeValue2;
                                    j11 = j12;
                                    if (e1.f(xmlPullParser3, "SegmentBase")) {
                                        xmlPullParser2 = xmlPullParser3;
                                        kVarN0 = l0(xmlPullParser3, (k.e) kVarN0);
                                        j12 = j11;
                                        jA = j10;
                                        arrayList17 = arrayList23;
                                        arrayList16 = arrayList22;
                                        str6 = str;
                                        iZ = i;
                                        arrayList2 = arrayList;
                                    } else if (e1.f(xmlPullParser3, "SegmentList")) {
                                        long jA2 = A(xmlPullParser3, j11);
                                        arrayList17 = arrayList23;
                                        xmlPullParser2 = xmlPullParser;
                                        kVarN0 = m0(xmlPullParser2, (k.b) kVarN0, j4, j, j10, jA2, j5);
                                        jA = j10;
                                        arrayList16 = arrayList22;
                                        iZ = i;
                                        iO2 = iO;
                                        arrayList15 = arrayList15;
                                        j12 = jA2;
                                        str6 = str;
                                        list2 = list4;
                                        arrayList8 = arrayList;
                                    } else {
                                        i2 = iO;
                                        xmlPullParser2 = xmlPullParser3;
                                        arrayList17 = arrayList23;
                                        if (e1.f(xmlPullParser2, "SegmentTemplate")) {
                                            long jA3 = A(xmlPullParser2, j11);
                                            arrayList16 = arrayList22;
                                            kVarN0 = n0(xmlPullParser2, (k.c) kVarN0, arrayList16, j4, j, j10, jA3, j5);
                                            jA = j10;
                                            iO2 = i2;
                                            list2 = list4;
                                            arrayList15 = arrayList15;
                                            j12 = jA3;
                                            arrayList4 = arrayList;
                                        } else {
                                            arrayList16 = arrayList22;
                                            if (e1.f(xmlPullParser2, "InbandEventStream")) {
                                                arrayList15 = arrayList15;
                                                arrayList15.add(H(xmlPullParser2, "InbandEventStream"));
                                                list2 = list4;
                                                arrayList5 = arrayList;
                                            } else {
                                                arrayList15 = arrayList15;
                                                if (e1.f(xmlPullParser2, "Label")) {
                                                    list2 = list4;
                                                    list2.add(X(xmlPullParser));
                                                    arrayList5 = arrayList;
                                                } else {
                                                    list2 = list4;
                                                    if (e1.e(xmlPullParser2)) {
                                                        arrayList5 = arrayList;
                                                        y(xmlPullParser);
                                                        arrayList5 = arrayList;
                                                    }
                                                }
                                            }
                                            arrayList5 = arrayList;
                                            iO2 = i2;
                                            j12 = j11;
                                            jA = j10;
                                            arrayList4 = arrayList5;
                                        }
                                        str6 = str;
                                        iZ = i;
                                        arrayList8 = arrayList4;
                                    }
                                }
                                list2 = list4;
                                arrayList15 = arrayList15;
                                iO2 = iO;
                                arrayList8 = arrayList2;
                            }
                            if (e1.d(xmlPullParser2, "AdaptationSet")) {
                                break;
                            }
                            ArrayList arrayList24 = arrayList14;
                            list4 = list2;
                            arrayList14 = arrayList24;
                            arrayList17 = arrayList17;
                            arrayList15 = arrayList15;
                            arrayList16 = arrayList16;
                            attributeValue2 = str2;
                            iW3 = iW3;
                            arrayList12 = arrayList12;
                            arrayList13 = arrayList13;
                            arrayList18 = arrayList8;
                            str3 = str3;
                            kVarN0 = kVarN0;
                            arrayList10 = arrayList10;
                        }
                        arrayList10 = arrayList10;
                        kVarN0 = kVarN0;
                        arrayList13 = arrayList13;
                        str2 = attributeValue2;
                        j11 = j12;
                        i2 = iO2;
                        j10 = jA;
                        List<q> list7 = list4;
                        arrayList14 = arrayList14;
                        list2 = list7;
                        str3 = str3;
                        arrayList12 = arrayList12;
                        arrayList17 = arrayList17;
                        arrayList5 = arrayList19;
                        i = iZ;
                        arrayList16 = arrayList16;
                        iW3 = iW3;
                        arrayList15 = arrayList15;
                        str = str6;
                        arrayList5 = arrayList;
                        iO2 = i2;
                        j12 = j11;
                        jA = j10;
                        arrayList4 = arrayList5;
                        str6 = str;
                        iZ = i;
                        arrayList8 = arrayList4;
                        if (e1.d(xmlPullParser2, "AdaptationSet")) {
                            break;
                            break;
                        }
                        ArrayList arrayList25 = arrayList14;
                        list4 = list2;
                        arrayList14 = arrayList25;
                        arrayList17 = arrayList17;
                        arrayList15 = arrayList15;
                        arrayList16 = arrayList16;
                        attributeValue2 = str2;
                        iW3 = iW3;
                        arrayList12 = arrayList12;
                        arrayList13 = arrayList13;
                        arrayList18 = arrayList8;
                        str3 = str3;
                        kVarN0 = kVarN0;
                        arrayList10 = arrayList10;
                    }
                    arrayList6 = arrayList19;
                }
                arrayList7 = arrayList6;
            }
            str2 = attributeValue2;
            arrayList8 = arrayList7;
            if (e1.d(xmlPullParser2, "AdaptationSet")) {
                break;
                break;
            }
            ArrayList arrayList26 = arrayList14;
            list4 = list2;
            arrayList14 = arrayList26;
            arrayList17 = arrayList17;
            arrayList15 = arrayList15;
            arrayList16 = arrayList16;
            attributeValue2 = str2;
            iW3 = iW3;
            arrayList12 = arrayList12;
            arrayList13 = arrayList13;
            arrayList18 = arrayList8;
            str3 = str3;
            kVarN0 = kVarN0;
            arrayList10 = arrayList10;
        }
        List<j> arrayList27 = new ArrayList<>(arrayList17.size());
        int i5 = 0;
        while (i5 < arrayList17.size()) {
            ArrayList<e> arrayList28 = arrayList15;
            List<q> list8 = list2;
            String str9 = attributeValue6;
            arrayList27.add(i((a) arrayList17.get(i5), str9, list8, str7, arrayList10, arrayList28));
            i5++;
            attributeValue6 = str9;
            arrayList15 = arrayList28;
            list2 = list8;
        }
        return b(jZ, iO2, arrayList27, arrayList12, arrayList14, arrayList16);
    }

    protected n x0(XmlPullParser xmlPullParser, String str, n nVar) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? n.b(attributeValue) : nVar;
    }

    protected void y(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        v(xmlPullParser);
    }

    protected o y0(XmlPullParser xmlPullParser) {
        return n(xmlPullParser.getAttributeValue(null, "schemeIdUri"), xmlPullParser.getAttributeValue(null, "value"));
    }

    protected int z(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String strT0 = t0(xmlPullParser, "schemeIdUri", null);
        strT0.getClass();
        int iM = -1;
        switch (strT0) {
            case "urn:dts:dash:audio_channel_configuration:2012":
            case "tag:dts.com,2014:dash:audio_channel_configuration:2012":
                iM = M(xmlPullParser);
                break;
            case "tag:dolby.com,2015:dash:audio_channel_configuration:2015":
                iM = I(xmlPullParser, str);
                break;
            case "urn:mpeg:dash:23003:3:audio_channel_configuration:2011":
                iM = W(xmlPullParser, "value", -1);
                break;
            case "tag:dolby.com,2014:dash:audio_channel_configuration:2011":
            case "urn:dolby:dash:audio_channel_configuration:2011":
                iM = L(xmlPullParser);
                break;
            case "urn:mpeg:mpegB:cicp:ChannelConfiguration":
                iM = b0(xmlPullParser);
                break;
            case "tag:dts.com,2018:uhd:audio_channel_configuration":
                iM = N(xmlPullParser);
                break;
        }
        do {
            xmlPullParser.next();
        } while (!e1.d(xmlPullParser, "AudioChannelConfiguration"));
        return iM;
    }
}
