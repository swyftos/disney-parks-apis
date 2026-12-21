package jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring;

import A8.b;
import Ka.l;
import R7.FastPassTicket;
import R7.StandbyPassOffer;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import androidx.p013lifecycle.u;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.R$style;
import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.RefactoredFastPassConfirmFragment;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import jp.tokyodisneyresort.portalapp.utils.O;
import kotlin.m;
import p037c9.i0;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.InterfaceC4443n;
import p243s7.EnumC4875b;
import p256t7.AbstractC5036p5;
import p283v8.ActionCreate;
import p283v8.v;
import p296w8.V3;
import p311xa.A0;
import p311xa.C5742s;
import p311xa.H;
import p311xa.f1;
import p311xa.s1;
import p337za.G;
import p337za.InterfaceC5828g;

/* JADX INFO: compiled from: RefactoredFastPassConfirmFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u0010018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00108\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u0010:\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u00107R\u0014\u0010<\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u00107¨\u0006="}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/RefactoredFastPassConfirmFragment;", "La7/b;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/a;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/d;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lt7/p5;", "b", "Lt7/p5;", "binding", "Lv8/d;", "c", "Lv8/d;", "I", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "J", "()Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;)V", "sharedStore", "Lw8/V3;", "e", "Lw8/V3;", "H", "()Lw8/V3;", "setActionCreator", "(Lw8/V3;)V", "actionCreator", "Lkotlin/Function0;", "f", "LKa/a;", "back", "Ls7/b;", "q", "()Ls7/b;", "attractionScreenName", "i", "shopScreenName", "j", "restaurantScreenName", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RefactoredFastPassConfirmFragment extends p008a7.b implements jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a, d {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AbstractC5036p5 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public RefactoredFastPassScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public V3 actionCreator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<G> back = new Ka.a() { // from class: d9.C
        @Override // Ka.a
        public final Object invoke() {
            return RefactoredFastPassConfirmFragment.F(this.f32867a);
        }
    };

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RefactoredFastPassConfirmFragment.this.back.invoke();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f44127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RefactoredFastPassConfirmFragment f44128b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f44129a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f44130b;

            public a(View view, b bVar) {
                this.f44129a = view;
                this.f44130b = bVar;
            }

            public final void a(Long l10) {
                this.f44129a.setOnClickListener(this.f44130b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public b(View view, RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment) {
            this.f44127a = view;
            this.f44128b = refactoredFastPassConfirmFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f44127a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f44127a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f44127a, this)));
            jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarE = this.f44128b.J().c().e();
            if (bVarE == null) {
                bVarE = jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44173g;
            }
            StandbyPassOffer standbyPassOfferE = this.f44128b.J().Q0().e();
            if (standbyPassOfferE != null) {
                p283v8.d.c(this.f44128b.I(), new ActionCreate[]{this.f44128b.H().M(standbyPassOfferE, bVarE)}, v.FULL_SCREEN, null, 4, null);
            }
        }
    }

    /* JADX INFO: compiled from: RefactoredFastPassConfirmFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class c implements u, InterfaceC4443n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ l f44131a;

        c(l function) {
            C4448t.f(function, "function");
            this.f44131a = function;
        }

        @Override // p144kotlin.jvm.internal.InterfaceC4443n
        public final InterfaceC5828g<?> a() {
            return this.f44131a;
        }

        @Override // androidx.p013lifecycle.u
        public final /* synthetic */ void b(Object obj) {
            this.f44131a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof u) && (obj instanceof InterfaceC4443n)) {
                return C4448t.a(a(), ((InterfaceC4443n) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F(RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment) {
        StandbyPassOffer standbyPassOfferE = refactoredFastPassConfirmFragment.J().Q0().e();
        refactoredFastPassConfirmFragment.P(O1.d.a(refactoredFastPassConfirmFragment), refactoredFastPassConfirmFragment.H(), refactoredFastPassConfirmFragment.J(), refactoredFastPassConfirmFragment.I(), standbyPassOfferE != null ? standbyPassOfferE.getStartAt() : null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(final RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment, StandbyPassOffer standbyPassOffer) {
        if (standbyPassOffer == null) {
            return G.f62060a;
        }
        AbstractC5036p5 abstractC5036p5 = refactoredFastPassConfirmFragment.binding;
        AbstractC5036p5 abstractC5036p6 = null;
        if (abstractC5036p5 == null) {
            C4448t.w("binding");
            abstractC5036p5 = null;
        }
        TextView textView = abstractC5036p5.f53908G;
        int i10 = R$string.label_fastpass_time_format;
        Date startAt = standbyPassOffer.getStartAt();
        String string = refactoredFastPassConfirmFragment.getString(R$string.label_time);
        C4448t.e(string, "getString(...)");
        String strA = O.a(startAt, string);
        Date endAt = standbyPassOffer.getEndAt();
        String string2 = refactoredFastPassConfirmFragment.getString(R$string.label_time);
        C4448t.e(string2, "getString(...)");
        textView.setText(refactoredFastPassConfirmFragment.getString(i10, strA, O.a(endAt, string2)));
        if (standbyPassOffer.getHasOfferChanged()) {
            AbstractC5036p5 abstractC5036p7 = refactoredFastPassConfirmFragment.binding;
            if (abstractC5036p7 == null) {
                C4448t.w("binding");
                abstractC5036p7 = null;
            }
            TextView useTimeCaption = abstractC5036p7.f53909H;
            C4448t.e(useTimeCaption, "useTimeCaption");
            useTimeCaption.setVisibility(0);
            AbstractC5036p5 abstractC5036p8 = refactoredFastPassConfirmFragment.binding;
            if (abstractC5036p8 == null) {
                C4448t.w("binding");
                abstractC5036p8 = null;
            }
            TextView useTimeTitle = abstractC5036p8.f53911J;
            C4448t.e(useTimeTitle, "useTimeTitle");
            f1.c(useTimeTitle, R$style.S1O2);
            AbstractC5036p5 abstractC5036p9 = refactoredFastPassConfirmFragment.binding;
            if (abstractC5036p9 == null) {
                C4448t.w("binding");
                abstractC5036p9 = null;
            }
            TextView useTime = abstractC5036p9.f53908G;
            C4448t.e(useTime, "useTime");
            f1.c(useTime, R$style.B2O2);
            AbstractC5036p5 abstractC5036p10 = refactoredFastPassConfirmFragment.binding;
            if (abstractC5036p10 == null) {
                C4448t.w("binding");
            } else {
                abstractC5036p6 = abstractC5036p10;
            }
            TextView useTimeCaption2 = abstractC5036p6.f53909H;
            C4448t.e(useTimeCaption2, "useTimeCaption");
            f1.c(useTimeCaption2, R$style.C2O2);
        } else {
            AbstractC5036p5 abstractC5036p11 = refactoredFastPassConfirmFragment.binding;
            if (abstractC5036p11 == null) {
                C4448t.w("binding");
                abstractC5036p11 = null;
            }
            TextView useTimeCaption3 = abstractC5036p11.f53909H;
            C4448t.e(useTimeCaption3, "useTimeCaption");
            useTimeCaption3.setVisibility(8);
            AbstractC5036p5 abstractC5036p12 = refactoredFastPassConfirmFragment.binding;
            if (abstractC5036p12 == null) {
                C4448t.w("binding");
                abstractC5036p12 = null;
            }
            TextView useTimeTitle2 = abstractC5036p12.f53911J;
            C4448t.e(useTimeTitle2, "useTimeTitle");
            f1.c(useTimeTitle2, R$style.S1B4);
            AbstractC5036p5 abstractC5036p13 = refactoredFastPassConfirmFragment.binding;
            if (abstractC5036p13 == null) {
                C4448t.w("binding");
            } else {
                abstractC5036p6 = abstractC5036p13;
            }
            TextView useTime2 = abstractC5036p6.f53908G;
            C4448t.e(useTime2, "useTime");
            f1.c(useTime2, R$style.B2B4);
        }
        LiveData<Boolean> liveDataR0 = refactoredFastPassConfirmFragment.J().R0();
        InterfaceC2340m viewLifecycleOwner = refactoredFastPassConfirmFragment.getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataR0, viewLifecycleOwner, new l() { // from class: d9.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassConfirmFragment.L(this.f32870a, ((Boolean) obj).booleanValue());
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment, boolean z10) {
        AbstractC5036p5 abstractC5036p5 = refactoredFastPassConfirmFragment.binding;
        if (abstractC5036p5 == null) {
            C4448t.w("binding");
            abstractC5036p5 = null;
        }
        abstractC5036p5.f53915z.setEnabled(z10);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(final RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment, final A8.b it) {
        C4448t.f(it, "it");
        if (C5742s.H(it.getError()) || C5742s.e1(it.getError()) || C5742s.X0(it.getError())) {
            Throwable error = it.getError();
            Context contextRequireContext = refactoredFastPassConfirmFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            M.S(C5742s.h(error, contextRequireContext, false, null, 6, null));
        } else {
            Ka.a aVar = new Ka.a() { // from class: d9.D
                @Override // Ka.a
                public final Object invoke() {
                    return RefactoredFastPassConfirmFragment.N(this.f32868a, it);
                }
            };
            Context contextRequireContext2 = refactoredFastPassConfirmFragment.requireContext();
            C4448t.e(contextRequireContext2, "requireContext(...)");
            Throwable error2 = it.getError();
            Ka.a aVar2 = new Ka.a() { // from class: d9.E
                @Override // Ka.a
                public final Object invoke() {
                    return RefactoredFastPassConfirmFragment.O();
                }
            };
            N n10 = N.DIALOG;
            String string = refactoredFastPassConfirmFragment.getString(R$string.label_dialog_title_error);
            C4448t.e(string, "getString(...)");
            M.s(contextRequireContext2, error2, aVar2, aVar, n10, string, false, 64, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment, A8.b bVar) {
        p283v8.d dVarI = refactoredFastPassConfirmFragment.I();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarI, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(final RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment, List list) {
        AbstractC5036p5 abstractC5036p5 = refactoredFastPassConfirmFragment.binding;
        AbstractC5036p5 abstractC5036p6 = null;
        if (abstractC5036p5 == null) {
            C4448t.w("binding");
            abstractC5036p5 = null;
        }
        ReservationExplanationItemView.e(abstractC5036p5.f53905D, R$string.label_fastpass_confirm_quantity_title, refactoredFastPassConfirmFragment.getString(R$string.label_fastpass_use_ticket_num, Integer.valueOf(list != null ? list.size() : 0)), false, 4, null);
        if (list != null) {
            AbstractC5036p5 abstractC5036p7 = refactoredFastPassConfirmFragment.binding;
            if (abstractC5036p7 == null) {
                C4448t.w("binding");
            } else {
                abstractC5036p6 = abstractC5036p7;
            }
            LinearLayout ticketListContainer = abstractC5036p6.f53902A;
            C4448t.e(ticketListContainer, "ticketListContainer");
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i0 R(RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment, FastPassTicket it) {
        C4448t.f(it, "it");
        Context contextRequireContext = refactoredFastPassConfirmFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        i0 i0Var = new i0(contextRequireContext, null, 0, 6, null);
        i0Var.setFastPassTicket(it);
        return i0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T(RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment, R7.v it) {
        C4448t.f(it, "it");
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarE = refactoredFastPassConfirmFragment.J().c().e();
        if (bVarE == null) {
            return G.f62060a;
        }
        AbstractC5036p5 abstractC5036p5 = refactoredFastPassConfirmFragment.binding;
        AbstractC5036p5 abstractC5036p6 = null;
        if (abstractC5036p5 == null) {
            C4448t.w("binding");
            abstractC5036p5 = null;
        }
        abstractC5036p5.f53912w.K(it.getFacility().Hh(), it.getFacility().getParkType(), bVarE.getSelectedIconRes());
        AbstractC5036p5 abstractC5036p7 = refactoredFastPassConfirmFragment.binding;
        if (abstractC5036p7 == null) {
            C4448t.w("binding");
            abstractC5036p7 = null;
        }
        abstractC5036p7.f53913x.setText(it.getFacility().getName());
        AbstractC5036p5 abstractC5036p8 = refactoredFastPassConfirmFragment.binding;
        if (abstractC5036p8 == null) {
            C4448t.w("binding");
        } else {
            abstractC5036p6 = abstractC5036p8;
        }
        abstractC5036p6.f53914y.scrollTo(0, 0);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(RefactoredFastPassConfirmFragment refactoredFastPassConfirmFragment) {
        refactoredFastPassConfirmFragment.back.invoke();
        return G.f62060a;
    }

    public void G(Context context, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        d.a.a(this, context, bVar);
    }

    public final V3 H() {
        V3 v10 = this.actionCreator;
        if (v10 != null) {
            return v10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.d I() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final RefactoredFastPassScreenStore J() {
        RefactoredFastPassScreenStore refactoredFastPassScreenStore = this.sharedStore;
        if (refactoredFastPassScreenStore != null) {
            return refactoredFastPassScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a
    public void P(m mVar, V3 v10, RefactoredFastPassScreenStore refactoredFastPassScreenStore, p283v8.d dVar, Date date) {
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a.C0380a.a(this, mVar, v10, refactoredFastPassScreenStore, dVar, date);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.d
    public EnumC4875b i() {
        return EnumC4875b.STANDBY_PASS_PRE_CONFIRM;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.d
    public EnumC4875b j() {
        return EnumC4875b.STANDBY_PASS_PRE_CONFIRM;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData<List<FastPassTicket>> liveDataN0 = J().N0();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataN0, viewLifecycleOwner, new l() { // from class: d9.x
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassConfirmFragment.Q(this.f32952a, (List) obj);
            }
        });
        LiveData<R7.v> liveDataE = J().e();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataE, viewLifecycleOwner2, new l() { // from class: d9.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassConfirmFragment.T(this.f32953a, (R7.v) obj);
            }
        });
        J().Q0().i(getViewLifecycleOwner(), new c(new l() { // from class: d9.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassConfirmFragment.K(this.f32954a, (StandbyPassOffer) obj);
            }
        }));
        LiveData<A8.b> liveDataA = J().a();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner3, new l() { // from class: d9.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassConfirmFragment.M(this.f32865a, (b) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        AbstractC5036p5 abstractC5036p5D = AbstractC5036p5.D(inflater);
        this.binding = abstractC5036p5D;
        if (abstractC5036p5D == null) {
            C4448t.w("binding");
            abstractC5036p5D = null;
        }
        View viewO = abstractC5036p5D.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        AbstractC5036p5 abstractC5036p5 = this.binding;
        AbstractC5036p5 abstractC5036p6 = null;
        if (abstractC5036p5 == null) {
            C4448t.w("binding");
            abstractC5036p5 = null;
        }
        OlcToolbar toolbar = abstractC5036p5.f53907F;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new a());
        H.a(this, new Ka.a() { // from class: d9.B
            @Override // Ka.a
            public final Object invoke() {
                return RefactoredFastPassConfirmFragment.V(this.f32866a);
            }
        });
        p283v8.d.c(I(), new ActionCreate[]{H().N()}, null, null, 6, null);
        AbstractC5036p5 abstractC5036p7 = this.binding;
        if (abstractC5036p7 == null) {
            C4448t.w("binding");
        } else {
            abstractC5036p6 = abstractC5036p7;
        }
        TextView nextStepText = abstractC5036p6.f53915z;
        C4448t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new b(nextStepText, this));
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        G(contextRequireContext, J().c().e());
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.d
    public EnumC4875b q() {
        return EnumC4875b.STANDBY_PASS_ATTRACTION_CONFIRM;
    }
}
