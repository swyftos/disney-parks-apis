package jg0;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Handler;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import wg0.d;
import wg0.f;
import yg0.b;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    private TextView a;
    private final Handler b = new Handler();

    /* JADX INFO: renamed from: jg0.a$a, reason: collision with other inner class name */
    public class C0181a implements gh0.a {

        /* JADX INFO: renamed from: jg0.a$a$a, reason: collision with other inner class name */
        public class RunnableC0182a implements Runnable {
            final /* synthetic */ String a;

            RunnableC0182a(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.this.a == null || a.this.a.getText().equals(this.a)) {
                    return;
                }
                a.this.a.setText(this.a);
            }
        }

        C0181a() {
        }

        @Override // gh0.a
        public void a(String str) {
            a.this.b.post(new RunnableC0182a(str));
        }
    }

    @SuppressLint({"RtlHardcoded"})
    public void b(Activity activity, ViewGroup viewGroup, b bVar) {
        ViewGroup.LayoutParams layoutParams;
        TextView textView = new TextView(activity);
        this.a = textView;
        textView.setGravity(21);
        this.a.setBackgroundResource(f.mb_rounded_border);
        this.a.setPadding(6, 6, 6, 6);
        this.a.setTextColor(activity.getResources().getColor(d.mb_status_foreground));
        this.a.setTextSize(14.0f);
        this.a.setVisibility(0);
        if (viewGroup instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(13);
            layoutParams = layoutParams2;
        } else {
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams3.gravity = 17;
            layoutParams = layoutParams3;
        }
        viewGroup.addView(this.a, layoutParams);
        bVar.j(new C0181a());
    }
}
