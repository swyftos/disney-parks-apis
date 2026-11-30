package com.squareup.picasso;

import android.content.Context;
import android.net.Uri;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
class l extends g {
    l(Context context) {
        super(context);
    }

    static int b(Uri uri) throws IOException {
        return new q5.a(uri.getPath()).m("Orientation", 1);
    }

    @Override // com.squareup.picasso.g, com.squareup.picasso.d0
    public boolean canHandleRequest(b0 b0Var) {
        return "file".equals(b0Var.d.getScheme());
    }

    @Override // com.squareup.picasso.g, com.squareup.picasso.d0
    public d0.a load(b0 b0Var, int i) throws IOException {
        return new d0.a(null, okio.a0.j(a(b0Var)), v.e.DISK, b(b0Var.d));
    }
}
