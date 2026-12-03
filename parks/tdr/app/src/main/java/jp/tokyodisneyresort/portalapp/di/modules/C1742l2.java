package jp.tokyodisneyresort.portalapp.di.modules;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.l2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GlideRequests.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C1742l2 extends com.bumptech.glide.k {
    public C1742l2(com.bumptech.glide.c cVar, com.bumptech.glide.manager.j jVar, com.bumptech.glide.manager.o oVar, Context context) {
        super(cVar, jVar, oVar, context);
    }

    protected void B(N3.i iVar) {
        if (iVar instanceof C1724j2) {
            super.B(iVar);
        } else {
            super.B(new C1724j2().b(iVar));
        }
    }

    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public <ResourceType> C1733k2<ResourceType> b(Class<ResourceType> cls) {
        return new C1733k2<>(((com.bumptech.glide.k) this).a, this, cls, ((com.bumptech.glide.k) this).b);
    }

    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public C1733k2<Bitmap> f() {
        return (C1733k2) super.f();
    }

    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public C1733k2<Drawable> k() {
        return (C1733k2) super.k();
    }

    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public C1733k2<Drawable> s(Integer num) {
        return (C1733k2) super.s(num);
    }

    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public C1733k2<Drawable> t(Object obj) {
        return (C1733k2) super.t(obj);
    }

    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public C1733k2<Drawable> u(String str) {
        return (C1733k2) super.u(str);
    }

    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public C1733k2<Drawable> v(byte[] bArr) {
        return (C1733k2) super.v(bArr);
    }
}
