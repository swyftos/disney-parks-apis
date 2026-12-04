package S9;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.common.CircleProgressView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import x7.f4;

/* JADX INFO: compiled from: PhotoDownloadDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 *2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR*\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u0018\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R(\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R(\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006,"}, d2 = {"LS9/K;", "Landroidx/fragment/app/o;", "<init>", "()V", "Landroid/view/View;", "R", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "C", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "value", "q", "I", "getMaxSize", "()I", "a0", "(I)V", "maxSize", "r", "getProgress", "d0", "progress", "Lkotlin/Function0;", "Lza/G;", "s", "LKa/a;", "V", "()LKa/a;", "b0", "(LKa/a;)V", "onCancel", "t", "X", "c0", "onCompleted", "Ljp/tokyodisneyresort/portalapp/ui/common/CircleProgressView;", "u", "Ljp/tokyodisneyresort/portalapp/ui/common/CircleProgressView;", "circleProgressView", "v", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class K extends androidx.fragment.app.o {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private int maxSize;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private int progress;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private Ka.a<p079za.G> onCancel = new Ka.a() { // from class: S9.I
        @Override // Ka.a
        public final Object invoke() {
            return K.Y();
        }
    };

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private Ka.a<p079za.G> onCompleted = new Ka.a() { // from class: S9.J
        @Override // Ka.a
        public final Object invoke() {
            return K.Z();
        }
    };

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private CircleProgressView circleProgressView;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            K.this.V().invoke();
            K.this.w();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            K.this.X().invoke();
            K.this.w();
        }
    }

    private final View R() {
        f4 f4VarD = f4.D(getLayoutInflater());
        C1346t.e(f4VarD, "inflate(...)");
        final ImageView imageCompletion = f4VarD.z;
        C1346t.e(imageCompletion, "imageCompletion");
        final TextView textMessage = f4VarD.B;
        C1346t.e(textMessage, "textMessage");
        final Button buttonPhotoDownload = f4VarD.w;
        C1346t.e(buttonPhotoDownload, "buttonPhotoDownload");
        CircleProgressView circleProgressView = f4VarD.x;
        this.circleProgressView = circleProgressView;
        if (circleProgressView != null) {
            circleProgressView.setMaxSize(this.maxSize);
            circleProgressView.setProgress(this.progress);
            circleProgressView.setOnCompletionListener(new Ka.a() { // from class: S9.H
                @Override // Ka.a
                public final Object invoke() {
                    return K.S(imageCompletion, this, textMessage, buttonPhotoDownload);
                }
            });
        }
        buttonPhotoDownload.setOnClickListener(new b());
        View viewO = f4VarD.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G S(ImageView imageView, K k, TextView textView, Button button) {
        imageView.setVisibility(0);
        Context contextRequireContext = k.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(contextRequireContext, R.animator.download_complete);
        animatorLoadAnimator.setTarget(imageView);
        animatorLoadAnimator.start();
        textView.setText(contextRequireContext.getText(R.string.label_photo_download_completion));
        button.setText(contextRequireContext.getString(R.string.label_photo_close));
        button.setBackground(b0.f.f(button.getResources(), R.drawable.background_button_primary, (Resources.Theme) null));
        button.setTextColor(androidx.core.content.a.c(contextRequireContext, R.color.selector_button_text_blue));
        button.setOnClickListener(k.new c());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G Y() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G Z() {
        return p079za.G.a;
    }

    public Dialog C(Bundle savedInstanceState) {
        Dialog dialog = new Dialog(requireContext());
        dialog.setContentView(R());
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            n0.e0.b(window, false);
        }
        J(false);
        return dialog;
    }

    public final Ka.a<p079za.G> V() {
        return this.onCancel;
    }

    public final Ka.a<p079za.G> X() {
        return this.onCompleted;
    }

    public final void a0(int i) {
        if (this.maxSize == i) {
            return;
        }
        this.maxSize = i;
        CircleProgressView circleProgressView = this.circleProgressView;
        if (circleProgressView != null) {
            circleProgressView.setMaxSize(i);
        }
    }

    public final void b0(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onCancel = aVar;
    }

    public final void c0(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onCompleted = aVar;
    }

    public final void d0(int i) {
        if (this.progress == i) {
            return;
        }
        this.progress = i;
        CircleProgressView circleProgressView = this.circleProgressView;
        if (circleProgressView != null) {
            circleProgressView.setProgress(i);
        }
    }
}
