package p256t7;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.UserIdEditLayout;
import jp.tokyodisneyresort.portalapp.ui.common.UserPasswordEditLayout;

/* JADX INFO: compiled from: ActivityLoginBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class K extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final UserIdEditLayout f52288A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final Button f52289B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final UserPasswordEditLayout f52290C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final OlcToolbar f52291D;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ConstraintLayout f52292w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ImageView f52293x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Guideline f52294y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Guideline f52295z;

    protected K(Object obj, View view, int i10, ConstraintLayout constraintLayout, ImageView imageView, Guideline guideline, Guideline guideline2, UserIdEditLayout userIdEditLayout, Button button, UserPasswordEditLayout userPasswordEditLayout, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f52292w = constraintLayout;
        this.f52293x = imageView;
        this.f52294y = guideline;
        this.f52295z = guideline2;
        this.f52288A = userIdEditLayout;
        this.f52289B = button;
        this.f52290C = userPasswordEditLayout;
        this.f52291D = olcToolbar;
    }
}
