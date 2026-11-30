package ro;

import com.google.common.collect.d2;
import com.google.common.collect.q1;
import com.google.common.collect.v0;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u00012\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0004¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017RZ\u0010\u001a\u001aB\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u000e0\u000e\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u000e0\u000e \u0019* \u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u000e0\u000e\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u000e0\u000e\u0018\u00010\u00180\u00188\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lro/b;", "Lro/y;", "Ljava/util/Comparator;", "Lro/x;", "Lkotlin/Comparator;", "Ljava/util/regex/Pattern;", MimeTypesReaderMetKeys.PATTERN_ATTR, "<init>", "(Ljava/util/regex/Pattern;)V", "", "items", "sort", "(Ljava/util/List;)Ljava/util/List;", "finderItem", "", "c", "(Lro/x;)Ljava/lang/String;", "a", "lhs", "rhs", "", "b", "(Lro/x;Lro/x;)I", "Ljava/util/regex/Pattern;", "Ljava/util/HashMap;", "kotlin.jvm.PlatformType", "sortingMap", "Ljava/util/HashMap;", "d", "()Ljava/util/HashMap;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class b implements y, Comparator<x> {

    @NotNull
    private final Pattern pattern;
    private final HashMap<String, String> sortingMap;

    public b(@NotNull Pattern pattern) {
        Intrinsics.checkNotNullParameter(pattern, MimeTypesReaderMetKeys.PATTERN_ATTR);
        this.pattern = pattern;
        this.sortingMap = q1.t();
    }

    @NotNull
    protected final String a(@NotNull x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        String strReplaceAll = this.pattern.matcher(finderItem.getName()).replaceAll("");
        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
        String lowerCase = strReplaceAll.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.trim(lowerCase).toString();
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compare(@NotNull x lhs, @NotNull x rhs) {
        Intrinsics.checkNotNullParameter(lhs, "lhs");
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        return c(lhs).compareTo(c(rhs));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    protected final String c(@NotNull x finderItem) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        String strB = com.disney.wdpro.facilityui.util.n.INSTANCE.b(finderItem);
        if (strB == null) {
            return a(finderItem);
        }
        boolean zContainsKey = this.sortingMap.containsKey(strB);
        if (zContainsKey) {
            String str = this.sortingMap.get(strB);
            Intrinsics.checkNotNull(str);
            return str;
        }
        if (zContainsKey) {
            throw new NoWhenBranchMatchedException();
        }
        String strA = a(finderItem);
        HashMap<String, String> map = this.sortingMap;
        Intrinsics.checkNotNullExpressionValue(map, "sortingMap");
        map.put(strB, strA);
        return strA;
    }

    protected final HashMap<String, String> d() {
        return this.sortingMap;
    }

    @Override // ro.y
    @NotNull
    public List<x> sort(@Nullable List<? extends x> items) {
        v0 v0VarImmutableSortedCopy = d2.from(this).immutableSortedCopy(items);
        Intrinsics.checkNotNullExpressionValue(v0VarImmutableSortedCopy, "immutableSortedCopy(...)");
        return v0VarImmutableSortedCopy;
    }
}
