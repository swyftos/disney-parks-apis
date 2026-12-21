package O9;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p159m0.e0;
import p256t7.AbstractC4945f4;
import p337za.w;

/* JADX INFO: compiled from: RideShotAutoLinkConfirmationDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"LO9/k;", "Landroidx/fragment/app/o;", "<init>", "()V", "Landroid/view/View;", "M", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "C", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "q", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class k extends DialogInterfaceOnCancelListenerC2316o {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: O9.k$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RideShotAutoLinkConfirmationDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\n¨\u0006\u0011"}, d2 = {"LO9/k$a;", "", "<init>", "()V", "", "ridePhotoNumber", "LO9/k;", "a", "(Ljava/lang/String;)LO9/k;", "TAG", "Ljava/lang/String;", "KEY_RIDE_PHOTO_NUMBER", "REQUEST_KEY", "RESULT_ACTION", "RESULT_RIDE_PHOTO_NUMBER", "ACTION_CONTACT", "ACTION_RESTORE_PHOTOS", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final k a(String ridePhotoNumber) {
            Bundle bundle = new Bundle();
            bundle.putString("key_ride_photo_number", ridePhotoNumber);
            k kVar = new k();
            kVar.setArguments(bundle);
            return kVar;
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
            k.this.w();
            k.this.getParentFragmentManager().y1("request_key_ride_shot_auto_link_confirmation_dialog_fragment", p106i0.d.a(w.a("result_action", "contact")));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Bundle f9643b;

        public c(Bundle bundle) {
            this.f9643b = bundle;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            k.this.w();
            k.this.getParentFragmentManager().y1("request_key_ride_shot_auto_link_confirmation_dialog_fragment", p106i0.d.a(w.a("result_action", "action_restore_photos"), w.a("result_ride_photo_number", this.f9643b.getString("key_ride_photo_number"))));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            k.this.w();
        }
    }

    private final View M() {
        Bundle arguments = getArguments();
        C4448t.d(arguments, "null cannot be cast to non-null type android.os.Bundle");
        AbstractC4945f4 abstractC4945f4D = AbstractC4945f4.D(getLayoutInflater());
        C4448t.e(abstractC4945f4D, "inflate(...)");
        Button contactButton = abstractC4945f4D.f53387x;
        C4448t.e(contactButton, "contactButton");
        contactButton.setOnClickListener(new b());
        Button restorePhotosButton = abstractC4945f4D.f53384A;
        C4448t.e(restorePhotosButton, "restorePhotosButton");
        restorePhotosButton.setOnClickListener(new c(arguments));
        Button closeButton = abstractC4945f4D.f53386w;
        C4448t.e(closeButton, "closeButton");
        closeButton.setOnClickListener(new d());
        View viewO = abstractC4945f4D.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o
    public Dialog C(Bundle savedInstanceState) {
        super.C(savedInstanceState);
        Dialog dialog = new Dialog(requireContext());
        dialog.setContentView(M());
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            e0.b(window, false);
        }
        H(false);
        return dialog;
    }
}
