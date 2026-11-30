package com.disney.wdpro.mstemplate.manager.crop;

import com.disney.wdpro.mstemplate.common.NvsConstants;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.meicam.sdk.NvsFx;
import com.meicam.sdk.NvsPointD;
import com.meicam.sdk.NvsVideoClip;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0017\u001a\u00020\u0000H\u0016J\u0006\u0010\u0018\u001a\u00020\u0019R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/mstemplate/manager/crop/NvCropperModel;", "Lcom/disney/wdpro/mstemplate/manager/crop/NvTransformModel;", "<init>", "()V", "cropperRatio", "Lcom/disney/wdpro/mstemplate/manager/crop/NvEditAspectRatioMode;", "getCropperRatio", "()Lcom/disney/wdpro/mstemplate/manager/crop/NvEditAspectRatioMode;", "setCropperRatio", "(Lcom/disney/wdpro/mstemplate/manager/crop/NvEditAspectRatioMode;)V", NvsConstants.KEY_CROPPER_ASSET_ASPECT_RATIO, "", "getCropperAssetAspectRatio", "()F", "setCropperAssetAspectRatio", "(F)V", "regionPointArray", "", "Lcom/meicam/sdk/NvsPointD;", "getRegionPointArray", "()Ljava/util/List;", "setRegionPointArray", "(Ljava/util/List;)V", UIProperty.action_type_copy, "isInitial", "", "Companion", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NvCropperModel extends NvTransformModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private NvEditAspectRatioMode cropperRatio = NvEditAspectRatioMode.NvEditAspectRatioOriginal;
    private float cropperAssetAspectRatio = 1.0f;
    private List<NvsPointD> regionPointArray = new ArrayList();

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nJ.\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010J\u001e\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0007¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/mstemplate/manager/crop/NvCropperModel$Companion;", "", "<init>", "()V", "isAspectRatioNotEqual", "", "videoSize", "Lcom/meicam/sdk/NvsPointD;", "originVideoSize", "epsilon", "", "adjustCropAndTransform", "", "videoClip", "Lcom/meicam/sdk/NvsVideoClip;", "cropperFx", "Lcom/meicam/sdk/NvsFx;", "transFx", "resetCropFx", "liteSize", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ boolean isAspectRatioNotEqual$default(Companion companion, NvsPointD nvsPointD, NvsPointD nvsPointD2, double d, int i, Object obj) {
            if ((i & 4) != 0) {
                d = 1.0E-4d;
            }
            return companion.isAspectRatioNotEqual(nvsPointD, nvsPointD2, d);
        }

        public final void adjustCropAndTransform(NvsVideoClip videoClip, NvsPointD videoSize, NvsPointD originVideoSize, NvsFx cropperFx, NvsFx transFx) {
            Intrinsics.checkNotNullParameter(videoClip, "videoClip");
            Intrinsics.checkNotNullParameter(videoSize, "videoSize");
            Intrinsics.checkNotNullParameter(originVideoSize, "originVideoSize");
            Intrinsics.checkNotNullParameter(cropperFx, "cropperFx");
            Intrinsics.checkNotNullParameter(transFx, "transFx");
            if (isAspectRatioNotEqual$default(this, videoSize, originVideoSize, TangramUtils.DEFAULT_ZERO_MARGIN, 4, null)) {
                double floatVal = cropperFx.getFloatVal("Bounding Left");
                double floatVal2 = cropperFx.getFloatVal("Bounding Right");
                double floatVal3 = cropperFx.getFloatVal("Bounding Top");
                double floatVal4 = cropperFx.getFloatVal("Bounding Bottom");
                if (floatVal2 == TangramUtils.DEFAULT_ZERO_MARGIN || floatVal3 == TangramUtils.DEFAULT_ZERO_MARGIN) {
                    NvsCropExtKt.logError("cropper fx Bounding data error");
                    return;
                }
                if (Intrinsics.areEqual(cropperFx.getMenuVal("Coordinate System Type"), "NDC")) {
                    double d = originVideoSize.x;
                    floatVal *= d * 0.5d;
                    floatVal2 *= d * 0.5d;
                    double d2 = originVideoSize.y;
                    floatVal3 *= d2 * 0.5d;
                    floatVal4 *= d2 * 0.5d;
                }
                NvCropperModel nvCropperModel = new NvCropperModel();
                nvCropperModel.setCropperAssetAspectRatio((float) ((floatVal2 - floatVal) / (floatVal3 - floatVal4)));
                CropperResult cropperResultRawCropperRegion = NvCropperOperator.INSTANCE.rawCropperRegion(videoSize, nvCropperModel.getCropperAssetAspectRatio());
                nvCropperModel.setRegionPointArray(CollectionsKt.mutableListOf(cropperResultRawCropperRegion.getLeftTop(), cropperResultRawCropperRegion.getLeftBottom(), cropperResultRawCropperRegion.getRightBottom(), cropperResultRawCropperRegion.getRightTop()));
                NvsCropExtKt.setCropper$default(videoClip, nvCropperModel, false, false, 4, null);
            }
        }

        public final boolean isAspectRatioNotEqual(NvsPointD videoSize, NvsPointD originVideoSize, double epsilon) {
            Intrinsics.checkNotNullParameter(videoSize, "videoSize");
            Intrinsics.checkNotNullParameter(originVideoSize, "originVideoSize");
            return Math.abs((videoSize.x * originVideoSize.y) - (videoSize.y * originVideoSize.x)) > epsilon;
        }

        public final void resetCropFx(NvsPointD videoSize, NvsFx cropperFx, NvsPointD liteSize) {
            Intrinsics.checkNotNullParameter(videoSize, "videoSize");
            Intrinsics.checkNotNullParameter(cropperFx, "cropperFx");
            Intrinsics.checkNotNullParameter(liteSize, "liteSize");
            double d = videoSize.x * 0.5d;
            double d2 = videoSize.y * 0.5d;
            double d3 = (liteSize.x * 0.5d) / d;
            double d4 = (liteSize.y * 0.5d) / d2;
            cropperFx.setFloatVal("Bounding Left", -d3);
            cropperFx.setFloatVal("Bounding Right", d3);
            cropperFx.setFloatVal("Bounding Top", d4);
            cropperFx.setFloatVal("Bounding Bottom", -d4);
        }
    }

    @Override // com.disney.wdpro.mstemplate.manager.crop.NvTransformModel
    public NvCropperModel copy() {
        NvCropperModel nvCropperModel = new NvCropperModel();
        nvCropperModel.setTransformX(getTransformX());
        nvCropperModel.setTransformY(getTransformY());
        nvCropperModel.setScaleX(getScaleX());
        nvCropperModel.setScaleY(getScaleY());
        nvCropperModel.setRotation(getRotation());
        nvCropperModel.cropperRatio = this.cropperRatio;
        nvCropperModel.cropperAssetAspectRatio = this.cropperAssetAspectRatio;
        for (NvsPointD nvsPointD : this.regionPointArray) {
            nvCropperModel.regionPointArray.add(new NvsPointD(nvsPointD.x, nvsPointD.y));
        }
        return nvCropperModel;
    }

    public final float getCropperAssetAspectRatio() {
        return this.cropperAssetAspectRatio;
    }

    public final NvEditAspectRatioMode getCropperRatio() {
        return this.cropperRatio;
    }

    public final List<NvsPointD> getRegionPointArray() {
        return this.regionPointArray;
    }

    public final boolean isInitial() {
        if (this.cropperRatio != NvEditAspectRatioMode.NvEditAspectRatioOriginal) {
            return false;
        }
        if (this.regionPointArray.isEmpty()) {
            return true;
        }
        for (NvsPointD nvsPointD : this.regionPointArray) {
            double d = 1;
            if (d - Math.abs(nvsPointD.x) > 0.01d || d - Math.abs(nvsPointD.y) > 0.01d) {
                return false;
            }
        }
        return getTransformX() == TangramUtils.DEFAULT_ZERO_MARGIN && getTransformY() == TangramUtils.DEFAULT_ZERO_MARGIN && getScaleX() == 1.0d;
    }

    public final void setCropperAssetAspectRatio(float f) {
        this.cropperAssetAspectRatio = f;
    }

    public final void setCropperRatio(NvEditAspectRatioMode nvEditAspectRatioMode) {
        Intrinsics.checkNotNullParameter(nvEditAspectRatioMode, "<set-?>");
        this.cropperRatio = nvEditAspectRatioMode;
    }

    public final void setRegionPointArray(List<NvsPointD> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.regionPointArray = list;
    }
}
