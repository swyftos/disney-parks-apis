package jp.tokyodisneyresort.portalapp.ui.news;

import I8.q0;
import Ka.l;
import U7.C1960z0;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import androidx.lifecycle.u;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.MessageListScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.news.MessageListActivity;
import jp.tokyodisneyresort.portalapp.ui.news.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.InterfaceC1341n;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p066w8.d;
import p066w8.s;
import p070x8.L1;
import p075y9.K;
import p079za.G;
import p079za.InterfaceC1967g;
import x7.Q;

/* JADX INFO: compiled from: MessageListActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 *2\u00020\u00012\u00020\u0002:\u0001+B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u0004R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006,"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/news/MessageListActivity;", "LI8/q0;", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;", "<init>", "()V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "F4", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onRefresh", "Lx7/Q;", "F", "Lx7/Q;", "binding", "Ljp/tokyodisneyresort/portalapp/flux/stores/MessageListScreenStore;", "G", "Ljp/tokyodisneyresort/portalapp/flux/stores/MessageListScreenStore;", "H4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/MessageListScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/MessageListScreenStore;)V", "store", "Lw8/d;", "H", "Lw8/d;", "G4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Lx8/L1;", "I", "Lx8/L1;", "E4", "()Lx8/L1;", "setActionCreator", "(Lx8/L1;)V", "actionCreator", "J", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class MessageListActivity extends q0 implements SwipeRefreshLayout.j {

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private Q binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @o7.a
    public MessageListScreenStore store;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @o7.a
    public d dispatcher;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @o7.a
    public L1 actionCreator;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.news.MessageListActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MessageListActivity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/news/MessageListActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "a", "(Landroid/content/Context;)Landroid/content/Intent;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context) {
            C1346t.f(context, "context");
            return new Intent(context, (Class<?>) MessageListActivity.class);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MessageListActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: MessageListActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class c implements u, InterfaceC1341n {
        private final /* synthetic */ l a;

        c(l function) {
            C1346t.f(function, "function");
            this.a = function;
        }

        @Override // p032kotlin.jvm.internal.InterfaceC1341n
        public final InterfaceC1967g<?> a() {
            return this.a;
        }

        public final /* synthetic */ void b(Object obj) {
            this.a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof u) && (obj instanceof InterfaceC1341n)) {
                return C1346t.a(a(), ((InterfaceC1341n) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G I4(MessageListActivity messageListActivity, a it) {
        C1346t.f(it, "it");
        messageListActivity.startActivity(MessageDetailActivity.INSTANCE.a(messageListActivity, it.getId()));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J4(MessageListActivity messageListActivity, K k, List list) {
        Q q = messageListActivity.binding;
        if (q == null) {
            C1346t.w("binding");
            q = null;
        }
        q.x.setVisibility((list == null || list.isEmpty()) ? 0 : 8);
        k.n(list);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K4(MessageListActivity messageListActivity, RequestStatus it) {
        C1346t.f(it, "it");
        if (it.d() != s.REQUESTING) {
            Q q = messageListActivity.binding;
            if (q == null) {
                C1346t.w("binding");
                q = null;
            }
            q.z.setRefreshing(false);
        }
        return G.a;
    }

    public final L1 E4() {
        L1 l1 = this.actionCreator;
        if (l1 != null) {
            return l1;
        }
        C1346t.w("actionCreator");
        return null;
    }

    @Override // I8.q0
    /* JADX INFO: renamed from: F4, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout V2() {
        Q q = this.binding;
        if (q == null) {
            C1346t.w("binding");
            q = null;
        }
        ConstraintLayout container = q.w;
        C1346t.e(container, "container");
        return container;
    }

    public final d G4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final MessageListScreenStore H4() {
        MessageListScreenStore messageListScreenStore = this.store;
        if (messageListScreenStore != null) {
            return messageListScreenStore;
        }
        C1346t.w("store");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        Q qG = f.g(this, R.layout.activity_message_list);
        this.binding = qG;
        Q q = null;
        if (qG == null) {
            C1346t.w("binding");
            qG = null;
        }
        OlcToolbar toolbar = qG.A;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        final K k = new K(this);
        k.o(new l() { // from class: y9.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MessageListActivity.I4(this.a, (a) obj);
            }
        });
        Q q2 = this.binding;
        if (q2 == null) {
            C1346t.w("binding");
            q2 = null;
        }
        q2.y.setAdapter(k);
        Q q3 = this.binding;
        if (q3 == null) {
            C1346t.w("binding");
        } else {
            q = q3;
        }
        q.z.setOnRefreshListener(this);
        H4().C().i(this, new c(new l() { // from class: y9.u
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MessageListActivity.J4(this.a, k, (List) obj);
            }
        }));
        C1960z0.z(H4().f(), this, new l() { // from class: y9.v
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MessageListActivity.K4(this.a, (RequestStatus) obj);
            }
        });
        ArrayList arrayList = new ArrayList();
        arrayList.add(E4().c());
        d dVarG4 = G4();
        ActionCreate[] actionCreateArr = (ActionCreate[]) arrayList.toArray(new ActionCreate[0]);
        d.c(dVarG4, (ActionCreate[]) Arrays.copyOf(actionCreateArr, actionCreateArr.length), null, null, 6, null);
        X2().w1("Salesforce_Notice_List");
        w7.d.a.k(this, w7.b.H0);
    }

    public void onRefresh() {
        d.c(G4(), new ActionCreate[]{E4().c()}, null, null, 6, null);
    }
}
