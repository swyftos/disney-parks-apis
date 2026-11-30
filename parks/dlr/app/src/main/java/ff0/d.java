package ff0;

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
import com.newrelic.agent.android.logging.MessageValidator;
import of0.g;

/* JADX INFO: loaded from: classes8.dex */
public class d {
    private final ViewSwitcher a;
    private final Handler b;
    private boolean c;
    private final Runnable d;

    public d(ViewSwitcher viewSwitcher, String str, Drawable drawable, gf0.c cVar, int i, int i2) {
        this.b = new Handler(Looper.getMainLooper());
        this.c = false;
        this.d = new Runnable() { // from class: ff0.c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.f();
            }
        };
        this.a = viewSwitcher;
        Context context = viewSwitcher.getContext();
        viewSwitcher.removeAllViews();
        viewSwitcher.addView(new View(context), new ViewGroup.LayoutParams(0, 0));
        View viewInflate = LayoutInflater.from(context).inflate(ag0.a.f, (ViewGroup) viewSwitcher, false);
        viewSwitcher.addView(viewInflate);
        TextView textView = (TextView) viewInflate.findViewById(g.N);
        textView.setText(str);
        textView.setBackground(drawable);
        cVar.a(textView);
        viewSwitcher.setInAnimation(AnimationUtils.loadAnimation(context, i));
        viewSwitcher.setOutAnimation(AnimationUtils.loadAnimation(context, i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        this.a.setDisplayedChild(0);
    }

    private void e() {
        this.c = true;
        this.b.post(new Runnable() { // from class: ff0.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.i();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        this.a.setDisplayedChild(1);
        this.a.findViewById(g.N).sendAccessibilityEvent(MessageValidator.MAX_MESSAGE_LEN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void f() {
        this.c = false;
        this.b.post(new Runnable() { // from class: ff0.b
            @Override // java.lang.Runnable
            public final void run() {
                this.a.d();
            }
        });
    }

    public void g() {
        this.b.removeCallbacks(this.d);
        f();
    }

    public boolean h() {
        return this.c;
    }

    public void k() {
        this.b.removeCallbacks(this.d);
        e();
        this.b.postDelayed(this.d, 5000L);
    }

    public d(ViewSwitcher viewSwitcher, String str, Drawable drawable, gf0.c cVar) {
        this(viewSwitcher, str, drawable, cVar, of0.a.c, of0.a.d);
    }
}
