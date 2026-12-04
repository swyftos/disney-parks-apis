package P9;

import U7.J;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import n0.e0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.l4;

/* JADX INFO: compiled from: RideShotPhotoConfirmDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R(\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013¨\u0006\u001b"}, d2 = {"LP9/q;", "Landroidx/fragment/app/o;", "<init>", "()V", "Landroid/view/View;", "Q", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "C", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lkotlin/Function0;", "Lza/G;", "q", "LKa/a;", "S", "()LKa/a;", "Z", "(LKa/a;)V", "onClickOk", "r", "R", "Y", "onCancel", "s", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class q extends androidx.fragment.app.o {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private Ka.a<G> onClickOk = new Ka.a() { // from class: P9.o
        @Override // Ka.a
        public final Object invoke() {
            return q.X();
        }
    };

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private Ka.a<G> onCancel = new Ka.a() { // from class: P9.p
        @Override // Ka.a
        public final Object invoke() {
            return q.V();
        }
    };

    /* JADX INFO: renamed from: P9.q$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RideShotPhotoConfirmDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"LP9/q$a;", "", "<init>", "()V", "", "imageUrl", "LP9/q;", "a", "(Ljava/lang/String;)LP9/q;", "TAG", "Ljava/lang/String;", "KEY_IMAGE_URL", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final q a(String imageUrl) {
            Bundle bundle = new Bundle();
            bundle.putString("key_image_url", imageUrl);
            q qVar = new q();
            qVar.setArguments(bundle);
            return qVar;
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
            q.this.w();
            q.this.S().invoke();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            q.this.w();
            q.this.R().invoke();
        }
    }

    private final View Q() {
        Bundle arguments = getArguments();
        C1346t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        l4 l4VarD = l4.D(getLayoutInflater());
        C1346t.e(l4VarD, "inflate(...)");
        String string = arguments.getString("key_image_url");
        if (string != null) {
            ImageView photoImage = l4VarD.A;
            C1346t.e(photoImage, "photoImage");
            J.i(photoImage, string, 0, null, null, false, 30, null);
        }
        Button okButton = l4VarD.z;
        C1346t.e(okButton, "okButton");
        okButton.setOnClickListener(new b());
        Button cancelButton = l4VarD.w;
        C1346t.e(cancelButton, "cancelButton");
        cancelButton.setOnClickListener(new c());
        View viewO = l4VarD.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X() {
        return G.a;
    }

    public Dialog C(Bundle savedInstanceState) {
        super.C(savedInstanceState);
        Dialog dialog = new Dialog(requireContext());
        dialog.setContentView(Q());
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            e0.b(window, false);
        }
        J(false);
        return dialog;
    }

    public final Ka.a<G> R() {
        return this.onCancel;
    }

    public final Ka.a<G> S() {
        return this.onClickOk;
    }

    public final void Y(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onCancel = aVar;
    }

    public final void Z(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickOk = aVar;
    }
}
