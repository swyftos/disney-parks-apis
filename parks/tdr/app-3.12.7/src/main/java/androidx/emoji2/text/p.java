package androidx.emoji2.text;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: compiled from: UnprecomputeTextOnModificationSpannable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class p implements Spannable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f18472a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Spannable f18473b;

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
            return (charSequence instanceof PrecomputedText) || (charSequence instanceof p132k0.c);
        }
    }

    p(Spannable spannable) {
        this.f18473b = spannable;
    }

    private void a() {
        Spannable spannable = this.f18473b;
        if (!this.f18472a && c().a(spannable)) {
            this.f18473b = new SpannableString(spannable);
        }
        this.f18472a = true;
    }

    static b c() {
        return new c();
    }

    Spannable b() {
        return this.f18473b;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i10) {
        return this.f18473b.charAt(i10);
    }

    @Override // java.lang.CharSequence
    public IntStream chars() {
        return a.a(this.f18473b);
    }

    @Override // java.lang.CharSequence
    public IntStream codePoints() {
        return a.b(this.f18473b);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f18473b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f18473b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f18473b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        return (T[]) this.f18473b.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f18473b.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f18473b.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        a();
        this.f18473b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i10, int i11, int i12) {
        a();
        this.f18473b.setSpan(obj, i10, i11, i12);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i10, int i11) {
        return this.f18473b.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f18473b.toString();
    }

    p(CharSequence charSequence) {
        this.f18473b = new SpannableString(charSequence);
    }
}
