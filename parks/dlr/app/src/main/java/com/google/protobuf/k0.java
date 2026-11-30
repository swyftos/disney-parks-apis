package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public abstract class k0 extends com.google.protobuf.a implements Serializable {
    public static final /* synthetic */ int a = 0;
    protected static boolean alwaysUseFieldBuilders = false;
    private static final long serialVersionUID = 1;
    protected x2 unknownFields;

    class a implements c {
        final /* synthetic */ com.google.protobuf.a.b a;

        a(com.google.protobuf.a.b bVar) {
            this.a = bVar;
        }

        @Override // com.google.protobuf.a.b
        public void a() {
            this.a.a();
        }
    }

    public static abstract class b<BuilderT extends b<BuilderT>> extends com.google.protobuf.a.AbstractC0006a<BuilderT> {
        private c builderParent;
        private boolean isClean;
        private b<BuilderT>.a meAsParent;
        private Object unknownFieldsOrBuilder;

        private class a implements c {
            private a() {
            }

            @Override // com.google.protobuf.a.b
            public void a() {
                b.this.z();
            }

            /* synthetic */ a(b bVar, a aVar) {
                this();
            }
        }

        protected b() {
            this(null);
        }

        private BuilderT B(x2 x2Var) {
            this.unknownFieldsOrBuilder = x2Var;
            z();
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Map<q.g, Object> o() {
            TreeMap treeMap = new TreeMap();
            List<q.g> listK = r().a.k();
            int iK = 0;
            while (iK < listK.size()) {
                q.g oneofFieldDescriptor = listK.get(iK);
                q.l lVarK = oneofFieldDescriptor.k();
                if (lVarK != null) {
                    iK += lVarK.k() - 1;
                    if (hasOneof(lVarK)) {
                        oneofFieldDescriptor = getOneofFieldDescriptor(lVarK);
                        treeMap.put(oneofFieldDescriptor, getField(oneofFieldDescriptor));
                    }
                } else if (oneofFieldDescriptor.isRepeated()) {
                    List list = (List) getField(oneofFieldDescriptor);
                    if (!list.isEmpty()) {
                        treeMap.put(oneofFieldDescriptor, list);
                    }
                } else if (hasField(oneofFieldDescriptor)) {
                    treeMap.put(oneofFieldDescriptor, getField(oneofFieldDescriptor));
                }
                iK++;
            }
            return treeMap;
        }

        protected boolean A(k kVar, z zVar, int i) throws IOException {
            return kVar.O() ? kVar.P(i) : g().j(i, kVar);
        }

        @Override // com.google.protobuf.a.AbstractC0006a
        void f() {
            this.builderParent = null;
        }

        @Override // com.google.protobuf.a.AbstractC0006a
        protected x2.b g() {
            Object obj = this.unknownFieldsOrBuilder;
            if (obj instanceof x2) {
                this.unknownFieldsOrBuilder = ((x2) obj).toBuilder();
            }
            z();
            return (x2.b) this.unknownFieldsOrBuilder;
        }

        @Override // com.google.protobuf.n1
        public Map<q.g, Object> getAllFields() {
            return Collections.unmodifiableMap(o());
        }

        @Override // com.google.protobuf.h1.a, com.google.protobuf.n1
        public q.b getDescriptorForType() {
            return r().a;
        }

        @Override // com.google.protobuf.n1
        public Object getField(q.g gVar) {
            Object objC = r().e(gVar).c(this);
            return gVar.isRepeated() ? Collections.unmodifiableList((List) objC) : objC;
        }

        @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
        public h1.a getFieldBuilder(q.g gVar) {
            return r().e(gVar).o(this);
        }

        @Override // com.google.protobuf.a.AbstractC0006a
        public q.g getOneofFieldDescriptor(q.l lVar) {
            return r().f(lVar).c(this);
        }

        public Object getRepeatedField(q.g gVar, int i) {
            return r().e(gVar).j(this, i);
        }

        @Override // com.google.protobuf.a.AbstractC0006a
        public h1.a getRepeatedFieldBuilder(q.g gVar, int i) {
            return r().e(gVar).n(this, i);
        }

        public int getRepeatedFieldCount(q.g gVar) {
            return r().e(gVar).k(this);
        }

        @Override // com.google.protobuf.n1
        public final x2 getUnknownFields() {
            Object obj = this.unknownFieldsOrBuilder;
            return obj instanceof x2 ? (x2) obj : ((x2.b) obj).buildPartial();
        }

        @Override // com.google.protobuf.n1
        public boolean hasField(q.g gVar) {
            return r().e(gVar).e(this);
        }

        @Override // com.google.protobuf.a.AbstractC0006a
        public boolean hasOneof(q.l lVar) {
            return r().f(lVar).e(this);
        }

        @Override // com.google.protobuf.a.AbstractC0006a
        protected void i() {
            this.isClean = true;
        }

        @Override // com.google.protobuf.l1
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

        @Override // com.google.protobuf.a.AbstractC0006a
        protected void l(x2.b bVar) {
            this.unknownFieldsOrBuilder = bVar;
            z();
        }

        @Override // com.google.protobuf.h1.a
        public h1.a newBuilderForField(q.g gVar) {
            return r().e(gVar).p();
        }

        protected c p() {
            if (this.meAsParent == null) {
                this.meAsParent = new a(this, null);
            }
            return this.meAsParent;
        }

        protected abstract g r();

        @Deprecated
        protected a1 s(int i) {
            throw new IllegalArgumentException("No map fields found in " + getClass().getName());
        }

        protected c1 t(int i) {
            return s(i);
        }

        @Deprecated
        protected a1 u(int i) {
            throw new IllegalArgumentException("No map fields found in " + getClass().getName());
        }

        protected c1 v(int i) {
            return u(i);
        }

        protected boolean w() {
            return this.isClean;
        }

        protected final void x(int i, int i2) {
            g().s(i, i2);
        }

        protected void y() {
            if (this.builderParent != null) {
                i();
            }
        }

        protected final void z() {
            c cVar;
            if (!this.isClean || (cVar = this.builderParent) == null) {
                return;
            }
            cVar.a();
            this.isClean = false;
        }

        protected b(c cVar) {
            this.unknownFieldsOrBuilder = x2.c();
            this.builderParent = cVar;
        }

        @Override // com.google.protobuf.h1.a
        public BuilderT addRepeatedField(q.g gVar, Object obj) {
            r().e(gVar).h(this, obj);
            return this;
        }

        @Override // com.google.protobuf.h1.a
        public BuilderT clearField(q.g gVar) {
            r().e(gVar).a(this);
            return this;
        }

        @Override // com.google.protobuf.h1.a
        public BuilderT setField(q.g gVar, Object obj) {
            r().e(gVar).g(this, obj);
            return this;
        }

        @Override // 
        public BuilderT setRepeatedField(q.g gVar, int i, Object obj) {
            r().e(gVar).i(this, i, obj);
            return this;
        }

        @Override // com.google.protobuf.h1.a
        public BuilderT setUnknownFields(x2 x2Var) {
            return (BuilderT) B(x2Var);
        }

        @Override // com.google.protobuf.a.AbstractC0006a
        /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] */
        public BuilderT mo353clearOneof(q.l lVar) {
            r().f(lVar).a(this);
            return this;
        }

        @Override // com.google.protobuf.a.AbstractC0006a
        /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] */
        public BuilderT mo354mergeUnknownFields(x2 x2Var) {
            if (x2.c().equals(x2Var)) {
                return this;
            }
            if (x2.c().equals(this.unknownFieldsOrBuilder)) {
                this.unknownFieldsOrBuilder = x2Var;
                z();
                return this;
            }
            g().p(x2Var);
            z();
            return this;
        }

        @Override // com.google.protobuf.a.AbstractC0006a
        /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BuilderT mo352clear() {
            this.unknownFieldsOrBuilder = x2.c();
            z();
            return this;
        }

        @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BuilderT mo348clone() {
            BuilderT buildert = (BuilderT) getDefaultInstanceForType().newBuilderForType();
            buildert.mergeFrom(buildPartial());
            return buildert;
        }
    }

    protected interface c extends com.google.protobuf.a.b {
    }

    public static abstract class d<MessageT extends e<MessageT>, BuilderT extends d<MessageT, BuilderT>> extends b<BuilderT> implements f<MessageT> {
        private f0.b<q.g> a;

        protected d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public f0<q.g> F() {
            f0.b<q.g> bVar = this.a;
            return bVar == null ? f0.p() : bVar.d();
        }

        private void J() {
            if (this.a == null) {
                this.a = f0.J();
            }
        }

        private void O(q.g gVar) {
            if (gVar.l() != getDescriptorForType()) {
                throw new IllegalArgumentException("FieldDescriptor does not match message type.");
            }
        }

        @Override // com.google.protobuf.k0.b
        protected boolean A(k kVar, z zVar, int i) throws IOException {
            J();
            return o1.g(kVar, kVar.O() ? null : g(), zVar, getDescriptorForType(), new o1.c(this.a), i);
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public BuilderT addRepeatedField(q.g gVar, Object obj) {
            if (!gVar.z()) {
                return (BuilderT) super.addRepeatedField(gVar, obj);
            }
            O(gVar);
            J();
            this.a.a(gVar, obj);
            z();
            return this;
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BuilderT mo352clear() {
            this.a = null;
            return (BuilderT) super.mo352clear();
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public BuilderT clearField(q.g gVar) {
            if (!gVar.z()) {
                return (BuilderT) super.clearField(gVar);
            }
            O(gVar);
            J();
            this.a.e(gVar);
            z();
            return this;
        }

        protected boolean K() {
            f0.b<q.g> bVar = this.a;
            return bVar == null || bVar.n();
        }

        protected final void L(e<?> eVar) {
            if (((e) eVar).b != null) {
                J();
                this.a.o(((e) eVar).b);
                z();
            }
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public BuilderT setField(q.g gVar, Object obj) {
            if (!gVar.z()) {
                return (BuilderT) super.setField(gVar, obj);
            }
            O(gVar);
            J();
            this.a.u(gVar, obj);
            z();
            return this;
        }

        @Override // com.google.protobuf.k0.b
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public BuilderT setRepeatedField(q.g gVar, int i, Object obj) {
            if (!gVar.z()) {
                return (BuilderT) super.setRepeatedField(gVar, i, obj);
            }
            O(gVar);
            J();
            this.a.v(gVar, i, obj);
            z();
            return this;
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.n1
        public Map<q.g, Object> getAllFields() {
            Map mapO = o();
            f0.b<q.g> bVar = this.a;
            if (bVar != null) {
                mapO.putAll(bVar.g());
            }
            return Collections.unmodifiableMap(mapO);
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.n1
        public Object getField(q.g gVar) {
            if (!gVar.z()) {
                return super.getField(gVar);
            }
            O(gVar);
            f0.b<q.g> bVar = this.a;
            Object objH = bVar == null ? null : bVar.h(gVar);
            if (objH == null) {
                return gVar.s() == q.g.b.MESSAGE ? s.m(gVar.t()) : gVar.o();
            }
            return objH;
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
        public h1.a getFieldBuilder(q.g gVar) {
            if (!gVar.z()) {
                return super.getFieldBuilder(gVar);
            }
            O(gVar);
            if (gVar.s() != q.g.b.MESSAGE) {
                throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            }
            J();
            Object objI = this.a.i(gVar);
            if (objI == null) {
                s.c cVarP = s.p(gVar.t());
                this.a.u(gVar, cVarP);
                z();
                return cVarP;
            }
            if (objI instanceof h1.a) {
                return (h1.a) objI;
            }
            if (!(objI instanceof h1)) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }
            h1.a builder = ((h1) objI).toBuilder();
            this.a.u(gVar, builder);
            z();
            return builder;
        }

        @Override // com.google.protobuf.k0.b
        public Object getRepeatedField(q.g gVar, int i) {
            if (!gVar.z()) {
                return super.getRepeatedField(gVar, i);
            }
            O(gVar);
            f0.b<q.g> bVar = this.a;
            if (bVar != null) {
                return bVar.j(gVar, i);
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
        public h1.a getRepeatedFieldBuilder(q.g gVar, int i) {
            if (!gVar.z()) {
                return super.getRepeatedFieldBuilder(gVar, i);
            }
            O(gVar);
            J();
            if (gVar.s() != q.g.b.MESSAGE) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }
            Object objK = this.a.k(gVar, i);
            if (objK instanceof h1.a) {
                return (h1.a) objK;
            }
            if (!(objK instanceof h1)) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }
            h1.a builder = ((h1) objK).toBuilder();
            this.a.v(gVar, i, builder);
            z();
            return builder;
        }

        @Override // com.google.protobuf.k0.b
        public int getRepeatedFieldCount(q.g gVar) {
            if (!gVar.z()) {
                return super.getRepeatedFieldCount(gVar);
            }
            O(gVar);
            f0.b<q.g> bVar = this.a;
            if (bVar == null) {
                return 0;
            }
            return bVar.l(gVar);
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.n1
        public boolean hasField(q.g gVar) {
            if (!gVar.z()) {
                return super.hasField(gVar);
            }
            O(gVar);
            f0.b<q.g> bVar = this.a;
            return bVar != null && bVar.m(gVar);
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.l1
        public boolean isInitialized() {
            return super.isInitialized() && K();
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
        public h1.a newBuilderForField(q.g gVar) {
            return gVar.z() ? s.p(gVar.t()) : super.newBuilderForField(gVar);
        }

        protected d(c cVar) {
            super(cVar);
        }
    }

    public interface f<MessageT extends e<MessageT>> extends n1 {
        @Override // com.google.protobuf.n1, com.google.protobuf.l1
        h1 getDefaultInstanceForType();
    }

    public static final class g {
        private final q.b a;
        private final a[] b;
        private String[] c;
        private final c[] d;
        private volatile boolean e = false;

        private interface a {
            void a(b<?> bVar);

            Object b(k0 k0Var);

            Object c(b<?> bVar);

            boolean d(k0 k0Var);

            boolean e(b<?> bVar);

            int f(k0 k0Var);

            void g(b<?> bVar, Object obj);

            void h(b<?> bVar, Object obj);

            void i(b<?> bVar, int i, Object obj);

            Object j(b<?> bVar, int i);

            int k(b<?> bVar);

            Object l(k0 k0Var, int i);

            Object m(k0 k0Var);

            h1.a n(b<?> bVar, int i);

            h1.a o(b<?> bVar);

            h1.a p();
        }

        private static class b implements a {
            private final q.g a;
            private final h1 b;

            b(q.g gVar, Class<? extends k0> cls) {
                this.a = gVar;
                this.b = s((k0) k0.invokeOrDie(k0.q(cls, "getDefaultInstance", new Class[0]), null, new Object[0])).c();
            }

            private h1 q(h1 h1Var) {
                if (h1Var == null) {
                    return null;
                }
                return this.b.getClass().isInstance(h1Var) ? h1Var : this.b.toBuilder().mergeFrom(h1Var).build();
            }

            private c1 r(b<?> bVar) {
                return bVar.t(this.a.getNumber());
            }

            private c1 s(k0 k0Var) {
                return k0Var.t(this.a.getNumber());
            }

            private c1 t(b<?> bVar) {
                return bVar.v(this.a.getNumber());
            }

            @Override // com.google.protobuf.k0.g.a
            public void a(b<?> bVar) {
                t(bVar).d().clear();
            }

            @Override // com.google.protobuf.k0.g.a
            public Object b(k0 k0Var) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < f(k0Var); i++) {
                    arrayList.add(l(k0Var, i));
                }
                return Collections.unmodifiableList(arrayList);
            }

            @Override // com.google.protobuf.k0.g.a
            public Object c(b<?> bVar) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < k(bVar); i++) {
                    arrayList.add(j(bVar, i));
                }
                return Collections.unmodifiableList(arrayList);
            }

            @Override // com.google.protobuf.k0.g.a
            public boolean d(k0 k0Var) {
                throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
            }

            @Override // com.google.protobuf.k0.g.a
            public boolean e(b<?> bVar) {
                throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
            }

            @Override // com.google.protobuf.k0.g.a
            public int f(k0 k0Var) {
                return s(k0Var).b().size();
            }

            @Override // com.google.protobuf.k0.g.a
            public void g(b<?> bVar, Object obj) {
                a(bVar);
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    h(bVar, it.next());
                }
            }

            @Override // com.google.protobuf.k0.g.a
            public void h(b<?> bVar, Object obj) {
                t(bVar).d().add(q((h1) obj));
            }

            @Override // com.google.protobuf.k0.g.a
            public void i(b<?> bVar, int i, Object obj) {
                t(bVar).d().set(i, q((h1) obj));
            }

            @Override // com.google.protobuf.k0.g.a
            public Object j(b<?> bVar, int i) {
                return r(bVar).b().get(i);
            }

            @Override // com.google.protobuf.k0.g.a
            public int k(b<?> bVar) {
                return r(bVar).b().size();
            }

            @Override // com.google.protobuf.k0.g.a
            public Object l(k0 k0Var, int i) {
                return s(k0Var).b().get(i);
            }

            @Override // com.google.protobuf.k0.g.a
            public Object m(k0 k0Var) {
                return b(k0Var);
            }

            @Override // com.google.protobuf.k0.g.a
            public h1.a n(b<?> bVar, int i) {
                throw new UnsupportedOperationException("Map fields cannot be repeated");
            }

            @Override // com.google.protobuf.k0.g.a
            public h1.a o(b<?> bVar) {
                throw new UnsupportedOperationException("Nested builder not supported for map fields.");
            }

            @Override // com.google.protobuf.k0.g.a
            public h1.a p() {
                return this.b.newBuilderForType();
            }
        }

        private interface c {
            void a(b<?> bVar);

            q.g b(k0 k0Var);

            q.g c(b<?> bVar);

            boolean d(k0 k0Var);

            boolean e(b<?> bVar);
        }

        private static class d implements c {
            private final q.b a;
            private final Method b;
            private final Method c;
            private final Method d;

            d(q.b bVar, int i, String str, Class<? extends k0> cls, Class<? extends b<?>> cls2) {
                this.a = bVar;
                this.b = k0.q(cls, "get" + str + "Case", new Class[0]);
                this.c = k0.q(cls2, "get" + str + "Case", new Class[0]);
                StringBuilder sb = new StringBuilder();
                sb.append("clear");
                sb.append(str);
                this.d = k0.q(cls2, sb.toString(), new Class[0]);
            }

            @Override // com.google.protobuf.k0.g.c
            public void a(b<?> bVar) {
                k0.invokeOrDie(this.d, bVar, new Object[0]);
            }

            @Override // com.google.protobuf.k0.g.c
            public q.g b(k0 k0Var) {
                int number = ((m0.c) k0.invokeOrDie(this.b, k0Var, new Object[0])).getNumber();
                if (number > 0) {
                    return this.a.i(number);
                }
                return null;
            }

            @Override // com.google.protobuf.k0.g.c
            public q.g c(b<?> bVar) {
                int number = ((m0.c) k0.invokeOrDie(this.c, bVar, new Object[0])).getNumber();
                if (number > 0) {
                    return this.a.i(number);
                }
                return null;
            }

            @Override // com.google.protobuf.k0.g.c
            public boolean d(k0 k0Var) {
                return ((m0.c) k0.invokeOrDie(this.b, k0Var, new Object[0])).getNumber() != 0;
            }

            @Override // com.google.protobuf.k0.g.c
            public boolean e(b<?> bVar) {
                return ((m0.c) k0.invokeOrDie(this.c, bVar, new Object[0])).getNumber() != 0;
            }
        }

        private static final class e extends f {
            private final q.e c;
            private final Method d;
            private final Method e;
            private final boolean f;
            private Method g;
            private Method h;
            private Method i;
            private Method j;

            e(q.g gVar, String str, Class<? extends k0> cls, Class<? extends b<?>> cls2) {
                super(gVar, str, cls, cls2);
                this.c = gVar.p();
                this.d = k0.q(this.a, "valueOf", q.f.class);
                this.e = k0.q(this.a, "getValueDescriptor", new Class[0]);
                boolean zE = gVar.E();
                this.f = !zE;
                if (zE) {
                    return;
                }
                Class cls3 = Integer.TYPE;
                this.g = k0.q(cls, "get" + str + "Value", cls3);
                this.h = k0.q(cls2, "get" + str + "Value", cls3);
                this.i = k0.q(cls2, "set" + str + "Value", cls3, cls3);
                this.j = k0.q(cls2, "add" + str + "Value", cls3);
            }

            @Override // com.google.protobuf.k0.g.f, com.google.protobuf.k0.g.a
            public Object b(k0 k0Var) {
                ArrayList arrayList = new ArrayList();
                int iF = f(k0Var);
                for (int i = 0; i < iF; i++) {
                    arrayList.add(l(k0Var, i));
                }
                return Collections.unmodifiableList(arrayList);
            }

            @Override // com.google.protobuf.k0.g.f, com.google.protobuf.k0.g.a
            public Object c(b<?> bVar) {
                ArrayList arrayList = new ArrayList();
                int iK = k(bVar);
                for (int i = 0; i < iK; i++) {
                    arrayList.add(j(bVar, i));
                }
                return Collections.unmodifiableList(arrayList);
            }

            @Override // com.google.protobuf.k0.g.f, com.google.protobuf.k0.g.a
            public void h(b<?> bVar, Object obj) {
                if (this.f) {
                    k0.invokeOrDie(this.j, bVar, Integer.valueOf(((q.f) obj).getNumber()));
                } else {
                    super.h(bVar, k0.invokeOrDie(this.d, null, obj));
                }
            }

            @Override // com.google.protobuf.k0.g.f, com.google.protobuf.k0.g.a
            public void i(b<?> bVar, int i, Object obj) {
                if (this.f) {
                    k0.invokeOrDie(this.i, bVar, Integer.valueOf(i), Integer.valueOf(((q.f) obj).getNumber()));
                } else {
                    super.i(bVar, i, k0.invokeOrDie(this.d, null, obj));
                }
            }

            @Override // com.google.protobuf.k0.g.f, com.google.protobuf.k0.g.a
            public Object j(b<?> bVar, int i) {
                if (!this.f) {
                    return k0.invokeOrDie(this.e, super.j(bVar, i), new Object[0]);
                }
                return this.c.i(((Integer) k0.invokeOrDie(this.h, bVar, Integer.valueOf(i))).intValue());
            }

            @Override // com.google.protobuf.k0.g.f, com.google.protobuf.k0.g.a
            public Object l(k0 k0Var, int i) {
                if (!this.f) {
                    return k0.invokeOrDie(this.e, super.l(k0Var, i), new Object[0]);
                }
                return this.c.i(((Integer) k0.invokeOrDie(this.g, k0Var, Integer.valueOf(i))).intValue());
            }
        }

        private static class f implements a {
            protected final Class<?> a;
            protected final a b;

            interface a {
                void a(b<?> bVar);

                Object b(k0 k0Var);

                Object c(b<?> bVar);

                int f(k0 k0Var);

                void h(b<?> bVar, Object obj);

                void i(b<?> bVar, int i, Object obj);

                Object j(b<?> bVar, int i);

                int k(b<?> bVar);

                Object l(k0 k0Var, int i);
            }

            private static final class b implements a {
                private final Method a;
                private final Method b;
                private final Method c;
                private final Method d;
                private final Method e;
                private final Method f;
                private final Method g;
                private final Method h;
                private final Method i;

                b(q.g gVar, String str, Class<? extends k0> cls, Class<? extends b<?>> cls2) {
                    this.a = k0.q(cls, "get" + str + "List", new Class[0]);
                    this.b = k0.q(cls2, "get" + str + "List", new Class[0]);
                    StringBuilder sb = new StringBuilder();
                    sb.append("get");
                    sb.append(str);
                    String string = sb.toString();
                    Class cls3 = Integer.TYPE;
                    Method methodQ = k0.q(cls, string, cls3);
                    this.c = methodQ;
                    this.d = k0.q(cls2, "get" + str, cls3);
                    Class<?> returnType = methodQ.getReturnType();
                    this.e = k0.q(cls2, "set" + str, cls3, returnType);
                    this.f = k0.q(cls2, "add" + str, returnType);
                    this.g = k0.q(cls, "get" + str + "Count", new Class[0]);
                    this.h = k0.q(cls2, "get" + str + "Count", new Class[0]);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("clear");
                    sb2.append(str);
                    this.i = k0.q(cls2, sb2.toString(), new Class[0]);
                }

                @Override // com.google.protobuf.k0.g.f.a
                public void a(b<?> bVar) {
                    k0.invokeOrDie(this.i, bVar, new Object[0]);
                }

                @Override // com.google.protobuf.k0.g.f.a
                public Object b(k0 k0Var) {
                    return k0.invokeOrDie(this.a, k0Var, new Object[0]);
                }

                @Override // com.google.protobuf.k0.g.f.a
                public Object c(b<?> bVar) {
                    return k0.invokeOrDie(this.b, bVar, new Object[0]);
                }

                @Override // com.google.protobuf.k0.g.f.a
                public int f(k0 k0Var) {
                    return ((Integer) k0.invokeOrDie(this.g, k0Var, new Object[0])).intValue();
                }

                @Override // com.google.protobuf.k0.g.f.a
                public void h(b<?> bVar, Object obj) {
                    k0.invokeOrDie(this.f, bVar, obj);
                }

                @Override // com.google.protobuf.k0.g.f.a
                public void i(b<?> bVar, int i, Object obj) {
                    k0.invokeOrDie(this.e, bVar, Integer.valueOf(i), obj);
                }

                @Override // com.google.protobuf.k0.g.f.a
                public Object j(b<?> bVar, int i) {
                    return k0.invokeOrDie(this.d, bVar, Integer.valueOf(i));
                }

                @Override // com.google.protobuf.k0.g.f.a
                public int k(b<?> bVar) {
                    return ((Integer) k0.invokeOrDie(this.h, bVar, new Object[0])).intValue();
                }

                @Override // com.google.protobuf.k0.g.f.a
                public Object l(k0 k0Var, int i) {
                    return k0.invokeOrDie(this.c, k0Var, Integer.valueOf(i));
                }
            }

            f(q.g gVar, String str, Class<? extends k0> cls, Class<? extends b<?>> cls2) {
                b bVar = new b(gVar, str, cls, cls2);
                this.a = bVar.c.getReturnType();
                this.b = q(bVar);
            }

            static a q(b bVar) {
                return bVar;
            }

            @Override // com.google.protobuf.k0.g.a
            public void a(b<?> bVar) {
                this.b.a(bVar);
            }

            @Override // com.google.protobuf.k0.g.a
            public Object b(k0 k0Var) {
                return this.b.b(k0Var);
            }

            @Override // com.google.protobuf.k0.g.a
            public Object c(b<?> bVar) {
                return this.b.c(bVar);
            }

            @Override // com.google.protobuf.k0.g.a
            public boolean d(k0 k0Var) {
                throw new UnsupportedOperationException("hasField() called on a repeated field.");
            }

            @Override // com.google.protobuf.k0.g.a
            public boolean e(b<?> bVar) {
                throw new UnsupportedOperationException("hasField() called on a repeated field.");
            }

            @Override // com.google.protobuf.k0.g.a
            public int f(k0 k0Var) {
                return this.b.f(k0Var);
            }

            @Override // com.google.protobuf.k0.g.a
            public void g(b<?> bVar, Object obj) {
                a(bVar);
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    h(bVar, it.next());
                }
            }

            @Override // com.google.protobuf.k0.g.a
            public void h(b<?> bVar, Object obj) {
                this.b.h(bVar, obj);
            }

            @Override // com.google.protobuf.k0.g.a
            public void i(b<?> bVar, int i, Object obj) {
                this.b.i(bVar, i, obj);
            }

            @Override // com.google.protobuf.k0.g.a
            public Object j(b<?> bVar, int i) {
                return this.b.j(bVar, i);
            }

            @Override // com.google.protobuf.k0.g.a
            public int k(b<?> bVar) {
                return this.b.k(bVar);
            }

            @Override // com.google.protobuf.k0.g.a
            public Object l(k0 k0Var, int i) {
                return this.b.l(k0Var, i);
            }

            @Override // com.google.protobuf.k0.g.a
            public Object m(k0 k0Var) {
                return b(k0Var);
            }

            @Override // com.google.protobuf.k0.g.a
            public h1.a n(b<?> bVar, int i) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }

            @Override // com.google.protobuf.k0.g.a
            public h1.a o(b<?> bVar) {
                throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            }

            @Override // com.google.protobuf.k0.g.a
            public h1.a p() {
                throw new UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.k0$g$g, reason: collision with other inner class name */
        private static final class C0011g extends f {
            private final Method c;
            private final Method d;

            C0011g(q.g gVar, String str, Class<? extends k0> cls, Class<? extends b<?>> cls2) {
                super(gVar, str, cls, cls2);
                this.c = k0.q(this.a, "newBuilder", new Class[0]);
                this.d = k0.q(cls2, "get" + str + "Builder", Integer.TYPE);
            }

            private Object r(Object obj) {
                return this.a.isInstance(obj) ? obj : ((h1.a) k0.invokeOrDie(this.c, null, new Object[0])).mergeFrom((h1) obj).build();
            }

            @Override // com.google.protobuf.k0.g.f, com.google.protobuf.k0.g.a
            public void h(b<?> bVar, Object obj) {
                super.h(bVar, r(obj));
            }

            @Override // com.google.protobuf.k0.g.f, com.google.protobuf.k0.g.a
            public void i(b<?> bVar, int i, Object obj) {
                super.i(bVar, i, r(obj));
            }

            @Override // com.google.protobuf.k0.g.f, com.google.protobuf.k0.g.a
            public h1.a n(b<?> bVar, int i) {
                return (h1.a) k0.invokeOrDie(this.d, bVar, Integer.valueOf(i));
            }

            @Override // com.google.protobuf.k0.g.f, com.google.protobuf.k0.g.a
            public h1.a p() {
                return (h1.a) k0.invokeOrDie(this.c, null, new Object[0]);
            }
        }

        private static final class h extends i {
            private final q.e f;
            private final Method g;
            private final Method h;
            private final boolean i;
            private Method j;
            private Method k;
            private Method l;

            h(q.g gVar, String str, Class<? extends k0> cls, Class<? extends b<?>> cls2, String str2) {
                super(gVar, str, cls, cls2, str2);
                this.f = gVar.p();
                this.g = k0.q(this.a, "valueOf", q.f.class);
                this.h = k0.q(this.a, "getValueDescriptor", new Class[0]);
                boolean zE = gVar.E();
                this.i = !zE;
                if (zE) {
                    return;
                }
                this.j = k0.q(cls, "get" + str + "Value", new Class[0]);
                this.k = k0.q(cls2, "get" + str + "Value", new Class[0]);
                this.l = k0.q(cls2, "set" + str + "Value", Integer.TYPE);
            }

            @Override // com.google.protobuf.k0.g.i, com.google.protobuf.k0.g.a
            public Object b(k0 k0Var) {
                if (!this.i) {
                    return k0.invokeOrDie(this.h, super.b(k0Var), new Object[0]);
                }
                return this.f.i(((Integer) k0.invokeOrDie(this.j, k0Var, new Object[0])).intValue());
            }

            @Override // com.google.protobuf.k0.g.i, com.google.protobuf.k0.g.a
            public Object c(b<?> bVar) {
                if (!this.i) {
                    return k0.invokeOrDie(this.h, super.c(bVar), new Object[0]);
                }
                return this.f.i(((Integer) k0.invokeOrDie(this.k, bVar, new Object[0])).intValue());
            }

            @Override // com.google.protobuf.k0.g.i, com.google.protobuf.k0.g.a
            public void g(b<?> bVar, Object obj) {
                if (this.i) {
                    k0.invokeOrDie(this.l, bVar, Integer.valueOf(((q.f) obj).getNumber()));
                } else {
                    super.g(bVar, k0.invokeOrDie(this.g, null, obj));
                }
            }
        }

        private static class i implements a {
            protected final Class<?> a;
            protected final q.g b;
            protected final boolean c;
            protected final boolean d;
            protected final a e;

            private interface a {
                void a(b<?> bVar);

                Object b(k0 k0Var);

                Object c(b<?> bVar);

                boolean d(k0 k0Var);

                boolean e(b<?> bVar);

                int f(k0 k0Var);

                void g(b<?> bVar, Object obj);

                int h(b<?> bVar);
            }

            private static final class b implements a {
                private final Method a;
                private final Method b;
                private final Method c;
                private final Method d;
                private final Method e;
                private final Method f;
                private final Method g;
                private final Method h;

                b(q.g gVar, String str, Class<? extends k0> cls, Class<? extends b<?>> cls2, String str2, boolean z, boolean z2) {
                    Method methodQ;
                    Method methodQ2;
                    Method methodQ3;
                    Method methodQ4 = k0.q(cls, "get" + str, new Class[0]);
                    this.a = methodQ4;
                    this.b = k0.q(cls2, "get" + str, new Class[0]);
                    this.c = k0.q(cls2, "set" + str, methodQ4.getReturnType());
                    Method methodQ5 = null;
                    if (z2) {
                        methodQ = k0.q(cls, "has" + str, new Class[0]);
                    } else {
                        methodQ = null;
                    }
                    this.d = methodQ;
                    if (z2) {
                        methodQ2 = k0.q(cls2, "has" + str, new Class[0]);
                    } else {
                        methodQ2 = null;
                    }
                    this.e = methodQ2;
                    this.f = k0.q(cls2, "clear" + str, new Class[0]);
                    if (z) {
                        methodQ3 = k0.q(cls, "get" + str2 + "Case", new Class[0]);
                    } else {
                        methodQ3 = null;
                    }
                    this.g = methodQ3;
                    if (z) {
                        methodQ5 = k0.q(cls2, "get" + str2 + "Case", new Class[0]);
                    }
                    this.h = methodQ5;
                }

                @Override // com.google.protobuf.k0.g.i.a
                public void a(b<?> bVar) {
                    k0.invokeOrDie(this.f, bVar, new Object[0]);
                }

                @Override // com.google.protobuf.k0.g.i.a
                public Object b(k0 k0Var) {
                    return k0.invokeOrDie(this.a, k0Var, new Object[0]);
                }

                @Override // com.google.protobuf.k0.g.i.a
                public Object c(b<?> bVar) {
                    return k0.invokeOrDie(this.b, bVar, new Object[0]);
                }

                @Override // com.google.protobuf.k0.g.i.a
                public boolean d(k0 k0Var) {
                    return ((Boolean) k0.invokeOrDie(this.d, k0Var, new Object[0])).booleanValue();
                }

                @Override // com.google.protobuf.k0.g.i.a
                public boolean e(b<?> bVar) {
                    return ((Boolean) k0.invokeOrDie(this.e, bVar, new Object[0])).booleanValue();
                }

                @Override // com.google.protobuf.k0.g.i.a
                public int f(k0 k0Var) {
                    return ((m0.c) k0.invokeOrDie(this.g, k0Var, new Object[0])).getNumber();
                }

                @Override // com.google.protobuf.k0.g.i.a
                public void g(b<?> bVar, Object obj) {
                    k0.invokeOrDie(this.c, bVar, obj);
                }

                @Override // com.google.protobuf.k0.g.i.a
                public int h(b<?> bVar) {
                    return ((m0.c) k0.invokeOrDie(this.h, bVar, new Object[0])).getNumber();
                }
            }

            i(q.g gVar, String str, Class<? extends k0> cls, Class<? extends b<?>> cls2, String str2) {
                boolean z = gVar.v() != null;
                this.c = z;
                boolean z2 = (gVar.a().p() == q.h.a.EDITIONS && gVar.y()) || gVar.a().p() == q.h.a.PROTO2 || gVar.x() || (!z && gVar.s() == q.g.b.MESSAGE);
                this.d = z2;
                b bVar = new b(gVar, str, cls, cls2, str2, z, z2);
                this.b = gVar;
                this.a = bVar.a.getReturnType();
                this.e = q(bVar);
            }

            static a q(b bVar) {
                return bVar;
            }

            @Override // com.google.protobuf.k0.g.a
            public void a(b<?> bVar) {
                this.e.a(bVar);
            }

            @Override // com.google.protobuf.k0.g.a
            public Object b(k0 k0Var) {
                return this.e.b(k0Var);
            }

            @Override // com.google.protobuf.k0.g.a
            public Object c(b<?> bVar) {
                return this.e.c(bVar);
            }

            @Override // com.google.protobuf.k0.g.a
            public boolean d(k0 k0Var) {
                if (this.d) {
                    return this.e.d(k0Var);
                }
                if (this.c) {
                    return this.e.f(k0Var) == this.b.getNumber();
                }
                return !b(k0Var).equals(this.b.o());
            }

            @Override // com.google.protobuf.k0.g.a
            public boolean e(b<?> bVar) {
                if (this.d) {
                    return this.e.e(bVar);
                }
                if (this.c) {
                    return this.e.h(bVar) == this.b.getNumber();
                }
                return !c(bVar).equals(this.b.o());
            }

            @Override // com.google.protobuf.k0.g.a
            public int f(k0 k0Var) {
                throw new UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
            }

            @Override // com.google.protobuf.k0.g.a
            public void g(b<?> bVar, Object obj) {
                this.e.g(bVar, obj);
            }

            @Override // com.google.protobuf.k0.g.a
            public void h(b<?> bVar, Object obj) {
                throw new UnsupportedOperationException("addRepeatedField() called on a singular field.");
            }

            @Override // com.google.protobuf.k0.g.a
            public void i(b<?> bVar, int i, Object obj) {
                throw new UnsupportedOperationException("setRepeatedField() called on a singular field.");
            }

            @Override // com.google.protobuf.k0.g.a
            public Object j(b<?> bVar, int i) {
                throw new UnsupportedOperationException("getRepeatedField() called on a singular field.");
            }

            @Override // com.google.protobuf.k0.g.a
            public int k(b<?> bVar) {
                throw new UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
            }

            @Override // com.google.protobuf.k0.g.a
            public Object l(k0 k0Var, int i) {
                throw new UnsupportedOperationException("getRepeatedField() called on a singular field.");
            }

            @Override // com.google.protobuf.k0.g.a
            public Object m(k0 k0Var) {
                return b(k0Var);
            }

            @Override // com.google.protobuf.k0.g.a
            public h1.a n(b<?> bVar, int i) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }

            @Override // com.google.protobuf.k0.g.a
            public h1.a o(b<?> bVar) {
                throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            }

            @Override // com.google.protobuf.k0.g.a
            public h1.a p() {
                throw new UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
            }
        }

        private static final class j extends i {
            private final Method f;
            private final Method g;

            j(q.g gVar, String str, Class<? extends k0> cls, Class<? extends b<?>> cls2, String str2) {
                super(gVar, str, cls, cls2, str2);
                this.f = k0.q(this.a, "newBuilder", new Class[0]);
                this.g = k0.q(cls2, "get" + str + "Builder", new Class[0]);
            }

            private Object r(Object obj) {
                return this.a.isInstance(obj) ? obj : ((h1.a) k0.invokeOrDie(this.f, null, new Object[0])).mergeFrom((h1) obj).buildPartial();
            }

            @Override // com.google.protobuf.k0.g.i, com.google.protobuf.k0.g.a
            public void g(b<?> bVar, Object obj) {
                super.g(bVar, r(obj));
            }

            @Override // com.google.protobuf.k0.g.i, com.google.protobuf.k0.g.a
            public h1.a o(b<?> bVar) {
                return (h1.a) k0.invokeOrDie(this.g, bVar, new Object[0]);
            }

            @Override // com.google.protobuf.k0.g.i, com.google.protobuf.k0.g.a
            public h1.a p() {
                return (h1.a) k0.invokeOrDie(this.f, null, new Object[0]);
            }
        }

        private static final class k extends i {
            private final Method f;
            private final Method g;

            k(q.g gVar, String str, Class<? extends k0> cls, Class<? extends b<?>> cls2, String str2) {
                super(gVar, str, cls, cls2, str2);
                this.f = k0.q(cls, "get" + str + "Bytes", new Class[0]);
                this.g = k0.q(cls2, "set" + str + "Bytes", com.google.protobuf.j.class);
            }

            @Override // com.google.protobuf.k0.g.i, com.google.protobuf.k0.g.a
            public void g(b<?> bVar, Object obj) {
                if (obj instanceof com.google.protobuf.j) {
                    k0.invokeOrDie(this.g, bVar, obj);
                } else {
                    super.g(bVar, obj);
                }
            }

            @Override // com.google.protobuf.k0.g.i, com.google.protobuf.k0.g.a
            public Object m(k0 k0Var) {
                return k0.invokeOrDie(this.f, k0Var, new Object[0]);
            }
        }

        private static class l implements c {
            private final q.g a;

            l(q.b bVar, int i) {
                this.a = bVar.o().get(i).l().get(0);
            }

            @Override // com.google.protobuf.k0.g.c
            public void a(b<?> bVar) {
                bVar.clearField(this.a);
            }

            @Override // com.google.protobuf.k0.g.c
            public q.g b(k0 k0Var) {
                if (k0Var.hasField(this.a)) {
                    return this.a;
                }
                return null;
            }

            @Override // com.google.protobuf.k0.g.c
            public q.g c(b<?> bVar) {
                if (bVar.hasField(this.a)) {
                    return this.a;
                }
                return null;
            }

            @Override // com.google.protobuf.k0.g.c
            public boolean d(k0 k0Var) {
                return k0Var.hasField(this.a);
            }

            @Override // com.google.protobuf.k0.g.c
            public boolean e(b<?> bVar) {
                return bVar.hasField(this.a);
            }
        }

        public g(q.b bVar, String[] strArr) {
            this.a = bVar;
            this.c = strArr;
            this.b = new a[bVar.k().size()];
            this.d = new c[bVar.o().size()];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public a e(q.g gVar) {
            if (gVar.l() != this.a) {
                throw new IllegalArgumentException("FieldDescriptor does not match message type.");
            }
            if (gVar.z()) {
                throw new IllegalArgumentException("This type does not have extensions.");
            }
            return this.b[gVar.r()];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public c f(q.l lVar) {
            if (lVar.j() == this.a) {
                return this.d[lVar.o()];
            }
            throw new IllegalArgumentException("OneofDescriptor does not match message type.");
        }

        public g d(Class<? extends k0> cls, Class<? extends b<?>> cls2) {
            if (this.e) {
                return this;
            }
            synchronized (this) {
                try {
                    if (this.e) {
                        return this;
                    }
                    int length = this.b.length;
                    int i2 = 0;
                    while (true) {
                        String str = null;
                        if (i2 >= length) {
                            break;
                        }
                        q.g gVar = this.a.k().get(i2);
                        if (gVar.k() != null) {
                            int iO = gVar.k().o() + length;
                            String[] strArr = this.c;
                            if (iO < strArr.length) {
                                str = strArr[iO];
                            }
                        }
                        String str2 = str;
                        if (gVar.isRepeated()) {
                            if (gVar.s() == q.g.b.MESSAGE) {
                                if (gVar.A()) {
                                    this.b[i2] = new b(gVar, cls);
                                } else {
                                    this.b[i2] = new C0011g(gVar, this.c[i2], cls, cls2);
                                }
                            } else if (gVar.s() == q.g.b.ENUM) {
                                this.b[i2] = new e(gVar, this.c[i2], cls, cls2);
                            } else {
                                this.b[i2] = new f(gVar, this.c[i2], cls, cls2);
                            }
                        } else if (gVar.s() == q.g.b.MESSAGE) {
                            this.b[i2] = new j(gVar, this.c[i2], cls, cls2, str2);
                        } else if (gVar.s() == q.g.b.ENUM) {
                            this.b[i2] = new h(gVar, this.c[i2], cls, cls2, str2);
                        } else if (gVar.s() == q.g.b.STRING) {
                            this.b[i2] = new k(gVar, this.c[i2], cls, cls2, str2);
                        } else {
                            this.b[i2] = new i(gVar, this.c[i2], cls, cls2, str2);
                        }
                        i2++;
                    }
                    for (int i3 = 0; i3 < this.a.o().size(); i3++) {
                        if (i3 < this.a.q().size()) {
                            this.d[i3] = new d(this.a, i3, this.c[i3 + length], cls, cls2);
                        } else {
                            this.d[i3] = new l(this.a, i3);
                        }
                    }
                    this.e = true;
                    this.c = null;
                    return this;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    protected static final class h {
        static final h a = new h();

        private h() {
        }
    }

    protected k0() {
        this.unknownFields = x2.c();
    }

    protected static <M extends h1> M A(y1<M> y1Var, InputStream inputStream) throws IOException {
        try {
            return y1Var.k(inputStream);
        } catch (n0 e2) {
            throw e2.n();
        }
    }

    protected static <M extends h1> M B(y1<M> y1Var, InputStream inputStream, z zVar) throws IOException {
        try {
            return y1Var.e(inputStream, zVar);
        } catch (n0 e2) {
            throw e2.n();
        }
    }

    protected static <M extends h1> M C(y1<M> y1Var, k kVar) throws IOException {
        try {
            return y1Var.d(kVar);
        } catch (n0 e2) {
            throw e2.n();
        }
    }

    protected static <M extends h1> M D(y1<M> y1Var, k kVar, z zVar) throws IOException {
        try {
            return y1Var.f(kVar, zVar);
        } catch (n0 e2) {
            throw e2.n();
        }
    }

    protected static <M extends h1> M E(y1<M> y1Var, InputStream inputStream) throws IOException {
        try {
            return y1Var.g(inputStream);
        } catch (n0 e2) {
            throw e2.n();
        }
    }

    protected static <M extends h1> M F(y1<M> y1Var, InputStream inputStream, z zVar) throws IOException {
        try {
            return y1Var.h(inputStream, zVar);
        } catch (n0 e2) {
            throw e2.n();
        }
    }

    protected static <V> void G(m mVar, a1<Integer, V> a1Var, y0<Integer, V> y0Var, int i) throws IOException {
        Map<Integer, V> mapL = a1Var.l();
        if (!mVar.f0()) {
            H(mVar, mapL, y0Var, i);
            return;
        }
        int size = mapL.size();
        int[] iArr = new int[size];
        Iterator<Integer> it = mapL.keySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            iArr[i2] = it.next().intValue();
            i2++;
        }
        Arrays.sort(iArr);
        for (int i3 = 0; i3 < size; i3++) {
            int i4 = iArr[i3];
            mVar.J0(i, y0Var.newBuilderForType().A(Integer.valueOf(i4)).C(mapL.get(Integer.valueOf(i4))).build());
        }
    }

    private static <K, V> void H(m mVar, Map<K, V> map, y0<K, V> y0Var, int i) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            mVar.J0(i, y0Var.newBuilderForType().A(entry.getKey()).C(entry.getValue()).build());
        }
    }

    protected static <V> void I(m mVar, a1<String, V> a1Var, y0<String, V> y0Var, int i) throws IOException {
        Map<String, V> mapL = a1Var.l();
        if (!mVar.f0()) {
            H(mVar, mapL, y0Var, i);
            return;
        }
        String[] strArr = (String[]) mapL.keySet().toArray(new String[mapL.size()]);
        Arrays.sort(strArr);
        for (String str : strArr) {
            mVar.J0(i, y0Var.newBuilderForType().A(str).C(mapL.get(str)).build());
        }
    }

    protected static void J(m mVar, int i, Object obj) throws IOException {
        if (obj instanceof String) {
            mVar.W0(i, (String) obj);
        } else {
            mVar.p0(i, (j) obj);
        }
    }

    protected static m0.g emptyIntList() {
        return l0.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object invokeOrDie(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e2) {
            throw new IllegalStateException("Couldn't use Java reflection to implement protocol message reflection.", e2);
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new IllegalStateException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static int l(int i, Object obj) {
        return obj instanceof String ? m.U(i, (String) obj) : m.h(i, (j) obj);
    }

    protected static int m(Object obj) {
        return obj instanceof String ? m.V((String) obj) : m.i((j) obj);
    }

    protected static m0.g mutableCopy(m0.g gVar) {
        return (m0.g) w(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0066  */
    public Map<q.g, Object> n(boolean z) {
        TreeMap treeMap = new TreeMap();
        List<q.g> listK = r().a.k();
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
                        treeMap.put(oneofFieldDescriptor, p(oneofFieldDescriptor));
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

    /* JADX INFO: Access modifiers changed from: private */
    public static Method q(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e2) {
            throw new IllegalStateException("Generated message class \"" + cls.getName() + "\" missing method \"" + str + "\".", e2);
        }
    }

    protected static boolean v(Object obj) {
        return obj instanceof String ? ((String) obj).isEmpty() : ((j) obj).isEmpty();
    }

    protected static <ListT extends m0.j<?>> ListT w(ListT listt) {
        return (ListT) x(listt, 0);
    }

    protected static <ListT extends m0.j<?>> ListT x(ListT listt, int i) {
        int size = listt.size();
        if (i <= size) {
            i = size * 2;
        }
        if (i <= 0) {
            i = 10;
        }
        return (ListT) listt.b2(i);
    }

    @Override // com.google.protobuf.a
    protected h1.a g(com.google.protobuf.a.b bVar) {
        return y(new a(bVar));
    }

    @Override // com.google.protobuf.n1
    public Map<q.g, Object> getAllFields() {
        return Collections.unmodifiableMap(n(false));
    }

    @Override // com.google.protobuf.n1
    public q.b getDescriptorForType() {
        return r().a;
    }

    @Override // com.google.protobuf.n1
    public Object getField(q.g gVar) {
        return r().e(gVar).b(this);
    }

    @Override // com.google.protobuf.a
    public q.g getOneofFieldDescriptor(q.l lVar) {
        return r().f(lVar).b(this);
    }

    @Override // com.google.protobuf.k1
    public y1<? extends k0> getParserForType() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    public Object getRepeatedField(q.g gVar, int i) {
        return r().e(gVar).l(this, i);
    }

    public int getRepeatedFieldCount(q.g gVar) {
        return r().e(gVar).f(this);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.k1
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iE = o1.e(this, o());
        this.memoizedSize = iE;
        return iE;
    }

    @Override // com.google.protobuf.n1
    public x2 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.google.protobuf.n1
    public boolean hasField(q.g gVar) {
        return r().e(gVar).d(this);
    }

    @Override // com.google.protobuf.a
    public boolean hasOneof(q.l lVar) {
        return r().f(lVar).d(this);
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

    Map<q.g, Object> o() {
        return Collections.unmodifiableMap(n(true));
    }

    Object p(q.g gVar) {
        return r().e(gVar).m(this);
    }

    protected abstract g r();

    @Deprecated
    protected a1 s(int i) {
        throw new IllegalArgumentException("No map fields found in " + getClass().getName());
    }

    protected c1 t(int i) {
        return s(i);
    }

    protected Object writeReplace() throws ObjectStreamException {
        return new GeneratedMessageLite.f(this);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.k1
    public void writeTo(m mVar) throws IOException {
        o1.l(this, o(), mVar, false);
    }

    protected abstract h1.a y(c cVar);

    protected Object z(h hVar) {
        throw new UnsupportedOperationException("This method must be overridden by the subclass.");
    }

    public static abstract class e<MessageT extends e<MessageT>> extends k0 implements f<MessageT> {
        private static final long serialVersionUID = 1;
        private final f0<q.g> b;

        protected class a {
            private final Iterator<Map.Entry<q.g, Object>> a;
            private Map.Entry<q.g, Object> b;
            private final boolean c;

            /* synthetic */ a(e eVar, boolean z, a aVar) {
                this(z);
            }

            public void a(int i, m mVar) throws IOException {
                while (true) {
                    Map.Entry<q.g, Object> entry = this.b;
                    if (entry == null || entry.getKey().getNumber() >= i) {
                        return;
                    }
                    q.g key = this.b.getKey();
                    if (!this.c || key.getLiteJavaType() != e3.c.MESSAGE || key.isRepeated()) {
                        f0.Q(key, this.b.getValue(), mVar);
                    } else if (this.b instanceof r0.b) {
                        mVar.N0(key.getNumber(), ((r0.b) this.b).a().f());
                    } else {
                        mVar.M0(key.getNumber(), (h1) this.b.getValue());
                    }
                    if (this.a.hasNext()) {
                        this.b = this.a.next();
                    } else {
                        this.b = null;
                    }
                }
            }

            private a(boolean z) {
                Iterator<Map.Entry<q.g, Object>> itF = e.this.b.F();
                this.a = itF;
                if (itF.hasNext()) {
                    this.b = itF.next();
                }
                this.c = z;
            }
        }

        protected e() {
            this.b = f0.K();
        }

        private void S(q.g gVar) {
            if (gVar.l() != getDescriptorForType()) {
                throw new IllegalArgumentException("FieldDescriptor does not match message type.");
            }
        }

        protected boolean M() {
            return this.b.B();
        }

        protected int N() {
            return this.b.w();
        }

        protected Map<q.g, Object> O() {
            return this.b.q();
        }

        protected e<MessageT>.a R() {
            return new a(this, false, null);
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.n1
        public Map<q.g, Object> getAllFields() {
            Map mapN = n(false);
            mapN.putAll(O());
            return Collections.unmodifiableMap(mapN);
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.n1
        public Object getField(q.g gVar) {
            if (!gVar.z()) {
                return super.getField(gVar);
            }
            S(gVar);
            Object objR = this.b.r(gVar);
            if (objR != null) {
                return objR;
            }
            if (gVar.isRepeated()) {
                return Collections.EMPTY_LIST;
            }
            return gVar.s() == q.g.b.MESSAGE ? s.m(gVar.t()) : gVar.o();
        }

        @Override // com.google.protobuf.k0
        public Object getRepeatedField(q.g gVar, int i) {
            if (!gVar.z()) {
                return super.getRepeatedField(gVar, i);
            }
            S(gVar);
            return this.b.u(gVar, i);
        }

        @Override // com.google.protobuf.k0
        public int getRepeatedFieldCount(q.g gVar) {
            if (!gVar.z()) {
                return super.getRepeatedFieldCount(gVar);
            }
            S(gVar);
            return this.b.v(gVar);
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.n1
        public boolean hasField(q.g gVar) {
            if (!gVar.z()) {
                return super.hasField(gVar);
            }
            S(gVar);
            return this.b.y(gVar);
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
        public boolean isInitialized() {
            return super.isInitialized() && M();
        }

        @Override // com.google.protobuf.k0
        public Map<q.g, Object> o() {
            Map mapN = n(false);
            mapN.putAll(O());
            return Collections.unmodifiableMap(mapN);
        }

        protected e(d<MessageT, ?> dVar) {
            super(dVar);
            this.b = dVar.F();
        }
    }

    protected k0(b<?> bVar) {
        this.unknownFields = bVar.getUnknownFields();
    }
}
