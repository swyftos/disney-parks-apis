package com.squareup.picasso;

import android.content.Context;
import android.net.Uri;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
class l extends g {
    l(Context context) {
        super(context);
    }

    static int k(Uri uri) throws IOException {
        return new k5.a(uri.getPath()).m("Orientation", 1);
    }

    @Override // com.squareup.picasso.g, com.squareup.picasso.d0
    public boolean c(b0 b0Var) {
        return "file".equals(b0Var.d.getScheme());
    }

    @Override // com.squareup.picasso.g, com.squareup.picasso.d0
    public d0.a f(b0 b0Var, int i) throws IOException {
        return new d0.a(null, okio.a0.j(j(b0Var)), v.e.DISK, k(b0Var.d));
    }
}
