package com.contentsquare.android.sdk;

import androidx.annotation.DrawableRes;
import ch.qos.logback.core.CoreConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.d4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public abstract class AbstractC0159d4 {

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.d4$a */
    public static final class a extends AbstractC0159d4 {

        @NotNull
        public static final a a = new a();
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.d4$b */
    public static final class b extends AbstractC0159d4 {
        public final int a;

        public b(@DrawableRes int i) {
            this.a = i;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && this.a == ((b) obj).a;
        }

        public final int hashCode() {
            return Integer.hashCode(this.a);
        }

        @NotNull
        public final String toString() {
            return "Icon(iconRes=" + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.d4$c */
    public static final class c extends AbstractC0159d4 {
        public final int a;

        public c(int i) {
            this.a = i;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && this.a == ((c) obj).a;
        }

        public final int hashCode() {
            return Integer.hashCode(this.a);
        }

        @NotNull
        public final String toString() {
            return "Linear(progress=" + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
    }
}
