package androidx.p000activity;

import android.window.OnBackInvokedDispatcher;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.b0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u;
import b9.c;
import b9.h;
import b9.l;
import b9.m;
import b9.p;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0019B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB\u0015\b\u0017\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001f\u0010%\u001a\u00060 R\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Landroidx/activity/t0;", "", "Ljava/lang/Runnable;", "fallbackOnBackPressed", "Lx4/b;", "", "onHasEnabledCallbacksChanged", "<init>", "(Ljava/lang/Runnable;Lx4/b;)V", "(Ljava/lang/Runnable;)V", "Landroid/window/OnBackInvokedDispatcher;", "invoker", "", "m", "(Landroid/window/OnBackInvokedDispatcher;)V", "Landroidx/activity/o0;", "onBackPressedCallback", "f", "(Landroidx/activity/o0;)V", "Landroidx/lifecycle/e0;", "owner", "g", "(Landroidx/lifecycle/e0;Landroidx/activity/o0;)V", "l", "()V", "a", "Ljava/lang/Runnable;", "b", "Lx4/b;", "c", "Z", "hasEnabledCallbacks", "Landroidx/activity/t0$a;", "d", "Lkotlin/Lazy;", "k", "()Landroidx/activity/t0$a;", "eventInput", "Lb9/c;", "j", "()Lb9/c;", "eventDispatcher", "activity"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final Runnable fallbackOnBackPressed;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final x4.b<Boolean> onHasEnabledCallbacksChanged;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean hasEnabledCallbacks;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Lazy eventInput;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/activity/t0$a;", "Lb9/h;", "<init>", "(Landroidx/activity/t0;)V", "", "hasEnabledHandlers", "", "j", "(Z)V", "n", "()V", "Lb9/c;", "c", "Lb9/c;", "p", "()Lb9/c;", "dispatcher", "activity"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOnBackPressedDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnBackPressedDispatcher.kt\nandroidx/activity/OnBackPressedDispatcher$OnBackPressedEventInput\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,347:1\n1#2:348\n*E\n"})
    final class a extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final c dispatcher;

        public a() {
            c cVar = new c(new l() { // from class: androidx.activity.s0
                public final void a() {
                    t0.a.o(t0Var);
                }
            });
            cVar.c(this);
            this.dispatcher = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void o(t0 t0Var) {
            Runnable runnable = t0Var.fallbackOnBackPressed;
            if (runnable != null) {
                runnable.run();
            }
        }

        protected void j(boolean hasEnabledHandlers) {
            t0.this.hasEnabledCallbacks = hasEnabledHandlers;
            x4.b bVar = t0.this.onHasEnabledCallbacksChanged;
            if (bVar != null) {
                bVar.accept(Boolean.valueOf(hasEnabledHandlers));
            }
        }

        public final void n() {
            b();
        }

        @NotNull
        /* JADX INFO: renamed from: p, reason: from getter */
        public final c getDispatcher() {
            return this.dispatcher;
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/activity/t0$b", "Landroidx/lifecycle/b0;", "Landroidx/lifecycle/e0;", "source", "Landroidx/lifecycle/u$a;", NotificationCompat.CATEGORY_EVENT, "", "onStateChanged", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/u$a;)V", "activity"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o0.a f809a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t0 f810b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ u f811c;

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f812a;

            static {
                int[] iArr = new int[u.a.values().length];
                try {
                    iArr[u.a.ON_START.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[u.a.ON_STOP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[u.a.ON_DESTROY.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f812a = iArr;
            }
        }

        b(o0.a aVar, t0 t0Var, u uVar) {
            this.f809a = aVar;
            this.f810b = t0Var;
            this.f811c = uVar;
        }

        public void onStateChanged(e0 source, u.a event) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
            int i6 = a.f812a[event.ordinal()];
            if (i6 == 1) {
                if (androidx.p000activity.a.isOnBackPressedLifecycleOrderMaintained) {
                    this.f809a.A(true);
                    return;
                } else {
                    c.b(this.f810b.j(), this.f809a, 0, 2, (Object) null);
                    return;
                }
            }
            if (i6 != 2) {
                if (i6 != 3) {
                    return;
                }
                this.f809a.w();
                this.f811c.d(this);
                return;
            }
            if (androidx.p000activity.a.isOnBackPressedLifecycleOrderMaintained) {
                this.f809a.A(false);
            } else {
                this.f809a.w();
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public t0() {
        Runnable runnable = null;
        this(runnable, 1, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(u uVar, b bVar) {
        uVar.d(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a i(t0 t0Var) {
        return t0Var.new a();
    }

    private final a k() {
        return (a) this.eventInput.getValue();
    }

    public final void f(@NotNull o0 onBackPressedCallback) {
        Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
        c.b(j(), onBackPressedCallback.createNavigationEventHandler$activity(new OnBackPressedCallbackInfo(onBackPressedCallback, null, 2, null)), 0, 2, (Object) null);
    }

    public final void g(@NotNull e0 owner, @NotNull o0 onBackPressedCallback) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
        final u lifecycle = owner.getLifecycle();
        if (lifecycle.b() == u.b.DESTROYED) {
            return;
        }
        o0.a aVarCreateNavigationEventHandler$activity = onBackPressedCallback.createNavigationEventHandler$activity(new OnBackPressedCallbackInfo(onBackPressedCallback, owner));
        if (androidx.p000activity.a.isOnBackPressedLifecycleOrderMaintained) {
            aVarCreateNavigationEventHandler$activity.A(false);
            c.b(j(), aVarCreateNavigationEventHandler$activity, 0, 2, (Object) null);
        }
        final b bVar = new b(aVarCreateNavigationEventHandler$activity, this, lifecycle);
        lifecycle.a(bVar);
        onBackPressedCallback.addCloseable$activity(new AutoCloseable() { // from class: androidx.activity.r0
            @Override // java.lang.AutoCloseable
            public final void close() {
                t0.h(lifecycle, bVar);
            }
        });
    }

    @NotNull
    public final c j() {
        return k().getDispatcher();
    }

    public final void l() {
        k().n();
    }

    public final void m(@NotNull OnBackInvokedDispatcher invoker) {
        Intrinsics.checkNotNullParameter(invoker, "invoker");
        j().d(new m(invoker), 1);
        j().d(new p(invoker), 0);
    }

    public t0(@Nullable Runnable runnable, @Nullable x4.b<Boolean> bVar) {
        this.fallbackOnBackPressed = runnable;
        this.onHasEnabledCallbacksChanged = bVar;
        this.eventInput = LazyKt.lazy(new Function0() { // from class: androidx.activity.q0
            public final Object invoke() {
                return t0.i(this.f777a);
            }
        });
    }

    @JvmOverloads
    public t0(@Nullable Runnable runnable) {
        this(runnable, null);
    }

    public /* synthetic */ t0(Runnable runnable, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? null : runnable);
    }
}
