package jp.tokyodisneyresort.portalapp.ui.photo.purchase.history;

import Ka.l;
import S9.PhotoItem;
import U7.C1960z0;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.f;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import androidx.recyclerview.widget.RecyclerView;
import e7.b;
import io.realm.W;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderItem;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.list.OrderCompleteFragmentArgs;
import jp.tokyodisneyresort.portalapp.ui.photo.purchase.history.PhotoPurchaseHistoryListFragment;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.d;
import p066w8.u;
import p070x8.C1741h3;
import p079za.G;
import w7.U;
import x7.b6;

/* JADX INFO: compiled from: PhotoPurchaseHistoryListFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\tR\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<¨\u0006>"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/purchase/history/PhotoPurchaseHistoryListFragment;", "Le7/b;", "<init>", "()V", "Lza/G;", "O", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "Lx7/b6;", "b", "Lx7/b6;", "B", "()Lx7/b6;", "P", "(Lx7/b6;)V", "binding", "Lba/b;", "c", "Lba/b;", "purchaseHistoryAdapter", "Lw8/d;", "d", "Lw8/d;", "C", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "G", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lx8/h3;", "f", "Lx8/h3;", "F", "()Lx8/h3;", "setSharedActionCreator", "(Lx8/h3;)V", "sharedActionCreator", "Lw7/U;", "g", "Lw7/U;", "D", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PhotoPurchaseHistoryListFragment extends b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public b6 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private p004ba.b purchaseHistoryAdapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public d dispatcher;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public PhotoScreenStore sharedStore;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public C1741h3 sharedActionCreator;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PhotoPurchaseHistoryListFragment.this.O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(List it) {
        C1346t.f(it, "it");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(PhotoPurchaseHistoryListFragment photoPurchaseHistoryListFragment, List orderHistories) {
        C1346t.f(orderHistories, "orderHistories");
        p004ba.b bVar = photoPurchaseHistoryListFragment.purchaseHistoryAdapter;
        if (bVar == null) {
            C1346t.w("purchaseHistoryAdapter");
            bVar = null;
        }
        bVar.q(orderHistories);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(PhotoPurchaseHistoryListFragment photoPurchaseHistoryListFragment, boolean z) {
        if (!z) {
            d.c(photoPurchaseHistoryListFragment.C(), new ActionCreate[]{photoPurchaseHistoryListFragment.F().o()}, null, null, 6, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(PhotoPurchaseHistoryListFragment photoPurchaseHistoryListFragment, B8.b it) {
        C1346t.f(it, "it");
        d.c(photoPurchaseHistoryListFragment.C(), new ActionCreate[]{photoPurchaseHistoryListFragment.F().L()}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(PhotoPurchaseHistoryListFragment photoPurchaseHistoryListFragment, PhotoOrderHistory data) {
        List<PhotoItem> listK;
        W<RealmString> wAn;
        C1346t.f(data, "data");
        PhotoOrderItem photoOrderItemDn = data.dn();
        if (photoOrderItemDn == null || (wAn = photoOrderItemDn.an()) == null) {
            listK = C1321q.k();
        } else {
            listK = new ArrayList<>(C1321q.v(wAn, 10));
            for (RealmString realmString : wAn) {
                PhotoItem.Companion companion = PhotoItem.INSTANCE;
                String strZm = realmString.Zm();
                Boolean boolCn = data.cn();
                listK.add(companion.b(strZm, boolCn != null ? boolCn.booleanValue() : false));
            }
        }
        d.c(photoPurchaseHistoryListFragment.C(), new ActionCreate[]{photoPurchaseHistoryListFragment.F().D(listK), photoPurchaseHistoryListFragment.F().h0(data)}, null, null, 6, null);
        P1.d.a(photoPurchaseHistoryListFragment).L(R.id.action_photoPurchaseHistoryFragment_to_orderDetailFragment);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(PhotoPurchaseHistoryListFragment photoPurchaseHistoryListFragment) {
        photoPurchaseHistoryListFragment.O();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O() {
        PhotoPurchaseHistoryListFragmentArgs.Companion companion = PhotoPurchaseHistoryListFragmentArgs.INSTANCE;
        Bundle arguments = getArguments();
        C1346t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        if (!companion.a(arguments).getFromOrderComplete()) {
            requireActivity().finish();
        } else {
            P1.d.a(this).M(R.id.action_photoPurchaseHistoryFragment_to_orderCompleteFragment, new OrderCompleteFragmentArgs(false, false, true, 3, null).d());
        }
    }

    public final b6 B() {
        b6 b6Var = this.binding;
        if (b6Var != null) {
            return b6Var;
        }
        C1346t.w("binding");
        return null;
    }

    public final d C() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U D() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final C1741h3 F() {
        C1741h3 c1741h3 = this.sharedActionCreator;
        if (c1741h3 != null) {
            return c1741h3;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final PhotoScreenStore G() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public final void P(b6 b6Var) {
        C1346t.f(b6Var, "<set-?>");
        this.binding = b6Var;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LiveData<List<PhotoOrderHistory>> liveDataW2 = G().W2();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataW2, viewLifecycleOwner, new l() { // from class: ba.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoPurchaseHistoryListFragment.J(this.a, (List) obj);
            }
        });
        LiveData<Boolean> liveDataG3 = G().g3();
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataG3, viewLifecycleOwner2, new l() { // from class: ba.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoPurchaseHistoryListFragment.K(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<B8.b> liveDataA = G().a();
        m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner3, new l() { // from class: ba.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoPurchaseHistoryListFragment.L(this.a, (B8.b) obj);
            }
        });
        LiveData<List<PhotoItem>> liveDataH3 = G().h3();
        m viewLifecycleOwner4 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataH3, viewLifecycleOwner4, new l() { // from class: ba.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoPurchaseHistoryListFragment.H((List) obj);
            }
        });
    }

    public void onCreate(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onCreate(savedInstanceState);
        d.c(C(), new ActionCreate[]{F().U()}, u.FULL_SCREEN, null, 4, null);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        P((b6) f.e(inflater, R.layout.fragment_photo_purchase_history_list, container, false));
        OlcToolbar olcToolbar = B().z;
        C1346t.c(olcToolbar);
        olcToolbar.setNavigationOnClickListener(new a());
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        p004ba.b bVar = new p004ba.b(contextRequireContext);
        bVar.p(new l() { // from class: ba.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoPurchaseHistoryListFragment.M(this.a, (PhotoOrderHistory) obj);
            }
        });
        this.purchaseHistoryAdapter = bVar;
        RecyclerView recyclerView = B().y;
        p004ba.b bVar2 = this.purchaseHistoryAdapter;
        if (bVar2 == null) {
            C1346t.w("purchaseHistoryAdapter");
            bVar2 = null;
        }
        recyclerView.setAdapter(bVar2);
        d.c(C(), new ActionCreate[]{F().A()}, null, null, 6, null);
        U7.G.a(this, new Ka.a() { // from class: ba.h
            @Override // Ka.a
            public final Object invoke() {
                return PhotoPurchaseHistoryListFragment.N(this.a);
            }
        });
        D().w1("Onlinephoto_Order_History_List");
        w7.d dVar = w7.d.a;
        Context contextRequireContext2 = requireContext();
        C1346t.e(contextRequireContext2, "requireContext(...)");
        dVar.k(contextRequireContext2, w7.b.w1);
        return B().o();
    }
}
