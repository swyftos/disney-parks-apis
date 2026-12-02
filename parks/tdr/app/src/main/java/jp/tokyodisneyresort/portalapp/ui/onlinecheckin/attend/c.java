package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend;

import E9.r;
import Ka.l;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.utils.J0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.X0;

/* JADX INFO: compiled from: RouteSelectBottomSheetDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 )2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR.\u0010(\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00060 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006+"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/c;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "Lcom/google/android/material/bottomsheet/a;", "bottomSheetDialog", "Lza/G;", "e0", "(Lcom/google/android/material/bottomsheet/a;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "C", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lx7/X0;", "r", "Lx7/X0;", "Y", "()Lx7/X0;", "c0", "(Lx7/X0;)V", "binding", "Lkotlin/Function1;", "", "s", "LKa/l;", "getOnRouteSelectClickListener", "()LKa/l;", "d0", "(LKa/l;)V", "onRouteSelectClickListener", "t", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class c extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public X0 binding;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private l<? super String, G> onRouteSelectClickListener = new l() { // from class: E9.v
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.c.a0((String) obj);
        }
    };

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RouteSelectBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/c$a;", "", "<init>", "()V", "", "selectRoute", "", "routes", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/c;", "a", "(Ljava/lang/String;Ljava/util/List;)Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/c;", "TAG", "Ljava/lang/String;", "KEY_SELECT_ROUTE", "KEY_ROUTE_ELEMENT", "", "MAX_BOTTOM_SHEET_DIALOG_HEIGHT_SCALE", "D", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final c a(String selectRoute, List<String> routes) {
            C1346t.f(routes, "routes");
            c cVar = new c();
            Bundle bundle = new Bundle();
            bundle.putString("key_select_route", selectRoute);
            bundle.putStringArrayList("key_route_element", new ArrayList<>(routes));
            cVar.setArguments(bundle);
            return cVar;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(c cVar, DialogInterface dialogInterface) {
        C1346t.d(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogInterface;
        cVar.e0(aVar);
        BottomSheetBehavior bottomSheetBehaviorN = aVar.n();
        bottomSheetBehaviorN.H0(3);
        bottomSheetBehaviorN.G0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a0(String str) {
        C1346t.f(str, "<unused var>");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0(c cVar, String it) {
        C1346t.f(it, "it");
        cVar.w();
        cVar.onRouteSelectClickListener.invoke(it);
        return G.a;
    }

    private final void e0(com.google.android.material.bottomsheet.a bottomSheetDialog) {
        FrameLayout frameLayout = (FrameLayout) bottomSheetDialog.findViewById(R.id.design_bottom_sheet);
        if (frameLayout != null) {
            Context contextRequireContext = requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            int iDoubleValue = (int) (J0.a(contextRequireContext).d().doubleValue() * 0.2d);
            if (frameLayout.getHeight() > iDoubleValue) {
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                layoutParams.height = iDoubleValue;
                frameLayout.setLayoutParams(layoutParams);
            }
        }
    }

    public Dialog C(Bundle savedInstanceState) {
        Dialog dialogC = super.C(savedInstanceState);
        C1346t.e(dialogC, "onCreateDialog(...)");
        dialogC.setOnShowListener(new DialogInterface.OnShowListener() { // from class: E9.t
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.c.Z(this.a, dialogInterface);
            }
        });
        return dialogC;
    }

    public final X0 Y() {
        X0 x0 = this.binding;
        if (x0 != null) {
            return x0;
        }
        C1346t.w("binding");
        return null;
    }

    public final void c0(X0 x0) {
        C1346t.f(x0, "<set-?>");
        this.binding = x0;
    }

    public final void d0(l<? super String, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onRouteSelectClickListener = lVar;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        c0(X0.D(inflater, container, false));
        View viewO = Y().o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        List<String> listK;
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        r rVar = new r();
        String string = arguments.getString("key_select_route");
        ArrayList<String> stringArrayList = arguments.getStringArrayList("key_route_element");
        if (stringArrayList == null || (listK = C1321q.c1(stringArrayList)) == null) {
            listK = C1321q.k();
        }
        rVar.v(string, listK);
        rVar.u(new l() { // from class: E9.u
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.c.b0(this.a, (String) obj);
            }
        });
        Y().w.setAdapter(rVar);
    }
}
