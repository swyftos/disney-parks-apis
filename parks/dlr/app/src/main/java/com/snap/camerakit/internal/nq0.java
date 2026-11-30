package com.snap.camerakit.internal;

import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nq0 extends ec2 implements hc {
    public final /* synthetic */ l01 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nq0(l01 l01Var) {
        super(0);
        this.b = l01Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() throws IllegalAccessException, IOException, InvocationTargetException {
        g7 g7Var;
        String authority = this.b.b.getAuthority();
        if (authority == null || authority.hashCode() != 103772132 || !authority.equals("media")) {
            return ja1.b;
        }
        l01 l01Var = this.b;
        Cursor cursorQuery = l01Var.a.query(l01Var.b, ja1.a, null, null, null);
        try {
            if (cursorQuery != null) {
                cursorQuery.moveToPosition(0);
                g7Var = new g7(cursorQuery.getLong(0), cursorQuery.getLong(1));
            } else {
                g7Var = ja1.b;
            }
            wd0.a(cursorQuery, null);
            return g7Var;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wd0.a(cursorQuery, th);
                throw th2;
            }
        }
    }
}
