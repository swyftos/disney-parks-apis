package com.assaabloy.mobilekeys.api.analytics.c.d;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface c {

    public static final class d {
        private static int b = 1;
        private static int c;

        public static /* synthetic */ void b(c cVar) {
            int i = b + 95;
            c = i % 128;
            int i2 = i % 2;
            cVar.e(null);
            if (i2 != 0) {
                throw null;
            }
        }
    }

    void e(@Nullable Function0<Unit> function0);
}
