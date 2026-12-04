package com.contentsquare.android.sdk;

import android.view.View;
import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.i2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public interface InterfaceC0177i2 {

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.i2$a */
    public static final class a {

        @NotNull
        public final x8<View> a;
        public final int b;
        public final int c;

        public a(@NotNull x8<View> x8Var, int i, int i2) {
            Intrinsics.checkNotNullParameter(x8Var, "capturedTargetsList");
            this.a = x8Var;
            this.b = i;
            this.c = i2;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.a, aVar.a) && this.b == aVar.b && this.c == aVar.c;
        }

        public final int hashCode() {
            return Integer.hashCode(this.c) + ((Integer.hashCode(this.b) + (this.a.hashCode() * 31)) * 31);
        }

        @NotNull
        public final String toString() {
            return "Request(capturedTargetsList=" + this.a + ", touchX=" + this.b + ", touchY=" + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
    }

    @Nullable
    C0167h2 a(@NotNull a aVar);
}
