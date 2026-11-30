package rk0;

import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Window;
import com.venuenext.vncoredata.utils.Utils;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qk0.g;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lrk0/c;", "Lrk0/a;", "Landroid/view/Window$Callback;", "delegate", "<init>", "(Landroid/view/Window$Callback;)V", "Landroid/view/KeyEvent;", "event", Utils.Str.EMPTY_STRING, "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "Landroid/view/MotionEvent;", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", Utils.Str.EMPTY_STRING, "onContentChanged", "()V", "hasFocus", "onWindowFocusChanged", "(Z)V", "Lrk0/d;", "b", "Lrk0/d;", "listeners", "c", "Landroid/view/Window$Callback;", "h", "curtains_release"}, k = 1, mv = {1, 4, 1})
public final class c extends rk0.a {
    private static final Lazy d;
    private static final Lazy e;
    private static final WeakHashMap<Window, WeakReference<c>> f;
    private static final Object g;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final rk0.d listeners;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Window.Callback delegate;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ljava/lang/reflect/Field;", "f", "()Ljava/lang/reflect/Field;"}, k = 3, mv = {1, 4, 1})
    static final class a extends Lambda implements Function0<Field> {
        public static final a l = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @Nullable
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Field invoke() {
            Class clsB = c.INSTANCE.b();
            if (clsB == null) {
                return null;
            }
            try {
                Field declaredField = clsB.getDeclaredField("mWrapped");
                declaredField.setAccessible(true);
                return declaredField;
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ljava/lang/Class;", Utils.Str.EMPTY_STRING, "f", "()Ljava/lang/Class;"}, k = 3, mv = {1, 4, 1})
    static final class b extends Lambda implements Function0<Class<? extends Object>> {
        public static final b l = new b();

        b() {
            super(0);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Try blocks wrapping queue limit reached! Please report as an issue!
            	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectExcHandlers(BlockExceptionHandler.java:96)
            	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:62)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:422)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:57)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // kotlin.jvm.functions.Function0
        @org.jetbrains.annotations.Nullable
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final java.lang.Class<? extends java.lang.Object> invoke() {
            /*
                r0 = this;
                java.lang.Class<androidx.appcompat.view.WindowCallbackWrapper> r0 = androidx.appcompat.view.WindowCallbackWrapper.class
                return r0
            L3:
                java.lang.String r0 = "android.support.v7.view.WindowCallbackWrapper"
                java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Throwable -> La
                goto Lb
            La:
                r0 = 0
            Lb:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: rk0.c.b.invoke():java.lang.Class");
        }
    }

    /* JADX INFO: renamed from: rk0.c$c, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R%\u0010\t\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u000e\u001a\u00020\u000b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR&\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lrk0/c$c;", Utils.Str.EMPTY_STRING, "<init>", "()V", "Ljava/lang/Class;", "jetpackWrapperClass$delegate", "Lkotlin/Lazy;", "b", "()Ljava/lang/Class;", "jetpackWrapperClass", "Landroid/view/Window;", "Lrk0/d;", "c", "(Landroid/view/Window;)Lrk0/d;", "listeners", "Ljava/util/WeakHashMap;", "Ljava/lang/ref/WeakReference;", "Lrk0/c;", "callbackCache", "Ljava/util/WeakHashMap;", "listenersLock", "Ljava/lang/Object;", "curtains_release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Class<? extends Object> b() {
            return (Class) c.d.getValue();
        }

        @NotNull
        public final rk0.d c(@NotNull Window listeners) {
            rk0.d dVar;
            Intrinsics.checkNotNullParameter(listeners, "$this$listeners");
            synchronized (c.g) {
                try {
                    WeakReference weakReference = (WeakReference) c.f.get(listeners);
                    c cVar = weakReference != null ? (c) weakReference.get() : null;
                    if (cVar != null) {
                        return cVar.listeners;
                    }
                    Window.Callback callback = listeners.getCallback();
                    if (callback == null) {
                        dVar = new rk0.d();
                    } else {
                        c cVar2 = new c(callback);
                        listeners.setCallback(cVar2);
                        c.f.put(listeners, new WeakReference(cVar2));
                        dVar = cVar2.listeners;
                    }
                    return dVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0018\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"rk0/c$d", "Lkotlin/Function1;", "Landroid/view/KeyEvent;", "Lqk0/b;", "interceptedEvent", "a", "(Landroid/view/KeyEvent;)Lqk0/b;", "curtains_release"}, k = 1, mv = {1, 4, 1})
    public static final class d implements Function1<KeyEvent, qk0.b> {
        final /* synthetic */ Iterator b;

        d(Iterator it) {
            this.b = it;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public qk0.b invoke(@NotNull KeyEvent interceptedEvent) {
            Intrinsics.checkNotNullParameter(interceptedEvent, "interceptedEvent");
            return this.b.hasNext() ? ((qk0.c) this.b.next()).a(interceptedEvent, this) : qk0.b.INSTANCE.a(c.this.delegate.dispatchKeyEvent(interceptedEvent));
        }
    }

    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0018\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"rk0/c$e", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "Lqk0/b;", "interceptedEvent", "a", "(Landroid/view/MotionEvent;)Lqk0/b;", "curtains_release"}, k = 1, mv = {1, 4, 1})
    public static final class e implements Function1<MotionEvent, qk0.b> {
        final /* synthetic */ Iterator b;

        e(Iterator it) {
            this.b = it;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public qk0.b invoke(@NotNull MotionEvent interceptedEvent) {
            Intrinsics.checkNotNullParameter(interceptedEvent, "interceptedEvent");
            return this.b.hasNext() ? ((g) this.b.next()).intercept(interceptedEvent, this) : qk0.b.INSTANCE.a(c.this.delegate.dispatchTouchEvent(interceptedEvent));
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        d = LazyKt.lazy(lazyThreadSafetyMode, (Function0) b.l);
        e = LazyKt.lazy(lazyThreadSafetyMode, (Function0) a.l);
        f = new WeakHashMap<>();
        g = new Object();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull Window.Callback delegate) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
        this.listeners = new rk0.d();
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyEvent(@Nullable KeyEvent event) {
        if (event == null) {
            return this.delegate.dispatchKeyEvent(event);
        }
        Iterator<qk0.c> it = this.listeners.a().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "listeners.keyEventInterceptors.iterator()");
        return (it.hasNext() ? it.next().a(event, new d(it)) : qk0.b.INSTANCE.a(this.delegate.dispatchKeyEvent(event))) instanceof qk0.b.C0045b;
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTouchEvent(@Nullable MotionEvent event) {
        if (event == null) {
            return this.delegate.dispatchTouchEvent(event);
        }
        Iterator<g> it = this.listeners.d().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "listeners.touchEventInterceptors.iterator()");
        return (it.hasNext() ? it.next().intercept(event, new e(it)) : qk0.b.INSTANCE.a(this.delegate.dispatchTouchEvent(event))) instanceof qk0.b.C0045b;
    }

    @Override // android.view.Window.Callback
    public void onContentChanged() {
        Iterator<T> it = this.listeners.b().iterator();
        while (it.hasNext()) {
            ((qk0.d) it.next()).onContentChanged();
        }
        this.delegate.onContentChanged();
    }

    @Override // android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        Iterator<T> it = this.listeners.c().iterator();
        while (it.hasNext()) {
            ((qk0.f) it.next()).onWindowFocusChanged(hasFocus);
        }
        this.delegate.onWindowFocusChanged(hasFocus);
    }
}
