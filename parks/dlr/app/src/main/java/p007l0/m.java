package p007l0;

import androidx.compose.ui.layout.v;
import androidx.customview.widget.a;
import b2.e;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.j1;
import x3.n;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0015\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u0002¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u00100\u001a\u0004\b,\u00101R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00102R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00103R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00104R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00108\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00106R\u0017\u0010:\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b9\u0010'\u001a\u0004\b*\u0010)R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R$\u0010\u001a\u001a\u00020\u00022\u0006\u0010?\u001a\u00020\u00028\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b@\u0010'\u001a\u0004\bA\u0010)R\u0016\u0010C\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010'R\u0018\u0010E\u001a\u00020\u0002*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010D¨\u0006F"}, d2 = {"Ll0/m;", "Ll0/n;", "", "index", "size", "", "Landroidx/compose/ui/layout/v;", "placeables", "Lx3/n;", "visualOffset", "", "key", "Ld0/j1;", "orientation", "Lb2/e$b;", "horizontalAlignment", "Lb2/e$c;", "verticalAlignment", "Lx3/t;", "layoutDirection", "", "reverseLayout", "<init>", "(IILjava/util/List;JLjava/lang/Object;Ld0/j1;Lb2/e$b;Lb2/e$c;Lx3/t;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "e", "(I)J", "offset", "layoutWidth", "layoutHeight", "", "h", "(III)V", "Landroidx/compose/ui/layout/v$a;", "scope", "g", "(Landroidx/compose/ui/layout/v$a;)V", "delta", "a", "(I)V", "I", "getIndex", "()I", "b", "f", "c", "Ljava/util/List;", "d", "J", "Ljava/lang/Object;", "()Ljava/lang/Object;", "Lb2/e$b;", "Lb2/e$c;", "Lx3/t;", "i", "Z", "j", "isVertical", "k", "crossAxisSize", "", "l", "[I", "placeableOffsets", "value", "m", "getOffset", "n", "mainAxisLayoutSize", "(Landroidx/compose/ui/layout/v;)I", "mainAxisSize", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMeasuredPage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasuredPage.kt\nandroidx/compose/foundation/pager/MeasuredPage\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,129:1\n125#1:153\n35#2,5:130\n71#2,3:135\n75#2:148\n109#3,5:138\n109#3,5:143\n97#3,4:149\n32#4:154\n32#4:156\n32#4:158\n80#5:155\n80#5:157\n80#5:159\n*S KotlinDebug\n*F\n+ 1 MeasuredPage.kt\nandroidx/compose/foundation/pager/MeasuredPage\n*L\n94#1:153\n52#1:130,5\n68#1:135,3\n68#1:148\n72#1:138,5\n79#1:143,5\n88#1:149,4\n94#1:154\n119#1:156\n125#1:158\n94#1:155\n119#1:157\n125#1:159\n*E\n"})
public final class m implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int index;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int size;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<v> placeables;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long visualOffset;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Object key;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final e.b horizontalAlignment;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final e.c verticalAlignment;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t layoutDirection;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final boolean reverseLayout;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final boolean isVertical;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final int crossAxisSize;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final int[] placeableOffsets;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private int offset;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private int mainAxisLayoutSize;

    public /* synthetic */ m(int i6, int i7, List list, long j6, Object obj, j1 j1Var, e.b bVar, e.c cVar, t tVar, boolean z5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i6, i7, list, j6, obj, j1Var, bVar, cVar, tVar, z5);
    }

    private final int d(v vVar) {
        return this.isVertical ? vVar.getHeight() : vVar.getWidth();
    }

    private final long e(int index) {
        int[] iArr = this.placeableOffsets;
        int i6 = index * 2;
        int i7 = iArr[i6];
        return n.d((((long) iArr[i6 + 1]) & 4294967295L) | (((long) i7) << 32));
    }

    public final void a(int delta) {
        this.offset = getOffset() + delta;
        int length = this.placeableOffsets.length;
        for (int i6 = 0; i6 < length; i6++) {
            boolean z5 = this.isVertical;
            if ((z5 && i6 % 2 == 1) || (!z5 && i6 % 2 == 0)) {
                int[] iArr = this.placeableOffsets;
                iArr[i6] = iArr[i6] + delta;
            }
        }
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getCrossAxisSize() {
        return this.crossAxisSize;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public Object getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    public final void g(@NotNull v.a scope) {
        v.a aVar;
        int i6;
        int iJ;
        int i7 = 0;
        if (!(this.mainAxisLayoutSize != Integer.MIN_VALUE)) {
            g0.e.a("position() should be called first");
        }
        int size = this.placeables.size();
        while (i7 < size) {
            v vVar = this.placeables.get(i7);
            long jE = e(i7);
            if (this.reverseLayout) {
                if (this.isVertical) {
                    i6 = n.i(jE);
                } else {
                    i6 = (this.mainAxisLayoutSize - n.i(jE)) - d(vVar);
                }
                if (this.isVertical) {
                    iJ = (this.mainAxisLayoutSize - n.j(jE)) - d(vVar);
                } else {
                    iJ = n.j(jE);
                }
                jE = n.d((((long) i6) << 32) | (((long) iJ) & 4294967295L));
            }
            long jM = n.m(jE, this.visualOffset);
            if (this.isVertical) {
                aVar = scope;
                v.a.o0(aVar, vVar, jM, 0.0f, null, 6, null);
            } else {
                aVar = scope;
                v.a.b0(aVar, vVar, jM, 0.0f, null, 6, null);
            }
            i7++;
            scope = aVar;
        }
    }

    @Override // p007l0.n
    public int getIndex() {
        return this.index;
    }

    @Override // p007l0.n
    public int getOffset() {
        return this.offset;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final void h(int offset, int layoutWidth, int layoutHeight) throws KotlinNothingValueException {
        int width;
        this.offset = offset;
        this.mainAxisLayoutSize = this.isVertical ? layoutHeight : layoutWidth;
        List<v> list = this.placeables;
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            v vVar = list.get(i6);
            int i7 = i6 * 2;
            if (this.isVertical) {
                int[] iArr = this.placeableOffsets;
                e.b bVar = this.horizontalAlignment;
                if (bVar == null) {
                    g0.e.b("null horizontalAlignment");
                    throw new KotlinNothingValueException();
                }
                iArr[i7] = bVar.a(vVar.getWidth(), layoutWidth, this.layoutDirection);
                this.placeableOffsets[i7 + 1] = offset;
                width = vVar.getHeight();
            } else {
                int[] iArr2 = this.placeableOffsets;
                iArr2[i7] = offset;
                int i8 = i7 + 1;
                e.c cVar = this.verticalAlignment;
                if (cVar == null) {
                    g0.e.b("null verticalAlignment");
                    throw new KotlinNothingValueException();
                }
                iArr2[i8] = cVar.a(vVar.getHeight(), layoutHeight);
                width = vVar.getWidth();
            }
            offset += width;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private m(int i6, int i7, List<? extends v> list, long j6, Object obj, j1 j1Var, e.b bVar, e.c cVar, t tVar, boolean z5) {
        this.index = i6;
        this.size = i7;
        this.placeables = list;
        this.visualOffset = j6;
        this.key = obj;
        this.horizontalAlignment = bVar;
        this.verticalAlignment = cVar;
        this.layoutDirection = tVar;
        this.reverseLayout = z5;
        this.isVertical = j1Var == j1.Vertical;
        int size = list.size();
        int iMax = 0;
        for (int i8 = 0; i8 < size; i8++) {
            v vVar = (v) list.get(i8);
            iMax = Math.max(iMax, !this.isVertical ? vVar.getHeight() : vVar.getWidth());
        }
        this.crossAxisSize = iMax;
        this.placeableOffsets = new int[this.placeables.size() * 2];
        this.mainAxisLayoutSize = a.INVALID_ID;
    }
}
