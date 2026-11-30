package androidx.compose.runtime;

import androidx.collection.h1;
import androidx.collection.t0;
import androidx.compose.runtime.p;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.d3;
import p008k1.i2;
import p008k1.l2;
import p008k1.l3;
import p008k1.w0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b.\b\u0001\u0018\u0000 92\u00020\u00012\u00020\u0002:\u0001\u001eB\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\f\u001a\u00020\u000b*\u0006\u0012\u0002\b\u00030\u00072\u0018\u0010\n\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0019\u0010\u0006J\u000f\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J)\u0010\u001e\u001a\u00020\u00102\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00100\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001c¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0010¢\u0006\u0004\b#\u0010\u0018J\u0015\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\t¢\u0006\u0004\b%\u0010&J#\u0010'\u001a\u00020\u00102\n\u0010$\u001a\u0006\u0012\u0002\b\u00030\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b*\u0010&J\r\u0010+\u001a\u00020\u0010¢\u0006\u0004\b+\u0010\u0018J#\u0010.\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u0010\u0018\u00010,2\u0006\u0010 \u001a\u00020\u001c¢\u0006\u0004\b.\u0010/R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u0010\u0006R\u0016\u00106\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R$\u0010=\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R*\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010>R\u0016\u0010?\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00105R\u001e\u0010B\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010AR*\u0010E\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR$\u0010J\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010M\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8@@BX\u0080\u000e¢\u0006\f\u001a\u0004\bK\u0010G\"\u0004\bL\u0010IR\u0011\u0010O\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bN\u0010GR\u0011\u0010Q\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bP\u0010GR$\u0010T\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bR\u0010G\"\u0004\bS\u0010IR$\u0010W\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bU\u0010G\"\u0004\bV\u0010IR$\u0010Z\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bX\u0010G\"\u0004\bY\u0010IR$\u0010]\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b[\u0010G\"\u0004\b\\\u0010IR$\u0010`\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b^\u0010G\"\u0004\b_\u0010IR$\u0010c\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\ba\u0010G\"\u0004\bb\u0010IR$\u0010f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bd\u0010G\"\u0004\be\u0010IR$\u0010h\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bg\u0010G\"\u0004\b5\u0010IR$\u0010k\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bi\u0010G\"\u0004\bj\u0010IR\u0011\u0010m\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bl\u0010G¨\u0006n"}, d2 = {"Landroidx/compose/runtime/p;", "Lk1/d3;", "Lk1/i2;", "Lk1/l2;", "owner", "<init>", "(Lk1/l2;)V", "Landroidx/compose/runtime/h;", "Landroidx/collection/t0;", "", "dependencies", "", "d", "(Landroidx/compose/runtime/h;Landroidx/collection/t0;)Z", "Landroidx/compose/runtime/Composer;", "composer", "", "e", "(Landroidx/compose/runtime/Composer;)V", "value", "Lk1/w0;", "v", "(Ljava/lang/Object;)Lk1/w0;", "A", "()V", "c", "invalidate", "Lkotlin/Function2;", "", "block", "a", "(Lkotlin/jvm/functions/Function2;)V", "token", "P", "(I)V", "C", "instance", "z", "(Ljava/lang/Object;)Z", "y", "(Landroidx/compose/runtime/h;Ljava/lang/Object;)V", "instances", "x", "B", "Lkotlin/Function1;", "Lk1/s;", "f", "(I)Lkotlin/jvm/functions/Function1;", "Lk1/l2;", "getOwner$runtime", "()Lk1/l2;", "setOwner$runtime", "b", "I", "flags", "Lk1/b;", "Lk1/b;", "h", "()Lk1/b;", "D", "(Lk1/b;)V", "anchor", "Lkotlin/jvm/functions/Function2;", "currentToken", "Landroidx/collection/p0;", "Landroidx/collection/p0;", "trackedInstances", "g", "Landroidx/collection/t0;", "trackedDependencies", "o", "()Z", "J", "(Z)V", "rereading", "s", "N", "skipped", "u", "valid", "i", "canRecompose", "t", "O", "used", "r", "M", "reusing", "p", "K", "resetReusing", "m", "H", "paused", "q", "L", "resuming", "j", "E", "defaultsInScope", "k", "F", "defaultsInvalid", "n", "requiresRecompose", "l", "G", "forcedRecompose", "w", "isConditional", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecomposeScopeImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecomposeScopeImpl.kt\nandroidx/compose/runtime/RecomposeScopeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 6 ObjectIntMap.kt\nandroidx/collection/MutableObjectIntMap\n*L\n1#1,442:1\n405#1:443\n409#1,8:444\n405#1:452\n409#1,8:453\n405#1:461\n409#1,8:462\n405#1:470\n409#1,8:471\n405#1:479\n409#1,8:480\n405#1:488\n409#1,8:489\n405#1:497\n409#1,8:498\n405#1:506\n409#1,8:507\n405#1:515\n409#1,8:516\n405#1:524\n409#1,8:525\n405#1:533\n409#1,8:534\n1#2:542\n256#3,2:543\n231#3,3:545\n200#3,7:548\n211#3,3:556\n214#3,9:560\n234#3:569\n258#3:570\n1399#4:555\n1270#4:559\n1399#4:581\n1270#4:585\n1399#4:607\n1270#4:611\n1399#4:630\n1270#4:634\n395#5,4:571\n367#5,6:575\n377#5,3:582\n380#5,9:586\n399#5:595\n423#5:596\n395#5,4:597\n367#5,6:601\n377#5,3:608\n380#5,9:612\n399#5:621\n424#5:622\n367#5,6:624\n377#5,3:631\n380#5,2:635\n383#5,6:641\n775#6:623\n777#6,4:637\n781#6:647\n*S KotlinDebug\n*F\n+ 1 RecomposeScopeImpl.kt\nandroidx/compose/runtime/RecomposeScopeImpl\n*L\n114#1:443\n116#1:444,8\n124#1:452\n126#1:453,8\n134#1:461\n136#1:462,8\n141#1:470\n143#1:471,8\n148#1:479\n150#1:480,8\n160#1:488\n162#1:489,8\n170#1:497\n172#1:498,8\n181#1:506\n183#1:507,8\n248#1:515\n250#1:516,8\n259#1:524\n261#1:525,8\n266#1:533\n268#1:534,8\n339#1:543,2\n339#1:545,3\n339#1:548,7\n339#1:556,3\n339#1:560,9\n339#1:569\n339#1:570\n339#1:555\n339#1:559\n361#1:581\n361#1:585\n381#1:607\n381#1:611\n388#1:630\n388#1:634\n361#1:571,4\n361#1:575,6\n361#1:582,3\n361#1:586,9\n361#1:595\n381#1:596\n381#1:597,4\n381#1:601,6\n381#1:608,3\n381#1:612,9\n381#1:621\n381#1:622\n388#1:624,6\n388#1:631,3\n388#1:635,2\n388#1:641,6\n388#1:623\n388#1:637,4\n388#1:647\n*E\n"})
public final class p implements d3, i2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f4689i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private l2 owner;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int flags;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private p008k1.b anchor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Function2<? super Composer, ? super Integer, Unit> block;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int currentToken;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private androidx.collection.p0<Object> trackedInstances;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private t0<h<?>, Object> trackedDependencies;

    /* JADX INFO: renamed from: androidx.compose.runtime.p$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/runtime/p$a;", "", "<init>", "()V", "Landroidx/compose/runtime/v;", "slots", "", "Lk1/b;", "anchors", "Lk1/l2;", "newOwner", "", "a", "(Landroidx/compose/runtime/v;Ljava/util/List;Lk1/l2;)V", "Landroidx/compose/runtime/t;", "", "b", "(Landroidx/compose/runtime/t;Ljava/util/List;)Z", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRecomposeScopeImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecomposeScopeImpl.kt\nandroidx/compose/runtime/RecomposeScopeImpl$Companion\n+ 2 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,442:1\n34#2,5:443\n91#2:448\n34#2,5:449\n92#2:454\n*S KotlinDebug\n*F\n+ 1 RecomposeScopeImpl.kt\nandroidx/compose/runtime/RecomposeScopeImpl$Companion\n*L\n425#1:443,5\n436#1:448\n436#1:449,5\n436#1:454\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(SlotWriter slots, List<p008k1.b> anchors, l2 newOwner) {
            List<p008k1.b> list = anchors;
            if (list.isEmpty()) {
                return;
            }
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                Object objB1 = slots.b1(anchors.get(i6), 0);
                p pVar = objB1 instanceof p ? (p) objB1 : null;
                if (pVar != null) {
                    pVar.c(newOwner);
                }
            }
        }

        public final boolean b(t slots, List<p008k1.b> anchors) {
            List<p008k1.b> list = anchors;
            if (!list.isEmpty()) {
                int size = list.size();
                for (int i6 = 0; i6 < size; i6++) {
                    p008k1.b bVar = anchors.get(i6);
                    if (slots.B(bVar) && (slots.D(slots.d(bVar), 0) instanceof p)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private Companion() {
        }
    }

    public p(l2 l2Var) {
        this.owner = l2Var;
    }

    private final void J(boolean z6) {
        int i6 = this.flags;
        this.flags = z6 ? i6 | 32 : i6 & (-33);
    }

    private final void N(boolean z6) {
        int i6 = this.flags;
        this.flags = z6 ? i6 | 16 : i6 & (-17);
    }

    private final boolean d(h<?> hVar, t0<h<?>, Object> t0Var) {
        Intrinsics.checkNotNull(hVar, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        l3<?> l3VarB = hVar.b();
        if (l3VarB == null) {
            l3VarB = d0.q();
        }
        return !l3VarB.a(hVar.z().a(), t0Var.e(hVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:34:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0087 A[LOOP:0: B:11:0x0020->B:35:0x0087, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x008a A[EDGE_INSN: B:39:0x008a->B:36:0x008a BREAK  A[LOOP:0: B:11:0x0020->B:35:0x0087], SYNTHETIC] */
    public static final Unit g(p pVar, int i6, androidx.collection.p0 p0Var, p008k1.s sVar) {
        int i7;
        if (pVar.currentToken == i6 && Intrinsics.areEqual(p0Var, pVar.trackedInstances) && (sVar instanceof e)) {
            long[] jArr = p0Var.metadata;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i8 = 0;
                while (true) {
                    long j6 = jArr[i8];
                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i8 != length) {
                            break;
                            break;
                        }
                        i8++;
                    } else {
                        int i9 = 8;
                        int i10 = 8 - ((~(i8 - length)) >>> 31);
                        int i11 = 0;
                        while (i11 < i10) {
                            if ((255 & j6) < 128) {
                                int i12 = (i8 << 3) + i11;
                                Object obj = p0Var.keys[i12];
                                boolean z6 = p0Var.values[i12] != i6;
                                if (z6) {
                                    e eVar = (e) sVar;
                                    eVar.V(obj, pVar);
                                    i7 = i9;
                                    if (obj instanceof h) {
                                        eVar.U((h) obj);
                                        t0<h<?>, Object> t0Var = pVar.trackedDependencies;
                                        if (t0Var != null) {
                                            t0Var.u((h<?>) obj);
                                        }
                                    }
                                } else {
                                    i7 = i9;
                                }
                                if (z6) {
                                    p0Var.s(i12);
                                }
                            } else {
                                i7 = i9;
                            }
                            j6 >>= i7;
                            i11++;
                            i9 = i7;
                        }
                        if (i10 != i9) {
                            break;
                        }
                        if (i8 != length) {
                            break;
                        }
                        i8++;
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    private final boolean o() {
        return (this.flags & 32) != 0;
    }

    public final void A() {
        l2 l2Var = this.owner;
        if (l2Var != null) {
            l2Var.f(this);
        }
        this.owner = null;
        this.trackedInstances = null;
        this.trackedDependencies = null;
        this.block = null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0055 A[LOOP:0: B:10:0x001b->B:23:0x0055, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0058 A[EDGE_INSN: B:32:0x0058->B:24:0x0058 BREAK  A[LOOP:0: B:10:0x001b->B:23:0x0055], SYNTHETIC] */
    public final void B() {
        androidx.collection.p0<Object> p0Var;
        l2 l2Var = this.owner;
        if (l2Var == null || (p0Var = this.trackedInstances) == null) {
            return;
        }
        J(true);
        try {
            Object[] objArr = p0Var.keys;
            int[] iArr = p0Var.values;
            long[] jArr = p0Var.metadata;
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
                                int i9 = (i6 << 3) + i8;
                                Object obj = objArr[i9];
                                int i10 = iArr[i9];
                                l2Var.a(obj);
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
        } finally {
            J(false);
        }
    }

    public final void C() {
        if (r()) {
            return;
        }
        N(true);
    }

    public final void D(p008k1.b bVar) {
        this.anchor = bVar;
    }

    public final void E(boolean z6) {
        int i6 = this.flags;
        this.flags = z6 ? i6 | 2 : i6 & (-3);
    }

    public final void F(boolean z6) {
        int i6 = this.flags;
        this.flags = z6 ? i6 | 4 : i6 & (-5);
    }

    public final void G(boolean z6) {
        int i6 = this.flags;
        this.flags = z6 ? i6 | 64 : i6 & (-65);
    }

    public final void H(boolean z6) {
        int i6 = this.flags;
        this.flags = z6 ? i6 | 256 : i6 & (-257);
    }

    public final void I(boolean z6) {
        int i6 = this.flags;
        this.flags = z6 ? i6 | 8 : i6 & (-9);
    }

    public final void K(boolean z6) {
        int i6 = this.flags;
        this.flags = z6 ? i6 | 1024 : i6 & (-1025);
    }

    public final void L(boolean z6) {
        int i6 = this.flags;
        this.flags = z6 ? i6 | 512 : i6 & (-513);
    }

    public final void M(boolean z6) {
        int i6 = this.flags;
        this.flags = z6 ? i6 | 128 : i6 & (-129);
    }

    public final void O(boolean z6) {
        int i6 = this.flags;
        this.flags = z6 ? i6 | 1 : i6 & (-2);
    }

    public final void P(int token) {
        this.currentToken = token;
        N(false);
    }

    @Override // p008k1.d3
    public void a(Function2<? super Composer, ? super Integer, Unit> block) {
        this.block = block;
    }

    public final void c(l2 owner) {
        this.owner = owner;
    }

    public final void e(Composer composer) {
        Function2<? super Composer, ? super Integer, Unit> function2 = this.block;
        if (function2 == null) {
            throw new IllegalStateException("Invalid restart scope");
        }
        function2.invoke(composer, 1);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0058 A[LOOP:0: B:9:0x001c->B:22:0x0058, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x005b A[SYNTHETIC] */
    public final Function1<p008k1.s, Unit> f(final int token) {
        final androidx.collection.p0<Object> p0Var = this.trackedInstances;
        if (p0Var != null && !s()) {
            Object[] objArr = p0Var.keys;
            int[] iArr = p0Var.values;
            long[] jArr = p0Var.metadata;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i6 = 0;
                while (true) {
                    long j6 = jArr[i6];
                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        for (int i8 = 0; i8 < i7; i8++) {
                            if ((255 & j6) < 128) {
                                int i9 = (i6 << 3) + i8;
                                Object obj = objArr[i9];
                                if (iArr[i9] != token) {
                                    return new Function1() { // from class: k1.j2
                                        public final Object invoke(Object obj2) {
                                            return p.g(this.f19081a, token, p0Var, (s) obj2);
                                        }
                                    };
                                }
                            }
                            j6 >>= 8;
                        }
                        if (i7 == 8) {
                            if (i6 != length) {
                                i6++;
                            }
                        }
                    } else if (i6 != length) {
                        i6++;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final p008k1.b getAnchor() {
        return this.anchor;
    }

    public final boolean i() {
        return this.block != null;
    }

    @Override // p008k1.i2
    public void invalidate() {
        l2 l2Var = this.owner;
        if (l2Var != null) {
            l2Var.r(this, null);
        }
    }

    public final boolean j() {
        return (this.flags & 2) != 0;
    }

    public final boolean k() {
        return (this.flags & 4) != 0;
    }

    public final boolean l() {
        return (this.flags & 64) != 0;
    }

    public final boolean m() {
        return (this.flags & 256) != 0;
    }

    public final boolean n() {
        return (this.flags & 8) != 0;
    }

    public final boolean p() {
        return (this.flags & 1024) != 0;
    }

    public final boolean q() {
        return (this.flags & 512) != 0;
    }

    public final boolean r() {
        return (this.flags & 128) != 0;
    }

    public final boolean s() {
        return (this.flags & 16) != 0;
    }

    public final boolean t() {
        return (this.flags & 1) != 0;
    }

    public final boolean u() {
        if (this.owner != null) {
            p008k1.b bVar = this.anchor;
            if (bVar != null ? bVar.b() : false) {
                return true;
            }
        }
        return false;
    }

    public final w0 v(Object value) {
        w0 w0VarR;
        l2 l2Var = this.owner;
        return (l2Var == null || (w0VarR = l2Var.r(this, value)) == null) ? w0.IGNORED : w0VarR;
    }

    public final boolean w() {
        return this.trackedDependencies != null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x006e A[LOOP:0: B:19:0x002f->B:33:0x006e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x0071 A[EDGE_INSN: B:36:0x0071->B:34:0x0071 BREAK  A[LOOP:0: B:19:0x002f->B:33:0x006e], SYNTHETIC] */
    public final boolean x(Object instances) {
        t0<h<?>, Object> t0Var;
        if (instances == null || (t0Var = this.trackedDependencies) == null) {
            return true;
        }
        if (instances instanceof h) {
            return d((h) instances, t0Var);
        }
        if (!(instances instanceof h1)) {
            return true;
        }
        h1 h1Var = (h1) instances;
        if (h1Var.e()) {
            Object[] objArr = h1Var.elements;
            long[] jArr = h1Var.metadata;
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
                                Object obj = objArr[(i6 << 3) + i8];
                                if (!(obj instanceof h) || d((h) obj, t0Var)) {
                                    return true;
                                }
                            }
                            j6 >>= 8;
                        }
                        if (i7 != 8) {
                            break;
                        }
                        if (i6 != length) {
                            break;
                        }
                        i6++;
                    }
                }
            }
        }
        return false;
    }

    public final void y(h<?> instance, Object value) {
        t0<h<?>, Object> t0Var = this.trackedDependencies;
        if (t0Var == null) {
            t0Var = new t0<>(0, 1, null);
            this.trackedDependencies = t0Var;
        }
        t0Var.x(instance, value);
    }

    public final boolean z(Object instance) {
        int i6 = 0;
        if (o()) {
            return false;
        }
        androidx.collection.p0<Object> p0Var = this.trackedInstances;
        int i7 = 1;
        if (p0Var == null) {
            p0Var = new androidx.collection.p0<>(i6, i7, null);
            this.trackedInstances = p0Var;
        }
        return p0Var.q(instance, this.currentToken, -1) == this.currentToken;
    }
}
