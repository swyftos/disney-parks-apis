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
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import bp.m;
import c70.d;
import com.disney.wdpro.commons.f;
import j70.g;
import j70.i;
import j70.l;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import r70.b;
import vd0.q;
import wo.s;
import z70.c;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 <2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001=B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0005J\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u0019\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010#\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010$\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010\u0005J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u000eH\u0016¢\u0006\u0004\b&\u0010\u0011J#\u0010+\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010\u0005J\u0019\u00100\u001a\u00020\u00062\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\tH\u0016¢\u0006\u0004\b2\u00103R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010:\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006>"}, d2 = {"Lcom/disney/wdpro/support/linking/a;", "Lcom/disney/wdpro/commons/f;", "Lc70/d;", "Lq80/s;", "<init>", "()V", "", "trackAnalyticsState", "p2", "", "message", "q2", "(Ljava/lang/String;)V", "startScan", "", "visibleToUser", "setupScanConfig", "(Z)V", "updateUIPermissionsGranted", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "onDestroy", "onDestroyView", "isVisibleToUser", "setUserVisibleHint", "Lvd0/q;", "scanResult", "Landroid/graphics/Bitmap;", "barcode", "onScanSuccess", "(Lvd0/q;Landroid/graphics/Bitmap;)V", "onScanTimeOut", "", "e", "onScanError", "(Ljava/lang/Throwable;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Lz60/a;", "captureFragment", "Lz60/a;", "Lz70/c;", "binding", "Lz70/c;", "scanViewVisible", "Z", "Companion", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCameraScanFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraScanFragment.kt\ncom/disney/wdpro/support/linking/CameraScanFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,213:1\n1#2:214\n*E\n"})
public class a extends f implements d, s {
    private c binding;
    private z60.a captureFragment;
    private boolean scanViewVisible;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.support.linking.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/support/linking/a$a;", "", "<init>", "()V", "", "lookingMessage", "confirmationMessage", "confirmationIcon", "Lcom/disney/wdpro/support/linking/a;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/support/linking/a;", "", "VIBRATION_DURATION_MILLISECONDS", "J", "", "VIBRATION_STRENGHT", "I", "LOOKING_MESSAGE_KEY", "Ljava/lang/String;", "CONFIRMATION_MESSAGE_KEY", "CONFIRMATION_ICON_KEY", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(String lookingMessage, String confirmationMessage, String confirmationIcon) {
            a aVar = new a();
            Bundle bundle = new Bundle();
            if (lookingMessage != null) {
                bundle.putString("lookingMessageKey", lookingMessage);
            }
            if (confirmationMessage != null) {
                bundle.putString("confirmationMessageKey", confirmationMessage);
            }
            if (confirmationIcon != null) {
                bundle.putString("confirmationIconKey", confirmationIcon);
            }
            aVar.setArguments(bundle);
            return aVar;
        }

        private Companion() {
        }
    }

    private final void p2() {
        FrameLayout frameLayout;
        TextView textView;
        ConstraintLayout constraintLayout;
        c cVar = this.binding;
        if (cVar != null && (constraintLayout = cVar.grayConfirmationContainer) != null) {
            constraintLayout.setVisibility(0);
        }
        c cVar2 = this.binding;
        if (cVar2 != null && (textView = cVar2.lookingTextView) != null) {
            textView.setVisibility(8);
        }
        c cVar3 = this.binding;
        if (cVar3 != null && (frameLayout = cVar3.grayRectangle) != null) {
            frameLayout.setVisibility(8);
        }
        Vibrator vibrator = (Vibrator) androidx.core.content.a.getSystemService(requireContext(), Vibrator.class);
        if (vibrator != null) {
            vibrator.vibrate(VibrationEffect.createOneShot(1000L, 50));
        }
    }

    private final void q2(String message) {
        getActivity();
    }

    private final void setupScanConfig(boolean visibleToUser) {
        TextView textView;
        LinearLayout linearLayout;
        TextView textView2;
        LinearLayout linearLayout2;
        if (visibleToUser) {
            c cVar = this.binding;
            if (cVar != null && (linearLayout2 = cVar.scannerFragmentContainer) != null) {
                linearLayout2.setVisibility(0);
            }
            c cVar2 = this.binding;
            if (cVar2 == null || (textView2 = cVar2.lookingTextView) == null) {
                return;
            }
            textView2.setVisibility(0);
            return;
        }
        c cVar3 = this.binding;
        if (cVar3 != null && (linearLayout = cVar3.scannerFragmentContainer) != null) {
            linearLayout.setVisibility(8);
        }
        c cVar4 = this.binding;
        if (cVar4 != null && (textView = cVar4.lookingTextView) != null) {
            textView.setVisibility(8);
        }
        z60.a aVar = this.captureFragment;
        if (aVar != null) {
            aVar.onPause();
        }
    }

    private final void startScan() {
        z60.a aVar = this.captureFragment;
        if (aVar != null) {
            aVar.onResume();
        }
    }

    private final void trackAnalyticsState() {
        ((f) this).analyticsHelper.d("Linking", getClass().getSimpleName(), MapsKt.emptyMap());
    }

    private final void updateUIPermissionsGranted() {
        setupScanConfig(true);
        z60.a aVar = this.captureFragment;
        if (aVar != null) {
            aVar.F2(this);
        }
        startScan();
    }

    @Override // wo.s
    public /* bridge */ void denied(wo.f fVar) {
        super.denied(fVar);
    }

    @Override // wo.s
    public /* bridge */ void deniedPermanently(wo.f fVar) {
        super.deniedPermanently(fVar);
    }

    public String getAnalyticsPageName() {
        return "page.detailname";
    }

    @Override // wo.s
    public /* bridge */ void granted(wo.f fVar) {
        super.granted(fVar);
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        ConstraintLayout root;
        Bundle bundle;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.binding = c.c(inflater, container, false);
        if (savedInstanceState == null) {
            z60.a aVarY2 = z60.a.y2();
            this.captureFragment = aVarY2;
            if (aVarY2 != null) {
                aVarY2.E2(new b());
            }
            z60.a aVar = this.captureFragment;
            if (aVar == null || (bundle = aVar.getArguments()) == null) {
                bundle = new Bundle();
            }
            z60.a aVar2 = this.captureFragment;
            if (aVar2 != null) {
                bundle.putBoolean("preferences_decode_Data_Matrix", true);
                bundle.putBoolean("preferences_decode_QR", true);
                bundle.putBoolean("preferences_decode_PDF417", true);
                bundle.putBoolean("preferences_decode_1D_industrial", true);
                bundle.putSerializable("preferences_front_light_mode", a70.d.OFF.toString());
                aVar2.setArguments(bundle);
            }
            z60.a aVar3 = this.captureFragment;
            if (aVar3 != null) {
                getChildFragmentManager().r().b(g.scannerFragmentContainer, aVar3).k();
            }
        } else {
            Fragment fragmentN0 = getChildFragmentManager().n0(g.scannerFragmentContainer);
            Intrinsics.checkNotNull(fragmentN0, "null cannot be cast to non-null type com.disney.wdpro.scanner.zxing.client.CaptureFragment");
            this.captureFragment = (z60.a) fragmentN0;
        }
        z60.a aVar4 = this.captureFragment;
        if (aVar4 != null) {
            aVar4.F2(null);
        }
        c cVar = this.binding;
        if (cVar != null && (root = cVar.getRoot()) != null) {
            return root;
        }
        View viewInflate = inflater.inflate(i.fragment_scan_linking_hub, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        z60.a aVar = this.captureFragment;
        if (aVar != null) {
            aVar.F2(null);
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    public void onPause() {
        super.onPause();
        z60.a aVar = this.captureFragment;
        if (aVar != null) {
            aVar.onPause();
        }
    }

    public void onResume() {
        super.onResume();
        updateUIPermissionsGranted();
        trackAnalyticsState();
    }

    @Override // c70.d
    public void onScanError(Throwable e) {
        q2(m.a(getString(l.camera_link_error)));
    }

    @Override // c70.d
    public void onScanSuccess(q scanResult, Bitmap barcode) {
        if (barcode == null || scanResult == null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(String.format("Invalid scanResult [%s] or barcode [%s]", Arrays.copyOf(new Object[]{scanResult, barcode}, 2)), "format(...)");
            q2(m.a(getString(l.camera_link_error)));
            return;
        }
        p2();
        r activity = getActivity();
        if (activity != null) {
            activity.setResult(0, new Intent().putExtra("CODE_RESULT", scanResult.f()));
        }
        r activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    @Override // c70.d
    public void onScanTimeOut() {
        z60.a aVar = this.captureFragment;
        if (aVar != null) {
            aVar.D2();
        }
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        c cVar;
        TextView textView;
        String string2;
        c cVar2;
        TextView textView2;
        String string3;
        c cVar3;
        TextView textView3;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null && (string3 = arguments.getString("lookingMessageKey")) != null && (cVar3 = this.binding) != null && (textView3 = cVar3.lookingTextView) != null) {
            textView3.setText(string3);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string2 = arguments2.getString("confirmationMessageKey")) != null && (cVar2 = this.binding) != null && (textView2 = cVar2.confirmationLabel) != null) {
            textView2.setText(string2);
        }
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string = arguments3.getString("confirmationIconKey")) == null || (cVar = this.binding) == null || (textView = cVar.iconConfirmation) == null) {
            return;
        }
        textView.setText(v80.m.c(string, null, 1, null));
    }

    public void setUserVisibleHint(boolean isVisibleToUser) {
        super/*androidx.fragment.app.Fragment*/.setUserVisibleHint(isVisibleToUser);
        this.scanViewVisible = isVisibleToUser;
    }
}
