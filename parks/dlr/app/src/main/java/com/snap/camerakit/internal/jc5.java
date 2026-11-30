package com.snap.camerakit.internal;

import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jc5 implements tk0 {
    @Override // com.snap.camerakit.internal.tk0
    public final va0 a(rk4 rk4Var, np5 np5Var) {
        if (np5Var.a != Timestamp.class) {
            return null;
        }
        rk4Var.getClass();
        return new im5(rk4Var.a(new np5(Date.class)));
    }
}
