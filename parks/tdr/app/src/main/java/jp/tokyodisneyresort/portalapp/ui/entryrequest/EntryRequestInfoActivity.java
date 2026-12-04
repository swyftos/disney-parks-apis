package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import I8.q0;
import L8.d0;
import R7.h;
import U7.C1960z0;
import W8.C0484f0;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.viewpager.widget.ViewPager;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestInfoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestInfoActivity;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p066w8.s;
import p066w8.u;
import p070x8.M;
import p079za.G;
import p079za.k;
import p079za.l;
import x7.q;

/* JADX INFO: compiled from: EntryRequestInfoActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 C2\u00020\u00012\u00020\u0002:\u0001DB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u001b\u0010/\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001d\u00104\u001a\u0004\u0018\u0001008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b2\u00103R\u001d\u00107\u001a\u0004\u0018\u0001008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010,\u001a\u0004\b6\u00103R\u001d\u0010:\u001a\u0004\u0018\u0001008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u0010,\u001a\u0004\b9\u00103R\u001d\u0010?\u001a\u0004\u0018\u00010;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010,\u001a\u0004\b=\u0010>R\u0016\u0010B\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010A¨\u0006E"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestInfoActivity;", "LI8/q0;", "LL8/d0;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "finish", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Lw8/d;", "F", "Lw8/d;", "O4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestInfoScreenStore;", "G", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestInfoScreenStore;", "Q4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestInfoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestInfoScreenStore;)V", "sharedStore", "Lx8/M;", "H", "Lx8/M;", "M4", "()Lx8/M;", "setActionCreator", "(Lx8/M;)V", "actionCreator", "Lx7/q;", "I", "Lx7/q;", "binding", "", "J", "Lza/k;", "R4", "()J", "showId", "", "V", "S4", "()Ljava/lang/String;", "stageId", "W", "N4", "areaId", "X", "P4", "entryGroupId", "Lta/n;", "Y", "T4", "()Lta/n;", "transitionType", "", "Z", "isSetTopMargin", "i0", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class EntryRequestInfoActivity extends q0 implements d0 {

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @o7.a
    public EntryRequestInfoScreenStore sharedStore;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @o7.a
    public M actionCreator;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private q binding;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final k showId = l.a(new Ka.a() { // from class: W8.U
        @Override // Ka.a
        public final Object invoke() {
            return Long.valueOf(EntryRequestInfoActivity.b5(this.a));
        }
    });

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final k stageId = l.a(new Ka.a() { // from class: W8.V
        @Override // Ka.a
        public final Object invoke() {
            return EntryRequestInfoActivity.c5(this.a);
        }
    });

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final k areaId = l.a(new Ka.a() { // from class: W8.W
        @Override // Ka.a
        public final Object invoke() {
            return EntryRequestInfoActivity.K4(this.a);
        }
    });

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final k entryGroupId = l.a(new Ka.a() { // from class: W8.X
        @Override // Ka.a
        public final Object invoke() {
            return EntryRequestInfoActivity.L4(this.a);
        }
    });

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: W8.Y
        @Override // Ka.a
        public final Object invoke() {
            return EntryRequestInfoActivity.d5(this.a);
        }
    });

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private boolean isSetTopMargin;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestInfoActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EntryRequestInfoActivity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestInfoActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LR7/h;", "winningEntryRequest", "Lta/n;", "transitionType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;LR7/h;Lta/n;)Landroid/content/Intent;", "", "KEY_SHOW_ID", "Ljava/lang/String;", "KEY_STAGE_ID", "KEY_AREA_ID", "KEY_ENTRY_GROUP_ID", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context, h winningEntryRequest, n transitionType) {
            C1346t.f(context, "context");
            C1346t.f(winningEntryRequest, "winningEntryRequest");
            C1346t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) EntryRequestInfoActivity.class);
            intent.putExtra("key_show_id", winningEntryRequest.l());
            intent.putExtra("key_stage_id", winningEntryRequest.n());
            intent.putExtra("key_area_id", winningEntryRequest.b());
            intent.putExtra("key_entry_group_id", winningEntryRequest.e());
            intent.putExtra("key_transition_type", transitionType);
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
            EntryRequestInfoActivity.this.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String K4(EntryRequestInfoActivity entryRequestInfoActivity) {
        return entryRequestInfoActivity.getIntent().getStringExtra("key_area_id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String L4(EntryRequestInfoActivity entryRequestInfoActivity) {
        return entryRequestInfoActivity.getIntent().getStringExtra("key_entry_group_id");
    }

    private final String N4() {
        return (String) this.areaId.getValue();
    }

    private final String P4() {
        return (String) this.entryGroupId.getValue();
    }

    private final long R4() {
        return ((Number) this.showId.getValue()).longValue();
    }

    private final String S4() {
        return (String) this.stageId.getValue();
    }

    private final n T4() {
        return (n) this.transitionType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U4(EntryRequestInfoActivity entryRequestInfoActivity, RequestStatus it) {
        C1346t.f(it, "it");
        u uVarC = it.c();
        u uVar = u.FULL_SCREEN;
        if (uVarC == uVar && it.d() == s.REQUESTING) {
            entryRequestInfoActivity.x4(entryRequestInfoActivity);
        } else if (it.c() == uVar && it.d() == s.SUCCEEDED) {
            entryRequestInfoActivity.o();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G V4(C0484f0 c0484f0, EntryRequestInfoActivity entryRequestInfoActivity, h it) {
        C1346t.f(it, "it");
        c0484f0.y(it);
        w7.d.a.g(entryRequestInfoActivity, it.c());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G W4(C0484f0 c0484f0, EntryRequestInfoActivity entryRequestInfoActivity, p079za.q qVar) {
        C1346t.f(qVar, "<destruct>");
        List<? extends EntryRequestOfferHistoryTicketInfo> list = (List) qVar.a();
        int iIntValue = ((Number) qVar.b()).intValue();
        c0484f0.x(list);
        q qVar2 = entryRequestInfoActivity.binding;
        if (qVar2 == null) {
            C1346t.w("binding");
            qVar2 = null;
        }
        qVar2.x.d.setText(entryRequestInfoActivity.getString(R.string.label_fast_pass_info_page_indicator, Integer.valueOf(iIntValue), Integer.valueOf(list.size())));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X4(EntryRequestInfoActivity entryRequestInfoActivity, View cardView) {
        C1346t.f(cardView, "cardView");
        q qVar = entryRequestInfoActivity.binding;
        q qVar2 = null;
        if (qVar == null) {
            C1346t.w("binding");
            qVar = null;
        }
        ViewPager showViewPager = qVar.z;
        C1346t.e(showViewPager, "showViewPager");
        entryRequestInfoActivity.Z4(cardView, showViewPager);
        if (!entryRequestInfoActivity.isSetTopMargin) {
            q qVar3 = entryRequestInfoActivity.binding;
            if (qVar3 == null) {
                C1346t.w("binding");
            } else {
                qVar2 = qVar3;
            }
            ConstraintLayout passLayout = qVar2.y;
            C1346t.e(passLayout, "passLayout");
            entryRequestInfoActivity.a5(entryRequestInfoActivity, passLayout);
            entryRequestInfoActivity.isSetTopMargin = true;
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final long b5(EntryRequestInfoActivity entryRequestInfoActivity) {
        return entryRequestInfoActivity.getIntent().getLongExtra("key_show_id", -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String c5(EntryRequestInfoActivity entryRequestInfoActivity) {
        return entryRequestInfoActivity.getIntent().getStringExtra("key_stage_id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final n d5(EntryRequestInfoActivity entryRequestInfoActivity) {
        Object serializableExtra;
        Intent intent = entryRequestInfoActivity.getIntent();
        C1346t.e(intent, "getIntent(...)");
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

    public final M M4() {
        M m = this.actionCreator;
        if (m != null) {
            return m;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final p066w8.d O4() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final EntryRequestInfoScreenStore Q4() {
        EntryRequestInfoScreenStore entryRequestInfoScreenStore = this.sharedStore;
        if (entryRequestInfoScreenStore != null) {
            return entryRequestInfoScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding == null) {
            C1346t.w("binding");
            viewDataBinding = null;
        }
        return viewDataBinding.o();
    }

    public void Y4(q0 q0Var, ViewPager viewPager) {
        d0.a.b(this, q0Var, viewPager);
    }

    public void Z4(View view, ViewPager viewPager) {
        d0.a.c(this, view, viewPager);
    }

    public void a5(q0 q0Var, ConstraintLayout constraintLayout) {
        d0.a.d(this, q0Var, constraintLayout);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        n nVarT4 = T4();
        if (nVarT4 != null) {
            nVarT4.a(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        n nVarT4 = T4();
        if (nVarT4 != null) {
            nVarT4.c(this);
        }
        this.binding = f.g(this, R.layout.activity_entry_request_info);
        U7.a.g(this, 1.0f);
        q qVar = this.binding;
        q qVar2 = null;
        if (qVar == null) {
            C1346t.w("binding");
            qVar = null;
        }
        Toolbar toolbar = qVar.A;
        C1346t.e(toolbar, "toolbar");
        toolbar.setOnClickListener(new b());
        final C0484f0 c0484f0 = new C0484f0(this);
        c0484f0.w(new Ka.l() { // from class: W8.Z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestInfoActivity.X4(this.a, (View) obj);
            }
        });
        q qVar3 = this.binding;
        if (qVar3 == null) {
            C1346t.w("binding");
            qVar3 = null;
        }
        ViewPager viewPager = qVar3.z;
        viewPager.setAdapter(c0484f0);
        C1346t.c(viewPager);
        Y4(this, viewPager);
        viewPager.c(new c());
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(this, R.animator.flip_icon);
        q qVar4 = this.binding;
        if (qVar4 == null) {
            C1346t.w("binding");
            qVar4 = null;
        }
        animatorLoadAnimator.setTarget(qVar4.x.b);
        animatorLoadAnimator.start();
        C1960z0.z(Q4().f(), this, new Ka.l() { // from class: W8.a0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestInfoActivity.U4(this.a, (RequestStatus) obj);
            }
        });
        C1960z0.z(Q4().F(), this, new Ka.l() { // from class: W8.b0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestInfoActivity.V4(c0484f0, this, (R7.h) obj);
            }
        });
        C1960z0.z(C1960z0.j(Q4().p(), Q4().E()), this, new Ka.l() { // from class: W8.c0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestInfoActivity.W4(c0484f0, this, (p079za.q) obj);
            }
        });
        String strS4 = S4();
        String strN4 = N4();
        String strP4 = P4();
        if (strS4 != null && strN4 != null && strP4 != null) {
            p066w8.d.c(O4(), new ActionCreate[]{M4().b(R4(), strS4, strN4, strP4), M4().c(0)}, null, null, 6, null);
        }
        q qVar5 = this.binding;
        if (qVar5 == null) {
            C1346t.w("binding");
        } else {
            qVar2 = qVar5;
        }
        qVar2.x.c.setText(getString(R.string.label_entry_request_info_notes));
        X2().w1("EntryRequest_ShowTickets");
        w7.d.a.k(this, w7.b.r0);
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestInfoActivity$c", "Landroidx/viewpager/widget/ViewPager$j;", "", "state", "Lza/G;", "e", "(I)V", "position", "", "positionOffset", "positionOffsetPixels", "a", "(IFI)V", "f", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements ViewPager.j {
        public c() {
        }

        public void f(int position) {
            p066w8.d.c(EntryRequestInfoActivity.this.O4(), new ActionCreate[]{EntryRequestInfoActivity.this.M4().c(position)}, null, null, 6, null);
        }

        public void e(int state) {
        }

        public void a(int position, float positionOffset, int positionOffsetPixels) {
        }
    }
}
