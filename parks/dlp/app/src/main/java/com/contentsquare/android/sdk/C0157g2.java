package com.contentsquare.android.sdk;

import android.os.IBinder;
import com.contentsquare.android.core.features.logging.Logger;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.g2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0157g2 {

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
