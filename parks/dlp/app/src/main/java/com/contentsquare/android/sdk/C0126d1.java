package com.contentsquare.android.sdk;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.d1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0126d1 {

    @Nullable
    public final AbstractC0301u7 a;

    @Nullable
    public final AbstractC0301u7 b;

    @Nullable
    public final AbstractC0129d4 c;

    @Nullable
    public final C0205l0 d;

    @Nullable
    public final C0205l0 e;

    public C0126d1() {
        this(null, null, null, null, null, 31);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0126d1)) {
            return false;
        }
        C0126d1 c0126d1 = (C0126d1) obj;
        return Intrinsics.areEqual(this.a, c0126d1.a) && Intrinsics.areEqual(this.b, c0126d1.b) && Intrinsics.areEqual(this.c, c0126d1.c) && Intrinsics.areEqual(this.d, c0126d1.d) && Intrinsics.areEqual(this.e, c0126d1.e);
    }

    public final int hashCode() {
        AbstractC0301u7 abstractC0301u7 = this.a;
        int iHashCode = (abstractC0301u7 == null ? 0 : abstractC0301u7.hashCode()) * 31;
        AbstractC0301u7 abstractC0301u8 = this.b;
        int iHashCode2 = (iHashCode + (abstractC0301u8 == null ? 0 : abstractC0301u8.hashCode())) * 31;
        AbstractC0129d4 abstractC0129d4 = this.c;
        int iHashCode3 = (iHashCode2 + (abstractC0129d4 == null ? 0 : abstractC0129d4.hashCode())) * 31;
        C0205l0 c0205l0 = this.d;
        int iHashCode4 = (iHashCode3 + (c0205l0 == null ? 0 : c0205l0.hashCode())) * 31;
        C0205l0 c0205l1 = this.e;
        return iHashCode4 + (c0205l1 != null ? c0205l1.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "DialogState(titleText=" + this.a + ", summaryText=" + this.b + ", progressType=" + this.c + ", primaryButton=" + this.d + ", secondaryButton=" + this.e + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public C0126d1(AbstractC0301u7.a aVar, AbstractC0301u7 abstractC0301u7, AbstractC0129d4 abstractC0129d4, C0205l0 c0205l0, C0205l0 c0205l1, int i) {
        aVar = (i & 1) != 0 ? null : aVar;
        abstractC0301u7 = (i & 2) != 0 ? null : abstractC0301u7;
        abstractC0129d4 = (i & 4) != 0 ? null : abstractC0129d4;
        c0205l0 = (i & 8) != 0 ? null : c0205l0;
        c0205l1 = (i & 16) != 0 ? null : c0205l1;
        this.a = aVar;
        this.b = abstractC0301u7;
        this.c = abstractC0129d4;
        this.d = c0205l0;
        this.e = c0205l1;
    }
}
