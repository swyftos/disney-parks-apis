package com.assaabloy.seos.c.d;

import android.os.Process;
import com.assaabloy.seos.access.crypto.EccPrivateKey;
import com.assaabloy.seos.access.domain.AccessAdf;
import com.assaabloy.seos.access.domain.AccessListObject;
import com.assaabloy.seos.access.domain.AdfChangedFlag;
import com.assaabloy.seos.access.domain.AkeKeysetObject;
import com.assaabloy.seos.access.domain.Diversifier;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.MemoryQuota;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.domain.WritableSeosObject;
import com.assaabloy.seos.access.util.SeosConstants;
import com.assaabloy.seos.c.b.b1;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface a {
    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ boolean d(byte[] bArr) {
        return bArr[0] == -1;
    }

    default int a(final SeosTag seosTag) {
        return com.assaabloy.seos.c.j.p.c(getSeosObjects().values(), new com.assaabloy.seos.c.j.s() { // from class: com.assaabloy.seos.c.d.n
            @Override // com.assaabloy.seos.c.j.s
            public final boolean test(Object obj) {
                return a.b(seosTag, (WritableSeosObject) obj);
            }
        });
    }

    com.assaabloy.seos.c.j.r<AkeKeysetObject> akeKey(KeyNumber keyNumber);

    com.assaabloy.seos.c.j.r<d> authenticationKey(KeyNumber keyNumber);

    Diversifier diversifier();

    com.assaabloy.seos.c.j.r<WritableSeosObject> getDataForTag(SeosTag seosTag);

    AccessListObject getPermissions();

    Map<SeosTag, WritableSeosObject> getSeosObjects();

    Oid oid();

    com.assaabloy.seos.c.j.r<g> privacyKey(KeyNumber keyNumber);

    AccessListObject putPermissions();

    a updateState(Oid.State state);

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ boolean b(SeosTag seosTag, WritableSeosObject writableSeosObject) {
        return writableSeosObject.seosTag().equals(seosTag);
    }

    default boolean a() {
        return a(com.assaabloy.seos.c.j.f.b) == 2;
    }

    default int c() {
        com.assaabloy.seos.c.h.a aVar = com.assaabloy.seos.c.h.a.e;
        Object[] objArr = {this};
        int iMyPid = Process.myPid();
        return ((byte[]) com.assaabloy.seos.c.h.a.c((int) Process.getStartElapsedRealtime(), (int) Runtime.getRuntime().maxMemory(), objArr, iMyPid, Thread.currentThread().getPriority(), -525192764, 525192766)).length;
    }

    default boolean d(Oid oid) {
        return com.assaabloy.seos.c.j.j.e(oid().seosData(), oid.oidType() == Oid.Type.RELATIVE ? com.assaabloy.seos.c.j.j.b(SeosConstants.getSeosRootOid(), oid.seosData()) : oid.seosData());
    }

    default boolean e(SeosTag seosTag) {
        return getDataForTag(seosTag).b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ boolean a(byte[] bArr) {
        return bArr.length == 1;
    }

    default boolean b() {
        return e().e(new com.assaabloy.seos.c.j.s() { // from class: com.assaabloy.seos.c.d.k
            @Override // com.assaabloy.seos.c.j.s
            public final boolean test(Object obj) {
                return a.d((byte[]) obj);
            }
        }).b();
    }

    default a c(final com.assaabloy.seos.c.c.a aVar, final com.assaabloy.seos.c.c.j jVar) {
        return jVar == com.assaabloy.seos.c.c.j.c ? this : new AccessAdf(com.assaabloy.seos.c.j.p.b(getSeosObjects().values(), new com.assaabloy.seos.c.j.n() { // from class: com.assaabloy.seos.c.d.m
            @Override // com.assaabloy.seos.c.j.n
            public final Object apply(Object obj) {
                return a.a(jVar, aVar, (WritableSeosObject) obj);
            }
        }));
    }

    default boolean e(com.assaabloy.seos.c.j.r<WritableSeosObject> rVar) throws Throwable {
        SeosTag seosTag = MemoryQuota.MEMORY_QUOTA_TAG;
        com.assaabloy.seos.c.j.r<WritableSeosObject> dataForTag = getDataForTag(seosTag);
        if (!dataForTag.b()) {
            return true;
        }
        if (rVar.b()) {
            WritableSeosObject writableSeosObjectC = rVar.c();
            SeosTag seosTag2 = writableSeosObjectC.seosTag();
            if (e(seosTag2) && a(seosTag2) < a(seosTag)) {
                return true;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(getSeosObjects());
            linkedHashMap.put(seosTag2, writableSeosObjectC);
            this = new AccessAdf(linkedHashMap);
        }
        return this.c() <= ((MemoryQuota) dataForTag.c()).size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ WritableSeosObject a(com.assaabloy.seos.c.c.j jVar, com.assaabloy.seos.c.c.a aVar, WritableSeosObject writableSeosObject) {
        if (writableSeosObject instanceof l) {
            return ((l) writableSeosObject).a(jVar);
        }
        return writableSeosObject instanceof AkeKeysetObject ? c((AkeKeysetObject) writableSeosObject, aVar, jVar) : writableSeosObject;
    }

    default boolean d(Iterable<Oid> iterable) {
        Iterator<Oid> it = iterable.iterator();
        boolean zD = false;
        while (it.hasNext()) {
            zD |= d(it.next());
        }
        return zD;
    }

    static AkeKeysetObject c(AkeKeysetObject akeKeysetObject, com.assaabloy.seos.c.c.a aVar, com.assaabloy.seos.c.c.j jVar) {
        if (akeKeysetObject.privateKey() == null) {
            return akeKeysetObject;
        }
        try {
            byte[] bytes = akeKeysetObject.privateKey().getBytes();
            byte[] bArrD = jVar.d(bytes);
            if (bytes == bArrD) {
                return akeKeysetObject;
            }
            EccPrivateKey eccPrivateKeyE = aVar.e(bArrD);
            if (akeKeysetObject.isX509()) {
                return new AkeKeysetObject(akeKeysetObject.getKeyNumber(), akeKeysetObject.getKeyFlags(), eccPrivateKeyE, akeKeysetObject.x509CertificateTag(), akeKeysetObject.rootPublicKeyTag());
            }
            return new AkeKeysetObject(akeKeysetObject.getKeyNumber(), akeKeysetObject.getKeyFlags(), eccPrivateKeyE, akeKeysetObject.certificate(), akeKeysetObject.ifdRootKey());
        } catch (UnsupportedOperationException unused) {
            return akeKeysetObject;
        }
    }

    default com.assaabloy.seos.c.j.r<byte[]> e() {
        return getDataForTag(AdfChangedFlag.ADF_CHANGED_FLAG).c(new b1()).e((com.assaabloy.seos.c.j.s<? super R>) new com.assaabloy.seos.c.j.s() { // from class: com.assaabloy.seos.c.d.p
            @Override // com.assaabloy.seos.c.j.s
            public final boolean test(Object obj) {
                return a.a((byte[]) obj);
            }
        });
    }
}
