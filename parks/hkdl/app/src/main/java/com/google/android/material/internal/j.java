package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public class j {
    private float c;
    private float d;
    private ma0.d g;
    private final TextPaint a = new TextPaint(1);
    private final ma0.f b = new a();
    private boolean e = true;
    private WeakReference<b> f = new WeakReference<>(null);

    class a extends ma0.f {
        a() {
        }

        @Override // ma0.f
        public void a(int i) {
            j.this.e = true;
            b bVar = (b) j.this.f.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // ma0.f
        public void b(Typeface typeface, boolean z) {
            if (z) {
                return;
            }
            j.this.e = true;
            b bVar = (b) j.this.f.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public j(b bVar) {
        j(bVar);
    }

    private float c(String str) {
        if (str == null) {
            return 0.0f;
        }
        return Math.abs(this.a.getFontMetrics().ascent);
    }

    private float d(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.a.measureText(charSequence, 0, charSequence.length());
    }

    private void i(String str) {
        this.c = d(str);
        this.d = c(str);
        this.e = false;
    }

    public ma0.d e() {
        return this.g;
    }

    public float f(String str) {
        if (!this.e) {
            return this.d;
        }
        i(str);
        return this.d;
    }

    public TextPaint g() {
        return this.a;
    }

    public float h(String str) {
        if (!this.e) {
            return this.c;
        }
        i(str);
        return this.c;
    }

    public void j(b bVar) {
        this.f = new WeakReference<>(bVar);
    }

    public void k(ma0.d dVar, Context context) {
        if (this.g != dVar) {
            this.g = dVar;
            if (dVar != null) {
                dVar.q(context, this.a, this.b);
                b bVar = this.f.get();
                if (bVar != null) {
                    this.a.drawableState = bVar.getState();
                }
                dVar.p(context, this.a, this.b);
                this.e = true;
            }
            b bVar2 = this.f.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public void l(boolean z) {
        this.e = z;
    }

    public void m(boolean z) {
        this.e = z;
    }

    public void n(Context context) {
        this.g.p(context, this.a, this.b);
    }
}
