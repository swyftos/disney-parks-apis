package com.onetrust.otpublishers.headless.Internal.authenticatedconsent;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class a {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;

    public a(String str, String str2, String str3, String str4, long j) {
        Intrinsics.checkNotNullParameter(str, "otConsentStr");
        Intrinsics.checkNotNullParameter(str2, "iabTcString");
        Intrinsics.checkNotNullParameter(str3, "gppString");
        Intrinsics.checkNotNullParameter(str4, "gacString");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.a, aVar.a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d) && this.e == aVar.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AuthenticatedConsentFlowStatusData(otConsentStr=" + this.a + ", iabTcString=" + this.b + ", gppString=" + this.c + ", gacString=" + this.d + ", timeStamp=" + this.e + ")";
    }
}
