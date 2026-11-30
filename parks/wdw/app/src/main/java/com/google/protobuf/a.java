package com.google.protobuf;

import com.disney.wdpro.eservices_ui.BuildConfig;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes36.dex */
public abstract class a extends com.google.protobuf.b implements h1 {
    protected int memoizedSize = -1;

    /* JADX INFO: renamed from: com.google.protobuf.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0004a<BuilderType extends AbstractC0004a<BuilderType>> extends com.google.protobuf.b.a implements h1.a {
        protected static v2 k(h1 h1Var) {
            return new v2(o1.c(h1Var));
        }

        void f() {
            throw new IllegalStateException("Should be overridden by subclasses.");
        }

        public List<String> findInitializationErrors() {
            return o1.c(this);
        }

        protected x2.b g() {
            return x2.h(getUnknownFields());
        }

        @Override // com.google.protobuf.h1.a
        public h1.a getFieldBuilder(q.g gVar) {
            throw new UnsupportedOperationException("getFieldBuilder() called on an unsupported message type.");
        }

        public String getInitializationErrorString() {
            return o1.a(findInitializationErrors());
        }

        public q.g getOneofFieldDescriptor(q.l lVar) {
            throw new UnsupportedOperationException("getOneofFieldDescriptor() is not implemented.");
        }

        public h1.a getRepeatedFieldBuilder(q.g gVar, int i) {
            throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on an unsupported message type.");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.b.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public BuilderType d(com.google.protobuf.b bVar) {
            return (BuilderType) mergeFrom((h1) bVar);
        }

        public boolean hasOneof(q.l lVar) {
            throw new UnsupportedOperationException("hasOneof() is not implemented.");
        }

        void i() {
            throw new IllegalStateException("Should be overridden by subclasses.");
        }

        BuilderType j(h1 h1Var, Map<q.g, Object> map) {
            if (h1Var.getDescriptorForType() != getDescriptorForType()) {
                throw new IllegalArgumentException("mergeFrom(Message) can only merge messages of the same type.");
            }
            for (Map.Entry<q.g, Object> entry : map.entrySet()) {
                q.g key = entry.getKey();
                if (key.isRepeated()) {
                    Iterator it = ((List) entry.getValue()).iterator();
                    while (it.hasNext()) {
                        addRepeatedField(key, it.next());
                    }
                } else if (key.s() == q.g.b.MESSAGE) {
                    h1 h1Var2 = (h1) getField(key);
                    if (h1Var2 == h1Var2.getDefaultInstanceForType()) {
                        setField(key, entry.getValue());
                    } else {
                        setField(key, h1Var2.newBuilderForType().mergeFrom(h1Var2).mergeFrom((h1) entry.getValue()).build());
                    }
                } else {
                    setField(key, entry.getValue());
                }
            }
            mo363mergeUnknownFields(h1Var.getUnknownFields());
            return this;
        }

        protected void m(x2.b bVar) {
            setUnknownFields(bVar.build());
        }

        public String toString() {
            return o2.o().j(this);
        }

        @Override // 
        /* JADX INFO: renamed from: clearOneof */
        public BuilderType mo362clearOneof(q.l lVar) {
            throw new UnsupportedOperationException("clearOneof() is not implemented.");
        }

        @Override // 
        /* JADX INFO: renamed from: mergeUnknownFields */
        public BuilderType mo363mergeUnknownFields(x2 x2Var) {
            setUnknownFields(x2.h(getUnknownFields()).p(x2Var).build());
            return this;
        }

        @Override // 
        /* JADX INFO: renamed from: clear */
        public BuilderType mo361clear() {
            Iterator<Map.Entry<q.g, Object>> it = getAllFields().entrySet().iterator();
            while (it.hasNext()) {
                clearField(it.next().getKey());
            }
            return this;
        }

        @Override // com.google.protobuf.b.a
        /* JADX INFO: renamed from: clone */
        public BuilderType mo357clone() {
            throw new UnsupportedOperationException("clone() should be implemented in subclasses.");
        }

