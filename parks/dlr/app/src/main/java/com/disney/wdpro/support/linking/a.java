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
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.facility.flex.o;
import com.disney.wdpro.scanner.zxing.client.CaptureFragment;
import com.disney.wdpro.scanner.zxing.client.camera.FrontLightMode;
import com.disney.wdpro.scanner.zxing.client.interfaces.ScanCallback;
import com.disney.wdpro.secommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.permissions.s;
import com.google.zxing.r;
import h70.g;
import h70.i;
import h70.l;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import l70.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p70.d;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 ?2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001@B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0005J\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u0019\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010#\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010$\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010\u0005J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u000eH\u0016¢\u0006\u0004\b&\u0010\u0011J#\u0010+\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010\u0005J\u0019\u00100\u001a\u00020\u00062\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\tH\u0016¢\u0006\u0004\b2\u00103R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010=\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006A"}, d2 = {"Lcom/disney/wdpro/support/linking/a;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/scanner/zxing/client/interfaces/ScanCallback;", "Lcom/disney/wdpro/support/permissions/s;", "<init>", "()V", "", "S", "R", "", CBSpecialEventsConstants.MESSAGE, "showScanErrorMessageAndRestartScan", "(Ljava/lang/String;)V", "startScan", "", "visibleToUser", "setupScanConfig", "(Z)V", "updateUIPermissionsGranted", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "onDestroy", "onDestroyView", "isVisibleToUser", "setUserVisibleHint", "Lcom/google/zxing/r;", "scanResult", "Landroid/graphics/Bitmap;", "barcode", "onScanSuccess", "(Lcom/google/zxing/r;Landroid/graphics/Bitmap;)V", "onScanTimeOut", "", "e", "onScanError", "(Ljava/lang/Throwable;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/scanner/zxing/client/CaptureFragment;", "captureFragment", "Lcom/disney/wdpro/scanner/zxing/client/CaptureFragment;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment;", "bannerHelper", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment;", "Lp70/d;", "binding", "Lp70/d;", "scanViewVisible", "Z", "Companion", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCameraScanFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraScanFragment.kt\ncom/disney/wdpro/support/linking/CameraScanFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,213:1\n1#2:214\n*E\n"})
public class a extends f implements ScanCallback, s {

    @NotNull
    public static final String CONFIRMATION_ICON_KEY = "confirmationIconKey";

    @NotNull
    public static final String CONFIRMATION_MESSAGE_KEY = "confirmationMessageKey";

    @NotNull
    public static final String LOOKING_MESSAGE_KEY = "lookingMessageKey";
    private static final long VIBRATION_DURATION_MILLISECONDS = 1000;
    private static final int VIBRATION_STRENGHT = 50;
    private ErrorBannerFragment bannerHelper;

    @Nullable
    private d binding;

