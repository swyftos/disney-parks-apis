package p117y;

import F.c;
import android.graphics.RectF;
import android.util.Rational;
import android.util.Size;
import java.util.Comparator;
import p062m0.h;

/* JADX INFO: compiled from: AspectRatioUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Rational f21396a = new Rational(4, 3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Rational f21397b = new Rational(3, 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Rational f21398c = new Rational(16, 9);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Rational f21399d = new Rational(9, 16);

    /* JADX INFO: renamed from: y.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AspectRatioUtil.java */
    public static final class C0229a implements Comparator<Rational> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Rational f21400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final RectF f21401b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Rational f21402c;

        public C0229a(Rational rational, Rational rational2) {
            this.f21400a = rational;
            this.f21402c = rational2 == null ? new Rational(4, 3) : rational2;
            this.f21401b = d(rational);
        }

        private float b(RectF rectF) {
            return rectF.width() * rectF.height();
        }

        private float c(RectF rectF, RectF rectF2) {
            return (rectF.width() < rectF2.width() ? rectF.width() : rectF2.width()) * (rectF.height() < rectF2.height() ? rectF.height() : rectF2.height());
        }

        private RectF d(Rational rational) {
            if (rational.floatValue() == this.f21402c.floatValue()) {
                return new RectF(0.0f, 0.0f, this.f21402c.getNumerator(), this.f21402c.getDenominator());
            }
            return rational.floatValue() > this.f21402c.floatValue() ? new RectF(0.0f, 0.0f, this.f21402c.getNumerator(), (rational.getDenominator() * this.f21402c.getNumerator()) / rational.getNumerator()) : new RectF(0.0f, 0.0f, (rational.getNumerator() * this.f21402c.getDenominator()) / rational.getDenominator(), this.f21402c.getDenominator());
        }

        private boolean e(RectF rectF, RectF rectF2) {
            return rectF.width() >= rectF2.width() && rectF.height() >= rectF2.height();
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Rational rational, Rational rational2) {
            if (rational.equals(rational2)) {
                return 0;
            }
            RectF rectFD = d(rational);
            RectF rectFD2 = d(rational2);
            boolean zE = e(rectFD, this.f21401b);
            boolean zE2 = e(rectFD2, this.f21401b);
            if (zE && zE2) {
                return (int) Math.signum(b(rectFD) - b(rectFD2));
            }
            if (zE) {
                return -1;
            }
            if (zE2) {
                return 1;
            }
            return -((int) Math.signum(c(rectFD, this.f21401b) - c(rectFD2, this.f21401b)));
        }
    }

    public static boolean a(Size size, Rational rational) {
        return b(size, rational, c.f868c);
    }

    public static boolean b(Size size, Rational rational, Size size2) {
        if (rational == null) {
            return false;
        }
        if (rational.equals(new Rational(size.getWidth(), size.getHeight()))) {
            return true;
        }
        if (c.b(size) >= c.b(size2)) {
            return c(size, rational);
        }
        return false;
    }

    private static boolean c(Size size, Rational rational) {
        int width = size.getWidth();
        int height = size.getHeight();
        Rational rational2 = new Rational(rational.getDenominator(), rational.getNumerator());
        int i5 = width % 16;
        if (i5 == 0 && height % 16 == 0) {
            return d(Math.max(0, height + (-16)), width, rational) || d(Math.max(0, width + (-16)), height, rational2);
        }
        if (i5 == 0) {
            return d(height, width, rational);
        }
        if (height % 16 == 0) {
            return d(width, height, rational2);
        }
        return false;
    }

    private static boolean d(int i5, int i6, Rational rational) {
        h.a(i6 % 16 == 0);
        double numerator = ((double) (i5 * rational.getNumerator())) / ((double) rational.getDenominator());
        return numerator > ((double) Math.max(0, i6 + (-16))) && numerator < ((double) (i6 + 16));
    }
}
