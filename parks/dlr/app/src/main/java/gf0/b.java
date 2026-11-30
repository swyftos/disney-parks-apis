package gf0;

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
import com.newrelic.agent.android.logging.MessageValidator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class b {
    private final TextSwitcher a;
    private CharSequence b;
    private CharSequence c;
    private final AtomicBoolean d;
    private boolean e;
    private final Handler f;
    private boolean g;
    private boolean h;
    private final Animation i;
    private final Animation j;
    private final Runnable k;

    public class a implements ViewSwitcher.ViewFactory {
        final /* synthetic */ Context a;
        final /* synthetic */ c b;

        a(Context context, c cVar) {
            this.a = context;
            this.b = cVar;
        }

        @Override // android.widget.ViewSwitcher.ViewFactory
        public View makeView() {
            TextView textView = new TextView(this.a);
            textView.setGravity(17);
            this.b.a(textView);
            return textView;
        }
    }

    public b(TextSwitcher textSwitcher, c cVar, int i, int i2) {
        this.b = null;
        this.c = null;
        this.d = new AtomicBoolean(false);
        this.e = true;
        this.f = new Handler(Looper.getMainLooper());
        this.g = false;
        this.h = false;
        this.k = new Runnable() { // from class: gf0.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b();
            }
        };
        this.a = textSwitcher;
        Context context = textSwitcher.getContext();
        textSwitcher.setFactory(new a(context, cVar));
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, i);
        this.j = animationLoadAnimation;
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, i2);
        this.i = animationLoadAnimation2;
        if (this.h) {
            return;
        }
        animationLoadAnimation2.setStartOffset(animationLoadAnimation.getDuration() + 150);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (!this.c.equals(this.b)) {
            if (this.b != null) {
                this.a.setText(this.c);
            } else {
                this.a.setCurrentText(this.c);
            }
            this.b = this.c;
        }
        this.d.set(false);
        if (TextUtils.isEmpty(this.b)) {
            this.a.setVisibility(4);
            return;
        }
        this.a.setVisibility(0);
        if (this.a.getCurrentView().isAccessibilityFocused()) {
            return;
        }
        this.a.getCurrentView().sendAccessibilityEvent(MessageValidator.MAX_MESSAGE_LEN);
    }

    private void c(CharSequence charSequence, boolean z) {
        if (this.e) {
            CharSequence charSequence2 = this.b;
            if (charSequence2 == null) {
                z = true;
            }
            this.c = charSequence;
            if (z) {
                this.f.removeCallbacks(this.k);
                this.f.post(this.k);
            } else {
                if (charSequence.equals(charSequence2) || !this.d.compareAndSet(false, true)) {
                    return;
                }
                this.f.postDelayed(this.k, 1500L);
            }
        }
    }

    public void d(boolean z) {
        this.g = z;
        if (z) {
            this.a.setInAnimation(this.i);
            this.a.setOutAnimation(this.j);
        } else {
            this.a.setInAnimation(null);
            this.a.setOutAnimation(null);
        }
    }

    public void e(String str) {
        c(str, false);
    }

    public void f(CharSequence charSequence) {
        c(charSequence, true);
    }

    public b(TextSwitcher textSwitcher, c cVar) {
        this(textSwitcher, cVar, of0.a.a, of0.a.b);
    }
}
