package org.apache.tika.mime;

import com.wdpr.ee.ra.rahybrid.util.Constants;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class Magic implements Clause, Comparable<Magic> {
    private final Clause clause;
    private final int priority;
    private final String string;
    private final MimeType type;

    Magic(MimeType mimeType, int i, Clause clause) {
        this.type = mimeType;
        this.priority = i;
        this.clause = clause;
        this.string = "[" + i + Constants.SEPARATOR + String.valueOf(clause) + "]";
    }

    public boolean equals(Object obj) {
        if (obj instanceof Magic) {
            Magic magic = (Magic) obj;
            if (this.type.equals(magic.type) && this.string.equals(magic.string)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.apache.tika.mime.Clause
    public boolean eval(byte[] bArr) {
        return this.clause.eval(bArr);
    }

    int getPriority() {
        return this.priority;
    }

    MimeType getType() {
        return this.type;
    }

    public int hashCode() {
        return this.string.hashCode() ^ this.type.hashCode();
    }

    @Override // org.apache.tika.mime.Clause
    public int size() {
        return this.clause.size();
    }

    public String toString() {
        return this.string;
    }

    @Override // java.lang.Comparable
    public int compareTo(Magic magic) {
        int iCompareTo2 = magic.priority - this.priority;
        if (iCompareTo2 == 0) {
            iCompareTo2 = magic.size() - size();
        }
        if (iCompareTo2 == 0) {
            iCompareTo2 = magic.type.compareTo(this.type);
        }
        return iCompareTo2 == 0 ? magic.string.compareTo(this.string) : iCompareTo2;
    }
}
