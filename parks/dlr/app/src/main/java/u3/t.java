package u3;

import j3.r2;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lu3/s;", "start", "stop", "", "fraction", "a", "(Lu3/s;Lu3/s;F)Lu3/s;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class t {
    @NotNull
    public static final TextIndent a(@NotNull TextIndent textIndent, @NotNull TextIndent textIndent2, float f6) {
        return new TextIndent(r2.f(textIndent.getFirstLine(), textIndent2.getFirstLine(), f6), r2.f(textIndent.getRestLine(), textIndent2.getRestLine(), f6), null);
    }
}
