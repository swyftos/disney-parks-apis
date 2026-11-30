package com.snap.camerakit.internal;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z24 extends cz4 implements NavigableMap {
    public final /* synthetic */ u g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z24(u uVar, NavigableMap navigableMap) {
        super(uVar, navigableMap);
        this.g = uVar;
    }

    @Override // com.snap.camerakit.internal.cz4
    public final SortedSet c() {
        return new dd4(this.g, (NavigableMap) this.c);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry ceilingEntry(Object obj) {
        Map.Entry entryCeilingEntry = ((NavigableMap) this.c).ceilingEntry(obj);
        if (entryCeilingEntry == null) {
            return null;
        }
        return b(entryCeilingEntry);
    }

    @Override // java.util.NavigableMap
    public final Object ceilingKey(Object obj) {
        return ((NavigableMap) this.c).ceilingKey(obj);
    }

    @Override // com.snap.camerakit.internal.cz4
    public final SortedMap d() {
        return (NavigableMap) this.c;
    }

    @Override // java.util.NavigableMap
    public final NavigableSet descendingKeySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final NavigableMap descendingMap() {
        return new z24(this.g, ((NavigableMap) this.c).descendingMap());
    }

    @Override // com.snap.camerakit.internal.cz4
    /* JADX INFO: renamed from: e */
    public final SortedSet keySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry firstEntry() {
        Map.Entry entryFirstEntry = ((NavigableMap) this.c).firstEntry();
        if (entryFirstEntry == null) {
            return null;
        }
        return b(entryFirstEntry);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry floorEntry(Object obj) {
        Map.Entry entryFloorEntry = ((NavigableMap) this.c).floorEntry(obj);
        if (entryFloorEntry == null) {
            return null;
        }
        return b(entryFloorEntry);
    }

    @Override // java.util.NavigableMap
    public final Object floorKey(Object obj) {
        return ((NavigableMap) this.c).floorKey(obj);
    }

    @Override // com.snap.camerakit.internal.cz4, java.util.SortedMap
    public final SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry higherEntry(Object obj) {
        Map.Entry entryHigherEntry = ((NavigableMap) this.c).higherEntry(obj);
        if (entryHigherEntry == null) {
            return null;
        }
        return b(entryHigherEntry);
    }

    @Override // java.util.NavigableMap
    public final Object higherKey(Object obj) {
        return ((NavigableMap) this.c).higherKey(obj);
    }

    @Override // com.snap.camerakit.internal.cz4, com.snap.camerakit.internal.b73, java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lastEntry() {
        Map.Entry entryLastEntry = ((NavigableMap) this.c).lastEntry();
        if (entryLastEntry == null) {
            return null;
        }
        return b(entryLastEntry);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lowerEntry(Object obj) {
        Map.Entry entryLowerEntry = ((NavigableMap) this.c).lowerEntry(obj);
        if (entryLowerEntry == null) {
            return null;
        }
        return b(entryLowerEntry);
    }

    @Override // java.util.NavigableMap
    public final Object lowerKey(Object obj) {
        return ((NavigableMap) this.c).lowerKey(obj);
    }

    @Override // java.util.NavigableMap
    public final NavigableSet navigableKeySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollFirstEntry() {
        b73 b73Var = ((cn2) entrySet()).a;
        Iterator it = b73Var.c.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        Map.Entry entry = (Map.Entry) it.next();
        Collection collection = (Collection) entry.getValue();
        l02 l02VarB = b73Var.b(entry);
        List listA = this.g.a();
        listA.addAll((Collection) l02VarB.getValue());
        gt0.f("no calls to next() since the last call to remove()", collection != null);
        it.remove();
        b73Var.d.e -= collection.size();
        collection.clear();
        Object key = l02VarB.getKey();
        ((tq3) this.g).getClass();
        return new l02(key, Collections.unmodifiableList(listA));
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollLastEntry() {
        b73 b73Var = ((cn2) ((b73) descendingMap()).entrySet()).a;
        Iterator it = b73Var.c.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        Map.Entry entry = (Map.Entry) it.next();
        Collection collection = (Collection) entry.getValue();
        l02 l02VarB = b73Var.b(entry);
        List listA = this.g.a();
        listA.addAll((Collection) l02VarB.getValue());
        gt0.f("no calls to next() since the last call to remove()", collection != null);
        it.remove();
        b73Var.d.e -= collection.size();
        collection.clear();
        Object key = l02VarB.getKey();
        ((tq3) this.g).getClass();
        return new l02(key, Collections.unmodifiableList(listA));
    }

    @Override // com.snap.camerakit.internal.cz4, java.util.SortedMap
    public final SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    @Override // com.snap.camerakit.internal.cz4, java.util.SortedMap
    public final SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }

    @Override // java.util.NavigableMap
    public final NavigableMap headMap(Object obj, boolean z) {
        return new z24(this.g, ((NavigableMap) this.c).headMap(obj, z));
    }

    @Override // java.util.NavigableMap
    public final NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
        return new z24(this.g, ((NavigableMap) this.c).subMap(obj, z, obj2, z2));
    }

    @Override // java.util.NavigableMap
    public final NavigableMap tailMap(Object obj, boolean z) {
        return new z24(this.g, ((NavigableMap) this.c).tailMap(obj, z));
    }
}
