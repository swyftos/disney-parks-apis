package p117y;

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
import p098u.O;
import p112x.EnumC1456q;
import p123z0.e;

/* JADX INFO: compiled from: ExifData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String[] f21423c = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final j[] f21424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final j[] f21425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final j[] f21426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final j[] f21427g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final j[] f21428h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final j[][] f21429i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final HashSet<String> f21430j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<Map<String, g>> f21431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ByteOrder f21432b;

    /* JADX INFO: compiled from: ExifData.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21433a;

        static {
            int[] iArr = new int[EnumC1456q.values().length];
            f21433a = iArr;
            try {
                iArr[EnumC1456q.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21433a[EnumC1456q.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21433a[EnumC1456q.FIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: ExifData.java */
    public static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Pattern f21434c = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Pattern f21435d = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Pattern f21436e = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final List<HashMap<String, j>> f21437f = Collections.list(new a());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<Map<String, g>> f21438a = Collections.list(new C0230b());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ByteOrder f21439b;

        /* JADX INFO: compiled from: ExifData.java */
        class a implements Enumeration<HashMap<String, j>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f21440a = 0;

            a() {
            }

            @Override // java.util.Enumeration
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public HashMap<String, j> nextElement() {
                HashMap<String, j> map = new HashMap<>();
                for (j jVar : h.f21429i[this.f21440a]) {
                    map.put(jVar.f21456b, jVar);
                }
                this.f21440a++;
                return map;
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f21440a < h.f21429i.length;
            }
        }

        /* JADX INFO: renamed from: y.h$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ExifData.java */
        class C0230b implements Enumeration<Map<String, g>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f21441a = 0;

            C0230b() {
            }

            @Override // java.util.Enumeration
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map<String, g> nextElement() {
                this.f21441a++;
                return new HashMap();
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f21441a < h.f21429i.length;
            }
        }

        /* JADX INFO: compiled from: ExifData.java */
        class c implements Enumeration<Map<String, g>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Enumeration<Map<String, g>> f21443a;

            c() {
                this.f21443a = Collections.enumeration(b.this.f21438a);
            }

            @Override // java.util.Enumeration
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map<String, g> nextElement() {
                return new HashMap(this.f21443a.nextElement());
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f21443a.hasMoreElements();
            }
        }

        b(ByteOrder byteOrder) {
            this.f21439b = byteOrder;
        }

        private static Pair<Integer, Integer> b(String str) {
            if (str.contains(",")) {
                String[] strArrSplit = str.split(",", -1);
                Pair<Integer, Integer> pairB = b(strArrSplit[0]);
                if (((Integer) pairB.first).intValue() == 2) {
                    return pairB;
                }
                for (int i5 = 1; i5 < strArrSplit.length; i5++) {
                    Pair<Integer, Integer> pairB2 = b(strArrSplit[i5]);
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
                        long j5 = Long.parseLong(str);
                        if (j5 < 0 || j5 > 65535) {
                            return j5 < 0 ? new Pair<>(9, -1) : new Pair<>(4, -1);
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
                    long j6 = (long) Double.parseDouble(strArrSplit2[0]);
                    long j7 = (long) Double.parseDouble(strArrSplit2[1]);
                    if (j6 >= 0 && j7 >= 0) {
                        if (j6 <= 2147483647L && j7 <= 2147483647L) {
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
            int i5;
            int i6;
            int i7;
            String str3 = str;
            String strReplaceAll = str2;
            if (("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) && strReplaceAll != null) {
                boolean zFind = f21435d.matcher(strReplaceAll).find();
                boolean zFind2 = f21436e.matcher(strReplaceAll).find();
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
            int i8 = 2;
            int i9 = 1;
            if (strReplaceAll != null && h.f21430j.contains(str3)) {
                if (str3.equals("GPSTimeStamp")) {
                    Matcher matcher = f21434c.matcher(strReplaceAll);
                    if (!matcher.find()) {
                        O.l("ExifData", "Invalid value for " + str3 + " : " + strReplaceAll);
                        return;
                    }
                    strReplaceAll = Integer.parseInt((String) p062m0.h.g(matcher.group(1))) + "/1," + Integer.parseInt((String) p062m0.h.g(matcher.group(2))) + "/1," + Integer.parseInt((String) p062m0.h.g(matcher.group(3))) + "/1";
                } else {
                    try {
                        strReplaceAll = new k(Double.parseDouble(strReplaceAll)).toString();
                    } catch (NumberFormatException e5) {
                        O.m("ExifData", "Invalid value for " + str3 + " : " + strReplaceAll, e5);
                        return;
                    }
                }
            }
            int i10 = 0;
            int i11 = 0;
            while (i11 < h.f21429i.length) {
                j jVar = f21437f.get(i11).get(str3);
                if (jVar == null) {
                    i5 = i10;
                    i6 = i9;
                } else {
                    if (strReplaceAll != null) {
                        Pair<Integer, Integer> pairB = b(strReplaceAll);
                        if (jVar.f21457c == ((Integer) pairB.first).intValue() || jVar.f21457c == ((Integer) pairB.second).intValue()) {
                            i7 = jVar.f21457c;
                        } else {
                            int i12 = jVar.f21458d;
                            if (i12 == -1 || !(i12 == ((Integer) pairB.first).intValue() || jVar.f21458d == ((Integer) pairB.second).intValue())) {
                                i7 = jVar.f21457c;
                                if (i7 == i9 || i7 == 7 || i7 == i8) {
                                }
                            } else {
                                i7 = jVar.f21458d;
                            }
                        }
                        String str4 = "/";
                        switch (i7) {
                            case 1:
                                i5 = i10;
                                i6 = i9;
                                list.get(i11).put(str3, g.a(strReplaceAll));
                                continue;
                            case 2:
                            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                                i5 = i10;
                                i6 = i9;
                                list.get(i11).put(str3, g.e(strReplaceAll));
                                continue;
                            case 3:
                                i5 = i10;
                                i6 = i9;
                                String[] strArrSplit = strReplaceAll.split(",", -1);
                                int[] iArr = new int[strArrSplit.length];
                                for (int i13 = i5; i13 < strArrSplit.length; i13++) {
                                    iArr[i13] = Integer.parseInt(strArrSplit[i13]);
                                }
                                list.get(i11).put(str3, g.i(iArr, this.f21439b));
                                continue;
                            case 4:
                                i5 = i10;
                                i6 = i9;
                                String[] strArrSplit2 = strReplaceAll.split(",", -1);
                                long[] jArr = new long[strArrSplit2.length];
                                for (int i14 = i5; i14 < strArrSplit2.length; i14++) {
                                    jArr[i14] = Long.parseLong(strArrSplit2[i14]);
                                }
                                list.get(i11).put(str3, g.g(jArr, this.f21439b));
                                continue;
                            case 5:
                                i5 = i10;
                                i6 = i9;
                                String[] strArrSplit3 = strReplaceAll.split(",", -1);
                                k[] kVarArr = new k[strArrSplit3.length];
                                int i15 = i5;
                                while (i15 < strArrSplit3.length) {
                                    String[] strArrSplit4 = strArrSplit3[i15].split("/", -1);
                                    int i16 = i15;
                                    kVarArr[i16] = new k((long) Double.parseDouble(strArrSplit4[i5]), (long) Double.parseDouble(strArrSplit4[i6]));
                                    i15 = i16 + 1;
                                }
                                list.get(i11).put(str3, g.h(kVarArr, this.f21439b));
                                continue;
                            case 9:
                                i5 = i10;
                                i6 = i9;
                                String[] strArrSplit5 = strReplaceAll.split(",", -1);
                                int[] iArr2 = new int[strArrSplit5.length];
                                for (int i17 = i5; i17 < strArrSplit5.length; i17++) {
                                    iArr2[i17] = Integer.parseInt(strArrSplit5[i17]);
                                }
                                list.get(i11).put(str3, g.c(iArr2, this.f21439b));
                                continue;
                            case 10:
                                String[] strArrSplit6 = strReplaceAll.split(",", -1);
                                k[] kVarArr2 = new k[strArrSplit6.length];
                                int i18 = i10;
                                while (i18 < strArrSplit6.length) {
                                    String[] strArrSplit7 = strArrSplit6[i18].split(str4, -1);
                                    kVarArr2[i18] = new k((long) Double.parseDouble(strArrSplit7[i10]), (long) Double.parseDouble(strArrSplit7[i9]));
                                    i18++;
                                    i10 = i10;
                                    i9 = i9;
                                    str4 = str4;
                                }
                                i5 = i10;
                                i6 = i9;
                                list.get(i11).put(str3, g.d(kVarArr2, this.f21439b));
                                continue;
                            case 12:
                                String[] strArrSplit8 = strReplaceAll.split(",", -1);
                                double[] dArr = new double[strArrSplit8.length];
                                for (int i19 = i10; i19 < strArrSplit8.length; i19++) {
                                    dArr[i19] = Double.parseDouble(strArrSplit8[i19]);
                                }
                                list.get(i11).put(str3, g.b(dArr, this.f21439b));
                                break;
                        }
                    } else {
                        list.get(i11).remove(str3);
                    }
                    i5 = i10;
                    i6 = i9;
                }
                i11++;
                i10 = i5;
                i9 = i6;
                i8 = 2;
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
            return new h(this.f21439b, list);
        }

        public b c(String str, String str2) {
            e(str, str2, this.f21438a);
            return this;
        }

        public b f(long j5) {
            return c("ExposureTime", String.valueOf(j5 / TimeUnit.SECONDS.toNanos(1L)));
        }

        public b g(EnumC1456q enumC1456q) {
            int i5;
            if (enumC1456q == EnumC1456q.UNKNOWN) {
                return this;
            }
            int i6 = a.f21433a[enumC1456q.ordinal()];
            if (i6 == 1) {
                i5 = 0;
            } else if (i6 == 2) {
                i5 = 32;
            } else {
                if (i6 != 3) {
                    O.l("ExifData", "Unknown flash state: " + enumC1456q);
                    return this;
                }
                i5 = 1;
            }
            if ((i5 & 1) == 1) {
                c("LightSource", String.valueOf(4));
            }
            return c("Flash", String.valueOf(i5));
        }

        public b h(float f5) {
            return c("FocalLength", new k((long) (f5 * 1000.0f), 1000L).toString());
        }

        public b i(int i5) {
            return c("ImageLength", String.valueOf(i5));
        }

        public b j(int i5) {
            return c("ImageWidth", String.valueOf(i5));
        }

        public b k(int i5) {
            return c("SensitivityType", String.valueOf(3)).c("PhotographicSensitivity", String.valueOf(Math.min(65535, i5)));
        }

        public b l(float f5) {
            return c("FNumber", String.valueOf(f5));
        }

        public b m(int i5) {
            int i6;
            if (i5 == 0) {
                i6 = 1;
            } else if (i5 == 90) {
                i6 = 6;
            } else if (i5 == 180) {
                i6 = 3;
            } else if (i5 != 270) {
                O.l("ExifData", "Unexpected orientation value: " + i5 + ". Must be one of 0, 90, 180, 270.");
                i6 = 0;
            } else {
                i6 = 8;
            }
            return c("Orientation", String.valueOf(i6));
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
        f21424d = jVarArr;
        j[] jVarArr2 = {new j("ExposureTime", 33434, 5), new j("FNumber", 33437, 5), new j("ExposureProgram", 34850, 3), new j("PhotographicSensitivity", 34855, 3), new j("SensitivityType", 34864, 3), new j("ExifVersion", 36864, 2), new j("DateTimeOriginal", 36867, 2), new j("DateTimeDigitized", 36868, 2), new j("ComponentsConfiguration", 37121, 7), new j("ShutterSpeedValue", 37377, 10), new j("ApertureValue", 37378, 5), new j("BrightnessValue", 37379, 10), new j("ExposureBiasValue", 37380, 10), new j("MaxApertureValue", 37381, 5), new j("MeteringMode", 37383, 3), new j("LightSource", 37384, 3), new j("Flash", 37385, 3), new j("FocalLength", 37386, 5), new j("SubSecTime", 37520, 2), new j("SubSecTimeOriginal", 37521, 2), new j("SubSecTimeDigitized", 37522, 2), new j("FlashpixVersion", 40960, 7), new j("ColorSpace", 40961, 3), new j("PixelXDimension", 40962, 3, 4), new j("PixelYDimension", 40963, 3, 4), new j("InteroperabilityIFDPointer", 40965, 4), new j("FocalPlaneResolutionUnit", 41488, 3), new j("SensingMethod", 41495, 3), new j("FileSource", 41728, 7), new j("SceneType", 41729, 7), new j("CustomRendered", 41985, 3), new j("ExposureMode", 41986, 3), new j("WhiteBalance", 41987, 3), new j("SceneCaptureType", 41990, 3), new j("Contrast", 41992, 3), new j("Saturation", 41993, 3), new j("Sharpness", 41994, 3)};
        f21425e = jVarArr2;
        j[] jVarArr3 = {new j("GPSVersionID", 0, 1), new j("GPSLatitudeRef", 1, 2), new j("GPSLatitude", 2, 5, 10), new j("GPSLongitudeRef", 3, 2), new j("GPSLongitude", 4, 5, 10), new j("GPSAltitudeRef", 5, 1), new j("GPSAltitude", 6, 5), new j("GPSTimeStamp", 7, 5), new j("GPSSpeedRef", 12, 2), new j("GPSTrackRef", 14, 2), new j("GPSImgDirectionRef", 16, 2), new j("GPSDestBearingRef", 23, 2), new j("GPSDestDistanceRef", 25, 2)};
        f21426f = jVarArr3;
        f21427g = new j[]{new j("SubIFDPointer", 330, 4), new j("ExifIFDPointer", 34665, 4), new j("GPSInfoIFDPointer", 34853, 4), new j("InteroperabilityIFDPointer", 40965, 4)};
        j[] jVarArr4 = {new j("InteroperabilityIndex", 1, 2)};
        f21428h = jVarArr4;
        f21429i = new j[][]{jVarArr, jVarArr2, jVarArr3, jVarArr4};
        f21430j = new HashSet<>(Arrays.asList("FNumber", "ExposureTime", "GPSTimeStamp"));
    }

    h(ByteOrder byteOrder, List<Map<String, g>> list) {
        p062m0.h.j(list.size() == f21429i.length, "Malformed attributes list. Number of IFDs mismatch.");
        this.f21432b = byteOrder;
        this.f21431a = list;
    }

    public static b a() {
        return new b(ByteOrder.BIG_ENDIAN).c("Orientation", String.valueOf(1)).c("XResolution", "72/1").c("YResolution", "72/1").c("ResolutionUnit", String.valueOf(2)).c("YCbCrPositioning", String.valueOf(1)).c("Make", Build.MANUFACTURER).c("Model", Build.MODEL);
    }

    public static h b(n nVar, int i5) {
        b bVarA = a();
        if (nVar.J0() != null) {
            nVar.J0().a(bVarA);
        }
        bVarA.m(i5);
        return bVarA.j(nVar.j()).i(nVar.g()).a();
    }

    Map<String, g> c(int i5) {
        p062m0.h.c(i5, 0, f21429i.length, "Invalid IFD index: " + i5 + ". Index should be between [0, EXIF_TAGS.length] ");
        return this.f21431a.get(i5);
    }

    public ByteOrder d() {
        return this.f21432b;
    }
}
