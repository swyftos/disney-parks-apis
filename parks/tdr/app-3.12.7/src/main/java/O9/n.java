package O9;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p159m0.e0;
import p256t7.AbstractC4963h4;
import p311xa.K;
import p337za.G;

/* JADX INFO: compiled from: RideShotAutoPhotoConfirmDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R(\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013¨\u0006\u001b"}, d2 = {"LO9/n;", "Landroidx/fragment/app/o;", "<init>", "()V", "Landroid/view/View;", "O", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "C", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lkotlin/Function0;", "Lza/G;", "q", "LKa/a;", "R", "()LKa/a;", "Y", "(LKa/a;)V", "onClickHoldPhotos", "r", "Q", "W", "onClickDestroyPhotos", "s", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n extends DialogInterfaceOnCancelListenerC2316o {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onClickHoldPhotos = new Ka.a() { // from class: O9.l
        @Override // Ka.a
        public final Object invoke() {
            return n.V();
        }
    };

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onClickDestroyPhotos = new Ka.a() { // from class: O9.m
        @Override // Ka.a
        public final Object invoke() {
            return n.T();
        }
    };

    /* JADX INFO: renamed from: O9.n$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RideShotAutoPhotoConfirmDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"LO9/n$a;", "", "<init>", "()V", "", "imageUrl", "LO9/n;", "a", "(Ljava/lang/String;)LO9/n;", "TAG", "Ljava/lang/String;", "KEY_IMAGE_URL", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final n a(String imageUrl) {
            Bundle bundle = new Bundle();
            bundle.putString("key_image_url", imageUrl);
            n nVar = new n();
            nVar.setArguments(bundle);
            return nVar;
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
            n.this.w();
            n.this.R().invoke();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            n.this.w();
            n.this.Q().invoke();
        }
    }

    private final View O() {
        Bundle arguments = getArguments();
        C4448t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        AbstractC4963h4 abstractC4963h4D = AbstractC4963h4.D(getLayoutInflater());
        C4448t.e(abstractC4963h4D, "inflate(...)");
        String string = arguments.getString("key_image_url");
        if (string != null) {
            ImageView photoImage = abstractC4963h4D.f53462A;
            C4448t.e(photoImage, "photoImage");
            K.i(photoImage, string, 0, null, null, false, 30, null);
        }
        Button holdPhotosButton = abstractC4963h4D.f53466y;
        C4448t.e(holdPhotosButton, "holdPhotosButton");
        holdPhotosButton.setOnClickListener(new b());
        Button destroyPhotosButton = abstractC4963h4D.f53465x;
        C4448t.e(destroyPhotosButton, "destroyPhotosButton");
        destroyPhotosButton.setOnClickListener(new c());
        View viewO = abstractC4963h4D.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V() {
        return G.f62060a;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o
    public Dialog C(Bundle savedInstanceState) {
        super.C(savedInstanceState);
        Dialog dialog = new Dialog(requireContext());
        dialog.setContentView(O());
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            e0.b(window, false);
        }
        H(false);
        return dialog;
    }

    public final Ka.a<G> Q() {
        return this.onClickDestroyPhotos;
    }

    public final Ka.a<G> R() {
        return this.onClickHoldPhotos;
    }

    public final void W(Ka.a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onClickDestroyPhotos = aVar;
    }

    public final void Y(Ka.a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onClickHoldPhotos = aVar;
    }
}
