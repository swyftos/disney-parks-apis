package com.contentsquare.android.sdk;

import android.os.IBinder;
import com.contentsquare.android.core.features.logging.Logger;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.g2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0187g2 {

    @NotNull
    public final Logger a = new Logger("GestureStorage");

    @Nullable
    public a b;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.g2$a */
    public static final class a {
        public final int a;
        public final int b;

        @NotNull
        public final WeakReference<IBinder> c;

        public a(@NotNull IBinder iBinder, int i, int i2) {
            Intrinsics.checkNotNullParameter(iBinder, "windowToken");
            this.a = i;
            this.b = i2;
            this.c = new WeakReference<>(iBinder);
        }
    }
}
