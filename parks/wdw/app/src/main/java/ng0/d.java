package ng0;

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
import wg0.g;

/* JADX INFO: loaded from: classes3.dex */
public class d {
    private final ViewSwitcher a;
    private final Handler b;
    private boolean c;
    private final Runnable d;

    public d(ViewSwitcher viewSwitcher, String str, Drawable drawable, og0.c cVar, int i, int i2) {
        this.b = new Handler(Looper.getMainLooper());
        this.c = false;
        this.d = new Runnable() { // from class: ng0.c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.f();
            }
        };
        this.a = viewSwitcher;
        Context context = viewSwitcher.getContext();
        viewSwitcher.removeAllViews();
        viewSwitcher.addView(new View(context), new ViewGroup.LayoutParams(0, 0));
        View viewInflate = LayoutInflater.from(context).inflate(ih0.a.f, (ViewGroup) viewSwitcher, false);
        viewSwitcher.addView(viewInflate);
        TextView textView = (TextView) viewInflate.findViewById(g.tvSnackbarMessage);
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
        this.b.post(new Runnable() { // from class: ng0.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.i();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        this.a.setDisplayedChild(1);
        this.a.findViewById(g.tvSnackbarMessage).sendAccessibilityEvent(32768);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void f() {
        this.c = false;
        this.b.post(new Runnable() { // from class: ng0.b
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

    public d(ViewSwitcher viewSwitcher, String str, Drawable drawable, og0.c cVar) {
        this(viewSwitcher, str, drawable, cVar, wg0.a.mb_snackbar_in, wg0.a.mb_snackbar_out);
    }
}
