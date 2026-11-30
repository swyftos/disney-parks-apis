package com.newrelic.com.google.gson;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends k {
    private final Object a;

    public q(Boolean bool) {
        this.a = di0.a.b(bool);
    }

    private static boolean u(q qVar) {
        Object obj = qVar.a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    @Override // com.newrelic.com.google.gson.k
    public boolean a() {
        return t() ? ((Boolean) this.a).booleanValue() : Boolean.parseBoolean(j());
    }

    @Override // com.newrelic.com.google.gson.k
    public int d() {
        return v() ? s().intValue() : Integer.parseInt(j());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass()) {
            return false;
        }
        q qVar = (q) obj;
        if (this.a == null) {
            return qVar.a == null;
        }
        if (u(this) && u(qVar)) {
            return s().longValue() == qVar.s().longValue();
        }
        Object obj2 = this.a;
        if (!(obj2 instanceof Number) || !(qVar.a instanceof Number)) {
            return obj2.equals(qVar.a);
        }
        double dDoubleValue = s().doubleValue();
        double dDoubleValue2 = qVar.s().doubleValue();
        return dDoubleValue == dDoubleValue2 || (Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2));
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.a == null) {
            return 31;
        }
        if (u(this)) {
            jDoubleToLongBits = s().longValue();
        } else {
            Object obj = this.a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(s().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    @Override // com.newrelic.com.google.gson.k
    public long i() {
        return v() ? s().longValue() : Long.parseLong(j());
    }

    @Override // com.newrelic.com.google.gson.k
    public String j() {
        if (v()) {
            return s().toString();
        }
        return t() ? ((Boolean) this.a).toString() : (String) this.a;
    }

    public double q() {
        return v() ? s().doubleValue() : Double.parseDouble(j());
    }

    public float r() {
        return v() ? s().floatValue() : Float.parseFloat(j());
    }

    public Number s() {
        Object obj = this.a;
        return obj instanceof String ? new di0.g((String) obj) : (Number) obj;
    }

    public boolean t() {
        return this.a instanceof Boolean;
    }

    public boolean v() {
        return this.a instanceof Number;
    }

    public boolean w() {
        return this.a instanceof String;
    }

    public q(Number number) {
        this.a = di0.a.b(number);
    }

    public q(String str) {
        this.a = di0.a.b(str);
    }

    public q(Character ch) {
        this.a = ((Character) di0.a.b(ch)).toString();
    }
}
