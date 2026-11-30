package z2;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\f\b!\u0018\u0000 \u0082\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0004\u0083\u0001\u0084\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001c\u001a\u00020\n2\u0012\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001a0\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0018\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0086\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H&¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\nH ¢\u0006\u0004\b(\u0010\u0005J\u0013\u0010*\u001a\u00020\n*\u00020)H\u0004¢\u0006\u0004\b*\u0010+J\u001d\u0010.\u001a\u00020,2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b0\u00101Jg\u0010=\u001a\u00020<2\u0006\u00102\u001a\u00020$2\u0006\u00103\u001a\u00020$2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020$042\u0019\u00109\u001a\u0015\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\n\u0018\u000106¢\u0006\u0002\b82\u0017\u0010;\u001a\u0013\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\n06¢\u0006\u0002\b8H\u0016¢\u0006\u0004\b=\u0010>J\u0019\u0010@\u001a\u00020\n2\b\u0010?\u001a\u0004\u0018\u00010<H\u0000¢\u0006\u0004\b@\u0010AJ\u001d\u0010C\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010B\u001a\u00020,¢\u0006\u0004\bC\u0010DR\u001c\u0010H\u001a\b\u0018\u00010ER\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR)\u0010K\u001a\u0015\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\n\u0018\u000106¢\u0006\u0002\b88\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\"\u0010T\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010!R\"\u0010X\u001a\u00020\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bU\u0010P\u001a\u0004\bV\u0010R\"\u0004\bW\u0010!R\"\u0010\\\u001a\u00020\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bY\u0010P\u001a\u0004\bZ\u0010R\"\u0004\b[\u0010!R\u0017\u0010a\u001a\u00020:8\u0006¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u0018\u0010e\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR0\u0010i\u001a\u001c\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001a0\u0019\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010l\u001a\u00060ER\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bj\u0010kR\u0014\u0010o\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\bm\u0010nR\u0016\u0010r\u001a\u0004\u0018\u00010\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\bp\u0010qR\u0016\u0010t\u001a\u0004\u0018\u00010\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\bs\u0010qR\u0014\u0010v\u001a\u00020\u001e8&X¦\u0004¢\u0006\u0006\u001a\u0004\bu\u0010RR\u0014\u0010\u0007\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\bw\u0010xR\u0014\u0010|\u001a\u00020y8&X¦\u0004¢\u0006\u0006\u001a\u0004\bz\u0010{R\u0014\u0010\u007f\u001a\u00020<8 X \u0004¢\u0006\u0006\u001a\u0004\b}\u0010~R\u0016\u0010\u0081\u0001\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010R¨\u0006\u0085\u0001"}, d2 = {"Lz2/s0;", "Landroidx/compose/ui/layout/v;", "Lz2/x0;", "Lz2/a1;", "<init>", "()V", "Lz2/j0;", "layoutNode", "Landroidx/compose/ui/layout/b0;", "ruler", "", "i1", "(Lz2/j0;Landroidx/compose/ui/layout/b0;)V", "w1", "(Landroidx/compose/ui/layout/b0;)Lz2/s0;", "Lz2/w1;", "placeableResult", "Lx3/n;", "positionOnScreen", "Lx3/r;", "size", "k1", "(Lz2/w1;JJ)V", "p1", "(Lz2/w1;)V", "Landroidx/collection/u0;", "Lz2/n2;", "layoutNodes", "V1", "(Landroidx/collection/u0;)V", "", "newMFR", "K", "(Z)V", "Lx2/a;", "alignmentLine", "", "H", "(Lx2/a;)I", "j1", "e2", "Lz2/f1;", "L1", "(Lz2/f1;)V", "", "defaultValue", "x1", "(Landroidx/compose/ui/layout/b0;F)F", "M1", "(Landroidx/compose/ui/layout/b0;)V", "width", "height", "", "alignmentLines", "Lkotlin/Function1;", "Lx2/t0;", "Lkotlin/ExtensionFunctionType;", "rulers", "Landroidx/compose/ui/layout/v$a;", "placementBlock", "Lx2/e0;", "Z1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lx2/e0;", "result", "t1", "(Lx2/e0;)V", "value", "b2", "(Landroidx/compose/ui/layout/b0;F)V", "Lz2/s0$c;", "f", "Lz2/s0$c;", "_rulerScope", "g", "Lkotlin/jvm/functions/Function1;", "rulersLambda", "h", "Lz2/w1;", "cachedRulerPlaceableResult", "i", "Z", "P1", "()Z", "h2", "isPlacedUnderMotionFrameOfReference", "j", "U1", "j2", "isShallowPlacing", "k", "R1", "i2", "isPlacingForAlignment", "l", "Landroidx/compose/ui/layout/v$a;", "H1", "()Landroidx/compose/ui/layout/v$a;", "placementScope", "Lz2/b2;", "m", "Lz2/b2;", "rulerValues", "Landroidx/collection/t0;", "n", "Landroidx/collection/t0;", "rulerReaders", "J1", "()Lz2/s0$c;", "rulerScope", "I1", "()J", "position", "y1", "()Lz2/s0;", "child", "G1", "parent", "B1", "hasMeasureResult", "J0", "()Lz2/j0;", "Lx2/r;", "p", "()Lx2/r;", "coordinates", "C1", "()Lx2/e0;", "measureResult", "m1", "isLookingAhead", "o", "c", "b", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLookaheadDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadCapablePlaceable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 ScatterSet.kt\nandroidx/collection/MutableScatterSet\n+ 6 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 7 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 8 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegateKt\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,686:1\n1#2:687\n1#2:766\n372#3,3:688\n329#3,6:691\n339#3,3:698\n342#3,2:702\n345#3,6:733\n375#3:739\n329#3,6:741\n339#3,3:748\n342#3,2:752\n345#3,6:758\n372#3,3:774\n329#3,6:777\n339#3,3:784\n342#3,9:788\n375#3:797\n372#3,3:798\n329#3,6:801\n339#3,3:808\n342#3,9:812\n375#3:821\n372#3,3:822\n329#3,6:825\n339#3,3:832\n342#3,9:836\n375#3:845\n1399#4:697\n1270#4:701\n1399#4:747\n1270#4:751\n1399#4:783\n1270#4:787\n1399#4:807\n1270#4:811\n1399#4:831\n1270#4:835\n1399#4:856\n1270#4:860\n809#5,2:704\n812#5,4:722\n816#5:732\n200#6,16:706\n217#6,6:726\n231#6,3:846\n200#6,7:849\n211#6,3:857\n214#6,9:861\n234#6:870\n842#7:740\n844#7,4:754\n848#7:764\n683#7:765\n394#8:767\n395#8,2:770\n398#8:773\n57#9,2:768\n60#9:772\n*S KotlinDebug\n*F\n+ 1 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadCapablePlaceable\n*L\n177#1:766\n170#1:688,3\n170#1:691,6\n170#1:698,3\n170#1:702,2\n170#1:733,6\n170#1:739\n171#1:741,6\n171#1:748,3\n171#1:752,2\n171#1:758,6\n245#1:774,3\n245#1:777,6\n245#1:784,3\n245#1:788,9\n245#1:797\n271#1:798,3\n271#1:801,6\n271#1:808,3\n271#1:812,9\n271#1:821\n304#1:822,3\n304#1:825,6\n304#1:832,3\n304#1:836,9\n304#1:845\n170#1:697\n170#1:701\n171#1:747\n171#1:751\n245#1:783\n245#1:787\n271#1:807\n271#1:811\n304#1:831\n304#1:835\n314#1:856\n314#1:860\n170#1:704,2\n170#1:722,4\n170#1:732\n170#1:706,16\n170#1:726,6\n314#1:846,3\n314#1:849,7\n314#1:857,3\n314#1:861,9\n314#1:870\n171#1:740\n171#1:754,4\n171#1:764\n177#1:765\n215#1:767\n215#1:770,2\n215#1:773\n215#1:768,2\n215#1:772\n*E\n"})
public abstract class s0 extends androidx.compose.ui.layout.v implements x0, a1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    private static final Function1<w1, Unit> f23455p = a.f23465l;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private c _rulerScope;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function1<? super x2.t0, Unit> rulersLambda;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private w1 cachedRulerPlaceableResult;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isPlacedUnderMotionFrameOfReference;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean isShallowPlacing;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean isPlacingForAlignment;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.compose.ui.layout.v.a placementScope = androidx.compose.ui.layout.w.a(this);

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private b2 rulerValues;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private androidx.collection.t0<androidx.compose.ui.layout.b0, androidx.collection.u0<n2<j0>>> rulerReaders;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz2/w1;", "result", "", "a", "(Lz2/w1;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<w1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f23465l = new a();

        a() {
            super(1);
        }

        public final void a(w1 w1Var) {
            if (w1Var.p0()) {
                w1Var.getPlaceable().p1(w1Var);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((w1) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0096\u0004¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001d\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u000b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010#¨\u0006'"}, d2 = {"Lz2/s0$c;", "Lx2/t0;", "<init>", "(Lz2/s0;)V", "Landroidx/compose/ui/layout/b0;", "", "value", "", "h0", "(Landroidx/compose/ui/layout/b0;F)V", "", "a", "Z", "g", "()Z", "q", "(Z)V", "coordinatesAccessed", "Lx3/n;", "b", "J", "j", "()J", "t", "(J)V", "positionOnScreen", "Lx3/r;", "c", "v", "size", "Lx2/r;", "p", "()Lx2/r;", "coordinates", "getDensity", "()F", "density", "Q1", "fontScale", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class c implements x2.t0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean coordinatesAccessed;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private long positionOnScreen = x3.n.INSTANCE.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private long size = x3.r.INSTANCE.a();

        public c() {
        }

        @Override // x3.l
        /* JADX INFO: renamed from: Q1 */
        public float getFontScale() {
            return s0.this.getFontScale();
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getCoordinatesAccessed() {
            return this.coordinatesAccessed;
        }

        @Override // x3.d
        public float getDensity() {
            return s0.this.getDensity();
        }

        @Override // x2.t0
        public void h0(@NotNull androidx.compose.ui.layout.b0 b0Var, float f6) {
            s0.this.b2(b0Var, f6);
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final long getPositionOnScreen() {
            return this.positionOnScreen;
        }

        @Override // x2.t0
        @NotNull
        public x2.r p() {
            this.coordinatesAccessed = true;
            x2.r rVarP = s0.this.p();
            if (x3.n.h(this.positionOnScreen, x3.n.INSTANCE.a())) {
                this.positionOnScreen = x3.o.d(x2.s.g(rVarP));
                this.size = rVarP.a();
            }
            s0.this.getLayoutNode().getLayoutDelegate().H();
            return rVarP;
        }

        public final void q(boolean z5) {
            this.coordinatesAccessed = z5;
        }

        public final void t(long j6) {
            this.positionOnScreen = j6;
        }

        public final void v(long j6) {
            this.size = j6;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ long f23471p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ long f23472q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ w1 f23473r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(long j6, long j7, w1 w1Var) {
            super(0);
            this.f23471p = j6;
            this.f23472q = j7;
            this.f23473r = w1Var;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m86invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m86invoke() {
            s0.this.J1().q(false);
            s0.this.J1().t(this.f23471p);
            s0.this.J1().v(this.f23472q);
            Function1<x2.t0, Unit> function1R = this.f23473r.getResult().r();
            if (function1R != null) {
                function1R.invoke(s0.this.J1());
            }
        }
    }

    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR'\u0010\u0015\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010¢\u0006\u0002\b\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"z2/s0$e", "Lx2/e0;", "", "s", "()V", "", "getWidth", "()I", "width", "getHeight", "height", "", "Lx2/a;", "q", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Lx2/t0;", "Lkotlin/ExtensionFunctionType;", "r", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class e implements x2.e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f23475b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map<x2.a, Integer> f23476c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<x2.t0, Unit> f23477d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.ui.layout.v.a, Unit> f23478e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ s0 f23479f;

        /* JADX WARN: Multi-variable type inference failed */
        e(int i6, int i7, Map<x2.a, Integer> map, Function1<? super x2.t0, Unit> function1, Function1<? super androidx.compose.ui.layout.v.a, Unit> function2, s0 s0Var) {
            this.f23474a = i6;
            this.f23475b = i7;
            this.f23476c = map;
            this.f23477d = function1;
            this.f23478e = function2;
            this.f23479f = s0Var;
        }

        @Override // x2.e0
        /* JADX INFO: renamed from: getHeight, reason: from getter */
        public int getF5388b() {
            return this.f23475b;
        }

        @Override // x2.e0
        /* JADX INFO: renamed from: getWidth, reason: from getter */
        public int getF5387a() {
            return this.f23474a;
        }

        @Override // x2.e0
        public Map<x2.a, Integer> q() {
            return this.f23476c;
        }

        @Override // x2.e0
        public Function1<x2.t0, Unit> r() {
            return this.f23477d;
        }

        @Override // x2.e0
        public void s() {
            this.f23478e.invoke(this.f23479f.getPlacementScope());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c J1() {
        c cVar = this._rulerScope;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        this._rulerScope = cVar2;
        return cVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void V1(androidx.collection.u0<n2<j0>> layoutNodes) {
        j0 j0Var;
        Object[] objArr = layoutNodes.elements;
        long[] jArr = layoutNodes.metadata;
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
                    if ((255 & j6) < 128 && (j0Var = (j0) ((n2) objArr[(i6 << 3) + i8]).get()) != null) {
                        if (m1()) {
                            j0Var.B1(false);
                        } else {
                            j0Var.F1(false);
                        }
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

    /* JADX WARN: Code duplicated, block: B:30:0x0097  */
    /* JADX WARN: Code duplicated, block: B:49:0x0100  */
    /* JADX WARN: Code duplicated, block: B:89:0x009f A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    private final void i1(j0 layoutNode, androidx.compose.ui.layout.b0 ruler) {
        char c6;
        long j6;
        long j7;
        long j8;
        int i6;
        int i7;
        long[] jArr;
        long[] jArr2;
        long j9;
        int i8;
        char c7;
        long j10;
        int i9;
        int i10;
        int i11;
        boolean z5;
        androidx.collection.t0<androidx.compose.ui.layout.b0, androidx.collection.u0<n2<j0>>> t0Var = this.rulerReaders;
        char c8 = 7;
        long j11 = -9187201950435737472L;
        int i12 = 8;
        if (t0Var != null) {
            Object[] objArr = t0Var.values;
            long[] jArr3 = t0Var.metadata;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i13 = 0;
                j7 = 128;
                while (true) {
                    long j12 = jArr3[i13];
                    j8 = 255;
                    if ((((~j12) << c8) & j12 & j11) != j11) {
                        int i14 = 8 - ((~(i13 - length)) >>> 31);
                        int i15 = 0;
                        while (i15 < i14) {
                            if ((j12 & 255) < 128) {
                                c7 = c8;
                                androidx.collection.u0 u0Var = (androidx.collection.u0) objArr[(i13 << 3) + i15];
                                j10 = j11;
                                Object[] objArr2 = u0Var.elements;
                                long[] jArr4 = u0Var.metadata;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    int i16 = i12;
                                    int i17 = 0;
                                    while (true) {
                                        int i18 = length2;
                                        long j13 = jArr4[i17];
                                        jArr2 = jArr3;
                                        j9 = j12;
                                        if ((((~j13) << c7) & j13 & j10) != j10) {
                                            int i19 = 8 - ((~(i17 - i18)) >>> 31);
                                            int i20 = 0;
                                            while (i20 < i19) {
                                                if ((j13 & 255) < 128) {
                                                    int i21 = (i17 << 3) + i20;
                                                    j0 j0Var = (j0) ((n2) objArr2[i21]).get();
                                                    i10 = i20;
                                                    if (j0Var != null) {
                                                        boolean zT = j0Var.t();
                                                        i11 = i15;
                                                        z5 = zT;
                                                        if (!z5) {
                                                            u0Var.A(i21);
                                                        }
                                                    } else {
                                                        i11 = i15;
                                                    }
                                                    if (!z5) {
                                                        u0Var.A(i21);
                                                    }
                                                } else {
                                                    i10 = i20;
                                                    i11 = i15;
                                                }
                                                j13 >>= i16;
                                                i20 = i10 + 1;
                                                i15 = i11;
                                            }
                                            i8 = i15;
                                            if (i19 != i16) {
                                                break;
                                            }
                                        } else {
                                            i8 = i15;
                                        }
                                        length2 = i18;
                                        if (i17 == length2) {
                                            break;
                                        }
                                        i17++;
                                        jArr3 = jArr2;
                                        j12 = j9;
                                        i15 = i8;
                                        i16 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    j9 = j12;
                                    i8 = i15;
                                }
                                i9 = 8;
                            } else {
                                jArr2 = jArr3;
                                j9 = j12;
                                i8 = i15;
                                c7 = c8;
                                j10 = j11;
                                i9 = i12;
                            }
                            i12 = i9;
                            j12 = j9 >> i9;
                            c8 = c7;
                            j11 = j10;
                            i15 = i8 + 1;
                            jArr3 = jArr2;
                        }
                        jArr = jArr3;
                        c6 = c8;
                        j6 = j11;
                        if (i14 != i12) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                        c6 = c8;
                        j6 = j11;
                    }
                    if (i13 == length) {
                        break;
                    }
                    i13++;
                    c8 = c6;
                    j11 = j6;
                    jArr3 = jArr;
                    i12 = 8;
                }
            } else {
                c6 = 7;
                j6 = -9187201950435737472L;
                j7 = 128;
                j8 = 255;
            }
        } else {
            c6 = 7;
            j6 = -9187201950435737472L;
            j7 = 128;
            j8 = 255;
        }
        androidx.collection.t0<androidx.compose.ui.layout.b0, androidx.collection.u0<n2<j0>>> t0Var2 = this.rulerReaders;
        if (t0Var2 != null) {
            long[] jArr5 = t0Var2.metadata;
            int length3 = jArr5.length - 2;
            if (length3 >= 0) {
                int i22 = 0;
                while (true) {
                    long j14 = jArr5[i22];
                    if ((((~j14) << c6) & j14 & j6) != j6) {
                        int i23 = 8 - ((~(i22 - length3)) >>> 31);
                        for (int i24 = 0; i24 < i23; i24++) {
                            if ((j14 & j8) < j7) {
                                int i25 = (i22 << 3) + i24;
                                if (((androidx.collection.u0) t0Var2.values[i25]).d()) {
                                    t0Var2.v(i25);
                                }
                            }
                            j14 >>= 8;
                        }
                        if (i23 != 8) {
                            break;
                        }
                    }
                    if (i22 == length3) {
                        break;
                    } else {
                        i22++;
                    }
                }
            }
        }
        androidx.collection.t0<androidx.compose.ui.layout.b0, androidx.collection.u0<n2<j0>>> t0Var3 = this.rulerReaders;
        if (t0Var3 == null) {
            i6 = 0;
            i7 = 1;
            t0Var3 = new androidx.collection.t0<>(0, 1, null);
            this.rulerReaders = t0Var3;
        } else {
            i6 = 0;
            i7 = 1;
        }
        androidx.collection.u0<n2<j0>> u0VarE = t0Var3.e(ruler);
        if (u0VarE == null) {
            u0VarE = new androidx.collection.u0<>(i6, i7, null);
            t0Var3.x(ruler, u0VarE);
        }
        u0VarE.x(new n2<>(layoutNode));
    }

    private final void k1(w1 placeableResult, long positionOnScreen, long size) {
        t1 snapshotObserver;
        androidx.collection.t0<androidx.compose.ui.layout.b0, androidx.collection.u0<n2<j0>>> t0Var = this.rulerReaders;
        b2 b2Var = this.rulerValues;
        if (b2Var == null) {
            b2Var = new b2();
            this.rulerValues = b2Var;
        }
        r1 owner = getLayoutNode().getOwner();
        if (owner != null && (snapshotObserver = owner.getSnapshotObserver()) != null) {
            snapshotObserver.i(placeableResult, f23455p, new d(positionOnScreen, size, placeableResult));
        }
        b2Var.d(m1(), this, t0Var);
    }

    static /* synthetic */ void n1(s0 s0Var, w1 w1Var, long j6, long j7, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: captureRulers-OSxE8f4");
        }
        if ((i6 & 2) != 0) {
            j6 = x3.n.INSTANCE.a();
        }
        long j8 = j6;
        if ((i6 & 4) != 0) {
            j7 = x3.r.INSTANCE.a();
        }
        s0Var.k1(w1Var, j8, j7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0055 A[LOOP:0: B:11:0x001e->B:21:0x0055, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0058 A[EDGE_INSN: B:27:0x0058->B:22:0x0058 BREAK  A[LOOP:0: B:11:0x001e->B:21:0x0055], SYNTHETIC] */
    public final void p1(w1 placeableResult) {
        if (this.isPlacingForAlignment) {
            return;
        }
        Function1<x2.t0, Unit> function1R = placeableResult.getResult().r();
        androidx.collection.t0<androidx.compose.ui.layout.b0, androidx.collection.u0<n2<j0>>> t0Var = this.rulerReaders;
        if (function1R != null) {
            n1(this, placeableResult, 0L, 0L, 6, null);
            this.rulersLambda = function1R;
            return;
        }
        if (t0Var != null) {
            Object[] objArr = t0Var.values;
            long[] jArr = t0Var.metadata;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i6 = 0;
                while (true) {
                    long j6 = jArr[i6];
                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i6 != length) {
                            break;
                            break;
                        }
                        i6++;
                    } else {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        for (int i8 = 0; i8 < i7; i8++) {
                            if ((255 & j6) < 128) {
                                V1((androidx.collection.u0) objArr[(i6 << 3) + i8]);
                            }
                            j6 >>= 8;
                        }
                        if (i7 != 8) {
                            break;
                        } else if (i6 != length) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                }
            }
            t0Var.k();
        }
    }

    private final s0 w1(androidx.compose.ui.layout.b0 ruler) {
        s0 s0VarG1;
        while (true) {
            b2 b2Var = this.rulerValues;
            if ((b2Var != null && b2Var.b(ruler)) || (s0VarG1 = this.G1()) == null) {
                return this;
            }
            this = s0VarG1;
        }
    }

    public abstract boolean B1();

    @NotNull
    public abstract x2.e0 C1();

    @Nullable
    public abstract s0 G1();

    @Override // x2.f0
    public final int H(@NotNull x2.a alignmentLine) {
        int iJ1;
        if (B1() && (iJ1 = j1(alignmentLine)) != Integer.MIN_VALUE) {
            return iJ1 + (alignmentLine instanceof x2.z0 ? x3.n.i(getApparentToRealOffset()) : x3.n.j(getApparentToRealOffset()));
        }
        return androidx.customview.widget.a.INVALID_ID;
    }

    @NotNull
    /* JADX INFO: renamed from: H1, reason: from getter */
    public final androidx.compose.ui.layout.v.a getPlacementScope() {
        return this.placementScope;
    }

    /* JADX INFO: renamed from: I1 */
    public abstract long getPosition();

    @NotNull
    /* JADX INFO: renamed from: J0 */
    public abstract j0 getLayoutNode();

    @Override // z2.a1
    public void K(boolean newMFR) {
        s0 s0VarG1 = G1();
        j0 layoutNode = s0VarG1 != null ? s0VarG1.getLayoutNode() : null;
        if (Intrinsics.areEqual(layoutNode, getLayoutNode())) {
            h2(newMFR);
            return;
        }
        if ((layoutNode != null ? layoutNode.f0() : null) != j0.e.LayingOut) {
            if ((layoutNode != null ? layoutNode.f0() : null) != j0.e.LookaheadLayingOut) {
                return;
            }
        }
        h2(newMFR);
    }

    protected final void L1(@NotNull f1 f1Var) {
        z2.a aVarQ;
        f1 wrapped = f1Var.getWrapped();
        if (!Intrinsics.areEqual(wrapped != null ? wrapped.getLayoutNode() : null, f1Var.getLayoutNode())) {
            f1Var.K2().q().m();
            return;
        }
        b bVarZ = f1Var.K2().Z();
        if (bVarZ == null || (aVarQ = bVarZ.q()) == null) {
            return;
        }
        aVarQ.m();
    }

    public final void M1(@NotNull androidx.compose.ui.layout.b0 ruler) {
        androidx.collection.t0<androidx.compose.ui.layout.b0, androidx.collection.u0<n2<j0>>> t0Var = w1(ruler).rulerReaders;
        androidx.collection.u0<n2<j0>> u0VarU = t0Var != null ? t0Var.u(ruler) : null;
        if (u0VarU != null) {
            V1(u0VarU);
        }
    }

    /* JADX INFO: renamed from: P1, reason: from getter */
    public boolean getIsPlacedUnderMotionFrameOfReference() {
        return this.isPlacedUnderMotionFrameOfReference;
    }

    /* JADX INFO: renamed from: R1, reason: from getter */
    public final boolean getIsPlacingForAlignment() {
        return this.isPlacingForAlignment;
    }

    /* JADX INFO: renamed from: U1, reason: from getter */
    public final boolean getIsShallowPlacing() {
        return this.isShallowPlacing;
    }

    @Override // androidx.compose.ui.layout.m
    @NotNull
    public x2.e0 Z1(int width, int height, @NotNull Map<x2.a, Integer> alignmentLines, @Nullable Function1<? super x2.t0, Unit> rulers, @NotNull Function1<? super androidx.compose.ui.layout.v.a, Unit> placementBlock) {
        if (!((width & (-16777216)) == 0 && ((-16777216) & height) == 0)) {
            w2.a.b("Size(" + width + " x " + height + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new e(width, height, alignmentLines, rulers, placementBlock, this);
    }

    public final void b2(@NotNull androidx.compose.ui.layout.b0 ruler, float value) {
        b2 b2Var = this.rulerValues;
        if (b2Var == null) {
            b2Var = new b2();
            this.rulerValues = b2Var;
        }
        b2Var.e(ruler, value);
    }

    public abstract void e2();

    public void h2(boolean z5) {
        this.isPlacedUnderMotionFrameOfReference = z5;
    }

    public final void i2(boolean z5) {
        this.isPlacingForAlignment = z5;
    }

    public abstract int j1(@NotNull x2.a alignmentLine);

    public final void j2(boolean z5) {
        this.isShallowPlacing = z5;
    }

    @Override // x2.o
    public boolean m1() {
        return false;
    }

    @NotNull
    public abstract x2.r p();

    /* JADX WARN: Code duplicated, block: B:66:0x0119 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x011b A[LOOP:2: B:57:0x00ee->B:67:0x011b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x011e A[EDGE_INSN: B:80:0x011e->B:68:0x011e BREAK  A[LOOP:2: B:57:0x00ee->B:67:0x011b], SYNTHETIC] */
    public final void t1(@Nullable x2.e0 result) {
        char c6;
        androidx.collection.t0<androidx.compose.ui.layout.b0, androidx.collection.u0<n2<j0>>> t0Var = this.rulerReaders;
        char c7 = 7;
        if (result == null) {
            if (t0Var != null) {
                Object[] objArr = t0Var.values;
                long[] jArr = t0Var.metadata;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i6 = 0;
                    while (true) {
                        long j6 = jArr[i6];
                        if ((((~j6) << 7) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i6 != length) {
                                break;
                                break;
                            }
                            i6++;
                        } else {
                            int i7 = 8 - ((~(i6 - length)) >>> 31);
                            for (int i8 = 0; i8 < i7; i8++) {
                                if ((j6 & 255) < 128) {
                                    V1((androidx.collection.u0) objArr[(i6 << 3) + i8]);
                                }
                                j6 >>= 8;
                            }
                            if (i7 != 8) {
                                break;
                            } else if (i6 != length) {
                                break;
                            } else {
                                i6++;
                            }
                        }
                    }
                }
            }
            if (t0Var != null) {
                t0Var.k();
            }
            b2 b2Var = this.rulerValues;
            if (b2Var != null) {
                b2Var.a();
                return;
            }
            return;
        }
        if (this.isPlacingForAlignment) {
            return;
        }
        Function1<x2.t0, Unit> function1R = result.r();
        if (function1R != null) {
            boolean z5 = this.rulersLambda != function1R;
            long jA = x3.n.INSTANCE.a();
            long jA2 = x3.r.INSTANCE.a();
            if (!z5 && J1().getCoordinatesAccessed()) {
                x2.r rVarP = p();
                jA = x3.o.d(x2.s.g(rVarP));
                jA2 = rVarP.a();
                z5 = (x3.n.h(jA, J1().getPositionOnScreen()) && x3.r.e(jA2, J1().getSize())) ? false : true;
            }
            long j7 = jA;
            long j8 = jA2;
            if (z5) {
                w1 w1Var = this.cachedRulerPlaceableResult;
                if (w1Var != null) {
                    w1Var.c(result);
                } else {
                    w1Var = new w1(result, this);
                    this.cachedRulerPlaceableResult = w1Var;
                }
                k1(w1Var, j7, j8);
                this.rulersLambda = result.r();
                return;
            }
            return;
        }
        if (t0Var != null) {
            Object[] objArr2 = t0Var.values;
            long[] jArr2 = t0Var.metadata;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i9 = 0;
                while (true) {
                    long j9 = jArr2[i9];
                    if ((((~j9) << c7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i10 = 8 - ((~(i9 - length2)) >>> 31);
                        int i11 = 0;
                        while (i11 < i10) {
                            if ((j9 & 255) < 128) {
                                V1((androidx.collection.u0) objArr2[(i9 << 3) + i11]);
                            }
                            j9 >>= 8;
                            i11++;
                            c7 = c7;
                        }
                        c6 = c7;
                        if (i10 != 8) {
                            break;
                        }
                    } else {
                        c6 = c7;
                    }
                    if (i9 == length2) {
                        break;
                    }
                    i9++;
                    c7 = c6;
                }
            }
            t0Var.k();
        }
    }

    public final float x1(@NotNull androidx.compose.ui.layout.b0 ruler, float defaultValue) {
        if (this.isPlacingForAlignment) {
            return defaultValue;
        }
        s0 s0Var = this;
        while (true) {
            b2 b2Var = s0Var.rulerValues;
            float fC = b2Var != null ? b2Var.c(ruler, Float.NaN) : Float.NaN;
            if (!Float.isNaN(fC)) {
                s0Var.i1(getLayoutNode(), ruler);
                return ruler.a(fC, s0Var.p(), p());
            }
            s0 s0VarG1 = s0Var.G1();
            if (s0VarG1 == null) {
                s0Var.i1(getLayoutNode(), ruler);
                return defaultValue;
            }
            s0Var = s0VarG1;
        }
    }

    @Nullable
    public abstract s0 y1();
}
