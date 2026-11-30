package r4;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class c implements Spannable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f21406c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Spannable f21407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PrecomputedText f21408b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextPaint f21409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextDirectionHeuristic f21410b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f21411c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f21412d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final PrecomputedText.Params f21413e;

        public a(PrecomputedText.Params params) {
            this.f21409a = params.getTextPaint();
            this.f21410b = params.getTextDirection();
            this.f21411c = params.getBreakStrategy();
            this.f21412d = params.getHyphenationFrequency();
            this.f21413e = params;
        }

        public boolean a(a aVar) {
            if (this.f21411c != aVar.b() || this.f21412d != aVar.c() || this.f21409a.getTextSize() != aVar.e().getTextSize() || this.f21409a.getTextScaleX() != aVar.e().getTextScaleX() || this.f21409a.getTextSkewX() != aVar.e().getTextSkewX() || this.f21409a.getLetterSpacing() != aVar.e().getLetterSpacing() || !TextUtils.equals(this.f21409a.getFontFeatureSettings(), aVar.e().getFontFeatureSettings()) || this.f21409a.getFlags() != aVar.e().getFlags() || !this.f21409a.getTextLocales().equals(aVar.e().getTextLocales())) {
                return false;
            }
            if (this.f21409a.getTypeface() == null) {
                return aVar.e().getTypeface() == null;
            }
            return this.f21409a.getTypeface().equals(aVar.e().getTypeface());
        }

        public int b() {
            return this.f21411c;
        }

        public int c() {
            return this.f21412d;
        }

        public TextDirectionHeuristic d() {
            return this.f21410b;
        }

        public TextPaint e() {
            return this.f21409a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return a(aVar) && this.f21410b == aVar.d();
        }

        public int hashCode() {
            return t4.d.b(Float.valueOf(this.f21409a.getTextSize()), Float.valueOf(this.f21409a.getTextScaleX()), Float.valueOf(this.f21409a.getTextSkewX()), Float.valueOf(this.f21409a.getLetterSpacing()), Integer.valueOf(this.f21409a.getFlags()), this.f21409a.getTextLocales(), this.f21409a.getTypeface(), Boolean.valueOf(this.f21409a.isElegantTextHeight()), this.f21410b, Integer.valueOf(this.f21411c), Integer.valueOf(this.f21412d));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            sb.append("textSize=" + this.f21409a.getTextSize());
            sb.append(", textScaleX=" + this.f21409a.getTextScaleX());
            sb.append(", textSkewX=" + this.f21409a.getTextSkewX());
            sb.append(", letterSpacing=" + this.f21409a.getLetterSpacing());
            sb.append(", elegantTextHeight=" + this.f21409a.isElegantTextHeight());
            sb.append(", textLocale=" + this.f21409a.getTextLocales());
            sb.append(", typeface=" + this.f21409a.getTypeface());
            sb.append(", variationSettings=" + this.f21409a.getFontVariationSettings());
            sb.append(", textDir=" + this.f21410b);
            sb.append(", breakStrategy=" + this.f21411c);
            sb.append(", hyphenationFrequency=" + this.f21412d);
            sb.append("}");
            return sb.toString();
        }
    }

    public PrecomputedText a() {
        Spannable spannable = this.f21407a;
        if (spannable instanceof PrecomputedText) {
            return (PrecomputedText) spannable;
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i6) {
        return this.f21407a.charAt(i6);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f21407a.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f21407a.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f21407a.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i6, int i7, Class<T> cls) {
        return (T[]) this.f21408b.getSpans(i6, i7, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f21407a.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i6, int i7, Class cls) {
        return this.f21407a.nextSpanTransition(i6, i7, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        this.f21408b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i6, int i7, int i8) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        this.f21408b.setSpan(obj, i6, i7, i8);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i6, int i7) {
        return this.f21407a.subSequence(i6, i7);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f21407a.toString();
    }
}
