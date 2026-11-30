package k3;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\u0007\u001a\u00020\u00032\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\"\u00020\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"", "Lk3/k;", "fonts", "Lk3/l;", "a", "(Ljava/util/List;)Lk3/l;", "", "b", "([Lk3/k;)Lk3/l;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class m {
    public static final l a(List<? extends k> list) {
        return new FontListFontFamily(list);
    }

    public static final l b(k... kVarArr) {
        return new FontListFontFamily(ArraysKt.asList(kVarArr));
    }
}
