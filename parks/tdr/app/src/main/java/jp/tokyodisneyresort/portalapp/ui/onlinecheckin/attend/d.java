package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend;

import O7.w;
import U7.C1913Y0;
import U7.J;
import U7.d1;
import android.app.Dialog;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.resource.bitmap.q;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.Serializable;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import x7.Z0;

/* JADX INFO: compiled from: RouteStepDetailBottomSheetDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/d;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "Lx7/Z0;", "r", "Lx7/Z0;", "S", "()Lx7/Z0;", "V", "(Lx7/Z0;)V", "binding", "s", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class d extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public Z0 binding;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RouteStepDetailBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/d$a;", "", "<init>", "()V", "LO7/w;", "guideSign", "", "description", "imageUrl", "", "floor", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/d;", "a", "(LO7/w;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/d;", "TAG", "Ljava/lang/String;", "KEY_GUIDE_SIGN", "KEY_DESCRIPTION", "KEY_IMAGE_URL", "KEY_FLOOR", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final d a(w guideSign, String description, String imageUrl, Integer floor) {
            d dVar = new d();
            Bundle bundle = new Bundle();
            if (guideSign != null) {
                bundle.putSerializable("key_guideSign", guideSign);
            }
            if (description != null) {
                bundle.putString("key_description", description);
            }
            if (imageUrl != null) {
                bundle.putString("key_image_url", imageUrl);
            }
            if (floor != null) {
                bundle.putInt("key_floor", floor.intValue());
            }
            dVar.setArguments(bundle);
            return dVar;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            d.this.w();
        }
    }

    public final Z0 S() {
        Z0 z0 = this.binding;
        if (z0 != null) {
            return z0;
        }
        C1346t.w("binding");
        return null;
    }

    public final void V(Z0 z0) {
        C1346t.f(z0, "<set-?>");
        this.binding = z0;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        V(Z0.D(inflater, container, false));
        View viewO = S().o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    public void onStart() {
        super/*androidx.fragment.app.o*/.onStart();
        com.google.android.material.bottomsheet.a aVarA = A();
        com.google.android.material.bottomsheet.a aVar = aVarA instanceof com.google.android.material.bottomsheet.a ? aVarA : null;
        FrameLayout frameLayout = aVar != null ? (FrameLayout) aVar.findViewById(R.id.design_bottom_sheet) : null;
        if (frameLayout != null) {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            layoutParams.height = -1;
            frameLayout.setLayoutParams(layoutParams);
            BottomSheetBehavior bottomSheetBehaviorF0 = BottomSheetBehavior.f0(frameLayout);
            C1346t.e(bottomSheetBehaviorF0, "from(...)");
            bottomSheetBehaviorF0.H0(3);
            bottomSheetBehaviorF0.G0(true);
        }
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Serializable serializable;
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        C1346t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        if (Build.VERSION.SDK_INT >= 33) {
            serializable = arguments.getSerializable("key_guideSign", w.class);
        } else {
            Serializable serializable2 = arguments.getSerializable("key_guideSign");
            if (!(serializable2 instanceof w)) {
                serializable2 = null;
            }
            serializable = (w) serializable2;
        }
        w wVar = (w) serializable;
        String string = arguments.getString("key_description");
        String string2 = arguments.getString("key_image_url");
        Integer numValueOf = arguments.containsKey("key_floor") ? Integer.valueOf(arguments.getInt("key_floor")) : null;
        Dialog dialogA = A();
        View viewFindViewById = dialogA != null ? dialogA.findViewById(R.id.design_bottom_sheet) : null;
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(0);
        }
        OlcToolbar toolbar = S().B;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        S().y.setImageResource(C1913Y0.r(wVar));
        S().w.setText(string);
        ImageView detailImage = S().x;
        C1346t.e(detailImage, "detailImage");
        J.n(detailImage, string2, 4, new q(), 0, null, 24, null);
        TextView floorText = S().z;
        C1346t.e(floorText, "floorText");
        d1.k(floorText, jp.tokyodisneyresort.portalapp.R.string.label_online_check_in_floor_number, numValueOf);
    }
}
