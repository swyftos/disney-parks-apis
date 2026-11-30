package i30;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import vd0.s;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class b {
    protected vd0.q mResult;
    private final int mScaleFactor = 2;
    protected l sourceData;

    public b(vd0.q qVar, l lVar) {
        this.mResult = qVar;
        this.sourceData = lVar;
    }

    public static List<s> e(List<s> list, l lVar) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<s> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(lVar.f(it.next()));
        }
        return arrayList;
    }

    public vd0.a a() {
        return this.mResult.b();
    }

    public Bitmap b() {
        return this.sourceData.b(null, 2);
    }

    public byte[] c() {
        return this.mResult.c();
    }

    public Map<vd0.r, Object> d() {
        return this.mResult.d();
    }

    public String toString() {
        return this.mResult.f();
    }
}
