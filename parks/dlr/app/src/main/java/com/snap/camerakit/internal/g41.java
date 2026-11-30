package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g41 extends c5 {
    public final String a;
    public final nu0 b;
    public final long c;

    public g41(String str, nu0 nu0Var, long j) {
        vc0.j(str, "legalPromptId");
        vc0.j(nu0Var, "legalPromptResult");
        this.a = str;
        this.b = nu0Var;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g41)) {
            return false;
        }
        g41 g41Var = (g41) obj;
        return vc0.f(this.a, g41Var.a) && this.b == g41Var.b && this.c == g41Var.c;
    }

    @Override // com.snap.camerakit.internal.q82
    public final long getTimestamp() {
        return this.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LegalPrompt(legalPromptId=");
        sb.append(this.a);
        sb.append(", legalPromptResult=");
        sb.append(this.b);
        sb.append(", timestamp=");
        return w95.a(sb, this.c, ')');
    }
}
