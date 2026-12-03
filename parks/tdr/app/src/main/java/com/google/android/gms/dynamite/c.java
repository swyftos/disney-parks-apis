package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class c implements DynamiteModule.a {
    c() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0055a interfaceC0055a) throws DynamiteModule.LoadingException {
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        int iA = interfaceC0055a.a(context, str, true);
        bVar.b = iA;
        if (iA != 0) {
            bVar.c = 1;
            return bVar;
        }
        int iB = interfaceC0055a.b(context, str);
        bVar.a = iB;
        if (iB != 0) {
            bVar.c = -1;
        }
        return bVar;
    }
}
