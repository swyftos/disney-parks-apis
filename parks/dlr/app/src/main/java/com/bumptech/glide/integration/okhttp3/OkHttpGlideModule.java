package com.bumptech.glide.integration.okhttp3;

import android.content.Context;
import com.bumptech.glide.c;
import com.bumptech.glide.i;
import dh.g;
import java.io.InputStream;
import nh.b;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Deprecated
public class OkHttpGlideModule implements b {
    @Override // nh.b
    public void a(Context context, c cVar) {
    }

    @Override // nh.b
    public void b(Context context, com.bumptech.glide.b bVar, i iVar) {
        iVar.r(g.class, InputStream.class, new a.C0120a());
    }
}
