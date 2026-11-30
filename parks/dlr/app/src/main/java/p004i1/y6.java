package p004i1;

import androidx.compose.ui.window.q;
import j1.r1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.v4;
import x3.d;
import x3.n;
import x3.p;
import x3.r;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u00128\b\u0002\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00070\n¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010!RG\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00070\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00101\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010.R\u0014\u00103\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010.R\u0014\u00105\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010.R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010;\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00108R\u0014\u0010=\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00108R\u0014\u0010?\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00108¨\u0006@"}, d2 = {"Li1/y6;", "Landroidx/compose/ui/window/q;", "Lx3/d;", "density", "", "topWindowInsets", "Ln1/v4;", "", "keyboardSignalState", "verticalMargin", "Lkotlin/Function2;", "Lx3/p;", "Lkotlin/ParameterName;", "name", "anchorBounds", "menuBounds", "onPositionCalculated", "<init>", "(Lx3/d;ILn1/v4;ILkotlin/jvm/functions/Function2;)V", "Lx3/r;", "windowSize", "Lx3/t;", "layoutDirection", "popupContentSize", "Lx3/n;", "a", "(Lx3/p;JLx3/t;J)J", "Lx3/d;", "getDensity", "()Lx3/d;", "b", "I", "getTopWindowInsets", "()I", "c", "Ln1/v4;", "getKeyboardSignalState", "()Ln1/v4;", "d", "getVerticalMargin", "e", "Lkotlin/jvm/functions/Function2;", "getOnPositionCalculated", "()Lkotlin/jvm/functions/Function2;", "Lj1/r1$a;", "f", "Lj1/r1$a;", "startToAnchorStart", "g", "endToAnchorEnd", "h", "leftToWindowLeft", "i", "rightToWindowRight", "Lj1/r1$b;", "j", "Lj1/r1$b;", "topToAnchorBottom", "k", "bottomToAnchorTop", "l", "topToWindowTop", "m", "bottomToWindowBottom", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExposedDropdownMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuPositionProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 6 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1537:1\n1#2:1538\n54#3:1539\n59#3:1541\n54#3:1545\n54#3:1547\n54#3:1549\n59#3:1551\n59#3:1553\n59#3:1555\n85#4:1540\n90#4:1542\n80#4:1544\n85#4:1546\n85#4:1548\n85#4:1550\n90#4:1552\n90#4:1554\n90#4:1556\n80#4:1558\n30#5:1543\n32#6:1557\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuPositionProvider\n*L\n1313#1:1539\n1313#1:1541\n1319#1:1545\n1331#1:1547\n1336#1:1549\n1347#1:1551\n1359#1:1553\n1363#1:1555\n1313#1:1540\n1313#1:1542\n1313#1:1544\n1319#1:1546\n1331#1:1548\n1336#1:1550\n1347#1:1552\n1359#1:1554\n1363#1:1556\n1370#1:1558\n1313#1:1543\n1370#1:1557\n*E\n"})
public final class y6 implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final d density;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int topWindowInsets;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final v4<Unit> keyboardSignalState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int verticalMargin;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function2<p, p, Unit> onPositionCalculated;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final r1.a startToAnchorStart;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final r1.a endToAnchorEnd;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final r1.a leftToWindowLeft;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final r1.a rightToWindowRight;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final r1.b topToAnchorBottom;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final r1.b bottomToAnchorTop;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final r1.b topToWindowTop;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final r1.b bottomToWindowBottom;

    /* JADX WARN: Multi-variable type inference failed */
    public y6(@NotNull d dVar, int i6, @Nullable v4<Unit> v4Var, int i7, @NotNull Function2<? super p, ? super p, Unit> function2) {
        this.density = dVar;
        this.topWindowInsets = i6;
        this.keyboardSignalState = v4Var;
        this.verticalMargin = i7;
        this.onPositionCalculated = function2;
        r1 r1Var = r1.f16759a;
        this.startToAnchorStart = r1.l(r1Var, 0, 1, null);
        this.endToAnchorEnd = r1.f(r1Var, 0, 1, null);
        this.leftToWindowLeft = r1.h(r1Var, 0, 1, null);
        this.rightToWindowRight = r1.j(r1Var, 0, 1, null);
        this.topToAnchorBottom = r1.n(r1Var, 0, 1, null);
        this.bottomToAnchorTop = r1.b(r1Var, 0, 1, null);
        this.topToWindowTop = r1Var.o(i7);
        this.bottomToWindowBottom = r1Var.c(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(p pVar, p pVar2) {
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.ui.window.q
    public long a(@NotNull p anchorBounds, long windowSize, @NotNull t layoutDirection, long popupContentSize) {
        p pVar;
        char c6;
        long j6;
        int iA;
        v4<Unit> v4Var = this.keyboardSignalState;
        if (v4Var != null) {
            v4Var.getValue();
        }
        char c7 = ' ';
        long j7 = 4294967295L;
        long jC = r.c((((long) (((int) (windowSize & 4294967295L)) + this.topWindowInsets)) & 4294967295L) | (((long) ((int) (windowSize >> 32))) << 32));
        int i6 = (int) (jC >> 32);
        int i7 = 0;
        List listListOf = CollectionsKt.listOf(new r1.a[]{this.startToAnchorStart, this.endToAnchorEnd, n.i(anchorBounds.e()) < i6 / 2 ? this.leftToWindowLeft : this.rightToWindowRight});
        int size = listListOf.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                pVar = anchorBounds;
                c6 = c7;
                j6 = j7;
                iA = 0;
                break;
            }
            c6 = c7;
            j6 = j7;
            int i9 = (int) (popupContentSize >> c6);
            int i10 = size;
            int i11 = i8;
            pVar = anchorBounds;
            List list = listListOf;
            iA = ((r1.a) listListOf.get(i8)).a(pVar, jC, i9, layoutDirection);
            if (i11 == CollectionsKt.getLastIndex(list) || (iA >= 0 && i9 + iA <= i6)) {
                break;
            }
            i8 = i11 + 1;
            listListOf = list;
            size = i10;
            c7 = c6;
            j7 = j6;
        }
        int i12 = (int) (jC & j6);
        List listListOf2 = CollectionsKt.listOf(new r1.b[]{this.topToAnchorBottom, this.bottomToAnchorTop, n.j(pVar.e()) < i12 / 2 ? this.topToWindowTop : this.bottomToWindowBottom});
        int size2 = listListOf2.size();
        for (int i13 = 0; i13 < size2; i13++) {
            int i14 = (int) (popupContentSize & j6);
            int iA2 = ((r1.b) listListOf2.get(i13)).a(pVar, jC, i14);
            if (i13 == CollectionsKt.getLastIndex(listListOf2) || (iA2 >= 0 && i14 + iA2 <= i12)) {
                i7 = iA2;
                break;
            }
        }
        long jD = n.d((((long) iA) << c6) | (((long) i7) & j6));
        this.onPositionCalculated.invoke(pVar, x3.q.a(jD, popupContentSize));
        return jD;
    }

    public /* synthetic */ y6(d dVar, int i6, v4 v4Var, int i7, Function2 function2, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, i6, (i8 & 4) != 0 ? null : v4Var, (i8 & 8) != 0 ? dVar.r1(k8.n()) : i7, (i8 & 16) != 0 ? new Function2() { // from class: i1.x6
            public final Object invoke(Object obj, Object obj2) {
                return y6.c((p) obj, (p) obj2);
            }
        } : function2);
    }
}
