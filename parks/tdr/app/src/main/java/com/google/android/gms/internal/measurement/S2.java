package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.R2;
import com.google.android.gms.internal.measurement.S2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class S2<MessageType extends S2<MessageType, BuilderType>, BuilderType extends R2<MessageType, BuilderType>> implements InterfaceC0964n4 {
    protected int zzb = 0;

    protected static void c(Iterable iterable, List list) {
        Q3.e(iterable);
        if (iterable instanceof U3) {
            List listB = ((U3) iterable).b();
            U3 u3 = (U3) list;
            int size = list.size();
            for (Object obj : listB) {
                if (obj == null) {
                    String str = "Element at index " + (u3.size() - size) + " is null.";
                    int size2 = u3.size();
                    while (true) {
                        size2--;
                        if (size2 < size) {
                            throw new NullPointerException(str);
                        }
                        u3.remove(size2);
                    }
                } else if (obj instanceof AbstractC0932j3) {
                    u3.S((AbstractC0932j3) obj);
                } else {
                    u3.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof InterfaceC1012u4) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
        }
        int size3 = list.size();
        for (Object obj2 : iterable) {
            if (obj2 == null) {
                String str2 = "Element at index " + (list.size() - size3) + " is null.";
                int size4 = list.size();
                while (true) {
                    size4--;
                    if (size4 < size3) {
                        throw new NullPointerException(str2);
                    }
                    list.remove(size4);
                }
            } else {
                list.add(obj2);
            }
        }
    }

    int a() {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0964n4
    public final AbstractC0932j3 f() {
        try {
            int iJ = j();
            AbstractC0932j3 abstractC0932j3 = AbstractC0932j3.b;
            byte[] bArr = new byte[iJ];
            AbstractC0984q3 abstractC0984q3C = AbstractC0984q3.c(bArr);
            e(abstractC0984q3C);
            abstractC0984q3C.d();
            return new C0908g3(bArr);
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e);
        }
    }

    void h(int i) {
        throw null;
    }

    public final byte[] i() {
        try {
            byte[] bArr = new byte[j()];
            AbstractC0984q3 abstractC0984q3C = AbstractC0984q3.c(bArr);
            e(abstractC0984q3C);
            abstractC0984q3C.d();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
        }
    }
}
