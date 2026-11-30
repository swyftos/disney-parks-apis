package com.snap.camerakit.internal;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pu {
    public static final /* synthetic */ int c = 0;
    public final wb a;
    public boolean b;

    static {
        new pu(0);
    }

    public pu() {
        int i = lb1.g;
        this.a = new wb(16);
    }

    public static void b(l26 l26Var, a85 a85Var, int i, Object obj) {
        if (a85Var == a85.GROUP) {
            l26Var.M(i, 3);
            ((t40) obj).b(l26Var);
            l26Var.M(i, 4);
        }
        l26Var.M(i, a85Var.b());
        switch (zj.b[a85Var.ordinal()]) {
            case 1:
                l26Var.B(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 2:
                l26Var.S(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 3:
                l26Var.F(((Long) obj).longValue());
                break;
            case 4:
                l26Var.F(((Long) obj).longValue());
                break;
            case 5:
                l26Var.T(((Integer) obj).intValue());
                break;
            case 6:
                l26Var.B(((Long) obj).longValue());
                break;
            case 7:
                l26Var.S(((Integer) obj).intValue());
                break;
            case 8:
                l26Var.k(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 9:
                ((t40) obj).b(l26Var);
                break;
            case 10:
                l26Var.m((t40) obj);
                break;
            case 11:
                if (!(obj instanceof cy3)) {
                    l26Var.x((String) obj);
                } else {
                    l26Var.w((cy3) obj);
                }
                break;
            case 12:
                if (!(obj instanceof cy3)) {
                    byte[] bArr = (byte[]) obj;
                    l26Var.o(bArr, bArr.length);
                } else {
                    l26Var.w((cy3) obj);
                }
                break;
            case 13:
                l26Var.U(((Integer) obj).intValue());
                break;
            case 14:
                l26Var.S(((Integer) obj).intValue());
                break;
            case 15:
                l26Var.B(((Long) obj).longValue());
                break;
            case 16:
                l26Var.U(l26.R(((Integer) obj).intValue()));
                break;
            case 17:
                l26Var.F(l26.s(((Long) obj).longValue()));
                break;
            case 18:
                if (!(obj instanceof yp3)) {
                    l26Var.T(((Integer) obj).intValue());
                } else {
                    l26Var.T(((yp3) obj).a());
                }
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        for (int i = 0; i < this.a.b.size(); i++) {
            Map.Entry entry = (Map.Entry) this.a.b.get(i);
            if (entry.getValue() instanceof sm1) {
                ((sm1) entry.getValue()).p();
            }
        }
        wb wbVar = this.a;
        if (!wbVar.d) {
            if (wbVar.b.size() > 0) {
                ((Map.Entry) wbVar.b.get(0)).getKey().getClass();
                throw new ClassCastException();
            }
            Iterator it = wbVar.e().iterator();
            if (it.hasNext()) {
                ((Map.Entry) it.next()).getKey().getClass();
                throw new ClassCastException();
            }
        }
        if (!wbVar.d) {
            wbVar.c = wbVar.c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(wbVar.c);
            wbVar.f = wbVar.f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(wbVar.f);
            wbVar.d = true;
        }
        this.b = true;
    }

    public final Object clone() {
        pu puVar = new pu();
        if (this.a.b.size() > 0) {
            Map.Entry entry = (Map.Entry) this.a.b.get(0);
            if (entry.getKey() != null) {
                throw new ClassCastException();
            }
            entry.getValue();
            throw null;
        }
        Iterator it = this.a.e().iterator();
        if (!it.hasNext()) {
            return puVar;
        }
        Map.Entry entry2 = (Map.Entry) it.next();
        if (entry2.getKey() != null) {
            throw new ClassCastException();
        }
        entry2.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pu) {
            return this.a.equals(((pu) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public pu(int i) {
        int i2 = lb1.g;
        this.a = new wb(0);
        a();
        a();
    }
}
