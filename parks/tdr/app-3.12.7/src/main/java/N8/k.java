package N8;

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
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.UnavailableException;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.exceptions.OfflineException;
import jp.tokyodisneyresort.portalapp.flux.stores.FacilitySelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.facilitySelect.ContentFacilityView;
import jp.tokyodisneyresort.portalapp.utils.N;
import p050d9.EnumC3285a;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.M;
import p144kotlin.jvm.internal.C4448t;
import p205p8.InterfaceC4805a;
import p256t7.AbstractC5018n5;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.t;
import p311xa.A0;
import p337za.G;
import p337za.q;

/* JADX INFO: compiled from: FacilitySelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b&\u0018\u0000 Q2\u00020\u0001:\u0001RB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00062\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\u001d2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\tH&¢\u0006\u0004\b\u001f\u0010 J+\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b(\u0010)J!\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b-\u0010.R\"\u00106\u001a\u00020/8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001c\u0010D\u001a\u00020?8&@&X¦\u000e¢\u0006\f\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR(\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060E8&@&X¦\u000e¢\u0006\f\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR(\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060E8&@&X¦\u000e¢\u0006\f\u001a\u0004\bK\u0010G\"\u0004\bL\u0010IR\u0014\u0010P\u001a\u00020\u001e8&X¦\u0004¢\u0006\u0006\u001a\u0004\bN\u0010O¨\u0006S"}, d2 = {"LN8/k;", "La7/b;", "<init>", "()V", "LN8/c;", "selectedFastPassFacilityInfo", "Lza/G;", "W", "(LN8/c;)V", "", "availableFacilityInfo", "T", "(LN8/c;Ljava/util/List;)V", "unavailableFacilityInfo", "Y", "(Ljava/util/List;)V", "", "H", "()Ljava/util/List;", "LA8/b;", "coroutineActionError", "", "J", "(LA8/b;)Z", "Ld9/a;", "errorTag", "Q", "(Ld9/a;)V", "facilityList", "", "", "E", "(Ljava/util/List;)Ljava/util/Map;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lt7/n5;", "b", "Lt7/n5;", "A", "()Lt7/n5;", "R", "(Lt7/n5;)V", "binding", "Ljp/tokyodisneyresort/portalapp/flux/stores/FacilitySelectScreenStore;", "c", "Ljp/tokyodisneyresort/portalapp/flux/stores/FacilitySelectScreenStore;", "I", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FacilitySelectScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FacilitySelectScreenStore;)V", "store", "Lv8/d;", "C", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Lkotlin/Function1;", "G", "()LKa/l;", "setOnClickFacility", "(LKa/l;)V", "onClickFacility", "F", "setOnClickAction", "onClickAction", "D", "()I", "emptyViewResId", "d", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class k extends p008a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    protected AbstractC5018n5 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public FacilitySelectScreenStore store;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            O1.d.a(k.this).R();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements SwipeRefreshLayout.j {
        public c() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
        public final void onRefresh() {
            k.this.Q(EnumC3285a.TAG_DISPATCH_REFRESH);
        }
    }

    private final List<String> H() {
        List<InterfaceC4805a> listE = I().b().e();
        if (listE == null) {
            return C4423q.k();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listE.iterator();
        while (it.hasNext()) {
            TicketInfoV7 ticketInfoV7Hn = ((InterfaceC4805a) it.next()).getTicket().Hn();
            String strZh = ticketInfoV7Hn != null ? ticketInfoV7Hn.zh() : null;
            if (strZh != null) {
                arrayList.add(strZh);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(k kVar, RequestStatus it) {
        C4448t.f(it, "it");
        if (it.d() != t.REQUESTING) {
            kVar.A().f53792A.setRefreshing(false);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(k kVar, q qVar) {
        Map<Integer, List<N8.c>> mapH;
        C4448t.f(qVar, "<destruct>");
        N8.c cVar = (N8.c) qVar.a();
        List<? extends N8.c> list = (List) qVar.b();
        TextView emptyView = kVar.A().f53803z;
        C4448t.e(emptyView, "emptyView");
        emptyView.setVisibility(cVar == null && (list == null || list.isEmpty()) ? 0 : 8);
        if (list == null || (mapH = kVar.E(list)) == null) {
            mapH = M.h();
        }
        kVar.W(cVar);
        kVar.T(cVar, mapH.get(1000));
        kVar.Y(mapH.get(2000));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0179 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:117:0x01af  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:79:0x012c  */
    public static final G M(final k kVar, final A8.b it) {
        N n10;
        C4448t.f(it, "it");
        List<N8.c> listE = kVar.I().l().e();
        boolean z10 = listE == null || listE.isEmpty();
        boolean z11 = kVar.I().i().e() == null;
        if (z10 && z11) {
            TextView emptyView = kVar.A().f53803z;
            C4448t.e(emptyView, "emptyView");
            emptyView.setVisibility(0);
            LinearLayout selectedContainer = kVar.A().f53795D;
            C4448t.e(selectedContainer, "selectedContainer");
            selectedContainer.setVisibility(8);
            LinearLayout availableAttractionSection = kVar.A().f53801x;
            C4448t.e(availableAttractionSection, "availableAttractionSection");
            availableAttractionSection.setVisibility(8);
            LinearLayout unavailableAttractionSection = kVar.A().f53798G;
            C4448t.e(unavailableAttractionSection, "unavailableAttractionSection");
            unavailableAttractionSection.setVisibility(8);
        }
        Throwable error = it.getError();
        if (kVar.J(it)) {
            return G.f62060a;
        }
        if (error instanceof OfflineException) {
            switch (it.getErrorTag()) {
                case "TAG_DISPATCH_CONTENT_OFFER":
                    n10 = N.DIALOG;
                    break;
                case "TAG_DISPATCH_CONTENT_RESELECT":
                    n10 = N.SNACKBAR;
                    break;
                case "TAG_DISPATCH_INITIALIZE":
                    n10 = N.DIALOG;
                    break;
                case "TAG_DISPATCH_REFRESH":
                    n10 = N.SNACKBAR;
                    break;
                default:
                    n10 = N.DIALOG;
                    break;
            }
        } else if (error instanceof SocketTimeoutException) {
            switch (it.getErrorTag()) {
                case "TAG_DISPATCH_CONTENT_OFFER":
                    n10 = N.DIALOG;
                    break;
                case "TAG_DISPATCH_CONTENT_RESELECT":
                    n10 = N.SNACKBAR;
                    break;
                case "TAG_DISPATCH_INITIALIZE":
                    n10 = N.DIALOG;
                    break;
                case "TAG_DISPATCH_REFRESH":
                    n10 = N.SNACKBAR;
                    break;
                default:
                    n10 = N.DIALOG;
                    break;
            }
        } else if (error instanceof UnavailableException) {
            switch (it.getErrorTag()) {
                case "TAG_DISPATCH_CONTENT_OFFER":
                    n10 = N.DIALOG;
                    break;
                case "TAG_DISPATCH_CONTENT_RESELECT":
                    n10 = N.SNACKBAR;
                    break;
                case "TAG_DISPATCH_INITIALIZE":
                    n10 = N.DIALOG;
                    break;
                case "TAG_DISPATCH_REFRESH":
                    n10 = N.SNACKBAR;
                    break;
                default:
                    n10 = N.DIALOG;
                    break;
            }
        } else if (error instanceof ApiException) {
            String code = ((ApiException) error).a().getCode();
            int iHashCode = code.hashCode();
            if (iHashCode == -2021898498) {
                if (code.equals("error.systemMaintenance")) {
                    switch (it.getErrorTag()) {
                        case "TAG_DISPATCH_CONTENT_OFFER":
                            n10 = N.DIALOG;
                            break;
                        case "TAG_DISPATCH_CONTENT_RESELECT":
                            n10 = N.SNACKBAR;
                            break;
                        case "TAG_DISPATCH_INITIALIZE":
                            n10 = N.DIALOG;
                            break;
                        case "TAG_DISPATCH_REFRESH":
                            n10 = N.SNACKBAR;
                            break;
                        default:
                            n10 = N.DIALOG;
                            break;
                    }
                } else {
                    n10 = N.DIALOG;
                }
            } else if (iHashCode != 364372871) {
                if (iHashCode == 793433743 && !code.equals("error.invalidRefreshToken")) {
                    n10 = N.DIALOG;
                } else {
                    n10 = N.DIALOG;
                }
            } else if (code.equals("error.invalidVersion")) {
                n10 = N.DIALOG;
            } else {
                n10 = N.DIALOG;
            }
        } else {
            n10 = N.DIALOG;
        }
        N n11 = n10;
        Ka.a aVar = new Ka.a() { // from class: N8.h
            @Override // Ka.a
            public final Object invoke() {
                return k.N(this.f9287a, it);
            }
        };
        Context contextRequireContext = kVar.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        Ka.a aVar2 = new Ka.a() { // from class: N8.i
            @Override // Ka.a
            public final Object invoke() {
                return k.O();
            }
        };
        String string = kVar.getString(R$string.label_dialog_title_error);
        C4448t.e(string, "getString(...)");
        jp.tokyodisneyresort.portalapp.utils.M.s(contextRequireContext, error, aVar2, aVar, n11, string, false, 64, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(k kVar, A8.b bVar) {
        p283v8.d dVarC = kVar.C();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarC, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, bVar.getErrorTag(), 2, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O() {
        return G.f62060a;
    }

    private final void T(N8.c selectedFastPassFacilityInfo, List<? extends N8.c> availableFacilityInfo) {
        LinearLayout availableAttractionSection = A().f53801x;
        C4448t.e(availableAttractionSection, "availableAttractionSection");
        availableAttractionSection.setVisibility(availableFacilityInfo == null || availableFacilityInfo.isEmpty() ? 8 : 0);
        final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarE = I().c().e();
        if (bVarE == null) {
            return;
        }
        m mVar = bVarE == jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44177k ? m.SHOW : m.OTHER_FACILITY;
        A().f53802y.setText(getResources().getString(selectedFastPassFacilityInfo == null ? mVar.getAvailableFacilityTitle() : mVar.getOtherAvailableFacilityTitle()));
        A().f53800w.removeAllViews();
        if (availableFacilityInfo != null) {
            LinearLayout availableAttractionContainer = A().f53800w;
            C4448t.e(availableAttractionContainer, "availableAttractionContainer");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentFacilityView V(k kVar, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, N8.c it) {
        C4448t.f(it, "it");
        Context contextRequireContext = kVar.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        ContentFacilityView contentFacilityView = new ContentFacilityView(contextRequireContext, null, 0, 6, null);
        ContentFacilityView.K(contentFacilityView, bVar, it, null, 4, null);
        contentFacilityView.setOnClickFacility(kVar.G());
        contentFacilityView.setOnClickAction(kVar.F());
        return contentFacilityView;
    }

    private final void W(N8.c selectedFastPassFacilityInfo) {
        LinearLayout selectedContainer = A().f53795D;
        C4448t.e(selectedContainer, "selectedContainer");
        selectedContainer.setVisibility(selectedFastPassFacilityInfo != null ? 0 : 8);
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarE = I().c().e();
        if (bVarE == null) {
            return;
        }
        A().f53794C.setText(getString((I().c().e() == jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44177k ? m.SHOW : m.OTHER_FACILITY).getSelectedFacilityTitle()));
        if (selectedFastPassFacilityInfo != null) {
            ContentFacilityView contentFacilityView = A().f53793B;
            ContentFacilityView.K(contentFacilityView, bVarE, selectedFastPassFacilityInfo, null, 4, null);
            contentFacilityView.setOnClickFacility(G());
            contentFacilityView.setOnClickAction(F());
        }
    }

    private final void Y(List<? extends N8.c> unavailableFacilityInfo) {
        LinearLayout unavailableAttractionSection = A().f53798G;
        C4448t.e(unavailableAttractionSection, "unavailableAttractionSection");
        unavailableAttractionSection.setVisibility(unavailableFacilityInfo == null || unavailableFacilityInfo.isEmpty() ? 8 : 0);
        final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarE = I().c().e();
        if (bVarE == null) {
            return;
        }
        A().f53799H.setText(getString((I().c().e() == jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44177k ? m.SHOW : m.OTHER_FACILITY).getUnavailableFacilityTitle()));
        A().f53797F.removeAllViews();
        if (unavailableFacilityInfo != null) {
            LinearLayout unavailableAttractionContainer = A().f53797F;
            C4448t.e(unavailableAttractionContainer, "unavailableAttractionContainer");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentFacilityView Z(k kVar, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, N8.c it) {
        C4448t.f(it, "it");
        Context contextRequireContext = kVar.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        ContentFacilityView contentFacilityView = new ContentFacilityView(contextRequireContext, null, 0, 6, null);
        contentFacilityView.J(bVar, it, kVar.H());
        contentFacilityView.setOnClickFacility(kVar.G());
        return contentFacilityView;
    }

    protected final AbstractC5018n5 A() {
        AbstractC5018n5 abstractC5018n5 = this.binding;
        if (abstractC5018n5 != null) {
            return abstractC5018n5;
        }
        C4448t.w("binding");
        return null;
    }

    public abstract p283v8.d C();

    /* JADX INFO: renamed from: D */
    public abstract int getEmptyViewResId();

    public abstract Map<Integer, List<N8.c>> E(List<? extends N8.c> facilityList);

    public abstract Ka.l<N8.c, G> F();

    public abstract Ka.l<N8.c, G> G();

    public final FacilitySelectScreenStore I() {
        FacilitySelectScreenStore facilitySelectScreenStore = this.store;
        if (facilitySelectScreenStore != null) {
            return facilitySelectScreenStore;
        }
        C4448t.w("store");
        return null;
    }

    public abstract boolean J(A8.b coroutineActionError);

    public abstract void Q(EnumC3285a errorTag);

    protected final void R(AbstractC5018n5 abstractC5018n5) {
        C4448t.f(abstractC5018n5, "<set-?>");
        this.binding = abstractC5018n5;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData<RequestStatus> liveDataF = I().f();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataF, viewLifecycleOwner, new Ka.l() { // from class: N8.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return k.K(this.f9282a, (RequestStatus) obj);
            }
        });
        LiveData liveDataU = A0.u(I().i(), I().l());
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataU, viewLifecycleOwner2, new Ka.l() { // from class: N8.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return k.L(this.f9283a, (q) obj);
            }
        });
        LiveData<A8.b> liveDataA = I().a();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner3, new Ka.l() { // from class: N8.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return k.M(this.f9284a, (A8.b) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        R(AbstractC5018n5.D(inflater));
        View viewO = A().o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        A().f53803z.setText(getString(getEmptyViewResId()));
        OlcToolbar toolbar = A().f53796E;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        SwipeRefreshLayout refreshLayout = A().f53792A;
        C4448t.e(refreshLayout, "refreshLayout");
        refreshLayout.setOnRefreshListener(new c());
        A().f53796E.setTitle(getString((I().c().e() == jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44177k ? m.SHOW : m.OTHER_FACILITY).getScreenTitle()));
        Q(EnumC3285a.TAG_DISPATCH_INITIALIZE);
    }
}
