package androidx.camera.core.impl.utils;

import android.location.Location;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.Logger;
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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class Exif {
    public static final long INVALID_TIMESTAMP = -1;
    private static final String KILOMETERS_PER_HOUR = "K";
    private static final String KNOTS = "N";
    private static final String MILES_PER_HOUR = "M";
    private static final String TAG = "Exif";
    private final q5.a mExifInterface;
    private boolean mRemoveTimestamp = false;
    private static final ThreadLocal<SimpleDateFormat> DATE_FORMAT = new ThreadLocal<SimpleDateFormat>() { // from class: androidx.camera.core.impl.utils.Exif.1
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd", Locale.US);
        }
    };
    private static final ThreadLocal<SimpleDateFormat> TIME_FORMAT = new ThreadLocal<SimpleDateFormat>() { // from class: androidx.camera.core.impl.utils.Exif.2
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("HH:mm:ss", Locale.US);
        }
    };
    private static final ThreadLocal<SimpleDateFormat> DATETIME_FORMAT = new ThreadLocal<SimpleDateFormat>() { // from class: androidx.camera.core.impl.utils.Exif.3
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
        }
    };
    private static final List<String> ALL_EXIF_TAGS = getAllExifTags();
    public static final String TAG_THUMBNAIL_ORIENTATION = "ThumbnailOrientation";
    private static final List<String> DO_NOT_COPY_EXIF_TAGS = Arrays.asList("ImageWidth", "ImageLength", "PixelXDimension", "PixelYDimension", "Compression", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "ThumbnailImageLength", "ThumbnailImageWidth", TAG_THUMBNAIL_ORIENTATION);

    private static final class Speed {

        static final class Converter {
            final double mMph;

            Converter(double d6) {
                this.mMph = d6;
            }

            double toMetersPerSecond() {
                return this.mMph / 2.23694d;
            }
        }

        private Speed() {
        }

        static Converter fromKilometersPerHour(double d6) {
            return new Converter(d6 * 0.621371d);
        }

        static Converter fromKnots(double d6) {
            return new Converter(d6 * 1.15078d);
        }

        static Converter fromMilesPerHour(double d6) {
            return new Converter(d6);
        }
    }

    private Exif(q5.a aVar) {
        this.mExifInterface = aVar;
    }

    private void attachLastModifiedTimestamp() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strConvertToExifDateTime = convertToExifDateTime(jCurrentTimeMillis);
        this.mExifInterface.h0("DateTime", strConvertToExifDateTime);
        try {
            this.mExifInterface.h0("SubSecTime", Long.toString(jCurrentTimeMillis - convertFromExifDateTime(strConvertToExifDateTime).getTime()));
        } catch (ParseException unused) {
        }
    }

    private static Date convertFromExifDate(String str) throws ParseException {
        return DATE_FORMAT.get().parse(str);
    }

    private static Date convertFromExifDateTime(String str) throws ParseException {
        return DATETIME_FORMAT.get().parse(str);
    }

    private static Date convertFromExifTime(String str) throws ParseException {
        return TIME_FORMAT.get().parse(str);
    }

    private static String convertToExifDateTime(long j6) {
        return DATETIME_FORMAT.get().format(new Date(j6));
    }

    public static Exif createFromFile(File file) throws IOException {
        return createFromFileString(file.toString());
    }

    public static Exif createFromFileString(String str) throws IOException {
        return new Exif(new q5.a(str));
    }

    public static Exif createFromImageProxy(ImageProxy imageProxy) throws IOException {
        ByteBuffer buffer = imageProxy.getPlanes()[0].getBuffer();
        buffer.rewind();
        byte[] bArr = new byte[buffer.capacity()];
        buffer.get(bArr);
        return createFromInputStream(new ByteArrayInputStream(bArr));
    }

    public static Exif createFromInputStream(InputStream inputStream) throws IOException {
        return new Exif(new q5.a(inputStream));
    }

    public static List<String> getAllExifTags() {
        return Arrays.asList("ImageWidth", "ImageLength", "BitsPerSample", "Compression", "PhotometricInterpretation", "Orientation", "SamplesPerPixel", "PlanarConfiguration", "YCbCrSubSampling", "YCbCrPositioning", "XResolution", "YResolution", "ResolutionUnit", "StripOffsets", "RowsPerStrip", "StripByteCounts", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "TransferFunction", "WhitePoint", "PrimaryChromaticities", "YCbCrCoefficients", "ReferenceBlackWhite", "DateTime", "ImageDescription", "Make", "Model", "Software", "Artist", "Copyright", "ExifVersion", "FlashpixVersion", "ColorSpace", "Gamma", "PixelXDimension", "PixelYDimension", "ComponentsConfiguration", "CompressedBitsPerPixel", "MakerNote", "UserComment", "RelatedSoundFile", "DateTimeOriginal", "DateTimeDigitized", "OffsetTime", "OffsetTimeOriginal", "OffsetTimeDigitized", "SubSecTime", "SubSecTimeOriginal", "SubSecTimeDigitized", "ExposureTime", "FNumber", "ExposureProgram", "SpectralSensitivity", "PhotographicSensitivity", "OECF", "SensitivityType", "StandardOutputSensitivity", "RecommendedExposureIndex", "ISOSpeed", "ISOSpeedLatitudeyyy", "ISOSpeedLatitudezzz", "ShutterSpeedValue", "ApertureValue", "BrightnessValue", "ExposureBiasValue", "MaxApertureValue", "SubjectDistance", "MeteringMode", "LightSource", "Flash", "SubjectArea", "FocalLength", "FlashEnergy", "SpatialFrequencyResponse", "FocalPlaneXResolution", "FocalPlaneYResolution", "FocalPlaneResolutionUnit", "SubjectLocation", "ExposureIndex", "SensingMethod", "FileSource", "SceneType", "CFAPattern", "CustomRendered", "ExposureMode", "WhiteBalance", "DigitalZoomRatio", "FocalLengthIn35mmFilm", "SceneCaptureType", "GainControl", "Contrast", "Saturation", "Sharpness", "DeviceSettingDescription", "SubjectDistanceRange", "ImageUniqueID", "CameraOwnerName", "BodySerialNumber", "LensSpecification", "LensMake", "LensModel", "LensSerialNumber", "GPSVersionID", "GPSLatitudeRef", "GPSLatitude", "GPSLongitudeRef", "GPSLongitude", "GPSAltitudeRef", "GPSAltitude", "GPSTimeStamp", "GPSSatellites", "GPSStatus", "GPSMeasureMode", "GPSDOP", "GPSSpeedRef", "GPSSpeed", "GPSTrackRef", "GPSTrack", "GPSImgDirectionRef", "GPSImgDirection", "GPSMapDatum", "GPSDestLatitudeRef", "GPSDestLatitude", "GPSDestLongitudeRef", "GPSDestLongitude", "GPSDestBearingRef", "GPSDestBearing", "GPSDestDistanceRef", "GPSDestDistance", "GPSProcessingMethod", "GPSAreaInformation", "GPSDateStamp", "GPSDifferential", "GPSHPositioningError", "InteroperabilityIndex", "ThumbnailImageLength", "ThumbnailImageWidth", TAG_THUMBNAIL_ORIENTATION, "DNGVersion", "DefaultCropSize", "ThumbnailImage", "PreviewImageStart", "PreviewImageLength", "AspectFrame", "SensorBottomBorder", "SensorLeftBorder", "SensorRightBorder", "SensorTopBorder", "ISO", "JpgFromRaw", "Xmp", "NewSubfileType", "SubfileType");
    }

    private long parseTimestamp(String str, String str2) {
        if (str == null && str2 == null) {
            return -1L;
        }
        if (str2 == null) {
            try {
                return convertFromExifDate(str).getTime();
            } catch (ParseException unused) {
                return -1L;
            }
        }
        if (str == null) {
            try {
                return convertFromExifTime(str2).getTime();
            } catch (ParseException unused2) {
                return -1L;
            }
        }
        return parseTimestamp(str + " " + str2);
    }

    public void attachLocation(Location location) {
        this.mExifInterface.i0(location);
    }

    public void attachTimestamp() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strConvertToExifDateTime = convertToExifDateTime(jCurrentTimeMillis);
        this.mExifInterface.h0("DateTimeOriginal", strConvertToExifDateTime);
        this.mExifInterface.h0("DateTimeDigitized", strConvertToExifDateTime);
        try {
            String string = Long.toString(jCurrentTimeMillis - convertFromExifDateTime(strConvertToExifDateTime).getTime());
            this.mExifInterface.h0("SubSecTimeOriginal", string);
            this.mExifInterface.h0("SubSecTimeDigitized", string);
        } catch (ParseException unused) {
        }
        this.mRemoveTimestamp = false;
    }

    public void copyToCroppedImage(Exif exif) {
        ArrayList<String> arrayList = new ArrayList(ALL_EXIF_TAGS);
        arrayList.removeAll(DO_NOT_COPY_EXIF_TAGS);
        for (String str : arrayList) {
            String strK = this.mExifInterface.k(str);
            String strK2 = exif.mExifInterface.k(str);
            if (strK != null && !strK.equals(strK2)) {
                exif.mExifInterface.h0(str, strK);
            }
        }
    }

    public void flipHorizontally() {
        int i6;
        switch (getOrientation()) {
            case 2:
                i6 = 1;
                break;
            case 3:
                i6 = 4;
                break;
            case 4:
                i6 = 3;
                break;
            case 5:
                i6 = 6;
                break;
            case 6:
                i6 = 5;
                break;
            case 7:
                i6 = 8;
                break;
            case 8:
                i6 = 7;
                break;
            default:
                i6 = 2;
                break;
        }
        this.mExifInterface.h0("Orientation", String.valueOf(i6));
    }

    public void flipVertically() {
        int i6;
        switch (getOrientation()) {
            case 2:
                i6 = 3;
                break;
            case 3:
                i6 = 2;
                break;
            case 4:
                i6 = 1;
                break;
            case 5:
                i6 = 8;
                break;
            case 6:
                i6 = 7;
                break;
            case 7:
                i6 = 6;
                break;
            case 8:
                i6 = 5;
                break;
            default:
                i6 = 4;
                break;
        }
        this.mExifInterface.h0("Orientation", String.valueOf(i6));
    }

    public String getDescription() {
        return this.mExifInterface.k("ImageDescription");
    }

    public q5.a getExifInterface() {
        return this.mExifInterface;
    }

    public int getHeight() {
        return this.mExifInterface.m("ImageLength", 0);
    }

    public long getLastModifiedTimestamp() {
        long timestamp = parseTimestamp(this.mExifInterface.k("DateTime"));
        if (timestamp == -1) {
            return -1L;
        }
        String strK = this.mExifInterface.k("SubSecTime");
        if (strK == null) {
            return timestamp;
        }
        try {
            long j6 = Long.parseLong(strK);
            while (j6 > 1000) {
                j6 /= 10;
            }
            return timestamp + j6;
        } catch (NumberFormatException unused) {
            return timestamp;
        }
    }

    public Location getLocation() {
        double metersPerSecond;
        String strK = this.mExifInterface.k("GPSProcessingMethod");
        double[] dArrQ = this.mExifInterface.q();
        double dJ = this.mExifInterface.j(0.0d);
        double dL = this.mExifInterface.l("GPSSpeed", 0.0d);
        String strK2 = this.mExifInterface.k("GPSSpeedRef");
        if (strK2 == null) {
            strK2 = KILOMETERS_PER_HOUR;
        }
        long timestamp = parseTimestamp(this.mExifInterface.k("GPSDateStamp"), this.mExifInterface.k("GPSTimeStamp"));
        if (dArrQ == null) {
            return null;
        }
        if (strK == null) {
            strK = TAG;
        }
        Location location = new Location(strK);
        location.setLatitude(dArrQ[0]);
        location.setLongitude(dArrQ[1]);
        if (dJ != 0.0d) {
            location.setAltitude(dJ);
        }
        if (dL != 0.0d) {
            int iHashCode = strK2.hashCode();
            if (iHashCode != 75) {
                if (iHashCode != 77) {
                    if (iHashCode == 78 && strK2.equals(KNOTS)) {
                        metersPerSecond = Speed.fromKnots(dL).toMetersPerSecond();
                    }
                } else if (strK2.equals(MILES_PER_HOUR)) {
                    metersPerSecond = Speed.fromMilesPerHour(dL).toMetersPerSecond();
                }
                location.setSpeed((float) metersPerSecond);
            } else {
                strK2.equals(KILOMETERS_PER_HOUR);
            }
            metersPerSecond = Speed.fromKilometersPerHour(dL).toMetersPerSecond();
            location.setSpeed((float) metersPerSecond);
        }
        if (timestamp != -1) {
            location.setTime(timestamp);
        }
        return location;
    }

    public String getMetadata() {
        return this.mExifInterface.k("Xmp");
    }

    public int getOrientation() {
        return this.mExifInterface.m("Orientation", 0);
    }

    public int getRotation() {
        switch (getOrientation()) {
            case 3:
            case 4:
                return 180;
            case 5:
                return 270;
            case 6:
            case 7:
                return 90;
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    public long getTimestamp() {
        long timestamp = parseTimestamp(this.mExifInterface.k("DateTimeOriginal"));
        if (timestamp == -1) {
            return -1L;
        }
        String strK = this.mExifInterface.k("SubSecTimeOriginal");
        if (strK == null) {
            return timestamp;
        }
        try {
            long j6 = Long.parseLong(strK);
            while (j6 > 1000) {
                j6 /= 10;
            }
            return timestamp + j6;
        } catch (NumberFormatException unused) {
            return timestamp;
        }
    }

    public int getWidth() {
        return this.mExifInterface.m("ImageWidth", 0);
    }

    public boolean isFlippedHorizontally() {
        return getOrientation() == 2;
    }

    public boolean isFlippedVertically() {
        int orientation = getOrientation();
        return orientation == 4 || orientation == 5 || orientation == 7;
    }

    public void removeLocation() {
        this.mExifInterface.h0("GPSProcessingMethod", null);
        this.mExifInterface.h0("GPSLatitude", null);
        this.mExifInterface.h0("GPSLatitudeRef", null);
        this.mExifInterface.h0("GPSLongitude", null);
        this.mExifInterface.h0("GPSLongitudeRef", null);
        this.mExifInterface.h0("GPSAltitude", null);
        this.mExifInterface.h0("GPSAltitudeRef", null);
        this.mExifInterface.h0("GPSSpeed", null);
        this.mExifInterface.h0("GPSSpeedRef", null);
        this.mExifInterface.h0("GPSDateStamp", null);
        this.mExifInterface.h0("GPSTimeStamp", null);
    }

    public void removeTimestamp() {
        this.mExifInterface.h0("DateTime", null);
        this.mExifInterface.h0("DateTimeOriginal", null);
        this.mExifInterface.h0("DateTimeDigitized", null);
        this.mExifInterface.h0("SubSecTime", null);
        this.mExifInterface.h0("SubSecTimeOriginal", null);
        this.mExifInterface.h0("SubSecTimeDigitized", null);
        this.mRemoveTimestamp = true;
    }

    public void rotate(int i6) {
        if (i6 % 90 != 0) {
            Logger.w(TAG, String.format(Locale.US, "Can only rotate in right angles (eg. 0, 90, 180, 270). %d is unsupported.", Integer.valueOf(i6)));
            this.mExifInterface.h0("Orientation", String.valueOf(0));
            return;
        }
        int i7 = i6 % 360;
        int orientation = getOrientation();
        while (i7 < 0) {
            i7 += 90;
            switch (orientation) {
                case 2:
                    orientation = 5;
                    break;
                case 3:
                case 8:
                    orientation = 6;
                    break;
                case 4:
                    orientation = 7;
                    break;
                case 5:
                    orientation = 4;
                    break;
                case 6:
                    orientation = 1;
                    break;
                case 7:
                    orientation = 2;
                    break;
                default:
                    orientation = 8;
                    break;
            }
        }
        while (i7 > 0) {
            i7 -= 90;
            switch (orientation) {
                case 2:
                    orientation = 7;
                    break;
                case 3:
                    orientation = 8;
                    break;
                case 4:
                    orientation = 5;
                    break;
                case 5:
                    orientation = 2;
                    break;
                case 6:
                    orientation = 3;
                    break;
                case 7:
                    orientation = 4;
                    break;
                case 8:
                    orientation = 1;
                    break;
                default:
                    orientation = 6;
                    break;
            }
        }
        this.mExifInterface.h0("Orientation", String.valueOf(orientation));
    }

    public void save() throws Throwable {
        if (!this.mRemoveTimestamp) {
            attachLastModifiedTimestamp();
        }
        this.mExifInterface.c0();
    }

    public void setDescription(String str) {
        this.mExifInterface.h0("ImageDescription", str);
    }

    public void setOrientation(int i6) {
        this.mExifInterface.h0("Orientation", String.valueOf(i6));
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", Integer.valueOf(getWidth()), Integer.valueOf(getHeight()), Integer.valueOf(getRotation()), Boolean.valueOf(isFlippedVertically()), Boolean.valueOf(isFlippedHorizontally()), getLocation(), Long.valueOf(getTimestamp()), getDescription());
    }

    private long parseTimestamp(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return convertFromExifDateTime(str).getTime();
        } catch (ParseException unused) {
            return -1L;
        }
    }
}
