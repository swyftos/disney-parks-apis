package p132k0;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: compiled from: PrecomputedTextCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class c implements Spannable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f46982c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Spannable f46983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PrecomputedText f46984b;

    /* JADX INFO: compiled from: PrecomputedTextCompat.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextPaint f46985a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextDirectionHeuristic f46986b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f46987c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f46988d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final PrecomputedText.Params f46989e;

        public a(PrecomputedText.Params params) {
            this.f46985a = params.getTextPaint();
            this.f46986b = params.getTextDirection();
            this.f46987c = params.getBreakStrategy();
            this.f46988d = params.getHyphenationFrequency();
            this.f46989e = params;
        }

        public boolean a(a aVar) {
            if (this.f46987c != aVar.b() || this.f46988d != aVar.c() || this.f46985a.getTextSize() != aVar.e().getTextSize() || this.f46985a.getTextScaleX() != aVar.e().getTextScaleX() || this.f46985a.getTextSkewX() != aVar.e().getTextSkewX() || this.f46985a.getLetterSpacing() != aVar.e().getLetterSpacing() || !TextUtils.equals(this.f46985a.getFontFeatureSettings(), aVar.e().getFontFeatureSettings()) || this.f46985a.getFlags() != aVar.e().getFlags() || !this.f46985a.getTextLocales().equals(aVar.e().getTextLocales())) {
                return false;
            }
            if (this.f46985a.getTypeface() == null) {
                return aVar.e().getTypeface() == null;
            }
            return this.f46985a.getTypeface().equals(aVar.e().getTypeface());
        }

        public int b() {
            return this.f46987c;
        }

        public int c() {
            return this.f46988d;
        }

        public TextDirectionHeuristic d() {
            return this.f46986b;
        }

        public TextPaint e() {
            return this.f46985a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return a(aVar) && this.f46986b == aVar.d();
        }

        public int hashCode() {
            return p146l0.c.b(Float.valueOf(this.f46985a.getTextSize()), Float.valueOf(this.f46985a.getTextScaleX()), Float.valueOf(this.f46985a.getTextSkewX()), Float.valueOf(this.f46985a.getLetterSpacing()), Integer.valueOf(this.f46985a.getFlags()), this.f46985a.getTextLocales(), this.f46985a.getTypeface(), Boolean.valueOf(this.f46985a.isElegantTextHeight()), this.f46986b, Integer.valueOf(this.f46987c), Integer.valueOf(this.f46988d));
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("{");
            sb2.append("textSize=" + this.f46985a.getTextSize());
            sb2.append(", textScaleX=" + this.f46985a.getTextScaleX());
            sb2.append(", textSkewX=" + this.f46985a.getTextSkewX());
            sb2.append(", letterSpacing=" + this.f46985a.getLetterSpacing());
            sb2.append(", elegantTextHeight=" + this.f46985a.isElegantTextHeight());
            sb2.append(", textLocale=" + this.f46985a.getTextLocales());
            sb2.append(", typeface=" + this.f46985a.getTypeface());
            sb2.append(", variationSettings=" + this.f46985a.getFontVariationSettings());
            sb2.append(", textDir=" + this.f46986b);
            sb2.append(", breakStrategy=" + this.f46987c);
            sb2.append(", hyphenationFrequency=" + this.f46988d);
            sb2.append("}");
            return sb2.toString();
        }
    }

    public PrecomputedText a() {
        Spannable spannable = this.f46983a;
        if (spannable instanceof PrecomputedText) {
            return (PrecomputedText) spannable;
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i10) {
        return this.f46983a.charAt(i10);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f46983a.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f46983a.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f46983a.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        return (T[]) this.f46984b.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f46983a.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f46983a.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        this.f46984b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i10, int i11, int i12) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        this.f46984b.setSpan(obj, i10, i11, i12);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i10, int i11) {
        return this.f46983a.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f46983a.toString();
    }
}
