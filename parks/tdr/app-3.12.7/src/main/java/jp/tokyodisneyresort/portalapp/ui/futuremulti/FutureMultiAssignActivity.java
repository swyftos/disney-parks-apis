package jp.tokyodisneyresort.portalapp.ui.futuremulti;

import A8.b;
import H8.p0;
import K8.Z;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import io.realm.W;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableGroup;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember;
import jp.tokyodisneyresort.portalapp.flux.stores.FutureMultiAssignScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.futuremulti.FutureMultiAssignActivity;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.E;
import p283v8.ActionCreate;
import p296w8.K0;
import p311xa.A0;
import p311xa.C5733n;
import p311xa.C5737p;
import p311xa.C5742s;
import p311xa.s1;
import p337za.G;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: FutureMultiAssignActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 62\u00020\u00012\u00020\u0002:\u00017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0004R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00068"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/futuremulti/FutureMultiAssignActivity;", "LH8/p0;", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;", "<init>", "()V", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "onRefresh", "Lt7/E;", "E", "Lt7/E;", "binding", "Ljava/util/Date;", "F", "Lza/k;", "L4", "()Ljava/util/Date;", "issueDate", "Ljp/tokyodisneyresort/portalapp/ui/futuremulti/a;", "G", "Ljp/tokyodisneyresort/portalapp/ui/futuremulti/a;", "assignableMemberListAdapter", "Lw8/K0;", "H", "Lw8/K0;", "J4", "()Lw8/K0;", "setActionCreator", "(Lw8/K0;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/FutureMultiAssignScreenStore;", "I", "Ljp/tokyodisneyresort/portalapp/flux/stores/FutureMultiAssignScreenStore;", "M4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FutureMultiAssignScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FutureMultiAssignScreenStore;)V", "sharedStore", "Lv8/d;", "J", "Lv8/d;", "K4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "V", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FutureMultiAssignActivity extends p0 implements SwipeRefreshLayout.j {

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private E binding;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private final k issueDate = l.a(new Ka.a() { // from class: i9.d
        @Override // Ka.a
        public final Object invoke() {
            return FutureMultiAssignActivity.N4(this.f34447a);
        }
    });

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private a assignableMemberListAdapter;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public K0 actionCreator;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public FutureMultiAssignScreenStore sharedStore;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.futuremulti.FutureMultiAssignActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FutureMultiAssignActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/futuremulti/FutureMultiAssignActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/util/Date;", "date", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/util/Date;)Landroid/content/Intent;", "", "KEY_TARGET_DATE", "Ljava/lang/String;", "TAG_PULL_REFRESH", "KEY_ASSIGN_TICKET_NO", "KEY_ASSIGNED_FLAG", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Intent a(Context context, Date date) {
            C4448t.f(context, "context");
            C4448t.f(date, "date");
            Intent intent = new Intent(context, (Class<?>) FutureMultiAssignActivity.class);
            intent.putExtra("key_target_date", date);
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
            FutureMultiAssignActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f44258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FutureMultiAssignActivity f44259b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f44260a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f44261b;

            public a(View view, c cVar) {
                this.f44260a = view;
                this.f44261b = cVar;
            }

            public final void a(Long l10) {
                this.f44260a.setOnClickListener(this.f44261b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public c(View view, FutureMultiAssignActivity futureMultiAssignActivity) {
            this.f44258a = view;
            this.f44259b = futureMultiAssignActivity;
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0085  */
        /* JADX WARN: Code duplicated, block: B:24:0x0087  */
        /* JADX WARN: Code duplicated, block: B:26:0x008d  */
        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            FutureMultiAssignUser futureMultiAssignUserHn;
            String strKn;
            String strC = null;
            this.f44258a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f44258a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f44258a, this)));
            FutureMultiAssignResponse futureMultiAssignResponseE = this.f44259b.M4().E().e();
            if (futureMultiAssignResponseE != null) {
                jp.tokyodisneyresort.portalapp.ui.futuremulti.a aVar = this.f44259b.assignableMemberListAdapter;
                if (aVar == null) {
                    C4448t.w("assignableMemberListAdapter");
                    aVar = null;
                }
                jp.tokyodisneyresort.portalapp.ui.futuremulti.a.FutureMultiAssignableMemberData cVarK = aVar.getSelectedMember();
                if (futureMultiAssignResponseE.Fn() == null) {
                    futureMultiAssignUserHn = futureMultiAssignResponseE.Hn();
                    if (futureMultiAssignUserHn != null) {
                        strKn = futureMultiAssignUserHn.Kn();
                    } else {
                        strKn = null;
                    }
                } else {
                    FutureMultiAssignUser futureMultiAssignUserHn2 = futureMultiAssignResponseE.Hn();
                    String strKn2 = futureMultiAssignUserHn2 != null ? futureMultiAssignUserHn2.Kn() : null;
                    FutureMultiAssignedMember futureMultiAssignedMemberFn = futureMultiAssignResponseE.Fn();
                    if (C4448t.a(strKn2, futureMultiAssignedMemberFn != null ? futureMultiAssignedMemberFn.Kn() : null)) {
                        futureMultiAssignUserHn = futureMultiAssignResponseE.Hn();
                        if (futureMultiAssignUserHn != null) {
                            strKn = futureMultiAssignUserHn.Kn();
                        } else {
                            strKn = null;
                        }
                    } else {
                        FutureMultiAssignedMember futureMultiAssignedMemberFn2 = futureMultiAssignResponseE.Fn();
                        if (futureMultiAssignedMemberFn2 != null) {
                            strKn = futureMultiAssignedMemberFn2.Kn();
                        } else {
                            strKn = null;
                        }
                    }
                }
                if (C4448t.a(cVarK != null ? cVarK.getUserUuid() : null, strKn)) {
                    this.f44259b.getOnBackPressedDispatcher().l();
                    return;
                }
                String strC2 = cVarK != null ? cVarK.getUserUuid() : null;
                FutureMultiAssignUser futureMultiAssignUserHn3 = futureMultiAssignResponseE.Hn();
                if (!C4448t.a(strC2, futureMultiAssignUserHn3 != null ? futureMultiAssignUserHn3.Kn() : null) && cVarK != null) {
                    strC = cVarK.getUserUuid();
                }
                p283v8.d.c(this.f44259b.K4(), new ActionCreate[]{this.f44259b.J4().c(futureMultiAssignResponseE.zh(), strC)}, null, null, 6, null);
            }
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(((FutureMultiAssignableMember) t10).In(), ((FutureMultiAssignableMember) t11).In());
        }
    }

    private final Date L4() {
        return (Date) this.issueDate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Date N4(FutureMultiAssignActivity futureMultiAssignActivity) {
        Serializable serializableExtra = futureMultiAssignActivity.getIntent().getSerializableExtra("key_target_date");
        C4448t.d(serializableExtra, "null cannot be cast to non-null type java.util.Date");
        return (Date) serializableExtra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O4(FutureMultiAssignActivity futureMultiAssignActivity, FutureMultiAssignResponse it) {
        C4448t.f(it, "it");
        a aVar = futureMultiAssignActivity.assignableMemberListAdapter;
        if (aVar == null) {
            C4448t.w("assignableMemberListAdapter");
            aVar = null;
        }
        a.FutureMultiAssignableMemberData cVarK = aVar.getSelectedMember();
        String strC = cVarK != null ? cVarK.getUserUuid() : null;
        FutureMultiAssignUser futureMultiAssignUserHn = it.Hn();
        boolean z10 = !C4448t.a(strC, futureMultiAssignUserHn != null ? futureMultiAssignUserHn.Kn() : null);
        Intent intent = new Intent();
        intent.putExtra("key_assign_ticket_no", it.zh());
        intent.putExtra("key_assigned_flag", z10);
        futureMultiAssignActivity.setResult(-1, intent);
        futureMultiAssignActivity.W2().w0(z10);
        futureMultiAssignActivity.getOnBackPressedDispatcher().l();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P4(final FutureMultiAssignActivity futureMultiAssignActivity, final A8.b it) {
        C4448t.f(it, "it");
        E e10 = futureMultiAssignActivity.binding;
        if (e10 == null) {
            C4448t.w("binding");
            e10 = null;
        }
        e10.f52037z.setRefreshing(false);
        if (C5742s.M(it.getError()) || C5742s.K(it.getError()) || C5742s.L(it.getError()) || C5742s.o(it.getError()) || C5742s.p(it.getError()) || C5742s.q(it.getError())) {
            if (C4448t.a(it.getErrorTag(), "tag_pull_refresh")) {
                M.E(C5742s.h(it.getError(), futureMultiAssignActivity, false, null, 6, null), null, 2, null);
            } else {
                Z.INSTANCE.d(C5742s.h(it.getError(), futureMultiAssignActivity, false, null, 6, null)).L(futureMultiAssignActivity.getSupportFragmentManager(), "OlcBlurDialogFragment");
            }
        } else if (C5742s.r(it.getError())) {
            Ka.a aVar = new Ka.a() { // from class: i9.e
                @Override // Ka.a
                public final Object invoke() {
                    return FutureMultiAssignActivity.Q4(this.f34448a, it);
                }
            };
            if (C4448t.a(it.getErrorTag(), "tag_pull_refresh")) {
                String string = futureMultiAssignActivity.getString(R$string.label_error_server_authentication);
                C4448t.e(string, "getString(...)");
                M.z(futureMultiAssignActivity, string, new Ka.a() { // from class: i9.f
                    @Override // Ka.a
                    public final Object invoke() {
                        return FutureMultiAssignActivity.R4();
                    }
                }, aVar);
            } else {
                String string2 = futureMultiAssignActivity.getString(R$string.label_snack_bar_title_error);
                C4448t.e(string2, "getString(...)");
                M.O(futureMultiAssignActivity, string2, C5742s.h(it.getError(), futureMultiAssignActivity, false, null, 6, null), aVar, new Ka.a() { // from class: i9.g
                    @Override // Ka.a
                    public final Object invoke() {
                        return FutureMultiAssignActivity.S4();
                    }
                }, false, 32, null);
            }
        } else {
            M.s(futureMultiAssignActivity, it.getError(), new Ka.a() { // from class: i9.i
                @Override // Ka.a
                public final Object invoke() {
                    return FutureMultiAssignActivity.U4();
                }
            }, new Ka.a() { // from class: i9.h
                @Override // Ka.a
                public final Object invoke() {
                    return FutureMultiAssignActivity.T4(this.f34450a, it);
                }
            }, N.DIALOG, null, false, 96, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q4(FutureMultiAssignActivity futureMultiAssignActivity, A8.b bVar) {
        p283v8.d dVarK4 = futureMultiAssignActivity.K4();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarK4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R4() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S4() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T4(FutureMultiAssignActivity futureMultiAssignActivity, A8.b bVar) {
        p283v8.d dVarK4 = futureMultiAssignActivity.K4();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarK4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U4() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G V4(FutureMultiAssignActivity futureMultiAssignActivity, FutureMultiAssignResponse response) {
        a.FutureMultiAssignableMemberData cVar;
        FutureMultiAssignActivity futureMultiAssignActivity2;
        FutureMultiAssignableGroup next;
        W<FutureMultiAssignableMember> wGn;
        C4448t.f(response, "response");
        E e10 = futureMultiAssignActivity.binding;
        a aVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (e10 == null) {
            C4448t.w("binding");
            e10 = null;
        }
        e10.f52037z.setRefreshing(false);
        ArrayList arrayList = new ArrayList();
        String string = futureMultiAssignActivity.getString(R$string.label_future_multi_assign_member_assigned_header_title);
        C4448t.e(string, "getString(...)");
        arrayList.add(new a.FutureMultiAssignHeaderData(string, objArr2 == true ? 1 : 0, 2, objArr == true ? 1 : 0));
        if (response.Fn() == null) {
            FutureMultiAssignUser futureMultiAssignUserHn = response.Hn();
            if (futureMultiAssignUserHn == null) {
                return G.f62060a;
            }
            String strKn = futureMultiAssignUserHn.Kn();
            cVar = new a.FutureMultiAssignableMemberData(strKn == null ? "" : strKn, futureMultiAssignUserHn.Fn(), C5733n.n(futureMultiAssignActivity, futureMultiAssignUserHn.In(), futureMultiAssignUserHn.Hn(), false, false, 12, null), true, true);
            futureMultiAssignActivity2 = futureMultiAssignActivity;
        } else {
            FutureMultiAssignedMember futureMultiAssignedMemberFn = response.Fn();
            if (futureMultiAssignedMemberFn == null) {
                return G.f62060a;
            }
            String strKn2 = futureMultiAssignedMemberFn.Kn();
            String str = strKn2 == null ? "" : strKn2;
            String strFn = futureMultiAssignedMemberFn.Fn();
            String strIn = futureMultiAssignedMemberFn.In();
            String strHn = futureMultiAssignedMemberFn.Hn();
            futureMultiAssignActivity2 = futureMultiAssignActivity;
            cVar = new a.FutureMultiAssignableMemberData(str, strFn, C5733n.n(futureMultiAssignActivity2, strIn, strHn, false, false, 12, null), true, false, 16, null);
        }
        arrayList.add(cVar);
        a aVar2 = futureMultiAssignActivity2.assignableMemberListAdapter;
        if (aVar2 == null) {
            C4448t.w("assignableMemberListAdapter");
            aVar2 = null;
        }
        aVar2.m(cVar);
        Iterator<FutureMultiAssignableGroup> it = response.Gn().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C5737p.l(next.Fn(), futureMultiAssignActivity2.L4()));
        FutureMultiAssignableGroup futureMultiAssignableGroup = next;
        FutureMultiAssignUser futureMultiAssignUserHn2 = response.Hn();
        FutureMultiAssignUser futureMultiAssignUser = futureMultiAssignUserHn2 == null ? new FutureMultiAssignUser(null, null, null, null, null, null, 63, null) : futureMultiAssignUserHn2;
        ArrayList arrayList2 = new ArrayList();
        if (response.Fn() != null) {
            String strKn3 = futureMultiAssignUser.Kn();
            arrayList2.add(new a.FutureMultiAssignableMemberData(strKn3 == null ? "" : strKn3, futureMultiAssignUser.Fn(), C5733n.n(futureMultiAssignActivity2, futureMultiAssignUser.In(), futureMultiAssignUser.Hn(), false, false, 12, null), false, true));
        }
        if (futureMultiAssignableGroup != null && (wGn = futureMultiAssignableGroup.Gn()) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (FutureMultiAssignableMember futureMultiAssignableMember : wGn) {
                if (!C4448t.a(futureMultiAssignableMember.Ln(), futureMultiAssignUser.Kn())) {
                    arrayList3.add(futureMultiAssignableMember);
                }
            }
            List<FutureMultiAssignableMember> listT0 = C4423q.T0(arrayList3, new d());
            if (listT0 != null) {
                for (FutureMultiAssignableMember futureMultiAssignableMember2 : listT0) {
                    String strLn = futureMultiAssignableMember2.Ln();
                    arrayList2.add(new a.FutureMultiAssignableMemberData(strLn == null ? "" : strLn, futureMultiAssignableMember2.Fn(), C5733n.n(futureMultiAssignActivity, futureMultiAssignableMember2.Jn(), futureMultiAssignableMember2.Hn(), false, false, 12, null), false, false, 16, null));
                }
            }
        }
        Date date = new Date();
        boolean zIsEmpty = arrayList2.isEmpty();
        String string2 = (zIsEmpty && C5737p.l(futureMultiAssignActivity.L4(), date)) ? futureMultiAssignActivity.getString(R$string.label_future_multi_assign_no_assignable_members_match_issue_date) : zIsEmpty ? futureMultiAssignActivity.getString(R$string.label_future_multi_assign_no_assignable_members_unmatch_issue_date) : null;
        String string3 = futureMultiAssignActivity.getString(R$string.label_future_multi_assign_member_assignable_header_title);
        C4448t.e(string3, "getString(...)");
        arrayList.add(new a.FutureMultiAssignHeaderData(string3, string2));
        if (!zIsEmpty) {
            arrayList.addAll(arrayList2);
        }
        a aVar3 = futureMultiAssignActivity.assignableMemberListAdapter;
        if (aVar3 == null) {
            C4448t.w("assignableMemberListAdapter");
        } else {
            aVar = aVar3;
        }
        aVar.l(C4423q.c1(arrayList));
        return G.f62060a;
    }

    public final K0 J4() {
        K0 k10 = this.actionCreator;
        if (k10 != null) {
            return k10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.d K4() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final FutureMultiAssignScreenStore M4() {
        FutureMultiAssignScreenStore futureMultiAssignScreenStore = this.sharedStore;
        if (futureMultiAssignScreenStore != null) {
            return futureMultiAssignScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        E e10 = this.binding;
        if (e10 == null) {
            C4448t.w("binding");
            e10 = null;
        }
        ConstraintLayout container = e10.f52035x;
        C4448t.e(container, "container");
        return container;
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        E e10 = (E) f.g(this, R$layout.activity_future_multi_assign);
        this.binding = e10;
        if (e10 == null) {
            C4448t.w("binding");
            e10 = null;
        }
        OlcToolbar toolbar = e10.f52033A;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        this.assignableMemberListAdapter = new a(this);
        E e11 = this.binding;
        if (e11 == null) {
            C4448t.w("binding");
            e11 = null;
        }
        RecyclerView recyclerView = e11.f52036y;
        a aVar = this.assignableMemberListAdapter;
        if (aVar == null) {
            C4448t.w("assignableMemberListAdapter");
            aVar = null;
        }
        recyclerView.setAdapter(aVar);
        E e12 = this.binding;
        if (e12 == null) {
            C4448t.w("binding");
            e12 = null;
        }
        e12.f52037z.setOnRefreshListener(this);
        E e13 = this.binding;
        if (e13 == null) {
            C4448t.w("binding");
            e13 = null;
        }
        Button confirmButton = e13.f52034w;
        C4448t.e(confirmButton, "confirmButton");
        confirmButton.setOnClickListener(new c(confirmButton, this));
        A0.z(M4().E(), this, new Ka.l() { // from class: i9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FutureMultiAssignActivity.V4(this.f34444a, (FutureMultiAssignResponse) obj);
            }
        });
        A0.z(M4().F(), this, new Ka.l() { // from class: i9.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FutureMultiAssignActivity.O4(this.f34445a, (FutureMultiAssignResponse) obj);
            }
        });
        A0.z(M4().a(), this, new Ka.l() { // from class: i9.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FutureMultiAssignActivity.P4(this.f34446a, (b) obj);
            }
        });
        U.x1(W2(), "FutureMultiExperience_AssignMember", null, 2, null);
        C4877d.f51552a.k(this, EnumC4875b.FASTPASS_ASSIGN_FUTURE_MULTI);
        p283v8.d.c(K4(), new ActionCreate[]{J4().b()}, null, null, 6, null);
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
    public void onRefresh() {
        FutureMultiAssignResponse futureMultiAssignResponseE = M4().E().e();
        if (futureMultiAssignResponseE != null) {
            p283v8.d.c(K4(), new ActionCreate[]{J4().d(futureMultiAssignResponseE.zh())}, null, "tag_pull_refresh", 2, null);
        }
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
