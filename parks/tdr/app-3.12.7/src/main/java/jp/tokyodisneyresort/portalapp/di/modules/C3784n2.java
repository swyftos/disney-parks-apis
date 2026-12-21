package jp.tokyodisneyresort.portalapp.di.modules;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.n2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GlideRequests.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C3784n2 extends com.bumptech.glide.k {
    public C3784n2(com.bumptech.glide.c cVar, com.bumptech.glide.manager.j jVar, com.bumptech.glide.manager.o oVar, Context context) {
        super(cVar, jVar, oVar, context);
    }

    @Override // com.bumptech.glide.k
    protected void B(M3.i iVar) {
        if (iVar instanceof C3766l2) {
            super.B(iVar);
        } else {
            super.B(new C3766l2().b(iVar));
        }
    }

    @Override // com.bumptech.glide.k
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public <ResourceType> C3775m2<ResourceType> b(Class<ResourceType> cls) {
        return new C3775m2<>(this.f25085a, this, cls, this.f25086b);
    }

    @Override // com.bumptech.glide.k
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public C3775m2<Bitmap> d() {
        return (C3775m2) super.d();
    }

    @Override // com.bumptech.glide.k
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public C3775m2<Drawable> i() {
        return (C3775m2) super.i();
    }

    @Override // com.bumptech.glide.k
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public C3775m2<Drawable> s(Integer num) {
        return (C3775m2) super.s(num);
    }

    @Override // com.bumptech.glide.k
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public C3775m2<Drawable> t(Object obj) {
        return (C3775m2) super.t(obj);
    }

    @Override // com.bumptech.glide.k
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public C3775m2<Drawable> u(String str) {
        return (C3775m2) super.u(str);
    }

    @Override // com.bumptech.glide.k
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public C3775m2<Drawable> v(byte[] bArr) {
        return (C3775m2) super.v(bArr);
    }
}
