package u3;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lu3/q;", "start", "stop", "", "fraction", "a", "(Lu3/q;Lu3/q;F)Lu3/q;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class r {
    @NotNull
    public static final TextGeometricTransform a(@NotNull TextGeometricTransform textGeometricTransform, @NotNull TextGeometricTransform textGeometricTransform2, float f6) {
        return new TextGeometricTransform(z3.c.b(textGeometricTransform.getScaleX(), textGeometricTransform2.getScaleX(), f6), z3.c.b(textGeometricTransform.getSkewX(), textGeometricTransform2.getSkewX(), f6));
    }
}
