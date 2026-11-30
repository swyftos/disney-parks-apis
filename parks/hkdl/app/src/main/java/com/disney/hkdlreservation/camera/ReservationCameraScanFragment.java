package com.disney.hkdlreservation.camera;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.r;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import com.disney.hkdlreservation.databinding.CameraScanFragmentBinding;
import com.google.android.material.appbar.AppBarLayout;
import j70.g;
import j70.l;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import q80.s;
import vd0.q;
import wo.f;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001>B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0006J-\u0010\u0014\u001a\u00020\u00072\b\b\u0001\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010\u0012\u001a\u00020\u00102\b\b\u0003\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\u0006J\u000f\u0010\"\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010\u0006J\u000f\u0010#\u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010\u0006J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u000bH\u0017¢\u0006\u0004\b%\u0010\u000eJ\u0013\u0010&\u001a\u00020\u0007*\u00020\u0002H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u001aH\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J#\u00102\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u00010.2\b\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0007H\u0016¢\u0006\u0004\b4\u0010\u0006J\u0019\u00107\u001a\u00020\u00072\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b7\u00108R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010<\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/disney/hkdlreservation/camera/ReservationCameraScanFragment;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "Lcom/disney/hkdlreservation/databinding/CameraScanFragmentBinding;", "Lc70/d;", "Lq80/s;", "<init>", "()V", "", "trackAnalyticsState", "startScan", "showScannerOverlay", "", "visibleToUser", "setupScanConfig", "(Z)V", "updateUIPermissionsGranted", "", "color", "text", "newPaddingTop", "setScannerHintStyle", "(III)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onResume", "onPause", "onDestroy", "isVisibleToUser", "setUserVisibleHint", "onViewCreated", "(Lcom/disney/hkdlreservation/databinding/CameraScanFragmentBinding;)V", "layoutInflater", "createViewBinding", "(Landroid/view/LayoutInflater;)Lcom/disney/hkdlreservation/databinding/CameraScanFragmentBinding;", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Lvd0/q;", "scanResult", "Landroid/graphics/Bitmap;", "barcode", "onScanSuccess", "(Lvd0/q;Landroid/graphics/Bitmap;)V", "onScanTimeOut", "", "p0", "onScanError", "(Ljava/lang/Throwable;)V", "Lz60/a;", "captureFragment", "Lz60/a;", "scanViewVisible", "Z", "Companion", "hkdl-reservation-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ReservationCameraScanFragment extends HKDLBaseFragment<CameraScanFragmentBinding> implements c70.d, s {
    private z60.a captureFragment;
    private boolean scanViewVisible;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/hkdlreservation/camera/ReservationCameraScanFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/hkdlreservation/camera/ReservationCameraScanFragment;", "hkdl-reservation-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ReservationCameraScanFragment newInstance() {
            return new ReservationCameraScanFragment();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$2(ReservationCameraScanFragment reservationCameraScanFragment, View view) {
        r activity = reservationCameraScanFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    private final void setScannerHintStyle(int color, int text, int newPaddingTop) {
        TextView textView = ((CameraScanFragmentBinding) getBinding()).scannerHintText;
        textView.setVisibility(0);
        textView.setTextColor(textView.getResources().getColor(color));
        textView.setText(text);
        textView.setPadding(textView.getPaddingLeft(), (int) textView.getResources().getDimension(newPaddingTop), textView.getPaddingRight(), textView.getPaddingBottom());
    }

    static /* synthetic */ void setScannerHintStyle$default(ReservationCameraScanFragment reservationCameraScanFragment, int i, int i2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setScannerHintStyle");
        }
        if ((i4 & 4) != 0) {
            i3 = j70.d.zero_dimen;
        }
        reservationCameraScanFragment.setScannerHintStyle(i, i2, i3);
    }

    private final void setupScanConfig(boolean visibleToUser) {
        if (visibleToUser) {
            ((CameraScanFragmentBinding) getBinding()).scannerFragmentContainer.setVisibility(0);
            return;
        }
        ((CameraScanFragmentBinding) getBinding()).scannerFragmentContainer.setVisibility(8);
        z60.a aVar = this.captureFragment;
        if (aVar != null) {
            aVar.onPause();
        }
    }

    private final void showScannerOverlay() {
        ImageView imageView = ((CameraScanFragmentBinding) getBinding()).scannedSnapshot;
        imageView.setImageBitmap(null);
        imageView.setImageResource(R.color.transparent);
        imageView.setVisibility(4);
        ((CameraScanFragmentBinding) getBinding()).scannerHintText.setVisibility(0);
    }

    private final void startScan() {
        showScannerOverlay();
        z60.a aVar = this.captureFragment;
        if (aVar != null) {
            aVar.onResume();
        }
    }

    private final void trackAnalyticsState() {
    }

    private final void updateUIPermissionsGranted() {
        setScannerHintStyle(j70.c.white, l.scanner_hint, j70.d.scan_view_center_text_padding);
        setupScanConfig(true);
        z60.a aVar = this.captureFragment;
        if (aVar != null) {
            aVar.F2(this);
        }
        startScan();
    }

    public /* bridge */ void denied(f fVar) {
        super.denied(fVar);
    }

    public /* bridge */ void deniedPermanently(f fVar) {
        super.deniedPermanently(fVar);
    }

    public String getAnalyticsPageName() {
        return "page.detailname";
    }

    public /* bridge */ void granted(f fVar) {
        super.granted(fVar);
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(com.disney.hkdlreservation.R.layout.camera_scan_fragment, container, false);
        if (savedInstanceState == null) {
            z60.a aVarY2 = z60.a.y2();
            this.captureFragment = aVarY2;
            if (aVarY2 == null || (bundle = aVarY2.getArguments()) == null) {
                bundle = new Bundle();
            }
            z60.a aVar = this.captureFragment;
            if (aVar != null) {
                bundle.putBoolean("preferences_decode_Data_Matrix", true);
                bundle.putBoolean("preferences_decode_QR", true);
                bundle.putBoolean("preferences_decode_PDF417", true);
                bundle.putBoolean("preferences_decode_1D_industrial", true);
                bundle.putSerializable("preferences_front_light_mode", a70.d.OFF.toString());
                aVar.setArguments(bundle);
            }
            z60.a aVar2 = this.captureFragment;
            if (aVar2 != null) {
                getChildFragmentManager().r().b(g.scannerFragmentContainer, aVar2).k();
            }
        } else {
            z60.a aVarN0 = getChildFragmentManager().n0(g.scannerFragmentContainer);
            Intrinsics.checkNotNull(aVarN0, "null cannot be cast to non-null type com.disney.wdpro.scanner.zxing.client.CaptureFragment");
            this.captureFragment = aVarN0;
        }
        z60.a aVar3 = this.captureFragment;
        if (aVar3 != null) {
            aVar3.F2((c70.d) null);
        }
        ((CameraScanFragmentBinding) getBinding()).getRoot().setBackgroundColor(Color.argb(150, 44, 53, 61));
        ((CameraScanFragmentBinding) getBinding()).getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlreservation.camera.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReservationCameraScanFragment.onCreateView$lambda$2(this.a, view);
            }
        });
        AppBarLayout appBarLayoutFindViewById = viewInflate.findViewById(com.disney.hkdlreservation.R.id.camera_activity_header_container);
        Intrinsics.checkNotNullExpressionValue(appBarLayoutFindViewById, "findViewById(...)");
        AppBarLayout appBarLayout = appBarLayoutFindViewById;
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(appBarLayout, "elevation", 0.1f));
        appBarLayout.setStateListAnimator(stateListAnimator);
        return viewInflate;
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        z60.a aVar = this.captureFragment;
        if (aVar != null) {
            aVar.F2((c70.d) null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onPause() {
        super/*com.disney.wdpro.commons.f*/.onPause();
        z60.a aVar = this.captureFragment;
        if (aVar != null) {
            aVar.onPause();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        super/*com.disney.wdpro.commons.f*/.onResume();
        updateUIPermissionsGranted();
    }

    public void onScanError(Throwable p0) {
    }

    public void onScanSuccess(q scanResult, Bitmap barcode) {
        r activity = getActivity();
        if (activity != null) {
            ReservationCameraActivity.Companion companion = ReservationCameraActivity.INSTANCE;
            activity.setResult(companion.getCAMERA_ACTIVITY_RESULT_CODE_OK(), new Intent().putExtra(companion.getCAMERA_ACTIVITY_RESULT(), scanResult != null ? scanResult.f() : null));
        }
        r activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    public void onScanTimeOut() {
    }

    public void onViewCreated(CameraScanFragmentBinding cameraScanFragmentBinding) {
        Intrinsics.checkNotNullParameter(cameraScanFragmentBinding, "<this>");
    }

    @Deprecated(message = "Deprecated in Java")
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super/*androidx.fragment.app.Fragment*/.setUserVisibleHint(isVisibleToUser);
        this.scanViewVisible = isVisibleToUser;
    }

    /* JADX INFO: renamed from: createViewBinding, reason: merged with bridge method [inline-methods] */
    public CameraScanFragmentBinding m66createViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        CameraScanFragmentBinding cameraScanFragmentBindingInflate = CameraScanFragmentBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(cameraScanFragmentBindingInflate, "inflate(...)");
        return cameraScanFragmentBindingInflate;
    }
}
