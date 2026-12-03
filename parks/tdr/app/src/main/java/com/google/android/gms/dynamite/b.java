package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class b implements DynamiteModule.a.InterfaceC0055a {
    b() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a.InterfaceC0055a
    public final int a(Context context, String str, boolean z) throws DynamiteModule.LoadingException {
        return DynamiteModule.f(context, str, z);
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a.InterfaceC0055a
    public final int b(Context context, String str) {
        return DynamiteModule.a(context, str);
    }
}
