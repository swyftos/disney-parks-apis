package com.contentsquare.android.sdk;

import ch.qos.logback.core.CoreConstants;
import com.contentsquare.android.core.communication.compose.ComposeScroller;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public abstract class AbstractC0313w0 extends AbstractC0111b6 {

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.w0$a */
    public static final class a extends AbstractC0313w0 {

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
