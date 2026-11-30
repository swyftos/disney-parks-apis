package hk0;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.util.Range;
import com.snap.camerakit.internal.n36;
import java.util.Iterator;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ep {
    public static final TreeSet a = new TreeSet(CollectionsKt.arrayListOf(1080, 720, Integer.valueOf(n36.REGISTER_WITH_USERNAME_PASSWORD_ATTEMPT_FIELD_NUMBER)));

    public static go a() {
        pm pmVar = pm.AUDIO_AAC;
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(pmVar.a(), 44100, 1);
        mediaFormatCreateAudioFormat.setInteger("bitrate", 131072);
        Intrinsics.checkNotNullExpressionValue(mediaFormatCreateAudioFormat, "createAudioFormat(\n     …AUDIO_BIT_RATE)\n        }");
        return new go(pmVar, mediaFormatCreateAudioFormat, null, 0);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x015e  */
    public static go b(qb qbVar) {
        MediaCodecInfo codecInfo;
        qb qbVar2;
        qb targetResolution = qbVar;
        Intrinsics.checkNotNullParameter(targetResolution, "targetResolution");
        if (targetResolution.a <= 0) {
            throw new IllegalStateException("width must be greater than 0");
        }
        if (targetResolution.b <= 0) {
            throw new IllegalStateException("height must be greater than 0");
        }
        pm pmVar = pm.VIDEO_AVC;
        String strA = pmVar.a();
        int codecCount = MediaCodecList.getCodecCount();
        int i = 0;
        loop0: while (true) {
            if (i >= codecCount) {
                codecInfo = null;
                break;
            }
            codecInfo = MediaCodecList.getCodecInfoAt(i);
            if (codecInfo.isEncoder()) {
                for (String str : codecInfo.getSupportedTypes()) {
                    if (str.equalsIgnoreCase(strA)) {
                        break loop0;
                    }
                }
            }
            i++;
        }
        if (codecInfo != null) {
            Intrinsics.checkNotNullParameter(codecInfo, "codecInfo");
            Intrinsics.checkNotNullParameter(targetResolution, "targetResolution");
            MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfo.getCapabilitiesForType(pmVar.a());
            MediaCodecInfo.VideoCapabilities videoCapabilities = capabilitiesForType != null ? capabilitiesForType.getVideoCapabilities() : null;
            if (videoCapabilities == null) {
                Object[] args = new Object[0];
                Intrinsics.checkNotNullParameter("EncoderConfigurations", "tag");
                Intrinsics.checkNotNullParameter(args, "args");
            } else {
                int i2 = targetResolution.a;
                int i3 = targetResolution.b;
                TreeSet treeSet = a;
                TreeSet treeSet2 = new TreeSet((SortedSet) treeSet);
                int iMin = Math.min(i2, i3);
                Object objFirst = treeSet.first();
                Intrinsics.checkNotNullExpressionValue(objFirst, "COMMON_DIMENSIONS.first()");
                int iIntValue = ((Number) objFirst).intValue();
                Object objLast = treeSet.last();
                Intrinsics.checkNotNullExpressionValue(objLast, "COMMON_DIMENSIONS.last()");
                if (iMin <= ((Number) objLast).intValue() && iIntValue <= iMin) {
                    treeSet2.add(Integer.valueOf(iMin));
                }
                Object upper = videoCapabilities.getSupportedHeights().getUpper();
                Intrinsics.checkNotNullExpressionValue(upper, "videoCapabilities.supportedHeights.upper");
                int iIntValue2 = ((Number) upper).intValue();
                Object upper2 = videoCapabilities.getSupportedWidths().getUpper();
                Intrinsics.checkNotNullExpressionValue(upper2, "videoCapabilities.supportedWidths.upper");
                boolean z = iIntValue2 > ((Number) upper2).intValue();
                Range<Integer> supportedWidths = (i3 <= i2 ? !z : z) ? videoCapabilities.getSupportedWidths() : videoCapabilities.getSupportedHeights();
                Iterator itDescendingIterator = treeSet2.descendingIterator();
                Intrinsics.checkNotNullExpressionValue(itDescendingIterator, "targetDimensions.descendingIterator()");
                while (true) {
                    if (itDescendingIterator.hasNext()) {
                        Integer num = (Integer) itDescendingIterator.next();
                        if (supportedWidths.contains(num)) {
                            float fIntValue = num.intValue() / iMin;
                            int i4 = (int) (i2 * fIntValue);
                            int i5 = (int) (i3 * fIntValue);
                            if (!a.contains(num)) {
                                i4 -= i4 % 16;
                                i5 -= i5 % 16;
                            }
                            int widthAlignment = i4 - (i4 % videoCapabilities.getWidthAlignment());
                            int heightAlignment = i5 - (i5 % videoCapabilities.getHeightAlignment());
                            if (videoCapabilities.isSizeSupported(z ? Math.min(widthAlignment, heightAlignment) : Math.max(widthAlignment, heightAlignment), z ? Math.max(widthAlignment, heightAlignment) : Math.min(widthAlignment, heightAlignment))) {
                                qbVar2 = new qb(widthAlignment, heightAlignment);
                                qbVar2.toString();
                                Object[] args2 = new Object[0];
                                Intrinsics.checkNotNullParameter("EncoderConfigurations", "tag");
                                Intrinsics.checkNotNullParameter(args2, "args");
                                break;
                            }
                        }
                    } else {
                        Object[] args3 = new Object[0];
                        Intrinsics.checkNotNullParameter("EncoderConfigurations", "tag");
                        Intrinsics.checkNotNullParameter(args3, "args");
                    }
                }
                if (qbVar2 != null) {
                    targetResolution = qbVar2;
                }
            }
            qbVar2 = null;
            if (qbVar2 != null) {
                targetResolution = qbVar2;
            }
        }
        int iCeil = (int) Math.ceil(((double) (targetResolution.a * targetResolution.b * 30)) * 0.15d);
        pm pmVar2 = pm.VIDEO_AVC;
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(pmVar2.a(), targetResolution.a, targetResolution.b);
        Intrinsics.checkNotNullExpressionValue(mediaFormatCreateVideoFormat, "createVideoFormat(\n     …solution.height\n        )");
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger("bitrate", iCeil);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", 30);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
        go goVar = new go(pmVar2, mediaFormatCreateVideoFormat, null, 0);
        goVar.b(false);
        com.google.common.base.s.d(true);
        goVar.f = 1000L;
        return goVar;
    }
}
