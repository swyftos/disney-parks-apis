package com.disney.wdpro.shdr_binding_lib.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.scanner.zxing.client.CaptureFragment;
import com.disney.wdpro.scanner.zxing.client.camera.FrontLightMode;
import com.disney.wdpro.scanner.zxing.client.interfaces.ScanCallback;
import com.disney.wdpro.scanner.zxing.client.managers.ScanAreaManagerImpl;
import com.disney.wdpro.shdr_binding_lib.BindingEnvironment;
import com.disney.wdpro.shdr_binding_lib.BindingNavigationEntriesProvider;
import com.disney.wdpro.shdr_binding_lib.action.BindingActionKt;
import com.disney.wdpro.shdr_binding_lib.action.BindingActionLauncher;
import com.disney.wdpro.shdr_binding_lib.activities.InputNumberActivity;
import com.disney.wdpro.shdr_binding_lib.activities.ScanActivity;
import com.disney.wdpro.shdr_binding_lib.analytics.ScanAnalyticsConstants;
import com.disney.wdpro.shdr_binding_lib.di.BindingUIComponentProvider;
import com.disney.wdpro.shdr_binding_lib.util.ScanUtil;
import com.disney.wdpro.shdr_binding_lib.util.ScanUtilKt;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.FeatureValue;
import com.disney.wdpro.support.acp.model.GeneralSetting;
import com.disney.wdpro.support.acp.model.ScanFeatureType;
import com.disney.wdpro.support.anim.SlidingUpAnimation;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.permission.AndPermission;
import com.disney.wdpro.support.permission.Permission;
import com.disney.wdpro.support.permission.PermissionUtils;
import com.disney.wdpro.support.permission.action.Action;
import com.disney.wdpro.support.permission.checker.DoubleChecker;
import com.disney.wdpro.support.permission.checker.StandardChecker;
import com.disney.wdpro.support.permission.model.PermissionModel;
import com.disney.wdpro.support.permission.setting.SystemSetting;
import com.disney.wdpro.support.util.AndroidVersionUtil;
import com.disney.wdpro.support.util.FastClick;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.google.common.collect.Maps;
import com.google.zxing.Result;
import com.mobile.auth.gatewayauth.Constant;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 g2\u00020\u0001:\u0003ghiB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010CH\u0016J&\u0010D\u001a\u0004\u0018\u00010\u000b2\u0006\u0010E\u001a\u00020F2\b\u0010G\u001a\u0004\u0018\u00010H2\b\u0010B\u001a\u0004\u0018\u00010CH\u0016J\b\u0010I\u001a\u00020AH\u0016J\b\u0010J\u001a\u00020AH\u0016J\"\u0010K\u001a\u00020A2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020M2\b\u0010O\u001a\u0004\u0018\u00010PH\u0016J\u0006\u0010Q\u001a\u00020AJ\b\u0010R\u001a\u00020AH\u0002J\u0018\u0010S\u001a\u00020A2\u0006\u0010T\u001a\u00020\u001d2\u0006\u0010U\u001a\u00020\u001dH\u0002J\b\u0010V\u001a\u00020!H\u0002J\u0010\u0010W\u001a\u00020A2\u0006\u0010T\u001a\u00020\u001dH\u0002J\u0010\u0010X\u001a\u00020A2\u0006\u0010Y\u001a\u00020MH\u0002J\u0010\u0010Z\u001a\u00020A2\u0006\u0010Y\u001a\u00020MH\u0002J\b\u0010]\u001a\u00020AH\u0002J\b\u0010^\u001a\u00020AH\u0002J\b\u0010_\u001a\u00020AH\u0002J\b\u0010`\u001a\u00020AH\u0002J\b\u0010a\u001a\u00020AH\u0002J\b\u0010b\u001a\u00020\u001dH\u0016J\b\u0010c\u001a\u00020AH\u0002J\u0010\u0010d\u001a\u00020A2\u0006\u0010e\u001a\u00020\u001dH\u0002J\b\u0010f\u001a\u00020\u001dH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010(\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001e\u0010.\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001e\u00104\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001e\u0010:\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u000e\u0010[\u001a\u00020\\X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006j"}, d2 = {"Lcom/disney/wdpro/shdr_binding_lib/fragments/ScanFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "systemSetting", "Lcom/disney/wdpro/support/permission/setting/SystemSetting;", "vibrator", "Landroid/os/Vibrator;", "navigator", "Lcom/disney/wdpro/aligator/Navigator;", "rootView", "Landroid/view/View;", "topTipsText", "Landroid/widget/TextView;", "bottomTipsText", "topTipsCountText", "scanButtonFrameLayout", "Landroid/widget/FrameLayout;", "torchLayout", "Landroid/widget/LinearLayout;", "torchImageView", "Landroid/widget/ImageView;", "inputLayout", "manualEntryTextView", "albumLayout", "albumImageView", "completeScan", "Landroid/widget/Button;", "bindingActionValue", "", "scanVidList", "", "isFlashOn", "", "scanFragment", "Lcom/disney/wdpro/scanner/zxing/client/CaptureFragment;", "bindingActionLauncher", "Lcom/disney/wdpro/shdr_binding_lib/action/BindingActionLauncher;", "scanViewModel", "Lcom/disney/wdpro/shdr_binding_lib/fragments/ScanViewModel;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "navigationEntriesProvider", "Lcom/disney/wdpro/shdr_binding_lib/BindingNavigationEntriesProvider;", "getNavigationEntriesProvider", "()Lcom/disney/wdpro/shdr_binding_lib/BindingNavigationEntriesProvider;", "setNavigationEntriesProvider", "(Lcom/disney/wdpro/shdr_binding_lib/BindingNavigationEntriesProvider;)V", "environment", "Lcom/disney/wdpro/shdr_binding_lib/BindingEnvironment;", "getEnvironment", "()Lcom/disney/wdpro/shdr_binding_lib/BindingEnvironment;", "setEnvironment", "(Lcom/disney/wdpro/shdr_binding_lib/BindingEnvironment;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onStart", "onPause", "onActivityResult", Constant.LOGIN_ACTIVITY_REQUEST_CODE, "", com.unionpay.tsmservice.mini.data.Constant.KEY_RESULT_CODE, "data", "Landroid/content/Intent;", "setBackResultWithErrorClickBack", "displayScannerView", "scanResultForward", "scanResult", "bindMethod", "isMultiScanLayoutShow", "multiScanFlow", "updateTopTipsCountText", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "updateBottomTipsText", "exceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "updateTorchButtonBg", "checkCameraPermission", "showInputNumberActivity", "checkAlbumPermission", "openAlbum", "getAnalyticsPageName", "analyticsCompleteCtaClickEvent", "analyticsBtnClickEvent", "ctaName", "getTrackingEntryPoint", "Companion", "ScannerAreaManager", "ScannerCallBack", "shdr-binding-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ScanFragment extends BaseFragment {
    private static final int BANNER_DELAY_TIME = 3000;
    public static final String BIND_METHOD = "bind_method";
    private static final int CODE_INPUT_NUMBER = 20;
    private static final int DEFAULT_MAX_COUNT = 1;
    private static final String EXTRA_SCAN_FAILED_ERROR = "Error";
    private static final String EXTRA_SCAN_FAILED_REASON = "FAILED_REASON";
    public static final String EXTRA_SCAN_RESULT = "ENTITLEMENT_ID";
    public static final String KEY_ENTRY_POINT = "entryPoint";
    public static final String KEY_FEATURE = "feature";
    public static final String KEY_INPUT_NUMBER = "key_input_number";
    public static final String KEY_MAX_COUNT_OF_SCAN = "key_max_count_of_scan";
    private static final long MIN_INTERVAL_VALUE_CLICK = 1500;
    private static final String NEED_TO_DISPLAY_ALBUM_SETTING_DIALOG = "key_need_to_display_album_setting_dialog";
    private static final String NEED_TO_DISPLAY_CAMERA_SETTING_DIALOG = "key_need_to_display_camera_setting_dialog";
    private static final int REQUEST_IMAGE_CODE = 21;
    private static final String SCANNER_FRAG_TAG = "ScannerFragment";
    public static final String SERVICE_URL_ACTION_PARAM = "bind";
    private static final long VIBRATOR_TIME = 400;

    @Inject
    public ACPUtils acpUtils;
    private ImageView albumImageView;
    private LinearLayout albumLayout;
    private BindingActionLauncher bindingActionLauncher;
    private TextView bottomTipsText;
    private Button completeScan;

    @Inject
    public BindingEnvironment environment;
    private LinearLayout inputLayout;
    private boolean isFlashOn;
    private TextView manualEntryTextView;

    @Inject
    public BindingNavigationEntriesProvider navigationEntriesProvider;
    private Navigator navigator;
    private View rootView;
    private FrameLayout scanButtonFrameLayout;
    private CaptureFragment scanFragment;
    private ScanViewModel scanViewModel;
    private SystemSetting systemSetting;
    private TextView topTipsCountText;
    private TextView topTipsText;
    private ImageView torchImageView;
    private LinearLayout torchLayout;
    private Vibrator vibrator;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;
    private String bindingActionValue = "";
    private List<String> scanVidList = new ArrayList();
    private final CoroutineExceptionHandler exceptionHandler = new ScanFragment$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key);

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/shdr_binding_lib/fragments/ScanFragment$ScannerAreaManager;", "Lcom/disney/wdpro/scanner/zxing/client/managers/ScanAreaManagerImpl;", "<init>", "(Lcom/disney/wdpro/shdr_binding_lib/fragments/ScanFragment;)V", "getScanAreaBackgroundDrawable", "", "shdr-binding-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ScannerAreaManager extends ScanAreaManagerImpl {
        public ScannerAreaManager() {
            super(1.0f, 1.0f);
        }

        @Override // com.disney.wdpro.scanner.zxing.client.managers.ScanAreaManagerImpl, com.disney.wdpro.scanner.zxing.client.interfaces.ScanAreaManager
        public int getScanAreaBackgroundDrawable() {
            return R.color.transparent;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0017J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/shdr_binding_lib/fragments/ScanFragment$ScannerCallBack;", "Lcom/disney/wdpro/scanner/zxing/client/interfaces/ScanCallback;", "<init>", "(Lcom/disney/wdpro/shdr_binding_lib/fragments/ScanFragment;)V", "onScanSuccess", "", "scanResult", "Lcom/google/zxing/Result;", "barcode", "Landroid/graphics/Bitmap;", "onScanError", "e", "", "onScanTimeOut", "shdr-binding-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ScannerCallBack implements ScanCallback {
        public ScannerCallBack() {
        }

        @Override // com.disney.wdpro.scanner.zxing.client.interfaces.ScanCallback
        public void onScanError(Throwable e) {
        }

        @Override // com.disney.wdpro.scanner.zxing.client.interfaces.ScanCallback
        public void onScanSuccess(Result scanResult, Bitmap barcode) {
            Intrinsics.checkNotNullParameter(scanResult, "scanResult");
            Intrinsics.checkNotNullParameter(barcode, "barcode");
            Vibrator vibrator = ScanFragment.this.vibrator;
            CaptureFragment captureFragment = null;
            if (vibrator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vibrator");
                vibrator = null;
            }
            vibrator.vibrate(ScanFragment.VIBRATOR_TIME);
            ScanViewModel scanViewModel = ScanFragment.this.scanViewModel;
            if (scanViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scanViewModel");
                scanViewModel = null;
            }
            if (!scanViewModel.isMultiScanMode()) {
                ScanFragment scanFragment = ScanFragment.this;
                String text = scanResult.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                scanFragment.scanResultForward(text, "scan");
                return;
            }
            ScanFragment scanFragment2 = ScanFragment.this;
            ScanUtil scanUtil = ScanUtil.INSTANCE;
            String text2 = scanResult.getText();
            Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
            scanFragment2.multiScanFlow(scanUtil.getVid(text2));
            CaptureFragment captureFragment2 = ScanFragment.this.scanFragment;
            if (captureFragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scanFragment");
            } else {
                captureFragment = captureFragment2;
            }
            captureFragment.restartPreviewAfterDelay(2000L);
        }

        @Override // com.disney.wdpro.scanner.zxing.client.interfaces.ScanCallback
        public void onScanTimeOut() {
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScanUtil.ScanResultType.values().length];
            try {
                iArr[ScanUtil.ScanResultType.VALID_VID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScanUtil.ScanResultType.HTTP_URL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ScanUtil.ScanResultType.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment$onActivityResult$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment$onActivityResult$1", f = "ScanFragment.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Intent $data;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment$onActivityResult$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment$onActivityResult$1$1", f = "ScanFragment.kt", l = {288, 289, 290, 291}, m = "invokeSuspend")
        static final class C01581 extends SuspendLambda implements Function2 {
            final /* synthetic */ Intent $data;
            int label;
            final /* synthetic */ ScanFragment this$0;

            /* JADX INFO: renamed from: com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment$onActivityResult$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment$onActivityResult$1$1$1", f = "ScanFragment.kt", l = {}, m = "invokeSuspend")
            static final class C01591 extends SuspendLambda implements Function2 {
                final /* synthetic */ Result $result;
                int label;
                final /* synthetic */ ScanFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01591(Result result, ScanFragment scanFragment, Continuation continuation) {
                    super(2, continuation);
                    this.$result = result;
                    this.this$0 = scanFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C01591(this.$result, this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                    return ((C01591) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0030  */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws Throwable {
                    String text;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    Result result = this.$result;
                    if (!TextUtils.isEmpty(result != null ? result.getText() : null)) {
                        ScanFragment scanFragment = this.this$0;
                        Result result2 = this.$result;
                        text = result2 != null ? result2.getText() : null;
                        Intrinsics.checkNotNull(text);
                        scanFragment.scanResultForward(text, ScanAnalyticsConstants.SELECT_PHOTO);
                        return Unit.INSTANCE;
                    }
                    String invalidQRCodeMessage = this.this$0.getAcpUtils().getInvalidQRCodeMessage();
                    if (invalidQRCodeMessage == null) {
                        text = this.this$0.requireContext().getString(com.disney.wdpro.shdr_binding_lib.R.string.invalid_qrcode_message);
                        Intrinsics.checkNotNullExpressionValue(text, "getString(...)");
                    } else {
                        text = StringsKt.isBlank(invalidQRCodeMessage) ? null : invalidQRCodeMessage;
                        if (text == null) {
                            text = this.this$0.requireContext().getString(com.disney.wdpro.shdr_binding_lib.R.string.invalid_qrcode_message);
                            Intrinsics.checkNotNullExpressionValue(text, "getString(...)");
                        }
                    }
                    MulanBanner.from(text, this.this$0.getActivity()).setAutoCancelTime(3000).show();
                    ((BaseFragment) this.this$0).analyticsHelper.trackEvent("user_alert_view", Maps.immutableEntry("screen_type", "my_binding"), Maps.immutableEntry("page_name", ScanAnalyticsConstants.PAGE_NAME_MY_BINDING_SCAN), Maps.immutableEntry("alert_text", ScanAnalyticsConstants.QR_CODE_IS_NOT_RECOGNIZED));
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01581(ScanFragment scanFragment, Intent intent, Continuation continuation) {
                super(2, continuation);
                this.this$0 = scanFragment;
                this.$data = intent;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01581(this.this$0, this.$data, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((C01581) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:27:0x0069 A[PHI: r8
  0x0069: PHI (r8v10 java.lang.Object) = (r8v9 java.lang.Object), (r8v0 java.lang.Object) binds: [B:25:0x0066, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
            
                if (kotlinx.coroutines.BuildersKt.withContext(r1, r4, r7) == r0) goto L29;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
                /*
                    r7 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r7.label
                    r2 = 0
                    r3 = 4
                    r4 = 3
                    r5 = 2
                    r6 = 1
                    if (r1 == 0) goto L2e
                    if (r1 == r6) goto L2a
                    if (r1 == r5) goto L26
                    if (r1 == r4) goto L22
                    if (r1 != r3) goto L19
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L7f
                L19:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L22:
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L69
                L26:
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L5e
                L2a:
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L53
                L2e:
                    kotlin.ResultKt.throwOnFailure(r8)
                    com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment r8 = r7.this$0
                    android.content.Context r8 = r8.requireContext()
                    java.lang.String r1 = "requireContext(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r1)
                    android.content.Intent r1 = r7.$data
                    if (r1 == 0) goto L46
                    android.net.Uri r1 = r1.getData()
                    goto L47
                L46:
                    r1 = r2
                L47:
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                    r7.label = r6
                    java.lang.Object r8 = com.disney.wdpro.shdr_binding_lib.util.PhotoUtilKt.getRealPathFromUri(r8, r1, r7)
                    if (r8 != r0) goto L53
                    goto L7e
                L53:
                    java.lang.String r8 = (java.lang.String) r8
                    r7.label = r5
                    java.lang.Object r8 = com.disney.wdpro.shdr_binding_lib.util.PhotoUtilKt.compressPhoto(r8, r7)
                    if (r8 != r0) goto L5e
                    goto L7e
                L5e:
                    android.graphics.Bitmap r8 = (android.graphics.Bitmap) r8
                    r7.label = r4
                    java.lang.Object r8 = com.disney.wdpro.shdr_binding_lib.util.PhotoUtilKt.parseQRCodeFromBitmap(r8, r7)
                    if (r8 != r0) goto L69
                    goto L7e
                L69:
                    com.google.zxing.Result r8 = (com.google.zxing.Result) r8
                    kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
                    com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment$onActivityResult$1$1$1 r4 = new com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment$onActivityResult$1$1$1
                    com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment r5 = r7.this$0
                    r4.<init>(r8, r5, r2)
                    r7.label = r3
                    java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r1, r4, r7)
                    if (r7 != r0) goto L7f
                L7e:
                    return r0
                L7f:
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment.AnonymousClass1.C01581.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Intent intent, Continuation continuation) {
            super(2, continuation);
            this.$data = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = ScanFragment.this.new AnonymousClass1(this.$data, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, Dispatchers.getIO(), null, new C01581(ScanFragment.this, this.$data, null), 2, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void analyticsBtnClickEvent(String ctaName) {
        this.analyticsHelper.trackEvent(ctaName, Maps.immutableEntry("screen_type", "my_binding"), Maps.immutableEntry("entry_point", getTrackingEntryPoint()), Maps.immutableEntry("page_name", ScanAnalyticsConstants.PAGE_NAME_MY_BINDING_SCAN));
    }

    private final void analyticsCompleteCtaClickEvent() {
        this.analyticsHelper.trackEvent("cta_click", Maps.immutableEntry("screen_type", "my_binding"), Maps.immutableEntry("page_name", ScanAnalyticsConstants.PAGE_NAME_MY_BINDING_SCAN), Maps.immutableEntry(ScanAnalyticsConstants.SCAN_NUMBER, String.valueOf(this.scanVidList.size())), Maps.immutableEntry("entry_point", getTrackingEntryPoint()), Maps.immutableEntry("cta_name", ScanAnalyticsConstants.CTA_COMPLETE_SCAN));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    public final void checkAlbumPermission() {
        String string;
        String privacyAlbumAlertText = getAcpUtils().getPrivacyAlbumAlertText();
        if (privacyAlbumAlertText == null) {
            privacyAlbumAlertText = requireActivity().getString(R.string.album_permissions);
            Intrinsics.checkNotNullExpressionValue(privacyAlbumAlertText, "getString(...)");
        } else {
            if (StringsKt.isBlank(privacyAlbumAlertText)) {
                privacyAlbumAlertText = null;
            }
            if (privacyAlbumAlertText == null) {
                privacyAlbumAlertText = requireActivity().getString(R.string.album_permissions);
                Intrinsics.checkNotNullExpressionValue(privacyAlbumAlertText, "getString(...)");
            }
        }
        String privacyAlbumAlertMessage = getAcpUtils().getPrivacyAlbumAlertMessage();
        if (privacyAlbumAlertMessage == null) {
            string = requireActivity().getString(R.string.album_permissions_msg);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            string = StringsKt.isBlank(privacyAlbumAlertMessage) ? null : privacyAlbumAlertMessage;
            if (string == null) {
                string = requireActivity().getString(R.string.album_permissions_msg);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
        }
        PermissionModel permissionModel = new PermissionModel(privacyAlbumAlertText, string);
        if (AndroidVersionUtil.isTiramisuOrAbove() && PermissionUtils.imageGranted(getContext(), new StandardChecker())) {
            openAlbum();
        } else if (PermissionUtils.storageGranted(getContext(), new StandardChecker())) {
            openAlbum();
        } else {
            AndPermission.with(requireContext()).permission(AndroidVersionUtil.isTiramisuOrAbove() ? Permission.Group.IMAGE : Permission.Group.STORAGE).setPermissionChecker(new StandardChecker()).onGranted(new Action() { // from class: com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment$$ExternalSyntheticLambda5
                @Override // com.disney.wdpro.support.permission.action.Action
                public final void onAction(List list) {
                    this.f$0.openAlbum();
                }
            }).onDenied(new Action() { // from class: com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment$$ExternalSyntheticLambda6
                @Override // com.disney.wdpro.support.permission.action.Action
                public final void onAction(List list) {
                    ScanFragment.checkAlbumPermission$lambda$24(this.f$0, list);
                }
            }).displayTipDialog(permissionModel).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    public static final void checkAlbumPermission$lambda$24(ScanFragment scanFragment, List list) {
        String string;
        if (!SharedPreferenceUtility.getBoolean(scanFragment.requireActivity(), PermissionUtils.HAS_DISPLAY_ALBUM_TIP_DIALOG, false)) {
            SharedPreferenceUtility.putBoolean(scanFragment.requireActivity(), PermissionUtils.HAS_DISPLAY_ALBUM_TIP_DIALOG, true);
        }
        if (AndPermission.hasAlwaysDeniedPermission(scanFragment.requireContext(), (List<String>) list)) {
            if (!SharedPreferenceUtility.getBoolean(scanFragment.requireActivity(), NEED_TO_DISPLAY_ALBUM_SETTING_DIALOG, false)) {
                SharedPreferenceUtility.putBoolean(scanFragment.requireActivity(), NEED_TO_DISPLAY_ALBUM_SETTING_DIALOG, true);
                return;
            }
            SystemSetting systemSetting = scanFragment.systemSetting;
            if (systemSetting == null) {
                Intrinsics.throwUninitializedPropertyAccessException("systemSetting");
                systemSetting = null;
            }
            String privacyAlbumAlertText = scanFragment.getAcpUtils().getPrivacyAlbumAlertText();
            if (privacyAlbumAlertText == null) {
                privacyAlbumAlertText = scanFragment.requireActivity().getString(R.string.album_permissions);
                Intrinsics.checkNotNullExpressionValue(privacyAlbumAlertText, "getString(...)");
            } else {
                if (StringsKt.isBlank(privacyAlbumAlertText)) {
                    privacyAlbumAlertText = null;
                }
                if (privacyAlbumAlertText == null) {
                    privacyAlbumAlertText = scanFragment.requireActivity().getString(R.string.album_permissions);
                    Intrinsics.checkNotNullExpressionValue(privacyAlbumAlertText, "getString(...)");
                }
            }
            String privacyAlbumAlertMessage = scanFragment.getAcpUtils().getPrivacyAlbumAlertMessage();
            if (privacyAlbumAlertMessage == null) {
                string = scanFragment.requireActivity().getString(R.string.album_permissions_setting);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else {
                string = StringsKt.isBlank(privacyAlbumAlertMessage) ? null : privacyAlbumAlertMessage;
                if (string == null) {
                    string = scanFragment.requireActivity().getString(R.string.album_permissions_setting);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
            }
            systemSetting.showSetting(privacyAlbumAlertText, string);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    private final void checkCameraPermission() {
        String string;
        String privacyCameraAlertTitle = getAcpUtils().getPrivacyCameraAlertTitle();
        if (privacyCameraAlertTitle == null) {
            privacyCameraAlertTitle = requireActivity().getString(R.string.camera_permissions);
            Intrinsics.checkNotNullExpressionValue(privacyCameraAlertTitle, "getString(...)");
        } else {
            if (StringsKt.isBlank(privacyCameraAlertTitle)) {
                privacyCameraAlertTitle = null;
            }
            if (privacyCameraAlertTitle == null) {
                privacyCameraAlertTitle = requireActivity().getString(R.string.camera_permissions);
                Intrinsics.checkNotNullExpressionValue(privacyCameraAlertTitle, "getString(...)");
            }
        }
        String privacyCameraAlertMessage = getAcpUtils().getPrivacyCameraAlertMessage();
        if (privacyCameraAlertMessage == null) {
            string = requireActivity().getString(R.string.camera_permissions_msg);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            string = StringsKt.isBlank(privacyCameraAlertMessage) ? null : privacyCameraAlertMessage;
            if (string == null) {
                string = requireActivity().getString(R.string.camera_permissions_msg);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
        }
        PermissionModel permissionModel = new PermissionModel(privacyCameraAlertTitle, string);
        if (PermissionUtils.cameraGranted(getContext(), new DoubleChecker())) {
            displayScannerView();
        } else {
            AndPermission.with(requireContext()).permission(Permission.Group.CAMERA).onGranted(new Action() { // from class: com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment$$ExternalSyntheticLambda0
                @Override // com.disney.wdpro.support.permission.action.Action
                public final void onAction(List list) {
                    this.f$0.displayScannerView();
                }
            }).onDenied(new Action() { // from class: com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment$$ExternalSyntheticLambda1
                @Override // com.disney.wdpro.support.permission.action.Action
                public final void onAction(List list) {
                    ScanFragment.checkCameraPermission$lambda$18(this.f$0, list);
                }
            }).displayTipDialog(permissionModel).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    public static final void checkCameraPermission$lambda$18(ScanFragment scanFragment, List list) {
        String string;
        if (!SharedPreferenceUtility.getBoolean(scanFragment.requireActivity(), PermissionUtils.HAS_DISPLAY_CAMERA_TIP_DIALOG, false)) {
            SharedPreferenceUtility.putBoolean(scanFragment.requireActivity(), PermissionUtils.HAS_DISPLAY_CAMERA_TIP_DIALOG, true);
        }
        if (AndPermission.hasAlwaysDeniedPermission(scanFragment.requireContext(), (List<String>) list)) {
            if (!SharedPreferenceUtility.getBoolean(scanFragment.requireActivity(), NEED_TO_DISPLAY_CAMERA_SETTING_DIALOG, false)) {
                SharedPreferenceUtility.putBoolean(scanFragment.requireActivity(), NEED_TO_DISPLAY_CAMERA_SETTING_DIALOG, true);
                return;
            }
            SystemSetting systemSetting = scanFragment.systemSetting;
            if (systemSetting == null) {
                Intrinsics.throwUninitializedPropertyAccessException("systemSetting");
                systemSetting = null;
            }
            String privacyCameraAlertTitle = scanFragment.getAcpUtils().getPrivacyCameraAlertTitle();
            if (privacyCameraAlertTitle == null) {
                privacyCameraAlertTitle = scanFragment.requireActivity().getString(R.string.camera_permissions);
                Intrinsics.checkNotNullExpressionValue(privacyCameraAlertTitle, "getString(...)");
            } else {
                if (StringsKt.isBlank(privacyCameraAlertTitle)) {
                    privacyCameraAlertTitle = null;
                }
                if (privacyCameraAlertTitle == null) {
                    privacyCameraAlertTitle = scanFragment.requireActivity().getString(R.string.camera_permissions);
                    Intrinsics.checkNotNullExpressionValue(privacyCameraAlertTitle, "getString(...)");
                }
            }
            String privacyCameraAlertMessage = scanFragment.getAcpUtils().getPrivacyCameraAlertMessage();
            if (privacyCameraAlertMessage == null) {
                string = scanFragment.requireActivity().getString(R.string.camera_permissions_setting);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else {
                string = StringsKt.isBlank(privacyCameraAlertMessage) ? null : privacyCameraAlertMessage;
                if (string == null) {
                    string = scanFragment.requireActivity().getString(R.string.camera_permissions_setting);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
            }
            systemSetting.showSetting(privacyCameraAlertTitle, string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void displayScannerView() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        childFragmentManager.executePendingTransactions();
        Fragment fragmentFindFragmentById = childFragmentManager.findFragmentById(com.disney.wdpro.shdr_binding_lib.R.id.scanner_container);
        boolean z = fragmentFindFragmentById instanceof CaptureFragment;
        Fragment fragment = fragmentFindFragmentById;
        if (!z) {
            CaptureFragment captureFragmentNewInstance = CaptureFragment.newInstance();
            Intrinsics.checkNotNull(captureFragmentNewInstance, "null cannot be cast to non-null type com.disney.wdpro.scanner.zxing.client.CaptureFragment");
            Bundle bundleRequireArguments = captureFragmentNewInstance.requireArguments();
            Intrinsics.checkNotNullExpressionValue(bundleRequireArguments, "requireArguments(...)");
            bundleRequireArguments.putBoolean("preferences_decode_PDF417", true);
            bundleRequireArguments.putBoolean("preferences_decode_1D_industrial", true);
            bundleRequireArguments.putBoolean("preferences_decode_QR", true);
            bundleRequireArguments.putString("preferences_front_light_mode", FrontLightMode.MANUAL.toString());
            bundleRequireArguments.putInt("SCANNER_TIME_OUT_IN_SECONDS", Integer.MAX_VALUE);
            bundleRequireArguments.putBoolean("FLASH_ICON_DISPLAY", false);
            captureFragmentNewInstance.setScanCallback(new ScannerCallBack());
            captureFragmentNewInstance.setScanAreaManager(new ScannerAreaManager());
            this.scanFragment = captureFragmentNewInstance;
            fragment = captureFragmentNewInstance;
        }
        childFragmentManager.beginTransaction().replace(com.disney.wdpro.shdr_binding_lib.R.id.scanner_container, fragment, SCANNER_FRAG_TAG).commit();
    }

    private final String getTrackingEntryPoint() {
        ScanViewModel scanViewModel = this.scanViewModel;
        if (scanViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanViewModel");
            scanViewModel = null;
        }
        return scanViewModel.getEntryPoint();
    }

    private final boolean isMultiScanLayoutShow() {
        ScanViewModel scanViewModel = this.scanViewModel;
        if (scanViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanViewModel");
            scanViewModel = null;
        }
        return scanViewModel.isMultiScanMode() && !this.scanVidList.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void multiScanFlow(String scanResult) {
        ScanViewModel scanViewModel = this.scanViewModel;
        Button button = null;
        if (scanViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanViewModel");
            scanViewModel = null;
        }
        if (!scanViewModel.isVidAvailable(scanResult)) {
            String string = getString(com.disney.wdpro.shdr_binding_lib.R.string.scan_error_invalid);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ScanUtilKt.showErrorBanner$default(this, string, null, 0, null, 14, null);
            return;
        }
        if (this.scanVidList.contains(scanResult)) {
            String string2 = getString(com.disney.wdpro.shdr_binding_lib.R.string.scan_error_repeat);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            ScanUtilKt.showErrorBanner$default(this, string2, null, 0, null, 14, null);
            return;
        }
        int size = this.scanVidList.size();
        ScanViewModel scanViewModel2 = this.scanViewModel;
        if (scanViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanViewModel");
            scanViewModel2 = null;
        }
        if (size >= scanViewModel2.getMaxCountOfScan()) {
            String string3 = getString(com.disney.wdpro.shdr_binding_lib.R.string.scan_error_reach_max);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            ScanUtilKt.showErrorBanner$default(this, string3, null, 0, null, 14, null);
            return;
        }
        this.scanVidList.add(scanResult);
        updateTopTipsCountText(this.scanVidList.size());
        updateBottomTipsText(this.scanVidList.size());
        int i = isMultiScanLayoutShow() ? 0 : 8;
        int i2 = isMultiScanLayoutShow() ? 8 : 0;
        TextView textView = this.topTipsText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topTipsText");
            textView = null;
        }
        textView.setVisibility(i2);
        LinearLayout linearLayout = this.inputLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputLayout");
            linearLayout = null;
        }
        linearLayout.setVisibility(i2);
        LinearLayout linearLayout2 = this.albumLayout;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("albumLayout");
            linearLayout2 = null;
        }
        linearLayout2.setVisibility(i2);
        TextView textView2 = this.topTipsCountText;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topTipsCountText");
            textView2 = null;
        }
        textView2.setVisibility(i);
        Button button2 = this.completeScan;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("completeScan");
        } else {
            button = button2;
        }
        button.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onCreateView$lambda$0(ScanFragment scanFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        scanFragment.setBackResultWithErrorClickBack();
        scanFragment.requireActivity().finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onCreateView$lambda$4(ScanFragment scanFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        String strJoinToString$default = CollectionsKt.joinToString$default(scanFragment.scanVidList, ",", null, null, 0, null, null, 62, null);
        BindingActionLauncher bindingActionLauncher = scanFragment.bindingActionLauncher;
        if (bindingActionLauncher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingActionLauncher");
            bindingActionLauncher = null;
        }
        bindingActionLauncher.onResult(strJoinToString$default, "scan");
        scanFragment.analyticsCompleteCtaClickEvent();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:12:0x002c  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    @SensorsDataInstrumented
    public static final void onCreateView$lambda$7(ScanFragment scanFragment, View view) {
        String string;
        String changeNotificationStatusFrequently;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (FastClick.INSTANCE.isFastClick(BaseCell.MIN_CLICK_DELAY_TIME)) {
            GeneralSetting generalSetting = scanFragment.getAcpUtils().getGeneralSetting();
            if (generalSetting == null || (changeNotificationStatusFrequently = generalSetting.getChangeNotificationStatusFrequently()) == null) {
                string = scanFragment.getString(R.string.message_notification_change_frequently);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else {
                string = StringsKt.isBlank(changeNotificationStatusFrequently) ? null : changeNotificationStatusFrequently;
                if (string == null) {
                    string = scanFragment.getString(R.string.message_notification_change_frequently);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
            }
            MulanBanner.from(string, scanFragment.getActivity()).setAutoCancelTime(3000).show();
        } else {
            scanFragment.isFlashOn = !scanFragment.isFlashOn;
            scanFragment.updateTorchButtonBg();
            try {
                CaptureFragment captureFragment = scanFragment.scanFragment;
                if (captureFragment == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scanFragment");
                    captureFragment = null;
                }
                captureFragment.getCameraManager().setTorch(scanFragment.isFlashOn);
            } catch (Exception unused) {
                String changeNotificationStatusFailed = scanFragment.getAcpUtils().getGeneralSetting().getChangeNotificationStatusFailed();
                if (changeNotificationStatusFailed == null) {
                    string = scanFragment.getString(R.string.message_notification_change_failed);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                } else {
                    string = StringsKt.isBlank(changeNotificationStatusFailed) ? null : changeNotificationStatusFailed;
                    if (string == null) {
                        string = scanFragment.getString(R.string.message_notification_change_failed);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                }
                MulanBanner.from(string, scanFragment.getActivity()).setAutoCancelTime(3000).show();
            }
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openAlbum() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("image/*");
        startActivityForResult(intent, 21);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scanResultForward(String scanResult, String bindMethod) {
        ScanViewModel scanViewModel = this.scanViewModel;
        BindingActionLauncher bindingActionLauncher = null;
        BindingActionLauncher bindingActionLauncher2 = null;
        CaptureFragment captureFragment = null;
        CaptureFragment captureFragment2 = null;
        if (scanViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanViewModel");
            scanViewModel = null;
        }
        Pair scanResultWithType = scanViewModel.getScanResultWithType(scanResult);
        String str = (String) scanResultWithType.component1();
        ScanUtil.ScanResultType scanResultType = (ScanUtil.ScanResultType) scanResultWithType.component2();
        if (Intrinsics.areEqual(BindingActionKt.SetResultBindingActionValue, this.bindingActionValue)) {
            BindingActionLauncher bindingActionLauncher3 = this.bindingActionLauncher;
            if (bindingActionLauncher3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingActionLauncher");
            } else {
                bindingActionLauncher2 = bindingActionLauncher3;
            }
            bindingActionLauncher2.onResult(str, bindMethod);
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[scanResultType.ordinal()];
        if (i == 1) {
            BindingActionLauncher bindingActionLauncher4 = this.bindingActionLauncher;
            if (bindingActionLauncher4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingActionLauncher");
            } else {
                bindingActionLauncher = bindingActionLauncher4;
            }
            bindingActionLauncher.onResult(str, bindMethod);
            return;
        }
        if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            String string = getString(com.disney.wdpro.shdr_binding_lib.R.string.scan_error_invalid);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ScanUtilKt.showErrorBanner$default(this, string, null, 0, null, 14, null);
            CaptureFragment captureFragment3 = this.scanFragment;
            if (captureFragment3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scanFragment");
            } else {
                captureFragment = captureFragment3;
            }
            captureFragment.restartPreviewAfterDelay(2000L);
            return;
        }
        if (getNavigationEntriesProvider().isUrlWhiteList(getAcpUtils(), str)) {
            Navigator navigator = this.navigator;
            if (navigator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navigator");
                navigator = null;
            }
            navigator.navigateTo((NavigationEntry) BindingNavigationEntriesProvider.bindingNavigationEntry$default(getNavigationEntriesProvider(), str, false, 2, null));
            requireActivity().finish();
            return;
        }
        String string2 = getString(com.disney.wdpro.shdr_binding_lib.R.string.scan_error_invalid);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        ScanUtilKt.showErrorBanner$default(this, string2, null, 0, null, 14, null);
        CaptureFragment captureFragment4 = this.scanFragment;
        if (captureFragment4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanFragment");
        } else {
            captureFragment2 = captureFragment4;
        }
        captureFragment2.restartPreviewAfterDelay(2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showInputNumberActivity() {
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigator");
            navigator = null;
        }
        InputNumberActivity.Companion companion = InputNumberActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ((IntentNavigationEntry.Builder) navigator.to(companion.createIntent(contextRequireContext)).withAnimations(new SlidingUpAnimation())).withRequestCode(20).navigate();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0019  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    private final void updateBottomTipsText(int size) {
        String multipleScannedMaxHint;
        String string;
        if (size <= 0) {
            ScanViewModel scanViewModel = this.scanViewModel;
            if (scanViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scanViewModel");
                scanViewModel = null;
            }
            FeatureValue featureValue = scanViewModel.getFeatureValue();
            if (featureValue != null) {
                multipleScannedMaxHint = featureValue.getHintLabelText();
            } else {
                multipleScannedMaxHint = null;
            }
        } else {
            ScanViewModel scanViewModel2 = this.scanViewModel;
            if (scanViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scanViewModel");
                scanViewModel2 = null;
            }
            if (size < scanViewModel2.getMaxCountOfScan()) {
                ScanViewModel scanViewModel3 = this.scanViewModel;
                if (scanViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scanViewModel");
                    scanViewModel3 = null;
                }
                FeatureValue featureValue2 = scanViewModel3.getFeatureValue();
                if (featureValue2 != null) {
                    multipleScannedMaxHint = featureValue2.getMultipleScannedHint();
                } else {
                    multipleScannedMaxHint = null;
                }
            } else {
                ScanViewModel scanViewModel4 = this.scanViewModel;
                if (scanViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scanViewModel");
                    scanViewModel4 = null;
                }
                FeatureValue featureValue3 = scanViewModel4.getFeatureValue();
                if (featureValue3 != null) {
                    multipleScannedMaxHint = featureValue3.getMultipleScannedMaxHint();
                } else {
                    multipleScannedMaxHint = null;
                }
            }
        }
        TextView textView = this.bottomTipsText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomTipsText");
            textView = null;
        }
        if (multipleScannedMaxHint == null) {
            string = getString(com.disney.wdpro.shdr_binding_lib.R.string.scan_tip);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            string = StringsKt.isBlank(multipleScannedMaxHint) ? null : multipleScannedMaxHint;
            if (string == null) {
                string = getString(com.disney.wdpro.shdr_binding_lib.R.string.scan_tip);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
        }
        textView.setText(string);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0025  */
    private final void updateTopTipsCountText(int size) {
        String string;
        ScanViewModel scanViewModel = this.scanViewModel;
        TextView textView = null;
        if (scanViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanViewModel");
            scanViewModel = null;
        }
        FeatureValue featureValue = scanViewModel.getFeatureValue();
        if (featureValue == null || (string = featureValue.getMultipleScannedCount()) == null) {
            string = getString(com.disney.wdpro.shdr_binding_lib.R.string.scan_tip_count);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            if (StringsKt.isBlank(string)) {
                string = null;
            }
            if (string == null) {
                string = getString(com.disney.wdpro.shdr_binding_lib.R.string.scan_tip_count);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
        }
        String str = string;
        String strValueOf = String.valueOf(size);
        String strReplace$default = StringsKt.replace$default(str, "%", strValueOf, false, 4, (Object) null);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, '%', 0, false, 6, (Object) null);
        int length = strValueOf.length() + iIndexOf$default;
        SpannableString spannableString = new SpannableString(strReplace$default);
        spannableString.setSpan(new AbsoluteSizeSpan((int) TypedValue.applyDimension(2, 40.0f, requireContext().getResources().getDisplayMetrics())), iIndexOf$default, length, 17);
        TextView textView2 = this.topTipsCountText;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topTipsCountText");
        } else {
            textView = textView2;
        }
        textView.setText(spannableString);
    }

    private final void updateTorchButtonBg() {
        LinearLayout linearLayout = this.torchLayout;
        ImageView imageView = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("torchLayout");
            linearLayout = null;
        }
        linearLayout.setBackground(this.isFlashOn ? getResources().getDrawable(com.disney.wdpro.shdr_binding_lib.R.drawable.circle_button_white_background) : getResources().getDrawable(com.disney.wdpro.shdr_binding_lib.R.drawable.circle_button_black_background));
        if (TextUtils.isEmpty(getAcpUtils().getFlashLightOffButtonIcon()) || TextUtils.isEmpty(getAcpUtils().getFlashLightOnButtonIcon())) {
            int i = this.isFlashOn ? com.disney.wdpro.shdr_binding_lib.R.drawable.ic_torch_on : com.disney.wdpro.shdr_binding_lib.R.drawable.ic_torch_off;
            ImageView imageView2 = this.torchImageView;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("torchImageView");
            } else {
                imageView = imageView2;
            }
            imageView.setImageDrawable(getResources().getDrawable(i));
            return;
        }
        RequestBuilder<Drawable> requestBuilderApply = Glide.with(requireContext()).load(this.isFlashOn ? getAcpUtils().getFlashLightOnButtonIcon() : getAcpUtils().getFlashLightOffButtonIcon()).apply((BaseRequestOptions<?>) RequestOptions.placeholderOf(com.disney.wdpro.shdr_binding_lib.R.drawable.ic_torch_off));
        ImageView imageView3 = this.torchImageView;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("torchImageView");
        } else {
            imageView = imageView3;
        }
        Intrinsics.checkNotNull(requestBuilderApply.into(imageView));
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final BindingEnvironment getEnvironment() {
        BindingEnvironment bindingEnvironment = this.environment;
        if (bindingEnvironment != null) {
            return bindingEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("environment");
        return null;
    }

    public final BindingNavigationEntriesProvider getNavigationEntriesProvider() {
        BindingNavigationEntriesProvider bindingNavigationEntriesProvider = this.navigationEntriesProvider;
        if (bindingNavigationEntriesProvider != null) {
            return bindingNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationEntriesProvider");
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

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        String stringExtra;
        super.onActivityResult(requestCode, resultCode, data);
        if (-1 != resultCode) {
            return;
        }
        BindingActionLauncher bindingActionLauncher = null;
        if (20 != requestCode) {
            if (21 == requestCode) {
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getDefault().plus(this.exceptionHandler), null, new AnonymousClass1(data, null), 2, null);
                return;
            }
            return;
        }
        if (data == null || (stringExtra = data.getStringExtra(KEY_INPUT_NUMBER)) == null) {
            stringExtra = "";
        }
        BindingActionLauncher bindingActionLauncher2 = this.bindingActionLauncher;
        if (bindingActionLauncher2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingActionLauncher");
        } else {
            bindingActionLauncher = bindingActionLauncher2;
        }
        bindingActionLauncher.onResult(stringExtra, ScanAnalyticsConstants.ENTER_ID);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        String stringExtra;
        String stringExtra2;
        Navigator navigator;
        String type;
        Intent intent;
        Intent intent2;
        String stringExtra3;
        Intent intent3;
        Intent intent4;
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.shdr_binding_lib.di.BindingUIComponentProvider");
        ((BindingUIComponentProvider) application).getBindingUIComponent().inject(this);
        this.scanViewModel = (ScanViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(ScanViewModel.class);
        this.navigator = new Navigator(requireActivity(), savedInstanceState, com.disney.wdpro.shdr_binding_lib.R.id.fragment_container, this.navigationListener);
        ScanViewModel scanViewModel = this.scanViewModel;
        ScanViewModel scanViewModel2 = null;
        if (scanViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanViewModel");
            scanViewModel = null;
        }
        ComponentActivity activity = getActivity();
        String str = "";
        if (activity == null || (intent4 = activity.getIntent()) == null || (stringExtra = intent4.getStringExtra("entryPoint")) == null) {
            stringExtra = "";
        }
        ComponentActivity activity2 = getActivity();
        int intExtra = (activity2 == null || (intent3 = activity2.getIntent()) == null) ? 1 : intent3.getIntExtra(KEY_MAX_COUNT_OF_SCAN, 1);
        ComponentActivity activity3 = getActivity();
        if (activity3 != null && (intent2 = activity3.getIntent()) != null && (stringExtra3 = intent2.getStringExtra(KEY_FEATURE)) != null) {
            str = stringExtra3;
        }
        scanViewModel.init(stringExtra, intExtra, str);
        this.systemSetting = new SystemSetting(requireActivity());
        Object systemService = requireActivity().getApplication().getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        this.vibrator = (Vibrator) systemService;
        ComponentActivity activity4 = getActivity();
        if (activity4 == null || (intent = activity4.getIntent()) == null || (stringExtra2 = intent.getStringExtra(BindingActionKt.BindingActionKey)) == null) {
            stringExtra2 = BindingActionKt.DefaultBindingActionValue;
        }
        String str2 = stringExtra2;
        this.bindingActionValue = str2;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.shdr_binding_lib.activities.ScanActivity");
        WeakReference weakReference = new WeakReference((ScanActivity) fragmentActivityRequireActivity);
        BindingNavigationEntriesProvider navigationEntriesProvider = getNavigationEntriesProvider();
        Navigator navigator2 = this.navigator;
        if (navigator2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigator");
            navigator = null;
        } else {
            navigator = navigator2;
        }
        BindingEnvironment environment = getEnvironment();
        ScanViewModel scanViewModel3 = this.scanViewModel;
        if (scanViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanViewModel");
            scanViewModel3 = null;
        }
        String entryPoint = scanViewModel3.getEntryPoint();
        ScanViewModel scanViewModel4 = this.scanViewModel;
        if (scanViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanViewModel");
        } else {
            scanViewModel2 = scanViewModel4;
        }
        FeatureValue featureValue = scanViewModel2.getFeatureValue();
        if (featureValue == null || (type = featureValue.getName()) == null) {
            type = ScanFeatureType.SINGLE.getType();
        }
        this.bindingActionLauncher = new BindingActionLauncher(str2, weakReference, navigationEntriesProvider, navigator, environment, entryPoint, type);
        this.analyticsHelper.trackEvent("page_view", Maps.immutableEntry("screen_type", "my_binding"), Maps.immutableEntry("page_name", ScanAnalyticsConstants.PAGE_NAME_MY_BINDING_SCAN), Maps.immutableEntry("entry_point", getTrackingEntryPoint()));
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01da  */
    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:76:0x0136  */
    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        String string;
        String string2;
        String string3;
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(com.disney.wdpro.shdr_binding_lib.R.layout.fragment_scan, container, false);
        this.rootView = viewInflate;
        View view = null;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewInflate = null;
        }
        ((ImageButton) viewInflate.findViewById(com.disney.wdpro.shdr_binding_lib.R.id.back_btn)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ScanFragment.onCreateView$lambda$0(this.f$0, view2);
            }
        });
        View view2 = this.rootView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view2 = null;
        }
        TextView textView = (TextView) view2.findViewById(com.disney.wdpro.shdr_binding_lib.R.id.topTipsText);
        this.topTipsText = textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topTipsText");
            textView = null;
        }
        ScanViewModel scanViewModel = this.scanViewModel;
        if (scanViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanViewModel");
            scanViewModel = null;
        }
        FeatureValue featureValue = scanViewModel.getFeatureValue();
        if (featureValue == null || (string = featureValue.getTitle()) == null) {
            string = getString(com.disney.wdpro.shdr_binding_lib.R.string.scan_tip_top);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            if (StringsKt.isBlank(string)) {
                string = null;
            }
            if (string == null) {
                string = getString(com.disney.wdpro.shdr_binding_lib.R.string.scan_tip_top);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
        }
        textView.setText(string);
        View view3 = this.rootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view3 = null;
        }
        TextView textView2 = (TextView) view3.findViewById(com.disney.wdpro.shdr_binding_lib.R.id.bottomTipsText);
        this.bottomTipsText = textView2;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomTipsText");
            textView2 = null;
        }
        ScanViewModel scanViewModel2 = this.scanViewModel;
        if (scanViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanViewModel");
            scanViewModel2 = null;
        }
        FeatureValue featureValue2 = scanViewModel2.getFeatureValue();
        if (featureValue2 == null || (string2 = featureValue2.getHintLabelText()) == null) {
            string2 = getString(com.disney.wdpro.shdr_binding_lib.R.string.scan_tip);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        } else {
            if (StringsKt.isBlank(string2)) {
                string2 = null;
            }
            if (string2 == null) {
                string2 = getString(com.disney.wdpro.shdr_binding_lib.R.string.scan_tip);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
        }
        textView2.setText(string2);
        View view4 = this.rootView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view4 = null;
        }
        this.topTipsCountText = (TextView) view4.findViewById(com.disney.wdpro.shdr_binding_lib.R.id.topTipsCountText);
        View view5 = this.rootView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view5 = null;
        }
        FrameLayout frameLayout = (FrameLayout) view5.findViewById(com.disney.wdpro.shdr_binding_lib.R.id.btn_container);
        this.scanButtonFrameLayout = frameLayout;
        int i = com.disney.wdpro.shdr_binding_lib.R.layout.fragment_scan_bottom_has_torch;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanButtonFrameLayout");
            frameLayout = null;
        }
        View viewInflate2 = inflater.inflate(i, (ViewGroup) frameLayout, false);
        FrameLayout frameLayout2 = this.scanButtonFrameLayout;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanButtonFrameLayout");
            frameLayout2 = null;
        }
        frameLayout2.addView(viewInflate2);
        View view6 = this.rootView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view6 = null;
        }
        Button button = (Button) view6.findViewById(com.disney.wdpro.shdr_binding_lib.R.id.completeScan);
        this.completeScan = button;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("completeScan");
            button = null;
        }
        ScanViewModel scanViewModel3 = this.scanViewModel;
        if (scanViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanViewModel");
            scanViewModel3 = null;
        }
        FeatureValue featureValue3 = scanViewModel3.getFeatureValue();
        if (featureValue3 == null || (string3 = featureValue3.getFinishButtonTitle()) == null) {
            string3 = getString(com.disney.wdpro.shdr_binding_lib.R.string.complete_scan);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        } else {
            if (StringsKt.isBlank(string3)) {
                string3 = null;
            }
            if (string3 == null) {
                string3 = getString(com.disney.wdpro.shdr_binding_lib.R.string.complete_scan);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            }
        }
        button.setText(string3);
        Button button2 = this.completeScan;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("completeScan");
            button2 = null;
        }
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view7) {
                ScanFragment.onCreateView$lambda$4(this.f$0, view7);
            }
        });
        View view7 = this.rootView;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view7 = null;
        }
        this.torchImageView = (ImageView) view7.findViewById(com.disney.wdpro.shdr_binding_lib.R.id.torch_iv);
        View view8 = this.rootView;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view8 = null;
        }
        LinearLayout linearLayout = (LinearLayout) view8.findViewById(com.disney.wdpro.shdr_binding_lib.R.id.torch_layout);
        this.torchLayout = linearLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("torchLayout");
            linearLayout = null;
        }
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view9) {
                ScanFragment.onCreateView$lambda$7(this.f$0, view9);
            }
        });
        View view9 = this.rootView;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view9 = null;
        }
        LinearLayout linearLayout2 = (LinearLayout) view9.findViewById(com.disney.wdpro.shdr_binding_lib.R.id.input_layout);
        this.inputLayout = linearLayout2;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputLayout");
            linearLayout2 = null;
        }
        linearLayout2.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment.onCreateView.7
            {
                super(1500L);
            }

            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View v) {
                ScanFragment.this.showInputNumberActivity();
                ScanFragment.this.analyticsBtnClickEvent(ScanAnalyticsConstants.CTA_ENTER_ID);
            }
        });
        View view10 = this.rootView;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view10 = null;
        }
        TextView textView3 = (TextView) view10.findViewById(com.disney.wdpro.shdr_binding_lib.R.id.manual_entry_tv);
        this.manualEntryTextView = textView3;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("manualEntryTextView");
            textView3 = null;
        }
        String manualInputButtonTitle = getAcpUtils().getManualInputButtonTitle();
        if (manualInputButtonTitle == null) {
            manualInputButtonTitle = requireContext().getString(com.disney.wdpro.shdr_binding_lib.R.string.enter_id_number);
            Intrinsics.checkNotNullExpressionValue(manualInputButtonTitle, "getString(...)");
        } else {
            if (StringsKt.isBlank(manualInputButtonTitle)) {
                manualInputButtonTitle = null;
            }
            if (manualInputButtonTitle == null) {
                manualInputButtonTitle = requireContext().getString(com.disney.wdpro.shdr_binding_lib.R.string.enter_id_number);
                Intrinsics.checkNotNullExpressionValue(manualInputButtonTitle, "getString(...)");
            }
        }
        textView3.setText(manualInputButtonTitle);
        View view11 = this.rootView;
        if (view11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view11 = null;
        }
        LinearLayout linearLayout3 = (LinearLayout) view11.findViewById(com.disney.wdpro.shdr_binding_lib.R.id.album_layout);
        this.albumLayout = linearLayout3;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("albumLayout");
            linearLayout3 = null;
        }
        linearLayout3.setVisibility(getAcpUtils().isPhotoAlbumAllowed() ? 0 : 8);
        View view12 = this.rootView;
        if (view12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view12 = null;
        }
        this.albumImageView = (ImageView) view12.findViewById(com.disney.wdpro.shdr_binding_lib.R.id.album_iv);
        RequestBuilder<Drawable> requestBuilderApply = Glide.with(requireContext()).load(getAcpUtils().getPhotoAlbumButtonIcon()).apply((BaseRequestOptions<?>) RequestOptions.placeholderOf(com.disney.wdpro.shdr_binding_lib.R.drawable.ic_from_album));
        ImageView imageView = this.albumImageView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("albumImageView");
            imageView = null;
        }
        requestBuilderApply.into(imageView);
        LinearLayout linearLayout4 = this.albumLayout;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("albumLayout");
            linearLayout4 = null;
        }
        linearLayout4.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment.onCreateView.9
            {
                super(1500L);
            }

            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View v) {
                ScanFragment.this.checkAlbumPermission();
                ScanFragment.this.analyticsBtnClickEvent(ScanAnalyticsConstants.CTA_SELECT_PHOTO);
            }
        });
        checkCameraPermission();
        View view13 = this.rootView;
        if (view13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            view = view13;
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.isFlashOn = false;
        updateTorchButtonBg();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        if (PermissionUtils.cameraGranted(getContext(), new DoubleChecker())) {
            displayScannerView();
        }
        NBSFragmentSession.fragmentStartEnd(this);
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setBackResultWithErrorClickBack() {
        Intent intent = new Intent();
        intent.putExtra("ENTITLEMENT_ID", "");
        intent.putExtra("FAILED_REASON", EXTRA_SCAN_FAILED_ERROR);
        ComponentActivity componentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(componentActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.shdr_binding_lib.activities.ScanActivity");
        ((ScanActivity) componentActivityRequireActivity).setResult(0, intent);
    }

    public final void setEnvironment(BindingEnvironment bindingEnvironment) {
        Intrinsics.checkNotNullParameter(bindingEnvironment, "<set-?>");
        this.environment = bindingEnvironment;
    }

    public final void setNavigationEntriesProvider(BindingNavigationEntriesProvider bindingNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(bindingNavigationEntriesProvider, "<set-?>");
        this.navigationEntriesProvider = bindingNavigationEntriesProvider;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
