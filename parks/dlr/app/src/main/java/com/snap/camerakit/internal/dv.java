package com.snap.camerakit.internal;

import java.util.Arrays;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dv extends vm1 {
    public bq0 n;
    public nk o;

    @Override // com.snap.camerakit.internal.vm1
    public final long a(t70 t70Var) {
        int i;
        int i2;
        int iP;
        byte[] bArr = t70Var.a;
        int i3 = -1;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i4 = (bArr[2] & UByte.MAX_VALUE) >> 4;
        if (i4 == 6 || i4 == 7) {
            t70Var.l(t70Var.b + 4);
            t70Var.v();
        }
        switch (i4) {
            case 1:
                i3 = n36.BITMOJI_APP_FRIEND_PICKER_OPEN_FIELD_NUMBER;
                break;
            case 2:
            case 3:
            case 4:
            case 5:
                i = i4 - 2;
                i2 = n36.COUNTDOWN_CREATE_COMPLETE_EVENT_SERVER_FIELD_NUMBER;
                i3 = i2 << i;
                break;
            case 6:
                iP = t70Var.p();
                i3 = iP + 1;
                break;
            case 7:
                iP = t70Var.u();
                i3 = iP + 1;
                break;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i = i4 - 8;
                i2 = n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER;
                i3 = i2 << i;
                break;
        }
        t70Var.l(0);
        return i3;
    }

    @Override // com.snap.camerakit.internal.vm1
    public final void c(boolean z) {
        super.c(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }

    @Override // com.snap.camerakit.internal.vm1
    public final boolean d(t70 t70Var, long j, o21 o21Var) {
        byte[] bArr = t70Var.a;
        bq0 bq0Var = this.n;
        if (bq0Var == null) {
            bq0 bq0Var2 = new bq0(bArr, 17);
            this.n = bq0Var2;
            o21Var.a = bq0Var2.c(Arrays.copyOfRange(bArr, 9, t70Var.c), null);
            return true;
        }
        byte b = bArr[0];
        if ((b & ByteCompanionObject.MAX_VALUE) == 3) {
            of0 of0VarA = ja.a(t70Var);
            bq0 bq0Var3 = new bq0(bq0Var.a, bq0Var.b, bq0Var.c, bq0Var.d, bq0Var.e, bq0Var.g, bq0Var.h, bq0Var.j, of0VarA, bq0Var.l);
            this.n = bq0Var3;
            this.o = new nk(bq0Var3, of0VarA);
            return true;
        }
        if (b != -1) {
            return true;
        }
        nk nkVar = this.o;
        if (nkVar != null) {
            nkVar.c = j;
            o21Var.b = nkVar;
        }
        o21Var.a.getClass();
        return false;
    }
}
