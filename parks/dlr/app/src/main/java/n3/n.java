package n3;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\u0007\u001a\u00020\u00032\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\"\u00020\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "Ln3/l;", "fonts", "Ln3/m;", "a", "(Ljava/util/List;)Ln3/m;", "", "c", "([Ln3/l;)Ln3/m;", "Ln3/u0;", "typeface", "b", "(Ln3/u0;)Ln3/m;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class n {
    @NotNull
    public static final m a(@NotNull List<? extends l> list) {
        return new FontListFontFamily(list);
    }

    @NotNull
    public static final m b(@NotNull u0 u0Var) {
        return new LoadedFontFamily(u0Var);
    }

    @NotNull
    public static final m c(@NotNull l... lVarArr) {
        return new FontListFontFamily(ArraysKt.asList(lVarArr));
    }
}
