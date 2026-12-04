package com.contentsquare.android.sdk;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.c4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public abstract class AbstractC0119c4 {

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.c4$a */
    public static final class a extends AbstractC0119c4 {

        @NotNull
        public static final a a = new a();
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.c4$b */
    public static final class b extends AbstractC0119c4 {

        @NotNull
        public final List<G2> a;

        public b(@NotNull List<G2> list) {
            Intrinsics.checkNotNullParameter(list, "children");
            this.a = list;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.a, ((b) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            return "ScreenGraphNodes(children=" + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
    }
}
