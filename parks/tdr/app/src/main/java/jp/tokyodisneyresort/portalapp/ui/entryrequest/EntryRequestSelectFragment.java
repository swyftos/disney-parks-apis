package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import Ka.l;
import O7.N;
import U7.C1946s;
import U7.C1960z0;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.exceptions.CoroutineStoreNullPointerException;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestSelectFragment;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p066w8.s;
import p066w8.u;
import p070x8.P;
import p079za.G;
import p079za.q;
import w7.U;
import x7.Z4;

/* JADX INFO: compiled from: EntryRequestSelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00062\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\"\u0010A\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R \u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR \u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010D¨\u0006H"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestSelectFragment;", "Le7/b;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "selectedEntry", "Lza/G;", "c0", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;)V", "", "availableEntryList", "Y", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;Ljava/util/List;)V", "unavailableEntryList", "f0", "(Ljava/util/List;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lw8/d;", "b", "Lw8/d;", "L", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "c", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "N", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;)V", "sharedStore", "Lx8/P;", "d", "Lx8/P;", "K", "()Lx8/P;", "setActionCreator", "(Lx8/P;)V", "actionCreator", "Lx7/Z4;", "e", "Lx7/Z4;", "binding", "Lw7/U;", "f", "Lw7/U;", "M", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lkotlin/Function1;", "g", "LKa/l;", "onClickEntryRequestItem", "h", "onClickEntryTime", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class EntryRequestSelectFragment extends e7.b {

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
    private Z4 binding;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final l<EntryRequestFacilityV2, G> onClickEntryRequestItem = new l() { // from class: W8.l0
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return EntryRequestSelectFragment.V(this.a, (EntryRequestFacilityV2) obj);
        }
    };

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final l<EntryRequestFacilityV2, G> onClickEntryTime = new l() { // from class: W8.q0
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return EntryRequestSelectFragment.X(this.a, (EntryRequestFacilityV2) obj);
        }
    };

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            P1.d.a(EntryRequestSelectFragment.this).R();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements SwipeRefreshLayout.j {
        public b() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.exceptions.CoroutineStoreNullPointerException */
        public final void onRefresh() throws CoroutineStoreNullPointerException {
            N n = (N) EntryRequestSelectFragment.this.N().j().e();
            if (n == null) {
                n = N.b;
            }
            List<? extends TicketGroupTicketV3> list = (List) C1960z0.E(EntryRequestSelectFragment.this.N().b());
            p066w8.d dVarL = EntryRequestSelectFragment.this.L();
            P pK = EntryRequestSelectFragment.this.K();
            O7.l lVar = (O7.l) EntryRequestSelectFragment.this.N().q1().e();
            if (lVar == null) {
                throw new CoroutineStoreNullPointerException();
            }
            p066w8.d.c(dVarL, new ActionCreate[]{pK.n(n, lVar, list)}, null, null, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O(EntryRequestSelectFragment entryRequestSelectFragment, RequestStatus it) {
        C1346t.f(it, "it");
        if (it.d() != s.REQUESTING) {
            Z4 z4 = entryRequestSelectFragment.binding;
            if (z4 == null) {
                C1346t.w("binding");
                z4 = null;
            }
            z4.A.setRefreshing(false);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P(final EntryRequestSelectFragment entryRequestSelectFragment, final B8.b it) {
        C1346t.f(it, "it");
        Z4 z4 = entryRequestSelectFragment.binding;
        Z4 z5 = null;
        if (z4 == null) {
            C1346t.w("binding");
            z4 = null;
        }
        TextView emptyView = z4.z;
        C1346t.e(emptyView, "emptyView");
        emptyView.setVisibility(0);
        Z4 z6 = entryRequestSelectFragment.binding;
        if (z6 == null) {
            C1346t.w("binding");
            z6 = null;
        }
        LinearLayout selectedContainer = z6.B;
        C1346t.e(selectedContainer, "selectedContainer");
        selectedContainer.setVisibility(8);
        Z4 z7 = entryRequestSelectFragment.binding;
        if (z7 == null) {
            C1346t.w("binding");
            z7 = null;
        }
        LinearLayout availableEntrySection = z7.x;
        C1346t.e(availableEntrySection, "availableEntrySection");
        availableEntrySection.setVisibility(8);
        Z4 z10 = entryRequestSelectFragment.binding;
        if (z10 == null) {
            C1346t.w("binding");
        } else {
            z5 = z10;
        }
        LinearLayout unavailableEntrySection = z5.G;
        C1346t.e(unavailableEntrySection, "unavailableEntrySection");
        unavailableEntrySection.setVisibility(8);
        if (!C1946s.D(it.getError())) {
            Ka.a aVar = new Ka.a() { // from class: W8.u0
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestSelectFragment.Q(this.a, it);
                }
            };
            String string = entryRequestSelectFragment.getString(R.string.label_dialog_title_error);
            C1346t.e(string, "getString(...)");
            Context contextRequireContext = entryRequestSelectFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            K.s(contextRequireContext, it.getError(), new Ka.a() { // from class: W8.v0
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestSelectFragment.R();
                }
            }, aVar, L.DIALOG, string, false, 64, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(EntryRequestSelectFragment entryRequestSelectFragment, B8.b bVar) {
        p066w8.d dVarL = entryRequestSelectFragment.L();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarL, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S(EntryRequestSelectFragment entryRequestSelectFragment, q it) {
        LinkedHashMap linkedHashMap;
        C1346t.f(it, "it");
        EntryRequestFacilityV2 entryRequestFacilityV2 = (EntryRequestFacilityV2) it.c();
        List list = (List) it.d();
        Z4 z4 = entryRequestSelectFragment.binding;
        if (z4 == null) {
            C1346t.w("binding");
            z4 = null;
        }
        TextView emptyView = z4.z;
        C1346t.e(emptyView, "emptyView");
        emptyView.setVisibility(entryRequestFacilityV2 == null && (list == null || list.isEmpty()) ? 0 : 8);
        entryRequestSelectFragment.c0(entryRequestFacilityV2);
        if (list != null) {
            linkedHashMap = new LinkedHashMap();
            for (Object obj : list) {
                Boolean boolValueOf = Boolean.valueOf(((EntryRequestFacilityV2) obj).hn());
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
        entryRequestSelectFragment.Y(entryRequestFacilityV2, linkedHashMap != null ? (List) linkedHashMap.get(Boolean.FALSE) : null);
        entryRequestSelectFragment.f0(linkedHashMap != null ? (List) linkedHashMap.get(Boolean.TRUE) : null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(EntryRequestSelectFragment entryRequestSelectFragment, EntryRequestFacilityV2 it) {
        C1346t.f(it, "it");
        p066w8.d.c(entryRequestSelectFragment.L(), new ActionCreate[]{entryRequestSelectFragment.K().t(it), entryRequestSelectFragment.K().F(it)}, null, null, 6, null);
        P1.d.a(entryRequestSelectFragment).L(R.id.action_entryRequestSelectFragment_to_entryRequestDetailFragment);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X(EntryRequestSelectFragment entryRequestSelectFragment, EntryRequestFacilityV2 it) {
        C1346t.f(it, "it");
        p066w8.d.c(entryRequestSelectFragment.L(), new ActionCreate[]{entryRequestSelectFragment.K().t(it), entryRequestSelectFragment.K().F(it)}, null, null, 6, null);
        P1.d.a(entryRequestSelectFragment).L(R.id.action_entryRequestSelectFragment_to_entryRequestTimeSelectFragment);
        return G.a;
    }

    private final void Y(EntryRequestFacilityV2 selectedEntry, List<? extends EntryRequestFacilityV2> availableEntryList) {
        Z4 z4 = this.binding;
        Z4 z5 = null;
        if (z4 == null) {
            C1346t.w("binding");
            z4 = null;
        }
        z4.y.setText(getResources().getString(selectedEntry == null ? R.string.label_header_available_experience : R.string.label_header_available_experience_others));
        Z4 z6 = this.binding;
        if (z6 == null) {
            C1346t.w("binding");
            z6 = null;
        }
        LinearLayout availableEntrySection = z6.x;
        C1346t.e(availableEntrySection, "availableEntrySection");
        availableEntrySection.setVisibility(availableEntryList == null || availableEntryList.isEmpty() ? 8 : 0);
        Z4 z7 = this.binding;
        if (z7 == null) {
            C1346t.w("binding");
            z7 = null;
        }
        z7.w.removeAllViews();
        if (availableEntryList != null) {
            Z4 z10 = this.binding;
            if (z10 == null) {
                C1346t.w("binding");
            } else {
                z5 = z10;
            }
            LinearLayout availableEntryContainer = z5.w;
            C1346t.e(availableEntryContainer, "availableEntryContainer");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EntryRequestSelectView Z(final EntryRequestSelectFragment entryRequestSelectFragment, final EntryRequestFacilityV2 it) {
        C1346t.f(it, "it");
        Context contextRequireContext = entryRequestSelectFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        EntryRequestSelectView entryRequestSelectView = new EntryRequestSelectView(contextRequireContext, null, 0, 6, null);
        entryRequestSelectView.I(it, (O7.l) entryRequestSelectFragment.N().q1().e());
        entryRequestSelectView.setOnClick(new l() { // from class: W8.n0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestSelectFragment.a0(this.a, (EntryRequestFacilityV2) obj);
            }
        });
        entryRequestSelectView.setOnClickSelectTime(new Ka.a() { // from class: W8.o0
            @Override // Ka.a
            public final Object invoke() {
                return EntryRequestSelectFragment.b0(this.a, it);
            }
        });
        return entryRequestSelectView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a0(EntryRequestSelectFragment entryRequestSelectFragment, EntryRequestFacilityV2 it) {
        C1346t.f(it, "it");
        entryRequestSelectFragment.onClickEntryRequestItem.invoke(it);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0(EntryRequestSelectFragment entryRequestSelectFragment, EntryRequestFacilityV2 entryRequestFacilityV2) {
        entryRequestSelectFragment.onClickEntryTime.invoke(entryRequestFacilityV2);
        return G.a;
    }

    private final void c0(final EntryRequestFacilityV2 selectedEntry) {
        Z4 z4 = this.binding;
        Z4 z5 = null;
        if (z4 == null) {
            C1346t.w("binding");
            z4 = null;
        }
        LinearLayout selectedContainer = z4.B;
        C1346t.e(selectedContainer, "selectedContainer");
        selectedContainer.setVisibility(selectedEntry != null ? 0 : 8);
        if (selectedEntry != null) {
            Z4 z6 = this.binding;
            if (z6 == null) {
                C1346t.w("binding");
            } else {
                z5 = z6;
            }
            EntryRequestSelectView entryRequestSelectView = z5.C;
            entryRequestSelectView.I(selectedEntry, (O7.l) N().q1().e());
            entryRequestSelectView.setOnClick(new l() { // from class: W8.w0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return EntryRequestSelectFragment.d0(this.a, (EntryRequestFacilityV2) obj);
                }
            });
            entryRequestSelectView.setOnClickSelectTime(new Ka.a() { // from class: W8.x0
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestSelectFragment.e0(this.a, selectedEntry);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d0(EntryRequestSelectFragment entryRequestSelectFragment, EntryRequestFacilityV2 it) {
        C1346t.f(it, "it");
        entryRequestSelectFragment.onClickEntryRequestItem.invoke(it);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e0(EntryRequestSelectFragment entryRequestSelectFragment, EntryRequestFacilityV2 entryRequestFacilityV2) {
        entryRequestSelectFragment.onClickEntryTime.invoke(entryRequestFacilityV2);
        return G.a;
    }

    private final void f0(List<? extends EntryRequestFacilityV2> unavailableEntryList) {
        Z4 z4 = this.binding;
        Z4 z5 = null;
        if (z4 == null) {
            C1346t.w("binding");
            z4 = null;
        }
        LinearLayout unavailableEntrySection = z4.G;
        C1346t.e(unavailableEntrySection, "unavailableEntrySection");
        unavailableEntrySection.setVisibility(unavailableEntryList == null || unavailableEntryList.isEmpty() ? 8 : 0);
        Z4 z6 = this.binding;
        if (z6 == null) {
            C1346t.w("binding");
            z6 = null;
        }
        z6.F.removeAllViews();
        if (unavailableEntryList != null) {
            Z4 z7 = this.binding;
            if (z7 == null) {
                C1346t.w("binding");
            } else {
                z5 = z7;
            }
            LinearLayout unavailableEntryContainer = z5.F;
            C1346t.e(unavailableEntryContainer, "unavailableEntryContainer");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EntryRequestSelectView g0(final EntryRequestSelectFragment entryRequestSelectFragment, EntryRequestFacilityV2 it) {
        C1346t.f(it, "it");
        Context contextRequireContext = entryRequestSelectFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        EntryRequestSelectView entryRequestSelectView = new EntryRequestSelectView(contextRequireContext, null, 0, 6, null);
        entryRequestSelectView.I(it, (O7.l) entryRequestSelectFragment.N().q1().e());
        entryRequestSelectView.setOnClick(new l() { // from class: W8.p0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestSelectFragment.h0(this.a, (EntryRequestFacilityV2) obj);
            }
        });
        return entryRequestSelectView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h0(EntryRequestSelectFragment entryRequestSelectFragment, EntryRequestFacilityV2 it) {
        C1346t.f(it, "it");
        entryRequestSelectFragment.onClickEntryRequestItem.invoke(it);
        return G.a;
    }

    public final P K() {
        P p = this.actionCreator;
        if (p != null) {
            return p;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final p066w8.d L() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U M() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final EntryRequestScreenStore N() {
        EntryRequestScreenStore entryRequestScreenStore = this.sharedStore;
        if (entryRequestScreenStore != null) {
            return entryRequestScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LiveData<RequestStatus> liveDataF = N().f();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataF, viewLifecycleOwner, new l() { // from class: W8.r0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestSelectFragment.O(this.a, (RequestStatus) obj);
            }
        });
        LiveData<B8.b> liveDataA = N().a();
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner2, new l() { // from class: W8.s0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestSelectFragment.P(this.a, (B8.b) obj);
            }
        });
        LiveData liveDataU = C1960z0.u(N().j1(), N().i1());
        m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataU, viewLifecycleOwner3, new l() { // from class: W8.t0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestSelectFragment.S(this.a, (p079za.q) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.exceptions.CoroutineStoreNullPointerException */
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) throws CoroutineStoreNullPointerException {
        C1346t.f(inflater, "inflater");
        this.binding = Z4.D(inflater);
        N n = (N) N().j().e();
        if (n == null) {
            n = N.b;
        }
        List<? extends TicketGroupTicketV3> list = (List) C1960z0.E(N().b());
        p066w8.d dVarL = L();
        P pK = K();
        O7.l lVar = (O7.l) N().q1().e();
        if (lVar == null) {
            throw new CoroutineStoreNullPointerException();
        }
        ViewDataBinding viewDataBinding = null;
        p066w8.d.c(dVarL, new ActionCreate[]{pK.n(n, lVar, list), K().h(), K().i(), K().F(null), K().G(null)}, u.FULL_SCREEN, null, 4, null);
        ViewDataBinding viewDataBinding2 = this.binding;
        if (viewDataBinding2 == null) {
            C1346t.w("binding");
        } else {
            viewDataBinding = viewDataBinding2;
        }
        View viewO = viewDataBinding.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Z4 z4 = this.binding;
        Z4 z5 = null;
        if (z4 == null) {
            C1346t.w("binding");
            z4 = null;
        }
        OlcToolbar toolbar = z4.E;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new a());
        Z4 z6 = this.binding;
        if (z6 == null) {
            C1346t.w("binding");
        } else {
            z5 = z6;
        }
        SwipeRefreshLayout refreshLayout = z5.A;
        C1346t.e(refreshLayout, "refreshLayout");
        refreshLayout.setOnRefreshListener(new b());
        M().w1("EntryRequest_ShowSelect");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.l0);
    }
}
