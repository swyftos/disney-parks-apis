package com.snap.camerakit.internal;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d3 extends AbstractMap implements Serializable {
    public static final pi4 h = new pi4();
    public static final /* synthetic */ boolean i = true;
    public final Comparator a;
    public m66 b;
    public int c;
    public int d;
    public final m66 e;
    public r25 f;
    public nm5 g;

    public d3() {
        pi4 pi4Var = h;
        this.c = 0;
        this.d = 0;
        this.e = new m66();
        this.a = pi4Var;
    }

    public final m66 b(Object obj) {
        if (obj != null) {
            try {
                return c(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    public final m66 c(Object obj, boolean z) {
        int iCompareTo;
        m66 m66Var;
        Comparator comparator = this.a;
        m66 m66Var2 = this.b;
        if (m66Var2 != null) {
            Comparable comparable = comparator == h ? (Comparable) obj : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(m66Var2.f) : comparator.compare(obj, m66Var2.f);
                if (iCompareTo == 0) {
                    return m66Var2;
                }
                m66 m66Var3 = iCompareTo < 0 ? m66Var2.b : m66Var2.c;
                if (m66Var3 == null) {
                    break;
                }
                m66Var2 = m66Var3;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z) {
            return null;
        }
        m66 m66Var4 = this.e;
        if (m66Var2 != null) {
            m66Var = new m66(m66Var2, obj, m66Var4, m66Var4.e);
            if (iCompareTo < 0) {
                m66Var2.b = m66Var;
            } else {
                m66Var2.c = m66Var;
            }
            h(m66Var2, true);
        } else {
            if (comparator == h && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            m66Var = new m66(m66Var2, obj, m66Var4, m66Var4.e);
            this.b = m66Var;
        }
        this.c++;
        this.d++;
        return m66Var;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.b = null;
        this.c = 0;
        this.d++;
        m66 m66Var = this.e;
        m66Var.e = m66Var;
        m66Var.d = m66Var;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return b(obj) != null;
    }

    public final void d(m66 m66Var) {
        m66 m66Var2 = m66Var.b;
        m66 m66Var3 = m66Var.c;
        m66 m66Var4 = m66Var3.b;
        m66 m66Var5 = m66Var3.c;
        m66Var.c = m66Var4;
        if (m66Var4 != null) {
            m66Var4.a = m66Var;
        }
        e(m66Var, m66Var3);
        m66Var3.b = m66Var;
        m66Var.a = m66Var3;
        int iMax = Math.max(m66Var2 != null ? m66Var2.h : 0, m66Var4 != null ? m66Var4.h : 0) + 1;
        m66Var.h = iMax;
        m66Var3.h = Math.max(iMax, m66Var5 != null ? m66Var5.h : 0) + 1;
    }

    public final void e(m66 m66Var, m66 m66Var2) {
        m66 m66Var3 = m66Var.a;
        m66Var.a = null;
        if (m66Var2 != null) {
            m66Var2.a = m66Var3;
        }
        if (m66Var3 == null) {
            this.b = m66Var2;
            return;
        }
        if (m66Var3.b == m66Var) {
            m66Var3.b = m66Var2;
        } else {
            if (!i && m66Var3.c != m66Var) {
                throw new AssertionError();
            }
            m66Var3.c = m66Var2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        r25 r25Var = this.f;
        if (r25Var != null) {
            return r25Var;
        }
        r25 r25Var2 = new r25(this);
        this.f = r25Var2;
        return r25Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        m66 m66VarB = b(obj);
        if (m66VarB != null) {
            return m66VarB.g;
        }
        return null;
    }

    public final void h(m66 m66Var, boolean z) {
        while (m66Var != null) {
            m66 m66Var2 = m66Var.b;
            m66 m66Var3 = m66Var.c;
            int i2 = m66Var2 != null ? m66Var2.h : 0;
            int i3 = m66Var3 != null ? m66Var3.h : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                m66 m66Var4 = m66Var3.b;
                m66 m66Var5 = m66Var3.c;
                int i5 = (m66Var4 != null ? m66Var4.h : 0) - (m66Var5 != null ? m66Var5.h : 0);
                if (i5 == -1 || (i5 == 0 && !z)) {
                    d(m66Var);
                } else {
                    if (!i && i5 != 1) {
                        throw new AssertionError();
                    }
                    i(m66Var3);
                    d(m66Var);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 2) {
                m66 m66Var6 = m66Var2.b;
                m66 m66Var7 = m66Var2.c;
                int i6 = (m66Var6 != null ? m66Var6.h : 0) - (m66Var7 != null ? m66Var7.h : 0);
                if (i6 == 1 || (i6 == 0 && !z)) {
                    i(m66Var);
                } else {
                    if (!i && i6 != -1) {
                        throw new AssertionError();
                    }
                    d(m66Var2);
                    i(m66Var);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 0) {
                m66Var.h = i2 + 1;
                if (z) {
                    return;
                }
            } else {
                if (!i && i4 != -1 && i4 != 1) {
                    throw new AssertionError();
                }
                m66Var.h = Math.max(i2, i3) + 1;
                if (!z) {
                    return;
                }
            }
            m66Var = m66Var.a;
        }
    }

    public final void i(m66 m66Var) {
        m66 m66Var2 = m66Var.b;
        m66 m66Var3 = m66Var.c;
        m66 m66Var4 = m66Var2.b;
        m66 m66Var5 = m66Var2.c;
        m66Var.b = m66Var5;
        if (m66Var5 != null) {
            m66Var5.a = m66Var;
        }
        e(m66Var, m66Var2);
        m66Var2.c = m66Var;
        m66Var.a = m66Var2;
        int iMax = Math.max(m66Var3 != null ? m66Var3.h : 0, m66Var5 != null ? m66Var5.h : 0) + 1;
        m66Var.h = iMax;
        m66Var2.h = Math.max(iMax, m66Var4 != null ? m66Var4.h : 0) + 1;
    }

    public final void j(m66 m66Var, boolean z) {
        m66 m66Var2;
        m66 m66Var3;
        int i2;
        if (z) {
            m66 m66Var4 = m66Var.e;
            m66Var4.d = m66Var.d;
            m66Var.d.e = m66Var4;
        }
        m66 m66Var5 = m66Var.b;
        m66 m66Var6 = m66Var.c;
        m66 m66Var7 = m66Var.a;
        int i3 = 0;
        if (m66Var5 == null || m66Var6 == null) {
            if (m66Var5 != null) {
                e(m66Var, m66Var5);
                m66Var.b = null;
            } else if (m66Var6 != null) {
                e(m66Var, m66Var6);
                m66Var.c = null;
            } else {
                e(m66Var, null);
            }
            h(m66Var7, false);
            this.c--;
            this.d++;
            return;
        }
        if (m66Var5.h > m66Var6.h) {
            m66 m66Var8 = m66Var5.c;
            while (true) {
                m66 m66Var9 = m66Var8;
                m66Var3 = m66Var5;
                m66Var5 = m66Var9;
                if (m66Var5 == null) {
                    break;
                } else {
                    m66Var8 = m66Var5.c;
                }
            }
        } else {
            m66 m66Var10 = m66Var6.b;
            while (true) {
                m66Var2 = m66Var6;
                m66Var6 = m66Var10;
                if (m66Var6 == null) {
                    break;
                } else {
                    m66Var10 = m66Var6.b;
                }
            }
            m66Var3 = m66Var2;
        }
        j(m66Var3, false);
        m66 m66Var11 = m66Var.b;
        if (m66Var11 != null) {
            i2 = m66Var11.h;
            m66Var3.b = m66Var11;
            m66Var11.a = m66Var3;
            m66Var.b = null;
        } else {
            i2 = 0;
        }
        m66 m66Var12 = m66Var.c;
        if (m66Var12 != null) {
            i3 = m66Var12.h;
            m66Var3.c = m66Var12;
            m66Var12.a = m66Var3;
            m66Var.c = null;
        }
        m66Var3.h = Math.max(i2, i3) + 1;
        e(m66Var, m66Var3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        nm5 nm5Var = this.g;
        if (nm5Var != null) {
            return nm5Var;
        }
        nm5 nm5Var2 = new nm5(this);
        this.g = nm5Var2;
        return nm5Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        m66 m66VarC = c(obj, true);
        Object obj3 = m66VarC.g;
        m66VarC.g = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m66 m66VarB = b(obj);
        if (m66VarB != null) {
            j(m66VarB, true);
        }
        if (m66VarB != null) {
            return m66VarB.g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.c;
    }
}
