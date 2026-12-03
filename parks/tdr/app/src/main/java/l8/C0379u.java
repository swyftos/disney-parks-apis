package L8;

import U7.d1;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import x7.V3;

/* JADX INFO: renamed from: L8.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ContentSelectionConfirmDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R(\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013¨\u0006\u001c"}, d2 = {"LL8/u;", "Landroidx/fragment/app/o;", "<init>", "()V", "Landroid/view/View;", "Q", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "C", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lkotlin/Function0;", "Lza/G;", "q", "LKa/a;", "R", "()LKa/a;", "Y", "(LKa/a;)V", "onConfirmListener", "r", "S", "Z", "onContinueListener", "s", "a", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0379u extends androidx.fragment.app.o {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private Ka.a<p079za.G> onConfirmListener = new Ka.a() { // from class: L8.s
        @Override // Ka.a
        public final Object invoke() {
            return C0379u.V();
        }
    };

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private Ka.a<p079za.G> onContinueListener = new Ka.a() { // from class: L8.t
        @Override // Ka.a
        public final Object invoke() {
            return C0379u.X();
        }
    };

    /* JADX INFO: renamed from: L8.u$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ContentSelectionConfirmDialogFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"LL8/u$a;", "", "<init>", "()V", "LL8/u$b;", "contentType", "", "description", "LL8/u;", "a", "(LL8/u$b;Ljava/lang/String;)LL8/u;", "TAG", "Ljava/lang/String;", "KEY_CONTENT_TYPE", "KEY_DESCRIPTION", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final C0379u a(b contentType, String description) {
            C1346t.f(contentType, "contentType");
            C1346t.f(description, "description");
            C0379u c0379u = new C0379u();
            c0379u.setArguments(j0.d.a(new p079za.q[]{p079za.w.a("key_description", description), p079za.w.a("key_content_type", contentType)}));
            return c0379u;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: L8.u$b */
    /* JADX INFO: compiled from: ContentSelectionConfirmDialogFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"LL8/u$b;", "", "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "d", "e", "f", "g", "h", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public enum b {
        STANDBY_PASS_ATTRACTION,
        STANDBY_PASS_SHOP_RESTAURANT,
        ENTRY_REQUEST,
        STANDBY_PASS_TICKET_CONFIRM,
        FAST_PASS_TICKET_CONFIRM,
        PREMIER_ACCESS,
        PREMIER_ACCESS_SHOW,
        PRIORITY_PASS;

        private static final /* synthetic */ Ea.a j = Ea.b.a(a());
    }

    /* JADX INFO: renamed from: L8.u$c */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C0379u.this.R().invoke();
            C0379u.this.w();
        }
    }

    /* JADX INFO: renamed from: L8.u$d */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C0379u.this.S().invoke();
            C0379u.this.w();
        }
    }

    private final View Q() {
        V3 v3D = V3.D(getLayoutInflater());
        C1346t.e(v3D, "inflate(...)");
        TextView title = v3D.D;
        C1346t.e(title, "title");
        TextView description = v3D.B;
        C1346t.e(description, "description");
        Button buttonConfirm = v3D.x;
        C1346t.e(buttonConfirm, "buttonConfirm");
        Button buttonContinue = v3D.y;
        C1346t.e(buttonContinue, "buttonContinue");
        J(false);
        Bundle arguments = getArguments();
        C1346t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        Object obj = arguments.get("key_content_type");
        if (obj == b.STANDBY_PASS_ATTRACTION || obj == b.FAST_PASS_TICKET_CONFIRM) {
            title.setText(getString(R.string.label_standby_pass_ticketing_check_dialog_title));
            buttonConfirm.setText(getString(R.string.label_standby_pass_to_confirm_content));
            buttonContinue.setText(getString(R.string.label_standby_pass_reselect_facility));
            d1.j(description, arguments.getString("key_description"));
        } else if (obj == b.STANDBY_PASS_TICKET_CONFIRM) {
            title.setText(getString(R.string.label_standby_pass_ticketing_check_dialog_title));
            buttonConfirm.setText(getString(R.string.label_standby_pass_to_confirm_content));
            buttonContinue.setText(getString(R.string.label_standby_pass_reselect_time));
            d1.j(description, arguments.getString("key_description", ""));
        } else if (obj == b.STANDBY_PASS_SHOP_RESTAURANT) {
            title.setText(getString(R.string.label_standby_pass_ticketing_check_dialog_title));
            buttonConfirm.setText(getString(R.string.label_standby_pass_to_confirm_content));
            buttonContinue.setText(getString(R.string.label_standby_pass_reselect_time));
            d1.j(description, arguments.getString("key_description"));
        } else if (obj == b.ENTRY_REQUEST) {
            title.setText(getString(R.string.label_entry_request_confirm_dialog_title));
            buttonConfirm.setText(getString(R.string.label_entry_request_confirm_dialog_confirm_button));
            buttonContinue.setText(getString(R.string.label_entry_request_confirm_dialog_back_button));
            d1.b(description, arguments.getString("key_description"));
        } else if (obj == b.PREMIER_ACCESS) {
            title.setText(getString(R.string.label_premier_access_content_selection_confirm_dialog_title));
            buttonConfirm.setText(getString(R.string.label_premier_access_to_confirm_content));
            buttonContinue.setText(getString(R.string.label_premier_access_reselect_facility));
            d1.j(description, arguments.getString("key_description"));
        } else if (obj == b.PREMIER_ACCESS_SHOW) {
            title.setText(getString(R.string.label_premier_access_content_selection_confirm_dialog_title));
            buttonConfirm.setText(getString(R.string.label_premier_access_to_confirm_content_show));
            buttonContinue.setText(getString(R.string.label_premier_access_reselect_show));
            d1.j(description, arguments.getString("key_description"));
        } else if (obj == b.PRIORITY_PASS) {
            title.setText(getString(R.string.label_priority_pass_ticketing_check_dialog_title));
            buttonConfirm.setText(getString(R.string.label_priority_pass_to_confirm_content));
            buttonContinue.setText(getString(R.string.label_priority_pass_reselect_facility));
            d1.j(description, arguments.getString("key_description"));
        }
        buttonConfirm.setOnClickListener(new c());
        buttonContinue.setOnClickListener(new d());
        View viewO = v3D.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G V() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G X() {
        return p079za.G.a;
    }

    public Dialog C(Bundle savedInstanceState) {
        Dialog dialog = new Dialog(requireContext());
        dialog.setContentView(Q());
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            n0.e0.b(window, false);
        }
        return dialog;
    }

    public final Ka.a<p079za.G> R() {
        return this.onConfirmListener;
    }

    public final Ka.a<p079za.G> S() {
        return this.onContinueListener;
    }

    public final void Y(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onConfirmListener = aVar;
    }

    public final void Z(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onContinueListener = aVar;
    }
}
