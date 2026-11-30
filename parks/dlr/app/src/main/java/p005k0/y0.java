package p005k0;

import a0.AnimationState;
import a0.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a4\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\bH\u0080@¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f\"\u0014\u0010\u0013\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000f¨\u0006\u0014"}, d2 = {"Lk0/v0;", "", "index", "", "g", "(Lk0/v0;I)Z", "scrollOffset", "numOfItemsForTeleport", "Lx3/d;", "density", "", "c", "(Lk0/v0;IIILx3/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lx3/h;", "a", "F", "TargetDistance", "b", "BoundDistance", "MinimumDistance", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutScrollScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutScrollScope.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutScrollScopeKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,297:1\n42#1,4:303\n42#1,4:307\n42#1,4:311\n42#1,4:315\n42#1,4:319\n42#1,4:323\n42#1,4:327\n42#1,4:331\n42#1,4:335\n42#1,4:339\n42#1,4:343\n42#1,4:347\n42#1,4:351\n42#1,4:355\n97#2,4:298\n1#3:302\n113#4:359\n113#4:360\n113#4:361\n*S KotlinDebug\n*F\n+ 1 LazyLayoutScrollScope.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutScrollScopeKt\n*L\n169#1:303,4\n263#1:307,4\n179#1:311,4\n189#1:315,4\n195#1:319,4\n198#1:323,4\n206#1:327,4\n211#1:331,4\n221#1:335,4\n229#1:339,4\n239#1:343,4\n250#1:347,4\n275#1:351,4\n280#1:355,4\n116#1:298,4\n35#1:359\n36#1:360\n37#1:361\n*E\n"})
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f17427a = h.h(2500);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f17428b = h.h(1500);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f17429c = h.h(50);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutScrollScopeKt", f = "LazyLayoutScrollScope.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1}, l = {177, 264}, m = "animateScrollToItem", n = {"$this$animateScrollToItem", "loop", "anim", "loops", "index", "scrollOffset", "numOfItemsForTeleport", "targetDistancePx", "boundDistancePx", "minDistancePx", "forward", "$this$animateScrollToItem", "index", "scrollOffset"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "F$0", "F$1", "F$2", "I$3", "L$0", "I$0", "I$1"})
    static final class a extends ContinuationImpl {
        int A;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f17430o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f17431p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f17432q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f17433r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f17434s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f17435t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f17436u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f17437v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        float f17438w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        float f17439x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        float f17440y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        /* synthetic */ Object f17441z;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f17441z = obj;
            this.A |= androidx.customview.widget.a.INVALID_ID;
            return y0.c(null, 0, 0, 0, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ea A[Catch: i -> 0x01ec, TryCatch #1 {i -> 0x01ec, blocks: (B:35:0x00e6, B:37:0x00ea, B:39:0x00f0, B:53:0x0121, B:57:0x015d, B:61:0x0165), top: B:107:0x00e6 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x011a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x011c  */
    /* JADX WARN: Code duplicated, block: B:55:0x015a  */
    /* JADX WARN: Code duplicated, block: B:56:0x015c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0160  */
    /* JADX WARN: Code duplicated, block: B:60:0x0163  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x01b5 -> B:18:0x0072). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public static final java.lang.Object c(@org.jetbrains.annotations.NotNull p005k0.v0 r37, int r38, int r39, int r40, @org.jetbrains.annotations.NotNull x3.d r41, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r42) {
        /*
            Method dump skipped, instruction units count: 643
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p005k0.y0.c(k0.v0, int, int, int, x3.d, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final boolean d(boolean z5, v0 v0Var, int i6, int i7) {
        if (z5) {
            if (v0Var.a() > i6) {
                return true;
            }
            return v0Var.a() == i6 && v0Var.g() > i7;
        }
        if (v0Var.a() < i6) {
            return true;
        }
        return v0Var.a() == i6 && v0Var.g() < i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(v0 v0Var, int i6, float f6, Ref.FloatRef floatRef, Ref.BooleanRef booleanRef, boolean z5, float f7, Ref.IntRef intRef, int i7, int i8, Ref.ObjectRef objectRef, j jVar) {
        if (!g(v0Var, i6)) {
            float fCoerceAtMost = (f6 > 0.0f ? RangesKt.coerceAtMost(((Number) jVar.e()).floatValue(), f6) : RangesKt.coerceAtLeast(((Number) jVar.e()).floatValue(), f6)) - floatRef.element;
            float fE = v0Var.e(fCoerceAtMost);
            if (!g(v0Var, i6) && !d(z5, v0Var, i6, i8)) {
                if (fCoerceAtMost != fE) {
                    jVar.a();
                    booleanRef.element = false;
                    return Unit.INSTANCE;
                }
                floatRef.element += fCoerceAtMost;
                if (z5) {
                    if (((Number) jVar.e()).floatValue() > f7) {
                        jVar.a();
                    }
                } else if (((Number) jVar.e()).floatValue() < (-f7)) {
                    jVar.a();
                }
                if (z5) {
                    if (intRef.element >= 2 && i6 - v0Var.b() > i7) {
                        v0Var.c(i6 - i7, 0);
                    }
                } else if (intRef.element >= 2 && v0Var.a() - i6 > i7) {
                    v0Var.c(i7 + i6, 0);
                }
            }
        }
        if (!d(z5, v0Var, i6, i8)) {
            if (g(v0Var, i6)) {
                throw new i(v0.d(v0Var, i6, 0, 2, null), (AnimationState) objectRef.element);
            }
            return Unit.INSTANCE;
        }
        v0Var.c(i6, i8);
        booleanRef.element = false;
        jVar.a();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(float f6, Ref.FloatRef floatRef, v0 v0Var, j jVar) {
        float fCoerceAtLeast = 0.0f;
        if (f6 > 0.0f) {
            fCoerceAtLeast = RangesKt.coerceAtMost(((Number) jVar.e()).floatValue(), f6);
        } else if (f6 < 0.0f) {
            fCoerceAtLeast = RangesKt.coerceAtLeast(((Number) jVar.e()).floatValue(), f6);
        }
        float f7 = fCoerceAtLeast - floatRef.element;
        if (f7 != v0Var.e(f7) || fCoerceAtLeast != ((Number) jVar.e()).floatValue()) {
            jVar.a();
        }
        floatRef.element += f7;
        return Unit.INSTANCE;
    }

    public static final boolean g(@NotNull v0 v0Var, int i6) {
        return i6 <= v0Var.b() && v0Var.a() <= i6;
    }
}
