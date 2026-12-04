package L8;

import U7.d1;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.Spotlight;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import x7.r4;

/* JADX INFO: compiled from: TakeOverDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0001\u0018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR.\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"LL8/n0;", "Landroidx/fragment/app/o;", "LL8/l0;", "<init>", "()V", "Landroid/view/View;", "P", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "C", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lkotlin/Function1;", "LL8/o0;", "Lza/G;", "q", "LKa/l;", "Q", "()LKa/l;", "o", "(LKa/l;)V", "onClickListener", "r", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class n0 extends androidx.fragment.app.o implements l0 {

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private Ka.l<? super o0, p079za.G> onClickListener = new Ka.l() { // from class: L8.m0
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return n0.R((o0) obj);
        }
    };

    /* JADX INFO: renamed from: L8.n0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TakeOverDialogFragment.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"LL8/n0$a;", "", "<init>", "()V", "LL8/o0;", "takeOverType", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Spotlight;", "spotlightList", "LL8/n0;", "a", "(LL8/o0;Ljava/util/List;)LL8/n0;", "", "TAG", "Ljava/lang/String;", "KEY_TAKEOVER_TYPE", "KEY_SHOW_ACTION", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final n0 a(o0 takeOverType, List<? extends Spotlight> spotlightList) {
            Boolean boolValueOf;
            C1346t.f(takeOverType, "takeOverType");
            n0 n0Var = new n0();
            p079za.q qVarA = p079za.w.a("key_takeover_type", takeOverType);
            if (spotlightList != null) {
                boolean z = false;
                if (!spotlightList.isEmpty()) {
                    Iterator<T> it = spotlightList.iterator();
                    while (it.hasNext()) {
                        if (((Spotlight) it.next()).dn() == takeOverType.getSpotlightIdentifier()) {
                            z = true;
                            break;
                        }
                    }
                }
                boolValueOf = Boolean.valueOf(z);
            } else {
                boolValueOf = null;
            }
            n0Var.setArguments(j0.d.a(new p079za.q[]{qVarA, p079za.w.a("key_show_action", boolValueOf)}));
            return n0Var;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ o0 b;

        public b(o0 o0Var) {
            this.b = o0Var;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            n0.this.Q().invoke(this.b);
            v7.f.a.C1(new Date());
            n0.this.w();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            v7.f.a.C1(new Date());
            n0.this.w();
        }
    }

    private final View P() {
        r4 r4VarD = r4.D(getLayoutInflater());
        C1346t.e(r4VarD, "inflate(...)");
        Bundle arguments = getArguments();
        Object obj = arguments != null ? arguments.get("key_takeover_type") : null;
        o0 o0Var = obj instanceof o0 ? (o0) obj : null;
        Bundle arguments2 = getArguments();
        boolean z = arguments2 != null ? arguments2.getBoolean("key_show_action") : false;
        if (o0Var != null) {
            r4VarD.D.setClipToOutline(true);
            r4VarD.C.setImageResource(o0Var.getHeaderImageRes());
            TextView title = r4VarD.E;
            C1346t.e(title, "title");
            d1.j(title, getString(o0Var.getTitleTextRes()));
            TextView description = r4VarD.z;
            C1346t.e(description, "description");
            d1.j(description, getString(o0Var.getDescriptionTextRes()));
            TextView action = r4VarD.w;
            C1346t.e(action, "action");
            d1.j(action, getString(o0Var.getActionTextRes()));
            TextView action2 = r4VarD.w;
            C1346t.e(action2, "action");
            action2.setVisibility(z ? 0 : 8);
            TextView action3 = r4VarD.w;
            C1346t.e(action3, "action");
            action3.setOnClickListener(new b(o0Var));
            ImageView close = r4VarD.x;
            C1346t.e(close, "close");
            close.setOnClickListener(new c());
            v7.f fVar = v7.f.a;
            Set setX = fVar.X();
            setX.add(o0Var);
            fVar.B1(setX);
        }
        J(false);
        View viewO = r4VarD.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G R(o0 it) {
        C1346t.f(it, "it");
        return p079za.G.a;
    }

    public Dialog C(Bundle savedInstanceState) {
        Dialog dialog = new Dialog(requireContext());
        dialog.setContentView(P());
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            n0.e0.b(window, false);
        }
        return dialog;
    }

    public Ka.l<o0, p079za.G> Q() {
        return this.onClickListener;
    }

    @Override // L8.l0
    public void o(Ka.l<? super o0, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClickListener = lVar;
    }
}
