package jp.tokyodisneyresort.portalapp.ui.futuremulti;

import B8.b;
import I8.q0;
import L8.Y;
import U7.C1936n;
import U7.C1940p;
import U7.C1946s;
import U7.C1960z0;
import U7.q1;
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
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableGroup;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember;
import jp.tokyodisneyresort.portalapp.flux.stores.FutureMultiAssignScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.futuremulti.FutureMultiAssignActivity;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p070x8.G0;
import p079za.G;
import p079za.k;
import p079za.l;
import x7.E;

/* JADX INFO: compiled from: FutureMultiAssignActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 62\u00020\u00012\u00020\u0002:\u00017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0004R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00068"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/futuremulti/FutureMultiAssignActivity;", "LI8/q0;", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;", "<init>", "()V", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "onRefresh", "Lx7/E;", "F", "Lx7/E;", "binding", "Ljava/util/Date;", "G", "Lza/k;", "N4", "()Ljava/util/Date;", "issueDate", "Ljp/tokyodisneyresort/portalapp/ui/futuremulti/a;", "H", "Ljp/tokyodisneyresort/portalapp/ui/futuremulti/a;", "assignableMemberListAdapter", "Lx8/G0;", "I", "Lx8/G0;", "L4", "()Lx8/G0;", "setActionCreator", "(Lx8/G0;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/FutureMultiAssignScreenStore;", "J", "Ljp/tokyodisneyresort/portalapp/flux/stores/FutureMultiAssignScreenStore;", "O4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FutureMultiAssignScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FutureMultiAssignScreenStore;)V", "sharedStore", "Lw8/d;", "V", "Lw8/d;", "M4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "W", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class FutureMultiAssignActivity extends q0 implements SwipeRefreshLayout.j {

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private E binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final k issueDate = l.a(new Ka.a() { // from class: j9.d
        @Override // Ka.a
        public final Object invoke() {
            return FutureMultiAssignActivity.P4(this.a);
        }
    });

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private a assignableMemberListAdapter;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @o7.a
    public G0 actionCreator;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @o7.a
    public FutureMultiAssignScreenStore sharedStore;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.futuremulti.FutureMultiAssignActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FutureMultiAssignActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/futuremulti/FutureMultiAssignActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/util/Date;", "date", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/util/Date;)Landroid/content/Intent;", "", "KEY_TARGET_DATE", "Ljava/lang/String;", "TAG_PULL_REFRESH", "KEY_ASSIGN_TICKET_NO", "KEY_ASSIGNED_FLAG", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context, Date date) {
            C1346t.f(context, "context");
            C1346t.f(date, "date");
            Intent intent = new Intent(context, (Class<?>) FutureMultiAssignActivity.class);
            intent.putExtra("key_target_date", date);
            return intent;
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
            FutureMultiAssignActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ FutureMultiAssignActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ c b;

            public a(View view, c cVar) {
                this.a = view;
                this.b = cVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public c(View view, FutureMultiAssignActivity futureMultiAssignActivity) {
            this.a = view;
            this.b = futureMultiAssignActivity;
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0085  */
        /* JADX WARN: Code duplicated, block: B:24:0x0087  */
        /* JADX WARN: Code duplicated, block: B:26:0x008d  */
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FutureMultiAssignUser futureMultiAssignUserBn;
            String strEn;
            String userUuid = null;
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            FutureMultiAssignResponse futureMultiAssignResponse = (FutureMultiAssignResponse) this.b.O4().E().e();
            if (futureMultiAssignResponse != null) {
                jp.tokyodisneyresort.portalapp.ui.futuremulti.a aVar = this.b.assignableMemberListAdapter;
                if (aVar == null) {
                    C1346t.w("assignableMemberListAdapter");
                    aVar = null;
                }
                jp.tokyodisneyresort.portalapp.ui.futuremulti.a.FutureMultiAssignableMemberData selectedMember = aVar.getSelectedMember();
                if (futureMultiAssignResponse.Zm() == null) {
                    futureMultiAssignUserBn = futureMultiAssignResponse.bn();
                    if (futureMultiAssignUserBn != null) {
                        strEn = futureMultiAssignUserBn.en();
                    } else {
                        strEn = null;
                    }
                } else {
                    FutureMultiAssignUser futureMultiAssignUserBn2 = futureMultiAssignResponse.bn();
                    String strEn2 = futureMultiAssignUserBn2 != null ? futureMultiAssignUserBn2.en() : null;
                    FutureMultiAssignedMember futureMultiAssignedMemberZm = futureMultiAssignResponse.Zm();
                    if (C1346t.a(strEn2, futureMultiAssignedMemberZm != null ? futureMultiAssignedMemberZm.en() : null)) {
                        futureMultiAssignUserBn = futureMultiAssignResponse.bn();
                        if (futureMultiAssignUserBn != null) {
                            strEn = futureMultiAssignUserBn.en();
                        } else {
                            strEn = null;
                        }
                    } else {
                        FutureMultiAssignedMember futureMultiAssignedMemberZm2 = futureMultiAssignResponse.Zm();
                        if (futureMultiAssignedMemberZm2 != null) {
                            strEn = futureMultiAssignedMemberZm2.en();
                        } else {
                            strEn = null;
                        }
                    }
                }
                if (C1346t.a(selectedMember != null ? selectedMember.getUserUuid() : null, strEn)) {
                    this.b.getOnBackPressedDispatcher().l();
                    return;
                }
                String userUuid2 = selectedMember != null ? selectedMember.getUserUuid() : null;
                FutureMultiAssignUser futureMultiAssignUserBn3 = futureMultiAssignResponse.bn();
                if (!C1346t.a(userUuid2, futureMultiAssignUserBn3 != null ? futureMultiAssignUserBn3.en() : null) && selectedMember != null) {
                    userUuid = selectedMember.getUserUuid();
                }
                p066w8.d.c(this.b.M4(), new ActionCreate[]{this.b.L4().c(futureMultiAssignResponse.eh(), userUuid)}, null, null, 6, null);
            }
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(((FutureMultiAssignableMember) t).cn(), ((FutureMultiAssignableMember) t2).cn());
        }
    }

    private final Date N4() {
        return (Date) this.issueDate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Date P4(FutureMultiAssignActivity futureMultiAssignActivity) {
        Serializable serializableExtra = futureMultiAssignActivity.getIntent().getSerializableExtra("key_target_date");
        C1346t.d(serializableExtra, "null cannot be cast to non-null type java.util.Date");
        return (Date) serializableExtra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G Q4(FutureMultiAssignActivity futureMultiAssignActivity, FutureMultiAssignResponse it) {
        C1346t.f(it, "it");
        a aVar = futureMultiAssignActivity.assignableMemberListAdapter;
        if (aVar == null) {
            C1346t.w("assignableMemberListAdapter");
            aVar = null;
        }
        a.FutureMultiAssignableMemberData selectedMember = aVar.getSelectedMember();
        String userUuid = selectedMember != null ? selectedMember.getUserUuid() : null;
        FutureMultiAssignUser futureMultiAssignUserBn = it.bn();
        boolean z = !C1346t.a(userUuid, futureMultiAssignUserBn != null ? futureMultiAssignUserBn.en() : null);
        Intent intent = new Intent();
        intent.putExtra("key_assign_ticket_no", it.eh());
        intent.putExtra("key_assigned_flag", z);
        futureMultiAssignActivity.setResult(-1, intent);
        futureMultiAssignActivity.X2().w0(z);
        futureMultiAssignActivity.getOnBackPressedDispatcher().l();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G R4(final FutureMultiAssignActivity futureMultiAssignActivity, final B8.b it) {
        C1346t.f(it, "it");
        E e = futureMultiAssignActivity.binding;
        if (e == null) {
            C1346t.w("binding");
            e = null;
        }
        e.z.setRefreshing(false);
        if (C1946s.N(it.getError()) || C1946s.L(it.getError()) || C1946s.M(it.getError()) || C1946s.p(it.getError()) || C1946s.q(it.getError()) || C1946s.r(it.getError())) {
            if (C1346t.a(it.getErrorTag(), "tag_pull_refresh")) {
                K.E(C1946s.h(it.getError(), futureMultiAssignActivity, false, null, 6, null), null, 2, null);
            } else {
                Y.INSTANCE.d(C1946s.h(it.getError(), futureMultiAssignActivity, false, null, 6, null)).N(futureMultiAssignActivity.getSupportFragmentManager(), "OlcBlurDialogFragment");
            }
        } else if (C1946s.s(it.getError())) {
            Ka.a aVar = new Ka.a() { // from class: j9.e
                @Override // Ka.a
                public final Object invoke() {
                    return FutureMultiAssignActivity.S4(this.a, it);
                }
            };
            if (C1346t.a(it.getErrorTag(), "tag_pull_refresh")) {
                String string = futureMultiAssignActivity.getString(R.string.label_error_server_authentication);
                C1346t.e(string, "getString(...)");
                K.z(futureMultiAssignActivity, string, new Ka.a() { // from class: j9.f
                    @Override // Ka.a
                    public final Object invoke() {
                        return FutureMultiAssignActivity.T4();
                    }
                }, aVar);
            } else {
                String string2 = futureMultiAssignActivity.getString(R.string.label_snack_bar_title_error);
                C1346t.e(string2, "getString(...)");
                K.O(futureMultiAssignActivity, string2, C1946s.h(it.getError(), futureMultiAssignActivity, false, null, 6, null), aVar, new Ka.a() { // from class: j9.g
                    @Override // Ka.a
                    public final Object invoke() {
                        return FutureMultiAssignActivity.U4();
                    }
                }, false, 32, null);
            }
        } else {
            K.s(futureMultiAssignActivity, it.getError(), new Ka.a() { // from class: j9.i
                @Override // Ka.a
                public final Object invoke() {
                    return FutureMultiAssignActivity.W4();
                }
            }, new Ka.a() { // from class: j9.h
                @Override // Ka.a
                public final Object invoke() {
                    return FutureMultiAssignActivity.V4(this.a, it);
                }
            }, L.DIALOG, null, false, 96, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S4(FutureMultiAssignActivity futureMultiAssignActivity, B8.b bVar) {
        p066w8.d dVarM4 = futureMultiAssignActivity.M4();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarM4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T4() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U4() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V4(FutureMultiAssignActivity futureMultiAssignActivity, B8.b bVar) {
        p066w8.d dVarM4 = futureMultiAssignActivity.M4();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarM4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W4() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.content.Context, jp.tokyodisneyresort.portalapp.ui.futuremulti.FutureMultiAssignActivity] */
    /* JADX WARN: Type inference failed for: r24v0, types: [android.content.Context, jp.tokyodisneyresort.portalapp.ui.futuremulti.FutureMultiAssignActivity] */
    public static final G X4(FutureMultiAssignActivity futureMultiAssignActivity, FutureMultiAssignResponse response) {
        a.FutureMultiAssignableMemberData futureMultiAssignableMemberData;
        ?? r0;
        Object next;
        W wAn;
        C1346t.f(response, "response");
        E e = ((FutureMultiAssignActivity) futureMultiAssignActivity).binding;
        a aVar = null;
        boolean z = false;
        boolean z2 = false;
        if (e == null) {
            C1346t.w("binding");
            e = null;
        }
        e.z.setRefreshing(false);
        ArrayList arrayList = new ArrayList();
        String string = futureMultiAssignActivity.getString(R.string.label_future_multi_assign_member_assigned_header_title);
        C1346t.e(string, "getString(...)");
        arrayList.add(new a.FutureMultiAssignHeaderData(string, z2 ? 1 : 0, 2, z ? 1 : 0));
        if (response.Zm() == null) {
            FutureMultiAssignUser futureMultiAssignUserBn = response.bn();
            if (futureMultiAssignUserBn == null) {
                return G.a;
            }
            String strEn = futureMultiAssignUserBn.en();
            futureMultiAssignableMemberData = new a.FutureMultiAssignableMemberData(strEn == null ? "" : strEn, futureMultiAssignUserBn.Zm(), C1936n.o(futureMultiAssignActivity, futureMultiAssignUserBn.cn(), futureMultiAssignUserBn.bn(), false, false, 12, null), true, true);
            r0 = futureMultiAssignActivity;
        } else {
            FutureMultiAssignedMember futureMultiAssignedMemberZm = response.Zm();
            if (futureMultiAssignedMemberZm == null) {
                return G.a;
            }
            String strEn2 = futureMultiAssignedMemberZm.en();
            String str = strEn2 == null ? "" : strEn2;
            String strZm = futureMultiAssignedMemberZm.Zm();
            String strCn = futureMultiAssignedMemberZm.cn();
            String strBn = futureMultiAssignedMemberZm.bn();
            ?? r1 = futureMultiAssignActivity;
            futureMultiAssignableMemberData = new a.FutureMultiAssignableMemberData(str, strZm, C1936n.o(r1, strCn, strBn, false, false, 12, null), true, false, 16, null);
            r0 = r1;
        }
        arrayList.add(futureMultiAssignableMemberData);
        a aVar2 = ((FutureMultiAssignActivity) r0).assignableMemberListAdapter;
        if (aVar2 == null) {
            C1346t.w("assignableMemberListAdapter");
            aVar2 = null;
        }
        aVar2.m(futureMultiAssignableMemberData);
        Iterator it = response.an().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C1940p.l(((FutureMultiAssignableGroup) next).Zm(), r0.N4()));
        FutureMultiAssignableGroup futureMultiAssignableGroup = (FutureMultiAssignableGroup) next;
        FutureMultiAssignUser futureMultiAssignUserBn2 = response.bn();
        FutureMultiAssignUser futureMultiAssignUser = futureMultiAssignUserBn2 == null ? new FutureMultiAssignUser((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 63, (C1338k) null) : futureMultiAssignUserBn2;
        ArrayList arrayList2 = new ArrayList();
        if (response.Zm() != null) {
            String strEn3 = futureMultiAssignUser.en();
            arrayList2.add(new a.FutureMultiAssignableMemberData(strEn3 == null ? "" : strEn3, futureMultiAssignUser.Zm(), C1936n.o(r0, futureMultiAssignUser.cn(), futureMultiAssignUser.bn(), false, false, 12, null), false, true));
        }
        if (futureMultiAssignableGroup != null && (wAn = futureMultiAssignableGroup.an()) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : wAn) {
                if (!C1346t.a(((FutureMultiAssignableMember) obj).fn(), futureMultiAssignUser.en())) {
                    arrayList3.add(obj);
                }
            }
            List<FutureMultiAssignableMember> listT0 = C1321q.T0(arrayList3, new d());
            if (listT0 != null) {
                for (FutureMultiAssignableMember futureMultiAssignableMember : listT0) {
                    String strFn = futureMultiAssignableMember.fn();
                    arrayList2.add(new a.FutureMultiAssignableMemberData(strFn == null ? "" : strFn, futureMultiAssignableMember.Zm(), C1936n.o(futureMultiAssignActivity, futureMultiAssignableMember.dn(), futureMultiAssignableMember.bn(), false, false, 12, null), false, false, 16, null));
                }
            }
        }
        Date date = new Date();
        boolean zIsEmpty = arrayList2.isEmpty();
        String string2 = (zIsEmpty && C1940p.l(futureMultiAssignActivity.N4(), date)) ? futureMultiAssignActivity.getString(R.string.label_future_multi_assign_no_assignable_members_match_issue_date) : zIsEmpty ? futureMultiAssignActivity.getString(R.string.label_future_multi_assign_no_assignable_members_unmatch_issue_date) : null;
        String string3 = futureMultiAssignActivity.getString(R.string.label_future_multi_assign_member_assignable_header_title);
        C1346t.e(string3, "getString(...)");
        arrayList.add(new a.FutureMultiAssignHeaderData(string3, string2));
        if (!zIsEmpty) {
            arrayList.addAll(arrayList2);
        }
        a aVar3 = ((FutureMultiAssignActivity) futureMultiAssignActivity).assignableMemberListAdapter;
        if (aVar3 == null) {
            C1346t.w("assignableMemberListAdapter");
        } else {
            aVar = aVar3;
        }
        aVar.l(C1321q.c1(arrayList));
        return G.a;
    }

    public final G0 L4() {
        G0 g0 = this.actionCreator;
        if (g0 != null) {
            return g0;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final p066w8.d M4() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final FutureMultiAssignScreenStore O4() {
        FutureMultiAssignScreenStore futureMultiAssignScreenStore = this.sharedStore;
        if (futureMultiAssignScreenStore != null) {
            return futureMultiAssignScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        E e = this.binding;
        if (e == null) {
            C1346t.w("binding");
            e = null;
        }
        ConstraintLayout container = e.x;
        C1346t.e(container, "container");
        return container;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        E eG = f.g(this, R.layout.activity_future_multi_assign);
        this.binding = eG;
        E e = null;
        if (eG == null) {
            C1346t.w("binding");
            eG = null;
        }
        OlcToolbar toolbar = eG.A;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        this.assignableMemberListAdapter = new a(this);
        E e2 = this.binding;
        if (e2 == null) {
            C1346t.w("binding");
            e2 = null;
        }
        RecyclerView recyclerView = e2.y;
        a aVar = this.assignableMemberListAdapter;
        if (aVar == null) {
            C1346t.w("assignableMemberListAdapter");
            aVar = null;
        }
        recyclerView.setAdapter(aVar);
        E e3 = this.binding;
        if (e3 == null) {
            C1346t.w("binding");
            e3 = null;
        }
        e3.z.setOnRefreshListener(this);
        E e4 = this.binding;
        if (e4 == null) {
            C1346t.w("binding");
        } else {
            e = e4;
        }
        Button confirmButton = e.w;
        C1346t.e(confirmButton, "confirmButton");
        confirmButton.setOnClickListener(new c(confirmButton, this));
        C1960z0.z(O4().E(), this, new Ka.l() { // from class: j9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FutureMultiAssignActivity.X4(this.a, (FutureMultiAssignResponse) obj);
            }
        });
        C1960z0.z(O4().F(), this, new Ka.l() { // from class: j9.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FutureMultiAssignActivity.Q4(this.a, (FutureMultiAssignResponse) obj);
            }
        });
        C1960z0.z(O4().a(), this, new Ka.l() { // from class: j9.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FutureMultiAssignActivity.R4(this.a, (b) obj);
            }
        });
        X2().w1("FutureMultiExperience_AssignMember");
        w7.d.a.k(this, w7.b.c1);
        p066w8.d.c(M4(), new ActionCreate[]{L4().b()}, null, null, 6, null);
    }

    public void onRefresh() {
        FutureMultiAssignResponse futureMultiAssignResponse = (FutureMultiAssignResponse) O4().E().e();
        if (futureMultiAssignResponse != null) {
            p066w8.d.c(M4(), new ActionCreate[]{L4().d(futureMultiAssignResponse.eh())}, null, "tag_pull_refresh", 2, null);
        }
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
