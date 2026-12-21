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
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$layout;
import p144kotlin.Metadata;
import p144kotlin.collections.C4416j;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p159m0.e0;
import p256t7.AbstractC4999l4;
import p337za.G;

/* JADX INFO: compiled from: SeatSelectDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R.\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00160\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/e;", "Landroidx/fragment/app/o;", "<init>", "()V", "Landroid/view/View;", "O", "()Landroid/view/View;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "parent", "", "label", "Landroid/widget/TextView;", "T", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Ljava/lang/String;)Landroid/widget/TextView;", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "C", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lkotlin/Function1;", "Lza/G;", "q", "LKa/l;", "R", "()LKa/l;", "p", "(LKa/l;)V", "onClickListener", "r", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e extends DialogInterfaceOnCancelListenerC2316o {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private l<? super String, G> onClickListener = new l() { // from class: V8.B1
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return jp.tokyodisneyresort.portalapp.ui.entryrequest.e.V((String) obj);
        }
    };

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.entryrequest.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SeatSelectDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/e$a;", "", "<init>", "()V", "", "", "buttonNames", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/e;", "a", "(Ljava/util/List;)Ljp/tokyodisneyresort/portalapp/ui/entryrequest/e;", "TAG", "Ljava/lang/String;", "KEY_BUTTON_LABELS", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final e a(List<String> buttonNames) {
            C4448t.f(buttonNames, "buttonNames");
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
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            e.this.w();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f43984b;

        public c(String str) {
            this.f43984b = str;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            e.this.R().invoke(this.f43984b);
            e.this.w();
        }
    }

    private final View O() {
        List listL0;
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        final AbstractC4999l4 abstractC4999l4D = AbstractC4999l4.D(getLayoutInflater());
        C4448t.e(abstractC4999l4D, "inflate(...)");
        ImageButton closeButton = abstractC4999l4D.f53682x;
        C4448t.e(closeButton, "closeButton");
        closeButton.setOnClickListener(new b());
        String[] stringArray = arguments.getStringArray("key_button_labels");
        if (stringArray != null && (listL0 = C4416j.l0(stringArray)) != null) {
            LinearLayout buttonsLayout = abstractC4999l4D.f53681w;
            C4448t.e(buttonsLayout, "buttonsLayout");
        }
        View viewO = abstractC4999l4D.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView Q(e eVar, AbstractC4999l4 abstractC4999l4, String str) {
        LayoutInflater layoutInflater = eVar.getLayoutInflater();
        C4448t.e(layoutInflater, "getLayoutInflater(...)");
        LinearLayout buttonsLayout = abstractC4999l4.f53681w;
        C4448t.e(buttonsLayout, "buttonsLayout");
        C4448t.c(str);
        return eVar.T(layoutInflater, buttonsLayout, str);
    }

    private final TextView T(LayoutInflater inflater, ViewGroup parent, String label) {
        View viewInflate = inflater.inflate(R$layout.view_button_primary, parent, false);
        C4448t.d(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewInflate;
        textView.setText(label);
        textView.setOnClickListener(new c(label));
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(String it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o
    public Dialog C(Bundle savedInstanceState) {
        Dialog dialog = new Dialog(requireContext());
        dialog.setContentView(O());
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            e0.b(window, false);
        }
        return dialog;
    }

    public final l<String, G> R() {
        return this.onClickListener;
    }

    public final void p(l<? super String, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onClickListener = lVar;
    }
}
