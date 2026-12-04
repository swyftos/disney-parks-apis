package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import Ka.l;
import L8.C0379u;
import L8.Y;
import U7.C1911O0;
import U7.C1939o0;
import U7.C1960z0;
import U7.d1;
import U7.q1;
import W8.Q;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestConflictFragment;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p070x8.P;
import p079za.G;
import w7.U;
import x7.T4;

/* JADX INFO: compiled from: EntryRequestConflictFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010;\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006<"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestConflictFragment;", "Le7/b;", "<init>", "()V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "areas", "Lza/G;", "V", "(Ljava/util/List;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lx7/T4;", "b", "Lx7/T4;", "binding", "Lw8/d;", "c", "Lw8/d;", "H", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "K", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;)V", "sharedStore", "Lx8/P;", "e", "Lx8/P;", "G", "()Lx8/P;", "setActionCreator", "(Lx8/P;)V", "actionCreator", "Lw7/U;", "f", "Lw7/U;", "J", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class EntryRequestConflictFragment extends e7.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private T4 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public EntryRequestScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public P actionCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(C1911O0.Q((P7.e) t), C1911O0.Q((P7.e) t2));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            P1.d.a(EntryRequestConflictFragment.this).R();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ EntryRequestConflictFragment b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ c b;

            public a(View view, c cVar) {
                this.a = view;
                this.b = cVar;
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

        public c(View view, EntryRequestConflictFragment entryRequestConflictFragment) {
            this.a = view;
            this.b = entryRequestConflictFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            Object objE = this.b.K().t1().e();
            jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow timeRow = objE instanceof jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow ? (jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow) objE : null;
            if (timeRow == null) {
                return;
            }
            EntryRequestFacilityStage entryRequestFacilityStage = timeRow.getEntryRequestFacilityStage();
            if (((O7.l) this.b.K().q1().e()) == O7.l.c && entryRequestFacilityStage.bn().size() > 1) {
                this.b.V(entryRequestFacilityStage.bn());
                return;
            }
            EntryRequestAreaInfo entryRequestAreaInfo = (EntryRequestAreaInfo) entryRequestFacilityStage.bn().first();
            if (entryRequestAreaInfo != null) {
                p066w8.d.c(this.b.H(), new ActionCreate[]{this.b.G().r(entryRequestAreaInfo), this.b.G().C(entryRequestAreaInfo)}, null, null, 6, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(final EntryRequestConflictFragment entryRequestConflictFragment, List it) {
        C1346t.f(it, "it");
        T4 t4 = entryRequestConflictFragment.binding;
        T4 t5 = null;
        if (t4 == null) {
            C1346t.w("binding");
            t4 = null;
        }
        t4.A.removeAllViews();
        List listT0 = C1321q.T0(it, new a());
        T4 t6 = entryRequestConflictFragment.binding;
        if (t6 == null) {
            C1346t.w("binding");
        } else {
            t5 = t6;
        }
        LinearLayout reservationListContainer = t5.A;
        C1346t.e(reservationListContainer, "reservationListContainer");
        C1939o0.A(listT0, reservationListContainer, new l() { // from class: W8.M
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConflictFragment.M(this.a, (P7.e) obj);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Q M(EntryRequestConflictFragment entryRequestConflictFragment, P7.e it) {
        C1346t.f(it, "it");
        Context contextRequireContext = entryRequestConflictFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        Q q = new Q(contextRequireContext, null, 0, 6, null);
        q.setReservationData(it);
        return q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(EntryRequestConflictFragment entryRequestConflictFragment, boolean z) {
        if (z) {
            p066w8.d.c(entryRequestConflictFragment.H(), new ActionCreate[]{entryRequestConflictFragment.G().E((Long) entryRequestConflictFragment.K().s1().e())}, null, null, 6, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O(EntryRequestConflictFragment entryRequestConflictFragment, EntryRequestSeatTypeInfo it) {
        C1346t.f(it, "it");
        if (((O7.l) entryRequestConflictFragment.K().q1().e()) == O7.l.c) {
            P1.d.a(entryRequestConflictFragment).L(R.id.action_entryRequestConflictFragment_to_entryRequestPreConfirmFragment);
        } else {
            C0379u.Companion companion = C0379u.INSTANCE;
            C0379u.b bVar = C0379u.b.ENTRY_REQUEST;
            String strC4 = it.c4();
            if (strC4 == null) {
                strC4 = "";
            }
            final C0379u c0379uA = companion.a(bVar, strC4);
            c0379uA.Y(new Ka.a() { // from class: W8.N
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestConflictFragment.P(c0379uA);
                }
            });
            c0379uA.Z(new Ka.a() { // from class: W8.O
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestConflictFragment.Q(c0379uA);
                }
            });
            c0379uA.N(entryRequestConflictFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P(C0379u c0379u) {
        P1.d.a(c0379u).L(R.id.action_entryRequestConflictFragment_to_entryRequestConfirmFragment);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(C0379u c0379u) {
        P1.d.a(c0379u).L(R.id.action_entryRequestConflictFragment_to_entryRequestSelectFragment);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(EntryRequestConflictFragment entryRequestConflictFragment, EntryRequestFacilityV2 it) {
        C1346t.f(it, "it");
        T4 t4 = entryRequestConflictFragment.binding;
        T4 t5 = null;
        if (t4 == null) {
            C1346t.w("binding");
            t4 = null;
        }
        FacilityIconView facilityIconView = t4.E;
        Entertainment entertainmentFn = it.fn();
        facilityIconView.J(entertainmentFn != null ? entertainmentFn.mh() : null, it.K6(), R.drawable.icon_showparade_02);
        T4 t6 = entryRequestConflictFragment.binding;
        if (t6 == null) {
            C1346t.w("binding");
        } else {
            t5 = t6;
        }
        TextView showName = t5.F;
        C1346t.e(showName, "showName");
        d1.j(showName, it.nn());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x003a  */
    public static final G S(EntryRequestConflictFragment entryRequestConflictFragment, jp.tokyodisneyresort.portalapp.ui.entryrequest.a aVar) {
        String string;
        T4 t4 = null;
        jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow timeRow = aVar instanceof jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow ? (jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow) aVar : null;
        if (timeRow != null) {
            String string2 = entryRequestConflictFragment.getString(R.string.label_time);
            C1346t.e(string2, "getString(...)");
            Date dateGn = timeRow.getEntryRequestFacilityStage().gn();
            String strA = dateGn != null ? M.a(dateGn, string2) : null;
            Date dateCn = timeRow.getEntryRequestFacilityStage().cn();
            String strA2 = dateCn != null ? M.a(dateCn, string2) : null;
            if (strA == null && strA2 == null) {
                string = null;
            } else if (strA2 != null) {
                string = strA == null ? entryRequestConflictFragment.getString(R.string.label_return_time_curtain, new Object[]{strA2}) : entryRequestConflictFragment.getString(R.string.label_return_time_open_to_curtain, new Object[]{strA, strA2});
            } else if (strA != null) {
                string = entryRequestConflictFragment.getString(R.string.label_return_time_open, new Object[]{strA});
            } else {
                string = null;
            }
            T4 t5 = entryRequestConflictFragment.binding;
            if (t5 == null) {
                C1346t.w("binding");
            } else {
                t4 = t5;
            }
            AppCompatTextView openAndCurtainBoldTimeTextView = t4.z;
            C1346t.e(openAndCurtainBoldTimeTextView, "openAndCurtainBoldTimeTextView");
            d1.j(openAndCurtainBoldTimeTextView, string);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V(final List<? extends EntryRequestAreaInfo> areas) {
        Y yB = Y.INSTANCE.b(new l() { // from class: W8.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConflictFragment.X(this.a, areas, (L8.Y.a) obj);
            }
        });
        yB.o(new l() { // from class: W8.G
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConflictFragment.Y(areas, this, (String) obj);
            }
        });
        yB.N(getChildFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X(EntryRequestConflictFragment entryRequestConflictFragment, List list, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(entryRequestConflictFragment.getString(R.string.label_area_select_dialog_description));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String name = ((EntryRequestAreaInfo) it.next()).getName();
            if (name == null) {
                name = "";
            }
            build.a(name, Y.b.PRIMARY);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y(List list, EntryRequestConflictFragment entryRequestConflictFragment, String label) {
        C1346t.f(label, "label");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            EntryRequestAreaInfo entryRequestAreaInfo = (EntryRequestAreaInfo) it.next();
            if (C1346t.a(entryRequestAreaInfo.getName(), label)) {
                p066w8.d.c(entryRequestConflictFragment.H(), new ActionCreate[]{entryRequestConflictFragment.G().r(entryRequestAreaInfo), entryRequestConflictFragment.G().C(entryRequestAreaInfo)}, null, null, 6, null);
                return G.a;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final P G() {
        P p = this.actionCreator;
        if (p != null) {
            return p;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final p066w8.d H() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U J() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final EntryRequestScreenStore K() {
        EntryRequestScreenStore entryRequestScreenStore = this.sharedStore;
        if (entryRequestScreenStore != null) {
            return entryRequestScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LiveData<EntryRequestFacilityV2> liveDataP1 = K().p1();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataP1, viewLifecycleOwner, new l() { // from class: W8.H
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConflictFragment.R(this.a, (EntryRequestFacilityV2) obj);
            }
        });
        LiveData<jp.tokyodisneyresort.portalapp.ui.entryrequest.a> liveDataT1 = K().t1();
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataT1, viewLifecycleOwner2, new l() { // from class: W8.I
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConflictFragment.S(this.a, (jp.tokyodisneyresort.portalapp.ui.entryrequest.a) obj);
            }
        });
        LiveData<List<P7.e>> liveDataH1 = K().h1();
        m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataH1, viewLifecycleOwner3, new l() { // from class: W8.J
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConflictFragment.L(this.a, (List) obj);
            }
        });
        LiveData<Boolean> liveDataY = C1960z0.y(K().o1());
        m viewLifecycleOwner4 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY, viewLifecycleOwner4, new l() { // from class: W8.K
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConflictFragment.N(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<EntryRequestSeatTypeInfo> liveDataR1 = K().r1();
        m viewLifecycleOwner5 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataR1, viewLifecycleOwner5, new l() { // from class: W8.L
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConflictFragment.O(this.a, (EntryRequestSeatTypeInfo) obj);
            }
        });
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        ViewDataBinding viewDataBindingD = T4.D(inflater);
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
        T4 t4 = this.binding;
        T4 t5 = null;
        if (t4 == null) {
            C1346t.w("binding");
            t4 = null;
        }
        OlcToolbar toolbar = t4.H;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        T4 t6 = this.binding;
        if (t6 == null) {
            C1346t.w("binding");
        } else {
            t5 = t6;
        }
        TextView nextStepText = t5.y;
        C1346t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new c(nextStepText, this));
        J().w1("Reserve_Conflict");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.s0);
    }
}
