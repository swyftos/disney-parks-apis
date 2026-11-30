package v4;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class c implements Spannable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f22576c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Spannable f22577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PrecomputedText f22578b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextPaint f22579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextDirectionHeuristic f22580b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f22581c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f22582d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final PrecomputedText.Params f22583e;

        public a(PrecomputedText.Params params) {
            this.f22579a = params.getTextPaint();
            this.f22580b = params.getTextDirection();
            this.f22581c = params.getBreakStrategy();
            this.f22582d = params.getHyphenationFrequency();
            this.f22583e = params;
        }

        public boolean a(a aVar) {
            if (this.f22581c != aVar.b() || this.f22582d != aVar.c() || this.f22579a.getTextSize() != aVar.e().getTextSize() || this.f22579a.getTextScaleX() != aVar.e().getTextScaleX() || this.f22579a.getTextSkewX() != aVar.e().getTextSkewX() || this.f22579a.getLetterSpacing() != aVar.e().getLetterSpacing() || !TextUtils.equals(this.f22579a.getFontFeatureSettings(), aVar.e().getFontFeatureSettings()) || this.f22579a.getFlags() != aVar.e().getFlags() || !this.f22579a.getTextLocales().equals(aVar.e().getTextLocales())) {
                return false;
            }
            if (this.f22579a.getTypeface() == null) {
                return aVar.e().getTypeface() == null;
            }
            return this.f22579a.getTypeface().equals(aVar.e().getTypeface());
        }

        public int b() {
            return this.f22581c;
        }

        public int c() {
            return this.f22582d;
        }

        public TextDirectionHeuristic d() {
            return this.f22580b;
        }

        public TextPaint e() {
            return this.f22579a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return a(aVar) && this.f22580b == aVar.d();
        }

        public int hashCode() {
            return x4.d.b(Float.valueOf(this.f22579a.getTextSize()), Float.valueOf(this.f22579a.getTextScaleX()), Float.valueOf(this.f22579a.getTextSkewX()), Float.valueOf(this.f22579a.getLetterSpacing()), Integer.valueOf(this.f22579a.getFlags()), this.f22579a.getTextLocales(), this.f22579a.getTypeface(), Boolean.valueOf(this.f22579a.isElegantTextHeight()), this.f22580b, Integer.valueOf(this.f22581c), Integer.valueOf(this.f22582d));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            sb.append("textSize=" + this.f22579a.getTextSize());
            sb.append(", textScaleX=" + this.f22579a.getTextScaleX());
            sb.append(", textSkewX=" + this.f22579a.getTextSkewX());
            sb.append(", letterSpacing=" + this.f22579a.getLetterSpacing());
            sb.append(", elegantTextHeight=" + this.f22579a.isElegantTextHeight());
            sb.append(", textLocale=" + this.f22579a.getTextLocales());
            sb.append(", typeface=" + this.f22579a.getTypeface());
            sb.append(", variationSettings=" + this.f22579a.getFontVariationSettings());
            sb.append(", textDir=" + this.f22580b);
            sb.append(", breakStrategy=" + this.f22581c);
            sb.append(", hyphenationFrequency=" + this.f22582d);
            sb.append("}");
            return sb.toString();
        }
    }

    public PrecomputedText a() {
        Spannable spannable = this.f22577a;
        if (spannable instanceof PrecomputedText) {
            return (PrecomputedText) spannable;
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i6) {
        return this.f22577a.charAt(i6);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f22577a.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f22577a.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f22577a.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i6, int i7, Class<T> cls) {
        return (T[]) this.f22578b.getSpans(i6, i7, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f22577a.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i6, int i7, Class cls) {
        return this.f22577a.nextSpanTransition(i6, i7, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        this.f22578b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i6, int i7, int i8) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        this.f22578b.setSpan(obj, i6, i7, i8);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i6, int i7) {
        return this.f22577a.subSequence(i6, i7);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f22577a.toString();
    }
}
