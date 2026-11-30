package h8;

import android.text.Layout;
import b8.i;
import b8.m;
import b8.s;
import com.google.common.base.p;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import z5.e1;
import z5.k;
import z5.t0;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class d implements s {
    private static final Pattern b = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    private static final Pattern c = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    private static final Pattern d = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    static final Pattern e = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    static final Pattern f = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    private static final Pattern g = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");
    private static final Pattern h = Pattern.compile("^(\\d+) (\\d+)$");
    private static final a i = new a(30.0f, 1, 1);
    private final XmlPullParserFactory a;

    private static final class a {
        final float a;
        final int b;
        final int c;

        a(float f, int i, int i2) {
            this.a = f;
            this.b = i;
            this.c = i2;
        }
    }

    private static final class b {
        final int a;
        final int b;

        b(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    public d() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.a = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e2) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e2);
        }
    }

    private static g d(g gVar) {
        return gVar == null ? new g() : gVar;
    }

    private static boolean e(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    private static Layout.Alignment f(String str) {
        String strF = com.google.common.base.c.f(str);
        strF.getClass();
        switch (strF) {
            case "center":
                return Layout.Alignment.ALIGN_CENTER;
            case "end":
            case "right":
                return Layout.Alignment.ALIGN_OPPOSITE;
            case "left":
            case "start":
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
    }

    private static int g(XmlPullParser xmlPullParser, int i2) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return i2;
        }
        Matcher matcher = h.matcher(attributeValue);
        if (!matcher.matches()) {
            v.h("TtmlParser", "Ignoring malformed cell resolution: " + attributeValue);
            return i2;
        }
        boolean z = true;
        try {
            int i3 = Integer.parseInt((String) p.s(matcher.group(1)));
            int i4 = Integer.parseInt((String) p.s(matcher.group(2)));
            if (i3 == 0 || i4 == 0) {
                z = false;
            }
            p.h(z, "Invalid cell resolution %s %s", i3, i4);
            return i4;
        } catch (NumberFormatException unused) {
            v.h("TtmlParser", "Ignoring malformed cell resolution: " + attributeValue);
            return i2;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: e6.e */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [b8.m] */
    private static void h(String str, g gVar) throws e6.e {
        Matcher matcher;
        String[] strArrV1 = t0.v1(str, "\\s+");
        if (strArrV1.length == 1) {
            matcher = d.matcher(str);
        } else {
            if (strArrV1.length != 2) {
                throw new m("Invalid number of entries for fontSize: " + strArrV1.length + ".");
            }
            matcher = d.matcher(strArrV1[1]);
            v.h("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new m("Invalid expression for fontSize: '" + str + "'.");
        }
        String str2 = (String) p.s(matcher.group(3));
        str2.getClass();
        switch (str2) {
            case "%":
                gVar.C(3);
                break;
            case "em":
                gVar.C(2);
                break;
            case "px":
                gVar.C(1);
                break;
            default:
                throw new m("Invalid unit for fontSize: '" + str2 + "'.");
        }
        gVar.B(Float.parseFloat((String) p.s(matcher.group(1))));
    }

    private static a i(XmlPullParser xmlPullParser) {
        float f2;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i2 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] strArrV1 = t0.v1(attributeValue2, " ");
            p.e(strArrV1.length == 2, "frameRateMultiplier doesn't have 2 parts");
            f2 = Integer.parseInt(strArrV1[0]) / Integer.parseInt(strArrV1[1]);
        } else {
            f2 = 1.0f;
        }
        a aVar = i;
        int i3 = aVar.b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i3 = Integer.parseInt(attributeValue3);
        }
        int i4 = aVar.c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i4 = Integer.parseInt(attributeValue4);
        }
        return new a(i2 * f2, i3, i4);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: e6.e */
    private static Map<String, g> j(XmlPullParser xmlPullParser, Map<String, g> map, int i2, b bVar, Map<String, e> map2, Map<String, String> map3) throws XmlPullParserException, e6.e, IOException {
        do {
            xmlPullParser.next();
            if (e1.f(xmlPullParser, "style")) {
                String strA = e1.a(xmlPullParser, "style");
                g gVarO = o(xmlPullParser, new g());
                if (strA != null) {
                    for (String str : p(strA)) {
                        gVarO.a(map.get(str));
                    }
                }
                String strH = gVarO.h();
                if (strH != null) {
                    map.put(strH, gVarO);
                }
            } else if (e1.f(xmlPullParser, "region")) {
                e eVarM = m(xmlPullParser, i2, bVar, map);
                if (eVarM != null) {
                    map2.put(eVarM.a, eVarM);
                }
            } else if (e1.f(xmlPullParser, "metadata")) {
                k(xmlPullParser, map3);
            }
        } while (!e1.d(xmlPullParser, "head"));
        return map;
    }

    private static void k(XmlPullParser xmlPullParser, Map<String, String> map) throws XmlPullParserException, IOException {
        String strA;
        do {
            xmlPullParser.next();
            if (e1.f(xmlPullParser, "image") && (strA = e1.a(xmlPullParser, "id")) != null) {
                map.put(strA, xmlPullParser.nextText());
            }
        } while (!e1.d(xmlPullParser, "metadata"));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: e6.e */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [b8.m] */
    private static c l(XmlPullParser xmlPullParser, c cVar, Map<String, e> map, a aVar) throws e6.e {
        XmlPullParser xmlPullParser2 = xmlPullParser;
        int attributeCount = xmlPullParser2.getAttributeCount();
        String strSubstring = null;
        g gVarO = o(xmlPullParser2, null);
        long jQ = -9223372036854775807L;
        long jQ2 = -9223372036854775807L;
        long jQ3 = -9223372036854775807L;
        String[] strArr = null;
        String str = "";
        int i2 = 0;
        while (i2 < attributeCount) {
            String attributeName = xmlPullParser2.getAttributeName(i2);
            int i3 = attributeCount;
            String attributeValue = xmlPullParser2.getAttributeValue(i2);
            attributeName.getClass();
            switch (attributeName) {
                case "region":
                    if (map.containsKey(attributeValue)) {
                        str = attributeValue;
                        continue;
                    }
                    i2++;
                    xmlPullParser2 = xmlPullParser;
                    attributeCount = i3;
                    break;
                case "dur":
                    jQ3 = q(attributeValue, aVar);
                    break;
                case "end":
                    jQ2 = q(attributeValue, aVar);
                    break;
                case "begin":
                    jQ = q(attributeValue, aVar);
                    break;
                case "style":
                    String[] strArrP = p(attributeValue);
                    if (strArrP.length > 0) {
                        strArr = strArrP;
                        break;
                    }
                    break;
                case "backgroundImage":
                    if (attributeValue.startsWith("#")) {
                        strSubstring = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
            i2++;
            xmlPullParser2 = xmlPullParser;
            attributeCount = i3;
        }
        if (cVar != null) {
            long j = cVar.d;
            if (j != -9223372036854775807L) {
                if (jQ != -9223372036854775807L) {
                    jQ += j;
                }
                if (jQ2 != -9223372036854775807L) {
                    jQ2 += j;
                }
            }
        }
        long j2 = jQ;
        if (jQ2 == -9223372036854775807L) {
            if (jQ3 != -9223372036854775807L) {
                jQ2 = j2 + jQ3;
            } else if (cVar != null) {
                long j3 = cVar.e;
                if (j3 != -9223372036854775807L) {
                    jQ2 = j3;
                }
            }
        }
        return c.c(xmlPullParser.getName(), j2, jQ2, gVarO, strArr, str, strSubstring, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:69:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:90:0x023d  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static e m(XmlPullParser xmlPullParser, int i2, b bVar, Map<String, g> map) {
        float f2;
        float f3;
        float f4;
        float f5;
        float f10;
        float f11;
        int i3;
        float f12;
        float f13;
        String strA;
        g gVar;
        String strA2;
        g gVar2;
        String strA3 = e1.a(xmlPullParser, "id");
        if (strA3 == null) {
            return null;
        }
        String strA4 = e1.a(xmlPullParser, "origin");
        if (strA4 == null && (strA2 = e1.a(xmlPullParser, "style")) != null && (gVar2 = map.get(strA2)) != null) {
            strA4 = gVar2.j();
        }
        int i4 = 2;
        if (strA4 != null) {
            Matcher matcher = f.matcher(strA4);
            Matcher matcher2 = g.matcher(strA4);
            if (matcher.matches()) {
                try {
                    f3 = Float.parseFloat((String) p.s(matcher.group(1))) / 100.0f;
                    f2 = Float.parseFloat((String) p.s(matcher.group(2))) / 100.0f;
                } catch (NumberFormatException unused) {
                    v.h("TtmlParser", "Ignoring region with malformed origin: " + strA4);
                    return null;
                }
            } else {
                if (!matcher2.matches()) {
                    v.h("TtmlParser", "Ignoring region with unsupported origin: " + strA4);
                    return null;
                }
                if (bVar == null) {
                    v.h("TtmlParser", "Ignoring region with missing tts:extent: " + strA4);
                    return null;
                }
                try {
                    int i5 = Integer.parseInt((String) p.s(matcher2.group(1)));
                    int i10 = Integer.parseInt((String) p.s(matcher2.group(2)));
                    float f14 = i5 / bVar.a;
                    float f15 = i10 / bVar.b;
                    f3 = f14;
                    f2 = f15;
                } catch (NumberFormatException unused2) {
                    v.h("TtmlParser", "Ignoring region with malformed origin: " + strA4);
                    return null;
                }
            }
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        String strA5 = e1.a(xmlPullParser, "extent");
        if (strA5 == null && (strA = e1.a(xmlPullParser, "style")) != null && (gVar = map.get(strA)) != null) {
            strA5 = gVar.c();
        }
        if (strA5 != null) {
            Matcher matcher3 = f.matcher(strA5);
            Matcher matcher4 = g.matcher(strA5);
            f4 = 1.0f;
            if (matcher3.matches()) {
                try {
                    f5 = Float.parseFloat((String) p.s(matcher3.group(1))) / 100.0f;
                    f13 = Float.parseFloat((String) p.s(matcher3.group(2))) / 100.0f;
                } catch (NumberFormatException unused3) {
                    v.h("TtmlParser", "Ignoring region with malformed extent: " + strA4);
                    return null;
                }
            } else {
                if (!matcher4.matches()) {
                    v.h("TtmlParser", "Ignoring region with unsupported extent: " + strA4);
                    return null;
                }
                if (bVar == null) {
                    v.h("TtmlParser", "Ignoring region with missing tts:extent: " + strA4);
                    return null;
                }
                try {
                    int i11 = Integer.parseInt((String) p.s(matcher4.group(1)));
                    int i12 = Integer.parseInt((String) p.s(matcher4.group(2)));
                    float f16 = i11 / bVar.a;
                    f13 = i12 / bVar.b;
                    f5 = f16;
                } catch (NumberFormatException unused4) {
                    v.h("TtmlParser", "Ignoring region with malformed extent: " + strA4);
                    return null;
                }
            }
            f10 = f13;
        } else {
            f4 = 1.0f;
            f5 = 1.0f;
            f10 = 1.0f;
        }
        String strA6 = e1.a(xmlPullParser, "displayAlign");
        int i13 = 0;
        if (strA6 != null) {
            String strF = com.google.common.base.c.f(strA6);
            strF.getClass();
            if (strF.equals("center")) {
                f12 = f2 + (f10 / 2.0f);
                i4 = 1;
            } else if (strF.equals("after")) {
                f12 = f2 + f10;
            } else {
                i2 = i2;
                i4 = 2;
                f11 = f2;
                i4 = 0;
            }
            f11 = f12;
        } else {
            i2 = i2;
            i4 = 2;
            f11 = f2;
            i4 = 0;
        }
        float f17 = f4 / i2;
        String strA7 = e1.a(xmlPullParser, "writingMode");
        if (strA7 != null) {
            String strF2 = com.google.common.base.c.f(strA7);
            strF2.getClass();
            switch (strF2.hashCode()) {
                case 3694:
                    if (!strF2.equals("tb")) {
                        i13 = -1;
                    }
                    break;
                case 3553396:
                    i13 = !strF2.equals("tblr") ? -1 : 1;
                    break;
                case 3553576:
                    i13 = !strF2.equals("tbrl") ? -1 : i4;
                    break;
                default:
                    i13 = -1;
                    break;
            }
            switch (i13) {
                case 0:
                case 1:
                    i3 = i4;
                    break;
                case 2:
                    i3 = 1;
                    break;
                default:
                    i3 = Integer.MIN_VALUE;
                    break;
            }
        } else {
            i3 = Integer.MIN_VALUE;
        }
        return new e(strA3, f3, f11, 0, i4, f5, f10, 1, f17, i3);
    }

    private static float n(String str) {
        Matcher matcher = e.matcher(str);
        if (!matcher.matches()) {
            v.h("TtmlParser", "Invalid value for shear: " + str);
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) p.s(matcher.group(1)))));
        } catch (NumberFormatException e2) {
            v.i("TtmlParser", "Failed to parse shear: " + str, e2);
            return Float.MAX_VALUE;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: e6.e */
    private static g o(XmlPullParser xmlPullParser, g gVar) throws e6.e {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            String attributeValue = xmlPullParser.getAttributeValue(i2);
            String attributeName = xmlPullParser.getAttributeName(i2);
            attributeName.getClass();
            switch (attributeName) {
                case "fontStyle":
                    gVar = d(gVar).E("italic".equalsIgnoreCase(attributeValue));
                    break;
                case "extent":
                    gVar = d(gVar).y(attributeValue);
                    break;
                case "fontFamily":
                    gVar = d(gVar).A(attributeValue);
                    break;
                case "textAlign":
                    gVar = d(gVar).L(f(attributeValue));
                    break;
                case "origin":
                    gVar = d(gVar).H(attributeValue);
                    break;
                case "textDecoration":
                    String strF = com.google.common.base.c.f(attributeValue);
                    strF.getClass();
                    switch (strF) {
                        case "nounderline":
                            gVar = d(gVar).O(false);
                            break;
                        case "underline":
                            gVar = d(gVar).O(true);
                            break;
                        case "nolinethrough":
                            gVar = d(gVar).F(false);
                            break;
                        case "linethrough":
                            gVar = d(gVar).F(true);
                            break;
                    }
                    break;
                case "fontWeight":
                    gVar = d(gVar).x("bold".equalsIgnoreCase(attributeValue));
                    break;
                case "id":
                    if (!"style".equals(xmlPullParser.getName())) {
                        break;
                    } else {
                        gVar = d(gVar).D(attributeValue);
                        break;
                    }
                    break;
                case "ruby":
                    String strF2 = com.google.common.base.c.f(attributeValue);
                    strF2.getClass();
                    switch (strF2) {
                        case "baseContainer":
                        case "base":
                            gVar = d(gVar).J(2);
                            break;
                        case "container":
                            gVar = d(gVar).J(1);
                            break;
                        case "delimiter":
                            gVar = d(gVar).J(4);
                            break;
                        case "textContainer":
                        case "text":
                            gVar = d(gVar).J(3);
                            break;
                    }
                    break;
                case "color":
                    gVar = d(gVar);
                    try {
                        gVar.z(k.c(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused) {
                        v.h("TtmlParser", "Failed parsing color value: " + attributeValue);
                        break;
                    }
                    break;
                case "shear":
                    gVar = d(gVar).K(n(attributeValue));
                    break;
                case "textCombine":
                    String strF3 = com.google.common.base.c.f(attributeValue);
                    strF3.getClass();
                    if (!strF3.equals("all")) {
                        if (strF3.equals("none")) {
                            gVar = d(gVar).M(false);
                        }
                        break;
                    } else {
                        gVar = d(gVar).M(true);
                        break;
                    }
                    break;
                case "fontSize":
                    try {
                        gVar = d(gVar);
                        h(attributeValue, gVar);
                        break;
                    } catch (m unused2) {
                        v.h("TtmlParser", "Failed parsing fontSize value: " + attributeValue);
                        break;
                    }
                    break;
                case "textEmphasis":
                    gVar = d(gVar).N(h8.b.a(attributeValue));
                    break;
                case "rubyPosition":
                    String strF4 = com.google.common.base.c.f(attributeValue);
                    strF4.getClass();
                    if (!strF4.equals("before")) {
                        if (strF4.equals("after")) {
                            gVar = d(gVar).I(2);
                        }
                        break;
                    } else {
                        gVar = d(gVar).I(1);
                        break;
                    }
                    break;
                case "backgroundColor":
                    gVar = d(gVar);
                    try {
                        gVar.w(k.c(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused3) {
                        v.h("TtmlParser", "Failed parsing background value: " + attributeValue);
                        break;
                    }
                    break;
                case "multiRowAlign":
                    gVar = d(gVar).G(f(attributeValue));
                    break;
            }
        }
        return gVar;
    }

    private static String[] p(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : t0.v1(strTrim, "\\s+");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: e6.e */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [b8.m] */
    private static long q(String str, a aVar) throws e6.e {
        double d2;
        double d3;
        Matcher matcher = b.matcher(str);
        if (matcher.matches()) {
            double d4 = (Long.parseLong((String) p.s(matcher.group(1))) * 3600) + (Long.parseLong((String) p.s(matcher.group(2))) * 60) + Long.parseLong((String) p.s(matcher.group(3)));
            String strGroup = matcher.group(4);
            double d5 = d4 + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d);
            String strGroup2 = matcher.group(5);
            double d6 = d5 + (strGroup2 != null ? Long.parseLong(strGroup2) / aVar.a : 0.0d);
            String strGroup3 = matcher.group(6);
            return (long) ((d6 + (strGroup3 != null ? (Long.parseLong(strGroup3) / ((double) aVar.b)) / ((double) aVar.a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = c.matcher(str);
        if (!matcher2.matches()) {
            throw new m("Malformed time expression: " + str);
        }
        double d10 = Double.parseDouble((String) p.s(matcher2.group(1)));
        String str2 = (String) p.s(matcher2.group(2));
        str2.getClass();
        switch (str2) {
            case "f":
                d2 = aVar.a;
                d10 /= d2;
                return (long) (d10 * 1000000.0d);
            case "h":
                d3 = 3600.0d;
                break;
            case "m":
                d3 = 60.0d;
                break;
            case "t":
                d2 = aVar.c;
                d10 /= d2;
                return (long) (d10 * 1000000.0d);
            case "ms":
                d2 = 1000.0d;
                d10 /= d2;
                return (long) (d10 * 1000000.0d);
            default:
                return (long) (d10 * 1000000.0d);
        }
        d10 *= d3;
        return (long) (d10 * 1000000.0d);
    }

    private static b r(XmlPullParser xmlPullParser) {
        String strA = e1.a(xmlPullParser, "extent");
        if (strA == null) {
            return null;
        }
        Matcher matcher = g.matcher(strA);
        if (!matcher.matches()) {
            v.h("TtmlParser", "Ignoring non-pixel tts extent: " + strA);
            return null;
        }
        try {
            return new b(Integer.parseInt((String) p.s(matcher.group(1))), Integer.parseInt((String) p.s(matcher.group(2))));
        } catch (NumberFormatException unused) {
            v.h("TtmlParser", "Ignoring malformed tts extent: " + strA);
            return null;
        }
    }

    @Override // b8.s
    public void a(byte[] bArr, int i2, int i3, s.b bVar, z5.m<b8.e> mVar) {
        i.c(c(bArr, i2, i3), bVar, mVar);
    }

    @Override // b8.s
    public int b() {
        return 1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: e6.e */
    @Override // b8.s
    public b8.k c(byte[] bArr, int i2, int i3) throws e6.e {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.a.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new e(""));
            h hVar = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i2, i3), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            int i4 = 0;
            int iG = 15;
            a aVarI = i;
            b bVarR = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                c cVar = (c) arrayDeque.peek();
                if (i4 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            aVarI = i(xmlPullParserNewPullParser);
                            iG = g(xmlPullParserNewPullParser, 15);
                            bVarR = r(xmlPullParserNewPullParser);
                        }
                        a aVar = aVarI;
                        b bVar = bVarR;
                        int i5 = iG;
                        if (e(name)) {
                            if ("head".equals(name)) {
                                j(xmlPullParserNewPullParser, map, i5, bVar, map2, map3);
                            } else {
                                try {
                                    c cVarL = l(xmlPullParserNewPullParser, cVar, map2, aVar);
                                    arrayDeque.push(cVarL);
                                    if (cVar != null) {
                                        cVar.a(cVarL);
                                    }
                                } catch (m e2) {
                                    v.i("TtmlParser", "Suppressing parser error", e2);
                                    i4++;
                                }
                            }
                            iG = i5;
                            bVarR = bVar;
                            aVarI = aVar;
                        } else {
                            v.f("TtmlParser", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                        }
                        i4++;
                        iG = i5;
                        bVarR = bVar;
                        aVarI = aVar;
                    } else if (eventType == 4) {
                        ((c) p.s(cVar)).a(c.d(xmlPullParserNewPullParser.getText()));
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                            hVar = new h((c) p.s((c) arrayDeque.peek()), map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i4++;
                } else if (eventType == 3) {
                    i4--;
                }
                xmlPullParserNewPullParser.next();
            }
            return (b8.k) p.s(hVar);
        } catch (IOException e3) {
            throw new IllegalStateException("Unexpected error when reading input.", e3);
        } catch (XmlPullParserException e4) {
            throw new IllegalStateException("Unable to decode source", e4);
        }
    }
}
