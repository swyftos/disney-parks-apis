package com.disney.wdpro.zootopia_ui_lib.share;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.LanguageChangeManager;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.share_lib.ShareOperation;
import com.disney.wdpro.share_lib.shareimpl.ShareBaseImpl;
import com.disney.wdpro.share_lib.shareimpl.ShareImageImpl;
import com.disney.wdpro.share_lib.shareimpl.ShareMiniProgramImpl;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.permission.AndPermission;
import com.disney.wdpro.support.permission.Permission;
import com.disney.wdpro.support.permission.PermissionUtils;
import com.disney.wdpro.support.permission.action.Action;
import com.disney.wdpro.support.permission.checker.DoubleChecker;
import com.disney.wdpro.support.permission.setting.SystemSetting;
import com.disney.wdpro.support.util.AndroidVersionUtil;
import com.disney.wdpro.support.util.DensityUtils;
import com.disney.wdpro.zootopia_ui_lib.R;
import com.disney.wdpro.zootopia_ui_lib.acp.ZootopiaExpansionAcpUtils;
import com.disney.wdpro.zootopia_ui_lib.analytics.ZootopiaAnalyticsStandardKt;
import com.disney.wdpro.zootopia_ui_lib.analytics.ZootopiaUIAnalyticsConstants;
import com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager;
import com.disney.wdpro.zootopia_ui_lib.base.ZootopiaBaseActivity;
import com.disney.wdpro.zootopia_ui_lib.databinding.ZootopiaActivityShareBinding;
import com.disney.wdpro.zootopia_ui_lib.model.share.ZootopiaHybridData;
import com.disney.wdpro.zootopia_ui_lib.model.share.ZootopiaShareImageModel;
import com.disney.wdpro.zootopia_ui_lib.share.vm.ZootopiaShareViewModel;
import com.disney.wdpro.zootopia_ui_lib.standard.ZootopiaAlbumStandardKt;
import com.disney.wdpro.zootopia_ui_lib.utils.FastClickCheckUtils;
import com.fort.andjni.JniLib0;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 y2\u00020\u00012\u00020\u0002:\u0002yzB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u0018\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u001f\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010 \u001a\u00020\u00052\u0016\u0010\u001f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001eH\u0002¢\u0006\u0004\b \u0010!J/\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00072\u0016\u0010\u001f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001eH\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0005H\u0002¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0005H\u0002¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u000bH\u0002¢\u0006\u0004\b'\u0010(JK\u0010-\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u00072\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001e2\u0014\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001eH\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u000bH\u0002¢\u0006\u0004\b/\u0010(J\u000f\u00100\u001a\u00020\u0007H\u0002¢\u0006\u0004\b0\u0010\tJ\u0019\u00102\u001a\u00020\u00052\b\u00101\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0005H\u0002¢\u0006\u0004\b4\u0010\u0004J\u000f\u00106\u001a\u000205H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0005H\u0002¢\u0006\u0004\b8\u0010\u0004J\u000f\u00109\u001a\u00020\u0007H\u0002¢\u0006\u0004\b9\u0010\tJ\u0017\u0010<\u001a\u00020\u00052\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0005H\u0002¢\u0006\u0004\b>\u0010\u0004J\u0019\u0010A\u001a\u00020\u00052\b\u0010@\u001a\u0004\u0018\u00010?H\u0014¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020\u00052\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FR\"\u0010H\u001a\u00020G8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010O\u001a\u00020N8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010V\u001a\u00020U8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010]\u001a\u00020\\8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u0014\u0010d\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010f\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010h\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010gR\u0018\u0010i\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010gR\u0018\u0010j\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020m0l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010q\u001a\u00020p8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010rR\u001b\u0010x\u001a\u00020s8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w¨\u0006{"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/share/ZootopiaShareActivity;", "Lcom/disney/wdpro/zootopia_ui_lib/base/ZootopiaBaseActivity;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "shareWechatMethod", "", "getTitleForShareToMiniP", "()Ljava/lang/String;", "getThumbUrlForShareToMiniP", "", "isTimeLine", "shareCardImage", "(Z)V", "loadCardImage", "Landroid/graphics/Bitmap;", "sourceBitmap", "setExtensionAreaBackgroundColor", "(Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setCardImageWidthAndHeight", "loadBackGroundImage", "isSuccess", "tips", "showSavePictureToLocalTips", "(ZLjava/lang/String;)V", "Lcom/disney/wdpro/share_lib/shareimpl/ShareBaseImpl;", "shareBaseImpl", "isWXAppInstalled", "(Lcom/disney/wdpro/share_lib/shareimpl/ShareBaseImpl;)Z", "Lkotlin/Function1;", "callback", "getThumbBitmap", "(Lkotlin/jvm/functions/Function1;)V", "thumbUrl", "loadThumb", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "checkStoragePermission", "checkBitmapSource", "isMustShareImageToWechat", "()Z", "isShowLoading", "taskRewordPictureUrl", "success", "failed", "loadTaskRewardPicture", "(ZLjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "isTaskRewardPicture", "getTaskRewardPictureUrl", "bitmap", "saveBitmapToAlbum", "(Landroid/graphics/Bitmap;)V", "showPermissionGuidanceDialog", "Lcom/disney/wdpro/support/permission/setting/SystemSetting;", "getSystemSetting", "()Lcom/disney/wdpro/support/permission/setting/SystemSetting;", "adaptSmallScreen", "getTrackingPageName", "Lcom/disney/wdpro/zootopia_ui_lib/share/ZootopiaShareActivity$ShareType;", "shareType", "trackShareButtonClick", "(Lcom/disney/wdpro/zootopia_ui_lib/share/ZootopiaShareActivity$ShareType;)V", "reportTask", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "Lcom/disney/wdpro/support/acp/ACPUtils;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "Lcom/disney/wdpro/zootopia_ui_lib/authentication/ZootopiaZidInfoManager;", "zidInfoManager", "Lcom/disney/wdpro/zootopia_ui_lib/authentication/ZootopiaZidInfoManager;", "getZidInfoManager", "()Lcom/disney/wdpro/zootopia_ui_lib/authentication/ZootopiaZidInfoManager;", "setZidInfoManager", "(Lcom/disney/wdpro/zootopia_ui_lib/authentication/ZootopiaZidInfoManager;)V", "Lcom/disney/wdpro/zootopia_ui_lib/share/vm/ZootopiaShareViewModel;", "shareViewModel", "Lcom/disney/wdpro/zootopia_ui_lib/share/vm/ZootopiaShareViewModel;", "getShareViewModel", "()Lcom/disney/wdpro/zootopia_ui_lib/share/vm/ZootopiaShareViewModel;", "setShareViewModel", "(Lcom/disney/wdpro/zootopia_ui_lib/share/vm/ZootopiaShareViewModel;)V", "Landroidx/lifecycle/ViewModelProvider$Factory;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "", "mDefaultWHRatio", "F", "mThumbBitmap", "Landroid/graphics/Bitmap;", "mTaskPicture", "mSourceCardImgBitmap", "mSystemSetting", "Lcom/disney/wdpro/support/permission/setting/SystemSetting;", "", "", "mCardImgSize", "[Ljava/lang/Integer;", "Lcom/disney/wdpro/zootopia_ui_lib/databinding/ZootopiaActivityShareBinding;", "mViewBinding", "Lcom/disney/wdpro/zootopia_ui_lib/databinding/ZootopiaActivityShareBinding;", "Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$ShareSettingAcp;", "mShareAcpUtils$delegate", "Lkotlin/Lazy;", "getMShareAcpUtils", "()Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$ShareSettingAcp;", "mShareAcpUtils", "Companion", "ShareType", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaShareActivity extends ZootopiaBaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String SHARE_IMAGE_SAVE_TO_ALBUM = "ZootopiaImageSaveToAlbum";
    public static final String WX_SHARE_TASK_REWARD_PICTURE_LOAD_FAILED = "ZootopiaTaskRewardPictureLoadFailed";
    public static final String WX_SHARE_THUMB_LOAD_FAILED = "ZootopiaThumbLoadFailed";
    public static final String WX_SHARE_UNINSTALLED = "ZootopiaWxUninstalled";
    private static ZootopiaShareImageModel mShareData;

    @Inject
    public ACPUtils acpUtils;
    private Bitmap mSourceCardImgBitmap;
    private SystemSetting mSystemSetting;
    private Bitmap mTaskPicture;
    private Bitmap mThumbBitmap;
    private ZootopiaActivityShareBinding mViewBinding;

    @Inject
    public ZootopiaShareViewModel shareViewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Inject
    public ZootopiaZidInfoManager zidInfoManager;
    private final float mDefaultWHRatio = 0.64737797f;
    private final Integer[] mCardImgSize = {0, 0};

    /* JADX INFO: renamed from: mShareAcpUtils$delegate, reason: from kotlin metadata */
    private final Lazy mShareAcpUtils = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return ZootopiaShareActivity.mShareAcpUtils_delegate$lambda$0(this.f$0);
        }
    });

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/share/ZootopiaShareActivity$Companion;", "", "<init>", "()V", "SHARE_IMAGE_SAVE_TO_ALBUM", "", "WX_SHARE_UNINSTALLED", "WX_SHARE_THUMB_LOAD_FAILED", "WX_SHARE_TASK_REWARD_PICTURE_LOAD_FAILED", "mShareData", "Lcom/disney/wdpro/zootopia_ui_lib/model/share/ZootopiaShareImageModel;", "getMShareData", "()Lcom/disney/wdpro/zootopia_ui_lib/model/share/ZootopiaShareImageModel;", "setMShareData", "(Lcom/disney/wdpro/zootopia_ui_lib/model/share/ZootopiaShareImageModel;)V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "shareData", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context, String shareData) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) ZootopiaShareActivity.class);
            Companion companion = ZootopiaShareActivity.INSTANCE;
            companion.setMShareData(null);
            if (shareData != null) {
                try {
                    ZootopiaHybridData zootopiaHybridData = (ZootopiaHybridData) new Gson().fromJson(shareData, new TypeToken<ZootopiaHybridData<ZootopiaShareImageModel>>() { // from class: com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity$Companion$createIntent$1$1$dataModel$1
                    }.getType());
                    companion.setMShareData(zootopiaHybridData != null ? (ZootopiaShareImageModel) zootopiaHybridData.getData() : null);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return intent;
        }

        public final ZootopiaShareImageModel getMShareData() {
            return ZootopiaShareActivity.mShareData;
        }

        public final void setMShareData(ZootopiaShareImageModel zootopiaShareImageModel) {
            ZootopiaShareActivity.mShareData = zootopiaShareImageModel;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/share/ZootopiaShareActivity$ShareType;", "", "<init>", "(Ljava/lang/String;I)V", "SESSION", "TIMELINE", "SAVETOLOCAL", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum ShareType {
        SESSION,
        TIMELINE,
        SAVETOLOCAL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ShareType.values().length];
            try {
                iArr[ShareType.SESSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ShareType.TIMELINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ShareType.SAVETOLOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity$saveBitmapToAlbum$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity$saveBitmapToAlbum$1", f = "ZootopiaShareActivity.kt", l = {478}, m = "invokeSuspend")
    static final class C04661 extends SuspendLambda implements Function2 {
        final /* synthetic */ Bitmap $bitmap;
        int label;
        final /* synthetic */ ZootopiaShareActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04661(Bitmap bitmap, ZootopiaShareActivity zootopiaShareActivity, Continuation continuation) {
            super(2, continuation);
            this.$bitmap = bitmap;
            this.this$0 = zootopiaShareActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C04661(this.$bitmap, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04661) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0034  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            boolean zBooleanValue;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Bitmap bitmap = this.$bitmap;
                if (bitmap != null) {
                    ComponentActivity componentActivity = this.this$0;
                    this.label = 1;
                    obj = ZootopiaAlbumStandardKt.saveBitmapToAlbum(bitmap, componentActivity, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    ZootopiaShareActivity zootopiaShareActivity = this.this$0;
                    String string = zootopiaShareActivity.getResources().getString(R.string.zootopia_share_save_local_album_success);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    zootopiaShareActivity.showSavePictureToLocalTips(true, string);
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            zBooleanValue = ((Boolean) obj).booleanValue();
            if (zBooleanValue) {
                ZootopiaShareActivity zootopiaShareActivity2 = this.this$0;
                String string2 = zootopiaShareActivity2.getResources().getString(R.string.zootopia_share_save_local_album_success);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                zootopiaShareActivity2.showSavePictureToLocalTips(true, string2);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity$setExtensionAreaBackgroundColor$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity$setExtensionAreaBackgroundColor$2", f = "ZootopiaShareActivity.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Bitmap $sourceBitmap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Bitmap bitmap, Continuation continuation) {
            super(2, continuation);
            this.$sourceBitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ZootopiaShareActivity.this.new AnonymousClass2(this.$sourceBitmap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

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
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int screenRealWidth = DensityUtils.INSTANCE.getScreenRealWidth(ZootopiaShareActivity.this);
            int iIntValue = ZootopiaShareActivity.this.mCardImgSize[0].intValue();
            int iIntValue2 = ZootopiaShareActivity.this.mCardImgSize[1].intValue();
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(this.$sourceBitmap, iIntValue, iIntValue2, true);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
            Bitmap.Config config = bitmapCreateScaledBitmap.getConfig();
            Intrinsics.checkNotNull(config);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(screenRealWidth, iIntValue2, config);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.drawColor(ZootopiaShareActivity.this.getColor(android.R.color.white));
            canvas.drawBitmap(bitmapCreateScaledBitmap, (screenRealWidth - iIntValue) / 2.0f, 0.0f, (Paint) null);
            bitmapCreateScaledBitmap.recycle();
            return bitmapCreateBitmap;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void adaptSmallScreen() {
        final boolean zIsSimpleChinese = LanguageChangeManager.INSTANCE.isSimpleChinese(this);
        ZootopiaActivityShareBinding zootopiaActivityShareBinding = this.mViewBinding;
        if (zootopiaActivityShareBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
            zootopiaActivityShareBinding = null;
        }
        zootopiaActivityShareBinding.getRoot().post(new Runnable() { // from class: com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                ZootopiaShareActivity.adaptSmallScreen$lambda$18(this.f$0, zIsSimpleChinese);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void adaptSmallScreen$lambda$18(ZootopiaShareActivity zootopiaShareActivity, boolean z) {
        int iDipToPx;
        DensityUtils densityUtils = DensityUtils.INSTANCE;
        int iDipToPx2 = densityUtils.dipToPx(zootopiaShareActivity, 68.0f);
        float f = z ? 34.0f : 24.0f;
        ZootopiaActivityShareBinding zootopiaActivityShareBinding = zootopiaShareActivity.mViewBinding;
        ZootopiaActivityShareBinding zootopiaActivityShareBinding2 = null;
        if (zootopiaActivityShareBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
            zootopiaActivityShareBinding = null;
        }
        int top = zootopiaActivityShareBinding.ivShareImage.getTop();
        int iDipToPx3 = 0;
        if (top < 0) {
            top = 0;
        }
        if (top < iDipToPx2) {
            int i = iDipToPx2 - top;
            float f2 = f + 25.0f;
            float f3 = i;
            iDipToPx = densityUtils.dipToPx(zootopiaShareActivity, 25.0f) - ((int) ((25.0f / f2) * f3));
            if (iDipToPx < 0) {
                iDipToPx = 0;
            }
            int iDipToPx4 = densityUtils.dipToPx(zootopiaShareActivity, f) - ((int) (f3 * (f / f2)));
            if (iDipToPx4 >= 0) {
                iDipToPx3 = iDipToPx4;
            }
        } else {
            iDipToPx = densityUtils.dipToPx(zootopiaShareActivity, 25.0f);
            iDipToPx3 = densityUtils.dipToPx(zootopiaShareActivity, f);
        }
        ZootopiaActivityShareBinding zootopiaActivityShareBinding3 = zootopiaShareActivity.mViewBinding;
        if (zootopiaActivityShareBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
            zootopiaActivityShareBinding3 = null;
        }
        AppCompatImageView appCompatImageView = zootopiaActivityShareBinding3.ivShareImage;
        ZootopiaActivityShareBinding zootopiaActivityShareBinding4 = zootopiaShareActivity.mViewBinding;
        if (zootopiaActivityShareBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
            zootopiaActivityShareBinding4 = null;
        }
        ViewGroup.LayoutParams layoutParams = zootopiaActivityShareBinding4.ivShareImage.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = iDipToPx;
        appCompatImageView.setLayoutParams(layoutParams2);
        ZootopiaActivityShareBinding zootopiaActivityShareBinding5 = zootopiaShareActivity.mViewBinding;
        if (zootopiaActivityShareBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
            zootopiaActivityShareBinding5 = null;
        }
        LinearLayoutCompat linearLayoutCompat = zootopiaActivityShareBinding5.llBottomShareContainer;
        ZootopiaActivityShareBinding zootopiaActivityShareBinding6 = zootopiaShareActivity.mViewBinding;
        if (zootopiaActivityShareBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
        } else {
            zootopiaActivityShareBinding2 = zootopiaActivityShareBinding6;
        }
        ViewGroup.LayoutParams layoutParams3 = zootopiaActivityShareBinding2.llBottomShareContainer.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = iDipToPx3;
        linearLayoutCompat.setLayoutParams(layoutParams4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkBitmapSource() {
        if (isTaskRewardPicture()) {
            loadTaskRewardPicture(true, getTaskRewardPictureUrl(), new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ZootopiaShareActivity.checkBitmapSource$lambda$14(this.f$0, (Bitmap) obj);
                }
            }, new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ZootopiaShareActivity.checkBitmapSource$lambda$15((String) obj);
                }
            });
        } else {
            saveBitmapToAlbum(this.mSourceCardImgBitmap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit checkBitmapSource$lambda$14(ZootopiaShareActivity zootopiaShareActivity, Bitmap it) {
        Intrinsics.checkNotNullParameter(it, "it");
        zootopiaShareActivity.saveBitmapToAlbum(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit checkBitmapSource$lambda$15(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void checkStoragePermission() {
        if ((AndroidVersionUtil.isTiramisuOrAbove() || !PermissionUtils.storageGranted(this, new DoubleChecker())) && !(AndroidVersionUtil.isTiramisuOrAbove() && PermissionUtils.imageGranted(this, new DoubleChecker()))) {
            AndPermission.with((Activity) this).permission((String[][]) Arrays.copyOf(new String[][]{AndroidVersionUtil.isTiramisuOrAbove() ? Permission.Group.IMAGE : Permission.Group.STORAGE}, 1)).onGranted(new Action() { // from class: com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity$$ExternalSyntheticLambda6
                @Override // com.disney.wdpro.support.permission.action.Action
                public final void onAction(List list) {
                    this.f$0.checkBitmapSource();
                }
            }).onDenied(new Action() { // from class: com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity$$ExternalSyntheticLambda7
                @Override // com.disney.wdpro.support.permission.action.Action
                public final void onAction(List list) {
                    ZootopiaShareActivity.checkStoragePermission$lambda$13(this.f$0, list);
                }
            }).setWithoutPermissionModel(true).start();
        } else {
            checkBitmapSource();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void checkStoragePermission$lambda$13(ZootopiaShareActivity zootopiaShareActivity, List list) {
        if (FinderUtils.INSTANCE.hasPermission(zootopiaShareActivity, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            zootopiaShareActivity.checkBitmapSource();
        } else if (AndPermission.hasAlwaysDeniedPermission((Activity) zootopiaShareActivity, (List<String>) list)) {
            zootopiaShareActivity.showPermissionGuidanceDialog();
        }
    }

    public static final Intent createIntent(Context context, String str) {
        return INSTANCE.createIntent(context, str);
    }

    private final ZootopiaExpansionAcpUtils.ShareSettingAcp getMShareAcpUtils() {
        return (ZootopiaExpansionAcpUtils.ShareSettingAcp) this.mShareAcpUtils.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final SystemSetting getSystemSetting() {
        if (this.mSystemSetting == null) {
            this.mSystemSetting = new SystemSetting(this);
        }
        SystemSetting systemSetting = this.mSystemSetting;
        Intrinsics.checkNotNull(systemSetting);
        return systemSetting;
    }

    private final String getTaskRewardPictureUrl() {
        String shareImgUrl;
        ZootopiaShareImageModel zootopiaShareImageModel = mShareData;
        return (zootopiaShareImageModel == null || (shareImgUrl = zootopiaShareImageModel.getShareImgUrl()) == null) ? "" : shareImgUrl;
    }

    private final void getThumbBitmap(Function1 callback) {
        Bitmap bitmap = this.mThumbBitmap;
        if (bitmap == null) {
            loadThumb(getThumbUrlForShareToMiniP(), callback);
        } else if (callback != null) {
            Intrinsics.checkNotNull(bitmap);
            callback.invoke(bitmap);
        }
    }

    private final String getThumbUrlForShareToMiniP() {
        String type;
        ZootopiaShareImageModel zootopiaShareImageModel = mShareData;
        if (zootopiaShareImageModel == null || (type = zootopiaShareImageModel.getType()) == null) {
            type = "";
        }
        if (type.length() <= 0) {
            return getMShareAcpUtils().getThumb();
        }
        String lowerCase = type.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return Intrinsics.areEqual(lowerCase, "ztv") ? getMShareAcpUtils().getZtvShareThumb() : getMShareAcpUtils().getThumb();
    }

    private final String getTitleForShareToMiniP() {
        String type;
        ZootopiaShareImageModel zootopiaShareImageModel = mShareData;
        if (zootopiaShareImageModel == null || (type = zootopiaShareImageModel.getType()) == null) {
            type = "";
        }
        if (type.length() <= 0) {
            String string = getResources().getString(R.string.zootopia_share_default_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String lowerCase = type.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (Intrinsics.areEqual(lowerCase, "ztv")) {
            return getMShareAcpUtils().getZtvShareTitle();
        }
        String string2 = getResources().getString(R.string.zootopia_share_default_title);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    private final String getTrackingPageName() {
        String type;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        ZootopiaShareImageModel zootopiaShareImageModel = mShareData;
        if (zootopiaShareImageModel == null || (type = zootopiaShareImageModel.getType()) == null) {
            type = "";
        }
        String str = String.format(ZootopiaUIAnalyticsConstants.PROPERTY_VALUE_TOOLS_ZOOTOPIA_HUB_SHARE, Arrays.copyOf(new Object[]{type}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final boolean isMustShareImageToWechat() {
        ZootopiaShareImageModel zootopiaShareImageModel = mShareData;
        if (zootopiaShareImageModel != null) {
            return Intrinsics.areEqual(zootopiaShareImageModel.getShareImageToWechat(), Boolean.TRUE);
        }
        return false;
    }

    private final boolean isTaskRewardPicture() {
        return getTaskRewardPictureUrl().length() > 0;
    }

    private final boolean isWXAppInstalled(ShareBaseImpl shareBaseImpl) {
        if (!shareBaseImpl.isWXAppInstalled()) {
            new MulanBanner.Builder(getResources().getString(com.disney.wdpro.share_lib.R.string.wx_uninstall_tips), WX_SHARE_UNINSTALLED, this).setAutoCancelTime(2000).setBannerType(MulanBanner.BannerType.ERROR).show();
        }
        return shareBaseImpl.isWXAppInstalled();
    }

    private final void loadBackGroundImage() {
        ZootopiaActivityShareBinding zootopiaActivityShareBinding = this.mViewBinding;
        if (zootopiaActivityShareBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
            zootopiaActivityShareBinding = null;
        }
        zootopiaActivityShareBinding.ivBackground.setImageResource(R.mipmap.zootopia_background_share_page);
    }

    private final void loadCardImage() {
        String imgData;
        setCardImageWidthAndHeight();
        ZootopiaShareImageModel zootopiaShareImageModel = mShareData;
        if (zootopiaShareImageModel == null || (imgData = zootopiaShareImageModel.getImgData()) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new ZootopiaShareActivity$loadCardImage$1$1(imgData, this, null), 3, null);
    }

    private final void loadTaskRewardPicture(final boolean isShowLoading, String taskRewordPictureUrl, final Function1 success, final Function1 failed) {
        Bitmap bitmap = this.mTaskPicture;
        if (bitmap == null) {
            if (isShowLoading) {
                showLoading();
            }
            Glide.with(this).asBitmap().load(taskRewordPictureUrl).into(new CustomTarget<Bitmap>() { // from class: com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity.loadTaskRewardPicture.1
                @Override // com.bumptech.glide.request.target.Target
                public void onLoadCleared(Drawable placeholder) {
                    if (isShowLoading) {
                        this.dismissLoading();
                    }
                    Function1 function1 = failed;
                    if (function1 != null) {
                        function1.invoke("error onLoadCleared");
                    }
                }

                @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(Drawable errorDrawable) {
                    if (isShowLoading) {
                        this.dismissLoading();
                    }
                    Function1 function1 = failed;
                    if (function1 != null) {
                        function1.invoke("error onLoadFailed");
                    }
                }

                public void onResourceReady(Bitmap resource, Transition<? super Bitmap> transition) {
                    Intrinsics.checkNotNullParameter(resource, "resource");
                    if (isShowLoading) {
                        this.dismissLoading();
                    }
                    this.mTaskPicture = resource;
                    Function1 function1 = success;
                    if (function1 != null) {
                        function1.invoke(resource);
                    }
                }

                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                }
            });
        } else if (success != null) {
            Intrinsics.checkNotNull(bitmap);
            success.invoke(bitmap);
        }
    }

    private final void loadThumb(String thumbUrl, final Function1 callback) {
        Glide.with(this).asBitmap().load(thumbUrl).into(new CustomTarget<Bitmap>() { // from class: com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity.loadThumb.1
            @Override // com.bumptech.glide.request.target.Target
            public void onLoadCleared(Drawable placeholder) {
            }

            @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
            public void onLoadFailed(Drawable errorDrawable) {
                Function1 function1 = callback;
                if (function1 != null) {
                    function1.invoke(null);
                }
            }

            public void onResourceReady(Bitmap resource, Transition<? super Bitmap> transition) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                ZootopiaShareActivity.this.mThumbBitmap = resource;
                Function1 function1 = callback;
                if (function1 != null) {
                    function1.invoke(resource);
                }
            }

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ZootopiaExpansionAcpUtils.ShareSettingAcp mShareAcpUtils_delegate$lambda$0(ZootopiaShareActivity zootopiaShareActivity) {
        return new ZootopiaExpansionAcpUtils.ShareSettingAcp(zootopiaShareActivity.getAcpUtils());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onClick$lambda$1(ShareImageImpl shareImageImpl, ZootopiaShareActivity zootopiaShareActivity, Bitmap it) {
        Intrinsics.checkNotNullParameter(it, "it");
        shareImageImpl.setImage(it).setThumbImage(it).shareToTimeline();
        zootopiaShareActivity.reportTask();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onClick$lambda$2(ZootopiaShareActivity zootopiaShareActivity, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String shareErrorContent = zootopiaShareActivity.getMShareAcpUtils().getShareErrorContent();
        if (shareErrorContent.length() > 0) {
            new MulanBanner.Builder(shareErrorContent, WX_SHARE_TASK_REWARD_PICTURE_LOAD_FAILED, zootopiaShareActivity).setAutoCancelTime(2000).setBannerType(MulanBanner.BannerType.ERROR).show();
        }
        return Unit.INSTANCE;
    }

    private final void reportTask() {
        ZootopiaShareImageModel zootopiaShareImageModel = mShareData;
        String taskId = zootopiaShareImageModel != null ? zootopiaShareImageModel.getTaskId() : null;
        if (taskId == null || taskId.length() == 0) {
            ZootopiaShareImageModel zootopiaShareImageModel2 = mShareData;
            String subTaskId = zootopiaShareImageModel2 != null ? zootopiaShareImageModel2.getSubTaskId() : null;
            if (subTaskId == null || subTaskId.length() == 0) {
                ZootopiaShareImageModel zootopiaShareImageModel3 = mShareData;
                String subTaskType = zootopiaShareImageModel3 != null ? zootopiaShareImageModel3.getSubTaskType() : null;
                if (subTaskType == null || subTaskType.length() == 0) {
                    return;
                }
            }
        }
        ZootopiaShareViewModel shareViewModel = getShareViewModel();
        ZootopiaShareImageModel zootopiaShareImageModel4 = mShareData;
        String taskId2 = zootopiaShareImageModel4 != null ? zootopiaShareImageModel4.getTaskId() : null;
        ZootopiaShareImageModel zootopiaShareImageModel5 = mShareData;
        String subTaskId2 = zootopiaShareImageModel5 != null ? zootopiaShareImageModel5.getSubTaskId() : null;
        ZootopiaShareImageModel zootopiaShareImageModel6 = mShareData;
        shareViewModel.reportTask(taskId2, subTaskId2, zootopiaShareImageModel6 != null ? zootopiaShareImageModel6.getSubTaskType() : null);
    }

    private final void saveBitmapToAlbum(Bitmap bitmap) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C04661(bitmap, this, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setCardImageWidthAndHeight() {
        Float imgHeight;
        Float imgWidth;
        DensityUtils densityUtils = DensityUtils.INSTANCE;
        int screenRealWidth = densityUtils.getScreenRealWidth(this) - densityUtils.dipToPx(this, 16.0f);
        int iDipToPx = (int) (screenRealWidth / this.mDefaultWHRatio);
        ZootopiaShareImageModel zootopiaShareImageModel = mShareData;
        if (zootopiaShareImageModel != null && (imgWidth = zootopiaShareImageModel.getImgWidth()) != null) {
            float fFloatValue = imgWidth.floatValue();
            if (fFloatValue > 0.0f) {
                screenRealWidth = densityUtils.dipToPx(this, fFloatValue);
            }
        }
        ZootopiaShareImageModel zootopiaShareImageModel2 = mShareData;
        if (zootopiaShareImageModel2 != null && (imgHeight = zootopiaShareImageModel2.getImgHeight()) != null) {
            float fFloatValue2 = imgHeight.floatValue();
            if (fFloatValue2 > 0.0f) {
                iDipToPx = densityUtils.dipToPx(this, fFloatValue2);
            }
        }
        ZootopiaActivityShareBinding zootopiaActivityShareBinding = this.mViewBinding;
        ZootopiaActivityShareBinding zootopiaActivityShareBinding2 = null;
        if (zootopiaActivityShareBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
            zootopiaActivityShareBinding = null;
        }
        ViewGroup.LayoutParams layoutParams = zootopiaActivityShareBinding.ivShareImage.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = screenRealWidth;
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = iDipToPx;
        ZootopiaActivityShareBinding zootopiaActivityShareBinding3 = this.mViewBinding;
        if (zootopiaActivityShareBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
        } else {
            zootopiaActivityShareBinding2 = zootopiaActivityShareBinding3;
        }
        zootopiaActivityShareBinding2.ivShareImage.setLayoutParams(layoutParams2);
        this.mCardImgSize[0] = Integer.valueOf(screenRealWidth);
        this.mCardImgSize[1] = Integer.valueOf(iDipToPx);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object setExtensionAreaBackgroundColor(Bitmap bitmap, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(bitmap, null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void shareCardImage(boolean isTimeLine) {
        Bitmap bitmap = this.mSourceCardImgBitmap;
        if (bitmap != null) {
            ShareImageImpl shareImageImplWithImage = ShareOperation.withImage(this);
            Intrinsics.checkNotNull(shareImageImplWithImage);
            if (isWXAppInstalled(shareImageImplWithImage)) {
                shareImageImplWithImage.setImage(bitmap).setThumbImage(bitmap);
                if (isTimeLine) {
                    shareImageImplWithImage.shareToTimeline();
                } else {
                    shareImageImplWithImage.shareToSession();
                }
                reportTask();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void shareWechatMethod() {
        try {
            try {
                if (isTaskRewardPicture()) {
                    final ShareImageImpl shareImageImplWithImage = ShareOperation.withImage(this);
                    Intrinsics.checkNotNull(shareImageImplWithImage);
                    if (isWXAppInstalled(shareImageImplWithImage)) {
                        loadTaskRewardPicture(true, getTaskRewardPictureUrl(), new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ZootopiaShareActivity.shareWechatMethod$lambda$3(shareImageImplWithImage, this, (Bitmap) obj);
                            }
                        }, new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ZootopiaShareActivity.shareWechatMethod$lambda$4(this.f$0, (String) obj);
                            }
                        });
                    }
                } else if (isMustShareImageToWechat()) {
                    shareCardImage(false);
                } else {
                    getThumbBitmap(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ZootopiaShareActivity.shareWechatMethod$lambda$6(this.f$0, (Bitmap) obj);
                        }
                    });
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            trackShareButtonClick(ShareType.SESSION);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit shareWechatMethod$lambda$3(ShareImageImpl shareImageImpl, ZootopiaShareActivity zootopiaShareActivity, Bitmap it) {
        Intrinsics.checkNotNullParameter(it, "it");
        shareImageImpl.setImage(it).setThumbImage(it).shareToSession();
        zootopiaShareActivity.reportTask();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit shareWechatMethod$lambda$4(ZootopiaShareActivity zootopiaShareActivity, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String shareErrorContent = zootopiaShareActivity.getMShareAcpUtils().getShareErrorContent();
        if (shareErrorContent.length() > 0) {
            new MulanBanner.Builder(shareErrorContent, WX_SHARE_TASK_REWARD_PICTURE_LOAD_FAILED, zootopiaShareActivity).setAutoCancelTime(2000).setBannerType(MulanBanner.BannerType.ERROR).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit shareWechatMethod$lambda$6(ZootopiaShareActivity zootopiaShareActivity, Bitmap bitmap) {
        String description;
        String path;
        if (bitmap != null) {
            ShareMiniProgramImpl shareMiniProgramImplWithMiniProgram = ShareOperation.withMiniProgram(zootopiaShareActivity);
            Intrinsics.checkNotNull(shareMiniProgramImplWithMiniProgram);
            if (zootopiaShareActivity.isWXAppInstalled(shareMiniProgramImplWithMiniProgram) && zootopiaShareActivity.getMShareAcpUtils().getMiniprogramID().length() > 0) {
                ShareMiniProgramImpl title = shareMiniProgramImplWithMiniProgram.setMiniProgramID(zootopiaShareActivity.getMShareAcpUtils().getMiniprogramID()).setTitle(zootopiaShareActivity.getTitleForShareToMiniP());
                ZootopiaShareImageModel zootopiaShareImageModel = mShareData;
                String str = "";
                if (zootopiaShareImageModel == null || (description = zootopiaShareImageModel.getDescription()) == null) {
                    description = "";
                }
                ShareMiniProgramImpl description2 = title.setDescription(description);
                String miniProgramType = zootopiaShareActivity.getMShareAcpUtils().getMiniProgramType();
                if (Intrinsics.areEqual(miniProgramType, "1")) {
                    description2.setTypeTest();
                } else if (Intrinsics.areEqual(miniProgramType, "2")) {
                    description2.setTypePreview();
                } else {
                    description2.setTypeRelease();
                }
                ShareMiniProgramImpl thumbImage = description2.setThumbImage(bitmap);
                ZootopiaShareImageModel zootopiaShareImageModel2 = mShareData;
                if (zootopiaShareImageModel2 != null && (path = zootopiaShareImageModel2.getPath()) != null) {
                    str = path;
                }
                thumbImage.setMiniProgramPath(str).setWebpageUrl(zootopiaShareActivity.getMShareAcpUtils().getWebpageUrl()).shareToSession();
                zootopiaShareActivity.reportTask();
            }
        } else {
            String shareErrorContent = zootopiaShareActivity.getMShareAcpUtils().getShareErrorContent();
            if (shareErrorContent.length() > 0) {
                new MulanBanner.Builder(shareErrorContent, WX_SHARE_THUMB_LOAD_FAILED, zootopiaShareActivity).setAutoCancelTime(2000).setBannerType(MulanBanner.BannerType.ERROR).show();
            }
        }
        return Unit.INSTANCE;
    }

    private final void showPermissionGuidanceDialog() {
        getSystemSetting().showSetting("", getResources().getString(R.string.zootopia_guide_permission_tip));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showSavePictureToLocalTips(boolean isSuccess, String tips) {
        new MulanBanner.Builder(tips, SHARE_IMAGE_SAVE_TO_ALBUM, this).setAutoCancelTime(2000).setBannerType(isSuccess ? MulanBanner.BannerType.SUCCESS : MulanBanner.BannerType.ERROR).show();
    }

    private final void trackShareButtonClick(ShareType shareType) {
        String str;
        int i = WhenMappings.$EnumSwitchMapping$0[shareType.ordinal()];
        if (i == 1) {
            str = ZootopiaUIAnalyticsConstants.PROPERTY_VALUE_WECHAT_FRIEND;
        } else if (i == 2) {
            str = ZootopiaUIAnalyticsConstants.PROPERTY_VALUE_WECHAT_PYQ;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str = ZootopiaUIAnalyticsConstants.PROPERTY_VALUE_SAVE_TO_ALBUM;
        }
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
        ZootopiaAnalyticsStandardKt.createAnalyticsBuilder(ZootopiaUIAnalyticsConstants.EVENT_ZOOTOPIA_SHARE_CTA_CLICK, analyticsHelper).addZootopiaHubScreenTypeProperty().addPageNameProperty(getTrackingPageName()).addCtaNameProperty(str).addZootopiaIDProperty(getZidInfoManager().getZid()).track();
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final ZootopiaShareViewModel getShareViewModel() {
        ZootopiaShareViewModel zootopiaShareViewModel = this.shareViewModel;
        if (zootopiaShareViewModel != null) {
            return zootopiaShareViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("shareViewModel");
        return null;
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final ZootopiaZidInfoManager getZidInfoManager() {
        ZootopiaZidInfoManager zootopiaZidInfoManager = this.zidInfoManager;
        if (zootopiaZidInfoManager != null) {
            return zootopiaZidInfoManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("zidInfoManager");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    @SensorsDataInstrumented
    public void onClick(View v) {
        NBSActionInstrumentation.onClickEventEnter(v);
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        if (id == R.id.ivShareWeChat) {
            if (FastClickCheckUtils.isFastClick()) {
                SensorsDataAutoTrackHelper.trackViewOnClick(v);
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            shareWechatMethod();
        } else if (id == R.id.ivShareWxTimeLine) {
            if (FastClickCheckUtils.isFastClick()) {
                SensorsDataAutoTrackHelper.trackViewOnClick(v);
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            try {
                try {
                    if (isTaskRewardPicture()) {
                        final ShareImageImpl shareImageImplWithImage = ShareOperation.withImage(this);
                        Intrinsics.checkNotNull(shareImageImplWithImage);
                        if (isWXAppInstalled(shareImageImplWithImage)) {
                            loadTaskRewardPicture(true, getTaskRewardPictureUrl(), new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ZootopiaShareActivity.onClick$lambda$1(shareImageImplWithImage, this, (Bitmap) obj);
                                }
                            }, new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ZootopiaShareActivity.onClick$lambda$2(this.f$0, (String) obj);
                                }
                            });
                        }
                    } else {
                        shareCardImage(true);
                    }
                } catch (Exception e) {
                    ExceptionHandler.normal(e).handleException();
                }
                trackShareButtonClick(ShareType.TIMELINE);
            } finally {
                trackShareButtonClick(ShareType.TIMELINE);
                SensorsDataAutoTrackHelper.trackViewOnClick(v);
                NBSActionInstrumentation.onClickEventExit();
            }
        } else if (id == R.id.ivSavaToLocal) {
            if (FastClickCheckUtils.isFastClick()) {
                SensorsDataAutoTrackHelper.trackViewOnClick(v);
                NBSActionInstrumentation.onClickEventExit();
            } else {
                checkStoragePermission();
                trackShareButtonClick(ShareType.SAVETOLOCAL);
            }
        } else if (id == R.id.flBack) {
            finish();
        }
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.base.ZootopiaBaseActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(ZootopiaShareActivity.class, this, savedInstanceState, 55);
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setShareViewModel(ZootopiaShareViewModel zootopiaShareViewModel) {
        Intrinsics.checkNotNullParameter(zootopiaShareViewModel, "<set-?>");
        this.shareViewModel = zootopiaShareViewModel;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }

    public final void setZidInfoManager(ZootopiaZidInfoManager zootopiaZidInfoManager) {
        Intrinsics.checkNotNullParameter(zootopiaZidInfoManager, "<set-?>");
        this.zidInfoManager = zootopiaZidInfoManager;
    }
}
