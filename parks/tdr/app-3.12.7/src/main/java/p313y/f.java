package p313y;

import android.location.Location;
import androidx.camera.core.n;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import p261u.O;
import p314y0.e;

/* JADX INFO: compiled from: Exif.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f60736c = "f";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadLocal<SimpleDateFormat> f60737d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ThreadLocal<SimpleDateFormat> f60738e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ThreadLocal<SimpleDateFormat> f60739f = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final List<String> f60740g = i();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final List<String> f60741h = Arrays.asList("ImageWidth", "ImageLength", "PixelXDimension", "PixelYDimension", "Compression", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.exifinterface.media.a f60742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f60743b = false;

    /* JADX INFO: compiled from: Exif.java */
    class a extends ThreadLocal<SimpleDateFormat> {
        a() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd", Locale.US);
        }
    }

    /* JADX INFO: compiled from: Exif.java */
    class b extends ThreadLocal<SimpleDateFormat> {
        b() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("HH:mm:ss", Locale.US);
        }
    }

    /* JADX INFO: compiled from: Exif.java */
    class c extends ThreadLocal<SimpleDateFormat> {
        c() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
        }
    }

    /* JADX INFO: compiled from: Exif.java */
    private static final class d {

        /* JADX INFO: compiled from: Exif.java */
        static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final double f60744a;

            a(double d10) {
                this.f60744a = d10;
            }

            double a() {
                return this.f60744a / 2.23694d;
            }
        }

        static a a(double d10) {
            return new a(d10 * 0.621371d);
        }

        static a b(double d10) {
            return new a(d10 * 1.15078d);
        }

        static a c(double d10) {
            return new a(d10);
        }
    }

    private f(androidx.exifinterface.media.a aVar) {
        this.f60742a = aVar;
    }

    private static Date a(String str) throws ParseException {
        return f60737d.get().parse(str);
    }

    private static Date b(String str) throws ParseException {
        return f60739f.get().parse(str);
    }

    private static Date c(String str) throws ParseException {
        return f60738e.get().parse(str);
    }

    public static f e(File file) throws IOException {
        return f(file.toString());
    }

    public static f f(String str) throws IOException {
        return new f(new androidx.exifinterface.media.a(str));
    }

    public static f g(n nVar) throws IOException {
        ByteBuffer byteBufferB = nVar.j0()[0].b();
        byteBufferB.rewind();
        byte[] bArr = new byte[byteBufferB.capacity()];
        byteBufferB.get(bArr);
        return h(new ByteArrayInputStream(bArr));
    }

    public static f h(InputStream inputStream) throws IOException {
        return new f(new androidx.exifinterface.media.a(inputStream));
    }

    public static List<String> i() {
        return Arrays.asList("ImageWidth", "ImageLength", "BitsPerSample", "Compression", "PhotometricInterpretation", "Orientation", "SamplesPerPixel", "PlanarConfiguration", "YCbCrSubSampling", "YCbCrPositioning", "XResolution", "YResolution", "ResolutionUnit", "StripOffsets", "RowsPerStrip", "StripByteCounts", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "TransferFunction", "WhitePoint", "PrimaryChromaticities", "YCbCrCoefficients", "ReferenceBlackWhite", "DateTime", "ImageDescription", "Make", "Model", "Software", "Artist", "Copyright", "ExifVersion", "FlashpixVersion", "ColorSpace", "Gamma", "PixelXDimension", "PixelYDimension", "ComponentsConfiguration", "CompressedBitsPerPixel", "MakerNote", "UserComment", "RelatedSoundFile", "DateTimeOriginal", "DateTimeDigitized", "OffsetTime", "OffsetTimeOriginal", "OffsetTimeDigitized", "SubSecTime", "SubSecTimeOriginal", "SubSecTimeDigitized", "ExposureTime", "FNumber", "ExposureProgram", "SpectralSensitivity", "PhotographicSensitivity", "OECF", "SensitivityType", "StandardOutputSensitivity", "RecommendedExposureIndex", "ISOSpeed", "ISOSpeedLatitudeyyy", "ISOSpeedLatitudezzz", "ShutterSpeedValue", "ApertureValue", "BrightnessValue", "ExposureBiasValue", "MaxApertureValue", "SubjectDistance", "MeteringMode", "LightSource", "Flash", "SubjectArea", "FocalLength", "FlashEnergy", "SpatialFrequencyResponse", "FocalPlaneXResolution", "FocalPlaneYResolution", "FocalPlaneResolutionUnit", "SubjectLocation", "ExposureIndex", "SensingMethod", "FileSource", "SceneType", "CFAPattern", "CustomRendered", "ExposureMode", "WhiteBalance", "DigitalZoomRatio", "FocalLengthIn35mmFilm", "SceneCaptureType", "GainControl", "Contrast", "Saturation", "Sharpness", "DeviceSettingDescription", "SubjectDistanceRange", "ImageUniqueID", "CameraOwnerName", "BodySerialNumber", "LensSpecification", "LensMake", "LensModel", "LensSerialNumber", "GPSVersionID", "GPSLatitudeRef", "GPSLatitude", "GPSLongitudeRef", "GPSLongitude", "GPSAltitudeRef", "GPSAltitude", "GPSTimeStamp", "GPSSatellites", "GPSStatus", "GPSMeasureMode", "GPSDOP", "GPSSpeedRef", "GPSSpeed", "GPSTrackRef", "GPSTrack", "GPSImgDirectionRef", "GPSImgDirection", "GPSMapDatum", "GPSDestLatitudeRef", "GPSDestLatitude", "GPSDestLongitudeRef", "GPSDestLongitude", "GPSDestBearingRef", "GPSDestBearing", "GPSDestDistanceRef", "GPSDestDistance", "GPSProcessingMethod", "GPSAreaInformation", "GPSDateStamp", "GPSDifferential", "GPSHPositioningError", "InteroperabilityIndex", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation", "DNGVersion", "DefaultCropSize", "ThumbnailImage", "PreviewImageStart", "PreviewImageLength", "AspectFrame", "SensorBottomBorder", "SensorLeftBorder", "SensorRightBorder", "SensorTopBorder", "ISO", "JpgFromRaw", "Xmp", "NewSubfileType", "SubfileType");
    }

    private long s(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return b(str).getTime();
        } catch (ParseException unused) {
            return -1L;
        }
    }

    private long t(String str, String str2) {
        if (str == null && str2 == null) {
            return -1L;
        }
        if (str2 == null) {
            try {
                return a(str).getTime();
            } catch (ParseException unused) {
                return -1L;
            }
        }
        if (str == null) {
            try {
                return c(str2).getTime();
            } catch (ParseException unused2) {
                return -1L;
            }
        }
        return s(str + " " + str2);
    }

    public void d(f fVar) {
        ArrayList<String> arrayList = new ArrayList(f60740g);
        arrayList.removeAll(f60741h);
        for (String str : arrayList) {
            String strD = this.f60742a.d(str);
            String strD2 = fVar.f60742a.d(str);
            if (strD != null && !strD.equals(strD2)) {
                fVar.f60742a.Q(str, strD);
            }
        }
    }

    public String j() {
        return this.f60742a.d("ImageDescription");
    }

    public int k() {
        return this.f60742a.f("ImageLength", 0);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008f  */
    public Location l() {
        double dA;
        String strD = this.f60742a.d("GPSProcessingMethod");
        double[] dArrJ = this.f60742a.j();
        double dC = this.f60742a.c(0.0d);
        double dE = this.f60742a.e("GPSSpeed", 0.0d);
        String strD2 = this.f60742a.d("GPSSpeedRef");
        if (strD2 == null) {
            strD2 = "K";
        }
        long jT = t(this.f60742a.d("GPSDateStamp"), this.f60742a.d("GPSTimeStamp"));
        if (dArrJ == null) {
            return null;
        }
        if (strD == null) {
            strD = f60736c;
        }
        Location location = new Location(strD);
        byte b10 = 0;
        location.setLatitude(dArrJ[0]);
        location.setLongitude(dArrJ[1]);
        if (dC != 0.0d) {
            location.setAltitude(dC);
        }
        if (dE != 0.0d) {
            int iHashCode = strD2.hashCode();
            if (iHashCode != 75) {
                if (iHashCode != 77) {
                    if (iHashCode == 78 && strD2.equals("N")) {
                        b10 = 1;
                    } else {
                        b10 = -1;
                    }
                } else if (!strD2.equals("M")) {
                    b10 = -1;
                }
            } else if (strD2.equals("K")) {
                b10 = 2;
            } else {
                b10 = -1;
            }
            if (b10 != 0) {
                dA = b10 != 1 ? d.a(dE).a() : d.b(dE).a();
            } else {
                dA = d.c(dE).a();
            }
            location.setSpeed((float) dA);
        }
        if (jT != -1) {
            location.setTime(jT);
        }
        return location;
    }

    public int m() {
        return this.f60742a.f("Orientation", 0);
    }

    public int n() {
        switch (m()) {
            case 3:
            case 4:
                return 180;
            case 5:
                return 270;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                return 90;
            case e.BYTES_FIELD_NUMBER /* 8 */:
                return 270;
            default:
                return 0;
        }
    }

    public long o() {
        long jS = s(this.f60742a.d("DateTimeOriginal"));
        if (jS == -1) {
            return -1L;
        }
        String strD = this.f60742a.d("SubSecTimeOriginal");
        if (strD == null) {
            return jS;
        }
        try {
            long j10 = Long.parseLong(strD);
            while (j10 > 1000) {
                j10 /= 10;
            }
            return jS + j10;
        } catch (NumberFormatException unused) {
            return jS;
        }
    }

    public int p() {
        return this.f60742a.f("ImageWidth", 0);
    }

    public boolean q() {
        return m() == 2;
    }

    public boolean r() {
        int iM = m();
        return iM == 4 || iM == 5 || iM == 7;
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", Integer.valueOf(p()), Integer.valueOf(k()), Integer.valueOf(n()), Boolean.valueOf(r()), Boolean.valueOf(q()), l(), Long.valueOf(o()), j());
    }

    public void u(int i10) {
        if (i10 % 90 != 0) {
            O.l(f60736c, String.format(Locale.US, "Can only rotate in right angles (eg. 0, 90, 180, 270). %d is unsupported.", Integer.valueOf(i10)));
            this.f60742a.Q("Orientation", String.valueOf(0));
            return;
        }
        int i11 = i10 % 360;
        int iM = m();
        while (i11 < 0) {
            i11 += 90;
            switch (iM) {
                case 2:
                    iM = 5;
                    break;
                case 3:
                case e.BYTES_FIELD_NUMBER /* 8 */:
                    iM = 6;
                    break;
                case 4:
                    iM = 7;
                    break;
                case 5:
                    iM = 4;
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    iM = 1;
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    iM = 2;
                    break;
                default:
                    iM = 8;
                    break;
            }
        }
        while (i11 > 0) {
            i11 -= 90;
            switch (iM) {
                case 2:
                    iM = 7;
                    break;
                case 3:
                    iM = 8;
                    break;
                case 4:
                    iM = 5;
                    break;
                case 5:
                    iM = 2;
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    iM = 3;
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    iM = 4;
                    break;
                case e.BYTES_FIELD_NUMBER /* 8 */:
                    iM = 1;
                    break;
                default:
                    iM = 6;
                    break;
            }
        }
        this.f60742a.Q("Orientation", String.valueOf(iM));
    }
}