    @Nullable
    private CaptureFragment captureFragment;
    private boolean scanViewVisible;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.support.linking.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/support/linking/a$a;", "", "<init>", "()V", "", "lookingMessage", "confirmationMessage", "confirmationIcon", "Lcom/disney/wdpro/support/linking/a;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/support/linking/a;", "", "VIBRATION_DURATION_MILLISECONDS", "J", "", "VIBRATION_STRENGHT", "I", "LOOKING_MESSAGE_KEY", "Ljava/lang/String;", "CONFIRMATION_MESSAGE_KEY", "CONFIRMATION_ICON_KEY", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a a(@Nullable String lookingMessage, @Nullable String confirmationMessage, @Nullable String confirmationIcon) {
            a aVar = new a();
            Bundle bundle = new Bundle();
            if (lookingMessage != null) {
                bundle.putString(a.LOOKING_MESSAGE_KEY, lookingMessage);
            }
            if (confirmationMessage != null) {
                bundle.putString(a.CONFIRMATION_MESSAGE_KEY, confirmationMessage);
            }
            if (confirmationIcon != null) {
                bundle.putString(a.CONFIRMATION_ICON_KEY, confirmationIcon);
            }
            aVar.setArguments(bundle);
            return aVar;
        }

        private Companion() {
        }
    }

    private final void R() {
        FrameLayout frameLayout;
        TextView textView;
        ConstraintLayout constraintLayout;
        d dVar = this.binding;
        if (dVar != null && (constraintLayout = dVar.grayConfirmationContainer) != null) {
            constraintLayout.setVisibility(0);
        }
        d dVar2 = this.binding;
        if (dVar2 != null && (textView = dVar2.lookingTextView) != null) {
            textView.setVisibility(8);
        }
        d dVar3 = this.binding;
        if (dVar3 != null && (frameLayout = dVar3.grayRectangle) != null) {
            frameLayout.setVisibility(8);
        }
        Vibrator vibrator = (Vibrator) androidx.core.content.a.getSystemService(requireContext(), Vibrator.class);
        if (vibrator != null) {
            vibrator.vibrate(VibrationEffect.createOneShot(1000L, VIBRATION_STRENGHT));
        }
    }

    private final void S() {
        ((f) this).analyticsHelper.d("Linking", getClass().getSimpleName(), MapsKt.emptyMap());
    }

    private final void setupScanConfig(boolean visibleToUser) {
        TextView textView;
        LinearLayout linearLayout;
        TextView textView2;
        LinearLayout linearLayout2;
        if (visibleToUser) {
            d dVar = this.binding;
            if (dVar != null && (linearLayout2 = dVar.scannerFragmentContainer) != null) {
                linearLayout2.setVisibility(0);
            }
            d dVar2 = this.binding;
            if (dVar2 == null || (textView2 = dVar2.lookingTextView) == null) {
                return;
            }
            textView2.setVisibility(0);
            return;
        }
        d dVar3 = this.binding;
        if (dVar3 != null && (linearLayout = dVar3.scannerFragmentContainer) != null) {
            linearLayout.setVisibility(8);
        }
        d dVar4 = this.binding;
        if (dVar4 != null && (textView = dVar4.lookingTextView) != null) {
            textView.setVisibility(8);
        }
        CaptureFragment captureFragment = this.captureFragment;
        if (captureFragment != null) {
            captureFragment.onPause();
        }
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

    private final void updateUIPermissionsGranted() {
        setupScanConfig(true);
        CaptureFragment captureFragment = this.captureFragment;
        if (captureFragment != null) {
            captureFragment.setScanCallback(this);
        }
        startScan();
    }

    @Override // com.disney.wdpro.support.permissions.s
    public /* bridge */ void denied(@NotNull jm.f fVar) {
        super.denied(fVar);
    }

    @Override // com.disney.wdpro.support.permissions.s
    public /* bridge */ void deniedPermanently(@NotNull jm.f fVar) {
        super.deniedPermanently(fVar);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return AnalyticsContextData.PAGE_DETAIL_NAME;
    }

    @Override // com.disney.wdpro.support.permissions.s
    public /* bridge */ void granted(@NotNull jm.f fVar) {
        super.granted(fVar);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        ConstraintLayout root;
        Bundle bundle;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.binding = d.c(inflater, container, false);
        if (savedInstanceState == null) {
            CaptureFragment captureFragmentNewInstance = CaptureFragment.newInstance();
            this.captureFragment = captureFragmentNewInstance;
            if (captureFragmentNewInstance != null) {
                captureFragmentNewInstance.setScanAreaManager(new b());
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
            CaptureFragment captureFragment3 = this.captureFragment;
            if (captureFragment3 != null) {
                getChildFragmentManager().r().b(g.scannerFragmentContainer, captureFragment3).k();
            }
        } else {
            CaptureFragment captureFragmentN0 = getChildFragmentManager().n0(g.scannerFragmentContainer);
            Intrinsics.checkNotNull(captureFragmentN0, "null cannot be cast to non-null type com.disney.wdpro.scanner.zxing.client.CaptureFragment");
            this.captureFragment = captureFragmentN0;
        }
        CaptureFragment captureFragment4 = this.captureFragment;
        if (captureFragment4 != null) {
            captureFragment4.setScanCallback((ScanCallback) null);
        }
        d dVar = this.binding;
        if (dVar != null && (root = dVar.getRoot()) != null) {
            return root;
        }
        View viewInflate = inflater.inflate(i.fragment_scan_linking_hub, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        CaptureFragment captureFragment = this.captureFragment;
        if (captureFragment != null) {
            captureFragment.setScanCallback((ScanCallback) null);
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    public void onPause() {
        super.onPause();
        CaptureFragment captureFragment = this.captureFragment;
        if (captureFragment != null) {
            captureFragment.onPause();
        }
    }

    public void onResume() {
        super.onResume();
        updateUIPermissionsGranted();
        S();
    }

    public void onScanError(@Nullable Throwable e) {
        showScanErrorMessageAndRestartScan(m.a(getString(l.camera_link_error)));
    }

    public void onScanSuccess(@Nullable r scanResult, @Nullable Bitmap barcode) {
        if (barcode == null || scanResult == null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(String.format("Invalid scanResult [%s] or barcode [%s]", Arrays.copyOf(new Object[]{scanResult, barcode}, 2)), "format(...)");
            showScanErrorMessageAndRestartScan(m.a(getString(l.camera_link_error)));
            return;
        }
        R();
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            activity.setResult(0, new Intent().putExtra(CameraActivity.CAMERA_ACTIVITY_RESULT, scanResult.f()));
        }
        androidx.fragment.app.r activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    public void onScanTimeOut() {
        CaptureFragment captureFragment = this.captureFragment;
        if (captureFragment != null) {
            captureFragment.resumeDecoding();
        }
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        String string;
        d dVar;
        TextView textView;
        String string2;
        d dVar2;
        TextView textView2;
        String string3;
        d dVar3;
        TextView textView3;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null && (string3 = arguments.getString(LOOKING_MESSAGE_KEY)) != null && (dVar3 = this.binding) != null && (textView3 = dVar3.lookingTextView) != null) {
            textView3.setText(string3);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string2 = arguments2.getString(CONFIRMATION_MESSAGE_KEY)) != null && (dVar2 = this.binding) != null && (textView2 = dVar2.confirmationLabel) != null) {
            textView2.setText(string2);
        }
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string = arguments3.getString(CONFIRMATION_ICON_KEY)) == null || (dVar = this.binding) == null || (textView = dVar.iconConfirmation) == null) {
            return;
        }
        textView.setText(o.c(string, null, 1, null));
    }

    public void setUserVisibleHint(boolean isVisibleToUser) {
        super/*androidx.fragment.app.Fragment*/.setUserVisibleHint(isVisibleToUser);
        this.scanViewVisible = isVisibleToUser;
    }
}
