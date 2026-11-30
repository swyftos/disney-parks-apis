package w0;

import androidx.compose.foundation.t1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.b3;
import p008n1.q4;
import p008n1.w;
import p008n1.w3;
import x2.r;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0010BZ\u0012Q\u0010\r\u001aM\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\n0\t¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015R_\u0010\r\u001aM\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\n0\t¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R7\u0010\u0006\u001a\b\u0018\u00010\u001bR\u00020\u00002\f\u0010\u001c\u001a\b\u0018\u00010\u001bR\u00020\u00008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lw0/c;", "Lw0/j;", "Lkotlin/Function3;", "Ls0/g;", "Lkotlin/ParameterName;", "name", "session", "Lw0/i;", "dataProvider", "Lkotlin/Function0;", "Lx2/r;", "anchorLayoutCoordinates", "", "contextMenuBlock", "<init>", "(Lkotlin/jvm/functions/Function5;)V", "a", "(Lw0/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "(Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "h", "()V", "Lkotlin/jvm/functions/Function5;", "Landroidx/compose/foundation/t1;", "b", "Landroidx/compose/foundation/t1;", "mutatorMutex", "Lw0/c$a;", "<set-?>", "c", "Ln1/b2;", "i", "()Lw0/c$a;", "j", "(Lw0/c$a;)V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicTextContextMenuProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTextContextMenuProvider.kt\nandroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProvider\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,160:1\n85#2:161\n117#2,2:162\n*S KotlinDebug\n*F\n+ 1 BasicTextContextMenuProvider.kt\nandroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProvider\n*L\n123#1:161\n123#1:162,2\n*E\n"})
public final class c implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function5<s0.g, i, Function0<? extends r>, p008n1.m, Integer, Unit> contextMenuBlock;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t1 mutatorMutex = new t1();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 session = q4.d(null, null, 2, null);

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0011"}, d2 = {"Lw0/c$a;", "Ls0/g;", "Lw0/i;", "dataProvider", "<init>", "(Lw0/c;Lw0/i;)V", "", "close", "()V", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lw0/i;", "b", "()Lw0/i;", "Lym0/g;", "Lym0/g;", "channel", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class a implements s0.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final i dataProvider;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final ym0.g<Unit> channel = ym0.j.b(0, (ym0.a) null, (Function1) null, 7, (Object) null);

        public a(i iVar) {
            this.dataProvider = iVar;
        }

        @Nullable
        public final Object a(@NotNull Continuation<? super Unit> continuation) {
            Object objL = this.channel.l(continuation);
            return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.INSTANCE;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final i getDataProvider() {
            return this.dataProvider;
        }

        @Override // s0.g
        public void close() {
            this.channel.e(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider$showTextContextMenu$2", f = "BasicTextContextMenuProvider.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f22609o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ a f22611q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(a aVar, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f22611q = aVar;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return c.this.new b(this.f22611q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f22609o;
            try {
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    c.this.j(this.f22611q);
                    a aVar = this.f22611q;
                    this.f22609o = 1;
                    if (aVar.a(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                c.this.j(null);
                this = Unit.INSTANCE;
                return this;
            } catch (Throwable th) {
                c.this.j(null);
                throw th;
            }
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull Function5<? super s0.g, ? super i, ? super Function0<? extends r>, ? super p008n1.m, ? super Integer, Unit> function5) {
        this.contextMenuBlock = function5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(c cVar, Function0 function0, int i6, p008n1.m mVar, int i7) {
        cVar.d(function0, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(c cVar, Function0 function0, int i6, p008n1.m mVar, int i7) {
        cVar.d(function0, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final a i() {
        return (a) this.session.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(a aVar) {
        this.session.setValue(aVar);
    }

    @Override // w0.j
    @Nullable
    public Object a(@NotNull i iVar, @NotNull Continuation<? super Unit> continuation) {
        Object objE = t1.e(this.mutatorMutex, null, new b(new a(iVar), null), continuation, 1, null);
        return objE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objE : Unit.INSTANCE;
    }

    public final void d(@NotNull final Function0<? extends r> function0, @Nullable p008n1.m mVar, final int i6) {
        int i7;
        final Function0<? extends r> function1;
        p008n1.m mVarA = mVar.A(723898654);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.P(function0) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.changed(this) ? 32 : 16;
        }
        if (mVarA.e((i7 & 19) != 18, i7 & 1)) {
            if (w.P()) {
                w.Y(723898654, i7, -1, "androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider.ContextMenu (BasicTextContextMenuProvider.kt:137)");
            }
            a aVarI = i();
            if (aVarI == null) {
                if (w.P()) {
                    w.X();
                }
                w3 w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: w0.a
                        public final Object invoke(Object obj, Object obj2) {
                            return c.e(this.f22597a, function0, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            function1 = function0;
            this.contextMenuBlock.invoke(aVarI, aVarI.getDataProvider(), function1, mVarA, Integer.valueOf((i7 << 6) & 896));
            if (w.P()) {
                w.X();
            }
        } else {
            function1 = function0;
            mVarA.n();
        }
        w3 w3VarC2 = mVarA.C();
        if (w3VarC2 != null) {
            w3VarC2.a(new Function2() { // from class: w0.b
                public final Object invoke(Object obj, Object obj2) {
                    return c.f(this.f22600a, function1, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void h() {
        a aVarI = i();
        if (aVarI != null) {
            aVarI.close();
        }
    }
}
