package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import Ka.l;
import L7.EnumC1442g0;
import L7.EnumC1451l;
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
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import io.realm.W;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.domain.apis.form.PremierAccessCheckBeforeRequest;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterByCategoryV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessOfferOption;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessSelectChildSeatFragment;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.I0;
import jp.tokyodisneyresort.portalapp.utils.ViewOnClickListenerC4361a0;
import kotlin.m;
import p088g8.PremierAccessTicket;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.AbstractC4965h6;
import p283v8.ActionCreate;
import p296w8.O3;
import p311xa.A0;
import p311xa.H;
import p311xa.f1;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: PremierAccessSelectChildSeatFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R(\u0010 \u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001f\u0010\u0004\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001c\u0010=\u001a\b\u0012\u0004\u0012\u00020:098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000f0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006B"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessSelectChildSeatFragment;", "La7/b;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/a;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lt7/h6;", "b", "Lt7/h6;", "binding", "Lv8/d;", "c", "Lv8/d;", "C", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "getDispatcher$annotations", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "E", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)V", "sharedStore", "Lw8/O3;", "e", "Lw8/O3;", "A", "()Lw8/O3;", "setActionCreator", "(Lw8/O3;)V", "actionCreator", "Ls7/U;", "f", "Ls7/U;", "D", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessOfferOption;", "g", "Ljava/util/List;", "offerOptions", "Lkotlin/Function0;", "h", "LKa/a;", "onBackHandler", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PremierAccessSelectChildSeatFragment extends p008a7.b implements jp.tokyodisneyresort.portalapp.ui.premieraccess.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AbstractC4965h6 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PremierAccessScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public O3 actionCreator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private List<? extends PremierAccessOfferOption> offerOptions = C4423q.k();

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<G> onBackHandler = new Ka.a() { // from class: ha.f1
        @Override // Ka.a
        public final Object invoke() {
            return PremierAccessSelectChildSeatFragment.J(this.f34212a);
        }
    };

    /* JADX INFO: compiled from: PremierAccessSelectChildSeatFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46194a;

        static {
            int[] iArr = new int[EnumC1442g0.values().length];
            try {
                iArr[EnumC1442g0.ADD_SEAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f46194a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            p283v8.d.c(PremierAccessSelectChildSeatFragment.this.C(), new ActionCreate[]{PremierAccessSelectChildSeatFragment.this.A().X()}, null, null, 6, null);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            p283v8.d.c(PremierAccessSelectChildSeatFragment.this.C(), new ActionCreate[]{PremierAccessSelectChildSeatFragment.this.A().V()}, null, null, 6, null);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PremierAccessSelectChildSeatFragment f46198b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46199a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f46200b;

            public a(View view, d dVar) {
                this.f46199a = view;
                this.f46200b = dVar;
            }

            public final void a(Long l10) {
                this.f46199a.setOnClickListener(this.f46200b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public d(View view, PremierAccessSelectChildSeatFragment premierAccessSelectChildSeatFragment) {
            this.f46197a = view;
            this.f46198b = premierAccessSelectChildSeatFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46197a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46197a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46197a, this)));
            AbstractC4965h6 abstractC4965h6 = this.f46198b.binding;
            if (abstractC4965h6 == null) {
                C4448t.w("binding");
                abstractC4965h6 = null;
            }
            Group additionalSeatGroup = abstractC4965h6.f53479w;
            C4448t.e(additionalSeatGroup, "additionalSeatGroup");
            if (additionalSeatGroup.getVisibility() != 0) {
                p283v8.d.c(this.f46198b.C(), new ActionCreate[]{this.f46198b.A().t0(null)}, null, null, 6, null);
            }
            O1.d.a(this.f46198b).L(R$id.action_premierAccessSelectChildSeatFragment_to_premierAccessFacilitySelectFragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F(PremierAccessSelectChildSeatFragment premierAccessSelectChildSeatFragment, PremierAccessMasterV3 premierAccessMasterV3) {
        PremierAccessMasterByCategoryV2 premierAccessMasterByCategoryV2;
        PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequestGn;
        PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequestGn2;
        PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequestGn3;
        PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequestGn4;
        W<PremierAccessMasterByCategoryV2> wFn;
        PremierAccessMasterByCategoryV2 next;
        EnumC1451l enumC1451lA6;
        String strGn = null;
        if (premierAccessMasterV3 == null || (wFn = premierAccessMasterV3.Fn()) == null) {
            premierAccessMasterByCategoryV2 = null;
        } else {
            Iterator<PremierAccessMasterByCategoryV2> it = wFn.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                enumC1451lA6 = next.a6();
            } while ((enumC1451lA6 != null ? jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.b(enumC1451lA6) : null) != jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44177k);
            premierAccessMasterByCategoryV2 = next;
        }
        AbstractC4965h6 abstractC4965h6 = premierAccessSelectChildSeatFragment.binding;
        if (abstractC4965h6 == null) {
            C4448t.w("binding");
            abstractC4965h6 = null;
        }
        TextView cautionTitle = abstractC4965h6.f53481y;
        C4448t.e(cautionTitle, "cautionTitle");
        f1.l(cautionTitle, (premierAccessMasterByCategoryV2 == null || (premierAccessCheckBeforeRequestGn4 = premierAccessMasterByCategoryV2.Gn()) == null) ? null : premierAccessCheckBeforeRequestGn4.Fn());
        AbstractC4965h6 abstractC4965h7 = premierAccessSelectChildSeatFragment.binding;
        if (abstractC4965h7 == null) {
            C4448t.w("binding");
            abstractC4965h7 = null;
        }
        TextView cautionText = abstractC4965h7.f53480x;
        C4448t.e(cautionText, "cautionText");
        f1.l(cautionText, (premierAccessMasterByCategoryV2 == null || (premierAccessCheckBeforeRequestGn3 = premierAccessMasterByCategoryV2.Gn()) == null) ? null : premierAccessCheckBeforeRequestGn3.c4());
        AbstractC4965h6 abstractC4965h8 = premierAccessSelectChildSeatFragment.binding;
        if (abstractC4965h8 == null) {
            C4448t.w("binding");
            abstractC4965h8 = null;
        }
        abstractC4965h8.f53474C.removeAllViews();
        PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequestGn5 = premierAccessMasterByCategoryV2 != null ? premierAccessMasterByCategoryV2.Gn() : null;
        if (premierAccessCheckBeforeRequestGn5 != null) {
            W<PremierAccessOfferOption> wHn = premierAccessCheckBeforeRequestGn5.Hn();
            premierAccessSelectChildSeatFragment.offerOptions = wHn;
            int i10 = 0;
            for (PremierAccessOfferOption premierAccessOfferOption : wHn) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C4423q.u();
                }
                PremierAccessOfferOption premierAccessOfferOption2 = premierAccessOfferOption;
                LayoutInflater layoutInflater = premierAccessSelectChildSeatFragment.getLayoutInflater();
                int i12 = R$layout.view_button_premier_access_child_sheet;
                AbstractC4965h6 abstractC4965h9 = premierAccessSelectChildSeatFragment.binding;
                if (abstractC4965h9 == null) {
                    C4448t.w("binding");
                    abstractC4965h9 = null;
                }
                View viewInflate = layoutInflater.inflate(i12, (ViewGroup) abstractC4965h9.f53474C, false);
                C4448t.d(viewInflate, "null cannot be cast to non-null type android.widget.RadioButton");
                RadioButton radioButton = (RadioButton) viewInflate;
                radioButton.setText(premierAccessOfferOption2.Fn());
                radioButton.setId(i10);
                radioButton.setChecked(C4448t.a(premierAccessSelectChildSeatFragment.E().J1().e(), premierAccessOfferOption2));
                AbstractC4965h6 abstractC4965h10 = premierAccessSelectChildSeatFragment.binding;
                if (abstractC4965h10 == null) {
                    C4448t.w("binding");
                    abstractC4965h10 = null;
                }
                abstractC4965h10.f53474C.addView(radioButton);
                i10 = i11;
            }
        }
        AbstractC4965h6 abstractC4965h11 = premierAccessSelectChildSeatFragment.binding;
        if (abstractC4965h11 == null) {
            C4448t.w("binding");
            abstractC4965h11 = null;
        }
        TextView textView = abstractC4965h11.f53476E;
        C4448t.c(textView);
        f1.l(textView, (premierAccessMasterByCategoryV2 == null || (premierAccessCheckBeforeRequestGn2 = premierAccessMasterByCategoryV2.Gn()) == null) ? null : premierAccessCheckBeforeRequestGn2.In());
        textView.setVisibility(4);
        AbstractC4965h6 abstractC4965h12 = premierAccessSelectChildSeatFragment.binding;
        if (abstractC4965h12 == null) {
            C4448t.w("binding");
            abstractC4965h12 = null;
        }
        TextView textView2 = abstractC4965h12.f53475D;
        C4448t.c(textView2);
        if (premierAccessMasterByCategoryV2 != null && (premierAccessCheckBeforeRequestGn = premierAccessMasterByCategoryV2.Gn()) != null) {
            strGn = premierAccessCheckBeforeRequestGn.Gn();
        }
        f1.l(textView2, strGn);
        textView2.setVisibility(4);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(PremierAccessSelectChildSeatFragment premierAccessSelectChildSeatFragment, RadioGroup radioGroup, int i10) {
        C4448t.f(radioGroup, "<unused var>");
        PremierAccessOfferOption premierAccessOfferOption = premierAccessSelectChildSeatFragment.offerOptions.get(i10);
        AbstractC4965h6 abstractC4965h6 = premierAccessSelectChildSeatFragment.binding;
        if (abstractC4965h6 == null) {
            C4448t.w("binding");
            abstractC4965h6 = null;
        }
        abstractC4965h6.f53472A.setEnabled(true);
        p283v8.d.c(premierAccessSelectChildSeatFragment.C(), new ActionCreate[]{premierAccessSelectChildSeatFragment.A().q0(premierAccessOfferOption)}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(PremierAccessSelectChildSeatFragment premierAccessSelectChildSeatFragment, PremierAccessOfferOption it) {
        C4448t.f(it, "it");
        EnumC1442g0 enumC1442g0Hn = it.Hn();
        AbstractC4965h6 abstractC4965h6 = null;
        if ((enumC1442g0Hn == null ? -1 : a.f46194a[enumC1442g0Hn.ordinal()]) == 1) {
            AbstractC4965h6 abstractC4965h7 = premierAccessSelectChildSeatFragment.binding;
            if (abstractC4965h7 == null) {
                C4448t.w("binding");
            } else {
                abstractC4965h6 = abstractC4965h7;
            }
            Group additionalSeatGroup = abstractC4965h6.f53479w;
            C4448t.e(additionalSeatGroup, "additionalSeatGroup");
            additionalSeatGroup.setVisibility(0);
            Integer numE = premierAccessSelectChildSeatFragment.E().p1().e();
            p283v8.d.c(premierAccessSelectChildSeatFragment.C(), new ActionCreate[]{premierAccessSelectChildSeatFragment.A().t0(Integer.valueOf(numE != null ? numE.intValue() : 1))}, null, null, 6, null);
        } else {
            AbstractC4965h6 abstractC4965h8 = premierAccessSelectChildSeatFragment.binding;
            if (abstractC4965h8 == null) {
                C4448t.w("binding");
            } else {
                abstractC4965h6 = abstractC4965h8;
            }
            Group additionalSeatGroup2 = abstractC4965h6.f53479w;
            C4448t.e(additionalSeatGroup2, "additionalSeatGroup");
            additionalSeatGroup2.setVisibility(8);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x002d  */
    public static final G I(PremierAccessSelectChildSeatFragment premierAccessSelectChildSeatFragment, int i10) {
        int size;
        List<PremierAccessTicket> listE = premierAccessSelectChildSeatFragment.E().t1().e();
        if (listE == null || listE.isEmpty()) {
            List<PremierAccessTicket> listE2 = premierAccessSelectChildSeatFragment.E().b().e();
            if (listE2 != null) {
                size = listE2.size();
            } else {
                size = 0;
            }
        } else {
            List<PremierAccessTicket> listE3 = premierAccessSelectChildSeatFragment.E().x1().e();
            if (listE3 != null) {
                size = listE3.size();
            } else {
                size = 0;
            }
        }
        AbstractC4965h6 abstractC4965h6 = premierAccessSelectChildSeatFragment.binding;
        AbstractC4965h6 abstractC4965h7 = null;
        if (abstractC4965h6 == null) {
            C4448t.w("binding");
            abstractC4965h6 = null;
        }
        abstractC4965h6.f53477F.setText(String.valueOf(i10));
        AbstractC4965h6 abstractC4965h8 = premierAccessSelectChildSeatFragment.binding;
        if (abstractC4965h8 == null) {
            C4448t.w("binding");
            abstractC4965h8 = null;
        }
        abstractC4965h8.f53482z.setEnabled(i10 > 1);
        AbstractC4965h6 abstractC4965h9 = premierAccessSelectChildSeatFragment.binding;
        if (abstractC4965h9 == null) {
            C4448t.w("binding");
        } else {
            abstractC4965h7 = abstractC4965h9;
        }
        abstractC4965h7.f53473B.setEnabled(i10 < size);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(PremierAccessSelectChildSeatFragment premierAccessSelectChildSeatFragment) {
        premierAccessSelectChildSeatFragment.K(O1.d.a(premierAccessSelectChildSeatFragment), premierAccessSelectChildSeatFragment.A(), premierAccessSelectChildSeatFragment.C(), R$id.premierAccessSelectChildSeatFragment);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(PremierAccessSelectChildSeatFragment premierAccessSelectChildSeatFragment) {
        premierAccessSelectChildSeatFragment.onBackHandler.invoke();
        return G.f62060a;
    }

    public final O3 A() {
        O3 o10 = this.actionCreator;
        if (o10 != null) {
            return o10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.d C() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U D() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final PremierAccessScreenStore E() {
        PremierAccessScreenStore premierAccessScreenStore = this.sharedStore;
        if (premierAccessScreenStore != null) {
            return premierAccessScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public void K(m mVar, O3 o10, p283v8.d dVar, int i10) {
        jp.tokyodisneyresort.portalapp.ui.premieraccess.a.C0422a.b(this, mVar, o10, dVar, i10);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        p283v8.d.c(C(), new ActionCreate[]{A().W()}, null, null, 6, null);
        I0<PremierAccessMasterV3> i0E1 = E().E1();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(i0E1, viewLifecycleOwner, new l() { // from class: ha.g1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessSelectChildSeatFragment.F(this.f34215a, (PremierAccessMasterV3) obj);
            }
        });
        AbstractC4965h6 abstractC4965h6 = this.binding;
        if (abstractC4965h6 == null) {
            C4448t.w("binding");
            abstractC4965h6 = null;
        }
        abstractC4965h6.f53474C.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: ha.h1
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i10) {
                PremierAccessSelectChildSeatFragment.G(this.f34219a, radioGroup, i10);
            }
        });
        LiveData<PremierAccessOfferOption> liveDataJ1 = E().J1();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataJ1, viewLifecycleOwner2, new l() { // from class: ha.i1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessSelectChildSeatFragment.H(this.f34222a, (PremierAccessOfferOption) obj);
            }
        });
        LiveData<Integer> liveDataP1 = E().p1();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataP1, viewLifecycleOwner3, new l() { // from class: ha.j1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessSelectChildSeatFragment.I(this.f34228a, ((Integer) obj).intValue());
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        AbstractC4965h6 abstractC4965h6D = AbstractC4965h6.D(inflater);
        this.binding = abstractC4965h6D;
        if (abstractC4965h6D == null) {
            C4448t.w("binding");
            abstractC4965h6D = null;
        }
        View viewO = abstractC4965h6D.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        AbstractC4965h6 abstractC4965h6 = this.binding;
        if (abstractC4965h6 == null) {
            C4448t.w("binding");
            abstractC4965h6 = null;
        }
        OlcToolbar toolbar = abstractC4965h6.f53478G;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new ViewOnClickListenerC4361a0(this.onBackHandler));
        H.a(this, new Ka.a() { // from class: ha.e1
            @Override // Ka.a
            public final Object invoke() {
                return PremierAccessSelectChildSeatFragment.L(this.f34210a);
            }
        });
        AbstractC4965h6 abstractC4965h7 = this.binding;
        if (abstractC4965h7 == null) {
            C4448t.w("binding");
            abstractC4965h7 = null;
        }
        ImageView plusToggleImage = abstractC4965h7.f53473B;
        C4448t.e(plusToggleImage, "plusToggleImage");
        plusToggleImage.setOnClickListener(new b());
        AbstractC4965h6 abstractC4965h8 = this.binding;
        if (abstractC4965h8 == null) {
            C4448t.w("binding");
            abstractC4965h8 = null;
        }
        ImageView minusToggleImage = abstractC4965h8.f53482z;
        C4448t.e(minusToggleImage, "minusToggleImage");
        minusToggleImage.setOnClickListener(new c());
        AbstractC4965h6 abstractC4965h9 = this.binding;
        if (abstractC4965h9 == null) {
            C4448t.w("binding");
            abstractC4965h9 = null;
        }
        TextView nextStepText = abstractC4965h9.f53472A;
        C4448t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new d(nextStepText, this));
        U.x1(D(), "DisneyPremierAccess_SelectChildSeat", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PREMIER_ACCESS_PRE_CONFIRMATION);
    }
}
