package jp.tokyodisneyresort.portalapp.ui.photo.purchase.history;

import Ka.l;
import R9.PhotoItem;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.f;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import io.realm.W;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderItem;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.list.OrderCompleteFragmentArgs;
import jp.tokyodisneyresort.portalapp.ui.photo.purchase.history.PhotoPurchaseHistoryListFragment;
import p008a7.b;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.Z5;
import p283v8.ActionCreate;
import p283v8.d;
import p283v8.v;
import p296w8.H3;
import p311xa.A0;
import p311xa.H;
import p337za.G;

/* JADX INFO: compiled from: PhotoPurchaseHistoryListFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\tR\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<¨\u0006>"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/purchase/history/PhotoPurchaseHistoryListFragment;", "La7/b;", "<init>", "()V", "Lza/G;", "M", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "Lt7/Z5;", "b", "Lt7/Z5;", "A", "()Lt7/Z5;", "N", "(Lt7/Z5;)V", "binding", "Laa/b;", "c", "Laa/b;", "purchaseHistoryAdapter", "Lv8/d;", "d", "Lv8/d;", "C", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "F", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lw8/H3;", "f", "Lw8/H3;", "E", "()Lw8/H3;", "setSharedActionCreator", "(Lw8/H3;)V", "sharedActionCreator", "Ls7/U;", "g", "Ls7/U;", "D", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhotoPurchaseHistoryListFragment extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public Z5 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private p011aa.b purchaseHistoryAdapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public d dispatcher;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PhotoScreenStore sharedStore;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public H3 sharedActionCreator;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PhotoPurchaseHistoryListFragment.this.M();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(List it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(PhotoPurchaseHistoryListFragment photoPurchaseHistoryListFragment, List orderHistories) {
        C4448t.f(orderHistories, "orderHistories");
        p011aa.b bVar = photoPurchaseHistoryListFragment.purchaseHistoryAdapter;
        if (bVar == null) {
            C4448t.w("purchaseHistoryAdapter");
            bVar = null;
        }
        bVar.q(orderHistories);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I(PhotoPurchaseHistoryListFragment photoPurchaseHistoryListFragment, boolean z10) {
        if (!z10) {
            d.c(photoPurchaseHistoryListFragment.C(), new ActionCreate[]{photoPurchaseHistoryListFragment.E().o()}, null, null, 6, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(PhotoPurchaseHistoryListFragment photoPurchaseHistoryListFragment, A8.b it) {
        C4448t.f(it, "it");
        d.c(photoPurchaseHistoryListFragment.C(), new ActionCreate[]{photoPurchaseHistoryListFragment.E().K()}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(PhotoPurchaseHistoryListFragment photoPurchaseHistoryListFragment, PhotoOrderHistory data) {
        List<PhotoItem> listK;
        W<RealmString> wGn;
        C4448t.f(data, "data");
        PhotoOrderItem photoOrderItemJn = data.Jn();
        if (photoOrderItemJn == null || (wGn = photoOrderItemJn.Gn()) == null) {
            listK = C4423q.k();
        } else {
            listK = new ArrayList<>(C4423q.v(wGn, 10));
            for (RealmString realmString : wGn) {
                PhotoItem.Companion companion = PhotoItem.INSTANCE;
                String strFn = realmString.Fn();
                Boolean boolIn = data.In();
                listK.add(companion.b(strFn, boolIn != null ? boolIn.booleanValue() : false));
            }
        }
        d.c(photoPurchaseHistoryListFragment.C(), new ActionCreate[]{photoPurchaseHistoryListFragment.E().C(listK), photoPurchaseHistoryListFragment.E().i0(data)}, null, null, 6, null);
        O1.d.a(photoPurchaseHistoryListFragment).L(R$id.action_photoPurchaseHistoryFragment_to_orderDetailFragment);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(PhotoPurchaseHistoryListFragment photoPurchaseHistoryListFragment) {
        photoPurchaseHistoryListFragment.M();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M() {
        PhotoPurchaseHistoryListFragmentArgs.Companion companion = PhotoPurchaseHistoryListFragmentArgs.INSTANCE;
        Bundle arguments = getArguments();
        C4448t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        if (!companion.a(arguments).getFromOrderComplete()) {
            requireActivity().finish();
        } else {
            O1.d.a(this).M(R$id.action_photoPurchaseHistoryFragment_to_orderCompleteFragment, new OrderCompleteFragmentArgs(false, false, true, 3, null).d());
        }
    }

    public final Z5 A() {
        Z5 z10 = this.binding;
        if (z10 != null) {
            return z10;
        }
        C4448t.w("binding");
        return null;
    }

    public final d C() {
        d dVar = this.dispatcher;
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

    public final H3 E() {
        H3 h10 = this.sharedActionCreator;
        if (h10 != null) {
            return h10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final PhotoScreenStore F() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public final void N(Z5 z10) {
        C4448t.f(z10, "<set-?>");
        this.binding = z10;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData<List<PhotoOrderHistory>> liveDataW2 = F().W2();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataW2, viewLifecycleOwner, new l() { // from class: aa.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoPurchaseHistoryListFragment.H(this.f14828a, (List) obj);
            }
        });
        LiveData<Boolean> liveDataG3 = F().g3();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataG3, viewLifecycleOwner2, new l() { // from class: aa.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoPurchaseHistoryListFragment.I(this.f14829a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<A8.b> liveDataA = F().a();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner3, new l() { // from class: aa.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoPurchaseHistoryListFragment.J(this.f14830a, (A8.b) obj);
            }
        });
        LiveData<List<PhotoItem>> liveDataH3 = F().h3();
        InterfaceC2340m viewLifecycleOwner4 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        A0.z(liveDataH3, viewLifecycleOwner4, new l() { // from class: aa.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoPurchaseHistoryListFragment.G((List) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        d.c(C(), new ActionCreate[]{E().V()}, v.FULL_SCREEN, null, 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        N((Z5) f.e(inflater, R$layout.fragment_photo_purchase_history_list, container, false));
        OlcToolbar olcToolbar = A().f53118z;
        C4448t.c(olcToolbar);
        olcToolbar.setNavigationOnClickListener(new a());
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        p011aa.b bVar = new p011aa.b(contextRequireContext);
        bVar.p(new l() { // from class: aa.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoPurchaseHistoryListFragment.K(this.f14831a, (PhotoOrderHistory) obj);
            }
        });
        this.purchaseHistoryAdapter = bVar;
        RecyclerView recyclerView = A().f53117y;
        p011aa.b bVar2 = this.purchaseHistoryAdapter;
        if (bVar2 == null) {
            C4448t.w("purchaseHistoryAdapter");
            bVar2 = null;
        }
        recyclerView.setAdapter(bVar2);
        d.c(C(), new ActionCreate[]{E().z()}, null, null, 6, null);
        H.a(this, new Ka.a() { // from class: aa.h
            @Override // Ka.a
            public final Object invoke() {
                return PhotoPurchaseHistoryListFragment.L(this.f14832a);
            }
        });
        U.x1(D(), "Onlinephoto_Order_History_List", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext2 = requireContext();
        C4448t.e(contextRequireContext2, "requireContext(...)");
        c4877d.k(contextRequireContext2, EnumC4875b.PHOTO_ORDER_HISTORY);
        return A().o();
    }
}
