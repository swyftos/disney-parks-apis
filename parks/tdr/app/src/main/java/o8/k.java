package O8;

import U7.C1960z0;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.UnavailableException;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.exceptions.OfflineException;
import jp.tokyodisneyresort.portalapp.flux.stores.FacilitySelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.facilitySelect.ContentFacilityView;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p011e9.EnumC0687a;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.collections.M;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p066w8.s;
import p079za.G;
import p079za.q;
import x7.p5;

/* JADX INFO: compiled from: FacilitySelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b&\u0018\u0000 Q2\u00020\u0001:\u0001RB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00062\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\u001d2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\tH&¢\u0006\u0004\b\u001f\u0010 J+\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b(\u0010)J!\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b-\u0010.R\"\u00106\u001a\u00020/8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001c\u0010D\u001a\u00020?8&@&X¦\u000e¢\u0006\f\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR(\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060E8&@&X¦\u000e¢\u0006\f\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR(\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060E8&@&X¦\u000e¢\u0006\f\u001a\u0004\bK\u0010G\"\u0004\bL\u0010IR\u0014\u0010P\u001a\u00020\u001e8&X¦\u0004¢\u0006\u0006\u001a\u0004\bN\u0010O¨\u0006S"}, d2 = {"LO8/k;", "Le7/b;", "<init>", "()V", "LO8/c;", "selectedFastPassFacilityInfo", "Lza/G;", "Y", "(LO8/c;)V", "", "availableFacilityInfo", "V", "(LO8/c;Ljava/util/List;)V", "unavailableFacilityInfo", "Z", "(Ljava/util/List;)V", "", "J", "()Ljava/util/List;", "LB8/b;", "coroutineActionError", "", "L", "(LB8/b;)Z", "Le9/a;", "errorTag", "R", "(Le9/a;)V", "facilityList", "", "", "F", "(Ljava/util/List;)Ljava/util/Map;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lx7/p5;", "b", "Lx7/p5;", "B", "()Lx7/p5;", "S", "(Lx7/p5;)V", "binding", "Ljp/tokyodisneyresort/portalapp/flux/stores/FacilitySelectScreenStore;", "c", "Ljp/tokyodisneyresort/portalapp/flux/stores/FacilitySelectScreenStore;", "K", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FacilitySelectScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FacilitySelectScreenStore;)V", "store", "Lw8/d;", "C", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Lkotlin/Function1;", "H", "()LKa/l;", "setOnClickFacility", "(LKa/l;)V", "onClickFacility", "G", "setOnClickAction", "onClickAction", "D", "()I", "emptyViewResId", "d", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class k extends e7.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    protected p5 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public FacilitySelectScreenStore store;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            P1.d.a(k.this).R();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements SwipeRefreshLayout.j {
        public c() {
        }

        public final void onRefresh() {
            k.this.R(EnumC0687a.TAG_DISPATCH_REFRESH);
        }
    }

    private final List<String> J() {
        List list = (List) K().b().e();
        if (list == null) {
            return C1321q.k();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TicketInfoV7 ticketInfoV7Bn = ((p8.a) it.next()).g().bn();
            String strEh = ticketInfoV7Bn != null ? ticketInfoV7Bn.eh() : null;
            if (strEh != null) {
                arrayList.add(strEh);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(k kVar, RequestStatus it) {
        C1346t.f(it, "it");
        if (it.d() != s.REQUESTING) {
            kVar.B().A.setRefreshing(false);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(k kVar, q qVar) {
        Map<Integer, List<O8.c>> mapH;
        C1346t.f(qVar, "<destruct>");
        O8.c cVar = (O8.c) qVar.a();
        List<? extends O8.c> list = (List) qVar.b();
        TextView emptyView = kVar.B().z;
        C1346t.e(emptyView, "emptyView");
        emptyView.setVisibility(cVar == null && (list == null || list.isEmpty()) ? 0 : 8);
        if (list == null || (mapH = kVar.F(list)) == null) {
            mapH = M.h();
        }
        kVar.Y(cVar);
        kVar.V(cVar, mapH.get(1000));
        kVar.Z(mapH.get(2000));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0179 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:117:0x01af  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:79:0x012c  */
    public static final G O(final k kVar, final B8.b it) {
        L l;
        C1346t.f(it, "it");
        Collection collection = (Collection) kVar.K().l().e();
        boolean z = collection == null || collection.isEmpty();
        boolean z2 = kVar.K().i().e() == null;
        if (z && z2) {
            TextView emptyView = kVar.B().z;
            C1346t.e(emptyView, "emptyView");
            emptyView.setVisibility(0);
            LinearLayout selectedContainer = kVar.B().D;
            C1346t.e(selectedContainer, "selectedContainer");
            selectedContainer.setVisibility(8);
            LinearLayout availableAttractionSection = kVar.B().x;
            C1346t.e(availableAttractionSection, "availableAttractionSection");
            availableAttractionSection.setVisibility(8);
            LinearLayout unavailableAttractionSection = kVar.B().G;
            C1346t.e(unavailableAttractionSection, "unavailableAttractionSection");
            unavailableAttractionSection.setVisibility(8);
        }
        ApiException error = it.getError();
        if (kVar.L(it)) {
            return G.a;
        }
        if (error instanceof OfflineException) {
            switch (it.getErrorTag()) {
                case "TAG_DISPATCH_CONTENT_OFFER":
                    l = L.DIALOG;
                    break;
                case "TAG_DISPATCH_CONTENT_RESELECT":
                    l = L.SNACKBAR;
                    break;
                case "TAG_DISPATCH_INITIALIZE":
                    l = L.DIALOG;
                    break;
                case "TAG_DISPATCH_REFRESH":
                    l = L.SNACKBAR;
                    break;
                default:
                    l = L.DIALOG;
                    break;
            }
        } else if (error instanceof SocketTimeoutException) {
            switch (it.getErrorTag()) {
                case "TAG_DISPATCH_CONTENT_OFFER":
                    l = L.DIALOG;
                    break;
                case "TAG_DISPATCH_CONTENT_RESELECT":
                    l = L.SNACKBAR;
                    break;
                case "TAG_DISPATCH_INITIALIZE":
                    l = L.DIALOG;
                    break;
                case "TAG_DISPATCH_REFRESH":
                    l = L.SNACKBAR;
                    break;
                default:
                    l = L.DIALOG;
                    break;
            }
        } else if (error instanceof UnavailableException) {
            switch (it.getErrorTag()) {
                case "TAG_DISPATCH_CONTENT_OFFER":
                    l = L.DIALOG;
                    break;
                case "TAG_DISPATCH_CONTENT_RESELECT":
                    l = L.SNACKBAR;
                    break;
                case "TAG_DISPATCH_INITIALIZE":
                    l = L.DIALOG;
                    break;
                case "TAG_DISPATCH_REFRESH":
                    l = L.SNACKBAR;
                    break;
                default:
                    l = L.DIALOG;
                    break;
            }
        } else if (error instanceof ApiException) {
            String strA = error.a().a();
            int iHashCode = strA.hashCode();
            if (iHashCode == -2021898498) {
                if (strA.equals("error.systemMaintenance")) {
                    switch (it.getErrorTag()) {
                        case "TAG_DISPATCH_CONTENT_OFFER":
                            l = L.DIALOG;
                            break;
                        case "TAG_DISPATCH_CONTENT_RESELECT":
                            l = L.SNACKBAR;
                            break;
                        case "TAG_DISPATCH_INITIALIZE":
                            l = L.DIALOG;
                            break;
                        case "TAG_DISPATCH_REFRESH":
                            l = L.SNACKBAR;
                            break;
                        default:
                            l = L.DIALOG;
                            break;
                    }
                } else {
                    l = L.DIALOG;
                }
            } else if (iHashCode != 364372871) {
                if (iHashCode == 793433743 && !strA.equals("error.invalidRefreshToken")) {
                    l = L.DIALOG;
                } else {
                    l = L.DIALOG;
                }
            } else if (strA.equals("error.invalidVersion")) {
                l = L.DIALOG;
            } else {
                l = L.DIALOG;
            }
        } else {
            l = L.DIALOG;
        }
        L l2 = l;
        Ka.a aVar = new Ka.a() { // from class: O8.h
            @Override // Ka.a
            public final Object invoke() {
                return k.P(this.a, it);
            }
        };
        Context contextRequireContext = kVar.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        Ka.a aVar2 = new Ka.a() { // from class: O8.i
            @Override // Ka.a
            public final Object invoke() {
                return k.Q();
            }
        };
        String string = kVar.getString(R.string.label_dialog_title_error);
        C1346t.e(string, "getString(...)");
        K.s(contextRequireContext, error, aVar2, aVar, l2, string, false, 64, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P(k kVar, B8.b bVar) {
        p066w8.d dVarC = kVar.C();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarC, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, bVar.getErrorTag(), 2, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q() {
        return G.a;
    }

    private final void V(O8.c selectedFastPassFacilityInfo, List<? extends O8.c> availableFacilityInfo) {
        LinearLayout availableAttractionSection = B().x;
        C1346t.e(availableAttractionSection, "availableAttractionSection");
        availableAttractionSection.setVisibility(availableFacilityInfo == null || availableFacilityInfo.isEmpty() ? 8 : 0);
        final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) K().c().e();
        if (bVar == null) {
            return;
        }
        m mVar = bVar == jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.k ? m.SHOW : m.OTHER_FACILITY;
        B().y.setText(getResources().getString(selectedFastPassFacilityInfo == null ? mVar.getAvailableFacilityTitle() : mVar.getOtherAvailableFacilityTitle()));
        B().w.removeAllViews();
        if (availableFacilityInfo != null) {
            LinearLayout availableAttractionContainer = B().w;
            C1346t.e(availableAttractionContainer, "availableAttractionContainer");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentFacilityView X(k kVar, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, O8.c it) {
        C1346t.f(it, "it");
        Context contextRequireContext = kVar.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        ContentFacilityView contentFacilityView = new ContentFacilityView(contextRequireContext, null, 0, 6, null);
        ContentFacilityView.J(contentFacilityView, bVar, it, null, 4, null);
        contentFacilityView.setOnClickFacility(kVar.H());
        contentFacilityView.setOnClickAction(kVar.G());
        return contentFacilityView;
    }

    private final void Y(O8.c selectedFastPassFacilityInfo) {
        LinearLayout selectedContainer = B().D;
        C1346t.e(selectedContainer, "selectedContainer");
        selectedContainer.setVisibility(selectedFastPassFacilityInfo != null ? 0 : 8);
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) K().c().e();
        if (bVar == null) {
            return;
        }
        B().C.setText(getString((K().c().e() == jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.k ? m.SHOW : m.OTHER_FACILITY).getSelectedFacilityTitle()));
        if (selectedFastPassFacilityInfo != null) {
            ContentFacilityView contentFacilityView = B().B;
            ContentFacilityView.J(contentFacilityView, bVar, selectedFastPassFacilityInfo, null, 4, null);
            contentFacilityView.setOnClickFacility(H());
            contentFacilityView.setOnClickAction(G());
        }
    }

    private final void Z(List<? extends O8.c> unavailableFacilityInfo) {
        LinearLayout unavailableAttractionSection = B().G;
        C1346t.e(unavailableAttractionSection, "unavailableAttractionSection");
        unavailableAttractionSection.setVisibility(unavailableFacilityInfo == null || unavailableFacilityInfo.isEmpty() ? 8 : 0);
        final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) K().c().e();
        if (bVar == null) {
            return;
        }
        B().H.setText(getString((K().c().e() == jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.k ? m.SHOW : m.OTHER_FACILITY).getUnavailableFacilityTitle()));
        B().F.removeAllViews();
        if (unavailableFacilityInfo != null) {
            LinearLayout unavailableAttractionContainer = B().F;
            C1346t.e(unavailableAttractionContainer, "unavailableAttractionContainer");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentFacilityView a0(k kVar, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, O8.c it) {
        C1346t.f(it, "it");
        Context contextRequireContext = kVar.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        ContentFacilityView contentFacilityView = new ContentFacilityView(contextRequireContext, null, 0, 6, null);
        contentFacilityView.I(bVar, it, kVar.J());
        contentFacilityView.setOnClickFacility(kVar.H());
        return contentFacilityView;
    }

    protected final p5 B() {
        p5 p5Var = this.binding;
        if (p5Var != null) {
            return p5Var;
        }
        C1346t.w("binding");
        return null;
    }

    public abstract p066w8.d C();

    public abstract int D();

    public abstract Map<Integer, List<O8.c>> F(List<? extends O8.c> facilityList);

    public abstract Ka.l<O8.c, G> G();

    public abstract Ka.l<O8.c, G> H();

    public final FacilitySelectScreenStore K() {
        FacilitySelectScreenStore facilitySelectScreenStore = this.store;
        if (facilitySelectScreenStore != null) {
            return facilitySelectScreenStore;
        }
        C1346t.w("store");
        return null;
    }

    public abstract boolean L(B8.b coroutineActionError);

    public abstract void R(EnumC0687a errorTag);

    protected final void S(p5 p5Var) {
        C1346t.f(p5Var, "<set-?>");
        this.binding = p5Var;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LiveData<RequestStatus> liveDataF = K().f();
        androidx.lifecycle.m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataF, viewLifecycleOwner, new Ka.l() { // from class: O8.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return k.M(this.a, (RequestStatus) obj);
            }
        });
        LiveData liveDataU = C1960z0.u(K().i(), K().l());
        androidx.lifecycle.m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataU, viewLifecycleOwner2, new Ka.l() { // from class: O8.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return k.N(this.a, (q) obj);
            }
        });
        LiveData<B8.b> liveDataA = K().a();
        androidx.lifecycle.m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner3, new Ka.l() { // from class: O8.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return k.O(this.a, (B8.b) obj);
            }
        });
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        S(p5.D(inflater));
        View viewO = B().o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        B().z.setText(getString(D()));
        OlcToolbar toolbar = B().E;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        SwipeRefreshLayout refreshLayout = B().A;
        C1346t.e(refreshLayout, "refreshLayout");
        refreshLayout.setOnRefreshListener(new c());
        B().E.setTitle(getString((K().c().e() == jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.k ? m.SHOW : m.OTHER_FACILITY).getScreenTitle()));
        R(EnumC0687a.TAG_DISPATCH_INITIALIZE);
    }
}
