package androidx.compose.ui.focus;

import java.util.Comparator;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import w2.j0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/focus/t;", "Ljava/util/Comparator;", "Landroidx/compose/ui/focus/FocusTargetNode;", "Lkotlin/Comparator;", "<init>", "()V", "Lw2/j0;", "layoutNode", "Lm1/c;", "b", "(Lw2/j0;)Lm1/c;", "a", "", "(Landroidx/compose/ui/focus/FocusTargetNode;Landroidx/compose/ui/focus/FocusTargetNode;)I", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOneDimensionalFocusSearch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/FocusableChildrenComparator\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,272:1\n44#2:273\n472#2:274\n472#2:275\n1107#3:276\n1085#3,2:277\n*S KotlinDebug\n*F\n+ 1 OneDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/FocusableChildrenComparator\n*L\n251#1:273\n255#1:274\n256#1:275\n263#1:276\n263#1:277,2\n*E\n"})
final class t implements Comparator<FocusTargetNode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f4979a = new t();

    private t() {
    }

    private final m1.c<j0> b(j0 layoutNode) {
        m1.c<j0> cVar = new m1.c<>(new j0[16], 0);
        while (layoutNode != null) {
            cVar.a(0, layoutNode);
            layoutNode = layoutNode.A0();
        }
        return cVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(FocusTargetNode a7, FocusTargetNode b7) throws KotlinNothingValueException {
        int i6 = 0;
        if (!r.g(a7) || !r.g(b7)) {
            if (r.g(a7)) {
                return -1;
            }
            return r.g(b7) ? 1 : 0;
        }
        j0 j0VarP = w2.k.p(a7);
        j0 j0VarP2 = w2.k.p(b7);
        if (Intrinsics.areEqual(j0VarP, j0VarP2)) {
            return 0;
        }
        m1.c<j0> cVarB = b(j0VarP);
        m1.c<j0> cVarB2 = b(j0VarP2);
        int iMin = Math.min(cVarB.getSize() - 1, cVarB2.getSize() - 1);
        if (iMin >= 0) {
            while (Intrinsics.areEqual(cVarB.content[i6], cVarB2.content[i6])) {
                if (i6 != iMin) {
                    i6++;
                }
            }
            return Intrinsics.compare(cVarB.content[i6].B0(), cVarB2.content[i6].B0());
        }
        throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
    }
}
