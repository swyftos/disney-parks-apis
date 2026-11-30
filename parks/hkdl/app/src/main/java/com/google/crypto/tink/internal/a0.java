package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class a0<P> {
    private static final dc0.a b = dc0.a.a(new byte[0]);
    private final Map<dc0.a, List<P>> a;

    class a implements Iterable<P> {
        final /* synthetic */ List a;
        final /* synthetic */ List b;

        a(List list, List list2) {
            this.a = list;
            this.b = list2;
        }

        @Override // java.lang.Iterable
        public Iterator<P> iterator() {
            return new c(this.a.iterator(), this.b.iterator(), null);
        }
    }

    public static class b<P> {
        private final Map<dc0.a, List<P>> a = new HashMap();

        public a0<P> a() {
            return new a0<>(this.a, null);
        }

        public b<P> b(dc0.a aVar, P p) throws GeneralSecurityException {
            List<P> list;
            if (aVar.c() != 0 && aVar.c() != 5) {
                throw new GeneralSecurityException("PrefixMap only supports 0 and 5 byte prefixes");
            }
            if (this.a.containsKey(aVar)) {
                list = this.a.get(aVar);
            } else {
                ArrayList arrayList = new ArrayList();
                this.a.put(aVar, arrayList);
                list = arrayList;
            }
            list.add(p);
            return this;
        }
    }

    private static class c<P> implements Iterator<P> {
        private final Iterator<P> a;
        private final Iterator<P> b;

        /* synthetic */ c(Iterator it, Iterator it2, a aVar) {
            this(it, it2);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext() || this.b.hasNext();
        }

        @Override // java.util.Iterator
        public P next() {
            return this.a.hasNext() ? this.a.next() : this.b.next();
        }

        private c(Iterator<P> it, Iterator<P> it2) {
            this.a = it;
            this.b = it2;
        }
    }

    /* synthetic */ a0(Map map, a aVar) {
        this(map);
    }

    public Iterable<P> a(byte[] bArr) {
        List<P> list = this.a.get(b);
        List<P> list2 = bArr.length >= 5 ? this.a.get(dc0.a.b(bArr, 0, 5)) : null;
        if (list == null && list2 == null) {
            return new ArrayList();
        }
        if (list == null) {
            return list2;
        }
        return list2 == null ? list : new a(list2, list);
    }

    private a0(Map<dc0.a, List<P>> map) {
        this.a = map;
    }
}
