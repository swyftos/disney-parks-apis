package y3;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    HashMap<Object, HashMap<String, float[]>> f23867a = new HashMap<>();

    public float a(Object obj, String str, int i6) {
        HashMap<String, float[]> map;
        float[] fArr;
        if (this.f23867a.containsKey(obj) && (map = this.f23867a.get(obj)) != null && map.containsKey(str) && (fArr = map.get(str)) != null && fArr.length > i6) {
            return fArr[i6];
        }
        return Float.NaN;
    }

    public void b(Object obj, String str, int i6, float f6) {
        if (!this.f23867a.containsKey(obj)) {
            HashMap<String, float[]> map = new HashMap<>();
            float[] fArr = new float[i6 + 1];
            fArr[i6] = f6;
            map.put(str, fArr);
            this.f23867a.put(obj, map);
            return;
        }
        HashMap<String, float[]> map2 = this.f23867a.get(obj);
        if (map2 == null) {
            map2 = new HashMap<>();
        }
        if (!map2.containsKey(str)) {
            float[] fArr2 = new float[i6 + 1];
            fArr2[i6] = f6;
            map2.put(str, fArr2);
            this.f23867a.put(obj, map2);
            return;
        }
        float[] fArrCopyOf = map2.get(str);
        if (fArrCopyOf == null) {
            fArrCopyOf = new float[0];
        }
        if (fArrCopyOf.length <= i6) {
            fArrCopyOf = Arrays.copyOf(fArrCopyOf, i6 + 1);
        }
        fArrCopyOf[i6] = f6;
        map2.put(str, fArrCopyOf);
    }
}
