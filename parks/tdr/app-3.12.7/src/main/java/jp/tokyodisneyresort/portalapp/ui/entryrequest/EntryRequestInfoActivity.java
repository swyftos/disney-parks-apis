package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import H8.p0;
import K8.e0;
import O7.WinningEntryRequest;
import V8.C1921f0;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import androidx.viewpager.widget.ViewPager;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$animator;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestInfoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestInfoActivity;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p246sa.n;
import p256t7.AbstractC5039q;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.t;
import p283v8.v;
import p296w8.M;
import p311xa.A0;
import p311xa.C5707a;
import p337za.G;
import p337za.k;
import p337za.l;
import p337za.q;

/* JADX INFO: compiled from: EntryRequestInfoActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 B2\u00020\u00012\u00020\u0002:\u0001DB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u001b\u0010/\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001d\u00104\u001a\u0004\u0018\u0001008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b2\u00103R\u001d\u00107\u001a\u0004\u0018\u0001008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010,\u001a\u0004\b6\u00103R\u001d\u0010:\u001a\u0004\u0018\u0001008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u0010,\u001a\u0004\b9\u00103R\u001d\u0010?\u001a\u0004\u0018\u00010;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010,\u001a\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006E"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestInfoActivity;", "LH8/p0;", "LK8/e0;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "finish", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Lv8/d;", "E", "Lv8/d;", "M4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestInfoScreenStore;", "F", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestInfoScreenStore;", "O4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestInfoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestInfoScreenStore;)V", "sharedStore", "Lw8/M;", "G", "Lw8/M;", "K4", "()Lw8/M;", "setActionCreator", "(Lw8/M;)V", "actionCreator", "Lt7/q;", "H", "Lt7/q;", "binding", "", "I", "Lza/k;", "P4", "()J", "showId", "", "J", "Q4", "()Ljava/lang/String;", "stageId", "V", "L4", "areaId", "W", "N4", "entryGroupId", "Lsa/n;", "X", "R4", "()Lsa/n;", "transitionType", "", "Y", "Z", "isSetTopMargin", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EntryRequestInfoActivity extends p0 implements e0 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public EntryRequestInfoScreenStore sharedStore;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public M actionCreator;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private AbstractC5039q binding;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final k showId = l.a(new Ka.a() { // from class: V8.U
        @Override // Ka.a
        public final Object invoke() {
            return Long.valueOf(EntryRequestInfoActivity.Z4(this.f12253a));
        }
    });

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final k stageId = l.a(new Ka.a() { // from class: V8.V
        @Override // Ka.a
        public final Object invoke() {
            return EntryRequestInfoActivity.a5(this.f12254a);
        }
    });

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private final k areaId = l.a(new Ka.a() { // from class: V8.W
        @Override // Ka.a
        public final Object invoke() {
            return EntryRequestInfoActivity.I4(this.f12256a);
        }
    });

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private final k entryGroupId = l.a(new Ka.a() { // from class: V8.X
        @Override // Ka.a
        public final Object invoke() {
            return EntryRequestInfoActivity.J4(this.f12258a);
        }
    });

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: V8.Y
        @Override // Ka.a
        public final Object invoke() {
            return EntryRequestInfoActivity.b5(this.f12260a);
        }
    });

    /* JADX INFO: renamed from: Y, reason: collision with root package name and from kotlin metadata */
    private boolean isSetTopMargin;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestInfoActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EntryRequestInfoActivity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestInfoActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LO7/h;", "winningEntryRequest", "Lsa/n;", "transitionType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;LO7/h;Lsa/n;)Landroid/content/Intent;", "", "KEY_SHOW_ID", "Ljava/lang/String;", "KEY_STAGE_ID", "KEY_AREA_ID", "KEY_ENTRY_GROUP_ID", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Intent a(Context context, WinningEntryRequest winningEntryRequest, n transitionType) {
            C4448t.f(context, "context");
            C4448t.f(winningEntryRequest, "winningEntryRequest");
            C4448t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) EntryRequestInfoActivity.class);
            intent.putExtra("key_show_id", winningEntryRequest.getShowId());
            intent.putExtra("key_stage_id", winningEntryRequest.getStageId());
            intent.putExtra("key_area_id", winningEntryRequest.getAreaId());
            intent.putExtra("key_entry_group_id", winningEntryRequest.getEntryGroupId());
            intent.putExtra("key_transition_type", transitionType);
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
            EntryRequestInfoActivity.this.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String I4(EntryRequestInfoActivity entryRequestInfoActivity) {
        return entryRequestInfoActivity.getIntent().getStringExtra("key_area_id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String J4(EntryRequestInfoActivity entryRequestInfoActivity) {
        return entryRequestInfoActivity.getIntent().getStringExtra("key_entry_group_id");
    }

    private final String L4() {
        return (String) this.areaId.getValue();
    }

    private final String N4() {
        return (String) this.entryGroupId.getValue();
    }

    private final long P4() {
        return ((Number) this.showId.getValue()).longValue();
    }

    private final String Q4() {
        return (String) this.stageId.getValue();
    }

    private final n R4() {
        return (n) this.transitionType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S4(EntryRequestInfoActivity entryRequestInfoActivity, RequestStatus it) {
        C4448t.f(it, "it");
        v vVarC = it.c();
        v vVar = v.FULL_SCREEN;
        if (vVarC == vVar && it.d() == t.REQUESTING) {
            entryRequestInfoActivity.v4(entryRequestInfoActivity);
        } else if (it.c() == vVar && it.d() == t.SUCCEEDED) {
            entryRequestInfoActivity.q();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T4(C1921f0 c1921f0, EntryRequestInfoActivity entryRequestInfoActivity, WinningEntryRequest it) {
        C4448t.f(it, "it");
        c1921f0.y(it);
        C4877d.f51552a.g(entryRequestInfoActivity, it.getEntertainment());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U4(C1921f0 c1921f0, EntryRequestInfoActivity entryRequestInfoActivity, q qVar) {
        C4448t.f(qVar, "<destruct>");
        List<? extends EntryRequestOfferHistoryTicketInfo> list = (List) qVar.a();
        int iIntValue = ((Number) qVar.b()).intValue();
        c1921f0.x(list);
        AbstractC5039q abstractC5039q = entryRequestInfoActivity.binding;
        if (abstractC5039q == null) {
            C4448t.w("binding");
            abstractC5039q = null;
        }
        abstractC5039q.f53935x.f52092d.setText(entryRequestInfoActivity.getString(R$string.label_fast_pass_info_page_indicator, Integer.valueOf(iIntValue), Integer.valueOf(list.size())));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V4(EntryRequestInfoActivity entryRequestInfoActivity, View cardView) {
        C4448t.f(cardView, "cardView");
        AbstractC5039q abstractC5039q = entryRequestInfoActivity.binding;
        AbstractC5039q abstractC5039q2 = null;
        if (abstractC5039q == null) {
            C4448t.w("binding");
            abstractC5039q = null;
        }
        ViewPager showViewPager = abstractC5039q.f53937z;
        C4448t.e(showViewPager, "showViewPager");
        entryRequestInfoActivity.X4(cardView, showViewPager);
        if (!entryRequestInfoActivity.isSetTopMargin) {
            AbstractC5039q abstractC5039q3 = entryRequestInfoActivity.binding;
            if (abstractC5039q3 == null) {
                C4448t.w("binding");
            } else {
                abstractC5039q2 = abstractC5039q3;
            }
            ConstraintLayout passLayout = abstractC5039q2.f53936y;
            C4448t.e(passLayout, "passLayout");
            entryRequestInfoActivity.Y4(entryRequestInfoActivity, passLayout);
            entryRequestInfoActivity.isSetTopMargin = true;
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long Z4(EntryRequestInfoActivity entryRequestInfoActivity) {
        return entryRequestInfoActivity.getIntent().getLongExtra("key_show_id", -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String a5(EntryRequestInfoActivity entryRequestInfoActivity) {
        return entryRequestInfoActivity.getIntent().getStringExtra("key_stage_id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n b5(EntryRequestInfoActivity entryRequestInfoActivity) {
        Object serializableExtra;
        Intent intent = entryRequestInfoActivity.getIntent();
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

    public final M K4() {
        M m10 = this.actionCreator;
        if (m10 != null) {
            return m10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.d M4() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final EntryRequestInfoScreenStore O4() {
        EntryRequestInfoScreenStore entryRequestInfoScreenStore = this.sharedStore;
        if (entryRequestInfoScreenStore != null) {
            return entryRequestInfoScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        AbstractC5039q abstractC5039q = this.binding;
        if (abstractC5039q == null) {
            C4448t.w("binding");
            abstractC5039q = null;
        }
        return abstractC5039q.o();
    }

    public void W4(p0 p0Var, ViewPager viewPager) {
        e0.a.b(this, p0Var, viewPager);
    }

    public void X4(View view, ViewPager viewPager) {
        e0.a.c(this, view, viewPager);
    }

    public void Y4(p0 p0Var, ConstraintLayout constraintLayout) {
        e0.a.d(this, p0Var, constraintLayout);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        n nVarR4 = R4();
        if (nVarR4 != null) {
            nVarR4.a(this);
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        n nVarR4 = R4();
        if (nVarR4 != null) {
            nVarR4.c(this);
        }
        this.binding = (AbstractC5039q) f.g(this, R$layout.activity_entry_request_info);
        C5707a.g(this, 1.0f);
        AbstractC5039q abstractC5039q = this.binding;
        if (abstractC5039q == null) {
            C4448t.w("binding");
            abstractC5039q = null;
        }
        OlcToolbar toolbar = abstractC5039q.f53933A;
        C4448t.e(toolbar, "toolbar");
        toolbar.setOnClickListener(new b());
        final C1921f0 c1921f0 = new C1921f0(this);
        c1921f0.w(new Ka.l() { // from class: V8.Z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestInfoActivity.V4(this.f12262a, (View) obj);
            }
        });
        AbstractC5039q abstractC5039q2 = this.binding;
        if (abstractC5039q2 == null) {
            C4448t.w("binding");
            abstractC5039q2 = null;
        }
        ViewPager viewPager = abstractC5039q2.f53937z;
        viewPager.setAdapter(c1921f0);
        C4448t.c(viewPager);
        W4(this, viewPager);
        viewPager.c(new c());
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(this, R$animator.flip_icon);
        AbstractC5039q abstractC5039q3 = this.binding;
        if (abstractC5039q3 == null) {
            C4448t.w("binding");
            abstractC5039q3 = null;
        }
        animatorLoadAnimator.setTarget(abstractC5039q3.f53935x.f52090b);
        animatorLoadAnimator.start();
        A0.z(O4().f(), this, new Ka.l() { // from class: V8.a0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestInfoActivity.S4(this.f12265a, (RequestStatus) obj);
            }
        });
        A0.z(O4().F(), this, new Ka.l() { // from class: V8.b0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestInfoActivity.T4(c1921f0, this, (WinningEntryRequest) obj);
            }
        });
        A0.z(A0.j(O4().p(), O4().E()), this, new Ka.l() { // from class: V8.c0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestInfoActivity.U4(c1921f0, this, (p337za.q) obj);
            }
        });
        String strQ4 = Q4();
        String strL4 = L4();
        String strN4 = N4();
        if (strQ4 != null && strL4 != null && strN4 != null) {
            p283v8.d.c(M4(), new ActionCreate[]{K4().b(P4(), strQ4, strL4, strN4), K4().c(0)}, null, null, 6, null);
        }
        AbstractC5039q abstractC5039q4 = this.binding;
        if (abstractC5039q4 == null) {
            C4448t.w("binding");
            abstractC5039q4 = null;
        }
        abstractC5039q4.f53935x.f52091c.setText(getString(R$string.label_entry_request_info_notes));
        U.x1(W2(), "EntryRequest_ShowTickets", null, 2, null);
        C4877d.f51552a.k(this, EnumC4875b.ENTRY_REQUEST_TICKET);
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestInfoActivity$c", "Landroidx/viewpager/widget/ViewPager$j;", "", "state", "Lza/G;", "e", "(I)V", "position", "", "positionOffset", "positionOffsetPixels", "a", "(IFI)V", "f", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements ViewPager.j {
        public c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void f(int position) {
            p283v8.d.c(EntryRequestInfoActivity.this.M4(), new ActionCreate[]{EntryRequestInfoActivity.this.K4().c(position)}, null, null, 6, null);
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void e(int state) {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void a(int position, float positionOffset, int positionOffsetPixels) {
        }
    }
}
