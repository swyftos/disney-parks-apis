package androidx.compose.ui.platform;

import android.view.View;
import androidx.core.app.NotificationCompat;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.Function0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Landroidx/compose/ui/platform/v3;", "Ln1/x;", "Landroidx/lifecycle/b0;", "", "Landroidx/compose/ui/platform/AndroidComposeView;", "owner", "original", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;Ln1/x;)V", "Lkotlin/Function0;", "", "content", "f", "(Lkotlin/jvm/functions/Function2;)V", "dispose", "()V", "Landroidx/lifecycle/e0;", "source", "Landroidx/lifecycle/u$a;", NotificationCompat.CATEGORY_EVENT, "onStateChanged", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/u$a;)V", "a", "Landroidx/compose/ui/platform/AndroidComposeView;", "D", "()Landroidx/compose/ui/platform/AndroidComposeView;", "b", "Ln1/x;", "C", "()Ln1/x;", "", "c", "Z", "disposed", "Landroidx/lifecycle/u;", "d", "Landroidx/lifecycle/u;", "addedToLifecycle", "e", "Lkotlin/jvm/functions/Function2;", "lastContent", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class v3 implements p008n1.x, androidx.lifecycle.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final AndroidComposeView owner;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.x original;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean disposed;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private androidx.lifecycle.u addedToLifecycle;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function2<? super p008n1.m, ? super Integer, Unit> lastContent = f1.f5731a.a();

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeView$b;", "it", "", "a", "(Landroidx/compose/ui/platform/AndroidComposeView$b;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<AndroidComposeView.b, Unit> {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f6021p;

        /* JADX INFO: renamed from: androidx.compose.ui.platform.v3$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "(Ln1/m;I)V"}, k = 3, mv = {2, 0, 0})
        @SourceDebugExtension({"SMAP\nWrapper.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Wrapper.android.kt\nandroidx/compose/ui/platform/WrappedComposition$setContent$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,179:1\n1282#2,6:180\n1282#2,6:186\n*S KotlinDebug\n*F\n+ 1 Wrapper.android.kt\nandroidx/compose/ui/platform/WrappedComposition$setContent$1$1\n*L\n136#1:180,6\n137#1:186,6\n*E\n"})
        static final class C0070a extends Lambda implements Function2<p008n1.m, Integer, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ v3 f6022l;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ Function2<p008n1.m, Integer, Unit> f6023p;

            /* JADX INFO: renamed from: androidx.compose.ui.platform.v3$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.ui.platform.WrappedComposition$setContent$1$1$1$1", f = "Wrapper.android.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {})
            static final class C0071a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f6024o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ v3 f6025p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0071a(v3 v3Var, Continuation<? super C0071a> continuation) {
                    super(2, continuation);
                    this.f6025p = v3Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0071a(this.f6025p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f6024o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        AndroidComposeView owner = this.f6025p.getOwner();
                        this.f6024o = 1;
                        if (owner.s0(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i6 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }

                public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.ui.platform.v3$a$a$b */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.ui.platform.WrappedComposition$setContent$1$1$2$1", f = "Wrapper.android.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {})
            static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f6026o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ v3 f6027p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(v3 v3Var, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f6027p = v3Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f6027p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f6026o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        AndroidComposeView owner = this.f6027p.getOwner();
                        this.f6026o = 1;
                        if (owner.t0(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i6 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }

                public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.ui.platform.v3$a$a$c */
            @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "(Ln1/m;I)V"}, k = 3, mv = {2, 0, 0})
            static final class c extends Lambda implements Function2<p008n1.m, Integer, Unit> {

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                final /* synthetic */ v3 f6028l;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ Function2<p008n1.m, Integer, Unit> f6029p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                c(v3 v3Var, Function2<? super p008n1.m, ? super Integer, Unit> function2) {
                    super(2);
                    this.f6028l = v3Var;
                    this.f6029p = function2;
                }

                public final void a(p008n1.m mVar, int i6) {
                    if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                        mVar.n();
                        return;
                    }
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-280240369, i6, -1, "androidx.compose.ui.platform.WrappedComposition.setContent.<anonymous>.<anonymous>.<anonymous> (Wrapper.android.kt:139)");
                    }
                    AndroidCompositionLocals_androidKt.a(this.f6028l.getOwner(), this.f6029p, mVar, 0);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    a((p008n1.m) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0070a(v3 v3Var, Function2<? super p008n1.m, ? super Integer, Unit> function2) {
                super(2);
                this.f6022l = v3Var;
                this.f6023p = function2;
            }

            public final void a(p008n1.m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(1330788943, i6, -1, "androidx.compose.ui.platform.WrappedComposition.setContent.<anonymous>.<anonymous> (Wrapper.android.kt:123)");
                }
                Object tag = this.f6022l.getOwner().getTag(b2.l.K);
                Set<a2.e> set = TypeIntrinsics.isMutableSet(tag) ? (Set) tag : null;
                if (set == null) {
                    Object parent = this.f6022l.getOwner().getParent();
                    View view = parent instanceof View ? (View) parent : null;
                    Object tag2 = view != null ? view.getTag(b2.l.K) : null;
                    set = TypeIntrinsics.isMutableSet(tag2) ? (Set) tag2 : null;
                }
                if (set != null) {
                    set.add(mVar.O());
                    mVar.I();
                }
                AndroidComposeView owner = this.f6022l.getOwner();
                boolean zP = mVar.P(this.f6022l);
                v3 v3Var = this.f6022l;
                Object objN = mVar.N();
                if (zP || objN == p008n1.m.INSTANCE.a()) {
                    objN = new C0071a(v3Var, null);
                    mVar.G(objN);
                }
                Function0.g(owner, (Function2) objN, mVar, 0);
                AndroidComposeView owner2 = this.f6022l.getOwner();
                boolean zP2 = mVar.P(this.f6022l);
                v3 v3Var2 = this.f6022l;
                Object objN2 = mVar.N();
                if (zP2 || objN2 == p008n1.m.INSTANCE.a()) {
                    objN2 = new b(v3Var2, null);
                    mVar.G(objN2);
                }
                Function0.g(owner2, (Function2) objN2, mVar, 0);
                p008n1.h0.c(a2.p.c().d(set), v1.v.e(-280240369, true, new c(this.f6022l, this.f6023p), mVar, 54), mVar, p008n1.x2.f19849i | 48);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((p008n1.m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super p008n1.m, ? super Integer, Unit> function2) {
            super(1);
            this.f6021p = function2;
        }

        public final void a(AndroidComposeView.b bVar) {
            if (v3.this.disposed) {
                return;
            }
            androidx.lifecycle.u lifecycle = bVar.getLifecycleOwner().getLifecycle();
            v3.this.lastContent = this.f6021p;
            if (v3.this.addedToLifecycle == null) {
                v3.this.addedToLifecycle = lifecycle;
                lifecycle.a(v3.this);
            } else if (lifecycle.b().isAtLeast(androidx.lifecycle.u.b.CREATED)) {
                v3.this.getOriginal().f(v1.v.c(1330788943, true, new C0070a(v3.this, this.f6021p)));
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((AndroidComposeView.b) obj);
            return Unit.INSTANCE;
        }
    }

    public v3(@NotNull AndroidComposeView androidComposeView, @NotNull p008n1.x xVar) {
        this.owner = androidComposeView;
        this.original = xVar;
    }

    @NotNull
    /* JADX INFO: renamed from: C, reason: from getter */
    public final p008n1.x getOriginal() {
        return this.original;
    }

    @NotNull
    /* JADX INFO: renamed from: D, reason: from getter */
    public final AndroidComposeView getOwner() {
        return this.owner;
    }

    @Override // p008n1.x
    public void dispose() {
        if (!this.disposed) {
            this.disposed = true;
            this.owner.getView().setTag(b2.l.L, null);
            androidx.lifecycle.u uVar = this.addedToLifecycle;
            if (uVar != null) {
                uVar.d(this);
            }
        }
        this.original.dispose();
    }

    @Override // p008n1.x
    public void f(@NotNull Function2<? super p008n1.m, ? super Integer, Unit> content) {
        this.owner.setOnViewTreeOwnersAvailable(new a(content));
    }

    public void onStateChanged(@NotNull androidx.lifecycle.e0 source, @NotNull androidx.lifecycle.u.a event) {
        if (event == androidx.lifecycle.u.a.ON_DESTROY) {
            dispose();
        } else {
            if (event != androidx.lifecycle.u.a.ON_CREATE || this.disposed) {
                return;
            }
            f(this.lastContent);
        }
    }
}
