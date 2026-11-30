package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
abstract class v0 {
    private static final v0 a;
    private static final v0 b;

    private static final class b extends v0 {
        private static final Class<?> c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

        private b() {
            super();
        }

        static <E> List<E> f(Object obj, long j) {
            return (List) c3.G(obj, j);
        }

        private static <L> List<L> g(Object obj, long j, int i) {
            List<L> listB2;
            List<L> listF = f(obj, j);
            if (listF.isEmpty()) {
                if (listF instanceof u0) {
                    listB2 = new t0(i);
                } else {
                    listB2 = ((listF instanceof z1) && (listF instanceof m0.j)) ? ((m0.j) listF).b2(i) : new ArrayList<>(i);
                }
                c3.X(obj, j, listB2);
                return listB2;
            }
            if (c.isAssignableFrom(listF.getClass())) {
                ArrayList arrayList = new ArrayList(listF.size() + i);
                arrayList.addAll(listF);
                c3.X(obj, j, arrayList);
                return arrayList;
            }
            if (listF instanceof b3) {
                t0 t0Var = new t0(listF.size() + i);
                t0Var.addAll((b3) listF);
                c3.X(obj, j, t0Var);
                return t0Var;
            }
            if ((listF instanceof z1) && (listF instanceof m0.j)) {
                m0.j jVar = (m0.j) listF;
                if (!jVar.isModifiable()) {
                    m0.j jVarB2 = jVar.b2(listF.size() + i);
                    c3.X(obj, j, jVarB2);
                    return jVarB2;
                }
            }
            return listF;
        }

        @Override // com.google.protobuf.v0
        void c(Object obj, long j) {
            Object objUnmodifiableList;
            List list = (List) c3.G(obj, j);
            if (list instanceof u0) {
                objUnmodifiableList = ((u0) list).getUnmodifiableView();
            } else {
                if (c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof z1) && (list instanceof m0.j)) {
                    m0.j jVar = (m0.j) list;
                    if (jVar.isModifiable()) {
                        jVar.n();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            c3.X(obj, j, objUnmodifiableList);
        }

        @Override // com.google.protobuf.v0
        <E> void d(Object obj, Object obj2, long j) {
            List listF = f(obj2, j);
            List listG = g(obj, j, listF.size());
            int size = listG.size();
            int size2 = listF.size();
            if (size > 0 && size2 > 0) {
                listG.addAll(listF);
            }
            if (size > 0) {
                listF = listG;
            }
            c3.X(obj, j, listF);
        }

        @Override // com.google.protobuf.v0
        <L> List<L> e(Object obj, long j) {
            return g(obj, j, 10);
        }
    }

    private static final class c extends v0 {
        private c() {
            super();
        }

        static <E> m0.j<E> f(Object obj, long j) {
            return (m0.j) c3.G(obj, j);
        }

        @Override // com.google.protobuf.v0
        void c(Object obj, long j) {
            f(obj, j).n();
        }

        @Override // com.google.protobuf.v0
        <E> void d(Object obj, Object obj2, long j) {
            m0.j jVarF = f(obj, j);
            m0.j jVarF2 = f(obj2, j);
            int size = jVarF.size();
            int size2 = jVarF2.size();
            if (size > 0 && size2 > 0) {
                if (!jVarF.isModifiable()) {
                    jVarF = jVarF.b2(size2 + size);
                }
                jVarF.addAll(jVarF2);
            }
            if (size > 0) {
                jVarF2 = jVarF;
            }
            c3.X(obj, j, jVarF2);
        }

        @Override // com.google.protobuf.v0
        <L> List<L> e(Object obj, long j) {
            m0.j jVarF = f(obj, j);
            if (jVarF.isModifiable()) {
                return jVarF;
            }
            int size = jVarF.size();
            m0.j jVarB2 = jVarF.b2(size == 0 ? 10 : size * 2);
            c3.X(obj, j, jVarB2);
            return jVarB2;
        }
    }

    static {
        a = new b();
        b = new c();
    }

    static v0 a() {
        return a;
    }

    static v0 b() {
        return b;
    }

    abstract void c(Object obj, long j);

    abstract <L> void d(Object obj, Object obj2, long j);

    abstract <L> List<L> e(Object obj, long j);

    private v0() {
    }
}
