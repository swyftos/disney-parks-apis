package io.realm;

import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.realm.AvatarImageRealmObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_realm_AvatarImageRealmObjectRealmProxy extends AvatarImageRealmObject implements io.realm.internal.o, B4 {
    private static final OsObjectSchemaInfo d = fn();
    private a b;
    private J<AvatarImageRealmObject> c;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("image", "image", osSchemaInfo.b("AvatarImageRealmObject"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_realm_AvatarImageRealmObjectRealmProxy() {
        this.c.k();
    }

    public static AvatarImageRealmObject bn(M m, a aVar, AvatarImageRealmObject avatarImageRealmObject, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(avatarImageRealmObject);
        if (oVar != null) {
            return (AvatarImageRealmObject) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(AvatarImageRealmObject.class), set);
        osObjectBuilder.c1(aVar.e, avatarImageRealmObject.getImage());
        jp_tokyodisneyresort_portalapp_domain_realm_AvatarImageRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_avatarimagerealmobjectrealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(avatarImageRealmObject, jp_tokyodisneyresort_portalapp_domain_realm_avatarimagerealmobjectrealmproxyLn);
        return jp_tokyodisneyresort_portalapp_domain_realm_avatarimagerealmobjectrealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AvatarImageRealmObject cn(M m, a aVar, AvatarImageRealmObject avatarImageRealmObject, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((avatarImageRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(avatarImageRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) avatarImageRealmObject;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return avatarImageRealmObject;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(avatarImageRealmObject);
        return z2 != null ? (AvatarImageRealmObject) z2 : bn(m, aVar, avatarImageRealmObject, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AvatarImageRealmObject en(AvatarImageRealmObject avatarImageRealmObject, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        AvatarImageRealmObject avatarImageRealmObject2;
        if (i > i2 || avatarImageRealmObject == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(avatarImageRealmObject);
        if (aVar == null) {
            avatarImageRealmObject2 = new AvatarImageRealmObject();
            map.put(avatarImageRealmObject, new io.realm.internal.o.a<>(i, avatarImageRealmObject2));
        } else {
            if (i >= aVar.a) {
                return (AvatarImageRealmObject) aVar.b;
            }
            AvatarImageRealmObject avatarImageRealmObject3 = (AvatarImageRealmObject) aVar.b;
            aVar.a = i;
            avatarImageRealmObject2 = avatarImageRealmObject3;
        }
        avatarImageRealmObject2.Og(avatarImageRealmObject.getImage());
        return avatarImageRealmObject2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "AvatarImageRealmObject", false, 1, 0);
        bVar.b("", "image", RealmFieldType.BINARY, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, AvatarImageRealmObject avatarImageRealmObject, Map<Z, Long> map) {
        if ((avatarImageRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(avatarImageRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) avatarImageRealmObject;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(AvatarImageRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AvatarImageRealmObject.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(avatarImageRealmObject, Long.valueOf(jCreateRow));
        byte[] image = avatarImageRealmObject.getImage();
        if (image != null) {
            Table.nativeSetByteArray(nativePtr, aVar.e, jCreateRow, image, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(AvatarImageRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AvatarImageRealmObject.class);
        while (it.hasNext()) {
            AvatarImageRealmObject avatarImageRealmObject = (AvatarImageRealmObject) it.next();
            if (!map.containsKey(avatarImageRealmObject)) {
                if ((avatarImageRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(avatarImageRealmObject)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) avatarImageRealmObject;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(avatarImageRealmObject, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(avatarImageRealmObject, Long.valueOf(jCreateRow));
                byte[] image = avatarImageRealmObject.getImage();
                if (image != null) {
                    Table.nativeSetByteArray(nativePtr, aVar.e, jCreateRow, image, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, AvatarImageRealmObject avatarImageRealmObject, Map<Z, Long> map) {
        if ((avatarImageRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(avatarImageRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) avatarImageRealmObject;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(AvatarImageRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AvatarImageRealmObject.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(avatarImageRealmObject, Long.valueOf(jCreateRow));
        byte[] image = avatarImageRealmObject.getImage();
        if (image != null) {
            Table.nativeSetByteArray(nativePtr, aVar.e, jCreateRow, image, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(AvatarImageRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AvatarImageRealmObject.class);
        while (it.hasNext()) {
            AvatarImageRealmObject avatarImageRealmObject = (AvatarImageRealmObject) it.next();
            if (!map.containsKey(avatarImageRealmObject)) {
                if ((avatarImageRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(avatarImageRealmObject)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) avatarImageRealmObject;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(avatarImageRealmObject, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(avatarImageRealmObject, Long.valueOf(jCreateRow));
                byte[] image = avatarImageRealmObject.getImage();
                if (image != null) {
                    Table.nativeSetByteArray(nativePtr, aVar.e, jCreateRow, image, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_realm_AvatarImageRealmObjectRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(AvatarImageRealmObject.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_realm_AvatarImageRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_avatarimagerealmobjectrealmproxy = new jp_tokyodisneyresort_portalapp_domain_realm_AvatarImageRealmObjectRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_realm_avatarimagerealmobjectrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.AvatarImageRealmObject, io.realm.B4
    /* JADX INFO: renamed from: J5 */
    public byte[] getImage() {
        this.c.e().i();
        return this.c.f().o(this.b.e);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.c != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.b = (a) dVar.c();
        J<AvatarImageRealmObject> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.AvatarImageRealmObject, io.realm.B4
    public void Og(byte[] bArr) {
        if (!this.c.g()) {
            this.c.e().i();
            if (bArr == null) {
                this.c.f().n(this.b.e);
                return;
            } else {
                this.c.f().u(this.b.e, bArr);
                return;
            }
        }
        if (this.c.c()) {
            io.realm.internal.q qVarF = this.c.f();
            if (bArr == null) {
                qVarF.b().N(this.b.e, qVarF.T(), true);
            } else {
                qVarF.b().H(this.b.e, qVarF.T(), bArr, true);
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        jp_tokyodisneyresort_portalapp_domain_realm_AvatarImageRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_avatarimagerealmobjectrealmproxy = (jp_tokyodisneyresort_portalapp_domain_realm_AvatarImageRealmObjectRealmProxy) obj;
        AbstractC1477a abstractC1477aE = this.c.e();
        AbstractC1477a abstractC1477aE2 = jp_tokyodisneyresort_portalapp_domain_realm_avatarimagerealmobjectrealmproxy.c.e();
        String path = abstractC1477aE.getPath();
        String path2 = abstractC1477aE2.getPath();
        if (path == null ? path2 != null : !path.equals(path2)) {
            return false;
        }
        if (abstractC1477aE.j0() != abstractC1477aE2.j0() || !abstractC1477aE.e.getVersionID().equals(abstractC1477aE2.e.getVersionID())) {
            return false;
        }
        String strS = this.c.f().b().s();
        String strS2 = jp_tokyodisneyresort_portalapp_domain_realm_avatarimagerealmobjectrealmproxy.c.f().b().s();
        if (strS == null ? strS2 == null : strS.equals(strS2)) {
            return this.c.f().T() == jp_tokyodisneyresort_portalapp_domain_realm_avatarimagerealmobjectrealmproxy.c.f().T();
        }
        return false;
    }

    public int hashCode() {
        String path = this.c.e().getPath();
        String strS = this.c.f().b().s();
        long jT = this.c.f().T();
        return ((((527 + (path != null ? path.hashCode() : 0)) * 31) + (strS != null ? strS.hashCode() : 0)) * 31) + ((int) ((jT >>> 32) ^ jT));
    }

    public String toString() {
        String str;
        if (!AbstractC1490c0.Ym(this)) {
            return "Invalid object";
        }
        StringBuilder sb = new StringBuilder("AvatarImageRealmObject = proxy[");
        sb.append("{image:");
        if (getImage() == null) {
            str = "null";
        } else {
            str = "binary(" + getImage().length + ")";
        }
        sb.append(str);
        sb.append("}");
        sb.append("]");
        return sb.toString();
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }
}
