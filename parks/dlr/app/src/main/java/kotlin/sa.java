package kotlin;

import j3.TextStyle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import n3.m;
import org.jetbrains.annotations.NotNull;
import p008n1.h0;
import p008n1.w2;
import u3.LineHeightStyle;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\"\u001a\u0010\n\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u001a\u0010\u000f\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\" \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lj3/g3;", "Ln3/m;", "default", "f", "(Lj3/g3;Ln3/m;)Lj3/g3;", "Lu3/h;", "a", "Lu3/h;", "getDefaultLineHeightStyle", "()Lu3/h;", "DefaultLineHeightStyle", "b", "Lj3/g3;", "d", "()Lj3/g3;", "DefaultTextStyle", "Ln1/w2;", "Lc1/qa;", "c", "Ln1/w2;", "e", "()Ln1/w2;", "LocalTypography", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class sa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final LineHeightStyle f9840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final TextStyle f9841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final w2<Typography> f9842c;

    static {
        LineHeightStyle lineHeightStyle = new LineHeightStyle(LineHeightStyle.a.INSTANCE.a(), LineHeightStyle.d.INSTANCE.b(), (DefaultConstructorMarker) null);
        f9840a = lineHeightStyle;
        f9841b = TextStyle.c(TextStyle.INSTANCE.a(), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, a1.a(), lineHeightStyle, 0, 0, null, 15204351, null);
        f9842c = h0.j(new Function0() { // from class: c1.ra
            public final Object invoke() {
                return sa.b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Typography b() {
        return new Typography(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    @NotNull
    public static final TextStyle d() {
        return f9841b;
    }

    @NotNull
    public static final w2<Typography> e() {
        return f9842c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextStyle f(TextStyle textStyle, m mVar) {
        return textStyle.j() != null ? textStyle : TextStyle.c(textStyle, 0L, 0L, null, null, null, mVar, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null);
    }
}
