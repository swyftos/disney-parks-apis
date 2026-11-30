package dd;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class b implements f {
    private final a a;

    public enum a {
        DEFAULT,
        CASE_INSENSITIVE
    }

    public b(a aVar) {
        this.a = aVar;
    }

    private boolean c(Object obj, Object obj2) {
        return ((obj instanceof String) && (obj2 instanceof String) && this.a == a.CASE_INSENSITIVE) ? obj.toString().equalsIgnoreCase(obj2.toString()) : obj.equals(obj2);
    }

    private boolean d(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof String)) {
            return false;
        }
        String string = obj.toString();
        String string2 = obj2.toString();
        if (this.a == a.CASE_INSENSITIVE) {
            string = string.toLowerCase();
            string2 = string2.toLowerCase();
        }
        return string.contains(string2);
    }

    private boolean e(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof String)) {
            return false;
        }
        String string = obj.toString();
        String string2 = obj2.toString();
        return string.matches((this.a == a.CASE_INSENSITIVE ? "(?i)" : "") + ".*" + Pattern.quote(string2));
    }

    private boolean f(Object obj) {
        return obj != null;
    }

    private boolean g(Object obj, Object obj2) {
        Double dO = o(obj);
        Double dO2 = o(obj2);
        return (dO == null || dO2 == null || dO.doubleValue() <= dO2.doubleValue()) ? false : true;
    }

    private boolean h(Object obj, Object obj2) {
        Double dO = o(obj);
        Double dO2 = o(obj2);
        return (dO == null || dO2 == null || dO.doubleValue() < dO2.doubleValue()) ? false : true;
    }

    private boolean i(Object obj, Object obj2) {
        Double dO = o(obj);
        Double dO2 = o(obj2);
        return (dO == null || dO2 == null || dO.doubleValue() >= dO2.doubleValue()) ? false : true;
    }

    private boolean j(Object obj, Object obj2) {
        Double dO = o(obj);
        Double dO2 = o(obj2);
        return (dO == null || dO2 == null || dO.doubleValue() > dO2.doubleValue()) ? false : true;
    }

    private boolean k(Object obj, Object obj2) {
        return !d(obj, obj2);
    }

    private boolean l(Object obj, Object obj2) {
        return !c(obj, obj2);
    }

    private boolean m(Object obj) {
        return obj == null;
    }

    private boolean n(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof String)) {
            return false;
        }
        String string = obj.toString();
        String string2 = obj2.toString();
        return string.matches((this.a == a.CASE_INSENSITIVE ? "(?i)" : "") + Pattern.quote(string2) + ".*");
    }

    private Double o(Object obj) {
        try {
            return Double.valueOf(obj.toString());
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // dd.f
    public <A> q a(String str, A a2) {
        boolean zF;
        str.getClass();
        if (str.equals("exists")) {
            zF = f(a2);
        } else {
            if (!str.equals("notExist")) {
                return new q(q.a.MISSING_OPERATOR, String.format("Operator is invalid \"%s\"", str));
            }
            zF = m(a2);
        }
        return zF ? q.d : new q(q.a.CONDITION_FAILED, String.format("Condition not matched for operation \"%s\"", str));
    }

    @Override // dd.f
    public <A, B> q b(A a2, String str, B b) {
        boolean zN;
        str.getClass();
        switch (str) {
            case "startsWith":
                zN = n(a2, b);
                break;
            case "greaterEqual":
                zN = h(a2, b);
                break;
            case "equals":
                zN = c(a2, b);
                break;
            case "contains":
                zN = d(a2, b);
                break;
            case "notContains":
                zN = k(a2, b);
                break;
            case "lessEqual":
                zN = j(a2, b);
                break;
            case "notEquals":
                zN = l(a2, b);
                break;
            case "greaterThan":
                zN = g(a2, b);
                break;
            case "endsWith":
                zN = e(a2, b);
                break;
            case "lessThan":
                zN = i(a2, b);
                break;
            default:
                return new q(q.a.MISSING_OPERATOR, String.format("Operator is invalid \"%s\"", str));
        }
        return zN ? q.d : new q(q.a.CONDITION_FAILED, String.format("Condition not matched for operation \"%s\"", str));
    }
}
