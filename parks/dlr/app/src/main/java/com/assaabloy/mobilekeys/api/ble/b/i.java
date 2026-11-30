package com.assaabloy.mobilekeys.api.ble.b;

import android.content.Intent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface i {

    public static final class e {
        private static int b = 1;
        private static int e;

        public static /* synthetic */ void e(i iVar, String str) {
            e = (b + 15) % 128;
            iVar.e(str, null);
            int i = b + 59;
            e = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    void d(@NotNull String str, @NotNull Intent intent);

    void e(@NotNull String str);

    void e(@NotNull String str, @Nullable Intent intent);
}
