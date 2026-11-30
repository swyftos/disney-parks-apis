package com.snap.camerakit.internal;

import android.content.Context;
import com.snap.camerakit.diagnostics.DiagnosticsExportActivity;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w6 implements h34 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ byte[] c;

    public w6(Context context, String str, byte[] bArr) {
        this.a = context;
        this.b = str;
        this.c = bArr;
    }

    @Override // com.snap.camerakit.internal.h34
    public final void a(gu guVar) {
        int i = DiagnosticsExportActivity.b;
        Context context = this.a;
        m9 m9Var = (m9) guVar;
        d04.b(m9Var, ki1.b(ie3.a(context, this.b, new ca6(context, m9Var, this.c))));
    }
}
