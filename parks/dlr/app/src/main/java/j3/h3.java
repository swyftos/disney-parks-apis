package j3;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lj3/g3;", "start", "stop", "", "fraction", "c", "(Lj3/g3;Lj3/g3;F)Lj3/g3;", "style", "Lx3/t;", "direction", "d", "(Lj3/g3;Lx3/t;)Lj3/g3;", "layoutDirection", "Lu3/l;", "textDirection", "e", "(Lx3/t;I)I", "Lj3/m0;", "platformSpanStyle", "Lj3/l0;", "platformParagraphStyle", "Lj3/o0;", "b", "(Lj3/m0;Lj3/l0;)Lj3/o0;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class h3 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16987a;

        static {
            int[] iArr = new int[x3.t.values().length];
            try {
                iArr[x3.t.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[x3.t.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f16987a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlatformTextStyle b(m0 m0Var, PlatformParagraphStyle platformParagraphStyle) {
        if (m0Var == null && platformParagraphStyle == null) {
            return null;
        }
        return d.a(m0Var, platformParagraphStyle);
    }

    @NotNull
    public static final TextStyle c(@NotNull TextStyle textStyle, @NotNull TextStyle textStyle2, float f6) {
        return new TextStyle(r2.c(textStyle.getSpanStyle(), textStyle2.getSpanStyle(), f6), i0.b(textStyle.getParagraphStyle(), textStyle2.getParagraphStyle(), f6));
    }

    @NotNull
    public static final TextStyle d(@NotNull TextStyle textStyle, @NotNull x3.t tVar) {
        return new TextStyle(r2.h(textStyle.y()), i0.e(textStyle.v(), tVar), textStyle.getPlatformStyle());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final int e(@NotNull x3.t tVar, int i6) throws NoWhenBranchMatchedException {
        u3.l.Companion companion = u3.l.INSTANCE;
        if (u3.l.j(i6, companion.a())) {
            int i7 = a.f16987a[tVar.ordinal()];
            if (i7 == 1) {
                return companion.b();
            }
            if (i7 == 2) {
                return companion.c();
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!u3.l.j(i6, companion.f())) {
            return i6;
        }
        int i8 = a.f16987a[tVar.ordinal()];
        if (i8 == 1) {
            return companion.d();
        }
        if (i8 == 2) {
            return companion.e();
        }
        throw new NoWhenBranchMatchedException();
    }
}
