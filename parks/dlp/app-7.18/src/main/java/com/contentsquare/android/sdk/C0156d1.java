package com.contentsquare.android.sdk;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.d1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0156d1 {

    @Nullable
    public final AbstractC0331u7 a;

    @Nullable
    public final AbstractC0331u7 b;

    @Nullable
    public final AbstractC0159d4 c;

    @Nullable
    public final C0235l0 d;

    @Nullable
    public final C0235l0 e;

    public C0156d1() {
        this(null, null, null, null, null, 31);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0156d1)) {
            return false;
        }
        C0156d1 c0156d1 = (C0156d1) obj;
        return Intrinsics.areEqual(this.a, c0156d1.a) && Intrinsics.areEqual(this.b, c0156d1.b) && Intrinsics.areEqual(this.c, c0156d1.c) && Intrinsics.areEqual(this.d, c0156d1.d) && Intrinsics.areEqual(this.e, c0156d1.e);
    }

    public final int hashCode() {
        AbstractC0331u7 abstractC0331u7 = this.a;
        int iHashCode = (abstractC0331u7 == null ? 0 : abstractC0331u7.hashCode()) * 31;
        AbstractC0331u7 abstractC0331u8 = this.b;
        int iHashCode2 = (iHashCode + (abstractC0331u8 == null ? 0 : abstractC0331u8.hashCode())) * 31;
        AbstractC0159d4 abstractC0159d4 = this.c;
        int iHashCode3 = (iHashCode2 + (abstractC0159d4 == null ? 0 : abstractC0159d4.hashCode())) * 31;
        C0235l0 c0235l0 = this.d;
        int iHashCode4 = (iHashCode3 + (c0235l0 == null ? 0 : c0235l0.hashCode())) * 31;
        C0235l0 c0235l1 = this.e;
        return iHashCode4 + (c0235l1 != null ? c0235l1.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "DialogState(titleText=" + this.a + ", summaryText=" + this.b + ", progressType=" + this.c + ", primaryButton=" + this.d + ", secondaryButton=" + this.e + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public C0156d1(AbstractC0331u7.a aVar, AbstractC0331u7 abstractC0331u7, AbstractC0159d4 abstractC0159d4, C0235l0 c0235l0, C0235l0 c0235l1, int i) {
        aVar = (i & 1) != 0 ? null : aVar;
        abstractC0331u7 = (i & 2) != 0 ? null : abstractC0331u7;
        abstractC0159d4 = (i & 4) != 0 ? null : abstractC0159d4;
        c0235l0 = (i & 8) != 0 ? null : c0235l0;
        c0235l1 = (i & 16) != 0 ? null : c0235l1;
        this.a = aVar;
        this.b = abstractC0331u7;
        this.c = abstractC0159d4;
        this.d = c0235l0;
        this.e = c0235l1;
    }
}
