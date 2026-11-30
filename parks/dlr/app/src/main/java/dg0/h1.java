package dg0;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class h1 {
    public final m a;
    public final m b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public h1(String str) {
        this.a = null;
        this.b = null;
        this.c = false;
        this.d = true;
        this.e = true;
        if (str == null || str.length() == 0) {
            throw new NullPointerException("Interval expression cannot be null nor empty!");
        }
        String strTrim = str.trim();
        if (ComposeSessionReplayConstants.Masking.MASK_CHARACTER.equals(strTrim)) {
            this.c = true;
            return;
        }
        if (strTrim.charAt(0) == '[') {
            this.d = true;
        } else {
            if (strTrim.charAt(0) != '<') {
                throw new IllegalArgumentException("Invalid version interval: ".concat(strTrim));
            }
            this.d = false;
        }
        int length = strTrim.length() - 1;
        if (strTrim.charAt(length) == ']') {
            this.e = true;
        } else {
            if (strTrim.charAt(length) != '>') {
                throw new IllegalArgumentException("Invalid version interval: ".concat(strTrim));
            }
            this.e = false;
        }
        String[] strArrSplit = strTrim.substring(1, length).split(",");
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Invalid version interval: ".concat(strTrim));
        }
        if (!ComposeSessionReplayConstants.Masking.MASK_CHARACTER.equals(strArrSplit[0])) {
            this.a = new m(strArrSplit[0]);
        }
        if (ComposeSessionReplayConstants.Masking.MASK_CHARACTER.equals(strArrSplit[1])) {
            return;
        }
        this.b = new m(strArrSplit[1]);
    }

    public final boolean a(m mVar) {
        if (this.c) {
            return true;
        }
        m mVar2 = this.a;
        if (mVar2 != null && (!this.d ? mVar.a(mVar2) : mVar.b(mVar2))) {
            return false;
        }
        m mVar3 = this.b;
        return mVar3 == null || (!this.e ? !mVar3.a(mVar) : !mVar3.b(mVar));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.c) {
            sb.append('*');
        } else {
            if (this.d) {
                sb.append('[');
            } else {
                sb.append('<');
            }
            m mVar = this.a;
            if (mVar != null) {
                sb.append(mVar.toString());
            } else {
                sb.append('*');
            }
            sb.append(',');
            m mVar2 = this.b;
            if (mVar2 != null) {
                sb.append(mVar2.toString());
            } else {
                sb.append('*');
            }
            if (this.e) {
                sb.append(']');
            } else {
                sb.append('>');
            }
        }
        return sb.toString();
    }
}
