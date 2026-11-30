package curtains.internal;

import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Window;
import curtains.DispatchState;
import curtains.KeyEventInterceptor;
import curtains.OnContentChangedListener;
import curtains.OnWindowFocusChangedListener;
import curtains.TouchEventInterceptor;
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

/* JADX INFO: compiled from: WindowCallbackWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\f\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\b\u0007¨\u0006\u0013"}, d2 = {"Lcurtains/internal/WindowCallbackWrapper;", "Lcurtains/internal/FixedWindowCallback;", "delegate", "Landroid/view/Window$Callback;", "(Landroid/view/Window$Callback;)V", "listeners", "Lcurtains/internal/WindowListeners;", "listeners$1", "dispatchKeyEvent", "", "event", "Landroid/view/KeyEvent;", "dispatchTouchEvent", "Landroid/view/MotionEvent;", "onContentChanged", "", "onWindowFocusChanged", "hasFocus", "Companion", "curtains_release"}, k = 1, mv = {1, 4, 1})
public final class WindowCallbackWrapper extends FixedWindowCallback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final WeakHashMap<Window, WeakReference<WindowCallbackWrapper>> callbackCache;
    private static final Lazy jetpackWrappedField$delegate;
    private static final Lazy jetpackWrapperClass$delegate;
    private static final Object listenersLock;
    private final Window.Callback delegate;

    /* JADX INFO: renamed from: listeners$1, reason: from kotlin metadata */
    private final WindowListeners listeners;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowCallbackWrapper(Window.Callback delegate) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
        this.listeners = new WindowListeners();
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent event) {
        DispatchState dispatchStateFrom$curtains_release;
        if (event != null) {
            final Iterator<KeyEventInterceptor> it = this.listeners.getKeyEventInterceptors().iterator();
            Intrinsics.checkNotNullExpressionValue(it, "listeners.keyEventInterceptors.iterator()");
            Function1<KeyEvent, DispatchState> function1 = new Function1<KeyEvent, DispatchState>() { // from class: curtains.internal.WindowCallbackWrapper$dispatchKeyEvent$dispatch$1
                @Override // kotlin.jvm.functions.Function1
                public DispatchState invoke(KeyEvent interceptedEvent) {
                    Intrinsics.checkNotNullParameter(interceptedEvent, "interceptedEvent");
                    if (!it.hasNext()) {
                        return DispatchState.INSTANCE.from$curtains_release(this.this$0.delegate.dispatchKeyEvent(interceptedEvent));
                    }
                    return ((KeyEventInterceptor) it.next()).intercept(interceptedEvent, this);
                }
            };
            if (it.hasNext()) {
                dispatchStateFrom$curtains_release = it.next().intercept(event, function1);
            } else {
                dispatchStateFrom$curtains_release = DispatchState.INSTANCE.from$curtains_release(this.delegate.dispatchKeyEvent(event));
            }
            return dispatchStateFrom$curtains_release instanceof DispatchState.Consumed;
        }
        return this.delegate.dispatchKeyEvent(event);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent event) {
        DispatchState dispatchStateFrom$curtains_release;
        if (event != null) {
            final Iterator<TouchEventInterceptor> it = this.listeners.getTouchEventInterceptors().iterator();
            Intrinsics.checkNotNullExpressionValue(it, "listeners.touchEventInterceptors.iterator()");
            Function1<MotionEvent, DispatchState> function1 = new Function1<MotionEvent, DispatchState>() { // from class: curtains.internal.WindowCallbackWrapper$dispatchTouchEvent$dispatch$1
                @Override // kotlin.jvm.functions.Function1
                public DispatchState invoke(MotionEvent interceptedEvent) {
                    Intrinsics.checkNotNullParameter(interceptedEvent, "interceptedEvent");
                    if (!it.hasNext()) {
                        return DispatchState.INSTANCE.from$curtains_release(this.this$0.delegate.dispatchTouchEvent(interceptedEvent));
                    }
                    return ((TouchEventInterceptor) it.next()).intercept(interceptedEvent, this);
                }
            };
            if (it.hasNext()) {
                dispatchStateFrom$curtains_release = it.next().intercept(event, function1);
            } else {
                dispatchStateFrom$curtains_release = DispatchState.INSTANCE.from$curtains_release(this.delegate.dispatchTouchEvent(event));
            }
            return dispatchStateFrom$curtains_release instanceof DispatchState.Consumed;
        }
        return this.delegate.dispatchTouchEvent(event);
    }

    @Override // android.view.Window.Callback
    public void onContentChanged() {
        Iterator<T> it = this.listeners.getOnContentChangedListeners().iterator();
        while (it.hasNext()) {
            ((OnContentChangedListener) it.next()).onContentChanged();
        }
        this.delegate.onContentChanged();
    }

    @Override // android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        Iterator<T> it = this.listeners.getOnWindowFocusChangedListeners().iterator();
        while (it.hasNext()) {
            ((OnWindowFocusChangedListener) it.next()).onWindowFocusChanged(hasFocus);
        }
        this.delegate.onWindowFocusChanged(hasFocus);
    }

    /* JADX INFO: compiled from: WindowCallbackWrapper.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R%\u0010\t\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u000e\u001a\u00020\u000b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR&\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcurtains/internal/WindowCallbackWrapper$Companion;", "", "<init>", "()V", "Ljava/lang/Class;", "jetpackWrapperClass$delegate", "Lkotlin/Lazy;", "getJetpackWrapperClass", "()Ljava/lang/Class;", "jetpackWrapperClass", "Landroid/view/Window;", "Lcurtains/internal/WindowListeners;", "getListeners", "(Landroid/view/Window;)Lcurtains/internal/WindowListeners;", "listeners", "Ljava/util/WeakHashMap;", "Ljava/lang/ref/WeakReference;", "Lcurtains/internal/WindowCallbackWrapper;", "callbackCache", "Ljava/util/WeakHashMap;", "listenersLock", "Ljava/lang/Object;", "curtains_release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        /* JADX INFO: Access modifiers changed from: private */
        public final Class<? extends Object> getJetpackWrapperClass() {
            return (Class) WindowCallbackWrapper.jetpackWrapperClass$delegate.getValue();
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WindowListeners getListeners(Window listeners) {
            WindowListeners windowListeners;
            Intrinsics.checkNotNullParameter(listeners, "$this$listeners");
            synchronized (WindowCallbackWrapper.listenersLock) {
                try {
                    WeakReference weakReference = (WeakReference) WindowCallbackWrapper.callbackCache.get(listeners);
                    WindowCallbackWrapper windowCallbackWrapper = weakReference != null ? (WindowCallbackWrapper) weakReference.get() : null;
                    if (windowCallbackWrapper != null) {
                        return windowCallbackWrapper.listeners;
                    }
                    Window.Callback callback = listeners.getCallback();
                    if (callback == null) {
                        windowListeners = new WindowListeners();
                    } else {
                        WindowCallbackWrapper windowCallbackWrapper2 = new WindowCallbackWrapper(callback);
                        listeners.setCallback(windowCallbackWrapper2);
                        WindowCallbackWrapper.callbackCache.put(listeners, new WeakReference(windowCallbackWrapper2));
                        windowListeners = windowCallbackWrapper2.listeners;
                    }
                    return windowListeners;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        jetpackWrapperClass$delegate = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<Class<? extends Object>>() { // from class: curtains.internal.WindowCallbackWrapper$Companion$jetpackWrapperClass$2
            /* JADX WARN: Can't rename method to resolve collision */
            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Try blocks wrapping queue limit reached! Please report as an issue!
                	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectExcHandlers(BlockExceptionHandler.java:96)
                	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:62)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:422)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:57)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            @Override // kotlin.jvm.functions.Function0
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
                throw new UnsupportedOperationException("Method not decompiled: curtains.internal.WindowCallbackWrapper$Companion$jetpackWrapperClass$2.invoke():java.lang.Class");
            }
        });
        jetpackWrappedField$delegate = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<Field>() { // from class: curtains.internal.WindowCallbackWrapper$Companion$jetpackWrappedField$2
            @Override // kotlin.jvm.functions.Function0
            public final Field invoke() {
                Class jetpackWrapperClass = WindowCallbackWrapper.INSTANCE.getJetpackWrapperClass();
                if (jetpackWrapperClass == null) {
                    return null;
                }
                try {
                    Field declaredField = jetpackWrapperClass.getDeclaredField("mWrapped");
                    declaredField.setAccessible(true);
                    return declaredField;
                } catch (Throwable unused) {
                    return null;
                }
            }
        });
        callbackCache = new WeakHashMap<>();
        listenersLock = new Object();
    }
}
