package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import K8.C0989u;
import K8.Z;
import Ka.l;
import L7.EnumC1451l;
import V8.Q;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.BoldTimeTextView;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestConflictFragment;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.O;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.R4;
import p283v8.ActionCreate;
import p296w8.P;
import p311xa.A0;
import p311xa.C5738p0;
import p311xa.Q0;
import p311xa.f1;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: EntryRequestConflictFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010;\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006<"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestConflictFragment;", "La7/b;", "<init>", "()V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "areas", "Lza/G;", "T", "(Ljava/util/List;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lt7/R4;", "b", "Lt7/R4;", "binding", "Lv8/d;", "c", "Lv8/d;", "G", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "I", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;)V", "sharedStore", "Lw8/P;", "e", "Lw8/P;", "F", "()Lw8/P;", "setActionCreator", "(Lw8/P;)V", "actionCreator", "Ls7/U;", "f", "Ls7/U;", "H", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EntryRequestConflictFragment extends p008a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private R4 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public EntryRequestScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public P actionCreator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(Q0.Q((M7.e) t10), Q0.Q((M7.e) t11));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            O1.d.a(EntryRequestConflictFragment.this).R();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f43850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EntryRequestConflictFragment f43851b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f43852a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f43853b;

            public a(View view, c cVar) {
                this.f43852a = view;
                this.f43853b = cVar;
            }

            public final void a(Long l10) {
                this.f43852a.setOnClickListener(this.f43853b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public c(View view, EntryRequestConflictFragment entryRequestConflictFragment) {
            this.f43850a = view;
            this.f43851b = entryRequestConflictFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f43850a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f43850a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f43850a, this)));
            jp.tokyodisneyresort.portalapp.ui.entryrequest.a aVarE = this.f43851b.I().t1().e();
            jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow timeRow = aVarE instanceof jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow ? (jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow) aVarE : null;
            if (timeRow == null) {
                return;
            }
            EntryRequestFacilityStage entryRequestFacilityStage = timeRow.getEntryRequestFacilityStage();
            if (this.f43851b.I().q1().e() == EnumC1451l.ENTERTAINMENT && entryRequestFacilityStage.Hn().size() > 1) {
                this.f43851b.T(entryRequestFacilityStage.Hn());
                return;
            }
            EntryRequestAreaInfo entryRequestAreaInfoFirst = entryRequestFacilityStage.Hn().first();
            if (entryRequestAreaInfoFirst != null) {
                p283v8.d.c(this.f43851b.G(), new ActionCreate[]{this.f43851b.F().s(entryRequestAreaInfoFirst), this.f43851b.F().D(entryRequestAreaInfoFirst)}, null, null, 6, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(final EntryRequestConflictFragment entryRequestConflictFragment, List it) {
        C4448t.f(it, "it");
        R4 r10 = entryRequestConflictFragment.binding;
        R4 r11 = null;
        if (r10 == null) {
            C4448t.w("binding");
            r10 = null;
        }
        r10.f52778A.removeAllViews();
        List listT0 = C4423q.T0(it, new a());
        R4 r12 = entryRequestConflictFragment.binding;
        if (r12 == null) {
            C4448t.w("binding");
        } else {
            r11 = r12;
        }
        LinearLayout reservationListContainer = r11.f52778A;
        C4448t.e(reservationListContainer, "reservationListContainer");
        C5738p0.A(listT0, reservationListContainer, new l() { // from class: V8.M
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConflictFragment.K(this.f12236a, (M7.e) obj);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Q K(EntryRequestConflictFragment entryRequestConflictFragment, M7.e it) {
        C4448t.f(it, "it");
        Context contextRequireContext = entryRequestConflictFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        Q q10 = new Q(contextRequireContext, null, 0, 6, null);
        q10.setReservationData(it);
        return q10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(EntryRequestConflictFragment entryRequestConflictFragment, boolean z10) {
        if (z10) {
            p283v8.d.c(entryRequestConflictFragment.G(), new ActionCreate[]{entryRequestConflictFragment.F().F(entryRequestConflictFragment.I().s1().e())}, null, null, 6, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(EntryRequestConflictFragment entryRequestConflictFragment, EntryRequestSeatTypeInfo it) {
        C4448t.f(it, "it");
        if (entryRequestConflictFragment.I().q1().e() == EnumC1451l.ENTERTAINMENT) {
            O1.d.a(entryRequestConflictFragment).L(R$id.action_entryRequestConflictFragment_to_entryRequestPreConfirmFragment);
        } else {
            C0989u.Companion companion = C0989u.INSTANCE;
            C0989u.b bVar = C0989u.b.ENTRY_REQUEST;
            String strC4 = it.c4();
            if (strC4 == null) {
                strC4 = "";
            }
            final C0989u c0989uA = companion.a(bVar, strC4);
            c0989uA.W(new Ka.a() { // from class: V8.N
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestConflictFragment.N(c0989uA);
                }
            });
            c0989uA.Y(new Ka.a() { // from class: V8.O
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestConflictFragment.O(c0989uA);
                }
            });
            c0989uA.L(entryRequestConflictFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(C0989u c0989u) {
        O1.d.a(c0989u).L(R$id.action_entryRequestConflictFragment_to_entryRequestConfirmFragment);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O(C0989u c0989u) {
        O1.d.a(c0989u).L(R$id.action_entryRequestConflictFragment_to_entryRequestSelectFragment);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(EntryRequestConflictFragment entryRequestConflictFragment, EntryRequestFacilityV2 it) {
        C4448t.f(it, "it");
        R4 r10 = entryRequestConflictFragment.binding;
        R4 r11 = null;
        if (r10 == null) {
            C4448t.w("binding");
            r10 = null;
        }
        FacilityIconView facilityIconView = r10.f52782E;
        Entertainment entertainmentLn = it.Ln();
        facilityIconView.K(entertainmentLn != null ? entertainmentLn.Hh() : null, it.K6(), R$drawable.icon_showparade_02);
        R4 r12 = entryRequestConflictFragment.binding;
        if (r12 == null) {
            C4448t.w("binding");
        } else {
            r11 = r12;
        }
        TextView showName = r11.f52783F;
        C4448t.e(showName, "showName");
        f1.j(showName, it.Tn());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x003a  */
    public static final G R(EntryRequestConflictFragment entryRequestConflictFragment, jp.tokyodisneyresort.portalapp.ui.entryrequest.a aVar) {
        String string;
        R4 r10 = null;
        jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow timeRow = aVar instanceof jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow ? (jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow) aVar : null;
        if (timeRow != null) {
            String string2 = entryRequestConflictFragment.getString(R$string.label_time);
            C4448t.e(string2, "getString(...)");
            Date dateMn = timeRow.getEntryRequestFacilityStage().Mn();
            String strA = dateMn != null ? O.a(dateMn, string2) : null;
            Date dateIn = timeRow.getEntryRequestFacilityStage().In();
            String strA2 = dateIn != null ? O.a(dateIn, string2) : null;
            if (strA == null && strA2 == null) {
                string = null;
            } else if (strA2 != null) {
                string = strA == null ? entryRequestConflictFragment.getString(R$string.label_return_time_curtain, strA2) : entryRequestConflictFragment.getString(R$string.label_return_time_open_to_curtain, strA, strA2);
            } else if (strA != null) {
                string = entryRequestConflictFragment.getString(R$string.label_return_time_open, strA);
            } else {
                string = null;
            }
            R4 r11 = entryRequestConflictFragment.binding;
            if (r11 == null) {
                C4448t.w("binding");
            } else {
                r10 = r11;
            }
            BoldTimeTextView openAndCurtainBoldTimeTextView = r10.f52790z;
            C4448t.e(openAndCurtainBoldTimeTextView, "openAndCurtainBoldTimeTextView");
            f1.j(openAndCurtainBoldTimeTextView, string);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T(final List<? extends EntryRequestAreaInfo> areas) {
        Z zB = Z.INSTANCE.b(new l() { // from class: V8.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConflictFragment.V(this.f12218a, areas, (K8.Z.a) obj);
            }
        });
        zB.p(new l() { // from class: V8.G
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConflictFragment.W(areas, this, (String) obj);
            }
        });
        zB.L(getChildFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(EntryRequestConflictFragment entryRequestConflictFragment, List list, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(entryRequestConflictFragment.getString(R$string.label_area_select_dialog_description));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String name = ((EntryRequestAreaInfo) it.next()).getName();
            if (name == null) {
                name = "";
            }
            build.a(name, Z.b.PRIMARY);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W(List list, EntryRequestConflictFragment entryRequestConflictFragment, String label) {
        C4448t.f(label, "label");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            EntryRequestAreaInfo entryRequestAreaInfo = (EntryRequestAreaInfo) it.next();
            if (C4448t.a(entryRequestAreaInfo.getName(), label)) {
                p283v8.d.c(entryRequestConflictFragment.G(), new ActionCreate[]{entryRequestConflictFragment.F().s(entryRequestAreaInfo), entryRequestConflictFragment.F().D(entryRequestAreaInfo)}, null, null, 6, null);
                return G.f62060a;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final P F() {
        P p10 = this.actionCreator;
        if (p10 != null) {
            return p10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.d G() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U H() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final EntryRequestScreenStore I() {
        EntryRequestScreenStore entryRequestScreenStore = this.sharedStore;
        if (entryRequestScreenStore != null) {
            return entryRequestScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData<EntryRequestFacilityV2> liveDataP1 = I().p1();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataP1, viewLifecycleOwner, new l() { // from class: V8.H
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConflictFragment.Q(this.f12224a, (EntryRequestFacilityV2) obj);
            }
        });
        LiveData<jp.tokyodisneyresort.portalapp.ui.entryrequest.a> liveDataT1 = I().t1();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataT1, viewLifecycleOwner2, new l() { // from class: V8.I
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConflictFragment.R(this.f12226a, (jp.tokyodisneyresort.portalapp.ui.entryrequest.a) obj);
            }
        });
        LiveData<List<M7.e>> liveDataH1 = I().h1();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataH1, viewLifecycleOwner3, new l() { // from class: V8.J
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConflictFragment.J(this.f12228a, (List) obj);
            }
        });
        LiveData<Boolean> liveDataY = A0.y(I().o1());
        InterfaceC2340m viewLifecycleOwner4 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        A0.z(liveDataY, viewLifecycleOwner4, new l() { // from class: V8.K
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConflictFragment.L(this.f12230a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<EntryRequestSeatTypeInfo> liveDataR1 = I().r1();
        InterfaceC2340m viewLifecycleOwner5 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        A0.z(liveDataR1, viewLifecycleOwner5, new l() { // from class: V8.L
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConflictFragment.M(this.f12233a, (EntryRequestSeatTypeInfo) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        R4 r4D = R4.D(inflater);
        this.binding = r4D;
        if (r4D == null) {
            C4448t.w("binding");
            r4D = null;
        }
        View viewO = r4D.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        R4 r10 = this.binding;
        if (r10 == null) {
            C4448t.w("binding");
            r10 = null;
        }
        OlcToolbar toolbar = r10.f52785H;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        R4 r11 = this.binding;
        if (r11 == null) {
            C4448t.w("binding");
            r11 = null;
        }
        TextView nextStepText = r11.f52789y;
        C4448t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new c(nextStepText, this));
        U.x1(H(), "Reserve_Conflict", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.ENTRY_RESERVE_CONFLICT);
    }
}
