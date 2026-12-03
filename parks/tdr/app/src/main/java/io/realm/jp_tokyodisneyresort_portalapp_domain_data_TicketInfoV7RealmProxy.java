package io.realm;

import io.realm.internal.OsList;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.AvailablePark;
import jp.tokyodisneyresort.portalapp.domain.data.SpecifiedUseDate;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.domain.data.TicketUsedStatusResponseV3;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxy extends TicketInfoV7 implements io.realm.internal.o, q4 {
    private static final OsObjectSchemaInfo N = wo();
    private a J;
    private J<TicketInfoV7> K;
    private W<AvailablePark> L;
    private W<SpecifiedUseDate> M;

    static final class a extends io.realm.internal.c {
        long A;
        long B;
        long C;
        long D;
        long E;
        long F;
        long G;
        long H;
        long I;
        long J;
        long K;
        long L;
        long M;
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;
        long k;
        long l;
        long m;
        long n;
        long o;
        long p;
        long q;
        long r;
        long s;
        long t;
        long u;
        long v;
        long w;
        long x;
        long y;
        long z;

        a(OsSchemaInfo osSchemaInfo) {
            super(35);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("TicketInfoV7");
            this.e = a("uses", "uses", osObjectSchemaInfoB);
            this.f = a("isAdmitted", "isAdmitted", osObjectSchemaInfoB);
            this.g = a("ticketNo", "ticketNo", osObjectSchemaInfoB);
            this.h = a("encryptTicketNo", "encryptTicketNo", osObjectSchemaInfoB);
            this.i = a("verificationValue", "verificationValue", osObjectSchemaInfoB);
            this.j = a("ticketName", "ticketName", osObjectSchemaInfoB);
            this.k = a("ticketCode", "ticketCode", osObjectSchemaInfoB);
            this.l = a("ticketAgeTypeValue", "ticketAgeTypeValue", osObjectSchemaInfoB);
            this.m = a("ageDivName", "ageDivName", osObjectSchemaInfoB);
            this.n = a("availableParks", "availableParks", osObjectSchemaInfoB);
            this.o = a("validTermDay", "validTermDay", osObjectSchemaInfoB);
            this.p = a("designatedDateTicket", "designatedDateTicket", osObjectSchemaInfoB);
            this.q = a("annualPass", "annualPass", osObjectSchemaInfoB);
            this.r = a("ticketPrice", "ticketPrice", osObjectSchemaInfoB);
            this.s = a("ticketPrintStatusValue", "ticketPrintStatusValue", osObjectSchemaInfoB);
            this.t = a("ticketSpecificCategoryValue", "ticketSpecificCategoryValue", osObjectSchemaInfoB);
            this.u = a("ticketUsed", "ticketUsed", osObjectSchemaInfoB);
            this.v = a("specifiedUseDates", "specifiedUseDates", osObjectSchemaInfoB);
            this.w = a("useValidStartDate", "useValidStartDate", osObjectSchemaInfoB);
            this.x = a("useValidEndDate", "useValidEndDate", osObjectSchemaInfoB);
            this.y = a("expirationDate", "expirationDate", osObjectSchemaInfoB);
            this.z = a("isValidTicket", "isValidTicket", osObjectSchemaInfoB);
            this.A = a("shoppingUseStatusValue", "shoppingUseStatusValue", osObjectSchemaInfoB);
            this.B = a("shoppingUseDateTime", "shoppingUseDateTime", osObjectSchemaInfoB);
            this.C = a("buyerName", "buyerName", osObjectSchemaInfoB);
            this.D = a("nickname", "nickname", osObjectSchemaInfoB);
            this.E = a("qrCode", "qrCode", osObjectSchemaInfoB);
            this.F = a("qrCodeWithMargin", "qrCodeWithMargin", osObjectSchemaInfoB);
            this.G = a("parkEnterSecurityFlg", "parkEnterSecurityFlg", osObjectSchemaInfoB);
            this.H = a("availableAllNight", "availableAllNight", osObjectSchemaInfoB);
            this.I = a("annotationHtml", "annotationHtml", osObjectSchemaInfoB);
            this.J = a("noticeHtml", "noticeHtml", osObjectSchemaInfoB);
            this.K = a("imageUrl", "imageUrl", osObjectSchemaInfoB);
            this.L = a("isLinkedOtherAccount", "isLinkedOtherAccount", osObjectSchemaInfoB);
            this.M = a("fsATicketFlg", "fsATicketFlg", osObjectSchemaInfoB);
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
            aVar2.k = aVar.k;
            aVar2.l = aVar.l;
            aVar2.m = aVar.m;
            aVar2.n = aVar.n;
            aVar2.o = aVar.o;
            aVar2.p = aVar.p;
            aVar2.q = aVar.q;
            aVar2.r = aVar.r;
            aVar2.s = aVar.s;
            aVar2.t = aVar.t;
            aVar2.u = aVar.u;
            aVar2.v = aVar.v;
            aVar2.w = aVar.w;
            aVar2.x = aVar.x;
            aVar2.y = aVar.y;
            aVar2.z = aVar.z;
            aVar2.A = aVar.A;
            aVar2.B = aVar.B;
            aVar2.C = aVar.C;
            aVar2.D = aVar.D;
            aVar2.E = aVar.E;
            aVar2.F = aVar.F;
            aVar2.G = aVar.G;
            aVar2.H = aVar.H;
            aVar2.I = aVar.I;
            aVar2.J = aVar.J;
            aVar2.K = aVar.K;
            aVar2.L = aVar.L;
            aVar2.M = aVar.M;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxy() {
        this.K.k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Ao(M m, TicketInfoV7 ticketInfoV7, Map<Z, Long> map) {
        long j;
        long j2;
        long j3;
        long j4;
        if ((ticketInfoV7 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketInfoV7)) {
            io.realm.internal.o oVar = (io.realm.internal.o) ticketInfoV7;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(TicketInfoV7.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketInfoV7.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(ticketInfoV7, Long.valueOf(jCreateRow));
        TicketUsedStatusResponseV3 uses = ticketInfoV7.getUses();
        if (uses != null) {
            Long lValueOf = map.get(uses);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketUsedStatusResponseV3RealmProxy.on(m, uses, map));
            }
            Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.e, jCreateRow);
        }
        Boolean isAdmitted = ticketInfoV7.getIsAdmitted();
        if (isAdmitted != null) {
            Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, isAdmitted.booleanValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String ticketNo = ticketInfoV7.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String encryptTicketNo = ticketInfoV7.getEncryptTicketNo();
        if (encryptTicketNo != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, encryptTicketNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String verificationValue = ticketInfoV7.getVerificationValue();
        if (verificationValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, verificationValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        String ticketName = ticketInfoV7.getTicketName();
        if (ticketName != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, ticketName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        String ticketCode = ticketInfoV7.getTicketCode();
        if (ticketCode != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, ticketCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
        }
        String ticketAgeTypeValue = ticketInfoV7.getTicketAgeTypeValue();
        if (ticketAgeTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, ticketAgeTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
        }
        String ageDivName = ticketInfoV7.getAgeDivName();
        if (ageDivName != null) {
            Table.nativeSetString(nativePtr, aVar.m, jCreateRow, ageDivName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.m, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.n);
        W<AvailablePark> availableParks = ticketInfoV7.getAvailableParks();
        if (availableParks == null || availableParks.size() != osList.Y()) {
            j = nativePtr;
            osList.K();
            if (availableParks != null) {
                for (AvailablePark availablePark : availableParks) {
                    Long lValueOf2 = map.get(availablePark);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy.kn(m, availablePark, map));
                    }
                    osList.k(lValueOf2.longValue());
                }
            }
        } else {
            int size = availableParks.size();
            int i = 0;
            while (i < size) {
                AvailablePark availablePark2 = availableParks.get(i);
                Long lValueOf3 = map.get(availablePark2);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy.kn(m, availablePark2, map));
                }
                osList.V(i, lValueOf3.longValue());
                i++;
                nativePtr = nativePtr;
            }
            j = nativePtr;
        }
        Integer validTermDay = ticketInfoV7.getValidTermDay();
        if (validTermDay != null) {
            long j9 = aVar.o;
            long jLongValue = validTermDay.longValue();
            j2 = j;
            Table.nativeSetLong(j2, j9, jCreateRow, jLongValue, false);
        } else {
            j2 = j;
            Table.nativeSetNull(j2, aVar.o, jCreateRow, false);
        }
        Boolean designatedDateTicket = ticketInfoV7.getDesignatedDateTicket();
        if (designatedDateTicket != null) {
            Table.nativeSetBoolean(j2, aVar.p, jCreateRow, designatedDateTicket.booleanValue(), false);
        } else {
            Table.nativeSetNull(j2, aVar.p, jCreateRow, false);
        }
        Boolean annualPass = ticketInfoV7.getAnnualPass();
        if (annualPass != null) {
            Table.nativeSetBoolean(j2, aVar.q, jCreateRow, annualPass.booleanValue(), false);
        } else {
            Table.nativeSetNull(j2, aVar.q, jCreateRow, false);
        }
        Integer ticketPrice = ticketInfoV7.getTicketPrice();
        if (ticketPrice != null) {
            Table.nativeSetLong(j2, aVar.r, jCreateRow, ticketPrice.longValue(), false);
        } else {
            Table.nativeSetNull(j2, aVar.r, jCreateRow, false);
        }
        String ticketPrintStatusValue = ticketInfoV7.getTicketPrintStatusValue();
        if (ticketPrintStatusValue != null) {
            Table.nativeSetString(j2, aVar.s, jCreateRow, ticketPrintStatusValue, false);
        } else {
            Table.nativeSetNull(j2, aVar.s, jCreateRow, false);
        }
        String ticketSpecificCategoryValue = ticketInfoV7.getTicketSpecificCategoryValue();
        if (ticketSpecificCategoryValue != null) {
            Table.nativeSetString(j2, aVar.t, jCreateRow, ticketSpecificCategoryValue, false);
        } else {
            Table.nativeSetNull(j2, aVar.t, jCreateRow, false);
        }
        Boolean ticketUsed = ticketInfoV7.getTicketUsed();
        if (ticketUsed != null) {
            Table.nativeSetBoolean(j2, aVar.u, jCreateRow, ticketUsed.booleanValue(), false);
        } else {
            Table.nativeSetNull(j2, aVar.u, jCreateRow, false);
        }
        OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.v);
        W<SpecifiedUseDate> specifiedUseDates = ticketInfoV7.getSpecifiedUseDates();
        if (specifiedUseDates == null || specifiedUseDates.size() != osList2.Y()) {
            j3 = j2;
            osList2.K();
            if (specifiedUseDates != null) {
                for (SpecifiedUseDate specifiedUseDate : specifiedUseDates) {
                    Long lValueOf4 = map.get(specifiedUseDate);
                    if (lValueOf4 == null) {
                        lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy.jn(m, specifiedUseDate, map));
                    }
                    osList2.k(lValueOf4.longValue());
                }
            }
        } else {
            int size2 = specifiedUseDates.size();
            int i2 = 0;
            while (i2 < size2) {
                SpecifiedUseDate specifiedUseDate2 = specifiedUseDates.get(i2);
                Long lValueOf5 = map.get(specifiedUseDate2);
                if (lValueOf5 == null) {
                    lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy.jn(m, specifiedUseDate2, map));
                }
                osList2.V(i2, lValueOf5.longValue());
                i2++;
                specifiedUseDates = specifiedUseDates;
                j2 = j2;
            }
            j3 = j2;
        }
        Date useValidStartDate = ticketInfoV7.getUseValidStartDate();
        if (useValidStartDate != null) {
            j4 = j3;
            Table.nativeSetTimestamp(j4, aVar.w, jCreateRow, useValidStartDate.getTime(), false);
        } else {
            j4 = j3;
            Table.nativeSetNull(j4, aVar.w, jCreateRow, false);
        }
        Date useValidEndDate = ticketInfoV7.getUseValidEndDate();
        if (useValidEndDate != null) {
            Table.nativeSetTimestamp(j4, aVar.x, jCreateRow, useValidEndDate.getTime(), false);
        } else {
            Table.nativeSetNull(j4, aVar.x, jCreateRow, false);
        }
        Date expirationDate = ticketInfoV7.getExpirationDate();
        if (expirationDate != null) {
            Table.nativeSetTimestamp(j4, aVar.y, jCreateRow, expirationDate.getTime(), false);
        } else {
            Table.nativeSetNull(j4, aVar.y, jCreateRow, false);
        }
        Boolean isValidTicket = ticketInfoV7.getIsValidTicket();
        if (isValidTicket != null) {
            Table.nativeSetBoolean(j4, aVar.z, jCreateRow, isValidTicket.booleanValue(), false);
        } else {
            Table.nativeSetNull(j4, aVar.z, jCreateRow, false);
        }
        String shoppingUseStatusValue = ticketInfoV7.getShoppingUseStatusValue();
        if (shoppingUseStatusValue != null) {
            Table.nativeSetString(j4, aVar.A, jCreateRow, shoppingUseStatusValue, false);
        } else {
            Table.nativeSetNull(j4, aVar.A, jCreateRow, false);
        }
        Date shoppingUseDateTime = ticketInfoV7.getShoppingUseDateTime();
        if (shoppingUseDateTime != null) {
            Table.nativeSetTimestamp(j4, aVar.B, jCreateRow, shoppingUseDateTime.getTime(), false);
        } else {
            Table.nativeSetNull(j4, aVar.B, jCreateRow, false);
        }
        String buyerName = ticketInfoV7.getBuyerName();
        if (buyerName != null) {
            Table.nativeSetString(j4, aVar.C, jCreateRow, buyerName, false);
        } else {
            Table.nativeSetNull(j4, aVar.C, jCreateRow, false);
        }
        String nickname = ticketInfoV7.getNickname();
        if (nickname != null) {
            Table.nativeSetString(j4, aVar.D, jCreateRow, nickname, false);
        } else {
            Table.nativeSetNull(j4, aVar.D, jCreateRow, false);
        }
        String qrCode = ticketInfoV7.getQrCode();
        if (qrCode != null) {
            Table.nativeSetString(j4, aVar.E, jCreateRow, qrCode, false);
        } else {
            Table.nativeSetNull(j4, aVar.E, jCreateRow, false);
        }
        String qrCodeWithMargin = ticketInfoV7.getQrCodeWithMargin();
        if (qrCodeWithMargin != null) {
            Table.nativeSetString(j4, aVar.F, jCreateRow, qrCodeWithMargin, false);
        } else {
            Table.nativeSetNull(j4, aVar.F, jCreateRow, false);
        }
        Boolean parkEnterSecurityFlg = ticketInfoV7.getParkEnterSecurityFlg();
        if (parkEnterSecurityFlg != null) {
            Table.nativeSetBoolean(j4, aVar.G, jCreateRow, parkEnterSecurityFlg.booleanValue(), false);
        } else {
            Table.nativeSetNull(j4, aVar.G, jCreateRow, false);
        }
        Table.nativeSetBoolean(j4, aVar.H, jCreateRow, ticketInfoV7.getAvailableAllNight(), false);
        String annotationHtml = ticketInfoV7.getAnnotationHtml();
        if (annotationHtml != null) {
            Table.nativeSetString(j4, aVar.I, jCreateRow, annotationHtml, false);
        } else {
            Table.nativeSetNull(j4, aVar.I, jCreateRow, false);
        }
        String noticeHtml = ticketInfoV7.getNoticeHtml();
        if (noticeHtml != null) {
            Table.nativeSetString(j4, aVar.J, jCreateRow, noticeHtml, false);
        } else {
            Table.nativeSetNull(j4, aVar.J, jCreateRow, false);
        }
        String imageUrl = ticketInfoV7.getImageUrl();
        if (imageUrl != null) {
            Table.nativeSetString(j4, aVar.K, jCreateRow, imageUrl, false);
        } else {
            Table.nativeSetNull(j4, aVar.K, jCreateRow, false);
        }
        Boolean isLinkedOtherAccount = ticketInfoV7.getIsLinkedOtherAccount();
        if (isLinkedOtherAccount != null) {
            Table.nativeSetBoolean(j4, aVar.L, jCreateRow, isLinkedOtherAccount.booleanValue(), false);
        } else {
            Table.nativeSetNull(j4, aVar.L, jCreateRow, false);
        }
        Boolean fsATicketFlg = ticketInfoV7.getFsATicketFlg();
        if (fsATicketFlg != null) {
            Table.nativeSetBoolean(j4, aVar.M, jCreateRow, fsATicketFlg.booleanValue(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(j4, aVar.M, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Bo(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        long j;
        long j2;
        Table table;
        long j3;
        Table tableN1 = m.n1(TicketInfoV7.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketInfoV7.class);
        while (it.hasNext()) {
            TicketInfoV7 ticketInfoV7 = (TicketInfoV7) it.next();
            if (!map.containsKey(ticketInfoV7)) {
                if ((ticketInfoV7 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketInfoV7)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) ticketInfoV7;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(ticketInfoV7, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(ticketInfoV7, Long.valueOf(jCreateRow));
                TicketUsedStatusResponseV3 uses = ticketInfoV7.getUses();
                if (uses != null) {
                    Long lValueOf = map.get(uses);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketUsedStatusResponseV3RealmProxy.on(m, uses, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.e, jCreateRow);
                }
                Boolean isAdmitted = ticketInfoV7.getIsAdmitted();
                if (isAdmitted != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, isAdmitted.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String ticketNo = ticketInfoV7.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String encryptTicketNo = ticketInfoV7.getEncryptTicketNo();
                if (encryptTicketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, encryptTicketNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String verificationValue = ticketInfoV7.getVerificationValue();
                if (verificationValue != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, verificationValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                String ticketName = ticketInfoV7.getTicketName();
                if (ticketName != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, ticketName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
                String ticketCode = ticketInfoV7.getTicketCode();
                if (ticketCode != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, ticketCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
                }
                String ticketAgeTypeValue = ticketInfoV7.getTicketAgeTypeValue();
                if (ticketAgeTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, ticketAgeTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
                }
                String ageDivName = ticketInfoV7.getAgeDivName();
                if (ageDivName != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jCreateRow, ageDivName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.m, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.n);
                W<AvailablePark> availableParks = ticketInfoV7.getAvailableParks();
                if (availableParks == null || availableParks.size() != osList.Y()) {
                    j = nativePtr;
                    osList.K();
                    if (availableParks != null) {
                        for (AvailablePark availablePark : availableParks) {
                            Long lValueOf2 = map.get(availablePark);
                            if (lValueOf2 == null) {
                                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy.kn(m, availablePark, map));
                            }
                            osList.k(lValueOf2.longValue());
                        }
                    }
                } else {
                    int size = availableParks.size();
                    int i = 0;
                    while (i < size) {
                        AvailablePark availablePark2 = availableParks.get(i);
                        Long lValueOf3 = map.get(availablePark2);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy.kn(m, availablePark2, map));
                        }
                        osList.V(i, lValueOf3.longValue());
                        i++;
                        nativePtr = nativePtr;
                    }
                    j = nativePtr;
                }
                Integer validTermDay = ticketInfoV7.getValidTermDay();
                if (validTermDay != null) {
                    long j4 = aVar.o;
                    long jLongValue = validTermDay.longValue();
                    j2 = j;
                    Table.nativeSetLong(j2, j4, jCreateRow, jLongValue, false);
                } else {
                    j2 = j;
                    Table.nativeSetNull(j2, aVar.o, jCreateRow, false);
                }
                Boolean designatedDateTicket = ticketInfoV7.getDesignatedDateTicket();
                if (designatedDateTicket != null) {
                    Table.nativeSetBoolean(j2, aVar.p, jCreateRow, designatedDateTicket.booleanValue(), false);
                } else {
                    Table.nativeSetNull(j2, aVar.p, jCreateRow, false);
                }
                Boolean annualPass = ticketInfoV7.getAnnualPass();
                if (annualPass != null) {
                    Table.nativeSetBoolean(j2, aVar.q, jCreateRow, annualPass.booleanValue(), false);
                } else {
                    Table.nativeSetNull(j2, aVar.q, jCreateRow, false);
                }
                Integer ticketPrice = ticketInfoV7.getTicketPrice();
                if (ticketPrice != null) {
                    Table.nativeSetLong(j2, aVar.r, jCreateRow, ticketPrice.longValue(), false);
                } else {
                    Table.nativeSetNull(j2, aVar.r, jCreateRow, false);
                }
                String ticketPrintStatusValue = ticketInfoV7.getTicketPrintStatusValue();
                if (ticketPrintStatusValue != null) {
                    Table.nativeSetString(j2, aVar.s, jCreateRow, ticketPrintStatusValue, false);
                } else {
                    Table.nativeSetNull(j2, aVar.s, jCreateRow, false);
                }
                String ticketSpecificCategoryValue = ticketInfoV7.getTicketSpecificCategoryValue();
                if (ticketSpecificCategoryValue != null) {
                    Table.nativeSetString(j2, aVar.t, jCreateRow, ticketSpecificCategoryValue, false);
                } else {
                    Table.nativeSetNull(j2, aVar.t, jCreateRow, false);
                }
                Boolean ticketUsed = ticketInfoV7.getTicketUsed();
                if (ticketUsed != null) {
                    Table.nativeSetBoolean(j2, aVar.u, jCreateRow, ticketUsed.booleanValue(), false);
                } else {
                    Table.nativeSetNull(j2, aVar.u, jCreateRow, false);
                }
                OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.v);
                W<SpecifiedUseDate> specifiedUseDates = ticketInfoV7.getSpecifiedUseDates();
                if (specifiedUseDates == null || specifiedUseDates.size() != osList2.Y()) {
                    table = tableN1;
                    j3 = j2;
                    osList2.K();
                    if (specifiedUseDates != null) {
                        for (SpecifiedUseDate specifiedUseDate : specifiedUseDates) {
                            Long lValueOf4 = map.get(specifiedUseDate);
                            if (lValueOf4 == null) {
                                lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy.jn(m, specifiedUseDate, map));
                            }
                            osList2.k(lValueOf4.longValue());
                        }
                    }
                } else {
                    int size2 = specifiedUseDates.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        SpecifiedUseDate specifiedUseDate2 = specifiedUseDates.get(i2);
                        Long lValueOf5 = map.get(specifiedUseDate2);
                        if (lValueOf5 == null) {
                            lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy.jn(m, specifiedUseDate2, map));
                        }
                        osList2.V(i2, lValueOf5.longValue());
                        i2++;
                        tableN1 = tableN1;
                        j2 = j2;
                    }
                    table = tableN1;
                    j3 = j2;
                }
                Date useValidStartDate = ticketInfoV7.getUseValidStartDate();
                if (useValidStartDate != null) {
                    nativePtr = j3;
                    Table.nativeSetTimestamp(nativePtr, aVar.w, jCreateRow, useValidStartDate.getTime(), false);
                } else {
                    nativePtr = j3;
                    Table.nativeSetNull(nativePtr, aVar.w, jCreateRow, false);
                }
                Date useValidEndDate = ticketInfoV7.getUseValidEndDate();
                if (useValidEndDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.x, jCreateRow, useValidEndDate.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.x, jCreateRow, false);
                }
                Date expirationDate = ticketInfoV7.getExpirationDate();
                if (expirationDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.y, jCreateRow, expirationDate.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.y, jCreateRow, false);
                }
                Boolean isValidTicket = ticketInfoV7.getIsValidTicket();
                if (isValidTicket != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.z, jCreateRow, isValidTicket.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.z, jCreateRow, false);
                }
                String shoppingUseStatusValue = ticketInfoV7.getShoppingUseStatusValue();
                if (shoppingUseStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.A, jCreateRow, shoppingUseStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.A, jCreateRow, false);
                }
                Date shoppingUseDateTime = ticketInfoV7.getShoppingUseDateTime();
                if (shoppingUseDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.B, jCreateRow, shoppingUseDateTime.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.B, jCreateRow, false);
                }
                String buyerName = ticketInfoV7.getBuyerName();
                if (buyerName != null) {
                    Table.nativeSetString(nativePtr, aVar.C, jCreateRow, buyerName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.C, jCreateRow, false);
                }
                String nickname = ticketInfoV7.getNickname();
                if (nickname != null) {
                    Table.nativeSetString(nativePtr, aVar.D, jCreateRow, nickname, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.D, jCreateRow, false);
                }
                String qrCode = ticketInfoV7.getQrCode();
                if (qrCode != null) {
                    Table.nativeSetString(nativePtr, aVar.E, jCreateRow, qrCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.E, jCreateRow, false);
                }
                String qrCodeWithMargin = ticketInfoV7.getQrCodeWithMargin();
                if (qrCodeWithMargin != null) {
                    Table.nativeSetString(nativePtr, aVar.F, jCreateRow, qrCodeWithMargin, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.F, jCreateRow, false);
                }
                Boolean parkEnterSecurityFlg = ticketInfoV7.getParkEnterSecurityFlg();
                if (parkEnterSecurityFlg != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.G, jCreateRow, parkEnterSecurityFlg.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.G, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.H, jCreateRow, ticketInfoV7.getAvailableAllNight(), false);
                String annotationHtml = ticketInfoV7.getAnnotationHtml();
                if (annotationHtml != null) {
                    Table.nativeSetString(nativePtr, aVar.I, jCreateRow, annotationHtml, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.I, jCreateRow, false);
                }
                String noticeHtml = ticketInfoV7.getNoticeHtml();
                if (noticeHtml != null) {
                    Table.nativeSetString(nativePtr, aVar.J, jCreateRow, noticeHtml, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.J, jCreateRow, false);
                }
                String imageUrl = ticketInfoV7.getImageUrl();
                if (imageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.K, jCreateRow, imageUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.K, jCreateRow, false);
                }
                Boolean isLinkedOtherAccount = ticketInfoV7.getIsLinkedOtherAccount();
                if (isLinkedOtherAccount != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.L, jCreateRow, isLinkedOtherAccount.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.L, jCreateRow, false);
                }
                Boolean fsATicketFlg = ticketInfoV7.getFsATicketFlg();
                if (fsATicketFlg != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.M, jCreateRow, fsATicketFlg.booleanValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.M, jCreateRow, false);
                }
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxy Co(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(TicketInfoV7.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxy jp_tokyodisneyresort_portalapp_domain_data_ticketinfov7realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_ticketinfov7realmproxy;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x017f  */
    /* JADX WARN: Code duplicated, block: B:19:0x018d  */
    /* JADX WARN: Code duplicated, block: B:21:0x019c  */
    /* JADX WARN: Code duplicated, block: B:22:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:26:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:29:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:31:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:32:0x01dc  */
    public static TicketInfoV7 so(M m, a aVar, TicketInfoV7 ticketInfoV7, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Set<EnumC1610u> set2;
        Map map2;
        W<AvailablePark> availableParks;
        int i;
        W<SpecifiedUseDate> specifiedUseDates;
        W<SpecifiedUseDate> specifiedUseDates2;
        SpecifiedUseDate specifiedUseDate;
        SpecifiedUseDate specifiedUseDate2;
        W<AvailablePark> availableParks2;
        int i2;
        AvailablePark availablePark;
        AvailablePark availablePark2;
        io.realm.internal.o oVar = map.get(ticketInfoV7);
        if (oVar != null) {
            return (TicketInfoV7) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(TicketInfoV7.class), set);
        osObjectBuilder.b1(aVar.f, ticketInfoV7.getIsAdmitted());
        osObjectBuilder.n1(aVar.g, ticketInfoV7.getTicketNo());
        osObjectBuilder.n1(aVar.h, ticketInfoV7.getEncryptTicketNo());
        osObjectBuilder.n1(aVar.i, ticketInfoV7.getVerificationValue());
        osObjectBuilder.n1(aVar.j, ticketInfoV7.getTicketName());
        osObjectBuilder.n1(aVar.k, ticketInfoV7.getTicketCode());
        osObjectBuilder.n1(aVar.l, ticketInfoV7.getTicketAgeTypeValue());
        osObjectBuilder.n1(aVar.m, ticketInfoV7.getAgeDivName());
        osObjectBuilder.h1(aVar.o, ticketInfoV7.getValidTermDay());
        osObjectBuilder.b1(aVar.p, ticketInfoV7.getDesignatedDateTicket());
        osObjectBuilder.b1(aVar.q, ticketInfoV7.getAnnualPass());
        osObjectBuilder.h1(aVar.r, ticketInfoV7.getTicketPrice());
        osObjectBuilder.n1(aVar.s, ticketInfoV7.getTicketPrintStatusValue());
        osObjectBuilder.n1(aVar.t, ticketInfoV7.getTicketSpecificCategoryValue());
        osObjectBuilder.b1(aVar.u, ticketInfoV7.getTicketUsed());
        osObjectBuilder.d1(aVar.w, ticketInfoV7.getUseValidStartDate());
        osObjectBuilder.d1(aVar.x, ticketInfoV7.getUseValidEndDate());
        osObjectBuilder.d1(aVar.y, ticketInfoV7.getExpirationDate());
        osObjectBuilder.b1(aVar.z, ticketInfoV7.getIsValidTicket());
        osObjectBuilder.n1(aVar.A, ticketInfoV7.getShoppingUseStatusValue());
        osObjectBuilder.d1(aVar.B, ticketInfoV7.getShoppingUseDateTime());
        osObjectBuilder.n1(aVar.C, ticketInfoV7.getBuyerName());
        osObjectBuilder.n1(aVar.D, ticketInfoV7.getNickname());
        osObjectBuilder.n1(aVar.E, ticketInfoV7.getQrCode());
        osObjectBuilder.n1(aVar.F, ticketInfoV7.getQrCodeWithMargin());
        osObjectBuilder.b1(aVar.G, ticketInfoV7.getParkEnterSecurityFlg());
        osObjectBuilder.b1(aVar.H, Boolean.valueOf(ticketInfoV7.getAvailableAllNight()));
        osObjectBuilder.n1(aVar.I, ticketInfoV7.getAnnotationHtml());
        osObjectBuilder.n1(aVar.J, ticketInfoV7.getNoticeHtml());
        osObjectBuilder.n1(aVar.K, ticketInfoV7.getImageUrl());
        osObjectBuilder.b1(aVar.L, ticketInfoV7.getIsLinkedOtherAccount());
        osObjectBuilder.b1(aVar.M, ticketInfoV7.getFsATicketFlg());
        jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxy jp_tokyodisneyresort_portalapp_domain_data_ticketinfov7realmproxyCo = Co(m, osObjectBuilder.o1());
        map.put(ticketInfoV7, jp_tokyodisneyresort_portalapp_domain_data_ticketinfov7realmproxyCo);
        TicketUsedStatusResponseV3 uses = ticketInfoV7.getUses();
        if (uses != null) {
            TicketUsedStatusResponseV3 ticketUsedStatusResponseV3 = (TicketUsedStatusResponseV3) map.get(uses);
            if (ticketUsedStatusResponseV3 != null) {
                jp_tokyodisneyresort_portalapp_domain_data_ticketinfov7realmproxyCo.ed(ticketUsedStatusResponseV3);
            } else {
                m2 = m;
                z2 = z;
                Map map3 = map;
                set2 = set;
                jp_tokyodisneyresort_portalapp_domain_data_ticketinfov7realmproxyCo.ed(jp_tokyodisneyresort_portalapp_domain_data_TicketUsedStatusResponseV3RealmProxy.hn(m2, (jp_tokyodisneyresort_portalapp_domain_data_TicketUsedStatusResponseV3RealmProxy.a) m.Y().h(TicketUsedStatusResponseV3.class), uses, z2, map3, set2));
                map2 = map3;
            }
            availableParks = ticketInfoV7.getAvailableParks();
            if (availableParks != null) {
                availableParks2 = jp_tokyodisneyresort_portalapp_domain_data_ticketinfov7realmproxyCo.getAvailableParks();
                availableParks2.clear();
                for (i2 = 0; i2 < availableParks.size(); i2++) {
                    availablePark = availableParks.get(i2);
                    availablePark2 = (AvailablePark) map2.get(availablePark);
                    if (availablePark2 != null) {
                        availableParks2.add(availablePark2);
                    } else {
                        availableParks2.add(jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy.a) m2.Y().h(AvailablePark.class), availablePark, z2, map2, set2));
                    }
                }
            }
            specifiedUseDates = ticketInfoV7.getSpecifiedUseDates();
            if (specifiedUseDates != null) {
                specifiedUseDates2 = jp_tokyodisneyresort_portalapp_domain_data_ticketinfov7realmproxyCo.getSpecifiedUseDates();
                specifiedUseDates2.clear();
                for (i = 0; i < specifiedUseDates.size(); i++) {
                    specifiedUseDate = specifiedUseDates.get(i);
                    specifiedUseDate2 = (SpecifiedUseDate) map2.get(specifiedUseDate);
                    if (specifiedUseDate2 != null) {
                        specifiedUseDates2.add(specifiedUseDate2);
                    } else {
                        specifiedUseDates2.add(jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy.a) m2.Y().h(SpecifiedUseDate.class), specifiedUseDate, z2, map2, set2));
                    }
                }
            }
            return jp_tokyodisneyresort_portalapp_domain_data_ticketinfov7realmproxyCo;
        }
        jp_tokyodisneyresort_portalapp_domain_data_ticketinfov7realmproxyCo.ed(null);
        m2 = m;
        z2 = z;
        map2 = map;
        set2 = set;
        availableParks = ticketInfoV7.getAvailableParks();
        if (availableParks != null) {
            availableParks2 = jp_tokyodisneyresort_portalapp_domain_data_ticketinfov7realmproxyCo.getAvailableParks();
            availableParks2.clear();
            while (i2 < availableParks.size()) {
                availablePark = availableParks.get(i2);
                availablePark2 = (AvailablePark) map2.get(availablePark);
                if (availablePark2 != null) {
                    availableParks2.add(availablePark2);
                } else {
                    availableParks2.add(jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy.dn(m2, (jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy.a) m2.Y().h(AvailablePark.class), availablePark, z2, map2, set2));
                }
            }
        }
        specifiedUseDates = ticketInfoV7.getSpecifiedUseDates();
        if (specifiedUseDates != null) {
            specifiedUseDates2 = jp_tokyodisneyresort_portalapp_domain_data_ticketinfov7realmproxyCo.getSpecifiedUseDates();
            specifiedUseDates2.clear();
            while (i < specifiedUseDates.size()) {
                specifiedUseDate = specifiedUseDates.get(i);
                specifiedUseDate2 = (SpecifiedUseDate) map2.get(specifiedUseDate);
                if (specifiedUseDate2 != null) {
                    specifiedUseDates2.add(specifiedUseDate2);
                } else {
                    specifiedUseDates2.add(jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy.a) m2.Y().h(SpecifiedUseDate.class), specifiedUseDate, z2, map2, set2));
                }
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_ticketinfov7realmproxyCo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TicketInfoV7 to(M m, a aVar, TicketInfoV7 ticketInfoV7, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((ticketInfoV7 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketInfoV7)) {
            io.realm.internal.o oVar = (io.realm.internal.o) ticketInfoV7;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return ticketInfoV7;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(ticketInfoV7);
        return z2 != null ? (TicketInfoV7) z2 : so(m, aVar, ticketInfoV7, z, map, set);
    }

    public static a uo(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TicketInfoV7 vo(TicketInfoV7 ticketInfoV7, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        TicketInfoV7 ticketInfoV8;
        if (i > i2 || ticketInfoV7 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(ticketInfoV7);
        if (aVar == null) {
            ticketInfoV8 = new TicketInfoV7();
            map.put(ticketInfoV7, new io.realm.internal.o.a<>(i, ticketInfoV8));
        } else {
            if (i >= aVar.a) {
                return (TicketInfoV7) aVar.b;
            }
            TicketInfoV7 ticketInfoV9 = (TicketInfoV7) aVar.b;
            aVar.a = i;
            ticketInfoV8 = ticketInfoV9;
        }
        int i3 = i + 1;
        ticketInfoV8.ed(jp_tokyodisneyresort_portalapp_domain_data_TicketUsedStatusResponseV3RealmProxy.jn(ticketInfoV7.getUses(), i3, i2, map));
        ticketInfoV8.v7(ticketInfoV7.getIsAdmitted());
        ticketInfoV8.H(ticketInfoV7.getTicketNo());
        ticketInfoV8.c1(ticketInfoV7.getEncryptTicketNo());
        ticketInfoV8.I4(ticketInfoV7.getVerificationValue());
        ticketInfoV8.I1(ticketInfoV7.getTicketName());
        ticketInfoV8.ef(ticketInfoV7.getTicketCode());
        ticketInfoV8.O1(ticketInfoV7.getTicketAgeTypeValue());
        ticketInfoV8.L1(ticketInfoV7.getAgeDivName());
        if (i == i2) {
            ticketInfoV8.cc(null);
        } else {
            W<AvailablePark> availableParks = ticketInfoV7.getAvailableParks();
            W<AvailablePark> w = new W<>();
            ticketInfoV8.cc(w);
            int size = availableParks.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy.fn(availableParks.get(i4), i3, i2, map));
            }
        }
        ticketInfoV8.t5(ticketInfoV7.getValidTermDay());
        ticketInfoV8.Qf(ticketInfoV7.getDesignatedDateTicket());
        ticketInfoV8.oi(ticketInfoV7.getAnnualPass());
        ticketInfoV8.Rj(ticketInfoV7.getTicketPrice());
        ticketInfoV8.v9(ticketInfoV7.getTicketPrintStatusValue());
        ticketInfoV8.Qd(ticketInfoV7.getTicketSpecificCategoryValue());
        ticketInfoV8.ri(ticketInfoV7.getTicketUsed());
        if (i == i2) {
            ticketInfoV8.Ce(null);
        } else {
            W<SpecifiedUseDate> specifiedUseDates = ticketInfoV7.getSpecifiedUseDates();
            W<SpecifiedUseDate> w2 = new W<>();
            ticketInfoV8.Ce(w2);
            int size2 = specifiedUseDates.size();
            for (int i9 = 0; i9 < size2; i9++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy.en(specifiedUseDates.get(i9), i3, i2, map));
            }
        }
        ticketInfoV8.J6(ticketInfoV7.getUseValidStartDate());
        ticketInfoV8.xi(ticketInfoV7.getUseValidEndDate());
        ticketInfoV8.O3(ticketInfoV7.getExpirationDate());
        ticketInfoV8.i8(ticketInfoV7.getIsValidTicket());
        ticketInfoV8.Jk(ticketInfoV7.getShoppingUseStatusValue());
        ticketInfoV8.Ga(ticketInfoV7.getShoppingUseDateTime());
        ticketInfoV8.Ea(ticketInfoV7.getBuyerName());
        ticketInfoV8.S1(ticketInfoV7.getNickname());
        ticketInfoV8.Y1(ticketInfoV7.getQrCode());
        ticketInfoV8.Kf(ticketInfoV7.getQrCodeWithMargin());
        ticketInfoV8.Jb(ticketInfoV7.getParkEnterSecurityFlg());
        ticketInfoV8.tj(ticketInfoV7.getAvailableAllNight());
        ticketInfoV8.Ek(ticketInfoV7.getAnnotationHtml());
        ticketInfoV8.qg(ticketInfoV7.getNoticeHtml());
        ticketInfoV8.K0(ticketInfoV7.getImageUrl());
        ticketInfoV8.ym(ticketInfoV7.getIsLinkedOtherAccount());
        ticketInfoV8.fm(ticketInfoV7.getFsATicketFlg());
        return ticketInfoV8;
    }

    private static OsObjectSchemaInfo wo() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "TicketInfoV7", false, 35, 0);
        bVar.a("", "uses", RealmFieldType.OBJECT, "TicketUsedStatusResponseV3");
        RealmFieldType realmFieldType = RealmFieldType.BOOLEAN;
        bVar.b("", "isAdmitted", realmFieldType, false, false, false);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "ticketNo", realmFieldType2, false, false, true);
        bVar.b("", "encryptTicketNo", realmFieldType2, false, false, true);
        bVar.b("", "verificationValue", realmFieldType2, false, false, true);
        bVar.b("", "ticketName", realmFieldType2, false, false, false);
        bVar.b("", "ticketCode", realmFieldType2, false, false, false);
        bVar.b("", "ticketAgeTypeValue", realmFieldType2, false, false, false);
        bVar.b("", "ageDivName", realmFieldType2, false, false, false);
        RealmFieldType realmFieldType3 = RealmFieldType.LIST;
        bVar.a("", "availableParks", realmFieldType3, "AvailablePark");
        RealmFieldType realmFieldType4 = RealmFieldType.INTEGER;
        bVar.b("", "validTermDay", realmFieldType4, false, false, false);
        bVar.b("", "designatedDateTicket", realmFieldType, false, false, false);
        bVar.b("", "annualPass", realmFieldType, false, false, false);
        bVar.b("", "ticketPrice", realmFieldType4, false, false, false);
        bVar.b("", "ticketPrintStatusValue", realmFieldType2, false, false, false);
        bVar.b("", "ticketSpecificCategoryValue", realmFieldType2, false, false, false);
        bVar.b("", "ticketUsed", realmFieldType, false, false, false);
        bVar.a("", "specifiedUseDates", realmFieldType3, "SpecifiedUseDate");
        RealmFieldType realmFieldType5 = RealmFieldType.DATE;
        bVar.b("", "useValidStartDate", realmFieldType5, false, false, false);
        bVar.b("", "useValidEndDate", realmFieldType5, false, false, false);
        bVar.b("", "expirationDate", realmFieldType5, false, false, false);
        bVar.b("", "isValidTicket", realmFieldType, false, false, false);
        bVar.b("", "shoppingUseStatusValue", realmFieldType2, false, false, false);
        bVar.b("", "shoppingUseDateTime", realmFieldType5, false, false, false);
        bVar.b("", "buyerName", realmFieldType2, false, false, false);
        bVar.b("", "nickname", realmFieldType2, false, false, false);
        bVar.b("", "qrCode", realmFieldType2, false, false, false);
        bVar.b("", "qrCodeWithMargin", realmFieldType2, false, false, false);
        bVar.b("", "parkEnterSecurityFlg", realmFieldType, false, false, false);
        bVar.b("", "availableAllNight", realmFieldType, false, false, true);
        bVar.b("", "annotationHtml", realmFieldType2, false, false, false);
        bVar.b("", "noticeHtml", realmFieldType2, false, false, false);
        bVar.b("", "imageUrl", realmFieldType2, false, false, false);
        bVar.b("", "isLinkedOtherAccount", realmFieldType, false, false, false);
        bVar.b("", "fsATicketFlg", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo xo() {
        return N;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long yo(M m, TicketInfoV7 ticketInfoV7, Map<Z, Long> map) {
        if ((ticketInfoV7 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketInfoV7)) {
            io.realm.internal.o oVar = (io.realm.internal.o) ticketInfoV7;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(TicketInfoV7.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketInfoV7.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(ticketInfoV7, Long.valueOf(jCreateRow));
        TicketUsedStatusResponseV3 uses = ticketInfoV7.getUses();
        if (uses != null) {
            Long lValueOf = map.get(uses);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketUsedStatusResponseV3RealmProxy.mn(m, uses, map));
            }
            Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
        }
        Boolean isAdmitted = ticketInfoV7.getIsAdmitted();
        if (isAdmitted != null) {
            Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, isAdmitted.booleanValue(), false);
        }
        String ticketNo = ticketInfoV7.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketNo, false);
        }
        String encryptTicketNo = ticketInfoV7.getEncryptTicketNo();
        if (encryptTicketNo != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, encryptTicketNo, false);
        }
        String verificationValue = ticketInfoV7.getVerificationValue();
        if (verificationValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, verificationValue, false);
        }
        String ticketName = ticketInfoV7.getTicketName();
        if (ticketName != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, ticketName, false);
        }
        String ticketCode = ticketInfoV7.getTicketCode();
        if (ticketCode != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, ticketCode, false);
        }
        String ticketAgeTypeValue = ticketInfoV7.getTicketAgeTypeValue();
        if (ticketAgeTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, ticketAgeTypeValue, false);
        }
        String ageDivName = ticketInfoV7.getAgeDivName();
        if (ageDivName != null) {
            Table.nativeSetString(nativePtr, aVar.m, jCreateRow, ageDivName, false);
        }
        W<AvailablePark> availableParks = ticketInfoV7.getAvailableParks();
        if (availableParks != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.n);
            for (AvailablePark availablePark : availableParks) {
                Long lValueOf2 = map.get(availablePark);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy.in(m, availablePark, map));
                }
                osList.k(lValueOf2.longValue());
            }
        }
        Integer validTermDay = ticketInfoV7.getValidTermDay();
        if (validTermDay != null) {
            Table.nativeSetLong(nativePtr, aVar.o, jCreateRow, validTermDay.longValue(), false);
        }
        Boolean designatedDateTicket = ticketInfoV7.getDesignatedDateTicket();
        if (designatedDateTicket != null) {
            Table.nativeSetBoolean(nativePtr, aVar.p, jCreateRow, designatedDateTicket.booleanValue(), false);
        }
        Boolean annualPass = ticketInfoV7.getAnnualPass();
        if (annualPass != null) {
            Table.nativeSetBoolean(nativePtr, aVar.q, jCreateRow, annualPass.booleanValue(), false);
        }
        Integer ticketPrice = ticketInfoV7.getTicketPrice();
        if (ticketPrice != null) {
            Table.nativeSetLong(nativePtr, aVar.r, jCreateRow, ticketPrice.longValue(), false);
        }
        String ticketPrintStatusValue = ticketInfoV7.getTicketPrintStatusValue();
        if (ticketPrintStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.s, jCreateRow, ticketPrintStatusValue, false);
        }
        String ticketSpecificCategoryValue = ticketInfoV7.getTicketSpecificCategoryValue();
        if (ticketSpecificCategoryValue != null) {
            Table.nativeSetString(nativePtr, aVar.t, jCreateRow, ticketSpecificCategoryValue, false);
        }
        Boolean ticketUsed = ticketInfoV7.getTicketUsed();
        if (ticketUsed != null) {
            Table.nativeSetBoolean(nativePtr, aVar.u, jCreateRow, ticketUsed.booleanValue(), false);
        }
        W<SpecifiedUseDate> specifiedUseDates = ticketInfoV7.getSpecifiedUseDates();
        if (specifiedUseDates != null) {
            OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.v);
            for (SpecifiedUseDate specifiedUseDate : specifiedUseDates) {
                Long lValueOf3 = map.get(specifiedUseDate);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy.hn(m, specifiedUseDate, map));
                }
                osList2.k(lValueOf3.longValue());
            }
        }
        Date useValidStartDate = ticketInfoV7.getUseValidStartDate();
        if (useValidStartDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.w, jCreateRow, useValidStartDate.getTime(), false);
        }
        Date useValidEndDate = ticketInfoV7.getUseValidEndDate();
        if (useValidEndDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.x, jCreateRow, useValidEndDate.getTime(), false);
        }
        Date expirationDate = ticketInfoV7.getExpirationDate();
        if (expirationDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.y, jCreateRow, expirationDate.getTime(), false);
        }
        Boolean isValidTicket = ticketInfoV7.getIsValidTicket();
        if (isValidTicket != null) {
            Table.nativeSetBoolean(nativePtr, aVar.z, jCreateRow, isValidTicket.booleanValue(), false);
        }
        String shoppingUseStatusValue = ticketInfoV7.getShoppingUseStatusValue();
        if (shoppingUseStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.A, jCreateRow, shoppingUseStatusValue, false);
        }
        Date shoppingUseDateTime = ticketInfoV7.getShoppingUseDateTime();
        if (shoppingUseDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.B, jCreateRow, shoppingUseDateTime.getTime(), false);
        }
        String buyerName = ticketInfoV7.getBuyerName();
        if (buyerName != null) {
            Table.nativeSetString(nativePtr, aVar.C, jCreateRow, buyerName, false);
        }
        String nickname = ticketInfoV7.getNickname();
        if (nickname != null) {
            Table.nativeSetString(nativePtr, aVar.D, jCreateRow, nickname, false);
        }
        String qrCode = ticketInfoV7.getQrCode();
        if (qrCode != null) {
            Table.nativeSetString(nativePtr, aVar.E, jCreateRow, qrCode, false);
        }
        String qrCodeWithMargin = ticketInfoV7.getQrCodeWithMargin();
        if (qrCodeWithMargin != null) {
            Table.nativeSetString(nativePtr, aVar.F, jCreateRow, qrCodeWithMargin, false);
        }
        Boolean parkEnterSecurityFlg = ticketInfoV7.getParkEnterSecurityFlg();
        if (parkEnterSecurityFlg != null) {
            Table.nativeSetBoolean(nativePtr, aVar.G, jCreateRow, parkEnterSecurityFlg.booleanValue(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.H, jCreateRow, ticketInfoV7.getAvailableAllNight(), false);
        String annotationHtml = ticketInfoV7.getAnnotationHtml();
        if (annotationHtml != null) {
            Table.nativeSetString(nativePtr, aVar.I, jCreateRow, annotationHtml, false);
        }
        String noticeHtml = ticketInfoV7.getNoticeHtml();
        if (noticeHtml != null) {
            Table.nativeSetString(nativePtr, aVar.J, jCreateRow, noticeHtml, false);
        }
        String imageUrl = ticketInfoV7.getImageUrl();
        if (imageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.K, jCreateRow, imageUrl, false);
        }
        Boolean isLinkedOtherAccount = ticketInfoV7.getIsLinkedOtherAccount();
        if (isLinkedOtherAccount != null) {
            Table.nativeSetBoolean(nativePtr, aVar.L, jCreateRow, isLinkedOtherAccount.booleanValue(), false);
        }
        Boolean fsATicketFlg = ticketInfoV7.getFsATicketFlg();
        if (fsATicketFlg != null) {
            Table.nativeSetBoolean(nativePtr, aVar.M, jCreateRow, fsATicketFlg.booleanValue(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void zo(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(TicketInfoV7.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(TicketInfoV7.class);
        while (it.hasNext()) {
            TicketInfoV7 ticketInfoV7 = (TicketInfoV7) it.next();
            if (!map.containsKey(ticketInfoV7)) {
                if ((ticketInfoV7 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(ticketInfoV7)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) ticketInfoV7;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(ticketInfoV7, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(ticketInfoV7, Long.valueOf(jCreateRow));
                TicketUsedStatusResponseV3 uses = ticketInfoV7.getUses();
                if (uses != null) {
                    Long lValueOf = map.get(uses);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketUsedStatusResponseV3RealmProxy.mn(m, uses, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
                }
                Boolean isAdmitted = ticketInfoV7.getIsAdmitted();
                if (isAdmitted != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, isAdmitted.booleanValue(), false);
                }
                String ticketNo = ticketInfoV7.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketNo, false);
                }
                String encryptTicketNo = ticketInfoV7.getEncryptTicketNo();
                if (encryptTicketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, encryptTicketNo, false);
                }
                String verificationValue = ticketInfoV7.getVerificationValue();
                if (verificationValue != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, verificationValue, false);
                }
                String ticketName = ticketInfoV7.getTicketName();
                if (ticketName != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, ticketName, false);
                }
                String ticketCode = ticketInfoV7.getTicketCode();
                if (ticketCode != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, ticketCode, false);
                }
                String ticketAgeTypeValue = ticketInfoV7.getTicketAgeTypeValue();
                if (ticketAgeTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, ticketAgeTypeValue, false);
                }
                String ageDivName = ticketInfoV7.getAgeDivName();
                if (ageDivName != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jCreateRow, ageDivName, false);
                }
                W<AvailablePark> availableParks = ticketInfoV7.getAvailableParks();
                if (availableParks != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.n);
                    for (AvailablePark availablePark : availableParks) {
                        Long lValueOf2 = map.get(availablePark);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy.in(m, availablePark, map));
                        }
                        osList.k(lValueOf2.longValue());
                    }
                }
                Integer validTermDay = ticketInfoV7.getValidTermDay();
                if (validTermDay != null) {
                    Table.nativeSetLong(nativePtr, aVar.o, jCreateRow, validTermDay.longValue(), false);
                }
                Boolean designatedDateTicket = ticketInfoV7.getDesignatedDateTicket();
                if (designatedDateTicket != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.p, jCreateRow, designatedDateTicket.booleanValue(), false);
                }
                Boolean annualPass = ticketInfoV7.getAnnualPass();
                if (annualPass != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.q, jCreateRow, annualPass.booleanValue(), false);
                }
                Integer ticketPrice = ticketInfoV7.getTicketPrice();
                if (ticketPrice != null) {
                    Table.nativeSetLong(nativePtr, aVar.r, jCreateRow, ticketPrice.longValue(), false);
                }
                String ticketPrintStatusValue = ticketInfoV7.getTicketPrintStatusValue();
                if (ticketPrintStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.s, jCreateRow, ticketPrintStatusValue, false);
                }
                String ticketSpecificCategoryValue = ticketInfoV7.getTicketSpecificCategoryValue();
                if (ticketSpecificCategoryValue != null) {
                    Table.nativeSetString(nativePtr, aVar.t, jCreateRow, ticketSpecificCategoryValue, false);
                }
                Boolean ticketUsed = ticketInfoV7.getTicketUsed();
                if (ticketUsed != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.u, jCreateRow, ticketUsed.booleanValue(), false);
                }
                W<SpecifiedUseDate> specifiedUseDates = ticketInfoV7.getSpecifiedUseDates();
                if (specifiedUseDates != null) {
                    OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.v);
                    for (SpecifiedUseDate specifiedUseDate : specifiedUseDates) {
                        Long lValueOf3 = map.get(specifiedUseDate);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy.hn(m, specifiedUseDate, map));
                        }
                        osList2.k(lValueOf3.longValue());
                    }
                }
                Date useValidStartDate = ticketInfoV7.getUseValidStartDate();
                if (useValidStartDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.w, jCreateRow, useValidStartDate.getTime(), false);
                }
                Date useValidEndDate = ticketInfoV7.getUseValidEndDate();
                if (useValidEndDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.x, jCreateRow, useValidEndDate.getTime(), false);
                }
                Date expirationDate = ticketInfoV7.getExpirationDate();
                if (expirationDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.y, jCreateRow, expirationDate.getTime(), false);
                }
                Boolean isValidTicket = ticketInfoV7.getIsValidTicket();
                if (isValidTicket != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.z, jCreateRow, isValidTicket.booleanValue(), false);
                }
                String shoppingUseStatusValue = ticketInfoV7.getShoppingUseStatusValue();
                if (shoppingUseStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.A, jCreateRow, shoppingUseStatusValue, false);
                }
                Date shoppingUseDateTime = ticketInfoV7.getShoppingUseDateTime();
                if (shoppingUseDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.B, jCreateRow, shoppingUseDateTime.getTime(), false);
                }
                String buyerName = ticketInfoV7.getBuyerName();
                if (buyerName != null) {
                    Table.nativeSetString(nativePtr, aVar.C, jCreateRow, buyerName, false);
                }
                String nickname = ticketInfoV7.getNickname();
                if (nickname != null) {
                    Table.nativeSetString(nativePtr, aVar.D, jCreateRow, nickname, false);
                }
                String qrCode = ticketInfoV7.getQrCode();
                if (qrCode != null) {
                    Table.nativeSetString(nativePtr, aVar.E, jCreateRow, qrCode, false);
                }
                String qrCodeWithMargin = ticketInfoV7.getQrCodeWithMargin();
                if (qrCodeWithMargin != null) {
                    Table.nativeSetString(nativePtr, aVar.F, jCreateRow, qrCodeWithMargin, false);
                }
                Boolean parkEnterSecurityFlg = ticketInfoV7.getParkEnterSecurityFlg();
                if (parkEnterSecurityFlg != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.G, jCreateRow, parkEnterSecurityFlg.booleanValue(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.H, jCreateRow, ticketInfoV7.getAvailableAllNight(), false);
                String annotationHtml = ticketInfoV7.getAnnotationHtml();
                if (annotationHtml != null) {
                    Table.nativeSetString(nativePtr, aVar.I, jCreateRow, annotationHtml, false);
                }
                String noticeHtml = ticketInfoV7.getNoticeHtml();
                if (noticeHtml != null) {
                    Table.nativeSetString(nativePtr, aVar.J, jCreateRow, noticeHtml, false);
                }
                String imageUrl = ticketInfoV7.getImageUrl();
                if (imageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.K, jCreateRow, imageUrl, false);
                }
                Boolean isLinkedOtherAccount = ticketInfoV7.getIsLinkedOtherAccount();
                if (isLinkedOtherAccount != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.L, jCreateRow, isLinkedOtherAccount.booleanValue(), false);
                }
                Boolean fsATicketFlg = ticketInfoV7.getFsATicketFlg();
                if (fsATicketFlg != null) {
                    Table.nativeSetBoolean(nativePtr, aVar.M, jCreateRow, fsATicketFlg.booleanValue(), false);
                }
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: A0 */
    public String getImageUrl() {
        this.K.e().i();
        return this.K.f().O(this.J.K);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: C7 */
    public Boolean getIsValidTicket() {
        this.K.e().i();
        if (this.K.f().k(this.J.z)) {
            return null;
        }
        return Boolean.valueOf(this.K.f().D(this.J.z));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void Ce(W<SpecifiedUseDate> w) {
        int i = 0;
        if (this.K.g()) {
            if (!this.K.c() || this.K.d().contains("specifiedUseDates")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.K.e();
                W<SpecifiedUseDate> w2 = new W<>();
                for (SpecifiedUseDate specifiedUseDate : w) {
                    if (specifiedUseDate == null || AbstractC1490c0.Wm(specifiedUseDate)) {
                        w2.add(specifiedUseDate);
                    } else {
                        w2.add((SpecifiedUseDate) m.Z0(specifiedUseDate, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.K.e().i();
        OsList osListG = this.K.f().G(this.J.v);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (SpecifiedUseDate) w.get(i);
                this.K.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w == null) {
            return;
        }
        int size2 = w.size();
        while (i < size2) {
            Z z2 = (SpecifiedUseDate) w.get(i);
            this.K.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: E5 */
    public Integer getValidTermDay() {
        this.K.e().i();
        if (this.K.f().k(this.J.o)) {
            return null;
        }
        return Integer.valueOf((int) this.K.f().E(this.J.o));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void Ea(String str) {
        if (!this.K.g()) {
            this.K.e().i();
            if (str == null) {
                this.K.f().n(this.J.C);
                return;
            } else {
                this.K.f().a(this.J.C, str);
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (str == null) {
                qVarF.b().N(this.J.C, qVarF.T(), true);
            } else {
                qVarF.b().O(this.J.C, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: Ec */
    public String getAnnotationHtml() {
        this.K.e().i();
        return this.K.f().O(this.J.I);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void Ek(String str) {
        if (!this.K.g()) {
            this.K.e().i();
            if (str == null) {
                this.K.f().n(this.J.I);
                return;
            } else {
                this.K.f().a(this.J.I, str);
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (str == null) {
                qVarF.b().N(this.J.I, qVarF.T(), true);
            } else {
                qVarF.b().O(this.J.I, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: G7 */
    public String getQrCodeWithMargin() {
        this.K.e().i();
        return this.K.f().O(this.J.F);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: G9 */
    public String getShoppingUseStatusValue() {
        this.K.e().i();
        return this.K.f().O(this.J.A);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void Ga(Date date) {
        if (!this.K.g()) {
            this.K.e().i();
            if (date == null) {
                this.K.f().n(this.J.B);
                return;
            } else {
                this.K.f().t(this.J.B, date);
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (date == null) {
                qVarF.b().N(this.J.B, qVarF.T(), true);
            } else {
                qVarF.b().J(this.J.B, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: Gf */
    public W<AvailablePark> getAvailableParks() {
        this.K.e().i();
        W<AvailablePark> w = this.L;
        if (w != null) {
            return w;
        }
        W<AvailablePark> w2 = new W<>(AvailablePark.class, this.K.f().G(this.J.n), this.K.e());
        this.L = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void H(String str) {
        if (!this.K.g()) {
            this.K.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            this.K.f().a(this.J.g, str);
            return;
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            qVarF.b().O(this.J.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void I1(String str) {
        if (!this.K.g()) {
            this.K.e().i();
            if (str == null) {
                this.K.f().n(this.J.j);
                return;
            } else {
                this.K.f().a(this.J.j, str);
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (str == null) {
                qVarF.b().N(this.J.j, qVarF.T(), true);
            } else {
                qVarF.b().O(this.J.j, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void I4(String str) {
        if (!this.K.g()) {
            this.K.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'verificationValue' to null.");
            }
            this.K.f().a(this.J.i, str);
            return;
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'verificationValue' to null.");
            }
            qVarF.b().O(this.J.i, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: Ij */
    public boolean getAvailableAllNight() {
        this.K.e().i();
        return this.K.f().D(this.J.H);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: Il */
    public Boolean getIsAdmitted() {
        this.K.e().i();
        if (this.K.f().k(this.J.f)) {
            return null;
        }
        return Boolean.valueOf(this.K.f().D(this.J.f));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void J6(Date date) {
        if (!this.K.g()) {
            this.K.e().i();
            if (date == null) {
                this.K.f().n(this.J.w);
                return;
            } else {
                this.K.f().t(this.J.w, date);
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (date == null) {
                qVarF.b().N(this.J.w, qVarF.T(), true);
            } else {
                qVarF.b().J(this.J.w, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void Jb(Boolean bool) {
        if (!this.K.g()) {
            this.K.e().i();
            if (bool == null) {
                this.K.f().n(this.J.G);
                return;
            } else {
                this.K.f().x(this.J.G, bool.booleanValue());
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (bool == null) {
                qVarF.b().N(this.J.G, qVarF.T(), true);
            } else {
                qVarF.b().I(this.J.G, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void Jk(String str) {
        if (!this.K.g()) {
            this.K.e().i();
            if (str == null) {
                this.K.f().n(this.J.A);
                return;
            } else {
                this.K.f().a(this.J.A, str);
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (str == null) {
                qVarF.b().N(this.J.A, qVarF.T(), true);
            } else {
                qVarF.b().O(this.J.A, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: K */
    public String getTicketNo() {
        this.K.e().i();
        return this.K.f().O(this.J.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void K0(String str) {
        if (!this.K.g()) {
            this.K.e().i();
            if (str == null) {
                this.K.f().n(this.J.K);
                return;
            } else {
                this.K.f().a(this.J.K, str);
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (str == null) {
                qVarF.b().N(this.J.K, qVarF.T(), true);
            } else {
                qVarF.b().O(this.J.K, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void Kf(String str) {
        if (!this.K.g()) {
            this.K.e().i();
            if (str == null) {
                this.K.f().n(this.J.F);
                return;
            } else {
                this.K.f().a(this.J.F, str);
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (str == null) {
                qVarF.b().N(this.J.F, qVarF.T(), true);
            } else {
                qVarF.b().O(this.J.F, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.K != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.J = (a) dVar.c();
        J<TicketInfoV7> j = new J<>(this);
        this.K = j;
        j.m(dVar.e());
        this.K.n(dVar.f());
        this.K.j(dVar.b());
        this.K.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void L1(String str) {
        if (!this.K.g()) {
            this.K.e().i();
            if (str == null) {
                this.K.f().n(this.J.m);
                return;
            } else {
                this.K.f().a(this.J.m, str);
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (str == null) {
                qVarF.b().N(this.J.m, qVarF.T(), true);
            } else {
                qVarF.b().O(this.J.m, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: La */
    public TicketUsedStatusResponseV3 getUses() {
        this.K.e().i();
        if (this.K.f().N(this.J.e)) {
            return null;
        }
        return (TicketUsedStatusResponseV3) this.K.e().Q(TicketUsedStatusResponseV3.class, this.K.f().q(this.J.e), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: M1 */
    public String getAgeDivName() {
        this.K.e().i();
        return this.K.f().O(this.J.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: N3 */
    public Date getExpirationDate() {
        this.K.e().i();
        if (this.K.f().k(this.J.y)) {
            return null;
        }
        return this.K.f().H(this.J.y);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: N7 */
    public String getTicketSpecificCategoryValue() {
        this.K.e().i();
        return this.K.f().O(this.J.t);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: Nl */
    public W<SpecifiedUseDate> getSpecifiedUseDates() {
        this.K.e().i();
        W<SpecifiedUseDate> w = this.M;
        if (w != null) {
            return w;
        }
        W<SpecifiedUseDate> w2 = new W<>(SpecifiedUseDate.class, this.K.f().G(this.J.v), this.K.e());
        this.M = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void O1(String str) {
        if (!this.K.g()) {
            this.K.e().i();
            if (str == null) {
                this.K.f().n(this.J.l);
                return;
            } else {
                this.K.f().a(this.J.l, str);
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (str == null) {
                qVarF.b().N(this.J.l, qVarF.T(), true);
            } else {
                qVarF.b().O(this.J.l, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void O3(Date date) {
        if (!this.K.g()) {
            this.K.e().i();
            if (date == null) {
                this.K.f().n(this.J.y);
                return;
            } else {
                this.K.f().t(this.J.y, date);
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (date == null) {
                qVarF.b().N(this.J.y, qVarF.T(), true);
            } else {
                qVarF.b().J(this.J.y, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void Qd(String str) {
        if (!this.K.g()) {
            this.K.e().i();
            if (str == null) {
                this.K.f().n(this.J.t);
                return;
            } else {
                this.K.f().a(this.J.t, str);
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (str == null) {
                qVarF.b().N(this.J.t, qVarF.T(), true);
            } else {
                qVarF.b().O(this.J.t, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void Qf(Boolean bool) {
        if (!this.K.g()) {
            this.K.e().i();
            if (bool == null) {
                this.K.f().n(this.J.p);
                return;
            } else {
                this.K.f().x(this.J.p, bool.booleanValue());
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (bool == null) {
                qVarF.b().N(this.J.p, qVarF.T(), true);
            } else {
                qVarF.b().I(this.J.p, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void Rj(Integer num) {
        if (!this.K.g()) {
            this.K.e().i();
            if (num == null) {
                this.K.f().n(this.J.r);
                return;
            } else {
                this.K.f().j(this.J.r, num.intValue());
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (num == null) {
                qVarF.b().N(this.J.r, qVarF.T(), true);
            } else {
                qVarF.b().M(this.J.r, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void S1(String str) {
        if (!this.K.g()) {
            this.K.e().i();
            if (str == null) {
                this.K.f().n(this.J.D);
                return;
            } else {
                this.K.f().a(this.J.D, str);
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (str == null) {
                qVarF.b().N(this.J.D, qVarF.T(), true);
            } else {
                qVarF.b().O(this.J.D, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: S6 */
    public Boolean getFsATicketFlg() {
        this.K.e().i();
        if (this.K.f().k(this.J.M)) {
            return null;
        }
        return Boolean.valueOf(this.K.f().D(this.J.M));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: Wh */
    public String getTicketCode() {
        this.K.e().i();
        return this.K.f().O(this.J.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: Xc */
    public Boolean getIsLinkedOtherAccount() {
        this.K.e().i();
        if (this.K.f().k(this.J.L)) {
            return null;
        }
        return Boolean.valueOf(this.K.f().D(this.J.L));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void Y1(String str) {
        if (!this.K.g()) {
            this.K.e().i();
            if (str == null) {
                this.K.f().n(this.J.E);
                return;
            } else {
                this.K.f().a(this.J.E, str);
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (str == null) {
                qVarF.b().N(this.J.E, qVarF.T(), true);
            } else {
                qVarF.b().O(this.J.E, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: bi */
    public Integer getTicketPrice() {
        this.K.e().i();
        if (this.K.f().k(this.J.r)) {
            return null;
        }
        return Integer.valueOf((int) this.K.f().E(this.J.r));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void c1(String str) {
        if (!this.K.g()) {
            this.K.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'encryptTicketNo' to null.");
            }
            this.K.f().a(this.J.h, str);
            return;
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'encryptTicketNo' to null.");
            }
            qVarF.b().O(this.J.h, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: c8 */
    public Date getShoppingUseDateTime() {
        this.K.e().i();
        if (this.K.f().k(this.J.B)) {
            return null;
        }
        return this.K.f().H(this.J.B);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void cc(W<AvailablePark> w) {
        int i = 0;
        if (this.K.g()) {
            if (!this.K.c() || this.K.d().contains("availableParks")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.K.e();
                W<AvailablePark> w2 = new W<>();
                for (AvailablePark availablePark : w) {
                    if (availablePark == null || AbstractC1490c0.Wm(availablePark)) {
                        w2.add(availablePark);
                    } else {
                        w2.add((AvailablePark) m.Z0(availablePark, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.K.e().i();
        OsList osListG = this.K.f().G(this.J.n);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (AvailablePark) w.get(i);
                this.K.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w == null) {
            return;
        }
        int size2 = w.size();
        while (i < size2) {
            Z z2 = (AvailablePark) w.get(i);
            this.K.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: ck */
    public String getTicketPrintStatusValue() {
        this.K.e().i();
        return this.K.f().O(this.J.s);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: e2 */
    public String getNickname() {
        this.K.e().i();
        return this.K.f().O(this.J.D);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void ed(TicketUsedStatusResponseV3 ticketUsedStatusResponseV3) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.K.e();
        if (!this.K.g()) {
            this.K.e().i();
            if (ticketUsedStatusResponseV3 == 0) {
                this.K.f().J(this.J.e);
                return;
            } else {
                this.K.b(ticketUsedStatusResponseV3);
                this.K.f().i(this.J.e, ((io.realm.internal.o) ticketUsedStatusResponseV3).wd().f().T());
                return;
            }
        }
        if (this.K.c()) {
            if (this.K.d().contains("uses")) {
                abstractC1490c0 = ticketUsedStatusResponseV3;
                return;
            }
            if (ticketUsedStatusResponseV3 != 0) {
                boolean zWm = AbstractC1490c0.Wm(ticketUsedStatusResponseV3);
                abstractC1490c0 = ticketUsedStatusResponseV3;
                if (!zWm) {
                    abstractC1490c0 = (TicketUsedStatusResponseV3) m.Z0(ticketUsedStatusResponseV3, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.K.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.J.e);
            } else {
                this.K.b(abstractC1490c0);
                qVarF.b().L(this.J.e, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void ef(String str) {
        if (!this.K.g()) {
            this.K.e().i();
            if (str == null) {
                this.K.f().n(this.J.k);
                return;
            } else {
                this.K.f().a(this.J.k, str);
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (str == null) {
                qVarF.b().N(this.J.k, qVarF.T(), true);
            } else {
                qVarF.b().O(this.J.k, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: el */
    public Boolean getAnnualPass() {
        this.K.e().i();
        if (this.K.f().k(this.J.q)) {
            return null;
        }
        return Boolean.valueOf(this.K.f().D(this.J.q));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void fm(Boolean bool) {
        if (!this.K.g()) {
            this.K.e().i();
            if (bool == null) {
                this.K.f().n(this.J.M);
                return;
            } else {
                this.K.f().x(this.J.M, bool.booleanValue());
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (bool == null) {
                qVarF.b().N(this.J.M, qVarF.T(), true);
            } else {
                qVarF.b().I(this.J.M, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: g2 */
    public String getQrCode() {
        this.K.e().i();
        return this.K.f().O(this.J.E);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void i8(Boolean bool) {
        if (!this.K.g()) {
            this.K.e().i();
            if (bool == null) {
                this.K.f().n(this.J.z);
                return;
            } else {
                this.K.f().x(this.J.z, bool.booleanValue());
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (bool == null) {
                qVarF.b().N(this.J.z, qVarF.T(), true);
            } else {
                qVarF.b().I(this.J.z, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: l1 */
    public String getEncryptTicketNo() {
        this.K.e().i();
        return this.K.f().O(this.J.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: l2 */
    public String getTicketAgeTypeValue() {
        this.K.e().i();
        return this.K.f().O(this.J.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: ld */
    public Boolean getTicketUsed() {
        this.K.e().i();
        if (this.K.f().k(this.J.u)) {
            return null;
        }
        return Boolean.valueOf(this.K.f().D(this.J.u));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: mc */
    public String getBuyerName() {
        this.K.e().i();
        return this.K.f().O(this.J.C);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void oi(Boolean bool) {
        if (!this.K.g()) {
            this.K.e().i();
            if (bool == null) {
                this.K.f().n(this.J.q);
                return;
            } else {
                this.K.f().x(this.J.q, bool.booleanValue());
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (bool == null) {
                qVarF.b().N(this.J.q, qVarF.T(), true);
            } else {
                qVarF.b().I(this.J.q, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: pf */
    public String getNoticeHtml() {
        this.K.e().i();
        return this.K.f().O(this.J.J);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void qg(String str) {
        if (!this.K.g()) {
            this.K.e().i();
            if (str == null) {
                this.K.f().n(this.J.J);
                return;
            } else {
                this.K.f().a(this.J.J, str);
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (str == null) {
                qVarF.b().N(this.J.J, qVarF.T(), true);
            } else {
                qVarF.b().O(this.J.J, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void ri(Boolean bool) {
        if (!this.K.g()) {
            this.K.e().i();
            if (bool == null) {
                this.K.f().n(this.J.u);
                return;
            } else {
                this.K.f().x(this.J.u, bool.booleanValue());
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (bool == null) {
                qVarF.b().N(this.J.u, qVarF.T(), true);
            } else {
                qVarF.b().I(this.J.u, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void t5(Integer num) {
        if (!this.K.g()) {
            this.K.e().i();
            if (num == null) {
                this.K.f().n(this.J.o);
                return;
            } else {
                this.K.f().j(this.J.o, num.intValue());
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (num == null) {
                qVarF.b().N(this.J.o, qVarF.T(), true);
            } else {
                qVarF.b().M(this.J.o, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void tj(boolean z) {
        if (!this.K.g()) {
            this.K.e().i();
            this.K.f().x(this.J.H, z);
        } else if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            qVarF.b().I(this.J.H, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: u4 */
    public String getVerificationValue() {
        this.K.e().i();
        return this.K.f().O(this.J.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: v1 */
    public String getTicketName() {
        this.K.e().i();
        return this.K.f().O(this.J.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void v7(Boolean bool) {
        if (!this.K.g()) {
            this.K.e().i();
            if (bool == null) {
                this.K.f().n(this.J.f);
                return;
            } else {
                this.K.f().x(this.J.f, bool.booleanValue());
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (bool == null) {
                qVarF.b().N(this.J.f, qVarF.T(), true);
            } else {
                qVarF.b().I(this.J.f, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void v9(String str) {
        if (!this.K.g()) {
            this.K.e().i();
            if (str == null) {
                this.K.f().n(this.J.s);
                return;
            } else {
                this.K.f().a(this.J.s, str);
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (str == null) {
                qVarF.b().N(this.J.s, qVarF.T(), true);
            } else {
                qVarF.b().O(this.J.s, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: vb */
    public Boolean getParkEnterSecurityFlg() {
        this.K.e().i();
        if (this.K.f().k(this.J.G)) {
            return null;
        }
        return Boolean.valueOf(this.K.f().D(this.J.G));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: w4 */
    public Date getUseValidStartDate() {
        this.K.e().i();
        if (this.K.f().k(this.J.w)) {
            return null;
        }
        return this.K.f().H(this.J.w);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: w9 */
    public Date getUseValidEndDate() {
        this.K.e().i();
        if (this.K.f().k(this.J.x)) {
            return null;
        }
        return this.K.f().H(this.J.x);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.K;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    /* JADX INFO: renamed from: x7 */
    public Boolean getDesignatedDateTicket() {
        this.K.e().i();
        if (this.K.f().k(this.J.p)) {
            return null;
        }
        return Boolean.valueOf(this.K.f().D(this.J.p));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void xi(Date date) {
        if (!this.K.g()) {
            this.K.e().i();
            if (date == null) {
                this.K.f().n(this.J.x);
                return;
            } else {
                this.K.f().t(this.J.x, date);
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (date == null) {
                qVarF.b().N(this.J.x, qVarF.T(), true);
            } else {
                qVarF.b().J(this.J.x, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7, io.realm.q4
    public void ym(Boolean bool) {
        if (!this.K.g()) {
            this.K.e().i();
            if (bool == null) {
                this.K.f().n(this.J.L);
                return;
            } else {
                this.K.f().x(this.J.L, bool.booleanValue());
                return;
            }
        }
        if (this.K.c()) {
            io.realm.internal.q qVarF = this.K.f();
            if (bool == null) {
                qVarF.b().N(this.J.L, qVarF.T(), true);
            } else {
                qVarF.b().I(this.J.L, qVarF.T(), bool.booleanValue(), true);
            }
        }
    }
}
