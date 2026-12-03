package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1314j;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DateSelectBottomSheetDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u0000 )2\u00020\u0001:\u0002*+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR.\u0010(\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00060 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006,"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/i;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "Lcom/google/android/material/bottomsheet/a;", "bottomSheetDialog", "Lza/G;", "e0", "(Lcom/google/android/material/bottomsheet/a;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "C", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lx7/V0;", "r", "Lx7/V0;", "Y", "()Lx7/V0;", "c0", "(Lx7/V0;)V", "binding", "Lkotlin/Function1;", "", "s", "LKa/l;", "getOnItemClickListener", "()LKa/l;", "d0", "(LKa/l;)V", "onItemClickListener", "t", "a", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1178i extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public x7.V0 binding;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private Ka.l<? super Integer, p079za.G> onItemClickListener = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.f
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return C1178i.a0(((Integer) obj).intValue());
        }
    };

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.i$a */
    /* JADX INFO: compiled from: DateSelectBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u0015\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0010\u0010\u0014¨\u0006\u0016"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/i$a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/ui/main/my/i;", "a", "()Ljp/tokyodisneyresort/portalapp/ui/main/my/i;", "", "", "Ljava/util/List;", "getElements", "()Ljava/util/List;", "c", "(Ljava/util/List;)V", "elements", "", "b", "Ljava/lang/Integer;", "getCheckedIndex", "()Ljava/lang/Integer;", "(Ljava/lang/Integer;)V", "checkedIndex", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private List<String> elements = C1321q.k();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private Integer checkedIndex;

        public final C1178i a() {
            return C1178i.INSTANCE.c(this.elements, this.checkedIndex);
        }

        public final void b(Integer num) {
            this.checkedIndex = num;
        }

        public final void c(List<String> list) {
            C1346t.f(list, "<set-?>");
            this.elements = list;
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.i$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DateSelectBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\t2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/i$b;", "", "<init>", "()V", "", "", "elements", "", "checkedIndex", "Ljp/tokyodisneyresort/portalapp/ui/main/my/i;", "c", "(Ljava/util/List;Ljava/lang/Integer;)Ljp/tokyodisneyresort/portalapp/ui/main/my/i;", "Lkotlin/Function1;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/i$a;", "Lza/G;", "f", "b", "(LKa/l;)Ljp/tokyodisneyresort/portalapp/ui/main/my/i;", "TAG", "Ljava/lang/String;", "KEY_ELEMENT_LABELS", "KEY_CHECKED_INDEX", "", "MAX_BOTTOM_SHEET_DIALOG_HEIGHT_SCALE", "D", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final C1178i c(List<String> elements, Integer checkedIndex) {
            Bundle bundle = new Bundle();
            bundle.putStringArray("key_element_labels", (String[]) elements.toArray(new String[0]));
            if (checkedIndex != null) {
                bundle.putInt("key_checked_index", checkedIndex.intValue());
            }
            C1178i c1178i = new C1178i();
            c1178i.setArguments(bundle);
            return c1178i;
        }

        public final C1178i b(Ka.l<? super a, p079za.G> f) {
            C1346t.f(f, "f");
            a aVar = new a();
            f.invoke(aVar);
            return aVar.a();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.i$c */
    /* JADX INFO: compiled from: DateSelectBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/my/i$c", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lza/G;", "onGlobalLayout", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ Bundle b;

        c(Bundle bundle) {
            this.b = bundle;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            LinearLayoutManager layoutManager = C1178i.this.Y().w.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
            if (linearLayoutManager != null) {
                Bundle bundle = this.b;
                C1178i c1178i = C1178i.this;
                linearLayoutManager.J2((bundle.getInt("key_checked_index") + 1) - ((int) Math.ceil(((double) (linearLayoutManager.U() + 1)) / ((double) 2))), 0);
                c1178i.Y().w.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(C1178i c1178i, DialogInterface dialogInterface) {
        C1346t.d(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogInterface;
        c1178i.e0(aVar);
        BottomSheetBehavior bottomSheetBehaviorN = aVar.n();
        bottomSheetBehaviorN.H0(3);
        bottomSheetBehaviorN.G0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G a0(int i) {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G b0(C1178i c1178i, int i) {
        c1178i.onItemClickListener.invoke(Integer.valueOf(i));
        return p079za.G.a;
    }

    private final void e0(com.google.android.material.bottomsheet.a bottomSheetDialog) {
        FrameLayout frameLayout = (FrameLayout) bottomSheetDialog.findViewById(R.id.design_bottom_sheet);
        if (frameLayout != null) {
            Context contextRequireContext = requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            int iDoubleValue = (int) (jp.tokyodisneyresort.portalapp.utils.J0.a(contextRequireContext).d().doubleValue() * 0.9d);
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
        dialogC.setOnShowListener(new DialogInterface.OnShowListener() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.g
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                C1178i.Z(this.a, dialogInterface);
            }
        });
        return dialogC;
    }

    public final x7.V0 Y() {
        x7.V0 v0 = this.binding;
        if (v0 != null) {
            return v0;
        }
        C1346t.w("binding");
        return null;
    }

    public final void c0(x7.V0 v0) {
        C1346t.f(v0, "<set-?>");
        this.binding = v0;
    }

    public final void d0(Ka.l<? super Integer, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onItemClickListener = lVar;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        c0(x7.V0.D(inflater));
        return Y().o();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        List<String> listK;
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        C1158e c1158e = new C1158e();
        String[] stringArray = arguments.getStringArray("key_element_labels");
        if (stringArray == null || (listK = C1314j.l0(stringArray)) == null) {
            listK = C1321q.k();
        }
        c1158e.o(listK);
        c1158e.q((Integer) arguments.get("key_checked_index"));
        c1158e.p(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1178i.b0(this.a, ((Integer) obj).intValue());
            }
        });
        Y().w.setAdapter(c1158e);
        Y().w.getViewTreeObserver().addOnGlobalLayoutListener(new c(arguments));
    }
}
