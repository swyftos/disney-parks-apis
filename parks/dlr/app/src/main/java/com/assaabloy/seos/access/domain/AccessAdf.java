package com.assaabloy.seos.access.domain;

import com.assaabloy.seos.c.d.d;
import com.assaabloy.seos.c.d.g;
import com.assaabloy.seos.c.j.n;
import com.assaabloy.seos.c.j.r;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class AccessAdf implements com.assaabloy.seos.c.d.a {
    private static final List<SeosTag> OID_TAGS = Arrays.asList(Oid.ENABLED_OID_TAG, Oid.DISABLED_OID_TAG, Oid.ENABLED_ONE_TIME_OID_TAG);
    private final Map<SeosTag, WritableSeosObject> tags;

    public AccessAdf(Map<SeosTag, WritableSeosObject> map) {
        this.tags = Collections.unmodifiableMap(new LinkedHashMap(map));
    }

    public static /* synthetic */ AkeKeysetObject a(WritableSeosObject writableSeosObject) {
        if (writableSeosObject instanceof AkeKeysetObject) {
            return (AkeKeysetObject) writableSeosObject;
        }
        return null;
    }

    private AccessListObject accessList(AccessListObject.AccessType accessType) {
        return (AccessListObject) this.tags.get(accessType.seosTag());
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [com.assaabloy.seos.access.domain.KeysetFlags] */
    private <F extends KeysetFlags, K extends KeysetObject<F>> r<K> getKey(KeyNumber keyNumber, KeysetFlags.KeyType keyType) throws Throwable {
        r<WritableSeosObject> dataForTag = getDataForTag(keyNumber.seosTag());
        if (!dataForTag.b()) {
            return r.e();
        }
        WritableSeosObject writableSeosObjectC = dataForTag.c();
        if (!(writableSeosObjectC instanceof SymmetricKeysetObject)) {
            return r.e();
        }
        SymmetricKeysetObject symmetricKeysetObject = (SymmetricKeysetObject) writableSeosObjectC;
        return symmetricKeysetObject.getKeyFlags().getKeyType() != keyType ? r.e() : r.a(symmetricKeysetObject);
    }

    @Override // com.assaabloy.seos.c.d.a
    public r<AkeKeysetObject> akeKey(KeyNumber keyNumber) {
        return keyNumber == KeyNumber.KEY_GENESIS_AKE ? r.e() : getDataForTag(keyNumber.seosTag()).c(new n() { // from class: com.assaabloy.seos.access.domain.a
            @Override // com.assaabloy.seos.c.j.n
            public final Object apply(Object obj) {
                return AccessAdf.a((WritableSeosObject) obj);
            }
        });
    }

    @Override // com.assaabloy.seos.c.d.a
    public r<d> authenticationKey(KeyNumber keyNumber) {
        return getKey(keyNumber, KeysetFlags.KeyType.AUTHENTICATION_KEY);
    }

    @Override // com.assaabloy.seos.c.d.a
    public Diversifier diversifier() {
        return (Diversifier) this.tags.get(Diversifier.DIVERSIFIER_TAG);
    }

    @Override // com.assaabloy.seos.c.d.a
    public r<WritableSeosObject> getDataForTag(SeosTag seosTag) {
        return r.e(this.tags.get(seosTag));
    }

    @Override // com.assaabloy.seos.c.d.a
    public AccessListObject getPermissions() {
        return accessList(AccessListObject.AccessType.GET);
    }

    @Override // com.assaabloy.seos.c.d.a
    public Map<SeosTag, WritableSeosObject> getSeosObjects() {
        return this.tags;
    }

    @Override // com.assaabloy.seos.c.d.a
    public Oid oid() {
        Iterator<SeosTag> it = OID_TAGS.iterator();
        while (it.hasNext()) {
            WritableSeosObject writableSeosObject = this.tags.get(it.next());
            if (writableSeosObject != null) {
                return (Oid) writableSeosObject;
            }
        }
        throw new IllegalStateException("BUG: ADF does not contain an OID");
    }

    @Override // com.assaabloy.seos.c.d.a
    public r<g> privacyKey(KeyNumber keyNumber) {
        return getKey(keyNumber, KeysetFlags.KeyType.PRIVACY_KEY);
    }

    @Override // com.assaabloy.seos.c.d.a
    public AccessListObject putPermissions() {
        return accessList(AccessListObject.AccessType.PUT);
    }

    @Override // com.assaabloy.seos.c.d.a
    public com.assaabloy.seos.c.d.a updateState(Oid.State state) {
        Oid oid = oid();
        Oid oidStateAwareOid = Oid.stateAwareOid(new Oid(oid.oidType(), oid.seosData(), state));
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.tags.size());
        linkedHashMap.put(oidStateAwareOid.seosTag(), oidStateAwareOid);
        for (Map.Entry<SeosTag, WritableSeosObject> entry : this.tags.entrySet()) {
            if (!(entry.getValue() instanceof Oid)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return new AccessAdf(linkedHashMap);
    }

    public AccessAdf(Iterable<WritableSeosObject> iterable) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (WritableSeosObject writableSeosObject : iterable) {
            linkedHashMap.put(writableSeosObject.seosTag(), writableSeosObject);
        }
        this.tags = Collections.unmodifiableMap(linkedHashMap);
    }

    public AccessAdf(Adf adf) {
        this(adf.getSeosObjects());
    }
}
