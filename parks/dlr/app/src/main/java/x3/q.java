package x3;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0004*\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lx3/n;", "offset", "Lx3/r;", "size", "Lx3/p;", "a", "(JJ)Lx3/p;", "Lh2/g;", "c", "(Lx3/p;)Lh2/g;", "b", "(Lh2/g;)Lx3/p;", "ui-unit"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIntRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntRect.kt\nandroidx/compose/ui/unit/IntRectKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,277:1\n54#2:278\n59#2:280\n85#3:279\n90#3:281\n26#4:282\n26#4:283\n26#4:284\n26#4:285\n*S KotlinDebug\n*F\n+ 1 IntRect.kt\nandroidx/compose/ui/unit/IntRectKt\n*L\n210#1:278\n211#1:280\n210#1:279\n211#1:281\n272#1:282\n273#1:283\n274#1:284\n275#1:285\n*E\n"})
public final class q {
    @NotNull
    public static final p a(long j6, long j7) {
        return new p(n.i(j6), n.j(j6), n.i(j6) + ((int) (j7 >> 32)), n.j(j6) + ((int) (j7 & 4294967295L)));
    }

    @NotNull
    public static final p b(@NotNull h2.g gVar) {
        return new p(Math.round(gVar.getLeft()), Math.round(gVar.getTop()), Math.round(gVar.getRight()), Math.round(gVar.getBottom()));
    }

    @NotNull
    public static final h2.g c(@NotNull p pVar) {
        return new h2.g(pVar.getLeft(), pVar.getTop(), pVar.getRight(), pVar.getBottom());
    }
}
