package com.disney.wdpro.mstemplate.manager;

import com.disney.wdpro.mstemplate.bean.MeicamTimeline;
import com.disney.wdpro.mstemplate.bean.MeicamVideoClip;
import com.disney.wdpro.mstemplate.bean.MeicamVideoFx;
import com.disney.wdpro.mstemplate.bean.MeicamVideoTrack;
import com.disney.wdpro.mstemplate.bean.TransformData;
import com.disney.wdpro.mstemplate.bean.template.MeicamNvsTemplateFootageCorrespondingClipInfo;
import com.disney.wdpro.mstemplate.common.NvsConstants;
import com.disney.wdpro.mstemplate.engine.EditorController;
import com.disney.wdpro.mstemplate.manager.crop.CGAffineTransform;
import com.disney.wdpro.mstemplate.manager.crop.CropperResult;
import com.disney.wdpro.mstemplate.manager.crop.NvCropperModel;
import com.disney.wdpro.mstemplate.manager.crop.NvCropperOperator;
import com.disney.wdpro.mstemplate.manager.crop.NvSdkUtils;
import com.disney.wdpro.mstemplate.manager.crop.NvTransformModel;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.meicam.sdk.NvsAVFileInfo;
import com.meicam.sdk.NvsPointD;
import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsSize;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsVideoClip;
import com.meicam.sdk.NvsVideoFx;
import com.meicam.sdk.NvsVideoResolution;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class NvTemplateDataAdjustTool {
    public static final String NVS_TEMPLATE_KEY_CLIP_RAW_HEIGHT = "MSTemplate-ClipRawHeight";
    public static final String NVS_TEMPLATE_KEY_CLIP_RAW_WIDTH = "MSTemplate-ClipRawWidth";
    public static final int VAR_SIZE_WITH_FILL_MODE_USED = 2;
    public static final String VIDEO_CLIP_FX_TYPE_TAG = "videoClipFxTypeTag";

    private static void adjustCropFx(NvsPointD nvsPointD, NvsPointD nvsPointD2, NvsVideoFx nvsVideoFx, NvsVideoFx nvsVideoFx2) {
        NvTransformModel nvTransformModel;
        NvTransformModel nvTransformModel2 = new NvTransformModel();
        nvTransformModel2.load(nvsVideoFx2);
        double floatVal = nvsVideoFx.getFloatVal("Bounding Left");
        double floatVal2 = nvsVideoFx.getFloatVal("Bounding Right");
        double floatVal3 = nvsVideoFx.getFloatVal("Bounding Top");
        double floatVal4 = nvsVideoFx.getFloatVal("Bounding Bottom");
        if (floatVal2 == TangramUtils.DEFAULT_ZERO_MARGIN || floatVal3 == TangramUtils.DEFAULT_ZERO_MARGIN) {
            return;
        }
        if ("NDC".equals(nvsVideoFx.getMenuVal("Coordinate System Type"))) {
            double d = nvsPointD.x;
            floatVal *= d * 0.5d;
            floatVal2 *= d * 0.5d;
            double d2 = nvsPointD.y;
            floatVal3 *= d2 * 0.5d;
            floatVal4 *= d2 * 0.5d;
        }
        double d3 = floatVal2 - floatVal;
        double d4 = floatVal;
        double d5 = d3 / (floatVal3 - floatVal4);
        double dAbs = Math.abs(Math.abs(d4) - Math.abs(floatVal2));
        double dAbs2 = Math.abs(Math.abs(floatVal3) - Math.abs(floatVal4));
        double d6 = floatVal2;
        if (dAbs > 1.0E-6d || dAbs2 > 1.0E-6d) {
            NvsPointD nvsPointDApplyTransform = CGAffineTransform.makeRotation(((-nvTransformModel2.getRotation()) / 180.0d) * 3.141592653589793d).scale(1.0d / nvTransformModel2.getScaleX(), 1.0d / nvTransformModel2.getScaleY()).applyTransform(new NvsPointD((float) ((d6 + d4) * 0.5d), (float) ((floatVal3 + floatVal4) * 0.5d)));
            NvsPointD nvsPointDLiteBoxSize = NvSdkUtils.INSTANCE.liteBoxSize(nvsPointD, d5);
            double scaleX = nvsPointDLiteBoxSize.x / (d3 / nvTransformModel2.getScaleX());
            NvsPointD nvsPointDApplyTransform2 = CGAffineTransform.makeScale(scaleX, scaleX).rotate((nvTransformModel2.getRotation() / 180.0d) * 3.141592653589793d).applyTransform(nvsPointDApplyTransform);
            nvTransformModel = new NvTransformModel();
            nvTransformModel.setRotation(nvTransformModel2.getRotation());
            nvTransformModel.setTransformX((-nvsPointDApplyTransform2.x) / (nvsPointD.x * 0.5d));
            nvTransformModel.setTransformY((-nvsPointDApplyTransform2.y) / (nvsPointD.y * 0.5d));
            nvTransformModel.setScaleX(scaleX);
            nvTransformModel.setScaleY(scaleX);
            nvsVideoFx2.setFloatVal("Trans X", (float) nvTransformModel.getTransformX());
            nvsVideoFx2.setFloatVal("Trans Y", (float) nvTransformModel.getTransformY());
            nvsVideoFx2.setFloatVal("Scale X", (float) nvTransformModel.getScaleX());
            nvsVideoFx2.setFloatVal("Scale Y", (float) nvTransformModel.getScaleY());
            NvCropperModel.INSTANCE.resetCropFx(nvsPointD, nvsVideoFx, nvsPointDLiteBoxSize);
        } else {
            nvTransformModel = nvTransformModel2;
        }
        if (nvTransformModel.getTransformX() > 0.01d || nvTransformModel.getTransformY() > 0.01d) {
            NvsPointD nvsPointDLiteBoxSize2 = NvSdkUtils.INSTANCE.liteBoxSize(nvsPointD2, nvsPointD.x / nvsPointD.y);
            float transformX = (float) ((nvTransformModel.getTransformX() * nvsPointD.x) / nvsPointDLiteBoxSize2.x);
            float transformY = (float) ((nvTransformModel.getTransformY() * nvsPointD.y) / nvsPointDLiteBoxSize2.y);
            nvsVideoFx2.setFloatVal("Trans X", transformX);
            nvsVideoFx2.setFloatVal("Trans Y", transformY);
        }
        NvCropperModel.INSTANCE.resetCropFx(nvsPointD2, nvsVideoFx, NvSdkUtils.INSTANCE.liteBoxSize(nvsPointD2, d5));
    }

    public static void adjustTimelineData(NvsStreamingContext nvsStreamingContext, MeicamTimeline meicamTimeline) {
        for (int i = 0; i < meicamTimeline.videoTrackCount(); i++) {
            MeicamVideoTrack videoTrack = meicamTimeline.getVideoTrack(i);
            if (videoTrack != null) {
                for (int i2 = 0; i2 < videoTrack.getClipCount(); i2++) {
                    MeicamVideoClip videoClip = videoTrack.getVideoClip(i2);
                    if (videoClip != null) {
                        MeicamTimeline internalTimeline = videoClip.getInternalTimeline();
                        if (internalTimeline != null) {
                            adjustTimelineData(nvsStreamingContext, internalTimeline);
                        } else {
                            adjustVideoClipData(nvsStreamingContext, meicamTimeline, videoClip);
                        }
                    }
                }
            }
        }
    }

    public static boolean adjustVideoClipCropData(NvsStreamingContext nvsStreamingContext, MeicamTimeline meicamTimeline, MeicamVideoClip meicamVideoClip) {
        boolean z = (meicamTimeline.getCreationFlags() & 8) != 0;
        NvsSize refImageSize = meicamVideoClip.getNvsVideoClip().getRefImageSize();
        if (refImageSize.width <= 0 || refImageSize.height <= 0) {
            return true;
        }
        if (meicamVideoClip.getNvsVideoClip().getRawFilterProcessMode() != 2) {
            return false;
        }
        NvsPointD clipPixelSize = getClipPixelSize(meicamVideoClip.getNvsVideoClip(), nvsStreamingContext);
        if (clipPixelSize.x == TangramUtils.DEFAULT_ZERO_MARGIN || clipPixelSize.y == TangramUtils.DEFAULT_ZERO_MARGIN) {
            return false;
        }
        if (z) {
            clipPixelSize = NvSdkUtils.INSTANCE.crossBoxSize(new NvsPointD(refImageSize.width, refImageSize.height), clipPixelSize.x / clipPixelSize.y);
            double d = clipPixelSize.x;
            meicamVideoClip.getNvsVideoClip().setRefImageSize((int) clipPixelSize.x, (int) clipPixelSize.y);
            meicamVideoClip.getNvsVideoClip().setTemplateAttachment(String.valueOf(clipPixelSize.x), NVS_TEMPLATE_KEY_CLIP_RAW_WIDTH);
            meicamVideoClip.getNvsVideoClip().setTemplateAttachment(String.valueOf(clipPixelSize.y), NVS_TEMPLATE_KEY_CLIP_RAW_HEIGHT);
        } else {
            meicamVideoClip.getNvsVideoClip().setRefImageSize(0, 0);
        }
        String templateAttachment = meicamVideoClip.getTemplateAttachment(NVS_TEMPLATE_KEY_CLIP_RAW_WIDTH);
        String templateAttachment2 = meicamVideoClip.getTemplateAttachment(NVS_TEMPLATE_KEY_CLIP_RAW_HEIGHT);
        if (templateAttachment != null && templateAttachment2 != null) {
            Double.parseDouble(templateAttachment);
            Double.parseDouble(templateAttachment2);
        }
        NvsVideoResolution videoResolution = meicamTimeline.getVideoResolution();
        NvsVideoFx propertyVideoFx = meicamVideoClip.getNvsVideoClip().getPropertyVideoFx();
        if (propertyVideoFx != null && "PanAndScan".equals(propertyVideoFx.getMenuVal("Fill Mode")) && propertyVideoFx.getFloatVal(NvsConstants.SCAN_VALUE) == 1.0d && propertyVideoFx.getFloatVal("Scale X") >= 1.0d && Math.abs(propertyVideoFx.getFloatVal("Trans X")) <= 1.0d && Math.abs(propertyVideoFx.getFloatVal("Trans Y")) <= 1.0d) {
            int i = videoResolution.imageWidth;
        }
        meicamVideoClip.getNvsVideoClip().setTemplateAttachment(String.valueOf(clipPixelSize.x), NVS_TEMPLATE_KEY_CLIP_RAW_WIDTH);
        meicamVideoClip.getNvsVideoClip().setTemplateAttachment(String.valueOf(clipPixelSize.y), NVS_TEMPLATE_KEY_CLIP_RAW_HEIGHT);
        MeicamVideoFx videoFxByType = meicamVideoClip.getVideoFxByType(NvsConstants.TYPE_RAW_BUILTIN, "cropper_transform");
        MeicamVideoFx videoFxByType2 = meicamVideoClip.getVideoFxByType(NvsConstants.TYPE_RAW_BUILTIN, "cropper");
        if (videoFxByType2 == null || videoFxByType == null) {
            NvCropperModel nvCropperModel = new NvCropperModel();
            nvCropperModel.setCropperAssetAspectRatio(refImageSize.width / refImageSize.height);
            CropperResult cropperResultRawCropperRegion = NvCropperOperator.INSTANCE.rawCropperRegion(clipPixelSize, nvCropperModel.getCropperAssetAspectRatio());
            ArrayList arrayList = new ArrayList();
            arrayList.add(cropperResultRawCropperRegion.getLeftTop());
            arrayList.add(cropperResultRawCropperRegion.getLeftBottom());
            arrayList.add(cropperResultRawCropperRegion.getRightBottom());
            arrayList.add(cropperResultRawCropperRegion.getRightTop());
            nvCropperModel.setRegionPointArray(arrayList);
            setCropper(meicamVideoClip, nvCropperModel, Boolean.valueOf(z), Boolean.FALSE);
        } else {
            NvsVideoClip nvsVideoClip = meicamVideoClip.getNvsVideoClip();
            adjustCropFx(new NvsPointD(refImageSize.width, refImageSize.height), clipPixelSize, nvsVideoClip.getRawFxByIndex(videoFxByType2.getIndex()), nvsVideoClip.getRawFxByIndex(videoFxByType.getIndex()));
        }
        return true;
    }

    public static void adjustVideoClipData(NvsStreamingContext nvsStreamingContext, MeicamTimeline meicamTimeline, MeicamVideoClip meicamVideoClip) {
        NvsPointD nvsPointD;
        if (meicamVideoClip.getFilePath().contains(".meishesdk")) {
            return;
        }
        NvsPointD clipPixelSize = getClipPixelSize(meicamVideoClip.getNvsVideoClip(), nvsStreamingContext);
        if (clipPixelSize.x == TangramUtils.DEFAULT_ZERO_MARGIN || clipPixelSize.y == TangramUtils.DEFAULT_ZERO_MARGIN) {
            return;
        }
        if ((meicamTimeline.getCreationFlags() & 8) != 0) {
            String templateAttachment = meicamVideoClip.getTemplateAttachment("MSTemplate-Clip-Ref-Width");
            String templateAttachment2 = meicamVideoClip.getTemplateAttachment("MSTemplate-Clip-Ref-Height");
            if (templateAttachment != null && !templateAttachment.isEmpty() && templateAttachment2 != null && !templateAttachment2.isEmpty()) {
                meicamVideoClip.getNvsVideoClip().setRefImageSize(Integer.parseInt(templateAttachment), Integer.parseInt(templateAttachment2));
                meicamVideoClip.getNvsVideoClip().setRefImageFillMode(1);
            }
            NvsSize refImageSize = meicamVideoClip.getNvsVideoClip().getRefImageSize();
            if (refImageSize.width > 0) {
                if (meicamVideoClip.getNvsVideoClip().getRefImageFillMode() != 1) {
                    meicamVideoClip.getNvsVideoClip().setRefImageFillMode(1);
                }
                meicamVideoClip.getNvsVideoClip().setTemplateAttachment(String.valueOf(refImageSize.width), "MSTemplate-Clip-Ref-Width");
                meicamVideoClip.getNvsVideoClip().setTemplateAttachment(String.valueOf(refImageSize.height), "MSTemplate-Clip-Ref-Height");
            }
            meicamVideoClip.removeVideoFx(NvsConstants.TYPE_RAW_BUILTIN, "cropper_transform");
            meicamVideoClip.removeVideoFx(NvsConstants.TYPE_RAW_BUILTIN, "cropper");
            meicamVideoClip.getNvsVideoClip().setTemplateAttachment(String.valueOf(clipPixelSize.x), NVS_TEMPLATE_KEY_CLIP_RAW_WIDTH);
            meicamVideoClip.getNvsVideoClip().setTemplateAttachment(String.valueOf(clipPixelSize.y), NVS_TEMPLATE_KEY_CLIP_RAW_HEIGHT);
            return;
        }
        double d = clipPixelSize.x;
        double d2 = clipPixelSize.y;
        String templateAttachment3 = meicamVideoClip.getTemplateAttachment(NVS_TEMPLATE_KEY_CLIP_RAW_WIDTH);
        String templateAttachment4 = meicamVideoClip.getTemplateAttachment(NVS_TEMPLATE_KEY_CLIP_RAW_HEIGHT);
        if (templateAttachment3 == null || templateAttachment4 == null) {
            nvsPointD = clipPixelSize;
        } else {
            try {
                d = Double.parseDouble(templateAttachment3);
                d2 = Double.parseDouble(templateAttachment4);
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
            nvsPointD = new NvsPointD((float) d, (float) d2);
        }
        NvsVideoFx propertyVideoFx = meicamVideoClip.getNvsVideoClip().getPropertyVideoFx();
        if (propertyVideoFx != null && "PanAndScan".equals(propertyVideoFx.getMenuVal("Fill Mode")) && propertyVideoFx.getFloatVal(NvsConstants.SCAN_VALUE) == 1.0d && propertyVideoFx.getFloatVal("Scale X") >= 1.0d && Math.abs(propertyVideoFx.getFloatVal("Trans X")) <= 1.0d && Math.abs(propertyVideoFx.getFloatVal("Trans Y")) <= 1.0d) {
            NvsVideoResolution videoResolution = meicamTimeline.getVideoResolution();
            double d3 = videoResolution.imageWidth;
            double d4 = videoResolution.imageHeight;
            d = d3;
            d2 = d4;
        }
        double d5 = d / d2;
        if (meicamVideoClip.getNvsVideoClip().getRefImageSize().width > 0) {
            return;
        }
        meicamVideoClip.getNvsVideoClip().setTemplateAttachment(String.valueOf(clipPixelSize.x), NVS_TEMPLATE_KEY_CLIP_RAW_WIDTH);
        meicamVideoClip.getNvsVideoClip().setTemplateAttachment(String.valueOf(clipPixelSize.y), NVS_TEMPLATE_KEY_CLIP_RAW_HEIGHT);
        MeicamVideoFx videoFxByType = meicamVideoClip.getVideoFxByType(NvsConstants.TYPE_RAW_BUILTIN, "cropper_transform");
        MeicamVideoFx videoFxByType2 = meicamVideoClip.getVideoFxByType(NvsConstants.TYPE_RAW_BUILTIN, "cropper");
        if (videoFxByType2 != null && videoFxByType != null) {
            NvsVideoClip nvsVideoClip = meicamVideoClip.getNvsVideoClip();
            NvCropperModel.INSTANCE.adjustCropAndTransform(nvsVideoClip, clipPixelSize, nvsPointD, nvsVideoClip.getRawFxByIndex(videoFxByType2.getIndex()), nvsVideoClip.getRawFxByIndex(videoFxByType.getIndex()));
            return;
        }
        NvCropperModel nvCropperModel = new NvCropperModel();
        nvCropperModel.setCropperAssetAspectRatio((float) d5);
        CropperResult cropperResultRawCropperRegion = NvCropperOperator.INSTANCE.rawCropperRegion(clipPixelSize, nvCropperModel.getCropperAssetAspectRatio());
        ArrayList arrayList = new ArrayList();
        arrayList.add(cropperResultRawCropperRegion.getLeftTop());
        arrayList.add(cropperResultRawCropperRegion.getLeftBottom());
        arrayList.add(cropperResultRawCropperRegion.getRightBottom());
        arrayList.add(cropperResultRawCropperRegion.getRightTop());
        nvCropperModel.setRegionPointArray(arrayList);
        Boolean bool = Boolean.FALSE;
        setCropper(meicamVideoClip, nvCropperModel, bool, bool);
    }

    public static NvsPointD getClipPixelSize(NvsVideoClip nvsVideoClip, NvsStreamingContext nvsStreamingContext) {
        NvsPointD nvsPointD = new NvsPointD(TangramUtils.DEFAULT_ZERO_MARGIN, TangramUtils.DEFAULT_ZERO_MARGIN);
        NvsAVFileInfo aVFileInfo = nvsStreamingContext.getAVFileInfo(nvsVideoClip.getFilePath());
        if (aVFileInfo == null) {
            return nvsPointD;
        }
        NvsSize videoStreamDimension = aVFileInfo.getVideoStreamDimension(0);
        NvsPointD nvsPointD2 = new NvsPointD(videoStreamDimension.width, videoStreamDimension.height);
        NvsRational videoStreamPixelAspectRatio = aVFileInfo.getVideoStreamPixelAspectRatio(0);
        int i = videoStreamPixelAspectRatio.num;
        int i2 = videoStreamPixelAspectRatio.den;
        if (i != i2) {
            nvsPointD2.x *= ((double) i) / ((double) i2);
        }
        int videoStreamRotation = aVFileInfo.getVideoStreamRotation(0);
        return (videoStreamRotation == 1 || videoStreamRotation == 3) ? new NvsPointD(nvsPointD2.y, nvsPointD2.x) : new NvsPointD(nvsPointD2.x, nvsPointD2.y);
    }

    public static TransformData getInitCutData(MeicamNvsTemplateFootageCorrespondingClipInfo meicamNvsTemplateFootageCorrespondingClipInfo) {
        MeicamVideoClip videoClipByTemplateFootageCorrespondingClipInfo;
        TransformData transformData = new TransformData();
        if (meicamNvsTemplateFootageCorrespondingClipInfo != null && (videoClipByTemplateFootageCorrespondingClipInfo = EditorController.INSTANCE.getVideoClipByTemplateFootageCorrespondingClipInfo(meicamNvsTemplateFootageCorrespondingClipInfo)) != null) {
            MeicamVideoFx videoFxByType = videoClipByTemplateFootageCorrespondingClipInfo.getVideoFxByType(NvsConstants.TYPE_RAW_BUILTIN, "cropper_transform");
            MeicamVideoFx videoFxByType2 = videoClipByTemplateFootageCorrespondingClipInfo.getVideoFxByType(NvsConstants.TYPE_RAW_BUILTIN, "cropper_ext");
            if (videoFxByType != null && videoFxByType2 != null) {
                transformData.setTransX(videoFxByType.getFloatVal("Trans X"));
                transformData.setTransY(videoFxByType.getFloatVal("Trans Y"));
                transformData.setScale(videoFxByType.getFloatVal("Scale X"));
                transformData.setRotation(-videoFxByType.getFloatVal("Rotation"));
                float floatVal = videoFxByType2.getFloatVal(NvsConstants.KEY_CROPPER_ASSET_ASPECT_RATIO);
                if (floatVal != -10000.0f) {
                    transformData.setRectRatio(floatVal);
                }
            }
        }
        return transformData;
    }

    public static void setCropper(MeicamVideoClip meicamVideoClip, NvCropperModel nvCropperModel, Boolean bool, Boolean bool2) {
        MeicamVideoClip meicamVideoClip2;
        if (bool.booleanValue() && nvCropperModel.isInitial()) {
            meicamVideoClip.removeVideoFx(NvsConstants.TYPE_RAW_BUILTIN, "cropper_transform");
            meicamVideoClip.removeVideoFx(NvsConstants.TYPE_RAW_BUILTIN, "cropper_ext");
            if (bool2.booleanValue()) {
                return;
            }
            meicamVideoClip.getNvsVideoClip().setRawFilterProcessesMode(0);
            return;
        }
        if (!bool2.booleanValue()) {
            meicamVideoClip.getNvsVideoClip().setRawFilterProcessesMode(2);
        }
        MeicamVideoFx videoFxByType = meicamVideoClip.getVideoFxByType(NvsConstants.TYPE_RAW_BUILTIN, "cropper_transform");
        MeicamVideoFx videoFxByType2 = meicamVideoClip.getVideoFxByType(NvsConstants.TYPE_RAW_BUILTIN, "cropper_ext");
        if (videoFxByType2 == null) {
            meicamVideoClip2 = meicamVideoClip;
            videoFxByType2 = meicamVideoClip2.insertVideoFx(NvsConstants.TYPE_RAW_BUILTIN, "cropper_ext", "Crop", 0, true);
        } else {
            meicamVideoClip2 = meicamVideoClip;
        }
        if (videoFxByType == null) {
            videoFxByType = meicamVideoClip2.insertVideoFx(NvsConstants.TYPE_RAW_BUILTIN, "cropper_transform", NvsConstants.FX_TRANSFORM_2D, 0, true);
            videoFxByType.setBooleanVal(NvsConstants.KEY_CROPPER_IS_NORMALIZED_COORD, true);
            videoFxByType.setBooleanVal(NvsConstants.KEY_CROPPER_FORCE_IDENTICAL_POSITION, true);
        }
        setCropperTransform(nvCropperModel, videoFxByType);
        List<NvsPointD> regionPointArray = nvCropperModel.getRegionPointArray();
        float f = (float) regionPointArray.get(0).x;
        float f2 = (float) regionPointArray.get(0).y;
        float f3 = (float) regionPointArray.get(2).x;
        float f4 = (float) regionPointArray.get(2).y;
        meicamVideoClip2.setAttachment("attachment_key_video_ratio", Float.valueOf(nvCropperModel.getCropperAssetAspectRatio()));
        videoFxByType2.setFloatVal(NvsConstants.KEY_CROPPER_ASSET_ASPECT_RATIO, nvCropperModel.getCropperAssetAspectRatio());
        videoFxByType2.setMenuVal("Coordinate System Type", "NDC");
        videoFxByType2.setFloatVal("Bounding Left", f);
        videoFxByType2.setFloatVal("Bounding Top", f2);
        videoFxByType2.setFloatVal("Bounding Right", f3);
        videoFxByType2.setFloatVal("Bounding Bottom", f4);
    }

    public static void setCropperTransform(NvCropperModel nvCropperModel, MeicamVideoFx meicamVideoFx) {
        meicamVideoFx.setFloatVal("Trans X", (float) nvCropperModel.getTransformX());
        meicamVideoFx.setFloatVal("Trans Y", (float) nvCropperModel.getTransformY());
        meicamVideoFx.setFloatVal("Scale X", (float) nvCropperModel.getScaleX());
        meicamVideoFx.setFloatVal("Scale Y", (float) Math.abs(nvCropperModel.getScaleY()));
        meicamVideoFx.setFloatVal("Rotation", (float) nvCropperModel.getRotation());
    }
}
