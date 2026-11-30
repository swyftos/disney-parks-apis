package com.renderheads.AVPro.MovieCapture;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.Image;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.util.Range;
import android.view.Surface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.ProviderException;
import java.security.spec.InvalidKeySpecException;
import java.text.MessageFormat;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
public class Manager {
    public static String TAG = null;
    static final int VIDEOCODECCAP_BITRATE_LOWER = 0;
    static final int VIDEOCODECCAP_BITRATE_UPPER = 1;
    static final int VIDEOCODECCAP_COMPLEXITY_LOWER = 10;
    static final int VIDEOCODECCAP_COMPLEXITY_UPPER = 11;
    static final int VIDEOCODECCAP_HEIGHT_ALIGNMENT = 9;
    static final int VIDEOCODECCAP_MAX = 16;
    static final int VIDEOCODECCAP_QUALITY_LOWER = 12;
    static final int VIDEOCODECCAP_QUALITY_UPPER = 13;
    static final int VIDEOCODECCAP_SUPPORTED_FRAMERATES_LOWER = 6;
    static final int VIDEOCODECCAP_SUPPORTED_FRAMERATES_UPPER = 7;
    static final int VIDEOCODECCAP_SUPPORTED_HEIGHTS_LOWER = 4;
    static final int VIDEOCODECCAP_SUPPORTED_HEIGHTS_UPPER = 5;
    static final int VIDEOCODECCAP_SUPPORTED_LEVELS = 15;
    static final int VIDEOCODECCAP_SUPPORTED_PROFILES = 14;
    static final int VIDEOCODECCAP_SUPPORTED_WIDTHS_LOWER = 2;
    static final int VIDEOCODECCAP_SUPPORTED_WIDTHS_UPPER = 3;
    static final int VIDEOCODECCAP_WIDTH_ALIGNMENT = 8;
    static final int VIDEOCODECIMAGECAP_MAX = 5;
    static final int VIDEOCODECIMAGECAP_PLANE_0_ROWSTRIDE = 1;
    static final int VIDEOCODECIMAGECAP_PLANE_1_ROWSTRIDE = 2;
    static final int VIDEOCODECIMAGECAP_SLICEHEIGHT = 0;
    static final int VIDEOCODECIMAGECAP_UV_INTERLEAVED = 3;
    static final int VIDEOCODECIMAGECAP_UV_INTERLEAVED_NO = 0;
    static final int VIDEOCODECIMAGECAP_UV_INTERLEAVED_YES = 1;
    static final int VIDEOCODECIMAGECAP_UV_ORDER = 4;
    static final int VIDEOCODECIMAGECAP_UV_ORDER_U_FIRST = 0;
    static final int VIDEOCODECIMAGECAP_UV_ORDER_V_FIRST = 1;
    private static WeakReference<Context> m_Context;

    public final class Size {
        public int height;
        public int width;

        public Size(int i, int i2) {
            this.width = i;
            this.height = i2;
        }

        public final String toString() {
            return MessageFormat.format("'{'width={0}, height={1}'}'", Integer.valueOf(this.width), Integer.valueOf(this.height));
        }
    }

    static {
        MC_LOG_DEBUG("Loading library \"mediandk\"", new Object[0]);
        System.loadLibrary("mediandk");
        MC_LOG_DEBUG("Loading library \"AVProMovieCaptureNative\"", new Object[0]);
        System.loadLibrary("AVProMovieCaptureNative");
        nativeInit();
        TAG = "AVProMovieCapture";
    }

    private static int AlignValue(int i, int i2) {
        int i3 = -i2;
        return (i & i3) != 0 ? ((i + i2) - 1) & i3 : i;
    }

    public static boolean CheckPermission(String str) {
        Context context = m_Context.get();
        return context != null && context.checkSelfPermission(str) == 0;
    }

