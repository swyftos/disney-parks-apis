package p047q6;

import java.math.BigInteger;
import p053s6.a;
import p053s6.f;

/* JADX INFO: compiled from: JsonPrimitive.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class o extends k {
    private final Object a;

    public o(Boolean bool) {
        this.a = a.b(bool);
    }

    private static boolean z(o oVar) {
        Object obj = oVar.a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public boolean C() {
        return this.a instanceof Number;
    }

    public boolean D() {
        return this.a instanceof String;
    }

    @Override // p047q6.k
    public int d() {
        return C() ? x().intValue() : Integer.parseInt(j());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        if (this.a == null) {
            return oVar.a == null;
        }
        if (z(this) && z(oVar)) {
            return x().longValue() == oVar.x().longValue();
        }
        Object obj2 = this.a;
        if (!(obj2 instanceof Number) || !(oVar.a instanceof Number)) {
            return obj2.equals(oVar.a);
        }
        double dDoubleValue = x().doubleValue();
        double dDoubleValue2 = oVar.x().doubleValue();
        return dDoubleValue == dDoubleValue2 || (Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2));
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.a == null) {
            return 31;
        }
        if (z(this)) {
            jDoubleToLongBits = x().longValue();
        } else {
            Object obj = this.a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(x().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    @Override // p047q6.k
    public String j() {
        if (C()) {
            return x().toString();
        }
        return y() ? ((Boolean) this.a).toString() : (String) this.a;
    }

    public boolean u() {
        return y() ? ((Boolean) this.a).booleanValue() : Boolean.parseBoolean(j());
    }

    public double v() {
        return C() ? x().doubleValue() : Double.parseDouble(j());
    }

    public long w() {
        return C() ? x().longValue() : Long.parseLong(j());
    }

    public Number x() {
        Object obj = this.a;
        return obj instanceof String ? new f((String) obj) : (Number) obj;
    }

    public boolean y() {
        return this.a instanceof Boolean;
    }

    public o(Number number) {
        this.a = a.b(number);
    }

    public o(String str) {
        this.a = a.b(str);
    }

    @Override // p047q6.k
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public o a() {
        return this;
    }
}
