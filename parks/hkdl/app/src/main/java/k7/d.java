package k7;

import e7.o;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class d extends e {
    private long b;
    private long[] c;
    private long[] d;

    public d() {
        super(new o());
        this.b = -9223372036854775807L;
        this.c = new long[0];
        this.d = new long[0];
    }

    private static Boolean g(e0 e0Var) {
        return Boolean.valueOf(e0Var.Q() == 1);
    }

    private static Object h(e0 e0Var, int i) {
        if (i == 0) {
            return j(e0Var);
        }
        if (i == 1) {
            return g(e0Var);
        }
        if (i == 2) {
            return n(e0Var);
        }
        if (i == 3) {
            return l(e0Var);
        }
        if (i == 8) {
            return k(e0Var);
        }
        if (i == 10) {
            return m(e0Var);
        }
        if (i != 11) {
            return null;
        }
        return i(e0Var);
    }

    private static Date i(e0 e0Var) {
        Date date = new Date((long) j(e0Var).doubleValue());
        e0Var.g0(2);
        return date;
    }

    private static Double j(e0 e0Var) {
        return Double.valueOf(Double.longBitsToDouble(e0Var.J()));
    }

    private static HashMap<String, Object> k(e0 e0Var) {
        int iU = e0Var.U();
        HashMap<String, Object> map = new HashMap<>(iU);
        for (int i = 0; i < iU; i++) {
            String strN = n(e0Var);
            Object objH = h(e0Var, o(e0Var));
            if (objH != null) {
                map.put(strN, objH);
            }
        }
        return map;
    }

    private static HashMap<String, Object> l(e0 e0Var) {
        HashMap<String, Object> map = new HashMap<>();
        while (true) {
            String strN = n(e0Var);
            int iO = o(e0Var);
            if (iO == 9) {
                return map;
            }
            Object objH = h(e0Var, iO);
            if (objH != null) {
                map.put(strN, objH);
            }
        }
    }

    private static ArrayList<Object> m(e0 e0Var) {
        int iU = e0Var.U();
        ArrayList<Object> arrayList = new ArrayList<>(iU);
        for (int i = 0; i < iU; i++) {
            Object objH = h(e0Var, o(e0Var));
            if (objH != null) {
                arrayList.add(objH);
            }
        }
        return arrayList;
    }

    private static String n(e0 e0Var) {
        int iY = e0Var.Y();
        int iG = e0Var.g();
        e0Var.g0(iY);
        return new String(e0Var.f(), iG, iY);
    }

    private static int o(e0 e0Var) {
        return e0Var.Q();
    }

    @Override // k7.e
    protected boolean b(e0 e0Var) {
        return true;
    }

    @Override // k7.e
    protected boolean c(e0 e0Var, long j) {
        if (o(e0Var) != 2 || !"onMetaData".equals(n(e0Var)) || e0Var.a() == 0 || o(e0Var) != 8) {
            return false;
        }
        HashMap<String, Object> mapK = k(e0Var);
        Object obj = mapK.get("duration");
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.b = (long) (dDoubleValue * 1000000.0d);
            }
        }
        Object obj2 = mapK.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.c = new long[size];
                this.d = new long[size];
                for (int i = 0; i < size; i++) {
                    Object obj5 = list.get(i);
                    Object obj6 = list2.get(i);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.c = new long[0];
                        this.d = new long[0];
                        break;
                    }
                    this.c[i] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.d[i] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    public long d() {
        return this.b;
    }

    public long[] e() {
        return this.d;
    }

    public long[] f() {
        return this.c;
    }
}
