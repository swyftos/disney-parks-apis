package com.contentsquare.android.sdk;

import java.lang.ref.WeakReference;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class x8<E> {

    @Nullable
    public a<E> a;

    @Nullable
    public a<E> b;

    public static final class a<T> {

        @NotNull
        public final WeakReference<T> a;

        @Nullable
        public a<T> b;

        @Nullable
        public a<T> c;

        public a(@Nullable T t) {
            this.a = new WeakReference<>(t);
        }
    }
}