        @Override // com.google.protobuf.b.a, com.google.protobuf.k1.a
        public /* bridge */ /* synthetic */ k1.a mergeFrom(k1 k1Var) {
            return super.mergeFrom(k1Var);
        }

        @Override // com.google.protobuf.h1.a
        public BuilderType mergeFrom(h1 h1Var) {
            return (BuilderType) j(h1Var, h1Var.getAllFields());
        }

        @Override // com.google.protobuf.b.a
        /* JADX INFO: renamed from: mergeFrom */
        public BuilderType mo364mergeFrom(k kVar) throws IOException {
            return (BuilderType) mergeFrom(kVar, (z) x.e());
        }

        @Override // com.google.protobuf.b.a, com.google.protobuf.k1.a
        public BuilderType mergeFrom(k kVar, z zVar) throws IOException {
            x2.b bVarG = kVar.O() ? null : g();
            o1.h(this, bVarG, kVar, zVar);
            if (bVarG != null) {
                m(bVarG);
            }
            return this;
        }

        @Override // com.google.protobuf.b.a, com.google.protobuf.h1.a
        public BuilderType mergeFrom(j jVar) throws n0 {
            return (BuilderType) super.mergeFrom(jVar);
        }

        @Override // com.google.protobuf.b.a, com.google.protobuf.h1.a
        public BuilderType mergeFrom(j jVar, z zVar) throws n0 {
            return (BuilderType) super.mergeFrom(jVar, zVar);
        }

        @Override // com.google.protobuf.b.a, com.google.protobuf.k1.a, com.google.protobuf.h1.a
        public BuilderType mergeFrom(byte[] bArr) throws n0 {
            return (BuilderType) super.mergeFrom(bArr);
        }

        @Override // com.google.protobuf.b.a
        /* JADX INFO: renamed from: mergeFrom */
        public BuilderType mo358mergeFrom(byte[] bArr, int i, int i2) throws n0 {
            return (BuilderType) super.mo358mergeFrom(bArr, i, i2);
        }

        @Override // com.google.protobuf.b.a
        /* JADX INFO: renamed from: mergeFrom */
        public BuilderType mo367mergeFrom(byte[] bArr, z zVar) throws n0 {
            return (BuilderType) super.mo367mergeFrom(bArr, zVar);
        }

        @Override // com.google.protobuf.b.a
        /* JADX INFO: renamed from: mergeFrom */
        public BuilderType mo359mergeFrom(byte[] bArr, int i, int i2, z zVar) throws n0 {
            return (BuilderType) super.mo359mergeFrom(bArr, i, i2, zVar);
        }

        @Override // com.google.protobuf.b.a
        /* JADX INFO: renamed from: mergeFrom */
        public BuilderType mo365mergeFrom(InputStream inputStream) throws IOException {
            return (BuilderType) super.mo365mergeFrom(inputStream);
        }

