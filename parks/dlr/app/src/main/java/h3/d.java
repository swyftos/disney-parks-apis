package h3;

import androidx.compose.ui.graphics.e1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.n;
import z2.j;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001BC\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lh3/d;", "", "", "topLeft", "bottomRight", "Lx3/n;", "windowOffset", "screenOffset", "windowSize", "Landroidx/compose/ui/graphics/e1;", "viewToWindowMatrix", "Lz2/j;", "node", "<init>", "(JJJJJ[FLz2/j;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "J", "b", "c", "d", "e", "f", "[F", "g", "Lz2/j;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRelativeLayoutBounds.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RelativeLayoutBounds.kt\nandroidx/compose/ui/spatial/RelativeLayoutBounds\n+ 2 RectList.kt\nandroidx/compose/ui/spatial/RectListKt\n+ 3 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 RectList.kt\nandroidx/compose/ui/spatial/RectList\n*L\n1#1,306:1\n902#2:307\n904#2:308\n902#2:311\n904#2:312\n902#2:315\n902#2:316\n904#2:317\n904#2:318\n902#2:319\n904#2:320\n902#2:321\n904#2:322\n902#2:323\n904#2:324\n902#2:325\n904#2:326\n902#2:327\n904#2:328\n902#2:329\n904#2:330\n925#2,2:347\n902#2:351\n904#2:353\n902#2:355\n904#2:357\n861#2:359\n902#2:363\n904#2:364\n902#2:365\n904#2:366\n902#2:367\n904#2:368\n902#2:369\n904#2:370\n902#2,3:371\n902#2:374\n904#2:375\n32#3:309\n32#3:313\n80#4:310\n80#4:314\n590#5,16:331\n606#5,2:349\n608#5:352\n609#5:354\n610#5:356\n611#5:358\n614#5,3:360\n*S KotlinDebug\n*F\n+ 1 RelativeLayoutBounds.kt\nandroidx/compose/ui/spatial/RelativeLayoutBounds\n*L\n58#1:307\n59#1:308\n68#1:311\n69#1:312\n76#1:315\n77#1:316\n84#1:317\n85#1:318\n94#1:319\n95#1:320\n96#1:321\n97#1:322\n104#1:323\n105#1:324\n106#1:325\n107#1:326\n134#1:327\n135#1:328\n136#1:329\n137#1:330\n174#1:347,2\n174#1:351\n174#1:353\n174#1:355\n174#1:357\n174#1:359\n197#1:363\n198#1:364\n199#1:365\n200#1:366\n216#1:367\n219#1:368\n222#1:369\n225#1:370\n248#1:371,3\n273#1:374\n274#1:375\n60#1:309\n70#1:313\n60#1:310\n70#1:314\n174#1:331,16\n174#1:349,2\n174#1:352\n174#1:354\n174#1:356\n174#1:358\n174#1:360,3\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long topLeft;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long bottomRight;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long windowOffset;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long screenOffset;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final long windowSize;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final float[] viewToWindowMatrix;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j node;

    public /* synthetic */ d(long j6, long j7, long j8, long j9, long j10, float[] fArr, j jVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, j7, j8, j9, j10, fArr, jVar);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004d  */
    public boolean equals(@Nullable Object other) {
        boolean zE;
        if (this == other) {
            return true;
        }
        if (other == null || d.class != other.getClass()) {
            return false;
        }
        d dVar = (d) other;
        if (this.topLeft != dVar.topLeft || this.bottomRight != dVar.bottomRight || this.windowSize != dVar.windowSize || !n.h(this.windowOffset, dVar.windowOffset) || !n.h(this.screenOffset, dVar.screenOffset)) {
            return false;
        }
        float[] fArr = this.viewToWindowMatrix;
        float[] fArr2 = dVar.viewToWindowMatrix;
        if (fArr == null) {
            if (fArr2 == null) {
                zE = true;
            } else {
                zE = false;
            }
        } else if (fArr2 == null) {
            zE = false;
        } else {
            zE = e1.e(fArr, fArr2);
        }
        return zE && Intrinsics.areEqual(this.node, dVar.node);
    }

    public int hashCode() {
        int iHashCode = ((((((((Long.hashCode(this.topLeft) * 31) + Long.hashCode(this.bottomRight)) * 31) + Long.hashCode(this.windowSize)) * 31) + n.k(this.windowOffset)) * 31) + n.k(this.screenOffset)) * 31;
        float[] fArr = this.viewToWindowMatrix;
        return ((iHashCode + (fArr != null ? e1.f(fArr) : 0)) * 31) + this.node.hashCode();
    }

    private d(long j6, long j7, long j8, long j9, long j10, float[] fArr, j jVar) {
        this.topLeft = j6;
        this.bottomRight = j7;
        this.windowOffset = j8;
        this.screenOffset = j9;
        this.windowSize = j10;
        this.viewToWindowMatrix = fArr;
        this.node = jVar;
    }
}
