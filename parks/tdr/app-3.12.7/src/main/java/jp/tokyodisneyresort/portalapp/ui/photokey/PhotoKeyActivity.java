package jp.tokyodisneyresort.portalapp.ui.photokey;

import H8.p0;
import O9.j;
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
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoKeyScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.PhotoActivity;
import jp.tokyodisneyresort.portalapp.ui.photokey.PhotoKeyActivity;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.C4390t;
import jp.tokyodisneyresort.portalapp.utils.M;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p230r7.g;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p246sa.n;
import p256t7.AbstractC4977j0;
import p283v8.ActionCreate;
import p283v8.d;
import p296w8.F3;
import p311xa.A0;
import p311xa.C5707a;
import p311xa.K;
import p311xa.s1;
import p337za.G;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: PhotoKeyActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 12\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001d\u00100\u001a\u0004\u0018\u00010+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00063"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photokey/PhotoKeyActivity;", "LH8/p0;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "finish", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Lt7/j0;", "E", "Lt7/j0;", "binding", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoKeyScreenStore;", "F", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoKeyScreenStore;", "G4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoKeyScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoKeyScreenStore;)V", "store", "Lv8/d;", "G", "Lv8/d;", "F4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Lw8/F3;", "H", "Lw8/F3;", "E4", "()Lw8/F3;", "setActionCreator", "(Lw8/F3;)V", "actionCreator", "Lsa/n;", "I", "Lza/k;", "H4", "()Lsa/n;", "transitionType", "J", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhotoKeyActivity extends p0 {

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private AbstractC4977j0 binding;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @a
    public PhotoKeyScreenStore store;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @a
    public d dispatcher;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @a
    public F3 actionCreator;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: ca.a
        @Override // Ka.a
        public final Object invoke() {
            return PhotoKeyActivity.M4(this.f23252a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.photokey.PhotoKeyActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PhotoKeyActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photokey/PhotoKeyActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lsa/n;", "transitionType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lsa/n;)Landroid/content/Intent;", "", "QR_SIZE_INCLUDING_MARGIN_IN_CENTIMETER", "F", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, n nVar, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                nVar = n.e.f51692b;
            }
            return companion.a(context, nVar);
        }

        public final Intent a(Context context, n transitionType) {
            C4448t.f(context, "context");
            C4448t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) PhotoKeyActivity.class);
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
            PhotoKeyActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PhotoKeyActivity f46012b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46013a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f46014b;

            public a(View view, c cVar) {
                this.f46013a = view;
                this.f46014b = cVar;
            }

            public final void a(Long l10) {
                this.f46013a.setOnClickListener(this.f46014b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public c(View view, PhotoKeyActivity photoKeyActivity) {
            this.f46011a = view;
            this.f46012b = photoKeyActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46011a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46011a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46011a, this)));
            PhotoKeyActivity photoKeyActivity = this.f46012b;
            photoKeyActivity.startActivity(PhotoActivity.Companion.b(PhotoActivity.INSTANCE, photoKeyActivity, j.RIDE_SHOT_SCAN, false, null, n.b.f51689b, 12, null));
            this.f46012b.finish();
        }
    }

    private final n H4() {
        return (n) this.transitionType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I4(final PhotoKeyActivity photoKeyActivity, final A8.b it) {
        C4448t.f(it, "it");
        M.s(photoKeyActivity, it.getError(), new Ka.a() { // from class: ca.d
            @Override // Ka.a
            public final Object invoke() {
                return PhotoKeyActivity.J4();
            }
        }, new Ka.a() { // from class: ca.e
            @Override // Ka.a
            public final Object invoke() {
                return PhotoKeyActivity.K4(this.f23255a, it);
            }
        }, null, null, false, 112, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J4() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K4(PhotoKeyActivity photoKeyActivity, A8.b bVar) {
        d dVarF4 = photoKeyActivity.F4();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarF4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L4(PhotoKeyActivity photoKeyActivity, String it) {
        C4448t.f(it, "it");
        AbstractC4977j0 abstractC4977j0 = photoKeyActivity.binding;
        if (abstractC4977j0 == null) {
            C4448t.w("binding");
            abstractC4977j0 = null;
        }
        abstractC4977j0.f53524y.setText(it);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n M4(PhotoKeyActivity photoKeyActivity) {
        Serializable serializableExtra = photoKeyActivity.getIntent().getSerializableExtra("key_transition_type");
        if (serializableExtra instanceof n) {
            return (n) serializableExtra;
        }
        return null;
    }

    public final F3 E4() {
        F3 f10 = this.actionCreator;
        if (f10 != null) {
            return f10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final d F4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final PhotoKeyScreenStore G4() {
        PhotoKeyScreenStore photoKeyScreenStore = this.store;
        if (photoKeyScreenStore != null) {
            return photoKeyScreenStore;
        }
        C4448t.w("store");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        AbstractC4977j0 abstractC4977j0 = this.binding;
        if (abstractC4977j0 == null) {
            C4448t.w("binding");
            abstractC4977j0 = null;
        }
        return abstractC4977j0.f53523x;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        n nVarH4 = H4();
        if (nVarH4 != null) {
            nVarH4.a(this);
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        AbstractC4977j0 abstractC4977j0 = (AbstractC4977j0) f.g(this, R$layout.activity_photo_key);
        this.binding = abstractC4977j0;
        if (abstractC4977j0 == null) {
            C4448t.w("binding");
            abstractC4977j0 = null;
        }
        OlcToolbar toolbar = abstractC4977j0.f53521B;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        A0.z(G4().a(), this, new Ka.l() { // from class: ca.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoKeyActivity.I4(this.f23253a, (A8.b) obj);
            }
        });
        AbstractC4977j0 abstractC4977j1 = this.binding;
        if (abstractC4977j1 == null) {
            C4448t.w("binding");
            abstractC4977j1 = null;
        }
        ImageView qrImage = abstractC4977j1.f53520A;
        C4448t.e(qrImage, "qrImage");
        K.e(qrImage, g.f51057a.G(), null, 2, null);
        AbstractC4977j0 abstractC4977j2 = this.binding;
        if (abstractC4977j2 == null) {
            C4448t.w("binding");
            abstractC4977j2 = null;
        }
        CardView cardView = abstractC4977j2.f53525z;
        ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
        Context context = cardView.getContext();
        C4448t.e(context, "getContext(...)");
        layoutParams.width = C4390t.a(context, 3.375f);
        Context context2 = cardView.getContext();
        C4448t.e(context2, "getContext(...)");
        layoutParams.height = C4390t.b(context2, 3.375f);
        cardView.setLayoutParams(layoutParams);
        d.c(F4(), new ActionCreate[]{E4().b()}, null, null, 6, null);
        A0.z(G4().C(), this, new Ka.l() { // from class: ca.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoKeyActivity.L4(this.f23254a, (String) obj);
            }
        });
        AbstractC4977j0 abstractC4977j3 = this.binding;
        if (abstractC4977j3 == null) {
            C4448t.w("binding");
            abstractC4977j3 = null;
        }
        Button buttonPhotoScan = abstractC4977j3.f53522w;
        C4448t.e(buttonPhotoScan, "buttonPhotoScan");
        buttonPhotoScan.setOnClickListener(new c(buttonPhotoScan, this));
        U.x1(W2(), "Onlinephoto_PhotoKey", null, 2, null);
        C4877d.f51552a.k(this, EnumC4875b.PHOTO_SHOW_KEY);
        n nVarH4 = H4();
        if (nVarH4 != null) {
            nVarH4.c(this);
        }
    }

    @Override // H8.p0, androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStart() {
        super.onStart();
        C5707a.g(this, 1.0f);
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStop() {
        super.onStop();
        C5707a.g(this, -1.0f);
    }
}
