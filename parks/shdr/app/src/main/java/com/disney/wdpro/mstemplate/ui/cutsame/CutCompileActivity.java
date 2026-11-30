package com.disney.wdpro.mstemplate.ui.cutsame;

import android.annotation.SuppressLint;
import android.content.ComponentCallbacks2;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.baidu.mapapi.search.route.v2.drive.DriveRouteConstant;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.base.BaseActivity;
import com.disney.wdpro.mstemplate.bean.MeicamCoverData;
import com.disney.wdpro.mstemplate.bean.MeicamTimeline;
import com.disney.wdpro.mstemplate.bean.MeicamVideoClip;
import com.disney.wdpro.mstemplate.bean.MeicamVideoTrack;
import com.disney.wdpro.mstemplate.common.Constant;
import com.disney.wdpro.mstemplate.databinding.ActivityCutCompileBinding;
import com.disney.wdpro.mstemplate.di.VideoTemplateComponentProvider;
import com.disney.wdpro.mstemplate.dialog.PrivacyPolicyDialog;
import com.disney.wdpro.mstemplate.engine.EditorController;
import com.disney.wdpro.mstemplate.engine.EditorEngine;
import com.disney.wdpro.mstemplate.engine.EngineCallbackManager;
import com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver;
import com.disney.wdpro.mstemplate.engine.util.PathUtils;
import com.disney.wdpro.mstemplate.manager.AppConfigManager;
import com.disney.wdpro.mstemplate.manager.TemplateClipListStore;
import com.disney.wdpro.mstemplate.manager.VideoTemplateManager;
import com.disney.wdpro.mstemplate.service.VideoTemplateService;
import com.disney.wdpro.mstemplate.service.model.VideoTemplateClip;
import com.disney.wdpro.mstemplate.service.model.VideoTemplateClipModel;
import com.disney.wdpro.mstemplate.utils.ExtendedKt;
import com.disney.wdpro.mstemplate.utils.FileExt;
import com.disney.wdpro.mstemplate.utils.ImageFileUtil;
import com.disney.wdpro.mstemplate.utils.ImageViewExtKt;
import com.disney.wdpro.mstemplate.utils.TemplateAnalyticsUtils;
import com.disney.wdpro.mstemplate.utils.ThreadUtils;
import com.disney.wdpro.smed_ui.utils.HarmonyConstantsKt;
import com.disney.wdpro.support.acp.ACPUtils;
import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.meicam.sdk.NvsVideoResolution;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u000f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001ZB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103H\u0014J\u0012\u00104\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103H\u0016J\b\u00105\u001a\u000201H\u0002J\b\u00106\u001a\u000201H\u0002J\b\u00107\u001a\u000201H\u0015J\b\u00108\u001a\u000201H\u0016J\u0016\u00109\u001a\u0002012\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00060;H\u0002J&\u0010<\u001a\u00020=2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00060;2\u0006\u0010>\u001a\u00020\u00062\u0006\u0010?\u001a\u00020\tH\u0002J6\u0010@\u001a\u0002012\u0006\u0010A\u001a\u00020B2\u0006\u0010>\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u00192\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00060;2\u0006\u0010D\u001a\u00020\u0006H\u0002J.\u0010E\u001a\u0002012\u0006\u0010>\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u00192\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00060;2\u0006\u0010D\u001a\u00020\u0006H\u0002J\b\u0010F\u001a\u000201H\u0002J\b\u0010G\u001a\u000201H\u0002J\b\u0010H\u001a\u000201H\u0002J\b\u0010I\u001a\u000201H\u0002J\u0010\u0010J\u001a\u00020\u00022\u0006\u0010K\u001a\u00020LH\u0002J\u0010\u0010M\u001a\u0002012\u0006\u0010N\u001a\u00020\u0019H\u0002J\u0010\u0010O\u001a\u0002012\u0006\u0010P\u001a\u00020\tH\u0003J\b\u0010Q\u001a\u000201H\u0017J\b\u0010R\u001a\u000201H\u0002J\b\u0010S\u001a\u000201H\u0016J\b\u0010T\u001a\u000201H\u0016J\u0018\u0010U\u001a\u0002012\u0006\u0010V\u001a\u00020\u000f2\u0006\u0010W\u001a\u00020\u0006H\u0002J\b\u0010X\u001a\u000201H\u0002J\b\u0010Y\u001a\u000201H\u0014R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010$\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001e\u0010*\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u0006["}, d2 = {"Lcom/disney/wdpro/mstemplate/ui/cutsame/CutCompileActivity;", "Lcom/disney/wdpro/mstemplate/base/BaseActivity;", "Lcom/disney/wdpro/mstemplate/databinding/ActivityCutCompileBinding;", "<init>", "()V", "mCompilePath", "", "mTemplateId", "mCompileResolution", "", "mBeforeChangeVideoPoint", "Landroid/graphics/Point;", "mEngineObserver", "Lcom/disney/wdpro/mstemplate/engine/observer/EngineCallbackObserver;", "mCompileTimeline", "Lcom/disney/wdpro/mstemplate/bean/MeicamTimeline;", "viewModel", "Lcom/disney/wdpro/mstemplate/ui/cutsame/CutCompileModel;", "getViewModel", "()Lcom/disney/wdpro/mstemplate/ui/cutsame/CutCompileModel;", "viewModel$delegate", "Lkotlin/Lazy;", "verifyJob", "Lkotlinx/coroutines/Job;", "isCompileVideoSuccess", "", "isSaveVideoSuccess", "isVerifyFailed", "mCheckCompileImageStatus", "Lcom/disney/wdpro/mstemplate/ui/cutsame/CutCompileActivity$CheckCompileImageStatus;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "videoTemplateService", "Lcom/disney/wdpro/mstemplate/service/VideoTemplateService;", "getVideoTemplateService", "()Lcom/disney/wdpro/mstemplate/service/VideoTemplateService;", "setVideoTemplateService", "(Lcom/disney/wdpro/mstemplate/service/VideoTemplateService;)V", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/AnalyticsHelper;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initData", "startFrameInterval", "saveCompileVideo", "onResume", "initObserve", "verifyImages", "savedPaths", "", "getRequestBody", "Lcom/disney/wdpro/mstemplate/service/model/VideoTemplateClipModel;", HarmonyConstantsKt.REALLY_SESSION, "lastCount", "onVerifyFilesEvent", "event", "Lcom/disney/wdpro/mstemplate/service/VideoTemplateService$VideoTemplateClipResponseEvent;", "isLast", "videoMD5", "verifyFromServer", "verifyFailed", "onCompileIdle", "onCompileSuccess", "onCompileFiled", "updateCompileDescriptionMarginTop", "marginDp", "", "compileTimeLine", "isHardwareEncoder", "setCenterProgress", CmcdData.Factory.OBJECT_TYPE_INIT_SEGMENT, "initView", "resetAllStatus", "backPressed", "initListener", "checkCreateCompileTimeline", "mTimeline", "coverPath", "cancelCompile", "onDestroy", "CheckCompileImageStatus", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CutCompileActivity extends BaseActivity<ActivityCutCompileBinding> {

    @Inject
    public ACPUtils acpUtils;

    @Inject
    public AnalyticsHelper analyticsHelper;
    private boolean isCompileVideoSuccess;
    private boolean isSaveVideoSuccess;
    private boolean isVerifyFailed;
    private Point mBeforeChangeVideoPoint;
    private String mCompilePath;
    private int mCompileResolution;
    private MeicamTimeline mCompileTimeline;
    private EngineCallbackObserver mEngineObserver;
    private Job verifyJob;

    @Inject
    public VideoTemplateService videoTemplateService;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;
    private String mTemplateId = "";
    private CheckCompileImageStatus mCheckCompileImageStatus = CheckCompileImageStatus.NONE;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/mstemplate/ui/cutsame/CutCompileActivity$CheckCompileImageStatus;", "", UIProperty.action_value, "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "NONE", "READY", "EXTRACT_IMAGE_FAILED", "START", DriveRouteConstant.ErrorMsg.SUCCESS, "FAILED", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    enum CheckCompileImageStatus {
        NONE(0),
        READY(1),
        EXTRACT_IMAGE_FAILED(2),
        START(3),
        SUCCESS(4),
        FAILED(5);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int value;

        CheckCompileImageStatus(int i) {
            this.value = i;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$initData$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0016J4\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\nH\u0016R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0012"}, d2 = {"com/disney/wdpro/mstemplate/ui/cutsame/CutCompileActivity$initData$2", "Lcom/disney/wdpro/mstemplate/engine/observer/EngineCallbackObserver;", "isActive", "", "()Z", "onCompileProgress", "", "nvsTimeline", "Lcom/meicam/sdk/NvsTimeline;", NotificationCompat.CATEGORY_PROGRESS, "", "onCompileCompleted3", "timeline", "isHardwareEncoder", "errorType", "stringInfo", "", "flags", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AnonymousClass2 extends EngineCallbackObserver {
        final /* synthetic */ float $compileVideoProgressRatio;

        AnonymousClass2(float f) {
            this.$compileVideoProgressRatio = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCompileCompleted3$lambda$2(CutCompileActivity cutCompileActivity) {
            cutCompileActivity.getViewModel().updateCompileStatus(CutCompileModel.CompileStatus.IDLE, cutCompileActivity.getAnalyticsHelper());
            cutCompileActivity.compileTimeLine(false);
        }

        @Override // com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver
        public boolean isActive() {
            return Intrinsics.areEqual(CutCompileActivity.this, VideoTemplateManager.INSTANCE.currentActivity());
        }

        @Override // com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver
        public void onCompileCompleted3(NvsTimeline timeline, boolean isHardwareEncoder, int errorType, String stringInfo, int flags) {
            if (errorType == 0) {
                if (timeline != null) {
                    CutCompileActivity cutCompileActivity = CutCompileActivity.this;
                    cutCompileActivity.isCompileVideoSuccess = true;
                    cutCompileActivity.startFrameInterval();
                }
                Point point = CutCompileActivity.this.mBeforeChangeVideoPoint;
                if (point != null) {
                    EditorController.INSTANCE.changeVideoSize(point.x, point.y);
                    return;
                }
                return;
            }
            if (errorType != 1) {
                if (errorType == 2 || errorType == 3 || errorType == 4) {
                    if (!isHardwareEncoder) {
                        CutCompileActivity.this.isCompileVideoSuccess = false;
                        CutCompileActivity.this.getViewModel().updateCompileStatus(CutCompileModel.CompileStatus.FAILED, CutCompileActivity.this.getAnalyticsHelper());
                        return;
                    } else {
                        ConstraintLayout root = CutCompileActivity.access$getMBinding(CutCompileActivity.this).getRoot();
                        final CutCompileActivity cutCompileActivity2 = CutCompileActivity.this;
                        root.post(new Runnable() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$initData$2$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                CutCompileActivity.AnonymousClass2.onCompileCompleted3$lambda$2(cutCompileActivity2);
                            }
                        });
                        return;
                    }
                }
                if (errorType != 5) {
                    CutCompileActivity.this.isCompileVideoSuccess = false;
                    CutCompileActivity.this.getViewModel().updateCompileStatus(CutCompileModel.CompileStatus.FAILED, CutCompileActivity.this.getAnalyticsHelper());
                    return;
                }
            }
            CutCompileActivity.this.isCompileVideoSuccess = false;
            CutCompileActivity.this.getViewModel().updateCompileStatus(CutCompileModel.CompileStatus.FAILED, CutCompileActivity.this.getAnalyticsHelper());
        }

        @Override // com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver
        public void onCompileProgress(NvsTimeline nvsTimeline, int progress) {
            CutCompileActivity.this.setCenterProgress((int) (progress * this.$compileVideoProgressRatio));
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$initObserve$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$initObserve$1", f = "CutCompileActivity.kt", l = {259}, m = "invokeSuspend")
    static final class C03771 extends SuspendLambda implements Function2 {
        int label;

        C03771(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CutCompileActivity.this.new C03771(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03771) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow frameResult = CutCompileActivity.this.getViewModel().getFrameResult();
                final CutCompileActivity cutCompileActivity = CutCompileActivity.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity.initObserve.1.1
                    /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context, com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity] */
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Result result, Continuation continuation) {
                        if (result != null) {
                            Object objM3353unboximpl = result.m3353unboximpl();
                            CutCompileActivity cutCompileActivity2 = cutCompileActivity;
                            if (Result.m3351isSuccessimpl(objM3353unboximpl)) {
                                cutCompileActivity2.mCheckCompileImageStatus = CheckCompileImageStatus.READY;
                                cutCompileActivity2.verifyImages((List) objM3353unboximpl);
                            }
                            ?? r3 = cutCompileActivity;
                            Throwable thM3348exceptionOrNullimpl = Result.m3348exceptionOrNullimpl(objM3353unboximpl);
                            if (thM3348exceptionOrNullimpl != null) {
                                ((CutCompileActivity) r3).mCheckCompileImageStatus = CheckCompileImageStatus.EXTRACT_IMAGE_FAILED;
                                EditorController editorController = EditorController.INSTANCE;
                                if (!editorController.isCompilingPaused()) {
                                    editorController.pauseCompiling();
                                }
                                ((CutCompileActivity) r3).isSaveVideoSuccess = false;
                                ((CutCompileActivity) r3).isCompileVideoSuccess = false;
                                r3.getViewModel().updateCompileStatus(CutCompileModel.CompileStatus.FAILED, r3.getAnalyticsHelper());
                                if (Intrinsics.areEqual(r3.getString(R.string.no_space_left_on_device), thM3348exceptionOrNullimpl.getMessage())) {
                                    CutCompileActivity.access$getMBinding(r3).textCompileDescription.setText(r3.getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateExportMemoryFailPromptText());
                                }
                            }
                            Result.m3345boximpl(objM3353unboximpl);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (frameResult.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$initObserve$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$initObserve$2", f = "CutCompileActivity.kt", l = {280}, m = "invokeSuspend")
    static final class C03782 extends SuspendLambda implements Function2 {
        int label;

        C03782(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CutCompileActivity.this.new C03782(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03782) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow compileStatus = CutCompileActivity.this.getViewModel().getCompileStatus();
                final CutCompileActivity cutCompileActivity = CutCompileActivity.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity.initObserve.2.1

                    /* JADX INFO: renamed from: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$initObserve$2$1$WhenMappings */
                    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[CutCompileModel.CompileStatus.values().length];
                            try {
                                iArr[CutCompileModel.CompileStatus.IDLE.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[CutCompileModel.CompileStatus.SUCCESS.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            try {
                                iArr[CutCompileModel.CompileStatus.FAILED.ordinal()] = 3;
                            } catch (NoSuchFieldError unused3) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(CutCompileModel.CompileStatus compileStatus2, Continuation continuation) {
                        int i2 = WhenMappings.$EnumSwitchMapping$0[compileStatus2.ordinal()];
                        if (i2 == 1) {
                            cutCompileActivity.onCompileIdle();
                        } else if (i2 == 2) {
                            cutCompileActivity.onCompileSuccess();
                        } else if (i2 != 3) {
                            cutCompileActivity.onCompileIdle();
                        } else {
                            cutCompileActivity.onCompileFiled();
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (compileStatus.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$verifyFromServer$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$verifyFromServer$1", f = "CutCompileActivity.kt", l = {419}, m = "invokeSuspend")
    static final class C03801 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isLast;
        final /* synthetic */ String $requestId;
        final /* synthetic */ List<String> $savedPaths;
        final /* synthetic */ String $videoMD5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03801(String str, boolean z, List<String> list, String str2, Continuation continuation) {
            super(2, continuation);
            this.$requestId = str;
            this.$isLast = z;
            this.$savedPaths = list;
            this.$videoMD5 = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CutCompileActivity.this.new C03801(this.$requestId, this.$isLast, this.$savedPaths, this.$videoMD5, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03801) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                CutCompileActivity$verifyFromServer$1$event$1 cutCompileActivity$verifyFromServer$1$event$1 = new CutCompileActivity$verifyFromServer$1$event$1(CutCompileActivity.this, this.$requestId, this.$savedPaths, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, cutCompileActivity$verifyFromServer$1$event$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CutCompileActivity.this.onVerifyFilesEvent((VideoTemplateService.VideoTemplateClipResponseEvent) obj, this.$requestId, this.$isLast, this.$savedPaths, this.$videoMD5);
            return Unit.INSTANCE;
        }
    }

    public CutCompileActivity() {
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(CutCompileModel.class), new Function0() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final ViewModelStore mo3339invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final ViewModelProvider.Factory mo3339invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final CreationExtras mo3339invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                return (function1 == null || (creationExtras = (CreationExtras) function1.mo3339invoke()) == null) ? this.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
    }

    public static final /* synthetic */ ActivityCutCompileBinding access$getMBinding(CutCompileActivity cutCompileActivity) {
        return cutCompileActivity.getMBinding();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void cancelCompile() {
        AppCompatTextView textCompileSuccessRetry = ((ActivityCutCompileBinding) getMBinding()).textCompileSuccessRetry;
        Intrinsics.checkNotNullExpressionValue(textCompileSuccessRetry, "textCompileSuccessRetry");
        if (textCompileSuccessRetry.getVisibility() == 0 && (Intrinsics.areEqual(((ActivityCutCompileBinding) getMBinding()).textCompileSuccessRetry.getText(), getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateCompleteButtonText()) || Intrinsics.areEqual(((ActivityCutCompileBinding) getMBinding()).textCompileSuccessRetry.getText(), getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateBackToEditButtonText()))) {
            resetAllStatus();
            VideoTemplateManager.INSTANCE.finishAllActivity();
        } else {
            EditorController.INSTANCE.pauseCompiling();
            new PrivacyPolicyDialog(this, 0, 2, new PrivacyPolicyDialog.OnPrivacyClickListener() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity.cancelCompile.1
                @Override // com.disney.wdpro.mstemplate.dialog.PrivacyPolicyDialog.OnPrivacyClickListener
                public void onButtonClick(boolean isAgree) {
                    if (isAgree) {
                        if (CutCompileActivity.this.mCheckCompileImageStatus == CheckCompileImageStatus.FAILED || CutCompileActivity.this.isCompileVideoSuccess) {
                            return;
                        }
                        EditorController.INSTANCE.resumeCompiling();
                        return;
                    }
                    FileExt.delete(CutCompileActivity.this.mCompilePath);
                    FileExt.delete(PathUtils.INSTANCE.getCompileCache(CutCompileActivity.this.mTemplateId));
                    CutCompileActivity.this.resetAllStatus();
                    CutCompileActivity.this.finish();
                }

                @Override // com.disney.wdpro.mstemplate.dialog.PrivacyPolicyDialog.OnPrivacyClickListener
                public void pageJumpToWeb(String clickTextContent) {
                    Intrinsics.checkNotNullParameter(clickTextContent, "clickTextContent");
                }
            }, 2, null).show();
        }
    }

    private final void checkCreateCompileTimeline(MeicamTimeline mTimeline, String coverPath) {
        MeicamVideoClip videoClip;
        NvsVideoResolution nvsVideoResolution = new NvsVideoResolution();
        NvsRational videoFps = mTimeline.getVideoFps();
        Intrinsics.checkNotNullExpressionValue(videoFps, "getVideoFps(...)");
        NvsVideoResolution videoResolution = mTimeline.getVideoResolution();
        Intrinsics.checkNotNullExpressionValue(videoResolution, "getVideoResolution(...)");
        nvsVideoResolution.imagePAR = new NvsRational(1, 1);
        nvsVideoResolution.imageHeight = videoResolution.imageHeight;
        nvsVideoResolution.imageWidth = videoResolution.imageWidth;
        MeicamTimeline meicamTimeline = this.mCompileTimeline;
        if (meicamTimeline == null) {
            MeicamTimeline meicamTimelineBuild = new MeicamTimeline.TimelineBuilder(NvsStreamingContext.getInstance(), 0).setVideoResolution(nvsVideoResolution).setNvsRational(new NvsRational(videoFps.num, videoFps.den)).build();
            this.mCompileTimeline = meicamTimelineBuild;
            MeicamVideoTrack meicamVideoTrackAppendVideoTrack = meicamTimelineBuild != null ? meicamTimelineBuild.appendVideoTrack() : null;
            videoClip = meicamVideoTrackAppendVideoTrack != null ? meicamVideoTrackAppendVideoTrack.addVideoClip(coverPath, 0L, 0L, AppConfigManager.COMPILE_VIDEO_DEFAULT_COVER_TRIM_OUT) : null;
            if (videoClip != null) {
                videoClip.setImageMotionMode(0);
            }
            if (videoClip != null) {
                videoClip.setImageMotionAnimationEnabled(false);
            }
            long duration = mTimeline.getDuration();
            if (meicamVideoTrackAppendVideoTrack != null) {
                meicamVideoTrackAppendVideoTrack.addTimelineClip(mTimeline, 0L, duration);
            }
        } else {
            MeicamVideoTrack videoTrack = meicamTimeline != null ? meicamTimeline.getVideoTrack(0) : null;
            videoClip = videoTrack != null ? videoTrack.getVideoClip(0) : null;
            if (videoClip != null && !TextUtils.equals(mTimeline.getCoverImagePath(), videoClip.getFilePath())) {
                String filePath = videoClip.getFilePath();
                videoClip.changeFilePath(mTimeline.getCoverImagePath());
                FileExt.delete(filePath);
            }
        }
        compileTimeLine(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void compileTimeLine(boolean isHardwareEncoder) {
        if (!isHardwareEncoder) {
            FileExt.delete(PathUtils.INSTANCE.getCompileCache(this.mTemplateId));
            FileExt.delete(this.mCompilePath);
        }
        if (this.mCompileTimeline == null) {
            getViewModel().updateCompileStatus(CutCompileModel.CompileStatus.FAILED, getAnalyticsHelper());
            return;
        }
        ActivityCutCompileBinding activityCutCompileBinding = (ActivityCutCompileBinding) getMBinding();
        activityCutCompileBinding.imgCloseIcon.setImageResource(R.drawable.ic_cut_compile_close);
        int i = 0;
        activityCutCompileBinding.progressImage.setProgress(0);
        activityCutCompileBinding.tvProgressText.setText(getString(R.string.progress_0));
        activityCutCompileBinding.bgCompileCover.setVisibility(0);
        activityCutCompileBinding.textCompileTitle.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateInExportingText());
        activityCutCompileBinding.textCompileDescription.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateInExportingPromptText());
        activityCutCompileBinding.textCompileSuccessRetry.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateCompleteButtonText());
        activityCutCompileBinding.textCompileSuccessRetry.setVisibility(8);
        PathUtils pathUtils = PathUtils.INSTANCE;
        String videoSavePathNewQ = pathUtils.getVideoSavePathNewQ(pathUtils.getVideoSaveName(this.mTemplateId));
        this.mCompilePath = videoSavePathNewQ;
        if (videoSavePathNewQ == null || StringsKt.isBlank(videoSavePathNewQ)) {
            getViewModel().updateCompileStatus(CutCompileModel.CompileStatus.FAILED, getAnalyticsHelper());
            return;
        }
        Hashtable<String, Object> hashtable = new Hashtable<>();
        hashtable.put(NvsStreamingContext.COMPILE_VIDEO_ENABLE_BREAKPOINT_CONTINUATION, Boolean.TRUE);
        hashtable.put(NvsStreamingContext.COMPILE_VIDEO_CACHE_FILE_PATH, pathUtils.getCompileCache(this.mTemplateId));
        hashtable.put(NvsStreamingContext.COMPILE_VIDEO_CACHE_FILE_DURATION, 10000000);
        hashtable.put(NvsStreamingContext.COMPILE_FPS, new NvsRational(AppConfigManager.INSTANCE.getCompileVideoCompileFps(), 1));
        if (!isHardwareEncoder) {
            hashtable.put("bitrate", 3000000);
        }
        int i2 = this.mCompileResolution;
        if (i2 == 0) {
            i = FacialPassConstants.AngleDegree.DEGREE_360;
        } else if (i2 == 1) {
            i = FacialPassConstants.PREVIEW_HEIGHT;
        } else if (i2 == 2) {
            i = 720;
        } else if (i2 == 3) {
            i = 1080;
        } else if (i2 == 256) {
            i = 576;
        }
        EditorController editorController = EditorController.INSTANCE;
        int customHeight = editorController.getCustomHeight(i);
        MeicamTimeline meicamTimeline = this.mCompileTimeline;
        if (meicamTimeline == null) {
            getViewModel().updateCompileStatus(CutCompileModel.CompileStatus.FAILED, getAnalyticsHelper());
        } else {
            if (editorController.compileTimeLineCustom(meicamTimeline, this.mCompilePath, customHeight, hashtable, isHardwareEncoder)) {
                return;
            }
            getViewModel().updateCompileStatus(CutCompileModel.CompileStatus.FAILED, getAnalyticsHelper());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VideoTemplateClipModel getRequestBody(List<String> savedPaths, String requestId, int lastCount) {
        VideoTemplateClipModel videoTemplateClipModel = new VideoTemplateClipModel(null, null, 3, null);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = savedPaths.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            VideoTemplateClip videoTemplateClip = ImageFileUtil.INSTANCE.parse((String) it.next(), i + lastCount);
            if (videoTemplateClip != null) {
                videoTemplateClipModel.setVideoRequestId(requestId);
                arrayList.add(videoTemplateClip);
            }
            i = i2;
        }
        videoTemplateClipModel.setClips(arrayList);
        return videoTemplateClipModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CutCompileModel getViewModel() {
        return (CutCompileModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initListener$lambda$21$lambda$20$lambda$19(final String str, MeicamTimeline meicamTimeline, final CutCompileActivity cutCompileActivity, Bitmap bitmap) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(str);
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            CloseableKt.closeFinally(fileOutputStream, null);
            MeicamCoverData coverData = meicamTimeline.getCoverData();
            FileExt.delete(coverData != null ? coverData.getFilePath() : null);
            MeicamCoverData coverData2 = meicamTimeline.getCoverData();
            if (coverData2 != null) {
                coverData2.setFilePath(str);
            }
            meicamTimeline.setCoverData(meicamTimeline.getCoverData());
            meicamTimeline.setCoverImagePath(str);
            cutCompileActivity.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    CutCompileActivity.initListener$lambda$21$lambda$20$lambda$19$lambda$18(this.f$0, str);
                }
            });
            if (!StringsKt.isBlank(str) && new File(str).exists()) {
                cutCompileActivity.checkCreateCompileTimeline(meicamTimeline, str);
                return;
            }
            cutCompileActivity.isCompileVideoSuccess = false;
            cutCompileActivity.isSaveVideoSuccess = false;
            cutCompileActivity.getViewModel().updateCompileStatus(CutCompileModel.CompileStatus.FAILED, cutCompileActivity.getAnalyticsHelper());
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
    public static final void initListener$lambda$21$lambda$20$lambda$19$lambda$18(CutCompileActivity cutCompileActivity, String str) {
        AppCompatImageView imgCompileCover = cutCompileActivity.getMBinding().imgCompileCover;
        Intrinsics.checkNotNullExpressionValue(imgCompileCover, "imgCompileCover");
        ImageViewExtKt.loadImage$default((ImageView) imgCompileCover, str, false, 0, 0, 14, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$12(CutCompileActivity cutCompileActivity, AppCompatImageView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        cutCompileActivity.backPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$13(CutCompileActivity cutCompileActivity, AppCompatTextView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        CharSequence text = ((ActivityCutCompileBinding) cutCompileActivity.getMBinding()).textCompileSuccessRetry.getText();
        if (Intrinsics.areEqual(text, cutCompileActivity.getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateCompleteButtonText())) {
            TemplateAnalyticsUtils templateAnalyticsUtils = TemplateAnalyticsUtils.INSTANCE;
            templateAnalyticsUtils.trackWithCTAClick(cutCompileActivity.getAnalyticsHelper(), templateAnalyticsUtils.withCTAName(templateAnalyticsUtils.createTemplateExportingMap("export_success", Constant.INSTANCE.getTemplateName()), "finish"));
            cutCompileActivity.resetAllStatus();
            VideoTemplateManager.INSTANCE.finishAllActivity();
        } else if (Intrinsics.areEqual(text, cutCompileActivity.getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateBackToEditButtonText())) {
            TemplateAnalyticsUtils templateAnalyticsUtils2 = TemplateAnalyticsUtils.INSTANCE;
            templateAnalyticsUtils2.trackWithCTAClick(cutCompileActivity.getAnalyticsHelper(), templateAnalyticsUtils2.withCTAName(templateAnalyticsUtils2.createTemplateExportingMap("export_failed", Constant.INSTANCE.getTemplateName()), "redo"));
            FileExt.delete(cutCompileActivity.mCompilePath);
            PathUtils pathUtils = PathUtils.INSTANCE;
            FileExt.delete(pathUtils.getCompileCache(cutCompileActivity.mTemplateId));
            FileExt.delete(pathUtils.getCompileVideoFrameIntervalMkdirs(cutCompileActivity.mTemplateId));
            cutCompileActivity.resetAllStatus();
            cutCompileActivity.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onCompileFiled() {
        this.isSaveVideoSuccess = false;
        PathUtils pathUtils = PathUtils.INSTANCE;
        FileExt.delete(pathUtils.getCompileCache(this.mTemplateId));
        FileExt.delete(pathUtils.getCompileVideoFrameIntervalMkdirs(this.mTemplateId));
        FileExt.delete(this.mCompilePath);
        ActivityCutCompileBinding activityCutCompileBinding = (ActivityCutCompileBinding) getMBinding();
        activityCutCompileBinding.imgCompileCover.setBackgroundDrawable(null);
        activityCutCompileBinding.imgCloseIcon.setVisibility(0);
        activityCutCompileBinding.imgCloseIcon.setImageResource(R.drawable.ic_base_back);
        activityCutCompileBinding.textCompileTitle.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateExportFailText());
        activityCutCompileBinding.textCompileTitle.setTextColor(ResourcesCompat.getColor(getResources(), R.color.color_E8E8EC, null));
        activityCutCompileBinding.textCompileDescription.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateExportFailPromptText());
        activityCutCompileBinding.textCompileDescription.setTextColor(ResourcesCompat.getColor(getResources(), R.color.color_E8E8EC, null));
        updateCompileDescriptionMarginTop(getResources().getDimension(R.dimen.dimen_12dp));
        activityCutCompileBinding.progressImage.setProgress(0);
        activityCutCompileBinding.tvProgressText.setText(getString(R.string.progress_0));
        activityCutCompileBinding.tvProgressText.setVisibility(8);
        activityCutCompileBinding.textCompileSuccessRetry.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateBackToEditButtonText());
        activityCutCompileBinding.textCompileSuccessRetry.setVisibility(0);
        activityCutCompileBinding.bgCompileLoadingTopImg.setVisibility(8);
        activityCutCompileBinding.bgCompileTitleDes.setVisibility(8);
        activityCutCompileBinding.bgCompileCover.setBackgroundResource(R.color.color_66000000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onCompileIdle() {
        this.isSaveVideoSuccess = false;
        this.mCheckCompileImageStatus = CheckCompileImageStatus.NONE;
        this.isCompileVideoSuccess = false;
        ActivityCutCompileBinding activityCutCompileBinding = (ActivityCutCompileBinding) getMBinding();
        activityCutCompileBinding.bgCompileLoadingTopImg.setVisibility(8);
        activityCutCompileBinding.imgCloseIcon.setVisibility(0);
        activityCutCompileBinding.imgCloseIcon.setImageResource(R.drawable.ic_cut_compile_close);
        activityCutCompileBinding.bgCompileTitleDes.setVisibility(8);
        activityCutCompileBinding.textCompileTitle.setVisibility(0);
        activityCutCompileBinding.textCompileTitle.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateInExportingText());
        activityCutCompileBinding.textCompileDescription.setVisibility(0);
        activityCutCompileBinding.textCompileDescription.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateInExportingPromptText());
        activityCutCompileBinding.progressImage.setVisibility(0);
        activityCutCompileBinding.progressImage.setProgress(0);
        activityCutCompileBinding.bgCompileCover.setVisibility(0);
        activityCutCompileBinding.tvProgressText.setVisibility(0);
        activityCutCompileBinding.tvProgressText.setText(getString(R.string.progress_0));
        activityCutCompileBinding.textCompileSuccessRetry.setVisibility(8);
        activityCutCompileBinding.textCompileSuccessRetry.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateCompleteButtonText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onCompileSuccess() {
        PathUtils pathUtils = PathUtils.INSTANCE;
        FileExt.delete(pathUtils.getCompileCache(this.mTemplateId));
        FileExt.delete(pathUtils.getCoverEditDir(this.mTemplateId));
        FileExt.delete(pathUtils.getCompileVideoFrameIntervalMkdirs(this.mTemplateId));
        ActivityCutCompileBinding activityCutCompileBinding = (ActivityCutCompileBinding) getMBinding();
        activityCutCompileBinding.progressImage.setProgress(0);
        activityCutCompileBinding.progressImage.setVisibility(4);
        activityCutCompileBinding.imgCloseIcon.setVisibility(0);
        activityCutCompileBinding.imgCompileCover.setBackgroundResource(R.drawable.bg_shape_compile_cover);
        activityCutCompileBinding.imgCloseIcon.setImageResource(R.drawable.ic_base_back);
        activityCutCompileBinding.tvProgressText.setText(getString(R.string.progress_0));
        activityCutCompileBinding.tvProgressText.setVisibility(8);
        activityCutCompileBinding.textCompileSuccessRetry.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateCompleteButtonText());
        activityCutCompileBinding.textCompileSuccessRetry.setVisibility(0);
        activityCutCompileBinding.textCompileTitle.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateExportSuccessText());
        activityCutCompileBinding.textCompileTitle.setTextColor(ResourcesCompat.getColor(getResources(), R.color.white, null));
        activityCutCompileBinding.textCompileDescription.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateExportSuccessPromptText());
        updateCompileDescriptionMarginTop(getResources().getDimension(R.dimen.dimen_8dp));
        activityCutCompileBinding.textCompileDescription.setTextColor(ResourcesCompat.getColor(getResources(), R.color.white, null));
        activityCutCompileBinding.bgCompileLoadingTopImg.setVisibility(0);
        activityCutCompileBinding.bgCompileTitleDes.setVisibility(0);
        this.isSaveVideoSuccess = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat onCreate$lambda$0(View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        v.setPadding(insets2.left, 0, insets2.right, insets2.bottom);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onResume$lambda$3(CutCompileActivity cutCompileActivity) {
        cutCompileActivity.getViewModel().saveCompileVideoFrameIntervalSecPhoto(cutCompileActivity.mTemplateId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008d, code lost:
    
        if ((r5 != null ? r5.getData() : null) == null) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onVerifyFilesEvent(com.disney.wdpro.mstemplate.service.VideoTemplateService.VideoTemplateClipResponseEvent r4, java.lang.String r5, boolean r6, java.util.List<java.lang.String> r7, java.lang.String r8) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity.onVerifyFilesEvent(com.disney.wdpro.mstemplate.service.VideoTemplateService$VideoTemplateClipResponseEvent, java.lang.String, boolean, java.util.List, java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetAllStatus() {
        this.mCheckCompileImageStatus = CheckCompileImageStatus.NONE;
        this.isCompileVideoSuccess = false;
    }

    private final void saveCompileVideo() {
        getMBinding().progressImage.setProgress(100);
        PathUtils.INSTANCE.scanInnerFile(this.mCompilePath, new PathUtils.OnScanCallBack() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity.saveCompileVideo.1
            @Override // com.disney.wdpro.mstemplate.engine.util.PathUtils.OnScanCallBack
            public void onFail() {
                CutCompileActivity.this.getViewModel().updateCompileStatus(CutCompileModel.CompileStatus.FAILED, CutCompileActivity.this.getAnalyticsHelper());
            }

            @Override // com.disney.wdpro.mstemplate.engine.util.PathUtils.OnScanCallBack
            public void onSuccess(String filePath) {
                CutCompileActivity.this.getViewModel().updateCompileStatus(CutCompileModel.CompileStatus.SUCCESS, CutCompileActivity.this.getAnalyticsHelper());
            }
        });
        EditorController.INSTANCE.clearCompileConfigurations();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetTextI18n"})
    public final void setCenterProgress(int i) {
        getMBinding().tvProgressText.setText(i + "%");
        getMBinding().progressImage.setProgress(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startFrameInterval() {
        if (this.mCheckCompileImageStatus == CheckCompileImageStatus.SUCCESS) {
            TemplateAnalyticsUtils templateAnalyticsUtils = TemplateAnalyticsUtils.INSTANCE;
            templateAnalyticsUtils.trackWithPageView(getAnalyticsHelper(), templateAnalyticsUtils.createTemplateExportingMap("export_success", Constant.INSTANCE.getTemplateName()));
            saveCompileVideo();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ActivityCutCompileBinding updateCompileDescriptionMarginTop(float marginDp) {
        ActivityCutCompileBinding activityCutCompileBinding = (ActivityCutCompileBinding) getMBinding();
        activityCutCompileBinding.progressImage.setProgress(0);
        activityCutCompileBinding.progressImage.setVisibility(4);
        activityCutCompileBinding.tvProgressText.setText(getString(R.string.progress_0));
        activityCutCompileBinding.tvProgressText.setVisibility(8);
        activityCutCompileBinding.textCompileSuccessRetry.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateCompleteButtonText());
        activityCutCompileBinding.textCompileSuccessRetry.setVisibility(0);
        activityCutCompileBinding.bgCompileLoadingTopImg.setVisibility(8);
        activityCutCompileBinding.bgCompileTitleDes.setVisibility(8);
        activityCutCompileBinding.bgCompileCover.setVisibility(8);
        activityCutCompileBinding.bgCompileCover.setBackgroundResource(R.color.color_66000000);
        return activityCutCompileBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void verifyFailed() {
        TemplateAnalyticsUtils templateAnalyticsUtils = TemplateAnalyticsUtils.INSTANCE;
        templateAnalyticsUtils.trackWithPageView(getAnalyticsHelper(), templateAnalyticsUtils.createTemplateExportingMap("export_failed", Constant.INSTANCE.getTemplateName()));
        EditorController editorController = EditorController.INSTANCE;
        if (!editorController.isCompilingPaused()) {
            editorController.pauseCompiling();
        }
        getViewModel().updateCompileStatus(CutCompileModel.CompileStatus.FAILED, getAnalyticsHelper());
    }

    private final void verifyFromServer(String requestId, boolean isLast, List<String> savedPaths, String videoMD5) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C03801(requestId, isLast, savedPaths, videoMD5, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void verifyImages(List<String> savedPaths) {
        if (savedPaths.isEmpty()) {
            return;
        }
        String videoTemplateContentCheckMaxCount = getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateContentCheckMaxCount();
        Integer numValueOf = videoTemplateContentCheckMaxCount != null ? Integer.valueOf(Integer.parseInt(videoTemplateContentCheckMaxCount)) : null;
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            Job job = this.verifyJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, null, 1, null);
            }
            this.verifyJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new CutCompileActivity$verifyImages$1$1(savedPaths, iIntValue, numValueOf, this, null), 3, null);
        }
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void backPressed() {
        cancelCompile();
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final AnalyticsHelper getAnalyticsHelper() {
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        if (analyticsHelper != null) {
            return analyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        return null;
    }

    public final VideoTemplateService getVideoTemplateService() {
        VideoTemplateService videoTemplateService = this.videoTemplateService;
        if (videoTemplateService != null) {
            return videoTemplateService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("videoTemplateService");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void initData(Bundle savedInstanceState) {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String string = extras.getString(Constant.TEMPLATE_ID);
            if (string == null) {
                string = "";
            }
            this.mTemplateId = string;
            this.mCompileResolution = AppConfigManager.INSTANCE.getCompileVideoResolutionGrade();
        }
        if (StringsKt.isBlank(this.mTemplateId)) {
            return;
        }
        float compileVideoProgressRatio = AppConfigManager.INSTANCE.getCompileVideoProgressRatio();
        EngineCallbackManager engineCallbackManager = EngineCallbackManager.INSTANCE;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(compileVideoProgressRatio);
        this.mEngineObserver = anonymousClass2;
        engineCallbackManager.registerCallbackObserver(anonymousClass2);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void initListener() {
        String filePath;
        super.initListener();
        EditorController editorController = EditorController.INSTANCE;
        final MeicamTimeline nvsTimeline = editorController.getNvsTimeline();
        if (nvsTimeline != null) {
            MeicamCoverData coverData = nvsTimeline.getCoverData();
            if (coverData != null && (filePath = coverData.getFilePath()) != null && (!StringsKt.isBlank(filePath))) {
                String filePath2 = nvsTimeline.getCoverData().getFilePath();
                Intrinsics.checkNotNullExpressionValue(filePath2, "getFilePath(...)");
                checkCreateCompileTimeline(nvsTimeline, filePath2);
                return;
            }
            NvsVideoResolution videoResolution = nvsTimeline.getVideoResolution();
            NvsRational nvsRational = videoResolution.imageHeight > videoResolution.imageWidth ? new NvsRational(1440, nvsTimeline.getVideoResolution().imageHeight) : new NvsRational(2560, nvsTimeline.getVideoResolution().imageWidth);
            final String coverEditPath = PathUtils.INSTANCE.getCoverEditPath(this.mTemplateId, 0L);
            final Bitmap bitmapGrabImageFromTimeline = editorController.grabImageFromTimeline(0L, nvsRational);
            if (bitmapGrabImageFromTimeline != null) {
                try {
                    ThreadUtils.getCachedPool().execute(new Runnable() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() throws IOException {
                            CutCompileActivity.initListener$lambda$21$lambda$20$lambda$19(coverEditPath, nvsTimeline, this, bitmapGrabImageFromTimeline);
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            EditorEngine.INSTANCE.stop();
        }
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void initObserve() {
        super.initObserve();
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C03771(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C03782(null), 3, null);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void initView() {
        String filePath;
        ExtendedKt.clickWithTrigger$default(getMBinding().imgCloseIcon, 0L, new Function1() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CutCompileActivity.initView$lambda$12(this.f$0, (AppCompatImageView) obj);
            }
        }, 1, null);
        ExtendedKt.clickWithTrigger$default(getMBinding().textCompileSuccessRetry, 0L, new Function1() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CutCompileActivity.initView$lambda$13(this.f$0, (AppCompatTextView) obj);
            }
        }, 1, null);
        MeicamTimeline nvsTimeline = EditorController.INSTANCE.getNvsTimeline();
        if (nvsTimeline == null || (filePath = nvsTimeline.getCoverData().getFilePath()) == null) {
            return;
        }
        if (StringsKt.isBlank(filePath)) {
            filePath = null;
        }
        String str = filePath;
        if (str != null) {
            AppCompatImageView imgCompileCover = getMBinding().imgCompileCover;
            Intrinsics.checkNotNullExpressionValue(imgCompileCover, "imgCompileCover");
            ImageViewExtKt.loadImage$default((ImageView) imgCompileCover, str, false, 0, 0, 14, (Object) null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.mstemplate.base.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.mstemplate.di.VideoTemplateComponentProvider");
        ((VideoTemplateComponentProvider) application).getVideoTemplateComponent().inject(this);
        super.onCreate(savedInstanceState);
        ViewCompat.setOnApplyWindowInsetsListener(((ActivityCutCompileBinding) getMBinding()).getRoot(), new OnApplyWindowInsetsListener() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$$ExternalSyntheticLambda5
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return CutCompileActivity.onCreate$lambda$0(view, windowInsetsCompat);
            }
        });
        TemplateAnalyticsUtils templateAnalyticsUtils = TemplateAnalyticsUtils.INSTANCE;
        templateAnalyticsUtils.trackWithPageView(getAnalyticsHelper(), templateAnalyticsUtils.createTemplateExportingMap("exporting", Constant.INSTANCE.getTemplateName()));
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    protected void onDestroy() {
        getViewModel().cancelFrameExtraction();
        EngineCallbackManager.INSTANCE.unregisterCallbackObserver(this.mEngineObserver);
        this.mEngineObserver = null;
        if (this.isSaveVideoSuccess) {
            MeicamTimeline meicamTimeline = this.mCompileTimeline;
            if (meicamTimeline != null) {
                meicamTimeline.removeTimeline(NvsStreamingContext.getInstance());
            }
            this.mCompileTimeline = null;
            TemplateClipListStore.INSTANCE.clear();
            EditorController.INSTANCE.destroy();
        }
        this.isSaveVideoSuccess = false;
        super.onDestroy();
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onResume() {
        super.onResume();
        CheckCompileImageStatus checkCompileImageStatus = this.mCheckCompileImageStatus;
        if (checkCompileImageStatus == CheckCompileImageStatus.NONE || checkCompileImageStatus == CheckCompileImageStatus.EXTRACT_IMAGE_FAILED) {
            getMBinding().getRoot().post(new Runnable() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    CutCompileActivity.onResume$lambda$3(this.f$0);
                }
            });
        }
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setAnalyticsHelper(AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "<set-?>");
        this.analyticsHelper = analyticsHelper;
    }

    public final void setVideoTemplateService(VideoTemplateService videoTemplateService) {
        Intrinsics.checkNotNullParameter(videoTemplateService, "<set-?>");
        this.videoTemplateService = videoTemplateService;
    }
}
