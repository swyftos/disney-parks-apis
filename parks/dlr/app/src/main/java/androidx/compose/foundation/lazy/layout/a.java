package androidx.compose.foundation.lazy.layout;

import androidx.collection.h0;
import androidx.collection.j0;
import androidx.collection.k0;
import androidx.compose.foundation.lazy.layout.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\b!\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u001b\u0010\u0011\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012JK\u0010\u001b\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJG\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001f\u0010 J#\u0010#\u001a\u00020\u0013*\u00020\t2\u0006\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u0013H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u0013H\u0002¢\u0006\u0004\b(\u0010'J\u001f\u0010+\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u0013H\u0002¢\u0006\u0004\b+\u0010'J#\u0010-\u001a\u00020\u0006*\u00020\t2\u0006\u0010!\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u0013H\u0002¢\u0006\u0004\b-\u0010.J\u0013\u0010/\u001a\u00020\u0006*\u00020\tH\u0002¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b1\u0010\rJ\u0011\u00102\u001a\u00020\u0006*\u00020\t¢\u0006\u0004\b2\u00100J\r\u00103\u001a\u00020\u000f¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0006¢\u0006\u0004\b5\u0010\bR \u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020807068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010F\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010I\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010L\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR$\u0010Q\u001a\u00020\u00132\u0006\u0010M\u001a\u00020\u00138\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bN\u0010H\u001a\u0004\bO\u0010PR$\u0010T\u001a\u00020\u00132\u0006\u0010M\u001a\u00020\u00138\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bR\u0010H\u001a\u0004\bS\u0010PR\u0016\u0010U\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010HR\u0016\u0010V\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010HR\u0016\u0010W\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010KR\u0016\u0010\u001e\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010H¨\u0006X"}, d2 = {"Landroidx/compose/foundation/lazy/layout/a;", "", "Lk0/p;", "cacheWindow", "<init>", "(Lk0/p;)V", "", "B", "()V", "Landroidx/compose/foundation/lazy/layout/b;", "", "delta", "k", "(Landroidx/compose/foundation/lazy/layout/b;F)V", "l", "", "refillForward", "w", "(Landroidx/compose/foundation/lazy/layout/b;Z)V", "", "visibleWindowStart", "visibleWindowEnd", "prefetchForwardWindow", "mainAxisExtraSpaceEnd", "mainAxisExtraSpaceStart", "scrollDelta", "applyForwardPrefetch", "t", "(Landroidx/compose/foundation/lazy/layout/b;IIIIIFZ)V", "keepAroundWindow", "itemsCount", "s", "(IIIIIFI)V", "index", "isUrgent", "m", "(Landroidx/compose/foundation/lazy/layout/b;IZ)I", "size", "i", "(II)V", "j", "startLine", "endLine", "x", "itemSize", "r", "(Landroidx/compose/foundation/lazy/layout/b;II)V", "z", "(Landroidx/compose/foundation/lazy/layout/b;)V", "u", "v", "q", "()Z", "y", "Landroidx/collection/j0;", "", "Landroidx/compose/foundation/lazy/layout/j$b;", "a", "Landroidx/collection/j0;", "prefetchWindowHandles", "Landroidx/collection/k0;", "b", "Landroidx/collection/k0;", "indicesToRemove", "Landroidx/collection/h0;", "c", "Landroidx/collection/h0;", "windowCache", "d", "F", "previousPassDelta", "e", "I", "previousPassItemCount", "f", "Z", "hasUpdatedVisibleItemsOnce", "value", "g", "p", "()I", "prefetchWindowStartLine", "h", "o", "prefetchWindowEndLine", "prefetchWindowStartExtraSpace", "prefetchWindowEndExtraSpace", "shouldRefillWindow", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCacheWindowLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheWindowLogic.kt\nandroidx/compose/foundation/lazy/layout/CacheWindowLogic\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CacheWindowLogic.kt\nandroidx/compose/foundation/lazy/layout/CacheWindowLogicKt\n+ 4 IntObjectMap.kt\nandroidx/collection/MutableIntObjectMap\n+ 5 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 8 IntIntMap.kt\nandroidx/collection/IntIntMap\n+ 9 IntSet.kt\nandroidx/collection/IntSet\n*L\n1#1,469:1\n1#2:470\n1#2:472\n463#3:471\n464#3:473\n747#4:474\n749#4:488\n750#4,3:494\n753#4:503\n354#5,6:475\n364#5,3:482\n367#5,2:486\n370#5,6:497\n390#5,3:519\n354#5,6:522\n364#5,3:529\n367#5,9:533\n393#5:542\n1399#6:481\n1270#6:485\n1399#6:528\n1270#6:532\n1399#6:552\n1270#6:556\n1399#6:578\n1270#6:582\n35#7,5:489\n35#7,5:504\n35#7,5:509\n35#7,5:514\n35#7,5:585\n395#8,3:543\n359#8,6:546\n369#8,3:553\n372#8,9:557\n398#8:566\n255#9,4:567\n225#9,7:571\n236#9,3:579\n239#9,2:583\n242#9,6:590\n259#9:596\n*S KotlinDebug\n*F\n+ 1 CacheWindowLogic.kt\nandroidx/compose/foundation/lazy/layout/CacheWindowLogic\n*L\n126#1:472\n126#1:471\n126#1:473\n212#1:474\n212#1:488\n212#1:494,3\n212#1:503\n212#1:475,6\n212#1:482,3\n212#1:486,2\n212#1:497,6\n392#1:519,3\n392#1:522,6\n392#1:529,3\n392#1:533,9\n392#1:542\n212#1:481\n212#1:485\n392#1:528\n392#1:532\n394#1:552\n394#1:556\n396#1:578\n396#1:582\n213#1:489,5\n347#1:504,5\n355#1:509,5\n386#1:514,5\n397#1:585,5\n394#1:543,3\n394#1:546,6\n394#1:553,3\n394#1:557,9\n394#1:566\n396#1:567,4\n396#1:571,7\n396#1:579,3\n396#1:583,2\n396#1:590,6\n396#1:596\n*E\n"})
public abstract class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float previousPassDelta;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean hasUpdatedVisibleItemsOnce;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int prefetchWindowStartExtraSpace;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int prefetchWindowEndExtraSpace;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean shouldRefillWindow;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int itemsCount;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j0<List<j.b>> prefetchWindowHandles = androidx.collection.s.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final k0 indicesToRemove = androidx.collection.u.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final h0 windowCache = androidx.collection.n.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int previousPassItemCount = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int prefetchWindowStartLine = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int prefetchWindowEndLine = androidx.customview.widget.a.INVALID_ID;

    public a(@NotNull p005k0.p pVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(a aVar, b bVar, int i6, int i7) {
        aVar.r(bVar, i6, i7);
        return Unit.INSTANCE;
    }

    private final void B() {
        z3.a.a("prefetchWindowStartExtraSpace", this.prefetchWindowStartExtraSpace);
        z3.a.a("prefetchWindowEndExtraSpace", this.prefetchWindowEndExtraSpace);
        z3.a.a("prefetchWindowStartIndex", this.prefetchWindowStartLine);
        z3.a.a("prefetchWindowEndIndex", this.prefetchWindowEndLine);
    }

    private final void i(int index, int size) {
        this.windowCache.t(index, size);
        if (index > this.prefetchWindowEndLine) {
            this.prefetchWindowEndLine = index;
            this.prefetchWindowEndExtraSpace -= size;
        } else if (index < this.prefetchWindowStartLine) {
            this.prefetchWindowStartLine = index;
            this.prefetchWindowStartExtraSpace -= size;
        }
    }

    private final void j(int index, int size) {
        if (this.windowCache.a(index) && this.windowCache.c(index) != size) {
            this.shouldRefillWindow = true;
        }
        this.windowCache.t(index, size);
        this.prefetchWindowStartLine = Math.min(this.prefetchWindowStartLine, index);
        this.prefetchWindowEndLine = Math.max(this.prefetchWindowEndLine, index);
        List<j.b> listO = this.prefetchWindowHandles.o(index);
        if (listO != null) {
            int size2 = listO.size();
            for (int i6 = 0; i6 < size2; i6++) {
                listO.get(i6).cancel();
            }
        }
    }

    private final void k(b bVar, float f6) {
        if (bVar.d()) {
            bVar.g();
            if (bVar.getDensity() != null) {
                throw null;
            }
            this.itemsCount = bVar.c();
            int i6 = bVar.i();
            int iM = bVar.m();
            int iC = bVar.c();
            s(i6, iM, bVar.o(), bVar.n(), 0, f6, iC);
        }
    }

    private final void l(b bVar, float f6) {
        if (bVar.d()) {
            bVar.g();
            if (bVar.getDensity() != null) {
                throw null;
            }
            t(bVar, bVar.i(), bVar.m(), 0, bVar.o(), bVar.n(), f6, f6 <= 0.0f);
        }
    }

    private final int m(final b bVar, int i6, boolean z5) {
        List<j.b> listB;
        List<j.b> listB2;
        if (this.windowCache.a(i6)) {
            return this.windowCache.c(i6);
        }
        int i7 = 0;
        if (this.prefetchWindowHandles.a(i6)) {
            if (z5 && (listB2 = this.prefetchWindowHandles.b(i6)) != null) {
                int size = listB2.size();
                while (i7 < size) {
                    listB2.get(i7).d();
                    i7++;
                }
            }
            return -1;
        }
        this.prefetchWindowHandles.r(i6, bVar.e(i6, new Function2() { // from class: k0.e
            public final Object invoke(Object obj, Object obj2) {
                return a.n(this.f17285a, bVar, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        }));
        if (z5 && (listB = this.prefetchWindowHandles.b(i6)) != null) {
            int size2 = listB.size();
            while (i7 < size2) {
                listB.get(i7).d();
                i7++;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(a aVar, b bVar, int i6, int i7) {
        aVar.r(bVar, i6, i7);
        return Unit.INSTANCE;
    }

    private final void r(b bVar, int i6, int i7) {
        i(i6, i7);
        z(bVar);
        B();
    }

    private final void s(int visibleWindowStart, int visibleWindowEnd, int mainAxisExtraSpaceEnd, int mainAxisExtraSpaceStart, int keepAroundWindow, float scrollDelta, int itemsCount) {
        int i6;
        int i7;
        if (scrollDelta <= 0.0f) {
            this.prefetchWindowStartExtraSpace = keepAroundWindow - mainAxisExtraSpaceStart;
            this.prefetchWindowStartLine = visibleWindowStart;
            while (this.prefetchWindowStartExtraSpace > 0 && (i7 = this.prefetchWindowStartLine) > 0 && this.windowCache.a(i7 - 1)) {
                int iC = this.windowCache.c(this.prefetchWindowStartLine - 1);
                this.prefetchWindowStartLine--;
                this.prefetchWindowStartExtraSpace -= iC;
            }
            x(0, this.prefetchWindowStartLine - 1);
            return;
        }
        this.prefetchWindowEndExtraSpace = keepAroundWindow - mainAxisExtraSpaceEnd;
        this.prefetchWindowEndLine = visibleWindowEnd;
        while (this.prefetchWindowEndExtraSpace > 0 && (i6 = this.prefetchWindowEndLine) < itemsCount - 1 && this.windowCache.a(i6 + 1)) {
            int iC2 = this.windowCache.c(this.prefetchWindowEndLine + 1);
            this.prefetchWindowEndLine++;
            this.prefetchWindowEndExtraSpace -= iC2;
        }
        x(this.prefetchWindowEndLine + 1, itemsCount - 1);
    }

    private final void t(b bVar, int i6, int i7, int i8, int i9, int i10, float f6, boolean z5) {
        int i11;
        boolean z6 = Math.signum(f6) == Math.signum(this.previousPassDelta);
        if (!z5) {
            if (!z6 || this.shouldRefillWindow) {
                this.prefetchWindowStartExtraSpace = i8 - i10;
                this.prefetchWindowStartLine = i6;
            } else {
                this.prefetchWindowStartExtraSpace += MathKt.roundToInt(Math.abs(f6));
            }
            while (this.prefetchWindowStartExtraSpace > 0 && (i11 = this.prefetchWindowStartLine) > 0) {
                int iM = m(bVar, this.prefetchWindowStartLine - 1, i11 + (-1) == i6 + (-1) && Math.abs(f6) >= ((float) i10));
                if (iM == -1) {
                    return;
                }
                this.prefetchWindowStartLine--;
                this.prefetchWindowStartExtraSpace -= iM;
            }
            return;
        }
        if (!z6 || this.shouldRefillWindow) {
            this.prefetchWindowEndExtraSpace = i8 - i9;
            this.prefetchWindowEndLine = i7;
        } else {
            this.prefetchWindowEndExtraSpace += MathKt.roundToInt(Math.abs(f6));
        }
        while (this.prefetchWindowEndExtraSpace > 0 && bVar.l(this.prefetchWindowEndLine) != -1 && bVar.l(this.prefetchWindowEndLine) < this.itemsCount - 1) {
            int iM2 = m(bVar, this.prefetchWindowEndLine + 1, this.prefetchWindowEndLine + 1 == i7 + 1 && Math.abs(f6) >= ((float) i9));
            if (iM2 == -1) {
                return;
            }
            this.prefetchWindowEndLine++;
            this.prefetchWindowEndExtraSpace -= iM2;
        }
    }

    private final void w(b bVar, boolean z5) {
        if (bVar.d()) {
            bVar.g();
            if (bVar.getDensity() != null) {
                throw null;
            }
            t(bVar, bVar.i(), bVar.m(), 0, bVar.o(), bVar.n(), 0.0f, z5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b8 A[LOOP:2: B:28:0x0086->B:41:0x00b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x00bb A[EDGE_INSN: B:68:0x00bb->B:42:0x00bb BREAK  A[LOOP:2: B:28:0x0086->B:41:0x00b8], SYNTHETIC] */
    private final void x(int startLine, int endLine) {
        char c6;
        long j6;
        long j7;
        long j8;
        int i6;
        char c7;
        this.indicesToRemove.i();
        j0<List<j.b>> j0Var = this.prefetchWindowHandles;
        int[] iArr = j0Var.keys;
        long[] jArr = j0Var.metadata;
        int length = jArr.length - 2;
        char c8 = 7;
        long j9 = -9187201950435737472L;
        if (length >= 0) {
            int i7 = 0;
            j7 = 128;
            while (true) {
                long j10 = jArr[i7];
                j8 = 255;
                if ((((~j10) << c8) & j10 & j9) != j9) {
                    int i8 = 8 - ((~(i7 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j10 & 255) < 128) {
                            c7 = c8;
                            int i10 = iArr[(i7 << 3) + i9];
                            if (startLine <= i10 && i10 <= endLine) {
                                this.indicesToRemove.g(i10);
                            }
                            j10 >>= 8;
                            i9++;
                            c8 = c7;
                            j9 = j9;
                        } else {
                            c7 = c8;
                        }
                        j10 >>= 8;
                        i9++;
                        c8 = c7;
                        j9 = j9;
                    }
                    c6 = c8;
                    j6 = j9;
                    if (i8 != 8) {
                        break;
                    }
                } else {
                    c6 = c8;
                    j6 = j9;
                }
                if (i7 == length) {
                    break;
                }
                i7++;
                c8 = c6;
                j9 = j6;
            }
        } else {
            c6 = 7;
            j6 = -9187201950435737472L;
            j7 = 128;
            j8 = 255;
        }
        h0 h0Var = this.windowCache;
        int[] iArr2 = h0Var.keys;
        long[] jArr2 = h0Var.metadata;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i11 = 0;
            while (true) {
                long j11 = jArr2[i11];
                if ((((~j11) << c6) & j11 & j6) == j6) {
                    if (i11 != length2) {
                        break;
                        break;
                    }
                    i11++;
                } else {
                    int i12 = 8 - ((~(i11 - length2)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((j11 & j8) < j7 && startLine <= (i6 = iArr2[(i11 << 3) + i13]) && i6 <= endLine) {
                            this.indicesToRemove.g(i6);
                        }
                        j11 >>= 8;
                    }
                    if (i12 != 8) {
                        break;
                    } else if (i11 != length2) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
        }
        k0 k0Var = this.indicesToRemove;
        int[] iArr3 = k0Var.elements;
        long[] jArr3 = k0Var.metadata;
        int length3 = jArr3.length - 2;
        if (length3 < 0) {
            return;
        }
        int i14 = 0;
        while (true) {
            long j12 = jArr3[i14];
            if ((((~j12) << c6) & j12 & j6) != j6) {
                int i15 = 8 - ((~(i14 - length3)) >>> 31);
                for (int i16 = 0; i16 < i15; i16++) {
                    if ((j12 & j8) < j7) {
                        int i17 = iArr3[(i14 << 3) + i16];
                        List<j.b> listO = this.prefetchWindowHandles.o(i17);
                        if (listO != null) {
                            int size = listO.size();
                            for (int i18 = 0; i18 < size; i18++) {
                                listO.get(i18).cancel();
                            }
                        }
                        this.windowCache.q(i17);
                    }
                    j12 >>= 8;
                }
                if (i15 != 8) {
                    return;
                }
            }
            if (i14 == length3) {
                return;
            } else {
                i14++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    private final void z(final b bVar) {
        int i6;
        if (Math.signum(this.previousPassDelta) <= 0.0f) {
            if (this.prefetchWindowEndExtraSpace > 0) {
                i6 = this.prefetchWindowEndLine + 1;
            } else {
                i6 = -1;
            }
        } else if (Math.signum(this.previousPassDelta) <= 0.0f || this.prefetchWindowStartExtraSpace <= 0) {
            i6 = -1;
        } else {
            i6 = this.prefetchWindowStartLine - 1;
        }
        if (i6 <= 0 || bVar.l(i6) == -1 || bVar.l(i6) >= this.itemsCount) {
            return;
        }
        this.prefetchWindowHandles.r(i6, bVar.e(i6, new Function2() { // from class: k0.f
            public final Object invoke(Object obj, Object obj2) {
                return a.A(this.f17291a, bVar, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        }));
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final int getPrefetchWindowEndLine() {
        return this.prefetchWindowEndLine;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final int getPrefetchWindowStartLine() {
        return this.prefetchWindowStartLine;
    }

    public final boolean q() {
        return (this.prefetchWindowStartLine == Integer.MAX_VALUE || this.prefetchWindowEndLine == Integer.MIN_VALUE) ? false : true;
    }

    public final void u(@NotNull b bVar, float f6) {
        B();
        k(bVar, f6);
        l(bVar, f6);
        this.previousPassDelta = f6;
        B();
    }

    public final void v(@NotNull b bVar) {
        if (!this.hasUpdatedVisibleItemsOnce) {
            if (bVar.getDensity() != null) {
                bVar.g();
                throw null;
            }
            this.hasUpdatedVisibleItemsOnce = true;
        }
        int i6 = this.previousPassItemCount;
        if (i6 != -1 && i6 != bVar.c()) {
            this.shouldRefillWindow = true;
            this.prefetchWindowStartLine = RangesKt.coerceAtLeast(this.prefetchWindowStartLine, 0);
            int iH = bVar.h();
            if (iH != -1) {
                this.prefetchWindowEndLine = RangesKt.coerceAtMost(this.prefetchWindowEndLine, iH);
            }
        }
        this.itemsCount = bVar.c();
        if (bVar.d()) {
            int iK = bVar.k();
            for (int i7 = 0; i7 < iK; i7++) {
                j(bVar.j(i7), bVar.f(i7));
            }
            if (this.shouldRefillWindow) {
                w(bVar, this.previousPassDelta <= 0.0f);
                this.shouldRefillWindow = false;
            }
        } else {
            y();
        }
        this.previousPassItemCount = bVar.c();
    }

    public final void y() {
        this.prefetchWindowStartLine = Integer.MAX_VALUE;
        this.prefetchWindowEndLine = androidx.customview.widget.a.INVALID_ID;
        this.prefetchWindowStartExtraSpace = 0;
        this.prefetchWindowEndExtraSpace = 0;
        this.shouldRefillWindow = false;
        this.windowCache.i();
        j0<List<j.b>> j0Var = this.prefetchWindowHandles;
        long[] jArr = j0Var.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i6 = 0;
        while (true) {
            long j6 = jArr[i6];
            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8 - ((~(i6 - length)) >>> 31);
                for (int i8 = 0; i8 < i7; i8++) {
                    if ((255 & j6) < 128) {
                        int i9 = (i6 << 3) + i8;
                        int i10 = j0Var.keys[i9];
                        List list = (List) j0Var.values[i9];
                        int size = list.size();
                        for (int i11 = 0; i11 < size; i11++) {
                            ((j.b) list.get(i11)).cancel();
                        }
                        j0Var.p(i9);
                    }
                    j6 >>= 8;
                }
                if (i7 != 8) {
                    return;
                }
            }
            if (i6 == length) {
                return;
            } else {
                i6++;
            }
        }
    }
}
