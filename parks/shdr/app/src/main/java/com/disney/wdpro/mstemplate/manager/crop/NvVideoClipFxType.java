package com.disney.wdpro.mstemplate.manager.crop;

import com.disney.wdpro.mstemplate.common.NvsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001dB'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/mstemplate/manager/crop/NvVideoClipFxType;", "", "builtinName", "", "keyframeParams", "", "identify", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getBuiltinName", "()Ljava/lang/String;", "getKeyframeParams", "()Ljava/util/List;", "getIdentify", "NONE", "FACE_EFFECT", "MATTING", "SEGMENTATION", "SEGMENTATION_BACKGROUND", "COLOR_MATTING", "FILTER", "ADJUST", "PLUGIN", "ACTION_EFFECT", "MASK", "CROPPER_MASK", "CROPPER_TRANS", "CROPPER_TRANS_SCALE", "PROPERTY", "Companion", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum NvVideoClipFxType {
    NONE("", CollectionsKt.emptyList(), ""),
    FACE_EFFECT(NvsConstants.VIDEO_FX_AR_SCENE, CollectionsKt.emptyList(), ""),
    MATTING(NvsConstants.SET_ALPHA, CollectionsKt.emptyList(), ""),
    SEGMENTATION(NvsConstants.SEGMENTATION, CollectionsKt.emptyList(), ""),
    SEGMENTATION_BACKGROUND("Segmentation Background Fill", CollectionsKt.emptyList(), ""),
    COLOR_MATTING("Master Keyer", CollectionsKt.emptyList(), ""),
    FILTER("", CollectionsKt.emptyList(), ""),
    ADJUST("", CollectionsKt.emptyList(), ""),
    PLUGIN("", CollectionsKt.emptyList(), ""),
    ACTION_EFFECT("", CollectionsKt.emptyList(), ""),
    MASK("", CollectionsKt.emptyList(), ""),
    CROPPER_MASK("Crop", CollectionsKt.emptyList(), ""),
    CROPPER_TRANS(NvsConstants.FX_TRANSFORM_2D, CollectionsKt.emptyList(), ""),
    CROPPER_TRANS_SCALE(NvsConstants.FX_TRANSFORM_2D, CollectionsKt.emptyList(), ""),
    PROPERTY("", CollectionsKt.emptyList(), "");

    private final String builtinName;
    private final String identify;
    private final List<String> keyframeParams;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/mstemplate/manager/crop/NvVideoClipFxType$Companion;", "", "<init>", "()V", "values", "", "Lcom/disney/wdpro/mstemplate/manager/crop/NvVideoClipFxType;", "()[Lcom/disney/wdpro/mstemplate/manager/crop/NvVideoClipFxType;", "queryFxType", "builtinName", "", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NvVideoClipFxType queryFxType(String builtinName) {
            Intrinsics.checkNotNullParameter(builtinName, "builtinName");
            for (NvVideoClipFxType nvVideoClipFxType : CollectionsKt.listOf((Object[]) new NvVideoClipFxType[]{NvVideoClipFxType.FACE_EFFECT, NvVideoClipFxType.MATTING, NvVideoClipFxType.SEGMENTATION, NvVideoClipFxType.SEGMENTATION_BACKGROUND, NvVideoClipFxType.CROPPER_TRANS, NvVideoClipFxType.CROPPER_MASK})) {
                if (Intrinsics.areEqual(nvVideoClipFxType.getBuiltinName(), builtinName)) {
                    return nvVideoClipFxType;
                }
            }
            if (SetsKt.setOf((Object[]) new String[]{NvsConstants.FX_VIGNETTE, NvsConstants.FX_SHARPEN, NvsConstants.ADJUST_TYPE_BASIC_IMAGE_ADJUST, NvsConstants.ADJUST_TINT}).contains(builtinName)) {
                return NvVideoClipFxType.ADJUST;
            }
            return SetsKt.setOf((Object[]) new String[]{"Fast Blur", NvsConstants.BLURNAME, "Dir Blur", "Zoom Blur", "Spiral Blur", "Particle Blur", "Box Blur", "Line Effect", "Edge", "Grid", "Chromatic Aberration", "Multi Shots", "Emptiness", NvsConstants.MOSAICNAME, "Flying Dot", "Noise", "Water Ripple", "Distortion", "Noise Wave", "Signal Generator", "Camera Distortion", "Liquefaction", "Vortex", "Optical Compensation", "Page Curl"}).contains(builtinName) ? NvVideoClipFxType.PLUGIN : NvVideoClipFxType.NONE;
        }

        public final NvVideoClipFxType[] values() {
            return new NvVideoClipFxType[]{NvVideoClipFxType.NONE, NvVideoClipFxType.FACE_EFFECT, NvVideoClipFxType.MATTING, NvVideoClipFxType.SEGMENTATION, NvVideoClipFxType.SEGMENTATION_BACKGROUND, NvVideoClipFxType.COLOR_MATTING, NvVideoClipFxType.FILTER, NvVideoClipFxType.ADJUST, NvVideoClipFxType.PLUGIN, NvVideoClipFxType.ACTION_EFFECT, NvVideoClipFxType.MASK, NvVideoClipFxType.CROPPER_MASK, NvVideoClipFxType.CROPPER_TRANS, NvVideoClipFxType.CROPPER_TRANS_SCALE, NvVideoClipFxType.PROPERTY};
        }
    }

    NvVideoClipFxType(String str, List list, String str2) {
        this.builtinName = str;
        this.keyframeParams = list;
        this.identify = str2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getBuiltinName() {
        return this.builtinName;
    }

    public final String getIdentify() {
        return this.identify;
    }

    public final List<String> getKeyframeParams() {
        return this.keyframeParams;
    }
}
