package og0;

import j2.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/e;", "Log0/b;", "spans", "b", "(Landroidx/compose/ui/e;Log0/b;)Landroidx/compose/ui/e;", "multiplatform-markdown-renderer_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtendedSpans.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtendedSpans.kt\ncom/mikepenz/markdown/compose/extendedspans/ExtendedSpansKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,114:1\n34#2,6:115\n*S KotlinDebug\n*F\n+ 1 ExtendedSpans.kt\ncom/mikepenz/markdown/compose/extendedspans/ExtendedSpansKt\n*L\n107#1:115,6\n*E\n"})
public final class d {
    @NotNull
    public static final androidx.compose.ui.e b(@NotNull androidx.compose.ui.e eVar, @NotNull final b bVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(bVar, "spans");
        return androidx.compose.ui.draw.b.b(eVar, new Function1() { // from class: og0.c
            public final Object invoke(Object obj) {
                return d.c(bVar, (f) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(b bVar, f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$drawBehind");
        List<e> listC = bVar.c();
        int size = listC.size();
        for (int i = 0; i < size; i++) {
            listC.get(i).a(fVar);
        }
        return Unit.INSTANCE;
    }
}
