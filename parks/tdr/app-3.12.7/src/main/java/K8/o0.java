package K8;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.Spotlight;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC5035p4;
import p311xa.f1;

/* JADX INFO: compiled from: TakeOverDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0001\u0018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR.\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"LK8/o0;", "Landroidx/fragment/app/o;", "LK8/m0;", "<init>", "()V", "Landroid/view/View;", "N", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "C", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lkotlin/Function1;", "LK8/p0;", "Lza/G;", "q", "LKa/l;", "O", "()LKa/l;", "p", "(LKa/l;)V", "onClickListener", "r", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class o0 extends DialogInterfaceOnCancelListenerC2316o implements m0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super p0, p337za.G> onClickListener = new Ka.l() { // from class: K8.n0
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return o0.Q((p0) obj);
        }
    };

    /* JADX INFO: renamed from: K8.o0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TakeOverDialogFragment.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"LK8/o0$a;", "", "<init>", "()V", "LK8/p0;", "takeOverType", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Spotlight;", "spotlightList", "LK8/o0;", "a", "(LK8/p0;Ljava/util/List;)LK8/o0;", "", "TAG", "Ljava/lang/String;", "KEY_TAKEOVER_TYPE", "KEY_SHOW_ACTION", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final o0 a(p0 takeOverType, List<? extends Spotlight> spotlightList) {
            Boolean boolValueOf;
            C4448t.f(takeOverType, "takeOverType");
            o0 o0Var = new o0();
            p337za.q qVarA = p337za.w.a("key_takeover_type", takeOverType);
            if (spotlightList != null) {
                boolean z10 = false;
                if (!spotlightList.isEmpty()) {
                    Iterator<T> it = spotlightList.iterator();
                    while (it.hasNext()) {
                        if (((Spotlight) it.next()).Jn() == takeOverType.getSpotlightIdentifier()) {
                            z10 = true;
                            break;
                        }
                    }
                }
                boolValueOf = Boolean.valueOf(z10);
            } else {
                boolValueOf = null;
            }
            o0Var.setArguments(p106i0.d.a(qVarA, p337za.w.a("key_show_action", boolValueOf)));
            return o0Var;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p0 f5013b;

        public b(p0 p0Var) {
            this.f5013b = p0Var;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            o0.this.O().invoke(this.f5013b);
            p230r7.g.f51057a.C1(new Date());
            o0.this.w();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            p230r7.g.f51057a.C1(new Date());
            o0.this.w();
        }
    }

    private final View N() {
        AbstractC5035p4 abstractC5035p4D = AbstractC5035p4.D(getLayoutInflater());
        C4448t.e(abstractC5035p4D, "inflate(...)");
        Bundle arguments = getArguments();
        Object obj = arguments != null ? arguments.get("key_takeover_type") : null;
        p0 p0Var = obj instanceof p0 ? (p0) obj : null;
        Bundle arguments2 = getArguments();
        boolean z10 = arguments2 != null ? arguments2.getBoolean("key_show_action") : false;
        if (p0Var != null) {
            abstractC5035p4D.f53896D.setClipToOutline(true);
            abstractC5035p4D.f53895C.setImageResource(p0Var.getHeaderImageRes());
            TextView title = abstractC5035p4D.f53897E;
            C4448t.e(title, "title");
            f1.j(title, getString(p0Var.getTitleTextRes()));
            TextView description = abstractC5035p4D.f53901z;
            C4448t.e(description, "description");
            f1.j(description, getString(p0Var.getDescriptionTextRes()));
            TextView action = abstractC5035p4D.f53898w;
            C4448t.e(action, "action");
            f1.j(action, getString(p0Var.getActionTextRes()));
            TextView action2 = abstractC5035p4D.f53898w;
            C4448t.e(action2, "action");
            action2.setVisibility(z10 ? 0 : 8);
            TextView action3 = abstractC5035p4D.f53898w;
            C4448t.e(action3, "action");
            action3.setOnClickListener(new b(p0Var));
            ImageView close = abstractC5035p4D.f53899x;
            C4448t.e(close, "close");
            close.setOnClickListener(new c());
            p230r7.g gVar = p230r7.g.f51057a;
            Set<p0> setX = gVar.X();
            setX.add(p0Var);
            gVar.B1(setX);
        }
        H(false);
        View viewO = abstractC5035p4D.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G Q(p0 it) {
        C4448t.f(it, "it");
        return p337za.G.f62060a;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o
    public Dialog C(Bundle savedInstanceState) {
        Dialog dialog = new Dialog(requireContext());
        dialog.setContentView(N());
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            p159m0.e0.b(window, false);
        }
        return dialog;
    }

    public Ka.l<p0, p337za.G> O() {
        return this.onClickListener;
    }

    @Override // K8.m0
    public void p(Ka.l<? super p0, p337za.G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onClickListener = lVar;
    }
}
