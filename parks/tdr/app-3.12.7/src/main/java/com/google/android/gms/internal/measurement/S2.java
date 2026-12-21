package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.R2;
import com.google.android.gms.internal.measurement.S2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class S2<MessageType extends S2<MessageType, BuilderType>, BuilderType extends R2<MessageType, BuilderType>> implements InterfaceC2753n4 {
    protected int zzb = 0;

    protected static void c(Iterable iterable, List list) {
        Q3.e(iterable);
        if (iterable instanceof U3) {
            List listB = ((U3) iterable).b();
            U3 u10 = (U3) list;
            int size = list.size();
            for (Object obj : listB) {
                if (obj == null) {
                    String str = "Element at index " + (u10.size() - size) + " is null.";
                    int size2 = u10.size();
                    while (true) {
                        size2--;
                        if (size2 < size) {
                            throw new NullPointerException(str);
                        }
                        u10.remove(size2);
                    }
                } else if (obj instanceof AbstractC2721j3) {
                    u10.N((AbstractC2721j3) obj);
                } else {
                    u10.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof InterfaceC2801u4) {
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

    @Override // com.google.android.gms.internal.measurement.InterfaceC2753n4
    public final AbstractC2721j3 f() {
        try {
            int iJ = j();
            AbstractC2721j3 abstractC2721j3 = AbstractC2721j3.f27483b;
            byte[] bArr = new byte[iJ];
            AbstractC2773q3 abstractC2773q3C = AbstractC2773q3.c(bArr);
            e(abstractC2773q3C);
            abstractC2773q3C.d();
            return new C2697g3(bArr);
        } catch (IOException e10) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e10);
        }
    }

    void h(int i10) {
        throw null;
    }

    public final byte[] i() {
        try {
            byte[] bArr = new byte[j()];
            AbstractC2773q3 abstractC2773q3C = AbstractC2773q3.c(bArr);
            e(abstractC2773q3C);
            abstractC2773q3C.d();
            return bArr;
        } catch (IOException e10) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e10);
        }
    }
}
