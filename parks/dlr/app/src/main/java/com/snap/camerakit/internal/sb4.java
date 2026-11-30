package com.snap.camerakit.internal;

import java.io.Serializable;
import java.math.BigInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sb4 extends rb2 {
    public final Serializable a;

    public sb4(Boolean bool) {
        bool.getClass();
        this.a = bool;
    }

    public static boolean d(sb4 sb4Var) {
        Serializable serializable = sb4Var.a;
        if (!(serializable instanceof Number)) {
            return false;
        }
        Number number = (Number) serializable;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public final Number a() {
        Serializable serializable = this.a;
        return serializable instanceof String ? new d32((String) serializable) : (Number) serializable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sb4.class != obj.getClass()) {
            return false;
        }
        sb4 sb4Var = (sb4) obj;
        if (this.a == null) {
            return sb4Var.a == null;
        }
        if (d(this) && d(sb4Var)) {
            return a().longValue() == sb4Var.a().longValue();
        }
        Serializable serializable = this.a;
        if (!(serializable instanceof Number) || !(sb4Var.a instanceof Number)) {
            return serializable.equals(sb4Var.a);
        }
        double dDoubleValue = a().doubleValue();
        double dDoubleValue2 = sb4Var.a().doubleValue();
        return dDoubleValue == dDoubleValue2 || (Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2));
    }

    public final int hashCode() {
        long jDoubleToLongBits;
        if (this.a == null) {
            return 31;
        }
        if (d(this)) {
            jDoubleToLongBits = a().longValue();
        } else {
            Serializable serializable = this.a;
            if (!(serializable instanceof Number)) {
                return serializable.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(a().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    public sb4(Number number) {
        number.getClass();
        this.a = number;
    }

    public sb4(String str) {
        str.getClass();
        this.a = str;
    }
}
