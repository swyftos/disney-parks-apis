package jp.tokyodisneyresort.portalapp.ui.photokey;

import I8.q0;
import P9.j;
import U7.C1960z0;
import U7.J;
import U7.q1;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.databinding.f;
import java.io.Serializable;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoKeyScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.PhotoActivity;
import jp.tokyodisneyresort.portalapp.ui.photokey.PhotoKeyActivity;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.Z;
import jp.tokyodisneyresort.portalapp.utils.r;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p066w8.ActionCreate;
import p066w8.d;
import p070x8.C1731f3;
import p079za.G;
import p079za.k;
import p079za.l;
import x7.j0;

/* JADX INFO: compiled from: PhotoKeyActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 12\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001d\u00100\u001a\u0004\u0018\u00010+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00063"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photokey/PhotoKeyActivity;", "LI8/q0;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "finish", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Lx7/j0;", "F", "Lx7/j0;", "binding", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoKeyScreenStore;", "G", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoKeyScreenStore;", "I4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoKeyScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoKeyScreenStore;)V", "store", "Lw8/d;", "H", "Lw8/d;", "H4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Lx8/f3;", "I", "Lx8/f3;", "G4", "()Lx8/f3;", "setActionCreator", "(Lx8/f3;)V", "actionCreator", "Lta/n;", "J", "Lza/k;", "J4", "()Lta/n;", "transitionType", "V", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PhotoKeyActivity extends q0 {

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private j0 binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @a
    public PhotoKeyScreenStore store;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @a
    public d dispatcher;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @a
    public C1731f3 actionCreator;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: da.a
        @Override // Ka.a
        public final Object invoke() {
            return PhotoKeyActivity.O4(this.a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.photokey.PhotoKeyActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PhotoKeyActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photokey/PhotoKeyActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lta/n;", "transitionType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lta/n;)Landroid/content/Intent;", "", "QR_SIZE_INCLUDING_MARGIN_IN_CENTIMETER", "F", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, n nVar, int i, Object obj) {
            if ((i & 2) != 0) {
                nVar = n.e.b;
            }
            return companion.a(context, nVar);
        }

        public final Intent a(Context context, n transitionType) {
            C1346t.f(context, "context");
            C1346t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) PhotoKeyActivity.class);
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
            PhotoKeyActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ PhotoKeyActivity b;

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

        public c(View view, PhotoKeyActivity photoKeyActivity) {
            this.a = view;
            this.b = photoKeyActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            androidx.appcompat.app.c cVar = this.b;
            cVar.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, cVar, j.RIDE_SHOT_SCAN, false, null, n.b.b, 12, null));
            this.b.finish();
        }
    }

    private final n J4() {
        return (n) this.transitionType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G K4(final PhotoKeyActivity photoKeyActivity, final B8.b it) {
        C1346t.f(it, "it");
        K.s(photoKeyActivity, it.getError(), new Ka.a() { // from class: da.d
            @Override // Ka.a
            public final Object invoke() {
                return PhotoKeyActivity.L4();
            }
        }, new Ka.a() { // from class: da.e
            @Override // Ka.a
            public final Object invoke() {
                return PhotoKeyActivity.M4(this.a, it);
            }
        }, null, null, false, 112, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L4() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M4(PhotoKeyActivity photoKeyActivity, B8.b bVar) {
        d dVarH4 = photoKeyActivity.H4();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarH4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N4(PhotoKeyActivity photoKeyActivity, String it) {
        C1346t.f(it, "it");
        j0 j0Var = photoKeyActivity.binding;
        if (j0Var == null) {
            C1346t.w("binding");
            j0Var = null;
        }
        j0Var.y.setText(it);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final n O4(PhotoKeyActivity photoKeyActivity) {
        Serializable serializableExtra = photoKeyActivity.getIntent().getSerializableExtra("key_transition_type");
        if (serializableExtra instanceof n) {
            return (n) serializableExtra;
        }
        return null;
    }

    public final C1731f3 G4() {
        C1731f3 c1731f3 = this.actionCreator;
        if (c1731f3 != null) {
            return c1731f3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final d H4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final PhotoKeyScreenStore I4() {
        PhotoKeyScreenStore photoKeyScreenStore = this.store;
        if (photoKeyScreenStore != null) {
            return photoKeyScreenStore;
        }
        C1346t.w("store");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        j0 j0Var = this.binding;
        if (j0Var == null) {
            C1346t.w("binding");
            j0Var = null;
        }
        return j0Var.x;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        n nVarJ4 = J4();
        if (nVarJ4 != null) {
            nVarJ4.a(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        j0 j0VarG = f.g(this, R.layout.activity_photo_key);
        this.binding = j0VarG;
        j0 j0Var = null;
        if (j0VarG == null) {
            C1346t.w("binding");
            j0VarG = null;
        }
        OlcToolbar toolbar = j0VarG.B;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        C1960z0.z(I4().a(), this, new Ka.l() { // from class: da.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoKeyActivity.K4(this.a, (B8.b) obj);
            }
        });
        j0 j0Var2 = this.binding;
        if (j0Var2 == null) {
            C1346t.w("binding");
            j0Var2 = null;
        }
        ImageView qrImage = j0Var2.A;
        C1346t.e(qrImage, "qrImage");
        J.e(qrImage, v7.f.a.G(), null, 2, null);
        j0 j0Var3 = this.binding;
        if (j0Var3 == null) {
            C1346t.w("binding");
            j0Var3 = null;
        }
        CardView cardView = j0Var3.z;
        ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
        Context context = cardView.getContext();
        C1346t.e(context, "getContext(...)");
        layoutParams.width = r.a(context, 3.375f);
        Context context2 = cardView.getContext();
        C1346t.e(context2, "getContext(...)");
        layoutParams.height = r.b(context2, 3.375f);
        cardView.setLayoutParams(layoutParams);
        d.c(H4(), new ActionCreate[]{G4().b()}, null, null, 6, null);
        C1960z0.z(I4().C(), this, new Ka.l() { // from class: da.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoKeyActivity.N4(this.a, (String) obj);
            }
        });
        j0 j0Var4 = this.binding;
        if (j0Var4 == null) {
            C1346t.w("binding");
        } else {
            j0Var = j0Var4;
        }
        Button buttonPhotoScan = j0Var.w;
        C1346t.e(buttonPhotoScan, "buttonPhotoScan");
        buttonPhotoScan.setOnClickListener(new c(buttonPhotoScan, this));
        X2().w1("Onlinephoto_PhotoKey");
        w7.d.a.k(this, w7.b.e1);
        n nVarJ4 = J4();
        if (nVarJ4 != null) {
            nVarJ4.c(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        U7.a.g(this, 1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStop() {
        super.onStop();
        U7.a.g(this, -1.0f);
    }
}
