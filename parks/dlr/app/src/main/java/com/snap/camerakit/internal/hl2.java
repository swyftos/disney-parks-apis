package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hl2 implements ha {
    public final /* synthetic */ ArrayList a;

    public hl2(qv2 qv2Var, ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // com.snap.camerakit.internal.ha
    public final boolean a(y95 y95Var) {
        Boolean boolValueOf;
        vc0.j(y95Var, "key");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            boolValueOf = Boolean.valueOf(((ha) it.next()).a(y95Var));
            if (!boolValueOf.equals(y95Var.b().b)) {
                return boolValueOf.booleanValue();
            }
        }
        Object obj = y95Var.b().b;
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }
        boolValueOf = (Boolean) obj;
        return boolValueOf.booleanValue();
    }

    @Override // com.snap.camerakit.internal.ha
    public final String b(y95 y95Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            String strB = ((ha) it.next()).b(y95Var);
            if (!vc0.f(strB, y95Var.b().b)) {
                return strB;
            }
        }
        Object obj = y95Var.b().b;
        if (obj != null) {
            return (String) obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    @Override // com.snap.camerakit.internal.ha
    public final float c(j12 j12Var) {
        Float fValueOf;
        vc0.j(j12Var, "key");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            fValueOf = Float.valueOf(((ha) it.next()).c(j12Var));
            if (!fValueOf.equals(j12Var.b.b)) {
                return fValueOf.floatValue();
            }
        }
        Object obj = j12Var.b.b;
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }
        fValueOf = (Float) obj;
        return fValueOf.floatValue();
    }

    @Override // com.snap.camerakit.internal.ha
    public final int d(j12 j12Var) {
        Integer numValueOf;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            numValueOf = Integer.valueOf(((ha) it.next()).d(j12Var));
            if (!numValueOf.equals(j12Var.b.b)) {
                return numValueOf.intValue();
            }
        }
        Object obj = j12Var.b.b;
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
        numValueOf = (Integer) obj;
        return numValueOf.intValue();
    }

    @Override // com.snap.camerakit.internal.ha
    public final byte[] e(j12 j12Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            byte[] bArrE = ((ha) it.next()).e(j12Var);
            if (!vc0.f(bArrE, j12Var.b.b)) {
                return bArrE;
            }
        }
        Object obj = j12Var.b.b;
        if (obj != null) {
            return (byte[]) obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.ByteArray");
    }

    @Override // com.snap.camerakit.internal.ha
    public final long f(j12 j12Var) {
        Long lValueOf;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            lValueOf = Long.valueOf(((ha) it.next()).f(j12Var));
            if (!lValueOf.equals(j12Var.b.b)) {
                return lValueOf.longValue();
            }
        }
        Object obj = j12Var.b.b;
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
        }
        lValueOf = (Long) obj;
        return lValueOf.longValue();
    }
}
