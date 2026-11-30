package com.fasterxml.jackson.databind.util;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class ContainerBuilder {
    private static final int MAX_BUF = 1000;
    private Object[] b;
    private List<Object> list;
    private Map<String, Object> map;
    private int start;
    private int tail;

    public ContainerBuilder(int i) {
        this.b = new Object[i & (-2)];
    }

    public boolean canReuse() {
        return this.list == null && this.map == null;
    }

    public int bufferLength() {
        return this.b.length;
    }

    public int start() {
        if (this.list != null || this.map != null) {
            throw new IllegalStateException();
        }
        int i = this.start;
        this.start = this.tail;
        return i;
    }

    public int startList(Object obj) {
        if (this.list != null || this.map != null) {
            throw new IllegalStateException();
        }
        int i = this.start;
        this.start = this.tail;
        add(obj);
        return i;
    }

    public int startMap(String str, Object obj) {
        if (this.list != null || this.map != null) {
            throw new IllegalStateException();
        }
        int i = this.start;
        this.start = this.tail;
        put(str, obj);
        return i;
    }

    public void add(Object obj) {
        List<Object> list = this.list;
        if (list != null) {
            list.add(obj);
            return;
        }
        int i = this.tail;
        Object[] objArr = this.b;
        if (i >= objArr.length) {
            _expandList(obj);
        } else {
            this.tail = i + 1;
            objArr[i] = obj;
        }
    }

    public void put(String str, Object obj) {
        Map<String, Object> map = this.map;
        if (map != null) {
            map.put(str, obj);
            return;
        }
        int i = this.tail;
        int i2 = i + 2;
        Object[] objArr = this.b;
        if (i2 > objArr.length) {
            _expandMap(str, obj);
            return;
        }
        int i3 = i + 1;
        this.tail = i3;
        objArr[i] = str;
        this.tail = i + 2;
        objArr[i3] = obj;
    }

    public List<Object> finishList(int i) {
        List<Object> list_buildList = this.list;
        if (list_buildList == null) {
            list_buildList = _buildList(true);
        } else {
            this.list = null;
        }
        this.start = i;
        return list_buildList;
    }

    public Object[] finishArray(int i) {
        Object[] array;
        List<Object> list = this.list;
        if (list == null) {
            array = Arrays.copyOfRange(this.b, this.start, this.tail);
        } else {
            array = list.toArray(new Object[this.tail - this.start]);
            this.list = null;
        }
        this.start = i;
        return array;
    }

    public <T> Object[] finishArray(int i, Class<T> cls) {
        int i2 = this.tail - this.start;
        Object[] array = (Object[]) Array.newInstance((Class<?>) cls, i2);
        List<Object> list = this.list;
        if (list == null) {
            System.arraycopy(this.b, this.start, array, 0, i2);
        } else {
            array = list.toArray(array);
            this.list = null;
        }
        this.start = i;
        return array;
    }

    public Map<String, Object> finishMap(int i) {
        Map<String, Object> map_buildMap = this.map;
        if (map_buildMap == null) {
            map_buildMap = _buildMap(true);
        } else {
            this.map = null;
        }
        this.start = i;
        return map_buildMap;
    }

    private void _expandList(Object obj) {
        Object[] objArr = this.b;
        if (objArr.length < 1000) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length << 1);
            this.b = objArrCopyOf;
            int i = this.tail;
            this.tail = i + 1;
            objArrCopyOf[i] = obj;
            return;
        }
        List<Object> list_buildList = _buildList(false);
        this.list = list_buildList;
        list_buildList.add(obj);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000f A[PHI: r3
  0x000f: PHI (r3v6 int) = (r3v1 int), (r3v8 int) binds: [B:8:0x000d, B:5:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    private List<Object> _buildList(boolean z) {
        int i;
        int i2 = this.tail - this.start;
        if (z) {
            i = 2;
            if (i2 < 2) {
                i2 = i;
            }
        } else {
            i = 20;
            if (i2 < 20) {
                i2 = i;
            } else {
                i2 += i2 < 1000 ? i2 >> 1 : i2 >> 2;
            }
        }
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = this.start; i3 < this.tail; i3++) {
            arrayList.add(this.b[i3]);
        }
        this.tail = this.start;
        return arrayList;
    }

    private void _expandMap(String str, Object obj) {
        Object[] objArr = this.b;
        if (objArr.length < 1000) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length << 1);
            this.b = objArrCopyOf;
            int i = this.tail;
            int i2 = i + 1;
            this.tail = i2;
            objArrCopyOf[i] = str;
            this.tail = i + 2;
            objArrCopyOf[i2] = obj;
            return;
        }
        Map<String, Object> map_buildMap = _buildMap(false);
        this.map = map_buildMap;
        map_buildMap.put(str, obj);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0024  */
    private Map<String, Object> _buildMap(boolean z) {
        int i;
        int i2;
        int i3 = this.tail - this.start;
        int i4 = i3 >> 1;
        if (z) {
            if (i4 <= 3) {
                i2 = 4;
            } else {
                if (i4 <= 40) {
                    i = i3 >> 2;
                } else {
                    i = (i3 >> 3) + (i3 >> 5);
                }
                i2 = i + i4;
            }
        } else if (i4 < 10) {
            i2 = 16;
        } else {
            if (i4 < 1000) {
                i = i3 >> 2;
            } else {
                i = i4 / 3;
            }
            i2 = i + i4;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(i2, 0.8f);
        for (int i5 = this.start; i5 < this.tail; i5 += 2) {
            Object[] objArr = this.b;
            linkedHashMap.put((String) objArr[i5], objArr[i5 + 1]);
        }
        this.tail = this.start;
        return linkedHashMap;
    }
}
