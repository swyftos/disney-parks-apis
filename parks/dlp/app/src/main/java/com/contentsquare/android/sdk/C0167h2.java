package com.contentsquare.android.sdk;

import android.view.View;
import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.h2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0167h2 {

    @NotNull
    public static final a d = new a();

    @NotNull
    public final View a;

    @NotNull
    public final b b;
    public final boolean c;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.h2$a */
    public static final class a implements b {
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.h2$b */
    public interface b {
    }

    public C0167h2(@NotNull View view, @NotNull b bVar, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(bVar, "payload");
        this.a = view;
        this.b = bVar;
        this.c = z;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0167h2)) {
            return false;
        }
        C0167h2 c0167h2 = (C0167h2) obj;
        return Intrinsics.areEqual(this.a, c0167h2.a) && Intrinsics.areEqual(this.b, c0167h2.b) && this.c == c0167h2.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        boolean z = this.c;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return iHashCode + r2;
    }

    @NotNull
    public final String toString() {
        return "GestureTarget(view=" + this.a + ", payload=" + this.b + ", isUnresponsive=" + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
