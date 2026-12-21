package jp.tokyodisneyresort.portalapp.ui.news;

import H8.p0;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import androidx.p013lifecycle.u;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.flux.stores.MessageListScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.news.MessageListActivity;
import jp.tokyodisneyresort.portalapp.ui.news.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.InterfaceC4443n;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p246sa.n;
import p256t7.Q;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.d;
import p283v8.t;
import p296w8.W1;
import p310x9.O;
import p311xa.A0;
import p337za.G;
import p337za.InterfaceC5828g;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: MessageListActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 12\u00020\u00012\u00020\u0002:\u00012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u0004R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001d\u00100\u001a\u0004\u0018\u00010+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00063"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/news/MessageListActivity;", "LH8/p0;", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;", "<init>", "()V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "E4", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onRefresh", "finish", "Lt7/Q;", "E", "Lt7/Q;", "binding", "Ljp/tokyodisneyresort/portalapp/flux/stores/MessageListScreenStore;", "F", "Ljp/tokyodisneyresort/portalapp/flux/stores/MessageListScreenStore;", "G4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/MessageListScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/MessageListScreenStore;)V", "store", "Lv8/d;", "G", "Lv8/d;", "F4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Lw8/W1;", "H", "Lw8/W1;", "D4", "()Lw8/W1;", "setActionCreator", "(Lw8/W1;)V", "actionCreator", "Lsa/n;", "I", "Lza/k;", "H4", "()Lsa/n;", "transitionType", "J", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MessageListActivity extends p0 implements SwipeRefreshLayout.j {

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private Q binding;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public MessageListScreenStore store;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public d dispatcher;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public W1 actionCreator;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: x9.x
        @Override // Ka.a
        public final Object invoke() {
            return MessageListActivity.L4(this.f60516a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.news.MessageListActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MessageListActivity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/news/MessageListActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "a", "(Landroid/content/Context;)Landroid/content/Intent;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Intent a(Context context) {
            C4448t.f(context, "context");
            Intent intent = new Intent(context, (Class<?>) MessageListActivity.class);
            intent.putExtra("key_transition_type", n.e.f51692b);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MessageListActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: MessageListActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class c implements u, InterfaceC4443n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Ka.l f45366a;

        c(Ka.l function) {
            C4448t.f(function, "function");
            this.f45366a = function;
        }

        @Override // p144kotlin.jvm.internal.InterfaceC4443n
        public final InterfaceC5828g<?> a() {
            return this.f45366a;
        }

        @Override // androidx.p013lifecycle.u
        public final /* synthetic */ void b(Object obj) {
            this.f45366a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof u) && (obj instanceof InterfaceC4443n)) {
                return C4448t.a(a(), ((InterfaceC4443n) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    private final n H4() {
        return (n) this.transitionType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I4(MessageListActivity messageListActivity, a it) {
        C4448t.f(it, "it");
        messageListActivity.startActivity(MessageDetailActivity.INSTANCE.a(messageListActivity, it.getId()));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J4(MessageListActivity messageListActivity, O o10, List list) {
        Q q10 = messageListActivity.binding;
        if (q10 == null) {
            C4448t.w("binding");
            q10 = null;
        }
        q10.f52712x.setVisibility((list == null || list.isEmpty()) ? 0 : 8);
        o10.n(list);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K4(MessageListActivity messageListActivity, RequestStatus it) {
        C4448t.f(it, "it");
        if (it.d() != t.REQUESTING) {
            Q q10 = messageListActivity.binding;
            if (q10 == null) {
                C4448t.w("binding");
                q10 = null;
            }
            q10.f52714z.setRefreshing(false);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n L4(MessageListActivity messageListActivity) {
        Object serializableExtra;
        Intent intent = messageListActivity.getIntent();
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

    public final W1 D4() {
        W1 w10 = this.actionCreator;
        if (w10 != null) {
            return w10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    @Override // H8.p0
    /* JADX INFO: renamed from: E4, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout U2() {
        Q q10 = this.binding;
        if (q10 == null) {
            C4448t.w("binding");
            q10 = null;
        }
        ConstraintLayout container = q10.f52711w;
        C4448t.e(container, "container");
        return container;
    }

    public final d F4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final MessageListScreenStore G4() {
        MessageListScreenStore messageListScreenStore = this.store;
        if (messageListScreenStore != null) {
            return messageListScreenStore;
        }
        C4448t.w("store");
        return null;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        n nVarH4 = H4();
        if (nVarH4 != null) {
            nVarH4.a(this);
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        Q q10 = (Q) f.g(this, R$layout.activity_message_list);
        this.binding = q10;
        if (q10 == null) {
            C4448t.w("binding");
            q10 = null;
        }
        OlcToolbar toolbar = q10.f52710A;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        final O o10 = new O(this);
        o10.o(new Ka.l() { // from class: x9.u
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MessageListActivity.I4(this.f60512a, (a) obj);
            }
        });
        Q q11 = this.binding;
        if (q11 == null) {
            C4448t.w("binding");
            q11 = null;
        }
        q11.f52713y.setAdapter(o10);
        Q q12 = this.binding;
        if (q12 == null) {
            C4448t.w("binding");
            q12 = null;
        }
        q12.f52714z.setOnRefreshListener(this);
        G4().C().i(this, new c(new Ka.l() { // from class: x9.v
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MessageListActivity.J4(this.f60513a, o10, (List) obj);
            }
        }));
        A0.z(G4().f(), this, new Ka.l() { // from class: x9.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MessageListActivity.K4(this.f60515a, (RequestStatus) obj);
            }
        });
        ArrayList arrayList = new ArrayList();
        arrayList.add(D4().c());
        d dVarF4 = F4();
        ActionCreate[] actionCreateArr = (ActionCreate[]) arrayList.toArray(new ActionCreate[0]);
        d.c(dVarF4, (ActionCreate[]) Arrays.copyOf(actionCreateArr, actionCreateArr.length), null, null, 6, null);
        U.x1(W2(), "Salesforce_Notice_List", null, 2, null);
        C4877d.f51552a.k(this, EnumC4875b.USER_MESSAGE_LIST);
        n nVarH4 = H4();
        if (nVarH4 != null) {
            nVarH4.c(this);
        }
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
    public void onRefresh() {
        d.c(F4(), new ActionCreate[]{D4().c()}, null, null, 6, null);
    }
}
