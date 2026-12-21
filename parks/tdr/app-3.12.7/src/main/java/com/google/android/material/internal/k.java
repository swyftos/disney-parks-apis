package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: TextDrawableHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f31255c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p151l5.d f31258f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextPaint f31253a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p151l5.f f31254b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f31256d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WeakReference<b> f31257e = new WeakReference<>(null);

    /* JADX INFO: compiled from: TextDrawableHelper.java */
    class a extends p151l5.f {
        a() {
        }

        @Override // p151l5.f
        public void a(int i10) {
            k.this.f31256d = true;
            b bVar = (b) k.this.f31257e.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // p151l5.f
        public void b(Typeface typeface, boolean z10) {
            if (z10) {
                return;
            }
            k.this.f31256d = true;
            b bVar = (b) k.this.f31257e.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    /* JADX INFO: compiled from: TextDrawableHelper.java */
    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public k(b bVar) {
        g(bVar);
    }

    private float c(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f31253a.measureText(charSequence, 0, charSequence.length());
    }

    public p151l5.d d() {
        return this.f31258f;
    }

    public TextPaint e() {
        return this.f31253a;
    }

    public float f(String str) {
        if (!this.f31256d) {
            return this.f31255c;
        }
        float fC = c(str);
        this.f31255c = fC;
        this.f31256d = false;
        return fC;
    }

    public void g(b bVar) {
        this.f31257e = new WeakReference<>(bVar);
    }

    public void h(p151l5.d dVar, Context context) {
        if (this.f31258f != dVar) {
            this.f31258f = dVar;
            if (dVar != null) {
                dVar.o(context, this.f31253a, this.f31254b);
                b bVar = this.f31257e.get();
                if (bVar != null) {
                    this.f31253a.drawableState = bVar.getState();
                }
                dVar.n(context, this.f31253a, this.f31254b);
                this.f31256d = true;
            }
            b bVar2 = this.f31257e.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public void i(boolean z10) {
        this.f31256d = z10;
    }

    public void j(Context context) {
        this.f31258f.n(context, this.f31253a, this.f31254b);
    }
}
