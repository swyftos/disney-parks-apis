package io.realm;

import io.realm.exceptions.RealmException;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.Avatar;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_AvatarRealmProxy extends Avatar implements io.realm.internal.o, A1 {
    private static final OsObjectSchemaInfo h = fn();
    private a f;
    private J<Avatar> g;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;

        a(OsSchemaInfo osSchemaInfo) {
            super(5);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("Avatar");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("name", "name", osObjectSchemaInfoB);
            this.g = a("nameKana", "nameKana", osObjectSchemaInfoB);
            this.h = a("image", "image", osObjectSchemaInfoB);
            this.i = a("animationUrl", "animationUrl", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
            aVar2.h = aVar.h;
            aVar2.i = aVar.i;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_AvatarRealmProxy() {
        this.g.k();
    }

    public static Avatar bn(M m, a aVar, Avatar avatar, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(avatar);
        if (oVar != null) {
            return (Avatar) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Avatar.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(avatar.getId()));
        osObjectBuilder.n1(aVar.f, avatar.getName());
        osObjectBuilder.n1(aVar.g, avatar.getNameKana());
        osObjectBuilder.n1(aVar.h, avatar.getImage());
        osObjectBuilder.n1(aVar.i, avatar.getAnimationUrl());
        jp_tokyodisneyresort_portalapp_domain_data_AvatarRealmProxy jp_tokyodisneyresort_portalapp_domain_data_avatarrealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(avatar, jp_tokyodisneyresort_portalapp_domain_data_avatarrealmproxyLn);
        return jp_tokyodisneyresort_portalapp_domain_data_avatarrealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Avatar cn(M m, a aVar, Avatar avatar, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((avatar instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(avatar)) {
            io.realm.internal.o oVar = (io.realm.internal.o) avatar;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return avatar;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(avatar);
        if (oVar2 != null) {
            return (Avatar) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_AvatarRealmProxy jp_tokyodisneyresort_portalapp_domain_data_avatarrealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(Avatar.class);
            long jG = tableN1.g(aVar.e, avatar.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_avatarrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_AvatarRealmProxy();
                    map.put(avatar, jp_tokyodisneyresort_portalapp_domain_data_avatarrealmproxy);
                    dVar.a();
                    z2 = z;
                } catch (Throwable th) {
                    dVar.a();
                    throw th;
                }
            }
        } else {
            z2 = z;
        }
        return z2 ? mn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_avatarrealmproxy, avatar, map, set) : bn(m, aVar, avatar, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Avatar en(Avatar avatar, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        Avatar avatar2;
        if (i > i2 || avatar == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(avatar);
        if (aVar == null) {
            avatar2 = new Avatar();
            map.put(avatar, new io.realm.internal.o.a<>(i, avatar2));
        } else {
            if (i >= aVar.a) {
                return (Avatar) aVar.b;
            }
            Avatar avatar3 = (Avatar) aVar.b;
            aVar.a = i;
            avatar2 = avatar3;
        }
        avatar2.d(avatar.getId());
        avatar2.b(avatar.getName());
        avatar2.R(avatar.getNameKana());
        avatar2.He(avatar.getImage());
        avatar2.ul(avatar.getAnimationUrl());
        return avatar2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "Avatar", false, 5, 0);
        bVar.b("", "id", RealmFieldType.INTEGER, true, false, true);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "name", realmFieldType, false, false, true);
        bVar.b("", "nameKana", realmFieldType, false, false, true);
        bVar.b("", "image", realmFieldType, false, false, true);
        bVar.b("", "animationUrl", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, Avatar avatar, Map<Z, Long> map) {
        if ((avatar instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(avatar)) {
            io.realm.internal.o oVar = (io.realm.internal.o) avatar;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Avatar.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Avatar.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(avatar.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, avatar.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(avatar.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(avatar, Long.valueOf(jNativeFindFirstInt));
        String name = avatar.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        }
        String nameKana = avatar.getNameKana();
        if (nameKana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
        }
        String image = avatar.getImage();
        if (image != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, image, false);
        }
        String animationUrl = avatar.getAnimationUrl();
        if (animationUrl != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, animationUrl, false);
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Avatar.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Avatar.class);
        long j = aVar.e;
        while (it.hasNext()) {
            Avatar avatar = (Avatar) it.next();
            if (!map.containsKey(avatar)) {
                if ((avatar instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(avatar)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) avatar;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(avatar, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(avatar.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, avatar.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(avatar.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(avatar, Long.valueOf(jNativeFindFirstInt));
                String name = avatar.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                }
                String nameKana = avatar.getNameKana();
                if (nameKana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
                }
                String image = avatar.getImage();
                if (image != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, image, false);
                }
                String animationUrl = avatar.getAnimationUrl();
                if (animationUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, animationUrl, false);
                }
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, Avatar avatar, Map<Z, Long> map) {
        if ((avatar instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(avatar)) {
            io.realm.internal.o oVar = (io.realm.internal.o) avatar;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Avatar.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Avatar.class);
        long j = aVar.e;
        avatar.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, avatar.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(avatar.getId()));
        }
        map.put(avatar, Long.valueOf(jNativeFindFirstInt));
        String name = avatar.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        String nameKana = avatar.getNameKana();
        if (nameKana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        }
        String image = avatar.getImage();
        if (image != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, image, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
        }
        String animationUrl = avatar.getAnimationUrl();
        if (animationUrl != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, animationUrl, false);
            return jNativeFindFirstInt;
        }
        Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Avatar.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Avatar.class);
        long j = aVar.e;
        while (it.hasNext()) {
            Avatar avatar = (Avatar) it.next();
            if (!map.containsKey(avatar)) {
                if ((avatar instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(avatar)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) avatar;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(avatar, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                avatar.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, avatar.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(avatar.getId()));
                }
                map.put(avatar, Long.valueOf(jNativeFindFirstInt));
                String name = avatar.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                String nameKana = avatar.getNameKana();
                if (nameKana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, nameKana, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                String image = avatar.getImage();
                if (image != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, image, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
                }
                String animationUrl = avatar.getAnimationUrl();
                if (animationUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, animationUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
                }
                j = j2;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_AvatarRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(Avatar.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_AvatarRealmProxy jp_tokyodisneyresort_portalapp_domain_data_avatarrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_AvatarRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_avatarrealmproxy;
    }

    static Avatar mn(M m, a aVar, Avatar avatar, Avatar avatar2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Avatar.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(avatar2.getId()));
        osObjectBuilder.n1(aVar.f, avatar2.getName());
        osObjectBuilder.n1(aVar.g, avatar2.getNameKana());
        osObjectBuilder.n1(aVar.h, avatar2.getImage());
        osObjectBuilder.n1(aVar.i, avatar2.getAnimationUrl());
        osObjectBuilder.p1();
        return avatar;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Avatar, io.realm.A1
    /* JADX INFO: renamed from: B9 */
    public String getAnimationUrl() {
        this.g.e().i();
        return this.g.f().O(this.f.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Avatar, io.realm.A1
    public void He(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'image' to null.");
            }
            this.g.f().a(this.f.h, str);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'image' to null.");
            }
            qVarF.b().O(this.f.h, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Avatar, io.realm.A1
    /* JADX INFO: renamed from: J5 */
    public String getImage() {
        this.g.e().i();
        return this.g.f().O(this.f.h);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.g != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.f = (a) dVar.c();
        J<Avatar> j = new J<>(this);
        this.g = j;
        j.m(dVar.e());
        this.g.n(dVar.f());
        this.g.j(dVar.b());
        this.g.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Avatar, io.realm.A1
    /* JADX INFO: renamed from: Q */
    public String getNameKana() {
        this.g.e().i();
        return this.g.f().O(this.f.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Avatar, io.realm.A1
    public void R(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nameKana' to null.");
            }
            this.g.f().a(this.f.g, str);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nameKana' to null.");
            }
            qVarF.b().O(this.f.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Avatar, io.realm.A1
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.g.e().i();
        return this.g.f().E(this.f.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Avatar, io.realm.A1
    public void b(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.g.f().a(this.f.f, str);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.f.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Avatar, io.realm.A1
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.g.e().i();
        return this.g.f().O(this.f.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Avatar, io.realm.A1
    public void d(long j) {
        if (this.g.g()) {
            return;
        }
        this.g.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Avatar, io.realm.A1
    public void ul(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                this.g.f().n(this.f.i);
                return;
            } else {
                this.g.f().a(this.f.i, str);
                return;
            }
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                qVarF.b().N(this.f.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.f.i, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.g;
    }
}
