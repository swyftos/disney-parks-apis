package m1;

import j1.d1;
import j3.TextStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import u3.LineHeightStyle;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0005\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\n\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0001\u0010\t¨\u0006\u000b"}, d2 = {"Lu3/h;", "a", "Lu3/h;", "getDefaultLineHeightStyle", "()Lu3/h;", "DefaultLineHeightStyle", "Lj3/g3;", "b", "Lj3/g3;", "()Lj3/g3;", "DefaultTextStyle", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final LineHeightStyle f18219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final TextStyle f18220b;

    static {
        LineHeightStyle lineHeightStyle = new LineHeightStyle(LineHeightStyle.a.INSTANCE.a(), LineHeightStyle.d.INSTANCE.b(), (DefaultConstructorMarker) null);
        f18219a = lineHeightStyle;
        f18220b = TextStyle.c(TextStyle.INSTANCE.a(), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, d1.a(), lineHeightStyle, 0, 0, null, 15204351, null);
    }

    @NotNull
    public static final TextStyle a() {
        return f18220b;
    }
}
