package b1;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\n\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\u000b"}, d2 = {"Lx2/r;", "Lh2/g;", "b", "(Lx2/r;)Lh2/g;", "Lh2/e;", "offset", "", "a", "(Lh2/g;J)Z", "Lh2/g;", "invertedInfiniteRect", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManagerKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,1337:1\n35#2,3:1338\n39#2:1361\n30#3:1341\n30#3:1345\n30#3:1367\n53#4,3:1342\n53#4,3:1346\n60#4:1350\n70#4:1353\n60#4:1356\n70#4:1359\n60#4:1363\n85#4:1366\n53#4,3:1368\n60#4:1372\n70#4:1375\n65#5:1349\n69#5:1352\n65#5:1355\n69#5:1358\n65#5:1362\n65#5:1371\n69#5:1374\n22#6:1351\n22#6:1354\n22#6:1357\n22#6:1360\n22#6:1364\n22#6:1373\n54#7:1365\n*S KotlinDebug\n*F\n+ 1 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManagerKt\n*L\n1211#1:1338,3\n1211#1:1361\n1234#1:1341\n1235#1:1345\n1322#1:1367\n1234#1:1342,3\n1235#1:1346,3\n1241#1:1350\n1242#1:1353\n1243#1:1356\n1244#1:1359\n1278#1:1363\n1310#1:1366\n1322#1:1368,3\n1336#1:1372\n1336#1:1375\n1241#1:1349\n1242#1:1352\n1243#1:1355\n1244#1:1358\n1278#1:1362\n1336#1:1371\n1336#1:1374\n1241#1:1351\n1242#1:1354\n1243#1:1357\n1244#1:1360\n1278#1:1364\n1336#1:1373\n1310#1:1365\n*E\n"})
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final h2.g f7830a = new h2.g(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    public static final boolean a(@NotNull h2.g gVar, long j6) {
        float left = gVar.getLeft();
        float right = gVar.getRight();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j6 >> 32));
        if (left > fIntBitsToFloat || fIntBitsToFloat > right) {
            return false;
        }
        float top = gVar.getTop();
        float bottom = gVar.getBottom();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j6 & 4294967295L));
        return top <= fIntBitsToFloat2 && fIntBitsToFloat2 <= bottom;
    }

    @NotNull
    public static final h2.g b(@NotNull x2.r rVar) {
        h2.g gVarC = x2.s.c(rVar);
        return h2.h.a(rVar.d0(gVarC.m()), rVar.d0(gVarC.f()));
    }
}
