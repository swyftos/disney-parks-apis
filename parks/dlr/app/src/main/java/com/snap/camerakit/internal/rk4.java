package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rk4 {
    public final ThreadLocal a = new ThreadLocal();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final ge2 c;
    public final qr1 d;
    public final List e;
    public final boolean f;

    static {
        new np5(Object.class);
    }

    public rk4(c cVar, v9 v9Var, HashMap map, boolean z, boolean z2, boolean z3, k72 k72Var, ArrayList arrayList, ky1 ky1Var, ky1 ky1Var2) {
        gx2 gx2Var;
        ge2 ge2Var = new ge2(map);
        this.c = ge2Var;
        this.f = z2;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(yy3.A);
        if (ky1Var == ky1.DOUBLE) {
            gx2Var = ci3.c;
        } else {
            gx2 gx2Var2 = ci3.c;
            gx2Var = new gx2(ky1Var);
        }
        arrayList2.add(gx2Var);
        arrayList2.add(cVar);
        arrayList2.addAll(arrayList);
        arrayList2.add(yy3.q);
        arrayList2.add(yy3.g);
        arrayList2.add(yy3.d);
        arrayList2.add(yy3.e);
        arrayList2.add(yy3.f);
        va0 qc3Var = k72Var == k72.DEFAULT ? yy3.k : new qc3();
        arrayList2.add(new v00(Long.TYPE, Long.class, qc3Var));
        arrayList2.add(new v00(Double.TYPE, Double.class, z3 ? yy3.m : new ss2()));
        arrayList2.add(new v00(Float.TYPE, Float.class, z3 ? yy3.l : new p23()));
        arrayList2.add(ky1Var2 == ky1.LAZILY_PARSED_NUMBER ? k40.b : new gj(new k40(ky1Var2)));
        arrayList2.add(yy3.h);
        arrayList2.add(yy3.i);
        arrayList2.add(new mq(AtomicLong.class, new p00(new nn3(qc3Var))));
        arrayList2.add(new mq(AtomicLongArray.class, new p00(new rx3(qc3Var))));
        arrayList2.add(yy3.j);
        arrayList2.add(yy3.n);
        arrayList2.add(yy3.r);
        arrayList2.add(yy3.s);
        arrayList2.add(new mq(BigDecimal.class, yy3.o));
        arrayList2.add(new mq(BigInteger.class, yy3.p));
        arrayList2.add(yy3.t);
        arrayList2.add(yy3.u);
        arrayList2.add(yy3.w);
        arrayList2.add(yy3.x);
        arrayList2.add(yy3.z);
        arrayList2.add(yy3.v);
        arrayList2.add(yy3.b);
        arrayList2.add(h25.b);
        arrayList2.add(yy3.y);
        if (y2.a) {
            arrayList2.add(y2.e);
            arrayList2.add(y2.d);
            arrayList2.add(y2.f);
        }
        arrayList2.add(ku1.c);
        arrayList2.add(yy3.a);
        arrayList2.add(new xo4(ge2Var));
        arrayList2.add(new k23(ge2Var, z));
        qr1 qr1Var = new qr1(ge2Var);
        this.d = qr1Var;
        arrayList2.add(qr1Var);
        arrayList2.add(yy3.B);
        arrayList2.add(new lo3(ge2Var, v9Var, cVar, qr1Var));
        this.e = Collections.unmodifiableList(arrayList2);
    }

    public final va0 a(np5 np5Var) {
        boolean z;
        va0 va0Var = (va0) this.b.get(np5Var);
        if (va0Var != null) {
            return va0Var;
        }
        Map map = (Map) this.a.get();
        if (map == null) {
            map = new HashMap();
            this.a.set(map);
            z = true;
        } else {
            z = false;
        }
        m84 m84Var = (m84) map.get(np5Var);
        if (m84Var != null) {
            return m84Var;
        }
        try {
            m84 m84Var2 = new m84();
            map.put(np5Var, m84Var2);
            Iterator it = this.e.iterator();
            while (it.hasNext()) {
                va0 va0VarA = ((tk0) it.next()).a(this, np5Var);
                if (va0VarA != null) {
                    if (m84Var2.a != null) {
                        throw new AssertionError();
                    }
                    m84Var2.a = va0VarA;
                    this.b.put(np5Var, va0VarA);
                    map.remove(np5Var);
                    if (z) {
                        this.a.remove();
                    }
                    return va0VarA;
                }
            }
            throw new IllegalArgumentException("GSON (2.8.9) cannot handle " + np5Var);
        } catch (Throwable th) {
            map.remove(np5Var);
            if (z) {
                this.a.remove();
            }
            throw th;
        }
    }

    public final Object b(Reader reader, Type type) {
        Object objA;
        yx4 yx4Var = new yx4(reader);
        boolean z = true;
        yx4Var.b = true;
        try {
            try {
                try {
                    yx4Var.q();
                    try {
                        objA = a(new np5(type)).a(yx4Var);
                    } catch (EOFException e) {
                        e = e;
                        z = false;
                        if (!z) {
                            throw new sr5(e);
                        }
                        objA = null;
                    }
                } catch (EOFException e2) {
                    e = e2;
                }
                yx4Var.b = false;
                if (objA != null) {
                    try {
                        if (yx4Var.q() != u16.END_DOCUMENT) {
                            throw new rl2("JSON document was not fully consumed.");
                        }
                    } catch (jt4 e3) {
                        throw new sr5(e3);
                    } catch (IOException e4) {
                        throw new rl2(e4);
                    }
                }
                return objA;
            } catch (IOException e5) {
                throw new sr5(e5);
            } catch (AssertionError e6) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.9): " + e6.getMessage());
                assertionError.initCause(e6);
                throw assertionError;
            } catch (IllegalStateException e7) {
                throw new sr5(e7);
            }
        } catch (Throwable th) {
            yx4Var.b = false;
            throw th;
        }
    }

    public final String c(Object obj) {
        Class<?> cls = obj.getClass();
        StringWriter stringWriter = new StringWriter();
        try {
            jd0 jd0Var = new jd0(stringWriter);
            jd0Var.h = false;
            d(obj, cls, jd0Var);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new rl2(e);
        }
    }

    public final void d(Object obj, Class cls, jd0 jd0Var) {
        va0 va0VarA = a(new np5(cls));
        boolean z = jd0Var.e;
        jd0Var.e = true;
        boolean z2 = jd0Var.f;
        jd0Var.f = this.f;
        boolean z3 = jd0Var.h;
        jd0Var.h = false;
        try {
            try {
                try {
                    va0VarA.b(jd0Var, obj);
                    jd0Var.e = z;
                    jd0Var.f = z2;
                    jd0Var.h = z3;
                } catch (IOException e) {
                    throw new rl2(e);
                }
            } catch (AssertionError e2) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.9): " + e2.getMessage());
                assertionError.initCause(e2);
                throw assertionError;
            }
        } catch (Throwable th) {
            jd0Var.e = z;
            jd0Var.f = z2;
            jd0Var.h = z3;
            throw th;
        }
    }

    public final String toString() {
        return "{serializeNulls:false,factories:" + this.e + ",instanceCreators:" + this.c + Constants.URL_TOKEN_CHARACTER_END;
    }
}
