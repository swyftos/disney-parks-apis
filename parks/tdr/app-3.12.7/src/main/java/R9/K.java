package R9;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o;
import jp.tokyodisneyresort.portalapp.R$animator;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.ui.common.CircleProgressView;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC4927d4;

/* JADX INFO: compiled from: PhotoDownloadDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 *2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR*\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u0018\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R(\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R(\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006,"}, d2 = {"LR9/K;", "Landroidx/fragment/app/o;", "<init>", "()V", "Landroid/view/View;", "Q", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "C", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "value", "q", "I", "getMaxSize", "()I", "Z", "(I)V", "maxSize", "r", "getProgress", "d0", "progress", "Lkotlin/Function0;", "Lza/G;", "s", "LKa/a;", "T", "()LKa/a;", "b0", "(LKa/a;)V", "onCancel", "t", "V", "c0", "onCompleted", "Ljp/tokyodisneyresort/portalapp/ui/common/CircleProgressView;", "u", "Ljp/tokyodisneyresort/portalapp/ui/common/CircleProgressView;", "circleProgressView", "v", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class K extends DialogInterfaceOnCancelListenerC2316o {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int maxSize;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private int progress;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private Ka.a<p337za.G> onCancel = new Ka.a() { // from class: R9.I
        @Override // Ka.a
        public final Object invoke() {
            return K.W();
        }
    };

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private Ka.a<p337za.G> onCompleted = new Ka.a() { // from class: R9.J
        @Override // Ka.a
        public final Object invoke() {
            return K.Y();
        }
    };

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private CircleProgressView circleProgressView;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            K.this.T().invoke();
            K.this.w();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            K.this.V().invoke();
            K.this.w();
        }
    }

    private final View Q() {
        AbstractC4927d4 abstractC4927d4D = AbstractC4927d4.D(getLayoutInflater());
        C4448t.e(abstractC4927d4D, "inflate(...)");
        final ImageView imageCompletion = abstractC4927d4D.f53302z;
        C4448t.e(imageCompletion, "imageCompletion");
        final TextView textMessage = abstractC4927d4D.f53298B;
        C4448t.e(textMessage, "textMessage");
        final Button buttonPhotoDownload = abstractC4927d4D.f53299w;
        C4448t.e(buttonPhotoDownload, "buttonPhotoDownload");
        CircleProgressView circleProgressView = abstractC4927d4D.f53300x;
        this.circleProgressView = circleProgressView;
        if (circleProgressView != null) {
            circleProgressView.setMaxSize(this.maxSize);
            circleProgressView.setProgress(this.progress);
            circleProgressView.setOnCompletionListener(new Ka.a() { // from class: R9.H
                @Override // Ka.a
                public final Object invoke() {
                    return K.R(imageCompletion, this, textMessage, buttonPhotoDownload);
                }
            });
        }
        buttonPhotoDownload.setOnClickListener(new b());
        View viewO = abstractC4927d4D.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G R(ImageView imageView, K k10, TextView textView, Button button) {
        imageView.setVisibility(0);
        Context contextRequireContext = k10.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(contextRequireContext, R$animator.download_complete);
        animatorLoadAnimator.setTarget(imageView);
        animatorLoadAnimator.start();
        textView.setText(contextRequireContext.getText(R$string.label_photo_download_completion));
        button.setText(contextRequireContext.getString(R$string.label_photo_close));
        button.setBackground(p001a0.f.f(button.getResources(), R$drawable.background_button_primary, null));
        button.setTextColor(androidx.core.content.a.c(contextRequireContext, R$color.selector_button_text_blue));
        button.setOnClickListener(k10.new c());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G W() {
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G Y() {
        return p337za.G.f62060a;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o
    public Dialog C(Bundle savedInstanceState) {
        Dialog dialog = new Dialog(requireContext());
        dialog.setContentView(Q());
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            p159m0.e0.b(window, false);
        }
        H(false);
        return dialog;
    }

    public final Ka.a<p337za.G> T() {
        return this.onCancel;
    }

    public final Ka.a<p337za.G> V() {
        return this.onCompleted;
    }

    public final void Z(int i10) {
        if (this.maxSize == i10) {
            return;
        }
        this.maxSize = i10;
        CircleProgressView circleProgressView = this.circleProgressView;
        if (circleProgressView != null) {
            circleProgressView.setMaxSize(i10);
        }
    }

    public final void b0(Ka.a<p337za.G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onCancel = aVar;
    }

    public final void c0(Ka.a<p337za.G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onCompleted = aVar;
    }

    public final void d0(int i10) {
        if (this.progress == i10) {
            return;
        }
        this.progress = i10;
        CircleProgressView circleProgressView = this.circleProgressView;
        if (circleProgressView != null) {
            circleProgressView.setProgress(i10);
        }
    }
}
