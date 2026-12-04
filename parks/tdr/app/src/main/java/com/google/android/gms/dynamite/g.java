package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class g implements DynamiteModule.a {
    g() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0055a interfaceC0055a) throws DynamiteModule.LoadingException {
        int iA;
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        int iB = interfaceC0055a.b(context, str);
        bVar.a = iB;
        int i = 1;
        int i2 = 0;
        if (iB != 0) {
            iA = interfaceC0055a.a(context, str, false);
            bVar.b = iA;
        } else {
            iA = interfaceC0055a.a(context, str, true);
            bVar.b = iA;
        }
        int i3 = bVar.a;
        if (i3 == 0) {
            if (iA == 0) {
                i = 0;
            }
            bVar.c = i;
            return bVar;
        }
        i2 = i3;
        if (i2 >= iA) {
            i = -1;
        }
        bVar.c = i;
        return bVar;
    }
}
