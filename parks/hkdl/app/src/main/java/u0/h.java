package u0;

import androidx.compose.runtime.d0;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import p008k1.n3;
import r0.TextContextMenuData;
import u2.r;
import w2.m;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003Be\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001e\u0010\n\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006\u0012\u001e\u0010\u000b\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0012J\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R:\u0010\n\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R:\u0010\u000b\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010&\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*R0\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010&\u001a\u0004\b/\u0010(\"\u0004\b0\u0010*R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001b\u00108\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010\u001eR\u0016\u0010;\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lu0/h;", "Lw2/m;", "Lw2/h;", "Lv0/i;", "Lu0/i;", "requester", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "onShow", "onHide", "Lu2/r;", "Le2/g;", "computeContentBounds", "<init>", "(Lu0/i;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "v2", "()V", "w2", "d3", "Y2", "destinationCoordinates", "Le2/e;", "N", "(Lu2/r;)J", "O", "(Lu2/r;)Le2/g;", "Lr0/c;", "S", "()Lr0/c;", "c", "Lu0/i;", "X2", "()Lu0/i;", "c3", "(Lu0/i;)V", "d", "Lkotlin/jvm/functions/Function1;", "W2", "()Lkotlin/jvm/functions/Function1;", "b3", "(Lkotlin/jvm/functions/Function1;)V", "e", "V2", "a3", "f", "getComputeContentBounds", "Z2", "Lkotlinx/coroutines/f2;", "g", "Lkotlinx/coroutines/f2;", "textToolbarJob", "h", "Lk1/n3;", "U2", "derivedData", "i", "Le2/g;", "previousContentBounds", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextContextMenuToolbarHandlerModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextContextMenuToolbarHandlerModifier.kt\nandroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuToolbarHandlerNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,233:1\n85#2:234\n*S KotlinDebug\n*F\n+ 1 TextContextMenuToolbarHandlerModifier.kt\nandroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuToolbarHandlerNode\n*L\n157#1:234\n*E\n"})
public final class h extends m implements w2.h, v0.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private i requester;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Function1<? super Continuation<? super Unit>, ? extends Object> onShow;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Function1<? super Continuation<? super Unit>, ? extends Object> onHide;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Function1<? super r, e2.g> computeContentBounds;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private f2 textToolbarJob;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final n3 derivedData = d0.e(new Function0() { // from class: u0.g
        public final Object invoke() {
            return h.T2(this.f22021a);
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private e2.g previousContentBounds = e2.g.INSTANCE.a();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode$show$1", f = "TextContextMenuToolbarHandlerModifier.kt", i = {}, l = {182, 183, 185, 185}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f22029j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f22030k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ v0.j f22032m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(v0.j jVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f22032m = jVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h.this.new a(this.f22032m, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x005b  */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0061, code lost:
        
            if (r7.invoke(r6) == r0) goto L37;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Throwable th;
            Function1<Continuation<? super Unit>, Object> function1V2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f22030k;
            try {
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function1<Continuation<? super Unit>, Object> function1W2 = h.this.W2();
                    if (function1W2 != null) {
                        this.f22030k = 1;
                        if (function1W2.invoke(this) == coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i6 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i6 == 2) {
                    ResultKt.throwOnFailure(obj);
                    function1V2 = h.this.V2();
                    if (function1V2 != null) {
                        this.f22030k = 3;
                    }
                } else {
                    if (i6 != 3) {
                        if (i6 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = (Throwable) this.f22029j;
                        ResultKt.throwOnFailure(obj);
                        throw th;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                v0.j jVar = this.f22032m;
                h hVar = h.this;
                this.f22030k = 2;
                if (jVar.a(hVar, this) != coroutine_suspended) {
                    function1V2 = h.this.V2();
                    if (function1V2 != null) {
                        this.f22030k = 3;
                    }
                    return Unit.INSTANCE;
                }
            } catch (Throwable th2) {
                Function1<Continuation<? super Unit>, Object> function1V3 = h.this.V2();
                if (function1V3 == null) {
                    throw th2;
                }
                this.f22029j = th2;
                this.f22030k = 4;
                if (function1V3.invoke(this) != coroutine_suspended) {
                    th = th2;
                }
                return coroutine_suspended;
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public h(i iVar, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Function1<? super Continuation<? super Unit>, ? extends Object> function2, Function1<? super r, e2.g> function3) {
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

    @Override // v0.i
    public long N(r destinationCoordinates) {
        return O(destinationCoordinates).m();
    }

    @Override // v0.i
    public e2.g O(r destinationCoordinates) {
        e2.g gVar;
        if (getIsAttached() && (gVar = (e2.g) this.computeContentBounds.invoke(destinationCoordinates)) != null) {
            this.previousContentBounds = gVar;
            return gVar;
        }
        return this.previousContentBounds;
    }

    @Override // v0.i
    public TextContextMenuData S() {
        return U2();
    }

    public final Function1<Continuation<? super Unit>, Object> V2() {
        return this.onHide;
    }

    public final Function1<Continuation<? super Unit>, Object> W2() {
        return this.onShow;
    }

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

    public final void Z2(Function1<? super r, e2.g> function1) {
        this.computeContentBounds = function1;
    }

    public final void a3(Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
        this.onHide = function1;
    }

    public final void b3(Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
        this.onShow = function1;
    }

    public final void c3(i iVar) {
        this.requester = iVar;
    }

    public final void d3() {
        v0.j jVar;
        if (getIsAttached()) {
            f2 f2Var = this.textToolbarJob;
            if ((f2Var == null || !f2Var.isActive()) && (jVar = (v0.j) w2.i.a(this, v0.m.f())) != null) {
                this.textToolbarJob = kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, r0.UNDISPATCHED, new a(jVar, null), 1, (Object) null);
            }
        }
    }

    @Override // androidx.compose.ui.Modifier.c
    public void v2() {
        super.v2();
        this.requester.d(this);
    }

    @Override // androidx.compose.ui.Modifier.c
    public void w2() {
        this.requester.d(null);
        super.w2();
    }
}
