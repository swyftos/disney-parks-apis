package androidx.emoji2.text;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes.dex */
class q implements Spannable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f7792a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Spannable f7793b;

    private static class a {
        static IntStream a(CharSequence charSequence) {
            return charSequence.chars();
        }

        static IntStream b(CharSequence charSequence) {
            return charSequence.codePoints();
        }
    }

    static class b {
        b() {
        }

        boolean a(CharSequence charSequence) {
            throw null;
        }
    }

    static class c extends b {
        c() {
        }

        @Override // androidx.emoji2.text.q.b
        boolean a(CharSequence charSequence) {
            return (charSequence instanceof PrecomputedText) || (charSequence instanceof v4.c);
        }
    }

    q(Spannable spannable) {
        this.f7793b = spannable;
    }

    private void a() {
        Spannable spannable = this.f7793b;
        if (!this.f7792a && c().a(spannable)) {
            this.f7793b = new SpannableString(spannable);
        }
        this.f7792a = true;
    }

    static b c() {
        return new c();
    }

    Spannable b() {
        return this.f7793b;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i6) {
        return this.f7793b.charAt(i6);
    }

    @Override // java.lang.CharSequence
    public IntStream chars() {
        return a.a(this.f7793b);
    }

    @Override // java.lang.CharSequence
    public IntStream codePoints() {
        return a.b(this.f7793b);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f7793b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f7793b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f7793b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i6, int i7, Class<T> cls) {
        return (T[]) this.f7793b.getSpans(i6, i7, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f7793b.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i6, int i7, Class cls) {
        return this.f7793b.nextSpanTransition(i6, i7, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        a();
        this.f7793b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i6, int i7, int i8) {
        a();
        this.f7793b.setSpan(obj, i6, i7, i8);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i6, int i7) {
        return this.f7793b.subSequence(i6, i7);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f7793b.toString();
    }

    q(CharSequence charSequence) {
        this.f7793b = new SpannableString(charSequence);
    }
}
