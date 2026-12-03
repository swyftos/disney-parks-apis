package jp.tokyodisneyresort.portalapp.ui.user;

import I8.q0;
import Ka.l;
import U7.C1936n;
import U7.q1;
import U7.y0;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.webview.WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p079za.G;
import x7.L0;

/* JADX INFO: compiled from: UserAgreementItemsActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/user/UserAgreementItemsActivity;", "LI8/q0;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Lx7/L0;", "F", "Lx7/L0;", "binding", "G", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class UserAgreementItemsActivity extends q0 {

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private L0 binding;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.user.UserAgreementItemsActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: UserAgreementItemsActivity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/user/UserAgreementItemsActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "a", "(Landroid/content/Context;)Landroid/content/Intent;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context) {
            C1346t.f(context, "context");
            return new Intent(context, (Class<?>) UserAgreementItemsActivity.class);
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
            UserAgreementItemsActivity.this.startActivity(WebViewActivity.Companion.b(WebViewActivity.INSTANCE, UserAgreementItemsActivity.this, y0.a(O7.y0.z), false, n.c.b, 4, null));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UserAgreementItemsActivity.this.startActivity(WebViewActivity.Companion.b(WebViewActivity.INSTANCE, UserAgreementItemsActivity.this, y0.a(O7.y0.w), false, n.c.b, 4, null));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UserAgreementItemsActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ UserAgreementItemsActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ e b;

            public a(View view, e eVar) {
                this.a = view;
                this.b = eVar;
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

        public e(View view, UserAgreementItemsActivity userAgreementItemsActivity) {
            this.a = view;
            this.b = userAgreementItemsActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            Intent intentT = C1936n.t(this.b, O7.y0.V, n.c.b);
            if (intentT != null) {
                this.b.startActivity(intentT);
            }
        }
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

    /* JADX WARN: Code duplicated, block: B:29:0x0094  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        boolean z;
        super.onCreate(savedInstanceState);
        L0 l0G = f.g(this, R.layout.activity_user_agreement_and_commercial_items);
        this.binding = l0G;
        L0 l0 = null;
        if (l0G == null) {
            C1346t.w("binding");
            l0G = null;
        }
        OlcToolbar toolbar = l0G.E;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new d());
        L0 l1 = this.binding;
        if (l1 == null) {
            C1346t.w("binding");
            l1 = null;
        }
        TextView premierAccessText = l1.D;
        C1346t.e(premierAccessText, "premierAccessText");
        premierAccessText.setOnClickListener(new b());
        L0 l2 = this.binding;
        if (l2 == null) {
            C1346t.w("binding");
            l2 = null;
        }
        TextView mobileOrderText = l2.A;
        C1346t.e(mobileOrderText, "mobileOrderText");
        mobileOrderText.setVisibility(v8.b.a.d() ? 0 : 8);
        L0 l3 = this.binding;
        if (l3 == null) {
            C1346t.w("binding");
            l3 = null;
        }
        View mobileOrderDivider = l3.z;
        C1346t.e(mobileOrderDivider, "mobileOrderDivider");
        L0 l4 = this.binding;
        if (l4 == null) {
            C1346t.w("binding");
            l4 = null;
        }
        TextView mobileOrderText2 = l4.A;
        C1346t.e(mobileOrderText2, "mobileOrderText");
        boolean z2 = true;
        if (mobileOrderText2.getVisibility() != 0) {
            z = false;
        } else {
            L0 l5 = this.binding;
            if (l5 == null) {
                C1346t.w("binding");
                l5 = null;
            }
            TextView premierAccessText2 = l5.D;
            C1346t.e(premierAccessText2, "premierAccessText");
            if (premierAccessText2.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
        }
        mobileOrderDivider.setVisibility(z ? 0 : 8);
        L0 l6 = this.binding;
        if (l6 == null) {
            C1346t.w("binding");
            l6 = null;
        }
        TextView mobileOrderText3 = l6.A;
        C1346t.e(mobileOrderText3, "mobileOrderText");
        mobileOrderText3.setOnClickListener(new e(mobileOrderText3, this));
        L0 l7 = this.binding;
        if (l7 == null) {
            C1346t.w("binding");
            l7 = null;
        }
        View photoDivider = l7.B;
        C1346t.e(photoDivider, "photoDivider");
        L0 l8 = this.binding;
        if (l8 == null) {
            C1346t.w("binding");
            l8 = null;
        }
        TextView premierAccessText3 = l8.D;
        C1346t.e(premierAccessText3, "premierAccessText");
        if (premierAccessText3.getVisibility() != 0) {
            L0 l10 = this.binding;
            if (l10 == null) {
                C1346t.w("binding");
                l10 = null;
            }
            TextView mobileOrderText4 = l10.A;
            C1346t.e(mobileOrderText4, "mobileOrderText");
            if (mobileOrderText4.getVisibility() != 0) {
                z2 = false;
            }
        }
        photoDivider.setVisibility(z2 ? 0 : 8);
        L0 l11 = this.binding;
        if (l11 == null) {
            C1346t.w("binding");
        } else {
            l0 = l11;
        }
        TextView photoText = l0.C;
        C1346t.e(photoText, "photoText");
        photoText.setOnClickListener(new c());
        X2().w1("Agreements");
        w7.d.a.k(this, w7.b.E0);
    }
}
