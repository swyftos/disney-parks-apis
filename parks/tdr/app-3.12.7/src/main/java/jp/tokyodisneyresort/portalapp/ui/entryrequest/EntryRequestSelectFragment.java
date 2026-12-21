package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import Ka.l;
import L7.EnumC1451l;
import L7.N;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.exceptions.CoroutineStoreNullPointerException;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestSelectFragment;
import jp.tokyodisneyresort.portalapp.utils.M;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.X4;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.t;
import p283v8.v;
import p296w8.P;
import p311xa.A0;
import p311xa.C5742s;
import p337za.G;
import p337za.q;

/* JADX INFO: compiled from: EntryRequestSelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00062\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\"\u0010A\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R \u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR \u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010D¨\u0006H"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestSelectFragment;", "La7/b;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "selectedEntry", "Lza/G;", "c0", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;)V", "", "availableEntryList", "W", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;Ljava/util/List;)V", "unavailableEntryList", "f0", "(Ljava/util/List;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lv8/d;", "b", "Lv8/d;", "J", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "c", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "L", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;)V", "sharedStore", "Lw8/P;", "d", "Lw8/P;", "I", "()Lw8/P;", "setActionCreator", "(Lw8/P;)V", "actionCreator", "Lt7/X4;", "e", "Lt7/X4;", "binding", "Ls7/U;", "f", "Ls7/U;", "K", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Lkotlin/Function1;", "g", "LKa/l;", "onClickEntryRequestItem", "h", "onClickEntryTime", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EntryRequestSelectFragment extends p008a7.b {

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
    private X4 binding;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final l<EntryRequestFacilityV2, G> onClickEntryRequestItem = new l() { // from class: V8.l0
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return EntryRequestSelectFragment.T(this.f12315a, (EntryRequestFacilityV2) obj);
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final l<EntryRequestFacilityV2, G> onClickEntryTime = new l() { // from class: V8.q0
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return EntryRequestSelectFragment.V(this.f12335a, (EntryRequestFacilityV2) obj);
        }
    };

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            O1.d.a(EntryRequestSelectFragment.this).R();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements SwipeRefreshLayout.j {
        public b() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
        public final void onRefresh() throws CoroutineStoreNullPointerException {
            N nE = EntryRequestSelectFragment.this.L().j().e();
            if (nE == null) {
                nE = N.TDL;
            }
            List<? extends TicketGroupTicketV3> list = (List) A0.E(EntryRequestSelectFragment.this.L().b());
            p283v8.d dVarJ = EntryRequestSelectFragment.this.J();
            P pI = EntryRequestSelectFragment.this.I();
            EnumC1451l enumC1451lE = EntryRequestSelectFragment.this.L().q1().e();
            if (enumC1451lE == null) {
                throw new CoroutineStoreNullPointerException();
            }
            p283v8.d.c(dVarJ, new ActionCreate[]{pI.o(nE, enumC1451lE, list)}, null, null, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(EntryRequestSelectFragment entryRequestSelectFragment, RequestStatus it) {
        C4448t.f(it, "it");
        if (it.d() != t.REQUESTING) {
            X4 x10 = entryRequestSelectFragment.binding;
            if (x10 == null) {
                C4448t.w("binding");
                x10 = null;
            }
            x10.f53028A.setRefreshing(false);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(final EntryRequestSelectFragment entryRequestSelectFragment, final A8.b it) {
        C4448t.f(it, "it");
        X4 x10 = entryRequestSelectFragment.binding;
        X4 x11 = null;
        if (x10 == null) {
            C4448t.w("binding");
            x10 = null;
        }
        TextView emptyView = x10.f53039z;
        C4448t.e(emptyView, "emptyView");
        emptyView.setVisibility(0);
        X4 x12 = entryRequestSelectFragment.binding;
        if (x12 == null) {
            C4448t.w("binding");
            x12 = null;
        }
        LinearLayout selectedContainer = x12.f53029B;
        C4448t.e(selectedContainer, "selectedContainer");
        selectedContainer.setVisibility(8);
        X4 x13 = entryRequestSelectFragment.binding;
        if (x13 == null) {
            C4448t.w("binding");
            x13 = null;
        }
        LinearLayout availableEntrySection = x13.f53037x;
        C4448t.e(availableEntrySection, "availableEntrySection");
        availableEntrySection.setVisibility(8);
        X4 x14 = entryRequestSelectFragment.binding;
        if (x14 == null) {
            C4448t.w("binding");
        } else {
            x11 = x14;
        }
        LinearLayout unavailableEntrySection = x11.f53034G;
        C4448t.e(unavailableEntrySection, "unavailableEntrySection");
        unavailableEntrySection.setVisibility(8);
        if (!C5742s.C(it.getError())) {
            Ka.a aVar = new Ka.a() { // from class: V8.u0
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestSelectFragment.O(this.f12346a, it);
                }
            };
            String string = entryRequestSelectFragment.getString(R$string.label_dialog_title_error);
            C4448t.e(string, "getString(...)");
            Context contextRequireContext = entryRequestSelectFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            M.s(contextRequireContext, it.getError(), new Ka.a() { // from class: V8.v0
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestSelectFragment.Q();
                }
            }, aVar, jp.tokyodisneyresort.portalapp.utils.N.DIALOG, string, false, 64, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O(EntryRequestSelectFragment entryRequestSelectFragment, A8.b bVar) {
        p283v8.d dVarJ = entryRequestSelectFragment.J();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarJ, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(EntryRequestSelectFragment entryRequestSelectFragment, q it) {
        LinkedHashMap linkedHashMap;
        C4448t.f(it, "it");
        EntryRequestFacilityV2 entryRequestFacilityV2 = (EntryRequestFacilityV2) it.c();
        List list = (List) it.d();
        X4 x10 = entryRequestSelectFragment.binding;
        if (x10 == null) {
            C4448t.w("binding");
            x10 = null;
        }
        TextView emptyView = x10.f53039z;
        C4448t.e(emptyView, "emptyView");
        emptyView.setVisibility(entryRequestFacilityV2 == null && (list == null || list.isEmpty()) ? 0 : 8);
        entryRequestSelectFragment.c0(entryRequestFacilityV2);
        if (list != null) {
            linkedHashMap = new LinkedHashMap();
            for (Object obj : list) {
                Boolean boolValueOf = Boolean.valueOf(((EntryRequestFacilityV2) obj).Nn());
                Object arrayList = linkedHashMap.get(boolValueOf);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(boolValueOf, arrayList);
                }
                ((List) arrayList).add(obj);
            }
        } else {
            linkedHashMap = null;
        }
        entryRequestSelectFragment.W(entryRequestFacilityV2, linkedHashMap != null ? (List) linkedHashMap.get(Boolean.FALSE) : null);
        entryRequestSelectFragment.f0(linkedHashMap != null ? (List) linkedHashMap.get(Boolean.TRUE) : null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T(EntryRequestSelectFragment entryRequestSelectFragment, EntryRequestFacilityV2 it) {
        C4448t.f(it, "it");
        p283v8.d.c(entryRequestSelectFragment.J(), new ActionCreate[]{entryRequestSelectFragment.I().u(it), entryRequestSelectFragment.I().G(it)}, null, null, 6, null);
        O1.d.a(entryRequestSelectFragment).L(R$id.action_entryRequestSelectFragment_to_entryRequestDetailFragment);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(EntryRequestSelectFragment entryRequestSelectFragment, EntryRequestFacilityV2 it) {
        C4448t.f(it, "it");
        p283v8.d.c(entryRequestSelectFragment.J(), new ActionCreate[]{entryRequestSelectFragment.I().u(it), entryRequestSelectFragment.I().G(it)}, null, null, 6, null);
        O1.d.a(entryRequestSelectFragment).L(R$id.action_entryRequestSelectFragment_to_entryRequestTimeSelectFragment);
        return G.f62060a;
    }

    private final void W(EntryRequestFacilityV2 selectedEntry, List<? extends EntryRequestFacilityV2> availableEntryList) {
        X4 x10 = this.binding;
        X4 x11 = null;
        if (x10 == null) {
            C4448t.w("binding");
            x10 = null;
        }
        x10.f53038y.setText(getResources().getString(selectedEntry == null ? R$string.label_header_available_experience : R$string.label_header_available_experience_others));
        X4 x12 = this.binding;
        if (x12 == null) {
            C4448t.w("binding");
            x12 = null;
        }
        LinearLayout availableEntrySection = x12.f53037x;
        C4448t.e(availableEntrySection, "availableEntrySection");
        availableEntrySection.setVisibility(availableEntryList == null || availableEntryList.isEmpty() ? 8 : 0);
        X4 x13 = this.binding;
        if (x13 == null) {
            C4448t.w("binding");
            x13 = null;
        }
        x13.f53036w.removeAllViews();
        if (availableEntryList != null) {
            X4 x14 = this.binding;
            if (x14 == null) {
                C4448t.w("binding");
            } else {
                x11 = x14;
            }
            LinearLayout availableEntryContainer = x11.f53036w;
            C4448t.e(availableEntryContainer, "availableEntryContainer");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EntryRequestSelectView Y(final EntryRequestSelectFragment entryRequestSelectFragment, final EntryRequestFacilityV2 it) {
        C4448t.f(it, "it");
        Context contextRequireContext = entryRequestSelectFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        EntryRequestSelectView entryRequestSelectView = new EntryRequestSelectView(contextRequireContext, null, 0, 6, null);
        entryRequestSelectView.J(it, entryRequestSelectFragment.L().q1().e());
        entryRequestSelectView.setOnClick(new l() { // from class: V8.n0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestSelectFragment.Z(this.f12324a, (EntryRequestFacilityV2) obj);
            }
        });
        entryRequestSelectView.setOnClickSelectTime(new Ka.a() { // from class: V8.o0
            @Override // Ka.a
            public final Object invoke() {
                return EntryRequestSelectFragment.b0(this.f12327a, it);
            }
        });
        return entryRequestSelectView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z(EntryRequestSelectFragment entryRequestSelectFragment, EntryRequestFacilityV2 it) {
        C4448t.f(it, "it");
        entryRequestSelectFragment.onClickEntryRequestItem.invoke(it);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0(EntryRequestSelectFragment entryRequestSelectFragment, EntryRequestFacilityV2 entryRequestFacilityV2) {
        entryRequestSelectFragment.onClickEntryTime.invoke(entryRequestFacilityV2);
        return G.f62060a;
    }

    private final void c0(final EntryRequestFacilityV2 selectedEntry) {
        X4 x10 = this.binding;
        X4 x11 = null;
        if (x10 == null) {
            C4448t.w("binding");
            x10 = null;
        }
        LinearLayout selectedContainer = x10.f53029B;
        C4448t.e(selectedContainer, "selectedContainer");
        selectedContainer.setVisibility(selectedEntry != null ? 0 : 8);
        if (selectedEntry != null) {
            X4 x12 = this.binding;
            if (x12 == null) {
                C4448t.w("binding");
            } else {
                x11 = x12;
            }
            EntryRequestSelectView entryRequestSelectView = x11.f53030C;
            entryRequestSelectView.J(selectedEntry, L().q1().e());
            entryRequestSelectView.setOnClick(new l() { // from class: V8.w0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return EntryRequestSelectFragment.d0(this.f12352a, (EntryRequestFacilityV2) obj);
                }
            });
            entryRequestSelectView.setOnClickSelectTime(new Ka.a() { // from class: V8.x0
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestSelectFragment.e0(this.f12354a, selectedEntry);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d0(EntryRequestSelectFragment entryRequestSelectFragment, EntryRequestFacilityV2 it) {
        C4448t.f(it, "it");
        entryRequestSelectFragment.onClickEntryRequestItem.invoke(it);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e0(EntryRequestSelectFragment entryRequestSelectFragment, EntryRequestFacilityV2 entryRequestFacilityV2) {
        entryRequestSelectFragment.onClickEntryTime.invoke(entryRequestFacilityV2);
        return G.f62060a;
    }

    private final void f0(List<? extends EntryRequestFacilityV2> unavailableEntryList) {
        X4 x10 = this.binding;
        X4 x11 = null;
        if (x10 == null) {
            C4448t.w("binding");
            x10 = null;
        }
        LinearLayout unavailableEntrySection = x10.f53034G;
        C4448t.e(unavailableEntrySection, "unavailableEntrySection");
        unavailableEntrySection.setVisibility(unavailableEntryList == null || unavailableEntryList.isEmpty() ? 8 : 0);
        X4 x12 = this.binding;
        if (x12 == null) {
            C4448t.w("binding");
            x12 = null;
        }
        x12.f53033F.removeAllViews();
        if (unavailableEntryList != null) {
            X4 x13 = this.binding;
            if (x13 == null) {
                C4448t.w("binding");
            } else {
                x11 = x13;
            }
            LinearLayout unavailableEntryContainer = x11.f53033F;
            C4448t.e(unavailableEntryContainer, "unavailableEntryContainer");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EntryRequestSelectView g0(final EntryRequestSelectFragment entryRequestSelectFragment, EntryRequestFacilityV2 it) {
        C4448t.f(it, "it");
        Context contextRequireContext = entryRequestSelectFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        EntryRequestSelectView entryRequestSelectView = new EntryRequestSelectView(contextRequireContext, null, 0, 6, null);
        entryRequestSelectView.J(it, entryRequestSelectFragment.L().q1().e());
        entryRequestSelectView.setOnClick(new l() { // from class: V8.p0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestSelectFragment.h0(this.f12331a, (EntryRequestFacilityV2) obj);
            }
        });
        return entryRequestSelectView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h0(EntryRequestSelectFragment entryRequestSelectFragment, EntryRequestFacilityV2 it) {
        C4448t.f(it, "it");
        entryRequestSelectFragment.onClickEntryRequestItem.invoke(it);
        return G.f62060a;
    }

    public final P I() {
        P p10 = this.actionCreator;
        if (p10 != null) {
            return p10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.d J() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U K() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final EntryRequestScreenStore L() {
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
        LiveData<RequestStatus> liveDataF = L().f();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataF, viewLifecycleOwner, new l() { // from class: V8.r0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestSelectFragment.M(this.f12337a, (RequestStatus) obj);
            }
        });
        LiveData<A8.b> liveDataA = L().a();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner2, new l() { // from class: V8.s0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestSelectFragment.N(this.f12340a, (A8.b) obj);
            }
        });
        LiveData liveDataU = A0.u(L().j1(), L().i1());
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataU, viewLifecycleOwner3, new l() { // from class: V8.t0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestSelectFragment.R(this.f12343a, (p337za.q) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) throws CoroutineStoreNullPointerException {
        C4448t.f(inflater, "inflater");
        this.binding = X4.D(inflater);
        N nE = L().j().e();
        if (nE == null) {
            nE = N.TDL;
        }
        List<? extends TicketGroupTicketV3> list = (List) A0.E(L().b());
        p283v8.d dVarJ = J();
        P pI = I();
        EnumC1451l enumC1451lE = L().q1().e();
        if (enumC1451lE == null) {
            throw new CoroutineStoreNullPointerException();
        }
        X4 x10 = null;
        p283v8.d.c(dVarJ, new ActionCreate[]{pI.o(nE, enumC1451lE, list), I().i(), I().j(), I().G(null), I().H(null)}, v.FULL_SCREEN, null, 4, null);
        X4 x11 = this.binding;
        if (x11 == null) {
            C4448t.w("binding");
        } else {
            x10 = x11;
        }
        View viewO = x10.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        X4 x10 = this.binding;
        if (x10 == null) {
            C4448t.w("binding");
            x10 = null;
        }
        OlcToolbar toolbar = x10.f53032E;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new a());
        X4 x11 = this.binding;
        if (x11 == null) {
            C4448t.w("binding");
            x11 = null;
        }
        SwipeRefreshLayout refreshLayout = x11.f53028A;
        C4448t.e(refreshLayout, "refreshLayout");
        refreshLayout.setOnRefreshListener(new b());
        U.x1(K(), "EntryRequest_ShowSelect", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.ENTRY_REQUEST_SELECT_CONTENT);
    }
}
