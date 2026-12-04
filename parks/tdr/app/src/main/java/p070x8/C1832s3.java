package p070x8;

import f7.d;
import f8.j;
import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;
import o7.b;
import t8.f;

/* JADX INFO: renamed from: x8.s3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PurchaseHistoryActionCreator_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C1832s3 implements d<C1827r3> {
    private final b<OnlinePhotoLogic> a;
    private final b<j> b;
    private final b<f> c;
    private final b<M7.b> d;

    public C1832s3(b<OnlinePhotoLogic> bVar, b<j> bVar2, b<f> bVar3, b<M7.b> bVar4) {
        this.a = bVar;
        this.b = bVar2;
        this.c = bVar3;
        this.d = bVar4;
    }

    public static C1832s3 a(b<OnlinePhotoLogic> bVar, b<j> bVar2, b<f> bVar3, b<M7.b> bVar4) {
        return new C1832s3(bVar, bVar2, bVar3, bVar4);
    }

    public static C1827r3 c(OnlinePhotoLogic onlinePhotoLogic, j jVar, f fVar, M7.b bVar) {
        return new C1827r3(onlinePhotoLogic, jVar, fVar, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1827r3 get() {
        return c((OnlinePhotoLogic) this.a.get(), (j) this.b.get(), (f) this.c.get(), (M7.b) this.d.get());
    }
}
