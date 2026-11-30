package com.disney.wdpro.mstemplate.bean;

import android.text.TextUtils;
import com.disney.wdpro.mstemplate.adapter.TimelineDataParserAdapter;
import com.disney.wdpro.mstemplate.common.NvsConstants;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.meicam.sdk.NvsARSceneManipulate;
import com.meicam.sdk.NvsPanAndScan;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.meicam.sdk.NvsVideoClip;
import com.meicam.sdk.NvsVideoFx;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MeicamVideoClip extends ClipInfo<NvsVideoClip> implements Serializable, TimelineDataParserAdapter {
    private int blendingMode;
    String curveSpeed;
    private boolean enableRawSourceMode;
    private int extraRotation;
    private long fadeInDuration;
    private long fadeOutDuration;
    private String filePath;
    private boolean imageMotionAnimationEnabled;
    private MeicamTimeline internalTimeline;
    private boolean isConvertSuccess;
    private boolean isVideoReverse;
    private boolean keepAudioPitch;
    private final Map<String, MeicamVideoFx> mAdjustData;
    private int mImageMotionMode;
    private float mScan;
    private float mSpan;
    private float opacity;
    private long orgDuration;
    private int originalHeight;
    private int originalWidth;
    private transient List<MeicamVideoFx> rawBuildInFx;
    private float rectHeight;
    private float rectWidth;
    String reverseFilePath;
    private double speed;
    long trimIn;
    transient long trimOffSet;
    long trimOut;
    private final List<MeicamVideoFx> videoFxs;
    private String videoType;
    private float volume;

    public static class ThumbNailInfo {
    }

    MeicamVideoClip(NvsVideoClip nvsVideoClip, String str) {
        super(nvsVideoClip, "video");
        this.volume = 1.0f;
        this.speed = 1.0d;
        this.curveSpeed = "";
        this.isVideoReverse = false;
        this.isConvertSuccess = false;
        this.mImageMotionMode = 0;
        this.mSpan = 0.0f;
        this.mScan = 0.0f;
        this.opacity = 1.0f;
        this.videoFxs = new ArrayList();
        this.mAdjustData = new HashMap();
        this.keepAudioPitch = true;
        this.videoType = str;
        if (nvsVideoClip != null) {
            this.filePath = nvsVideoClip.getFilePath();
            this.inPoint = nvsVideoClip.getInPoint();
            this.trimIn = nvsVideoClip.getTrimIn();
            this.trimOut = nvsVideoClip.getTrimOut();
        }
    }

    private void addRawFxInTempList() {
        this.rawBuildInFx = new ArrayList();
        for (MeicamVideoFx meicamVideoFx : this.videoFxs) {
            if (NvsConstants.TYPE_RAW_BUILTIN.equals(meicamVideoFx.getType()) || NvsConstants.TYPE_RAW_PACKAGE.equals(meicamVideoFx.getType())) {
                this.rawBuildInFx.add(meicamVideoFx);
            }
        }
    }

    private NvsVideoFx appendNvsVideoFx(String str, String str2) {
        NvsVideoClip nvsVideoClip = (NvsVideoClip) getObject();
        if (nvsVideoClip == null) {
            return null;
        }
        if (NvsConstants.TYPE_BUILD_IN.equals(str)) {
            if (NvsConstants.KEY_MASK_GENERATOR.equals(str2)) {
                return nvsVideoClip.appendRawBuiltinFx(str2);
            }
            NvsVideoFx nvsVideoFxAppendBuiltinFx = nvsVideoClip.appendBuiltinFx(str2);
            if (nvsVideoFxAppendBuiltinFx != null && "Master Keyer".equals(str2)) {
                nvsVideoFxAppendBuiltinFx.setIntVal("Region Coordinate System Type", 0);
            }
            return nvsVideoFxAppendBuiltinFx;
        }
        if ("package".equals(str)) {
            return nvsVideoClip.appendPackagedFx(str2);
        }
        if (NvsConstants.TYPE_RAW_PACKAGE.equals(str)) {
            return nvsVideoClip.appendRawPackagedFx(str2);
        }
        if (!NvsConstants.TYPE_RAW_BUILTIN.equals(str)) {
            if (!"Positioner".equals(str) && !"Positioner".equals(str2)) {
                return null;
            }
            NvsVideoFx propertyVideoFx = nvsVideoClip.getPropertyVideoFx();
            if (propertyVideoFx != null) {
                nvsVideoClip.enablePropertyVideoFx(true);
                propertyVideoFx.setAbsoluteTimeUsed(true);
            }
            return propertyVideoFx;
        }
        if (NvsConstants.SET_ALPHA.equals(str2)) {
            return nvsVideoClip.insertRawBuiltinFx(str2, 1);
        }
        if (!NvsConstants.VIDEO_FX_AR_SCENE.equals(str2)) {
            return nvsVideoClip.appendRawBuiltinFx(str2);
        }
        NvsVideoFx nvsVideoFxInsertRawBuiltinFx = nvsVideoClip.insertRawBuiltinFx(str2, 0);
        if (nvsVideoFxInsertRawBuiltinFx != null) {
            nvsVideoFxInsertRawBuiltinFx.setBooleanVal(NvsConstants.VIDEO_FX_SINGLE_BUFFER_MODE, false);
            NvsARSceneManipulate aRSceneManipulate = nvsVideoFxInsertRawBuiltinFx.getARSceneManipulate();
            if (aRSceneManipulate != null) {
                aRSceneManipulate.setDetectionMode(32768);
            }
            nvsVideoFxInsertRawBuiltinFx.setAttachment("attachment_key_video_clip_ar_scene", NvsConstants.VIDEO_FX_AR_SCENE);
        }
        return nvsVideoFxInsertRawBuiltinFx;
    }

    private void applyVideoFx() {
        for (MeicamVideoFx meicamVideoFx : this.videoFxs) {
            meicamVideoFx.setObject(appendNvsVideoFx(meicamVideoFx.getType(), meicamVideoFx.getDesc()));
            meicamVideoFx.setAttachment();
            meicamVideoFx.setInPoint(getInPoint());
            meicamVideoFx.setOutPoint(getOutPoint());
            meicamVideoFx.bindToTimeline();
        }
    }

    private MeicamVideoFx createVideoFx(String str, String str2, String str3, NvsVideoFx nvsVideoFx) {
        MeicamVideoFx meicamVideoFx = new MeicamVideoFx(nvsVideoFx, str, str2, str3);
        meicamVideoFx.setIndex(nvsVideoFx.getIndex());
        meicamVideoFx.setSubType(str2);
        meicamVideoFx.setInPoint(getInPoint());
        meicamVideoFx.setOutPoint(getOutPoint());
        meicamVideoFx.setAttachment();
        return meicamVideoFx;
    }

    private String getSubType(String str) {
        if (NvsConstants.VIDEO_FX_AR_SCENE.equals(str)) {
            return NvsConstants.VIDEO_FX_AR_SCENE;
        }
        if (NvsConstants.SET_ALPHA.equals(str)) {
            return "alpha";
        }
        if (NvsConstants.ADJUST_TYPE_BASIC_IMAGE_ADJUST.equals(str) || NvsConstants.FX_SHARPEN.equals(str) || NvsConstants.FX_VIGNETTE.equals(str) || NvsConstants.ADJUST_TINT.equals(str)) {
            return "adjust";
        }
        return NvsConstants.KEY_MASK_GENERATOR.equals(str) ? UIProperty.type_mask : "";
    }

    private NvsVideoFx insertNvsVideoFx(String str, String str2, int i) {
        NvsVideoClip nvsVideoClip = (NvsVideoClip) getObject();
        if (nvsVideoClip == null) {
            return null;
        }
        if (NvsConstants.TYPE_BUILD_IN.equals(str)) {
            return nvsVideoClip.insertBuiltinFx(str2, i);
        }
        if ("package".equals(str)) {
            return nvsVideoClip.insertPackagedFx(str2, i);
        }
        if (NvsConstants.TYPE_RAW_BUILTIN.equals(str)) {
            return nvsVideoClip.insertRawBuiltinFx(str2, i);
        }
        return null;
    }

    public MeicamVideoFx appendVideoFx(NvsVideoFx nvsVideoFx, String str, String str2, String str3, boolean z) {
        if (nvsVideoFx == null) {
            return null;
        }
        MeicamVideoFx meicamVideoFxCreateVideoFx = createVideoFx(str, str2, str3, nvsVideoFx);
        if (z) {
            for (MeicamVideoFx meicamVideoFx : this.videoFxs) {
                meicamVideoFx.setIndex(((NvsVideoFx) meicamVideoFx.getObject()).getIndex());
            }
            this.videoFxs.add(meicamVideoFxCreateVideoFx);
        }
        return meicamVideoFxCreateVideoFx;
    }

    public MeicamVideoFx appendVideoFx(String str, String str2, String str3) {
        return appendVideoFx(str, str2, str3, true);
    }

    public MeicamVideoFx appendVideoFx(String str, String str2, String str3, boolean z) {
        NvsVideoFx nvsVideoFxAppendNvsVideoFx = appendNvsVideoFx(str, str3);
        if (nvsVideoFxAppendNvsVideoFx == null) {
            return null;
        }
        MeicamVideoFx meicamVideoFxCreateVideoFx = createVideoFx(str, str2, str3, nvsVideoFxAppendNvsVideoFx);
        if (z) {
            for (MeicamVideoFx meicamVideoFx : this.videoFxs) {
                meicamVideoFx.setIndex(((NvsVideoFx) meicamVideoFx.getObject()).getIndex());
            }
            this.videoFxs.add(meicamVideoFxCreateVideoFx);
            if ("adjust".equals(str2)) {
                this.mAdjustData.put(str3, meicamVideoFxCreateVideoFx);
            }
        }
        return meicamVideoFxCreateVideoFx;
    }

    void bindToTimeline() {
        NvsVideoClip nvsVideoClip = (NvsVideoClip) getObject();
        if (nvsVideoClip != null) {
            nvsVideoClip.enableRawSourceMode(this.enableRawSourceMode);
            nvsVideoClip.removeAllFx();
            int rawFxCount = nvsVideoClip.getRawFxCount();
            if (rawFxCount > 0) {
                for (int i = rawFxCount - 1; i >= 0; i--) {
                    nvsVideoClip.removeRawFx(i);
                }
            }
            applyVideoFx();
            if (nvsVideoClip.getVideoType() == 1) {
                long trimIn = nvsVideoClip.getTrimIn();
                long trimOut = getTrimOut();
                if (trimOut > 0 && trimOut > trimIn) {
                    nvsVideoClip.changeTrimOutPoint(trimOut, true);
                }
                nvsVideoClip.setImageMotionMode(getImageMotionMode());
                nvsVideoClip.setImageMotionAnimationEnabled(false);
            } else {
                float f = this.volume;
                nvsVideoClip.setVolumeGain(f, f);
                nvsVideoClip.setAudioFadeInDuration(this.fadeInDuration);
                nvsVideoClip.setAudioFadeOutDuration(this.fadeOutDuration);
                if (TextUtils.isEmpty(getCurveSpeed())) {
                    double d = this.speed;
                    if (d > TangramUtils.DEFAULT_ZERO_MARGIN) {
                        nvsVideoClip.changeSpeed(d);
                        nvsVideoClip.changeSpeed(this.speed, isKeepAudioPitch());
                        super.setInPoint(nvsVideoClip.getInPoint());
                        super.setOutPoint(nvsVideoClip.getOutPoint());
                    }
                } else {
                    setCurveSpeed(getCurveSpeed());
                    super.setInPoint(nvsVideoClip.getInPoint());
                    super.setOutPoint(nvsVideoClip.getOutPoint());
                }
                nvsVideoClip.setPanAndScan(getSpan(), getScan());
            }
            nvsVideoClip.setExtraVideoRotation(this.extraRotation);
            if ("holder".equals(getVideoType())) {
                nvsVideoClip.getPropertyVideoFx().setFloatVal(NvsConstants.PROPERTY_OPACITY, TangramUtils.DEFAULT_ZERO_MARGIN);
            } else {
                nvsVideoClip.getPropertyVideoFx().setFloatVal(NvsConstants.PROPERTY_OPACITY, getOpacity());
            }
            long j = this.trimIn;
            if (j > 0) {
                nvsVideoClip.changeTrimInPoint(j, true);
            }
            long j2 = this.trimOut;
            if (j2 > 0 && j2 > this.trimIn) {
                nvsVideoClip.changeTrimOutPoint(j2, true);
            }
            setDefaultBackground();
            nvsVideoClip.setBlendingMode(this.blendingMode);
        }
    }

    public boolean changeFilePath(String str) {
        NvsVideoClip nvsVideoClip = (NvsVideoClip) getObject();
        if (nvsVideoClip == null) {
            return false;
        }
        this.filePath = str;
        return nvsVideoClip.changeFilePath(str);
    }

    public MeicamVideoFx findPropertyVideoFx() {
        MeicamVideoFx videoFxById = getVideoFxById("Positioner");
        if (videoFxById == null) {
            videoFxById = appendVideoFx("Positioner", "Positioner", "Positioner");
        }
        if (videoFxById != null) {
            videoFxById.setExtraTag(getTrackIndex() + "|" + getIndex());
        }
        return videoFxById;
    }

    public String getCurveSpeed() {
        return this.curveSpeed;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public int getImageMotionMode() {
        return this.mImageMotionMode;
    }

    @Override // com.disney.wdpro.mstemplate.bean.ClipInfo
    public long getInPoint() {
        return super.getInPoint();
    }

    public MeicamTimeline getInternalTimeline() {
        NvsTimeline internalTimeline;
        NvsVideoClip nvsVideoClip = (NvsVideoClip) getObject();
        if (nvsVideoClip == null || (internalTimeline = nvsVideoClip.getInternalTimeline()) == null) {
            return null;
        }
        if (this.internalTimeline == null) {
            this.internalTimeline = new MeicamTimeline.TimelineBuilder(NvsStreamingContext.getInstance(), 5).recoverMeicamTimeline(internalTimeline);
        }
        return this.internalTimeline;
    }

    public NvsVideoClip getNvsVideoClip() {
        return (NvsVideoClip) getObject();
    }

    public int getNvsVideoType() {
        NvsVideoClip nvsVideoClip = (NvsVideoClip) getObject();
        if (nvsVideoClip != null) {
            return nvsVideoClip.getVideoType();
        }
        return 0;
    }

    public float getOpacity() {
        return this.opacity;
    }

    public int getOriginalHeight() {
        return this.originalHeight;
    }

    public int getOriginalWidth() {
        return this.originalWidth;
    }

    @Override // com.disney.wdpro.mstemplate.bean.ClipInfo
    public long getOutPoint() {
        return super.getOutPoint();
    }

    public MeicamVideoFx getRawFxByIndex(int i) {
        if (this.rawBuildInFx == null) {
            addRawFxInTempList();
        }
        return this.rawBuildInFx.get(i);
    }

    public int getRawFxCount() {
        this.rawBuildInFx = null;
        addRawFxInTempList();
        return this.rawBuildInFx.size();
    }

    public float getRectHeight() {
        float f = this.rectHeight;
        return f == 0.0f ? this.originalHeight : f;
    }

    public float getRectWidth() {
        float f = this.rectWidth;
        return f == 0.0f ? this.originalWidth : f;
    }

    public String getReverseFilePath() {
        return this.reverseFilePath;
    }

    public float getScan() {
        return this.mScan;
    }

    public float getSpan() {
        return this.mSpan;
    }

    public double getSpeed() {
        return this.speed;
    }

    public String getTemplateAttachment(String str) {
        NvsVideoClip nvsVideoClip = (NvsVideoClip) getObject();
        return nvsVideoClip != null ? nvsVideoClip.getTemplateAttachment(str) : "";
    }

    public long getTrimIn() {
        return this.trimIn;
    }

    public long getTrimOut() {
        return this.trimOut;
    }

    public MeicamVideoFx getVideoFxById(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (MeicamVideoFx meicamVideoFx : this.videoFxs) {
            if (str.equals(meicamVideoFx.getDesc())) {
                meicamVideoFx.setInPoint(getInPoint());
                meicamVideoFx.setOutPoint(getOutPoint());
                meicamVideoFx.setExtraTag(getTrackIndex() + "|" + getIndex());
                return meicamVideoFx;
            }
        }
        return null;
    }

    public MeicamVideoFx getVideoFxByType(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            for (MeicamVideoFx meicamVideoFx : this.videoFxs) {
                if (str.equals(meicamVideoFx.getType()) && str2.equals(meicamVideoFx.getSubType())) {
                    meicamVideoFx.setOutPoint(getOutPoint());
                    meicamVideoFx.setInPoint(getInPoint());
                    meicamVideoFx.setExtraTag(getTrackIndex() + "|" + getIndex());
                    return meicamVideoFx;
                }
            }
        }
        return null;
    }

    public boolean getVideoReverse() {
        return this.isVideoReverse;
    }

    public String getVideoType() {
        return this.videoType;
    }

    public MeicamVideoFx insertVideoFx(String str, String str2, String str3, int i, boolean z) {
        NvsVideoFx nvsVideoFxInsertNvsVideoFx = insertNvsVideoFx(str, str3, i);
        if (nvsVideoFxInsertNvsVideoFx == null) {
            return null;
        }
        MeicamVideoFx meicamVideoFxCreateVideoFx = createVideoFx(str, str2, str3, nvsVideoFxInsertNvsVideoFx);
        if (z) {
            for (MeicamVideoFx meicamVideoFx : this.videoFxs) {
                meicamVideoFx.setIndex(((NvsVideoFx) meicamVideoFx.getObject()).getIndex());
            }
            this.videoFxs.add(meicamVideoFxCreateVideoFx);
        }
        return meicamVideoFxCreateVideoFx;
    }

    public boolean isKeepAudioPitch() {
        return this.keepAudioPitch;
    }

    void loadData() {
        int i;
        int i2;
        int i3;
        String subType;
        MeicamVideoFx meicamVideoFxAppendVideoFx;
        NvsVideoClip nvsVideoClip = (NvsVideoClip) getObject();
        if (nvsVideoClip == null) {
            return;
        }
        setObject(nvsVideoClip);
        setInPoint(nvsVideoClip.getInPoint());
        setOutPoint(nvsVideoClip.getOutPoint());
        boolean playInReverse = nvsVideoClip.getPlayInReverse();
        this.isVideoReverse = playInReverse;
        if (playInReverse) {
            this.reverseFilePath = nvsVideoClip.getFilePath();
        } else {
            this.filePath = nvsVideoClip.getFilePath();
        }
        this.internalTimeline = getInternalTimeline();
        this.volume = nvsVideoClip.getVolumeGain().leftVolume;
        this.trimIn = nvsVideoClip.getTrimIn();
        this.trimOut = nvsVideoClip.getTrimOut();
        this.speed = nvsVideoClip.getSpeed();
        this.fadeInDuration = nvsVideoClip.getAudioFadeInDuration();
        this.fadeOutDuration = nvsVideoClip.getAudioFadeOutDuration();
        this.extraRotation = nvsVideoClip.getExtraVideoRotation();
        this.opacity = nvsVideoClip.getOpacity();
        this.imageMotionAnimationEnabled = nvsVideoClip.getImageMotionAnimationEnabled();
        this.mImageMotionMode = nvsVideoClip.getImageMotionMode();
        NvsPanAndScan panAndScan = nvsVideoClip.getPanAndScan();
        this.mSpan = panAndScan.pan;
        this.mScan = panAndScan.scan;
        this.curveSpeed = nvsVideoClip.getClipVariableSpeedCurvesString();
        this.blendingMode = nvsVideoClip.getBlendingMode();
        MeicamVideoFx meicamVideoFxFindPropertyVideoFx = findPropertyVideoFx();
        if (meicamVideoFxFindPropertyVideoFx != null) {
            meicamVideoFxFindPropertyVideoFx.setInPoint(getInPoint());
            meicamVideoFxFindPropertyVideoFx.setOutPoint(getOutPoint());
            com.meicam.sdk.NvsObject nvsObject = (NvsVideoFx) meicamVideoFxFindPropertyVideoFx.getObject();
            if (nvsObject != null) {
                this.opacity = (float) nvsObject.getFloatVal(NvsConstants.PROPERTY_OPACITY);
            }
            meicamVideoFxFindPropertyVideoFx.recoverFromTimelineData(nvsObject);
        }
        int rawFxCount = nvsVideoClip.getRawFxCount();
        int i4 = -1;
        if (rawFxCount > 0) {
            int i5 = -1;
            int i6 = -1;
            for (int i7 = 0; i7 < rawFxCount; i7++) {
                NvsVideoFx rawFxByIndex = nvsVideoClip.getRawFxByIndex(i7);
                if (rawFxByIndex.getVideoFxType() == 0) {
                    String builtinVideoFxName = rawFxByIndex.getBuiltinVideoFxName();
                    boolean zEquals = NvsConstants.KEY_MASK_GENERATOR.equals(builtinVideoFxName);
                    boolean zEquals2 = "Crop".equals(builtinVideoFxName);
                    if (zEquals || zEquals2) {
                        int i8 = i7 - 1;
                        if (i8 < 0 || i8 >= rawFxCount || !NvsConstants.FX_TRANSFORM_2D.equals(nvsVideoClip.getRawFxByIndex(i8).getBuiltinVideoFxName())) {
                            i4 = i7;
                        } else {
                            i6 = i7;
                            i5 = i8;
                        }
                    }
                }
            }
            i = i4;
            i2 = i5;
            i3 = i6;
        } else {
            i = -1;
            i2 = -1;
            i3 = -1;
        }
        if (rawFxCount > 0) {
            for (int i9 = 0; i9 < rawFxCount; i9++) {
                com.meicam.sdk.NvsObject rawFxByIndex2 = nvsVideoClip.getRawFxByIndex(i9);
                if (rawFxByIndex2.getVideoFxType() == 1) {
                    meicamVideoFxAppendVideoFx = appendVideoFx(rawFxByIndex2, NvsConstants.TYPE_RAW_PACKAGE, "clipFilter", rawFxByIndex2.getVideoFxPackageId(), true);
                } else {
                    String builtinVideoFxName2 = rawFxByIndex2.getBuiltinVideoFxName();
                    if (i9 == i) {
                        subType = UIProperty.type_mask;
                    } else if (i9 == i2) {
                        subType = "cropper_transform";
                    } else if (i9 == i3) {
                        subType = "Crop".equals(builtinVideoFxName2) ? "cropper_ext" : "cropper";
                    } else {
                        subType = getSubType(builtinVideoFxName2);
                    }
                    meicamVideoFxAppendVideoFx = appendVideoFx(rawFxByIndex2, NvsConstants.TYPE_RAW_BUILTIN, subType, builtinVideoFxName2, true);
                }
                meicamVideoFxAppendVideoFx.recoverFromTimelineData(rawFxByIndex2);
                meicamVideoFxAppendVideoFx.setInPoint(getInPoint());
                meicamVideoFxAppendVideoFx.setOutPoint(getOutPoint());
            }
        }
        int fxCount = nvsVideoClip.getFxCount();
        if (fxCount > 0) {
            for (int i10 = 0; i10 < fxCount; i10++) {
                com.meicam.sdk.NvsObject fxByIndex = nvsVideoClip.getFxByIndex(i10);
                String videoFxPackageId = fxByIndex.getVideoFxPackageId();
                boolean zIsEmpty = TextUtils.isEmpty(videoFxPackageId);
                String str = zIsEmpty ? NvsConstants.TYPE_BUILD_IN : "package";
                if (zIsEmpty) {
                    videoFxPackageId = fxByIndex.getBuiltinVideoFxName();
                }
                MeicamVideoFx meicamVideoFxAppendVideoFx2 = appendVideoFx(fxByIndex, str, "clipFilter", videoFxPackageId, true);
                meicamVideoFxAppendVideoFx2.recoverFromTimelineData(fxByIndex);
                meicamVideoFxAppendVideoFx2.setInPoint(getInPoint());
                meicamVideoFxAppendVideoFx2.setOutPoint(getOutPoint());
            }
        }
    }

    public boolean moveTrimPoint(long j) {
        NvsVideoClip nvsVideoClip = (NvsVideoClip) getObject();
        if (nvsVideoClip == null) {
            return false;
        }
        boolean zMoveTrimPoint = nvsVideoClip.moveTrimPoint(j);
        this.trimOffSet = j;
        if (zMoveTrimPoint) {
            this.trimIn = nvsVideoClip.getTrimIn();
            this.trimOut = nvsVideoClip.getTrimOut();
        }
        return zMoveTrimPoint;
    }

    public void recoverFromTimelineData(com.meicam.sdk.NvsObject nvsObject) {
        if (nvsObject instanceof NvsVideoClip) {
            setObject((NvsVideoClip) nvsObject);
            loadData();
        }
    }

    public boolean removeVideoFx(String str, String str2) {
        NvsVideoClip nvsVideoClip;
        MeicamVideoFx videoFxByType;
        if (TextUtils.isEmpty(str) || (nvsVideoClip = (NvsVideoClip) getObject()) == null || (videoFxByType = getVideoFxByType(str, str2)) == null) {
            return false;
        }
        NvsVideoFx nvsVideoFx = (NvsVideoFx) videoFxByType.getObject();
        if (nvsVideoFx != null) {
            nvsVideoClip.removeRawFx(nvsVideoFx.getIndex());
        }
        this.videoFxs.remove(videoFxByType);
        for (MeicamVideoFx meicamVideoFx : this.videoFxs) {
            meicamVideoFx.setIndex(((NvsVideoFx) meicamVideoFx.getObject()).getIndex());
        }
        if (!"adjust".equals(str2)) {
            return true;
        }
        this.mAdjustData.remove(str);
        return true;
    }

    public boolean setCurveSpeed(String str) {
        NvsVideoClip nvsVideoClip = (NvsVideoClip) getObject();
        this.curveSpeed = str;
        if (nvsVideoClip == null || !nvsVideoClip.changeCurvesVariableSpeed(str, true)) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            this.speed = 1.0d;
        } else {
            this.speed = nvsVideoClip.getSpeed();
        }
        return true;
    }

    void setDefaultBackground() {
        if (((NvsVideoClip) getObject()) != null) {
            MeicamVideoFx videoFxById = getVideoFxById("Positioner");
            if (videoFxById != null) {
                videoFxById.setBackground();
                return;
            }
            MeicamVideoFx meicamVideoFxAppendVideoFx = appendVideoFx("Positioner", "Positioner", "Positioner");
            if (meicamVideoFxAppendVideoFx != null) {
                meicamVideoFxAppendVideoFx.setDefaultBackground();
            }
        }
    }

    public void setImageMotionAnimationEnabled(boolean z) {
        NvsVideoClip nvsVideoClip = (NvsVideoClip) getObject();
        if (nvsVideoClip != null) {
            nvsVideoClip.setImageMotionAnimationEnabled(z);
            this.imageMotionAnimationEnabled = z;
        }
    }

    public void setImageMotionMode(int i) {
        NvsVideoClip nvsVideoClip = (NvsVideoClip) getObject();
        if (nvsVideoClip != null) {
            nvsVideoClip.setImageMotionMode(i);
            this.mImageMotionMode = i;
        }
    }

    @Override // com.disney.wdpro.mstemplate.bean.ClipInfo
    public void setInPoint(long j) {
        NvsVideoClip nvsVideoClip = (NvsVideoClip) getObject();
        if (nvsVideoClip != null) {
            super.setInPoint(nvsVideoClip.getInPoint());
        }
    }

    public void setOrgDuration(long j) {
        this.orgDuration = j;
    }

    @Override // com.disney.wdpro.mstemplate.bean.ClipInfo
    public void setOutPoint(long j) {
        NvsVideoClip nvsVideoClip = (NvsVideoClip) getObject();
        if (nvsVideoClip != null) {
            super.setOutPoint(nvsVideoClip.getOutPoint());
        }
    }

    public void setVolume(float f) {
        if (invalidFloat(f) || getObject() == null) {
            return;
        }
        ((NvsVideoClip) getObject()).setVolumeGain(f, f);
        this.volume = f;
    }

    public String toString() {
        return "VideoClip{index=" + getIndex() + ",inPoint=" + this.inPoint + ",outPoint=" + this.outPoint + ",trimIn=" + this.trimIn + ",trimOut=" + this.trimOut + "}";
    }

    public void updateInAndOutPoint() {
        NvsVideoClip nvsVideoClip = (NvsVideoClip) getObject();
        if (nvsVideoClip != null) {
            super.setInPoint(nvsVideoClip.getInPoint());
            super.setOutPoint(nvsVideoClip.getOutPoint());
        }
    }
}
