package K8;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o;
import jp.tokyodisneyresort.portalapp.R$string;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.T3;
import p311xa.f1;

/* JADX INFO: renamed from: K8.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ContentSelectionConfirmDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R(\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013¨\u0006\u001c"}, d2 = {"LK8/u;", "Landroidx/fragment/app/o;", "<init>", "()V", "Landroid/view/View;", "O", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "C", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lkotlin/Function0;", "Lza/G;", "q", "LKa/a;", "Q", "()LKa/a;", "W", "(LKa/a;)V", "onConfirmListener", "r", "R", "Y", "onContinueListener", "s", "a", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0989u extends DialogInterfaceOnCancelListenerC2316o {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private Ka.a<p337za.G> onConfirmListener = new Ka.a() { // from class: K8.s
        @Override // Ka.a
        public final Object invoke() {
            return C0989u.T();
        }
    };

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private Ka.a<p337za.G> onContinueListener = new Ka.a() { // from class: K8.t
        @Override // Ka.a
        public final Object invoke() {
            return C0989u.V();
        }
    };

    /* JADX INFO: renamed from: K8.u$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ContentSelectionConfirmDialogFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"LK8/u$a;", "", "<init>", "()V", "LK8/u$b;", "contentType", "", "description", "LK8/u;", "a", "(LK8/u$b;Ljava/lang/String;)LK8/u;", "TAG", "Ljava/lang/String;", "KEY_CONTENT_TYPE", "KEY_DESCRIPTION", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final C0989u a(b contentType, String description) {
            C4448t.f(contentType, "contentType");
            C4448t.f(description, "description");
            C0989u c0989u = new C0989u();
            c0989u.setArguments(p106i0.d.a(p337za.w.a("key_description", description), p337za.w.a("key_content_type", contentType)));
            return c0989u;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: K8.u$b */
    /* JADX INFO: compiled from: ContentSelectionConfirmDialogFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"LK8/u$b;", "", "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "d", "e", "f", "g", "h", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum b {
        STANDBY_PASS_ATTRACTION,
        STANDBY_PASS_SHOP_RESTAURANT,
        ENTRY_REQUEST,
        STANDBY_PASS_TICKET_CONFIRM,
        FAST_PASS_TICKET_CONFIRM,
        PREMIER_ACCESS,
        PREMIER_ACCESS_SHOW,
        PRIORITY_PASS;


        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final /* synthetic */ Ea.a f5046j = Ea.b.a(a());
    }

    /* JADX INFO: renamed from: K8.u$c */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C0989u.this.Q().invoke();
            C0989u.this.w();
        }
    }

    /* JADX INFO: renamed from: K8.u$d */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C0989u.this.R().invoke();
            C0989u.this.w();
        }
    }

    private final View O() {
        T3 t3D = T3.D(getLayoutInflater());
        C4448t.e(t3D, "inflate(...)");
        TextView title = t3D.f52852D;
        C4448t.e(title, "title");
        TextView description = t3D.f52850B;
        C4448t.e(description, "description");
        Button buttonConfirm = t3D.f52854x;
        C4448t.e(buttonConfirm, "buttonConfirm");
        Button buttonContinue = t3D.f52855y;
        C4448t.e(buttonContinue, "buttonContinue");
        H(false);
        Bundle arguments = getArguments();
        C4448t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        Object obj = arguments.get("key_content_type");
        if (obj == b.STANDBY_PASS_ATTRACTION || obj == b.FAST_PASS_TICKET_CONFIRM) {
            title.setText(getString(R$string.label_standby_pass_ticketing_check_dialog_title));
            buttonConfirm.setText(getString(R$string.label_standby_pass_to_confirm_content));
            buttonContinue.setText(getString(R$string.label_standby_pass_reselect_facility));
            f1.j(description, arguments.getString("key_description"));
        } else if (obj == b.STANDBY_PASS_TICKET_CONFIRM) {
            title.setText(getString(R$string.label_standby_pass_ticketing_check_dialog_title));
            buttonConfirm.setText(getString(R$string.label_standby_pass_to_confirm_content));
            buttonContinue.setText(getString(R$string.label_standby_pass_reselect_time));
            f1.j(description, arguments.getString("key_description", ""));
        } else if (obj == b.STANDBY_PASS_SHOP_RESTAURANT) {
            title.setText(getString(R$string.label_standby_pass_ticketing_check_dialog_title));
            buttonConfirm.setText(getString(R$string.label_standby_pass_to_confirm_content));
            buttonContinue.setText(getString(R$string.label_standby_pass_reselect_time));
            f1.j(description, arguments.getString("key_description"));
        } else if (obj == b.ENTRY_REQUEST) {
            title.setText(getString(R$string.label_entry_request_confirm_dialog_title));
            buttonConfirm.setText(getString(R$string.label_entry_request_confirm_dialog_confirm_button));
            buttonContinue.setText(getString(R$string.label_entry_request_confirm_dialog_back_button));
            f1.b(description, arguments.getString("key_description"));
        } else if (obj == b.PREMIER_ACCESS) {
            title.setText(getString(R$string.label_premier_access_content_selection_confirm_dialog_title));
            buttonConfirm.setText(getString(R$string.label_premier_access_to_confirm_content));
            buttonContinue.setText(getString(R$string.label_premier_access_reselect_facility));
            f1.j(description, arguments.getString("key_description"));
        } else if (obj == b.PREMIER_ACCESS_SHOW) {
            title.setText(getString(R$string.label_premier_access_content_selection_confirm_dialog_title));
            buttonConfirm.setText(getString(R$string.label_premier_access_to_confirm_content_show));
            buttonContinue.setText(getString(R$string.label_premier_access_reselect_show));
            f1.j(description, arguments.getString("key_description"));
        } else if (obj == b.PRIORITY_PASS) {
            title.setText(getString(R$string.label_priority_pass_ticketing_check_dialog_title));
            buttonConfirm.setText(getString(R$string.label_priority_pass_to_confirm_content));
            buttonContinue.setText(getString(R$string.label_priority_pass_reselect_facility));
            f1.j(description, arguments.getString("key_description"));
        }
        buttonConfirm.setOnClickListener(new c());
        buttonContinue.setOnClickListener(new d());
        View viewO = t3D.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G T() {
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G V() {
        return p337za.G.f62060a;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o
    public Dialog C(Bundle savedInstanceState) {
        Dialog dialog = new Dialog(requireContext());
        dialog.setContentView(O());
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            p159m0.e0.b(window, false);
        }
        return dialog;
    }

    public final Ka.a<p337za.G> Q() {
        return this.onConfirmListener;
    }

    public final Ka.a<p337za.G> R() {
        return this.onContinueListener;
    }

    public final void W(Ka.a<p337za.G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onConfirmListener = aVar;
    }

    public final void Y(Ka.a<p337za.G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onContinueListener = aVar;
    }
}
