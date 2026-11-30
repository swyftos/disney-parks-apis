package com.disney.wdpro.support.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import com.disney.wdpro.support.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB+\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\b\u0010\fJ\b\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/support/dialog/DisneyCustomDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "canCancel", "", "view", "Landroid/view/View;", "<init>", "(Landroid/content/Context;ZLandroid/view/View;)V", "styleId", "", "(Landroid/content/Context;ZLandroid/view/View;I)V", "show", "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DisneyCustomDialog extends Dialog {
    private boolean canCancel;
    private int styleId;
    private View view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisneyCustomDialog(Context context, boolean z, View view) {
        super(context, R.style.RoundedDialogStyle);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        this.canCancel = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisneyCustomDialog(Context context, boolean z, View view, int i) {
        super(context, R.style.RoundedDialogStyle);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        this.styleId = i;
        this.canCancel = z;
    }

    @Override // android.app.Dialog
    public void show() {
        setCanceledOnTouchOutside(this.canCancel);
        if (this.styleId != 0) {
            Window window = getWindow();
            if (window != null) {
                window.setGravity(17);
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setWindowAnimations(this.styleId);
            }
        }
        setContentView(this.view);
        super.show();
    }
}
