package h1;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p005g1.f8;

/* JADX INFO: renamed from: h1.h1, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u00128\b\u0002\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u001eRG\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00107\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00104R\u0014\u00109\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00104R\u0014\u0010;\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00104R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010>R\u0014\u0010C\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010>R\u0014\u0010E\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010>R\u0014\u0010G\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010>¨\u0006H"}, d2 = {"Lh1/h1;", "Landroidx/compose/ui/window/q;", "Lu3/j;", "contentOffset", "Lu3/d;", "density", "", "verticalMargin", "Lkotlin/Function2;", "Lu3/p;", "Lkotlin/ParameterName;", "name", "anchorBounds", "menuBounds", "", "onPositionCalculated", "<init>", "(JLu3/d;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lu3/r;", "windowSize", "Lu3/t;", "layoutDirection", "popupContentSize", "Lu3/n;", "a", "(Lu3/p;JLu3/t;J)J", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getContentOffset-RKDOV3M", "()J", "b", "Lu3/d;", "getDensity", "()Lu3/d;", "c", "I", "getVerticalMargin", "d", "Lkotlin/jvm/functions/Function2;", "getOnPositionCalculated", "()Lkotlin/jvm/functions/Function2;", "Lh1/r1$a;", "e", "Lh1/r1$a;", "startToAnchorStart", "f", "endToAnchorEnd", "g", "leftToWindowLeft", "h", "rightToWindowRight", "Lh1/r1$b;", "i", "Lh1/r1$b;", "topToAnchorBottom", "j", "bottomToAnchorTop", "k", "centerToAnchorTop", "l", "topToWindowTop", "m", "bottomToWindowBottom", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenuPosition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuPosition.kt\nandroidx/compose/material3/internal/DropdownMenuPositionProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,394:1\n1#2:395\n54#3:396\n54#3:398\n54#3:400\n59#3:402\n59#3:404\n59#3:406\n85#4:397\n85#4:399\n85#4:401\n90#4:403\n90#4:405\n90#4:407\n80#4:409\n32#5:408\n*S KotlinDebug\n*F\n+ 1 MenuPosition.kt\nandroidx/compose/material3/internal/DropdownMenuPositionProvider\n*L\n333#1:396\n345#1:398\n350#1:400\n362#1:402\n374#1:404\n379#1:406\n333#1:397\n345#1:399\n350#1:401\n362#1:403\n374#1:405\n379#1:407\n386#1:409\n386#1:408\n*E\n"})
public final /* data */ class DropdownMenuPositionProvider implements androidx.compose.ui.window.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final long contentOffset;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final u3.d density;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final int verticalMargin;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final Function2<u3.p, u3.p, Unit> onPositionCalculated;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final r1.a startToAnchorStart;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final r1.a endToAnchorEnd;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final r1.a leftToWindowLeft;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final r1.a rightToWindowRight;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final r1.b topToAnchorBottom;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final r1.b bottomToAnchorTop;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final r1.b centerToAnchorTop;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final r1.b topToWindowTop;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final r1.b bottomToWindowBottom;

    public /* synthetic */ DropdownMenuPositionProvider(long j6, u3.d dVar, int i6, Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, dVar, i6, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(u3.p pVar, u3.p pVar2) {
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.ui.window.q
    public long a(u3.p anchorBounds, long windowSize, u3.t layoutDirection, long popupContentSize) {
        u3.p pVar;
        long j6;
        char c7;
        int iA;
        int i6;
        int i7;
        char c8 = ' ';
        int i8 = (int) (windowSize >> 32);
        List listListOf = CollectionsKt.listOf(new r1.a[]{this.startToAnchorStart, this.endToAnchorEnd, u3.n.i(anchorBounds.e()) < i8 / 2 ? this.leftToWindowLeft : this.rightToWindowRight});
        int size = listListOf.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                pVar = anchorBounds;
                j6 = windowSize;
                c7 = c8;
                iA = 0;
                break;
            }
            r1.a aVar = (r1.a) listListOf.get(i9);
            int i10 = (int) (popupContentSize >> c8);
            int i11 = size;
            c7 = c8;
            j6 = windowSize;
            int i12 = i9;
            pVar = anchorBounds;
            iA = aVar.a(pVar, j6, i10, layoutDirection);
            if (i12 == CollectionsKt.getLastIndex(listListOf) || (iA >= 0 && i10 + iA <= i8)) {
                break;
            }
            i9 = i12 + 1;
            size = i11;
            c8 = c7;
        }
        int i13 = (int) (j6 & 4294967295L);
        List listListOf2 = CollectionsKt.listOf(new r1.b[]{this.topToAnchorBottom, this.bottomToAnchorTop, this.centerToAnchorTop, u3.n.j(pVar.e()) < i13 / 2 ? this.topToWindowTop : this.bottomToWindowBottom});
        int size2 = listListOf2.size();
        for (int i14 = 0; i14 < size2; i14++) {
            int i15 = (int) (popupContentSize & 4294967295L);
            int iA2 = ((r1.b) listListOf2.get(i14)).a(pVar, j6, i15);
            if (i14 == CollectionsKt.getLastIndex(listListOf2) || (iA2 >= (i7 = this.verticalMargin) && i15 + iA2 <= i13 - i7)) {
                i6 = iA2;
                long jD = u3.n.d((((long) iA) << c7) | (((long) i6) & 4294967295L));
                this.onPositionCalculated.invoke(pVar, u3.q.a(jD, popupContentSize));
                return jD;
            }
        }
        i6 = 0;
        long jD2 = u3.n.d((((long) iA) << c7) | (((long) i6) & 4294967295L));
        this.onPositionCalculated.invoke(pVar, u3.q.a(jD2, popupContentSize));
        return jD2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DropdownMenuPositionProvider)) {
            return false;
        }
        DropdownMenuPositionProvider dropdownMenuPositionProvider = (DropdownMenuPositionProvider) other;
        return u3.j.d(this.contentOffset, dropdownMenuPositionProvider.contentOffset) && Intrinsics.areEqual(this.density, dropdownMenuPositionProvider.density) && this.verticalMargin == dropdownMenuPositionProvider.verticalMargin && Intrinsics.areEqual(this.onPositionCalculated, dropdownMenuPositionProvider.onPositionCalculated);
    }

    public int hashCode() {
        return (((((u3.j.g(this.contentOffset) * 31) + this.density.hashCode()) * 31) + Integer.hashCode(this.verticalMargin)) * 31) + this.onPositionCalculated.hashCode();
    }

    public String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) u3.j.h(this.contentOffset)) + ", density=" + this.density + ", verticalMargin=" + this.verticalMargin + ", onPositionCalculated=" + this.onPositionCalculated + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    private DropdownMenuPositionProvider(long j6, u3.d dVar, int i6, Function2<? super u3.p, ? super u3.p, Unit> function2) {
        this.contentOffset = j6;
        this.density = dVar;
        this.verticalMargin = i6;
        this.onPositionCalculated = function2;
        int iO1 = dVar.o1(u3.j.e(j6));
        r1 r1Var = r1.f16398a;
        this.startToAnchorStart = r1Var.k(iO1);
        this.endToAnchorEnd = r1Var.e(iO1);
        this.leftToWindowLeft = r1Var.g(0);
        this.rightToWindowRight = r1Var.i(0);
        int iO2 = dVar.o1(u3.j.f(j6));
        this.topToAnchorBottom = r1Var.m(iO2);
        this.bottomToAnchorTop = r1Var.a(iO2);
        this.centerToAnchorTop = r1Var.d(iO2);
        this.topToWindowTop = r1Var.o(i6);
        this.bottomToWindowBottom = r1Var.c(i6);
    }

    public /* synthetic */ DropdownMenuPositionProvider(long j6, u3.d dVar, int i6, Function2 function2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, dVar, (i7 & 4) != 0 ? dVar.o1(f8.n()) : i6, (i7 & 8) != 0 ? new Function2() { // from class: h1.g1
            public final Object invoke(Object obj, Object obj2) {
                return DropdownMenuPositionProvider.c((u3.p) obj, (u3.p) obj2);
            }
        } : function2, null);
    }
}
