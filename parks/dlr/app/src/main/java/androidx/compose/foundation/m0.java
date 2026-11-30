package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/m0;", "Landroidx/compose/foundation/k1;", "<init>", "()V", "Lf0/k;", "interactionSource", "Lz2/j;", "b", "(Lf0/k;)Lz2/j;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class m0 implements k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final m0 f4184a = new m0();

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u00020\u0007*\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/m0$a;", "Landroidx/compose/ui/e$c;", "Lz2/t;", "Lf0/k;", "interactionSource", "<init>", "(Lf0/k;)V", "", "v2", "()V", "Lj2/c;", "q", "(Lj2/c;)V", "a", "Lf0/k;", "", "b", "Z", "isPressed", "c", "isHovered", "d", "isFocused", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a extends androidx.compose.ui.e.c implements z2.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final f0.k interactionSource;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private boolean isPressed;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private boolean isHovered;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private boolean isFocused;

        /* JADX INFO: renamed from: androidx.compose.foundation.m0$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1", f = "Indication.kt", i = {}, l = {228}, m = "invokeSuspend", n = {}, s = {})
        static final class C0039a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f4189o;

            /* JADX INFO: renamed from: androidx.compose.foundation.m0$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class C0040a<T> implements zm0.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Ref.IntRef f4191a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ Ref.IntRef f4192b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ Ref.IntRef f4193c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ a f4194d;

                C0040a(Ref.IntRef intRef, Ref.IntRef intRef2, Ref.IntRef intRef3, a aVar) {
                    this.f4191a = intRef;
                    this.f4192b = intRef2;
                    this.f4193c = intRef3;
                    this.f4194d = aVar;
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(f0.j jVar, Continuation<? super Unit> continuation) {
                    boolean z5 = true;
                    if (jVar instanceof f0.o.b) {
                        this.f4191a.element++;
                    } else if (jVar instanceof f0.o.c) {
                        this.f4191a.element--;
                    } else if (jVar instanceof f0.o.a) {
                        this.f4191a.element--;
                    } else if (jVar instanceof f0.g) {
                        this.f4192b.element++;
                    } else if (jVar instanceof f0.h) {
                        this.f4192b.element--;
                    } else if (jVar instanceof f0.d) {
                        this.f4193c.element++;
                    } else if (jVar instanceof f0.e) {
                        this.f4193c.element--;
                    }
                    boolean z6 = false;
                    boolean z7 = this.f4191a.element > 0;
                    boolean z8 = this.f4192b.element > 0;
                    boolean z9 = this.f4193c.element > 0;
                    if (this.f4194d.isPressed != z7) {
                        this.f4194d.isPressed = z7;
                        z6 = true;
                    }
                    if (this.f4194d.isHovered != z8) {
                        this.f4194d.isHovered = z8;
                        z6 = true;
                    }
                    if (this.f4194d.isFocused != z9) {
                        this.f4194d.isFocused = z9;
                    } else {
                        z5 = z6;
                    }
                    if (z5) {
                        z2.u.a(this.f4194d);
                    }
                    return Unit.INSTANCE;
                }
            }

            C0039a(Continuation<? super C0039a> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return a.this.new C0039a(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f4189o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Ref.IntRef intRef = new Ref.IntRef();
                    Ref.IntRef intRef2 = new Ref.IntRef();
                    Ref.IntRef intRef3 = new Ref.IntRef();
                    zm0.i<f0.j> iVarC = a.this.interactionSource.c();
                    C0040a c0040a = new C0040a(intRef, intRef2, intRef3, a.this);
                    this.f4189o = 1;
                    if (iVarC.collect(c0040a, this) == coroutine_suspended) {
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

        public a(@NotNull f0.k kVar) {
            this.interactionSource = kVar;
        }

        @Override // z2.t
        public void q(@NotNull j2.c cVar) {
            cVar.O0();
            if (this.isPressed) {
                j2.f.O1(cVar, androidx.compose.ui.graphics.i0.q(androidx.compose.ui.graphics.i0.INSTANCE.a(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null), 0L, cVar.b(), 0.0f, null, null, 0, 122, null);
            } else if (this.isHovered || this.isFocused) {
                j2.f.O1(cVar, androidx.compose.ui.graphics.i0.q(androidx.compose.ui.graphics.i0.INSTANCE.a(), 0.1f, 0.0f, 0.0f, 0.0f, 14, null), 0L, cVar.b(), 0.0f, null, null, 0, 122, null);
            }
        }

        @Override // androidx.compose.ui.e.c
        public void v2() {
            kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C0039a(null), 3, (Object) null);
        }
    }

    private m0() {
    }

    @Override // androidx.compose.foundation.k1
    @NotNull
    public z2.j b(@NotNull f0.k interactionSource) {
        return new a(interactionSource);
    }

    public boolean equals(@Nullable Object other) {
        return other == this;
    }

    @Override // androidx.compose.foundation.k1
    public int hashCode() {
        return -1;
    }
}
