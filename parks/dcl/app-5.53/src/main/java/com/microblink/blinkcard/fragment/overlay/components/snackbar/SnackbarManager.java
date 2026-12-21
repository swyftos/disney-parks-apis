package com.microblink.blinkcard.fragment.overlay.components.snackbar;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.microblink.blinkcard.fragment.overlay.components.statusmsg.StatusTextStyler;
import com.microblink.blinkcard.library.R;
import com.microblink.blinkcard.resources.Layouts;
import com.newrelic.agent.android.logging.MessageValidator;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class SnackbarManager {
    private final Handler IlIllIlIIl;
    private boolean IllIIIllII;
    private final Runnable llIIIlllll;
    private final ViewSwitcher llIIlIlIIl;

    public SnackbarManager(ViewSwitcher viewSwitcher, String str, Drawable drawable, StatusTextStyler statusTextStyler, int i, int i2) {
        this.IlIllIlIIl = new Handler(Looper.getMainLooper());
        this.IllIIIllII = false;
        this.llIIIlllll = new Runnable() { // from class: com.microblink.blinkcard.fragment.overlay.components.snackbar.SnackbarManager$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.IllIIIllII();
            }
        };
        this.llIIlIlIIl = viewSwitcher;
        Context context = viewSwitcher.getContext();
        viewSwitcher.removeAllViews();
        viewSwitcher.addView(new View(context), new ViewGroup.LayoutParams(0, 0));
        View viewInflate = LayoutInflater.from(context).inflate(Layouts.lIlIIIIlIl, (ViewGroup) viewSwitcher, false);
        viewSwitcher.addView(viewInflate);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tvSnackbarMessage);
        textView.setText(str);
        textView.setBackground(drawable);
        statusTextStyler.applyStyle(textView);
        viewSwitcher.setInAnimation(AnimationUtils.loadAnimation(context, i));
        viewSwitcher.setOutAnimation(AnimationUtils.loadAnimation(context, i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void IlIllIlIIl() {
        this.llIIlIlIIl.setDisplayedChild(0);
    }

    private void IllIIIIllI() {
        this.IllIIIllII = true;
        this.IlIllIlIIl.post(new Runnable() { // from class: com.microblink.blinkcard.fragment.overlay.components.snackbar.SnackbarManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.llIIIlllll();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void llIIIlllll() {
        this.llIIlIlIIl.setDisplayedChild(1);
        this.llIIlIlIIl.findViewById(R.id.tvSnackbarMessage).sendAccessibilityEvent(MessageValidator.MAX_MESSAGE_LEN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: llIIlIlIIl, reason: merged with bridge method [inline-methods] */
    public void IllIIIllII() {
        this.IllIIIllII = false;
        this.IlIllIlIIl.post(new Runnable() { // from class: com.microblink.blinkcard.fragment.overlay.components.snackbar.SnackbarManager$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.IlIllIlIIl();
            }
        });
    }

    public void hideSnackbar() {
        this.IlIllIlIIl.removeCallbacks(this.llIIIlllll);
        IllIIIllII();
    }

    public boolean isSnackbarShown() {
        return this.IllIIIllII;
    }

    public void showSnackbar() {
        this.IlIllIlIIl.removeCallbacks(this.llIIIlllll);
        IllIIIIllI();
        this.IlIllIlIIl.postDelayed(this.llIIIlllll, 5000L);
    }

    public SnackbarManager(ViewSwitcher viewSwitcher, String str, Drawable drawable, StatusTextStyler statusTextStyler) {
        this(viewSwitcher, str, drawable, statusTextStyler, R.anim.mb_snackbar_in, R.anim.mb_snackbar_out);
    }
}
