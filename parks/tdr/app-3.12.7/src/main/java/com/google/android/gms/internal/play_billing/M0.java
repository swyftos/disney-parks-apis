package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.L0;
import com.google.android.gms.internal.play_billing.M0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class M0<MessageType extends M0<MessageType, BuilderType>, BuilderType extends L0<MessageType, BuilderType>> implements InterfaceC2995f2 {
    protected int zza = 0;

    protected static void g(Iterable iterable, List list) {
        byte[] bArr = J1.f28800b;
        int size = ((Collection) iterable).size();
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(list.size() + size);
        } else if (list instanceof C3035n2) {
            ((C3035n2) list).g(list.size() + size);
        }
        int size2 = list.size();
        List list2 = (List) iterable;
        int size3 = list2.size();
        for (int i10 = 0; i10 < size3; i10++) {
            Object obj = list2.get(i10);
            if (obj == null) {
                String str = "Element at index " + (list.size() - size2) + " is null.";
                int size4 = list.size();
                while (true) {
                    size4--;
                    if (size4 < size2) {
                        throw new NullPointerException(str);
                    }
                    list.remove(size4);
                }
            } else {
                list.add(obj);
            }
        }
    }

    public final byte[] a() {
        try {
            int i10 = i();
            byte[] bArr = new byte[i10];
            int i11 = AbstractC3014j1.f29147d;
            C3004h1 c3004h1 = new C3004h1(bArr, 0, i10);
            e(c3004h1);
            c3004h1.e();
            return bArr;
        } catch (IOException e10) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e10);
        }
    }

    int c(InterfaceC3045p2 interfaceC3045p2) {
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2995f2
    public final AbstractC2984d1 f() {
        try {
            int i10 = i();
            AbstractC2984d1 abstractC2984d1 = AbstractC2984d1.f29088b;
            byte[] bArr = new byte[i10];
            int i11 = AbstractC3014j1.f29147d;
            C3004h1 c3004h1 = new C3004h1(bArr, 0, i10);
            e(c3004h1);
            return Z0.a(c3004h1, bArr);
        } catch (IOException e10) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e10);
        }
    }
}
