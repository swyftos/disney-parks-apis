package kotlin;

import g3.TextStyle;
import k3.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p008k1.b0;
import p008k1.g2;
import r3.LineHeightStyle;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\"\u001a\u0010\n\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u001a\u0010\u000f\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\" \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lg3/z2;", "Lk3/l;", "default", "f", "(Lg3/z2;Lk3/l;)Lg3/z2;", "Lr3/h;", "a", "Lr3/h;", "getDefaultLineHeightStyle", "()Lr3/h;", "DefaultLineHeightStyle", "b", "Lg3/z2;", "d", "()Lg3/z2;", "DefaultTextStyle", "Lk1/g2;", "Lb1/z5;", "c", "Lk1/g2;", "e", "()Lk1/g2;", "LocalTypography", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class b6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final LineHeightStyle f9026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final TextStyle f9027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final g2<Typography> f9028c;

    static {
        LineHeightStyle lineHeightStyle = new LineHeightStyle(LineHeightStyle.a.INSTANCE.a(), LineHeightStyle.d.INSTANCE.b(), (DefaultConstructorMarker) null);
        f9026a = lineHeightStyle;
        f9027b = TextStyle.c(TextStyle.INSTANCE.a(), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, r0.a(), lineHeightStyle, 0, 0, null, 15204351, null);
        f9028c = b0.j(new Function0() { // from class: b1.a6
            public final Object invoke() {
                return b6.b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Typography b() {
        return new Typography(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    public static final TextStyle d() {
        return f9027b;
    }

    public static final g2<Typography> e() {
        return f9028c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextStyle f(TextStyle textStyle, l lVar) {
        return textStyle.j() != null ? textStyle : TextStyle.c(textStyle, 0L, 0L, null, null, null, lVar, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null);
    }
}
