package androidx.compose.ui.layout;

import androidx.compose.ui.graphics.x0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import w2.a1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b'\u0018\u00002\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J:\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0019\u0010\r\u001a\u0015\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n¢\u0006\u0002\b\fH$¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R*\u0010%\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u001e8\u0004@DX\u0084\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R*\u0010*\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020&8\u0004@DX\u0084\u000e¢\u0006\u0012\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\"\"\u0004\b)\u0010$R$\u0010-\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b+\u0010 \u001a\u0004\b,\u0010\"R\u0014\u0010/\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0019R\u0014\u00101\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0019¨\u00062"}, d2 = {"Landroidx/compose/ui/layout/v;", "Lu2/f0;", "<init>", "()V", "", "R0", "Lu3/n;", "position", "", "zIndex", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/x0;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "T0", "(JFLkotlin/jvm/functions/Function1;)V", "Lh2/c;", "layer", "S0", "(JFLh2/c;)V", "", "value", "a", "I", "P0", "()I", "width", "b", "C0", "height", "Lu3/r;", "c", "J", "F0", "()J", "W0", "(J)V", "measuredSize", "Lu3/b;", "d", "L0", "Y0", "measurementConstraints", "e", "y0", "apparentToRealOffset", "K0", "measuredWidth", "D0", "measuredHeight", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlaceable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Placeable.kt\nandroidx/compose/ui/layout/Placeable\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,586:1\n30#2:587\n80#3:588\n85#3:590\n90#3:592\n85#3:594\n90#3:596\n85#3:598\n90#3:600\n80#3:602\n54#4:589\n59#4:591\n54#4:593\n59#4:595\n54#4:597\n59#4:599\n32#5:601\n*S KotlinDebug\n*F\n+ 1 Placeable.kt\nandroidx/compose/ui/layout/Placeable\n*L\n68#1:587\n68#1:588\n61#1:590\n65#1:592\n78#1:594\n83#1:596\n88#1:598\n88#1:600\n88#1:602\n61#1:589\n65#1:591\n78#1:593\n83#1:595\n88#1:597\n88#1:599\n88#1:601\n*E\n"})
public abstract class v implements u2.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int width;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int height;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private long measuredSize;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private long measurementConstraints = w.f5443b;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long apparentToRealOffset = u3.n.INSTANCE.b();

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u00020\t*\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0015\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0017\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0016J#\u0010\u0018\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0011J>\u0010\u001d\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\t2\u0019\b\u0002\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\u0002\b\u001b¢\u0006\u0004\b\u001d\u0010\u001eJF\u0010\u001f\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u000f\u001a\u00020\t2\u0019\b\u0002\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\u0002\b\u001b¢\u0006\u0004\b\u001f\u0010 JF\u0010!\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u000f\u001a\u00020\t2\u0019\b\u0002\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\u0002\b\u001b¢\u0006\u0004\b!\u0010 J>\u0010\"\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\t2\u0019\b\u0002\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\u0002\b\u001b¢\u0006\u0004\b\"\u0010\u001eJ+\u0010%\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010$\u001a\u00020#2\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b%\u0010&J+\u0010'\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010$\u001a\u00020#2\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b'\u0010&J&\u0010)\u001a\u00020\u00052\u0017\u0010(\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\u0002\b\u001b¢\u0006\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00101\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00103\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00100R\u0014\u00105\u001a\u00020\u00128$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u00104R\u0014\u00109\u001a\u0002068$X¤\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006:"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "Lu3/d;", "<init>", "()V", "Landroidx/compose/ui/layout/v;", "", "C", "(Landroidx/compose/ui/layout/v;)V", "Landroidx/compose/ui/layout/b0;", "", "defaultValue", "t", "(Landroidx/compose/ui/layout/b0;F)F", "Lu3/n;", "position", "zIndex", "S", "(Landroidx/compose/ui/layout/v;JF)V", "", "x", "y", "O", "(Landroidx/compose/ui/layout/v;IIF)V", "F", "K", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/x0;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "W", "(Landroidx/compose/ui/layout/v;JFLkotlin/jvm/functions/Function1;)V", "U", "(Landroidx/compose/ui/layout/v;IIFLkotlin/jvm/functions/Function1;)V", "b0", "i0", "Lh2/c;", "layer", "j0", "(Landroidx/compose/ui/layout/v;JLh2/c;F)V", "Y", "block", "n0", "(Lkotlin/jvm/functions/Function1;)V", "", "a", "Z", "motionFrameOfReferencePlacement", "getDensity", "()F", "density", "R1", "fontScale", "()I", "parentWidth", "Lu3/t;", "u", "()Lu3/t;", "parentLayoutDirection", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPlaceable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Placeable.kt\nandroidx/compose/ui/layout/Placeable$PlacementScope\n+ 2 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,586:1\n435#1,2:587\n469#1,3:589\n438#1,2:592\n469#1,3:596\n444#1:599\n435#1,2:602\n469#1,3:604\n438#1,2:607\n469#1,3:609\n444#1:612\n469#1,3:615\n469#1,3:618\n435#1,2:621\n469#1,3:623\n438#1,2:626\n469#1,3:630\n444#1:633\n435#1,2:636\n469#1,3:638\n438#1,2:641\n469#1,3:643\n444#1:646\n469#1,3:649\n469#1,3:652\n479#1,3:657\n479#1,3:660\n452#1,2:665\n479#1,3:667\n455#1,2:670\n479#1,3:672\n461#1:675\n452#1,2:676\n479#1,3:678\n455#1,2:681\n479#1,3:685\n461#1:688\n469#1,3:689\n469#1,3:694\n479#1,3:697\n479#1,3:702\n32#2:594\n32#2:600\n32#2:613\n32#2:628\n32#2:634\n32#2:647\n32#2:655\n32#2:663\n32#2:683\n32#2:692\n32#2:700\n80#3:595\n80#3:601\n80#3:614\n80#3:629\n80#3:635\n80#3:648\n80#3:656\n80#3:664\n80#3:684\n80#3:693\n80#3:701\n*S KotlinDebug\n*F\n+ 1 Placeable.kt\nandroidx/compose/ui/layout/Placeable$PlacementScope\n*L\n215#1:587,2\n215#1:589,3\n215#1:592,2\n215#1:596,3\n215#1:599\n232#1:602,2\n232#1:604,3\n232#1:607,2\n232#1:609,3\n232#1:612\n246#1:615,3\n259#1:618,3\n281#1:621,2\n281#1:623,3\n281#1:626,2\n281#1:630,3\n281#1:633\n305#1:636,2\n305#1:638,3\n305#1:641,2\n305#1:643,3\n305#1:646\n326#1:649,3\n345#1:652,3\n362#1:657,3\n381#1:660,3\n405#1:665,2\n405#1:667,3\n405#1:670,2\n405#1:672,3\n405#1:675\n427#1:676,2\n427#1:678,3\n427#1:681,2\n427#1:685,3\n427#1:688\n436#1:689,3\n438#1:694,3\n453#1:697,3\n455#1:702,3\n215#1:594\n232#1:600\n246#1:613\n281#1:628\n305#1:634\n326#1:647\n362#1:655\n405#1:663\n427#1:683\n439#1:692\n456#1:700\n215#1:595\n232#1:601\n246#1:614\n281#1:629\n305#1:635\n326#1:648\n362#1:656\n405#1:664\n427#1:684\n439#1:693\n456#1:701\n*E\n"})
    public static abstract class a implements u3.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean motionFrameOfReferencePlacement;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public final void C(v vVar) {
            if (vVar instanceof a1) {
                ((a1) vVar).J(this.motionFrameOfReferencePlacement);
            }
        }

        public static /* synthetic */ void J(a aVar, v vVar, int i6, int i7, float f6, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place");
            }
            if ((i8 & 4) != 0) {
                f6 = 0.0f;
            }
            aVar.F(vVar, i6, i7, f6);
        }

        public static /* synthetic */ void N(a aVar, v vVar, long j6, float f6, int i6, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place-70tqf50");
            }
            if ((i6 & 2) != 0) {
                f6 = 0.0f;
            }
            aVar.K(vVar, j6, f6);
        }

        public static /* synthetic */ void R(a aVar, v vVar, int i6, int i7, float f6, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative");
            }
            if ((i8 & 4) != 0) {
                f6 = 0.0f;
            }
            aVar.O(vVar, i6, i7, f6);
        }

        public static /* synthetic */ void T(a aVar, v vVar, long j6, float f6, int i6, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative-70tqf50");
            }
            if ((i6 & 2) != 0) {
                f6 = 0.0f;
            }
            aVar.S(vVar, j6, f6);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void V(a aVar, v vVar, int i6, int i7, float f6, Function1 function1, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer");
            }
            if ((i8 & 4) != 0) {
                f6 = 0.0f;
            }
            float f7 = f6;
            if ((i8 & 8) != 0) {
                function1 = w.f5442a;
            }
            aVar.U(vVar, i6, i7, f7, function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void Z(a aVar, v vVar, long j6, float f6, Function1 function1, int i6, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
            }
            if ((i6 & 2) != 0) {
                f6 = 0.0f;
            }
            float f7 = f6;
            if ((i6 & 4) != 0) {
                function1 = w.f5442a;
            }
            aVar.W(vVar, j6, f7, function1);
        }

        public static /* synthetic */ void a0(a aVar, v vVar, long j6, h2.c cVar, float f6, int i6, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
            }
            if ((i6 & 4) != 0) {
                f6 = 0.0f;
            }
            aVar.Y(vVar, j6, cVar, f6);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void g0(a aVar, v vVar, int i6, int i7, float f6, Function1 function1, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer");
            }
            if ((i8 & 4) != 0) {
                f6 = 0.0f;
            }
            float f7 = f6;
            if ((i8 & 8) != 0) {
                function1 = w.f5442a;
            }
            aVar.b0(vVar, i6, i7, f7, function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void k0(a aVar, v vVar, long j6, float f6, Function1 function1, int i6, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM");
            }
            if ((i6 & 2) != 0) {
                f6 = 0.0f;
            }
            float f7 = f6;
            if ((i6 & 4) != 0) {
                function1 = w.f5442a;
            }
            aVar.i0(vVar, j6, f7, function1);
        }

        public static /* synthetic */ void m0(a aVar, v vVar, long j6, h2.c cVar, float f6, int i6, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM");
            }
            if ((i6 & 4) != 0) {
                f6 = 0.0f;
            }
            aVar.j0(vVar, j6, cVar, f6);
        }

        public final void F(v vVar, int i6, int i7, float f6) {
            long jD = u3.n.d((((long) i7) & 4294967295L) | (((long) i6) << 32));
            C(vVar);
            vVar.T0(u3.n.m(jD, vVar.apparentToRealOffset), f6, null);
        }

        public final void K(v vVar, long j6, float f6) {
            C(vVar);
            vVar.T0(u3.n.m(j6, vVar.apparentToRealOffset), f6, null);
        }

        public final void O(v vVar, int i6, int i7, float f6) {
            long jD = u3.n.d((((long) i6) << 32) | (((long) i7) & 4294967295L));
            if (u() == u3.t.Ltr || x() == 0) {
                C(vVar);
                vVar.T0(u3.n.m(jD, vVar.apparentToRealOffset), f6, null);
            } else {
                long jD2 = u3.n.d((((long) ((x() - vVar.getWidth()) - u3.n.i(jD))) << 32) | (((long) u3.n.j(jD)) & 4294967295L));
                C(vVar);
                vVar.T0(u3.n.m(jD2, vVar.apparentToRealOffset), f6, null);
            }
        }

        @Override // u3.l
        /* JADX INFO: renamed from: R1 */
        public float getFontScale() {
            return 1.0f;
        }

        public final void S(v vVar, long j6, float f6) {
            if (u() == u3.t.Ltr || x() == 0) {
                C(vVar);
                vVar.T0(u3.n.m(j6, vVar.apparentToRealOffset), f6, null);
                return;
            }
            int iX = (x() - vVar.getWidth()) - u3.n.i(j6);
            long jD = u3.n.d((((long) u3.n.j(j6)) & 4294967295L) | (((long) iX) << 32));
            C(vVar);
            vVar.T0(u3.n.m(jD, vVar.apparentToRealOffset), f6, null);
        }

        public final void U(v vVar, int i6, int i7, float f6, Function1<? super x0, Unit> function1) {
            long jD = u3.n.d((((long) i6) << 32) | (((long) i7) & 4294967295L));
            if (u() == u3.t.Ltr || x() == 0) {
                C(vVar);
                vVar.T0(u3.n.m(jD, vVar.apparentToRealOffset), f6, function1);
            } else {
                long jD2 = u3.n.d((((long) ((x() - vVar.getWidth()) - u3.n.i(jD))) << 32) | (((long) u3.n.j(jD)) & 4294967295L));
                C(vVar);
                vVar.T0(u3.n.m(jD2, vVar.apparentToRealOffset), f6, function1);
            }
        }

        public final void W(v vVar, long j6, float f6, Function1<? super x0, Unit> function1) {
            if (u() == u3.t.Ltr || x() == 0) {
                C(vVar);
                vVar.T0(u3.n.m(j6, vVar.apparentToRealOffset), f6, function1);
                return;
            }
            int iX = (x() - vVar.getWidth()) - u3.n.i(j6);
            long jD = u3.n.d((((long) u3.n.j(j6)) & 4294967295L) | (((long) iX) << 32));
            C(vVar);
            vVar.T0(u3.n.m(jD, vVar.apparentToRealOffset), f6, function1);
        }

        public final void Y(v vVar, long j6, h2.c cVar, float f6) {
            if (u() == u3.t.Ltr || x() == 0) {
                C(vVar);
                vVar.S0(u3.n.m(j6, vVar.apparentToRealOffset), f6, cVar);
                return;
            }
            int iX = (x() - vVar.getWidth()) - u3.n.i(j6);
            long jD = u3.n.d((((long) u3.n.j(j6)) & 4294967295L) | (((long) iX) << 32));
            C(vVar);
            vVar.S0(u3.n.m(jD, vVar.apparentToRealOffset), f6, cVar);
        }

        public final void b0(v vVar, int i6, int i7, float f6, Function1<? super x0, Unit> function1) {
            long jD = u3.n.d((((long) i7) & 4294967295L) | (((long) i6) << 32));
            C(vVar);
            vVar.T0(u3.n.m(jD, vVar.apparentToRealOffset), f6, function1);
        }

        @Override // u3.d
        public float getDensity() {
            return 1.0f;
        }

        public final void i0(v vVar, long j6, float f6, Function1<? super x0, Unit> function1) {
            C(vVar);
            vVar.T0(u3.n.m(j6, vVar.apparentToRealOffset), f6, function1);
        }

        public final void j0(v vVar, long j6, h2.c cVar, float f6) {
            C(vVar);
            vVar.S0(u3.n.m(j6, vVar.apparentToRealOffset), f6, cVar);
        }

        public final void n0(Function1<? super a, Unit> block) {
            this.motionFrameOfReferencePlacement = true;
            block.invoke(this);
            this.motionFrameOfReferencePlacement = false;
        }

        public float t(b0 b0Var, float f6) {
            return f6;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public abstract u3.t u();

        /* JADX INFO: Access modifiers changed from: protected */
        public abstract int x();
    }

    public v() {
        long j6 = 0;
        this.measuredSize = u3.r.c((j6 & 4294967295L) | (j6 << 32));
    }

    private final void R0() {
        this.width = RangesKt.coerceIn((int) (this.measuredSize >> 32), u3.b.n(this.measurementConstraints), u3.b.l(this.measurementConstraints));
        int iCoerceIn = RangesKt.coerceIn((int) (this.measuredSize & 4294967295L), u3.b.m(this.measurementConstraints), u3.b.k(this.measurementConstraints));
        this.height = iCoerceIn;
        int i6 = this.width;
        long j6 = this.measuredSize;
        this.apparentToRealOffset = u3.n.d((((long) ((i6 - ((int) (j6 >> 32))) / 2)) << 32) | (4294967295L & ((long) ((iCoerceIn - ((int) (j6 & 4294967295L))) / 2))));
    }

    /* JADX INFO: renamed from: C0, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    public int D0() {
        return (int) (this.measuredSize & 4294967295L);
    }

    /* JADX INFO: renamed from: F0, reason: from getter */
    protected final long getMeasuredSize() {
        return this.measuredSize;
    }

    public int K0() {
        return (int) (this.measuredSize >> 32);
    }

    /* JADX INFO: renamed from: L0, reason: from getter */
    protected final long getMeasurementConstraints() {
        return this.measurementConstraints;
    }

    /* JADX INFO: renamed from: P0, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void S0(long position, float zIndex, h2.c layer) {
        T0(position, zIndex, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void T0(long position, float zIndex, Function1<? super x0, Unit> layerBlock);

    protected final void W0(long j6) {
        if (u3.r.e(this.measuredSize, j6)) {
            return;
        }
        this.measuredSize = j6;
        R0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void Y0(long j6) {
        if (u3.b.f(this.measurementConstraints, j6)) {
            return;
        }
        this.measurementConstraints = j6;
        R0();
    }

    /* JADX INFO: renamed from: y0, reason: from getter */
    protected final long getApparentToRealOffset() {
        return this.apparentToRealOffset;
    }
}
