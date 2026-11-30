package com.disney.wdpro.mstemplate.bean;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.text.TextUtils;
import com.disney.wdpro.mstemplate.adapter.TimelineDataParserAdapter;
import com.disney.wdpro.mstemplate.common.NvsConstants;
import com.disney.wdpro.mstemplate.engine.EngineCallbackManager;
import com.disney.wdpro.mstemplate.engine.util.TimelineUtil;
import com.disney.wdpro.mstemplate.utils.ExtendedKt;
import com.google.gson.annotations.SerializedName;
import com.meicam.sdk.NvsAudioResolution;
import com.meicam.sdk.NvsLiveWindow;
import com.meicam.sdk.NvsLiveWindowExt;
import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.meicam.sdk.NvsTimelineAnimatedSticker;
import com.meicam.sdk.NvsTimelineCaption;
import com.meicam.sdk.NvsTimelineCompoundCaption;
import com.meicam.sdk.NvsTimelineVideoFx;
import com.meicam.sdk.NvsVideoResolution;
import com.meicam.sdk.NvsVideoTrack;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MeicamTimeline extends NvsObject<NvsTimeline> implements TimelineDataParserAdapter {
    private long duration;
    private final List<MeicamTimelineVideoFxTrack> filterAndAdjustTimelineTracks;
    private transient MeicamCoverData mCoverData;

    @SerializedName("coverImagePath")
    private String mCoverImagePath;

    @SerializedName("aspectRatioMode")
    private int mMakeRatio;

    @SerializedName("rational")
    private NvsRational nvsRational;

    @SerializedName("videoResolution")
    private NvsVideoResolution nvsVideoResolution;
    private int realMainTrackIndex;
    private List<MeicamTimelineVideoFxClip> timelineVideoFxClips;
    private final List<MeicamTimelineVideoFxTrack> timelineVideoFxTracks;

    @SerializedName("videoTracks")
    private List<MeicamVideoTrack> videoTrackList;

    public static class TimelineBuilder {
        private final int buildType;
        private MeicamTimeline editTimeline;
        private NvsRational nvsRational;
        private NvsTimeline nvsTimeline;
        private final NvsStreamingContext streamingContext;
        private List<NvsStreamingContext.templateFootageInfo> templateFootAgeInfoList;
        private String templateId;
        private MeicamTimeline timelineData;
        private NvsVideoResolution videoResolution;

        @Retention(RetentionPolicy.SOURCE)
        public @interface BuildType {
        }

        public TimelineBuilder(NvsStreamingContext nvsStreamingContext, int i) {
            this.streamingContext = nvsStreamingContext;
            this.buildType = i;
        }

        private int alignedData(int i, int i2) {
            return i - (i % i2);
        }

        private MeicamTimeline buildFromNvsTimeline() {
            return recoverMeicamTimeline(this.nvsTimeline);
        }

        private MeicamTimeline buildFromTemplate() {
            MeicamTimeline meicamTimelineCreateTimeline = createTimeline(this.streamingContext, this.templateId, this.templateFootAgeInfoList);
            if (meicamTimelineCreateTimeline != null) {
                return recoverMeicamTimeline((NvsTimeline) meicamTimelineCreateTimeline.getObject());
            }
            return null;
        }

        private MeicamTimeline buildFromTimeline() {
            return recoverTimeline(this.timelineData);
        }

        private MeicamTimeline buildNormal() {
            NvsRational nvsRational = this.nvsRational;
            return nvsRational == null ? createTimeline(this.videoResolution, this.streamingContext) : createTimeline(this.videoResolution, nvsRational, this.streamingContext);
        }

        private void checkVideoResolution(NvsVideoResolution nvsVideoResolution) {
            if (nvsVideoResolution != null) {
                nvsVideoResolution.imageWidth = alignedData(nvsVideoResolution.imageWidth, 4);
                nvsVideoResolution.imageHeight = alignedData(nvsVideoResolution.imageHeight, 2);
            }
        }

        private MeicamTimeline createMeicamTimeline(NvsTimeline nvsTimeline) {
            MeicamTimeline meicamTimeline = new MeicamTimeline();
            meicamTimeline.setNvsRational(nvsTimeline.getVideoFps());
            meicamTimeline.setVideoResolution(nvsTimeline.getVideoRes());
            meicamTimeline.setObject(nvsTimeline);
            return meicamTimeline;
        }

        private MeicamTimeline createTimeline(NvsStreamingContext nvsStreamingContext, String str, List list) {
            NvsTimeline nvsTimelineCreateTimeline;
            if (nvsStreamingContext == null || (nvsTimelineCreateTimeline = nvsStreamingContext.createTimeline(str, list)) == null) {
                return null;
            }
            MeicamTimeline meicamTimeline = new MeicamTimeline();
            meicamTimeline.setObject(nvsTimelineCreateTimeline);
            return meicamTimeline;
        }

        private MeicamTimeline createTimeline(NvsVideoResolution nvsVideoResolution, NvsRational nvsRational, NvsStreamingContext nvsStreamingContext) {
            if (nvsVideoResolution == null || nvsStreamingContext == null) {
                return null;
            }
            NvsAudioResolution nvsAudioResolution = new NvsAudioResolution();
            nvsAudioResolution.sampleRate = 44100;
            nvsAudioResolution.channelCount = 2;
            checkVideoResolution(nvsVideoResolution);
            NvsTimeline nvsTimelineCreateTimeline = nvsStreamingContext.createTimeline(nvsVideoResolution, nvsRational, nvsAudioResolution);
            if (nvsTimelineCreateTimeline == null) {
                return null;
            }
            nvsTimelineCreateTimeline.enableRenderOrderByZValue(true);
            return createMeicamTimeline(nvsTimelineCreateTimeline);
        }

        private MeicamTimeline createTimeline(NvsVideoResolution nvsVideoResolution, NvsStreamingContext nvsStreamingContext) {
            return createTimeline(nvsVideoResolution, new NvsRational(30, 1), nvsStreamingContext);
        }

        private MeicamTimeline recoverTimeline(MeicamTimeline meicamTimeline) {
            MeicamTimeline meicamTimeline2;
            if (meicamTimeline == null || (meicamTimeline2 = this.editTimeline) == null) {
                return this.editTimeline;
            }
            meicamTimeline2.clear();
            NvsVideoResolution videoResolution = meicamTimeline.getVideoResolution();
            if (videoResolution != null) {
                this.editTimeline.changeVideoSize(videoResolution.imageWidth, videoResolution.imageHeight);
            }
            this.editTimeline.setMakeRatio(meicamTimeline.mMakeRatio);
            List<MeicamVideoTrack> videoTrackList = meicamTimeline.getVideoTrackList();
            if (videoTrackList != null) {
                for (MeicamVideoTrack meicamVideoTrack : videoTrackList) {
                    MeicamVideoTrack meicamVideoTrackAppendVideoTrack = this.editTimeline.appendVideoTrack(meicamVideoTrack.getIndex());
                    if (meicamVideoTrackAppendVideoTrack != null) {
                        meicamVideoTrackAppendVideoTrack.setShow(meicamVideoTrack.isShow());
                        meicamVideoTrackAppendVideoTrack.setVolume(meicamVideoTrack.getVolume());
                        meicamVideoTrackAppendVideoTrack.setIsMute(meicamVideoTrack.isMute(), true);
                        List<MeicamVideoClip> videoClipList = meicamVideoTrack.getVideoClipList();
                        if (videoClipList != null) {
                            for (MeicamVideoClip meicamVideoClip : videoClipList) {
                                meicamVideoTrackAppendVideoTrack.addVideoClip(meicamVideoClip, meicamVideoClip.getInPoint(), meicamVideoClip.getTrimIn(), meicamVideoClip.getTrimOut());
                            }
                        }
                        List<MeicamTransition> transitionInfoList = meicamVideoTrack.getTransitionInfoList();
                        if (transitionInfoList != null) {
                            for (MeicamTransition meicamTransition : transitionInfoList) {
                                meicamVideoTrackAppendVideoTrack.buildTransition(meicamTransition, meicamTransition.getIndex());
                            }
                        }
                    }
                }
            }
            List<MeicamTimelineVideoFxTrack> timelineVideoFxTrackList = meicamTimeline.getTimelineVideoFxTrackList();
            if (timelineVideoFxTrackList != null) {
                for (MeicamTimelineVideoFxTrack meicamTimelineVideoFxTrack : timelineVideoFxTrackList) {
                    MeicamTimelineVideoFxTrack meicamTimelineVideoFxTrackAddTimelineFxTrack = this.editTimeline.addTimelineFxTrack(meicamTimelineVideoFxTrack.getIndex(), false);
                    int clipCount = meicamTimelineVideoFxTrack.getClipCount();
                    if (meicamTimelineVideoFxTrackAddTimelineFxTrack != null && clipCount > 0) {
                        for (int i = 0; i < clipCount; i++) {
                            MeicamTimelineVideoFxClip clip = meicamTimelineVideoFxTrack.getClip(i);
                            meicamTimelineVideoFxTrackAddTimelineFxTrack.addFxClip(clip, clip.getInPoint(), clip.getOutPoint() - clip.getInPoint(), clip.getDesc());
                        }
                    }
                }
            }
            List<MeicamTimelineVideoFxTrack> filterAndAdjustTimelineTracks = meicamTimeline.getFilterAndAdjustTimelineTracks();
            if (filterAndAdjustTimelineTracks != null) {
                for (MeicamTimelineVideoFxTrack meicamTimelineVideoFxTrack2 : filterAndAdjustTimelineTracks) {
                    MeicamTimelineVideoFxTrack meicamTimelineVideoFxTrackAddFilterAndAdjustTrack = this.editTimeline.addFilterAndAdjustTrack(meicamTimelineVideoFxTrack2.getIndex());
                    int filterAndAdjustCount = meicamTimelineVideoFxTrack2.getFilterAndAdjustCount();
                    for (int i2 = 0; i2 < filterAndAdjustCount; i2++) {
                        meicamTimelineVideoFxTrackAddFilterAndAdjustTrack.addFilterAndAdjustClip(meicamTimelineVideoFxTrack2.getFilterAndAdjustClip(i2));
                    }
                }
            }
            List<MeicamTimelineVideoFxClip> timelineVideoFxClips = meicamTimeline.getTimelineVideoFxClips();
            if (timelineVideoFxClips != null) {
                for (MeicamTimelineVideoFxClip meicamTimelineVideoFxClip : timelineVideoFxClips) {
                    this.editTimeline.addTimelineVideoFxInClipList(meicamTimelineVideoFxClip, meicamTimelineVideoFxClip.getInPoint(), meicamTimelineVideoFxClip.getOutPoint() - meicamTimelineVideoFxClip.getInPoint(), meicamTimelineVideoFxClip.getDesc());
                }
            }
            return this.editTimeline;
        }

        public MeicamTimeline build() {
            int i = this.buildType;
            if (i == 0) {
                return buildNormal();
            }
            if (i == 2) {
                return buildFromTimeline();
            }
            if (i == 4) {
                return buildFromTemplate();
            }
            if (i != 5) {
                return null;
            }
            return buildFromNvsTimeline();
        }

        public MeicamTimeline recoverMeicamTimeline(NvsTimeline nvsTimeline) {
            if (nvsTimeline == null) {
                return null;
            }
            MeicamTimeline meicamTimelineCreateMeicamTimeline = createMeicamTimeline(nvsTimeline);
            meicamTimelineCreateMeicamTimeline.recoverFromTimelineData(nvsTimeline);
            return meicamTimelineCreateMeicamTimeline;
        }

        public TimelineBuilder setNvsRational(NvsRational nvsRational) {
            this.nvsRational = nvsRational;
            return this;
        }

        public TimelineBuilder setNvsTimeline(NvsTimeline nvsTimeline) {
            this.nvsTimeline = nvsTimeline;
            return this;
        }

        public TimelineBuilder setTemplateFootageInfo(List list) {
            this.templateFootAgeInfoList = list;
            return this;
        }

        public TimelineBuilder setTemplateId(String str) {
            this.templateId = str;
            return this;
        }

        public TimelineBuilder setVideoResolution(NvsVideoResolution nvsVideoResolution) {
            this.videoResolution = nvsVideoResolution;
            return this;
        }
    }

    public static /* synthetic */ int $r8$lambda$s7e_t4XzSn74fBBsBuqn7tVG9Lc(ClipInfo clipInfo, ClipInfo clipInfo2) {
        return (int) (clipInfo.getZValue() - clipInfo2.getZValue());
    }

    private MeicamTimeline() {
        this.mMakeRatio = 0;
        this.videoTrackList = new ArrayList();
        this.timelineVideoFxTracks = new ArrayList();
        this.filterAndAdjustTimelineTracks = new ArrayList();
        this.timelineVideoFxClips = new ArrayList();
    }

    private MeicamTimelineVideoFxTrack addFilterAndAdjustTrack(int i, boolean z) {
        NvsTimeline nvsTimeline;
        if (i < 0 || (nvsTimeline = (NvsTimeline) getObject()) == null) {
            return null;
        }
        int size = this.filterAndAdjustTimelineTracks.size();
        if (i >= size) {
            for (int i2 = size; i2 <= i; i2++) {
                this.filterAndAdjustTimelineTracks.add(new MeicamTimelineVideoFxTrack(nvsTimeline, i2, "timelineFilterAdjust"));
            }
        }
        if (size != i) {
            return this.filterAndAdjustTimelineTracks.get(i);
        }
        MeicamTimelineVideoFxTrack meicamTimelineVideoFxTrack = this.filterAndAdjustTimelineTracks.get(i);
        if (z) {
            resortTrackZValue(meicamTimelineVideoFxTrack);
        }
        return meicamTimelineVideoFxTrack;
    }

    private void addFilterOrAdjust(MeicamTimelineVideoFxClip meicamTimelineVideoFxClip) {
        MeicamTimelineVideoFxTrack meicamTimelineVideoFxTrackAddFilterAndAdjustTrack = addFilterAndAdjustTrack(meicamTimelineVideoFxClip.getTrackIndex(), false);
        if (meicamTimelineVideoFxTrackAddFilterAndAdjustTrack != null) {
            meicamTimelineVideoFxTrackAddFilterAndAdjustTrack.setZValue(meicamTimelineVideoFxClip.getZValue());
            meicamTimelineVideoFxTrackAddFilterAndAdjustTrack.recoverFromTimelineData((com.meicam.sdk.NvsObject) meicamTimelineVideoFxClip.getObject());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MeicamTimelineVideoFxTrack addTimelineFxTrack(int i, boolean z) {
        NvsTimeline nvsTimeline;
        if (i < 0 || (nvsTimeline = (NvsTimeline) getObject()) == null) {
            return null;
        }
        int size = this.timelineVideoFxTracks.size();
        if (i >= size) {
            for (int i2 = size; i2 <= i; i2++) {
                this.timelineVideoFxTracks.add(new MeicamTimelineVideoFxTrack(nvsTimeline, i2, "timelineVideoFxTrack"));
            }
        }
        if (size != i) {
            return this.timelineVideoFxTracks.get(i);
        }
        MeicamTimelineVideoFxTrack meicamTimelineVideoFxTrack = this.timelineVideoFxTracks.get(i);
        if (z) {
            resortTrackZValue(meicamTimelineVideoFxTrack);
        }
        return meicamTimelineVideoFxTrack;
    }

    private void adjustVideoClipRect(MeicamVideoClip meicamVideoClip, int i, int i2) {
        MeicamVideoFx videoFxByType = meicamVideoClip.getVideoFxByType(NvsConstants.TYPE_RAW_BUILTIN, "post_cropper_transform");
        if (videoFxByType == null) {
            return;
        }
        float rectWidth = meicamVideoClip.getRectWidth();
        float rectHeight = meicamVideoClip.getRectHeight();
        int originalHeight = meicamVideoClip.getOriginalHeight();
        int originalWidth = meicamVideoClip.getOriginalWidth();
        PointF pointF = new PointF(i, i2);
        float f = originalWidth;
        float f2 = originalHeight;
        PointF pointFAssetSizeInBox = assetSizeInBox(pointF, (1.0f * f) / f2);
        float f3 = pointFAssetSizeInBox.x;
        float f4 = f3 / f;
        float f5 = (rectHeight / f2) * pointFAssetSizeInBox.y;
        PointF pointFAssetSizeInBox2 = assetSizeInBox(pointF, rectWidth / rectHeight);
        double d = pointFAssetSizeInBox2.x / ((rectWidth / f) * f3);
        double d2 = pointFAssetSizeInBox2.y / f5;
        if (d - 1.0d < 0.001d) {
            d = d2;
        }
        float f6 = (float) (d * ((double) f4));
        videoFxByType.setFloatVal("Scale X", f6);
        videoFxByType.setFloatVal("Scale Y", f6);
    }

    private MeicamVideoTrack appendVideoTrack(NvsVideoTrack nvsVideoTrack) {
        int index = nvsVideoTrack.getIndex();
        MeicamVideoTrack meicamVideoTrack = new MeicamVideoTrack(nvsVideoTrack, index);
        this.videoTrackList.add(index, meicamVideoTrack);
        return meicamVideoTrack;
    }

    private static PointF assetSizeInBox(PointF pointF, float f) {
        PointF pointF2 = new PointF();
        float f2 = pointF.x;
        float f3 = pointF.y;
        if (f2 / f3 > f) {
            pointF2.y = f3;
            pointF2.x = f3 * f;
            return pointF2;
        }
        pointF2.x = f2;
        pointF2.y = f2 / f;
        return pointF2;
    }

    private boolean canAddVideoTrack(int i) {
        Iterator<MeicamVideoTrack> it = this.videoTrackList.iterator();
        while (it.hasNext()) {
            if (it.next().getIndex() == i) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clear() {
        clearVideoTrack();
        clearCaptionSticker();
        clearTimelineFxTrack();
        clearTimelineFilterAndAdjustTrack();
        clearTimelineFxClipList();
        removeTheme();
    }

    private void clearCaptionSticker() {
        NvsTimeline nvsTimeline = (NvsTimeline) getObject();
        if (nvsTimeline == null) {
            return;
        }
        for (NvsTimelineAnimatedSticker firstAnimatedSticker = nvsTimeline.getFirstAnimatedSticker(); firstAnimatedSticker != null; firstAnimatedSticker = nvsTimeline.removeAnimatedSticker(firstAnimatedSticker)) {
        }
        for (NvsTimelineCompoundCaption firstCompoundCaption = nvsTimeline.getFirstCompoundCaption(); firstCompoundCaption != null; firstCompoundCaption = nvsTimeline.removeCompoundCaption(firstCompoundCaption)) {
        }
        NvsTimelineCaption firstCaption = nvsTimeline.getFirstCaption();
        while (firstCaption != null) {
            firstCaption = (firstCaption.getCategory() != 2 || firstCaption.getRoleInTheme() == 0) ? nvsTimeline.removeCaption(firstCaption) : nvsTimeline.getNextCaption(firstCaption);
        }
    }

    private void clearTimelineFilterAndAdjustTrack() {
        int filterAndAdjustTimelineTracksCount = getFilterAndAdjustTimelineTracksCount();
        if (filterAndAdjustTimelineTracksCount > 0) {
            for (int i = filterAndAdjustTimelineTracksCount - 1; i >= 0; i--) {
                getFilterAndAdjustTimelineTrack(i).clearClip();
            }
        }
        this.filterAndAdjustTimelineTracks.clear();
    }

    private void clearTimelineFxTrack() {
        int timelineFxTrackCount = getTimelineFxTrackCount();
        if (timelineFxTrackCount > 0) {
            for (int i = timelineFxTrackCount - 1; i >= 0; i--) {
                getTimelineFxTrack(i).clearClip();
            }
        }
        this.timelineVideoFxTracks.clear();
    }

    private MeicamVideoTrack insertVideoTrack(NvsTimeline nvsTimeline, int i) {
        NvsVideoTrack nvsVideoTrackInsertVideoTrack = nvsTimeline.insertVideoTrack(i);
        if (nvsVideoTrackInsertVideoTrack == null) {
            return null;
        }
        MeicamVideoTrack meicamVideoTrack = new MeicamVideoTrack(nvsVideoTrackInsertVideoTrack, nvsVideoTrackInsertVideoTrack.getIndex());
        this.videoTrackList.add(i, meicamVideoTrack);
        return meicamVideoTrack;
    }

    private void postChangeTimelineSize(int i, int i2) {
        for (MeicamVideoTrack meicamVideoTrack : this.videoTrackList) {
            int clipCount = meicamVideoTrack.getClipCount();
            if (clipCount > 0) {
                for (int i3 = 0; i3 < clipCount; i3++) {
                    adjustVideoClipRect(meicamVideoTrack.getVideoClip(i3), i, i2);
                }
            }
        }
    }

    private void resortTrackZValue(TrackInfo trackInfo) {
        if (trackInfo instanceof MeicamTimelineVideoFxTrack) {
            String type = trackInfo.getType();
            if ("timelineFilterAdjust".equals(type)) {
                if (this.filterAndAdjustTimelineTracks.isEmpty()) {
                    return;
                }
                int size = this.filterAndAdjustTimelineTracks.size() - 1;
                this.filterAndAdjustTimelineTracks.get(size).setZValue(size + this.timelineVideoFxTracks.size());
                return;
            }
            if (!"timelineVideoFxTrack".equals(type) || this.timelineVideoFxTracks.isEmpty()) {
                return;
            }
            int size2 = this.timelineVideoFxTracks.size() - 1;
            this.timelineVideoFxTracks.get(size2).setZValue(size2 + this.filterAndAdjustTimelineTracks.size());
        }
    }

    public MeicamTimelineVideoFxTrack addFilterAndAdjustTrack(int i) {
        return addFilterAndAdjustTrack(i, true);
    }

    MeicamTimelineVideoFxClip addMeicamTimelineVideoFxInClipList(NvsTimelineVideoFx nvsTimelineVideoFx) {
        if (nvsTimelineVideoFx == null) {
            return null;
        }
        if (this.timelineVideoFxClips == null) {
            this.timelineVideoFxClips = new ArrayList();
        }
        int timelineVideoFxType = nvsTimelineVideoFx.getTimelineVideoFxType();
        String builtinTimelineVideoFxName = timelineVideoFxType == 0 ? nvsTimelineVideoFx.getBuiltinTimelineVideoFxName() : nvsTimelineVideoFx.getTimelineVideoFxPackageId();
        MeicamTimelineVideoFxClip meicamTimelineVideoFxClip = new MeicamTimelineVideoFxClip(nvsTimelineVideoFx, timelineVideoFxType == 0 ? NvsConstants.TYPE_BUILD_IN : "package", nvsTimelineVideoFx.getInPoint(), nvsTimelineVideoFx.getOutPoint() - nvsTimelineVideoFx.getInPoint(), builtinTimelineVideoFxName);
        meicamTimelineVideoFxClip.setIntensity(1.0f);
        meicamTimelineVideoFxClip.setIndex(this.timelineVideoFxClips.size());
        if (NvsConstants.MOSAICNAME.equals(builtinTimelineVideoFxName)) {
            meicamTimelineVideoFxClip.setSubType("timelineMosaic");
        } else if (NvsConstants.BLURNAME.equals(builtinTimelineVideoFxName)) {
            meicamTimelineVideoFxClip.setSubType("timelineBlur");
        } else {
            meicamTimelineVideoFxClip.setSubType("timelineFx");
        }
        this.timelineVideoFxClips.add(meicamTimelineVideoFxClip);
        return meicamTimelineVideoFxClip;
    }

    public MeicamTimelineVideoFxClip addTimelineVideoFxInClipList(MeicamTimelineVideoFxClip meicamTimelineVideoFxClip, long j, long j2, String str) {
        MeicamTimelineVideoFxClip meicamTimelineVideoFxClipAddTimelineVideoFxInClipList = addTimelineVideoFxInClipList(meicamTimelineVideoFxClip.getClipType(), j, j2, str);
        if (meicamTimelineVideoFxClipAddTimelineVideoFxInClipList != null) {
            meicamTimelineVideoFxClipAddTimelineVideoFxInClipList.copyData(meicamTimelineVideoFxClip);
        }
        return meicamTimelineVideoFxClipAddTimelineVideoFxInClipList;
    }

    public MeicamTimelineVideoFxClip addTimelineVideoFxInClipList(String str, long j, long j2, String str2) {
        NvsTimeline nvsTimeline = (NvsTimeline) getObject();
        if (nvsTimeline == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return addMeicamTimelineVideoFxInClipList(NvsConstants.TYPE_BUILD_IN.equals(str) ? nvsTimeline.addBuiltinTimelineVideoFx(j, j2, str2) : nvsTimeline.addPackagedTimelineVideoFx(j, j2, str2));
    }

    public MeicamVideoTrack appendVideoTrack() {
        return appendVideoTrack(this.videoTrackList.size());
    }

    public MeicamVideoTrack appendVideoTrack(int i) {
        NvsTimeline nvsTimeline = (NvsTimeline) getObject();
        if (nvsTimeline != null && i >= 0 && i <= this.videoTrackList.size() && canAddVideoTrack(i)) {
            return insertVideoTrack(nvsTimeline, i);
        }
        return null;
    }

    public void changeVideoSize(int i, int i2) {
        NvsTimeline nvsTimeline = (NvsTimeline) getObject();
        if (nvsTimeline != null) {
            nvsTimeline.changeVideoSize(i, i2);
            NvsVideoResolution nvsVideoResolution = new NvsVideoResolution();
            nvsVideoResolution.imageWidth = i;
            nvsVideoResolution.imageHeight = i2;
            nvsVideoResolution.imagePAR = new NvsRational(1, 1);
            this.nvsVideoResolution = nvsVideoResolution;
            postChangeTimelineSize(i, i2);
        }
    }

    public void clearTimelineFxClipList() {
        int timelineFxClipCount = getTimelineFxClipCount();
        if (timelineFxClipCount > 0) {
            for (int i = timelineFxClipCount - 1; i >= 0; i--) {
                removeTimelineFxFromClipList(i);
            }
        }
        this.timelineVideoFxClips.clear();
    }

    public void clearVideoTrack() {
        NvsTimeline nvsTimeline = (NvsTimeline) getObject();
        if (nvsTimeline == null) {
            return;
        }
        for (int iVideoTrackCount = nvsTimeline.videoTrackCount() - 1; iVideoTrackCount >= 0; iVideoTrackCount--) {
            nvsTimeline.removeVideoTrack(iVideoTrackCount);
        }
        this.videoTrackList.clear();
    }

    public boolean compileTimeline(NvsStreamingContext nvsStreamingContext, long j, long j2, String str, int i, int i2, int i3, int i4, Hashtable hashtable) {
        if (nvsStreamingContext == null || getObject() == null) {
            return false;
        }
        nvsStreamingContext.setCompileConfigurations(hashtable);
        if (i == 256) {
            int i5 = getVideoResolution().imageWidth;
            nvsStreamingContext.setCustomCompileVideoHeight(i2);
        }
        return nvsStreamingContext.compileTimeline((NvsTimeline) getObject(), j, j2, str, i, i3, i4);
    }

    public boolean connectToLiveWindow(NvsStreamingContext nvsStreamingContext, NvsLiveWindow nvsLiveWindow) {
        if (nvsStreamingContext == null || getObject() == null || nvsLiveWindow == null) {
            return false;
        }
        return nvsStreamingContext.connectTimelineWithLiveWindow((NvsTimeline) getObject(), nvsLiveWindow);
    }

    public boolean connectToLiveWindow(NvsStreamingContext nvsStreamingContext, NvsLiveWindowExt nvsLiveWindowExt) {
        if (nvsStreamingContext == null || getObject() == null || nvsLiveWindowExt == null) {
            return false;
        }
        return nvsStreamingContext.connectTimelineWithLiveWindowExt((NvsTimeline) getObject(), nvsLiveWindowExt);
    }

    public MeicamCoverData getCoverData() {
        if (this.mCoverData == null) {
            this.mCoverData = new MeicamCoverData();
        }
        return this.mCoverData;
    }

    public String getCoverImagePath() {
        return this.mCoverImagePath;
    }

    public int getCreationFlags() {
        if (getObject() != null) {
            return ((NvsTimeline) getObject()).getCreationFlags();
        }
        return 0;
    }

    public long getCurrentPosition() {
        NvsTimeline nvsTimeline;
        NvsStreamingContext nvsStreamingContext = NvsStreamingContext.getInstance();
        if (nvsStreamingContext == null || (nvsTimeline = (NvsTimeline) getObject()) == null) {
            return 0L;
        }
        return nvsStreamingContext.getTimelineCurrentPosition(nvsTimeline);
    }

    public long getDuration() {
        return getObject() != null ? ((NvsTimeline) getObject()).getDuration() : this.duration;
    }

    public MeicamTimelineVideoFxTrack getFilterAndAdjustTimelineTrack(int i) {
        if (ExtendedKt.isIndexAvailable(this.filterAndAdjustTimelineTracks, i)) {
            return this.filterAndAdjustTimelineTracks.get(i);
        }
        return null;
    }

    public List getFilterAndAdjustTimelineTracks() {
        return this.filterAndAdjustTimelineTracks;
    }

    public int getFilterAndAdjustTimelineTracksCount() {
        List<MeicamTimelineVideoFxTrack> list = this.filterAndAdjustTimelineTracks;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public NvsRational getNvsRational() {
        return this.nvsRational;
    }

    public NvsTimeline getNvsTimeline() {
        return (NvsTimeline) getObject();
    }

    public int getRealMainTrackIndex() {
        return this.realMainTrackIndex;
    }

    public int getTimelineFxClipCount() {
        List<MeicamTimelineVideoFxClip> list = this.timelineVideoFxClips;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public MeicamTimelineVideoFxTrack getTimelineFxTrack(int i) {
        if (ExtendedKt.isIndexAvailable(this.timelineVideoFxTracks, i)) {
            return this.timelineVideoFxTracks.get(i);
        }
        return null;
    }

    public int getTimelineFxTrackCount() {
        List<MeicamTimelineVideoFxTrack> list = this.timelineVideoFxTracks;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    List getTimelineVideoFxClips() {
        return this.timelineVideoFxClips;
    }

    List getTimelineVideoFxTrackList() {
        return this.timelineVideoFxTracks;
    }

    public NvsRational getVideoFps() {
        NvsTimeline nvsTimeline = (NvsTimeline) getObject();
        if (nvsTimeline != null) {
            return nvsTimeline.getVideoFps();
        }
        return null;
    }

    public NvsVideoResolution getVideoResolution() {
        MeicamVideoTrack videoTrack;
        MeicamVideoClip videoClip;
        NvsTimeline nvsTimeline;
        if (this.nvsVideoResolution == null && (nvsTimeline = (NvsTimeline) getObject()) != null && nvsTimeline.getVideoRes() != null) {
            this.nvsVideoResolution = nvsTimeline.getVideoRes();
        }
        if (this.nvsVideoResolution == null && (videoTrack = getVideoTrack(0)) != null && (videoClip = videoTrack.getVideoClip(0)) != null) {
            this.nvsVideoResolution = TimelineUtil.getVideoEditResolutionByClip(videoClip.getFilePath());
        }
        if (this.nvsVideoResolution == null) {
            NvsVideoResolution nvsVideoResolution = new NvsVideoResolution();
            this.nvsVideoResolution = nvsVideoResolution;
            nvsVideoResolution.imagePAR = new NvsRational(1, 1);
            NvsVideoResolution nvsVideoResolution2 = this.nvsVideoResolution;
            nvsVideoResolution2.imageWidth = 720;
            nvsVideoResolution2.imageHeight = 1080;
        }
        return this.nvsVideoResolution;
    }

    public MeicamVideoTrack getVideoTrack(int i) {
        if (ExtendedKt.isIndexAvailable(this.videoTrackList, i)) {
            return this.videoTrackList.get(i);
        }
        return null;
    }

    List getVideoTrackList() {
        return this.videoTrackList;
    }

    public Bitmap grabImageFromTimeline(NvsStreamingContext nvsStreamingContext, long j, NvsRational nvsRational) {
        return grabImageFromTimeline(nvsStreamingContext, j, nvsRational, 0);
    }

    public Bitmap grabImageFromTimeline(NvsStreamingContext nvsStreamingContext, long j, NvsRational nvsRational, int i) {
        if (nvsStreamingContext == null || getObject() == null) {
            return null;
        }
        return nvsStreamingContext.grabImageFromTimeline((NvsTimeline) getObject(), j, nvsRational, i);
    }

    public boolean grabImageFromTimelineAsync(NvsStreamingContext nvsStreamingContext, long j, NvsRational nvsRational, int i) {
        if (nvsStreamingContext == null || getObject() == null) {
            return false;
        }
        EngineCallbackManager.INSTANCE.setImageGrabberCallback();
        return nvsStreamingContext.grabImageFromTimelineAsync((NvsTimeline) getObject(), j, nvsRational, i);
    }

    public boolean isVariantImageSize() {
        return (getCreationFlags() & 8) != 0;
    }

    public boolean playBack(NvsStreamingContext nvsStreamingContext, long j, long j2) {
        return playBack(nvsStreamingContext, j, j2, 0);
    }

    public boolean playBack(NvsStreamingContext nvsStreamingContext, long j, long j2, int i) {
        if (getObject() == null || nvsStreamingContext == null) {
            return false;
        }
        return nvsStreamingContext.playbackTimeline((NvsTimeline) getObject(), j, j2, 1, false, i | 16904);
    }

    public void recoverFromTimelineData(com.meicam.sdk.NvsObject nvsObject) {
        NvsTimelineVideoFx nvsTimelineVideoFx;
        MeicamTimelineVideoFxClip meicamTimelineVideoFxClipAddMeicamTimelineVideoFxInClipList;
        NvsVideoTrack videoTrackByIndex;
        if (nvsObject instanceof NvsTimeline) {
            NvsTimeline nvsTimeline = (NvsTimeline) nvsObject;
            nvsTimeline.enableRenderOrderByZValue(true);
            this.nvsVideoResolution = nvsTimeline.getVideoRes();
            this.nvsRational = nvsTimeline.getVideoFps();
            int iVideoTrackCount = nvsTimeline.videoTrackCount();
            while (iVideoTrackCount > 0 && (videoTrackByIndex = nvsTimeline.getVideoTrackByIndex(0)) != null && videoTrackByIndex.getClipCount() <= 0) {
                nvsTimeline.removeVideoTrack(0);
                this.realMainTrackIndex++;
            }
            int iVideoTrackCount2 = nvsTimeline.videoTrackCount();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < iVideoTrackCount2; i++) {
                NvsVideoTrack videoTrackByIndex2 = nvsTimeline.getVideoTrackByIndex(i);
                MeicamVideoTrack meicamVideoTrackAppendVideoTrack = appendVideoTrack(videoTrackByIndex2);
                meicamVideoTrackAppendVideoTrack.recoverFromTimelineData(videoTrackByIndex2);
                int clipCount = meicamVideoTrackAppendVideoTrack.getClipCount();
                for (int i2 = 0; i2 < clipCount; i2++) {
                    MeicamVideoClip videoClip = meicamVideoTrackAppendVideoTrack.getVideoClip(i2);
                    int rawFxCount = videoClip.getRawFxCount();
                    for (int i3 = 0; i3 < rawFxCount; i3++) {
                        MeicamVideoFx rawFxByIndex = videoClip.getRawFxByIndex(i3);
                        if (TextUtils.equals(NvsConstants.TYPE_RAW_PACKAGE, rawFxByIndex.type)) {
                            arrayList.add(rawFxByIndex);
                        }
                    }
                }
            }
            ArrayList<ClipInfo> arrayList2 = new ArrayList();
            ArrayList<ClipInfo> arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (NvsTimelineVideoFx firstTimelineVideoFx = nvsTimeline.getFirstTimelineVideoFx(); firstTimelineVideoFx != null; firstTimelineVideoFx = nvsTimeline.getNextTimelineVideoFx(firstTimelineVideoFx)) {
                MeicamTimelineVideoFxClip meicamTimelineVideoFxClip = new MeicamTimelineVideoFxClip(firstTimelineVideoFx, "", firstTimelineVideoFx.getInPoint(), firstTimelineVideoFx.getOutPoint() - firstTimelineVideoFx.getInPoint(), "");
                if (TextUtils.isEmpty(firstTimelineVideoFx.getTimelineVideoFxPackageId())) {
                    String builtinTimelineVideoFxName = firstTimelineVideoFx.getBuiltinTimelineVideoFxName();
                    if (!TextUtils.isEmpty(builtinTimelineVideoFxName)) {
                        builtinTimelineVideoFxName.getClass();
                        switch (builtinTimelineVideoFxName) {
                            case "Mosaic":
                                meicamTimelineVideoFxClip.setSubType("timelineMosaic");
                                arrayList3.add(meicamTimelineVideoFxClip);
                                break;
                            case "Gaussian Blur":
                                meicamTimelineVideoFxClip.setSubType("timelineBlur");
                                arrayList3.add(meicamTimelineVideoFxClip);
                                break;
                            case "Sharpen":
                            case "Tint":
                            case "BasicImageAdjust":
                            case "Vignette":
                                meicamTimelineVideoFxClip.setSubType("timelineAdjust");
                                arrayList2.add(meicamTimelineVideoFxClip);
                                break;
                            default:
                                arrayList4.add(meicamTimelineVideoFxClip);
                                break;
                        }
                    }
                } else {
                    meicamTimelineVideoFxClip.setSubType("timelineFx");
                    arrayList4.add(meicamTimelineVideoFxClip);
                }
            }
            resetClipTrackIndex(arrayList2);
            for (ClipInfo clipInfo : arrayList2) {
                if (clipInfo instanceof MeicamTimelineVideoFxClip) {
                    addFilterOrAdjust((MeicamTimelineVideoFxClip) clipInfo);
                }
            }
            resetClipTrackIndex(arrayList3);
            for (ClipInfo clipInfo2 : arrayList3) {
                if ((clipInfo2 instanceof MeicamTimelineVideoFxClip) && (meicamTimelineVideoFxClipAddMeicamTimelineVideoFxInClipList = addMeicamTimelineVideoFxInClipList((nvsTimelineVideoFx = (NvsTimelineVideoFx) clipInfo2.getObject()))) != null) {
                    meicamTimelineVideoFxClipAddMeicamTimelineVideoFxInClipList.setZValue(clipInfo2.getZValue());
                    meicamTimelineVideoFxClipAddMeicamTimelineVideoFxInClipList.recoverFromTimelineData(nvsTimelineVideoFx);
                }
            }
            List<MeicamTimelineVideoFxTrack> timelineVideoFxTrackList = getTimelineVideoFxTrackList();
            if (timelineVideoFxTrackList != null && !arrayList.isEmpty()) {
                for (MeicamTimelineVideoFxTrack meicamTimelineVideoFxTrack : timelineVideoFxTrackList) {
                    int clipCount2 = meicamTimelineVideoFxTrack.getClipCount();
                    for (int i4 = 0; i4 < clipCount2; i4++) {
                        MeicamTimelineVideoFxClip clip = meicamTimelineVideoFxTrack.getClip(i4);
                        if (!clip.isBuildFx()) {
                            for (int size = arrayList.size() - 1; size >= 0; size--) {
                                MeicamVideoFx meicamVideoFx = (MeicamVideoFx) arrayList.get(size);
                                if (TextUtils.equals(meicamVideoFx.desc, clip.getDesc())) {
                                    meicamVideoFx.setSubType("from timeline");
                                    meicamVideoFx.addTimelineFxTag(clip.getExtraTag());
                                    clip.setIntensity(0.0f);
                                    arrayList.remove(size);
                                }
                            }
                        }
                    }
                }
            }
            setDuration(nvsTimeline.getDuration());
        }
    }

    public void removeTheme() {
        NvsTimeline nvsTimeline = (NvsTimeline) getObject();
        if (nvsTimeline == null) {
            return;
        }
        nvsTimeline.removeCurrentTheme();
    }

    public boolean removeTimeline(NvsStreamingContext nvsStreamingContext) {
        return nvsStreamingContext.removeTimeline((NvsTimeline) getObject());
    }

    public boolean removeTimelineFxFromClipList(int i) {
        NvsTimeline nvsTimeline = (NvsTimeline) getObject();
        if (nvsTimeline == null || !ExtendedKt.isIndexAvailable(this.timelineVideoFxClips, i)) {
            return false;
        }
        nvsTimeline.removeTimelineVideoFx((NvsTimelineVideoFx) this.timelineVideoFxClips.get(i).getObject());
        this.timelineVideoFxClips.remove(i);
        return true;
    }

    public void resetClipTrackIndex(List list) {
        list.sort(new Comparator() { // from class: com.disney.wdpro.mstemplate.bean.MeicamTimeline$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return MeicamTimeline.$r8$lambda$s7e_t4XzSn74fBBsBuqn7tVG9Lc((ClipInfo) obj, (ClipInfo) obj2);
            }
        });
        int zValue = 0;
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            ClipInfo clipInfo = (ClipInfo) list.get(i2);
            if (i2 == 0) {
                zValue = (int) clipInfo.getZValue();
                clipInfo.setTrackIndex(i);
            } else {
                if (((int) clipInfo.getZValue()) != zValue) {
                    i++;
                }
                zValue = (int) clipInfo.getZValue();
                clipInfo.setTrackIndex(i);
            }
        }
    }

    public boolean seekTimeline(NvsStreamingContext nvsStreamingContext, long j, int i) {
        NvsTimeline nvsTimeline = (NvsTimeline) getObject();
        if (nvsTimeline == null || nvsStreamingContext == null) {
            return false;
        }
        if (nvsStreamingContext.getStreamingEngineState() == 3) {
            nvsStreamingContext.stop(4);
        }
        nvsTimeline.setAttachment(NvsConstants.KEY_ATTACHMENT_RESET_PLAY_POINT, (Object) null);
        nvsTimeline.setAttachment(NvsConstants.KEY_ATTACHMENT_LOOP_PLAY_POINT_START, (Object) null);
        nvsTimeline.setAttachment(NvsConstants.KEY_ATTACHMENT_LOOP_PLAY_POINT_END, (Object) null);
        return nvsStreamingContext.seekTimeline(nvsTimeline, j, 1, i > 0 ? i : 0);
    }

    public void setCoverData(MeicamCoverData meicamCoverData) {
        this.mCoverData = meicamCoverData;
    }

    public void setCoverImagePath(String str) {
        this.mCoverImagePath = str;
    }

    public void setDuration(long j) {
        this.duration = j;
    }

    public void setMakeRatio(int i) {
        this.mMakeRatio = i;
    }

    public void setNvsRational(NvsRational nvsRational) {
        this.nvsRational = nvsRational;
    }

    public void setVideoResolution(NvsVideoResolution nvsVideoResolution) {
        if (nvsVideoResolution == null) {
            return;
        }
        TimelineUtil.alignedResolution(nvsVideoResolution);
        changeVideoSize(nvsVideoResolution.imageWidth, nvsVideoResolution.imageHeight);
        this.nvsVideoResolution = nvsVideoResolution;
    }

    public int videoTrackCount() {
        List<MeicamVideoTrack> list = this.videoTrackList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
