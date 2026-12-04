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
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRouteStep;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy extends HotelRoomGuideRouteStep implements io.realm.internal.o, InterfaceC1628x2 {
    private static final OsObjectSchemaInfo i = kn();
    private a g;
    private J<HotelRoomGuideRouteStep> h;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;

        a(OsSchemaInfo osSchemaInfo) {
            super(6);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("HotelRoomGuideRouteStep");
            this.e = a("hotelGuideSignValue", "hotelGuideSignValue", osObjectSchemaInfoB);
            this.f = a("description", "description", osObjectSchemaInfoB);
            this.g = a("imageUrl", "imageUrl", osObjectSchemaInfoB);
            this.h = a("thumbnailImageUrl", "thumbnailImageUrl", osObjectSchemaInfoB);
            this.i = a("floor", "floor", osObjectSchemaInfoB);
            this.j = a("weight", "weight", osObjectSchemaInfoB);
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
            aVar2.j = aVar.j;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy() {
        this.h.k();
    }

    public static HotelRoomGuideRouteStep gn(M m, a aVar, HotelRoomGuideRouteStep hotelRoomGuideRouteStep, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(hotelRoomGuideRouteStep);
        if (oVar != null) {
            return (HotelRoomGuideRouteStep) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(HotelRoomGuideRouteStep.class), set);
        osObjectBuilder.n1(aVar.e, hotelRoomGuideRouteStep.getHotelGuideSignValue());
        osObjectBuilder.n1(aVar.f, hotelRoomGuideRouteStep.getDescription());
        osObjectBuilder.n1(aVar.g, hotelRoomGuideRouteStep.getImageUrl());
        osObjectBuilder.n1(aVar.h, hotelRoomGuideRouteStep.getThumbnailImageUrl());
        osObjectBuilder.h1(aVar.i, hotelRoomGuideRouteStep.getFloor());
        osObjectBuilder.h1(aVar.j, Integer.valueOf(hotelRoomGuideRouteStep.getWeight()));
        jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy jp_tokyodisneyresort_portalapp_domain_data_hotelroomguideroutesteprealmproxyQn = qn(m, osObjectBuilder.o1());
        map.put(hotelRoomGuideRouteStep, jp_tokyodisneyresort_portalapp_domain_data_hotelroomguideroutesteprealmproxyQn);
        return jp_tokyodisneyresort_portalapp_domain_data_hotelroomguideroutesteprealmproxyQn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static HotelRoomGuideRouteStep hn(M m, a aVar, HotelRoomGuideRouteStep hotelRoomGuideRouteStep, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((hotelRoomGuideRouteStep instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(hotelRoomGuideRouteStep)) {
            io.realm.internal.o oVar = (io.realm.internal.o) hotelRoomGuideRouteStep;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return hotelRoomGuideRouteStep;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(hotelRoomGuideRouteStep);
        return z2 != null ? (HotelRoomGuideRouteStep) z2 : gn(m, aVar, hotelRoomGuideRouteStep, z, map, set);
    }

    public static a in(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static HotelRoomGuideRouteStep jn(HotelRoomGuideRouteStep hotelRoomGuideRouteStep, int i2, int i3, Map<Z, io.realm.internal.o.a<Z>> map) {
        HotelRoomGuideRouteStep hotelRoomGuideRouteStep2;
        if (i2 > i3 || hotelRoomGuideRouteStep == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(hotelRoomGuideRouteStep);
        if (aVar == null) {
            hotelRoomGuideRouteStep2 = new HotelRoomGuideRouteStep();
            map.put(hotelRoomGuideRouteStep, new io.realm.internal.o.a<>(i2, hotelRoomGuideRouteStep2));
        } else {
            if (i2 >= aVar.a) {
                return (HotelRoomGuideRouteStep) aVar.b;
            }
            HotelRoomGuideRouteStep hotelRoomGuideRouteStep3 = (HotelRoomGuideRouteStep) aVar.b;
            aVar.a = i2;
            hotelRoomGuideRouteStep2 = hotelRoomGuideRouteStep3;
        }
        hotelRoomGuideRouteStep2.J7(hotelRoomGuideRouteStep.getHotelGuideSignValue());
        hotelRoomGuideRouteStep2.M3(hotelRoomGuideRouteStep.getDescription());
        hotelRoomGuideRouteStep2.K0(hotelRoomGuideRouteStep.getImageUrl());
        hotelRoomGuideRouteStep2.xl(hotelRoomGuideRouteStep.getThumbnailImageUrl());
        hotelRoomGuideRouteStep2.Uh(hotelRoomGuideRouteStep.getFloor());
        hotelRoomGuideRouteStep2.s1(hotelRoomGuideRouteStep.getWeight());
        return hotelRoomGuideRouteStep2;
    }

    private static OsObjectSchemaInfo kn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "HotelRoomGuideRouteStep", false, 6, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "hotelGuideSignValue", realmFieldType, false, false, false);
        bVar.b("", "description", realmFieldType, false, false, false);
        bVar.b("", "imageUrl", realmFieldType, false, false, false);
        bVar.b("", "thumbnailImageUrl", realmFieldType, false, false, false);
        RealmFieldType realmFieldType2 = RealmFieldType.INTEGER;
        bVar.b("", "floor", realmFieldType2, false, false, false);
        bVar.b("", "weight", realmFieldType2, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo ln() {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long mn(M m, HotelRoomGuideRouteStep hotelRoomGuideRouteStep, Map<Z, Long> map) {
        if ((hotelRoomGuideRouteStep instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(hotelRoomGuideRouteStep)) {
            io.realm.internal.o oVar = (io.realm.internal.o) hotelRoomGuideRouteStep;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(HotelRoomGuideRouteStep.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(HotelRoomGuideRouteStep.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(hotelRoomGuideRouteStep, Long.valueOf(jCreateRow));
        String hotelGuideSignValue = hotelRoomGuideRouteStep.getHotelGuideSignValue();
        if (hotelGuideSignValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, hotelGuideSignValue, false);
        }
        String description = hotelRoomGuideRouteStep.getDescription();
        if (description != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, description, false);
        }
        String imageUrl = hotelRoomGuideRouteStep.getImageUrl();
        if (imageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, imageUrl, false);
        }
        String thumbnailImageUrl = hotelRoomGuideRouteStep.getThumbnailImageUrl();
        if (thumbnailImageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, thumbnailImageUrl, false);
        }
        Integer floor = hotelRoomGuideRouteStep.getFloor();
        if (floor != null) {
            Table.nativeSetLong(nativePtr, aVar.i, jCreateRow, floor.longValue(), false);
        }
        Table.nativeSetLong(nativePtr, aVar.j, jCreateRow, hotelRoomGuideRouteStep.getWeight(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void nn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(HotelRoomGuideRouteStep.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(HotelRoomGuideRouteStep.class);
        while (it.hasNext()) {
            HotelRoomGuideRouteStep hotelRoomGuideRouteStep = (HotelRoomGuideRouteStep) it.next();
            if (!map.containsKey(hotelRoomGuideRouteStep)) {
                if ((hotelRoomGuideRouteStep instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(hotelRoomGuideRouteStep)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) hotelRoomGuideRouteStep;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(hotelRoomGuideRouteStep, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(hotelRoomGuideRouteStep, Long.valueOf(jCreateRow));
                String hotelGuideSignValue = hotelRoomGuideRouteStep.getHotelGuideSignValue();
                if (hotelGuideSignValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, hotelGuideSignValue, false);
                }
                String description = hotelRoomGuideRouteStep.getDescription();
                if (description != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, description, false);
                }
                String imageUrl = hotelRoomGuideRouteStep.getImageUrl();
                if (imageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, imageUrl, false);
                }
                String thumbnailImageUrl = hotelRoomGuideRouteStep.getThumbnailImageUrl();
                if (thumbnailImageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, thumbnailImageUrl, false);
                }
                Integer floor = hotelRoomGuideRouteStep.getFloor();
                if (floor != null) {
                    Table.nativeSetLong(nativePtr, aVar.i, jCreateRow, floor.longValue(), false);
                }
                Table.nativeSetLong(nativePtr, aVar.j, jCreateRow, hotelRoomGuideRouteStep.getWeight(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long on(M m, HotelRoomGuideRouteStep hotelRoomGuideRouteStep, Map<Z, Long> map) {
        if ((hotelRoomGuideRouteStep instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(hotelRoomGuideRouteStep)) {
            io.realm.internal.o oVar = (io.realm.internal.o) hotelRoomGuideRouteStep;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(HotelRoomGuideRouteStep.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(HotelRoomGuideRouteStep.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(hotelRoomGuideRouteStep, Long.valueOf(jCreateRow));
        String hotelGuideSignValue = hotelRoomGuideRouteStep.getHotelGuideSignValue();
        if (hotelGuideSignValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, hotelGuideSignValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String description = hotelRoomGuideRouteStep.getDescription();
        if (description != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, description, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String imageUrl = hotelRoomGuideRouteStep.getImageUrl();
        if (imageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, imageUrl, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String thumbnailImageUrl = hotelRoomGuideRouteStep.getThumbnailImageUrl();
        if (thumbnailImageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, thumbnailImageUrl, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        Integer floor = hotelRoomGuideRouteStep.getFloor();
        if (floor != null) {
            Table.nativeSetLong(nativePtr, aVar.i, jCreateRow, floor.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        Table.nativeSetLong(nativePtr, aVar.j, jCreateRow, hotelRoomGuideRouteStep.getWeight(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void pn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(HotelRoomGuideRouteStep.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(HotelRoomGuideRouteStep.class);
        while (it.hasNext()) {
            HotelRoomGuideRouteStep hotelRoomGuideRouteStep = (HotelRoomGuideRouteStep) it.next();
            if (!map.containsKey(hotelRoomGuideRouteStep)) {
                if ((hotelRoomGuideRouteStep instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(hotelRoomGuideRouteStep)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) hotelRoomGuideRouteStep;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(hotelRoomGuideRouteStep, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(hotelRoomGuideRouteStep, Long.valueOf(jCreateRow));
                String hotelGuideSignValue = hotelRoomGuideRouteStep.getHotelGuideSignValue();
                if (hotelGuideSignValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, hotelGuideSignValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String description = hotelRoomGuideRouteStep.getDescription();
                if (description != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, description, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String imageUrl = hotelRoomGuideRouteStep.getImageUrl();
                if (imageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, imageUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String thumbnailImageUrl = hotelRoomGuideRouteStep.getThumbnailImageUrl();
                if (thumbnailImageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, thumbnailImageUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                Integer floor = hotelRoomGuideRouteStep.getFloor();
                if (floor != null) {
                    Table.nativeSetLong(nativePtr, aVar.i, jCreateRow, floor.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                Table.nativeSetLong(nativePtr, aVar.j, jCreateRow, hotelRoomGuideRouteStep.getWeight(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy qn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(HotelRoomGuideRouteStep.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy jp_tokyodisneyresort_portalapp_domain_data_hotelroomguideroutesteprealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_hotelroomguideroutesteprealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRouteStep, io.realm.InterfaceC1628x2
    /* JADX INFO: renamed from: A0 */
    public String getImageUrl() {
        this.h.e().i();
        return this.h.f().O(this.g.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRouteStep, io.realm.InterfaceC1628x2
    public void J7(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.e);
                return;
            } else {
                this.h.f().a(this.g.e, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.e, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.e, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRouteStep, io.realm.InterfaceC1628x2
    public void K0(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.g);
                return;
            } else {
                this.h.f().a(this.g.g, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.h != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.g = (a) dVar.c();
        J<HotelRoomGuideRouteStep> j = new J<>(this);
        this.h = j;
        j.m(dVar.e());
        this.h.n(dVar.f());
        this.h.j(dVar.b());
        this.h.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRouteStep, io.realm.InterfaceC1628x2
    public void M3(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.f);
                return;
            } else {
                this.h.f().a(this.g.f, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRouteStep, io.realm.InterfaceC1628x2
    /* JADX INFO: renamed from: Nf */
    public String getHotelGuideSignValue() {
        this.h.e().i();
        return this.h.f().O(this.g.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRouteStep, io.realm.InterfaceC1628x2
    public void Uh(Integer num) {
        if (!this.h.g()) {
            this.h.e().i();
            if (num == null) {
                this.h.f().n(this.g.i);
                return;
            } else {
                this.h.f().j(this.g.i, num.intValue());
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (num == null) {
                qVarF.b().N(this.g.i, qVarF.T(), true);
            } else {
                qVarF.b().M(this.g.i, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRouteStep, io.realm.InterfaceC1628x2
    /* JADX INFO: renamed from: W3 */
    public String getDescription() {
        this.h.e().i();
        return this.h.f().O(this.g.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRouteStep, io.realm.InterfaceC1628x2
    /* JADX INFO: renamed from: X6 */
    public String getThumbnailImageUrl() {
        this.h.e().i();
        return this.h.f().O(this.g.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRouteStep, io.realm.InterfaceC1628x2
    /* JADX INFO: renamed from: e */
    public int getWeight() {
        this.h.e().i();
        return (int) this.h.f().E(this.g.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRouteStep, io.realm.InterfaceC1628x2
    /* JADX INFO: renamed from: rh */
    public Integer getFloor() {
        this.h.e().i();
        if (this.h.f().k(this.g.i)) {
            return null;
        }
        return Integer.valueOf((int) this.h.f().E(this.g.i));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRouteStep, io.realm.InterfaceC1628x2
    public void s1(int i2) {
        if (!this.h.g()) {
            this.h.e().i();
            this.h.f().j(this.g.j, i2);
        } else if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            qVarF.b().M(this.g.j, qVarF.T(), i2, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.h;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRouteStep, io.realm.InterfaceC1628x2
    public void xl(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.h);
                return;
            } else {
                this.h.f().a(this.g.h, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.h, qVarF.T(), str, true);
            }
        }
    }
}
