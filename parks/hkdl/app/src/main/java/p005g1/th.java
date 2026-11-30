package p005g1;

import androidx.compose.foundation.layout.i;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import h1.k1;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import u2.c0;
import u2.d0;
import u2.e0;
import u2.n;
import u2.o;
import u3.b;
import u3.t;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJK\u0010\u0019\u001a\u00020\u0018*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001e\u001a\u00020\u0018*\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010\"\u001a\u00020\b*\u00020 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020!0\u001b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010#J)\u0010%\u001a\u00020\b*\u00020 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020!0\u001b2\u0006\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010#J)\u0010&\u001a\u00020\b*\u00020 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020!0\u001b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010#J)\u0010'\u001a\u00020\b*\u00020 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020!0\u001b2\u0006\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0019\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001e\u00105\u001a\u0004\b6\u00107¨\u00068"}, d2 = {"Lg1/th;", "Lu2/d0;", "Lh1/k1;", "scrolledOffset", "Landroidx/compose/foundation/layout/i$m;", "titleVerticalArrangement", "Ly1/e$b;", "titleHorizontalAlignment", "", "titleBottomPadding", "Lu3/h;", "height", "<init>", "(Lh1/k1;Landroidx/compose/foundation/layout/i$m;Ly1/e$b;IFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/m;", "Lu3/b;", "constraints", "layoutHeight", "maxLayoutHeight", "Landroidx/compose/ui/layout/v;", "navigationIconPlaceable", "titlePlaceable", "actionIconsPlaceable", "titleBaseline", "Lu2/e0;", "d", "(Landroidx/compose/ui/layout/m;JIILandroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;I)Lu2/e0;", "", "Lu2/c0;", "measurables", "e", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lu2/e0;", "Lu2/o;", "Lu2/n;", "c", "(Lu2/o;Ljava/util/List;I)I", "width", "j", "f", "b", "a", "Lh1/k1;", "getScrolledOffset", "()Lh1/k1;", "Landroidx/compose/foundation/layout/i$m;", "getTitleVerticalArrangement", "()Landroidx/compose/foundation/layout/i$m;", "Ly1/e$b;", "getTitleHorizontalAlignment", "()Ly1/e$b;", "I", "getTitleBottomPadding", "()I", "F", "getHeight-D9Ej5fM", "()F", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/TopAppBarMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,3517:1\n563#2,2:3518\n34#2,6:3520\n565#2:3526\n563#2,2:3527\n34#2,6:3529\n565#2:3535\n563#2,2:3536\n34#2,6:3538\n565#2:3544\n133#2,3:3545\n34#2,6:3548\n136#2:3554\n320#2,8:3555\n133#2,3:3563\n34#2,6:3566\n136#2:3572\n320#2,8:3573\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/TopAppBarMeasurePolicy\n*L\n3085#1:3518,2\n3085#1:3520,6\n3085#1:3526\n3089#1:3527,2\n3089#1:3529,6\n3089#1:3535\n3101#1:3536,2\n3101#1:3538,6\n3101#1:3544\n3139#1:3545,3\n3139#1:3548,6\n3139#1:3554\n3147#1:3555,8\n3154#1:3563,3\n3154#1:3566,6\n3154#1:3572\n3162#1:3573,8\n*E\n"})
final class th implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final k1 scrolledOffset;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final i.m titleVerticalArrangement;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final e.b titleHorizontalAlignment;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int titleBottomPadding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float height;

    public /* synthetic */ th(k1 k1Var, i.m mVar, e.b bVar, int i6, float f6, DefaultConstructorMarker defaultConstructorMarker) {
        this(k1Var, mVar, bVar, i6, f6);
    }

    private final e0 d(final m mVar, final long j6, final int i6, final int i7, final v vVar, final v vVar2, final v vVar3, final int i8) {
        return m.q1(mVar, b.l(j6), i6, null, new Function1() { // from class: g1.sh
            public final Object invoke(Object obj) {
                return th.g(vVar, i6, vVar2, vVar3, j6, mVar, this, i8, i7, (v.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:12:0x0068  */
    /* JADX WARN: Code duplicated, block: B:14:0x0072  */
    /* JADX WARN: Code duplicated, block: B:16:0x007d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0081  */
    /* JADX WARN: Code duplicated, block: B:19:0x0088  */
    /* JADX WARN: Code duplicated, block: B:21:0x0096  */
    public static final Unit g(v vVar, int i6, v vVar2, v vVar3, long j6, m mVar, th thVar, int i7, int i8, v.a aVar) {
        int iL;
        i.m mVar2;
        i iVar;
        boolean zAreEqual;
        int i9;
        int i10;
        int height;
        int height2;
        int height3;
        v.a.R(aVar, vVar, 0, (i6 - vVar.getHeight()) / 2, 0.0f, 4, null);
        int iMax = Math.max(mVar.o1(C0340z.f15527k), vVar.getWidth());
        int width = vVar3.getWidth();
        int iA = thVar.titleHorizontalAlignment.a(vVar2.getWidth(), b.l(j6), t.Ltr);
        if (iA >= iMax) {
            if (vVar2.getWidth() + iA > b.l(j6) - width) {
                iL = (b.l(j6) - width) - (vVar2.getWidth() + iA);
            }
            int i11 = iA;
            mVar2 = thVar.titleVerticalArrangement;
            iVar = i.f3440a;
            if (Intrinsics.areEqual(mVar2, iVar.e())) {
                zAreEqual = Intrinsics.areEqual(mVar2, iVar.d());
                i9 = 0;
                if (zAreEqual) {
                    i10 = thVar.titleBottomPadding;
                    if (i10 == 0) {
                        height3 = i6 - vVar2.getHeight();
                    } else {
                        height = i10 - (vVar2.getHeight() - i7);
                        height2 = vVar2.getHeight() + height;
                        if (height2 > i8) {
                            height -= height2 - i8;
                        }
                        height3 = (i6 - vVar2.getHeight()) - Math.max(0, height);
                    }
                }
                v.a.R(aVar, vVar2, i11, i9, 0.0f, 4, null);
                v.a.R(aVar, vVar3, b.l(j6) - vVar3.getWidth(), (i6 - vVar3.getHeight()) / 2, 0.0f, 4, null);
                return Unit.INSTANCE;
            }
            height3 = (i6 - vVar2.getHeight()) / 2;
            i9 = height3;
            v.a.R(aVar, vVar2, i11, i9, 0.0f, 4, null);
            v.a.R(aVar, vVar3, b.l(j6) - vVar3.getWidth(), (i6 - vVar3.getHeight()) / 2, 0.0f, 4, null);
            return Unit.INSTANCE;
        }
        iL = iMax - iA;
        iA += iL;
        int i12 = iA;
        mVar2 = thVar.titleVerticalArrangement;
        iVar = i.f3440a;
        if (Intrinsics.areEqual(mVar2, iVar.e())) {
            zAreEqual = Intrinsics.areEqual(mVar2, iVar.d());
            i9 = 0;
            if (zAreEqual) {
                i10 = thVar.titleBottomPadding;
                if (i10 == 0) {
                    height3 = i6 - vVar2.getHeight();
                } else {
                    height = i10 - (vVar2.getHeight() - i7);
                    height2 = vVar2.getHeight() + height;
                    if (height2 > i8) {
                        height -= height2 - i8;
                    }
                    height3 = (i6 - vVar2.getHeight()) - Math.max(0, height);
                }
            }
            v.a.R(aVar, vVar2, i12, i9, 0.0f, 4, null);
            v.a.R(aVar, vVar3, b.l(j6) - vVar3.getWidth(), (i6 - vVar3.getHeight()) / 2, 0.0f, 4, null);
            return Unit.INSTANCE;
        }
        height3 = (i6 - vVar2.getHeight()) / 2;
        i9 = height3;
        v.a.R(aVar, vVar2, i12, i9, 0.0f, 4, null);
        v.a.R(aVar, vVar3, b.l(j6) - vVar3.getWidth(), (i6 - vVar3.getHeight()) / 2, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    @Override // u2.d0
    public int b(o oVar, List<? extends n> list, int i6) {
        Integer numValueOf;
        int iO1 = oVar.o1(this.height);
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(list.get(0).S(i6));
            int lastIndex = CollectionsKt.getLastIndex(list);
            int i7 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i7).S(i6));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i7 == lastIndex) {
                        break;
                    }
                    i7++;
                }
            }
        } else {
            numValueOf = null;
        }
        return Math.max(iO1, numValueOf != null ? numValueOf.intValue() : 0);
    }

    @Override // u2.d0
    public int c(o oVar, List<? extends n> list, int i6) {
        int size = list.size();
        int iK0 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            iK0 += list.get(i7).k0(i6);
        }
        return iK0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // u2.d0
    public e0 e(m mVar, List<? extends c0> list, long j6) throws KotlinNothingValueException {
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            c0 c0Var = list.get(i6);
            if (Intrinsics.areEqual(androidx.compose.ui.layout.i.a(c0Var), "navigationIcon")) {
                v vVarN0 = c0Var.n0(b.d(j6, 0, 0, 0, 0, 14, null));
                List<? extends c0> list2 = list;
                int size2 = list2.size();
                int i7 = 0;
                while (i7 < size2) {
                    c0 c0Var2 = list.get(i7);
                    if (Intrinsics.areEqual(androidx.compose.ui.layout.i.a(c0Var2), "actionIcons")) {
                        v vVarN1 = c0Var2.n0(b.d(j6, 0, 0, 0, 0, 14, null));
                        int iL = b.l(j6) == Integer.MAX_VALUE ? b.l(j6) : RangesKt.coerceAtLeast((b.l(j6) - vVarN0.getWidth()) - vVarN1.getWidth(), 0);
                        int size3 = list2.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            c0 c0Var3 = list.get(i8);
                            if (Intrinsics.areEqual(androidx.compose.ui.layout.i.a(c0Var3), "title")) {
                                v vVarN2 = c0Var3.n0(b.d(j6, 0, iL, 0, 0, 12, null));
                                int iO0 = vVarN2.o0(u2.b.b()) != Integer.MIN_VALUE ? vVarN2.o0(u2.b.b()) : 0;
                                float fInvoke = this.scrolledOffset.invoke();
                                int iRoundToInt = Float.isNaN(fInvoke) ? 0 : MathKt.roundToInt(fInvoke);
                                int iMax = Math.max(mVar.o1(this.height), vVarN2.getHeight());
                                if (b.k(j6) != Integer.MAX_VALUE) {
                                    iMax = RangesKt.coerceAtLeast(iRoundToInt + iMax, 0);
                                }
                                return this.d(mVar, j6, iMax, iMax, vVarN0, vVarN2, vVarN1, iO0);
                            }
                            i8++;
                            this = this;
                        }
                        w3.b.f("Collection contains no element matching the predicate.");
                        throw new KotlinNothingValueException();
                    }
                    i7++;
                    this = this;
                }
                w3.b.f("Collection contains no element matching the predicate.");
                throw new KotlinNothingValueException();
            }
        }
        w3.b.f("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    }

    @Override // u2.d0
    public int f(o oVar, List<? extends n> list, int i6) {
        int size = list.size();
        int iM0 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            iM0 += list.get(i7).m0(i6);
        }
        return iM0;
    }

    @Override // u2.d0
    public int j(o oVar, List<? extends n> list, int i6) {
        Integer numValueOf;
        int iO1 = oVar.o1(this.height);
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(list.get(0).a0(i6));
            int lastIndex = CollectionsKt.getLastIndex(list);
            int i7 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i7).a0(i6));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i7 == lastIndex) {
                        break;
                    }
                    i7++;
                }
            }
        } else {
            numValueOf = null;
        }
        return Math.max(iO1, numValueOf != null ? numValueOf.intValue() : 0);
    }

    private th(k1 k1Var, i.m mVar, e.b bVar, int i6, float f6) {
        this.scrolledOffset = k1Var;
        this.titleVerticalArrangement = mVar;
        this.titleHorizontalAlignment = bVar;
        this.titleBottomPadding = i6;
        this.height = f6;
    }
}
