package com.google.protobuf;

import java.io.IOException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public abstract class i0 extends com.google.protobuf.a implements Serializable {
    public static final /* synthetic */ int a = 0;
    private static final long serialVersionUID = 1;

    class a implements b {
        final /* synthetic */ com.google.protobuf.a.b a;

        a(com.google.protobuf.a.b bVar) {
            this.a = bVar;
        }

        @Override // com.google.protobuf.a.b
        public void a() {
            this.a.a();
        }
    }

    protected interface b extends com.google.protobuf.a.b {
    }

    public static final class c {

        private interface a {
        }

        private static class b {
        }

        static /* synthetic */ q.b a(c cVar) {
            throw null;
        }

        static /* synthetic */ b b(c cVar, q.l lVar) {
            throw null;
        }

        static /* synthetic */ a c(c cVar, q.g gVar) {
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0066  */
    private Map<q.g, Object> i(boolean z) {
        TreeMap treeMap = new TreeMap();
        l();
        List<q.g> listK = c.a(null).k();
        int iK = 0;
        while (iK < listK.size()) {
            q.g oneofFieldDescriptor = listK.get(iK);
            q.l lVarK = oneofFieldDescriptor.k();
            if (lVarK != null) {
                iK += lVarK.k() - 1;
                if (hasOneof(lVarK)) {
                    oneofFieldDescriptor = getOneofFieldDescriptor(lVarK);
                    if (z || oneofFieldDescriptor.s() != q.g.b.STRING) {
                        treeMap.put(oneofFieldDescriptor, getField(oneofFieldDescriptor));
                    } else {
                        treeMap.put(oneofFieldDescriptor, k(oneofFieldDescriptor));
                    }
                }
            } else if (oneofFieldDescriptor.isRepeated()) {
                List list = (List) getField(oneofFieldDescriptor);
                if (!list.isEmpty()) {
                    treeMap.put(oneofFieldDescriptor, list);
                }
            } else if (hasField(oneofFieldDescriptor)) {
                if (z) {
                    treeMap.put(oneofFieldDescriptor, getField(oneofFieldDescriptor));
                } else {
                    treeMap.put(oneofFieldDescriptor, getField(oneofFieldDescriptor));
                }
            }
            iK++;
        }
        return treeMap;
    }

    @Override // com.google.protobuf.a
    protected h1.a g(com.google.protobuf.a.b bVar) {
        return m(new a(bVar));
    }

    @Override // com.google.protobuf.n1
    public Map<q.g, Object> getAllFields() {
        return Collections.unmodifiableMap(i(false));
    }

    @Override // com.google.protobuf.n1
    public q.b getDescriptorForType() {
        l();
        return c.a(null);
    }

    @Override // com.google.protobuf.n1
    public Object getField(q.g gVar) {
        l();
        c.c(null, gVar);
        throw null;
    }

    @Override // com.google.protobuf.a
    public q.g getOneofFieldDescriptor(q.l lVar) {
        l();
        c.b(null, lVar);
        throw null;
    }

    @Override // com.google.protobuf.k1
    public y1<? extends i0> getParserForType() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    @Override // com.google.protobuf.a, com.google.protobuf.k1
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iE = o1.e(this, j());
        this.memoizedSize = iE;
        return iE;
    }

    @Override // com.google.protobuf.n1
    public x2 getUnknownFields() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    @Override // com.google.protobuf.n1
    public boolean hasField(q.g gVar) {
        l();
        c.c(null, gVar);
        throw null;
    }

    @Override // com.google.protobuf.a
    public boolean hasOneof(q.l lVar) {
        l();
        c.b(null, lVar);
        throw null;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.l1
    public boolean isInitialized() {
        for (q.g gVar : getDescriptorForType().k()) {
            if (gVar.D() && !hasField(gVar)) {
                return false;
            }
            if (gVar.s() == q.g.b.MESSAGE) {
                if (gVar.isRepeated()) {
                    Iterator it = ((List) getField(gVar)).iterator();
                    while (it.hasNext()) {
                        if (!((h1) it.next()).isInitialized()) {
                            return false;
                        }
                    }
                } else if (hasField(gVar) && !((h1) getField(gVar)).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    Map<q.g, Object> j() {
        return Collections.unmodifiableMap(i(true));
    }

    Object k(q.g gVar) {
        l();
        c.c(null, gVar);
        throw null;
    }

    protected abstract c l();

    protected abstract h1.a m(b bVar);

    protected Object writeReplace() throws ObjectStreamException {
        return new GeneratedMessageLite.f(this);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.k1
    public void writeTo(m mVar) throws IOException {
        o1.l(this, j(), mVar, false);
    }
}
