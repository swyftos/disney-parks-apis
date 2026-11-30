package com.snap.camerakit.internal;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class t40 {
    protected int memoizedHashCode = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void d(ArrayList arrayList, List list) {
        Charset charset = bh5.a;
        if (arrayList instanceof ap4) {
            List listF = ((ap4) arrayList).f();
            ap4 ap4Var = (ap4) list;
            int size = list.size();
            for (Object obj : listF) {
                if (obj == null) {
                    String str = "Element at index " + (ap4Var.size() - size) + " is null.";
                    for (int size2 = ap4Var.size() - 1; size2 >= size; size2--) {
                        ap4Var.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof cy3) {
                    ap4Var.J0((cy3) obj);
                } else {
                    ap4Var.add((String) obj);
                }
            }
            return;
        }
        if (arrayList instanceof vb3) {
            list.addAll(arrayList);
            return;
        }
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(arrayList.size() + list.size());
        }
        int size3 = list.size();
        for (Object obj2 : arrayList) {
            if (obj2 == null) {
                String str2 = "Element at index " + (list.size() - size3) + " is null.";
                for (int size4 = list.size() - 1; size4 >= size3; size4--) {
                    list.remove(size4);
                }
                throw new NullPointerException(str2);
            }
            list.add(obj2);
        }
    }

    public abstract int a(f32 f32Var);

    public abstract void b(l26 l26Var);

    public final void c(OutputStream outputStream) throws IOException {
        int iA = ((sm1) this).a(null);
        Logger logger = l26.b;
        if (iA > 4096) {
            iA = 4096;
        }
        js5 js5Var = new js5(outputStream, iA);
        b(js5Var);
        int i = js5Var.f;
        if (i > 0) {
            js5Var.g.write(js5Var.d, 0, i);
            js5Var.f = 0;
        }
    }

    public final byte[] e() {
        try {
            int iA = ((sm1) this).a(null);
            byte[] bArr = new byte[iA];
            Logger logger = l26.b;
            o85 o85Var = new o85(bArr, 0, iA);
            b(o85Var);
            if (o85Var.V() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
        }
    }
}
