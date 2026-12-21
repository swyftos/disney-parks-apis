package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: LazyField.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class A extends B {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final P f18018e;

    /* JADX INFO: compiled from: LazyField.java */
    static class b<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map.Entry<K, A> f18019a;

        public A a() {
            return this.f18019a.getValue();
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f18019a.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            A value = this.f18019a.getValue();
            if (value == null) {
                return null;
            }
            return value.f();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj instanceof P) {
                return this.f18019a.getValue().d((P) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        private b(Map.Entry<K, A> entry) {
            this.f18019a = entry;
        }
    }

    /* JADX INFO: compiled from: LazyField.java */
    static class c<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterator<Map.Entry<K, Object>> f18020a;

        public c(Iterator<Map.Entry<K, Object>> it) {
            this.f18020a = it;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, Object> next() {
            Map.Entry<K, Object> next = this.f18020a.next();
            return next.getValue() instanceof A ? new b(next) : next;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f18020a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f18020a.remove();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.B
    public boolean equals(Object obj) {
        return f().equals(obj);
    }

    public P f() {
        return c(this.f18018e);
    }

    @Override // androidx.datastore.preferences.protobuf.B
    public int hashCode() {
        return f().hashCode();
    }

    public String toString() {
        return f().toString();
    }
}
