package p144kotlin.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: SpreadBuilder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<Object> f47261a;

    public T(int i10) {
        this.f47261a = new ArrayList<>(i10);
    }

    public void a(Object obj) {
        this.f47261a.add(obj);
    }

    public void b(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                ArrayList<Object> arrayList = this.f47261a;
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(this.f47261a, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            this.f47261a.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                this.f47261a.add(it.next());
            }
            return;
        }
        if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                this.f47261a.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    public int c() {
        return this.f47261a.size();
    }

    public Object[] d(Object[] objArr) {
        return this.f47261a.toArray(objArr);
    }
}
