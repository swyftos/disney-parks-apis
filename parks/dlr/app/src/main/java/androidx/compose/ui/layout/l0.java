package androidx.compose.ui.layout;

import androidx.core.view.l1;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import x2.t0;
import x2.x0;
import x2.y0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a3\u0010\u000e\u001a\u00020\r*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\"\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\"\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\"\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/e;", "Landroidx/compose/ui/layout/g;", "insetsListener", "e", "(Landroidx/compose/ui/e;Landroidx/compose/ui/layout/g;)Landroidx/compose/ui/e;", "Lx2/t0;", "Landroidx/compose/ui/layout/x;", "rulers", "Lx2/x0;", "insets", "", "width", "height", "", "f", "(Lx2/t0;Landroidx/compose/ui/layout/x;JII)V", "Landroidx/collection/r;", "Landroidx/compose/ui/layout/j0;", "a", "Landroidx/collection/r;", "WindowInsetsTypeMap", "", "b", "[Landroidx/compose/ui/layout/j0;", "AnimatableInsetsRulers", "Landroidx/collection/j0;", "c", "Landroidx/collection/j0;", "AnimatableRulers", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsetsRulers.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsRulers.android.kt\nandroidx/compose/ui/layout/WindowInsetsRulers_androidKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator\n+ 4 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 8 ValueInsets.android.kt\nandroidx/compose/ui/layout/ValueInsets\n*L\n1#1,576:1\n146#2:577\n146#2:635\n117#3:578\n106#3,5:579\n111#3,8:627\n117#3:636\n106#3,5:637\n111#3,8:685\n450#4,6:584\n460#4,2:591\n462#4,8:596\n470#4,9:607\n479#4,8:619\n450#4,6:642\n460#4,2:649\n462#4,8:654\n470#4,9:665\n479#4,8:677\n247#5:590\n247#5:648\n240#6,3:593\n243#6,3:616\n240#6,3:651\n243#6,3:674\n1107#7:604\n1085#7,2:605\n1107#7:662\n1085#7,2:663\n28#8:693\n31#8:694\n34#8:695\n37#8:696\n*S KotlinDebug\n*F\n+ 1 WindowInsetsRulers.android.kt\nandroidx/compose/ui/layout/WindowInsetsRulers_androidKt\n*L\n95#1:577\n111#1:635\n95#1:578\n95#1:579,5\n95#1:627,8\n111#1:636\n111#1:637,5\n111#1:685,8\n95#1:584,6\n95#1:591,2\n95#1:596,8\n95#1:607,9\n95#1:619,8\n111#1:642,6\n111#1:649,2\n111#1:654,8\n111#1:665,9\n111#1:677,8\n95#1:590\n111#1:648\n95#1:593,3\n95#1:616,3\n111#1:651,3\n111#1:674,3\n95#1:604\n95#1:605,2\n111#1:662\n111#1:663,2\n228#1:693\n229#1:694\n230#1:695\n231#1:696\n*E\n"})
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final androidx.collection.r<j0> f5472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final j0[] f5473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final androidx.collection.j0<j0> f5474c;

    static {
        androidx.collection.j0 j0Var = new androidx.collection.j0(8);
        int iH = l1.r.h();
        j0.Companion companion = j0.INSTANCE;
        j0Var.r(iH, companion.f());
        j0Var.r(l1.r.g(), companion.e());
        j0Var.r(l1.r.b(), companion.a());
        j0Var.r(l1.r.d(), companion.c());
        j0Var.r(l1.r.j(), companion.g());
        j0Var.r(l1.r.f(), companion.d());
        j0Var.r(l1.r.k(), companion.h());
        f5472a = j0Var;
        f5473b = new j0[]{companion.f(), companion.e(), companion.a(), companion.h(), companion.g(), companion.d(), companion.c(), companion.i(), companion.b()};
        androidx.collection.j0<j0> j0Var2 = new androidx.collection.j0<>(7);
        j0Var2.r(l1.r.h(), companion.f());
        j0Var2.r(l1.r.g(), companion.e());
        j0Var2.r(l1.r.b(), companion.a());
        j0Var2.r(l1.r.j(), companion.g());
        j0Var2.r(l1.r.k(), companion.h());
        j0Var2.r(l1.r.f(), companion.d());
        j0Var2.r(l1.r.d(), companion.c());
        f5474c = j0Var2;
    }

    @NotNull
    public static final androidx.compose.ui.e e(@NotNull androidx.compose.ui.e eVar, @NotNull g gVar) {
        return eVar.then(new RulerProviderModifierElement(gVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(t0 t0Var, x xVar, long j6, int i6, int i7) {
        if (x0.b(j6, y0.a())) {
            return;
        }
        t0Var.h0(xVar.getLeft(), (int) ((j6 >>> 48) & 65535));
        t0Var.h0(xVar.getTop(), (int) ((j6 >>> 32) & 65535));
        t0Var.h0(xVar.getRight(), i6 - ((int) ((j6 >>> 16) & 65535)));
        t0Var.h0(xVar.getBottom(), i7 - ((int) (j6 & 65535)));
    }
}
