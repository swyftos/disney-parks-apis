package com.disney.wdpro.support.linking;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.permissions.Permissions;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.scanner.zxing.client.CaptureFragment;
import com.disney.wdpro.scanner.zxing.client.camera.FrontLightMode;
import com.disney.wdpro.scanner.zxing.client.interfaces.ScanCallback;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.SupportComponentProvider;
import com.disney.wdpro.support.barcode.NoOverlayScanManager;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.permissions.PermissionsListener;
import com.disney.wdpro.support.util.AnalyticsConstants;
import com.disney.wdpro.support.util.IconUtilKt;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.zxing.Result;
import com.tekartik.sqflite.Constant;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: CameraScanFragment.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u0000 02\u00020\u00012\u00020\u00022\u00020\u0003:\u00010B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0018\u001a\u00020\fH\u0016J\b\u0010\u0019\u001a\u00020\fH\u0016J\b\u0010\u001a\u001a\u00020\fH\u0016J\u0012\u0010\u001b\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u001c\u0010\u001e\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010#\u001a\u00020\fH\u0016J\u001a\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010&\u001a\u00020\f2\u0006\u0010'\u001a\u00020\nH\u0016J\u0010\u0010(\u001a\u00020\f2\u0006\u0010)\u001a\u00020\nH\u0002J\u0012\u0010*\u001a\u00020\f2\b\b\u0001\u0010+\u001a\u00020,H\u0002J\u0010\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u000eH\u0002J\b\u0010-\u001a\u00020\fH\u0002J\b\u0010.\u001a\u00020\fH\u0002J\b\u0010/\u001a\u00020\fH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/disney/wdpro/support/linking/CameraScanFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "Lcom/disney/wdpro/scanner/zxing/client/interfaces/ScanCallback;", "Lcom/disney/wdpro/support/permissions/PermissionsListener;", "()V", "bannerHelper", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment;", "captureFragment", "Lcom/disney/wdpro/scanner/zxing/client/CaptureFragment;", "scanViewVisible", "", "displayConfirmationUI", "", "getAnalyticsPageName", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "onDestroy", "onPause", "onResume", "onScanError", "e", "", "onScanSuccess", "scanResult", "Lcom/google/zxing/Result;", "barcode", "Landroid/graphics/Bitmap;", "onScanTimeOut", "onViewCreated", "view", "setUserVisibleHint", "isVisibleToUser", "setupScanConfig", "visibleToUser", "showScanErrorMessageAndRestartScan", Constant.PARAM_ERROR_MESSAGE, "", "startScan", "trackAnalyticsState", "updateUIPermissionsGranted", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class CameraScanFragment extends BaseFragment implements ScanCallback, PermissionsListener {
    public static final String CONFIRMATION_ICON_KEY = "confirmationIconKey";
    public static final String CONFIRMATION_MESSAGE_KEY = "confirmationMessageKey";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String LOOKING_MESSAGE_KEY = "lookingMessageKey";
    private static final long VIBRATION_DURATION_MILLISECONDS = 1000;
    private static final int VIBRATION_STRENGHT = 50;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private ErrorBannerFragment bannerHelper;
    private CaptureFragment captureFragment;
    private boolean scanViewVisible;

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.disney.wdpro.support.permissions.PermissionsListener
    public void denied(Permissions permissions) {
        PermissionsListener.DefaultImpls.denied(this, permissions);
    }

    @Override // com.disney.wdpro.support.permissions.PermissionsListener
    public void deniedPermanently(Permissions permissions) {
        PermissionsListener.DefaultImpls.deniedPermanently(this, permissions);
    }

    @Override // com.disney.wdpro.support.permissions.PermissionsListener
    public void granted(Permissions permissions) {
        PermissionsListener.DefaultImpls.granted(this, permissions);
    }

    /* JADX INFO: compiled from: CameraScanFragment.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/support/linking/CameraScanFragment$Companion;", "", "()V", "CONFIRMATION_ICON_KEY", "", "CONFIRMATION_MESSAGE_KEY", "LOOKING_MESSAGE_KEY", "VIBRATION_DURATION_MILLISECONDS", "", "VIBRATION_STRENGHT", "", "newInstance", "Lcom/disney/wdpro/support/linking/CameraScanFragment;", "lookingMessage", "confirmationMessage", "confirmationIcon", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CameraScanFragment newInstance(String lookingMessage, String confirmationMessage, String confirmationIcon) {
            CameraScanFragment cameraScanFragment = new CameraScanFragment();
            Bundle bundle = new Bundle();
            if (lookingMessage != null) {
                bundle.putString(CameraScanFragment.LOOKING_MESSAGE_KEY, lookingMessage);
            }
            if (confirmationMessage != null) {
                bundle.putString(CameraScanFragment.CONFIRMATION_MESSAGE_KEY, confirmationMessage);
            }
            if (confirmationIcon != null) {
                bundle.putString(CameraScanFragment.CONFIRMATION_ICON_KEY, confirmationIcon);
            }
            cameraScanFragment.setArguments(bundle);
            return cameraScanFragment;
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FragmentActivity activity = getActivity();
        Object applicationContext = activity != null ? activity.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.support.SupportComponentProvider");
        ((SupportComponentProvider) applicationContext).getSupportComponent().inject(this);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_scan_linking_hub, container, false);
        if (savedInstanceState == null) {
            CaptureFragment captureFragmentNewInstance = CaptureFragment.newInstance();
            this.captureFragment = captureFragmentNewInstance;
            if (captureFragmentNewInstance != null) {
                captureFragmentNewInstance.setScanAreaManager(new NoOverlayScanManager());
            }
            CaptureFragment captureFragment = this.captureFragment;
            if (captureFragment == null || (bundle = captureFragment.getArguments()) == null) {
                bundle = new Bundle();
            }
            CaptureFragment captureFragment2 = this.captureFragment;
            if (captureFragment2 != null) {
                bundle.putBoolean("preferences_decode_Data_Matrix", true);
                bundle.putBoolean("preferences_decode_QR", true);
                bundle.putBoolean("preferences_decode_PDF417", true);
                bundle.putBoolean("preferences_decode_1D_industrial", true);
                bundle.putSerializable("preferences_front_light_mode", FrontLightMode.OFF.toString());
                captureFragment2.setArguments(bundle);
            }
            Fragment fragment = this.captureFragment;
            if (fragment != null) {
                getChildFragmentManager().beginTransaction().add(R.id.scannerFragmentContainer, fragment).commit();
            }
        } else {
            CaptureFragment captureFragmentFindFragmentById = getChildFragmentManager().findFragmentById(R.id.scannerFragmentContainer);
            Intrinsics.checkNotNull(captureFragmentFindFragmentById, "null cannot be cast to non-null type com.disney.wdpro.scanner.zxing.client.CaptureFragment");
            this.captureFragment = captureFragmentFindFragmentById;
        }
        CaptureFragment captureFragment3 = this.captureFragment;
        if (captureFragment3 != null) {
            captureFragment3.setScanCallback((ScanCallback) null);
        }
        Intrinsics.checkNotNullExpressionValue(viewInflate, "scanView");
        return viewInflate;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        String string2;
        String string3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null && (string3 = arguments.getString(LOOKING_MESSAGE_KEY)) != null) {
            ((TextView) _$_findCachedViewById(R.id.lookingTextView)).setText(string3);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string2 = arguments2.getString(CONFIRMATION_MESSAGE_KEY)) != null) {
            ((TextView) _$_findCachedViewById(R.id.confirmationLabel)).setText(string2);
        }
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string = arguments3.getString(CONFIRMATION_ICON_KEY)) == null) {
            return;
        }
        ((TextView) _$_findCachedViewById(R.id.iconConfirmation)).setText(IconUtilKt.toIcon$default(string, null, 1, null));
    }

    public void onResume() {
        super.onResume();
        updateUIPermissionsGranted();
        trackAnalyticsState();
    }

    private final void trackAnalyticsState() {
        ((BaseFragment) this).analyticsHelper.trackStateWithSTEM("Linking", getClass().getSimpleName(), MapsKt.emptyMap());
    }

    public void onPause() {
        super.onPause();
        CaptureFragment captureFragment = this.captureFragment;
        if (captureFragment != null) {
            captureFragment.onPause();
        }
    }

    public void onDestroy() {
        super.onDestroy();
        CaptureFragment captureFragment = this.captureFragment;
        if (captureFragment != null) {
            captureFragment.setScanCallback((ScanCallback) null);
        }
    }

    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        this.scanViewVisible = isVisibleToUser;
    }

    public void onScanSuccess(Result scanResult, Bitmap barcode) {
        if (barcode == null || scanResult == null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("Invalid scanResult [%s] or barcode [%s]", Arrays.copyOf(new Object[]{scanResult, barcode}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            DLog.e(str, new Object[0]);
            showScanErrorMessageAndRestartScan(R.string.camera_link_error);
            return;
        }
        displayConfirmationUI();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(0, new Intent().putExtra(CameraActivity.CAMERA_ACTIVITY_RESULT, scanResult.getText()));
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    private final void displayConfirmationUI() {
        _$_findCachedViewById(R.id.grayConfirmationContainer).setVisibility(0);
        ((TextView) _$_findCachedViewById(R.id.lookingTextView)).setVisibility(8);
        ((FrameLayout) _$_findCachedViewById(R.id.grayRectangle)).setVisibility(8);
        Vibrator vibrator = (Vibrator) ContextCompat.getSystemService(requireContext(), Vibrator.class);
        if (vibrator != null) {
            vibrator.vibrate(VibrationEffect.createOneShot(1000L, 50));
        }
    }

    public void onScanTimeOut() {
        CaptureFragment captureFragment = this.captureFragment;
        if (captureFragment != null) {
            captureFragment.resumeDecoding();
        }
    }

    public void onScanError(Throwable e) {
        DLog.e("scan failed because of error:", new Object[]{e});
        showScanErrorMessageAndRestartScan(R.string.camera_link_error);
    }

    public String getAnalyticsPageName() {
        return AnalyticsConstants.PAGE_DETAIL_NAME;
    }

    private final void showScanErrorMessageAndRestartScan(int message) {
        String string = getString(message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(message)");
        showScanErrorMessageAndRestartScan(string);
    }

    private final void showScanErrorMessageAndRestartScan(String message) {
        getActivity();
    }

    private final void startScan() {
        CaptureFragment captureFragment = this.captureFragment;
        if (captureFragment != null) {
            captureFragment.onResume();
        }
    }

    private final void setupScanConfig(boolean visibleToUser) {
        if (visibleToUser) {
            ((LinearLayout) _$_findCachedViewById(R.id.scannerFragmentContainer)).setVisibility(0);
            ((TextView) _$_findCachedViewById(R.id.lookingTextView)).setVisibility(0);
            return;
        }
        ((LinearLayout) _$_findCachedViewById(R.id.scannerFragmentContainer)).setVisibility(8);
        ((TextView) _$_findCachedViewById(R.id.lookingTextView)).setVisibility(8);
        CaptureFragment captureFragment = this.captureFragment;
        if (captureFragment != null) {
            captureFragment.onPause();
        }
    }

    private final void updateUIPermissionsGranted() {
        setupScanConfig(true);
        CaptureFragment captureFragment = this.captureFragment;
        if (captureFragment != null) {
            captureFragment.setScanCallback(this);
        }
        startScan();
    }
}
