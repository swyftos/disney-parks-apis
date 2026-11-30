package v0;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.j4;
import p008n1.v4;
import s0.TextContextMenuData;
import x2.r;
import z2.m;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003Be\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001e\u0010\n\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006\u0012\u001e\u0010\u000b\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0012J\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R:\u0010\n\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R:\u0010\u000b\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010&\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*R0\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010&\u001a\u0004\b/\u0010(\"\u0004\b0\u0010*R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001b\u00108\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010\u001eR\u0016\u0010;\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lv0/h;", "Lz2/m;", "Lz2/h;", "Lw0/i;", "Lv0/i;", "requester", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "onShow", "onHide", "Lx2/r;", "Lh2/g;", "computeContentBounds", "<init>", "(Lv0/i;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "v2", "()V", "w2", "d3", "Y2", "destinationCoordinates", "Lh2/e;", "l0", "(Lx2/r;)J", "G1", "(Lx2/r;)Lh2/g;", "Ls0/c;", "X", "()Ls0/c;", "c", "Lv0/i;", "X2", "()Lv0/i;", "c3", "(Lv0/i;)V", "d", "Lkotlin/jvm/functions/Function1;", "W2", "()Lkotlin/jvm/functions/Function1;", "b3", "(Lkotlin/jvm/functions/Function1;)V", "e", "V2", "a3", "f", "getComputeContentBounds", "Z2", "Lkotlinx/coroutines/f2;", "g", "Lkotlinx/coroutines/f2;", "textToolbarJob", "h", "Ln1/v4;", "U2", "derivedData", "i", "Lh2/g;", "previousContentBounds", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextContextMenuToolbarHandlerModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextContextMenuToolbarHandlerModifier.kt\nandroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuToolbarHandlerNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,233:1\n85#2:234\n*S KotlinDebug\n*F\n+ 1 TextContextMenuToolbarHandlerModifier.kt\nandroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuToolbarHandlerNode\n*L\n157#1:234\n*E\n"})
public final class h extends m implements z2.h, w0.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private i requester;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function1<? super Continuation<? super Unit>, ? extends Object> onShow;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function1<? super Continuation<? super Unit>, ? extends Object> onHide;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function1<? super r, h2.g> computeContentBounds;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private f2 textToolbarJob;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final v4 derivedData = j4.d(new Function0() { // from class: v0.g
        public final Object invoke() {
            return h.T2(this.f21593a);
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private h2.g previousContentBounds = h2.g.INSTANCE.a();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode$show$1", f = "TextContextMenuToolbarHandlerModifier.kt", i = {}, l = {182, 183, 185, 185}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f21601o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f21602p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ w0.j f21604r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(w0.j jVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f21604r = jVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h.this.new a(this.f21604r, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x005b  */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0061, code lost:
        
            if (r7.invoke(r6) == r0) goto L37;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.f21602p
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L32
                if (r1 == r5) goto L2e
                if (r1 == r4) goto L28
                if (r1 == r3) goto L24
                if (r1 == r2) goto L1c
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1c:
                java.lang.Object r6 = r6.f21601o
                java.lang.Throwable r6 = (java.lang.Throwable) r6
                kotlin.ResultKt.throwOnFailure(r7)
                goto L7b
            L24:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L64
            L28:
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L2c
                goto L53
            L2c:
                r7 = move-exception
                goto L67
            L2e:
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L2c
                goto L46
            L32:
                kotlin.ResultKt.throwOnFailure(r7)
                v0.h r7 = v0.h.this     // Catch: java.lang.Throwable -> L2c
                kotlin.jvm.functions.Function1 r7 = r7.W2()     // Catch: java.lang.Throwable -> L2c
                if (r7 == 0) goto L46
                r6.f21602p = r5     // Catch: java.lang.Throwable -> L2c
                java.lang.Object r7 = r7.invoke(r6)     // Catch: java.lang.Throwable -> L2c
                if (r7 != r0) goto L46
                goto L79
            L46:
                w0.j r7 = r6.f21604r     // Catch: java.lang.Throwable -> L2c
                v0.h r1 = v0.h.this     // Catch: java.lang.Throwable -> L2c
                r6.f21602p = r4     // Catch: java.lang.Throwable -> L2c
                java.lang.Object r7 = r7.a(r1, r6)     // Catch: java.lang.Throwable -> L2c
                if (r7 != r0) goto L53
                goto L79
            L53:
                v0.h r7 = v0.h.this
                kotlin.jvm.functions.Function1 r7 = r7.V2()
                if (r7 == 0) goto L64
                r6.f21602p = r3
                java.lang.Object r6 = r7.invoke(r6)
                if (r6 != r0) goto L64
                goto L79
            L64:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            L67:
                v0.h r1 = v0.h.this
                kotlin.jvm.functions.Function1 r1 = r1.V2()
                if (r1 == 0) goto L7c
                r6.f21601o = r7
                r6.f21602p = r2
                java.lang.Object r6 = r1.invoke(r6)
                if (r6 != r0) goto L7a
            L79:
                return r0
            L7a:
                r6 = r7
            L7b:
                r7 = r6
            L7c:
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: v0.h.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public h(@NotNull i iVar, @Nullable Function1<? super Continuation<? super Unit>, ? extends Object> function1, @Nullable Function1<? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Function1<? super r, h2.g> function3) {
        this.requester = iVar;
        this.onShow = function1;
        this.onHide = function2;
        this.computeContentBounds = function3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextContextMenuData T2(h hVar) {
        return hVar.getIsAttached() ? f.c(hVar) : TextContextMenuData.INSTANCE.a();
    }

    private final TextContextMenuData U2() {
        return (TextContextMenuData) this.derivedData.getValue();
    }

    @Override // w0.i
    @NotNull
    public h2.g G1(@NotNull r destinationCoordinates) {
        h2.g gVar;
        if (getIsAttached() && (gVar = (h2.g) this.computeContentBounds.invoke(destinationCoordinates)) != null) {
            this.previousContentBounds = gVar;
            return gVar;
        }
        return this.previousContentBounds;
    }

    @Nullable
    public final Function1<Continuation<? super Unit>, Object> V2() {
        return this.onHide;
    }

    @Nullable
    public final Function1<Continuation<? super Unit>, Object> W2() {
        return this.onShow;
    }

    @Override // w0.i
    @NotNull
    public TextContextMenuData X() {
        return U2();
    }

    @NotNull
    /* JADX INFO: renamed from: X2, reason: from getter */
    public final i getRequester() {
        return this.requester;
    }

    public final void Y2() {
        f2 f2Var = this.textToolbarJob;
        if (f2Var == null) {
            return;
        }
        f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        this.textToolbarJob = null;
    }

    public final void Z2(@NotNull Function1<? super r, h2.g> function1) {
        this.computeContentBounds = function1;
    }

    public final void a3(@Nullable Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
        this.onHide = function1;
    }

    public final void b3(@Nullable Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
        this.onShow = function1;
    }

    public final void c3(@NotNull i iVar) {
        this.requester = iVar;
    }

    public final void d3() {
        w0.j jVar;
        if (getIsAttached()) {
            f2 f2Var = this.textToolbarJob;
            if ((f2Var == null || !f2Var.isActive()) && (jVar = (w0.j) z2.i.a(this, w0.m.f())) != null) {
                this.textToolbarJob = kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, r0.UNDISPATCHED, new a(jVar, null), 1, (Object) null);
            }
        }
    }

    @Override // w0.i
    public long l0(@NotNull r destinationCoordinates) {
        return G1(destinationCoordinates).m();
    }

    @Override // androidx.compose.ui.e.c
    public void v2() {
        super.v2();
        this.requester.d(this);
    }

    @Override // androidx.compose.ui.e.c
    public void w2() {
        this.requester.d(null);
        super.w2();
    }
}
