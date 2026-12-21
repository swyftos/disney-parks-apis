package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class g implements DynamiteModule.a {
    g() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0289a interfaceC0289a) throws DynamiteModule.LoadingException {
        int iA;
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        int iB = interfaceC0289a.b(context, str);
        bVar.f26872a = iB;
        int i10 = 1;
        int i11 = 0;
        if (iB != 0) {
            iA = interfaceC0289a.a(context, str, false);
            bVar.f26873b = iA;
        } else {
            iA = interfaceC0289a.a(context, str, true);
            bVar.f26873b = iA;
        }
        int i12 = bVar.f26872a;
        if (i12 == 0) {
            if (iA == 0) {
                i10 = 0;
            }
            bVar.f26874c = i10;
            return bVar;
        }
        i11 = i12;
        if (i11 >= iA) {
            i10 = -1;
        }
        bVar.f26874c = i10;
        return bVar;
    }
}
