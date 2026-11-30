package vo0;

import kotlin.Metadata;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0004*\n\u0010\b\"\u00020\u00072\u00020\u0007¨\u0006\t"}, d2 = {"", "char", "", "c", "(C)Z", "b", "a", "Ljava/net/URI;", "URI", "markdown"}, k = 2, mv = {1, 7, 0}, xi = 48)
public final class b {
    private static final boolean a(char c) {
        return StringsKt.contains$default((CharSequence) "$^`", c, false, 2, (Object) null);
    }

    public static final boolean b(char c) {
        return a(c) || ((1676673024 >> Character.getType(c)) & 1) != 0;
    }

    public static final boolean c(char c) {
        return c == 0 || Character.isSpaceChar(c) || CharsKt.isWhitespace(c);
    }
}
