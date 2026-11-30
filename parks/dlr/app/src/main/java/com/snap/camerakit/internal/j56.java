package com.snap.camerakit.internal;

import android.content.ContentResolver;
import android.content.Context;
import java.net.URI;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j56 implements yd1 {
    public final pl5 a;
    public final yd1 b;

    public j56(pl5 pl5Var, yd1 yd1Var) {
        this.a = pl5Var;
        this.b = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        Context context = (Context) this.a.get();
        URI uri = (URI) this.b.get();
        vc0.j(uri, "baseContentUri");
        ContentResolver contentResolver = context.getContentResolver();
        vc0.i(contentResolver, "context.contentResolver");
        return new bj1(contentResolver, uri);
    }
}
