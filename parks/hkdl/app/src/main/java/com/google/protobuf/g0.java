package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
abstract class g0 {
    private static final g0 a;
    private static final g0 b;

    private static final class b extends g0 {
        private static final Class<?> c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

        private b() {
            super();
        }

        static <E> List<E> f(Object obj, long j) {
            return (List) q1.C(obj, j);
        }

        private static <L> List<L> g(Object obj, long j, int i) {
            List<L> listB2;
            List<L> listF = f(obj, j);
            if (listF.isEmpty()) {
                if (listF instanceof f0) {
                    listB2 = new e0(i);
                } else {
                    listB2 = ((listF instanceof z0) && (listF instanceof z.i)) ? ((z.i) listF).b2(i) : new ArrayList<>(i);
                }
                q1.R(obj, j, listB2);
                return listB2;
            }
            if (c.isAssignableFrom(listF.getClass())) {
                ArrayList arrayList = new ArrayList(listF.size() + i);
                arrayList.addAll(listF);
                q1.R(obj, j, arrayList);
                return arrayList;
            }
            if (listF instanceof p1) {
                e0 e0Var = new e0(listF.size() + i);
                e0Var.addAll((p1) listF);
                q1.R(obj, j, e0Var);
                return e0Var;
            }
            if ((listF instanceof z0) && (listF instanceof z.i)) {
                z.i iVar = (z.i) listF;
                if (!iVar.l()) {
                    z.i iVarB2 = iVar.b2(listF.size() + i);
                    q1.R(obj, j, iVarB2);
                    return iVarB2;
                }
            }
            return listF;
        }

        @Override // com.google.protobuf.g0
        void c(Object obj, long j) {
            Object objUnmodifiableList;
            List list = (List) q1.C(obj, j);
            if (list instanceof f0) {
                objUnmodifiableList = ((f0) list).getUnmodifiableView();
            } else {
                if (c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof z0) && (list instanceof z.i)) {
                    z.i iVar = (z.i) list;
                    if (iVar.l()) {
                        iVar.k();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            q1.R(obj, j, objUnmodifiableList);
        }

        @Override // com.google.protobuf.g0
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
            q1.R(obj, j, listF);
        }

        @Override // com.google.protobuf.g0
        <L> List<L> e(Object obj, long j) {
            return g(obj, j, 10);
        }
    }

    private static final class c extends g0 {
        private c() {
            super();
        }

        static <E> z.i<E> f(Object obj, long j) {
            return (z.i) q1.C(obj, j);
        }

        @Override // com.google.protobuf.g0
        void c(Object obj, long j) {
            f(obj, j).k();
        }

        @Override // com.google.protobuf.g0
        <E> void d(Object obj, Object obj2, long j) {
            z.i iVarF = f(obj, j);
            z.i iVarF2 = f(obj2, j);
            int size = iVarF.size();
            int size2 = iVarF2.size();
            if (size > 0 && size2 > 0) {
                if (!iVarF.l()) {
                    iVarF = iVarF.b2(size2 + size);
                }
                iVarF.addAll(iVarF2);
            }
            if (size > 0) {
                iVarF2 = iVarF;
            }
            q1.R(obj, j, iVarF2);
        }

        @Override // com.google.protobuf.g0
        <L> List<L> e(Object obj, long j) {
            z.i iVarF = f(obj, j);
            if (iVarF.l()) {
                return iVarF;
            }
            int size = iVarF.size();
            z.i iVarB2 = iVarF.b2(size == 0 ? 10 : size * 2);
            q1.R(obj, j, iVarB2);
            return iVarB2;
        }
    }

    static {
        a = new b();
        b = new c();
    }

    static g0 a() {
        return a;
    }

    static g0 b() {
        return b;
    }

    abstract void c(Object obj, long j);

    abstract <L> void d(Object obj, Object obj2, long j);

    abstract <L> List<L> e(Object obj, long j);

    private g0() {
    }
}
