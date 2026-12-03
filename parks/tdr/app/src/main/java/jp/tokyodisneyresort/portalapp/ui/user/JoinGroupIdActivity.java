package jp.tokyodisneyresort.portalapp.ui.user;

import B8.b;
import I8.q0;
import Ka.l;
import Tb.c;
import Tb.h;
import U7.C1946s;
import U7.C1960z0;
import U7.q1;
import Y8.ExperienceShareGroupInvitedManuallyEvent;
import Y8.ExperienceShareGroupInvitedManuallyRefreshCompleteEvent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import dagger.android.DispatchingAndroidInjector;
import java.util.Arrays;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.flux.stores.JoinGroupIdStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.user.JoinGroupIdActivity;
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.ShortMessage;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.d;
import p066w8.u;
import p070x8.I0;
import p079za.G;
import x7.I;

/* JADX INFO: compiled from: JoinGroupIdActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0012\u0010\u0004R(\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109¨\u0006;"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/user/JoinGroupIdActivity;", "LI8/q0;", "Ld7/b;", "<init>", "()V", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Ldagger/android/a;", "", "f", "()Ldagger/android/a;", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "Ldagger/android/DispatchingAndroidInjector;", "F", "Ldagger/android/DispatchingAndroidInjector;", "K4", "()Ldagger/android/DispatchingAndroidInjector;", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lw8/d;", "G", "Lw8/d;", "L4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/JoinGroupIdStore;", "H", "Ljp/tokyodisneyresort/portalapp/flux/stores/JoinGroupIdStore;", "M4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/JoinGroupIdStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/JoinGroupIdStore;)V", "sharedStore", "Lx8/I0;", "I", "Lx8/I0;", "J4", "()Lx8/I0;", "setActionCreator", "(Lx8/I0;)V", "actionCreator", "Lic/b;", "J", "Lic/b;", "compositeSubscription", "Lx7/I;", "V", "Lx7/I;", "binding", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class JoinGroupIdActivity extends q0 implements d7.b {

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @o7.a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @o7.a
    public d dispatcher;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @o7.a
    public JoinGroupIdStore sharedStore;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @o7.a
    public I0 actionCreator;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private ic.b compositeSubscription;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private I binding;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            JoinGroupIdActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ JoinGroupIdActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ b b;

            public a(View view, b bVar) {
                this.a = view;
                this.b = bVar;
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

        public b(View view, JoinGroupIdActivity joinGroupIdActivity) {
            this.a = view;
            this.b = joinGroupIdActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            I i = null;
            this.a.setOnClickListener(null);
            c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            d dVarL4 = this.b.L4();
            I0 i0J4 = this.b.J4();
            I i2 = this.b.binding;
            if (i2 == null) {
                C1346t.w("binding");
            } else {
                i = i2;
            }
            d.c(dVarL4, new ActionCreate[]{i0J4.b(i.x.getText())}, u.FULL_SCREEN, null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N4(JoinGroupIdActivity joinGroupIdActivity, EditText it) {
        C1346t.f(it, "it");
        I i = joinGroupIdActivity.binding;
        I i2 = null;
        if (i == null) {
            C1346t.w("binding");
            i = null;
        }
        Button button = i.z;
        I i3 = joinGroupIdActivity.binding;
        if (i3 == null) {
            C1346t.w("binding");
        } else {
            i2 = i3;
        }
        button.setEnabled(i2.x.getText().length() > 0);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O4(JoinGroupIdActivity joinGroupIdActivity, PartyGroup partyGroup) {
        if (partyGroup != null) {
            X8.a.a.b(new ExperienceShareGroupInvitedManuallyEvent(partyGroup.Zm()));
            joinGroupIdActivity.X2().f0();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G P4(final JoinGroupIdActivity joinGroupIdActivity, final B8.b it) {
        C1346t.f(it, "it");
        ApiException apiExceptionB = C1946s.b(it);
        if (apiExceptionB != null ? apiExceptionB.c(new String[]{"error.party.group.notFound", "error.party.group.pastDate", "error.party.group.alreadyJoined", "error.party.sameGroup.alreadyJoined", "error.party.group.alreadyDissolved", "error.party.group.capacityOver"}) : false) {
            K.S(C1946s.h(it.getError(), joinGroupIdActivity, false, null, 6, null));
        } else {
            K.s(joinGroupIdActivity, it.getError(), new Ka.a() { // from class: va.g
                @Override // Ka.a
                public final Object invoke() {
                    return JoinGroupIdActivity.R4();
                }
            }, new Ka.a() { // from class: va.f
                @Override // Ka.a
                public final Object invoke() {
                    return JoinGroupIdActivity.Q4(this.a, it);
                }
            }, null, null, false, 112, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q4(JoinGroupIdActivity joinGroupIdActivity, B8.b bVar) {
        d dVarL4 = joinGroupIdActivity.L4();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarL4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R4() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G S4(JoinGroupIdActivity joinGroupIdActivity, ExperienceShareGroupInvitedManuallyRefreshCompleteEvent experienceShareGroupInvitedManuallyRefreshCompleteEvent) {
        Date date = experienceShareGroupInvitedManuallyRefreshCompleteEvent.getDate();
        String string = joinGroupIdActivity.getString(R.string.label_date_format_7);
        C1346t.e(string, "getString(...)");
        String string2 = joinGroupIdActivity.getString(R.string.label_experience_share_group_joined_message, M.a(date, string));
        C1346t.e(string2, "getString(...)");
        ShortMessage.Companion companion = ShortMessage.INSTANCE;
        ViewDataBinding viewDataBinding = joinGroupIdActivity.binding;
        if (viewDataBinding == null) {
            C1346t.w("binding");
            viewDataBinding = null;
        }
        View viewO = viewDataBinding.o();
        C1346t.e(viewO, "getRoot(...)");
        ShortMessage.Companion.e(companion, viewO, string2, 0, 0, 8, null).Q();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T4(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public final I0 J4() {
        I0 i0 = this.actionCreator;
        if (i0 != null) {
            return i0;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final DispatchingAndroidInjector<Object> K4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C1346t.w("androidInjector");
        return null;
    }

    public final d L4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final JoinGroupIdStore M4() {
        JoinGroupIdStore joinGroupIdStore = this.sharedStore;
        if (joinGroupIdStore != null) {
            return joinGroupIdStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        I i = this.binding;
        if (i == null) {
            C1346t.w("binding");
            i = null;
        }
        ConstraintLayout container = i.w;
        C1346t.e(container, "container");
        return container;
    }

    public dagger.android.a<Object> f() {
        return K4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        I iG = f.g(this, R.layout.activity_join_group_id);
        this.binding = iG;
        I i = null;
        if (iG == null) {
            C1346t.w("binding");
            iG = null;
        }
        OlcToolbar toolbar = iG.A;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new a());
        I i2 = this.binding;
        if (i2 == null) {
            C1346t.w("binding");
            i2 = null;
        }
        i2.x.setEditTextStateChanged(new l() { // from class: va.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return JoinGroupIdActivity.N4(this.a, (EditText) obj);
            }
        });
        I i3 = this.binding;
        if (i3 == null) {
            C1346t.w("binding");
        } else {
            i = i3;
        }
        Button okButton = i.z;
        C1346t.e(okButton, "okButton");
        okButton.setOnClickListener(new b(okButton, this));
        C1960z0.B(M4().C(), this, new l() { // from class: va.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return JoinGroupIdActivity.O4(this.a, (PartyGroup) obj);
            }
        });
        C1960z0.z(M4().a(), this, new l() { // from class: va.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return JoinGroupIdActivity.P4(this.a, (b) obj);
            }
        });
        X2().w1("PartyGroup_JoinGroupID");
        w7.d.a.k(this, w7.b.D0);
    }

    @Override // I8.q0
    protected void onPause() {
        super.onPause();
        ic.b bVar = this.compositeSubscription;
        if (bVar == null) {
            C1346t.w("compositeSubscription");
            bVar = null;
        }
        bVar.d();
    }

    @Override // I8.q0
    protected void onResume() {
        super.onResume();
        ic.b bVar = new ic.b();
        this.compositeSubscription = bVar;
        c cVarF = X8.a.a.a(ExperienceShareGroupInvitedManuallyRefreshCompleteEvent.class).f(new C0());
        final l lVar = new l() { // from class: va.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return JoinGroupIdActivity.S4(this.a, (ExperienceShareGroupInvitedManuallyRefreshCompleteEvent) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: va.e
            @Override // Xb.b
            public final void a(Object obj) {
                JoinGroupIdActivity.T4(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
    }
}
