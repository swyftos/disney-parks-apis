package com.microblink.blinkcard.fragment.overlay.components.statusmsg;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.microblink.blinkcard.library.R;
import com.newrelic.agent.android.logging.MessageValidator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class StatusTextManager {
    private boolean IIlIIIllIl;
    private CharSequence IlIllIlIIl;
    private final Runnable IlIllIlllI;
    private boolean IllIIIIllI;
    private CharSequence IllIIIllII;
    private final Animation lIIIIIllll;
    private final Handler lIlIIIIlIl;
    private final AtomicBoolean llIIIlllll;
    private boolean llIIlIIlll;
    private final TextSwitcher llIIlIlIIl;
    private final Animation lllIIIlIlI;

    public StatusTextManager(TextSwitcher textSwitcher, final StatusTextStyler statusTextStyler, int i, int i2) {
        this.IlIllIlIIl = null;
        this.IllIIIllII = null;
        this.llIIIlllll = new AtomicBoolean(false);
        this.IllIIIIllI = true;
        this.lIlIIIIlIl = new Handler(Looper.getMainLooper());
        this.llIIlIIlll = false;
        this.IIlIIIllIl = false;
        this.IlIllIlllI = new Runnable() { // from class: com.microblink.blinkcard.fragment.overlay.components.statusmsg.StatusTextManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.llIIlIlIIl();
            }
        };
        this.llIIlIlIIl = textSwitcher;
        final Context context = textSwitcher.getContext();
        textSwitcher.setFactory(new ViewSwitcher.ViewFactory() { // from class: com.microblink.blinkcard.fragment.overlay.components.statusmsg.StatusTextManager.1
            @Override // android.widget.ViewSwitcher.ViewFactory
            public View makeView() {
                TextView textView = new TextView(context);
                textView.setGravity(17);
                statusTextStyler.applyStyle(textView);
                return textView;
            }
        });
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, i);
        this.lllIIIlIlI = animationLoadAnimation;
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, i2);
        this.lIIIIIllll = animationLoadAnimation2;
        if (this.IIlIIIllIl) {
            return;
        }
        animationLoadAnimation2.setStartOffset(animationLoadAnimation.getDuration() + 150);
    }

    private void llIIlIlIIl(CharSequence charSequence, boolean z) {
        if (this.IllIIIIllI) {
            CharSequence charSequence2 = this.IlIllIlIIl;
            if (charSequence2 == null) {
                z = true;
            }
            this.IllIIIllII = charSequence;
            if (z) {
                this.lIlIIIIlIl.removeCallbacks(this.IlIllIlllI);
                this.lIlIIIIlIl.post(this.IlIllIlllI);
            } else {
                if (charSequence.equals(charSequence2) || !this.llIIIlllll.compareAndSet(false, true)) {
                    return;
                }
                this.lIlIIIIlIl.postDelayed(this.IlIllIlllI, 1500L);
            }
        }
    }

    public void setShouldAnimate(boolean z) {
        this.llIIlIIlll = z;
        if (z) {
            this.llIIlIlIIl.setInAnimation(this.lIIIIIllll);
            this.llIIlIlIIl.setOutAnimation(this.lllIIIlIlI);
        } else {
            this.llIIlIlIIl.setInAnimation(null);
            this.llIIlIlIIl.setOutAnimation(null);
        }
    }

    public void setSimultaneouslyStartAnimations(boolean z) {
        this.IIlIIIllIl = z;
        if (z) {
            this.lIIIIIllll.setStartOffset(0L);
        } else {
            this.lIIIIIllll.setStartOffset(this.lllIIIlIlI.getDuration() + 150);
        }
    }

    public void setStatusMessagesEnabled(boolean z) {
        this.IllIIIIllI = z;
        if (z) {
            this.llIIlIlIIl.setVisibility(0);
        } else {
            this.llIIlIlIIl.setVisibility(4);
        }
    }

    public boolean shouldAnimate() {
        return this.llIIlIIlll;
    }

    public void updateStatus(int i) {
        if (i == 0) {
            updateStatus("");
        } else {
            updateStatus(this.llIIlIlIIl.getContext().getString(i));
        }
    }

    public void updateStatusImmediately(int i) {
        if (i == 0) {
            updateStatusImmediately("");
        } else {
            updateStatusImmediately(this.llIIlIlIIl.getContext().getString(i));
        }
    }

    public void updateStatus(String str) {
        llIIlIlIIl(str, false);
    }

    public void updateStatusImmediately(CharSequence charSequence) {
        llIIlIlIIl(charSequence, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void llIIlIlIIl() {
        if (!this.IllIIIllII.equals(this.IlIllIlIIl)) {
            if (this.IlIllIlIIl != null) {
                this.llIIlIlIIl.setText(this.IllIIIllII);
            } else {
                this.llIIlIlIIl.setCurrentText(this.IllIIIllII);
            }
            this.IlIllIlIIl = this.IllIIIllII;
        }
        this.llIIIlllll.set(false);
        if (TextUtils.isEmpty(this.IlIllIlIIl)) {
            this.llIIlIlIIl.setVisibility(4);
            return;
        }
        this.llIIlIlIIl.setVisibility(0);
        if (this.llIIlIlIIl.getCurrentView().isAccessibilityFocused()) {
            return;
        }
        this.llIIlIlIIl.getCurrentView().sendAccessibilityEvent(MessageValidator.MAX_MESSAGE_LEN);
    }

    public StatusTextManager(TextSwitcher textSwitcher, StatusTextStyler statusTextStyler) {
        this(textSwitcher, statusTextStyler, R.anim.mb_hide_text, R.anim.mb_show_text);
    }
}
