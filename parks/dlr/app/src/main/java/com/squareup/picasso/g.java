package com.squareup.picasso;

import android.content.Context;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
class g extends d0 {
    final Context a;

    g(Context context) {
        this.a = context;
    }

    InputStream a(b0 b0Var) throws FileNotFoundException {
        return this.a.getContentResolver().openInputStream(b0Var.d);
    }

    @Override // com.squareup.picasso.d0
    public boolean canHandleRequest(b0 b0Var) {
        return "content".equals(b0Var.d.getScheme());
    }

    @Override // com.squareup.picasso.d0
    public d0.a load(b0 b0Var, int i) throws IOException {
        return new d0.a(okio.a0.j(a(b0Var)), v.e.DISK);
    }
}
