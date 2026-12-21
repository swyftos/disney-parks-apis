package jp.tokyodisneyresort.portalapp.ui.avatar;

import G8.o;
import H8.p0;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.f;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.Avatar;
import jp.tokyodisneyresort.portalapp.flux.stores.AvatarSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.avatar.AvatarSelectActivity;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import org.json.JSONException;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p246sa.n;
import p256t7.AbstractC4895a;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.d;
import p283v8.t;
import p283v8.v;
import p296w8.C5479a;
import p311xa.A0;
import p337za.G;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: AvatarSelectActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 :2\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u001d\u00109\u001a\u0004\u0018\u0001048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108¨\u0006<"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/avatar/AvatarSelectActivity;", "LH8/p0;", "<init>", "()V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Avatar;", "avatarList", "Lza/G;", "X4", "(Ljava/util/List;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "finish", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Lt7/a;", "E", "Lt7/a;", "binding", "Lv8/d;", "F", "Lv8/d;", "K4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/AvatarSelectScreenStore;", "G", "Ljp/tokyodisneyresort/portalapp/flux/stores/AvatarSelectScreenStore;", "M4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/AvatarSelectScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/AvatarSelectScreenStore;)V", "sharedStore", "Lw8/a;", "H", "Lw8/a;", "L4", "()Lw8/a;", "setSharedActionCreator", "(Lw8/a;)V", "sharedActionCreator", "LG8/o;", "I", "LG8/o;", "avatarAdapter", "Lsa/n;", "J", "Lza/k;", "N4", "()Lsa/n;", "transitionType", "V", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AvatarSelectActivity extends p0 {

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private AbstractC4895a binding;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @a
    public d dispatcher;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @a
    public AvatarSelectScreenStore sharedStore;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @a
    public C5479a sharedActionCreator;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private o avatarAdapter;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: G8.d
        @Override // Ka.a
        public final Object invoke() {
            return AvatarSelectActivity.Z4(this.f2350a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.avatar.AvatarSelectActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AvatarSelectActivity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/avatar/AvatarSelectActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "selectedAvatarId", "Lsa/n;", "transitionType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;JLsa/n;)Landroid/content/Intent;", "", "KEY_SELECTED_AVATAR_ID", "Ljava/lang/String;", "KEY_RESULT_NEW_AVATAR_ID", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Intent a(Context context, long selectedAvatarId, n transitionType) {
            C4448t.f(context, "context");
            C4448t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) AvatarSelectActivity.class);
            intent.putExtra("key_selected_avatar_id", selectedAvatarId);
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
            AvatarSelectActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    private final n N4() {
        return (n) this.transitionType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O4(final AvatarSelectActivity avatarSelectActivity, final A8.b it) {
        C4448t.f(it, "it");
        Ka.a aVar = new Ka.a() { // from class: G8.l
            @Override // Ka.a
            public final Object invoke() {
                return AvatarSelectActivity.Q4(this.f2358a, it);
            }
        };
        Throwable error = it.getError();
        Ka.a aVar2 = new Ka.a() { // from class: G8.b
            @Override // Ka.a
            public final Object invoke() {
                return AvatarSelectActivity.P4();
            }
        };
        N n10 = N.DIALOG;
        String string = avatarSelectActivity.getString(R$string.label_dialog_title_error);
        C4448t.e(string, "getString(...)");
        M.s(avatarSelectActivity, error, aVar2, aVar, n10, string, false, 64, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P4() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q4(AvatarSelectActivity avatarSelectActivity, A8.b bVar) {
        d dVarK4 = avatarSelectActivity.K4();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarK4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R4(AvatarSelectActivity avatarSelectActivity, Long l10) {
        d.c(avatarSelectActivity.K4(), new ActionCreate[]{avatarSelectActivity.L4().c()}, v.FULL_SCREEN, null, 4, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S4(AvatarSelectActivity avatarSelectActivity, boolean z10) {
        if (z10) {
            d.c(avatarSelectActivity.K4(), new ActionCreate[]{avatarSelectActivity.L4().d()}, null, null, 6, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T4(AvatarSelectActivity avatarSelectActivity, List avatarList) {
        C4448t.f(avatarList, "avatarList");
        avatarSelectActivity.X4(avatarList);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U4(AvatarSelectActivity avatarSelectActivity, long j10) {
        Long lE = avatarSelectActivity.M4().J().e();
        if (lE == null) {
            lE = 0L;
        }
        if (j10 != lE.longValue()) {
            d.c(avatarSelectActivity.K4(), new ActionCreate[]{avatarSelectActivity.L4().g(j10)}, null, null, 6, null);
        } else {
            avatarSelectActivity.finish();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V4(AvatarSelectActivity avatarSelectActivity, Avatar succeededSaveAvatar) throws JSONException {
        C4448t.f(succeededSaveAvatar, "succeededSaveAvatar");
        Intent intent = new Intent();
        intent.putExtra("key_result_new_avatar_id", succeededSaveAvatar.getId());
        avatarSelectActivity.setResult(-1, intent);
        C4877d.f51552a.i(avatarSelectActivity, succeededSaveAvatar.getName());
        avatarSelectActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W4(AvatarSelectActivity avatarSelectActivity, RequestStatus requestStatus) {
        C4448t.f(requestStatus, "<destruct>");
        t progress = requestStatus.getProgress();
        v displayType = requestStatus.getDisplayType();
        v vVar = v.FULL_SCREEN;
        if (displayType == vVar && progress == t.REQUESTING) {
            avatarSelectActivity.v4(avatarSelectActivity);
        } else if (displayType == vVar && progress == t.SUCCEEDED) {
            avatarSelectActivity.q();
        }
        return G.f62060a;
    }

    private final void X4(List<? extends Avatar> avatarList) {
        o oVar = new o();
        Long lE = M4().J().e();
        oVar.v(avatarList, lE != null ? lE.longValue() : 0L);
        oVar.w(new Ka.l() { // from class: G8.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AvatarSelectActivity.Y4(this.f2349a, ((Long) obj).longValue());
            }
        });
        this.avatarAdapter = oVar;
        AbstractC4895a abstractC4895a = this.binding;
        o oVar2 = null;
        if (abstractC4895a == null) {
            C4448t.w("binding");
            abstractC4895a = null;
        }
        RecyclerView recyclerView = abstractC4895a.f53125x;
        o oVar3 = this.avatarAdapter;
        if (oVar3 == null) {
            C4448t.w("avatarAdapter");
        } else {
            oVar2 = oVar3;
        }
        recyclerView.setAdapter(oVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y4(AvatarSelectActivity avatarSelectActivity, long j10) {
        d dVarK4 = avatarSelectActivity.K4();
        C5479a c5479aL4 = avatarSelectActivity.L4();
        Context applicationContext = avatarSelectActivity.getApplicationContext();
        C4448t.e(applicationContext, "getApplicationContext(...)");
        d.c(dVarK4, new ActionCreate[]{c5479aL4.f(applicationContext, j10)}, v.FULL_SCREEN, null, 4, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n Z4(AvatarSelectActivity avatarSelectActivity) {
        Object serializableExtra;
        Intent intent = avatarSelectActivity.getIntent();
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

    public final d K4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final C5479a L4() {
        C5479a c5479a = this.sharedActionCreator;
        if (c5479a != null) {
            return c5479a;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final AvatarSelectScreenStore M4() {
        AvatarSelectScreenStore avatarSelectScreenStore = this.sharedStore;
        if (avatarSelectScreenStore != null) {
            return avatarSelectScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        AbstractC4895a abstractC4895a = this.binding;
        if (abstractC4895a == null) {
            C4448t.w("binding");
            abstractC4895a = null;
        }
        return abstractC4895a.f53124w;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        n nVarN4 = N4();
        if (nVarN4 != null) {
            nVarN4.a(this);
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        n nVarN4 = N4();
        if (nVarN4 != null) {
            nVarN4.c(this);
        }
        AbstractC4895a abstractC4895a = (AbstractC4895a) f.g(this, R$layout.activity_avatar_select);
        this.binding = abstractC4895a;
        if (abstractC4895a == null) {
            C4448t.w("binding");
            abstractC4895a = null;
        }
        OlcToolbar toolbar = abstractC4895a.f53126y;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        AbstractC4895a abstractC4895a2 = this.binding;
        if (abstractC4895a2 == null) {
            C4448t.w("binding");
            abstractC4895a2 = null;
        }
        abstractC4895a2.f53125x.setLayoutManager(new GridLayoutManager((Context) this, 2, 1, false));
        A0.B(M4().J(), this, new Ka.l() { // from class: G8.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AvatarSelectActivity.R4(this.f2351a, (Long) obj);
            }
        });
        A0.z(M4().K(), this, new Ka.l() { // from class: G8.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AvatarSelectActivity.S4(this.f2352a, ((Boolean) obj).booleanValue());
            }
        });
        A0.z(M4().H(), this, new Ka.l() { // from class: G8.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AvatarSelectActivity.T4(this.f2353a, (List) obj);
            }
        });
        A0.z(M4().M(), this, new Ka.l() { // from class: G8.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AvatarSelectActivity.U4(this.f2354a, ((Long) obj).longValue());
            }
        });
        A0.z(M4().I(), this, new Ka.l() { // from class: G8.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AvatarSelectActivity.V4(this.f2355a, (Avatar) obj);
            }
        });
        A0.z(M4().f(), this, new Ka.l() { // from class: G8.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AvatarSelectActivity.W4(this.f2356a, (RequestStatus) obj);
            }
        });
        A0.z(M4().a(), this, new Ka.l() { // from class: G8.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AvatarSelectActivity.O4(this.f2357a, (A8.b) obj);
            }
        });
        d.c(K4(), new ActionCreate[]{L4().e()}, null, null, 6, null);
        U.x1(W2(), "Avatar_Select", null, 2, null);
        C4877d.f51552a.k(this, EnumC4875b.USER_SELECT_AVATAR);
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
