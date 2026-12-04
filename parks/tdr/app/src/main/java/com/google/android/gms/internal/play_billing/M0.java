package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.L0;
import com.google.android.gms.internal.play_billing.M0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class M0<MessageType extends M0<MessageType, BuilderType>, BuilderType extends L0<MessageType, BuilderType>> implements InterfaceC1206f2 {
    protected int zza = 0;

    protected static void g(Iterable iterable, List list) {
        byte[] bArr = J1.b;
        int size = ((Collection) iterable).size();
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(list.size() + size);
        } else if (list instanceof C1246n2) {
            ((C1246n2) list).g(list.size() + size);
        }
        int size2 = list.size();
        List list2 = (List) iterable;
        int size3 = list2.size();
        for (int i = 0; i < size3; i++) {
            Object obj = list2.get(i);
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
            int i = i();
            byte[] bArr = new byte[i];
            int i2 = AbstractC1225j1.d;
            C1215h1 c1215h1 = new C1215h1(bArr, 0, i);
            e(c1215h1);
            c1215h1.e();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
        }
    }

    int c(InterfaceC1256p2 interfaceC1256p2) {
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1206f2
    public final AbstractC1195d1 f() {
        try {
            int i = i();
            AbstractC1195d1 abstractC1195d1 = AbstractC1195d1.b;
            byte[] bArr = new byte[i];
            int i2 = AbstractC1225j1.d;
            C1215h1 c1215h1 = new C1215h1(bArr, 0, i);
            e(c1215h1);
            return Z0.a(c1215h1, bArr);
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e);
        }
    }
}
