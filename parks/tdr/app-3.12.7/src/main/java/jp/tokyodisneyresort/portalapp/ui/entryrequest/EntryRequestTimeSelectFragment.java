package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import K8.C0989u;
import K8.Z;
import Ka.l;
import L7.EnumC1451l;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import io.realm.W;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestTimeSelectFragment;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.AbstractC4928d5;
import p283v8.ActionCreate;
import p283v8.v;
import p296w8.P;
import p311xa.A0;
import p311xa.C5742s;
import p311xa.s1;
import p337za.G;
import p337za.q;

/* JADX INFO: compiled from: EntryRequestTimeSelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\"\u0010?\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006@"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestTimeSelectFragment;", "La7/b;", "<init>", "()V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "areas", "Lza/G;", "c0", "(Ljava/util/List;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lv8/d;", "b", "Lv8/d;", "I", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "c", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "K", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;)V", "sharedStore", "Lw8/P;", "d", "Lw8/P;", "H", "()Lw8/P;", "setActionCreator", "(Lw8/P;)V", "actionCreator", "Lt7/d5;", "e", "Lt7/d5;", "binding", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/b;", "f", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/b;", "adapter", "Ls7/U;", "g", "Ls7/U;", "J", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EntryRequestTimeSelectFragment extends p008a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public EntryRequestScreenStore sharedStore;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public P actionCreator;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private AbstractC4928d5 binding;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final jp.tokyodisneyresort.portalapp.ui.entryrequest.b adapter = new jp.tokyodisneyresort.portalapp.ui.entryrequest.b();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: compiled from: EntryRequestTimeSelectFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43955a;

        static {
            int[] iArr = new int[EnumC1451l.values().length];
            try {
                iArr[EnumC1451l.ENTERTAINMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f43955a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            p283v8.d.c(EntryRequestTimeSelectFragment.this.I(), new ActionCreate[]{EntryRequestTimeSelectFragment.this.H().v(null)}, null, null, 6, null);
            O1.d.a(EntryRequestTimeSelectFragment.this).R();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f43957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EntryRequestTimeSelectFragment f43958b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f43959a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f43960b;

            public a(View view, c cVar) {
                this.f43959a = view;
                this.f43960b = cVar;
            }

            public final void a(Long l10) {
                this.f43959a.setOnClickListener(this.f43960b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public c(View view, EntryRequestTimeSelectFragment entryRequestTimeSelectFragment) {
            this.f43957a = view;
            this.f43958b = entryRequestTimeSelectFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f43957a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f43957a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f43957a, this)));
            List<TicketGroupTicketV3> listE = this.f43958b.K().b().e();
            if (listE == null) {
                return;
            }
            jp.tokyodisneyresort.portalapp.ui.entryrequest.a aVarE = this.f43958b.K().t1().e();
            jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow timeRow = aVarE instanceof jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow ? (jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow) aVarE : null;
            if (timeRow == null) {
                return;
            }
            p283v8.d.c(this.f43958b.I(), new ActionCreate[]{this.f43958b.H().K(listE, timeRow.getEntryRequestFacilityStage())}, v.FULL_SCREEN, null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(EntryRequestTimeSelectFragment entryRequestTimeSelectFragment, q qVar) {
        C4448t.f(qVar, "<destruct>");
        O7.a aVar = (O7.a) qVar.a();
        if (!((Boolean) qVar.b()).booleanValue()) {
            return G.f62060a;
        }
        if (aVar instanceof O7.a.EntryRequestMultipleSeatingAreas) {
            entryRequestTimeSelectFragment.c0(((O7.a.EntryRequestMultipleSeatingAreas) aVar).a());
        } else if (aVar instanceof O7.a.EntryRequestOneSeatingArea) {
            O7.a.EntryRequestOneSeatingArea entryRequestOneSeatingArea = (O7.a.EntryRequestOneSeatingArea) aVar;
            p283v8.d.c(entryRequestTimeSelectFragment.I(), new ActionCreate[]{entryRequestTimeSelectFragment.H().s(entryRequestOneSeatingArea.getArea()), entryRequestTimeSelectFragment.H().D(entryRequestOneSeatingArea.getArea())}, null, null, 6, null);
        } else if (aVar instanceof O7.a.c) {
            O1.d.a(entryRequestTimeSelectFragment).L(R$id.action_entryRequestTimeSelectFragment_to_entryRequestConflictFragment);
        } else if (aVar != null) {
            throw new NoWhenBranchMatchedException();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(EntryRequestTimeSelectFragment entryRequestTimeSelectFragment, boolean z10) {
        if (z10) {
            p283v8.d.c(entryRequestTimeSelectFragment.I(), new ActionCreate[]{entryRequestTimeSelectFragment.H().F(entryRequestTimeSelectFragment.K().s1().e())}, null, null, 6, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(EntryRequestTimeSelectFragment entryRequestTimeSelectFragment, EntryRequestSeatTypeInfo it) {
        C4448t.f(it, "it");
        EnumC1451l enumC1451lE = entryRequestTimeSelectFragment.K().q1().e();
        if ((enumC1451lE == null ? -1 : a.f43955a[enumC1451lE.ordinal()]) == 1) {
            O1.d.a(entryRequestTimeSelectFragment).L(R$id.action_entryRequestTimeSelectFragment_to_entryRequestPreConfirmFragment);
        } else {
            C0989u.Companion companion = C0989u.INSTANCE;
            C0989u.b bVar = C0989u.b.ENTRY_REQUEST;
            String strC4 = it.c4();
            if (strC4 == null) {
                strC4 = "";
            }
            final C0989u c0989uA = companion.a(bVar, strC4);
            c0989uA.W(new Ka.a() { // from class: V8.l1
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestTimeSelectFragment.O(c0989uA);
                }
            });
            c0989uA.Y(new Ka.a() { // from class: V8.m1
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestTimeSelectFragment.Q(c0989uA);
                }
            });
            c0989uA.L(entryRequestTimeSelectFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O(C0989u c0989u) {
        O1.d.a(c0989u).L(R$id.action_entryRequestTimeSelectFragment_to_entryRequestConfirmFragment);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(C0989u c0989u) {
        O1.d.a(c0989u).L(R$id.action_entryRequestTimeSelectFragment_to_entryRequestSelectFragment);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(final EntryRequestTimeSelectFragment entryRequestTimeSelectFragment, final A8.b it) {
        C4448t.f(it, "it");
        if (C5742s.A(it.getError())) {
            Z.Companion companion = Z.INSTANCE;
            Throwable error = it.getError();
            Context contextRequireContext = entryRequestTimeSelectFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            companion.d(C5742s.h(error, contextRequireContext, false, null, 6, null)).L(entryRequestTimeSelectFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        } else {
            Ka.a aVar = new Ka.a() { // from class: V8.u1
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestTimeSelectFragment.T(this.f12348a, it);
                }
            };
            Context contextRequireContext2 = entryRequestTimeSelectFragment.requireContext();
            C4448t.e(contextRequireContext2, "requireContext(...)");
            Throwable error2 = it.getError();
            Ka.a aVar2 = new Ka.a() { // from class: V8.v1
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestTimeSelectFragment.V();
                }
            };
            N n10 = N.DIALOG;
            String string = entryRequestTimeSelectFragment.getString(R$string.label_dialog_title_error);
            C4448t.e(string, "getString(...)");
            M.s(contextRequireContext2, error2, aVar2, aVar, n10, string, false, 64, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T(EntryRequestTimeSelectFragment entryRequestTimeSelectFragment, A8.b bVar) {
        p283v8.d dVarI = entryRequestTimeSelectFragment.I();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarI, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W(EntryRequestTimeSelectFragment entryRequestTimeSelectFragment, EntryRequestFacilityV2 it) {
        C4448t.f(it, "it");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jp.tokyodisneyresort.portalapp.ui.entryrequest.a.Header(it));
        W<EntryRequestFacilityStage> wVn = it.Vn();
        ArrayList arrayList2 = new ArrayList(C4423q.v(wVn, 10));
        for (EntryRequestFacilityStage entryRequestFacilityStage : wVn) {
            C4448t.c(entryRequestFacilityStage);
            arrayList2.add(new jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow(entryRequestFacilityStage, entryRequestTimeSelectFragment.K().q1().e()));
        }
        arrayList.addAll(arrayList2);
        String strC4 = it.c4();
        if (strC4 == null) {
            strC4 = "";
        }
        arrayList.add(new jp.tokyodisneyresort.portalapp.ui.entryrequest.a.Caution(strC4));
        entryRequestTimeSelectFragment.adapter.q(arrayList);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y(EntryRequestTimeSelectFragment entryRequestTimeSelectFragment, jp.tokyodisneyresort.portalapp.ui.entryrequest.a aVar) {
        entryRequestTimeSelectFragment.adapter.s(aVar);
        AbstractC4928d5 abstractC4928d5 = entryRequestTimeSelectFragment.binding;
        if (abstractC4928d5 == null) {
            C4448t.w("binding");
            abstractC4928d5 = null;
        }
        abstractC4928d5.f53304x.setEnabled(true);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z(EntryRequestTimeSelectFragment entryRequestTimeSelectFragment, boolean z10) {
        EntryRequestFacilityStage entryRequestFacilityStage;
        if (z10) {
            List<TicketGroupTicketV3> listE = entryRequestTimeSelectFragment.K().k().e();
            if (listE == null) {
                listE = C4423q.k();
            }
            if (listE.isEmpty()) {
                jp.tokyodisneyresort.portalapp.ui.entryrequest.a aVarE = entryRequestTimeSelectFragment.K().t1().e();
                if (aVarE != null) {
                    jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow timeRow = aVarE instanceof jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow ? (jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow) aVarE : null;
                    if (timeRow != null && (entryRequestFacilityStage = timeRow.getEntryRequestFacilityStage()) != null) {
                        p283v8.d.c(entryRequestTimeSelectFragment.I(), new ActionCreate[]{entryRequestTimeSelectFragment.H().h(entryRequestFacilityStage), entryRequestTimeSelectFragment.H().A((List) A0.E(entryRequestTimeSelectFragment.K().b()))}, null, null, 6, null);
                    }
                }
            } else {
                O1.d.a(entryRequestTimeSelectFragment).L(R$id.action_entryRequestTimeSelectFragment_to_entryRequestTicketConfirmFragment);
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0(EntryRequestTimeSelectFragment entryRequestTimeSelectFragment, jp.tokyodisneyresort.portalapp.ui.entryrequest.a it) {
        C4448t.f(it, "it");
        p283v8.d dVarI = entryRequestTimeSelectFragment.I();
        ActionCreate actionCreateV = entryRequestTimeSelectFragment.H().v(it);
        P pH = entryRequestTimeSelectFragment.H();
        jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow timeRow = it instanceof jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow ? (jp.tokyodisneyresort.portalapp.ui.entryrequest.a.TimeRow) it : null;
        p283v8.d.c(dVarI, new ActionCreate[]{actionCreateV, pH.H(timeRow != null ? timeRow.getEntryRequestFacilityStage() : null)}, null, null, 6, null);
        return G.f62060a;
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
        eVarA.p(new l() { // from class: V8.k1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTimeSelectFragment.d0(areas, this, (String) obj);
            }
        });
        eVarA.L(getChildFragmentManager(), "SeatSelectDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d0(List list, EntryRequestTimeSelectFragment entryRequestTimeSelectFragment, String label) {
        C4448t.f(label, "label");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            EntryRequestAreaInfo entryRequestAreaInfo = (EntryRequestAreaInfo) it.next();
            if (C4448t.a(entryRequestAreaInfo.getName(), label)) {
                p283v8.d.c(entryRequestTimeSelectFragment.I(), new ActionCreate[]{entryRequestTimeSelectFragment.H().s(entryRequestAreaInfo), entryRequestTimeSelectFragment.H().D(entryRequestAreaInfo)}, null, null, 6, null);
                return G.f62060a;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final P H() {
        P p10 = this.actionCreator;
        if (p10 != null) {
            return p10;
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

    public final U J() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final EntryRequestScreenStore K() {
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
        LiveData<EntryRequestFacilityV2> liveDataP1 = K().p1();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataP1, viewLifecycleOwner, new l() { // from class: V8.n1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTimeSelectFragment.W(this.f12325a, (EntryRequestFacilityV2) obj);
            }
        });
        LiveData<jp.tokyodisneyresort.portalapp.ui.entryrequest.a> liveDataT1 = K().t1();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataT1, viewLifecycleOwner2, new l() { // from class: V8.o1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTimeSelectFragment.Y(this.f12329a, (jp.tokyodisneyresort.portalapp.ui.entryrequest.a) obj);
            }
        });
        LiveData<Boolean> liveDataY = A0.y(K().k());
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataY, viewLifecycleOwner3, new l() { // from class: V8.p1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTimeSelectFragment.Z(this.f12332a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData liveDataJ = A0.j(K().g1(), A0.y(K().g1()));
        InterfaceC2340m viewLifecycleOwner4 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        A0.z(liveDataJ, viewLifecycleOwner4, new l() { // from class: V8.q1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTimeSelectFragment.L(this.f12336a, (p337za.q) obj);
            }
        });
        LiveData<Boolean> liveDataY2 = A0.y(K().o1());
        InterfaceC2340m viewLifecycleOwner5 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        A0.z(liveDataY2, viewLifecycleOwner5, new l() { // from class: V8.r1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTimeSelectFragment.M(this.f12338a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<EntryRequestSeatTypeInfo> liveDataR1 = K().r1();
        InterfaceC2340m viewLifecycleOwner6 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        A0.z(liveDataR1, viewLifecycleOwner6, new l() { // from class: V8.s1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTimeSelectFragment.N(this.f12341a, (EntryRequestSeatTypeInfo) obj);
            }
        });
        LiveData<A8.b> liveDataA = K().a();
        InterfaceC2340m viewLifecycleOwner7 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner7, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner7, new l() { // from class: V8.t1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTimeSelectFragment.R(this.f12344a, (A8.b) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        this.binding = AbstractC4928d5.D(inflater);
        p283v8.d.c(I(), new ActionCreate[]{H().A(C4423q.k())}, null, null, 6, null);
        AbstractC4928d5 abstractC4928d5 = this.binding;
        if (abstractC4928d5 == null) {
            C4448t.w("binding");
            abstractC4928d5 = null;
        }
        View viewO = abstractC4928d5.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        AbstractC4928d5 abstractC4928d5 = this.binding;
        if (abstractC4928d5 == null) {
            C4448t.w("binding");
            abstractC4928d5 = null;
        }
        OlcToolbar toolbar = abstractC4928d5.f53306z;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        AbstractC4928d5 abstractC4928d6 = this.binding;
        if (abstractC4928d6 == null) {
            C4448t.w("binding");
            abstractC4928d6 = null;
        }
        TextView nextStepText = abstractC4928d6.f53304x;
        C4448t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new c(nextStepText, this));
        this.adapter.r(new l() { // from class: V8.j1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestTimeSelectFragment.b0(this.f12310a, (jp.tokyodisneyresort.portalapp.ui.entryrequest.a) obj);
            }
        });
        AbstractC4928d5 abstractC4928d7 = this.binding;
        if (abstractC4928d7 == null) {
            C4448t.w("binding");
            abstractC4928d7 = null;
        }
        abstractC4928d7.f53305y.setAdapter(this.adapter);
        U.x1(J(), "EntryRequest_TimeSelect", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.ENTRY_REQUEST_SELECT_TIME);
    }
}
