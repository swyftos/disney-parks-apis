package com.snap.camerakit.internal;

import io.jsonwebtoken.JwtParser;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uh implements r9 {
    public final r9 a;
    public final int b;

    public uh(r9 r9Var, int i) {
        this.a = r9Var;
        this.b = i;
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i + JwtParser.SEPARATOR_CHAR).toString());
    }

    @Override // com.snap.camerakit.internal.r9
    public final Iterator iterator() {
        return new r7(this);
    }
}
