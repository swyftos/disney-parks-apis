package androidx.emoji2.text;

import android.text.TextPaint;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class d implements e.InterfaceC0104e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal<StringBuilder> f7881b = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextPaint f7882a;

    d() {
        TextPaint textPaint = new TextPaint();
        this.f7882a = textPaint;
        textPaint.setTextSize(10.0f);
    }

    private static StringBuilder b() {
        ThreadLocal<StringBuilder> threadLocal = f7881b;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        return threadLocal.get();
    }

    @Override // androidx.emoji2.text.e.InterfaceC0104e
    public boolean a(CharSequence charSequence, int i6, int i7, int i8) {
        StringBuilder sbB = b();
        sbB.setLength(0);
        while (i6 < i7) {
            sbB.append(charSequence.charAt(i6));
            i6++;
        }
        return m4.f.a(this.f7882a, sbB.toString());
    }
}
