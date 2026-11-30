package com.disney.wdpro.mstemplate.ui.cutsame;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.mstemplate.base.BaseActivity;
import com.disney.wdpro.mstemplate.bean.MeicamTimeline;
import com.disney.wdpro.mstemplate.bean.MeicamVideoClip;
import com.disney.wdpro.mstemplate.bean.TailorClip;
import com.disney.wdpro.mstemplate.bean.TransformData;
import com.disney.wdpro.mstemplate.databinding.ActivityTailorBinding;
import com.disney.wdpro.mstemplate.engine.EditorController;
import com.disney.wdpro.mstemplate.engine.EditorEngine;
import com.disney.wdpro.mstemplate.engine.interf.VideoFragmentListenerWithClick;
import com.disney.wdpro.mstemplate.utils.FormatExt;
import com.disney.wdpro.mstemplate.view.MultiThumbnailSequenceView2;
import com.disney.wdpro.support.acp.ACPUtils;
import com.fort.andjni.JniLib0;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class TailorActivity extends BaseActivity<ActivityTailorBinding> implements VideoFragmentListenerWithClick {
    public static final String INTENT_RECT_DATA = "rectData";
    public static final String INTENT_TRAM = "intentTrim";
    public static final String RAW_RATIO = "raw_ratio";
    public static final String START_TRIM = "startTrim";
    public static final String TRANSFORM_DATA = "transform_data";
    public static final String VIDEO_LIMIT = "videoLimit";
    public static final String VIDEO_PATH = "videoPath";
    public static final String VIDEO_TYPE = "videoType";

    @Inject
    protected ACPUtils acpUtils;
    private RectSelectVideoFragment mBaseVideoFragment;
    private float mRawRatio;
    private TailorClip mTailorClip;
    private TransformData mTransformData;
    private long mVideoLimit;
    private String mVideoPath;
    private int mVideoType;
    private long mStartTrim = 0;
    private int mState = -1;
    private long mNowStartTime = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void $r8$lambda$jzywARZ2kICeh6f6kHCvPm4Qwo4(TailorActivity tailorActivity, View view) {
        tailorActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        Intent intent = new Intent();
        intent.putExtra(INTENT_RECT_DATA, tailorActivity.mBaseVideoFragment.getTransFromDataInFile());
        intent.putExtra(INTENT_TRAM, tailorActivity.mNowStartTime);
        tailorActivity.setResult(-1, intent);
        tailorActivity.finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: renamed from: $r8$lambda$nVWpePVX4O7ehE6tj-Xn2CM9OCc, reason: not valid java name */
    public static /* synthetic */ void m2432$r8$lambda$nVWpePVX4O7ehE6tjXn2CM9OCc(TailorActivity tailorActivity, View view) {
        tailorActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        tailorActivity.backPressed();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private void addVideoFragment() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        RectSelectVideoFragment rectSelectVideoFragmentNewInstance = RectSelectVideoFragment.newInstance();
        this.mBaseVideoFragment = rectSelectVideoFragmentNewInstance;
        float f = this.mRawRatio;
        if (f != 0.0f) {
            rectSelectVideoFragmentNewInstance.showRectSelectView(f, this.mTransformData);
        }
        this.mBaseVideoFragment.setVideoFragmentListener(this);
        supportFragmentManager.beginTransaction().add(getMBinding().tailorFragmentContainer.getId(), this.mBaseVideoFragment).commitAllowingStateLoss();
        supportFragmentManager.beginTransaction().show(this.mBaseVideoFragment);
    }

    private void controllerVideoFragmentClick() {
        EditorController editorController = EditorController.INSTANCE;
        if (editorController.isPlaying()) {
            editorController.stop(4);
        } else {
            editorController.playNow(editorController.nowTime(), this.mNowStartTime + this.mVideoLimit);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void backPressed() {
        finish();
    }

    @Override // com.disney.wdpro.mstemplate.engine.interf.VideoFragmentListenerWithClick
    public boolean clickLiveWindowByOthers() {
        controllerVideoFragmentClick();
        return true;
    }

    @Override // com.disney.wdpro.mstemplate.engine.interf.VideoFragmentListenerWithClick
    public boolean clickPlayButtonByOthers() {
        controllerVideoFragmentClick();
        return true;
    }

    @Override // com.disney.wdpro.mstemplate.engine.interf.VideoFragmentListenerWithClick
    public void connectTimelineWithLiveWindow() {
        EditorController editorController = EditorController.INSTANCE;
        long j = this.mNowStartTime;
        editorController.playNow(j, this.mVideoLimit + j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void initData(Bundle bundle) {
        long videoDuration;
        String str;
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.mVideoPath = extras.getString(VIDEO_PATH);
            this.mVideoLimit = extras.getLong(VIDEO_LIMIT);
            this.mVideoType = extras.getInt(VIDEO_TYPE);
            this.mStartTrim = extras.getLong(START_TRIM);
            this.mRawRatio = extras.getFloat(RAW_RATIO);
            this.mTransformData = (TransformData) extras.getParcelable(TRANSFORM_DATA);
            this.mNowStartTime = this.mStartTrim;
        }
        if (!TextUtils.isEmpty(this.mVideoPath)) {
            MeicamTimeline meicamTimelineBuild = new MeicamTimeline.TimelineBuilder(NvsStreamingContext.getInstance(), 0).setVideoResolution(EditorEngine.getVideoEditResolution(this.mVideoPath)).build();
            if (meicamTimelineBuild == null) {
                return;
            }
            EditorController editorController = EditorController.INSTANCE;
            editorController.setNvsTimeline(meicamTimelineBuild);
            editorController.seekTimeline(this.mNowStartTime);
            if (this.mVideoType == 0) {
                videoDuration = editorController.getVideoDuration(this.mVideoPath);
                str = "video";
            } else {
                videoDuration = this.mVideoLimit;
                str = "image";
            }
            long j = videoDuration;
            this.mTailorClip = new TailorClip(this.mVideoPath, this.mVideoLimit, 0L, j);
            MeicamVideoClip meicamVideoClipAddVideoClip = meicamTimelineBuild.appendVideoTrack().addVideoClip(this.mVideoPath, 0, 0L, j);
            meicamVideoClipAddVideoClip.setVolume(0.0f);
            meicamVideoClipAddVideoClip.setType(str);
        }
        ((ActivityTailorBinding) getMBinding()).tailorTextTitle.setText(this.acpUtils.getGlimmerVideoTemplate().getVideoTemplateDragToSetAreaText());
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void initView() {
        addVideoFragment();
        getMBinding().includeBottomTitle.icBaseBack.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.TailorActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TailorActivity.m2432$r8$lambda$nVWpePVX4O7ehE6tjXn2CM9OCc(this.f$0, view);
            }
        });
        getMBinding().includeBottomTitle.textRightTitle.setVisibility(0);
        getMBinding().includeBottomTitle.textRightTitle.setText(this.acpUtils.getGlimmerVideoTemplate().getVideoTemplateConfirmButtonText());
        getMBinding().includeBottomTitle.textRightTitle.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.TailorActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TailorActivity.$r8$lambda$jzywARZ2kICeh6f6kHCvPm4Qwo4(this.f$0, view);
            }
        });
        boolean z = this.mVideoType != 0;
        if (!z) {
            getMBinding().tailorView.setVisibility(0);
            getMBinding().tailorTextLimit.setVisibility(0);
            getMBinding().tailorView.setOnScrollListener(new MultiThumbnailSequenceView2.OnScrollListener() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.TailorActivity.1
                @Override // com.disney.wdpro.mstemplate.view.MultiThumbnailSequenceView2.OnScrollListener
                public void onScrollChanged(int i, int i2) {
                    EditorController editorController = EditorController.INSTANCE;
                    long jLengthToDuration = editorController.lengthToDuration(i, ((ActivityTailorBinding) TailorActivity.this.getMBinding()).tailorView.getPixelPerMicrosecond());
                    TailorActivity.this.mNowStartTime = jLengthToDuration;
                    if (editorController.isPlaying()) {
                        return;
                    }
                    editorController.seekTimeline(jLengthToDuration);
                }

                @Override // com.disney.wdpro.mstemplate.view.MultiThumbnailSequenceView2.OnScrollListener
                public void onScrollStopped() {
                    EditorController editorController = EditorController.INSTANCE;
                    long jNowTime = editorController.nowTime();
                    if (jNowTime < TailorActivity.this.mNowStartTime || jNowTime > TailorActivity.this.mNowStartTime + TailorActivity.this.mVideoLimit) {
                        editorController.seekTimeline(TailorActivity.this.mNowStartTime);
                    }
                    editorController.playNow(editorController.nowTime() + TailorActivity.this.mVideoLimit);
                }

                @Override // com.disney.wdpro.mstemplate.view.MultiThumbnailSequenceView2.OnScrollListener
                public void onSeekingTimeline() {
                    EditorController.INSTANCE.stop();
                }
            });
            getMBinding().tailorView.setTailorClip(this.mTailorClip);
            getMBinding().tailorView.setState(1);
            getMBinding().tailorView.postDelayed(new Runnable() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.TailorActivity.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    ((ActivityTailorBinding) TailorActivity.this.getMBinding()).tailorView.seekNvsMultiThumbnailSequenceView(EditorController.INSTANCE.durationToLength(TailorActivity.this.mStartTrim, ((ActivityTailorBinding) TailorActivity.this.getMBinding()).tailorView.getPixelPerMicrosecond()));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, 200L);
        }
        if (z) {
            getMBinding().tailorView.setVisibility(8);
            getMBinding().tailorTextLimit.setVisibility(8);
        }
        getMBinding().tailorTextLimit.setText(FormatExt.INSTANCE.objectFormat2String(Float.valueOf(this.mVideoLimit / 1000000.0f)) + "s");
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle bundle) {
        JniLib0.cV(TailorActivity.class, this, bundle, 28);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    protected void onDestroy() {
        this.mBaseVideoFragment = null;
        this.mVideoPath = null;
        this.mTailorClip = null;
        this.mTransformData = null;
        super.onDestroy();
    }

    @Override // com.disney.wdpro.mstemplate.engine.interf.VideoFragmentListener
    public void onSeekingTimelinePosition(NvsTimeline nvsTimeline, long j) {
    }

    @Override // com.disney.wdpro.mstemplate.engine.interf.VideoFragmentListener
    public void playBackEOF(NvsTimeline nvsTimeline) {
        EditorController editorController = EditorController.INSTANCE;
        long j = this.mNowStartTime;
        editorController.playNow(j, this.mVideoLimit + j);
    }

    @Override // com.disney.wdpro.mstemplate.engine.interf.VideoFragmentListener
    public void playStopped(NvsTimeline nvsTimeline) {
    }

    @Override // com.disney.wdpro.mstemplate.engine.interf.VideoFragmentListener
    public void playbackTimelinePosition(NvsTimeline nvsTimeline, long j) {
        this.mState = 0;
        getMBinding().tailorView.seekToPosition(j, this.mState, this.mNowStartTime);
    }

    @Override // com.disney.wdpro.mstemplate.engine.interf.VideoFragmentListener
    public void streamingEngineStateChanged(int i) {
        if (!EditorController.INSTANCE.isPlaying()) {
            getMBinding().tailorView.setState(1);
        } else {
            this.mState = 0;
            getMBinding().tailorView.setState(this.mState);
        }
    }
}
