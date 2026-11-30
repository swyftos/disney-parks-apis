package androidx.emoji2.text;

import android.text.TextPaint;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class d implements e.InterfaceC0107e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal<StringBuilder> f7919b = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextPaint f7920a;

    d() {
        TextPaint textPaint = new TextPaint();
        this.f7920a = textPaint;
        textPaint.setTextSize(10.0f);
    }

    private static StringBuilder b() {
        ThreadLocal<StringBuilder> threadLocal = f7919b;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        return threadLocal.get();
    }

    @Override // androidx.emoji2.text.e.InterfaceC0107e
    public boolean a(CharSequence charSequence, int i6, int i7, int i8) {
        StringBuilder sbB = b();
        sbB.setLength(0);
        while (i6 < i7) {
            sbB.append(charSequence.charAt(i6));
            i6++;
        }
        return i4.f.a(this.f7920a, sbB.toString());
    }
}
