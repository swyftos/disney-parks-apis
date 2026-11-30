package com.squareup.picasso;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public final class y implements dl0.e<w> {
    private final dl0.j<Context> a;
    private final dl0.j<o20.j> b;

    private y(dl0.j<Context> jVar, dl0.j<o20.j> jVar2) {
        this.a = jVar;
        this.b = jVar2;
    }

    public static y a(dl0.j<Context> jVar, dl0.j<o20.j> jVar2) {
        return new y(jVar, jVar2);
    }

    public static w c(Context context, o20.j jVar) {
        return new w(context, jVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w get() {
        return c((Context) this.a.get(), (o20.j) this.b.get());
    }
}
