package p165m6;

import java.math.BigInteger;
import p190o6.a;
import p190o6.f;

/* JADX INFO: compiled from: JsonPrimitive.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class o extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f47882a;

    public o(Boolean bool) {
        this.f47882a = a.b(bool);
    }

    private static boolean B(o oVar) {
        Object obj = oVar.f47882a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public boolean C() {
        return this.f47882a instanceof Number;
    }

    public boolean D() {
        return this.f47882a instanceof String;
    }

    @Override // p165m6.k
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
        if (this.f47882a == null) {
            return oVar.f47882a == null;
        }
        if (B(this) && B(oVar)) {
            return x().longValue() == oVar.x().longValue();
        }
        Object obj2 = this.f47882a;
        if (!(obj2 instanceof Number) || !(oVar.f47882a instanceof Number)) {
            return obj2.equals(oVar.f47882a);
        }
        double dDoubleValue = x().doubleValue();
        double dDoubleValue2 = oVar.x().doubleValue();
        return dDoubleValue == dDoubleValue2 || (Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2));
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.f47882a == null) {
            return 31;
        }
        if (B(this)) {
            jDoubleToLongBits = x().longValue();
        } else {
            Object obj = this.f47882a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(x().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    @Override // p165m6.k
    public String j() {
        if (C()) {
            return x().toString();
        }
        return y() ? ((Boolean) this.f47882a).toString() : (String) this.f47882a;
    }

    public boolean u() {
        return y() ? ((Boolean) this.f47882a).booleanValue() : Boolean.parseBoolean(j());
    }

    public double v() {
        return C() ? x().doubleValue() : Double.parseDouble(j());
    }

    public long w() {
        return C() ? x().longValue() : Long.parseLong(j());
    }

    public Number x() {
        Object obj = this.f47882a;
        return obj instanceof String ? new f((String) obj) : (Number) obj;
    }

    public boolean y() {
        return this.f47882a instanceof Boolean;
    }

    public o(Number number) {
        this.f47882a = a.b(number);
    }

    public o(String str) {
        this.f47882a = a.b(str);
    }

    @Override // p165m6.k
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public o a() {
        return this;
    }
}