    public static Cipher CreateCryptor(int i, byte[] bArr, byte[] bArr2) {
        if (i != 2) {
            MC_LOG_DEBUG("Only decrypt mode is supported currently", new Object[0]);
            return null;
        }
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            try {
                cipher.init(i, new SecretKeySpec(bArr, "AES"), new IvParameterSpec(bArr2));
                return cipher;
            } catch (Exception e) {
                MC_LOG_DEBUG("Failed to initialise cipher, exception: " + e.getLocalizedMessage(), new Object[0]);
                return null;
            }
        } catch (Exception e2) {
            MC_LOG_DEBUG("Failed to create cipher, exception: " + e2.getLocalizedMessage(), new Object[0]);
            return null;
        }
    }

    public static int FinaliseCryptor(Cipher cipher, ByteBuffer byteBuffer) {
        try {
            byte[] bArrDoFinal = cipher.doFinal();
            byteBuffer.put(bArrDoFinal);
            return bArrDoFinal.length;
        } catch (Exception e) {
            MC_LOG_DEBUG("Failed to finalise, error: " + e.getLocalizedMessage(), new Object[0]);
            return -1;
        }
    }

    public static String GetApplicationDataDir() {
        MC_LOG_DEBUG("GetApplicationDataDir", new Object[0]);
        Context context = m_Context.get();
        MC_LOG_DEBUG("GetApplicationDataDir - context: {0}", context);
        if (context == null) {
            return null;
        }
        String str = context.getApplicationInfo().dataDir;
        MC_LOG_DEBUG("GetApplicationDataDir - dataDir: {0}", str);
        return str;
    }

    private static int[] GetAudioCodecCapabilities(String str, String str2) {
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        MediaCodecInfo.AudioCapabilities audioCapabilities;
        MC_LOG_DEBUG("codecName: {0}, mimeType: {1}", str, str2);
        MediaCodecInfo mediaCodecInfoGetMediaCodecInfo = GetMediaCodecInfo(str, str2);
        if (mediaCodecInfoGetMediaCodecInfo == null || (capabilitiesForType = mediaCodecInfoGetMediaCodecInfo.getCapabilitiesForType(str2)) == null || (audioCapabilities = capabilitiesForType.getAudioCapabilities()) == null) {
            return null;
        }
        Range<Integer> bitrateRange = audioCapabilities.getBitrateRange();
        MC_LOG_DEBUG("  bitrateRange: {0}-{1}", bitrateRange.getLower(), bitrateRange.getUpper());
        MC_LOG_DEBUG("  maxInputChannelCount: {0}", Integer.valueOf(audioCapabilities.getMaxInputChannelCount()));
        int[] supportedSampleRates = audioCapabilities.getSupportedSampleRates();
        String[] strArr = new String[supportedSampleRates.length];
        for (int i = 0; i < supportedSampleRates.length; i++) {
            strArr[i] = Integer.toString(supportedSampleRates[i]);
        }
        MC_LOG_DEBUG("  supportedSampleRates: {0}", String.join(", ", strArr));
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = capabilitiesForType.profileLevels;
        if (codecProfileLevelArr.length > 0) {
            String[] strArr2 = new String[codecProfileLevelArr.length];
            for (int i2 = 0; i2 < codecProfileLevelArr.length; i2++) {
                strArr2[i2] = MessageFormat.format("'{' {0}, {1} '}'", Integer.valueOf(codecProfileLevelArr[i2].profile), Integer.valueOf(codecProfileLevelArr[i2].level));
            }
            MC_LOG_DEBUG("  supportedProfileLevels: {0}", String.join(", ", strArr2));
        }
        return null;
    }

    private static String GetAudioEncoderCodecFromType(String str) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        String strFindEncoderForFormat = new MediaCodecList(1).findEncoderForFormat(mediaFormat);
        MC_LOG_DEBUG("GetAudioEncoderCodecFromType - codecName: {0}", strFindEncoderForFormat);
        GetAudioCodecCapabilities(strFindEncoderForFormat, str);
        return strFindEncoderForFormat;
    }

    public static int GetAudioInputDeviceCount() {
        return 1;
    }

    public static String GetEncoderCodecNameFromType(String str) {
        MC_LOG_DEBUG("GetEncoderCodecNameFromType - mimeType: {0}", str);
        if (str.startsWith("video")) {
            return GetVideoEncoderCodecFromType(str);
        }
        if (str.startsWith("audio")) {
            return GetAudioEncoderCodecFromType(str);
        }
        MC_LOG_WARNING("Unrecognised mime type: {0}", str);
        return null;
    }

    public static boolean GetFormatAdjustmentForEncode(String str, String str2, VideoFormat videoFormat, boolean z) {
        char c;
        MC_LOG_DEBUG("GetFormatAdjustmentForEncode", new Object[0]);
        MediaCodecInfo mediaCodecInfoGetMediaCodecInfo = GetMediaCodecInfo(str, str2);
        if (mediaCodecInfoGetMediaCodecInfo == null) {
            MC_LOG_DEBUG("failed to get media codec info", new Object[0]);
            return false;
        }
        String name = mediaCodecInfoGetMediaCodecInfo.getName();
        MC_LOG_INFO("media codec name: {0}", name);
        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoGetMediaCodecInfo.getCapabilitiesForType(str2);
        if (capabilitiesForType == null) {
            MC_LOG_DEBUG("failed to get codec caps", new Object[0]);
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = capabilitiesForType.getVideoCapabilities();
        if (videoCapabilities == null) {
            MC_LOG_DEBUG("failed to get video caps", new Object[0]);
            return false;
        }
        Range<Integer> bitrateRange = videoCapabilities.getBitrateRange();
        MC_LOG_INFO("supported bitrates: [{0}-{1}]", bitrateRange.getLower(), bitrateRange.getUpper());
        Range<Integer> supportedWidths = videoCapabilities.getSupportedWidths();
        MC_LOG_INFO("supported widths: [{0}-{1}]", supportedWidths.getLower(), supportedWidths.getUpper());
        Range<Integer> supportedHeights = videoCapabilities.getSupportedHeights();
        MC_LOG_INFO("supported heights: [{0}-{1}]", supportedHeights.getLower(), supportedHeights.getUpper());
        int widthAlignment = videoCapabilities.getWidthAlignment();
        MC_LOG_INFO("width alignment: {0}", Integer.valueOf(widthAlignment));
        int heightAlignment = videoCapabilities.getHeightAlignment();
        MC_LOG_INFO("height alignment: {0}", Integer.valueOf(heightAlignment));
        int i = videoFormat._Width;
        int i2 = videoFormat._Height;
        int i3 = videoFormat._Bitrate;
        double dDoubleValue = videoFormat._FrameRate;
        if (!bitrateRange.contains(Integer.valueOf(i3))) {
            Integer num = (Integer) bitrateRange.clamp(Integer.valueOf(i3));
            int iIntValue = num.intValue();
            MC_LOG_INFO("bitrate adjusted from: {0}, to: {1}", Integer.valueOf(i3), num);
            videoFormat.setBitrate(iIntValue);
            i3 = iIntValue;
        }
        if (videoCapabilities.areSizeAndRateSupported(i, i2, dDoubleValue)) {
            MC_LOG_DEBUG("width: {0}, height: {1}, framerate: {2} are ok", Integer.valueOf(i), Integer.valueOf(i2), Double.valueOf(dDoubleValue));
            int[] iArrGetVideoCodecImageCapabilities = GetVideoCodecImageCapabilities(name, str2, i, i2, i3, (float) dDoubleValue, (float) videoFormat._IFrameInterval);
            if (iArrGetVideoCodecImageCapabilities == null) {
                return false;
            }
            videoFormat.setSliceHeight(iArrGetVideoCodecImageCapabilities[0]);
            videoFormat.setPlane0RowStride(iArrGetVideoCodecImageCapabilities[1]);
            videoFormat.setPlane1RowStride(iArrGetVideoCodecImageCapabilities[2]);
            videoFormat.setUVInterleaved(iArrGetVideoCodecImageCapabilities[3]);
            videoFormat.setUVOrder(iArrGetVideoCodecImageCapabilities[4]);
            return true;
        }
        MC_LOG_DEBUG("width: {0}, height: {1}, framerate: {2} are NOT supported", Integer.valueOf(i), Integer.valueOf(i2), Double.valueOf(dDoubleValue));
        Size size = new Size(i, i2);
        if (i2 > i) {
            validatePortrait(videoCapabilities, size);
            if (z || (size.width >= i && size.height >= i2)) {
                c = 2;
            } else {
                Size size2 = new Size(i2, i);
                validateLandscape(videoCapabilities, size2);
                int i4 = size.width * size.height;
                int i5 = size2.width * size2.height;
                c = 2;
                MC_LOG_DEBUG("portraitArea: {0}, landscapeArea: {1}", Integer.valueOf(i4), Integer.valueOf(i5));
                if (i5 > i4) {
                    MC_LOG_INFO("Capturing in landscape as the encoder has better support for this resolution.", new Object[0]);
                    videoFormat.setRotate90(true);
                    size = size2;
                }
            }
        } else {
            c = 2;
            validateLandscape(videoCapabilities, size);
        }
        int i6 = size.width;
        int i7 = size.height;
        Range<Double> supportedFrameRatesFor = videoCapabilities.getSupportedFrameRatesFor(AlignValue(i6, widthAlignment), AlignValue(i7, heightAlignment));
        if (!supportedFrameRatesFor.contains(Double.valueOf(dDoubleValue))) {
            MC_LOG_INFO("src frame rate of {0} is outside the supported range of [{1}-{2}]", Double.valueOf(dDoubleValue), supportedFrameRatesFor.getLower(), supportedFrameRatesFor.getUpper());
            Double d = (Double) supportedFrameRatesFor.clamp(Double.valueOf(dDoubleValue));
            dDoubleValue = d.doubleValue();
            MC_LOG_INFO("new frame rate: {0}", d);
        }
        videoFormat.setWidth(i6);
        videoFormat.setHeight(i7);
        videoFormat.setFrameRate(dDoubleValue);
        int[] iArrGetVideoCodecImageCapabilities2 = GetVideoCodecImageCapabilities(name, str2, i6, i7, i3, (float) dDoubleValue, (float) videoFormat._IFrameInterval);
        if (iArrGetVideoCodecImageCapabilities2 == null) {
            return false;
        }
        videoFormat.setSliceHeight(iArrGetVideoCodecImageCapabilities2[0]);
        videoFormat.setPlane0RowStride(iArrGetVideoCodecImageCapabilities2[1]);
        videoFormat.setPlane1RowStride(iArrGetVideoCodecImageCapabilities2[c]);
        videoFormat.setUVInterleaved(iArrGetVideoCodecImageCapabilities2[3]);
        videoFormat.setUVOrder(iArrGetVideoCodecImageCapabilities2[4]);
        MC_LOG_INFO("video format has{0}changed", videoFormat._Changed ? " " : " NOT ");
        return videoFormat._Changed;
    }

    public static MediaCodecInfo GetMediaCodecInfo(String str, String str2) {
        for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
            if (mediaCodecInfo.isEncoder() && mediaCodecInfo.getName().equals(str) && isMimeTypeSupportedByMediaCodec(mediaCodecInfo, str2)) {
                return mediaCodecInfo;
            }
        }
        return null;
    }

    public static int[] GetVideoCodecCapabilities(String str, String str2) {
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        MediaCodecInfo.EncoderCapabilities encoderCapabilities;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MC_LOG_DEBUG("codecName: {0}, mimeType: {1}", str, str2);
        MediaCodecInfo mediaCodecInfoGetMediaCodecInfo = GetMediaCodecInfo(str, str2);
        if (mediaCodecInfoGetMediaCodecInfo == null || (capabilitiesForType = mediaCodecInfoGetMediaCodecInfo.getCapabilitiesForType(str2)) == null || (encoderCapabilities = capabilitiesForType.getEncoderCapabilities()) == null || (videoCapabilities = capabilitiesForType.getVideoCapabilities()) == null) {
            return null;
        }
        int[] iArr = new int[16];
        boolean z = false;
        iArr[0] = ((Integer) videoCapabilities.getBitrateRange().getLower()).intValue();
        iArr[1] = ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
        iArr[2] = ((Integer) videoCapabilities.getSupportedWidths().getLower()).intValue();
        iArr[3] = ((Integer) videoCapabilities.getSupportedWidths().getUpper()).intValue();
        iArr[4] = ((Integer) videoCapabilities.getSupportedHeights().getLower()).intValue();
        iArr[5] = ((Integer) videoCapabilities.getSupportedHeights().getUpper()).intValue();
        iArr[6] = ((Integer) videoCapabilities.getSupportedFrameRates().getLower()).intValue();
        iArr[7] = ((Integer) videoCapabilities.getSupportedFrameRates().getUpper()).intValue();
        iArr[8] = videoCapabilities.getWidthAlignment();
        char c = '\t';
        iArr[9] = videoCapabilities.getHeightAlignment();
        iArr[10] = ((Integer) encoderCapabilities.getComplexityRange().getLower()).intValue();
        iArr[11] = ((Integer) encoderCapabilities.getComplexityRange().getUpper()).intValue();
        iArr[12] = ((Integer) encoderCapabilities.getQualityRange().getLower()).intValue();
        iArr[13] = ((Integer) encoderCapabilities.getQualityRange().getUpper()).intValue();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < capabilitiesForType.profileLevels.length) {
            MC_LOG_DEBUG("codecCaps.profileLevels[{0}].level: {1}, .profile: {2}", Integer.valueOf(i), Integer.valueOf(capabilitiesForType.profileLevels[i].level), Integer.valueOf(capabilitiesForType.profileLevels[i].profile));
            MediaCodecInfo.CodecProfileLevel codecProfileLevel = capabilitiesForType.profileLevels[i];
            i2 |= codecProfileLevel.profile;
            i3 |= codecProfileLevel.level;
            i++;
            c = c;
            z = z;
        }
        iArr[14] = i2;
        iArr[15] = i3;
        MC_LOG_INFO("  supported bitrates: {0}-{1}", Integer.valueOf(iArr[z ? 1 : 0]), Integer.valueOf(iArr[1]));
        MC_LOG_INFO("  supported widths: {0}-{1}", Integer.valueOf(iArr[2]), Integer.valueOf(iArr[3]));
        MC_LOG_INFO("  supported heights: {0}-{1}", Integer.valueOf(iArr[4]), Integer.valueOf(iArr[5]));
        MC_LOG_INFO("  supported framerates: {0}-{1}", Integer.valueOf(iArr[6]), Integer.valueOf(iArr[7]));
        MC_LOG_INFO("  width alignment: {0}", Integer.valueOf(iArr[8]));
        MC_LOG_INFO("  height alignment: {0}", Integer.valueOf(iArr[c]));
        MC_LOG_INFO("  complexity range: {0}-{1}", Integer.valueOf(iArr[10]), Integer.valueOf(iArr[11]));
        MC_LOG_INFO("  quality range: {0}-{1}", Integer.valueOf(iArr[12]), Integer.valueOf(iArr[13]));
        MC_LOG_INFO("  supported profiles: {0}", Integer.valueOf(iArr[14]));
        MC_LOG_INFO("  supported levels: {0}", Integer.valueOf(iArr[15]));
        return iArr;
    }

    private static int[] GetVideoCodecImageCapabilities(String str, String str2, int i, int i2, int i3, float f, float f2) {
        boolean z;
        int i4;
        int integer;
        int iDequeueInputBuffer;
        int[] iArr;
        byte b;
        if (str.startsWith("OMX.MTK")) {
            i4 = 16;
            z = true;
        } else {
            z = false;
            i4 = 2;
        }
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setInteger("width", i);
        mediaFormat.setInteger("height", i2);
        mediaFormat.setInteger("color-format", 2135033992);
        mediaFormat.setInteger("bitrate", i3);
        mediaFormat.setFloat("frame-rate", f);
        mediaFormat.setFloat("i-frame-interval", f2);
        mediaFormat.setString("mime", str2);
        MC_LOG_DEBUG("configFormat: {0}", mediaFormat);
        int[] iArr2 = null;
        try {
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            try {
                mediaCodecCreateByCodecName.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 1);
                int[] iArr3 = new int[5];
                mediaCodecCreateByCodecName.start();
                MediaFormat inputFormat = mediaCodecCreateByCodecName.getInputFormat();
                MC_LOG_DEBUG("inputFormat: {0}", inputFormat);
                try {
                    integer = inputFormat.getInteger("slice-height");
                } catch (Exception e) {
                    MC_LOG_DEBUG("Failed to get slice height from format, error: {0}", e.getMessage());
                    integer = i2;
                }
                iArr3[0] = integer;
                do {
                    iDequeueInputBuffer = mediaCodecCreateByCodecName.dequeueInputBuffer(10000L);
                } while (iDequeueInputBuffer < 0);
                Image inputImage = mediaCodecCreateByCodecName.getInputImage(iDequeueInputBuffer);
                if (inputImage == null) {
                    MC_LOG_ERROR("Failed to get input image from the media codec", new Object[0]);
                    mediaCodecCreateByCodecName.stop();
                    mediaCodecCreateByCodecName.release();
                    return null;
                }
                Image.Plane[] planes = inputImage.getPlanes();
                int rowStride = planes[0].getRowStride();
                int pixelStride = planes[1].getPixelStride();
                int rowStride2 = planes[1].getRowStride();
                if (z) {
                    rowStride = AlignValue(rowStride, i4);
                    rowStride2 = rowStride >> 1;
                }
                MC_LOG_DEBUG("plane0RowStride: {0}", Integer.valueOf(rowStride));
                iArr3[1] = rowStride;
                MC_LOG_DEBUG("plane1RowStride: {0}", Integer.valueOf(rowStride2));
                iArr3[2] = rowStride2;
                MC_LOG_DEBUG("plane1PixelStride: {0}", Integer.valueOf(pixelStride));
                int i5 = 3;
                iArr3[3] = pixelStride == 2 ? 1 : 0;
                int i6 = 0;
                while (true) {
                    iArr = iArr2;
                    byte b2 = 86;
                    if (i6 >= i5) {
                        break;
                    }
                    ByteBuffer buffer = planes[i6].getBuffer();
                    if (i6 != 0) {
                        if (i6 == 1) {
                            buffer.put((byte) 85);
                        } else if (i6 != 2) {
                        }
                        i6++;
                        iArr2 = iArr;
                        i5 = 3;
                    } else {
                        b2 = 89;
                    }
                    buffer.put(b2);
                    i6++;
                    iArr2 = iArr;
                    i5 = 3;
                }
                inputImage.close();
                ByteBuffer inputBuffer = mediaCodecCreateByCodecName.getInputBuffer(iDequeueInputBuffer);
                if (inputBuffer == null) {
                    MC_LOG_ERROR("Failed to get input buffer from the media codec", new Object[0]);
                    mediaCodecCreateByCodecName.stop();
                    mediaCodecCreateByCodecName.release();
                    return iArr;
                }
                MC_LOG_DEBUG("sliceHeight: {0}", Integer.valueOf(integer));
                int i7 = rowStride * integer;
                MC_LOG_DEBUG("plane1Pos: {0}", Integer.valueOf(i7));
                byte b3 = inputBuffer.get(i7);
                if (pixelStride == 2) {
                    b = inputBuffer.get(i7 + 1);
                } else {
                    int i8 = ((rowStride2 * integer) / 2) + i7;
                    MC_LOG_DEBUG("plane2Pos: {0}", Integer.valueOf(i8));
                    b = inputBuffer.get(i8);
                }
                if (!(b3 == 85 && b == 86) && b3 == 86 && b == 85) {
                    iArr3[4] = 1;
                } else {
                    iArr3[4] = 0;
                }
                mediaCodecCreateByCodecName.stop();
                mediaCodecCreateByCodecName.release();
                if (pixelStride == 2) {
                    if (iArr3[4] == 0) {
                        MC_LOG_INFO("Colour format is YUV8_420_Biplanar", new Object[0]);
                    } else {
                        MC_LOG_INFO("Colour format is YVU8_420_Biplanar", new Object[0]);
                    }
                } else if (iArr3[4] == 0) {
                    MC_LOG_INFO("Colour format is YUV8_420", new Object[0]);
                } else {
                    MC_LOG_INFO("Colour format is YVU8_420", new Object[0]);
                }
                return iArr3;
            } catch (Exception e2) {
                MC_LOG_ERROR("Failed to configure media codec, error: {0}", e2.getMessage());
                return null;
            }
        } catch (Exception e3) {
            MC_LOG_ERROR("Failed to create media codec, error: {0}", e3.toString());
            return null;
        }
    }

    private static String GetVideoEncoderCodecFromType(String str) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        String strFindEncoderForFormat = new MediaCodecList(1).findEncoderForFormat(mediaFormat);
        MC_LOG_DEBUG("GetVideoEncoderCodecFromType - codecName: {0}", strFindEncoderForFormat);
        return strFindEncoderForFormat;
    }

    public static int KeyDerivationPBKDF(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i, ByteBuffer byteBuffer3) {
        try {
            SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            CharBuffer charBufferDecode = StandardCharsets.UTF_8.decode(byteBuffer);
            char[] cArr = new char[byteBuffer.capacity()];
            charBufferDecode.get(cArr);
            byte[] bArr = new byte[byteBuffer2.capacity()];
            byteBuffer2.get(bArr);
            try {
                byte[] encoded = secretKeyFactory.generateSecret(new PBEKeySpec(cArr, bArr, i, byteBuffer3.capacity() * 8)).getEncoded();
                byteBuffer3.put(encoded);
                return encoded.length;
            } catch (InvalidKeySpecException e) {
                MC_LOG_DEBUG("KeyDerivationPBKDF: invalid key spec, error: " + e.getLocalizedMessage(), new Object[0]);
                return -1;
            }
        } catch (NoSuchAlgorithmException e2) {
            MC_LOG_DEBUG("No such algorithm {0}, error: {1}", "PBKDF2WithHmacSHA256", e2.getLocalizedMessage());
            return -1;
        }
    }

    public static void MC_LOG_DEBUG(String str, Object... objArr) {
    }

    public static void MC_LOG_ERROR(String str, Object... objArr) {
        String str2 = MessageFormat.format(str, objArr);
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String[] strArrSplit = stackTrace[3].getClassName().split("\\.");
        LogInstrumentation.e(TAG, MessageFormat.format("❌️ {0}.{1} - {2}", strArrSplit[strArrSplit.length - 1], stackTrace[3].getMethodName(), str2));
    }

    public static void MC_LOG_INFO(String str, Object... objArr) {
        String str2 = MessageFormat.format(str, objArr);
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String[] strArrSplit = stackTrace[3].getClassName().split("\\.");
        LogInstrumentation.i(TAG, MessageFormat.format("💬️ {0}.{1} - {2}", strArrSplit[strArrSplit.length - 1], stackTrace[3].getMethodName(), str2));
    }

    public static void MC_LOG_WARNING(String str, Object... objArr) {
        String str2 = MessageFormat.format(str, objArr);
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String[] strArrSplit = stackTrace[3].getClassName().split("\\.");
        LogInstrumentation.w(TAG, MessageFormat.format("⚠️ {0}.{1} - {2}", strArrSplit[strArrSplit.length - 1], stackTrace[3].getMethodName(), str2));
    }

    public static byte[] SHA256(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e) {
            MC_LOG_ERROR(TAG, "SHA256: no such algorithm, exception: " + e.getLocalizedMessage());
            return null;
        }
    }

    public static int UpdateCryptor(Cipher cipher, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        try {
            return cipher.update(byteBuffer, byteBuffer2);
        } catch (ProviderException e) {
            MC_LOG_DEBUG("error: " + e.getLocalizedMessage(), new Object[0]);
            MC_LOG_DEBUG("cause: " + e.getCause(), new Object[0]);
            return -1;
        } catch (ShortBufferException e2) {
            MC_LOG_DEBUG("outBuf is not large enough, error: " + e2, new Object[0]);
            return -1;
        } catch (Exception e3) {
            MC_LOG_DEBUG("An unknown exception occurred, error: " + e3, new Object[0]);
            return -1;
        }
    }

    @SuppressLint({"ObsoleteSdkInt"})
    public static void UpdateMediaGallery(String str) {
        Context context = m_Context.get();
        if (context != null) {
            MediaScannerConnection.scanFile(context, new String[]{str}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: com.renderheads.AVPro.MovieCapture.a
                @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                public final void onScanCompleted(String str2, Uri uri) {
                    Manager.MC_LOG_INFO("Scanned {0} -> {1}", str2, uri);
                }
            });
        }
    }

    private static boolean isMimeTypeSupportedByMediaCodec(MediaCodecInfo mediaCodecInfo, String str) {
        for (String str2 : mediaCodecInfo.getSupportedTypes()) {
            if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    private static native void nativeInit();

    public static void setContext(Context context) {
        m_Context = new WeakReference<>(context);
    }

    private static void validateLandscape(MediaCodecInfo.VideoCapabilities videoCapabilities, Size size) {
        int iIntValue;
        int iAlignValue;
        if (size == null || size.height > size.width) {
            MC_LOG_DEBUG("size is not valid", new Object[0]);
            return;
        }
        Range<Integer> supportedWidths = videoCapabilities.getSupportedWidths();
        int widthAlignment = videoCapabilities.getWidthAlignment();
        videoCapabilities.getHeightAlignment();
        int i = size.width;
        int i2 = size.height;
        if (i > ((Integer) supportedWidths.getUpper()).intValue()) {
            MC_LOG_INFO("src width of {0} is greater than the maximum supported width of {1}", Integer.valueOf(i), supportedWidths.getUpper());
            Integer num = (Integer) supportedWidths.getUpper();
            iIntValue = num.intValue();
            iAlignValue = AlignValue((iIntValue * i2) / i, 2);
            MC_LOG_INFO("new width: {0}, height: {1}", num, Integer.valueOf(iAlignValue));
        } else if (i < ((Integer) supportedWidths.getLower()).intValue()) {
            MC_LOG_INFO("src width of {0} is less than the minimum supported width of {1}", Integer.valueOf(i), supportedWidths.getLower());
            Integer num2 = (Integer) supportedWidths.getLower();
            iIntValue = num2.intValue();
            iAlignValue = AlignValue((iIntValue * i2) / i, 2);
            MC_LOG_INFO("new width: {0}, height: {1}", num2, Integer.valueOf(iAlignValue));
        } else {
            iIntValue = i;
            iAlignValue = i2;
        }
        Range<Integer> supportedHeightsFor = videoCapabilities.getSupportedHeightsFor(AlignValue(iIntValue, widthAlignment));
        MC_LOG_INFO("supported heights for width of {0} are [{1}-{2}]", Integer.valueOf(iIntValue), supportedHeightsFor.getLower(), supportedHeightsFor.getUpper());
        if (iAlignValue > ((Integer) supportedHeightsFor.getUpper()).intValue()) {
            MC_LOG_INFO("height of {0} is greater than the maximum supported height of {1}", Integer.valueOf(iAlignValue), supportedHeightsFor.getUpper());
            Integer num3 = (Integer) supportedHeightsFor.getUpper();
            iAlignValue = num3.intValue();
            iIntValue = AlignValue((i * iAlignValue) / i2, 2);
            MC_LOG_INFO("new width: {0}, height: {1}", Integer.valueOf(iIntValue), num3);
        } else if (iAlignValue < ((Integer) supportedHeightsFor.getLower()).intValue()) {
            MC_LOG_INFO("height of {0} is less than the minimum supported height of {1}", Integer.valueOf(iAlignValue), supportedHeightsFor.getLower());
            Integer num4 = (Integer) supportedHeightsFor.getLower();
            iAlignValue = num4.intValue();
            iIntValue = AlignValue((i * iAlignValue) / i2, 2);
            MC_LOG_INFO("new width: {0}, height: {1}", Integer.valueOf(iIntValue), num4);
        }
        size.width = iIntValue;
        size.height = iAlignValue;
    }

    private static void validatePortrait(MediaCodecInfo.VideoCapabilities videoCapabilities, Size size) {
        int iAlignValue;
        int iIntValue;
        if (size == null || size.width >= size.height) {
            MC_LOG_DEBUG("size is not valid for a portrait layout", new Object[0]);
            return;
        }
        Range<Integer> supportedHeights = videoCapabilities.getSupportedHeights();
        videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        int i = size.width;
        int i2 = size.height;
        if (i2 > ((Integer) supportedHeights.getUpper()).intValue()) {
            MC_LOG_INFO("src height of {0} is greater than the maximum supported height of {1}", Integer.valueOf(i2), supportedHeights.getUpper());
            Integer num = (Integer) supportedHeights.getUpper();
            iIntValue = num.intValue();
            iAlignValue = AlignValue((iIntValue * i) / i2, 2);
            MC_LOG_INFO("new width: {0}, height: {1}", Integer.valueOf(iAlignValue), num);
        } else if (i2 < ((Integer) supportedHeights.getLower()).intValue()) {
            MC_LOG_INFO("src height of {0} is less than the minimum supported height of {1}", Integer.valueOf(i2), supportedHeights.getLower());
            Integer num2 = (Integer) supportedHeights.getLower();
            iIntValue = num2.intValue();
            iAlignValue = AlignValue((iIntValue * i) / i2, 2);
            MC_LOG_INFO("new width: {0}, height: {1}", Integer.valueOf(iAlignValue), num2);
        } else {
            iAlignValue = i;
            iIntValue = i2;
        }
        Range<Integer> supportedWidthsFor = videoCapabilities.getSupportedWidthsFor(AlignValue(iIntValue, heightAlignment));
        MC_LOG_INFO("supported widths for height of {0} are [{1}-{2}]", Integer.valueOf(iIntValue), supportedWidthsFor.getLower(), supportedWidthsFor.getUpper());
        if (iAlignValue > ((Integer) supportedWidthsFor.getUpper()).intValue()) {
            MC_LOG_INFO("width of {0} is greater than the maximum supported width of {1}", Integer.valueOf(iAlignValue), supportedWidthsFor.getUpper());
            Integer num3 = (Integer) supportedWidthsFor.getUpper();
            iAlignValue = num3.intValue();
            iIntValue = AlignValue((i2 * iAlignValue) / i, 2);
            MC_LOG_INFO("new width: {0}, height: {1}", num3, Integer.valueOf(iIntValue));
        } else if (iAlignValue < ((Integer) supportedWidthsFor.getLower()).intValue()) {
            MC_LOG_INFO("width of {0} is less than the minimum supported width of {1}", Integer.valueOf(iAlignValue), supportedWidthsFor.getLower());
            Integer num4 = (Integer) supportedWidthsFor.getLower();
            iAlignValue = num4.intValue();
            iIntValue = AlignValue((i2 * iAlignValue) / i, 2);
            MC_LOG_INFO("new width: {0}, height: {1}", num4, Integer.valueOf(iIntValue));
        }
        size.width = iAlignValue;
        size.height = iIntValue;
    }
}
