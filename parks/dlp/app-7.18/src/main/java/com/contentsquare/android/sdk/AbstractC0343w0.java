package com.contentsquare.android.sdk;

import ch.qos.logback.core.CoreConstants;
import com.contentsquare.android.core.communication.compose.ComposeScroller;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public abstract class AbstractC0343w0 extends AbstractC0141b6 {

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.w0$a */
    public static final class a extends AbstractC0343w0 {

        @NotNull
        public final ComposeScroller a;

        public a(@NotNull ComposeScroller composeScroller) {
            Intrinsics.checkNotNullParameter(composeScroller, "scroller");
            this.a = composeScroller;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.a, ((a) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            return "LongVertical(scroller=" + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
    }
}
