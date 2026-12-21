package jp.tokyodisneyresort.portalapp.ui.news;

import H8.p0;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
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
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p230r7.g;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p246sa.n;
import p256t7.Z;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.d;
import p283v8.t;
import p296w8.C5596t3;
import p310x9.O;
import p311xa.A0;
import p337za.G;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: NewsListActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001d\u00106\u001a\u0004\u0018\u0001018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105¨\u00067"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/news/NewsListActivity;", "LH8/p0;", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "finish", "onRefresh", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Lt7/Z;", "E", "Lt7/Z;", "binding", "Lx9/O;", "F", "Lx9/O;", "newsListAdapter", "Lv8/d;", "G", "Lv8/d;", "D4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/NewsListScreenStore;", "H", "Ljp/tokyodisneyresort/portalapp/flux/stores/NewsListScreenStore;", "F4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/NewsListScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/NewsListScreenStore;)V", "sharedStore", "Lw8/t3;", "I", "Lw8/t3;", "E4", "()Lw8/t3;", "setSharedActionCreator", "(Lw8/t3;)V", "sharedActionCreator", "Lsa/n;", "J", "Lza/k;", "G4", "()Lsa/n;", "transitionType", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NewsListActivity extends p0 implements SwipeRefreshLayout.j {

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private Z binding;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private O newsListAdapter;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public d dispatcher;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public NewsListScreenStore sharedStore;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public C5596t3 sharedActionCreator;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: x9.L
        @Override // Ka.a
        public final Object invoke() {
            return NewsListActivity.K4(this.f60474a);
        }
    });

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            NewsListActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    private final n G4() {
        return (n) this.transitionType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H4(NewsListActivity newsListActivity, jp.tokyodisneyresort.portalapp.ui.news.a entry) {
        C4448t.f(entry, "entry");
        newsListActivity.startActivity(NewsDetailActivity.INSTANCE.a(newsListActivity, Long.parseLong(entry.getId())));
        d.c(newsListActivity.D4(), new ActionCreate[]{newsListActivity.E4().c(Long.parseLong(entry.getId()))}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I4(NewsListActivity newsListActivity, List it) {
        C4448t.f(it, "it");
        Z z10 = newsListActivity.binding;
        O o10 = null;
        if (z10 == null) {
            C4448t.w("binding");
            z10 = null;
        }
        RecyclerView recyclerView = z10.f53082y;
        C4448t.e(recyclerView, "recyclerView");
        recyclerView.setVisibility(!it.isEmpty() ? 0 : 8);
        Z z11 = newsListActivity.binding;
        if (z11 == null) {
            C4448t.w("binding");
            z11 = null;
        }
        TextView empty = z11.f53081x;
        C4448t.e(empty, "empty");
        empty.setVisibility(it.isEmpty() ? 0 : 8);
        O o11 = newsListActivity.newsListAdapter;
        if (o11 == null) {
            C4448t.w("newsListAdapter");
        } else {
            o10 = o11;
        }
        ArrayList arrayList = new ArrayList(C4423q.v(it, 10));
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            arrayList.add(new jp.tokyodisneyresort.portalapp.ui.news.a.NormalNewsEntry((NewsRealmObject) it2.next()));
        }
        o10.n(arrayList);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J4(NewsListActivity newsListActivity, RequestStatus it) {
        C4448t.f(it, "it");
        if (it.d() != t.REQUESTING) {
            Z z10 = newsListActivity.binding;
            if (z10 == null) {
                C4448t.w("binding");
                z10 = null;
            }
            z10.f53083z.setRefreshing(false);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n K4(NewsListActivity newsListActivity) {
        Object serializableExtra;
        Intent intent = newsListActivity.getIntent();
        C4448t.e(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            serializableExtra = intent.getSerializableExtra("key_transition_type", n.class);
        } else {
            Object serializableExtra2 = intent.getSerializableExtra("key_transition_type");
            if (!(serializableExtra2 instanceof n)) {
                serializableExtra2 = null;
            }
            serializableExtra = (n) serializableExtra2;
        }
        return (n) serializableExtra;
    }

    public final d D4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final C5596t3 E4() {
        C5596t3 c5596t3 = this.sharedActionCreator;
        if (c5596t3 != null) {
            return c5596t3;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final NewsListScreenStore F4() {
        NewsListScreenStore newsListScreenStore = this.sharedStore;
        if (newsListScreenStore != null) {
            return newsListScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        Z z10 = this.binding;
        if (z10 == null) {
            C4448t.w("binding");
            z10 = null;
        }
        ConstraintLayout container = z10.f53080w;
        C4448t.e(container, "container");
        return container;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        n nVarG4 = G4();
        if (nVarG4 != null) {
            nVarG4.a(this);
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        Z zD = Z.D(getLayoutInflater());
        this.binding = zD;
        if (zD == null) {
            C4448t.w("binding");
            zD = null;
        }
        setContentView(zD.o());
        Z z10 = this.binding;
        if (z10 == null) {
            C4448t.w("binding");
            z10 = null;
        }
        OlcToolbar toolbar = z10.f53079A;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new a());
        O o10 = new O(this);
        o10.o(new Ka.l() { // from class: x9.I
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NewsListActivity.H4(this.f60471a, (a) obj);
            }
        });
        this.newsListAdapter = o10;
        Z z11 = this.binding;
        if (z11 == null) {
            C4448t.w("binding");
            z11 = null;
        }
        RecyclerView recyclerView = z11.f53082y;
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        O o11 = this.newsListAdapter;
        if (o11 == null) {
            C4448t.w("newsListAdapter");
            o11 = null;
        }
        recyclerView.setAdapter(o11);
        Z z12 = this.binding;
        if (z12 == null) {
            C4448t.w("binding");
            z12 = null;
        }
        z12.f53083z.setOnRefreshListener(this);
        A0.z(F4().C(), this, new Ka.l() { // from class: x9.J
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NewsListActivity.I4(this.f60472a, (List) obj);
            }
        });
        A0.z(F4().f(), this, new Ka.l() { // from class: x9.K
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NewsListActivity.J4(this.f60473a, (RequestStatus) obj);
            }
        });
        d.c(D4(), new ActionCreate[]{E4().b()}, null, null, 6, null);
        g.f51057a.T0(true);
        U.x1(W2(), "Notice_List", null, 2, null);
        C4877d.f51552a.k(this, EnumC4875b.USER_NEWS_LIST);
        n nVarG4 = G4();
        if (nVarG4 != null) {
            nVarG4.c(this);
        }
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
    public void onRefresh() {
        d.c(D4(), new ActionCreate[]{E4().b()}, null, null, 6, null);
    }

    @Override // H8.p0, androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStart() {
        super.onStart();
        w4();
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStop() {
        super.onStop();
        y4();
    }
}
