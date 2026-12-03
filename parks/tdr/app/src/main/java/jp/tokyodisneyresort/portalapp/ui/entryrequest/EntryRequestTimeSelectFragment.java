package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import L8.C0379u;
import L8.Y;
import O7.l;
import U7.C1946s;
import U7.C1960z0;
import U7.q1;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import io.realm.W;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestTimeSelectFragment;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.u;
import p070x8.P;
import p079za.G;
import p079za.q;
import w7.U;
import x7.f5;

/* JADX INFO: compiled from: EntryRequestTimeSelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\"\u0010?\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006@"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestTimeSelectFragment;", "Le7/b;", "<init>", "()V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "areas", "Lza/G;", "c0", "(Ljava/util/List;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lw8/d;", "b", "Lw8/d;", "K", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "c", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "M", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;)V", "sharedStore", "Lx8/P;", "d", "Lx8/P;", "J", "()Lx8/P;", "setActionCreator", "(Lx8/P;)V", "actionCreator", "Lx7/f5;", "e", "Lx7/f5;", "binding", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/b;", "f", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/b;", "adapter", "Lw7/U;", "g", "Lw7/U;", "L", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class EntryRequestTimeSelectFragment extends e7.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public EntryRequestScreenStore sharedStore;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public P actionCreator;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private f5 binding;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final jp.tokyodisneyresort.portalapp.ui.entryrequest.b adapter = new jp.tokyodisneyresort.portalapp.ui.entryrequest.b();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: compiled from: EntryRequestTimeSelectFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[l.values().length];
            try {
                iArr[l.c.ordinal()] = 1;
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
            p066w8.d.c(EntryRequestTimeSelectFragment.this.K(), new ActionCreate[]{EntryRequestTimeSelectFragment.this.J().u(null)}, null, null, 6, null);
            P1.d.a(EntryRequestTimeSelectFragment.this).R();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ EntryRequestTimeSelectFragment b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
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

        public c(View view, EntryRequestTimeSelectFragment entryRequestTimeSelectFragment) {
            this.a = view;
            this.b = entryRequestTimeSelectFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            List<? extends TicketGroupTicketV3> list = (List) this.b.M().b().e();
            if (list == null) {
                return;
            }
            Object objE = this.b.M().t1().e();
            jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow timeRow = objE instanceof jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow ? (jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow) objE : null;
            if (timeRow == null) {
                return;
            }
            p066w8.d.c(this.b.K(), new ActionCreate[]{this.b.J().J(list, timeRow.getEntryRequestFacilityStage())}, u.FULL_SCREEN, null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(EntryRequestTimeSelectFragment entryRequestTimeSelectFragment, q qVar) {
        C1346t.f(qVar, "<destruct>");
        R7.a.a aVar = (R7.a) qVar.a();
        if (!((Boolean) qVar.b()).booleanValue()) {
            return G.a;
        }
        if (aVar instanceof R7.a.a) {
            entryRequestTimeSelectFragment.c0(aVar.a());
        } else if (aVar instanceof R7.a.b) {
            R7.a.b bVar = (R7.a.b) aVar;
            p066w8.d.c(entryRequestTimeSelectFragment.K(), new ActionCreate[]{entryRequestTimeSelectFragment.J().r(bVar.a()), entryRequestTimeSelectFragment.J().C(bVar.a())}, null, null, 6, null);
        } else if (aVar instanceof R7.a.c) {
            P1.d.a(entryRequestTimeSelectFragment).L(R.id.action_entryRequestTimeSelectFragment_to_entryRequestConflictFragment);
        } else if (aVar != null) {
            throw new NoWhenBranchMatchedException();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O(EntryRequestTimeSelectFragment entryRequestTimeSelectFragment, boolean z) {
        if (z) {
            p066w8.d.c(entryRequestTimeSelectFragment.K(), new ActionCreate[]{entryRequestTimeSelectFragment.J().E((Long) entryRequestTimeSelectFragment.M().s1().e())}, null, null, 6, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P(EntryRequestTimeSelectFragment entryRequestTimeSelectFragment, EntryRequestSeatTypeInfo it) {
        C1346t.f(it, "it");
        l lVar = (l) entryRequestTimeSelectFragment.M().q1().e();
        if ((lVar == null ? -1 : a.a[lVar.ordinal()]) == 1) {
            P1.d.a(entryRequestTimeSelectFragment).L(R.id.action_entryRequestTimeSelectFragment_to_entryRequestPreConfirmFragment);
        } else {
            C0379u.Companion companion = C0379u.INSTANCE;
            C0379u.b bVar = C0379u.b.ENTRY_REQUEST;
            String strC4 = it.c4();
            if (strC4 == null) {
                strC4 = "";
            }
            final C0379u c0379uA = companion.a(bVar, strC4);
            c0379uA.Y(new Ka.a() { // from class: W8.l1
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestTimeSelectFragment.Q(c0379uA);
                }
            });
            c0379uA.Z(new Ka.a() { // from class: W8.m1
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestTimeSelectFragment.R(c0379uA);
                }
            });
            c0379uA.N(entryRequestTimeSelectFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(C0379u c0379u) {
        P1.d.a(c0379u).L(R.id.action_entryRequestTimeSelectFragment_to_entryRequestConfirmFragment);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(C0379u c0379u) {
        P1.d.a(c0379u).L(R.id.action_entryRequestTimeSelectFragment_to_entryRequestSelectFragment);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S(final EntryRequestTimeSelectFragment entryRequestTimeSelectFragment, final B8.b it) {
        C1346t.f(it, "it");
        if (C1946s.B(it.getError())) {
            Y.Companion companion = Y.INSTANCE;
            Throwable error = it.getError();
            Context contextRequireContext = entryRequestTimeSelectFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            companion.d(C1946s.h(error, contextRequireContext, false, null, 6, null)).N(entryRequestTimeSelectFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        } else {
            Ka.a aVar = new Ka.a() { // from class: W8.u1
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestTimeSelectFragment.V(this.a, it);
                }
            };
            Context contextRequireContext2 = entryRequestTimeSelectFragment.requireContext();
            C1346t.e(contextRequireContext2, "requireContext(...)");
            Throwable error2 = it.getError();
            Ka.a aVar2 = new Ka.a() { // from class: W8.v1
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestTimeSelectFragment.X();
                }
            };
            L l = L.DIALOG;
            String string = entryRequestTimeSelectFragment.getString(R.string.label_dialog_title_error);
            C1346t.e(string, "getString(...)");
            K.s(contextRequireContext2, error2, aVar2, aVar, l, string, false, 64, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(EntryRequestTimeSelectFragment entryRequestTimeSelectFragment, B8.b bVar) {
        p066w8.d dVarK = entryRequestTimeSelectFragment.K();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarK, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y(EntryRequestTimeSelectFragment entryRequestTimeSelectFragment, EntryRequestFacilityV2 it) {
        C1346t.f(it, "it");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jp.tokyodisneyresort.portalapp.ui.entryrequest.a.Header(it));
        W<EntryRequestFacilityStage> wPn = it.pn();
        ArrayList arrayList2 = new ArrayList(C1321q.v(wPn, 10));
        for (EntryRequestFacilityStage entryRequestFacilityStage : wPn) {
            C1346t.c(entryRequestFacilityStage);
            arrayList2.add(new jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow(entryRequestFacilityStage, (l) entryRequestTimeSelectFragment.M().q1().e()));
        }
        arrayList.addAll(arrayList2);
        String strC4 = it.c4();
        if (strC4 == null) {
            strC4 = "";
        }
        arrayList.add(new jp.tokyodisneyresort.portalapp.ui.entryrequest.a.Caution(strC4));
        entryRequestTimeSelectFragment.adapter.q(arrayList);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z(EntryRequestTimeSelectFragment entryRequestTimeSelectFragment, jp.tokyodisneyresort.portalapp.ui.entryrequest.a aVar) {
        entryRequestTimeSelectFragment.adapter.s(aVar);
        f5 f5Var = entryRequestTimeSelectFragment.binding;
        if (f5Var == null) {
            C1346t.w("binding");
            f5Var = null;
        }
        f5Var.x.setEnabled(true);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a0(EntryRequestTimeSelectFragment entryRequestTimeSelectFragment, boolean z) {
        EntryRequestFacilityStage entryRequestFacilityStage;
        if (z) {
            List listK = (List) entryRequestTimeSelectFragment.M().k().e();
            if (listK == null) {
                listK = C1321q.k();
            }
            if (listK.isEmpty()) {
                jp.tokyodisneyresort.portalapp.ui.entryrequest.a aVar = (jp.tokyodisneyresort.portalapp.ui.entryrequest.a) entryRequestTimeSelectFragment.M().t1().e();
                if (aVar != null) {
                    jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow timeRow = aVar instanceof jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow ? (jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow) aVar : null;
                    if (timeRow != null && (entryRequestFacilityStage = timeRow.getEntryRequestFacilityStage()) != null) {
                        p066w8.d.c(entryRequestTimeSelectFragment.K(), new ActionCreate[]{entryRequestTimeSelectFragment.J().g(entryRequestFacilityStage), entryRequestTimeSelectFragment.J().z((List) C1960z0.E(entryRequestTimeSelectFragment.M().b()))}, null, null, 6, null);
                    }
                }
            } else {
                P1.d.a(entryRequestTimeSelectFragment).L(R.id.action_entryRequestTimeSelectFragment_to_entryRequestTicketConfirmFragment);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0(EntryRequestTimeSelectFragment entryRequestTimeSelectFragment, jp.tokyodisneyresort.portalapp.ui.entryrequest.a it) {
        C1346t.f(it, "it");
        p066w8.d dVarK = entryRequestTimeSelectFragment.K();
        ActionCreate actionCreateU = entryRequestTimeSelectFragment.J().u(it);
        P pJ = entryRequestTimeSelectFragment.J();
        jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow timeRow = it instanceof jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow ? (jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow) it : null;
        p066w8.d.c(dVarK, new ActionCreate[]{actionCreateU, pJ.G(timeRow != null ? timeRow.getEntryRequestFacilityStage() : null)}, null, null, 6, null);
        return G.a;
    }

    private final void c0(final List<? extends EntryRequestAreaInfo> areas) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = areas.iterator();
        while (it.hasNext()) {
            String name = ((EntryRequestAreaInfo) it.next()).getName();
            if (name != null) {
                arrayList.add(name);
            }
        }
        e eVarA = e.INSTANCE.a(arrayList);
        eVarA.o(new Ka.l() { // from class: W8.k1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTimeSelectFragment.d0(areas, this, (String) obj);
            }
        });
        eVarA.N(getChildFragmentManager(), "SeatSelectDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d0(List list, EntryRequestTimeSelectFragment entryRequestTimeSelectFragment, String label) {
        C1346t.f(label, "label");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            EntryRequestAreaInfo entryRequestAreaInfo = (EntryRequestAreaInfo) it.next();
            if (C1346t.a(entryRequestAreaInfo.getName(), label)) {
                p066w8.d.c(entryRequestTimeSelectFragment.K(), new ActionCreate[]{entryRequestTimeSelectFragment.J().r(entryRequestAreaInfo), entryRequestTimeSelectFragment.J().C(entryRequestAreaInfo)}, null, null, 6, null);
                return G.a;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final P J() {
        P p = this.actionCreator;
        if (p != null) {
            return p;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final p066w8.d K() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U L() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final EntryRequestScreenStore M() {
        EntryRequestScreenStore entryRequestScreenStore = this.sharedStore;
        if (entryRequestScreenStore != null) {
            return entryRequestScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LiveData<EntryRequestFacilityV2> liveDataP1 = M().p1();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataP1, viewLifecycleOwner, new Ka.l() { // from class: W8.n1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTimeSelectFragment.Y(this.a, (EntryRequestFacilityV2) obj);
            }
        });
        LiveData<jp.tokyodisneyresort.portalapp.ui.entryrequest.a> liveDataT1 = M().t1();
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataT1, viewLifecycleOwner2, new Ka.l() { // from class: W8.o1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTimeSelectFragment.Z(this.a, (jp.tokyodisneyresort.portalapp.ui.entryrequest.a) obj);
            }
        });
        LiveData<Boolean> liveDataY = C1960z0.y(M().k());
        m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY, viewLifecycleOwner3, new Ka.l() { // from class: W8.p1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTimeSelectFragment.a0(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData liveDataJ = C1960z0.j(M().g1(), C1960z0.y(M().g1()));
        m viewLifecycleOwner4 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataJ, viewLifecycleOwner4, new Ka.l() { // from class: W8.q1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTimeSelectFragment.N(this.a, (p079za.q) obj);
            }
        });
        LiveData<Boolean> liveDataY2 = C1960z0.y(M().o1());
        m viewLifecycleOwner5 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY2, viewLifecycleOwner5, new Ka.l() { // from class: W8.r1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTimeSelectFragment.O(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<EntryRequestSeatTypeInfo> liveDataR1 = M().r1();
        m viewLifecycleOwner6 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataR1, viewLifecycleOwner6, new Ka.l() { // from class: W8.s1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTimeSelectFragment.P(this.a, (EntryRequestSeatTypeInfo) obj);
            }
        });
        LiveData<B8.b> liveDataA = M().a();
        m viewLifecycleOwner7 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner7, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner7, new Ka.l() { // from class: W8.t1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTimeSelectFragment.S(this.a, (B8.b) obj);
            }
        });
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        this.binding = f5.D(inflater);
        p066w8.d.c(K(), new ActionCreate[]{J().z(C1321q.k())}, null, null, 6, null);
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding == null) {
            C1346t.w("binding");
            viewDataBinding = null;
        }
        View viewO = viewDataBinding.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        f5 f5Var = this.binding;
        f5 f5Var2 = null;
        if (f5Var == null) {
            C1346t.w("binding");
            f5Var = null;
        }
        OlcToolbar toolbar = f5Var.z;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        f5 f5Var3 = this.binding;
        if (f5Var3 == null) {
            C1346t.w("binding");
            f5Var3 = null;
        }
        TextView nextStepText = f5Var3.x;
        C1346t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new c(nextStepText, this));
        this.adapter.r(new Ka.l() { // from class: W8.j1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTimeSelectFragment.b0(this.a, (jp.tokyodisneyresort.portalapp.ui.entryrequest.a) obj);
            }
        });
        f5 f5Var4 = this.binding;
        if (f5Var4 == null) {
            C1346t.w("binding");
        } else {
            f5Var2 = f5Var4;
        }
        f5Var2.y.setAdapter(this.adapter);
        L().w1("EntryRequest_TimeSelect");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.m0);
    }
}
