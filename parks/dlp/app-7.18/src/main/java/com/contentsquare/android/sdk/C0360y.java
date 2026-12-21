package com.contentsquare.android.sdk;

import ch.qos.logback.core.CoreConstants;
import com.contentsquare.android.core.utils.SystemInstantiable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0360y {

    @NotNull
    public final C0221j6 a;

    @NotNull
    public final SystemInstantiable b;

    @Nullable
    public a c;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.y$a */
    public static final class a {
        public final long a;
        public boolean b = false;

        public a(long j) {
            this.a = j;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b == aVar.b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2, types: [int] */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r2v4 */
        public final int hashCode() {
            int iHashCode = Long.hashCode(this.a) * 31;
            boolean z = this.b;
            ?? r2 = z;
            if (z) {
                r2 = 1;
            }
            return iHashCode + r2;
        }

        @NotNull
        public final String toString() {
            return "AnimationState(startedAt=" + this.a + ", hasTelemetryBeenSent=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
    }

    public C0360y(@NotNull C0221j6 c0221j6, @NotNull SystemInstantiable systemInstantiable) {
        Intrinsics.checkNotNullParameter(c0221j6, "srQuickLink");
        Intrinsics.checkNotNullParameter(systemInstantiable, "systemInstantiable");
        this.a = c0221j6;
        this.b = systemInstantiable;
    }
}