        @Override // com.google.protobuf.b.a
        /* JADX INFO: renamed from: mergeFrom */
        public BuilderType mo366mergeFrom(InputStream inputStream, z zVar) throws IOException {
            return (BuilderType) super.mo366mergeFrom(inputStream, zVar);
        }
    }

    protected interface b {
        void a();
    }

    private static boolean a(Object obj, Object obj2) {
        return ((obj instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) obj, (byte[]) obj2) : h(obj).equals(h(obj2));
    }

    static boolean b(Map<q.g, Object> map, Map<q.g, Object> map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (q.g gVar : map.keySet()) {
            if (!map2.containsKey(gVar)) {
                return false;
            }
            Object obj = map.get(gVar);
            Object obj2 = map2.get(gVar);
            if (gVar.w() == q.g.c.BYTES) {
                if (gVar.isRepeated()) {
                    List list = (List) obj;
                    List list2 = (List) obj2;
                    if (list.size() != list2.size()) {
                        return false;
                    }
                    for (int i = 0; i < list.size(); i++) {
                        if (!a(list.get(i), list2.get(i))) {
                            return false;
                        }
                    }
                } else if (!a(obj, obj2)) {
                    return false;
                }
            } else if (gVar.A()) {
                if (!c(obj, obj2)) {
                    return false;
                }
            } else if (!obj.equals(obj2)) {
                return false;
            }
        }
        return true;
    }

    private static boolean c(Object obj, Object obj2) {
        return b1.m(d((List) obj), d((List) obj2));
    }

    private static Map d(List list) {
        if (list.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        h1 h1Var = (h1) it.next();
        q.b descriptorForType = h1Var.getDescriptorForType();
        q.g gVarH = descriptorForType.h(BuildConfig.FLAVOR);
        q.g gVarH2 = descriptorForType.h("value");
        Object field = h1Var.getField(gVarH2);
        if (field instanceof q.f) {
            field = Integer.valueOf(((q.f) field).getNumber());
        }
        map.put(h1Var.getField(gVarH), field);
        while (it.hasNext()) {
            h1 h1Var2 = (h1) it.next();
            Object field2 = h1Var2.getField(gVarH2);
            if (field2 instanceof q.f) {
                field2 = Integer.valueOf(((q.f) field2).getNumber());
            }
            map.put(h1Var2.getField(gVarH), field2);
        }
        return map;
    }

    protected static int e(int i, Map<q.g, Object> map) {
        int i2;
        int iF;
        for (Map.Entry<q.g, Object> entry : map.entrySet()) {
            q.g key = entry.getKey();
            Object value = entry.getValue();
            int number = (i * 37) + key.getNumber();
            if (key.A()) {
                i2 = number * 53;
                iF = f(value);
            } else if (key.w() != q.g.c.ENUM) {
                i2 = number * 53;
                iF = value.hashCode();
            } else if (key.isRepeated()) {
                i2 = number * 53;
                iF = m0.g((List) value);
            } else {
                i2 = number * 53;
                iF = m0.f((m0.c) value);
            }
            i = i2 + iF;
        }
        return i;
    }

    private static int f(Object obj) {
        return b1.b(d((List) obj));
    }

    private static j h(Object obj) {
        return obj instanceof byte[] ? j.p((byte[]) obj) : (j) obj;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return getDescriptorForType() == h1Var.getDescriptorForType() && b(getAllFields(), h1Var.getAllFields()) && getUnknownFields().equals(h1Var.getUnknownFields());
    }

    public List<String> findInitializationErrors() {
        return o1.c(this);
    }

    protected h1.a g(b bVar) {
        throw new UnsupportedOperationException("Nested builder is not supported for this type.");
    }

    public String getInitializationErrorString() {
        return o1.a(findInitializationErrors());
    }

    @Override // com.google.protobuf.b
    int getMemoizedSerializedSize() {
        return this.memoizedSize;
    }

    public q.g getOneofFieldDescriptor(q.l lVar) {
        throw new UnsupportedOperationException("getOneofFieldDescriptor() is not implemented.");
    }

    @Override // com.google.protobuf.k1
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iE = o1.e(this, getAllFields());
        this.memoizedSize = iE;
        return iE;
    }

    public boolean hasOneof(q.l lVar) {
        throw new UnsupportedOperationException("hasOneof() is not implemented.");
    }

    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iE = (e(779 + getDescriptorForType().hashCode(), getAllFields()) * 29) + getUnknownFields().hashCode();
        this.memoizedHashCode = iE;
        return iE;
    }

    @Override // com.google.protobuf.l1
    public boolean isInitialized() {
        return o1.f(this);
    }

    @Override // com.google.protobuf.b
    v2 newUninitializedMessageException() {
        return AbstractC0004a.k(this);
    }

    @Override // com.google.protobuf.b
    void setMemoizedSerializedSize(int i) {
        this.memoizedSize = i;
    }

    public final String toString() {
        return o2.o().j(this);
    }

    @Override // com.google.protobuf.k1
    public void writeTo(m mVar) throws IOException {
        o1.l(this, getAllFields(), mVar, false);
    }
}
