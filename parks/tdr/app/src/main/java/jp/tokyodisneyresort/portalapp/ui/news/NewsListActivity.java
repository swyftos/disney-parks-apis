package jp.tokyodisneyresort.portalapp.ui.news;

import I8.q0;
import Ka.l;
import U7.C1960z0;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject;
import jp.tokyodisneyresort.portalapp.flux.stores.NewsListScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.news.NewsListActivity;
import jp.tokyodisneyresort.portalapp.ui.news.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p066w8.d;
import p066w8.s;
import p070x8.T2;
import p075y9.K;
import p079za.G;
import v7.f;
import w7.b;
import x7.Z;

/* JADX INFO: compiled from: NewsListActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/news/NewsListActivity;", "LI8/q0;", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "onRefresh", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Lx7/Z;", "F", "Lx7/Z;", "binding", "Ly9/K;", "G", "Ly9/K;", "newsListAdapter", "Lw8/d;", "H", "Lw8/d;", "E4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/NewsListScreenStore;", "I", "Ljp/tokyodisneyresort/portalapp/flux/stores/NewsListScreenStore;", "G4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/NewsListScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/NewsListScreenStore;)V", "sharedStore", "Lx8/T2;", "J", "Lx8/T2;", "F4", "()Lx8/T2;", "setSharedActionCreator", "(Lx8/T2;)V", "sharedActionCreator", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class NewsListActivity extends q0 implements SwipeRefreshLayout.j {

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private Z binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private K newsListAdapter;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @o7.a
    public d dispatcher;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @o7.a
    public NewsListScreenStore sharedStore;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @o7.a
    public T2 sharedActionCreator;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            NewsListActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G H4(NewsListActivity newsListActivity, jp.tokyodisneyresort.portalapp.ui.news.a entry) {
        C1346t.f(entry, "entry");
        newsListActivity.startActivity(NewsDetailActivity.INSTANCE.a(newsListActivity, Long.parseLong(entry.getId())));
        d.c(newsListActivity.E4(), new ActionCreate[]{newsListActivity.F4().c(Long.parseLong(entry.getId()))}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I4(NewsListActivity newsListActivity, List it) {
        C1346t.f(it, "it");
        Z z = newsListActivity.binding;
        K k = null;
        if (z == null) {
            C1346t.w("binding");
            z = null;
        }
        RecyclerView recyclerView = z.y;
        C1346t.e(recyclerView, "recyclerView");
        recyclerView.setVisibility(!it.isEmpty() ? 0 : 8);
        Z z2 = newsListActivity.binding;
        if (z2 == null) {
            C1346t.w("binding");
            z2 = null;
        }
        TextView empty = z2.x;
        C1346t.e(empty, "empty");
        empty.setVisibility(it.isEmpty() ? 0 : 8);
        K k2 = newsListActivity.newsListAdapter;
        if (k2 == null) {
            C1346t.w("newsListAdapter");
        } else {
            k = k2;
        }
        ArrayList arrayList = new ArrayList(C1321q.v(it, 10));
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            arrayList.add(new jp.tokyodisneyresort.portalapp.ui.news.a.NormalNewsEntry((NewsRealmObject) it2.next()));
        }
        k.n(arrayList);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J4(NewsListActivity newsListActivity, RequestStatus it) {
        C1346t.f(it, "it");
        if (it.d() != s.REQUESTING) {
            Z z = newsListActivity.binding;
            if (z == null) {
                C1346t.w("binding");
                z = null;
            }
            z.z.setRefreshing(false);
        }
        return G.a;
    }

    public final d E4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final T2 F4() {
        T2 t2 = this.sharedActionCreator;
        if (t2 != null) {
            return t2;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final NewsListScreenStore G4() {
        NewsListScreenStore newsListScreenStore = this.sharedStore;
        if (newsListScreenStore != null) {
            return newsListScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        Z z = this.binding;
        if (z == null) {
            C1346t.w("binding");
            z = null;
        }
        ConstraintLayout container = z.w;
        C1346t.e(container, "container");
        return container;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        ViewDataBinding viewDataBindingD = Z.D(getLayoutInflater());
        this.binding = viewDataBindingD;
        Z z = null;
        if (viewDataBindingD == null) {
            C1346t.w("binding");
            viewDataBindingD = null;
        }
        setContentView(viewDataBindingD.o());
        Z z2 = this.binding;
        if (z2 == null) {
            C1346t.w("binding");
            z2 = null;
        }
        OlcToolbar toolbar = z2.A;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new a());
        K k = new K(this);
        k.o(new l() { // from class: y9.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NewsListActivity.H4(this.a, (a) obj);
            }
        });
        this.newsListAdapter = k;
        Z z3 = this.binding;
        if (z3 == null) {
            C1346t.w("binding");
            z3 = null;
        }
        RecyclerView recyclerView = z3.y;
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        K k2 = this.newsListAdapter;
        if (k2 == null) {
            C1346t.w("newsListAdapter");
            k2 = null;
        }
        recyclerView.setAdapter(k2);
        Z z4 = this.binding;
        if (z4 == null) {
            C1346t.w("binding");
        } else {
            z = z4;
        }
        z.z.setOnRefreshListener(this);
        C1960z0.z(G4().C(), this, new l() { // from class: y9.G
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NewsListActivity.I4(this.a, (List) obj);
            }
        });
        C1960z0.z(G4().f(), this, new l() { // from class: y9.H
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NewsListActivity.J4(this.a, (RequestStatus) obj);
            }
        });
        d.c(E4(), new ActionCreate[]{F4().b()}, null, null, 6, null);
        f.a.T0(true);
        X2().w1("Notice_List");
        w7.d.a.k(this, b.w0);
    }

    public void onRefresh() {
        d.c(E4(), new ActionCreate[]{F4().b()}, null, null, 6, null);
    }

    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        y4();
    }

    protected void onStop() {
        super.onStop();
        A4();
    }
}
