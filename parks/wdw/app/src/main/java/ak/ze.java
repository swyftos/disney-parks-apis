package ak;

import android.view.View;
import android.view.ViewGroup;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nPathFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathFilter.kt\ncom/contentsquare/android/analytics/internal/features/pathfilter/PathFilter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,23:1\n1747#2,3:24\n*S KotlinDebug\n*F\n+ 1 PathFilter.kt\ncom/contentsquare/android/analytics/internal/features/pathfilter/PathFilter\n*L\n19#1:24,3\n*E\n"})
public final class ze implements nf {

    @NotNull
    public final List<nf> a = CollectionsKt.listOf(new nf[]{new p4(), new sh((ui.a) vj.c.getValue()), new m5()});

    @Override // ak.nf
    public final boolean a(@NotNull View view, @NotNull ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(view, "thisView");
        Intrinsics.checkNotNullParameter(viewGroup, "withThisParent");
        List<nf> list = this.a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((nf) it.next()).a(view, viewGroup)) {
                return true;
            }
        }
        return false;
    }
}
