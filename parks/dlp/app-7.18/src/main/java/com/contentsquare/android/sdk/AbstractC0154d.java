package com.contentsquare.android.sdk;

import android.view.View;
import com.contentsquare.android.core.utils.Debouncer;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public abstract class AbstractC0154d<V extends View> implements InterfaceC0299r5 {

    @NotNull
    public final Debouncer a;
    public int b;
    public int c;
    public long d;

    @NotNull
    public final WeakReference<V> e;

    @Nullable
    public Function3<? super Integer, ? super Integer, ? super Long, Unit> f;

    public AbstractC0154d(@NotNull V v, @NotNull Debouncer debouncer) {
        Intrinsics.checkNotNullParameter(v, "view");
        Intrinsics.checkNotNullParameter(debouncer, "debouncer");
        this.a = debouncer;
        this.e = new WeakReference<>(v);
    }

    public abstract int a();

    @Nullable
    public final <T> T a(@NotNull Function1<? super V, ? extends T> function1) {
        Intrinsics.checkNotNullParameter(function1, "body");
        V v = this.e.get();
        if (v != null) {
            return (T) function1.invoke(v);
        }
        return null;
    }

    public abstract int b();
}
