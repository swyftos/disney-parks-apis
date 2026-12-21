package p313y;

import android.os.Build;
import android.util.Pair;
import androidx.camera.core.n;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p261u.O;
import p300x.EnumC5669q;
import p314y0.e;

/* JADX INFO: compiled from: ExifData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String[] f60753c = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final j[] f60754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final j[] f60755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final j[] f60756f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final j[] f60757g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final j[] f60758h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final j[][] f60759i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final HashSet<String> f60760j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<Map<String, g>> f60761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ByteOrder f60762b;

    /* JADX INFO: compiled from: ExifData.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f60763a;

        static {
            int[] iArr = new int[EnumC5669q.values().length];
            f60763a = iArr;
            try {
                iArr[EnumC5669q.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f60763a[EnumC5669q.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f60763a[EnumC5669q.FIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: ExifData.java */
    public static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Pattern f60764c = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Pattern f60765d = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Pattern f60766e = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final List<HashMap<String, j>> f60767f = Collections.list(new a());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<Map<String, g>> f60768a = Collections.list(new C0579b());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ByteOrder f60769b;

        /* JADX INFO: compiled from: ExifData.java */
        class a implements Enumeration<HashMap<String, j>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f60770a = 0;

            a() {
            }

            @Override // java.util.Enumeration
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public HashMap<String, j> nextElement() {
                HashMap<String, j> map = new HashMap<>();
                for (j jVar : h.f60759i[this.f60770a]) {
                    map.put(jVar.f60786b, jVar);
                }
                this.f60770a++;
                return map;
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f60770a < h.f60759i.length;
            }
        }

        /* JADX INFO: renamed from: y.h$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ExifData.java */
        class C0579b implements Enumeration<Map<String, g>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f60771a = 0;

            C0579b() {
            }

            @Override // java.util.Enumeration
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map<String, g> nextElement() {
                this.f60771a++;
                return new HashMap();
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f60771a < h.f60759i.length;
            }
        }

        /* JADX INFO: compiled from: ExifData.java */
        class c implements Enumeration<Map<String, g>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Enumeration<Map<String, g>> f60773a;

            c() {
                this.f60773a = Collections.enumeration(b.this.f60768a);
            }

            @Override // java.util.Enumeration
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map<String, g> nextElement() {
                return new HashMap(this.f60773a.nextElement());
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f60773a.hasMoreElements();
            }
        }

        b(ByteOrder byteOrder) {
            this.f60769b = byteOrder;
        }

        private static Pair<Integer, Integer> b(String str) {
            if (str.contains(",")) {
                String[] strArrSplit = str.split(",", -1);
                Pair<Integer, Integer> pairB = b(strArrSplit[0]);
                if (((Integer) pairB.first).intValue() == 2) {
                    return pairB;
                }
                for (int i10 = 1; i10 < strArrSplit.length; i10++) {
                    Pair<Integer, Integer> pairB2 = b(strArrSplit[i10]);
                    int iIntValue = (((Integer) pairB2.first).equals(pairB.first) || ((Integer) pairB2.second).equals(pairB.first)) ? ((Integer) pairB.first).intValue() : -1;
                    int iIntValue2 = (((Integer) pairB.second).intValue() == -1 || !(((Integer) pairB2.first).equals(pairB.second) || ((Integer) pairB2.second).equals(pairB.second))) ? -1 : ((Integer) pairB.second).intValue();
                    if (iIntValue == -1 && iIntValue2 == -1) {
                        return new Pair<>(2, -1);
                    }
                    if (iIntValue == -1) {
                        pairB = new Pair<>(Integer.valueOf(iIntValue2), -1);
                    } else if (iIntValue2 == -1) {
                        pairB = new Pair<>(Integer.valueOf(iIntValue), -1);
                    }
                }
                return pairB;
            }
            if (!str.contains("/")) {
                try {
                    try {
                        long j10 = Long.parseLong(str);
                        if (j10 < 0 || j10 > 65535) {
                            return j10 < 0 ? new Pair<>(9, -1) : new Pair<>(4, -1);
                        }
                        return new Pair<>(3, 4);
                    } catch (NumberFormatException unused) {
                        return new Pair<>(2, -1);
                    }
                } catch (NumberFormatException unused2) {
                    Double.parseDouble(str);
                    return new Pair<>(12, -1);
                }
            }
            String[] strArrSplit2 = str.split("/", -1);
            if (strArrSplit2.length == 2) {
                try {
                    long j11 = (long) Double.parseDouble(strArrSplit2[0]);
                    long j12 = (long) Double.parseDouble(strArrSplit2[1]);
                    if (j11 >= 0 && j12 >= 0) {
                        if (j11 <= 2147483647L && j12 <= 2147483647L) {
                            return new Pair<>(10, 5);
                        }
                        return new Pair<>(5, -1);
                    }
                    return new Pair<>(10, -1);
                } catch (NumberFormatException unused3) {
                }
            }
            return new Pair<>(2, -1);
        }

        private void d(String str, String str2, List<Map<String, g>> list) {
            Iterator<Map<String, g>> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().containsKey(str)) {
                    return;
                }
            }
            e(str, str2, list);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Switch 'out' block B:44:0x0145 for B:65:0x0195 already processed. Defaulting to fallback option. */
        private void e(String str, String str2, List<Map<String, g>> list) {
            int i10;
            int i11;
            int i12;
            String str3 = str;
            String strReplaceAll = str2;
            if (("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) && strReplaceAll != null) {
                boolean zFind = f60765d.matcher(strReplaceAll).find();
                boolean zFind2 = f60766e.matcher(strReplaceAll).find();
                if (strReplaceAll.length() != 19 || (!zFind && !zFind2)) {
                    O.l("ExifData", "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
                if (zFind2) {
                    strReplaceAll = strReplaceAll.replaceAll("-", ":");
                }
            }
            if ("ISOSpeedRatings".equals(str3)) {
                str3 = "PhotographicSensitivity";
            }
            int i13 = 2;
            int i14 = 1;
            if (strReplaceAll != null && h.f60760j.contains(str3)) {
                if (str3.equals("GPSTimeStamp")) {
                    Matcher matcher = f60764c.matcher(strReplaceAll);
                    if (!matcher.find()) {
                        O.l("ExifData", "Invalid value for " + str3 + " : " + strReplaceAll);
                        return;
                    }
                    strReplaceAll = Integer.parseInt((String) p146l0.h.g(matcher.group(1))) + "/1," + Integer.parseInt((String) p146l0.h.g(matcher.group(2))) + "/1," + Integer.parseInt((String) p146l0.h.g(matcher.group(3))) + "/1";
                } else {
                    try {
                        strReplaceAll = new k(Double.parseDouble(strReplaceAll)).toString();
                    } catch (NumberFormatException e10) {
                        O.m("ExifData", "Invalid value for " + str3 + " : " + strReplaceAll, e10);
                        return;
                    }
                }
            }
            int i15 = 0;
            int i16 = 0;
            while (i16 < h.f60759i.length) {
                j jVar = f60767f.get(i16).get(str3);
                if (jVar == null) {
                    i10 = i15;
                    i11 = i14;
                } else {
                    if (strReplaceAll != null) {
                        Pair<Integer, Integer> pairB = b(strReplaceAll);
                        if (jVar.f60787c == ((Integer) pairB.first).intValue() || jVar.f60787c == ((Integer) pairB.second).intValue()) {
                            i12 = jVar.f60787c;
                        } else {
                            int i17 = jVar.f60788d;
                            if (i17 == -1 || !(i17 == ((Integer) pairB.first).intValue() || jVar.f60788d == ((Integer) pairB.second).intValue())) {
                                i12 = jVar.f60787c;
                                if (i12 == i14 || i12 == 7 || i12 == i13) {
                                }
                            } else {
                                i12 = jVar.f60788d;
                            }
                        }
                        String str4 = "/";
                        switch (i12) {
                            case 1:
                                i10 = i15;
                                i11 = i14;
                                list.get(i16).put(str3, g.a(strReplaceAll));
                                continue;
                            case 2:
                            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                                i10 = i15;
                                i11 = i14;
                                list.get(i16).put(str3, g.e(strReplaceAll));
                                continue;
                            case 3:
                                i10 = i15;
                                i11 = i14;
                                String[] strArrSplit = strReplaceAll.split(",", -1);
                                int[] iArr = new int[strArrSplit.length];
                                for (int i18 = i10; i18 < strArrSplit.length; i18++) {
                                    iArr[i18] = Integer.parseInt(strArrSplit[i18]);
                                }
                                list.get(i16).put(str3, g.i(iArr, this.f60769b));
                                continue;
                            case 4:
                                i10 = i15;
                                i11 = i14;
                                String[] strArrSplit2 = strReplaceAll.split(",", -1);
                                long[] jArr = new long[strArrSplit2.length];
                                for (int i19 = i10; i19 < strArrSplit2.length; i19++) {
                                    jArr[i19] = Long.parseLong(strArrSplit2[i19]);
                                }
                                list.get(i16).put(str3, g.g(jArr, this.f60769b));
                                continue;
                            case 5:
                                i10 = i15;
                                i11 = i14;
                                String[] strArrSplit3 = strReplaceAll.split(",", -1);
                                k[] kVarArr = new k[strArrSplit3.length];
                                int i20 = i10;
                                while (i20 < strArrSplit3.length) {
                                    String[] strArrSplit4 = strArrSplit3[i20].split("/", -1);
                                    int i21 = i20;
                                    kVarArr[i21] = new k((long) Double.parseDouble(strArrSplit4[i10]), (long) Double.parseDouble(strArrSplit4[i11]));
                                    i20 = i21 + 1;
                                }
                                list.get(i16).put(str3, g.h(kVarArr, this.f60769b));
                                continue;
                            case 9:
                                i10 = i15;
                                i11 = i14;
                                String[] strArrSplit5 = strReplaceAll.split(",", -1);
                                int[] iArr2 = new int[strArrSplit5.length];
                                for (int i22 = i10; i22 < strArrSplit5.length; i22++) {
                                    iArr2[i22] = Integer.parseInt(strArrSplit5[i22]);
                                }
                                list.get(i16).put(str3, g.c(iArr2, this.f60769b));
                                continue;
                            case 10:
                                String[] strArrSplit6 = strReplaceAll.split(",", -1);
                                k[] kVarArr2 = new k[strArrSplit6.length];
                                int i23 = i15;
                                while (i23 < strArrSplit6.length) {
                                    String[] strArrSplit7 = strArrSplit6[i23].split(str4, -1);
                                    kVarArr2[i23] = new k((long) Double.parseDouble(strArrSplit7[i15]), (long) Double.parseDouble(strArrSplit7[i14]));
                                    i23++;
                                    i15 = i15;
                                    i14 = i14;
                                    str4 = str4;
                                }
                                i10 = i15;
                                i11 = i14;
                                list.get(i16).put(str3, g.d(kVarArr2, this.f60769b));
                                continue;
                            case 12:
                                String[] strArrSplit8 = strReplaceAll.split(",", -1);
                                double[] dArr = new double[strArrSplit8.length];
                                for (int i24 = i15; i24 < strArrSplit8.length; i24++) {
                                    dArr[i24] = Double.parseDouble(strArrSplit8[i24]);
                                }
                                list.get(i16).put(str3, g.b(dArr, this.f60769b));
                                break;
                        }
                    } else {
                        list.get(i16).remove(str3);
                    }
                    i10 = i15;
                    i11 = i14;
                }
                i16++;
                i15 = i10;
                i14 = i11;
                i13 = 2;
            }
        }

        public h a() {
            ArrayList list = Collections.list(new c());
            if (!list.get(1).isEmpty()) {
                d("ExposureProgram", String.valueOf(0), list);
                d("ExifVersion", "0230", list);
                d("ComponentsConfiguration", "1,2,3,0", list);
                d("MeteringMode", String.valueOf(0), list);
                d("LightSource", String.valueOf(0), list);
                d("FlashpixVersion", "0100", list);
                d("FocalPlaneResolutionUnit", String.valueOf(2), list);
                d("FileSource", String.valueOf(3), list);
                d("SceneType", String.valueOf(1), list);
                d("CustomRendered", String.valueOf(0), list);
                d("SceneCaptureType", String.valueOf(0), list);
                d("Contrast", String.valueOf(0), list);
                d("Saturation", String.valueOf(0), list);
                d("Sharpness", String.valueOf(0), list);
            }
            if (!list.get(2).isEmpty()) {
                d("GPSVersionID", "2300", list);
                d("GPSSpeedRef", "K", list);
                d("GPSTrackRef", "T", list);
                d("GPSImgDirectionRef", "T", list);
                d("GPSDestBearingRef", "T", list);
                d("GPSDestDistanceRef", "K", list);
            }
            return new h(this.f60769b, list);
        }

        public b c(String str, String str2) {
            e(str, str2, this.f60768a);
            return this;
        }

        public b f(long j10) {
            return c("ExposureTime", String.valueOf(j10 / TimeUnit.SECONDS.toNanos(1L)));
        }

        public b g(EnumC5669q enumC5669q) {
            int i10;
            if (enumC5669q == EnumC5669q.UNKNOWN) {
                return this;
            }
            int i11 = a.f60763a[enumC5669q.ordinal()];
            if (i11 == 1) {
                i10 = 0;
            } else if (i11 == 2) {
                i10 = 32;
            } else {
                if (i11 != 3) {
                    O.l("ExifData", "Unknown flash state: " + enumC5669q);
                    return this;
                }
                i10 = 1;
            }
            if ((i10 & 1) == 1) {
                c("LightSource", String.valueOf(4));
            }
            return c("Flash", String.valueOf(i10));
        }

        public b h(float f10) {
            return c("FocalLength", new k((long) (f10 * 1000.0f), 1000L).toString());
        }

        public b i(int i10) {
            return c("ImageLength", String.valueOf(i10));
        }

        public b j(int i10) {
            return c("ImageWidth", String.valueOf(i10));
        }

        public b k(int i10) {
            return c("SensitivityType", String.valueOf(3)).c("PhotographicSensitivity", String.valueOf(Math.min(65535, i10)));
        }

        public b l(float f10) {
            return c("FNumber", String.valueOf(f10));
        }

        public b m(int i10) {
            int i11;
            if (i10 == 0) {
                i11 = 1;
            } else if (i10 == 90) {
                i11 = 6;
            } else if (i10 == 180) {
                i11 = 3;
            } else if (i10 != 270) {
                O.l("ExifData", "Unexpected orientation value: " + i10 + ". Must be one of 0, 90, 180, 270.");
                i11 = 0;
            } else {
                i11 = 8;
            }
            return c("Orientation", String.valueOf(i11));
        }

        public b n(c cVar) {
            String strValueOf;
            int iOrdinal = cVar.ordinal();
            if (iOrdinal != 0) {
                strValueOf = iOrdinal != 1 ? null : String.valueOf(1);
            } else {
                strValueOf = String.valueOf(0);
            }
            return c("WhiteBalance", strValueOf);
        }
    }

    /* JADX INFO: compiled from: ExifData.java */
    public enum c {
        AUTO,
        MANUAL
    }

    static {
        j[] jVarArr = {new j("ImageWidth", 256, 3, 4), new j("ImageLength", 257, 3, 4), new j("Make", 271, 2), new j("Model", 272, 2), new j("Orientation", 274, 3), new j("XResolution", 282, 5), new j("YResolution", 283, 5), new j("ResolutionUnit", 296, 3), new j("Software", 305, 2), new j("DateTime", 306, 2), new j("YCbCrPositioning", 531, 3), new j("SubIFDPointer", 330, 4), new j("ExifIFDPointer", 34665, 4), new j("GPSInfoIFDPointer", 34853, 4)};
        f60754d = jVarArr;
        j[] jVarArr2 = {new j("ExposureTime", 33434, 5), new j("FNumber", 33437, 5), new j("ExposureProgram", 34850, 3), new j("PhotographicSensitivity", 34855, 3), new j("SensitivityType", 34864, 3), new j("ExifVersion", 36864, 2), new j("DateTimeOriginal", 36867, 2), new j("DateTimeDigitized", 36868, 2), new j("ComponentsConfiguration", 37121, 7), new j("ShutterSpeedValue", 37377, 10), new j("ApertureValue", 37378, 5), new j("BrightnessValue", 37379, 10), new j("ExposureBiasValue", 37380, 10), new j("MaxApertureValue", 37381, 5), new j("MeteringMode", 37383, 3), new j("LightSource", 37384, 3), new j("Flash", 37385, 3), new j("FocalLength", 37386, 5), new j("SubSecTime", 37520, 2), new j("SubSecTimeOriginal", 37521, 2), new j("SubSecTimeDigitized", 37522, 2), new j("FlashpixVersion", 40960, 7), new j("ColorSpace", 40961, 3), new j("PixelXDimension", 40962, 3, 4), new j("PixelYDimension", 40963, 3, 4), new j("InteroperabilityIFDPointer", 40965, 4), new j("FocalPlaneResolutionUnit", 41488, 3), new j("SensingMethod", 41495, 3), new j("FileSource", 41728, 7), new j("SceneType", 41729, 7), new j("CustomRendered", 41985, 3), new j("ExposureMode", 41986, 3), new j("WhiteBalance", 41987, 3), new j("SceneCaptureType", 41990, 3), new j("Contrast", 41992, 3), new j("Saturation", 41993, 3), new j("Sharpness", 41994, 3)};
        f60755e = jVarArr2;
        j[] jVarArr3 = {new j("GPSVersionID", 0, 1), new j("GPSLatitudeRef", 1, 2), new j("GPSLatitude", 2, 5, 10), new j("GPSLongitudeRef", 3, 2), new j("GPSLongitude", 4, 5, 10), new j("GPSAltitudeRef", 5, 1), new j("GPSAltitude", 6, 5), new j("GPSTimeStamp", 7, 5), new j("GPSSpeedRef", 12, 2), new j("GPSTrackRef", 14, 2), new j("GPSImgDirectionRef", 16, 2), new j("GPSDestBearingRef", 23, 2), new j("GPSDestDistanceRef", 25, 2)};
        f60756f = jVarArr3;
        f60757g = new j[]{new j("SubIFDPointer", 330, 4), new j("ExifIFDPointer", 34665, 4), new j("GPSInfoIFDPointer", 34853, 4), new j("InteroperabilityIFDPointer", 40965, 4)};
        j[] jVarArr4 = {new j("InteroperabilityIndex", 1, 2)};
        f60758h = jVarArr4;
        f60759i = new j[][]{jVarArr, jVarArr2, jVarArr3, jVarArr4};
        f60760j = new HashSet<>(Arrays.asList("FNumber", "ExposureTime", "GPSTimeStamp"));
    }

    h(ByteOrder byteOrder, List<Map<String, g>> list) {
        p146l0.h.j(list.size() == f60759i.length, "Malformed attributes list. Number of IFDs mismatch.");
        this.f60762b = byteOrder;
        this.f60761a = list;
    }

    public static b a() {
        return new b(ByteOrder.BIG_ENDIAN).c("Orientation", String.valueOf(1)).c("XResolution", "72/1").c("YResolution", "72/1").c("ResolutionUnit", String.valueOf(2)).c("YCbCrPositioning", String.valueOf(1)).c("Make", Build.MANUFACTURER).c("Model", Build.MODEL);
    }

    public static h b(n nVar, int i10) {
        b bVarA = a();
        if (nVar.K0() != null) {
            nVar.K0().a(bVarA);
        }
        bVarA.m(i10);
        return bVarA.j(nVar.j()).i(nVar.g()).a();
    }

    Map<String, g> c(int i10) {
        p146l0.h.c(i10, 0, f60759i.length, "Invalid IFD index: " + i10 + ". Index should be between [0, EXIF_TAGS.length] ");
        return this.f60761a.get(i10);
    }

    public ByteOrder d() {
        return this.f60762b;
    }
}
