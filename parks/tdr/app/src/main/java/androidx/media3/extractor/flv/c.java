package androidx.media3.extractor.flv;

import N0.v;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p023e1.C1158m;

/* JADX INFO: compiled from: ScriptTagPayloadReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class c extends TagPayloadReader {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f11525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f11526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long[] f11527d;

    public c() {
        super(new C1158m());
        this.f11525b = -9223372036854775807L;
        this.f11526c = new long[0];
        this.f11527d = new long[0];
    }

    private static Boolean g(v vVar) {
        return Boolean.valueOf(vVar.H() == 1);
    }

    private static Object h(v vVar, int i5) {
        if (i5 == 0) {
            return j(vVar);
        }
        if (i5 == 1) {
            return g(vVar);
        }
        if (i5 == 2) {
            return n(vVar);
        }
        if (i5 == 3) {
            return l(vVar);
        }
        if (i5 == 8) {
            return k(vVar);
        }
        if (i5 == 10) {
            return m(vVar);
        }
        if (i5 != 11) {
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
        for (int i5 = 0; i5 < iL; i5++) {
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
        for (int i5 = 0; i5 < iL; i5++) {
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
    protected boolean c(v vVar, long j5) {
        if (o(vVar) != 2 || !"onMetaData".equals(n(vVar)) || vVar.a() == 0 || o(vVar) != 8) {
            return false;
        }
        HashMap<String, Object> mapK = k(vVar);
        Object obj = mapK.get("duration");
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.f11525b = (long) (dDoubleValue * 1000000.0d);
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
                this.f11526c = new long[size];
                this.f11527d = new long[size];
                for (int i5 = 0; i5 < size; i5++) {
                    Object obj5 = list.get(i5);
                    Object obj6 = list2.get(i5);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f11526c = new long[0];
                        this.f11527d = new long[0];
                        break;
                    }
                    this.f11526c[i5] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f11527d[i5] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    public long d() {
        return this.f11525b;
    }

    public long[] e() {
        return this.f11527d;
    }

    public long[] f() {
        return this.f11526c;
    }
}
