package g3;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lg3/z2;", "start", "stop", "", "fraction", "c", "(Lg3/z2;Lg3/z2;F)Lg3/z2;", "style", "Lu3/t;", "direction", "d", "(Lg3/z2;Lu3/t;)Lg3/z2;", "layoutDirection", "Lr3/l;", "textDirection", "e", "(Lu3/t;I)I", "Lg3/h0;", "platformSpanStyle", "Lg3/g0;", "platformParagraphStyle", "Lg3/i0;", "b", "(Lg3/h0;Lg3/g0;)Lg3/i0;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class a3 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15672a;

        static {
            int[] iArr = new int[u3.t.values().length];
            try {
                iArr[u3.t.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[u3.t.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f15672a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlatformTextStyle b(h0 h0Var, PlatformParagraphStyle platformParagraphStyle) {
        if (h0Var == null && platformParagraphStyle == null) {
            return null;
        }
        return d.a(h0Var, platformParagraphStyle);
    }

    public static final TextStyle c(TextStyle textStyle, TextStyle textStyle2, float f6) {
        return new TextStyle(l2.c(textStyle.getSpanStyle(), textStyle2.getSpanStyle(), f6), d0.b(textStyle.getParagraphStyle(), textStyle2.getParagraphStyle(), f6));
    }

    public static final TextStyle d(TextStyle textStyle, u3.t tVar) {
        return new TextStyle(l2.h(textStyle.y()), d0.e(textStyle.v(), tVar), textStyle.getPlatformStyle());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final int e(u3.t tVar, int i6) throws NoWhenBranchMatchedException {
        r3.l.Companion companion = r3.l.INSTANCE;
        if (r3.l.j(i6, companion.a())) {
            int i7 = a.f15672a[tVar.ordinal()];
            if (i7 == 1) {
                return companion.b();
            }
            if (i7 == 2) {
                return companion.c();
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!r3.l.j(i6, companion.f())) {
            return i6;
        }
        int i8 = a.f15672a[tVar.ordinal()];
        if (i8 == 1) {
            return companion.d();
        }
        if (i8 == 2) {
            return companion.e();
        }
        throw new NoWhenBranchMatchedException();
    }
}
