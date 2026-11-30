package com.squareup.picasso;

import android.content.Context;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
class g extends d0 {
    final Context a;

    g(Context context) {
        this.a = context;
    }

    @Override // com.squareup.picasso.d0
    public boolean c(b0 b0Var) {
        return "content".equals(b0Var.d.getScheme());
    }

    @Override // com.squareup.picasso.d0
    public d0.a f(b0 b0Var, int i) throws IOException {
        return new d0.a(okio.a0.j(j(b0Var)), v.e.DISK);
    }

    InputStream j(b0 b0Var) throws FileNotFoundException {
        return this.a.getContentResolver().openInputStream(b0Var.d);
    }
}
