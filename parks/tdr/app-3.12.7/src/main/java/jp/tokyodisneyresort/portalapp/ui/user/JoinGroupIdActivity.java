package jp.tokyodisneyresort.portalapp.ui.user;

import A8.b;
import H8.p0;
import Ka.l;
import Tb.c;
import Tb.h;
import X8.ExperienceShareGroupInvitedManuallyEvent;
import X8.ExperienceShareGroupInvitedManuallyRefreshCompleteEvent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import dagger.android.DispatchingAndroidInjector;
import java.util.Arrays;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.flux.stores.JoinGroupIdStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.user.JoinGroupIdActivity;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.E0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.O;
import jp.tokyodisneyresort.portalapp.utils.ShortMessage;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.I;
import p283v8.ActionCreate;
import p283v8.d;
import p283v8.v;
import p296w8.M0;
import p311xa.A0;
import p311xa.C5742s;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: JoinGroupIdActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0012\u0010\u0004R(\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109¨\u0006;"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/user/JoinGroupIdActivity;", "LH8/p0;", "LZ6/b;", "<init>", "()V", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Ldagger/android/a;", "", "f", "()Ldagger/android/a;", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "Ldagger/android/DispatchingAndroidInjector;", "E", "Ldagger/android/DispatchingAndroidInjector;", "I4", "()Ldagger/android/DispatchingAndroidInjector;", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lv8/d;", "F", "Lv8/d;", "J4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/JoinGroupIdStore;", "G", "Ljp/tokyodisneyresort/portalapp/flux/stores/JoinGroupIdStore;", "K4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/JoinGroupIdStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/JoinGroupIdStore;)V", "sharedStore", "Lw8/M0;", "H", "Lw8/M0;", "H4", "()Lw8/M0;", "setActionCreator", "(Lw8/M0;)V", "actionCreator", "Lic/b;", "I", "Lic/b;", "compositeSubscription", "Lt7/I;", "J", "Lt7/I;", "binding", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JoinGroupIdActivity extends p0 implements Z6.b {

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public d dispatcher;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public JoinGroupIdStore sharedStore;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public M0 actionCreator;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private ic.b compositeSubscription;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private I binding;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            JoinGroupIdActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46549a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ JoinGroupIdActivity f46550b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46551a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f46552b;

            public a(View view, b bVar) {
                this.f46551a = view;
                this.f46552b = bVar;
            }

            public final void a(Long l10) {
                this.f46551a.setOnClickListener(this.f46552b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public b(View view, JoinGroupIdActivity joinGroupIdActivity) {
            this.f46549a = view;
            this.f46550b = joinGroupIdActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            I i10 = null;
            this.f46549a.setOnClickListener(null);
            c.y(s1.o(this.f46549a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46549a, this)));
            d dVarJ4 = this.f46550b.J4();
            M0 m0H4 = this.f46550b.H4();
            I i11 = this.f46550b.binding;
            if (i11 == null) {
                C4448t.w("binding");
            } else {
                i10 = i11;
            }
            d.c(dVarJ4, new ActionCreate[]{m0H4.b(i10.f52189x.getText())}, v.FULL_SCREEN, null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L4(JoinGroupIdActivity joinGroupIdActivity, EditText it) {
        C4448t.f(it, "it");
        I i10 = joinGroupIdActivity.binding;
        I i11 = null;
        if (i10 == null) {
            C4448t.w("binding");
            i10 = null;
        }
        Button button = i10.f52191z;
        I i12 = joinGroupIdActivity.binding;
        if (i12 == null) {
            C4448t.w("binding");
        } else {
            i11 = i12;
        }
        button.setEnabled(i11.f52189x.getText().length() > 0);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M4(JoinGroupIdActivity joinGroupIdActivity, PartyGroup partyGroup) {
        if (partyGroup != null) {
            W8.a.f12775a.b(new ExperienceShareGroupInvitedManuallyEvent(partyGroup.Fn()));
            joinGroupIdActivity.W2().f0();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N4(final JoinGroupIdActivity joinGroupIdActivity, final A8.b it) {
        C4448t.f(it, "it");
        ApiException apiExceptionB = C5742s.b(it);
        if (apiExceptionB != null ? apiExceptionB.c("error.party.group.notFound", "error.party.group.pastDate", "error.party.group.alreadyJoined", "error.party.sameGroup.alreadyJoined", "error.party.group.alreadyDissolved", "error.party.group.capacityOver") : false) {
            M.S(C5742s.h(it.getError(), joinGroupIdActivity, false, null, 6, null));
        } else {
            M.s(joinGroupIdActivity, it.getError(), new Ka.a() { // from class: ua.g
                @Override // Ka.a
                public final Object invoke() {
                    return JoinGroupIdActivity.P4();
                }
            }, new Ka.a() { // from class: ua.f
                @Override // Ka.a
                public final Object invoke() {
                    return JoinGroupIdActivity.O4(this.f56751a, it);
                }
            }, null, null, false, 112, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O4(JoinGroupIdActivity joinGroupIdActivity, A8.b bVar) {
        d dVarJ4 = joinGroupIdActivity.J4();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarJ4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P4() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q4(JoinGroupIdActivity joinGroupIdActivity, ExperienceShareGroupInvitedManuallyRefreshCompleteEvent experienceShareGroupInvitedManuallyRefreshCompleteEvent) {
        Date date = experienceShareGroupInvitedManuallyRefreshCompleteEvent.getDate();
        String string = joinGroupIdActivity.getString(R$string.label_date_format_7);
        C4448t.e(string, "getString(...)");
        String string2 = joinGroupIdActivity.getString(R$string.label_experience_share_group_joined_message, O.a(date, string));
        C4448t.e(string2, "getString(...)");
        ShortMessage.Companion companion = ShortMessage.INSTANCE;
        I i10 = joinGroupIdActivity.binding;
        if (i10 == null) {
            C4448t.w("binding");
            i10 = null;
        }
        View viewO = i10.o();
        C4448t.e(viewO, "getRoot(...)");
        ShortMessage.Companion.e(companion, viewO, string2, 0, 0, 8, null).Q();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R4(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public final M0 H4() {
        M0 m10 = this.actionCreator;
        if (m10 != null) {
            return m10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final DispatchingAndroidInjector<Object> I4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C4448t.w("androidInjector");
        return null;
    }

    public final d J4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final JoinGroupIdStore K4() {
        JoinGroupIdStore joinGroupIdStore = this.sharedStore;
        if (joinGroupIdStore != null) {
            return joinGroupIdStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        I i10 = this.binding;
        if (i10 == null) {
            C4448t.w("binding");
            i10 = null;
        }
        ConstraintLayout container = i10.f52188w;
        C4448t.e(container, "container");
        return container;
    }

    @Override // Z6.b
    public dagger.android.a<Object> f() {
        return I4();
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        I i10 = (I) f.g(this, R$layout.activity_join_group_id);
        this.binding = i10;
        if (i10 == null) {
            C4448t.w("binding");
            i10 = null;
        }
        OlcToolbar toolbar = i10.f52187A;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new a());
        I i11 = this.binding;
        if (i11 == null) {
            C4448t.w("binding");
            i11 = null;
        }
        i11.f52189x.setEditTextStateChanged(new l() { // from class: ua.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return JoinGroupIdActivity.L4(this.f56745a, (EditText) obj);
            }
        });
        I i12 = this.binding;
        if (i12 == null) {
            C4448t.w("binding");
            i12 = null;
        }
        Button okButton = i12.f52191z;
        C4448t.e(okButton, "okButton");
        okButton.setOnClickListener(new b(okButton, this));
        A0.B(K4().C(), this, new l() { // from class: ua.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return JoinGroupIdActivity.M4(this.f56747a, (PartyGroup) obj);
            }
        });
        A0.z(K4().a(), this, new l() { // from class: ua.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return JoinGroupIdActivity.N4(this.f56748a, (b) obj);
            }
        });
        U.x1(W2(), "PartyGroup_JoinGroupID", null, 2, null);
        C4877d.f51552a.k(this, EnumC4875b.PARTY_GROUP_JOIN_GROUP_ID);
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onPause() {
        super.onPause();
        ic.b bVar = this.compositeSubscription;
        if (bVar == null) {
            C4448t.w("compositeSubscription");
            bVar = null;
        }
        bVar.d();
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onResume() {
        super.onResume();
        ic.b bVar = new ic.b();
        this.compositeSubscription = bVar;
        c cVarF = W8.a.f12775a.a(ExperienceShareGroupInvitedManuallyRefreshCompleteEvent.class).f(new E0());
        final l lVar = new l() { // from class: ua.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return JoinGroupIdActivity.Q4(this.f56749a, (ExperienceShareGroupInvitedManuallyRefreshCompleteEvent) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: ua.e
            @Override // Xb.b
            public final void a(Object obj) {
                JoinGroupIdActivity.R4(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
    }
}
