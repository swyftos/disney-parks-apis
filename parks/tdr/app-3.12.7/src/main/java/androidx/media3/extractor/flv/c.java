package androidx.media3.extractor.flv;

import M0.v;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p042d1.C3278m;

/* JADX INFO: compiled from: ScriptTagPayloadReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class c extends TagPayloadReader {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f20877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f20878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long[] f20879d;

    public c() {
        super(new C3278m());
        this.f20877b = -9223372036854775807L;
        this.f20878c = new long[0];
        this.f20879d = new long[0];
    }

    private static Boolean g(v vVar) {
        return Boolean.valueOf(vVar.H() == 1);
    }

    private static Object h(v vVar, int i10) {
        if (i10 == 0) {
            return j(vVar);
        }
        if (i10 == 1) {
            return g(vVar);
        }
        if (i10 == 2) {
            return n(vVar);
        }
        if (i10 == 3) {
            return l(vVar);
        }
        if (i10 == 8) {
            return k(vVar);
        }
        if (i10 == 10) {
            return m(vVar);
        }
        if (i10 != 11) {
            return null;
        }
        return i(vVar);
    }

    private static Date i(v vVar) {
        Date date = new Date((long) j(vVar).doubleValue());
        vVar.V(2);
        return date;
    }

    private static Double j(v vVar) {
        return Double.valueOf(Double.longBitsToDouble(vVar.A()));
    }

    private static HashMap<String, Object> k(v vVar) {
        int iL = vVar.L();
        HashMap<String, Object> map = new HashMap<>(iL);
        for (int i10 = 0; i10 < iL; i10++) {
            String strN = n(vVar);
            Object objH = h(vVar, o(vVar));
            if (objH != null) {
                map.put(strN, objH);
            }
        }
        return map;
    }

    private static HashMap<String, Object> l(v vVar) {
        HashMap<String, Object> map = new HashMap<>();
        while (true) {
            String strN = n(vVar);
            int iO = o(vVar);
            if (iO == 9) {
                return map;
            }
            Object objH = h(vVar, iO);
            if (objH != null) {
                map.put(strN, objH);
            }
        }
    }

    private static ArrayList<Object> m(v vVar) {
        int iL = vVar.L();
        ArrayList<Object> arrayList = new ArrayList<>(iL);
        for (int i10 = 0; i10 < iL; i10++) {
            Object objH = h(vVar, o(vVar));
            if (objH != null) {
                arrayList.add(objH);
            }
        }
        return arrayList;
    }

    private static String n(v vVar) {
        int iN = vVar.N();
        int iF = vVar.f();
        vVar.V(iN);
        return new String(vVar.e(), iF, iN);
    }

    private static int o(v vVar) {
        return vVar.H();
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected boolean b(v vVar) {
        return true;
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected boolean c(v vVar, long j10) {
        if (o(vVar) != 2 || !"onMetaData".equals(n(vVar)) || vVar.a() == 0 || o(vVar) != 8) {
            return false;
        }
        HashMap<String, Object> mapK = k(vVar);
        Object obj = mapK.get("duration");
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.f20877b = (long) (dDoubleValue * 1000000.0d);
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
                this.f20878c = new long[size];
                this.f20879d = new long[size];
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj5 = list.get(i10);
                    Object obj6 = list2.get(i10);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f20878c = new long[0];
                        this.f20879d = new long[0];
                        break;
                    }
                    this.f20878c[i10] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f20879d[i10] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    public long d() {
        return this.f20877b;
    }

    public long[] e() {
        return this.f20879d;
    }

    public long[] f() {
        return this.f20878c;
    }
}
