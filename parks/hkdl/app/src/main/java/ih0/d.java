package ih0;

import androidx.compose.ui.Modifier;
import com.coroutines.InMobileRootLogCallback;
import g2.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/Modifier;", "Lih0/b;", "spans", "b", "(Landroidx/compose/ui/Modifier;Lih0/b;)Landroidx/compose/ui/Modifier;", "multiplatform-markdown-renderer_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
@SourceDebugExtension({"SMAP\nExtendedSpans.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtendedSpans.kt\ncom/mikepenz/markdown/compose/extendedspans/ExtendedSpansKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,114:1\n34#2,6:115\n*S KotlinDebug\n*F\n+ 1 ExtendedSpans.kt\ncom/mikepenz/markdown/compose/extendedspans/ExtendedSpansKt\n*L\n107#1:115,6\n*E\n"})
public final class d {
    public static final Modifier b(Modifier modifier, final b bVar) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(bVar, "spans");
        return androidx.compose.ui.draw.b.b(modifier, new Function1() { // from class: ih0.c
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
