package androidx.browser.browseractions;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.MotionEvent;
import android.view.View;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Deprecated
class BrowserActionsFallbackMenuDialog extends Dialog {
    private static final long ENTER_ANIMATION_DURATION_MS = 250;
    private static final long EXIT_ANIMATION_DURATION_MS = 150;
    private final View mContentView;

    static /* synthetic */ void access$001(BrowserActionsFallbackMenuDialog r0) {
        super.dismiss();
    }

    BrowserActionsFallbackMenuDialog(Context r1, View r2) {
        super(r1);
        this.mContentView = r2;
    }

    @Override // android.app.Dialog
    public void show() {
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        startAnimation(true);
        super.show();
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent r1) {
        if (r1.getAction() != 0) goto L6;
        dismiss();
        return true;
    L6:
        return false;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        startAnimation(false);
    }

    private void startAnimation(final boolean r6) {
        float r0 = 0.0f;
        if (r6 == false) goto L5;
        float r2 = 0.0f;
    L6:
        if (r6 == false) goto L8;
        r0 = 1.0f;
    L8:
        if (r6 == false) goto L10;
        long r3 = ENTER_ANIMATION_DURATION_MS;
    L11:
        this.mContentView.setScaleX(r2);
        this.mContentView.setScaleY(r2);
        this.mContentView.animate().scaleX(r0).scaleY(r0).setDuration(r3).setInterpolator(new LinearOutSlowInInterpolator()).setListener(new AnonymousClass1(this, r6)).start();
        return;
    L10:
        r3 = EXIT_ANIMATION_DURATION_MS;
        goto L11
    L5:
        r2 = 1.0f;
        goto L6
    }
}
