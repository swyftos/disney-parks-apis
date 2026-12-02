package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import Ka.l;
import O1.m;
import O7.g0;
import U7.C1960z0;
import U7.d1;
import U7.q1;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import io.realm.W;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.form.PremierAccessCheckBeforeRequest;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterByCategoryV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessOfferOption;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessSelectChildSeatFragment;
import jp.tokyodisneyresort.portalapp.utils.G0;
import jp.tokyodisneyresort.portalapp.utils.Y;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p070x8.C1802o3;
import p079za.G;
import w7.U;
import x7.j6;

/* JADX INFO: compiled from: PremierAccessSelectChildSeatFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R(\u0010 \u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001f\u0010\u0004\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001c\u0010=\u001a\b\u0012\u0004\u0012\u00020:098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000f0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006B"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessSelectChildSeatFragment;", "Le7/b;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/a;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lx7/j6;", "b", "Lx7/j6;", "binding", "Lw8/d;", "c", "Lw8/d;", "C", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "getDispatcher$annotations", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "F", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)V", "sharedStore", "Lx8/o3;", "e", "Lx8/o3;", "B", "()Lx8/o3;", "setActionCreator", "(Lx8/o3;)V", "actionCreator", "Lw7/U;", "f", "Lw7/U;", "D", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessOfferOption;", "g", "Ljava/util/List;", "offerOptions", "Lkotlin/Function0;", "h", "LKa/a;", "onBackHandler", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PremierAccessSelectChildSeatFragment extends e7.b implements jp.tokyodisneyresort.portalapp.ui.premieraccess.a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private j6 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public PremierAccessScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public C1802o3 actionCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private List<? extends PremierAccessOfferOption> offerOptions = C1321q.k();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Ka.a<G> onBackHandler = new Ka.a() { // from class: ia.e1
        @Override // Ka.a
        public final Object invoke() {
            return PremierAccessSelectChildSeatFragment.L(this.a);
        }
    };

    /* JADX INFO: compiled from: PremierAccessSelectChildSeatFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[g0.values().length];
            try {
                iArr[g0.d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            p066w8.d.c(PremierAccessSelectChildSeatFragment.this.C(), new ActionCreate[]{PremierAccessSelectChildSeatFragment.this.B().Y()}, null, null, 6, null);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            p066w8.d.c(PremierAccessSelectChildSeatFragment.this.C(), new ActionCreate[]{PremierAccessSelectChildSeatFragment.this.B().W()}, null, null, 6, null);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ PremierAccessSelectChildSeatFragment b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ d b;

            public a(View view, d dVar) {
                this.a = view;
                this.b = dVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public d(View view, PremierAccessSelectChildSeatFragment premierAccessSelectChildSeatFragment) {
            this.a = view;
            this.b = premierAccessSelectChildSeatFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            j6 j6Var = this.b.binding;
            if (j6Var == null) {
                C1346t.w("binding");
                j6Var = null;
            }
            Group additionalSeatGroup = j6Var.w;
            C1346t.e(additionalSeatGroup, "additionalSeatGroup");
            if (additionalSeatGroup.getVisibility() != 0) {
                p066w8.d.c(this.b.C(), new ActionCreate[]{this.b.B().u0(null)}, null, null, 6, null);
            }
            P1.d.a(this.b).L(R.id.action_premierAccessSelectChildSeatFragment_to_premierAccessFacilitySelectFragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(PremierAccessSelectChildSeatFragment premierAccessSelectChildSeatFragment, PremierAccessMasterV3 premierAccessMasterV3) {
        PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV2;
        PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequestAn;
        PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequestAn2;
        PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequestAn3;
        PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequestAn4;
        W wZm;
        Object next;
        O7.l lVarA6;
        String strAn = null;
        if (premierAccessMasterV3 == null || (wZm = premierAccessMasterV3.Zm()) == null) {
            premierAccessMasterByCategoryV2 = null;
        } else {
            Iterator it = wZm.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                lVarA6 = ((PremierAccessMasterByCategoryV2) next).a6();
            } while ((lVarA6 != null ? jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.b(lVarA6) : null) != jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.k);
            premierAccessMasterByCategoryV2 = (PremierAccessMasterByCategoryV2) next;
        }
        j6 j6Var = premierAccessSelectChildSeatFragment.binding;
        if (j6Var == null) {
            C1346t.w("binding");
            j6Var = null;
        }
        TextView cautionTitle = j6Var.y;
        C1346t.e(cautionTitle, "cautionTitle");
        d1.l(cautionTitle, (premierAccessMasterByCategoryV2 == null || (premierAccessCheckBeforeRequestAn4 = premierAccessMasterByCategoryV2.an()) == null) ? null : premierAccessCheckBeforeRequestAn4.Zm());
        j6 j6Var2 = premierAccessSelectChildSeatFragment.binding;
        if (j6Var2 == null) {
            C1346t.w("binding");
            j6Var2 = null;
        }
        TextView cautionText = j6Var2.x;
        C1346t.e(cautionText, "cautionText");
        d1.l(cautionText, (premierAccessMasterByCategoryV2 == null || (premierAccessCheckBeforeRequestAn3 = premierAccessMasterByCategoryV2.an()) == null) ? null : premierAccessCheckBeforeRequestAn3.c4());
        j6 j6Var3 = premierAccessSelectChildSeatFragment.binding;
        if (j6Var3 == null) {
            C1346t.w("binding");
            j6Var3 = null;
        }
        j6Var3.C.removeAllViews();
        PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequestAn5 = premierAccessMasterByCategoryV2 != null ? premierAccessMasterByCategoryV2.an() : null;
        if (premierAccessCheckBeforeRequestAn5 != null) {
            W wBn = premierAccessCheckBeforeRequestAn5.bn();
            premierAccessSelectChildSeatFragment.offerOptions = wBn;
            int i = 0;
            for (Object obj : wBn) {
                int i2 = i + 1;
                if (i < 0) {
                    C1321q.u();
                }
                PremierAccessOfferOption premierAccessOfferOption = (PremierAccessOfferOption) obj;
                LayoutInflater layoutInflater = premierAccessSelectChildSeatFragment.getLayoutInflater();
                int i3 = R.layout.view_button_premier_access_child_sheet;
                j6 j6Var4 = premierAccessSelectChildSeatFragment.binding;
                if (j6Var4 == null) {
                    C1346t.w("binding");
                    j6Var4 = null;
                }
                View viewInflate = layoutInflater.inflate(i3, (ViewGroup) j6Var4.C, false);
                C1346t.d(viewInflate, "null cannot be cast to non-null type android.widget.RadioButton");
                RadioButton radioButton = (RadioButton) viewInflate;
                radioButton.setText(premierAccessOfferOption.Zm());
                radioButton.setId(i);
                radioButton.setChecked(C1346t.a(premierAccessSelectChildSeatFragment.F().J1().e(), premierAccessOfferOption));
                j6 j6Var5 = premierAccessSelectChildSeatFragment.binding;
                if (j6Var5 == null) {
                    C1346t.w("binding");
                    j6Var5 = null;
                }
                j6Var5.C.addView(radioButton);
                i = i2;
            }
        }
        j6 j6Var6 = premierAccessSelectChildSeatFragment.binding;
        if (j6Var6 == null) {
            C1346t.w("binding");
            j6Var6 = null;
        }
        TextView textView = j6Var6.E;
        C1346t.c(textView);
        d1.l(textView, (premierAccessMasterByCategoryV2 == null || (premierAccessCheckBeforeRequestAn2 = premierAccessMasterByCategoryV2.an()) == null) ? null : premierAccessCheckBeforeRequestAn2.cn());
        textView.setVisibility(4);
        j6 j6Var7 = premierAccessSelectChildSeatFragment.binding;
        if (j6Var7 == null) {
            C1346t.w("binding");
            j6Var7 = null;
        }
        TextView textView2 = j6Var7.D;
        C1346t.c(textView2);
        if (premierAccessMasterByCategoryV2 != null && (premierAccessCheckBeforeRequestAn = premierAccessMasterByCategoryV2.an()) != null) {
            strAn = premierAccessCheckBeforeRequestAn.an();
        }
        d1.l(textView2, strAn);
        textView2.setVisibility(4);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(PremierAccessSelectChildSeatFragment premierAccessSelectChildSeatFragment, RadioGroup radioGroup, int i) {
        C1346t.f(radioGroup, "<unused var>");
        PremierAccessOfferOption premierAccessOfferOption = premierAccessSelectChildSeatFragment.offerOptions.get(i);
        j6 j6Var = premierAccessSelectChildSeatFragment.binding;
        if (j6Var == null) {
            C1346t.w("binding");
            j6Var = null;
        }
        j6Var.A.setEnabled(true);
        p066w8.d.c(premierAccessSelectChildSeatFragment.C(), new ActionCreate[]{premierAccessSelectChildSeatFragment.B().r0(premierAccessOfferOption)}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(PremierAccessSelectChildSeatFragment premierAccessSelectChildSeatFragment, PremierAccessOfferOption it) {
        C1346t.f(it, "it");
        g0 g0VarBn = it.bn();
        j6 j6Var = null;
        if ((g0VarBn == null ? -1 : a.a[g0VarBn.ordinal()]) == 1) {
            j6 j6Var2 = premierAccessSelectChildSeatFragment.binding;
            if (j6Var2 == null) {
                C1346t.w("binding");
            } else {
                j6Var = j6Var2;
            }
            Group additionalSeatGroup = j6Var.w;
            C1346t.e(additionalSeatGroup, "additionalSeatGroup");
            additionalSeatGroup.setVisibility(0);
            Integer num = (Integer) premierAccessSelectChildSeatFragment.F().p1().e();
            p066w8.d.c(premierAccessSelectChildSeatFragment.C(), new ActionCreate[]{premierAccessSelectChildSeatFragment.B().u0(Integer.valueOf(num != null ? num.intValue() : 1))}, null, null, 6, null);
        } else {
            j6 j6Var3 = premierAccessSelectChildSeatFragment.binding;
            if (j6Var3 == null) {
                C1346t.w("binding");
            } else {
                j6Var = j6Var3;
            }
            Group additionalSeatGroup2 = j6Var.w;
            C1346t.e(additionalSeatGroup2, "additionalSeatGroup");
            additionalSeatGroup2.setVisibility(8);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x002d  */
    public static final G K(PremierAccessSelectChildSeatFragment premierAccessSelectChildSeatFragment, int i) {
        int size;
        Collection collection = (Collection) premierAccessSelectChildSeatFragment.F().t1().e();
        if (collection == null || collection.isEmpty()) {
            List list = (List) premierAccessSelectChildSeatFragment.F().b().e();
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
        } else {
            List list2 = (List) premierAccessSelectChildSeatFragment.F().x1().e();
            if (list2 != null) {
                size = list2.size();
            } else {
                size = 0;
            }
        }
        j6 j6Var = premierAccessSelectChildSeatFragment.binding;
        j6 j6Var2 = null;
        if (j6Var == null) {
            C1346t.w("binding");
            j6Var = null;
        }
        j6Var.F.setText(String.valueOf(i));
        j6 j6Var3 = premierAccessSelectChildSeatFragment.binding;
        if (j6Var3 == null) {
            C1346t.w("binding");
            j6Var3 = null;
        }
        j6Var3.z.setEnabled(i > 1);
        j6 j6Var4 = premierAccessSelectChildSeatFragment.binding;
        if (j6Var4 == null) {
            C1346t.w("binding");
        } else {
            j6Var2 = j6Var4;
        }
        j6Var2.B.setEnabled(i < size);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(PremierAccessSelectChildSeatFragment premierAccessSelectChildSeatFragment) {
        premierAccessSelectChildSeatFragment.M(P1.d.a(premierAccessSelectChildSeatFragment), premierAccessSelectChildSeatFragment.B(), premierAccessSelectChildSeatFragment.C(), R.id.premierAccessSelectChildSeatFragment);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(PremierAccessSelectChildSeatFragment premierAccessSelectChildSeatFragment) {
        premierAccessSelectChildSeatFragment.onBackHandler.invoke();
        return G.a;
    }

    public final C1802o3 B() {
        C1802o3 c1802o3 = this.actionCreator;
        if (c1802o3 != null) {
            return c1802o3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final p066w8.d C() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U D() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final PremierAccessScreenStore F() {
        PremierAccessScreenStore premierAccessScreenStore = this.sharedStore;
        if (premierAccessScreenStore != null) {
            return premierAccessScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public void M(m mVar, C1802o3 c1802o3, p066w8.d dVar, int i) {
        jp.tokyodisneyresort.portalapp.ui.premieraccess.a.C0153a.b(this, mVar, c1802o3, dVar, i);
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        p066w8.d.c(C(), new ActionCreate[]{B().X()}, null, null, 6, null);
        G0<PremierAccessMasterV3> g0E1 = F().E1();
        androidx.lifecycle.m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(g0E1, viewLifecycleOwner, new l() { // from class: ia.f1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessSelectChildSeatFragment.G(this.a, (PremierAccessMasterV3) obj);
            }
        });
        j6 j6Var = this.binding;
        if (j6Var == null) {
            C1346t.w("binding");
            j6Var = null;
        }
        j6Var.C.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: ia.g1
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i) {
                PremierAccessSelectChildSeatFragment.H(this.a, radioGroup, i);
            }
        });
        LiveData<PremierAccessOfferOption> liveDataJ1 = F().J1();
        androidx.lifecycle.m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataJ1, viewLifecycleOwner2, new l() { // from class: ia.h1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessSelectChildSeatFragment.J(this.a, (PremierAccessOfferOption) obj);
            }
        });
        LiveData<Integer> liveDataP1 = F().p1();
        androidx.lifecycle.m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataP1, viewLifecycleOwner3, new l() { // from class: ia.i1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessSelectChildSeatFragment.K(this.a, ((Integer) obj).intValue());
            }
        });
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        ViewDataBinding viewDataBindingD = j6.D(inflater);
        this.binding = viewDataBindingD;
        if (viewDataBindingD == null) {
            C1346t.w("binding");
            viewDataBindingD = null;
        }
        View viewO = viewDataBindingD.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        j6 j6Var = this.binding;
        j6 j6Var2 = null;
        if (j6Var == null) {
            C1346t.w("binding");
            j6Var = null;
        }
        OlcToolbar toolbar = j6Var.G;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new Y(this.onBackHandler));
        U7.G.a(this, new Ka.a() { // from class: ia.d1
            @Override // Ka.a
            public final Object invoke() {
                return PremierAccessSelectChildSeatFragment.N(this.a);
            }
        });
        j6 j6Var3 = this.binding;
        if (j6Var3 == null) {
            C1346t.w("binding");
            j6Var3 = null;
        }
        ImageView plusToggleImage = j6Var3.B;
        C1346t.e(plusToggleImage, "plusToggleImage");
        plusToggleImage.setOnClickListener(new b());
        j6 j6Var4 = this.binding;
        if (j6Var4 == null) {
            C1346t.w("binding");
            j6Var4 = null;
        }
        ImageView minusToggleImage = j6Var4.z;
        C1346t.e(minusToggleImage, "minusToggleImage");
        minusToggleImage.setOnClickListener(new c());
        j6 j6Var5 = this.binding;
        if (j6Var5 == null) {
            C1346t.w("binding");
        } else {
            j6Var2 = j6Var5;
        }
        TextView nextStepText = j6Var2.A;
        C1346t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new d(nextStepText, this));
        D().w1("DisneyPremierAccess_SelectChildSeat");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.X1);
    }
}
