package a0;

import androidx.compose.foundation.lazy.LazyListState;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import i0.c0;
import i0.s;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import n1.b2;
import n1.i4;
import n1.j4;
import n1.v4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00126\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J-\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00112\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u001c2\u0006\u0010\u001e\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010!RD\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\"R\u001a\u0010%\u001a\u00020\n8\u0016X\u0096D¢\u0006\f\n\u0004\b\u001f\u0010#\u001a\u0004\b$\u0010\u0010R+\u0010\f\u001a\u00020\n2\u0006\u0010&\u001a\u00020\n8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010'\u001a\u0004\b(\u0010\u0010\"\u0004\b)\u0010*R\u001d\u0010.\u001a\u0004\u0018\u00010\b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u0014\u00100\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u0010R\u0014\u00102\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u0010R\u0014\u00104\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u0010R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\b058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u00069"}, d2 = {"Luk0/b;", "Luk0/h;", "Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "layoutInfo", "Luk0/i;", "item", Utils.Str.EMPTY_STRING, "snapOffsetForItem", "endContentPadding", "<init>", "(Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function2;I)V", "j", "()I", Utils.Str.EMPTY_STRING, "k", "()F", "index", "d", "(I)I", Utils.Str.EMPTY_STRING, "b", "()Z", "a", "velocity", "La0/a0;", "decayAnimationSpec", "maximumFlingDistance", "c", "(FLa0/a0;F)I", "Landroidx/compose/foundation/lazy/LazyListState;", "Lkotlin/jvm/functions/Function2;", "I", "g", "startScrollOffset", "<set-?>", "Ln1/b2;", "l", "o", "(I)V", "e", "Ln1/v4;", "()Luk0/i;", "currentItem", "m", "itemCount", "f", "endScrollOffset", "h", "totalItemsCount", "Lkotlin/sequences/Sequence;", "n", "()Lkotlin/sequences/Sequence;", "visibleItems", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class b extends h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final LazyListState lazyListState;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Function2<h, SnapperLayoutItemInfo, Integer> snapOffsetForItem;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int startScrollOffset;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final b2 endContentPadding;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final v4 currentItem;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Luk0/i;", "f", "()Luk0/i;"}, k = 3, mv = {1, 6, 0})
    static final class a extends Lambda implements Function0<SnapperLayoutItemInfo> {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @Nullable
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final SnapperLayoutItemInfo invoke() {
            Sequence<SnapperLayoutItemInfo> sequenceN = b.this.n();
            b bVar = b.this;
            Object obj = null;
            for (Object obj2 : sequenceN) {
                SnapperLayoutItemInfo snapperLayoutItemInfo = (SnapperLayoutItemInfo) obj2;
                if (snapperLayoutItemInfo.b() <= ((Number) bVar.snapOffsetForItem.invoke(bVar, snapperLayoutItemInfo)).intValue()) {
                    obj = obj2;
                }
            }
            return (SnapperLayoutItemInfo) obj;
        }
    }

    /* JADX INFO: renamed from: uk0.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    /* synthetic */ class C0055b extends FunctionReferenceImpl implements Function1<s, c> {
        public static final C0055b l = new C0055b();

        C0055b() {
            super(1, c.class, "<init>", "<init>(Landroidx/compose/foundation/lazy/LazyListItemInfo;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c invoke(@NotNull s p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return new c(p0);
        }
    }

    public /* synthetic */ b(LazyListState lazyListState, Function2 function2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(lazyListState, function2, (i2 & 4) != 0 ? 0 : i);
    }

    private final int j() {
        c0 layoutInfo = this.lazyListState.getLayoutInfo();
        if (layoutInfo.h().size() < 2) {
            return 0;
        }
        s sVar = (s) layoutInfo.h().get(0);
        return ((s) layoutInfo.h().get(1)).getOffset() - (sVar.getSize() + sVar.getOffset());
    }

    private final float k() {
        Object next;
        c0 layoutInfo = this.lazyListState.getLayoutInfo();
        if (layoutInfo.h().isEmpty()) {
            return -1.0f;
        }
        Iterator it = layoutInfo.h().iterator();
        Object next2 = null;
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int offset = ((s) next).getOffset();
                do {
                    Object next3 = it.next();
                    int offset2 = ((s) next3).getOffset();
                    if (offset > offset2) {
                        next = next3;
                        offset = offset2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        s sVar = (s) next;
        if (sVar == null) {
            return -1.0f;
        }
        Iterator it2 = layoutInfo.h().iterator();
        if (it2.hasNext()) {
            next2 = it2.next();
            if (it2.hasNext()) {
                s sVar2 = (s) next2;
                int offset3 = sVar2.getOffset() + sVar2.getSize();
                do {
                    Object next4 = it2.next();
                    s sVar3 = (s) next4;
                    int offset4 = sVar3.getOffset() + sVar3.getSize();
                    if (offset3 < offset4) {
                        next2 = next4;
                        offset3 = offset4;
                    }
                } while (it2.hasNext());
            }
        }
        s sVar4 = (s) next2;
        if (sVar4 == null) {
            return -1.0f;
        }
        int iMax = Math.max(sVar.getOffset() + sVar.getSize(), sVar4.getOffset() + sVar4.getSize()) - Math.min(sVar.getOffset(), sVar4.getOffset());
        if (iMax == 0) {
            return -1.0f;
        }
        return (iMax + j()) / layoutInfo.h().size();
    }

    private final int m() {
        return this.lazyListState.getLayoutInfo().c();
    }

    @Override // a0.h
    public boolean a() {
        s sVar = (s) CollectionsKt.lastOrNull(this.lazyListState.getLayoutInfo().h());
        if (sVar == null) {
            return false;
        }
        return sVar.getIndex() < m() - 1 || sVar.getOffset() + sVar.getSize() > f();
    }

    @Override // a0.h
    public boolean b() {
        s sVar = (s) CollectionsKt.firstOrNull(this.lazyListState.getLayoutInfo().h());
        if (sVar == null) {
            return false;
        }
        return sVar.getIndex() > 0 || sVar.getOffset() < getStartScrollOffset();
    }

    @Override // a0.h
    public int c(float velocity, @NotNull a0<Float> decayAnimationSpec, float maximumFlingDistance) {
        Intrinsics.checkNotNullParameter(decayAnimationSpec, "decayAnimationSpec");
        SnapperLayoutItemInfo snapperLayoutItemInfoE = e();
        if (snapperLayoutItemInfoE == null) {
            return -1;
        }
        float fK = k();
        if (fK <= 0.0f) {
            return snapperLayoutItemInfoE.a();
        }
        int iD = d(snapperLayoutItemInfoE.a());
        int iD2 = d(snapperLayoutItemInfoE.a() + 1);
        if (Math.abs(velocity) < 0.5f) {
            return RangesKt.coerceIn(Math.abs(iD) < Math.abs(iD2) ? snapperLayoutItemInfoE.a() : snapperLayoutItemInfoE.a() + 1, 0, m() - 1);
        }
        float fCoerceIn = RangesKt.coerceIn(c0.a(decayAnimationSpec, 0.0f, velocity), -maximumFlingDistance, maximumFlingDistance);
        double d = fK;
        int iCoerceIn = RangesKt.coerceIn(snapperLayoutItemInfoE.a() + MathKt.roundToInt((((double) (velocity < 0.0f ? RangesKt.coerceAtMost(fCoerceIn + iD2, 0.0f) : RangesKt.coerceAtLeast(fCoerceIn + iD, 0.0f))) / d) - (((double) iD) / d)), 0, m() - 1);
        j jVar = j.a;
        return iCoerceIn;
    }

    @Override // a0.h
    public int d(int index) {
        Object next;
        int iRoundToInt;
        int iIntValue;
        Iterator it = n().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((SnapperLayoutItemInfo) next).a() != index);
        SnapperLayoutItemInfo snapperLayoutItemInfo = (SnapperLayoutItemInfo) next;
        if (snapperLayoutItemInfo != null) {
            iRoundToInt = snapperLayoutItemInfo.b();
            iIntValue = this.snapOffsetForItem.invoke(this, snapperLayoutItemInfo).intValue();
        } else {
            SnapperLayoutItemInfo snapperLayoutItemInfoE = e();
            if (snapperLayoutItemInfoE == null) {
                return 0;
            }
            iRoundToInt = MathKt.roundToInt((index - snapperLayoutItemInfoE.a()) * k()) + snapperLayoutItemInfoE.b();
            iIntValue = this.snapOffsetForItem.invoke(this, snapperLayoutItemInfoE).intValue();
        }
        return iRoundToInt - iIntValue;
    }

    @Override // a0.h
    @Nullable
    public SnapperLayoutItemInfo e() {
        return (SnapperLayoutItemInfo) this.currentItem.getValue();
    }

    @Override // a0.h
    public int f() {
        return this.lazyListState.getLayoutInfo().e() - l();
    }

    @Override // a0.h
    /* JADX INFO: renamed from: g, reason: from getter */
    public int getStartScrollOffset() {
        return this.startScrollOffset;
    }

    @Override // a0.h
    public int h() {
        return this.lazyListState.getLayoutInfo().c();
    }

    public final int l() {
        return ((Number) this.endContentPadding.getValue()).intValue();
    }

    @NotNull
    public Sequence<SnapperLayoutItemInfo> n() {
        return SequencesKt.map(CollectionsKt.asSequence(this.lazyListState.getLayoutInfo().h()), C0055b.l);
    }

    public final void o(int i) {
        this.endContentPadding.setValue(Integer.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull LazyListState lazyListState, @NotNull Function2<? super h, ? super SnapperLayoutItemInfo, Integer> snapOffsetForItem, int i) {
        Intrinsics.checkNotNullParameter(lazyListState, "lazyListState");
        Intrinsics.checkNotNullParameter(snapOffsetForItem, "snapOffsetForItem");
        this.lazyListState = lazyListState;
        this.snapOffsetForItem = snapOffsetForItem;
        this.endContentPadding = j4.i(Integer.valueOf(i), (i4) null, 2, (Object) null);
        this.currentItem = j4.d(new a());
    }
}
