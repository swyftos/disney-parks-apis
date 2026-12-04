package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import Ka.l;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.o;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import n0.e0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1314j;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.n4;

/* JADX INFO: compiled from: SeatSelectDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R.\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00160\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/e;", "Landroidx/fragment/app/o;", "<init>", "()V", "Landroid/view/View;", "Q", "()Landroid/view/View;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "parent", "", "label", "Landroid/widget/TextView;", "V", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Ljava/lang/String;)Landroid/widget/TextView;", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "C", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lkotlin/Function1;", "Lza/G;", "q", "LKa/l;", "S", "()LKa/l;", "o", "(LKa/l;)V", "onClickListener", "r", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class e extends o {

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private l<? super String, G> onClickListener = new l() { // from class: W8.B1
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return jp.tokyodisneyresort.portalapp.ui.entryrequest.e.X((String) obj);
        }
    };

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.entryrequest.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SeatSelectDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/e$a;", "", "<init>", "()V", "", "", "buttonNames", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/e;", "a", "(Ljava/util/List;)Ljp/tokyodisneyresort/portalapp/ui/entryrequest/e;", "TAG", "Ljava/lang/String;", "KEY_BUTTON_LABELS", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final e a(List<String> buttonNames) {
            C1346t.f(buttonNames, "buttonNames");
            Bundle bundle = new Bundle();
            bundle.putStringArray("key_button_labels", (String[]) buttonNames.toArray(new String[0]));
            e eVar = new e();
            eVar.setArguments(bundle);
            return eVar;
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
            e.this.w();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ String b;

        public c(String str) {
            this.b = str;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            e.this.S().invoke(this.b);
            e.this.w();
        }
    }

    private final View Q() {
        List listL0;
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        final n4 n4VarD = n4.D(getLayoutInflater());
        C1346t.e(n4VarD, "inflate(...)");
        ImageButton closeButton = n4VarD.x;
        C1346t.e(closeButton, "closeButton");
        closeButton.setOnClickListener(new b());
        String[] stringArray = arguments.getStringArray("key_button_labels");
        if (stringArray != null && (listL0 = C1314j.l0(stringArray)) != null) {
            LinearLayout buttonsLayout = n4VarD.w;
            C1346t.e(buttonsLayout, "buttonsLayout");
        }
        View viewO = n4VarD.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView R(e eVar, n4 n4Var, String str) {
        LayoutInflater layoutInflater = eVar.getLayoutInflater();
        C1346t.e(layoutInflater, "getLayoutInflater(...)");
        LinearLayout buttonsLayout = n4Var.w;
        C1346t.e(buttonsLayout, "buttonsLayout");
        C1346t.c(str);
        return eVar.V(layoutInflater, buttonsLayout, str);
    }

    private final TextView V(LayoutInflater inflater, ViewGroup parent, String label) {
        View viewInflate = inflater.inflate(R.layout.view_button_primary, parent, false);
        C1346t.d(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewInflate;
        textView.setText(label);
        textView.setOnClickListener(new c(label));
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X(String it) {
        C1346t.f(it, "it");
        return G.a;
    }

    public Dialog C(Bundle savedInstanceState) {
        Dialog dialog = new Dialog(requireContext());
        dialog.setContentView(Q());
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            e0.b(window, false);
        }
        return dialog;
    }

    public final l<String, G> S() {
        return this.onClickListener;
    }

    public final void o(l<? super String, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClickListener = lVar;
    }
}
