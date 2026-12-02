package jp.tokyodisneyresort.portalapp.ui.nicknamechange;

import B8.b;
import I8.q0;
import Ka.a;
import L8.Y;
import U7.C1946s;
import U7.C1960z0;
import Ua.s;
import Y8.ShowDialogEvent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException;
import jp.tokyodisneyresort.portalapp.flux.stores.NicknameChangeScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.nicknamechange.NicknameChangeActivity;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p052ra.C1594b;
import p066w8.ActionCreate;
import p066w8.d;
import p070x8.U2;
import p079za.G;
import p079za.k;
import p079za.l;
import x7.b0;

/* JADX INFO: compiled from: NicknameChangeActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 32\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00065"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/nicknamechange/NicknameChangeActivity;", "LI8/q0;", "<init>", "()V", "", "description", "Lza/G;", "Z4", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Lx7/b0;", "F", "Lx7/b0;", "binding", "G", "Lza/k;", "Q4", "()Ljava/lang/String;", "encryptTicketNo", "Lx8/U2;", "H", "Lx8/U2;", "O4", "()Lx8/U2;", "setActionCreator", "(Lx8/U2;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/NicknameChangeScreenStore;", "I", "Ljp/tokyodisneyresort/portalapp/flux/stores/NicknameChangeScreenStore;", "R4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/NicknameChangeScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/NicknameChangeScreenStore;)V", "store", "Lw8/d;", "J", "Lw8/d;", "P4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "V", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class NicknameChangeActivity extends q0 {

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private b0 binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final k encryptTicketNo = l.a(new a() { // from class: z9.b
        @Override // Ka.a
        public final Object invoke() {
            return NicknameChangeActivity.N4(this.a);
        }
    });

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @o7.a
    public U2 actionCreator;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @o7.a
    public NicknameChangeScreenStore store;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @o7.a
    public d dispatcher;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.nicknamechange.NicknameChangeActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NicknameChangeActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/nicknamechange/NicknameChangeActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "encryptTicketNo", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "", "MAXIMUM_CHARACTER_COUNT", "I", "KEY_ENCRYPT_TICKET_NO", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context, String encryptTicketNo) {
            C1346t.f(context, "context");
            C1346t.f(encryptTicketNo, "encryptTicketNo");
            Intent intent = new Intent(context, (Class<?>) NicknameChangeActivity.class);
            intent.putExtra("key_encrypt_ticket_no", encryptTicketNo);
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

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            b0 b0Var = NicknameChangeActivity.this.binding;
            if (b0Var == null) {
                C1346t.w("binding");
                b0Var = null;
            }
            String text = b0Var.y.getText();
            if (!C1594b.a.a().i(text)) {
                String string = NicknameChangeActivity.this.getString(R.string.label_change_nickname_invalid_message);
                C1346t.e(string, "getString(...)");
                NicknameChangeActivity.this.Z4(string);
            } else {
                String strQ4 = NicknameChangeActivity.this.Q4();
                if (strQ4 != null) {
                    d.c(NicknameChangeActivity.this.P4(), new ActionCreate[]{NicknameChangeActivity.this.O4().b(strQ4, text)}, null, null, 6, null);
                }
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            NicknameChangeActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String N4(NicknameChangeActivity nicknameChangeActivity) {
        return nicknameChangeActivity.getIntent().getStringExtra("key_encrypt_ticket_no");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String Q4() {
        return (String) this.encryptTicketNo.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S4(NicknameChangeActivity nicknameChangeActivity, EditText editText) {
        C1346t.f(editText, "editText");
        d.c(nicknameChangeActivity.P4(), new ActionCreate[]{nicknameChangeActivity.O4().d(editText.getText().toString())}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [jp.tokyodisneyresort.portalapp.ui.nicknamechange.NicknameChangeActivity] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.content.Context, jp.tokyodisneyresort.portalapp.ui.nicknamechange.NicknameChangeActivity] */
    public static final G T4(final NicknameChangeActivity nicknameChangeActivity, final B8.b it) {
        ?? r0;
        String strG;
        O7.a aVarA;
        ?? r1;
        C1346t.f(it, "it");
        ApiException apiExceptionB = C1946s.b(it);
        if (apiExceptionB != null ? apiExceptionB.c(new String[]{"error.bannedWords"}) : false) {
            ApiException apiExceptionB2 = C1946s.b(it);
            if (apiExceptionB2 == null || (aVarA = apiExceptionB2.a()) == null) {
                r0 = nicknameChangeActivity;
            } else {
                strG = C1946s.g(aVarA, nicknameChangeActivity, false, null, 6, null);
                r1 = nicknameChangeActivity;
                if (strG == null) {
                }
                 = r1;
                r0 = r1;
                Z4(strG);
            }
             = r1;
            r0 = r1;
            strG = "";
            ?? r2 = r0;
            r2 = r1;
            r0 = r1;
            r2.Z4(strG);
        } else {
            a aVar = new a() { // from class: z9.h
                @Override // Ka.a
                public final Object invoke() {
                    return NicknameChangeActivity.V4(this.a, it);
                }
            };
            Throwable error = it.getError();
            a aVar2 = new a() { // from class: z9.i
                @Override // Ka.a
                public final Object invoke() {
                    return NicknameChangeActivity.U4();
                }
            };
            L l = L.DIALOG;
            String string = nicknameChangeActivity.getString(R.string.label_dialog_title_error);
            C1346t.e(string, "getString(...)");
            K.s(nicknameChangeActivity, error, aVar2, aVar, l, string, false, 64, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U4() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V4(NicknameChangeActivity nicknameChangeActivity, B8.b bVar) {
        d dVarP4 = nicknameChangeActivity.P4();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarP4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G W4(NicknameChangeActivity nicknameChangeActivity, String it) {
        C1346t.f(it, "it");
        b0 b0Var = nicknameChangeActivity.binding;
        b0 b0Var2 = null;
        if (b0Var == null) {
            C1346t.w("binding");
            b0Var = null;
        }
        b0Var.y.setText(it);
        b0 b0Var3 = nicknameChangeActivity.binding;
        if (b0Var3 == null) {
            C1346t.w("binding");
            b0Var3 = null;
        }
        b0Var3.z.setEnabled(!s.i0(it));
        int length = it.length();
        b0 b0Var4 = nicknameChangeActivity.binding;
        if (b0Var4 == null) {
            C1346t.w("binding");
        } else {
            b0Var2 = b0Var4;
        }
        b0Var2.w.setText(nicknameChangeActivity.getString(R.string.label_change_nickname_slash, Integer.valueOf(length), 15));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G X4(NicknameChangeActivity nicknameChangeActivity, String it) {
        C1346t.f(it, "it");
        boolean z = false;
        int iCodePointCount = it.codePointCount(0, it.length());
        b0 b0Var = nicknameChangeActivity.binding;
        b0 b0Var2 = null;
        if (b0Var == null) {
            C1346t.w("binding");
            b0Var = null;
        }
        b0Var.w.setText(nicknameChangeActivity.getString(R.string.label_change_nickname_slash, Integer.valueOf(iCodePointCount), 15));
        b0 b0Var3 = nicknameChangeActivity.binding;
        if (b0Var3 == null) {
            C1346t.w("binding");
        } else {
            b0Var2 = b0Var3;
        }
        Button button = b0Var2.z;
        if (iCodePointCount > 0 && iCodePointCount <= 15) {
            z = true;
        }
        button.setEnabled(z);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G Y4(NicknameChangeActivity nicknameChangeActivity, boolean z) {
        if (z) {
            nicknameChangeActivity.setResult(-1, nicknameChangeActivity.getIntent());
            nicknameChangeActivity.onBackPressed();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z4(final String description) {
        X8.a.a.b(new ShowDialogEvent(Y.INSTANCE.b(new Ka.l() { // from class: z9.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NicknameChangeActivity.a5(description, (Y.a) obj);
            }
        }), "OlcBlurDialogFragment"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a5(String str, Y.a build) {
        C1346t.f(build, "$this$build");
        build.c(true);
        build.f(str);
        return G.a;
    }

    public final U2 O4() {
        U2 u2 = this.actionCreator;
        if (u2 != null) {
            return u2;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final d P4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final NicknameChangeScreenStore R4() {
        NicknameChangeScreenStore nicknameChangeScreenStore = this.store;
        if (nicknameChangeScreenStore != null) {
            return nicknameChangeScreenStore;
        }
        C1346t.w("store");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        b0 b0Var = this.binding;
        if (b0Var == null) {
            C1346t.w("binding");
            b0Var = null;
        }
        ConstraintLayout container = b0Var.x;
        C1346t.e(container, "container");
        return container;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        b0 b0VarG = f.g(this, R.layout.activity_nickname_change);
        this.binding = b0VarG;
        b0 b0Var = null;
        if (b0VarG == null) {
            C1346t.w("binding");
            b0VarG = null;
        }
        OlcToolbar toolbar = b0VarG.A;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new c());
        b0 b0Var2 = this.binding;
        if (b0Var2 == null) {
            C1346t.w("binding");
            b0Var2 = null;
        }
        Button saveButton = b0Var2.z;
        C1346t.e(saveButton, "saveButton");
        saveButton.setOnClickListener(new b());
        String strQ4 = Q4();
        if (strQ4 != null) {
            d.c(P4(), new ActionCreate[]{O4().c(strQ4)}, null, null, 6, null);
        }
        b0 b0Var3 = this.binding;
        if (b0Var3 == null) {
            C1346t.w("binding");
        } else {
            b0Var = b0Var3;
        }
        b0Var.y.setEditTextStateChanged(new Ka.l() { // from class: z9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NicknameChangeActivity.S4(this.a, (EditText) obj);
            }
        });
        X2().w1("Ticket_Nickname");
        w7.d.a.k(this, w7.b.k);
    }

    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        y4();
        C1960z0.z(R4().E(), this, new Ka.l() { // from class: z9.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NicknameChangeActivity.W4(this.a, (String) obj);
            }
        });
        C1960z0.z(R4().F(), this, new Ka.l() { // from class: z9.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NicknameChangeActivity.X4(this.a, (String) obj);
            }
        });
        C1960z0.z(R4().H(), this, new Ka.l() { // from class: z9.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NicknameChangeActivity.Y4(this.a, ((Boolean) obj).booleanValue());
            }
        });
        C1960z0.z(R4().a(), this, new Ka.l() { // from class: z9.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NicknameChangeActivity.T4(this.a, (b) obj);
            }
        });
    }

    protected void onStop() {
        super.onStop();
        A4();
    }
}
