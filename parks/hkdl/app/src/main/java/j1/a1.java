package j1;

import g3.TextStyle;
import h1.d1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import r3.LineHeightStyle;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0005\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\n\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0001\u0010\t¨\u0006\u000b"}, d2 = {"Lr3/h;", "a", "Lr3/h;", "getDefaultLineHeightStyle", "()Lr3/h;", "DefaultLineHeightStyle", "Lg3/z2;", "b", "Lg3/z2;", "()Lg3/z2;", "DefaultTextStyle", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final LineHeightStyle f17576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final TextStyle f17577b;

    static {
        LineHeightStyle lineHeightStyle = new LineHeightStyle(LineHeightStyle.a.INSTANCE.a(), LineHeightStyle.d.INSTANCE.b(), (DefaultConstructorMarker) null);
        f17576a = lineHeightStyle;
        f17577b = TextStyle.c(TextStyle.INSTANCE.a(), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, d1.a(), lineHeightStyle, 0, 0, null, 15204351, null);
    }

    public static final TextStyle a() {
        return f17577b;
    }
}
