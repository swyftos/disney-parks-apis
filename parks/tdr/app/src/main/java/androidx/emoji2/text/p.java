package androidx.emoji2.text;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: compiled from: UnprecomputeTextOnModificationSpannable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class p implements Spannable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f9120a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Spannable f9121b;

    /* JADX INFO: compiled from: UnprecomputeTextOnModificationSpannable.java */
    private static class a {
        static IntStream a(CharSequence charSequence) {
            return charSequence.chars();
        }

        static IntStream b(CharSequence charSequence) {
            return charSequence.codePoints();
        }
    }

    /* JADX INFO: compiled from: UnprecomputeTextOnModificationSpannable.java */
    static class b {
        b() {
        }

        boolean a(CharSequence charSequence) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: UnprecomputeTextOnModificationSpannable.java */
    static class c extends b {
        c() {
        }

        @Override // androidx.emoji2.text.p.b
        boolean a(CharSequence charSequence) {
            return (charSequence instanceof PrecomputedText) || (charSequence instanceof p057l0.c);
        }
    }

    p(Spannable spannable) {
        this.f9121b = spannable;
    }

    private void a() {
        Spannable spannable = this.f9121b;
        if (!this.f9120a && c().a(spannable)) {
            this.f9121b = new SpannableString(spannable);
        }
        this.f9120a = true;
    }

    static b c() {
        return new c();
    }

    Spannable b() {
        return this.f9121b;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i5) {
        return this.f9121b.charAt(i5);
    }

    @Override // java.lang.CharSequence
    public IntStream chars() {
        return a.a(this.f9121b);
    }

    @Override // java.lang.CharSequence
    public IntStream codePoints() {
        return a.b(this.f9121b);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f9121b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f9121b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f9121b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i5, int i6, Class<T> cls) {
        return (T[]) this.f9121b.getSpans(i5, i6, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f9121b.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i5, int i6, Class cls) {
        return this.f9121b.nextSpanTransition(i5, i6, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        a();
        this.f9121b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i5, int i6, int i7) {
        a();
        this.f9121b.setSpan(obj, i5, i6, i7);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i5, int i6) {
        return this.f9121b.subSequence(i5, i6);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f9121b.toString();
    }

    p(CharSequence charSequence) {
        this.f9121b = new SpannableString(charSequence);
    }
}
