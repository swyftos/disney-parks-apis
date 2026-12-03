package jp.tokyodisneyresort.portalapp.ui.avatar;

import H8.o;
import I8.q0;
import U7.C1960z0;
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
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Avatar;
import jp.tokyodisneyresort.portalapp.flux.stores.AvatarSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.avatar.AvatarSelectActivity;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p066w8.d;
import p066w8.s;
import p066w8.u;
import p070x8.C1702a;
import p079za.G;
import p079za.k;
import p079za.l;
import x7.a;

/* JADX INFO: compiled from: AvatarSelectActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 :2\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u001d\u00109\u001a\u0004\u0018\u0001048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108¨\u0006<"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/avatar/AvatarSelectActivity;", "LI8/q0;", "<init>", "()V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Avatar;", "avatarList", "Lza/G;", "Z4", "(Ljava/util/List;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "finish", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Lx7/a;", "F", "Lx7/a;", "binding", "Lw8/d;", "G", "Lw8/d;", "M4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/AvatarSelectScreenStore;", "H", "Ljp/tokyodisneyresort/portalapp/flux/stores/AvatarSelectScreenStore;", "O4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/AvatarSelectScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/AvatarSelectScreenStore;)V", "sharedStore", "Lx8/a;", "I", "Lx8/a;", "N4", "()Lx8/a;", "setSharedActionCreator", "(Lx8/a;)V", "sharedActionCreator", "LH8/o;", "J", "LH8/o;", "avatarAdapter", "Lta/n;", "V", "Lza/k;", "P4", "()Lta/n;", "transitionType", "W", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class AvatarSelectActivity extends q0 {

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private a binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @o7.a
    public d dispatcher;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @o7.a
    public AvatarSelectScreenStore sharedStore;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @o7.a
    public C1702a sharedActionCreator;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private o avatarAdapter;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: H8.d
        @Override // Ka.a
        public final Object invoke() {
            return AvatarSelectActivity.b5(this.a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.avatar.AvatarSelectActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AvatarSelectActivity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/avatar/AvatarSelectActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "selectedAvatarId", "Lta/n;", "transitionType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;JLta/n;)Landroid/content/Intent;", "", "KEY_SELECTED_AVATAR_ID", "Ljava/lang/String;", "KEY_RESULT_NEW_AVATAR_ID", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context, long selectedAvatarId, n transitionType) {
            C1346t.f(context, "context");
            C1346t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) AvatarSelectActivity.class);
            intent.putExtra("key_selected_avatar_id", selectedAvatarId);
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
            AvatarSelectActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    private final n P4() {
        return (n) this.transitionType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G Q4(final AvatarSelectActivity avatarSelectActivity, final B8.b it) {
        C1346t.f(it, "it");
        Ka.a aVar = new Ka.a() { // from class: H8.l
            @Override // Ka.a
            public final Object invoke() {
                return AvatarSelectActivity.S4(this.a, it);
            }
        };
        Throwable error = it.getError();
        Ka.a aVar2 = new Ka.a() { // from class: H8.b
            @Override // Ka.a
            public final Object invoke() {
                return AvatarSelectActivity.R4();
            }
        };
        L l = L.DIALOG;
        String string = avatarSelectActivity.getString(R.string.label_dialog_title_error);
        C1346t.e(string, "getString(...)");
        K.s(avatarSelectActivity, error, aVar2, aVar, l, string, false, 64, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R4() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S4(AvatarSelectActivity avatarSelectActivity, B8.b bVar) {
        d dVarM4 = avatarSelectActivity.M4();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarM4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T4(AvatarSelectActivity avatarSelectActivity, Long l) {
        d.c(avatarSelectActivity.M4(), new ActionCreate[]{avatarSelectActivity.N4().c()}, u.FULL_SCREEN, null, 4, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U4(AvatarSelectActivity avatarSelectActivity, boolean z) {
        if (z) {
            d.c(avatarSelectActivity.M4(), new ActionCreate[]{avatarSelectActivity.N4().d()}, null, null, 6, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V4(AvatarSelectActivity avatarSelectActivity, List avatarList) {
        C1346t.f(avatarList, "avatarList");
        avatarSelectActivity.Z4(avatarList);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W4(AvatarSelectActivity avatarSelectActivity, long j) {
        Long l = (Long) avatarSelectActivity.O4().J().e();
        if (l == null) {
            l = 0L;
        }
        if (j != l.longValue()) {
            d.c(avatarSelectActivity.M4(), new ActionCreate[]{avatarSelectActivity.N4().g(j)}, null, null, 6, null);
        } else {
            avatarSelectActivity.finish();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G X4(AvatarSelectActivity avatarSelectActivity, Avatar succeededSaveAvatar) {
        C1346t.f(succeededSaveAvatar, "succeededSaveAvatar");
        Intent intent = new Intent();
        intent.putExtra("key_result_new_avatar_id", succeededSaveAvatar.getId());
        avatarSelectActivity.setResult(-1, intent);
        w7.d.a.i(avatarSelectActivity, succeededSaveAvatar.getName());
        avatarSelectActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y4(AvatarSelectActivity avatarSelectActivity, RequestStatus requestStatus) {
        C1346t.f(requestStatus, "<destruct>");
        s progress = requestStatus.getProgress();
        u displayType = requestStatus.getDisplayType();
        u uVar = u.FULL_SCREEN;
        if (displayType == uVar && progress == s.REQUESTING) {
            avatarSelectActivity.x4(avatarSelectActivity);
        } else if (displayType == uVar && progress == s.SUCCEEDED) {
            avatarSelectActivity.o();
        }
        return G.a;
    }

    private final void Z4(List<? extends Avatar> avatarList) {
        o oVar = new o();
        Long l = (Long) O4().J().e();
        oVar.v(avatarList, l != null ? l.longValue() : 0L);
        oVar.w(new Ka.l() { // from class: H8.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AvatarSelectActivity.a5(this.a, ((Long) obj).longValue());
            }
        });
        this.avatarAdapter = oVar;
        a aVar = this.binding;
        RecyclerView.h hVar = null;
        if (aVar == null) {
            C1346t.w("binding");
            aVar = null;
        }
        RecyclerView recyclerView = aVar.x;
        RecyclerView.h hVar2 = this.avatarAdapter;
        if (hVar2 == null) {
            C1346t.w("avatarAdapter");
        } else {
            hVar = hVar2;
        }
        recyclerView.setAdapter(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G a5(AvatarSelectActivity avatarSelectActivity, long j) {
        d dVarM4 = avatarSelectActivity.M4();
        C1702a c1702aN4 = avatarSelectActivity.N4();
        Context applicationContext = avatarSelectActivity.getApplicationContext();
        C1346t.e(applicationContext, "getApplicationContext(...)");
        d.c(dVarM4, new ActionCreate[]{c1702aN4.f(applicationContext, j)}, u.FULL_SCREEN, null, 4, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final n b5(AvatarSelectActivity avatarSelectActivity) {
        Object serializableExtra;
        Intent intent = avatarSelectActivity.getIntent();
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

    public final d M4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final C1702a N4() {
        C1702a c1702a = this.sharedActionCreator;
        if (c1702a != null) {
            return c1702a;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final AvatarSelectScreenStore O4() {
        AvatarSelectScreenStore avatarSelectScreenStore = this.sharedStore;
        if (avatarSelectScreenStore != null) {
            return avatarSelectScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        a aVar = this.binding;
        if (aVar == null) {
            C1346t.w("binding");
            aVar = null;
        }
        return aVar.w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        n nVarP4 = P4();
        if (nVarP4 != null) {
            nVarP4.a(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        n nVarP4 = P4();
        if (nVarP4 != null) {
            nVarP4.c(this);
        }
        a aVarG = f.g(this, R.layout.activity_avatar_select);
        this.binding = aVarG;
        a aVar = null;
        if (aVarG == null) {
            C1346t.w("binding");
            aVarG = null;
        }
        OlcToolbar toolbar = aVarG.y;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        a aVar2 = this.binding;
        if (aVar2 == null) {
            C1346t.w("binding");
        } else {
            aVar = aVar2;
        }
        aVar.x.setLayoutManager(new GridLayoutManager(this, 2, 1, false));
        C1960z0.B(O4().J(), this, new Ka.l() { // from class: H8.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AvatarSelectActivity.T4(this.a, (Long) obj);
            }
        });
        C1960z0.z(O4().K(), this, new Ka.l() { // from class: H8.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AvatarSelectActivity.U4(this.a, ((Boolean) obj).booleanValue());
            }
        });
        C1960z0.z(O4().H(), this, new Ka.l() { // from class: H8.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AvatarSelectActivity.V4(this.a, (List) obj);
            }
        });
        C1960z0.z(O4().M(), this, new Ka.l() { // from class: H8.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AvatarSelectActivity.W4(this.a, ((Long) obj).longValue());
            }
        });
        C1960z0.z(O4().I(), this, new Ka.l() { // from class: H8.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AvatarSelectActivity.X4(this.a, (Avatar) obj);
            }
        });
        C1960z0.z(O4().f(), this, new Ka.l() { // from class: H8.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AvatarSelectActivity.Y4(this.a, (RequestStatus) obj);
            }
        });
        C1960z0.z(O4().a(), this, new Ka.l() { // from class: H8.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return AvatarSelectActivity.Q4(this.a, (B8.b) obj);
            }
        });
        d.c(M4(), new ActionCreate[]{N4().e()}, null, null, 6, null);
        X2().w1("Avatar_Select");
        w7.d.a.k(this, w7.b.v0);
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
