package com.disney.wdpro.mstemplate.ui.cutsame;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.os.Bundle;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.base.BaseActivity;
import com.disney.wdpro.mstemplate.bean.MeicamCoverData;
import com.disney.wdpro.mstemplate.bean.MeicamTimeline;
import com.disney.wdpro.mstemplate.common.Constant;
import com.disney.wdpro.mstemplate.databinding.ActivityCoverEditBinding;
import com.disney.wdpro.mstemplate.dialog.ToastDialog;
import com.disney.wdpro.mstemplate.engine.EditorController;
import com.disney.wdpro.mstemplate.engine.EditorEngine;
import com.disney.wdpro.mstemplate.engine.EngineCallbackManager;
import com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver;
import com.disney.wdpro.mstemplate.engine.util.PathUtils;
import com.disney.wdpro.mstemplate.manager.VideoTemplateManager;
import com.disney.wdpro.mstemplate.utils.ExtendedKt;
import com.disney.wdpro.mstemplate.utils.FileExt;
import com.disney.wdpro.mstemplate.utils.StorageExt;
import com.disney.wdpro.mstemplate.utils.ThreadUtils;
import com.disney.wdpro.mstemplate.view.TimelineFrameSelectView;
import com.disney.wdpro.support.acp.ACPUtils;
import com.fort.andjni.JniLib0;
import com.meicam.sdk.NvsLiveWindow;
import com.meicam.sdk.NvsLiveWindowExt;
import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.meicam.sdk.NvsVideoResolution;
import java.io.FileOutputStream;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\b\u0010\u001b\u001a\u00020\u0018H\u0014J\u0012\u0010\u001c\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001d\u001a\u00020\u0018H\u0016J\b\u0010\u001e\u001a\u00020\u0018H\u0016J\b\u0010\u001f\u001a\u00020\u0018H\u0016J\b\u0010 \u001a\u00020\u0018H\u0002J\u0018\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u0016H\u0002J\u0010\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u0016H\u0002J\u0010\u0010&\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u0016H\u0002J\u0006\u0010'\u001a\u00020\u0018J\u0006\u0010(\u001a\u00020\u0018J\u0016\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u00162\u0006\u0010+\u001a\u00020,J\u000e\u0010/\u001a\u00020\u00182\u0006\u00100\u001a\u000201J\u000e\u0010/\u001a\u00020\u00182\u0006\u00100\u001a\u000202J\b\u00109\u001a\u00020\u0018H\u0014J\u0006\u0010:\u001a\u00020\u0018J\b\u0010;\u001a\u00020\u0018H\u0014R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u00103\u001a\u0004\u0018\u0001048F¢\u0006\u0006\u001a\u0004\b5\u00106R\u0011\u00107\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006<"}, d2 = {"Lcom/disney/wdpro/mstemplate/ui/cutsame/CoverEditActivity;", "Lcom/disney/wdpro/mstemplate/base/BaseActivity;", "Lcom/disney/wdpro/mstemplate/databinding/ActivityCoverEditBinding;", "<init>", "()V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "mTimeline", "Lcom/disney/wdpro/mstemplate/bean/MeicamTimeline;", "mRealLiveWindrowSize", "Landroid/graphics/PointF;", "mCoverData", "Lcom/disney/wdpro/mstemplate/bean/MeicamCoverData;", "mTemplateId", "", "isSaveCoverEdit", "", "lastTimelinePosition", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "initData", "initView", "initListener", "backPressed", "saveCover", "grabPicture", "timeline", "coverPoint", "onScrollChanged", "point", "setCoverPoint", "saveCoverFinish", "resetTimeline", "seekTimeline", "timestamp", "seekShowMode", "", "mEngineCallbackObserver", "Lcom/disney/wdpro/mstemplate/engine/observer/EngineCallbackObserver;", "connectTimeline", "liveWindow", "Lcom/meicam/sdk/NvsLiveWindow;", "Lcom/meicam/sdk/NvsLiveWindowExt;", "videoResolution", "Lcom/meicam/sdk/NvsVideoResolution;", "getVideoResolution", "()Lcom/meicam/sdk/NvsVideoResolution;", "isPlaying", "()Z", "onPause", "stopVideo", "onDestroy", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CoverEditActivity extends BaseActivity<ActivityCoverEditBinding> {

    @Inject
    public ACPUtils acpUtils;
    private boolean isSaveCoverEdit;
    private long lastTimelinePosition;
    private MeicamCoverData mCoverData;
    private final EngineCallbackObserver mEngineCallbackObserver = new EngineCallbackObserver() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CoverEditActivity$mEngineCallbackObserver$1
        private long lastTimestamp = -1;

        @Override // com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver
        public boolean isActive() {
            return Intrinsics.areEqual(this.this$0, VideoTemplateManager.INSTANCE.currentActivity());
        }

        @Override // com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver
        public void onPlaybackTimelinePosition(NvsTimeline nvsTimeline, long timestamp) {
            if (this.lastTimestamp != timestamp) {
                this.lastTimestamp = timestamp;
            }
        }

        @Override // com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver
        public void onSeekingTimelinePosition(NvsTimeline nvsTimeline, long timestamp) {
            if (this.lastTimestamp != timestamp) {
                this.lastTimestamp = timestamp;
            }
        }
    };
    private PointF mRealLiveWindrowSize;
    private String mTemplateId;
    private MeicamTimeline mTimeline;

    /* JADX WARN: Multi-variable type inference failed */
    private final void grabPicture(MeicamTimeline timeline, long coverPoint) {
        setCoverPoint(coverPoint);
        NvsVideoResolution videoResolution = timeline.getVideoResolution();
        NvsRational nvsRational = videoResolution.imageHeight > videoResolution.imageWidth ? new NvsRational(1440, timeline.getVideoResolution().imageHeight) : new NvsRational(2560, timeline.getVideoResolution().imageWidth);
        String str = this.mTemplateId;
        if (str != null) {
            PathUtils pathUtils = PathUtils.INSTANCE;
            FileExt.delete(pathUtils.getCoverEditDir(str));
            final String coverEditPath = pathUtils.getCoverEditPath(str, coverPoint);
            final Bitmap bitmapGrabImageFromTimeline = EditorController.INSTANCE.grabImageFromTimeline(coverPoint, nvsRational);
            if (bitmapGrabImageFromTimeline != null) {
                try {
                    if (!StorageExt.canSaveBitmap$default(StorageExt.INSTANCE, bitmapGrabImageFromTimeline, Bitmap.CompressFormat.JPEG, 90, 0L, 8, null)) {
                        String string = getString(R.string.no_space_left_on_device);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        new ToastDialog(this, 0, string, 0, 0L, 26, null).show();
                        return;
                    }
                    ThreadUtils.getCachedPool().execute(new Runnable() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CoverEditActivity$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() throws IOException {
                            CoverEditActivity.grabPicture$lambda$12$lambda$11$lambda$10(coverEditPath, this, bitmapGrabImageFromTimeline);
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                    this.isSaveCoverEdit = false;
                }
            }
        }
        EditorEngine.INSTANCE.stop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void grabPicture$lambda$12$lambda$11$lambda$10(String str, CoverEditActivity coverEditActivity, Bitmap bitmap) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(str);
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            CloseableKt.closeFinally(fileOutputStream, null);
            MeicamCoverData meicamCoverData = coverEditActivity.mCoverData;
            if (meicamCoverData != null) {
                meicamCoverData.setFilePath(str);
            }
            MeicamTimeline meicamTimeline = coverEditActivity.mTimeline;
            if (meicamTimeline != null) {
                meicamTimeline.setCoverData(coverEditActivity.mCoverData);
            }
            MeicamTimeline meicamTimeline2 = coverEditActivity.mTimeline;
            if (meicamTimeline2 != null) {
                meicamTimeline2.setCoverImagePath(str);
            }
            coverEditActivity.saveCoverFinish();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileOutputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initListener$lambda$4(CoverEditActivity coverEditActivity, AppCompatImageView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        coverEditActivity.backPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initListener$lambda$5(CoverEditActivity coverEditActivity, AppCompatTextView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (coverEditActivity.isSaveCoverEdit) {
            return Unit.INSTANCE;
        }
        coverEditActivity.isSaveCoverEdit = true;
        coverEditActivity.saveCover();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$6(CoverEditActivity coverEditActivity, int i, int i2) {
        coverEditActivity.onScrollChanged(coverEditActivity.getMBinding().frameSelectView.getScrollTimeInTimeline(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3$lambda$2(CoverEditActivity coverEditActivity, MeicamCoverData meicamCoverData) {
        coverEditActivity.getMBinding().frameSelectView.smoothScrollTo(meicamCoverData.getCoverPoint());
    }

    private final void onScrollChanged(long point) {
        seekTimeline(point, 2);
        setCoverPoint(point);
    }

    private final void saveCover() {
        MeicamTimeline meicamTimeline = this.mTimeline;
        if (meicamTimeline == null) {
            this.isSaveCoverEdit = false;
        } else {
            NvsStreamingContext.getInstance().clearCachedResources(false);
            grabPicture(meicamTimeline, meicamTimeline.getCurrentPosition());
        }
    }

    private final void setCoverPoint(long point) {
        MeicamCoverData meicamCoverData = this.mCoverData;
        if (meicamCoverData != null) {
            meicamCoverData.setCoverPoint(point);
        }
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void backPressed() {
        resetTimeline();
        VideoTemplateManager.INSTANCE.finishActivity();
    }

    public final void connectTimeline(NvsLiveWindow liveWindow) {
        Intrinsics.checkNotNullParameter(liveWindow, "liveWindow");
        EditorEngine.INSTANCE.connectTimeline(this.mTimeline, liveWindow);
    }

    public final void connectTimeline(NvsLiveWindowExt liveWindow) {
        Intrinsics.checkNotNullParameter(liveWindow, "liveWindow");
        EditorEngine.INSTANCE.connectTimeline(this.mTimeline, liveWindow);
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final NvsVideoResolution getVideoResolution() {
        MeicamTimeline meicamTimeline = this.mTimeline;
        if ((meicamTimeline != null ? meicamTimeline.getVideoResolution() : null) == null) {
            EditorEngine.INSTANCE.checkVideoResolution();
        }
        MeicamTimeline meicamTimeline2 = this.mTimeline;
        if (meicamTimeline2 != null) {
            return meicamTimeline2.getVideoResolution();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void initData(Bundle savedInstanceState) {
        Intent intent = getIntent();
        if (intent != null) {
            this.mTemplateId = intent.getStringExtra(Constant.TEMPLATE_ID);
        }
        String str = this.mTemplateId;
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        EditorEngine editorEngine = EditorEngine.INSTANCE;
        this.mTimeline = editorEngine.getCurrentTimeline();
        NvsLiveWindow liveWindow = ((ActivityCoverEditBinding) getMBinding()).liveWindow;
        Intrinsics.checkNotNullExpressionValue(liveWindow, "liveWindow");
        connectTimeline(liveWindow);
        MeicamTimeline meicamTimeline = this.mTimeline;
        this.mCoverData = meicamTimeline != null ? meicamTimeline.getCoverData() : null;
        ((ActivityCoverEditBinding) getMBinding()).includeTitle.textRightTitle.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateSaveButtonText());
        this.lastTimelinePosition = editorEngine.getCurrentTimelinePosition();
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void initListener() {
        super.initListener();
        EngineCallbackManager.INSTANCE.registerCallbackObserver(this.mEngineCallbackObserver);
        ExtendedKt.clickWithTrigger$default(getMBinding().includeTitle.icBaseBack, 0L, new Function1() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CoverEditActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CoverEditActivity.initListener$lambda$4(this.f$0, (AppCompatImageView) obj);
            }
        }, 1, null);
        ExtendedKt.clickWithTrigger$default(getMBinding().includeTitle.textRightTitle, 0L, new Function1() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CoverEditActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CoverEditActivity.initListener$lambda$5(this.f$0, (AppCompatTextView) obj);
            }
        }, 1, null);
        getMBinding().frameSelectView.setTrackData(this.mTimeline);
        getMBinding().frameSelectView.setOnScrollListener(new TimelineFrameSelectView.OnScrollListener() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CoverEditActivity$$ExternalSyntheticLambda4
            @Override // com.disney.wdpro.mstemplate.view.TimelineFrameSelectView.OnScrollListener
            public final void onScrollChanged(int i, int i2) {
                CoverEditActivity.initListener$lambda$6(this.f$0, i, i2);
            }
        });
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void initView() {
        ActivityCoverEditBinding mBinding = getMBinding();
        mBinding.includeTitle.tvBaseTitle.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateMoveToSelectCoverText());
        mBinding.includeTitle.textRightTitle.setVisibility(0);
        mBinding.frameSelectView.setEnableShowStroke(true);
        final MeicamCoverData meicamCoverData = this.mCoverData;
        if (meicamCoverData == null || 0 == meicamCoverData.getCoverPoint()) {
            return;
        }
        seekTimeline(meicamCoverData.getCoverPoint(), 2);
        delayToDealOnUiThread(new Runnable() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CoverEditActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                CoverEditActivity.initView$lambda$3$lambda$2(this.f$0, meicamCoverData);
            }
        });
    }

    public final boolean isPlaying() {
        return NvsStreamingContext.getInstance().getStreamingEngineState() == 3;
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(CoverEditActivity.class, this, savedInstanceState, 27);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    protected void onDestroy() {
        EngineCallbackObserver engineCallbackObserver = this.mEngineCallbackObserver;
        if (engineCallbackObserver != null) {
            EngineCallbackManager.INSTANCE.unregisterCallbackObserver(engineCallbackObserver);
        }
        if (this.mRealLiveWindrowSize != null) {
            this.mRealLiveWindrowSize = null;
        }
        this.mTimeline = null;
        this.mCoverData = null;
        this.mTemplateId = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity
    protected void onPause() {
        super.onPause();
        stopVideo();
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onResume() {
        super.onResume();
        NvsLiveWindow liveWindow = getMBinding().liveWindow;
        Intrinsics.checkNotNullExpressionValue(liveWindow, "liveWindow");
        connectTimeline(liveWindow);
        EditorEngine.INSTANCE.seekTimeline(2);
    }

    public final void resetTimeline() {
        EditorEngine.INSTANCE.setCurrentTimeline(this.mTimeline);
        seekTimeline(this.lastTimelinePosition, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void saveCoverFinish() {
        resetTimeline();
        setResult(-1);
        VideoTemplateManager.INSTANCE.finishActivity();
    }

    public final void seekTimeline(long timestamp, int seekShowMode) {
        EditorEngine.INSTANCE.seekTimeline(this.mTimeline, timestamp, seekShowMode | 2);
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void stopVideo() {
        if (isPlaying()) {
            NvsStreamingContext.getInstance().stop(4);
        }
    }
}
