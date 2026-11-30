package j0;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J8\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0019\u0010\f\u001a\u0015\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\b\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lj0/z0;", "", "", "lineIndex", "", "Landroidx/compose/foundation/lazy/layout/j$b;", "b", "(I)Ljava/util/List;", "Lkotlin/Function1;", "Lj0/x0;", "", "Lkotlin/ExtensionFunctionType;", "onPrefetchFinished", "a", "(ILkotlin/jvm/functions/Function1;)Ljava/util/List;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface z0 {
    @NotNull
    default List<androidx.compose.foundation.lazy.layout.j.b> a(int lineIndex, @Nullable Function1<? super x0, Unit> onPrefetchFinished) {
        return b(lineIndex);
    }

    @NotNull
    List<androidx.compose.foundation.lazy.layout.j.b> b(int lineIndex);
}
