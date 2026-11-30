package org.apache.tika.mime;

import java.util.Arrays;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
class AndClause implements Clause {
    private final Clause[] clauses;

    AndClause(Clause... clauseArr) {
        this.clauses = clauseArr;
    }

    @Override // org.apache.tika.mime.Clause
    public boolean eval(byte[] bArr) {
        for (Clause clause : this.clauses) {
            if (!clause.eval(bArr)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.apache.tika.mime.Clause
    public int size() {
        int size = 0;
        for (Clause clause : this.clauses) {
            size += clause.size();
        }
        return size;
    }

    public String toString() {
        return "and" + Arrays.toString(this.clauses);
    }
}
