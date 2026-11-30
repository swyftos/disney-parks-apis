package androidx.compose.ui.layout;

import androidx.compose.ui.graphics.x0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z2.a1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b'\u0018\u00002\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J:\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0019\u0010\r\u001a\u0015\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n¢\u0006\u0002\b\fH$¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R*\u0010%\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u001e8\u0004@DX\u0084\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R*\u0010*\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020&8\u0004@DX\u0084\u000e¢\u0006\u0012\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\"\"\u0004\b)\u0010$R$\u0010-\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b+\u0010 \u001a\u0004\b,\u0010\"R\u0014\u0010/\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0019R\u0014\u00101\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0019¨\u00062"}, d2 = {"Landroidx/compose/ui/layout/v;", "Lx2/f0;", "<init>", "()V", "", "U0", "Lx3/n;", "position", "", "zIndex", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/x0;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "Y0", "(JFLkotlin/jvm/functions/Function1;)V", "Lk2/c;", "layer", "V0", "(JFLk2/c;)V", "", "value", "a", "I", "S0", "()I", "width", "b", "L0", "height", "Lx3/r;", "c", "J", "N0", "()J", "Z0", "(J)V", "measuredSize", "Lx3/b;", "d", "R0", "d1", "measurementConstraints", "e", "H0", "apparentToRealOffset", "P0", "measuredWidth", "M0", "measuredHeight", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlaceable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Placeable.kt\nandroidx/compose/ui/layout/Placeable\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,586:1\n30#2:587\n80#3:588\n85#3:590\n90#3:592\n85#3:594\n90#3:596\n85#3:598\n90#3:600\n80#3:602\n54#4:589\n59#4:591\n54#4:593\n59#4:595\n54#4:597\n59#4:599\n32#5:601\n*S KotlinDebug\n*F\n+ 1 Placeable.kt\nandroidx/compose/ui/layout/Placeable\n*L\n68#1:587\n68#1:588\n61#1:590\n65#1:592\n78#1:594\n83#1:596\n88#1:598\n88#1:600\n88#1:602\n61#1:589\n65#1:591\n78#1:593\n83#1:595\n88#1:597\n88#1:599\n88#1:601\n*E\n"})
public abstract class v implements x2.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int width;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int height;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private long measuredSize;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private long measurementConstraints = w.f5496b;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long apparentToRealOffset = x3.n.INSTANCE.b();

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u00020\t*\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0015\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0017\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0016J#\u0010\u0018\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0011J>\u0010\u001d\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\t2\u0019\b\u0002\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\u0002\b\u001b¢\u0006\u0004\b\u001d\u0010\u001eJF\u0010\u001f\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u000f\u001a\u00020\t2\u0019\b\u0002\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\u0002\b\u001b¢\u0006\u0004\b\u001f\u0010 JF\u0010!\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u000f\u001a\u00020\t2\u0019\b\u0002\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\u0002\b\u001b¢\u0006\u0004\b!\u0010 J>\u0010\"\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\t2\u0019\b\u0002\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\u0002\b\u001b¢\u0006\u0004\b\"\u0010\u001eJ+\u0010%\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010$\u001a\u00020#2\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b%\u0010&J+\u0010'\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010$\u001a\u00020#2\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b'\u0010&J&\u0010)\u001a\u00020\u00052\u0017\u0010(\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\u0002\b\u001b¢\u0006\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\u001dR\u0014\u00100\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010/R\u0014\u00104\u001a\u00020\u00128$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u00103R\u0014\u00108\u001a\u0002058$X¤\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u00069"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "Lx3/d;", "<init>", "()V", "Landroidx/compose/ui/layout/v;", "", "E", "(Landroidx/compose/ui/layout/v;)V", "Landroidx/compose/ui/layout/b0;", "", "defaultValue", "t", "(Landroidx/compose/ui/layout/b0;F)F", "Lx3/n;", "position", "zIndex", "R", "(Landroidx/compose/ui/layout/v;JF)V", "", "x", "y", "N", "(Landroidx/compose/ui/layout/v;IIF)V", "H", "L", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/x0;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "Z", "(Landroidx/compose/ui/layout/v;JFLkotlin/jvm/functions/Function1;)V", "X", "(Landroidx/compose/ui/layout/v;IIFLkotlin/jvm/functions/Function1;)V", "g0", "m0", "Lk2/c;", "layer", "n0", "(Landroidx/compose/ui/layout/v;JLk2/c;F)V", "a0", "block", "s0", "(Lkotlin/jvm/functions/Function1;)V", "", "a", "motionFrameOfReferencePlacement", "getDensity", "()F", "density", "Q1", "fontScale", "()I", "parentWidth", "Lx3/t;", "v", "()Lx3/t;", "parentLayoutDirection", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPlaceable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Placeable.kt\nandroidx/compose/ui/layout/Placeable$PlacementScope\n+ 2 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,586:1\n435#1,2:587\n469#1,3:589\n438#1,2:592\n469#1,3:596\n444#1:599\n435#1,2:602\n469#1,3:604\n438#1,2:607\n469#1,3:609\n444#1:612\n469#1,3:615\n469#1,3:618\n435#1,2:621\n469#1,3:623\n438#1,2:626\n469#1,3:630\n444#1:633\n435#1,2:636\n469#1,3:638\n438#1,2:641\n469#1,3:643\n444#1:646\n469#1,3:649\n469#1,3:652\n479#1,3:657\n479#1,3:660\n452#1,2:665\n479#1,3:667\n455#1,2:670\n479#1,3:672\n461#1:675\n452#1,2:676\n479#1,3:678\n455#1,2:681\n479#1,3:685\n461#1:688\n469#1,3:689\n469#1,3:694\n479#1,3:697\n479#1,3:702\n32#2:594\n32#2:600\n32#2:613\n32#2:628\n32#2:634\n32#2:647\n32#2:655\n32#2:663\n32#2:683\n32#2:692\n32#2:700\n80#3:595\n80#3:601\n80#3:614\n80#3:629\n80#3:635\n80#3:648\n80#3:656\n80#3:664\n80#3:684\n80#3:693\n80#3:701\n*S KotlinDebug\n*F\n+ 1 Placeable.kt\nandroidx/compose/ui/layout/Placeable$PlacementScope\n*L\n215#1:587,2\n215#1:589,3\n215#1:592,2\n215#1:596,3\n215#1:599\n232#1:602,2\n232#1:604,3\n232#1:607,2\n232#1:609,3\n232#1:612\n246#1:615,3\n259#1:618,3\n281#1:621,2\n281#1:623,3\n281#1:626,2\n281#1:630,3\n281#1:633\n305#1:636,2\n305#1:638,3\n305#1:641,2\n305#1:643,3\n305#1:646\n326#1:649,3\n345#1:652,3\n362#1:657,3\n381#1:660,3\n405#1:665,2\n405#1:667,3\n405#1:670,2\n405#1:672,3\n405#1:675\n427#1:676,2\n427#1:678,3\n427#1:681,2\n427#1:685,3\n427#1:688\n436#1:689,3\n438#1:694,3\n453#1:697,3\n455#1:702,3\n215#1:594\n232#1:600\n246#1:613\n281#1:628\n305#1:634\n326#1:647\n362#1:655\n405#1:663\n427#1:683\n439#1:692\n456#1:700\n215#1:595\n232#1:601\n246#1:614\n281#1:629\n305#1:635\n326#1:648\n362#1:656\n405#1:664\n427#1:684\n439#1:693\n456#1:701\n*E\n"})
    public static abstract class a implements x3.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean motionFrameOfReferencePlacement;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public final void E(v vVar) {
            if (vVar instanceof a1) {
                ((a1) vVar).K(this.motionFrameOfReferencePlacement);
            }
        }

        public static /* synthetic */ void K(a aVar, v vVar, int i6, int i7, float f6, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place");
            }
            if ((i8 & 4) != 0) {
                f6 = 0.0f;
            }
            aVar.H(vVar, i6, i7, f6);
        }

        public static /* synthetic */ void M(a aVar, v vVar, long j6, float f6, int i6, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place-70tqf50");
            }
            if ((i6 & 2) != 0) {
                f6 = 0.0f;
            }
            aVar.L(vVar, j6, f6);
        }

        public static /* synthetic */ void Q(a aVar, v vVar, int i6, int i7, float f6, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative");
            }
            if ((i8 & 4) != 0) {
                f6 = 0.0f;
            }
            aVar.N(vVar, i6, i7, f6);
        }

        public static /* synthetic */ void W(a aVar, v vVar, long j6, float f6, int i6, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative-70tqf50");
            }
            if ((i6 & 2) != 0) {
                f6 = 0.0f;
            }
            aVar.R(vVar, j6, f6);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void Y(a aVar, v vVar, int i6, int i7, float f6, Function1 function1, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer");
            }
            if ((i8 & 4) != 0) {
                f6 = 0.0f;
            }
            float f7 = f6;
            if ((i8 & 8) != 0) {
                function1 = w.f5495a;
            }
            aVar.X(vVar, i6, i7, f7, function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void b0(a aVar, v vVar, long j6, float f6, Function1 function1, int i6, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
            }
            if ((i6 & 2) != 0) {
                f6 = 0.0f;
            }
            float f7 = f6;
            if ((i6 & 4) != 0) {
                function1 = w.f5495a;
            }
            aVar.Z(vVar, j6, f7, function1);
        }

        public static /* synthetic */ void d0(a aVar, v vVar, long j6, k2.c cVar, float f6, int i6, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
            }
            if ((i6 & 4) != 0) {
                f6 = 0.0f;
            }
            aVar.a0(vVar, j6, cVar, f6);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void l0(a aVar, v vVar, int i6, int i7, float f6, Function1 function1, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer");
            }
            if ((i8 & 4) != 0) {
                f6 = 0.0f;
            }
            float f7 = f6;
            if ((i8 & 8) != 0) {
                function1 = w.f5495a;
            }
            aVar.g0(vVar, i6, i7, f7, function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void o0(a aVar, v vVar, long j6, float f6, Function1 function1, int i6, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM");
            }
            if ((i6 & 2) != 0) {
                f6 = 0.0f;
            }
            float f7 = f6;
            if ((i6 & 4) != 0) {
                function1 = w.f5495a;
            }
            aVar.m0(vVar, j6, f7, function1);
        }

        public static /* synthetic */ void p0(a aVar, v vVar, long j6, k2.c cVar, float f6, int i6, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM");
            }
            if ((i6 & 4) != 0) {
                f6 = 0.0f;
            }
            aVar.n0(vVar, j6, cVar, f6);
        }

        public final void H(@NotNull v vVar, int i6, int i7, float f6) {
            long jD = x3.n.d((((long) i7) & 4294967295L) | (((long) i6) << 32));
            E(vVar);
            vVar.Y0(x3.n.m(jD, vVar.apparentToRealOffset), f6, null);
        }

        public final void L(@NotNull v vVar, long j6, float f6) {
            E(vVar);
            vVar.Y0(x3.n.m(j6, vVar.apparentToRealOffset), f6, null);
        }

        public final void N(@NotNull v vVar, int i6, int i7, float f6) {
            long jD = x3.n.d((((long) i6) << 32) | (((long) i7) & 4294967295L));
            if (v() == x3.t.Ltr || x() == 0) {
                E(vVar);
                vVar.Y0(x3.n.m(jD, vVar.apparentToRealOffset), f6, null);
            } else {
                long jD2 = x3.n.d((((long) ((x() - vVar.getWidth()) - x3.n.i(jD))) << 32) | (((long) x3.n.j(jD)) & 4294967295L));
                E(vVar);
                vVar.Y0(x3.n.m(jD2, vVar.apparentToRealOffset), f6, null);
            }
        }

        @Override // x3.l
        /* JADX INFO: renamed from: Q1 */
        public float getFontScale() {
            return 1.0f;
        }

        public final void R(@NotNull v vVar, long j6, float f6) {
            if (v() == x3.t.Ltr || x() == 0) {
                E(vVar);
                vVar.Y0(x3.n.m(j6, vVar.apparentToRealOffset), f6, null);
                return;
            }
            int iX = (x() - vVar.getWidth()) - x3.n.i(j6);
            long jD = x3.n.d((((long) x3.n.j(j6)) & 4294967295L) | (((long) iX) << 32));
            E(vVar);
            vVar.Y0(x3.n.m(jD, vVar.apparentToRealOffset), f6, null);
        }

        public final void X(@NotNull v vVar, int i6, int i7, float f6, @NotNull Function1<? super x0, Unit> function1) {
            long jD = x3.n.d((((long) i6) << 32) | (((long) i7) & 4294967295L));
            if (v() == x3.t.Ltr || x() == 0) {
                E(vVar);
                vVar.Y0(x3.n.m(jD, vVar.apparentToRealOffset), f6, function1);
            } else {
                long jD2 = x3.n.d((((long) ((x() - vVar.getWidth()) - x3.n.i(jD))) << 32) | (((long) x3.n.j(jD)) & 4294967295L));
                E(vVar);
                vVar.Y0(x3.n.m(jD2, vVar.apparentToRealOffset), f6, function1);
            }
        }

        public final void Z(@NotNull v vVar, long j6, float f6, @NotNull Function1<? super x0, Unit> function1) {
            if (v() == x3.t.Ltr || x() == 0) {
                E(vVar);
                vVar.Y0(x3.n.m(j6, vVar.apparentToRealOffset), f6, function1);
                return;
            }
            int iX = (x() - vVar.getWidth()) - x3.n.i(j6);
            long jD = x3.n.d((((long) x3.n.j(j6)) & 4294967295L) | (((long) iX) << 32));
            E(vVar);
            vVar.Y0(x3.n.m(jD, vVar.apparentToRealOffset), f6, function1);
        }

        public final void a0(@NotNull v vVar, long j6, @NotNull k2.c cVar, float f6) {
            if (v() == x3.t.Ltr || x() == 0) {
                E(vVar);
                vVar.V0(x3.n.m(j6, vVar.apparentToRealOffset), f6, cVar);
                return;
            }
            int iX = (x() - vVar.getWidth()) - x3.n.i(j6);
            long jD = x3.n.d((((long) x3.n.j(j6)) & 4294967295L) | (((long) iX) << 32));
            E(vVar);
            vVar.V0(x3.n.m(jD, vVar.apparentToRealOffset), f6, cVar);
        }

        public final void g0(@NotNull v vVar, int i6, int i7, float f6, @NotNull Function1<? super x0, Unit> function1) {
            long jD = x3.n.d((((long) i7) & 4294967295L) | (((long) i6) << 32));
            E(vVar);
            vVar.Y0(x3.n.m(jD, vVar.apparentToRealOffset), f6, function1);
        }

        @Override // x3.d
        public float getDensity() {
            return 1.0f;
        }

        public final void m0(@NotNull v vVar, long j6, float f6, @NotNull Function1<? super x0, Unit> function1) {
            E(vVar);
            vVar.Y0(x3.n.m(j6, vVar.apparentToRealOffset), f6, function1);
        }

        public final void n0(@NotNull v vVar, long j6, @NotNull k2.c cVar, float f6) {
            E(vVar);
            vVar.V0(x3.n.m(j6, vVar.apparentToRealOffset), f6, cVar);
        }

        public final void s0(@NotNull Function1<? super a, Unit> block) {
            this.motionFrameOfReferencePlacement = true;
            block.invoke(this);
            this.motionFrameOfReferencePlacement = false;
        }

        public float t(@NotNull b0 b0Var, float f6) {
            return f6;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @NotNull
        public abstract x3.t v();

        /* JADX INFO: Access modifiers changed from: protected */
        public abstract int x();
    }

    public v() {
        long j6 = 0;
        this.measuredSize = x3.r.c((j6 & 4294967295L) | (j6 << 32));
    }

    private final void U0() {
        this.width = RangesKt.coerceIn((int) (this.measuredSize >> 32), x3.b.n(this.measurementConstraints), x3.b.l(this.measurementConstraints));
        int iCoerceIn = RangesKt.coerceIn((int) (this.measuredSize & 4294967295L), x3.b.m(this.measurementConstraints), x3.b.k(this.measurementConstraints));
        this.height = iCoerceIn;
        int i6 = this.width;
        long j6 = this.measuredSize;
        this.apparentToRealOffset = x3.n.d((((long) ((i6 - ((int) (j6 >> 32))) / 2)) << 32) | (4294967295L & ((long) ((iCoerceIn - ((int) (j6 & 4294967295L))) / 2))));
    }

    /* JADX INFO: renamed from: H0, reason: from getter */
    protected final long getApparentToRealOffset() {
        return this.apparentToRealOffset;
    }

    /* JADX INFO: renamed from: L0, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    public int M0() {
        return (int) (this.measuredSize & 4294967295L);
    }

    /* JADX INFO: renamed from: N0, reason: from getter */
    protected final long getMeasuredSize() {
        return this.measuredSize;
    }

    public int P0() {
        return (int) (this.measuredSize >> 32);
    }

    /* JADX INFO: renamed from: R0, reason: from getter */
    protected final long getMeasurementConstraints() {
        return this.measurementConstraints;
    }

    /* JADX INFO: renamed from: S0, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void V0(long position, float zIndex, @NotNull k2.c layer) {
        Y0(position, zIndex, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void Y0(long position, float zIndex, @Nullable Function1<? super x0, Unit> layerBlock);

    protected final void Z0(long j6) {
        if (x3.r.e(this.measuredSize, j6)) {
            return;
        }
        this.measuredSize = j6;
        U0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void d1(long j6) {
        if (x3.b.f(this.measurementConstraints, j6)) {
            return;
        }
        this.measurementConstraints = j6;
        U0();
    }
}
