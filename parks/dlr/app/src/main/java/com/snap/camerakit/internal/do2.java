package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class do2 implements yd1 {
    public static final /* synthetic */ int c = 0;
    public final List a;
    public final List b;

    static {
        pm0.a(Collections.EMPTY_SET);
    }

    public do2(List list, List list2) {
        this.a = list;
        this.b = list2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        int size = this.a.size();
        ArrayList arrayList = new ArrayList(this.b.size());
        int size2 = this.b.size();
        for (int i = 0; i < size2; i++) {
            Collection collection = (Collection) ((yd1) this.b.get(i)).get();
            size += collection.size();
            arrayList.add(collection);
        }
        HashSet hashSet = new HashSet(kw.a(size));
        int size3 = this.a.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = ((yd1) this.a.get(i2)).get();
            obj.getClass();
            hashSet.add(obj);
        }
        int size4 = arrayList.size();
        for (int i3 = 0; i3 < size4; i3++) {
            for (Object obj2 : (Collection) arrayList.get(i3)) {
                obj2.getClass();
                hashSet.add(obj2);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }
}
