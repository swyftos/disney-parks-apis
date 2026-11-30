package v4;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: classes.dex */
public class c implements Spannable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f21881c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Spannable f21882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PrecomputedText f21883b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextPaint f21884a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextDirectionHeuristic f21885b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f21886c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f21887d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final PrecomputedText.Params f21888e;

        public a(PrecomputedText.Params params) {
            this.f21884a = params.getTextPaint();
            this.f21885b = params.getTextDirection();
            this.f21886c = params.getBreakStrategy();
            this.f21887d = params.getHyphenationFrequency();
            this.f21888e = params;
        }

        public boolean a(a aVar) {
            if (this.f21886c != aVar.b() || this.f21887d != aVar.c() || this.f21884a.getTextSize() != aVar.e().getTextSize() || this.f21884a.getTextScaleX() != aVar.e().getTextScaleX() || this.f21884a.getTextSkewX() != aVar.e().getTextSkewX() || this.f21884a.getLetterSpacing() != aVar.e().getLetterSpacing() || !TextUtils.equals(this.f21884a.getFontFeatureSettings(), aVar.e().getFontFeatureSettings()) || this.f21884a.getFlags() != aVar.e().getFlags() || !this.f21884a.getTextLocales().equals(aVar.e().getTextLocales())) {
                return false;
            }
            if (this.f21884a.getTypeface() == null) {
                return aVar.e().getTypeface() == null;
            }
            return this.f21884a.getTypeface().equals(aVar.e().getTypeface());
        }

        public int b() {
            return this.f21886c;
        }

        public int c() {
            return this.f21887d;
        }

        public TextDirectionHeuristic d() {
            return this.f21885b;
        }

        public TextPaint e() {
            return this.f21884a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return a(aVar) && this.f21885b == aVar.d();
        }

        public int hashCode() {
            return x4.d.b(Float.valueOf(this.f21884a.getTextSize()), Float.valueOf(this.f21884a.getTextScaleX()), Float.valueOf(this.f21884a.getTextSkewX()), Float.valueOf(this.f21884a.getLetterSpacing()), Integer.valueOf(this.f21884a.getFlags()), this.f21884a.getTextLocales(), this.f21884a.getTypeface(), Boolean.valueOf(this.f21884a.isElegantTextHeight()), this.f21885b, Integer.valueOf(this.f21886c), Integer.valueOf(this.f21887d));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            sb.append("textSize=" + this.f21884a.getTextSize());
            sb.append(", textScaleX=" + this.f21884a.getTextScaleX());
            sb.append(", textSkewX=" + this.f21884a.getTextSkewX());
            sb.append(", letterSpacing=" + this.f21884a.getLetterSpacing());
            sb.append(", elegantTextHeight=" + this.f21884a.isElegantTextHeight());
            sb.append(", textLocale=" + this.f21884a.getTextLocales());
            sb.append(", typeface=" + this.f21884a.getTypeface());
            sb.append(", variationSettings=" + this.f21884a.getFontVariationSettings());
            sb.append(", textDir=" + this.f21885b);
            sb.append(", breakStrategy=" + this.f21886c);
            sb.append(", hyphenationFrequency=" + this.f21887d);
            sb.append("}");
            return sb.toString();
        }
    }

    public PrecomputedText a() {
        Spannable spannable = this.f21882a;
        if (spannable instanceof PrecomputedText) {
            return (PrecomputedText) spannable;
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i6) {
        return this.f21882a.charAt(i6);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f21882a.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f21882a.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f21882a.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i6, int i7, Class<T> cls) {
        return (T[]) this.f21883b.getSpans(i6, i7, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f21882a.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i6, int i7, Class cls) {
        return this.f21882a.nextSpanTransition(i6, i7, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        this.f21883b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i6, int i7, int i8) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        this.f21883b.setSpan(obj, i6, i7, i8);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i6, int i7) {
        return this.f21882a.subSequence(i6, i7);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f21882a.toString();
    }
}
