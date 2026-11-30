package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u001a\u0010\u000b\u001a\u00020\b*\u0004\u0018\u00010\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n\"\u001a\u0010\u000f\u001a\u00020\f*\u0004\u0018\u00010\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0010*\u0004\u0018\u00010\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\"\u001a\u0010\u0015\u001a\u00020\f*\u0004\u0018\u00010\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000e¨\u0006\u0016"}, d2 = {"Lx2/n;", "Landroidx/compose/foundation/layout/b3;", "d", "(Lx2/n;)Landroidx/compose/foundation/layout/b3;", "rowColumnParentData", "Landroidx/compose/ui/layout/v;", "c", "(Landroidx/compose/ui/layout/v;)Landroidx/compose/foundation/layout/b3;", "", "e", "(Landroidx/compose/foundation/layout/b3;)F", "weight", "", "b", "(Landroidx/compose/foundation/layout/b3;)Z", "fill", "Landroidx/compose/foundation/layout/k0;", "a", "(Landroidx/compose/foundation/layout/b3;)Landroidx/compose/foundation/layout/k0;", "crossAxisAlignment", "f", "isRelative", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRowColumnImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RowColumnImpl.kt\nandroidx/compose/foundation/layout/RowColumnImplKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,699:1\n35#2,3:700\n39#2:704\n35#2,5:706\n35#2,3:712\n39#2:716\n26#3:703\n26#3:705\n26#3:711\n26#3:715\n*S KotlinDebug\n*F\n+ 1 RowColumnImpl.kt\nandroidx/compose/foundation/layout/RowColumnImplKt\n*L\n425#1:700,3\n425#1:704\n451#1:706,5\n478#1:712,3\n478#1:716\n432#1:703\n435#1:705\n475#1:711\n487#1:715\n*E\n"})
public final class y2 {
    @Nullable
    public static final k0 a(@Nullable RowColumnParentData rowColumnParentData) {
        if (rowColumnParentData != null) {
            return rowColumnParentData.getCrossAxisAlignment();
        }
        return null;
    }

    public static final boolean b(@Nullable RowColumnParentData rowColumnParentData) {
        if (rowColumnParentData != null) {
            return rowColumnParentData.getFill();
        }
        return true;
    }

    @Nullable
    public static final RowColumnParentData c(@NotNull androidx.compose.ui.layout.v vVar) {
        Object objG = vVar.g();
        if (objG instanceof RowColumnParentData) {
            return (RowColumnParentData) objG;
        }
        return null;
    }

    @Nullable
    public static final RowColumnParentData d(@NotNull x2.n nVar) {
        Object objG = nVar.g();
        if (objG instanceof RowColumnParentData) {
            return (RowColumnParentData) objG;
        }
        return null;
    }

    public static final float e(@Nullable RowColumnParentData rowColumnParentData) {
        if (rowColumnParentData != null) {
            return rowColumnParentData.getWeight();
        }
        return 0.0f;
    }

    public static final boolean f(@Nullable RowColumnParentData rowColumnParentData) {
        k0 k0VarA = a(rowColumnParentData);
        if (k0VarA != null) {
            return k0VarA.c();
        }
        return false;
    }
}
