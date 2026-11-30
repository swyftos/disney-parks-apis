package com.disney.wdpro.mstemplate.ui.cutsame;

import android.annotation.SuppressLint;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.base.BaseActivity;
import com.disney.wdpro.mstemplate.base.BaseViewBindingAdapter;
import com.disney.wdpro.mstemplate.bean.MeicamTimeline;
import com.disney.wdpro.mstemplate.bean.MeicamVideoClip;
import com.disney.wdpro.mstemplate.bean.TemplateClip;
import com.disney.wdpro.mstemplate.bean.TransformData;
import com.disney.wdpro.mstemplate.bean.template.MeicamNvsTemplateFootageCorrespondingClipInfo;
import com.disney.wdpro.mstemplate.databinding.ActivityCutSameEditorBinding;
import com.disney.wdpro.mstemplate.decoration.LeftHorizontalItemDecoration;
import com.disney.wdpro.mstemplate.di.VideoTemplateComponentProvider;
import com.disney.wdpro.mstemplate.dialog.PrivacyPolicyDialog;
import com.disney.wdpro.mstemplate.dialog.ToastDialog;
import com.disney.wdpro.mstemplate.engine.EditorController;
import com.disney.wdpro.mstemplate.engine.EngineCallbackManager;
import com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver;
import com.disney.wdpro.mstemplate.engine.util.PathUtils;
import com.disney.wdpro.mstemplate.manager.NvTemplateDataAdjustTool;
import com.disney.wdpro.mstemplate.manager.VideoTemplateManager;
import com.disney.wdpro.mstemplate.ui.media.MaterialSelectActivity;
import com.disney.wdpro.mstemplate.utils.ExtendedKt;
import com.disney.wdpro.mstemplate.utils.FileExt;
import com.disney.wdpro.mstemplate.utils.FormatExt;
import com.disney.wdpro.mstemplate.utils.IntentExtKt;
import com.disney.wdpro.mstemplate.utils.StorageExt;
import com.disney.wdpro.mstemplate.view.DynamicSizingTextView;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.acp.ACPUtils;
import com.meicam.sdk.NvsAssetPackageManager;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.meicam.sdk.NvsVideoResolution;
import com.mobile.auth.gatewayauth.Constant;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u0018\u0000 `2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001`B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/H\u0014J\u0010\u00100\u001a\u00020-2\u0006\u00101\u001a\u00020\u0011H\u0002J\u0010\u00102\u001a\u00020-2\u0006\u00103\u001a\u00020\u000fH\u0002J\u0012\u00104\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\b\u00105\u001a\u00020-H\u0016J\b\u00106\u001a\u00020-H\u0016J\b\u00107\u001a\u00020-H\u0016J\b\u00108\u001a\u00020-H\u0003J\b\u00109\u001a\u00020-H\u0003J\b\u0010:\u001a\u00020-H\u0002J\b\u0010;\u001a\u00020-H\u0002J\u000e\u0010;\u001a\u00020-2\u0006\u0010<\u001a\u00020=J\b\u0010>\u001a\u00020-H\u0003J\u0006\u0010?\u001a\u00020-J\u000e\u0010@\u001a\u00020-2\u0006\u0010A\u001a\u00020\u0011J\u0006\u0010B\u001a\u00020-J\u0006\u0010C\u001a\u00020-J\u000e\u0010D\u001a\u00020-2\u0006\u0010E\u001a\u00020\u0013J8\u0010F\u001a\u0004\u0018\u00010G2\u000e\u0010H\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010'2\u000e\u0010I\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010'2\u0006\u0010J\u001a\u00020\r2\u0006\u0010K\u001a\u00020\u0011J\b\u0010L\u001a\u00020-H\u0014J\b\u0010M\u001a\u00020-H\u0014J\"\u0010N\u001a\u00020-2\u0006\u0010O\u001a\u00020\r2\u0006\u0010P\u001a\u00020\r2\b\u0010Q\u001a\u0004\u0018\u00010RH\u0014J\u0010\u0010S\u001a\u00020-2\u0006\u0010T\u001a\u00020\u0011H\u0002J\b\u0010U\u001a\u00020-H\u0016J\u000e\u0010V\u001a\u00020-2\u0006\u0010W\u001a\u00020\u0011J\u0018\u0010X\u001a\u00020-2\u000e\u0010Y\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'H\u0017J(\u0010Z\u001a\u00020-2\u0006\u0010T\u001a\u00020\u00112\u000e\u0010[\u001a\n\u0012\u0004\u0012\u00020\\\u0018\u00010'2\u0006\u0010]\u001a\u00020^H\u0016J\b\u0010_\u001a\u00020-H\u0014R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010!\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0019\u001a\u0004\b#\u0010$R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006a"}, d2 = {"Lcom/disney/wdpro/mstemplate/ui/cutsame/CutSameEditorActivity;", "Lcom/disney/wdpro/mstemplate/base/BaseActivity;", "Lcom/disney/wdpro/mstemplate/databinding/ActivityCutSameEditorBinding;", "Lcom/disney/wdpro/mstemplate/ui/cutsame/CutSameEditorListener;", "<init>", "()V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "mState", "", "mTemplateId", "", "mJumpTime", "", "mNeedEdit", "", "viewModel", "Lcom/disney/wdpro/mstemplate/ui/cutsame/CutSameEditorModel;", "getViewModel", "()Lcom/disney/wdpro/mstemplate/ui/cutsame/CutSameEditorModel;", "viewModel$delegate", "Lkotlin/Lazy;", "mCallbackObserver", "Lcom/disney/wdpro/mstemplate/engine/observer/EngineCallbackObserver;", "mCoverEditAdapter", "Lcom/disney/wdpro/mstemplate/ui/cutsame/CoverEditAdapter;", "getMCoverEditAdapter", "()Lcom/disney/wdpro/mstemplate/ui/cutsame/CoverEditAdapter;", "mCoverEditAdapter$delegate", "mCutVideoAdapter", "Lcom/disney/wdpro/mstemplate/ui/cutsame/CutVideoAdapter;", "getMCutVideoAdapter", "()Lcom/disney/wdpro/mstemplate/ui/cutsame/CutVideoAdapter;", "mCutVideoAdapter$delegate", "mVideoData", "", "Lcom/disney/wdpro/mstemplate/bean/template/MeicamNvsTemplateFootageCorrespondingClipInfo;", "selectedClipInfo", "mSelectedVideoClip", "Lcom/disney/wdpro/mstemplate/bean/MeicamVideoClip;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "getCoverEditData", "timestampUs", "updateCoverEditUI", "coverEditPath", "initData", "initView", "backPressed", "initListener", "clipCut", "clipReplace", "initBottomClipView", "setLiveWindowRatio", "resolution", "Lcom/meicam/sdk/NvsVideoResolution;", "initPlayView", "playBackEOF", "playbackTimelinePosition", "stamp", "streamingEngineStateChanged", "clearSelectOnPlay", "changPlayState", "playing", "getTemplateClip", "Lcom/disney/wdpro/mstemplate/bean/TemplateClip;", "clipList", "trackList", "trackIndex", "inPoint", "onResume", "onPause", "onActivityResult", Constant.LOGIN_ACTIVITY_REQUEST_CODE, com.unionpay.tsmservice.mini.data.Constant.KEY_RESULT_CODE, "data", "Landroid/content/Intent;", "setPlayControlViewProgress", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "reConnectTimelineWithLiveWindow", "changClipTrim", "newTrimIn", "getVideoData", "templateClipList", "needSeekPosition", "pointFList", "Landroid/graphics/PointF;", "scaleValue", "", "onDestroy", "Companion", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CutSameEditorActivity extends BaseActivity<ActivityCutSameEditorBinding> implements CutSameEditorListener {
    public static final int INTENT_FLAG = 10;

    @Inject
    public ACPUtils acpUtils;
    private EngineCallbackObserver mCallbackObserver;
    private long mJumpTime;
    private boolean mNeedEdit;
    private MeicamVideoClip mSelectedVideoClip;
    private MeicamNvsTemplateFootageCorrespondingClipInfo selectedClipInfo;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;
    private int mState = -1;
    private String mTemplateId = "";

    /* JADX INFO: renamed from: mCoverEditAdapter$delegate, reason: from kotlin metadata */
    private final Lazy mCoverEditAdapter = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorActivity$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return CutSameEditorActivity.mCoverEditAdapter_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: mCutVideoAdapter$delegate, reason: from kotlin metadata */
    private final Lazy mCutVideoAdapter = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorActivity$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return CutSameEditorActivity.mCutVideoAdapter_delegate$lambda$1();
        }
    });
    private List<MeicamNvsTemplateFootageCorrespondingClipInfo> mVideoData = new ArrayList();

    public CutSameEditorActivity() {
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(CutSameEditorModel.class), new Function0() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final ViewModelStore mo3339invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final ViewModelProvider.Factory mo3339invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorActivity$special$$inlined$viewModels$default$3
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

    public static final /* synthetic */ ActivityCutSameEditorBinding access$getMBinding(CutSameEditorActivity cutSameEditorActivity) {
        return cutSameEditorActivity.getMBinding();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.app.Activity, com.disney.wdpro.mstemplate.base.BaseActivity, com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorActivity] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @SuppressLint({"NotifyDataSetChanged"})
    private final void clipCut() {
        MeicamNvsTemplateFootageCorrespondingClipInfo meicamNvsTemplateFootageCorrespondingClipInfo;
        ?? r2;
        CutSameEditorActivity cutSameEditorActivity;
        EditorController editorController = EditorController.INSTANCE;
        MeicamTimeline nvsTimeline = editorController.getNvsTimeline();
        if (nvsTimeline == null || (meicamNvsTemplateFootageCorrespondingClipInfo = this.selectedClipInfo) == null) {
            return;
        }
        Intrinsics.checkNotNull(meicamNvsTemplateFootageCorrespondingClipInfo);
        MeicamVideoClip videoClipByTemplateFootageCorrespondingClipInfo = editorController.getVideoClipByTemplateFootageCorrespondingClipInfo(meicamNvsTemplateFootageCorrespondingClipInfo);
        if (videoClipByTemplateFootageCorrespondingClipInfo == null) {
            return;
        }
        NvTemplateDataAdjustTool.adjustVideoClipCropData(NvsStreamingContext.getInstance(), nvsTimeline, videoClipByTemplateFootageCorrespondingClipInfo);
        MeicamVideoClip meicamVideoClip = this.mSelectedVideoClip;
        if (meicamVideoClip != null) {
            MeicamNvsTemplateFootageCorrespondingClipInfo meicamNvsTemplateFootageCorrespondingClipInfo2 = this.selectedClipInfo;
            if (meicamNvsTemplateFootageCorrespondingClipInfo2 != null) {
                cutSameEditorActivity = this;
                if (cutSameEditorActivity.getTemplateClip(meicamNvsTemplateFootageCorrespondingClipInfo2.getClipIndexInTimelineList(), meicamNvsTemplateFootageCorrespondingClipInfo2.getClipTrackIndexInTimelineList(), ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) meicamNvsTemplateFootageCorrespondingClipInfo2).trackIndex, ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) meicamNvsTemplateFootageCorrespondingClipInfo2).inpoint) == null) {
                    r2 = cutSameEditorActivity;
                    return;
                }
            } else {
                r2 = this;
            }
            r2 = cutSameEditorActivity;
            int i = 0;
            ((ActivityCutSameEditorBinding) r2.getMBinding()).groupClipReplace.setVisibility(0);
            Bundle bundle = new Bundle();
            bundle.putString(TailorActivity.VIDEO_PATH, meicamVideoClip.getFilePath());
            Object attachment = meicamVideoClip.getAttachment("attachment_key_video_ratio");
            if (attachment instanceof Float) {
                bundle.putFloat(TailorActivity.RAW_RATIO, ((Number) attachment).floatValue());
            }
            bundle.putParcelable(TailorActivity.TRANSFORM_DATA, NvTemplateDataAdjustTool.getInitCutData(r2.selectedClipInfo));
            MeicamNvsTemplateFootageCorrespondingClipInfo meicamNvsTemplateFootageCorrespondingClipInfo3 = r2.selectedClipInfo;
            if (meicamNvsTemplateFootageCorrespondingClipInfo3 != null) {
                bundle.putLong(TailorActivity.VIDEO_LIMIT, ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) meicamNvsTemplateFootageCorrespondingClipInfo3).trimOut - ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) meicamNvsTemplateFootageCorrespondingClipInfo3).trimIn);
            }
            long trimIn = meicamVideoClip.getTrimIn();
            if (meicamVideoClip.getNvsVideoType() != 0) {
                trimIn = 0;
                i = 1;
            }
            bundle.putInt(TailorActivity.VIDEO_TYPE, i);
            bundle.putLong(TailorActivity.START_TRIM, trimIn);
            VideoTemplateManager.INSTANCE.jumpActivityForResult(r2, TailorActivity.class, bundle, 10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"NotifyDataSetChanged"})
    private final void clipReplace() {
        TemplateClip templateClipCopy;
        MeicamNvsTemplateFootageCorrespondingClipInfo meicamNvsTemplateFootageCorrespondingClipInfo = this.selectedClipInfo;
        if (meicamNvsTemplateFootageCorrespondingClipInfo != null) {
            Bundle bundle = new Bundle();
            bundle.putInt(com.disney.wdpro.mstemplate.common.Constant.SELECTED_TYPE, 1);
            TemplateClip templateClip = getTemplateClip(meicamNvsTemplateFootageCorrespondingClipInfo.getClipIndexInTimelineList(), meicamNvsTemplateFootageCorrespondingClipInfo.getClipTrackIndexInTimelineList(), ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) meicamNvsTemplateFootageCorrespondingClipInfo).trackIndex, ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) meicamNvsTemplateFootageCorrespondingClipInfo).inpoint);
            if (templateClip == null || (templateClipCopy = templateClip.copy((32767 & 1) != 0 ? templateClip.filePath : null, (32767 & 2) != 0 ? templateClip.duration : 0L, (32767 & 4) != 0 ? templateClip.trimDuration : 0L, (32767 & 8) != 0 ? templateClip.trimIn : 0L, (32767 & 16) != 0 ? templateClip.type : 0, (32767 & 32) != 0 ? templateClip.footageId : null, (32767 & 64) != 0 ? templateClip.inPoint : 0L, (32767 & 128) != 0 ? templateClip.trackIndex : 0, (32767 & 256) != 0 ? templateClip.reversePath : null, (32767 & 512) != 0 ? templateClip.mediaType : 0, (32767 & 1024) != 0 ? templateClip.originalWidth : 0, (32767 & 2048) != 0 ? templateClip.originalHeight : 0, (32767 & 4096) != 0 ? templateClip.clipTrackIndexInTimelineList : null, (32767 & 8192) != 0 ? templateClip.clipIndexInTimelineList : null, (32767 & 16384) != 0 ? templateClip.clipIndex : 0)) == null) {
                return;
            }
            ((ActivityCutSameEditorBinding) getMBinding()).groupClipReplace.setVisibility(0);
            templateClipCopy.setFilePath("");
            templateClipCopy.setReversePath("");
            bundle.putParcelable(com.disney.wdpro.mstemplate.common.Constant.TEMPLATE_CLIP, templateClipCopy);
            VideoTemplateManager.INSTANCE.jumpActivityForResult(this, MaterialSelectActivity.class, bundle, 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void getCoverEditData(long timestampUs) {
        EditorController editorController = EditorController.INSTANCE;
        MeicamTimeline nvsTimeline = editorController.getNvsTimeline();
        if (nvsTimeline != null) {
            String coverImagePath = nvsTimeline.getCoverImagePath();
            if (coverImagePath != null && (!StringsKt.isBlank(coverImagePath)) && new File(nvsTimeline.getCoverImagePath()).exists()) {
                String coverImagePath2 = nvsTimeline.getCoverImagePath();
                Intrinsics.checkNotNullExpressionValue(coverImagePath2, "getCoverImagePath(...)");
                updateCoverEditUI(coverImagePath2);
                return;
            }
            Bitmap bitmapGrabImageFromTimeline = editorController.grabImageFromTimeline(timestampUs);
            if (bitmapGrabImageFromTimeline != null) {
                StorageExt storageExt = StorageExt.INSTANCE;
                Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                if (!StorageExt.canSaveBitmap$default(storageExt, bitmapGrabImageFromTimeline, compressFormat, 90, 0L, 8, null)) {
                    String videoTemplateExportMemoryFailPromptText = getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateExportMemoryFailPromptText();
                    Intrinsics.checkNotNull(videoTemplateExportMemoryFailPromptText);
                    new ToastDialog(this, 0, videoTemplateExportMemoryFailPromptText, 0, 0L, 26, null).show();
                    return;
                }
                try {
                    PathUtils pathUtils = PathUtils.INSTANCE;
                    FileExt.delete(pathUtils.getCoverEditDir(this.mTemplateId));
                    String coverEditPath = pathUtils.getCoverEditPath(this.mTemplateId, timestampUs);
                    FileOutputStream fileOutputStream = new FileOutputStream(coverEditPath);
                    try {
                        bitmapGrabImageFromTimeline.compress(compressFormat, 90, fileOutputStream);
                        CloseableKt.closeFinally(fileOutputStream, null);
                        nvsTimeline.getCoverData().setCoverPoint(timestampUs);
                        nvsTimeline.getCoverData().setFilePath(coverEditPath);
                        MeicamTimeline nvsTimeline2 = editorController.getNvsTimeline();
                        if (nvsTimeline2 != null) {
                            nvsTimeline2.setCoverData(nvsTimeline.getCoverData());
                        }
                        MeicamTimeline nvsTimeline3 = editorController.getNvsTimeline();
                        if (nvsTimeline3 != null) {
                            nvsTimeline3.setCoverImagePath(coverEditPath);
                        }
                        updateCoverEditUI(coverEditPath);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (StorageExt.INSTANCE.isNoSpaceError(e)) {
                        String videoTemplateExportMemoryFailPromptText2 = getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateExportMemoryFailPromptText();
                        Intrinsics.checkNotNull(videoTemplateExportMemoryFailPromptText2);
                        new ToastDialog(this, 0, videoTemplateExportMemoryFailPromptText2, 0, 0L, 26, null).show();
                    }
                }
            }
        }
    }

    private final CoverEditAdapter getMCoverEditAdapter() {
        return (CoverEditAdapter) this.mCoverEditAdapter.getValue();
    }

    private final CutVideoAdapter getMCutVideoAdapter() {
        return (CutVideoAdapter) this.mCutVideoAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit getVideoData$lambda$25(CutSameEditorActivity cutSameEditorActivity, String item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        cutSameEditorActivity.getMCutVideoAdapter().setBeforeSelectIndex(-1);
        cutSameEditorActivity.getMCutVideoAdapter().setSelectIndex(-1);
        cutSameEditorActivity.getMCutVideoAdapter().notifyDataSetChanged();
        ((ActivityCutSameEditorBinding) cutSameEditorActivity.getMBinding()).groupClipReplace.setVisibility(4);
        IntentExtKt.startCoverEdit(cutSameEditorActivity, com.disney.wdpro.mstemplate.common.Constant.REQUEST_SELECT_IMAGE_COVER_CODE, cutSameEditorActivity.mTemplateId);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getVideoData$lambda$29(CutSameEditorActivity cutSameEditorActivity, MeicamNvsTemplateFootageCorrespondingClipInfo item, int i) {
        MeicamNvsTemplateFootageCorrespondingClipInfo meicamNvsTemplateFootageCorrespondingClipInfo;
        Intrinsics.checkNotNullParameter(item, "item");
        cutSameEditorActivity.getMBinding().groupClipReplace.setVisibility(0);
        if (cutSameEditorActivity.getMCutVideoAdapter().getMSelectIndex() != i || (meicamNvsTemplateFootageCorrespondingClipInfo = cutSameEditorActivity.selectedClipInfo) == null || meicamNvsTemplateFootageCorrespondingClipInfo == null || !((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) meicamNvsTemplateFootageCorrespondingClipInfo).canReplace || cutSameEditorActivity.mSelectedVideoClip == null) {
            cutSameEditorActivity.getMCutVideoAdapter().setSelectIndex(i);
            MeicamNvsTemplateFootageCorrespondingClipInfo meicamNvsTemplateFootageCorrespondingClipInfo2 = cutSameEditorActivity.mVideoData.get(i);
            cutSameEditorActivity.selectedClipInfo = meicamNvsTemplateFootageCorrespondingClipInfo2;
            if (meicamNvsTemplateFootageCorrespondingClipInfo2 == null) {
                return Unit.INSTANCE;
            }
            if (meicamNvsTemplateFootageCorrespondingClipInfo2 != null) {
                cutSameEditorActivity.mSelectedVideoClip = EditorController.INSTANCE.getVideoClipByTemplateFootageCorrespondingClipInfo(meicamNvsTemplateFootageCorrespondingClipInfo2);
            }
            if (cutSameEditorActivity.mSelectedVideoClip == null) {
                return Unit.INSTANCE;
            }
            MeicamNvsTemplateFootageCorrespondingClipInfo meicamNvsTemplateFootageCorrespondingClipInfo3 = cutSameEditorActivity.selectedClipInfo;
            if (meicamNvsTemplateFootageCorrespondingClipInfo3 == null || !((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) meicamNvsTemplateFootageCorrespondingClipInfo3).canReplace) {
                cutSameEditorActivity.getMCutVideoAdapter().setBeforeSelectIndex(i);
                MeicamNvsTemplateFootageCorrespondingClipInfo meicamNvsTemplateFootageCorrespondingClipInfo4 = cutSameEditorActivity.selectedClipInfo;
                if (meicamNvsTemplateFootageCorrespondingClipInfo4 != null) {
                    EditorController.seekTimeline$default(EditorController.INSTANCE, meicamNvsTemplateFootageCorrespondingClipInfo4.getRealInpoint(), 0, 2, null);
                    cutSameEditorActivity.setPlayControlViewProgress(meicamNvsTemplateFootageCorrespondingClipInfo4.getRealInpoint());
                }
                cutSameEditorActivity.getMBinding().groupClipReplace.setVisibility(4);
                return Unit.INSTANCE;
            }
            if (meicamNvsTemplateFootageCorrespondingClipInfo3 != null) {
                EditorController.seekTimeline$default(EditorController.INSTANCE, meicamNvsTemplateFootageCorrespondingClipInfo3.getRealInpoint(), 0, 2, null);
                cutSameEditorActivity.setPlayControlViewProgress(meicamNvsTemplateFootageCorrespondingClipInfo3.getRealInpoint());
            }
            cutSameEditorActivity.getMBinding().recyclerView.scrollToPosition(i);
            cutSameEditorActivity.getMCutVideoAdapter().setBeforeSelectIndex(i);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getVideoData$lambda$30(MeicamNvsTemplateFootageCorrespondingClipInfo meicamNvsTemplateFootageCorrespondingClipInfo, MeicamNvsTemplateFootageCorrespondingClipInfo t1) {
        Intrinsics.checkNotNullParameter(meicamNvsTemplateFootageCorrespondingClipInfo, "meicamNvsTemplateFootageCorrespondingClipInfo");
        Intrinsics.checkNotNullParameter(t1, "t1");
        return (int) (meicamNvsTemplateFootageCorrespondingClipInfo.getRealInpoint() - t1.getRealInpoint());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getVideoData$lambda$31(CutSameEditorActivity cutSameEditorActivity) {
        cutSameEditorActivity.getMBinding().recyclerView.smoothScrollToPosition(0);
    }

    private final CutSameEditorModel getViewModel() {
        return (CutSameEditorModel) this.viewModel.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initBottomClipView() {
        ((ActivityCutSameEditorBinding) getMBinding()).recyclerView.setLayoutManager(new LinearLayoutManager(this, 0, false));
        ((ActivityCutSameEditorBinding) getMBinding()).recyclerView.addItemDecoration(new LeftHorizontalItemDecoration(ExtendedKt.dpToPx(14)));
        getViewModel().onDataReady(this.mTemplateId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initListener$lambda$10(CutSameEditorActivity cutSameEditorActivity, AppCompatImageView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        cutSameEditorActivity.backPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initListener$lambda$11(CutSameEditorActivity cutSameEditorActivity, AppCompatTextView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        cutSameEditorActivity.clipCut();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initListener$lambda$12(CutSameEditorActivity cutSameEditorActivity, AppCompatTextView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        cutSameEditorActivity.clipReplace();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$14(CutSameEditorActivity cutSameEditorActivity) {
        EditorController editorController = EditorController.INSTANCE;
        if (editorController.getNvsTimeline() != null) {
            cutSameEditorActivity.getMBinding().imagePlayer.setImageResource(R.drawable.ic_player_start);
            editorController.playNow();
        }
    }

    @SuppressLint({"SetTextI18n"})
    private final void initPlayView() {
        EditorController editorController = EditorController.INSTANCE;
        int timelineDuration = (int) (editorController.getTimelineDuration() / 1000.0f);
        getMBinding().textDuration.setText(FormatExt.INSTANCE.microsecond2Time(editorController.getTimelineDuration()));
        getMBinding().seekBarVideo.setMax(timelineDuration);
        getMBinding().textCurrentTime.setText("00:00");
        getMBinding().seekBarVideo.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorActivity.initPlayView.1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar p0, int p1, boolean p2) {
                long j = p1 * 1000;
                CutSameEditorActivity.access$getMBinding(CutSameEditorActivity.this).textCurrentTime.setText(FormatExt.INSTANCE.microsecond2Time(j));
                if (CutSameEditorActivity.this.mState != 0) {
                    EditorController.seekTimeline$default(EditorController.INSTANCE, j, 0, 2, null);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar p0) {
                EditorController.INSTANCE.stop(4);
                CutSameEditorActivity.this.mState = 1;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            @SensorsDataInstrumented
            public void onStopTrackingTouch(SeekBar seekBar) {
                SensorsDataAutoTrackHelper.trackViewOnClick(seekBar);
            }
        });
        ExtendedKt.clickWithTrigger$default(getMBinding().imagePlayer, 0L, new Function1() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorActivity$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CutSameEditorActivity.initPlayView$lambda$20(this.f$0, (AppCompatImageView) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initPlayView$lambda$20(CutSameEditorActivity cutSameEditorActivity, AppCompatImageView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EditorController editorController = EditorController.INSTANCE;
        if (editorController.isPlaying()) {
            cutSameEditorActivity.getMBinding().imagePlayer.setImageResource(R.drawable.ic_player_stop);
            editorController.stop(4);
        } else {
            cutSameEditorActivity.getMBinding().imagePlayer.setImageResource(R.drawable.ic_player_start);
            editorController.playNow();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$9$lambda$8(CutSameEditorActivity cutSameEditorActivity, DynamicSizingTextView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        IntentExtKt.startCutCompile(cutSameEditorActivity, cutSameEditorActivity.mTemplateId);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CoverEditAdapter mCoverEditAdapter_delegate$lambda$0(CutSameEditorActivity cutSameEditorActivity) {
        return new CoverEditAdapter(cutSameEditorActivity.getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateSetCoverText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CutVideoAdapter mCutVideoAdapter_delegate$lambda$1() {
        return new CutVideoAdapter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityResult$lambda$24$lambda$23$lambda$22(CutSameEditorActivity cutSameEditorActivity, String str) {
        BaseViewBindingAdapter.updateItemsDiff$default(cutSameEditorActivity.getMCoverEditAdapter(), CollectionsKt.arrayListOf(str), null, null, 6, null);
    }

    private final void setLiveWindowRatio() {
        final NvsVideoResolution videoResolution;
        EditorController editorController = EditorController.INSTANCE;
        MeicamTimeline nvsTimeline = editorController.getNvsTimeline();
        if (nvsTimeline == null || (videoResolution = nvsTimeline.getVideoResolution()) == null) {
            return;
        }
        if (getMBinding().getRoot().getWidth() == 0 && getMBinding().getRoot().getHeight() == 0) {
            getMBinding().getRoot().post(new Runnable() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorActivity$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    CutSameEditorActivity.setLiveWindowRatio$lambda$19(this.f$0, videoResolution);
                }
            });
        } else {
            setLiveWindowRatio(videoResolution);
            editorController.seekTimeline();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setLiveWindowRatio$lambda$19(CutSameEditorActivity cutSameEditorActivity, NvsVideoResolution nvsVideoResolution) {
        cutSameEditorActivity.setLiveWindowRatio(nvsVideoResolution);
        EditorController.INSTANCE.seekTimeline();
    }

    private final void setPlayControlViewProgress(long position) {
        getMBinding().seekBarVideo.setProgress((int) (position / 1000.0f));
    }

    private final void updateCoverEditUI(final String coverEditPath) {
        getMBinding().recyclerView.post(new Runnable() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorActivity$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                CutSameEditorActivity.updateCoverEditUI$lambda$6(this.f$0, coverEditPath);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateCoverEditUI$lambda$6(CutSameEditorActivity cutSameEditorActivity, String str) {
        BaseViewBindingAdapter.updateItemsDiff$default(cutSameEditorActivity.getMCoverEditAdapter(), CollectionsKt.arrayListOf(str), null, null, 6, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void backPressed() {
        if (getMCutVideoAdapter().getItems().isEmpty()) {
            finish();
            return;
        }
        new PrivacyPolicyDialog(this, 0, 2, new PrivacyPolicyDialog.OnPrivacyClickListener() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorActivity.backPressed.1
            @Override // com.disney.wdpro.mstemplate.dialog.PrivacyPolicyDialog.OnPrivacyClickListener
            public void onButtonClick(boolean isAgree) {
                if (isAgree) {
                    return;
                }
                CutSameEditorActivity.this.finish();
            }

            @Override // com.disney.wdpro.mstemplate.dialog.PrivacyPolicyDialog.OnPrivacyClickListener
            public void pageJumpToWeb(String clickTextContent) {
                Intrinsics.checkNotNullParameter(clickTextContent, "clickTextContent");
            }
        }, 2, null).show();
    }

    public final void changClipTrim(long newTrimIn) {
        getViewModel().changClipTrim(newTrimIn, this.selectedClipInfo);
    }

    public final void changPlayState(boolean playing) {
        if (playing) {
            getMBinding().imagePlayer.setImageResource(R.drawable.ic_player_start);
        } else {
            getMBinding().imagePlayer.setImageResource(R.drawable.ic_player_stop);
        }
    }

    public final void clearSelectOnPlay() {
        getMCutVideoAdapter().setSelectIndex(-1);
        getMCutVideoAdapter().setBeforeSelectIndex(-2);
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final TemplateClip getTemplateClip(List<Integer> clipList, List<Integer> trackList, int trackIndex, long inPoint) {
        return getViewModel().getTemplateClip(clipList, trackList, trackIndex, inPoint);
    }

    @Override // com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorListener
    @SuppressLint({"NotifyDataSetChanged"})
    public void getVideoData(List<MeicamNvsTemplateFootageCorrespondingClipInfo> templateClipList) {
        if (templateClipList == null || templateClipList.isEmpty()) {
            return;
        }
        this.mVideoData = templateClipList;
        BaseViewBindingAdapter.updateItemsDiff$default(getMCoverEditAdapter(), CollectionsKt.arrayListOf(""), null, null, 6, null);
        getMCoverEditAdapter().setOnItemClick(new Function2() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CutSameEditorActivity.getVideoData$lambda$25(this.f$0, (String) obj, ((Integer) obj2).intValue());
            }
        });
        getMCutVideoAdapter().setHeaderAdapter(getMCoverEditAdapter());
        getMCutVideoAdapter().setOnItemClick(new Function2() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CutSameEditorActivity.getVideoData$lambda$29(this.f$0, (MeicamNvsTemplateFootageCorrespondingClipInfo) obj, ((Integer) obj2).intValue());
            }
        });
        getMBinding().recyclerView.setAdapter(getMCutVideoAdapter().asConcatAdapter());
        Iterator<MeicamNvsTemplateFootageCorrespondingClipInfo> it = templateClipList.iterator();
        while (it.hasNext()) {
            EditorController.INSTANCE.handleTemplateFootageCorrespondingClipInfo(it.next());
        }
        Collections.sort(templateClipList, new Comparator() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorActivity$$ExternalSyntheticLambda2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return CutSameEditorActivity.getVideoData$lambda$30((MeicamNvsTemplateFootageCorrespondingClipInfo) obj, (MeicamNvsTemplateFootageCorrespondingClipInfo) obj2);
            }
        });
        BaseViewBindingAdapter.updateItemsDiff$default(getMCutVideoAdapter(), templateClipList, null, null, 6, null);
        getMBinding().recyclerView.post(new Runnable() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorActivity$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                CutSameEditorActivity.getVideoData$lambda$31(this.f$0);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void initData(Bundle savedInstanceState) {
        getViewModel().setListener(this);
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra(com.disney.wdpro.mstemplate.common.Constant.TEMPLATE_ID);
            if (stringExtra == null) {
                stringExtra = "";
            }
            this.mTemplateId = stringExtra;
            if (StringsKt.isBlank(stringExtra)) {
                return;
            }
            this.mNeedEdit = getIntent().getBooleanExtra(com.disney.wdpro.mstemplate.common.Constant.TEMPLATE_NEED_EDIT, true);
            getViewModel().initData(intent);
        }
        ((ActivityCutSameEditorBinding) getMBinding()).textClipReplace.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateReplaceButtonText());
        ((ActivityCutSameEditorBinding) getMBinding()).textClipCut.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateCutButtonText());
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void initListener() {
        super.initListener();
        ExtendedKt.clickWithTrigger$default(getMBinding().includeTitle.icBaseBack, 0L, new Function1() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorActivity$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CutSameEditorActivity.initListener$lambda$10(this.f$0, (AppCompatImageView) obj);
            }
        }, 1, null);
        ExtendedKt.clickWithTrigger$default(getMBinding().textClipCut, 0L, new Function1() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorActivity$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CutSameEditorActivity.initListener$lambda$11(this.f$0, (AppCompatTextView) obj);
            }
        }, 1, null);
        ExtendedKt.clickWithTrigger$default(getMBinding().textClipReplace, 0L, new Function1() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorActivity$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CutSameEditorActivity.initListener$lambda$12(this.f$0, (AppCompatTextView) obj);
            }
        }, 1, null);
        getMBinding().nvsLiveWindow.post(new Runnable() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorActivity$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                CutSameEditorActivity.initListener$lambda$14(this.f$0);
            }
        });
        getCoverEditData(0L);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void initView() {
        DynamicSizingTextView dynamicSizingTextView = getMBinding().includeTitle.textRightTitle;
        dynamicSizingTextView.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateExportButtonText());
        dynamicSizingTextView.setVisibility(0);
        ExtendedKt.clickWithTrigger$default(dynamicSizingTextView, 0L, new Function1() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorActivity$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CutSameEditorActivity.initView$lambda$9$lambda$8(this.f$0, (DynamicSizingTextView) obj);
            }
        }, 1, null);
        initBottomClipView();
        initPlayView();
    }

    @Override // com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorListener
    public void needSeekPosition(long position, List<PointF> pointFList, float scaleValue) {
        setPlayControlViewProgress(position);
    }

    @Override // androidx.fragment.app.FragmentActivity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        MeicamTimeline nvsTimeline;
        String filePath;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {
            if (data != null) {
                TemplateClip templateClip = (TemplateClip) data.getParcelableExtra(com.disney.wdpro.mstemplate.common.Constant.TEMPLATE_CLIP);
                getViewModel().updateTemplateClip(templateClip);
                getMCutVideoAdapter().notifyItemChanged(getMCutVideoAdapter().getMSelectIndex());
                getViewModel().dealVideoReplace(templateClip);
                return;
            }
            return;
        }
        if (requestCode != 10) {
            if (requestCode == 107 && resultCode == -1 && (nvsTimeline = EditorController.INSTANCE.getNvsTimeline()) != null && (filePath = nvsTimeline.getCoverData().getFilePath()) != null) {
                final String str = StringsKt.isBlank(filePath) ? null : filePath;
                if (str != null) {
                    getMBinding().recyclerView.post(new Runnable() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorActivity$$ExternalSyntheticLambda5
                        @Override // java.lang.Runnable
                        public final void run() {
                            CutSameEditorActivity.onActivityResult$lambda$24$lambda$23$lambda$22(this.f$0, str);
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        if (resultCode == -1) {
            getViewModel().updateTimeline();
            long longExtra = data != null ? data.getLongExtra(TailorActivity.INTENT_TRAM, 0L) : 0L;
            TransformData transformData = data != null ? (TransformData) data.getParcelableExtra(TailorActivity.INTENT_RECT_DATA) : null;
            CutSameEditorModel viewModel = getViewModel();
            MeicamNvsTemplateFootageCorrespondingClipInfo meicamNvsTemplateFootageCorrespondingClipInfo = this.selectedClipInfo;
            MeicamTimeline nvsTimeline2 = EditorController.INSTANCE.getNvsTimeline();
            viewModel.changClipRect(transformData, meicamNvsTemplateFootageCorrespondingClipInfo, nvsTimeline2 != null ? nvsTimeline2.getVideoResolution() : null);
            changClipTrim(longExtra);
        } else if (resultCode == 0) {
            getViewModel().updateTimeline();
        }
        EditorController.seekTimeline$default(EditorController.INSTANCE, this.mJumpTime, 0, 2, null);
        setPlayControlViewProgress(this.mJumpTime);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.mstemplate.base.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.mstemplate.di.VideoTemplateComponentProvider");
        ((VideoTemplateComponentProvider) application).getVideoTemplateComponent().inject(this);
        super.onCreate(savedInstanceState);
        EngineCallbackManager engineCallbackManager = EngineCallbackManager.INSTANCE;
        EngineCallbackObserver engineCallbackObserver = new EngineCallbackObserver() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorActivity.onCreate.1
            @Override // com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver
            public boolean isActive() {
                return Intrinsics.areEqual(CutSameEditorActivity.this, VideoTemplateManager.INSTANCE.currentActivity());
            }

            @Override // com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver
            public void onPlaybackEOF(NvsTimeline nvsTimeline) {
                CutSameEditorActivity.this.playBackEOF();
            }

            @Override // com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver
            public void onPlaybackTimelinePosition(NvsTimeline nvsTimeline, long timestamp) {
                CutSameEditorActivity.this.playbackTimelinePosition(timestamp);
            }

            @Override // com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver
            public void onStreamingEngineStateChanged(int state) {
                EditorController.INSTANCE.isPlaying();
                CutSameEditorActivity.this.streamingEngineStateChanged();
            }
        };
        this.mCallbackObserver = engineCallbackObserver;
        engineCallbackManager.registerCallbackObserver(engineCallbackObserver);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    protected void onDestroy() {
        this.mSelectedVideoClip = null;
        EngineCallbackObserver engineCallbackObserver = this.mCallbackObserver;
        if (engineCallbackObserver != null) {
            EngineCallbackManager.INSTANCE.unregisterCallbackObserver(engineCallbackObserver);
            this.mCallbackObserver = null;
        }
        this.selectedClipInfo = null;
        Iterator<T> it = this.mVideoData.iterator();
        while (it.hasNext()) {
            Bitmap cover = ((MeicamNvsTemplateFootageCorrespondingClipInfo) it.next()).getCover();
            if (cover != null) {
                cover.recycle();
            }
        }
        this.mVideoData.clear();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity
    protected void onPause() {
        super.onPause();
        EditorController editorController = EditorController.INSTANCE;
        this.mJumpTime = editorController.nowTime();
        getMBinding().imagePlayer.setImageResource(R.drawable.ic_player_stop);
        editorController.stop(4);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onResume() {
        super.onResume();
        reConnectTimelineWithLiveWindow();
    }

    public final void playBackEOF() {
        getMBinding().seekBarVideo.setProgress((int) (EditorController.INSTANCE.getTimelineDuration() / 1000.0f));
    }

    public final void playbackTimelinePosition(long stamp) {
        this.mState = 0;
        getMBinding().seekBarVideo.setProgress((int) (stamp / 1000.0f));
    }

    @Override // com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorListener
    public void reConnectTimelineWithLiveWindow() {
        EditorController editorController = EditorController.INSTANCE;
        editorController.connectTimelineWithLiveWindow(getMBinding().nvsLiveWindow);
        editorController.seekTimeline();
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setLiveWindowRatio(NvsVideoResolution resolution) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        ViewGroup.LayoutParams layoutParams = getMBinding().nvsLiveWindow.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        float width = getMBinding().getRoot().getWidth();
        float height = getMBinding().getRoot().getHeight();
        float f = (width * 1.0f) / height;
        float f2 = (resolution.imageWidth * 1.0f) / resolution.imageHeight;
        if (f2 > f) {
            layoutParams.height = (int) (width / f2);
        } else {
            layoutParams.width = (int) (height * f2);
        }
        getMBinding().nvsLiveWindow.setLayoutParams(layoutParams);
    }

    public final void streamingEngineStateChanged() {
        boolean zIsPlaying = EditorController.INSTANCE.isPlaying();
        changPlayState(zIsPlaying);
        if (zIsPlaying) {
            this.mState = 0;
        }
    }
}
