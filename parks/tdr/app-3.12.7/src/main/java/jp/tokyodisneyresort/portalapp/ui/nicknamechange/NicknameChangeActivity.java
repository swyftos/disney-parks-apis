package jp.tokyodisneyresort.portalapp.ui.nicknamechange;

import A8.b;
import H8.p0;
import K8.Z;
import L7.APIError;
import Ua.s;
import X8.ShowDialogEvent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException;
import jp.tokyodisneyresort.portalapp.flux.stores.NicknameChangeScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.nicknamechange.NicknameChangeActivity;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p220qa.C4852b;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p246sa.n;
import p256t7.AbstractC4905b0;
import p283v8.ActionCreate;
import p283v8.d;
import p296w8.C5602u3;
import p311xa.A0;
import p311xa.C5742s;
import p337za.G;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: NicknameChangeActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 92\u00020\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001d\u00108\u001a\u0004\u0018\u0001048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010\u0018\u001a\u0004\b6\u00107¨\u0006;"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/nicknamechange/NicknameChangeActivity;", "LH8/p0;", "<init>", "()V", "", "description", "Lza/G;", "Z4", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "finish", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Lt7/b0;", "E", "Lt7/b0;", "binding", "F", "Lza/k;", "P4", "()Ljava/lang/String;", "encryptTicketNo", "Lw8/u3;", "G", "Lw8/u3;", "N4", "()Lw8/u3;", "setActionCreator", "(Lw8/u3;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/NicknameChangeScreenStore;", "H", "Ljp/tokyodisneyresort/portalapp/flux/stores/NicknameChangeScreenStore;", "Q4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/NicknameChangeScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/NicknameChangeScreenStore;)V", "store", "Lv8/d;", "I", "Lv8/d;", "O4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Lsa/n;", "J", "R4", "()Lsa/n;", "transitionType", "V", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NicknameChangeActivity extends p0 {

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private AbstractC4905b0 binding;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @a
    public C5602u3 actionCreator;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @a
    public NicknameChangeScreenStore store;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    @a
    public d dispatcher;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private final k encryptTicketNo = l.a(new Ka.a() { // from class: y9.b
        @Override // Ka.a
        public final Object invoke() {
            return NicknameChangeActivity.M4(this.f60968a);
        }
    });

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: y9.c
        @Override // Ka.a
        public final Object invoke() {
            return NicknameChangeActivity.b5(this.f60969a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.nicknamechange.NicknameChangeActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NicknameChangeActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/nicknamechange/NicknameChangeActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "encryptTicketNo", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "", "MAXIMUM_CHARACTER_COUNT", "I", "KEY_ENCRYPT_TICKET_NO", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Intent a(Context context, String encryptTicketNo) {
            C4448t.f(context, "context");
            C4448t.f(encryptTicketNo, "encryptTicketNo");
            Intent intent = new Intent(context, (Class<?>) NicknameChangeActivity.class);
            intent.putExtra("key_encrypt_ticket_no", encryptTicketNo);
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
            AbstractC4905b0 abstractC4905b0 = NicknameChangeActivity.this.binding;
            if (abstractC4905b0 == null) {
                C4448t.w("binding");
                abstractC4905b0 = null;
            }
            String text = abstractC4905b0.f53163y.getText();
            if (!C4852b.f50460a.a().i(text)) {
                String string = NicknameChangeActivity.this.getString(R$string.label_change_nickname_invalid_message);
                C4448t.e(string, "getString(...)");
                NicknameChangeActivity.this.Z4(string);
            } else {
                String strP4 = NicknameChangeActivity.this.P4();
                if (strP4 != null) {
                    d.c(NicknameChangeActivity.this.O4(), new ActionCreate[]{NicknameChangeActivity.this.N4().b(strP4, text)}, null, null, 6, null);
                }
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            NicknameChangeActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String M4(NicknameChangeActivity nicknameChangeActivity) {
        return nicknameChangeActivity.getIntent().getStringExtra("key_encrypt_ticket_no");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String P4() {
        return (String) this.encryptTicketNo.getValue();
    }

    private final n R4() {
        return (n) this.transitionType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S4(NicknameChangeActivity nicknameChangeActivity, EditText editText) {
        C4448t.f(editText, "editText");
        d.c(nicknameChangeActivity.O4(), new ActionCreate[]{nicknameChangeActivity.N4().d(editText.getText().toString())}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T4(final NicknameChangeActivity nicknameChangeActivity, final A8.b it) {
        NicknameChangeActivity nicknameChangeActivity2;
        String strG;
        APIError aPIErrorA;
        C4448t.f(it, "it");
        ApiException apiExceptionB = C5742s.b(it);
        if (apiExceptionB != null ? apiExceptionB.c("error.bannedWords") : false) {
            ApiException apiExceptionB2 = C5742s.b(it);
            if (apiExceptionB2 == null || (aPIErrorA = apiExceptionB2.a()) == null) {
                nicknameChangeActivity2 = nicknameChangeActivity;
            } else {
                strG = C5742s.g(aPIErrorA, nicknameChangeActivity, false, null, 6, null);
                nicknameChangeActivity2 = nicknameChangeActivity;
                if (strG == null) {
                }
                nicknameChangeActivity2.Z4(strG);
            }
            strG = "";
            nicknameChangeActivity2.Z4(strG);
        } else {
            Ka.a aVar = new Ka.a() { // from class: y9.i
                @Override // Ka.a
                public final Object invoke() {
                    return NicknameChangeActivity.U4(this.f60975a, it);
                }
            };
            Throwable error = it.getError();
            Ka.a aVar2 = new Ka.a() { // from class: y9.j
                @Override // Ka.a
                public final Object invoke() {
                    return NicknameChangeActivity.V4();
                }
            };
            N n10 = N.DIALOG;
            String string = nicknameChangeActivity.getString(R$string.label_dialog_title_error);
            C4448t.e(string, "getString(...)");
            M.s(nicknameChangeActivity, error, aVar2, aVar, n10, string, false, 64, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U4(NicknameChangeActivity nicknameChangeActivity, A8.b bVar) {
        d dVarO4 = nicknameChangeActivity.O4();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarO4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V4() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W4(NicknameChangeActivity nicknameChangeActivity, String it) {
        C4448t.f(it, "it");
        AbstractC4905b0 abstractC4905b0 = nicknameChangeActivity.binding;
        AbstractC4905b0 abstractC4905b1 = null;
        if (abstractC4905b0 == null) {
            C4448t.w("binding");
            abstractC4905b0 = null;
        }
        abstractC4905b0.f53163y.setText(it);
        AbstractC4905b0 abstractC4905b2 = nicknameChangeActivity.binding;
        if (abstractC4905b2 == null) {
            C4448t.w("binding");
            abstractC4905b2 = null;
        }
        abstractC4905b2.f53164z.setEnabled(!s.i0(it));
        int length = it.length();
        AbstractC4905b0 abstractC4905b3 = nicknameChangeActivity.binding;
        if (abstractC4905b3 == null) {
            C4448t.w("binding");
        } else {
            abstractC4905b1 = abstractC4905b3;
        }
        abstractC4905b1.f53161w.setText(nicknameChangeActivity.getString(R$string.label_change_nickname_slash, Integer.valueOf(length), 15));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X4(NicknameChangeActivity nicknameChangeActivity, String it) {
        C4448t.f(it, "it");
        boolean z10 = false;
        int iCodePointCount = it.codePointCount(0, it.length());
        AbstractC4905b0 abstractC4905b0 = nicknameChangeActivity.binding;
        AbstractC4905b0 abstractC4905b1 = null;
        if (abstractC4905b0 == null) {
            C4448t.w("binding");
            abstractC4905b0 = null;
        }
        abstractC4905b0.f53161w.setText(nicknameChangeActivity.getString(R$string.label_change_nickname_slash, Integer.valueOf(iCodePointCount), 15));
        AbstractC4905b0 abstractC4905b2 = nicknameChangeActivity.binding;
        if (abstractC4905b2 == null) {
            C4448t.w("binding");
        } else {
            abstractC4905b1 = abstractC4905b2;
        }
        Button button = abstractC4905b1.f53164z;
        if (iCodePointCount > 0 && iCodePointCount <= 15) {
            z10 = true;
        }
        button.setEnabled(z10);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y4(NicknameChangeActivity nicknameChangeActivity, boolean z10) {
        if (z10) {
            nicknameChangeActivity.setResult(-1, nicknameChangeActivity.getIntent());
            nicknameChangeActivity.onBackPressed();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z4(final String description) {
        W8.a.f12775a.b(new ShowDialogEvent(Z.INSTANCE.b(new Ka.l() { // from class: y9.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NicknameChangeActivity.a5(description, (Z.a) obj);
            }
        }), "OlcBlurDialogFragment"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a5(String str, Z.a build) {
        C4448t.f(build, "$this$build");
        build.c(true);
        build.f(str);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n b5(NicknameChangeActivity nicknameChangeActivity) {
        Object serializableExtra;
        Intent intent = nicknameChangeActivity.getIntent();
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

    public final C5602u3 N4() {
        C5602u3 c5602u3 = this.actionCreator;
        if (c5602u3 != null) {
            return c5602u3;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final d O4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final NicknameChangeScreenStore Q4() {
        NicknameChangeScreenStore nicknameChangeScreenStore = this.store;
        if (nicknameChangeScreenStore != null) {
            return nicknameChangeScreenStore;
        }
        C4448t.w("store");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        AbstractC4905b0 abstractC4905b0 = this.binding;
        if (abstractC4905b0 == null) {
            C4448t.w("binding");
            abstractC4905b0 = null;
        }
        ConstraintLayout container = abstractC4905b0.f53162x;
        C4448t.e(container, "container");
        return container;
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
        AbstractC4905b0 abstractC4905b0 = (AbstractC4905b0) f.g(this, R$layout.activity_nickname_change);
        this.binding = abstractC4905b0;
        if (abstractC4905b0 == null) {
            C4448t.w("binding");
            abstractC4905b0 = null;
        }
        OlcToolbar toolbar = abstractC4905b0.f53159A;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new c());
        AbstractC4905b0 abstractC4905b1 = this.binding;
        if (abstractC4905b1 == null) {
            C4448t.w("binding");
            abstractC4905b1 = null;
        }
        Button saveButton = abstractC4905b1.f53164z;
        C4448t.e(saveButton, "saveButton");
        saveButton.setOnClickListener(new b());
        String strP4 = P4();
        if (strP4 != null) {
            d.c(O4(), new ActionCreate[]{N4().c(strP4)}, null, null, 6, null);
        }
        AbstractC4905b0 abstractC4905b2 = this.binding;
        if (abstractC4905b2 == null) {
            C4448t.w("binding");
            abstractC4905b2 = null;
        }
        abstractC4905b2.f53163y.setEditTextStateChanged(new Ka.l() { // from class: y9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NicknameChangeActivity.S4(this.f60967a, (EditText) obj);
            }
        });
        U.x1(W2(), "Ticket_Nickname", null, 2, null);
        C4877d.f51552a.k(this, EnumC4875b.CHANGE_NICK_NAME);
        n nVarR4 = R4();
        if (nVarR4 != null) {
            nVarR4.c(this);
        }
    }

    @Override // H8.p0, androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStart() {
        super.onStart();
        w4();
        A0.z(Q4().E(), this, new Ka.l() { // from class: y9.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NicknameChangeActivity.W4(this.f60970a, (String) obj);
            }
        });
        A0.z(Q4().F(), this, new Ka.l() { // from class: y9.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NicknameChangeActivity.X4(this.f60971a, (String) obj);
            }
        });
        A0.z(Q4().H(), this, new Ka.l() { // from class: y9.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NicknameChangeActivity.Y4(this.f60972a, ((Boolean) obj).booleanValue());
            }
        });
        A0.z(Q4().a(), this, new Ka.l() { // from class: y9.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return NicknameChangeActivity.T4(this.f60973a, (b) obj);
            }
        });
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStop() {
        super.onStop();
        y4();
    }
}
