package p256t7;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.ClearEditTextView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: ActivityJoinGroupIdBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class I extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final OlcToolbar f52187A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ConstraintLayout f52188w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ClearEditTextView f52189x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f52190y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Button f52191z;

    protected I(Object obj, View view, int i10, ConstraintLayout constraintLayout, ClearEditTextView clearEditTextView, TextView textView, Button button, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f52188w = constraintLayout;
        this.f52189x = clearEditTextView;
        this.f52190y = textView;
        this.f52191z = button;
        this.f52187A = olcToolbar;
    }
}
