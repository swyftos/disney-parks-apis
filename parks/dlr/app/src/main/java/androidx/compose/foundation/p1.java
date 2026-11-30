package androidx.compose.foundation;

import android.view.View;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.j4;
import p008n1.v4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u009b\u0001\u0012\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t\u0012\u001b\b\u0002\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\f\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ\u008f\u0001\u0010 \u001a\u00020\r2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t2\u0019\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00112\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010\u001dJ\u000f\u0010#\u001a\u00020\rH\u0016¢\u0006\u0004\b#\u0010\u001dJ\u000f\u0010$\u001a\u00020\rH\u0016¢\u0006\u0004\b$\u0010\u001dJ\u0013\u0010&\u001a\u00020\r*\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\r2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0013\u0010-\u001a\u00020\r*\u00020,H\u0016¢\u0006\u0004\b-\u0010.R3\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R5\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00100\u001a\u0004\b6\u00102\"\u0004\b7\u00104R0\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00100\u001a\u0004\b9\u00102\"\u0004\b:\u00104R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010<\u001a\u0004\bN\u0010>\"\u0004\bO\u0010@R\"\u0010\u0016\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010<\u001a\u0004\bQ\u0010>\"\u0004\bR\u0010@R\"\u0010\u0017\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010B\u001a\u0004\bT\u0010D\"\u0004\bU\u0010FR\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR/\u0010m\u001a\u0004\u0018\u00010(2\b\u0010g\u001a\u0004\u0018\u00010(8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010+R\u001e\u0010q\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010s\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010HR\u0018\u0010v\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010uR\u001e\u0010z\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010|\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b{\u0010J¨\u0006}"}, d2 = {"Landroidx/compose/foundation/p1;", "Landroidx/compose/ui/e$c;", "Lz2/v;", "Lz2/t;", "Lz2/c2;", "Lz2/k1;", "Lkotlin/Function1;", "Lx3/d;", "Lh2/e;", "Lkotlin/ExtensionFunctionType;", "sourceCenter", "magnifierCenter", "Lx3/k;", "", "onSizeChanged", "", "zoom", "", "useTextDefault", "size", "Lx3/h;", "cornerRadius", "elevation", "clippingEnabled", "Landroidx/compose/foundation/c2;", "platformMagnifierFactory", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/c2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "V2", "()V", "Y2", "Z2", "X2", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLkotlin/jvm/functions/Function1;Landroidx/compose/foundation/c2;)V", "v2", "w2", "p1", "Lj2/c;", "q", "(Lj2/c;)V", "Lx2/r;", "coordinates", "x", "(Lx2/r;)V", "Lg3/g0;", "C0", "(Lg3/g0;)V", "a", "Lkotlin/jvm/functions/Function1;", "getSourceCenter", "()Lkotlin/jvm/functions/Function1;", "setSourceCenter", "(Lkotlin/jvm/functions/Function1;)V", "b", "getMagnifierCenter", "setMagnifierCenter", "c", "getOnSizeChanged", "setOnSizeChanged", "d", "F", "getZoom", "()F", "setZoom", "(F)V", "e", "Z", "getUseTextDefault", "()Z", "setUseTextDefault", "(Z)V", "f", "J", "getSize-MYxV2XQ", "()J", "setSize-EaSLcWc", "(J)V", "g", "getCornerRadius-D9Ej5fM", "setCornerRadius-0680j_4", "h", "getElevation-D9Ej5fM", "setElevation-0680j_4", "i", "getClippingEnabled", "setClippingEnabled", "j", "Landroidx/compose/foundation/c2;", "getPlatformMagnifierFactory", "()Landroidx/compose/foundation/c2;", "setPlatformMagnifierFactory", "(Landroidx/compose/foundation/c2;)V", "Landroid/view/View;", "k", "Landroid/view/View;", "view", "l", "Lx3/d;", "density", "Landroidx/compose/foundation/b2;", "m", "Landroidx/compose/foundation/b2;", "magnifier", "<set-?>", "n", "Ln1/b2;", "d0", "()Lx2/r;", "W2", "layoutCoordinates", "Ln1/v4;", "o", "Ln1/v4;", "anchorPositionInRootState", "p", "sourceCenterInRoot", "Lx3/r;", "Lx3/r;", "previousSize", "Lym0/g;", "r", "Lym0/g;", "drawSignalChannel", "S2", "anchorPositionInRoot", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMagnifier.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Magnifier.android.kt\nandroidx/compose/foundation/MagnifierNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,496:1\n85#2:497\n117#2,2:498\n1#3:500\n273#4:501\n273#4:502\n*S KotlinDebug\n*F\n+ 1 Magnifier.android.kt\nandroidx/compose/foundation/MagnifierNode\n*L\n282#1:497\n282#1:498,2\n427#1:501\n434#1:502\n*E\n"})
public final class p1 extends androidx.compose.ui.e.c implements z2.v, z2.t, z2.c2, z2.k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function1<? super x3.d, h2.e> sourceCenter;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function1<? super x3.d, h2.e> magnifierCenter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function1<? super x3.k, Unit> onSizeChanged;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float zoom;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean useTextDefault;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private float cornerRadius;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private float elevation;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean clippingEnabled;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private c2 platformMagnifierFactory;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private View view;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private x3.d density;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private b2 magnifier;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.b2 layoutCoordinates;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private v4<h2.e> anchorPositionInRootState;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private long sourceCenterInRoot;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private x3.r previousSize;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private ym0.g<Unit> drawSignalChannel;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.MagnifierNode$onAttach$1", f = "Magnifier.android.kt", i = {}, l = {382, 386}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f4246o;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(long j6) {
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return p1.this.new a(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0021  */
        /* JADX WARN: Code duplicated, block: B:13:0x0029  */
        /* JADX WARN: Code duplicated, block: B:16:0x0032  */
        /* JADX WARN: Code duplicated, block: B:18:0x003a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0038 -> B:11:0x0021). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0045 -> B:21:0x0048). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.f4246o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L48
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L32
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
            L21:
                androidx.compose.foundation.p1 r5 = androidx.compose.foundation.p1.this
                ym0.g r5 = androidx.compose.foundation.p1.P2(r5)
                if (r5 == 0) goto L32
                r4.f4246o = r3
                java.lang.Object r5 = r5.l(r4)
                if (r5 != r0) goto L32
                goto L47
            L32:
                androidx.compose.foundation.p1 r5 = androidx.compose.foundation.p1.this
                androidx.compose.foundation.b2 r5 = androidx.compose.foundation.p1.Q2(r5)
                if (r5 == 0) goto L21
                androidx.compose.foundation.o1 r5 = new androidx.compose.foundation.o1
                r5.<init>()
                r4.f4246o = r2
                java.lang.Object r5 = p008n1.t1.b(r5, r4)
                if (r5 != r0) goto L48
            L47:
                return r0
            L48:
                androidx.compose.foundation.p1 r5 = androidx.compose.foundation.p1.this
                androidx.compose.foundation.b2 r5 = androidx.compose.foundation.p1.Q2(r5)
                if (r5 == 0) goto L21
                r5.c()
                goto L21
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.p1.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ p1(Function1 function1, Function1 function2, Function1 function3, float f6, boolean z5, long j6, float f7, float f8, boolean z6, c2 c2Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, function2, function3, f6, z5, j6, f7, f8, z6, c2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h2.e R2(p1 p1Var) {
        return h2.e.d(p1Var.sourceCenterInRoot);
    }

    private final long S2() {
        if (this.anchorPositionInRootState == null) {
            this.anchorPositionInRootState = j4.d(new Function0() { // from class: androidx.compose.foundation.n1
                public final Object invoke() {
                    return p1.T2(this.f4201a);
                }
            });
        }
        v4<h2.e> v4Var = this.anchorPositionInRootState;
        return v4Var != null ? v4Var.getValue().getPackedValue() : h2.e.INSTANCE.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h2.e T2(p1 p1Var) {
        x2.r rVarD0 = p1Var.d0();
        return h2.e.d(rVarD0 != null ? x2.s.e(rVarD0) : h2.e.INSTANCE.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final Unit U2(p1 p1Var) throws KotlinNothingValueException {
        p1Var.Y2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final void V2() throws KotlinNothingValueException {
        b2 b2Var = this.magnifier;
        if (b2Var != null) {
            b2Var.dismiss();
        }
        View viewA = this.view;
        if (viewA == null) {
            viewA = z2.l.a(this);
        }
        View view = viewA;
        this.view = view;
        x3.d dVarL = this.density;
        if (dVarL == null) {
            dVarL = z2.k.l(this);
        }
        x3.d dVar = dVarL;
        this.density = dVar;
        this.magnifier = this.platformMagnifierFactory.a(view, this.useTextDefault, this.size, this.cornerRadius, this.elevation, this.clippingEnabled, dVar, this.zoom);
        Z2();
    }

    private final void W2(x2.r rVar) {
        this.layoutCoordinates.setValue(rVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Code duplicated, block: B:18:0x0066  */
    private final void Y2() throws KotlinNothingValueException {
        long jB;
        x3.d dVarL = this.density;
        if (dVarL == null) {
            dVarL = z2.k.l(this);
            this.density = dVarL;
        }
        long packedValue = ((h2.e) this.sourceCenter.invoke(dVarL)).getPackedValue();
        if ((packedValue & 9223372034707292159L) == 9205357640488583168L || (S2() & 9223372034707292159L) == 9205357640488583168L) {
            this.sourceCenterInRoot = h2.e.INSTANCE.b();
            b2 b2Var = this.magnifier;
            if (b2Var != null) {
                b2Var.dismiss();
                return;
            }
            return;
        }
        this.sourceCenterInRoot = h2.e.q(S2(), packedValue);
        Function1<? super x3.d, h2.e> function1 = this.magnifierCenter;
        if (function1 != null) {
            h2.e eVarD = h2.e.d(((h2.e) function1.invoke(dVarL)).getPackedValue());
            if ((eVarD.getPackedValue() & 9223372034707292159L) == 9205357640488583168L) {
                eVarD = null;
            }
            if (eVarD != null) {
                jB = h2.e.q(S2(), eVarD.getPackedValue());
            } else {
                jB = h2.e.INSTANCE.b();
            }
        } else {
            jB = h2.e.INSTANCE.b();
        }
        long j6 = jB;
        if (this.magnifier == null) {
            V2();
        }
        b2 b2Var2 = this.magnifier;
        if (b2Var2 != null) {
            b2Var2.b(this.sourceCenterInRoot, j6, this.zoom);
        }
        Z2();
    }

    private final void Z2() {
        x3.d dVar;
        b2 b2Var = this.magnifier;
        if (b2Var == null || (dVar = this.density) == null || x3.r.d(b2Var.a(), this.previousSize)) {
            return;
        }
        Function1<? super x3.k, Unit> function1 = this.onSizeChanged;
        if (function1 != null) {
            function1.invoke(x3.k.c(dVar.O(x3.s.d(b2Var.a()))));
        }
        this.previousSize = x3.r.b(b2Var.a());
    }

    private final x2.r d0() {
        return (x2.r) this.layoutCoordinates.getValue();
    }

    @Override // z2.c2
    public void C0(@NotNull p002g3.g0 g0Var) {
        g0Var.d(q1.b(), new Function0() { // from class: androidx.compose.foundation.m1
            public final Object invoke() {
                return p1.R2(this.f4195a);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final void X2(@NotNull Function1<? super x3.d, h2.e> sourceCenter, @Nullable Function1<? super x3.d, h2.e> magnifierCenter, float zoom, boolean useTextDefault, long size, float cornerRadius, float elevation, boolean clippingEnabled, @Nullable Function1<? super x3.k, Unit> onSizeChanged, @NotNull c2 platformMagnifierFactory) throws KotlinNothingValueException {
        float f6 = this.zoom;
        long j6 = this.size;
        float f7 = this.cornerRadius;
        boolean z5 = this.useTextDefault;
        float f8 = this.elevation;
        boolean z6 = this.clippingEnabled;
        c2 c2Var = this.platformMagnifierFactory;
        View view = this.view;
        x3.d dVar = this.density;
        this.sourceCenter = sourceCenter;
        this.magnifierCenter = magnifierCenter;
        this.zoom = zoom;
        this.useTextDefault = useTextDefault;
        this.size = size;
        this.cornerRadius = cornerRadius;
        this.elevation = elevation;
        this.clippingEnabled = clippingEnabled;
        this.onSizeChanged = onSizeChanged;
        this.platformMagnifierFactory = platformMagnifierFactory;
        View viewA = z2.l.a(this);
        x3.d dVarL = z2.k.l(this);
        if (this.magnifier != null && ((!q1.a(zoom, f6) && !platformMagnifierFactory.b()) || !x3.k.h(size, j6) || !x3.h.j(cornerRadius, f7) || !x3.h.j(elevation, f8) || useTextDefault != z5 || clippingEnabled != z6 || !Intrinsics.areEqual(platformMagnifierFactory, c2Var) || !Intrinsics.areEqual(viewA, view) || !Intrinsics.areEqual(dVarL, dVar))) {
            V2();
        }
        Y2();
    }

    @Override // z2.k1
    public void p1() {
        z2.l1.a(this, new Function0() { // from class: androidx.compose.foundation.l1
            public final Object invoke() {
                return p1.U2(this.f3417a);
            }
        });
    }

    @Override // z2.t
    public void q(@NotNull j2.c cVar) {
        cVar.O0();
        ym0.g<Unit> gVar = this.drawSignalChannel;
        if (gVar != null) {
            ym0.k.b(gVar.e(Unit.INSTANCE));
        }
    }

    @Override // androidx.compose.ui.e.c
    public void v2() {
        p1();
        this.drawSignalChannel = ym0.j.b(0, (ym0.a) null, (Function1) null, 7, (Object) null);
        kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, kotlinx.coroutines.r0.UNDISPATCHED, new a(null), 1, (Object) null);
    }

    @Override // androidx.compose.ui.e.c
    public void w2() {
        b2 b2Var = this.magnifier;
        if (b2Var != null) {
            b2Var.dismiss();
        }
        this.magnifier = null;
    }

    @Override // z2.v
    public void x(@NotNull x2.r coordinates) {
        W2(coordinates);
    }

    private p1(Function1<? super x3.d, h2.e> function1, Function1<? super x3.d, h2.e> function2, Function1<? super x3.k, Unit> function3, float f6, boolean z5, long j6, float f7, float f8, boolean z6, c2 c2Var) {
        this.sourceCenter = function1;
        this.magnifierCenter = function2;
        this.onSizeChanged = function3;
        this.zoom = f6;
        this.useTextDefault = z5;
        this.size = j6;
        this.cornerRadius = f7;
        this.elevation = f8;
        this.clippingEnabled = z6;
        this.platformMagnifierFactory = c2Var;
        this.layoutCoordinates = j4.h(null, j4.j());
        this.sourceCenterInRoot = h2.e.INSTANCE.b();
    }
}
