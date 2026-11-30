package rk0;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.venuenext.vncoredata.utils.Utils;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR!\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lrk0/f;", Utils.Str.EMPTY_STRING, "<init>", "()V", "Landroid/view/View;", "maybeDecorView", Utils.Str.EMPTY_STRING, "b", "(Landroid/view/View;)Z", "Landroid/view/Window;", "e", "(Landroid/view/View;)Landroid/view/Window;", "Ljava/lang/Class;", "a", "Lkotlin/Lazy;", "c", "()Ljava/lang/Class;", "decorViewClass", "Ljava/lang/reflect/Field;", "d", "()Ljava/lang/reflect/Field;", "windowField", "curtains_release"}, k = 1, mv = {1, 4, 1})
@SuppressLint({"PrivateApi"})
public final class f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private static final Lazy decorViewClass;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final Lazy windowField;

    @NotNull
    public static final f c = new f();

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ljava/lang/Class;", "f", "()Ljava/lang/Class;"}, k = 3, mv = {1, 4, 1})
    @Instrumented
    static final class a extends Lambda implements Function0<Class<?>> {
        public static final a l = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @Nullable
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Class<?> invoke() {
            int i = Build.VERSION.SDK_INT;
            try {
                return Class.forName("com.android.internal.policy.DecorView");
            } catch (Throwable th) {
                LogInstrumentation.d("WindowSpy", "Unexpected exception loading com.android.internal.policy.DecorView on API " + i, th);
                return null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ljava/lang/reflect/Field;", "f", "()Ljava/lang/reflect/Field;"}, k = 3, mv = {1, 4, 1})
    @Instrumented
    static final class b extends Lambda implements Function0<Field> {
        public static final b l = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @Nullable
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Field invoke() {
            Class clsC = f.c.c();
            if (clsC == null) {
                return null;
            }
            int i = Build.VERSION.SDK_INT;
            try {
                Field declaredField = clsC.getDeclaredField("mWindow");
                declaredField.setAccessible(true);
                return declaredField;
            } catch (NoSuchFieldException e) {
                LogInstrumentation.d("WindowSpy", "Unexpected exception retrieving " + clsC + "#mWindow on API " + i, e);
                return null;
            }
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        decorViewClass = LazyKt.lazy(lazyThreadSafetyMode, (Function0) a.l);
        windowField = LazyKt.lazy(lazyThreadSafetyMode, (Function0) b.l);
    }

    private f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Class<?> c() {
        return (Class) decorViewClass.getValue();
    }

    private final Field d() {
        return (Field) windowField.getValue();
    }

    public final boolean b(@NotNull View maybeDecorView) {
        Intrinsics.checkNotNullParameter(maybeDecorView, "maybeDecorView");
        Class<?> clsC = c();
        if (clsC != null) {
            return clsC.isInstance(maybeDecorView);
        }
        return false;
    }

    @Nullable
    public final Window e(@NotNull View maybeDecorView) throws IllegalAccessException {
        Field fieldD;
        Intrinsics.checkNotNullParameter(maybeDecorView, "maybeDecorView");
        Class<?> clsC = c();
        if (clsC == null || !clsC.isInstance(maybeDecorView) || (fieldD = c.d()) == null) {
            return null;
        }
        Object obj = fieldD.get(maybeDecorView);
        if (obj != null) {
            return (Window) obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.Window");
    }
}
