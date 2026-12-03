package p057l0;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: compiled from: PrecomputedTextCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c implements Spannable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f18020c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Spannable f18021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PrecomputedText f18022b;

    /* JADX INFO: compiled from: PrecomputedTextCompat.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextPaint f18023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextDirectionHeuristic f18024b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f18025c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f18026d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final PrecomputedText.Params f18027e;

        public a(PrecomputedText.Params params) {
            this.f18023a = params.getTextPaint();
            this.f18024b = params.getTextDirection();
            this.f18025c = params.getBreakStrategy();
            this.f18026d = params.getHyphenationFrequency();
            this.f18027e = params;
        }

        public boolean a(a aVar) {
            if (this.f18025c != aVar.b() || this.f18026d != aVar.c() || this.f18023a.getTextSize() != aVar.e().getTextSize() || this.f18023a.getTextScaleX() != aVar.e().getTextScaleX() || this.f18023a.getTextSkewX() != aVar.e().getTextSkewX() || this.f18023a.getLetterSpacing() != aVar.e().getLetterSpacing() || !TextUtils.equals(this.f18023a.getFontFeatureSettings(), aVar.e().getFontFeatureSettings()) || this.f18023a.getFlags() != aVar.e().getFlags() || !this.f18023a.getTextLocales().equals(aVar.e().getTextLocales())) {
                return false;
            }
            if (this.f18023a.getTypeface() == null) {
                return aVar.e().getTypeface() == null;
            }
            return this.f18023a.getTypeface().equals(aVar.e().getTypeface());
        }

        public int b() {
            return this.f18025c;
        }

        public int c() {
            return this.f18026d;
        }

        public TextDirectionHeuristic d() {
            return this.f18024b;
        }

        public TextPaint e() {
            return this.f18023a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return a(aVar) && this.f18024b == aVar.d();
        }

        public int hashCode() {
            return p062m0.c.b(Float.valueOf(this.f18023a.getTextSize()), Float.valueOf(this.f18023a.getTextScaleX()), Float.valueOf(this.f18023a.getTextSkewX()), Float.valueOf(this.f18023a.getLetterSpacing()), Integer.valueOf(this.f18023a.getFlags()), this.f18023a.getTextLocales(), this.f18023a.getTypeface(), Boolean.valueOf(this.f18023a.isElegantTextHeight()), this.f18024b, Integer.valueOf(this.f18025c), Integer.valueOf(this.f18026d));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            sb.append("textSize=" + this.f18023a.getTextSize());
            sb.append(", textScaleX=" + this.f18023a.getTextScaleX());
            sb.append(", textSkewX=" + this.f18023a.getTextSkewX());
            sb.append(", letterSpacing=" + this.f18023a.getLetterSpacing());
            sb.append(", elegantTextHeight=" + this.f18023a.isElegantTextHeight());
            sb.append(", textLocale=" + this.f18023a.getTextLocales());
            sb.append(", typeface=" + this.f18023a.getTypeface());
            sb.append(", variationSettings=" + this.f18023a.getFontVariationSettings());
            sb.append(", textDir=" + this.f18024b);
            sb.append(", breakStrategy=" + this.f18025c);
            sb.append(", hyphenationFrequency=" + this.f18026d);
            sb.append("}");
            return sb.toString();
        }
    }

    public PrecomputedText a() {
        Spannable spannable = this.f18021a;
        if (spannable instanceof PrecomputedText) {
            return (PrecomputedText) spannable;
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i5) {
        return this.f18021a.charAt(i5);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f18021a.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f18021a.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f18021a.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i5, int i6, Class<T> cls) {
        return (T[]) this.f18022b.getSpans(i5, i6, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f18021a.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i5, int i6, Class cls) {
        return this.f18021a.nextSpanTransition(i5, i6, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        this.f18022b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i5, int i6, int i7) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        this.f18022b.setSpan(obj, i5, i6, i7);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i5, int i6) {
        return this.f18021a.subSequence(i5, i6);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f18021a.toString();
    }
}
