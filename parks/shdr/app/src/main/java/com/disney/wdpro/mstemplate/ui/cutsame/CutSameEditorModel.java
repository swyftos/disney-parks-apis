package com.disney.wdpro.mstemplate.ui.cutsame;

import android.content.Intent;
import android.graphics.RectF;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.disney.wdpro.mstemplate.base.BaseViewModel;
import com.disney.wdpro.mstemplate.bean.MeicamTimeline;
import com.disney.wdpro.mstemplate.bean.MeicamVideoClip;
import com.disney.wdpro.mstemplate.bean.TemplateClip;
import com.disney.wdpro.mstemplate.bean.TransformData;
import com.disney.wdpro.mstemplate.bean.template.MeicamNvsTemplateFootageCorrespondingClipInfo;
import com.disney.wdpro.mstemplate.common.Constant;
import com.disney.wdpro.mstemplate.engine.EditorController;
import com.disney.wdpro.mstemplate.engine.EditorEngine;
import com.disney.wdpro.mstemplate.manager.NvTemplateDataAdjustTool;
import com.disney.wdpro.mstemplate.manager.crop.NvCropperModel;
import com.meicam.sdk.NvsPointD;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsVideoResolution;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\u0012\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u000eH\u0002J\u0010\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\nJ8\u0010\u001c\u001a\u0004\u0018\u00010\n2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\t2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\t2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"J$\u0010#\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010)J\u0006\u0010*\u001a\u00020\u0007J\u0010\u0010+\u001a\u00020\u00072\b\u0010,\u001a\u0004\u0018\u00010\fJ\u0018\u0010-\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\"2\b\u0010&\u001a\u0004\u0018\u00010'J\u0010\u0010/\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\nR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/disney/wdpro/mstemplate/ui/cutsame/CutSameEditorModel;", "Lcom/disney/wdpro/mstemplate/base/BaseViewModel;", "<init>", "()V", "listener", "Lcom/disney/wdpro/mstemplate/ui/cutsame/CutSameEditorListener;", "setListener", "", "mTemplateClips", "", "Lcom/disney/wdpro/mstemplate/bean/TemplateClip;", "mTemplateId", "", "mBeforeTimeLine", "Lcom/disney/wdpro/mstemplate/bean/MeicamTimeline;", "initData", "intent", "Landroid/content/Intent;", "onDestroy", "owner", "Landroidx/lifecycle/LifecycleOwner;", "createTimeline", "context", "Lcom/meicam/sdk/NvsStreamingContext;", "changeVideoClipPath", "timeLine", "updateTemplateClip", "templateClip", "getTemplateClip", "clipList", "", "trackList", "trackIndex", "inPoint", "", "changClipRect", "transformData", "Lcom/disney/wdpro/mstemplate/bean/TransformData;", "selectedClipInfo", "Lcom/disney/wdpro/mstemplate/bean/template/MeicamNvsTemplateFootageCorrespondingClipInfo;", "timelineResolution", "Lcom/meicam/sdk/NvsVideoResolution;", "updateTimeline", "onDataReady", "templateId", "changClipTrim", "newTrim", "dealVideoReplace", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CutSameEditorModel extends BaseViewModel {
    private CutSameEditorListener listener;
    private MeicamTimeline mBeforeTimeLine;
    private List<TemplateClip> mTemplateClips = new ArrayList();
    private String mTemplateId;

    private final void changeVideoClipPath(MeicamTimeline timeLine) {
        for (TemplateClip templateClip : this.mTemplateClips) {
            MeicamTimeline meicamTimeline = timeLine;
            MeicamVideoClip videoClipByTemplateFootageCorrespondingClipInfo = EditorController.INSTANCE.getVideoClipByTemplateFootageCorrespondingClipInfo(meicamTimeline, templateClip.getClipIndexInTimelineList(), templateClip.getClipTrackIndexInTimelineList(), templateClip.getTrackIndex(), templateClip.getClipIndex());
            if (videoClipByTemplateFootageCorrespondingClipInfo != null) {
                videoClipByTemplateFootageCorrespondingClipInfo.changeFilePath(templateClip.getFilePath());
            }
            timeLine = meicamTimeline;
        }
    }

    private final MeicamTimeline createTimeline(NvsStreamingContext context) {
        ArrayList arrayList = new ArrayList();
        for (TemplateClip templateClip : this.mTemplateClips) {
            NvsStreamingContext.templateFootageInfo templatefootageinfo = new NvsStreamingContext.templateFootageInfo();
            templatefootageinfo.footageId = templateClip.getFootageId();
            templatefootageinfo.reverseFilePath = templateClip.getReversePath();
            templatefootageinfo.filePath = templateClip.getFilePath();
            arrayList.add(templatefootageinfo);
        }
        MeicamTimeline meicamTimelineCreateTimeline = EditorController.INSTANCE.createTimeline(context, this.mTemplateId, arrayList);
        if (meicamTimelineCreateTimeline == null) {
            return null;
        }
        changeVideoClipPath(meicamTimelineCreateTimeline);
        NvTemplateDataAdjustTool.adjustTimelineData(context, meicamTimelineCreateTimeline);
        return meicamTimelineCreateTimeline;
    }

    public final void changClipRect(TransformData transformData, MeicamNvsTemplateFootageCorrespondingClipInfo selectedClipInfo, NvsVideoResolution timelineResolution) {
        if (transformData == null || selectedClipInfo == null || timelineResolution == null) {
            return;
        }
        EditorController editorController = EditorController.INSTANCE;
        MeicamTimeline nvsTimeline = editorController.getNvsTimeline();
        Boolean boolValueOf = nvsTimeline != null ? Boolean.valueOf(nvsTimeline.isVariantImageSize()) : null;
        MeicamVideoClip videoClipByTemplateFootageCorrespondingClipInfo = editorController.getVideoClipByTemplateFootageCorrespondingClipInfo(selectedClipInfo);
        if (videoClipByTemplateFootageCorrespondingClipInfo == null) {
            return;
        }
        NvCropperModel nvCropperModel = new NvCropperModel();
        nvCropperModel.setTransformX(transformData.getTransX());
        nvCropperModel.setTransformY(transformData.getTransY());
        nvCropperModel.setScaleX(transformData.getScale());
        nvCropperModel.setScaleY(transformData.getScale());
        nvCropperModel.setRotation(transformData.getRotation());
        nvCropperModel.setCropperAssetAspectRatio(transformData.getRectRatio());
        RectF region = transformData.getRegion();
        nvCropperModel.getRegionPointArray().clear();
        nvCropperModel.getRegionPointArray().add(new NvsPointD(region.left, region.top));
        nvCropperModel.getRegionPointArray().add(new NvsPointD(region.right, region.top));
        nvCropperModel.getRegionPointArray().add(new NvsPointD(region.right, region.bottom));
        nvCropperModel.getRegionPointArray().add(new NvsPointD(region.left, region.bottom));
        NvTemplateDataAdjustTool.setCropper(videoClipByTemplateFootageCorrespondingClipInfo, nvCropperModel, Boolean.TRUE, boolValueOf);
    }

    public final void changClipTrim(long newTrim, MeicamNvsTemplateFootageCorrespondingClipInfo selectedClipInfo) {
        EditorController editorController;
        MeicamVideoClip videoClipByTemplateFootageCorrespondingClipInfo;
        if (selectedClipInfo == null || (videoClipByTemplateFootageCorrespondingClipInfo = (editorController = EditorController.INSTANCE).getVideoClipByTemplateFootageCorrespondingClipInfo(selectedClipInfo)) == null) {
            return;
        }
        videoClipByTemplateFootageCorrespondingClipInfo.moveTrimPoint(newTrim - videoClipByTemplateFootageCorrespondingClipInfo.getTrimIn());
        EditorController.seekTimeline$default(editorController, 0L, 0, 2, null);
        CutSameEditorListener cutSameEditorListener = this.listener;
        if (cutSameEditorListener != null) {
            cutSameEditorListener.needSeekPosition(0L, null, 1.0f);
        }
    }

    public final void dealVideoReplace(TemplateClip templateClip) {
        EditorController editorController;
        MeicamTimeline nvsTimeline;
        if (templateClip == null || (nvsTimeline = (editorController = EditorController.INSTANCE).getNvsTimeline()) == null) {
            return;
        }
        MeicamVideoClip videoClipByTemplateFootageCorrespondingClipInfo = editorController.getVideoClipByTemplateFootageCorrespondingClipInfo(null, templateClip.getClipIndexInTimelineList(), templateClip.getClipTrackIndexInTimelineList(), templateClip.getTrackIndex(), templateClip.getClipIndex());
        NvTemplateDataAdjustTool.adjustVideoClipData(NvsStreamingContext.getInstance(), nvsTimeline, videoClipByTemplateFootageCorrespondingClipInfo);
        if (templateClip.getMediaType() != 1 || TextUtils.isEmpty(templateClip.getReversePath())) {
            if (videoClipByTemplateFootageCorrespondingClipInfo != null) {
                videoClipByTemplateFootageCorrespondingClipInfo.changeFilePath(templateClip.getFilePath());
            }
        } else if (videoClipByTemplateFootageCorrespondingClipInfo != null) {
            videoClipByTemplateFootageCorrespondingClipInfo.changeFilePath(templateClip.getReversePath());
        }
        if (videoClipByTemplateFootageCorrespondingClipInfo != null && videoClipByTemplateFootageCorrespondingClipInfo.getNvsVideoType() == 0 && videoClipByTemplateFootageCorrespondingClipInfo.getTrimIn() > 0 && NvsStreamingContext.getInstance() != null && NvsStreamingContext.getInstance().getAVFileInfo(videoClipByTemplateFootageCorrespondingClipInfo.getFilePath()) != null) {
            videoClipByTemplateFootageCorrespondingClipInfo.moveTrimPoint(-videoClipByTemplateFootageCorrespondingClipInfo.getTrimIn());
        }
        NvTemplateDataAdjustTool.adjustVideoClipData(NvsStreamingContext.getInstance(), nvsTimeline, videoClipByTemplateFootageCorrespondingClipInfo);
        editorController.seekTimeline();
    }

    public final TemplateClip getTemplateClip(List<Integer> clipList, List<Integer> trackList, int trackIndex, long inPoint) {
        for (TemplateClip templateClip : this.mTemplateClips) {
            if (templateClip.getTrackIndex() == trackIndex && templateClip.getInPoint() == inPoint && Intrinsics.areEqual(templateClip.getClipIndexInTimelineList(), clipList) && Intrinsics.areEqual(templateClip.getClipTrackIndexInTimelineList(), trackList)) {
                return templateClip;
            }
        }
        return null;
    }

    public final void initData(Intent intent) {
        CutSameEditorListener cutSameEditorListener;
        Intrinsics.checkNotNullParameter(intent, "intent");
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(Constant.TEMPLATE_CLIP_LIST);
        if (parcelableArrayListExtra == null) {
            parcelableArrayListExtra = new ArrayList();
        }
        this.mTemplateClips = parcelableArrayListExtra;
        this.mTemplateId = intent.getStringExtra(Constant.TEMPLATE_ID);
        MeicamTimeline currentTimeline = EditorEngine.INSTANCE.getCurrentTimeline();
        this.mBeforeTimeLine = currentTimeline;
        if (currentTimeline == null && (cutSameEditorListener = this.listener) != null) {
            cutSameEditorListener.finish();
        }
        changeVideoClipPath(this.mBeforeTimeLine);
        NvTemplateDataAdjustTool.adjustTimelineData(NvsStreamingContext.getInstance(), this.mBeforeTimeLine);
        EditorController editorController = EditorController.INSTANCE;
        MeicamTimeline meicamTimelineCreateTimeline = createTimeline(editorController.createAuxiliaryStreamingContext());
        editorController.setNvsTimeline(this.mBeforeTimeLine);
        editorController.setAuxiliaryTimeline(meicamTimelineCreateTimeline);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewModel, androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        super.onCreate(lifecycleOwner);
    }

    public final void onDataReady(String templateId) {
        CutSameEditorListener cutSameEditorListener = this.listener;
        if (cutSameEditorListener != null) {
            cutSameEditorListener.getVideoData(EditorController.INSTANCE.getTemplateVideoClip(templateId));
        }
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewModel, androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onDestroy(owner);
        this.listener = null;
        this.mTemplateClips.clear();
        this.mBeforeTimeLine = null;
        EditorController.INSTANCE.destroyAuxiliaryStreamingContext();
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewModel, androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        super.onPause(lifecycleOwner);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewModel, androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
        super.onResume(lifecycleOwner);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewModel, androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        super.onStart(lifecycleOwner);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewModel, androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        super.onStop(lifecycleOwner);
    }

    public final void setListener(CutSameEditorListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void updateTemplateClip(TemplateClip templateClip) {
        TemplateClip templateClip2;
        if (templateClip == null || (templateClip2 = getTemplateClip(templateClip.getClipIndexInTimelineList(), templateClip.getClipTrackIndexInTimelineList(), templateClip.getTrackIndex(), templateClip.getInPoint())) == null) {
            return;
        }
        templateClip2.update(templateClip);
    }

    public final void updateTimeline() {
        EditorController.INSTANCE.setNvsTimeline(this.mBeforeTimeLine);
        CutSameEditorListener cutSameEditorListener = this.listener;
        if (cutSameEditorListener != null) {
            cutSameEditorListener.reConnectTimelineWithLiveWindow();
        }
    }
}
