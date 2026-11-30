package com.disney.wdpro.mstemplate.manager.crop;

import com.disney.wdpro.mstemplate.common.NvsConstants;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.meicam.sdk.NvsFx;
import com.meicam.sdk.NvsPointD;
import com.meicam.sdk.NvsVideoClip;
import com.meicam.sdk.NvsVideoFx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a&\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t\u001a\u0012\u0010\u000b\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u001a6\u0010\u0013\u001a\u0004\u0018\u00010\u0014*\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u001a\u001e\u0010\u001b\u001a\u00020\t*\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000e2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0001\u001a,\u0010\u001c\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u001e0\u001d*\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000e2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0001\u001a \u0010\u001f\u001a\u0004\u0018\u00010\u0014*\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000e2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0001\u001a\u001a\u0010 \u001a\u00020!*\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\t\u001a\u000e\u0010'\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010\"\u0015\u0010#\u001a\u00020\u000e*\u00020$8F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006)"}, d2 = {"videoClipFxTypeTag", "", NvsCropExtKt.videoClipFxIndicateTag, "setCropper", "", "Lcom/meicam/sdk/NvsVideoClip;", "model", "Lcom/disney/wdpro/mstemplate/manager/crop/NvCropperModel;", "checkInit", "", "variantMode", "setCropperTransform", "videoClipRawFxTypes", "", "Lcom/disney/wdpro/mstemplate/manager/crop/NvVideoClipFxType;", "getVideoClipRawFxTypes", "()Ljava/util/List;", "videoClipFxTypes", "getVideoClipFxTypes", "appendFx", "Lcom/meicam/sdk/NvsVideoFx;", "type", "fxInfo", "Lcom/disney/wdpro/mstemplate/manager/crop/NvVideoClipFxInfo;", "itemIndicate", "trim", "Lcom/disney/wdpro/mstemplate/manager/crop/NvVideoClipFxTrimInfo;", "removeFx", "queryFxInfo", "Lkotlin/Pair;", "Lcom/disney/wdpro/mstemplate/manager/crop/MeicamFxAddingMethodType;", "queryFx", "findFxIndex", "", "isRawFx", "videoClipFxType", "Lcom/meicam/sdk/NvsFx;", "getVideoClipFxType", "(Lcom/meicam/sdk/NvsFx;)Lcom/disney/wdpro/mstemplate/manager/crop/NvVideoClipFxType;", "logError", "message", "msTemplate_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class NvsCropExtKt {
    public static final String videoClipFxIndicateTag = "videoClipFxIndicateTag";
    public static final String videoClipFxTypeTag = "videoClipFxTypeTag";
    private static final List<NvVideoClipFxType> videoClipFxTypes;
    private static final List<NvVideoClipFxType> videoClipRawFxTypes;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NvVideoClipFxType.values().length];
            try {
                iArr[NvVideoClipFxType.FACE_EFFECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NvVideoClipFxType.MATTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NvVideoClipFxType.SEGMENTATION_BACKGROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NvVideoClipFxType.CROPPER_MASK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[NvVideoClipFxType.SEGMENTATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[NvVideoClipFxType.FILTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[NvVideoClipFxType.ADJUST.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[NvVideoClipFxType.ACTION_EFFECT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[NvVideoClipFxType.PLUGIN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[NvVideoClipFxType.COLOR_MATTING.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[NvVideoClipFxType.CROPPER_TRANS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[NvVideoClipFxType.CROPPER_TRANS_SCALE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[NvVideoClipFxType.NONE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[NvVideoClipFxType.PROPERTY.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[NvVideoClipFxType.MASK.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        NvVideoClipFxType nvVideoClipFxType = NvVideoClipFxType.MATTING;
        NvVideoClipFxType nvVideoClipFxType2 = NvVideoClipFxType.SEGMENTATION;
        NvVideoClipFxType nvVideoClipFxType3 = NvVideoClipFxType.SEGMENTATION_BACKGROUND;
        NvVideoClipFxType nvVideoClipFxType4 = NvVideoClipFxType.FACE_EFFECT;
        NvVideoClipFxType nvVideoClipFxType5 = NvVideoClipFxType.CROPPER_TRANS;
        NvVideoClipFxType nvVideoClipFxType6 = NvVideoClipFxType.CROPPER_MASK;
        NvVideoClipFxType nvVideoClipFxType7 = NvVideoClipFxType.CROPPER_TRANS_SCALE;
        NvVideoClipFxType nvVideoClipFxType8 = NvVideoClipFxType.COLOR_MATTING;
        NvVideoClipFxType nvVideoClipFxType9 = NvVideoClipFxType.NONE;
        NvVideoClipFxType nvVideoClipFxType10 = NvVideoClipFxType.FILTER;
        NvVideoClipFxType nvVideoClipFxType11 = NvVideoClipFxType.ADJUST;
        NvVideoClipFxType nvVideoClipFxType12 = NvVideoClipFxType.PLUGIN;
        videoClipRawFxTypes = CollectionsKt.listOf((Object[]) new NvVideoClipFxType[]{nvVideoClipFxType, nvVideoClipFxType2, nvVideoClipFxType3, nvVideoClipFxType4, nvVideoClipFxType5, nvVideoClipFxType6, nvVideoClipFxType7, nvVideoClipFxType8, nvVideoClipFxType9, nvVideoClipFxType10, nvVideoClipFxType11, nvVideoClipFxType12, NvVideoClipFxType.ACTION_EFFECT, NvVideoClipFxType.MASK});
        videoClipFxTypes = CollectionsKt.listOf((Object[]) new NvVideoClipFxType[]{nvVideoClipFxType9, nvVideoClipFxType10, nvVideoClipFxType11, nvVideoClipFxType12});
    }

    public static final NvsVideoFx appendFx(NvsVideoClip nvsVideoClip, NvVideoClipFxType type, NvVideoClipFxInfo fxInfo, String str, NvVideoClipFxTrimInfo nvVideoClipFxTrimInfo) {
        NvsVideoFx nvsVideoFxInsertBuiltinFx;
        Intrinsics.checkNotNullParameter(nvsVideoClip, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(fxInfo, "fxInfo");
        boolean zContains = videoClipRawFxTypes.contains(type);
        int iFindFxIndex = findFxIndex(nvsVideoClip, type, zContains);
        String builtinName = type.getBuiltinName();
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                if (zContains) {
                    nvsVideoFxInsertBuiltinFx = nvsVideoClip.insertRawBuiltinFx(builtinName, iFindFxIndex);
                    if (nvsVideoFxInsertBuiltinFx != null) {
                        nvsVideoFxInsertBuiltinFx.setBooleanVal(NvsConstants.VIDEO_FX_SINGLE_BUFFER_MODE, false);
                    }
                } else {
                    nvsVideoFxInsertBuiltinFx = nvsVideoClip.insertBuiltinFx(builtinName, iFindFxIndex);
                }
                if (nvsVideoFxInsertBuiltinFx != null) {
                    nvsVideoFxInsertBuiltinFx.setIntVal("Forehead Height Warp Strategy", Integer.MAX_VALUE);
                }
                break;
            case 2:
            case 3:
            case 4:
                nvsVideoFxInsertBuiltinFx = !zContains ? nvsVideoClip.insertBuiltinFx(builtinName, iFindFxIndex) : nvsVideoClip.insertRawBuiltinFx(builtinName, iFindFxIndex);
                break;
            case 5:
                nvsVideoFxInsertBuiltinFx = zContains ? nvsVideoClip.insertRawBuiltinFx(builtinName, iFindFxIndex) : nvsVideoClip.insertBuiltinFx(builtinName, iFindFxIndex);
                if (nvsVideoFxInsertBuiltinFx != null) {
                    nvsVideoFxInsertBuiltinFx.setBooleanVal(NvsConstants.INVERSE_SEGMENT, true);
                }
                break;
            case 6:
            case 7:
                if (!zContains) {
                    nvsVideoFxInsertBuiltinFx = !fxInfo.isBuiltin() ? nvsVideoClip.insertPackagedFx(fxInfo.getFx(), iFindFxIndex) : nvsVideoClip.insertBuiltinFx(fxInfo.getFx(), iFindFxIndex);
                } else if (!fxInfo.isBuiltin()) {
                    nvsVideoFxInsertBuiltinFx = nvsVideoClip.insertRawPackagedFx(fxInfo.getFx(), iFindFxIndex);
                } else {
                    nvsVideoFxInsertBuiltinFx = nvsVideoClip.insertRawBuiltinFx(fxInfo.getFx(), iFindFxIndex);
                }
                break;
            case 8:
                if (nvVideoClipFxTrimInfo == null) {
                    return null;
                }
                if (!zContains) {
                    nvsVideoFxInsertBuiltinFx = !fxInfo.isBuiltin() ? nvsVideoClip.insertPackagedFx(fxInfo.getFx(), iFindFxIndex, nvVideoClipFxTrimInfo.getInPoint(), nvVideoClipFxTrimInfo.getOutPoint() - nvVideoClipFxTrimInfo.getInPoint()) : nvsVideoClip.insertBuiltinFx(fxInfo.getFx(), iFindFxIndex, nvVideoClipFxTrimInfo.getInPoint(), nvVideoClipFxTrimInfo.getOutPoint() - nvVideoClipFxTrimInfo.getInPoint());
                } else if (!fxInfo.isBuiltin()) {
                    nvsVideoFxInsertBuiltinFx = nvsVideoClip.insertRawPackagedFx(fxInfo.getFx(), iFindFxIndex, nvVideoClipFxTrimInfo.getInPoint(), nvVideoClipFxTrimInfo.getOutPoint() - nvVideoClipFxTrimInfo.getInPoint());
                } else {
                    nvsVideoFxInsertBuiltinFx = nvsVideoClip.insertRawBuiltinFx(fxInfo.getFx(), iFindFxIndex, nvVideoClipFxTrimInfo.getInPoint(), nvVideoClipFxTrimInfo.getOutPoint() - nvVideoClipFxTrimInfo.getInPoint());
                }
                break;
            case 9:
                if (!zContains) {
                    nvsVideoFxInsertBuiltinFx = nvsVideoClip.insertBuiltinFx(fxInfo.getFx(), iFindFxIndex);
                } else {
                    nvsVideoFxInsertBuiltinFx = nvsVideoClip.insertRawBuiltinFx(fxInfo.getFx(), iFindFxIndex);
                    if (nvsVideoFxInsertBuiltinFx != null) {
                        nvsVideoFxInsertBuiltinFx.setBooleanVal(NvsConstants.KEY_CROPPER_FORCE_IDENTICAL_POSITION, true);
                    }
                }
                break;
            case 10:
                nvsVideoFxInsertBuiltinFx = zContains ? nvsVideoClip.insertRawBuiltinFx(builtinName, iFindFxIndex) : nvsVideoClip.insertBuiltinFx(builtinName, iFindFxIndex);
                if (nvsVideoFxInsertBuiltinFx != null) {
                    nvsVideoFxInsertBuiltinFx.setBooleanVal("Spill Removal", true);
                }
                if (nvsVideoFxInsertBuiltinFx != null) {
                    nvsVideoFxInsertBuiltinFx.setFloatVal("Spill Removal Intensity", TangramUtils.DEFAULT_ZERO_MARGIN);
                }
                break;
            case 11:
            case 12:
                if (!zContains) {
                    nvsVideoFxInsertBuiltinFx = nvsVideoClip.insertBuiltinFx(builtinName, iFindFxIndex);
                } else {
                    nvsVideoFxInsertBuiltinFx = nvsVideoClip.insertRawBuiltinFx(builtinName, iFindFxIndex);
                    if (nvsVideoFxInsertBuiltinFx != null) {
                        nvsVideoFxInsertBuiltinFx.setBooleanVal(NvsConstants.KEY_CROPPER_IS_NORMALIZED_COORD, true);
                    }
                    if (type != NvVideoClipFxType.CROPPER_TRANS_SCALE && nvsVideoFxInsertBuiltinFx != null) {
                        nvsVideoFxInsertBuiltinFx.setBooleanVal(NvsConstants.KEY_CROPPER_FORCE_IDENTICAL_POSITION, true);
                    }
                }
                break;
            case 13:
                return null;
            case 14:
            case 15:
                nvsVideoClip.enablePropertyVideoFx(true);
                return nvsVideoClip.getPropertyVideoFx();
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (nvsVideoFxInsertBuiltinFx != null) {
            if (str != null) {
                nvsVideoFxInsertBuiltinFx.setAttachment(str, videoClipFxIndicateTag);
            }
            nvsVideoFxInsertBuiltinFx.setAttachment(type.name(), "videoClipFxTypeTag");
        }
        return nvsVideoFxInsertBuiltinFx;
    }

    public static /* synthetic */ NvsVideoFx appendFx$default(NvsVideoClip nvsVideoClip, NvVideoClipFxType nvVideoClipFxType, NvVideoClipFxInfo nvVideoClipFxInfo, String str, NvVideoClipFxTrimInfo nvVideoClipFxTrimInfo, int i, Object obj) {
        if ((i & 2) != 0) {
            nvVideoClipFxInfo = new NvVideoClipFxInfo(true, "");
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            nvVideoClipFxTrimInfo = null;
        }
        return appendFx(nvsVideoClip, nvVideoClipFxType, nvVideoClipFxInfo, str, nvVideoClipFxTrimInfo);
    }

    public static final int findFxIndex(NvsVideoClip nvsVideoClip, NvVideoClipFxType type, boolean z) {
        NvVideoClipFxType videoClipFxType;
        Intrinsics.checkNotNullParameter(nvsVideoClip, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        List<NvVideoClipFxType> list = videoClipRawFxTypes;
        int rawFxCount = nvsVideoClip.getRawFxCount();
        if (!z) {
            list = videoClipFxTypes;
            rawFxCount = nvsVideoClip.getFxCount();
        }
        int iIndexOf = list.indexOf(type);
        if (iIndexOf == -1) {
            System.out.println((Object) ("videoClipRawFxTypes not exit type:" + type.name()));
            return rawFxCount;
        }
        if (rawFxCount > 0) {
            for (int i = 0; i < rawFxCount; i++) {
                NvsFx nvsFxFindFxIndex$getClipFx = findFxIndex$getClipFx(nvsVideoClip, i, z);
                if (nvsFxFindFxIndex$getClipFx == null || (videoClipFxType = getVideoClipFxType(nvsFxFindFxIndex$getClipFx)) == null) {
                    videoClipFxType = NvVideoClipFxType.NONE;
                }
                if (list.indexOf(videoClipFxType) > iIndexOf) {
                    return i;
                }
            }
        }
        return rawFxCount;
    }

    private static final NvsFx findFxIndex$getClipFx(NvsVideoClip nvsVideoClip, int i, boolean z) {
        return z ? nvsVideoClip.getRawFxByIndex(i) : nvsVideoClip.getFxByIndex(i);
    }

    public static final NvVideoClipFxType getVideoClipFxType(NvsFx nvsFx) {
        Intrinsics.checkNotNullParameter(nvsFx, "<this>");
        Object attachment = nvsFx.getAttachment("videoClipFxTypeTag");
        NvVideoClipFxType nvVideoClipFxType = null;
        String str = attachment instanceof String ? (String) attachment : null;
        if (str == null) {
            return NvVideoClipFxType.NONE;
        }
        for (NvVideoClipFxType nvVideoClipFxType2 : NvVideoClipFxType.values()) {
            if (Intrinsics.areEqual(nvVideoClipFxType2.name(), str)) {
                nvVideoClipFxType = nvVideoClipFxType2;
                break;
            }
        }
        return nvVideoClipFxType == null ? NvVideoClipFxType.NONE : nvVideoClipFxType;
    }

    public static final List<NvVideoClipFxType> getVideoClipFxTypes() {
        return videoClipFxTypes;
    }

    public static final List<NvVideoClipFxType> getVideoClipRawFxTypes() {
        return videoClipRawFxTypes;
    }

    public static final void logError(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public static final NvsVideoFx queryFx(NvsVideoClip nvsVideoClip, NvVideoClipFxType type, String str) {
        Intrinsics.checkNotNullParameter(nvsVideoClip, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        return (NvsVideoFx) queryFxInfo(nvsVideoClip, type, str).getFirst();
    }

    public static /* synthetic */ NvsVideoFx queryFx$default(NvsVideoClip nvsVideoClip, NvVideoClipFxType nvVideoClipFxType, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return queryFx(nvsVideoClip, nvVideoClipFxType, str);
    }

    public static final Pair queryFxInfo(NvsVideoClip nvsVideoClip, NvVideoClipFxType type, String str) {
        NvsVideoFx rawFxByIndex;
        Intrinsics.checkNotNullParameter(nvsVideoClip, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        boolean z = true;
        if (type == NvVideoClipFxType.PROPERTY || type == NvVideoClipFxType.MASK) {
            if (!nvsVideoClip.isPropertyVideoFxEnabled()) {
                nvsVideoClip.enablePropertyVideoFx(true);
            }
            return new Pair(nvsVideoClip.getPropertyVideoFx(), MeicamFxAddingMethodType.PROPERTY);
        }
        int rawFxCount = nvsVideoClip.getRawFxCount();
        if (rawFxCount <= 0) {
            rawFxByIndex = null;
            break;
        }
        int i = 0;
        while (true) {
            if (i < rawFxCount) {
                rawFxByIndex = nvsVideoClip.getRawFxByIndex(i);
                if (rawFxByIndex != null && queryFxInfo$checkFx(rawFxByIndex, type, str)) {
                    break;
                }
                i++;
            } else {
                rawFxByIndex = null;
                break;
            }
        }
        if (rawFxByIndex == null) {
            int fxCount = nvsVideoClip.getFxCount();
            if (fxCount <= 0) {
                z = false;
                break;
            }
            int i2 = 0;
            while (true) {
                if (i2 < fxCount) {
                    NvsVideoFx fxByIndex = nvsVideoClip.getFxByIndex(i2);
                    if (fxByIndex != null && queryFxInfo$checkFx(fxByIndex, type, str)) {
                        z = false;
                        rawFxByIndex = fxByIndex;
                        break;
                    }
                    i2++;
                } else {
                    z = false;
                    break;
                }
            }
        }
        return new Pair(rawFxByIndex, z ? MeicamFxAddingMethodType.RAW : MeicamFxAddingMethodType.NORMAL);
    }

    private static final boolean queryFxInfo$checkFx(NvsVideoFx nvsVideoFx, NvVideoClipFxType nvVideoClipFxType, String str) {
        Object attachment = nvsVideoFx.getAttachment("videoClipFxTypeTag");
        String str2 = attachment instanceof String ? (String) attachment : null;
        if (str == null) {
            return Intrinsics.areEqual(str2, nvVideoClipFxType.name());
        }
        Object attachment2 = nvsVideoFx.getAttachment(videoClipFxIndicateTag);
        return Intrinsics.areEqual(str2, nvVideoClipFxType.name()) && Intrinsics.areEqual(attachment2 instanceof String ? (String) attachment2 : null, str);
    }

    public static /* synthetic */ Pair queryFxInfo$default(NvsVideoClip nvsVideoClip, NvVideoClipFxType nvVideoClipFxType, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return queryFxInfo(nvsVideoClip, nvVideoClipFxType, str);
    }

    public static final boolean removeFx(NvsVideoClip nvsVideoClip, NvVideoClipFxType type, String str) {
        Intrinsics.checkNotNullParameter(nvsVideoClip, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Pair pairQueryFxInfo = queryFxInfo(nvsVideoClip, type, str);
        NvsVideoFx nvsVideoFx = (NvsVideoFx) pairQueryFxInfo.getFirst();
        if (nvsVideoFx == null) {
            return false;
        }
        if (type == NvVideoClipFxType.MASK || pairQueryFxInfo.getSecond() == MeicamFxAddingMethodType.PROPERTY) {
            return true;
        }
        return pairQueryFxInfo.getSecond() == MeicamFxAddingMethodType.RAW ? nvsVideoClip.removeRawFx(nvsVideoFx.getIndex()) : nvsVideoClip.removeFx(nvsVideoFx.getIndex());
    }

    public static /* synthetic */ boolean removeFx$default(NvsVideoClip nvsVideoClip, NvVideoClipFxType nvVideoClipFxType, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return removeFx(nvsVideoClip, nvVideoClipFxType, str);
    }

    public static final void setCropper(NvsVideoClip nvsVideoClip, NvCropperModel model, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(nvsVideoClip, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        if (z && model.isInitial()) {
            removeFx$default(nvsVideoClip, NvVideoClipFxType.CROPPER_MASK, null, 2, null);
            removeFx$default(nvsVideoClip, NvVideoClipFxType.CROPPER_TRANS, null, 2, null);
            if (z2) {
                return;
            }
            nvsVideoClip.setRawFilterProcessesMode(NvsRawVideoProcessMode.NONE.getValue());
            return;
        }
        if (!z2) {
            nvsVideoClip.setRawFilterProcessesMode(NvsRawVideoProcessMode.VAR_SIZE_WITH_FILL_MODE_USED.getValue());
        }
        setCropperTransform(nvsVideoClip, model);
        NvVideoClipFxType nvVideoClipFxType = NvVideoClipFxType.CROPPER_MASK;
        NvsVideoFx nvsVideoFxQueryFx$default = queryFx$default(nvsVideoClip, nvVideoClipFxType, null, 2, null);
        if (nvsVideoFxQueryFx$default == null) {
            nvsVideoFxQueryFx$default = appendFx$default(nvsVideoClip, nvVideoClipFxType, null, null, null, 14, null);
        }
        ArrayList arrayList = new ArrayList();
        Iterator<NvsPointD> it = model.getRegionPointArray().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        if (nvsVideoFxQueryFx$default != null) {
            nvsVideoFxQueryFx$default.setAttachment(String.valueOf(model.getCropperRatio().getValue()), "CropAspectRatioMode");
        }
        if (nvsVideoFxQueryFx$default != null) {
            nvsVideoFxQueryFx$default.setMenuVal("Coordinate System Type", "NDC");
        }
        if (nvsVideoFxQueryFx$default != null) {
            nvsVideoFxQueryFx$default.setFloatVal("Bounding Left", ((NvsPointD) arrayList.get(0)).x);
        }
        if (nvsVideoFxQueryFx$default != null) {
            nvsVideoFxQueryFx$default.setFloatVal("Bounding Right", ((NvsPointD) arrayList.get(2)).x);
        }
        if (nvsVideoFxQueryFx$default != null) {
            nvsVideoFxQueryFx$default.setFloatVal("Bounding Top", ((NvsPointD) arrayList.get(0)).y);
        }
        if (nvsVideoFxQueryFx$default != null) {
            nvsVideoFxQueryFx$default.setFloatVal("Bounding Bottom", ((NvsPointD) arrayList.get(2)).y);
        }
    }

    public static /* synthetic */ void setCropper$default(NvsVideoClip nvsVideoClip, NvCropperModel nvCropperModel, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        setCropper(nvsVideoClip, nvCropperModel, z, z2);
    }

    public static final void setCropperTransform(NvsVideoClip nvsVideoClip, NvCropperModel model) {
        Intrinsics.checkNotNullParameter(nvsVideoClip, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        NvVideoClipFxType nvVideoClipFxType = NvVideoClipFxType.CROPPER_TRANS;
        NvsVideoFx nvsVideoFxQueryFx$default = queryFx$default(nvsVideoClip, nvVideoClipFxType, null, 2, null);
        if (nvsVideoFxQueryFx$default == null) {
            nvsVideoFxQueryFx$default = appendFx$default(nvsVideoClip, nvVideoClipFxType, null, null, null, 14, null);
        }
        if (nvsVideoFxQueryFx$default != null) {
            nvsVideoFxQueryFx$default.setFloatVal("Trans X", model.getTransformX());
        }
        if (nvsVideoFxQueryFx$default != null) {
            nvsVideoFxQueryFx$default.setFloatVal("Trans Y", model.getTransformY());
        }
        if (nvsVideoFxQueryFx$default != null) {
            nvsVideoFxQueryFx$default.setFloatVal("Scale X", model.getScaleX());
        }
        if (nvsVideoFxQueryFx$default != null) {
            nvsVideoFxQueryFx$default.setFloatVal("Scale Y", Math.abs(model.getScaleY()));
        }
        if (nvsVideoFxQueryFx$default != null) {
            nvsVideoFxQueryFx$default.setFloatVal("Rotation", model.getRotation());
        }
    }
}
