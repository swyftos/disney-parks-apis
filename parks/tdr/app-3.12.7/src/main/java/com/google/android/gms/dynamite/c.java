package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class c implements DynamiteModule.a {
    c() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0289a interfaceC0289a) throws DynamiteModule.LoadingException {
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        int iA = interfaceC0289a.a(context, str, true);
        bVar.f26873b = iA;
        if (iA != 0) {
            bVar.f26874c = 1;
            return bVar;
        }
        int iB = interfaceC0289a.b(context, str);
        bVar.f26872a = iB;
        if (iB != 0) {
            bVar.f26874c = -1;
        }
        return bVar;
    }
}
