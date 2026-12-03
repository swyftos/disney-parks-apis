package k8;

import O7.EnumC0729v;
import io.realm.AbstractC1502e0;
import io.realm.AbstractC1514g0;
import io.realm.C1574n;
import io.realm.DynamicRealmObject;
import io.realm.EnumC1586p;
import java.util.Calendar;
import java.util.Date;
import java.util.Set;
import kotlin.Metadata;
import ya.c1;

/* JADX INFO: compiled from: OlcMigration.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lk8/E0;", "Lio/realm/Y;", "<init>", "()V", "Lio/realm/g0;", "schema", "Lio/realm/e0;", "E0", "(Lio/realm/g0;)Lio/realm/e0;", "F0", "Lio/realm/n;", "realm", "", "oldVersion", "newVersion", "Lza/G;", "a", "(Lio/realm/n;JJ)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class E0 implements io.realm.Y {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void A1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    private final AbstractC1502e0 E0(AbstractC1514g0 schema) {
        AbstractC1502e0 abstractC1502e0E = schema.e("PremierAccessEntitlement");
        EnumC1586p enumC1586p = EnumC1586p.REQUIRED;
        AbstractC1502e0 abstractC1502e0A = abstractC1502e0E.a("ticketNo", String.class, enumC1586p).a("ticketName", String.class, new EnumC1586p[0]).a("ticketAgeTypeValue", String.class, new EnumC1586p[0]).a("ageDivName", String.class, new EnumC1586p[0]).a("entitlementId", String.class, enumC1586p).a("fastPassUseStatusValue", String.class, enumC1586p).a("nickname", String.class, new EnumC1586p[0]).a("qrCode", String.class, new EnumC1586p[0]).a("canRedeem", Boolean.TYPE, enumC1586p);
        AbstractC1502e0 abstractC1502e0A2 = schema.e("PremierAccessContent").a("startDateTime", Date.class, enumC1586p).a("endDateTime", Date.class, enumC1586p).a("operationalDate", Date.class, enumC1586p).c("entitlements", abstractC1502e0A).e("availableFacility", schema.e("PremierAccessAvailableFacility").a("facilityCode", String.class, enumC1586p).a("facilityCategoryValue", String.class, enumC1586p)).a("caution", String.class, new EnumC1586p[0]).a("imageUrl", String.class, new EnumC1586p[0]);
        kotlin.jvm.internal.t.e(abstractC1502e0A2, "addField(...)");
        return abstractC1502e0A2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    private final AbstractC1502e0 F0(AbstractC1514g0 schema) {
        AbstractC1502e0 abstractC1502e0E = schema.e("PremierAccessSelectionTime");
        EnumC1586p enumC1586p = EnumC1586p.REQUIRED;
        AbstractC1502e0 abstractC1502e0A = abstractC1502e0E.a("facilityCategoryValue", String.class, enumC1586p).a("purchasable", Boolean.TYPE, enumC1586p).a("ticketNo", String.class, enumC1586p).a("nextSelectionTime", Date.class, enumC1586p);
        kotlin.jvm.internal.t.e(abstractC1502e0A, "addField(...)");
        return abstractC1502e0A;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G0(DynamicRealmObject dynamicRealmObject) {
        String strFn = dynamicRealmObject.fn("receiptNo");
        EnumC0729v enumC0729v = EnumC0729v.DAH;
        dynamicRealmObject.kn("id", strFn + enumC0729v.getValue());
        dynamicRealmObject.kn("hotelCodeValue", enumC0729v.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H0(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.hn("tmp_entryRequest", dynamicRealmObject.bn("entryRequest"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I0(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J0(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K0(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K1(DynamicRealmObject dynamicRealmObject) {
        String strFn = dynamicRealmObject.fn("url");
        if (!kotlin.jvm.internal.t.a(strFn, "https://api-portal.tokyodisneyresort.jp/rest/v4/facilities")) {
            strFn = null;
        }
        if (strFn != null) {
            dynamicRealmObject.Tm();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L0(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M0(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M1(DynamicRealmObject dynamicRealmObject) {
        String strFn = dynamicRealmObject.fn("url");
        if (!kotlin.jvm.internal.t.a(strFn, "https://api-portal.tokyodisneyresort.jp/rest/v4/facilities")) {
            strFn = null;
        }
        if (strFn != null) {
            dynamicRealmObject.Tm();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N0(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O0(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P0(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q0(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R0(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S0(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T0(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U0(DynamicRealmObject dynamicRealmObject) {
        String strFn = dynamicRealmObject.fn("firstName");
        kotlin.jvm.internal.t.c(strFn);
        dynamicRealmObject.kn("firstName", c1.c(strFn));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V0(DynamicRealmObject dynamicRealmObject) {
        String strFn = dynamicRealmObject.fn("id");
        Date dateCn = dynamicRealmObject.cn("checkInDatetime");
        if (dateCn == null) {
            dateCn = dynamicRealmObject.cn("notificationDatetime");
        }
        kotlin.jvm.internal.t.c(dateCn);
        dynamicRealmObject.kn("tmp_id", strFn + jp.tokyodisneyresort.portalapp.utils.M.a(dateCn, "yyyy-MM-dd"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W0(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X0(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.kn("refreshToken", "dummy");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y0(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z0(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a2(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b2(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c2(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d2(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e1(DynamicRealmObject dynamicRealmObject) {
        if (dynamicRealmObject.fn("url").equals("https://api-portal.tokyodisneyresort.jp/rest/v8/applications/master")) {
            dynamicRealmObject.Tm();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e2(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f2(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g2(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h2(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i2(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l1(DynamicRealmObject dynamicRealmObject) {
        if (dynamicRealmObject.fn("url").equals("https://api-portal.tokyodisneyresort.jp/rest/v8/applications/master")) {
            dynamicRealmObject.Tm();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.kn("refreshToken", "dummy");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.Tm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w1(DynamicRealmObject dynamicRealmObject) {
        if (dynamicRealmObject.fn("url").equals("https://api-portal.tokyodisneyresort.jp/rest/v8/applications/master")) {
            dynamicRealmObject.Tm();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x1(DynamicRealmObject dynamicRealmObject) {
        if (dynamicRealmObject.fn("url").equals("https://api-portal.tokyodisneyresort.jp/rest/v4/facilities")) {
            dynamicRealmObject.Tm();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y1(DynamicRealmObject dynamicRealmObject) {
        dynamicRealmObject.kn("refreshToken", "dummy");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z1(DynamicRealmObject dynamicRealmObject) {
        if (dynamicRealmObject.fn("actionType").equals("3")) {
            dynamicRealmObject.kn("actionType", null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:556:0x1bef  */
    /* JADX WARN: Code duplicated, block: B:572:0x1c3d  */
    /* JADX WARN: Code duplicated, block: B:610:0x1cf8  */
    /* JADX WARN: Code duplicated, block: B:621:0x1d2e  */
    /* JADX WARN: Code duplicated, block: B:631:0x1d62  */
    /* JADX WARN: Code duplicated, block: B:796:0x2044  */
    /* JADX WARN: Code duplicated, block: B:799:0x2051  */
    /* JADX WARN: Code duplicated, block: B:800:0x2058  */
    /* JADX WARN: Code duplicated, block: B:815:0x20cb  */
    /* JADX WARN: Code duplicated, block: B:818:0x20d4  */
    /* JADX WARN: Code duplicated, block: B:820:0x20e6  */
    /* JADX WARN: Code duplicated, block: B:821:0x20f1  */
    /* JADX WARN: Code duplicated, block: B:825:0x2100  */
    /* JADX WARN: Code duplicated, block: B:827:0x210e  */
    /* JADX WARN: Code duplicated, block: B:829:0x2120  */
    /* JADX WARN: Code duplicated, block: B:833:0x2130  */
    /* JADX WARN: Code duplicated, block: B:838:0x2145  */
    /* JADX WARN: Code duplicated, block: B:853:0x219a  */
    /* JADX WARN: Code duplicated, block: B:856:0x21a7  */
    /* JADX WARN: Code duplicated, block: B:859:0x21b4  */
    /* JADX WARN: Code duplicated, block: B:862:0x21c9  */
    /* JADX WARN: Code duplicated, block: B:865:0x21d2  */
    /* JADX WARN: Code duplicated, block: B:868:0x21df  */
    /* JADX WARN: Code duplicated, block: B:871:0x21ec  */
    /* JADX WARN: Code duplicated, block: B:876:0x2207  */
    @Override // io.realm.Y
    public void a(C1574n realm, long oldVersion, long newVersion) {
        long j;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Class<?> cls;
        Class<?> cls2;
        String str9;
        String str10;
        Class<?> cls3;
        String str11;
        Class<?> cls4;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        Class<?> cls5;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        String str25;
        String str26;
        String str27;
        String str28;
        String str29;
        Class<?> cls6;
        String str30;
        String str31;
        String str32;
        String str33;
        Class<?> cls7;
        String str34;
        String str35;
        String str36;
        String str37;
        Class<?> cls8;
        String str38;
        String str39;
        Class<?> cls9;
        Class<?> cls10;
        String str40;
        String str41;
        Class<?> cls11;
        String str42;
        String str43;
        String str44;
        String str45;
        String str46;
        String str47;
        String str48;
        String str49;
        String str50;
        String str51;
        String str52;
        String str53;
        String str54;
        String str55;
        String str56;
        String str57;
        String str58;
        String str59;
        String str60;
        String str61;
        String str62;
        String str63;
        String str64;
        Class<?> cls12;
        Class<?> cls13;
        String str65;
        String str66;
        String str67;
        String str68;
        String str69;
        String str70;
        Class<?> cls14;
        String str71;
        String str72;
        String str73;
        String str74;
        String str75;
        Class<?> cls15;
        String str76;
        String str77;
        String str78;
        String str79;
        String str80;
        String str81;
        String str82;
        String str83;
        String str84;
        Class<?> cls16;
        String str85;
        String str86;
        String str87;
        String str88;
        String str89;
        String str90;
        String str91;
        String str92;
        String str93;
        String str94;
        String str95;
        String str96;
        String str97;
        Class<?> cls17;
        String str98;
        String str99;
        AbstractC1502e0 abstractC1502e0A;
        String str100;
        String str101;
        AbstractC1502e0 abstractC1502e0R;
        AbstractC1502e0 abstractC1502e0R2;
        AbstractC1502e0 abstractC1502e0R3;
        AbstractC1502e0 abstractC1502e0R4;
        AbstractC1502e0 abstractC1502e0R5;
        AbstractC1502e0 abstractC1502e0R6;
        AbstractC1502e0 abstractC1502e0R7;
        AbstractC1502e0 abstractC1502e0R8;
        int i;
        AbstractC1502e0 abstractC1502e0A2;
        int i2;
        int i3;
        AbstractC1502e0 abstractC1502e0R9;
        AbstractC1502e0 abstractC1502e0A3;
        AbstractC1502e0 abstractC1502e0A4;
        AbstractC1502e0 abstractC1502e0A5;
        AbstractC1502e0 abstractC1502e0U;
        AbstractC1502e0 abstractC1502e0A6;
        AbstractC1502e0 abstractC1502e0A7;
        String str102;
        String str103;
        int i4;
        int i9;
        String str104;
        AbstractC1502e0 abstractC1502e0R10;
        AbstractC1502e0 abstractC1502e0R11;
        AbstractC1502e0 abstractC1502e0R12;
        AbstractC1502e0 abstractC1502e0R13;
        AbstractC1502e0 abstractC1502e0R14;
        AbstractC1502e0 abstractC1502e0R15;
        int i10;
        int i11;
        AbstractC1502e0 abstractC1502e0A8;
        AbstractC1502e0 abstractC1502e0R16;
        EnumC1586p enumC1586p;
        AbstractC1502e0 abstractC1502e0A9;
        AbstractC1502e0 abstractC1502e0A10;
        AbstractC1502e0 abstractC1502e0A11;
        AbstractC1502e0 abstractC1502e0W;
        AbstractC1502e0 abstractC1502e0S;
        AbstractC1502e0 abstractC1502e0R17;
        AbstractC1502e0 abstractC1502e0T;
        AbstractC1502e0 abstractC1502e0B;
        AbstractC1502e0 abstractC1502e0C;
        AbstractC1502e0 abstractC1502e0C2;
        AbstractC1502e0 abstractC1502e0V;
        AbstractC1502e0 abstractC1502e0V2;
        AbstractC1502e0 abstractC1502e0R18;
        AbstractC1502e0 abstractC1502e0A12;
        AbstractC1502e0 abstractC1502e0A13;
        AbstractC1502e0 abstractC1502e0A14;
        AbstractC1502e0 abstractC1502e0A15;
        AbstractC1502e0 abstractC1502e0A16;
        AbstractC1502e0 abstractC1502e0A17;
        AbstractC1502e0 abstractC1502e0A18;
        AbstractC1502e0 abstractC1502e0A19;
        AbstractC1502e0 abstractC1502e0A20;
        AbstractC1502e0 abstractC1502e0A21;
        AbstractC1502e0 abstractC1502e0R19;
        AbstractC1502e0 abstractC1502e0A22;
        AbstractC1502e0 abstractC1502e0U2;
        AbstractC1502e0 abstractC1502e0A23;
        AbstractC1502e0 abstractC1502e0U3;
        AbstractC1502e0 abstractC1502e0U4;
        AbstractC1502e0 abstractC1502e0A24;
        AbstractC1502e0 abstractC1502e0U5;
        AbstractC1502e0 abstractC1502e0A25;
        AbstractC1502e0 abstractC1502e0E;
        String str105;
        AbstractC1502e0 abstractC1502e0A26;
        AbstractC1502e0 abstractC1502e0E2;
        AbstractC1502e0 abstractC1502e0C3;
        EnumC1586p enumC1586p2;
        AbstractC1502e0 abstractC1502e0A27;
        AbstractC1502e0 abstractC1502e0E3;
        AbstractC1502e0 abstractC1502e0E4;
        AbstractC1502e0 abstractC1502e0C4;
        AbstractC1502e0 abstractC1502e0E5;
        AbstractC1502e0 abstractC1502e0A28;
        AbstractC1502e0 abstractC1502e0E6;
        AbstractC1502e0 abstractC1502e0A29;
        AbstractC1502e0 abstractC1502e0E7;
        AbstractC1502e0 abstractC1502e0E8;
        AbstractC1502e0 abstractC1502e0G;
        AbstractC1502e0 abstractC1502e0E9;
        AbstractC1502e0 abstractC1502e0E10;
        AbstractC1502e0 abstractC1502e0E11;
        AbstractC1502e0 abstractC1502e0A30;
        AbstractC1502e0 abstractC1502e0G2;
        AbstractC1502e0 abstractC1502e0G3;
        AbstractC1502e0 abstractC1502e0E12;
        AbstractC1502e0 abstractC1502e0G4;
        AbstractC1502e0 abstractC1502e0A31;
        AbstractC1502e0 abstractC1502e0A32;
        AbstractC1502e0 abstractC1502e0A33;
        AbstractC1502e0 abstractC1502e0A34;
        AbstractC1502e0 abstractC1502e0A35;
        AbstractC1502e0 abstractC1502e0A36;
        AbstractC1502e0 abstractC1502e0A37;
        AbstractC1502e0 abstractC1502e0A38;
        AbstractC1502e0 abstractC1502e0A39;
        AbstractC1502e0 abstractC1502e0C5;
        AbstractC1502e0 abstractC1502e0A40;
        AbstractC1502e0 abstractC1502e0A41;
        AbstractC1502e0 abstractC1502e0A42;
        AbstractC1502e0 abstractC1502e0A43;
        AbstractC1502e0 abstractC1502e0A44;
        AbstractC1502e0 abstractC1502e0E13;
        AbstractC1502e0 abstractC1502e0A45;
        AbstractC1502e0 abstractC1502e0U6;
        String str106;
        AbstractC1502e0 abstractC1502e0R20;
        AbstractC1502e0 abstractC1502e0R21;
        AbstractC1502e0 abstractC1502e0R22;
        AbstractC1502e0 abstractC1502e0R23;
        AbstractC1502e0 abstractC1502e0R24;
        AbstractC1502e0 abstractC1502e0R25;
        AbstractC1502e0 abstractC1502e0R26;
        AbstractC1502e0 abstractC1502e0R27;
        AbstractC1502e0 abstractC1502e0R28;
        Set<String> setJ;
        Set<String> setJ2;
        AbstractC1502e0 abstractC1502e0A46;
        AbstractC1502e0 abstractC1502e0A47;
        AbstractC1502e0 abstractC1502e0A48;
        AbstractC1502e0 abstractC1502e0A49;
        AbstractC1502e0 abstractC1502e0A50;
        AbstractC1502e0 abstractC1502e0A51;
        AbstractC1502e0 abstractC1502e0A52;
        AbstractC1502e0 abstractC1502e0A53;
        AbstractC1502e0 abstractC1502e0A54;
        AbstractC1502e0 abstractC1502e0A55;
        AbstractC1502e0 abstractC1502e0A56;
        AbstractC1502e0 abstractC1502e0W2;
        AbstractC1502e0 abstractC1502e0R29;
        AbstractC1502e0 abstractC1502e0T2;
        AbstractC1502e0 abstractC1502e0A57;
        AbstractC1502e0 abstractC1502e0A58;
        AbstractC1502e0 abstractC1502e0A59;
        AbstractC1502e0 abstractC1502e0T3;
        AbstractC1502e0 abstractC1502e0R30;
        AbstractC1502e0 abstractC1502e0T4;
        AbstractC1502e0 abstractC1502e0T5;
        AbstractC1502e0 abstractC1502e0R31;
        AbstractC1502e0 abstractC1502e0T6;
        AbstractC1502e0 abstractC1502e0A60;
        AbstractC1502e0 abstractC1502e0U7;
        AbstractC1502e0 abstractC1502e0A61;
        AbstractC1502e0 abstractC1502e0T7;
        AbstractC1502e0 abstractC1502e0T8;
        AbstractC1502e0 abstractC1502e0T9;
        AbstractC1502e0 abstractC1502e0T10;
        AbstractC1502e0 abstractC1502e0T11;
        AbstractC1502e0 abstractC1502e0R32;
        AbstractC1502e0 abstractC1502e0E14;
        AbstractC1502e0 abstractC1502e0A62;
        AbstractC1502e0 abstractC1502e0U8;
        AbstractC1502e0 abstractC1502e0A63;
        AbstractC1502e0 abstractC1502e0U9;
        AbstractC1502e0 abstractC1502e0R33;
        AbstractC1502e0 abstractC1502e0A64;
        AbstractC1502e0 abstractC1502e0W3;
        AbstractC1502e0 abstractC1502e0S2;
        AbstractC1502e0 abstractC1502e0U10;
        AbstractC1502e0 abstractC1502e0U11;
        AbstractC1502e0 abstractC1502e0U12;
        AbstractC1502e0 abstractC1502e0U13;
        AbstractC1502e0 abstractC1502e0U14;
        AbstractC1502e0 abstractC1502e0U15;
        AbstractC1502e0 abstractC1502e0U16;
        AbstractC1502e0 abstractC1502e0U17;
        AbstractC1502e0 abstractC1502e0U18;
        AbstractC1502e0 abstractC1502e0U19;
        int i12;
        AbstractC1502e0 abstractC1502e0A65;
        AbstractC1502e0 abstractC1502e0A66;
        AbstractC1502e0 abstractC1502e0A67;
        int i13;
        String str107;
        AbstractC1502e0 abstractC1502e0A68;
        AbstractC1502e0 abstractC1502e0R34;
        AbstractC1502e0 abstractC1502e0E15;
        AbstractC1502e0 abstractC1502e0A69;
        AbstractC1502e0 abstractC1502e0A70;
        AbstractC1502e0 abstractC1502e0A71;
        AbstractC1502e0 abstractC1502e0R35;
        AbstractC1502e0 abstractC1502e0E16;
        AbstractC1502e0 abstractC1502e0A72;
        AbstractC1502e0 abstractC1502e0A73;
        AbstractC1502e0 abstractC1502e0R36;
        AbstractC1502e0 abstractC1502e0E17;
        AbstractC1502e0 abstractC1502e0R37;
        AbstractC1502e0 abstractC1502e0R38;
        AbstractC1502e0 abstractC1502e0R39;
        AbstractC1502e0 abstractC1502e0C6;
        AbstractC1502e0 abstractC1502e0C7;
        AbstractC1502e0 abstractC1502e0R40;
        AbstractC1502e0 abstractC1502e0U20;
        AbstractC1502e0 abstractC1502e0R41;
        AbstractC1502e0 abstractC1502e0R42;
        AbstractC1502e0 abstractC1502e0R43;
        AbstractC1502e0 abstractC1502e0U21;
        AbstractC1502e0 abstractC1502e0R44;
        AbstractC1502e0 abstractC1502e0R45;
        AbstractC1502e0 abstractC1502e0A74;
        AbstractC1502e0 abstractC1502e0U22;
        AbstractC1502e0 abstractC1502e0R46;
        AbstractC1502e0 abstractC1502e0A75;
        AbstractC1502e0 abstractC1502e0U23;
        AbstractC1502e0 abstractC1502e0T12;
        AbstractC1502e0 abstractC1502e0U24;
        AbstractC1502e0 abstractC1502e0U25;
        AbstractC1502e0 abstractC1502e0A76;
        AbstractC1502e0 abstractC1502e0A77;
        AbstractC1502e0 abstractC1502e0A78;
        AbstractC1502e0 abstractC1502e0A79;
        AbstractC1502e0 abstractC1502e0A80;
        String str108 = "guideMapNumber";
        Class<?> cls18 = Long.TYPE;
        String str109 = "attractions";
        String str110 = "Attraction";
        String str111 = "standbyPass";
        kotlin.jvm.internal.t.f(realm, "realm");
        AbstractC1514g0 abstractC1514g0Y = realm.Y();
        if (oldVersion == 0) {
            AbstractC1502e0 abstractC1502e0G5 = abstractC1514g0Y.g("Area");
            if (abstractC1502e0G5 != null) {
                abstractC1502e0G5.a("sponsor", String.class, new EnumC1586p[0]);
            }
            j = oldVersion + 1;
        } else {
            str109 = "attractions";
            str110 = "Attraction";
            j = oldVersion;
        }
        Class<?> cls19 = Integer.TYPE;
        if (j == 1) {
            AbstractC1502e0 abstractC1502e0E18 = abstractC1514g0Y.e("RestaurantOption");
            EnumC1586p enumC1586p3 = EnumC1586p.REQUIRED;
            long j2 = j;
            AbstractC1502e0 abstractC1502e0A81 = abstractC1502e0E18.a("name", String.class, enumC1586p3).a("weight", cls18, enumC1586p3);
            AbstractC1502e0 abstractC1502e0G6 = abstractC1514g0Y.g("BbqReservation");
            if (abstractC1502e0G6 != null) {
                abstractC1502e0G6.a("seqNum", cls19, enumC1586p3);
            }
            AbstractC1502e0 abstractC1502e0G7 = abstractC1514g0Y.g("GreetingReservation");
            if (abstractC1502e0G7 != null) {
                abstractC1502e0G7.a("seqNum", cls19, enumC1586p3);
            }
            AbstractC1502e0 abstractC1502e0G8 = abstractC1514g0Y.g("GuideTourReservation");
            if (abstractC1502e0G8 != null) {
                abstractC1502e0G8.a("seqNum", cls19, enumC1586p3);
            }
            AbstractC1502e0 abstractC1502e0G9 = abstractC1514g0Y.g("ProgramReservation");
            if (abstractC1502e0G9 != null) {
                abstractC1502e0G9.a("seqNum", cls19, enumC1586p3);
            }
            AbstractC1502e0 abstractC1502e0G10 = abstractC1514g0Y.g("ShowReservation");
            if (abstractC1502e0G10 != null) {
                abstractC1502e0G10.a("seqNum", cls19, enumC1586p3);
            }
            AbstractC1502e0 abstractC1502e0G11 = abstractC1514g0Y.g("ShowRestaurantReservation");
            if (abstractC1502e0G11 != null) {
                abstractC1502e0G11.a("seqNum", cls19, enumC1586p3);
            }
            AbstractC1502e0 abstractC1502e0G12 = abstractC1514g0Y.g("RestaurantReservation");
            if (abstractC1502e0G12 != null && (abstractC1502e0A80 = abstractC1502e0G12.a("seqNum", cls19, enumC1586p3)) != null) {
                abstractC1502e0A80.c("options", abstractC1502e0A81);
            }
            j = j2 + 1;
        } else {
            str108 = "guideMapNumber";
        }
        long j3 = j;
        if (j == 2) {
            AbstractC1502e0 abstractC1502e0E19 = abstractC1514g0Y.e("ChildDetail");
            EnumC1586p enumC1586p4 = EnumC1586p.REQUIRED;
            AbstractC1502e0 abstractC1502e0A82 = abstractC1502e0E19.a("order", cls19, enumC1586p4).a("name", String.class, new EnumC1586p[0]).a("age", String.class, new EnumC1586p[0]);
            AbstractC1502e0 abstractC1502e0G13 = abstractC1514g0Y.g("ProgramReservation");
            if (abstractC1502e0G13 != null) {
                abstractC1502e0G13.c("childDetails", abstractC1502e0A82);
            }
            abstractC1514g0Y.e("InformationResponseV3").c("news", abstractC1514g0Y.e("InformationV3").a("id", cls18, EnumC1586p.PRIMARY_KEY).a("informationCategoryValue", String.class, enumC1586p4).a("informationTargetValue", String.class, new EnumC1586p[0]).a("title", String.class, enumC1586p4).a("url", String.class, enumC1586p4).a("startAt", Date.class, new EnumC1586p[0]));
            abstractC1514g0Y.e("TicketGroupResponseV2").c("groups", abstractC1514g0Y.e("TicketGroupV2").a("date", Date.class, enumC1586p4).c("tickets", abstractC1514g0Y.e("TicketGroupTicket").a("encryptTicketNo", String.class, enumC1586p4).a("ticketOwnershipTypeValue", String.class, enumC1586p4)));
            j3++;
        }
        Class<?> cls20 = Boolean.TYPE;
        if (j3 == 3) {
            AbstractC1502e0 abstractC1502e0E20 = abstractC1514g0Y.e("AttractionConditionOperating");
            EnumC1586p enumC1586p5 = EnumC1586p.REQUIRED;
            AbstractC1502e0 abstractC1502e0A83 = abstractC1502e0E20.a("startAt", Date.class, enumC1586p5).a("endAt", Date.class, enumC1586p5).a("operatingStatusValue", String.class, new EnumC1586p[0]).a("operatingStatusMessage", String.class, new EnumC1586p[0]).a("isSunset", cls20, enumC1586p5);
            AbstractC1502e0 abstractC1502e0G14 = abstractC1514g0Y.g("AttractionCondition");
            if (abstractC1502e0G14 == null || (abstractC1502e0A78 = abstractC1502e0G14.a("facilityCode", String.class, enumC1586p5)) == null) {
                str = "ticketsSelectionTime";
            } else {
                str = "ticketsSelectionTime";
                AbstractC1502e0 abstractC1502e0A84 = abstractC1502e0A78.a("fastPassStartDateTime", Date.class, new EnumC1586p[0]);
                if (abstractC1502e0A84 != null && (abstractC1502e0A79 = abstractC1502e0A84.a("fastPassEndDateTime", Date.class, new EnumC1586p[0])) != null) {
                    abstractC1502e0A79.c("operatings", abstractC1502e0A83);
                }
            }
            AbstractC1502e0 abstractC1502e0G15 = abstractC1514g0Y.g("EntertainmentCondition");
            if (abstractC1502e0G15 != null) {
                abstractC1502e0G15.a("facilityCode", String.class, enumC1586p5);
            }
            AbstractC1502e0 abstractC1502e0G16 = abstractC1514g0Y.g("EntertainmentOperating");
            if (abstractC1502e0G16 != null && (abstractC1502e0A77 = abstractC1502e0G16.a("showLineCutStatusTypeValue", String.class, new EnumC1586p[0])) != null) {
                abstractC1502e0A77.a("showLineCutStatusMessage", String.class, new EnumC1586p[0]);
            }
            AbstractC1502e0 abstractC1502e0G17 = abstractC1514g0Y.g("GreetingCondition");
            if (abstractC1502e0G17 != null) {
                abstractC1502e0G17.a("facilityCode", String.class, enumC1586p5);
            }
            AbstractC1502e0 abstractC1502e0G18 = abstractC1514g0Y.g("RestaurantCondition");
            if (abstractC1502e0G18 != null) {
                abstractC1502e0G18.a("facilityCode", String.class, enumC1586p5);
            }
            AbstractC1502e0 abstractC1502e0A85 = abstractC1514g0Y.e("ShopConditionOperating").a("startAt", Date.class, enumC1586p5).a("endAt", Date.class, enumC1586p5).a("operatingStatusValue", String.class, new EnumC1586p[0]).a("operatingStatusMessage", String.class, new EnumC1586p[0]).a("isSunset", cls20, enumC1586p5);
            AbstractC1502e0 abstractC1502e0G19 = abstractC1514g0Y.g("ShopCondition");
            if (abstractC1502e0G19 != null && (abstractC1502e0A76 = abstractC1502e0G19.a("facilityCode", String.class, enumC1586p5)) != null) {
                abstractC1502e0A76.c("operatings", abstractC1502e0A85);
            }
            j3++;
        } else {
            str = "ticketsSelectionTime";
        }
        if (j3 == 4) {
            AbstractC1502e0 abstractC1502e0G20 = abstractC1514g0Y.g("ParkSchedule");
            if (abstractC1502e0G20 != null && (abstractC1502e0U24 = abstractC1502e0G20.u("parkTypeValue", false)) != null && (abstractC1502e0U25 = abstractC1502e0U24.u("open", false)) != null) {
                abstractC1502e0U25.a("allNightDay", cls20, EnumC1586p.REQUIRED);
            }
            j3++;
        }
        if (j3 == 5) {
            abstractC1514g0Y.s("InformationResponseV2");
            abstractC1514g0Y.s("Information");
            abstractC1514g0Y.s("Error");
            j3++;
        }
        if (j3 == 6) {
            AbstractC1502e0 abstractC1502e0G21 = abstractC1514g0Y.g("TicketStatus");
            if (abstractC1502e0G21 != null) {
                abstractC1502e0G21.r("lotteryTicketStatusEnumValue");
            }
            AbstractC1502e0 abstractC1502e0G22 = abstractC1514g0Y.g("ShowStatus");
            if (abstractC1502e0G22 != null) {
                abstractC1502e0G22.a("lotteryTicketStatusEnumValue", String.class, new EnumC1586p[0]);
            }
            j3++;
        }
        if (j3 == 7) {
            AbstractC1502e0 abstractC1502e0E21 = abstractC1514g0Y.e("FastPassOffer");
            EnumC1586p enumC1586p6 = EnumC1586p.REQUIRED;
            abstractC1514g0Y.e("FastPassAttractionResponse").a("requestId", String.class, new EnumC1586p[0]).c("offers", abstractC1502e0E21.a("offerId", String.class, enumC1586p6).a("facilityCode", String.class, enumC1586p6).a("startAt", Date.class, enumC1586p6).a("endAt", Date.class, enumC1586p6)).c("unavailableAttractions", abstractC1514g0Y.e("FastPassUnavailableAttraction").a("facilityCode", String.class, enumC1586p6).a("fastPassUnavailableStatusValue", String.class, enumC1586p6));
            AbstractC1502e0 abstractC1502e0A86 = abstractC1514g0Y.e("FastPassStandard").a("startDateTime", Date.class, enumC1586p6).a("endDateTime", Date.class, enumC1586p6).a("facilityCode", String.class, enumC1586p6).a("caution", String.class, new EnumC1586p[0]).a("operationalDate", Date.class, enumC1586p6).c("entitlements", abstractC1514g0Y.e("FastPassStandardEntitlement").a("ticketNo", String.class, enumC1586p6).a("ticketName", String.class, new EnumC1586p[0]).a("ticketAgeTypeValue", String.class, new EnumC1586p[0]).a("ageDivName", String.class, new EnumC1586p[0]).a("entitlementId", String.class, enumC1586p6).a("fastPassUseStatusValue", String.class, enumC1586p6).a("nickname", String.class, new EnumC1586p[0]).a("qrCode", String.class, new EnumC1586p[0]).a("canCancel", cls20, enumC1586p6)).a("imageUrl", String.class, new EnumC1586p[0]);
            AbstractC1502e0 abstractC1502e0A87 = abstractC1514g0Y.e("FastPassSelectionTime").a("canIssue", cls20, enumC1586p6).a("ticketNo", String.class, enumC1586p6).a("nextSelectionTime", Date.class, new EnumC1586p[0]);
            String str112 = str;
            abstractC1514g0Y.e("FastPassBookOfferResponse").e("standard", abstractC1502e0A86).c(str112, abstractC1502e0A87);
            AbstractC1502e0 abstractC1502e0G23 = abstractC1514g0Y.g("RealmString");
            kotlin.jvm.internal.t.d(abstractC1502e0G23, "null cannot be cast to non-null type io.realm.RealmObjectSchema");
            cls = cls19;
            abstractC1514g0Y.e("FastPassEntitlementResponse").a("currentDateTime", Date.class, enumC1586p6).c("standards", abstractC1502e0A86).c("nonStandards", abstractC1514g0Y.e("FastPassNonStandard").a("startDateTime", Date.class, enumC1586p6).a("endDateTime", Date.class, enumC1586p6).a("fastPassNonStandardEntitlementTypeValue", String.class, enumC1586p6).a("fastPassNonStandardReasonValue", String.class, enumC1586p6).a("returnStartDate", Date.class, new EnumC1586p[0]).a("returnEndDate", Date.class, new EnumC1586p[0]).a("usesAllowed", cls, enumC1586p6).c("entitlements", abstractC1514g0Y.e("FastPassNonStandardEntitlement").a("ticketNo", String.class, enumC1586p6).a("ticketName", String.class, new EnumC1586p[0]).a("ticketAgeTypeValue", String.class, new EnumC1586p[0]).a("ageDivName", String.class, new EnumC1586p[0]).a("entitlementId", String.class, enumC1586p6).a("fastPassUseStatusValue", String.class, enumC1586p6).a("nickname", String.class, new EnumC1586p[0]).a("qrCode", String.class, new EnumC1586p[0]).a("canRedeem", cls20, enumC1586p6).a("usesRemaining", cls, enumC1586p6)).c("availableFacilityCodeList", abstractC1502e0G23).c("unavailableFacilityCodeList", abstractC1502e0G23).a("caution", String.class, new EnumC1586p[0])).c(str112, abstractC1502e0A87);
            str5 = "facilityCode";
            str2 = "startAt";
            str6 = "endAt";
            abstractC1514g0Y.e("FastPassOffersResponse").a("hasOfferChanged", cls20, enumC1586p6).a("offerId", String.class, enumC1586p6).a(str5, String.class, enumC1586p6).a(str2, Date.class, enumC1586p6).a(str6, Date.class, enumC1586p6);
            abstractC1514g0Y.e("FastPassSelectionTimeResponse").c(str112, abstractC1502e0A87);
            AbstractC1502e0 abstractC1502e0G24 = abstractC1514g0Y.g("TicketVisitStatusResponse");
            str3 = "null cannot be cast to non-null type io.realm.RealmObjectSchema";
            kotlin.jvm.internal.t.d(abstractC1502e0G24, str3);
            AbstractC1502e0 abstractC1502e0G25 = abstractC1514g0Y.g("AvailablePark");
            kotlin.jvm.internal.t.d(abstractC1502e0G25, str3);
            str4 = "ticketNo";
            str8 = str112;
            str7 = "imageUrl";
            AbstractC1502e0 abstractC1502e0A88 = abstractC1514g0Y.e("TicketInfoV2").e("uses", abstractC1502e0G24).a(str4, String.class, enumC1586p6).a("encryptTicketNo", String.class, enumC1586p6).a("ticketName", String.class, new EnumC1586p[0]).a("ticketCode", String.class, new EnumC1586p[0]).a("ticketAgeTypeValue", String.class, new EnumC1586p[0]).a("ageDivName", String.class, new EnumC1586p[0]).c("availableParks", abstractC1502e0G25).a("validTermDay", cls, new EnumC1586p[0]).u("validTermDay", true).a("designatedDateTicket", cls20, new EnumC1586p[0]).u("designatedDateTicket", true).a("annualPass", cls20, new EnumC1586p[0]).u("annualPass", true).a("ticketPrice", cls, new EnumC1586p[0]).u("ticketPrice", true).a("ticketPrintStatusValue", String.class, new EnumC1586p[0]).a("ticketUsed", cls20, new EnumC1586p[0]).u("ticketUsed", true).a("useValidStartDate", Date.class, new EnumC1586p[0]).a("useValidEndDate", Date.class, new EnumC1586p[0]).a("expirationDate", Date.class, new EnumC1586p[0]).a("isValidTicket", cls20, new EnumC1586p[0]).u("isValidTicket", true).a("isOwner", cls20, new EnumC1586p[0]).u("isOwner", true).a("shoppingUseStatusValue", String.class, new EnumC1586p[0]).a("shoppingUseDateTime", Date.class, new EnumC1586p[0]).a("buyerName", String.class, new EnumC1586p[0]).a("nickname", String.class, new EnumC1586p[0]).a("qrCode", String.class, new EnumC1586p[0]).a("parkEnterSecurityFlg", cls20, new EnumC1586p[0]).u("parkEnterSecurityFlg", true).a("annotationHtml", String.class, new EnumC1586p[0]).a("noticeHtml", String.class, new EnumC1586p[0]).a(str7, String.class, new EnumC1586p[0]);
            abstractC1514g0Y.e("GetTicketInfoResponse").c("purchaseList", abstractC1502e0A88).c("presentList", abstractC1502e0A88).c("readingList", abstractC1502e0A88);
            AbstractC1502e0 abstractC1502e0G26 = abstractC1514g0Y.g("TicketGroupTicket");
            if (abstractC1502e0G26 != null) {
                abstractC1502e0G26.e("ticketInfo", abstractC1502e0A88);
            }
            AbstractC1502e0 abstractC1502e0G27 = abstractC1514g0Y.g("TicketInfo");
            if (abstractC1502e0G27 != null && (abstractC1502e0T12 = abstractC1502e0G27.t("printStatusEnumValue", "ticketPrintStatusValue")) != null) {
                abstractC1502e0T12.t("shoppingUseStatusEnumValue", "shoppingUseStatusValue");
            }
            AbstractC1502e0 abstractC1502e0G28 = abstractC1514g0Y.g("TicketReservation");
            if (abstractC1502e0G28 != null) {
                abstractC1502e0G28.t("printStatusEnumValue", "ticketReservationPrintStatusValue");
            }
            j3++;
        } else {
            str2 = "startAt";
            str3 = "null cannot be cast to non-null type io.realm.RealmObjectSchema";
            str4 = "ticketNo";
            str5 = "facilityCode";
            str6 = "endAt";
            str7 = "imageUrl";
            str8 = str;
            cls = cls19;
        }
        if (j3 == 8) {
            AbstractC1502e0 abstractC1502e0G29 = abstractC1514g0Y.g("TicketInfoV2");
            if (abstractC1502e0G29 != null) {
                abstractC1502e0G29.a("qrCodeWithMargin", String.class, new EnumC1586p[0]);
            }
            j3++;
        }
        if (j3 == 9) {
            AbstractC1502e0 abstractC1502e0G30 = abstractC1514g0Y.g("FastPassNonStandard");
            if (abstractC1502e0G30 != null) {
                abstractC1502e0G30.a(str7, String.class, new EnumC1586p[0]);
            }
            j3++;
        }
        if (j3 == 10) {
            AbstractC1502e0 abstractC1502e0G31 = abstractC1514g0Y.g("TicketInfoV2");
            if (abstractC1502e0G31 != null) {
                abstractC1502e0G31.a("ticketSpecificCategoryValue", String.class, new EnumC1586p[0]);
            }
            AbstractC1502e0 abstractC1502e0G32 = abstractC1514g0Y.g("FastPassNonStandard");
            if (abstractC1502e0G32 != null && (abstractC1502e0A75 = abstractC1502e0G32.a("fastPassNonStandardTypeValue", String.class, EnumC1586p.REQUIRED)) != null && (abstractC1502e0U23 = abstractC1502e0A75.u("fastPassNonStandardEntitlementTypeValue", true)) != null) {
                abstractC1502e0U23.u("fastPassNonStandardReasonValue", true);
            }
            j3++;
        }
        if (j3 == 11) {
            AbstractC1502e0 abstractC1502e0G33 = abstractC1514g0Y.g("FastPassNonStandard");
            if (abstractC1502e0G33 != null && (abstractC1502e0A74 = abstractC1502e0G33.a("isShowStartTime", cls20, new EnumC1586p[0])) != null && (abstractC1502e0U22 = abstractC1502e0A74.u("isShowStartTime", true)) != null && (abstractC1502e0R46 = abstractC1502e0U22.r("fastPassNonStandardEntitlementTypeValue")) != null) {
                abstractC1502e0R46.r("fastPassNonStandardReasonValue");
            }
            j3++;
        }
        if (j3 == 12) {
            AbstractC1502e0 abstractC1502e0E22 = abstractC1514g0Y.e("StampRallyStampPositionInfo");
            EnumC1586p enumC1586p7 = EnumC1586p.REQUIRED;
            AbstractC1502e0 abstractC1502e0A89 = abstractC1502e0E22.a("date", Date.class, enumC1586p7);
            EnumC1586p[] enumC1586pArr = {enumC1586p7};
            cls2 = cls18;
            Class<?> cls21 = Float.TYPE;
            abstractC1502e0A89.a("missionNumber", cls2, enumC1586pArr).a("positionX", cls21, enumC1586p7).a("positionY", cls21, enumC1586p7).a("rotation", cls21, enumC1586p7);
            j3++;
        } else {
            cls2 = cls18;
        }
        if (j3 == 13) {
            AbstractC1502e0 abstractC1502e0A90 = abstractC1514g0Y.e("TicketUsedStatusResponseV3").a("tdlUseDate", Date.class, new EnumC1586p[0]).a("ticketTdlAdmissionStatusValue", String.class, new EnumC1586p[0]).a("tdsUseDate", Date.class, new EnumC1586p[0]).a("ticketTdsAdmissionStatusValue", String.class, new EnumC1586p[0]);
            EnumC1586p enumC1586p8 = EnumC1586p.REQUIRED;
            AbstractC1502e0 abstractC1502e0A91 = abstractC1502e0A90.a("assumed", cls20, enumC1586p8);
            AbstractC1502e0 abstractC1502e0G34 = abstractC1514g0Y.g("AvailablePark");
            kotlin.jvm.internal.t.d(abstractC1502e0G34, str3);
            AbstractC1502e0 abstractC1502e0A92 = abstractC1514g0Y.e("TicketInfoV3").e("uses", abstractC1502e0A91).a(str4, String.class, enumC1586p8).a("encryptTicketNo", String.class, enumC1586p8).a("ticketName", String.class, new EnumC1586p[0]).a("ticketCode", String.class, new EnumC1586p[0]).a("ticketAgeTypeValue", String.class, new EnumC1586p[0]).a("ageDivName", String.class, new EnumC1586p[0]).c("availableParks", abstractC1502e0G34).a("validTermDay", cls, new EnumC1586p[0]).u("validTermDay", true).a("designatedDateTicket", cls20, new EnumC1586p[0]).u("designatedDateTicket", true).a("annualPass", cls20, new EnumC1586p[0]).u("annualPass", true).a("ticketPrice", cls, new EnumC1586p[0]).u("ticketPrice", true).a("ticketPrintStatusValue", String.class, new EnumC1586p[0]).a("ticketSpecificCategoryValue", String.class, new EnumC1586p[0]).a("ticketUsed", cls20, new EnumC1586p[0]).u("ticketUsed", true).a("useValidStartDate", Date.class, new EnumC1586p[0]).a("useValidEndDate", Date.class, new EnumC1586p[0]).a("expirationDate", Date.class, new EnumC1586p[0]).a("isValidTicket", cls20, new EnumC1586p[0]).u("isValidTicket", true).a("isOwner", cls20, new EnumC1586p[0]).u("isOwner", true).a("shoppingUseStatusValue", String.class, new EnumC1586p[0]).a("shoppingUseDateTime", Date.class, new EnumC1586p[0]).a("buyerName", String.class, new EnumC1586p[0]).a("nickname", String.class, new EnumC1586p[0]).a("qrCode", String.class, new EnumC1586p[0]).a("qrCodeWithMargin", String.class, new EnumC1586p[0]).a("parkEnterSecurityFlg", cls20, new EnumC1586p[0]).u("parkEnterSecurityFlg", true).a("annotationHtml", String.class, new EnumC1586p[0]).a("noticeHtml", String.class, new EnumC1586p[0]).a(str7, String.class, new EnumC1586p[0]);
            abstractC1514g0Y.e("GetTicketInfoResponseV3").c("purchaseList", abstractC1502e0A92).c("presentList", abstractC1502e0A92).c("readingList", abstractC1502e0A92);
            AbstractC1502e0 abstractC1502e0A93 = abstractC1514g0Y.e("LotteryHistoryTicketInfo").a(str4, String.class, enumC1586p8).a("encryptTicketNo", String.class, enumC1586p8).a("qrCode", String.class, enumC1586p8);
            str9 = r15;
            AbstractC1502e0 abstractC1502e0G35 = abstractC1514g0Y.g(str9);
            kotlin.jvm.internal.t.d(abstractC1502e0G35, str3);
            AbstractC1502e0 abstractC1502e0G36 = abstractC1514g0Y.g("ShowInfoMaster");
            kotlin.jvm.internal.t.d(abstractC1502e0G36, str3);
            abstractC1514g0Y.e("ShowLotteryHistoriesResponseV2").c("histories", abstractC1514g0Y.e("ShowLotteryHistoryV2").a("showId", cls2, enumC1586p8).a("parkTypeValue", String.class, new EnumC1586p[0]).a("lotteryStageId", String.class, new EnumC1586p[0]).a("lotteryStageNumber", String.class, new EnumC1586p[0]).a("lotteryAreaId", String.class, new EnumC1586p[0]).a("showLotteryGroupId", String.class, new EnumC1586p[0]).a("lotteryResult", String.class, new EnumC1586p[0]).a("seatBlockName", String.class, new EnumC1586p[0]).c("seats", abstractC1502e0G35).a("openAt", Date.class, new EnumC1586p[0]).a("curtainAt", Date.class, new EnumC1586p[0]).c("ticketNos", abstractC1502e0G35).c("encryptTicketNos", abstractC1502e0G35).c("ticketInfoList", abstractC1502e0A93).a("showSeatTypeValue", String.class, new EnumC1586p[0]).a("seatAmount", cls, new EnumC1586p[0]).u("seatAmount", true).e("showInfo", abstractC1502e0G36));
            AbstractC1502e0 abstractC1502e0G37 = abstractC1514g0Y.g("AttractionCondition");
            if (abstractC1502e0G37 == null || (abstractC1502e0U21 = abstractC1502e0G37.u("isSunset", true)) == null || (abstractC1502e0R44 = abstractC1502e0U21.r(str2)) == null || (abstractC1502e0R45 = abstractC1502e0R44.r(str6)) == null) {
                str10 = r0;
            } else {
                str10 = "operatingStatusValue";
                AbstractC1502e0 abstractC1502e0R47 = abstractC1502e0R45.r(str10);
                if (abstractC1502e0R47 != null) {
                    abstractC1502e0R47.r("operatingStatusMessage");
                }
            }
            AbstractC1502e0 abstractC1502e0G38 = abstractC1514g0Y.g("ShopCondition");
            if (abstractC1502e0G38 != null && (abstractC1502e0U20 = abstractC1502e0G38.u("isSunset", true)) != null && (abstractC1502e0R41 = abstractC1502e0U20.r(str2)) != null && (abstractC1502e0R42 = abstractC1502e0R41.r(str6)) != null && (abstractC1502e0R43 = abstractC1502e0R42.r(str10)) != null) {
                abstractC1502e0R43.r("operatingStatusMessage");
            }
            AbstractC1502e0 abstractC1502e0G39 = abstractC1514g0Y.g("TicketGroupTicket");
            if (abstractC1502e0G39 != null && (abstractC1502e0R40 = abstractC1502e0G39.r("ticketInfo")) != null) {
                abstractC1502e0R40.e("ticketInfo", abstractC1502e0A92);
            }
            abstractC1514g0Y.s("TicketGroup");
            abstractC1514g0Y.s("Ticket");
            abstractC1514g0Y.s("TicketInfo");
            j3++;
        } else {
            str9 = r15;
            str10 = r0;
        }
        if (j3 == 14) {
            AbstractC1502e0 abstractC1502e0E23 = abstractC1514g0Y.e("ETagRealmObject");
            EnumC1586p enumC1586p9 = EnumC1586p.REQUIRED;
            abstractC1502e0E23.a("url", String.class, enumC1586p9).a("eTag", String.class, enumC1586p9);
            AbstractC1502e0 abstractC1502e0G40 = abstractC1514g0Y.g(str9);
            kotlin.jvm.internal.t.d(abstractC1502e0G40, str3);
            AbstractC1502e0 abstractC1502e0G41 = abstractC1514g0Y.g("Area");
            kotlin.jvm.internal.t.d(abstractC1502e0G41, str3);
            AbstractC1502e0 abstractC1502e0G42 = abstractC1514g0Y.g("Announcement");
            kotlin.jvm.internal.t.d(abstractC1502e0G42, str3);
            AbstractC1502e0 abstractC1502e0G43 = abstractC1514g0Y.g("Tag");
            kotlin.jvm.internal.t.d(abstractC1502e0G43, str3);
            str18 = "url";
            AbstractC1502e0 abstractC1502e0G44 = abstractC1514g0Y.g("Accessibility");
            kotlin.jvm.internal.t.d(abstractC1502e0G44, str3);
            String str113 = str3;
            cls4 = cls20;
            AbstractC1502e0 abstractC1502e0C8 = abstractC1514g0Y.e("CameramanCondition").a("facilityStatusValue", String.class, new EnumC1586p[0]).a("facilityStatusMessage", String.class, new EnumC1586p[0]).a("facilityPhotoStatusValue", String.class, new EnumC1586p[0]).a("facilityPhotoStatusMessage", String.class, new EnumC1586p[0]).c("operatings", abstractC1514g0Y.e("CameramanOperating").a(str2, Date.class, enumC1586p9).a(str6, Date.class, enumC1586p9).a("isSunset", cls4, enumC1586p9).a(str10, String.class, new EnumC1586p[0]).a("operatingStatusMessage", String.class, new EnumC1586p[0]).a("operatingPhotoStatusValue", String.class, new EnumC1586p[0]).a("operatingPhotoStatusMessage", String.class, new EnumC1586p[0]));
            AbstractC1502e0 abstractC1502e0A94 = abstractC1514g0Y.e("SnapPhotoOperating").a(str2, Date.class, enumC1586p9).a(str6, Date.class, enumC1586p9).a("isSunset", cls4, enumC1586p9).a(str10, String.class, new EnumC1586p[0]).a("operatingStatusMessage", String.class, new EnumC1586p[0]);
            Class<?> cls22 = cls2;
            String str114 = str5;
            AbstractC1502e0 abstractC1502e0E24 = abstractC1514g0Y.e("SnapPhotoCondition").a("id", cls22, enumC1586p9).b("id").a(str114, String.class, enumC1586p9).a("facilityStatusValue", String.class, new EnumC1586p[0]).a("facilityStatusMessage", String.class, new EnumC1586p[0]).a("standbyTime", cls, new EnumC1586p[0]).u("standbyTime", true).a("standbyTimeDisplayTypeValue", String.class, enumC1586p9).c("operatings", abstractC1502e0A94).e("cameraman", abstractC1502e0C8);
            str26 = "operatings";
            cls5 = cls22;
            AbstractC1502e0 abstractC1502e0A95 = abstractC1514g0Y.e("SnapPhoto").a("id", cls22, enumC1586p9).b("id").a("name", String.class, enumC1586p9).a("nameKana", String.class, enumC1586p9).a("weight", cls22, enumC1586p9).a("parkTypeValue", String.class, enumC1586p9).e("area", abstractC1502e0G41).c("announcements", abstractC1502e0G42).a("newlyOpen", cls4, enumC1586p9).a("sponsor", String.class, new EnumC1586p[0]).a("overview", String.class, new EnumC1586p[0]).a(str108, String.class, new EnumC1586p[0]).c("tags", abstractC1502e0G43).c("accessibilities", abstractC1502e0G44).a("locationCode", String.class, new EnumC1586p[0]).a("latitude", String.class, new EnumC1586p[0]).a("longitude", String.class, new EnumC1586p[0]).a("insideMap", cls4, enumC1586p9).c("images", abstractC1502e0G40).a("thumbnail", String.class, new EnumC1586p[0]).a("souvenirMedal", cls4, enumC1586p9).a("note", String.class, new EnumC1586p[0]).c("filters", abstractC1502e0G40).a(str114, String.class, enumC1586p9).a("photoMapFlg", cls4, new EnumC1586p[0]).u("photoMapFlg", true).e("condition", abstractC1502e0E24).a("mapId", String.class, enumC1586p9).a("title", String.class, enumC1586p9).a("iconRes", cls, enumC1586p9).a("selectedIconRes", cls, enumC1586p9);
            AbstractC1502e0 abstractC1502e0E25 = abstractC1514g0Y.e("FacilitiesResponseV2");
            String str115 = str110;
            str24 = "SnapPhoto";
            AbstractC1502e0 abstractC1502e0G45 = abstractC1514g0Y.g(str115);
            str12 = "id";
            kotlin.jvm.internal.t.d(abstractC1502e0G45, str113);
            String str116 = str109;
            AbstractC1502e0 abstractC1502e0C9 = abstractC1502e0E25.c(str116, abstractC1502e0G45);
            AbstractC1502e0 abstractC1502e0G46 = abstractC1514g0Y.g("Entertainment");
            kotlin.jvm.internal.t.d(abstractC1502e0G46, str113);
            AbstractC1502e0 abstractC1502e0C10 = abstractC1502e0C9.c("entertainments", abstractC1502e0G46);
            AbstractC1502e0 abstractC1502e0G47 = abstractC1514g0Y.g("Greeting");
            kotlin.jvm.internal.t.d(abstractC1502e0G47, str113);
            AbstractC1502e0 abstractC1502e0C11 = abstractC1502e0C10.c("greetings", abstractC1502e0G47);
            AbstractC1502e0 abstractC1502e0G48 = abstractC1514g0Y.g("Shop");
            kotlin.jvm.internal.t.d(abstractC1502e0G48, str113);
            AbstractC1502e0 abstractC1502e0C12 = abstractC1502e0C11.c("shops", abstractC1502e0G48);
            AbstractC1502e0 abstractC1502e0G49 = abstractC1514g0Y.g("Restaurant");
            kotlin.jvm.internal.t.d(abstractC1502e0G49, str113);
            AbstractC1502e0 abstractC1502e0C13 = abstractC1502e0C12.c("restaurants", abstractC1502e0G49);
            AbstractC1502e0 abstractC1502e0G50 = abstractC1514g0Y.g("ServiceSpot");
            kotlin.jvm.internal.t.d(abstractC1502e0G50, str113);
            AbstractC1502e0 abstractC1502e0C14 = abstractC1502e0C13.c("serviceSpots", abstractC1502e0G50);
            AbstractC1502e0 abstractC1502e0G51 = abstractC1514g0Y.g("HotelSpot");
            kotlin.jvm.internal.t.d(abstractC1502e0G51, str113);
            AbstractC1502e0 abstractC1502e0C15 = abstractC1502e0C14.c("hotelSpots", abstractC1502e0G51);
            AbstractC1502e0 abstractC1502e0G52 = abstractC1514g0Y.g("Station");
            kotlin.jvm.internal.t.d(abstractC1502e0G52, str113);
            abstractC1502e0C15.c("stations", abstractC1502e0G52).c("snapPhotos", abstractC1502e0A95);
            AbstractC1502e0 abstractC1502e0U26 = abstractC1514g0Y.u("AttractionCondition", "AttractionConditionV2");
            AbstractC1502e0 abstractC1502e0E26 = abstractC1502e0U26 != null ? abstractC1502e0U26.e("cameraman", abstractC1502e0C8) : null;
            AbstractC1502e0 abstractC1502e0U27 = abstractC1514g0Y.u("GreetingCondition", "GreetingConditionV2");
            AbstractC1502e0 abstractC1502e0E27 = abstractC1502e0U27 != null ? abstractC1502e0U27.e("cameraman", abstractC1502e0C8) : null;
            AbstractC1502e0 abstractC1502e0U28 = abstractC1514g0Y.u("ShopCondition", "ShopConditionV2");
            AbstractC1502e0 abstractC1502e0E28 = abstractC1502e0U28 != null ? abstractC1502e0U28.e("cameraman", abstractC1502e0C8) : null;
            AbstractC1502e0 abstractC1502e0G53 = abstractC1514g0Y.g("FacilityConditionResponse");
            if (abstractC1502e0G53 != null && (abstractC1502e0R37 = abstractC1502e0G53.r(str116)) != null && (abstractC1502e0R38 = abstractC1502e0R37.r("greetings")) != null && (abstractC1502e0R39 = abstractC1502e0R38.r("shops")) != null && (abstractC1502e0C6 = abstractC1502e0R39.c(str116, abstractC1502e0E26)) != null && (abstractC1502e0C7 = abstractC1502e0C6.c("greetings", abstractC1502e0E27)) != null) {
                abstractC1502e0C7.c("shops", abstractC1502e0E28);
            }
            AbstractC1502e0 abstractC1502e0G54 = abstractC1514g0Y.g("EntertainmentCondition");
            kotlin.jvm.internal.t.d(abstractC1502e0G54, str113);
            AbstractC1502e0 abstractC1502e0G55 = abstractC1514g0Y.g("RestaurantCondition");
            kotlin.jvm.internal.t.d(abstractC1502e0G55, str113);
            str17 = "cameraman";
            str16 = str116;
            abstractC1514g0Y.e("FacilityConditionResponseV2").c(str116, abstractC1502e0E26).c("entertainments", abstractC1502e0G54).c("greetings", abstractC1502e0E27).c("shops", abstractC1502e0E28).c("restaurants", abstractC1502e0G55).c("snapPhotos", abstractC1502e0E24);
            abstractC1514g0Y.e("PhotoAddressResponse").a("postalCode", String.class, new EnumC1586p[0]).a("state", String.class, new EnumC1586p[0]).a("city", String.class, new EnumC1586p[0]).a("addressLine1", String.class, new EnumC1586p[0]).a("addressLine2", String.class, new EnumC1586p[0]);
            AbstractC1502e0 abstractC1502e0A96 = abstractC1514g0Y.e("PhotoAtmResponse").a("shunoKikanNumber", String.class, new EnumC1586p[0]).a("customerNumber", String.class, new EnumC1586p[0]).a("confirmNumber", String.class, new EnumC1586p[0]).a("payLimit", Date.class, new EnumC1586p[0]);
            str20 = str113;
            AbstractC1502e0 abstractC1502e0A97 = abstractC1514g0Y.e("PhotoCvsResponse").a("receiptNumber", String.class, new EnumC1586p[0]).a("haraikomiUrl", String.class, new EnumC1586p[0]).a("payLimit", Date.class, new EnumC1586p[0]);
            abstractC1514g0Y.e("PhotoGetKeyResponse").a("photokeyNumber", String.class, enumC1586p9).a("photokeyQrImageUrl", String.class, enumC1586p9);
            AbstractC1502e0 abstractC1502e0 = abstractC1502e0E28;
            str25 = str7;
            AbstractC1502e0 abstractC1502e1 = abstractC1502e0E27;
            AbstractC1502e0 abstractC1502e0A98 = abstractC1514g0Y.e("PhotoImage").a("photoId", String.class, new EnumC1586p[0]).a(str25, String.class, enumC1586p9).a("imageWithoutWaterMarkUrl", String.class, new EnumC1586p[0]).a("width", cls, enumC1586p9).a("height", cls, enumC1586p9).a("shootingDateTime", Date.class, enumC1586p9).a(str114, String.class, enumC1586p9).a("boughtDownLoad", cls4, new EnumC1586p[0]).u("boughtDownLoad", true).a("boughtCd", cls4, new EnumC1586p[0]).u("boughtCd", true).a("downloadUniqueId", String.class, new EnumC1586p[0]).a("downloadImageUrl", String.class, new EnumC1586p[0]).a("downloadOrderDateTime", Date.class, new EnumC1586p[0]).a("ridePhotoNumber", String.class, new EnumC1586p[0]).a("expiration", cls4, enumC1586p9).a("downloadExpiration", cls4, new EnumC1586p[0]).u("downloadExpiration", true).a("expirationDate", Date.class, enumC1586p9).a("downloadExpirationDate", Date.class, new EnumC1586p[0]);
            AbstractC1502e0 abstractC1502e2 = abstractC1502e0E26;
            AbstractC1502e0 abstractC1502e0A99 = abstractC1514g0Y.e("PhotoFacility").a(str114, String.class, enumC1586p9).a("name", String.class, enumC1586p9).a("parkTypeValue", String.class, enumC1586p9).a("thumbnail", String.class, new EnumC1586p[0]);
            abstractC1514g0Y.e("PhotoGetPhotosResponse").c("photos", abstractC1502e0A98).c("facilities", abstractC1502e0A99);
            AbstractC1502e0 abstractC1502e0A100 = abstractC1514g0Y.e("PhotoProduct").a("photoCategoryEnumValue", String.class, enumC1586p9).c("prices", abstractC1514g0Y.e("PhotoPrice").a("priceTaxIncluded", cls, enumC1586p9).a("quantityMin", cls, enumC1586p9).a("quantityMax", cls, enumC1586p9).a("productId", String.class, new EnumC1586p[0])).a(str25, String.class, new EnumC1586p[0]);
            abstractC1514g0Y.e("PhotoMasterResponse").c("products", abstractC1502e0A100).c("deliveryTimeBands", abstractC1514g0Y.e("PhotoDeliveryTimeBand").a("photoDeliveryTimeBandEnumValue", String.class, enumC1586p9).a("name", String.class, enumC1586p9).a("sort", cls, enumC1586p9).a("defaultFlg", cls4, enumC1586p9)).c("paymentConvenienceStores", abstractC1514g0Y.e("PhotoPaymentConvenienceStore").a("photoConvenienceStoreEnumValue", String.class, enumC1586p9).a("name", String.class, enumC1586p9).a("photoConvenienceStoreCategoryEnumValue", String.class, new EnumC1586p[0]).a("sort", cls, enumC1586p9)).a("caution", String.class, new EnumC1586p[0]).c("photoCareerCharSets", abstractC1514g0Y.e("PhotoCareerCharSet").a("photoCareerEnumValue", String.class, enumC1586p9).a("charset", String.class, enumC1586p9));
            abstractC1514g0Y.e("PhotoNewImageResponse").a("exists", cls4, new EnumC1586p[0]).u("exists", true);
            abstractC1514g0Y.e("PhotoOrderAuthorizeResponse").a("responseContents", String.class, enumC1586p9).a("successUrl", String.class, enumC1586p9).a("errorUrl", String.class, enumC1586p9).a("cancelUrl", String.class, new EnumC1586p[0]);
            abstractC1514g0Y.e("PhotoOrderCheckoutAuthorizeResponse").a("orderNumber", String.class, new EnumC1586p[0]).a("orderDateTime", Date.class, new EnumC1586p[0]);
            abstractC1514g0Y.e("PhotoOrderCheckoutResponse").a("orderNumber", String.class, new EnumC1586p[0]).a("orderDateTime", Date.class, new EnumC1586p[0]).e("paymentResult", abstractC1514g0Y.e("PhotoPaymentResult").a("status", String.class, new EnumC1586p[0]).a("resultCode", String.class, new EnumC1586p[0]).a("errorMessage", String.class, new EnumC1586p[0])).e("cvsResponse", abstractC1502e0A97).e("atmResponse", abstractC1502e0A96).e("yamatoDeferredResponse", abstractC1514g0Y.e("PhotoYamatoResponse").a("returnCode", String.class, new EnumC1586p[0]).a("result", String.class, new EnumC1586p[0]).a("errorCode", String.class, new EnumC1586p[0]));
            abstractC1514g0Y.e("PhotoOrderRegistResponse").a("orderUniqueId", String.class, enumC1586p9).a("paymentFee", cls, enumC1586p9).a("shippingFee", cls, enumC1586p9).a("subTotal", cls, new EnumC1586p[0]).u("subTotal", true).a("totalAmount", cls, enumC1586p9).a("numberOfCd", cls, new EnumC1586p[0]).u("numberOfCd", true).a("totalAmountLimit", cls, enumC1586p9);
            abstractC1514g0Y.e("PhotoOrderResponse").c("orders", abstractC1514g0Y.e("PhotoOrderHistory").e("item", abstractC1514g0Y.e("PhotoOrderItem").a("photoCategoryEnumValue", String.class, enumC1586p9).a("quantity", cls, enumC1586p9).c("orderPhotoIds", abstractC1502e0G40)).e("billingAddress", abstractC1514g0Y.e("PhotoHistoryBillingAddress").a("lastName", String.class, enumC1586p9).a("firstName", String.class, enumC1586p9).a("kana", String.class, enumC1586p9).a("postalCode", String.class, enumC1586p9).a("state", String.class, enumC1586p9).a("city", String.class, enumC1586p9).a("addressLine", String.class, enumC1586p9).a("phoneNumber", String.class, enumC1586p9).a("emailAddress", String.class, enumC1586p9)).e("shippingAddress", abstractC1514g0Y.e("PhotoHistoryShippingAddress").a("lastName", String.class, new EnumC1586p[0]).a("firstName", String.class, new EnumC1586p[0]).a("kana", String.class, new EnumC1586p[0]).a("postalCode", String.class, new EnumC1586p[0]).a("state", String.class, new EnumC1586p[0]).a("city", String.class, new EnumC1586p[0]).a("addressLine", String.class, new EnumC1586p[0]).a("phoneNumber", String.class, new EnumC1586p[0])).a("orderNumber", String.class, new EnumC1586p[0]).a("orderDateTime", Date.class, new EnumC1586p[0]).a("photoPaymentMethodEnumValue", String.class, new EnumC1586p[0]).a("paymentFee", cls, new EnumC1586p[0]).u("paymentFee", true).a("shippingFee", cls, new EnumC1586p[0]).u("shippingFee", true).a("subTotal", cls, new EnumC1586p[0]).u("subTotal", true).a("totalAmount", cls, new EnumC1586p[0]).u("totalAmount", true).a("deliveryTimeBandName", String.class, new EnumC1586p[0]).a("creditCardNumber", String.class, new EnumC1586p[0]).a("reorderEnabled", cls4, new EnumC1586p[0]).u("reorderEnabled", true).a("numberOfCd", cls, new EnumC1586p[0]).u("numberOfCd", true).a("downloadExpiration", cls4, new EnumC1586p[0]).u("downloadExpiration", true));
            abstractC1514g0Y.e("PhotoRideConfirmResponse").a("resultCode", String.class, enumC1586p9).a("uploaded", cls4, new EnumC1586p[0]).u("uploaded", true).a(str25, String.class, new EnumC1586p[0]).a("width", cls, new EnumC1586p[0]).u("width", true).a("height", cls, new EnumC1586p[0]).u("height", true).a(str114, String.class, new EnumC1586p[0]).a("ridePhotoNumber", String.class, new EnumC1586p[0]);
            abstractC1514g0Y.e("PhotoRideDecideResponse").e("photo", abstractC1502e0A98).e("facility", abstractC1502e0A99);
            AbstractC1502e0 abstractC1502e0G56 = abstractC1514g0Y.g("Address");
            if (abstractC1502e0G56 != null) {
                i13 = 0;
                abstractC1502e0G56.a("stateProvinceName", String.class, new EnumC1586p[0]);
            } else {
                i13 = 0;
            }
            str23 = str115;
            AbstractC1502e0 abstractC1502e0G57 = abstractC1514g0Y.g(str23);
            if (abstractC1502e0G57 == null || (abstractC1502e0R36 = abstractC1502e0G57.r("condition")) == null || (abstractC1502e0E17 = abstractC1502e0R36.e("condition", abstractC1502e2)) == null) {
                str107 = "photoMapFlg";
            } else {
                str107 = "photoMapFlg";
                AbstractC1502e0 abstractC1502e0A101 = abstractC1502e0E17.a(str107, cls4, new EnumC1586p[i13]);
                if (abstractC1502e0A101 != null) {
                    abstractC1502e0A101.u(str107, true);
                }
            }
            str15 = "Entertainment";
            AbstractC1502e0 abstractC1502e0G58 = abstractC1514g0Y.g(str15);
            if (abstractC1502e0G58 != null && (abstractC1502e0A73 = abstractC1502e0G58.a(str107, cls4, new EnumC1586p[0])) != null) {
                abstractC1502e0A73.u(str107, true);
            }
            str22 = r14;
            AbstractC1502e0 abstractC1502e0G59 = abstractC1514g0Y.g(str22);
            if (abstractC1502e0G59 != null && (abstractC1502e0R35 = abstractC1502e0G59.r("condition")) != null && (abstractC1502e0E16 = abstractC1502e0R35.e("condition", abstractC1502e1)) != null && (abstractC1502e0A72 = abstractC1502e0E16.a(str107, cls4, new EnumC1586p[0])) != null) {
                abstractC1502e0A72.u(str107, true);
            }
            str27 = "HotelSpot";
            AbstractC1502e0 abstractC1502e0G60 = abstractC1514g0Y.g(str27);
            if (abstractC1502e0G60 != null && (abstractC1502e0A71 = abstractC1502e0G60.a(str107, cls4, new EnumC1586p[0])) != null) {
                abstractC1502e0A71.u(str107, true);
            }
            abstractC1514g0Y.e("PhotoBillingAddress").a("lastName", String.class, enumC1586p9).a("firstName", String.class, enumC1586p9).a("kana", String.class, enumC1586p9).a("postalCode", String.class, enumC1586p9).a("state", String.class, enumC1586p9).a("city", String.class, enumC1586p9).a("addressLine", String.class, enumC1586p9).a("phoneNumber", String.class, enumC1586p9).a("emailAddress", String.class, enumC1586p9);
            abstractC1514g0Y.e("PhotoCardParam").a("httpAccept", String.class, enumC1586p9).a("httpUserAgent", String.class, enumC1586p9);
            abstractC1514g0Y.e("PhotoCustomerProfile").a("swid", String.class, enumC1586p9).a("userName", String.class, enumC1586p9).a("dateOfBirth", Date.class, enumC1586p9).a("photoGenderEnumValue", String.class, enumC1586p9);
            abstractC1514g0Y.e("PhotoShippingAddress").a("lastName", String.class, enumC1586p9).a("firstName", String.class, enumC1586p9).a("kana", String.class, enumC1586p9).a("postalCode", String.class, enumC1586p9).a("state", String.class, enumC1586p9).a("city", String.class, enumC1586p9).a("addressLine", String.class, enumC1586p9).a("phoneNumber", String.class, enumC1586p9);
            str11 = "Restaurant";
            AbstractC1502e0 abstractC1502e0G61 = abstractC1514g0Y.g(str11);
            cls3 = Date.class;
            if (abstractC1502e0G61 != null && (abstractC1502e0A70 = abstractC1502e0G61.a(str107, cls4, new EnumC1586p[0])) != null) {
                abstractC1502e0A70.u(str107, true);
            }
            str13 = "ServiceSpot";
            AbstractC1502e0 abstractC1502e0G62 = abstractC1514g0Y.g(str13);
            str19 = str114;
            if (abstractC1502e0G62 != null && (abstractC1502e0A69 = abstractC1502e0G62.a(str107, cls4, new EnumC1586p[0])) != null) {
                abstractC1502e0A69.u(str107, true);
            }
            str14 = "Shop";
            AbstractC1502e0 abstractC1502e0G63 = abstractC1514g0Y.g(str14);
            if (abstractC1502e0G63 == null || (abstractC1502e0R34 = abstractC1502e0G63.r("condition")) == null || (abstractC1502e0E15 = abstractC1502e0R34.e("condition", abstractC1502e0)) == null) {
                str21 = "condition";
            } else {
                str21 = "condition";
                AbstractC1502e0 abstractC1502e0A102 = abstractC1502e0E15.a(str107, cls4, new EnumC1586p[0]);
                if (abstractC1502e0A102 != null) {
                    abstractC1502e0A102.u(str107, true);
                }
            }
            AbstractC1502e0 abstractC1502e0G64 = abstractC1514g0Y.g("Station");
            if (abstractC1502e0G64 != null && (abstractC1502e0A68 = abstractC1502e0G64.a(str107, cls4, new EnumC1586p[0])) != null) {
                abstractC1502e0A68.u(str107, true);
            }
            j3++;
        } else {
            cls3 = Date.class;
            str11 = "Restaurant";
            cls4 = cls20;
            str12 = r7;
            str13 = "ServiceSpot";
            str14 = "Shop";
            str15 = r5;
            str16 = str109;
            str17 = r9;
            cls5 = cls2;
            str18 = r5;
            str19 = str5;
            str20 = str3;
            str21 = "condition";
            str22 = r14;
            str23 = str110;
            str24 = "SnapPhoto";
            str25 = str7;
            str26 = r15;
            str27 = "HotelSpot";
        }
        if (j3 == 15) {
            AbstractC1502e0 abstractC1502e0G65 = abstractC1514g0Y.g("ShowLotteryHistoryV2");
            if (abstractC1502e0G65 != null) {
                abstractC1502e0G65.a(str25, String.class, new EnumC1586p[0]);
            }
            AbstractC1502e0 abstractC1502e0G66 = abstractC1514g0Y.g("LotteryHistoryTicketInfo");
            if (abstractC1502e0G66 != null && (abstractC1502e0A65 = abstractC1502e0G66.a("ticketName", String.class, new EnumC1586p[0])) != null && (abstractC1502e0A66 = abstractC1502e0A65.a("ticketAgeTypeValue", String.class, new EnumC1586p[0])) != null && (abstractC1502e0A67 = abstractC1502e0A66.a("ageDivName", String.class, new EnumC1586p[0])) != null) {
                abstractC1502e0A67.a("nickname", String.class, new EnumC1586p[0]);
            }
            AbstractC1502e0 abstractC1502e0G67 = abstractC1514g0Y.g("PhotoMasterResponse");
            str28 = r4;
            if (abstractC1502e0G67 != null) {
                abstractC1502e0G67.r(str28);
            }
            AbstractC1502e0 abstractC1502e0G68 = abstractC1514g0Y.g("LotteryHistoryTicketInfo");
            if (abstractC1502e0G68 != null) {
                abstractC1502e0G68.u("qrCode", true);
            }
            AbstractC1502e0 abstractC1502e0G69 = abstractC1514g0Y.g("RestaurantProduct");
            if (abstractC1502e0G69 != null) {
                i12 = 0;
                abstractC1502e0G69.a("displayFlavor", cls4, new EnumC1586p[0]);
            } else {
                i12 = 0;
            }
            AbstractC1502e0 abstractC1502e0G70 = abstractC1514g0Y.g("TicketInfoV3");
            if (abstractC1502e0G70 != null) {
                abstractC1502e0G70.a("availableAllNight", cls4, new EnumC1586p[i12]);
            }
            j3++;
        } else {
            str25 = str25;
            str28 = r4;
        }
        if (j3 == 16) {
            AbstractC1502e0 abstractC1502e0G71 = abstractC1514g0Y.g("FastPassNonStandardEntitlement");
            if (abstractC1502e0G71 != null) {
                abstractC1502e0G71.a("originalFacilityCode", String.class, new EnumC1586p[0]);
            }
            j3++;
        }
        if (j3 == 17) {
            AbstractC1502e0 abstractC1502e0G72 = abstractC1514g0Y.g("PhotoBillingAddress");
            if (abstractC1502e0G72 != null && (abstractC1502e0U15 = abstractC1502e0G72.u("kana", true)) != null && (abstractC1502e0U16 = abstractC1502e0U15.u("postalCode", true)) != null && (abstractC1502e0U17 = abstractC1502e0U16.u("state", true)) != null && (abstractC1502e0U18 = abstractC1502e0U17.u("city", true)) != null && (abstractC1502e0U19 = abstractC1502e0U18.u("addressLine", true)) != null) {
                abstractC1502e0U19.u("phoneNumber", true);
            }
            AbstractC1502e0 abstractC1502e0G73 = abstractC1514g0Y.g("PhotoHistoryBillingAddress");
            if (abstractC1502e0G73 != null && (abstractC1502e0U10 = abstractC1502e0G73.u("kana", true)) != null && (abstractC1502e0U11 = abstractC1502e0U10.u("postalCode", true)) != null && (abstractC1502e0U12 = abstractC1502e0U11.u("state", true)) != null && (abstractC1502e0U13 = abstractC1502e0U12.u("city", true)) != null && (abstractC1502e0U14 = abstractC1502e0U13.u("addressLine", true)) != null) {
                abstractC1502e0U14.u("phoneNumber", true);
            }
            j3++;
        }
        if (j3 == 18) {
            abstractC1514g0Y.s("FacilitiesResponse");
            abstractC1514g0Y.s("FacilityConditionResponse");
            abstractC1514g0Y.s("GetTicketInfoResponse");
            abstractC1514g0Y.s("TicketInfoV2");
            abstractC1514g0Y.s("TicketVisitStatusResponse");
            abstractC1514g0Y.s("ShowLotteryHistory");
            j3++;
        }
        if (j3 == 19) {
            abstractC1514g0Y.s("SmartCheckinKeyResponse");
            abstractC1514g0Y.s("SmartCheckinDeviceResponse");
            abstractC1514g0Y.s("SmartCheckinKeyStatusResponse");
            abstractC1514g0Y.s("SmartCheckinResponse");
            abstractC1514g0Y.s("SmartCheckinHotelMap");
            abstractC1514g0Y.s("HotelMapCoordinate");
            AbstractC1502e0 abstractC1502e0G74 = abstractC1514g0Y.g("SmartKeyRealmObject");
            if (abstractC1502e0G74 != null) {
                EnumC1586p enumC1586p10 = EnumC1586p.REQUIRED;
                str12 = str12;
                AbstractC1502e0 abstractC1502e0A103 = abstractC1502e0G74.a(str12, String.class, enumC1586p10);
                if (abstractC1502e0A103 != null && (abstractC1502e0A64 = abstractC1502e0A103.a("hotelCodeValue", String.class, enumC1586p10)) != null && (abstractC1502e0W3 = abstractC1502e0A64.w(new AbstractC1502e0.c() { // from class: k8.a
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.G0(dynamicRealmObject);
                    }
                })) != null && (abstractC1502e0S2 = abstractC1502e0W3.s()) != null) {
                    abstractC1502e0S2.b(str12);
                }
            } else {
                str12 = str12;
            }
            AbstractC1502e0 abstractC1502e0G75 = abstractC1514g0Y.g("HotelReservation");
            if (abstractC1502e0G75 != null) {
                abstractC1502e0G75.a("hotelCodeValue", String.class, new EnumC1586p[0]);
            }
            j3++;
        }
        if (j3 == 20) {
            if (abstractC1514g0Y.d("StampRallyStampPositionInfo")) {
                abstractC1514g0Y.s("StampRallyStampPositionInfo");
            }
            AbstractC1502e0 abstractC1502e0G76 = abstractC1514g0Y.g("LastModifiedRealmObject");
            if (abstractC1502e0G76 != null) {
                abstractC1502e0G76.a("language", String.class, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0G77 = abstractC1514g0Y.g(str23);
            if (abstractC1502e0G77 != null) {
                abstractC1502e0G77.a("analyticsName", String.class, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0G78 = abstractC1514g0Y.g("BbqReservation");
            if (abstractC1502e0G78 != null) {
                abstractC1502e0G78.a("analyticsName", String.class, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0G79 = abstractC1514g0Y.g(str15);
            if (abstractC1502e0G79 != null) {
                abstractC1502e0G79.a("analyticsName", String.class, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0G80 = abstractC1514g0Y.g("FacilityFilter");
            if (abstractC1502e0G80 != null) {
                abstractC1502e0G80.a("analyticsName", String.class, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0G81 = abstractC1514g0Y.g("FacilityFilterGroup");
            if (abstractC1502e0G81 != null) {
                abstractC1502e0G81.a("analyticsName", String.class, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0G82 = abstractC1514g0Y.g(str22);
            if (abstractC1502e0G82 != null) {
                abstractC1502e0G82.a("analyticsName", String.class, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0G83 = abstractC1514g0Y.g("GreetingReservation");
            if (abstractC1502e0G83 != null) {
                abstractC1502e0G83.a("analyticsName", String.class, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0G84 = abstractC1514g0Y.g("GuideTourReservation");
            if (abstractC1502e0G84 != null) {
                abstractC1502e0G84.a("analyticsName", String.class, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0G85 = abstractC1514g0Y.g("HotelReservation");
            if (abstractC1502e0G85 != null) {
                abstractC1502e0G85.a("analyticsName", String.class, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0G86 = abstractC1514g0Y.g("ProgramReservation");
            if (abstractC1502e0G86 != null) {
                abstractC1502e0G86.a("analyticsName", String.class, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0G87 = abstractC1514g0Y.g(str11);
            if (abstractC1502e0G87 != null) {
                abstractC1502e0G87.a("analyticsName", String.class, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0G88 = abstractC1514g0Y.g("RestaurantReservation");
            if (abstractC1502e0G88 != null) {
                abstractC1502e0G88.a("analyticsName", String.class, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0G89 = abstractC1514g0Y.g(str13);
            if (abstractC1502e0G89 != null) {
                abstractC1502e0G89.a("analyticsName", String.class, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0G90 = abstractC1514g0Y.g(str14);
            if (abstractC1502e0G90 != null) {
                abstractC1502e0G90.a("analyticsName", String.class, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0G91 = abstractC1514g0Y.g("ShowReservation");
            if (abstractC1502e0G91 != null) {
                abstractC1502e0G91.a("analyticsName", String.class, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0G92 = abstractC1514g0Y.g("ShowRestaurantReservation");
            if (abstractC1502e0G92 != null) {
                abstractC1502e0G92.a("analyticsName", String.class, EnumC1586p.REQUIRED);
            }
            str29 = str24;
            AbstractC1502e0 abstractC1502e0G93 = abstractC1514g0Y.g(str29);
            if (abstractC1502e0G93 != null) {
                abstractC1502e0G93.a("analyticsName", String.class, EnumC1586p.REQUIRED);
            }
            j3++;
        } else {
            str29 = str24;
        }
        if (j3 == 21) {
            AbstractC1502e0 abstractC1502e0G94 = abstractC1514g0Y.g(str15);
            if (abstractC1502e0G94 != null) {
                abstractC1502e0G94.r("fromFacilityApi");
            }
            AbstractC1502e0 abstractC1502e0G95 = abstractC1514g0Y.g(str22);
            if (abstractC1502e0G95 != null) {
                abstractC1502e0G95.r("fromFacilityApi");
            }
            AbstractC1502e0 abstractC1502e0G96 = abstractC1514g0Y.g(str11);
            if (abstractC1502e0G96 != null) {
                abstractC1502e0G96.r("fromFacilityApi");
            }
            AbstractC1502e0 abstractC1502e0G97 = abstractC1514g0Y.g(str13);
            if (abstractC1502e0G97 != null) {
                abstractC1502e0G97.r("fromFacilityApi");
            }
            AbstractC1502e0 abstractC1502e0G98 = abstractC1514g0Y.g(str14);
            if (abstractC1502e0G98 != null) {
                abstractC1502e0G98.r("fromFacilityApi");
            }
            j3++;
        }
        if (j3 == 22) {
            str30 = str9;
            AbstractC1502e0 abstractC1502e0G99 = abstractC1514g0Y.g(str30);
            str31 = str20;
            kotlin.jvm.internal.t.d(abstractC1502e0G99, str31);
            AbstractC1502e0 abstractC1502e0U29 = abstractC1514g0Y.u("ShowLotteriesResponse", "EntryRequestOfferPreparationResponse");
            if (abstractC1502e0U29 != null) {
                abstractC1502e0U29.t("showLotteryGroupId", "offerId");
            }
            AbstractC1502e0 abstractC1502e0U30 = abstractC1514g0Y.u("ShowInfoMaster", "EntryRequestFacilityMaster");
            AbstractC1502e0 abstractC1502e0T13 = (abstractC1502e0U30 == null || (abstractC1502e0R33 = abstractC1502e0U30.r("lotteryVenueFacilityId")) == null) ? null : abstractC1502e0R33.t("lotteryVenue", "entryRequestVenue");
            abstractC1514g0Y.u("LotteryOption", "EntryRequestOfferOption");
            AbstractC1502e0 abstractC1502e0U31 = abstractC1514g0Y.u("ShowStatus", "EntryRequestTicketStatusInfo");
            if (abstractC1502e0U31 != null) {
                abstractC1502e0U31.t("lotteryTicketStatusEnumValue", "entryRequestTicketStatusValue");
            }
            AbstractC1502e0 abstractC1502e0U32 = abstractC1514g0Y.u("ShowLotteryHistoryV2", "EntryRequestOfferHistoryV2");
            AbstractC1502e0 abstractC1502e0C16 = (abstractC1502e0U32 == null || (abstractC1502e0T7 = abstractC1502e0U32.t("lotteryStageId", "stageId")) == null || (abstractC1502e0T8 = abstractC1502e0T7.t("lotteryStageNumber", "stageNumber")) == null || (abstractC1502e0T9 = abstractC1502e0T8.t("lotteryAreaId", "areaId")) == null || (abstractC1502e0T10 = abstractC1502e0T9.t("showLotteryGroupId", "offerId")) == null || (abstractC1502e0T11 = abstractC1502e0T10.t("lotteryResult", "result")) == null || (abstractC1502e0R32 = abstractC1502e0T11.r("showInfo")) == null || (abstractC1502e0E14 = abstractC1502e0R32.e("entryRequestFacility", abstractC1502e0T13)) == null || (abstractC1502e0A62 = abstractC1502e0E14.a("ticketUseSeatAmount", cls, new EnumC1586p[0])) == null || (abstractC1502e0U8 = abstractC1502e0A62.u("ticketUseSeatAmount", true)) == null || (abstractC1502e0A63 = abstractC1502e0U8.a("additionalSeatAmount", cls, new EnumC1586p[0])) == null || (abstractC1502e0U9 = abstractC1502e0A63.u("additionalSeatAmount", true)) == null) ? null : abstractC1502e0U9.c("entitlementIds", abstractC1502e0G99);
            AbstractC1502e0 abstractC1502e0U33 = abstractC1514g0Y.u("ShowLotteriesRequestResponse", "EntryRequestOfferResponseV2");
            if (abstractC1502e0U33 != null && (abstractC1502e0T6 = abstractC1502e0U33.t("lotteryResult", "result")) != null && (abstractC1502e0A60 = abstractC1502e0T6.a("ticketUseSeatAmount", cls, new EnumC1586p[0])) != null && (abstractC1502e0U7 = abstractC1502e0A60.u("ticketUseSeatAmount", true)) != null && (abstractC1502e0A61 = abstractC1502e0U7.a("additionalSeatAmount", cls, new EnumC1586p[0])) != null) {
                abstractC1502e0A61.u("additionalSeatAmount", true);
            }
            AbstractC1502e0 abstractC1502e0U34 = abstractC1514g0Y.u("ShowLotteryHistoriesResponseV2", "GetEntryRequestOfferHistoriesResponseV2");
            if (abstractC1502e0U34 != null && (abstractC1502e0R31 = abstractC1502e0U34.r("histories")) != null) {
                abstractC1502e0R31.c("histories", abstractC1502e0C16);
            }
            AbstractC1502e0 abstractC1502e0G100 = abstractC1514g0Y.g(str15);
            if (abstractC1502e0G100 != null) {
                abstractC1502e0G100.t("lottery", "entryRequest");
            }
            AbstractC1502e0 abstractC1502e0G101 = abstractC1514g0Y.g("EntertainmentOperating");
            if (abstractC1502e0G101 != null) {
                abstractC1502e0G101.t("hasLottery", "entryRequest");
            }
            AbstractC1502e0 abstractC1502e0G102 = abstractC1514g0Y.g("EntertainmentSchedule");
            if (abstractC1502e0G102 != null) {
                abstractC1502e0G102.t("lotteryStatusEnumValue", "entryRequestStatusValue");
            }
            abstractC1514g0Y.u("ShowAreaInfo", "EntryRequestAreaInfo");
            AbstractC1502e0 abstractC1502e0U35 = abstractC1514g0Y.u("ShowSeatTypeInfo", "EntryRequestSeatTypeInfo");
            if (abstractC1502e0U35 != null) {
                abstractC1502e0U35.t("lotteryOptions", "offerOptions");
            }
            AbstractC1502e0 abstractC1502e0U36 = abstractC1514g0Y.u("ShowStageResponse", "EntryRequestFacilityStage");
            if (abstractC1502e0U36 != null && (abstractC1502e0T4 = abstractC1502e0U36.t("lotteryStartAt", "offerStartAt")) != null && (abstractC1502e0T5 = abstractC1502e0T4.t("lotteryEndAt", "offerEndAt")) != null) {
                abstractC1502e0T5.t("lotteryEnabled", "offerEnabled");
            }
            abstractC1514g0Y.u("LotteryHistoryTicketInfo", "EntryRequestOfferHistoryTicketInfo");
            AbstractC1502e0 abstractC1502e0U37 = abstractC1514g0Y.u("ShowInfo", "EntryRequestFacilityV2");
            if (abstractC1502e0U37 == null || (abstractC1502e0T3 = abstractC1502e0U37.t("lotteryVenue", "entryRequestVenue")) == null || (abstractC1502e0R30 = abstractC1502e0T3.r("lotteryVenueFacilityId")) == null) {
                cls6 = cls5;
            } else {
                EnumC1586p enumC1586p11 = EnumC1586p.REQUIRED;
                cls6 = cls5;
                AbstractC1502e0 abstractC1502e0A104 = abstractC1502e0R30.a("weight", cls6, enumC1586p11);
                if (abstractC1502e0A104 != null) {
                    abstractC1502e0A104.a("hasEntryRequested", cls4, enumC1586p11);
                }
            }
            j3++;
        } else {
            str14 = str14;
            str13 = str13;
            cls6 = cls5;
            str30 = str9;
            str31 = str20;
        }
        if (j3 == 23) {
            AbstractC1502e0 abstractC1502e0G103 = abstractC1514g0Y.g("EntryRequestFacility");
            if (abstractC1502e0G103 != null) {
                abstractC1502e0G103.a("weight", cls6, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0G104 = abstractC1514g0Y.g("EntryRequestFacilityMaster");
            if (abstractC1502e0G104 != null) {
                abstractC1502e0G104.a("weight", cls6, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0G105 = abstractC1514g0Y.g(str30);
            kotlin.jvm.internal.t.d(abstractC1502e0G105, str31);
            AbstractC1502e0 abstractC1502e0C17 = abstractC1514g0Y.e("EntryRequestOfferFastPass").c("entitlementIdList", abstractC1502e0G105);
            AbstractC1502e0 abstractC1502e0G106 = abstractC1514g0Y.g("EntryRequestOfferResponseV2");
            if (abstractC1502e0G106 != null) {
                abstractC1502e0G106.e("fastPass", abstractC1502e0C17);
            }
            if (abstractC1514g0Y.d("EntryReqeustOfferPreparationResponse")) {
                abstractC1514g0Y.u("EntryReqeustOfferPreparationResponse", "EntryRequestOfferPreparationResponse");
            }
            AbstractC1502e0 abstractC1502e0G107 = abstractC1514g0Y.g(str23);
            if (abstractC1502e0G107 != null) {
                EnumC1586p enumC1586p12 = EnumC1586p.REQUIRED;
                AbstractC1502e0 abstractC1502e0A105 = abstractC1502e0G107.a("fastPass", cls4, enumC1586p12);
                if (abstractC1502e0A105 == null || (abstractC1502e0A58 = abstractC1502e0A105.a("entryRequest", cls4, enumC1586p12)) == null || (abstractC1502e0A59 = abstractC1502e0A58.a("dummyFacility", cls4, enumC1586p12)) == null) {
                    str32 = r3;
                } else {
                    str32 = "newlyOpen";
                    abstractC1502e0A59.v(str32, false);
                }
            } else {
                str32 = r3;
            }
            AbstractC1502e0 abstractC1502e0G108 = abstractC1514g0Y.g(str15);
            if (abstractC1502e0G108 != null) {
                EnumC1586p enumC1586p13 = EnumC1586p.REQUIRED;
                AbstractC1502e0 abstractC1502e0A106 = abstractC1502e0G108.a("fastPass", cls4, enumC1586p13);
                if (abstractC1502e0A106 != null) {
                    cls7 = cls6;
                    AbstractC1502e0 abstractC1502e0A107 = abstractC1502e0A106.a("tmp_entryRequest", cls4, enumC1586p13);
                    if (abstractC1502e0A107 != null && (abstractC1502e0W2 = abstractC1502e0A107.w(new AbstractC1502e0.c() { // from class: k8.c
                        @Override // io.realm.AbstractC1502e0.c
                        public final void a(DynamicRealmObject dynamicRealmObject) {
                            E0.H0(dynamicRealmObject);
                        }
                    })) != null && (abstractC1502e0R29 = abstractC1502e0W2.r("entryRequest")) != null && (abstractC1502e0T2 = abstractC1502e0R29.t("tmp_entryRequest", "entryRequest")) != null && (abstractC1502e0A57 = abstractC1502e0T2.a("dummyFacility", cls4, enumC1586p13)) != null) {
                        abstractC1502e0A57.v(str32, false);
                    }
                } else {
                    cls7 = cls6;
                }
            } else {
                cls7 = cls6;
            }
            AbstractC1502e0 abstractC1502e0G109 = abstractC1514g0Y.g(str22);
            if (abstractC1502e0G109 != null) {
                EnumC1586p enumC1586p14 = EnumC1586p.REQUIRED;
                AbstractC1502e0 abstractC1502e0A108 = abstractC1502e0G109.a("fastPass", cls4, enumC1586p14);
                if (abstractC1502e0A108 != null && (abstractC1502e0A55 = abstractC1502e0A108.a("entryRequest", cls4, enumC1586p14)) != null && (abstractC1502e0A56 = abstractC1502e0A55.a("dummyFacility", cls4, enumC1586p14)) != null) {
                    abstractC1502e0A56.v(str32, false);
                }
            }
            AbstractC1502e0 abstractC1502e0G110 = abstractC1514g0Y.g(str27);
            if (abstractC1502e0G110 != null) {
                EnumC1586p enumC1586p15 = EnumC1586p.REQUIRED;
                AbstractC1502e0 abstractC1502e0A109 = abstractC1502e0G110.a("fastPass", cls4, enumC1586p15);
                if (abstractC1502e0A109 != null && (abstractC1502e0A53 = abstractC1502e0A109.a("entryRequest", cls4, enumC1586p15)) != null && (abstractC1502e0A54 = abstractC1502e0A53.a("dummyFacility", cls4, enumC1586p15)) != null) {
                    abstractC1502e0A54.v(str32, false);
                }
            }
            AbstractC1502e0 abstractC1502e0G111 = abstractC1514g0Y.g(str11);
            if (abstractC1502e0G111 != null) {
                EnumC1586p enumC1586p16 = EnumC1586p.REQUIRED;
                AbstractC1502e0 abstractC1502e0A110 = abstractC1502e0G111.a("fastPass", cls4, enumC1586p16);
                if (abstractC1502e0A110 != null && (abstractC1502e0A51 = abstractC1502e0A110.a("entryRequest", cls4, enumC1586p16)) != null && (abstractC1502e0A52 = abstractC1502e0A51.a("dummyFacility", cls4, enumC1586p16)) != null) {
                    abstractC1502e0A52.v(str32, false);
                }
            }
            str36 = str13;
            AbstractC1502e0 abstractC1502e0G112 = abstractC1514g0Y.g(str36);
            if (abstractC1502e0G112 != null) {
                EnumC1586p enumC1586p17 = EnumC1586p.REQUIRED;
                AbstractC1502e0 abstractC1502e0A111 = abstractC1502e0G112.a("fastPass", cls4, enumC1586p17);
                if (abstractC1502e0A111 == null || (abstractC1502e0A50 = abstractC1502e0A111.a("entryRequest", cls4, enumC1586p17)) == null) {
                    str33 = str31;
                } else {
                    str33 = str31;
                    AbstractC1502e0 abstractC1502e0A112 = abstractC1502e0A50.a("dummyFacility", cls4, enumC1586p17);
                    if (abstractC1502e0A112 != null) {
                        abstractC1502e0A112.v(str32, false);
                    }
                }
            } else {
                str33 = str31;
            }
            str35 = str14;
            AbstractC1502e0 abstractC1502e0G113 = abstractC1514g0Y.g(str35);
            if (abstractC1502e0G113 != null) {
                EnumC1586p enumC1586p18 = EnumC1586p.REQUIRED;
                AbstractC1502e0 abstractC1502e0A113 = abstractC1502e0G113.a("fastPass", cls4, enumC1586p18);
                if (abstractC1502e0A113 == null || (abstractC1502e0A49 = abstractC1502e0A113.a("entryRequest", cls4, enumC1586p18)) == null) {
                    cls8 = cls;
                } else {
                    cls8 = cls;
                    AbstractC1502e0 abstractC1502e0A114 = abstractC1502e0A49.a("dummyFacility", cls4, enumC1586p18);
                    if (abstractC1502e0A114 != null) {
                        abstractC1502e0A114.v(str32, false);
                    }
                }
            } else {
                cls8 = cls;
            }
            str37 = str29;
            AbstractC1502e0 abstractC1502e0G114 = abstractC1514g0Y.g(str37);
            if (abstractC1502e0G114 != null) {
                EnumC1586p enumC1586p19 = EnumC1586p.REQUIRED;
                AbstractC1502e0 abstractC1502e0A115 = abstractC1502e0G114.a("fastPass", cls4, enumC1586p19);
                if (abstractC1502e0A115 == null || (abstractC1502e0A48 = abstractC1502e0A115.a("entryRequest", cls4, enumC1586p19)) == null) {
                    str34 = str30;
                } else {
                    str34 = str30;
                    AbstractC1502e0 abstractC1502e0A116 = abstractC1502e0A48.a("dummyFacility", cls4, enumC1586p19);
                    if (abstractC1502e0A116 != null) {
                        abstractC1502e0A116.v(str32, false);
                    }
                }
            } else {
                str34 = str30;
            }
            AbstractC1502e0 abstractC1502e0G115 = abstractC1514g0Y.g("Station");
            if (abstractC1502e0G115 != null) {
                EnumC1586p enumC1586p20 = EnumC1586p.REQUIRED;
                AbstractC1502e0 abstractC1502e0A117 = abstractC1502e0G115.a("fastPass", cls4, enumC1586p20);
                if (abstractC1502e0A117 != null && (abstractC1502e0A46 = abstractC1502e0A117.a("entryRequest", cls4, enumC1586p20)) != null && (abstractC1502e0A47 = abstractC1502e0A46.a("dummyFacility", cls4, enumC1586p20)) != null) {
                    abstractC1502e0A47.v(str32, false);
                }
            }
            AbstractC1502e0 abstractC1502e0G116 = abstractC1514g0Y.g("ParkOperationCalendar");
            if (abstractC1502e0G116 != null) {
                abstractC1502e0G116.a("undecided", cls4, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0G117 = abstractC1514g0Y.g("FastPassNonStandard");
            if (abstractC1502e0G117 != null) {
                abstractC1502e0G117.r("unavailableFacilityCodeList");
            }
            AbstractC1502e0 abstractC1502e0G118 = abstractC1514g0Y.g("LastModifiedRealmObject");
            if (abstractC1502e0G118 != null) {
                abstractC1502e0G118.w(new AbstractC1502e0.c() { // from class: k8.o
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.b1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G119 = abstractC1514g0Y.g(str23);
            if (abstractC1502e0G119 != null) {
                abstractC1502e0G119.w(new AbstractC1502e0.c() { // from class: k8.A
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.m1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G120 = abstractC1514g0Y.g(str15);
            if (abstractC1502e0G120 != null) {
                abstractC1502e0G120.w(new AbstractC1502e0.c() { // from class: k8.M
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.u1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G121 = abstractC1514g0Y.g(str22);
            if (abstractC1502e0G121 != null) {
                abstractC1502e0G121.w(new AbstractC1502e0.c() { // from class: k8.Z
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.B1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G122 = abstractC1514g0Y.g(str35);
            if (abstractC1502e0G122 != null) {
                abstractC1502e0G122.w(new AbstractC1502e0.c() { // from class: k8.l0
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.J1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G123 = abstractC1514g0Y.g(str11);
            if (abstractC1502e0G123 != null) {
                abstractC1502e0G123.w(new AbstractC1502e0.c() { // from class: k8.x0
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.L1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G124 = abstractC1514g0Y.g(str36);
            if (abstractC1502e0G124 != null) {
                abstractC1502e0G124.w(new AbstractC1502e0.c() { // from class: k8.z0
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.N1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G125 = abstractC1514g0Y.g(str27);
            if (abstractC1502e0G125 != null) {
                abstractC1502e0G125.w(new AbstractC1502e0.c() { // from class: k8.B0
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.Y1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G126 = abstractC1514g0Y.g("Station");
            if (abstractC1502e0G126 != null) {
                abstractC1502e0G126.w(new AbstractC1502e0.c() { // from class: k8.l
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.I0(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G127 = abstractC1514g0Y.g(str37);
            if (abstractC1502e0G127 != null) {
                abstractC1502e0G127.w(new AbstractC1502e0.c() { // from class: k8.w
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.S0(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G128 = abstractC1514g0Y.g("FacilitiesResponseV2");
            if (abstractC1502e0G128 != null) {
                abstractC1502e0G128.w(new AbstractC1502e0.c() { // from class: k8.H
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.T0(dynamicRealmObject);
                    }
                });
            }
            j3++;
        } else {
            str32 = r3;
            str33 = str31;
            cls7 = cls6;
            str34 = str30;
            str35 = str14;
            str36 = str13;
            str37 = str29;
            cls8 = cls;
        }
        if (j3 == 24) {
            AbstractC1502e0 abstractC1502e0G129 = abstractC1514g0Y.g("FastPassBookOfferResponse");
            if (abstractC1502e0G129 == null || (setJ2 = abstractC1502e0G129.j()) == null) {
                str38 = "fastPass";
            } else {
                str38 = "fastPass";
                if (setJ2.contains("coupons")) {
                    abstractC1502e0G129.r("coupons");
                }
            }
            AbstractC1502e0 abstractC1502e0G130 = abstractC1514g0Y.g("FastPassEntitlementResponse");
            if (abstractC1502e0G130 != null && (setJ = abstractC1502e0G130.j()) != null && setJ.contains("coupons")) {
                abstractC1502e0G130.r("coupons");
            }
            if (abstractC1514g0Y.d("FoodCoupon")) {
                abstractC1514g0Y.s("FoodCoupon");
            }
            j3++;
        } else {
            str38 = "fastPass";
        }
        if (j3 == 25) {
            abstractC1514g0Y.s("DecodeTicketQrcodeResponse");
            AbstractC1502e0 abstractC1502e0G131 = abstractC1514g0Y.g("TicketInfoV3");
            if (abstractC1502e0G131 != null) {
                cls9 = String.class;
                abstractC1502e0G131.a("verificationValue", cls9, EnumC1586p.REQUIRED);
            } else {
                cls9 = r1;
            }
            AbstractC1502e0 abstractC1502e0G132 = abstractC1514g0Y.g("TicketReservation");
            if (abstractC1502e0G132 != null) {
                abstractC1502e0G132.a("verificationValue", cls9, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0G133 = abstractC1514g0Y.g("UserInfoRealmObject");
            if (abstractC1502e0G133 != null) {
                abstractC1502e0G133.w(new AbstractC1502e0.c() { // from class: k8.T
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.U0(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0E29 = abstractC1514g0Y.e("PhotoGetOrderReserveResponse");
            if (abstractC1502e0E29 != null) {
                abstractC1502e0E29.a("orderUniqueId", cls9, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0G134 = abstractC1514g0Y.g("GreetingSchedule");
            if (abstractC1502e0G134 != null) {
                str39 = str19;
                abstractC1502e0G134.a(str39, cls9, new EnumC1586p[0]);
            } else {
                str39 = str19;
            }
            AbstractC1502e0 abstractC1502e0G135 = abstractC1514g0Y.g("EntertainmentSchedule");
            if (abstractC1502e0G135 != null) {
                abstractC1502e0G135.a(str39, cls9, new EnumC1586p[0]);
            }
            AbstractC1502e0 abstractC1502e0G136 = abstractC1514g0Y.g(str23);
            if (abstractC1502e0G136 == null || (abstractC1502e0R28 = abstractC1502e0G136.r(str32)) == null) {
                str106 = str108;
            } else {
                str106 = str108;
                abstractC1502e0R28.r(str106);
            }
            AbstractC1502e0 abstractC1502e0G137 = abstractC1514g0Y.g(str15);
            if (abstractC1502e0G137 != null && (abstractC1502e0R27 = abstractC1502e0G137.r(str32)) != null) {
                abstractC1502e0R27.r(str106);
            }
            AbstractC1502e0 abstractC1502e0G138 = abstractC1514g0Y.g(str22);
            if (abstractC1502e0G138 != null && (abstractC1502e0R26 = abstractC1502e0G138.r(str32)) != null) {
                abstractC1502e0R26.r(str106);
            }
            AbstractC1502e0 abstractC1502e0G139 = abstractC1514g0Y.g(str27);
            if (abstractC1502e0G139 != null && (abstractC1502e0R25 = abstractC1502e0G139.r(str32)) != null) {
                abstractC1502e0R25.r(str106);
            }
            AbstractC1502e0 abstractC1502e0G140 = abstractC1514g0Y.g(str11);
            if (abstractC1502e0G140 != null && (abstractC1502e0R24 = abstractC1502e0G140.r(str32)) != null) {
                abstractC1502e0R24.r(str106);
            }
            AbstractC1502e0 abstractC1502e0G141 = abstractC1514g0Y.g(str36);
            if (abstractC1502e0G141 != null && (abstractC1502e0R23 = abstractC1502e0G141.r(str32)) != null) {
                abstractC1502e0R23.r(str106);
            }
            AbstractC1502e0 abstractC1502e0G142 = abstractC1514g0Y.g(str35);
            if (abstractC1502e0G142 != null && (abstractC1502e0R22 = abstractC1502e0G142.r(str32)) != null) {
                abstractC1502e0R22.r(str106);
            }
            AbstractC1502e0 abstractC1502e0G143 = abstractC1514g0Y.g(str37);
            if (abstractC1502e0G143 != null && (abstractC1502e0R21 = abstractC1502e0G143.r(str32)) != null) {
                abstractC1502e0R21.r(str106);
            }
            AbstractC1502e0 abstractC1502e0G144 = abstractC1514g0Y.g("Station");
            if (abstractC1502e0G144 != null && (abstractC1502e0R20 = abstractC1502e0G144.r(str32)) != null) {
                abstractC1502e0R20.r(str106);
            }
            j3++;
        } else {
            str39 = str19;
            cls9 = r1;
        }
        if (j3 == 26) {
            if (abstractC1514g0Y.d("EntryRequestFacility") && (abstractC1502e0U6 = abstractC1514g0Y.u("EntryRequestFacility", "EntryRequestFacilityV2")) != null) {
                abstractC1502e0U6.a("hasEntryRequested", cls4, EnumC1586p.REQUIRED);
            }
            j3++;
        }
        if (j3 == 27) {
            str43 = str34;
            AbstractC1502e0 abstractC1502e0G145 = abstractC1514g0Y.g(str43);
            AbstractC1502e0 abstractC1502e0E30 = abstractC1514g0Y.e("StandbyPassCancelEntitlement");
            if (abstractC1502e0E30 != null) {
                EnumC1586p enumC1586p21 = EnumC1586p.REQUIRED;
                str41 = str37;
                str4 = str4;
                AbstractC1502e0 abstractC1502e0A118 = abstractC1502e0E30.a(str4, cls9, enumC1586p21);
                if (abstractC1502e0A118 != null) {
                    abstractC1502e0A118.a("entitlementId", cls9, enumC1586p21);
                }
                abstractC1502e0E = abstractC1514g0Y.e("StandbyPassCategory");
                if (abstractC1502e0E != null || (abstractC1502e0A45 = abstractC1502e0E.a("facilityCategoryValue", cls9, EnumC1586p.REQUIRED)) == null) {
                    str105 = str28;
                    abstractC1502e0A26 = null;
                } else {
                    str105 = str28;
                    abstractC1502e0A26 = abstractC1502e0A45.a(str105, cls9, new EnumC1586p[0]);
                }
                abstractC1502e0E2 = abstractC1514g0Y.e("StandbyPassMaster");
                if (abstractC1502e0E2 != null) {
                    abstractC1502e0C3 = abstractC1502e0E2.c("categories", abstractC1502e0A26);
                } else {
                    abstractC1502e0C3 = null;
                }
                AbstractC1502e0 abstractC1502e0E31 = abstractC1514g0Y.e("MeasureMaster");
                enumC1586p2 = EnumC1586p.REQUIRED;
                cls10 = cls8;
                abstractC1502e0A27 = abstractC1502e0E31.a("startTime", cls9, enumC1586p2).a("endTime", cls9, enumC1586p2).a("transmissionLimit", cls10, enumC1586p2);
                abstractC1502e0E3 = abstractC1514g0Y.e("ApplicationGeneralMasterResponseV2");
                if (abstractC1502e0E3 != null && (abstractC1502e0E13 = abstractC1502e0E3.e(str111, abstractC1502e0C3)) != null) {
                    abstractC1502e0E13.e("measure", abstractC1502e0A27);
                }
                abstractC1502e0E4 = abstractC1514g0Y.e("StandbyPassAvailableFacility");
                if (abstractC1502e0E4 != null || (abstractC1502e0A42 = abstractC1502e0E4.a(str39, cls9, enumC1586p2)) == null || (abstractC1502e0A43 = abstractC1502e0A42.a("available", cls4, enumC1586p2)) == null || (abstractC1502e0A44 = abstractC1502e0A43.a(str105, cls9, enumC1586p2)) == null) {
                    abstractC1502e0C4 = null;
                } else {
                    abstractC1502e0C4 = abstractC1502e0A44.c("conflicts", abstractC1502e0G145);
                }
                abstractC1502e0E5 = abstractC1514g0Y.e("StandbyPassHourlyAvailability");
                if (abstractC1502e0E5 != null) {
                    str40 = str105;
                    cls11 = cls3;
                    abstractC1502e0A41 = abstractC1502e0E5.a("hour", cls11, enumC1586p2);
                    if (abstractC1502e0A41 != null) {
                        str111 = str111;
                        abstractC1502e0A28 = abstractC1502e0A41.a("available", cls4, enumC1586p2);
                    }
                    abstractC1502e0E6 = abstractC1514g0Y.e("StandbyPassAvailableSlot");
                    if (abstractC1502e0E6 != null) {
                        str44 = str15;
                        abstractC1502e0A40 = abstractC1502e0E6.a(str45, cls11, enumC1586p2);
                        if (abstractC1502e0A40 != null) {
                            str45 = str2;
                            str42 = str6;
                            abstractC1502e0A29 = abstractC1502e0A40.a(str42, cls11, enumC1586p2);
                        }
                        abstractC1502e0E7 = abstractC1514g0Y.e("StandbyPassHourlyAndSlotsAvailabilityResponse");
                        if (abstractC1502e0E7 != null && (abstractC1502e0C5 = abstractC1502e0E7.c("availableHours", abstractC1502e0A28)) != null) {
                            abstractC1502e0C5.c("availableSlots", abstractC1502e0A29);
                        }
                        abstractC1502e0E8 = abstractC1514g0Y.e("StandbyPassOfferResponse");
                        if (abstractC1502e0E8 != null && (abstractC1502e0A34 = abstractC1502e0E8.a("hasOfferChanged", cls4, enumC1586p2)) != null && (abstractC1502e0A35 = abstractC1502e0A34.a("requestId", cls9, enumC1586p2)) != null && (abstractC1502e0A36 = abstractC1502e0A35.a(str39, cls9, enumC1586p2)) != null && (abstractC1502e0A37 = abstractC1502e0A36.a("offerId", cls9, enumC1586p2)) != null && (abstractC1502e0A38 = abstractC1502e0A37.a(str45, cls11, enumC1586p2)) != null && (abstractC1502e0A39 = abstractC1502e0A38.a(str42, cls11, enumC1586p2)) != null) {
                            abstractC1502e0A39.c("conflicts", abstractC1502e0G145);
                        }
                        abstractC1502e0G = abstractC1514g0Y.g("FastPassStandard");
                        abstractC1502e0E9 = abstractC1514g0Y.e("StandbyPassBookResponse");
                        if (abstractC1502e0E9 != null) {
                            abstractC1502e0E9.e("standard", abstractC1502e0G);
                        }
                        abstractC1502e0E10 = abstractC1514g0Y.e("StandbyPassAvailableFacilityResponse");
                        if (abstractC1502e0E10 != null) {
                            abstractC1502e0E10.c("facilities", abstractC1502e0C4);
                        }
                        abstractC1502e0E11 = abstractC1514g0Y.e("FastPassAvailableFacility");
                        if (abstractC1502e0E11 != null || (abstractC1502e0A33 = abstractC1502e0E11.a(str39, cls9, enumC1586p2)) == null) {
                            abstractC1502e0A30 = null;
                        } else {
                            abstractC1502e0A30 = abstractC1502e0A33.a("facilityCategoryValue", cls9, enumC1586p2);
                        }
                        abstractC1502e0G2 = abstractC1514g0Y.g("FastPassStandard");
                        if (abstractC1502e0G2 != null) {
                            abstractC1502e0G2.e("availableFacility", abstractC1502e0A30);
                        }
                        abstractC1502e0G3 = abstractC1514g0Y.g("FastPassOffer");
                        if (abstractC1502e0G3 != null) {
                            abstractC1502e0G3.c("conflicts", abstractC1502e0G145);
                        }
                        abstractC1502e0E12 = abstractC1514g0Y.e("FastPassReSelectionFacility");
                        if (abstractC1502e0E12 != null && (abstractC1502e0A32 = abstractC1502e0E12.a(str39, cls9, enumC1586p2)) != null) {
                            abstractC1502e0A32.a("hasSelected", cls4, enumC1586p2);
                        }
                        abstractC1502e0G4 = abstractC1514g0Y.g("FastPassSelectionTime");
                        if (abstractC1502e0G4 != null && (abstractC1502e0A31 = abstractC1502e0G4.a("hasSelectedTdl", cls4, enumC1586p2)) != null) {
                            abstractC1502e0A31.a("hasSelectedTds", cls4, enumC1586p2);
                        }
                        j3++;
                    } else {
                        str44 = str15;
                        str45 = str2;
                    }
                    str45 = str2;
                    str42 = str6;
                    abstractC1502e0A29 = null;
                    abstractC1502e0E7 = abstractC1514g0Y.e("StandbyPassHourlyAndSlotsAvailabilityResponse");
                    if (abstractC1502e0E7 != null) {
                        abstractC1502e0C5.c("availableSlots", abstractC1502e0A29);
                    }
                    abstractC1502e0E8 = abstractC1514g0Y.e("StandbyPassOfferResponse");
                    if (abstractC1502e0E8 != null) {
                        abstractC1502e0A39.c("conflicts", abstractC1502e0G145);
                    }
                    abstractC1502e0G = abstractC1514g0Y.g("FastPassStandard");
                    abstractC1502e0E9 = abstractC1514g0Y.e("StandbyPassBookResponse");
                    if (abstractC1502e0E9 != null) {
                        abstractC1502e0E9.e("standard", abstractC1502e0G);
                    }
                    abstractC1502e0E10 = abstractC1514g0Y.e("StandbyPassAvailableFacilityResponse");
                    if (abstractC1502e0E10 != null) {
                        abstractC1502e0E10.c("facilities", abstractC1502e0C4);
                    }
                    abstractC1502e0E11 = abstractC1514g0Y.e("FastPassAvailableFacility");
                    if (abstractC1502e0E11 != null) {
                        abstractC1502e0A30 = null;
                    } else {
                        abstractC1502e0A30 = null;
                    }
                    abstractC1502e0G2 = abstractC1514g0Y.g("FastPassStandard");
                    if (abstractC1502e0G2 != null) {
                        abstractC1502e0G2.e("availableFacility", abstractC1502e0A30);
                    }
                    abstractC1502e0G3 = abstractC1514g0Y.g("FastPassOffer");
                    if (abstractC1502e0G3 != null) {
                        abstractC1502e0G3.c("conflicts", abstractC1502e0G145);
                    }
                    abstractC1502e0E12 = abstractC1514g0Y.e("FastPassReSelectionFacility");
                    if (abstractC1502e0E12 != null) {
                        abstractC1502e0A32.a("hasSelected", cls4, enumC1586p2);
                    }
                    abstractC1502e0G4 = abstractC1514g0Y.g("FastPassSelectionTime");
                    if (abstractC1502e0G4 != null) {
                        abstractC1502e0A31.a("hasSelectedTds", cls4, enumC1586p2);
                    }
                    j3++;
                } else {
                    str40 = str105;
                    str111 = str111;
                    cls11 = cls3;
                }
                str111 = str111;
                abstractC1502e0A28 = null;
                abstractC1502e0E6 = abstractC1514g0Y.e("StandbyPassAvailableSlot");
                if (abstractC1502e0E6 != null) {
                    str44 = str15;
                    abstractC1502e0A40 = abstractC1502e0E6.a(str45, cls11, enumC1586p2);
                    if (abstractC1502e0A40 != null) {
                        str45 = str2;
                        str42 = str6;
                        abstractC1502e0A29 = abstractC1502e0A40.a(str42, cls11, enumC1586p2);
                    }
                    abstractC1502e0E7 = abstractC1514g0Y.e("StandbyPassHourlyAndSlotsAvailabilityResponse");
                    if (abstractC1502e0E7 != null) {
                        abstractC1502e0C5.c("availableSlots", abstractC1502e0A29);
                    }
                    abstractC1502e0E8 = abstractC1514g0Y.e("StandbyPassOfferResponse");
                    if (abstractC1502e0E8 != null) {
                        abstractC1502e0A39.c("conflicts", abstractC1502e0G145);
                    }
                    abstractC1502e0G = abstractC1514g0Y.g("FastPassStandard");
                    abstractC1502e0E9 = abstractC1514g0Y.e("StandbyPassBookResponse");
                    if (abstractC1502e0E9 != null) {
                        abstractC1502e0E9.e("standard", abstractC1502e0G);
                    }
                    abstractC1502e0E10 = abstractC1514g0Y.e("StandbyPassAvailableFacilityResponse");
                    if (abstractC1502e0E10 != null) {
                        abstractC1502e0E10.c("facilities", abstractC1502e0C4);
                    }
                    abstractC1502e0E11 = abstractC1514g0Y.e("FastPassAvailableFacility");
                    if (abstractC1502e0E11 != null) {
                        abstractC1502e0A30 = null;
                    } else {
                        abstractC1502e0A30 = null;
                    }
                    abstractC1502e0G2 = abstractC1514g0Y.g("FastPassStandard");
                    if (abstractC1502e0G2 != null) {
                        abstractC1502e0G2.e("availableFacility", abstractC1502e0A30);
                    }
                    abstractC1502e0G3 = abstractC1514g0Y.g("FastPassOffer");
                    if (abstractC1502e0G3 != null) {
                        abstractC1502e0G3.c("conflicts", abstractC1502e0G145);
                    }
                    abstractC1502e0E12 = abstractC1514g0Y.e("FastPassReSelectionFacility");
                    if (abstractC1502e0E12 != null) {
                        abstractC1502e0A32.a("hasSelected", cls4, enumC1586p2);
                    }
                    abstractC1502e0G4 = abstractC1514g0Y.g("FastPassSelectionTime");
                    if (abstractC1502e0G4 != null) {
                        abstractC1502e0A31.a("hasSelectedTds", cls4, enumC1586p2);
                    }
                    j3++;
                } else {
                    str44 = str15;
                    str45 = str2;
                }
                str45 = str2;
                str42 = str6;
                abstractC1502e0A29 = null;
                abstractC1502e0E7 = abstractC1514g0Y.e("StandbyPassHourlyAndSlotsAvailabilityResponse");
                if (abstractC1502e0E7 != null) {
                    abstractC1502e0C5.c("availableSlots", abstractC1502e0A29);
                }
                abstractC1502e0E8 = abstractC1514g0Y.e("StandbyPassOfferResponse");
                if (abstractC1502e0E8 != null) {
                    abstractC1502e0A39.c("conflicts", abstractC1502e0G145);
                }
                abstractC1502e0G = abstractC1514g0Y.g("FastPassStandard");
                abstractC1502e0E9 = abstractC1514g0Y.e("StandbyPassBookResponse");
                if (abstractC1502e0E9 != null) {
                    abstractC1502e0E9.e("standard", abstractC1502e0G);
                }
                abstractC1502e0E10 = abstractC1514g0Y.e("StandbyPassAvailableFacilityResponse");
                if (abstractC1502e0E10 != null) {
                    abstractC1502e0E10.c("facilities", abstractC1502e0C4);
                }
                abstractC1502e0E11 = abstractC1514g0Y.e("FastPassAvailableFacility");
                if (abstractC1502e0E11 != null) {
                    abstractC1502e0A30 = null;
                } else {
                    abstractC1502e0A30 = null;
                }
                abstractC1502e0G2 = abstractC1514g0Y.g("FastPassStandard");
                if (abstractC1502e0G2 != null) {
                    abstractC1502e0G2.e("availableFacility", abstractC1502e0A30);
                }
                abstractC1502e0G3 = abstractC1514g0Y.g("FastPassOffer");
                if (abstractC1502e0G3 != null) {
                    abstractC1502e0G3.c("conflicts", abstractC1502e0G145);
                }
                abstractC1502e0E12 = abstractC1514g0Y.e("FastPassReSelectionFacility");
                if (abstractC1502e0E12 != null) {
                    abstractC1502e0A32.a("hasSelected", cls4, enumC1586p2);
                }
                abstractC1502e0G4 = abstractC1514g0Y.g("FastPassSelectionTime");
                if (abstractC1502e0G4 != null) {
                    abstractC1502e0A31.a("hasSelectedTds", cls4, enumC1586p2);
                }
                j3++;
            } else {
                str41 = str37;
                str4 = str4;
            }
            abstractC1502e0E = abstractC1514g0Y.e("StandbyPassCategory");
            if (abstractC1502e0E != null) {
                str105 = str28;
                abstractC1502e0A26 = null;
            } else {
                str105 = str28;
                abstractC1502e0A26 = null;
            }
            abstractC1502e0E2 = abstractC1514g0Y.e("StandbyPassMaster");
            if (abstractC1502e0E2 != null) {
                abstractC1502e0C3 = abstractC1502e0E2.c("categories", abstractC1502e0A26);
            } else {
                abstractC1502e0C3 = null;
            }
            AbstractC1502e0 abstractC1502e0E32 = abstractC1514g0Y.e("MeasureMaster");
            enumC1586p2 = EnumC1586p.REQUIRED;
            cls10 = cls8;
            abstractC1502e0A27 = abstractC1502e0E32.a("startTime", cls9, enumC1586p2).a("endTime", cls9, enumC1586p2).a("transmissionLimit", cls10, enumC1586p2);
            abstractC1502e0E3 = abstractC1514g0Y.e("ApplicationGeneralMasterResponseV2");
            if (abstractC1502e0E3 != null) {
                abstractC1502e0E13.e("measure", abstractC1502e0A27);
            }
            abstractC1502e0E4 = abstractC1514g0Y.e("StandbyPassAvailableFacility");
            if (abstractC1502e0E4 != null) {
                abstractC1502e0C4 = null;
            } else {
                abstractC1502e0C4 = null;
            }
            abstractC1502e0E5 = abstractC1514g0Y.e("StandbyPassHourlyAvailability");
            if (abstractC1502e0E5 != null) {
                str40 = str105;
                cls11 = cls3;
                abstractC1502e0A41 = abstractC1502e0E5.a("hour", cls11, enumC1586p2);
                if (abstractC1502e0A41 != null) {
                    str111 = str111;
                    abstractC1502e0A28 = abstractC1502e0A41.a("available", cls4, enumC1586p2);
                }
                abstractC1502e0E6 = abstractC1514g0Y.e("StandbyPassAvailableSlot");
                if (abstractC1502e0E6 != null) {
                    str44 = str15;
                    abstractC1502e0A40 = abstractC1502e0E6.a(str45, cls11, enumC1586p2);
                    if (abstractC1502e0A40 != null) {
                        str45 = str2;
                        str42 = str6;
                        abstractC1502e0A29 = abstractC1502e0A40.a(str42, cls11, enumC1586p2);
                    }
                    abstractC1502e0E7 = abstractC1514g0Y.e("StandbyPassHourlyAndSlotsAvailabilityResponse");
                    if (abstractC1502e0E7 != null) {
                        abstractC1502e0C5.c("availableSlots", abstractC1502e0A29);
                    }
                    abstractC1502e0E8 = abstractC1514g0Y.e("StandbyPassOfferResponse");
                    if (abstractC1502e0E8 != null) {
                        abstractC1502e0A39.c("conflicts", abstractC1502e0G145);
                    }
                    abstractC1502e0G = abstractC1514g0Y.g("FastPassStandard");
                    abstractC1502e0E9 = abstractC1514g0Y.e("StandbyPassBookResponse");
                    if (abstractC1502e0E9 != null) {
                        abstractC1502e0E9.e("standard", abstractC1502e0G);
                    }
                    abstractC1502e0E10 = abstractC1514g0Y.e("StandbyPassAvailableFacilityResponse");
                    if (abstractC1502e0E10 != null) {
                        abstractC1502e0E10.c("facilities", abstractC1502e0C4);
                    }
                    abstractC1502e0E11 = abstractC1514g0Y.e("FastPassAvailableFacility");
                    if (abstractC1502e0E11 != null) {
                        abstractC1502e0A30 = null;
                    } else {
                        abstractC1502e0A30 = null;
                    }
                    abstractC1502e0G2 = abstractC1514g0Y.g("FastPassStandard");
                    if (abstractC1502e0G2 != null) {
                        abstractC1502e0G2.e("availableFacility", abstractC1502e0A30);
                    }
                    abstractC1502e0G3 = abstractC1514g0Y.g("FastPassOffer");
                    if (abstractC1502e0G3 != null) {
                        abstractC1502e0G3.c("conflicts", abstractC1502e0G145);
                    }
                    abstractC1502e0E12 = abstractC1514g0Y.e("FastPassReSelectionFacility");
                    if (abstractC1502e0E12 != null) {
                        abstractC1502e0A32.a("hasSelected", cls4, enumC1586p2);
                    }
                    abstractC1502e0G4 = abstractC1514g0Y.g("FastPassSelectionTime");
                    if (abstractC1502e0G4 != null) {
                        abstractC1502e0A31.a("hasSelectedTds", cls4, enumC1586p2);
                    }
                    j3++;
                } else {
                    str44 = str15;
                    str45 = str2;
                }
                str45 = str2;
                str42 = str6;
                abstractC1502e0A29 = null;
                abstractC1502e0E7 = abstractC1514g0Y.e("StandbyPassHourlyAndSlotsAvailabilityResponse");
                if (abstractC1502e0E7 != null) {
                    abstractC1502e0C5.c("availableSlots", abstractC1502e0A29);
                }
                abstractC1502e0E8 = abstractC1514g0Y.e("StandbyPassOfferResponse");
                if (abstractC1502e0E8 != null) {
                    abstractC1502e0A39.c("conflicts", abstractC1502e0G145);
                }
                abstractC1502e0G = abstractC1514g0Y.g("FastPassStandard");
                abstractC1502e0E9 = abstractC1514g0Y.e("StandbyPassBookResponse");
                if (abstractC1502e0E9 != null) {
                    abstractC1502e0E9.e("standard", abstractC1502e0G);
                }
                abstractC1502e0E10 = abstractC1514g0Y.e("StandbyPassAvailableFacilityResponse");
                if (abstractC1502e0E10 != null) {
                    abstractC1502e0E10.c("facilities", abstractC1502e0C4);
                }
                abstractC1502e0E11 = abstractC1514g0Y.e("FastPassAvailableFacility");
                if (abstractC1502e0E11 != null) {
                    abstractC1502e0A30 = null;
                } else {
                    abstractC1502e0A30 = null;
                }
                abstractC1502e0G2 = abstractC1514g0Y.g("FastPassStandard");
                if (abstractC1502e0G2 != null) {
                    abstractC1502e0G2.e("availableFacility", abstractC1502e0A30);
                }
                abstractC1502e0G3 = abstractC1514g0Y.g("FastPassOffer");
                if (abstractC1502e0G3 != null) {
                    abstractC1502e0G3.c("conflicts", abstractC1502e0G145);
                }
                abstractC1502e0E12 = abstractC1514g0Y.e("FastPassReSelectionFacility");
                if (abstractC1502e0E12 != null) {
                    abstractC1502e0A32.a("hasSelected", cls4, enumC1586p2);
                }
                abstractC1502e0G4 = abstractC1514g0Y.g("FastPassSelectionTime");
                if (abstractC1502e0G4 != null) {
                    abstractC1502e0A31.a("hasSelectedTds", cls4, enumC1586p2);
                }
                j3++;
            } else {
                str40 = str105;
                str111 = str111;
                cls11 = cls3;
            }
            str111 = str111;
            abstractC1502e0A28 = null;
            abstractC1502e0E6 = abstractC1514g0Y.e("StandbyPassAvailableSlot");
            if (abstractC1502e0E6 != null) {
                str44 = str15;
                abstractC1502e0A40 = abstractC1502e0E6.a(str45, cls11, enumC1586p2);
                if (abstractC1502e0A40 != null) {
                    str45 = str2;
                    str42 = str6;
                    abstractC1502e0A29 = abstractC1502e0A40.a(str42, cls11, enumC1586p2);
                }
                abstractC1502e0E7 = abstractC1514g0Y.e("StandbyPassHourlyAndSlotsAvailabilityResponse");
                if (abstractC1502e0E7 != null) {
                    abstractC1502e0C5.c("availableSlots", abstractC1502e0A29);
                }
                abstractC1502e0E8 = abstractC1514g0Y.e("StandbyPassOfferResponse");
                if (abstractC1502e0E8 != null) {
                    abstractC1502e0A39.c("conflicts", abstractC1502e0G145);
                }
                abstractC1502e0G = abstractC1514g0Y.g("FastPassStandard");
                abstractC1502e0E9 = abstractC1514g0Y.e("StandbyPassBookResponse");
                if (abstractC1502e0E9 != null) {
                    abstractC1502e0E9.e("standard", abstractC1502e0G);
                }
                abstractC1502e0E10 = abstractC1514g0Y.e("StandbyPassAvailableFacilityResponse");
                if (abstractC1502e0E10 != null) {
                    abstractC1502e0E10.c("facilities", abstractC1502e0C4);
                }
                abstractC1502e0E11 = abstractC1514g0Y.e("FastPassAvailableFacility");
                if (abstractC1502e0E11 != null) {
                    abstractC1502e0A30 = null;
                } else {
                    abstractC1502e0A30 = null;
                }
                abstractC1502e0G2 = abstractC1514g0Y.g("FastPassStandard");
                if (abstractC1502e0G2 != null) {
                    abstractC1502e0G2.e("availableFacility", abstractC1502e0A30);
                }
                abstractC1502e0G3 = abstractC1514g0Y.g("FastPassOffer");
                if (abstractC1502e0G3 != null) {
                    abstractC1502e0G3.c("conflicts", abstractC1502e0G145);
                }
                abstractC1502e0E12 = abstractC1514g0Y.e("FastPassReSelectionFacility");
                if (abstractC1502e0E12 != null) {
                    abstractC1502e0A32.a("hasSelected", cls4, enumC1586p2);
                }
                abstractC1502e0G4 = abstractC1514g0Y.g("FastPassSelectionTime");
                if (abstractC1502e0G4 != null) {
                    abstractC1502e0A31.a("hasSelectedTds", cls4, enumC1586p2);
                }
                j3++;
            } else {
                str44 = str15;
                str45 = str2;
            }
            str45 = str2;
            str42 = str6;
            abstractC1502e0A29 = null;
            abstractC1502e0E7 = abstractC1514g0Y.e("StandbyPassHourlyAndSlotsAvailabilityResponse");
            if (abstractC1502e0E7 != null) {
                abstractC1502e0C5.c("availableSlots", abstractC1502e0A29);
            }
            abstractC1502e0E8 = abstractC1514g0Y.e("StandbyPassOfferResponse");
            if (abstractC1502e0E8 != null) {
                abstractC1502e0A39.c("conflicts", abstractC1502e0G145);
            }
            abstractC1502e0G = abstractC1514g0Y.g("FastPassStandard");
            abstractC1502e0E9 = abstractC1514g0Y.e("StandbyPassBookResponse");
            if (abstractC1502e0E9 != null) {
                abstractC1502e0E9.e("standard", abstractC1502e0G);
            }
            abstractC1502e0E10 = abstractC1514g0Y.e("StandbyPassAvailableFacilityResponse");
            if (abstractC1502e0E10 != null) {
                abstractC1502e0E10.c("facilities", abstractC1502e0C4);
            }
            abstractC1502e0E11 = abstractC1514g0Y.e("FastPassAvailableFacility");
            if (abstractC1502e0E11 != null) {
                abstractC1502e0A30 = null;
            } else {
                abstractC1502e0A30 = null;
            }
            abstractC1502e0G2 = abstractC1514g0Y.g("FastPassStandard");
            if (abstractC1502e0G2 != null) {
                abstractC1502e0G2.e("availableFacility", abstractC1502e0A30);
            }
            abstractC1502e0G3 = abstractC1514g0Y.g("FastPassOffer");
            if (abstractC1502e0G3 != null) {
                abstractC1502e0G3.c("conflicts", abstractC1502e0G145);
            }
            abstractC1502e0E12 = abstractC1514g0Y.e("FastPassReSelectionFacility");
            if (abstractC1502e0E12 != null) {
                abstractC1502e0A32.a("hasSelected", cls4, enumC1586p2);
            }
            abstractC1502e0G4 = abstractC1514g0Y.g("FastPassSelectionTime");
            if (abstractC1502e0G4 != null) {
                abstractC1502e0A31.a("hasSelectedTds", cls4, enumC1586p2);
            }
            j3++;
        } else {
            cls10 = cls8;
            str40 = str28;
            str41 = str37;
            str35 = str35;
            cls11 = cls3;
            str42 = str6;
            str43 = str34;
            str44 = str15;
            str45 = str2;
        }
        if (j3 == 28) {
            AbstractC1502e0 abstractC1502e0G146 = abstractC1514g0Y.g(str43);
            if (abstractC1514g0Y.d("EntryRequestOfferResponse") && (abstractC1502e0U4 = abstractC1514g0Y.u("EntryRequestOfferResponse", "EntryRequestOfferResponseV2")) != null && (abstractC1502e0A24 = abstractC1502e0U4.a("ticketUseSeatAmount", cls10, new EnumC1586p[0])) != null && (abstractC1502e0U5 = abstractC1502e0A24.u("ticketUseSeatAmount", true)) != null && (abstractC1502e0A25 = abstractC1502e0U5.a("additionalSeatAmount", cls10, new EnumC1586p[0])) != null) {
                abstractC1502e0A25.u("additionalSeatAmount", true);
            }
            if (abstractC1514g0Y.d("EntryRequestOfferHistory")) {
                AbstractC1502e0 abstractC1502e0U38 = abstractC1514g0Y.u("EntryRequestOfferHistory", "EntryRequestOfferHistoryV2");
                AbstractC1502e0 abstractC1502e0C18 = (abstractC1502e0U38 == null || (abstractC1502e0A22 = abstractC1502e0U38.a("ticketUseSeatAmount", cls10, new EnumC1586p[0])) == null || (abstractC1502e0U2 = abstractC1502e0A22.u("ticketUseSeatAmount", true)) == null || (abstractC1502e0A23 = abstractC1502e0U2.a("additionalSeatAmount", cls10, new EnumC1586p[0])) == null || (abstractC1502e0U3 = abstractC1502e0A23.u("additionalSeatAmount", true)) == null) ? null : abstractC1502e0U3.c("entitlementIds", abstractC1502e0G146);
                AbstractC1502e0 abstractC1502e0U39 = abstractC1514g0Y.u("GetEntryRequestOfferHistoriesResponse", "GetEntryRequestOfferHistoriesResponseV2");
                if (abstractC1502e0U39 != null && (abstractC1502e0R19 = abstractC1502e0U39.r("histories")) != null) {
                    abstractC1502e0R19.c("histories", abstractC1502e0C18);
                }
            }
            AbstractC1502e0 abstractC1502e0G147 = abstractC1514g0Y.g("EntryRequestFacilityMaster");
            if (abstractC1502e0G147 != null && (abstractC1502e0A18 = abstractC1502e0G147.a("displayText1", cls9, new EnumC1586p[0])) != null && (abstractC1502e0A19 = abstractC1502e0A18.a("displayText2", cls9, new EnumC1586p[0])) != null && (abstractC1502e0A20 = abstractC1502e0A19.a("displayText3", cls9, new EnumC1586p[0])) != null && (abstractC1502e0A21 = abstractC1502e0A20.a("displayText4", cls9, new EnumC1586p[0])) != null) {
                abstractC1502e0A21.a("displayText5", cls9, new EnumC1586p[0]);
            }
            AbstractC1502e0 abstractC1502e0G148 = abstractC1514g0Y.g("EntryRequestFacilityV2");
            if (abstractC1502e0G148 != null && (abstractC1502e0A14 = abstractC1502e0G148.a("displayText1", cls9, new EnumC1586p[0])) != null && (abstractC1502e0A15 = abstractC1502e0A14.a("displayText2", cls9, new EnumC1586p[0])) != null && (abstractC1502e0A16 = abstractC1502e0A15.a("displayText3", cls9, new EnumC1586p[0])) != null && (abstractC1502e0A17 = abstractC1502e0A16.a("displayText4", cls9, new EnumC1586p[0])) != null) {
                abstractC1502e0A17.a("displayText5", cls9, new EnumC1586p[0]);
            }
            AbstractC1502e0 abstractC1502e0G149 = abstractC1514g0Y.g("EntryRequestSeatTypeInfo");
            if (abstractC1502e0G149 != null && (abstractC1502e0A12 = abstractC1502e0G149.a("cautionText1", cls9, new EnumC1586p[0])) != null && (abstractC1502e0A13 = abstractC1502e0A12.a("cautionText2", cls9, new EnumC1586p[0])) != null) {
                abstractC1502e0A13.a("cautionText3", cls9, new EnumC1586p[0]);
            }
            j3++;
        }
        if (j3 == 29) {
            AbstractC1502e0 abstractC1502e0G150 = abstractC1514g0Y.g(str43);
            String str117 = str33;
            kotlin.jvm.internal.t.d(abstractC1502e0G150, str117);
            AbstractC1502e0 abstractC1502e0G151 = abstractC1514g0Y.g(str23);
            if (abstractC1502e0G151 != null) {
                abstractC1502e0G151.r("fastpass");
            }
            String str118 = str27;
            AbstractC1502e0 abstractC1502e0G152 = abstractC1514g0Y.g(str118);
            kotlin.jvm.internal.t.d(abstractC1502e0G152, str117);
            String str119 = str18;
            AbstractC1502e0 abstractC1502e0A119 = abstractC1514g0Y.u("RestaurantReservation", "RestaurantReservationV2").a(str119, cls9, new EnumC1586p[0]);
            EnumC1586p enumC1586p22 = EnumC1586p.REQUIRED;
            abstractC1502e0A119.a("owner", cls4, enumC1586p22).c("displayDates", abstractC1502e0G150);
            abstractC1514g0Y.u("ShowRestaurantReservation", "ShowRestaurantReservationV2").a(str119, cls9, new EnumC1586p[0]).a("owner", cls4, enumC1586p22).c("displayDates", abstractC1502e0G150);
            abstractC1514g0Y.u("HotelReservation", "HotelReservationV2").a(str119, cls9, new EnumC1586p[0]).a("owner", cls4, enumC1586p22).c("displayDates", abstractC1502e0G150).a("smartCheckinFlag", cls4, enumC1586p22);
            abstractC1514g0Y.u("TicketReservation", "TicketReservationV2").a("owner", cls4, enumC1586p22).a(str119, cls9, new EnumC1586p[0]).c("displayDates", abstractC1502e0G150).a("expirationDate", cls11, enumC1586p22).r("useValidEndDate");
            abstractC1514g0Y.u("GuideTourReservation", "GuideTourReservationV2").a(str119, cls9, new EnumC1586p[0]).a("owner", cls4, enumC1586p22).c("displayDates", abstractC1502e0G150);
            abstractC1514g0Y.u("BbqReservation", "BbqReservationV2").a(str119, cls9, new EnumC1586p[0]).a("owner", cls4, enumC1586p22).c("displayDates", abstractC1502e0G150);
            abstractC1514g0Y.u("ShowReservation", "ShowReservationV2").a(str119, cls9, new EnumC1586p[0]).a("owner", cls4, enumC1586p22).c("displayDates", abstractC1502e0G150);
            abstractC1514g0Y.u("GreetingReservation", "GreetingReservationV2").a(str119, cls9, new EnumC1586p[0]).a("owner", cls4, enumC1586p22).c("displayDates", abstractC1502e0G150);
            abstractC1514g0Y.u("ProgramReservation", "ProgramReservationV2").a(str119, cls9, new EnumC1586p[0]).a("owner", cls4, enumC1586p22).c("displayDates", abstractC1502e0G150);
            str49 = str118;
            AbstractC1502e0 abstractC1502e0A120 = abstractC1514g0Y.e("NehopsHotelRoom").a("roomName", cls9, new EnumC1586p[0]).a("roomRepresentativeName", cls9, enumC1586p22).a("checkInDateTime", cls11, new EnumC1586p[0]);
            AbstractC1502e0 abstractC1502e0E33 = abstractC1514g0Y.e("NehopsHotelReservation");
            EnumC1586p enumC1586p23 = EnumC1586p.PRIMARY_KEY;
            String str120 = str12;
            abstractC1514g0Y.u("ReservationHistoriesResponse", "ReservationHistoriesResponseV2").c("nehopsHotels", abstractC1502e0E33.a(str120, cls9, enumC1586p23, enumC1586p22).a("owner", cls4, enumC1586p22).a(str119, cls9, new EnumC1586p[0]).c("displayDates", abstractC1502e0G150).a("nehopsAccountNo", cls9, enumC1586p22).a("nehopsReservationNo", cls9, enumC1586p22).a("agencyName", cls9, new EnumC1586p[0]).a("hotelCodeValue", cls9, new EnumC1586p[0]).a("useDate", cls11, enumC1586p22).a("useGuestNum", cls10, enumC1586p22).a("stayDays", cls10, enumC1586p22).a("hotelName", cls9, enumC1586p22).a("smartCheckinFlag", cls4, enumC1586p22).e("hotelSpot", abstractC1502e0G152).e("hotelRoom", abstractC1502e0A120).a("analyticsName", cls9, new EnumC1586p[0]).a("mapId", cls9, enumC1586p22).a("latitude", cls9, new EnumC1586p[0]).a("longitude", cls9, new EnumC1586p[0]).a("insideMap", cls4, enumC1586p22).a("iconRes", cls10, enumC1586p22).a("selectedIconRes", cls10, enumC1586p22).a("title", cls9, enumC1586p22));
            abstractC1514g0Y.u("TicketGroupTicket", "TicketGroupTicketV3").a("owner", cls4, enumC1586p22);
            abstractC1514g0Y.u("TicketGroupV2", "TicketGroupV3");
            abstractC1514g0Y.e("UpdateTicketGroupUseDate").a("encryptTicketNo", cls9, enumC1586p22).c("targetDateList", abstractC1502e0G150);
            abstractC1514g0Y.u("TicketGroupResponseV2", "TicketGroupResponseV3");
            abstractC1514g0Y.u("GetTicketInfoResponseV3", "GetTicketInfoResponseV4").r("presentList");
            AbstractC1502e0 abstractC1502e0G153 = abstractC1514g0Y.g("FastPassStandard");
            kotlin.jvm.internal.t.d(abstractC1502e0G153, str117);
            AbstractC1502e0 abstractC1502e0G154 = abstractC1514g0Y.g("FastPassSelectionTime");
            kotlin.jvm.internal.t.d(abstractC1502e0G154, str117);
            abstractC1502e0G154.v("nextSelectionTime", true);
            kotlin.jvm.internal.t.c(abstractC1514g0Y);
            AbstractC1502e0 abstractC1502e0E0 = E0(abstractC1514g0Y);
            AbstractC1502e0 abstractC1502e0F0 = F0(abstractC1514g0Y);
            str33 = str117;
            AbstractC1502e0 abstractC1502e0C19 = abstractC1514g0Y.u("FastPassNonStandard", "FastPassNonStandardV2").r("entitlements").c("entitlements", abstractC1514g0Y.u("FastPassNonStandardEntitlement", "FastPassNonStandardEntitlementV2").a("owner", cls4, enumC1586p22).a("assigned", cls4, new EnumC1586p[0]).u("assigned", true).a("issueDate", cls11, enumC1586p22));
            abstractC1514g0Y.s("FastPassBookOfferResponse");
            str51 = str8;
            abstractC1514g0Y.e("FastPassBookOfferResponseV2").e("standard", abstractC1502e0G153).c(str51, abstractC1502e0G154);
            abstractC1514g0Y.s("FastPassEntitlementResponse");
            abstractC1514g0Y.e("FastPassEntitlementResponseV3").a("currentDateTime", cls11, enumC1586p22).c("standards", abstractC1502e0G153).c("nonStandards", abstractC1502e0C19).c("premierAccesses", abstractC1502e0E0).c(str51, abstractC1502e0G154).c("premierAccessesSelectionTime", abstractC1502e0F0);
            abstractC1514g0Y.s("FastPassSelectionTimeResponse");
            abstractC1514g0Y.e("FastPassSelectionTimeResponseV2").c(str51, abstractC1502e0G154);
            AbstractC1502e0 abstractC1502e0A121 = abstractC1514g0Y.e("OnlineCheckinAssignedMember").a("userUuid", cls9, enumC1586p22).a("memberFixed", cls4, enumC1586p22).a("lastName", cls9, new EnumC1586p[0]).a("firstName", cls9, new EnumC1586p[0]).a("pronunciationName", cls9, new EnumC1586p[0]).a("avatarImage", cls9, new EnumC1586p[0]).a("assignedAt", cls11, enumC1586p22).a("countryCode", cls9, new EnumC1586p[0]);
            AbstractC1502e0 abstractC1502e0A122 = abstractC1514g0Y.e("OnlineCheckinReserver").a("lastName", cls9, new EnumC1586p[0]).a("firstName", cls9, new EnumC1586p[0]).a("pronunciationName", cls9, new EnumC1586p[0]).a("avatarImage", cls9, new EnumC1586p[0]).a("countryCode", cls9, new EnumC1586p[0]).a("keyDownloaded", cls4, enumC1586p22);
            AbstractC1502e0 abstractC1502e0A123 = abstractC1514g0Y.e("PartyGroupMember").a("userUuid", cls9, enumC1586p22).a("lastName", cls9, new EnumC1586p[0]).a("firstName", cls9, new EnumC1586p[0]).a("pronunciationName", cls9, new EnumC1586p[0]).a("avatarImage", cls9, new EnumC1586p[0]).a("countryCode", cls9, new EnumC1586p[0]).a("joinedAt", cls11, enumC1586p22).a("operatesGroup", cls4, enumC1586p22).a("assigned", cls4, enumC1586p22);
            AbstractC1502e0 abstractC1502e0C20 = abstractC1514g0Y.e("OnlineCheckinGroup").a("reservationNumber", cls9, enumC1586p23, enumC1586p22).a("roomSequenceNumber", cls10, enumC1586p22).a("maxAssignCount", cls10, enumC1586p22).e("reserver", abstractC1502e0A122).c("onlineCheckinAssignedMembers", abstractC1502e0A121);
            AbstractC1502e0 abstractC1502e0C21 = abstractC1514g0Y.e("PartyGroup").a("groupUuid", cls9, enumC1586p22).a("date", cls11, enumC1586p22).c("partyGroupMembers", abstractC1502e0A123);
            abstractC1514g0Y.e("OnlineCheckinGroupRegistrationResponse").e("onlineCheckinGroup", abstractC1502e0C20);
            abstractC1514g0Y.e("OnlineCheckinGroupResponse").e("onlineCheckinGroup", abstractC1502e0C20);
            str53 = str120;
            str48 = "title";
            str50 = str18;
            AbstractC1502e0 abstractC1502e0A124 = abstractC1514g0Y.e("OnlineCheckinGuide").a(str53, cls10, enumC1586p23).a("onlineCheckinGuideCodeValue", cls9, enumC1586p22).a("sort", cls10, enumC1586p22).a(str48, cls9, enumC1586p22).a(str50, cls9, enumC1586p22).a("locationTypeValue", cls9, new EnumC1586p[0]);
            abstractC1514g0Y.e("OnlineCheckinNotice").a(str53, cls10, enumC1586p23).a("sort", cls10, enumC1586p22).a(str48, cls9, enumC1586p22).a(str50, cls9, enumC1586p22).a("updatedAt", cls11, new EnumC1586p[0]);
            AbstractC1502e0 abstractC1502e0A125 = abstractC1514g0Y.e("OnlineCheckInNoticeInfo").a(str53, cls10, enumC1586p23).a("sort", cls10, enumC1586p22).a(str48, cls9, enumC1586p22).a(str50, cls9, enumC1586p22).a("updatedAt", cls11, new EnumC1586p[0]).a("isRead", cls4, enumC1586p22);
            abstractC1514g0Y.e("PartyGroupInvitationResponse").a("invitationCode", cls9, enumC1586p22);
            abstractC1514g0Y.e("PartyGroupListResponse").c("partyGroups", abstractC1502e0C21);
            abstractC1514g0Y.e("PartyGroupResponse").e("partyGroup", abstractC1502e0C21);
            abstractC1514g0Y.e("OnlineCheckinAssignMember").a("userUuid", cls9, enumC1586p22);
            AbstractC1502e0 abstractC1502e0G155 = abstractC1514g0Y.g("SmartKeyRealmObject");
            if (abstractC1502e0G155 != null) {
                str47 = "owner";
                AbstractC1502e0 abstractC1502e0A126 = abstractC1502e0G155.a(str47, cls4, enumC1586p22);
                if (abstractC1502e0A126 == null || (abstractC1502e0A9 = abstractC1502e0A126.a("assign", cls4, enumC1586p22)) == null) {
                    enumC1586p = enumC1586p22;
                } else {
                    enumC1586p = enumC1586p22;
                    AbstractC1502e0 abstractC1502e0A127 = abstractC1502e0A9.a("downloadableNoticeDateTime", cls11, new EnumC1586p[0]);
                    if (abstractC1502e0A127 != null && (abstractC1502e0A10 = abstractC1502e0A127.a("isUnlocked", cls4, enumC1586p)) != null && (abstractC1502e0A11 = abstractC1502e0A10.a("tmp_id", cls9, enumC1586p)) != null && (abstractC1502e0W = abstractC1502e0A11.w(new AbstractC1502e0.c() { // from class: k8.e0
                        @Override // io.realm.AbstractC1502e0.c
                        public final void a(DynamicRealmObject dynamicRealmObject) {
                            E0.V0(dynamicRealmObject);
                        }
                    })) != null && (abstractC1502e0S = abstractC1502e0W.s()) != null && (abstractC1502e0R17 = abstractC1502e0S.r(str53)) != null && (abstractC1502e0T = abstractC1502e0R17.t("tmp_id", str53)) != null && (abstractC1502e0B = abstractC1502e0T.b(str53)) != null && (abstractC1502e0C = abstractC1502e0B.c("guides", abstractC1502e0A124)) != null && (abstractC1502e0C2 = abstractC1502e0C.c("notices", abstractC1502e0A125)) != null && (abstractC1502e0V = abstractC1502e0C2.v("checkInDatetime", true)) != null && (abstractC1502e0V2 = abstractC1502e0V.v("checkOutDatetime", true)) != null && (abstractC1502e0R18 = abstractC1502e0V2.r("notificationDatetime")) != null) {
                        abstractC1502e0R18.r("messages");
                    }
                }
            } else {
                enumC1586p = enumC1586p22;
                str47 = "owner";
            }
            str52 = str4;
            abstractC1514g0Y.e("FutureMultiAssignResponse").a(str52, cls9, enumC1586p).e("user", abstractC1514g0Y.e("FutureMultiAssignUser").a("userUuid", cls9, new EnumC1586p[0]).a("lastName", cls9, new EnumC1586p[0]).a("firstName", cls9, new EnumC1586p[0]).a("pronunciationName", cls9, new EnumC1586p[0]).a("avatarImage", cls9, new EnumC1586p[0]).a("countryCode", cls9, new EnumC1586p[0])).e("assignedMember", abstractC1514g0Y.e("FutureMultiAssignedMember").a("userUuid", cls9, new EnumC1586p[0]).a("lastName", cls9, new EnumC1586p[0]).a("firstName", cls9, new EnumC1586p[0]).a("pronunciationName", cls9, new EnumC1586p[0]).a("avatarImage", cls9, new EnumC1586p[0]).a("countryCode", cls9, new EnumC1586p[0])).c("groups", abstractC1514g0Y.e("FutureMultiAssignableGroup").a("date", cls11, enumC1586p).c("members", abstractC1514g0Y.e("FutureMultiAssignableMember").a("userUuid", cls9, enumC1586p).a("lastName", cls9, new EnumC1586p[0]).a("firstName", cls9, new EnumC1586p[0]).a("pronunciationName", cls9, new EnumC1586p[0]).a("avatarImage", cls9, new EnumC1586p[0]).a("countryCode", cls9, new EnumC1586p[0]).a("joinedAt", cls11, enumC1586p)));
            str46 = r8;
            abstractC1514g0Y.e("SpotlightResponse").c("spotlightList", abstractC1514g0Y.e("Spotlight").e("banner", abstractC1514g0Y.e("SpotlightBanner").a(str25, cls9, enumC1586p).a("text", cls9, new EnumC1586p[0])).a("bodyTextUrl", cls9, enumC1586p).e("button", abstractC1514g0Y.e("SpotlightButton").a("spotlightButtonActionValue", cls9, enumC1586p).a("label", cls9, enumC1586p)).a("weight", cls7, enumC1586p).a(str46, cls9, enumC1586p).a("spotlightIdentifierValue", cls9, new EnumC1586p[0]));
            j3++;
        } else {
            str46 = r8;
            str47 = "owner";
            str48 = r4;
            str49 = str27;
            str50 = str18;
            str51 = str8;
            str52 = str4;
            str53 = str12;
        }
        if (j3 == 30) {
            AbstractC1502e0 abstractC1502e0G156 = abstractC1514g0Y.g("AttractionConditionOperating");
            if (abstractC1502e0G156 != null) {
                i10 = 0;
                abstractC1502e0G156.a("passAcceptanceTypeValue", cls9, new EnumC1586p[0]);
            } else {
                i10 = 0;
            }
            AbstractC1502e0 abstractC1502e0G157 = abstractC1514g0Y.g("AttractionConditionV2");
            if (abstractC1502e0G157 != null && (abstractC1502e0A8 = abstractC1502e0G157.a("entryRequestConditionStatusValue", cls9, new EnumC1586p[i10])) != null && (abstractC1502e0R16 = abstractC1502e0A8.r("fastPassStartAt")) != null) {
                abstractC1502e0R16.r("fastPassEndAt");
            }
            AbstractC1502e0 abstractC1502e0G158 = abstractC1514g0Y.g("GreetingConditionV2");
            if (abstractC1502e0G158 != null) {
                i11 = 0;
                abstractC1502e0G158.a("entryRequestConditionStatusValue", cls9, new EnumC1586p[0]);
            } else {
                i11 = 0;
            }
            AbstractC1502e0 abstractC1502e0G159 = abstractC1514g0Y.g("GreetingOperating");
            if (abstractC1502e0G159 != null) {
                abstractC1502e0G159.a("passAcceptanceTypeValue", cls9, new EnumC1586p[i11]);
            }
            AbstractC1502e0 abstractC1502e0G160 = abstractC1514g0Y.g("FastPassSelectionTime");
            if (abstractC1502e0G160 == null) {
                abstractC1502e0G160 = null;
            }
            if (abstractC1502e0G160 != null && !abstractC1502e0G160.q("nextSelectionTime")) {
                abstractC1502e0G160.v("nextSelectionTime", true);
            }
            j3++;
        }
        if (j3 == 31) {
            if (abstractC1514g0Y.d("FastPassEntitlementResponseV2")) {
                kotlin.jvm.internal.t.c(abstractC1514g0Y);
                abstractC1514g0Y.u("FastPassEntitlementResponseV2", "FastPassEntitlementResponseV3").c("premierAccesses", E0(abstractC1514g0Y)).c("premierAccessesSelectionTime", F0(abstractC1514g0Y));
            }
            String str121 = str23;
            AbstractC1502e0 abstractC1502e0G161 = abstractC1514g0Y.g(str121);
            if (abstractC1502e0G161 != null) {
                str104 = "premierAccess";
                abstractC1502e0G161.a(str104, cls4, EnumC1586p.REQUIRED);
            } else {
                str104 = "premierAccess";
            }
            String str122 = str44;
            AbstractC1502e0 abstractC1502e0G162 = abstractC1514g0Y.g(str122);
            if (abstractC1502e0G162 != null) {
                abstractC1502e0G162.a(str104, cls4, EnumC1586p.REQUIRED);
            }
            String str123 = str22;
            AbstractC1502e0 abstractC1502e0G163 = abstractC1514g0Y.g(str123);
            if (abstractC1502e0G163 != null) {
                abstractC1502e0G163.a(str104, cls4, EnumC1586p.REQUIRED);
            }
            str54 = str49;
            AbstractC1502e0 abstractC1502e0G164 = abstractC1514g0Y.g(str54);
            if (abstractC1502e0G164 != null) {
                abstractC1502e0G164.a(str104, cls4, EnumC1586p.REQUIRED);
            }
            String str124 = str11;
            AbstractC1502e0 abstractC1502e0G165 = abstractC1514g0Y.g(str124);
            if (abstractC1502e0G165 != null) {
                abstractC1502e0G165.a(str104, cls4, EnumC1586p.REQUIRED);
            }
            str36 = str36;
            AbstractC1502e0 abstractC1502e0G166 = abstractC1514g0Y.g(str36);
            if (abstractC1502e0G166 != null) {
                abstractC1502e0G166.a(str104, cls4, EnumC1586p.REQUIRED);
            }
            str59 = str35;
            AbstractC1502e0 abstractC1502e0G167 = abstractC1514g0Y.g(str59);
            if (abstractC1502e0G167 != null) {
                abstractC1502e0G167.a(str104, cls4, EnumC1586p.REQUIRED);
            }
            str60 = str41;
            AbstractC1502e0 abstractC1502e0G168 = abstractC1514g0Y.g(str60);
            if (abstractC1502e0G168 != null) {
                abstractC1502e0G168.a(str104, cls4, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0G169 = abstractC1514g0Y.g("Station");
            if (abstractC1502e0G169 != null) {
                abstractC1502e0G169.a(str104, cls4, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0G170 = abstractC1514g0Y.g("LastModifiedRealmObject");
            if (abstractC1502e0G170 != null) {
                abstractC1502e0G170.w(new AbstractC1502e0.c() { // from class: k8.p0
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.W0(dynamicRealmObject);
                    }
                });
            }
            str62 = str104;
            str56 = str26;
            AbstractC1502e0 abstractC1502e0C22 = abstractC1514g0Y.u("AttractionConditionV2", "AttractionConditionV4").t("fastPassStatusEnumValue", "standbyPassStatusValue").t("fastPassStartDateTime", "standbyPassStartDateTime").t("fastPassEndDateTime", "standbyPassEndDateTime").r(str56).c(str56, abstractC1514g0Y.u("AttractionConditionOperating", "AttractionConditionOperatingV4"));
            AbstractC1502e0 abstractC1502e0G171 = abstractC1514g0Y.g(str121);
            str55 = str21;
            if (abstractC1502e0G171 != null && (abstractC1502e0R15 = abstractC1502e0G171.r(str55)) != null) {
                abstractC1502e0R15.e(str55, abstractC1502e0C22);
            }
            str61 = str121;
            AbstractC1502e0 abstractC1502e0C23 = abstractC1514g0Y.u("EntertainmentCondition", "EntertainmentConditionV4").r(str56).c(str56, abstractC1514g0Y.u("EntertainmentOperating", "EntertainmentOperatingV4"));
            AbstractC1502e0 abstractC1502e0G172 = abstractC1514g0Y.g(str122);
            if (abstractC1502e0G172 != null && (abstractC1502e0R14 = abstractC1502e0G172.r(str55)) != null) {
                abstractC1502e0R14.e(str55, abstractC1502e0C23);
            }
            str58 = str122;
            AbstractC1502e0 abstractC1502e0C24 = abstractC1514g0Y.u("GreetingConditionV2", "GreetingConditionV4").r(str56).c(str56, abstractC1514g0Y.u("GreetingOperating", "GreetingOperatingV4"));
            AbstractC1502e0 abstractC1502e0G173 = abstractC1514g0Y.g(str123);
            if (abstractC1502e0G173 != null && (abstractC1502e0R13 = abstractC1502e0G173.r(str55)) != null) {
                abstractC1502e0R13.e(str55, abstractC1502e0C24);
            }
            str22 = str123;
            AbstractC1502e0 abstractC1502e0C25 = abstractC1514g0Y.u("RestaurantCondition", "RestaurantConditionV4").a("standbyPassStatusValue", cls9, new EnumC1586p[0]).r(str56).c(str56, abstractC1514g0Y.u("RestaurantOperating", "RestaurantOperatingV4").a("passAcceptanceTypeValue", cls9, new EnumC1586p[0]));
            AbstractC1502e0 abstractC1502e0G174 = abstractC1514g0Y.g(str124);
            if (abstractC1502e0G174 != null && (abstractC1502e0R12 = abstractC1502e0G174.r(str55)) != null) {
                abstractC1502e0R12.e(str55, abstractC1502e0C25);
            }
            str57 = str124;
            AbstractC1502e0 abstractC1502e0C26 = abstractC1514g0Y.u("ShopConditionV2", "ShopConditionV4").a("standbyPassStatusValue", cls9, new EnumC1586p[0]).r(str56).c(str56, abstractC1514g0Y.u("ShopConditionOperating", "ShopConditionOperatingV4").a("passAcceptanceTypeValue", cls9, new EnumC1586p[0]));
            AbstractC1502e0 abstractC1502e0G175 = abstractC1514g0Y.g(str59);
            if (abstractC1502e0G175 != null && (abstractC1502e0R11 = abstractC1502e0G175.r(str55)) != null) {
                abstractC1502e0R11.e(str55, abstractC1502e0C26);
            }
            AbstractC1502e0 abstractC1502e0C27 = abstractC1514g0Y.u("SnapPhotoCondition", "SnapPhotoConditionV4").r(str56).c(str56, abstractC1514g0Y.u("SnapPhotoOperating", "SnapPhotoOperatingV4"));
            AbstractC1502e0 abstractC1502e0G176 = abstractC1514g0Y.g(str60);
            if (abstractC1502e0G176 != null && (abstractC1502e0R10 = abstractC1502e0G176.r(str55)) != null) {
                abstractC1502e0R10.e(str55, abstractC1502e0C27);
            }
            str63 = str16;
            abstractC1514g0Y.u("FacilityConditionResponseV2", "FacilityConditionResponseV4").r(str63).c(str63, abstractC1502e0C22).r("entertainments").c("entertainments", abstractC1502e0C23).r("greetings").c("greetings", abstractC1502e0C24).r("shops").c("shops", abstractC1502e0C26).r("restaurants").c("restaurants", abstractC1502e0C25).r("snapPhotos").c("snapPhotos", abstractC1502e0C27);
            j3++;
        } else {
            str47 = str47;
            str51 = str51;
            str52 = str52;
            str54 = str49;
            str55 = str21;
            str56 = str26;
            str57 = str11;
            str48 = str48;
            str50 = str50;
            str58 = str44;
            str59 = str35;
            str60 = str41;
            str61 = str23;
            cls11 = cls11;
            str62 = "premierAccess";
            str63 = str16;
        }
        if (j3 == 32) {
            AbstractC1502e0 abstractC1502e0G177 = abstractC1514g0Y.g(str54);
            if (abstractC1502e0G177 != null) {
                i9 = 0;
                abstractC1502e0G177.a("facilityLabelImageUrl", cls9, new EnumC1586p[0]);
            } else {
                i9 = 0;
            }
            AbstractC1502e0 abstractC1502e0G178 = abstractC1514g0Y.g("Station");
            if (abstractC1502e0G178 != null) {
                abstractC1502e0G178.a("facilityLabelImageUrl", cls9, new EnumC1586p[i9]);
            }
            abstractC1514g0Y.s("TicketOwnershipResponse");
            abstractC1514g0Y.s("ReceiveTicketResponse");
            j3++;
        }
        if (j3 == 33) {
            AbstractC1502e0 abstractC1502e0G179 = abstractC1514g0Y.g("CreditCardResponse");
            if (abstractC1502e0G179 != null) {
                i4 = 0;
                abstractC1502e0G179.a("cardholderName", cls9, new EnumC1586p[0]);
            } else {
                i4 = 0;
            }
            AbstractC1502e0 abstractC1502e0G180 = abstractC1514g0Y.g("RestaurantType");
            if (abstractC1502e0G180 != null) {
                abstractC1502e0G180.a("text", cls9, new EnumC1586p[i4]);
            }
            j3++;
        }
        if (j3 == 34) {
            cls13 = cls10;
            AbstractC1502e0 abstractC1502e0A128 = abstractC1514g0Y.e("RecommendFoodsPrice").a("price", cls13, new EnumC1586p[0]).u("price", true).a("note", cls9, new EnumC1586p[0]);
            AbstractC1502e0 abstractC1502e0E34 = abstractC1514g0Y.e("RecommendFoodsPriceInfo").e("price1", abstractC1502e0A128).e("price2", abstractC1502e0A128).e("price3", abstractC1502e0A128).e("price4", abstractC1502e0A128).e("price5", abstractC1502e0A128).e("priceRange", abstractC1514g0Y.e("RecommendFoodsPriceRange").a("min", cls13, new EnumC1586p[0]).u("min", true).a("max", cls13, new EnumC1586p[0]).u("max", true));
            AbstractC1502e0 abstractC1502e0E35 = abstractC1514g0Y.e("RecommendFoodsSalesFacility");
            EnumC1586p enumC1586p24 = EnumC1586p.REQUIRED;
            str66 = str39;
            abstractC1514g0Y.e("RecommendFoodsResponse").c("foodsList", abstractC1514g0Y.e("RecommendFoodsInfo").a("menuId", cls9, enumC1586p24).a("menuName", cls9, enumC1586p24).c("salesFacilities", abstractC1502e0E35.a(str66, cls9, enumC1586p24).a("parkTypeValue", cls9, enumC1586p24)).a("menuDetails", cls9, new EnumC1586p[0]).a("menuImageUrl", cls9, new EnumC1586p[0]).a("menuDetailsAnnotation", cls9, new EnumC1586p[0]).e("prices", abstractC1502e0E34).a(str102, cls9, enumC1586p24));
            cls12 = cls11;
            str64 = str48;
            str65 = str50;
            abstractC1514g0Y.e("SalesforceNewsRealmObject").a(str103, cls9, EnumC1586p.PRIMARY_KEY, enumC1586p24).a("swid", cls9, enumC1586p24).a("notifyDate", cls12, enumC1586p24).a(str64, cls9, enumC1586p24).a("detail", cls9, enumC1586p24).a(str65, cls9, new EnumC1586p[0]).a("actionType", cls9, new EnumC1586p[0]);
            AbstractC1502e0 abstractC1502e0G181 = abstractC1514g0Y.g("UserInfoRealmObject");
            if (abstractC1502e0G181 != null) {
                str102 = str46;
                str103 = str53;
                abstractC1502e0G181.a("swid", cls9, new EnumC1586p[0]);
            }
            str102 = str46;
            str103 = str53;
            abstractC1514g0Y.u("ParkAreaCoordinate", "ParkAreaCoordinateV2").t("typeEnumValue", "parkAreaCoordinateTypeValue");
            if (abstractC1514g0Y.d("ApplicationGeneralMasterResponse")) {
                AbstractC1502e0 abstractC1502e0A129 = abstractC1514g0Y.e("MeasureMaster").a("startTime", cls9, enumC1586p24).a("endTime", cls9, enumC1586p24).a("transmissionLimit", cls13, enumC1586p24);
                AbstractC1502e0 abstractC1502e0U40 = abstractC1514g0Y.u("ApplicationGeneralMasterResponse", "ApplicationGeneralMasterResponseV2");
                if (abstractC1502e0U40 != null) {
                    abstractC1502e0U40.e("measure", abstractC1502e0A129);
                }
            }
            AbstractC1502e0 abstractC1502e0G182 = abstractC1514g0Y.g("AuthRealmObject");
            if (abstractC1502e0G182 != null) {
                abstractC1502e0G182.w(new AbstractC1502e0.c() { // from class: k8.A0
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.X0(dynamicRealmObject);
                    }
                });
            }
            j3++;
        } else {
            str64 = str48;
            cls12 = cls11;
            cls13 = cls10;
            str65 = str50;
            str66 = str39;
        }
        if (j3 == 35) {
            AbstractC1502e0 abstractC1502e0G183 = abstractC1514g0Y.g("TicketReservationV2");
            if (abstractC1502e0G183 != null) {
                abstractC1502e0G183.r("ticketAgeTypeValue");
            }
            j3++;
        }
        if (j3 == 36) {
            str68 = str40;
            AbstractC1502e0 abstractC1502e0A130 = abstractC1514g0Y.e("EntryRequestMaster").a(str64, cls9, new EnumC1586p[0]).a(str68, cls9, new EnumC1586p[0]).a("buttonLabel", cls9, new EnumC1586p[0]);
            AbstractC1502e0 abstractC1502e0A131 = abstractC1514g0Y.e("PremierAccessMaster").a(str64, cls9, new EnumC1586p[0]).a(str68, cls9, new EnumC1586p[0]).a("buttonLabel", cls9, new EnumC1586p[0]);
            AbstractC1502e0 abstractC1502e0U41 = abstractC1514g0Y.u("ApplicationGeneralMasterResponseV2", "ApplicationGeneralMasterResponseV3");
            str67 = "entryRequest";
            if (abstractC1502e0U41 != null) {
                AbstractC1502e0 abstractC1502e0E36 = abstractC1502e0U41.e(str67, abstractC1502e0A130);
                str69 = str62;
                if (abstractC1502e0E36 != null) {
                    abstractC1502e0E36.e(str69, abstractC1502e0A131);
                }
            } else {
                str69 = str62;
            }
            AbstractC1502e0 abstractC1502e0G184 = abstractC1514g0Y.g("StandbyPassCategory");
            if (abstractC1502e0G184 != null && (abstractC1502e0A7 = abstractC1502e0G184.a(str64, cls9, new EnumC1586p[0])) != null) {
                abstractC1502e0A7.a("buttonLabel", cls9, new EnumC1586p[0]);
            }
            j3++;
        } else {
            str67 = r14;
            str68 = str40;
            str69 = str62;
            str60 = str60;
        }
        if (j3 == 37) {
            AbstractC1502e0 abstractC1502e0G185 = abstractC1514g0Y.g("StandbyPassMaster");
            if (abstractC1502e0G185 != null) {
                abstractC1502e0G185.w(new AbstractC1502e0.c() { // from class: k8.C0
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.Y0(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G186 = abstractC1514g0Y.g("MeasureMaster");
            if (abstractC1502e0G186 != null) {
                abstractC1502e0G186.w(new AbstractC1502e0.c() { // from class: k8.D0
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.Z0(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G187 = abstractC1514g0Y.g("EntryRequestMaster");
            if (abstractC1502e0G187 != null) {
                abstractC1502e0G187.w(new AbstractC1502e0.c() { // from class: k8.b
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.a1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G188 = abstractC1514g0Y.g("PremierAccessMaster");
            if (abstractC1502e0G188 != null) {
                abstractC1502e0G188.w(new AbstractC1502e0.c() { // from class: k8.d
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.c1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G189 = abstractC1514g0Y.g("ApplicationGeneralMasterResponseV3");
            if (abstractC1502e0G189 != null) {
                abstractC1502e0G189.w(new AbstractC1502e0.c() { // from class: k8.e
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.d1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G190 = abstractC1514g0Y.g("ETagRealmObject");
            if (abstractC1502e0G190 != null) {
                abstractC1502e0G190.w(new AbstractC1502e0.c() { // from class: k8.f
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.e1(dynamicRealmObject);
                    }
                });
            }
            j3++;
        }
        if (j3 == 38) {
            AbstractC1502e0 abstractC1502e0G191 = abstractC1514g0Y.g("StandbyPassCategory");
            if (abstractC1502e0G191 != null) {
                abstractC1502e0G191.w(new AbstractC1502e0.c() { // from class: k8.g
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.f1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G192 = abstractC1514g0Y.g("StandbyPassMaster");
            if (abstractC1502e0G192 != null) {
                abstractC1502e0G192.w(new AbstractC1502e0.c() { // from class: k8.h
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.g1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G193 = abstractC1514g0Y.g("MeasureMaster");
            if (abstractC1502e0G193 != null) {
                abstractC1502e0G193.w(new AbstractC1502e0.c() { // from class: k8.i
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.h1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G194 = abstractC1514g0Y.g("EntryRequestMaster");
            if (abstractC1502e0G194 != null) {
                abstractC1502e0G194.w(new AbstractC1502e0.c() { // from class: k8.j
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.i1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G195 = abstractC1514g0Y.g("PremierAccessMaster");
            if (abstractC1502e0G195 != null) {
                abstractC1502e0G195.w(new AbstractC1502e0.c() { // from class: k8.k
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.j1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G196 = abstractC1514g0Y.g("ApplicationGeneralMasterResponseV3");
            if (abstractC1502e0G196 != null) {
                abstractC1502e0G196.w(new AbstractC1502e0.c() { // from class: k8.m
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.k1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G197 = abstractC1514g0Y.g("ETagRealmObject");
            if (abstractC1502e0G197 != null) {
                abstractC1502e0G197.w(new AbstractC1502e0.c() { // from class: k8.n
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.l1(dynamicRealmObject);
                    }
                });
            }
            j3++;
        }
        if (j3 == 39) {
            if (abstractC1514g0Y.d("ApplicationGeneralMasterResponseV3")) {
                abstractC1514g0Y.s("ApplicationGeneralMasterResponseV3");
            }
            za.G g = za.G.a;
            if (abstractC1514g0Y.d("MeasureMaster")) {
                abstractC1514g0Y.s("MeasureMaster");
            }
            AbstractC1502e0 abstractC1502e0G198 = abstractC1514g0Y.g("ParkOperationCalendar");
            if (abstractC1502e0G198 != null) {
                abstractC1502e0G198.r("availablePassportsEnumValues");
            }
            AbstractC1502e0 abstractC1502e0G199 = abstractC1514g0Y.g("StandbyPassMaster");
            AbstractC1502e0 abstractC1502e0E37 = abstractC1514g0Y.e("MeasureMasterByCategory");
            EnumC1586p enumC1586p25 = EnumC1586p.REQUIRED;
            AbstractC1502e0 abstractC1502e0C28 = abstractC1514g0Y.e("MeasureMasterV4").c("categories", abstractC1502e0E37.a("measureCategoryValue", cls9, enumC1586p25).a("startTime", cls9, enumC1586p25).a("endTime", cls9, enumC1586p25).a("transmissionLimit", cls13, enumC1586p25));
            AbstractC1502e0 abstractC1502e0G200 = abstractC1514g0Y.g("EntryRequestMaster");
            AbstractC1502e0 abstractC1502e0G201 = abstractC1514g0Y.g("PremierAccessMaster");
            AbstractC1502e0 abstractC1502e0E38 = abstractC1514g0Y.e("ApplicationGeneralMasterResponseV4");
            abstractC1502e0G199.getClass();
            str70 = str111;
            AbstractC1502e0 abstractC1502e0E39 = abstractC1502e0E38.e(str70, abstractC1502e0G199).e("measure", abstractC1502e0C28);
            abstractC1502e0G200.getClass();
            AbstractC1502e0 abstractC1502e0E40 = abstractC1502e0E39.e(str67, abstractC1502e0G200);
            abstractC1502e0G201.getClass();
            abstractC1502e0E40.e(str69, abstractC1502e0G201);
            abstractC1514g0Y.e("OlcMeasureRealmObject").a("measureCategoryValue", cls9, enumC1586p25).b("measureCategoryValue").a("salesforceTdlTransmissionCount", cls13, enumC1586p25).a("salesforceTdsTransmissionCount", cls13, enumC1586p25).a("salesforceMeasuredDate", cls12, new EnumC1586p[0]);
            DynamicRealmObject dynamicRealmObjectK0 = realm.K0("OlcMeasureRealmObject", "ENTRANCE");
            p065v7.f fVar = p065v7.f.a;
            dynamicRealmObjectK0.jn("salesforceTdlTransmissionCount", fVar.Q());
            dynamicRealmObjectK0.jn("salesforceTdsTransmissionCount", fVar.R());
            dynamicRealmObjectK0.in("salesforceMeasuredDate", fVar.P());
            j3++;
        } else {
            str70 = str111;
        }
        if (j3 == 40) {
            AbstractC1502e0 abstractC1502e0E41 = abstractC1514g0Y.e("StandbyPassSelectionTime");
            EnumC1586p enumC1586p26 = EnumC1586p.REQUIRED;
            str71 = str52;
            cls14 = cls4;
            abstractC1514g0Y.e("StandbyPassSelectionTimeResponse").c("selectionTimeList", abstractC1502e0E41.a(str71, cls9, enumC1586p26).a("canIssue", cls14, enumC1586p26).a("nextSelectionTime", cls12, enumC1586p26));
            j3++;
        } else {
            cls14 = cls4;
            str71 = str52;
        }
        if (j3 == 41) {
            AbstractC1502e0 abstractC1502e0G202 = abstractC1514g0Y.g("AuthRealmObject");
            if (abstractC1502e0G202 != null) {
                str72 = str63;
                AbstractC1502e0 abstractC1502e0A132 = abstractC1502e0G202.a("disneyIdAccessToken", cls9, new EnumC1586p[0]);
                if (abstractC1502e0A132 != null && (abstractC1502e0A6 = abstractC1502e0A132.a("disneyIdAccessTokenDeemedExpireDateTime", cls12, new EnumC1586p[0])) != null) {
                    abstractC1502e0A6.w(new AbstractC1502e0.c() { // from class: k8.p
                        @Override // io.realm.AbstractC1502e0.c
                        public final void a(DynamicRealmObject dynamicRealmObject) {
                            E0.n1(dynamicRealmObject);
                        }
                    });
                }
            } else {
                str72 = str63;
            }
            j3++;
        } else {
            str72 = str63;
        }
        if (j3 == 42) {
            str73 = str43;
            AbstractC1502e0 abstractC1502e0G203 = abstractC1514g0Y.g(str73);
            str74 = str33;
            kotlin.jvm.internal.t.d(abstractC1502e0G203, str74);
            AbstractC1502e0 abstractC1502e0C29 = abstractC1514g0Y.e("RadioNodeTokenRealmObject").c("bleIdentifierRealmList", abstractC1502e0G203);
            EnumC1586p enumC1586p27 = EnumC1586p.REQUIRED;
            abstractC1502e0C29.a("expirationDateTime", cls12, enumC1586p27).a("guestOptInPreference", cls14, enumC1586p27);
            j3++;
        } else {
            str73 = str43;
            str74 = str33;
        }
        if (j3 == 43) {
            AbstractC1502e0 abstractC1502e0G204 = abstractC1514g0Y.g("StandbyPassCategory");
            if (abstractC1502e0G204 != null) {
                abstractC1502e0G204.w(new AbstractC1502e0.c() { // from class: k8.q
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.o1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G205 = abstractC1514g0Y.g("StandbyPassMaster");
            if (abstractC1502e0G205 != null) {
                abstractC1502e0G205.w(new AbstractC1502e0.c() { // from class: k8.r
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.p1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G206 = abstractC1514g0Y.g("MeasureMasterByCategory");
            if (abstractC1502e0G206 != null) {
                abstractC1502e0G206.w(new AbstractC1502e0.c() { // from class: k8.s
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.q1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G207 = abstractC1514g0Y.g("MeasureMasterV4");
            if (abstractC1502e0G207 != null) {
                abstractC1502e0G207.w(new AbstractC1502e0.c() { // from class: k8.t
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.r1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G208 = abstractC1514g0Y.g("EntryRequestMaster");
            if (abstractC1502e0G208 != null) {
                abstractC1502e0G208.w(new AbstractC1502e0.c() { // from class: k8.u
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.s1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G209 = abstractC1514g0Y.g("PremierAccessMaster");
            if (abstractC1502e0G209 != null) {
                abstractC1502e0G209.w(new AbstractC1502e0.c() { // from class: k8.v
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.t1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G210 = abstractC1514g0Y.g("ApplicationGeneralMasterResponseV4");
            if (abstractC1502e0G210 != null) {
                abstractC1502e0G210.w(new AbstractC1502e0.c() { // from class: k8.x
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.v1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G211 = abstractC1514g0Y.g("ETagRealmObject");
            if (abstractC1502e0G211 != null) {
                abstractC1502e0G211.w(new AbstractC1502e0.c() { // from class: k8.y
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.w1(dynamicRealmObject);
                    }
                });
            }
            if (abstractC1514g0Y.d("ApplicationGeneralMasterResponseV4")) {
                abstractC1514g0Y.s("ApplicationGeneralMasterResponseV4");
            }
            za.G g2 = za.G.a;
            if (abstractC1514g0Y.d("PremierAccessMaster")) {
                abstractC1514g0Y.s("PremierAccessMaster");
            }
            AbstractC1502e0 abstractC1502e0G212 = abstractC1514g0Y.g("StandbyPassMaster");
            AbstractC1502e0 abstractC1502e0C30 = abstractC1514g0Y.e("PremierAccessMasterV2").c("categories", abstractC1514g0Y.d("PremierAccessMasterByCategory") ? abstractC1514g0Y.g("PremierAccessMasterByCategory") : abstractC1514g0Y.e("PremierAccessMasterByCategory").a("facilityCategoryValue", cls9, EnumC1586p.REQUIRED).a(str64, cls9, new EnumC1586p[0]).a(str68, cls9, new EnumC1586p[0]).a("buttonLabel", cls9, new EnumC1586p[0]));
            AbstractC1502e0 abstractC1502e0G213 = abstractC1514g0Y.g("MeasureMasterV4");
            AbstractC1502e0 abstractC1502e0G214 = abstractC1514g0Y.g("EntryRequestMaster");
            AbstractC1502e0 abstractC1502e0E42 = abstractC1514g0Y.e("ApplicationGeneralMasterResponseV5");
            abstractC1502e0G212.getClass();
            AbstractC1502e0 abstractC1502e0E43 = abstractC1502e0E42.e(str70, abstractC1502e0G212);
            abstractC1502e0G213.getClass();
            AbstractC1502e0 abstractC1502e0E44 = abstractC1502e0E43.e("measure", abstractC1502e0G213);
            abstractC1502e0G214.getClass();
            abstractC1502e0E44.e(str67, abstractC1502e0G214).e(str69, abstractC1502e0C30);
            AbstractC1502e0 abstractC1502e0A133 = abstractC1514g0Y.e("ShowArea").a("showAreaName", cls9, new EnumC1586p[0]).a("showDetailImageUrl", cls9, new EnumC1586p[0]);
            String str125 = str61;
            AbstractC1502e0 abstractC1502e0G215 = abstractC1514g0Y.g(str125);
            if (abstractC1502e0G215 != null) {
                str61 = str125;
                AbstractC1502e0 abstractC1502e0A134 = abstractC1502e0G215.a("showPlaceName", cls9, new EnumC1586p[0]);
                if (abstractC1502e0A134 != null && (abstractC1502e0A5 = abstractC1502e0A134.a("showRunningTime", cls13, new EnumC1586p[0])) != null && (abstractC1502e0U = abstractC1502e0A5.u("showRunningTime", true)) != null) {
                    abstractC1502e0U.c("showAreas", abstractC1502e0A133);
                }
            } else {
                str61 = str125;
            }
            str75 = str58;
            AbstractC1502e0 abstractC1502e0G216 = abstractC1514g0Y.g(str75);
            if (abstractC1502e0G216 != null && (abstractC1502e0A4 = abstractC1502e0G216.a("showRunningTime", cls13, new EnumC1586p[0])) != null) {
                abstractC1502e0A4.u("showRunningTime", true);
            }
            AbstractC1502e0 abstractC1502e0G217 = abstractC1514g0Y.g("LastModifiedRealmObject");
            if (abstractC1502e0G217 != null) {
                abstractC1502e0G217.w(new AbstractC1502e0.c() { // from class: k8.z
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.x1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G218 = abstractC1514g0Y.g(str73);
            kotlin.jvm.internal.t.d(abstractC1502e0G218, str74);
            AbstractC1502e0 abstractC1502e0E45 = abstractC1514g0Y.e("FastPassNonStandardAvailableFacility");
            EnumC1586p enumC1586p28 = EnumC1586p.REQUIRED;
            AbstractC1502e0 abstractC1502e0A135 = abstractC1502e0E45.a("code", cls9, enumC1586p28).a("name", cls9, enumC1586p28).a("facilityCategoryValue", cls9, enumC1586p28).c("images", abstractC1502e0G218).a("thumbnail", cls9, new EnumC1586p[0]).a("parkTypeValue", cls9, enumC1586p28);
            AbstractC1502e0 abstractC1502e0G219 = abstractC1514g0Y.g("FastPassNonStandardV2");
            if (abstractC1502e0G219 != null) {
                abstractC1502e0G219.c("availableFacilityList", abstractC1502e0A135);
            }
            AbstractC1502e0 abstractC1502e0G220 = abstractC1514g0Y.g("SpotlightButton");
            if (abstractC1502e0G220 != null && (abstractC1502e0A3 = abstractC1502e0G220.a(str66, cls9, new EnumC1586p[0])) != null) {
                abstractC1502e0A3.a("facilityCategoryValue", cls9, new EnumC1586p[0]);
            }
            j3++;
        } else {
            str68 = str68;
            cls14 = cls14;
            str75 = str58;
        }
        if (j3 == 44) {
            AbstractC1502e0 abstractC1502e0G221 = abstractC1514g0Y.g("AuthRealmObject");
            if (abstractC1502e0G221 != null && (abstractC1502e0R9 = abstractC1502e0G221.r("disneyIdAccessTokenDeemedExpireDateTime")) != null) {
                abstractC1502e0R9.w(new AbstractC1502e0.c() { // from class: k8.B
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.y1(dynamicRealmObject);
                    }
                });
            }
            j3++;
        }
        if (j3 == 45) {
            AbstractC1502e0 abstractC1502e0G222 = abstractC1514g0Y.g("SmartKeyRealmObject");
            if (abstractC1502e0G222 != null) {
                abstractC1502e0G222.a("buildingCodeValue", cls9, new EnumC1586p[0]);
            }
            j3++;
        }
        if (j3 == 46) {
            AbstractC1502e0 abstractC1502e0G223 = abstractC1514g0Y.g("PhotoImage");
            if (abstractC1502e0G223 != null) {
                abstractC1502e0G223.a("previewVideoUrl", cls9, new EnumC1586p[0]);
            }
            j3++;
        }
        if (j3 == 47) {
            AbstractC1502e0 abstractC1502e0G224 = abstractC1514g0Y.g("PremierAccessAvailableFacility");
            if (abstractC1502e0G224 != null) {
                abstractC1502e0G224.a("originalFacilityCode", cls9, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0G225 = abstractC1514g0Y.g("PremierAccessContent");
            if (abstractC1502e0G225 != null) {
                i3 = 0;
                abstractC1502e0G225.a("premierAccessShowSeatTypeValue", cls9, new EnumC1586p[0]);
            } else {
                i3 = 0;
            }
            AbstractC1502e0 abstractC1502e0G226 = abstractC1514g0Y.g("PremierAccessEntitlement");
            if (abstractC1502e0G226 != null) {
                abstractC1502e0G226.a("seatNumber", cls9, new EnumC1586p[i3]);
            }
            AbstractC1502e0 abstractC1502e0G227 = abstractC1514g0Y.g("PremierAccessFacility");
            if (abstractC1502e0G227 != null) {
                abstractC1502e0G227.a("originalFacilityCode", cls9, EnumC1586p.REQUIRED);
            }
            j3++;
        }
        if (j3 == 48) {
            AbstractC1502e0 abstractC1502e0G228 = abstractC1514g0Y.g("SalesforceNewsRealmObject");
            if (abstractC1502e0G228 != null) {
                abstractC1502e0G228.w(new AbstractC1502e0.c() { // from class: k8.C
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.z1(dynamicRealmObject);
                    }
                });
            }
            j3++;
        }
        if (j3 == 49) {
            if (abstractC1514g0Y.d("GetTicketInfoResponseV4")) {
                abstractC1514g0Y.s("GetTicketInfoResponseV4");
            }
            za.G g3 = za.G.a;
            AbstractC1502e0 abstractC1502e0E46 = abstractC1514g0Y.e("SpecifiedUseDate");
            EnumC1586p enumC1586p29 = EnumC1586p.REQUIRED;
            AbstractC1502e0 abstractC1502e0A136 = abstractC1502e0E46.a("parkTypeValue", cls9, enumC1586p29).a("useDate", cls12, enumC1586p29);
            if (abstractC1514g0Y.g("TicketInfoV3") != null) {
                AbstractC1502e0 abstractC1502e0U42 = abstractC1514g0Y.u("TicketInfoV3", "TicketInfoV4");
                abstractC1502e0U42.c("specifiedUseDates", abstractC1502e0A136);
                cls15 = cls14;
                AbstractC1502e0 abstractC1502e0A137 = abstractC1502e0U42.a("isAdmitted", cls15, new EnumC1586p[0]);
                if (abstractC1502e0A137 != null) {
                    abstractC1502e0A137.u("isAdmitted", true);
                }
                AbstractC1502e0 abstractC1502e0A138 = abstractC1502e0U42.a("isLinkedOtherAccount", cls15, new EnumC1586p[0]);
                if (abstractC1502e0A138 != null) {
                    abstractC1502e0A138.u("isLinkedOtherAccount", true);
                }
                abstractC1502e0U42.r("isOwner");
            } else {
                cls15 = cls14;
                cls13 = cls13;
            }
            abstractC1514g0Y.e("HolidayMasterResponse").d("holidays", cls12);
            j3++;
        } else {
            cls15 = cls14;
            cls13 = cls13;
        }
        if (j3 == 50) {
            AbstractC1502e0 abstractC1502e0G229 = abstractC1514g0Y.g(str73);
            kotlin.jvm.internal.t.d(abstractC1502e0G229, str74);
            abstractC1514g0Y.e("PriorityPassCancelEntitlement").a(str71, cls9, new EnumC1586p[0]).a("entitlementId", cls9, new EnumC1586p[0]);
            AbstractC1502e0 abstractC1502e0G230 = abstractC1514g0Y.g("StandbyPassMaster");
            AbstractC1502e0 abstractC1502e0G231 = abstractC1514g0Y.g("MeasureMasterV4");
            AbstractC1502e0 abstractC1502e0G232 = abstractC1514g0Y.g("EntryRequestMaster");
            AbstractC1502e0 abstractC1502e0G233 = abstractC1514g0Y.g("PremierAccessMasterV2");
            String str126 = str66;
            AbstractC1502e0 abstractC1502e0E47 = abstractC1514g0Y.e("PriorityPassMasterByCategory");
            EnumC1586p enumC1586p30 = EnumC1586p.REQUIRED;
            Class<?> cls23 = cls12;
            String str127 = str68;
            str77 = str127;
            AbstractC1502e0 abstractC1502e0C31 = abstractC1514g0Y.e("PriorityPassMaster").c("categories", abstractC1502e0E47.a("facilityCategoryValue", cls9, enumC1586p30).a(str64, cls9, new EnumC1586p[0]).a(str127, cls9, new EnumC1586p[0]).a("buttonLabel", cls9, new EnumC1586p[0]));
            AbstractC1502e0 abstractC1502e0E48 = abstractC1514g0Y.e("ApplicationGeneralMasterResponseV6");
            abstractC1502e0G230.getClass();
            AbstractC1502e0 abstractC1502e0E49 = abstractC1502e0E48.e(str70, abstractC1502e0G230);
            abstractC1502e0G231.getClass();
            AbstractC1502e0 abstractC1502e0E50 = abstractC1502e0E49.e("measure", abstractC1502e0G231);
            abstractC1502e0G232.getClass();
            AbstractC1502e0 abstractC1502e0E51 = abstractC1502e0E50.e(str67, abstractC1502e0G232);
            abstractC1502e0G233.getClass();
            AbstractC1502e0 abstractC1502e0E52 = abstractC1502e0E51.e(str69, abstractC1502e0G233);
            abstractC1502e0C31.getClass();
            abstractC1502e0E52.e("priorityPass", abstractC1502e0C31);
            AbstractC1502e0 abstractC1502e0U43 = abstractC1514g0Y.u(str61, "AttractionV2");
            if (abstractC1502e0U43 != null) {
                abstractC1502e0U43.a("priorityPass", cls15, enumC1586p30);
            }
            AbstractC1502e0 abstractC1502e0E53 = abstractC1514g0Y.e("FacilitiesResponseV3");
            AbstractC1502e0 abstractC1502e0G234 = abstractC1514g0Y.g("AttractionV2");
            kotlin.jvm.internal.t.d(abstractC1502e0G234, str74);
            String str128 = str72;
            AbstractC1502e0 abstractC1502e0C32 = abstractC1502e0E53.c(str128, abstractC1502e0G234);
            AbstractC1502e0 abstractC1502e0G235 = abstractC1514g0Y.g(str75);
            kotlin.jvm.internal.t.d(abstractC1502e0G235, str74);
            AbstractC1502e0 abstractC1502e0C33 = abstractC1502e0C32.c("entertainments", abstractC1502e0G235);
            String str129 = str22;
            AbstractC1502e0 abstractC1502e0G236 = abstractC1514g0Y.g(str129);
            kotlin.jvm.internal.t.d(abstractC1502e0G236, str74);
            AbstractC1502e0 abstractC1502e0C34 = abstractC1502e0C33.c("greetings", abstractC1502e0G236);
            String str130 = str59;
            AbstractC1502e0 abstractC1502e0G237 = abstractC1514g0Y.g(str130);
            kotlin.jvm.internal.t.d(abstractC1502e0G237, str74);
            AbstractC1502e0 abstractC1502e0C35 = abstractC1502e0C34.c("shops", abstractC1502e0G237);
            AbstractC1502e0 abstractC1502e0G238 = abstractC1514g0Y.g(str57);
            kotlin.jvm.internal.t.d(abstractC1502e0G238, str74);
            AbstractC1502e0 abstractC1502e0C36 = abstractC1502e0C35.c("restaurants", abstractC1502e0G238);
            String str131 = str36;
            AbstractC1502e0 abstractC1502e0G239 = abstractC1514g0Y.g(str131);
            kotlin.jvm.internal.t.d(abstractC1502e0G239, str74);
            AbstractC1502e0 abstractC1502e0C37 = abstractC1502e0C36.c("serviceSpots", abstractC1502e0G239);
            AbstractC1502e0 abstractC1502e0G240 = abstractC1514g0Y.g(str54);
            kotlin.jvm.internal.t.d(abstractC1502e0G240, str74);
            AbstractC1502e0 abstractC1502e0C38 = abstractC1502e0C37.c("hotelSpots", abstractC1502e0G240);
            AbstractC1502e0 abstractC1502e0G241 = abstractC1514g0Y.g("Station");
            kotlin.jvm.internal.t.d(abstractC1502e0G241, str74);
            AbstractC1502e0 abstractC1502e0C39 = abstractC1502e0C38.c("stations", abstractC1502e0G241);
            String str132 = str60;
            AbstractC1502e0 abstractC1502e0G242 = abstractC1514g0Y.g(str132);
            kotlin.jvm.internal.t.d(abstractC1502e0G242, str74);
            abstractC1502e0C39.c("snapPhotos", abstractC1502e0G242);
            str79 = str130;
            cls16 = cls23;
            str76 = str132;
            abstractC1514g0Y.u("AttractionConditionV4", "AttractionConditionV5").a("priorityPassStatusValue", cls9, new EnumC1586p[0]).a("priorityPassStartDateTime", cls16, new EnumC1586p[0]).a("priorityPassEndDateTime", cls16, new EnumC1586p[0]);
            AbstractC1502e0 abstractC1502e0E54 = abstractC1514g0Y.e("FacilityConditionResponseV5");
            AbstractC1502e0 abstractC1502e0G243 = abstractC1514g0Y.g("AttractionConditionV5");
            kotlin.jvm.internal.t.d(abstractC1502e0G243, str74);
            AbstractC1502e0 abstractC1502e0C40 = abstractC1502e0E54.c(str128, abstractC1502e0G243);
            AbstractC1502e0 abstractC1502e0G244 = abstractC1514g0Y.g("EntertainmentConditionV4");
            kotlin.jvm.internal.t.d(abstractC1502e0G244, str74);
            AbstractC1502e0 abstractC1502e0C41 = abstractC1502e0C40.c("entertainments", abstractC1502e0G244);
            AbstractC1502e0 abstractC1502e0G245 = abstractC1514g0Y.g("GreetingConditionV4");
            kotlin.jvm.internal.t.d(abstractC1502e0G245, str74);
            AbstractC1502e0 abstractC1502e0C42 = abstractC1502e0C41.c("greetings", abstractC1502e0G245);
            AbstractC1502e0 abstractC1502e0G246 = abstractC1514g0Y.g("ShopConditionV4");
            kotlin.jvm.internal.t.d(abstractC1502e0G246, str74);
            AbstractC1502e0 abstractC1502e0C43 = abstractC1502e0C42.c("shops", abstractC1502e0G246);
            AbstractC1502e0 abstractC1502e0G247 = abstractC1514g0Y.g("RestaurantConditionV4");
            kotlin.jvm.internal.t.d(abstractC1502e0G247, str74);
            AbstractC1502e0 abstractC1502e0C44 = abstractC1502e0C43.c("restaurants", abstractC1502e0G247);
            AbstractC1502e0 abstractC1502e0G248 = abstractC1514g0Y.g("SnapPhotoConditionV4");
            kotlin.jvm.internal.t.d(abstractC1502e0G248, str74);
            abstractC1502e0C44.c("snapPhotos", abstractC1502e0G248);
            AbstractC1502e0 abstractC1502e0A139 = abstractC1514g0Y.e("PriorityPassSelectionTime").a("canIssue", cls15, enumC1586p30).a(str71, cls9, enumC1586p30).a("nextSelectionTime", cls16, enumC1586p30).a("hasSelectedTdl", cls15, enumC1586p30).a("hasSelectedTds", cls15, enumC1586p30);
            AbstractC1502e0 abstractC1502e0E55 = abstractC1514g0Y.e("PriorityPassBookOfferResponse");
            AbstractC1502e0 abstractC1502e0G249 = abstractC1514g0Y.g("FastPassStandard");
            kotlin.jvm.internal.t.d(abstractC1502e0G249, str74);
            str78 = str131;
            str82 = str51;
            abstractC1502e0E55.e("standard", abstractC1502e0G249).c(str82, abstractC1502e0A139);
            abstractC1514g0Y.e("PriorityPassCancelEntitlementResponse").c(str82, abstractC1502e0A139);
            str84 = str126;
            str81 = str129;
            str85 = str45;
            str83 = str42;
            str80 = str128;
            abstractC1514g0Y.e("PriorityPassFacilityResponse").a("requestId", cls9, new EnumC1586p[0]).c("offers", abstractC1514g0Y.e("PriorityPassOffer").a("offerId", cls9, enumC1586p30).a(str84, cls9, enumC1586p30).a(str85, cls16, enumC1586p30).a(str83, cls16, enumC1586p30).a(str77, cls9, new EnumC1586p[0])).c("unavailableFacilities", abstractC1514g0Y.e("PriorityPassUnavailableFacility").a(str84, cls9, enumC1586p30).a("priorityPassUnavailableStatusValue", cls9, enumC1586p30));
            abstractC1514g0Y.e("PriorityPassOffersResponse").a("hasOfferChanged", cls15, enumC1586p30).a("offerId", cls9, enumC1586p30).a(str84, cls9, enumC1586p30).a(str85, cls16, enumC1586p30).a(str83, cls16, enumC1586p30);
            abstractC1514g0Y.e("PriorityPassSelectionTimeResponse").c(str82, abstractC1502e0A139).c("restrictedTicketNoList", abstractC1502e0G229);
            AbstractC1502e0 abstractC1502e0U44 = abstractC1514g0Y.u("FastPassEntitlementResponseV3", "FastPassEntitlementResponseV4");
            if (abstractC1502e0U44 != null) {
                abstractC1502e0U44.c("priorityPassesSelectionTime", abstractC1502e0A139);
            }
            j3++;
        } else {
            str76 = str60;
            str77 = str68;
            str78 = str36;
            str79 = str59;
            str80 = str72;
            str81 = str22;
            str82 = str51;
            str83 = str42;
            str84 = str66;
            cls16 = cls12;
            str85 = str45;
        }
        String str133 = str73;
        if (j3 == 51) {
            AbstractC1502e0 abstractC1502e0G250 = abstractC1514g0Y.g(str133);
            kotlin.jvm.internal.t.d(abstractC1502e0G250, str74);
            AbstractC1502e0 abstractC1502e0G251 = abstractC1514g0Y.g("AttractionConditionV5");
            if (abstractC1502e0G251 != null) {
                abstractC1502e0G251.r("standbyPassStartDateTime");
            }
            AbstractC1502e0 abstractC1502e0G252 = abstractC1514g0Y.g("AttractionConditionV5");
            if (abstractC1502e0G252 != null) {
                abstractC1502e0G252.r("standbyPassEndDateTime");
            }
            AbstractC1502e0 abstractC1502e0G253 = abstractC1514g0Y.g("AttractionConditionV5");
            if (abstractC1502e0G253 != null) {
                abstractC1502e0G253.r("priorityPassStartDateTime");
            }
            AbstractC1502e0 abstractC1502e0G254 = abstractC1514g0Y.g("AttractionConditionV5");
            if (abstractC1502e0G254 != null) {
                abstractC1502e0G254.r("priorityPassEndDateTime");
            }
            AbstractC1502e0 abstractC1502e0G255 = abstractC1514g0Y.g("PriorityPassOffer");
            if (abstractC1502e0G255 != null) {
                abstractC1502e0G255.c("conflicts", abstractC1502e0G250);
            }
            j3++;
        }
        if (j3 == 52) {
            str87 = str57;
            AbstractC1502e0 abstractC1502e0G256 = abstractC1514g0Y.g(str87);
            if (abstractC1502e0G256 != null) {
                abstractC1502e0G256.a("mobileOrder", cls15, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0E56 = abstractC1514g0Y.e("MobileOrderOrderInfo");
            EnumC1586p enumC1586p31 = EnumC1586p.REQUIRED;
            str86 = str65;
            abstractC1514g0Y.e("MobileOrderGetOrderResponse").c("orderList", abstractC1502e0E56.a("orderId", cls9, enumC1586p31).a(str85, cls16, enumC1586p31).a(str83, cls16, enumC1586p31).a("isEnded", cls15, enumC1586p31).a(str84, cls9, enumC1586p31).a(str47, cls15, enumC1586p31).a(str86, cls9, enumC1586p31));
            AbstractC1502e0 abstractC1502e0G257 = abstractC1514g0Y.g("LastModifiedRealmObject");
            if (abstractC1502e0G257 != null) {
                abstractC1502e0G257.w(new AbstractC1502e0.c() { // from class: k8.D
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.A1(dynamicRealmObject);
                    }
                });
            }
            j3++;
        } else {
            str86 = str65;
            str87 = str57;
        }
        if (j3 == 53) {
            abstractC1514g0Y.e("ApplicationUpdateResponse").a("latest", cls15, EnumC1586p.REQUIRED);
            j3++;
        }
        if (j3 == 54) {
            AbstractC1502e0 abstractC1502e0E57 = abstractC1514g0Y.e("MobileOrderAvailableInfo");
            EnumC1586p enumC1586p32 = EnumC1586p.REQUIRED;
            str88 = str71;
            abstractC1514g0Y.e("MobileOrderAvailableTicketResponse").c("mobileOrderAvailableInfoList", abstractC1502e0E57.a(str88, cls9, enumC1586p32).a("orderableFlag", cls15, enumC1586p32).a("reasonForNotOrdering", cls9, new EnumC1586p[0]));
            j3++;
        } else {
            str88 = str71;
        }
        if (j3 == 55) {
            AbstractC1502e0 abstractC1502e0G258 = abstractC1514g0Y.g("ShowRestaurantReservationV2");
            if (abstractC1502e0G258 != null) {
                abstractC1502e0G258.r("entranceDateTime");
            }
            j3++;
        }
        if (j3 == 56) {
            AbstractC1502e0 abstractC1502e0G259 = abstractC1514g0Y.g(str133);
            kotlin.jvm.internal.t.d(abstractC1502e0G259, str74);
            AbstractC1502e0 abstractC1502e0E58 = abstractC1514g0Y.e("FastPassStandardEntitlementV2");
            EnumC1586p enumC1586p33 = EnumC1586p.REQUIRED;
            AbstractC1502e0 abstractC1502e0A140 = abstractC1514g0Y.u("FastPassStandard", "FastPassStandardV2").a("bookingId", cls9, new EnumC1586p[0]).r("entitlements").c("entitlements", abstractC1502e0E58.a(str88, cls9, enumC1586p33).a("ticketName", cls9, new EnumC1586p[0]).a("ticketAgeTypeValue", cls9, new EnumC1586p[0]).a("ageDivName", cls9, new EnumC1586p[0]).a("entitlementId", cls9, enumC1586p33).a("fastPassUseStatusValue", cls9, enumC1586p33).a("nickname", cls9, new EnumC1586p[0]).a("qrCode", cls9, new EnumC1586p[0]).a("canCancel", cls15, enumC1586p33)).a("standardTypeValue", cls9, enumC1586p33);
            String str134 = str87;
            AbstractC1502e0 abstractC1502e0A141 = abstractC1514g0Y.u("FastPassNonStandardV2", "FastPassNonStandardV3").r("entitlements").c("entitlements", abstractC1514g0Y.u("FastPassNonStandardEntitlementV2", "FastPassNonStandardEntitlementV3")).a("bookingId", cls9, new EnumC1586p[0]).a("refundHtmlText", cls9, new EnumC1586p[0]);
            String str135 = str82;
            AbstractC1502e0 abstractC1502e0C45 = abstractC1514g0Y.u("PremierAccessContent", "PremierAccessContentV2").a("bookingId", cls9, new EnumC1586p[0]).r("entitlements").c("entitlements", abstractC1514g0Y.u("PremierAccessEntitlement", "PremierAccessEntitlementV2"));
            String str136 = str56;
            AbstractC1502e0 abstractC1502e0A142 = abstractC1514g0Y.u("EntertainmentConditionV4", "EntertainmentConditionV6").r(str136).c(str136, abstractC1514g0Y.u("EntertainmentOperatingV4", "EntertainmentOperatingV6").a("passAcceptanceTypeValue", cls9, new EnumC1586p[0])).a("premierAccessStatusValue", cls9, new EnumC1586p[0]);
            AbstractC1502e0 abstractC1502e0A143 = abstractC1514g0Y.u("AttractionConditionV5", "AttractionConditionV6").a("premierAccessStatusValue", cls9, new EnumC1586p[0]);
            AbstractC1502e0 abstractC1502e0C46 = abstractC1514g0Y.e("FSAreaPass").a("areaPassStartDateTime", cls16, enumC1586p33).a("areaPassEndDateTime", cls16, enumC1586p33).a("bookingId", cls9, enumC1586p33).c("entitlements", abstractC1514g0Y.e("FSAreaPassEntitlement").a(str88, cls9, enumC1586p33).a("ticketName", cls9, new EnumC1586p[0]).a("ticketAgeTypeValue", cls9, new EnumC1586p[0]).a("ageDivName", cls9, new EnumC1586p[0]).a("entitlementId", cls9, enumC1586p33).a("fastPassUseStatusValue", cls9, enumC1586p33).a("nickname", cls9, new EnumC1586p[0]).a("qrCode", cls9, new EnumC1586p[0]));
            AbstractC1502e0 abstractC1502e0A144 = abstractC1514g0Y.e("SbpAttractionSelectionTime").a("tdlCanIssue", cls15, enumC1586p33).a("tdsCanIssue", cls15, enumC1586p33).a(str88, cls9, enumC1586p33).a("nextSelectionTime", cls16, enumC1586p33).a("tdlNotIssueReasonText", cls9, new EnumC1586p[0]).a("tdsNotIssueReasonText", cls9, new EnumC1586p[0]);
            AbstractC1502e0 abstractC1502e0C47 = abstractC1514g0Y.e("SbpAttractionOffer").a("offerId", cls9, enumC1586p33).a(str84, cls9, enumC1586p33).a(str77, cls9, new EnumC1586p[0]).a(str85, cls16, enumC1586p33).a(str83, cls16, enumC1586p33).c("conflicts", abstractC1502e0G259);
            AbstractC1502e0 abstractC1502e0A145 = abstractC1514g0Y.e("SbpAttractionUnavailableFacility").a(str84, cls9, enumC1586p33).a("sbpAttractionUnavailableStatusValue", cls9, enumC1586p33);
            AbstractC1502e0 abstractC1502e0A146 = abstractC1514g0Y.e("EntranceLimit").a("name", cls9, enumC1586p33).a("nameKana", cls9, enumC1586p33).a("latitude", cls9, new EnumC1586p[0]).a("longitude", cls9, new EnumC1586p[0]).a(str84, cls9, enumC1586p33);
            AbstractC1502e0 abstractC1502e0E59 = abstractC1514g0Y.e("EntranceLimitInfo");
            AbstractC1502e0 abstractC1502e0A147 = abstractC1502e0E59.a("fsEntranceLimitFlg", cls15, new EnumC1586p[0]);
            if (abstractC1502e0A147 != null) {
                abstractC1502e0A147.u("fsEntranceLimitFlg", true);
            }
            abstractC1514g0Y.e("FastPassUpdateReasonResponse").c("nonStandard", abstractC1502e0A141);
            abstractC1514g0Y.e("SbpAttractionBookOfferResponse").e("standard", abstractC1502e0A140).e("fsAreaPass", abstractC1502e0C46).c(str135, abstractC1502e0A144);
            abstractC1514g0Y.e("SbpAttractionCancelEntitlementResponse").c(str135, abstractC1502e0A144);
            abstractC1514g0Y.e("SbpAttractionFacilityResponse").a("requestId", cls9, new EnumC1586p[0]).c("offers", abstractC1502e0C47).c("unavailableFacilities", abstractC1502e0A145);
            abstractC1514g0Y.e("SbpAttractionOffersResponse").a("hasOfferChanged", cls15, enumC1586p33).a("offerId", cls9, enumC1586p33).a(str84, cls9, enumC1586p33).a(str85, cls16, enumC1586p33).a(str83, cls16, enumC1586p33).a("areaPassStartDateTime", cls16, new EnumC1586p[0]).a("areaPassEndDateTime", cls16, new EnumC1586p[0]);
            abstractC1514g0Y.e("SbpAttractionSelectionTimeResponse").c(str135, abstractC1502e0A144);
            abstractC1514g0Y.u("FastPassEntitlementResponseV4", "FastPassEntitlementResponseV5").r("standards").c("standards", abstractC1502e0A140).r("nonStandards").c("nonStandards", abstractC1502e0A141).r("premierAccesses").c("premierAccesses", abstractC1502e0C45).r(str135).c("fsAreaPasses", abstractC1502e0C46).c("sbpAttractionsSelectionTime", abstractC1502e0A144);
            abstractC1514g0Y.u("FacilitiesResponseV3", "FacilitiesResponseV4").c("entranceLimits", abstractC1502e0A146);
            str96 = str80;
            abstractC1514g0Y.u("FacilityConditionResponseV5", "FacilityConditionResponseV6").r(str96).c(str96, abstractC1502e0A143).r("entertainments").c("entertainments", abstractC1502e0A142);
            abstractC1514g0Y.u("ParkConditionResponse", "ParkConditionResponseV2").e("entranceLimitInfo", abstractC1502e0E59);
            abstractC1514g0Y.u("PriorityPassBookOfferResponse", "PriorityPassBookOfferResponseV2").r("standard").e("standard", abstractC1502e0A140);
            abstractC1514g0Y.u("StandbyPassBookResponse", "StandbyPassBookResponseV3").r("standard").e("standard", abstractC1502e0A140);
            AbstractC1502e0 abstractC1502e0A148 = abstractC1514g0Y.u("TicketInfoV4", "TicketInfoV7").a("fsATicketFlg", cls15, new EnumC1586p[0]);
            if (abstractC1502e0A148 != null) {
                abstractC1502e0A148.u("fsATicketFlg", true);
            }
            AbstractC1502e0 abstractC1502e0G260 = abstractC1514g0Y.g("AttractionV2");
            if (abstractC1502e0G260 != null) {
                str94 = str70;
                abstractC1502e0G260.a(str94, cls15, enumC1586p33);
            } else {
                str94 = str70;
            }
            str95 = str75;
            AbstractC1502e0 abstractC1502e0G261 = abstractC1514g0Y.g(str95);
            if (abstractC1502e0G261 != null) {
                abstractC1502e0G261.a(str94, cls15, enumC1586p33);
            }
            str92 = str81;
            AbstractC1502e0 abstractC1502e0G262 = abstractC1514g0Y.g(str92);
            if (abstractC1502e0G262 != null) {
                abstractC1502e0G262.a(str94, cls15, enumC1586p33);
            }
            str89 = str54;
            AbstractC1502e0 abstractC1502e0G263 = abstractC1514g0Y.g(str89);
            if (abstractC1502e0G263 != null) {
                abstractC1502e0G263.a(str94, cls15, enumC1586p33);
            }
            str87 = str134;
            AbstractC1502e0 abstractC1502e0G264 = abstractC1514g0Y.g(str87);
            if (abstractC1502e0G264 != null) {
                abstractC1502e0G264.a(str94, cls15, enumC1586p33);
            }
            str90 = str78;
            AbstractC1502e0 abstractC1502e0G265 = abstractC1514g0Y.g(str90);
            if (abstractC1502e0G265 != null) {
                abstractC1502e0G265.a(str94, cls15, enumC1586p33);
            }
            str93 = str76;
            AbstractC1502e0 abstractC1502e0G266 = abstractC1514g0Y.g(str93);
            if (abstractC1502e0G266 != null) {
                abstractC1502e0G266.a(str94, cls15, enumC1586p33);
            }
            AbstractC1502e0 abstractC1502e0G267 = abstractC1514g0Y.g("Station");
            if (abstractC1502e0G267 != null) {
                abstractC1502e0G267.a(str94, cls15, enumC1586p33);
            }
            str91 = str79;
            AbstractC1502e0 abstractC1502e0G268 = abstractC1514g0Y.g(str91);
            if (abstractC1502e0G268 != null) {
                abstractC1502e0G268.a(str94, cls15, enumC1586p33);
            }
            j3++;
        } else {
            str89 = str54;
            str90 = str78;
            str91 = str79;
            str92 = str81;
            str93 = str76;
            str94 = str70;
            str95 = str75;
            str96 = str80;
        }
        if (j3 == 57) {
            AbstractC1502e0 abstractC1502e0G269 = abstractC1514g0Y.g("HotelReservationV2");
            if (abstractC1502e0G269 != null) {
                abstractC1502e0G269.r("representativeName");
            }
            j3++;
        }
        if (j3 == 58) {
            AbstractC1502e0 abstractC1502e0U45 = abstractC1514g0Y.u("InformationV3", "InformationV4");
            abstractC1514g0Y.s("InformationResponseV3");
            abstractC1514g0Y.e("InformationResponseV4").c("news", abstractC1502e0U45);
            j3++;
        }
        if (j3 == 59) {
            AbstractC1502e0 abstractC1502e0G270 = abstractC1514g0Y.g("StandbyPassCategory");
            if (abstractC1502e0G270 != null) {
                abstractC1502e0G270.w(new AbstractC1502e0.c() { // from class: k8.E
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.C1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G271 = abstractC1514g0Y.g("StandbyPassMaster");
            if (abstractC1502e0G271 != null) {
                abstractC1502e0G271.w(new AbstractC1502e0.c() { // from class: k8.F
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.D1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G272 = abstractC1514g0Y.g("MeasureMasterByCategory");
            if (abstractC1502e0G272 != null) {
                abstractC1502e0G272.w(new AbstractC1502e0.c() { // from class: k8.G
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.E1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G273 = abstractC1514g0Y.g("MeasureMasterV4");
            if (abstractC1502e0G273 != null) {
                abstractC1502e0G273.w(new AbstractC1502e0.c() { // from class: k8.I
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.F1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G274 = abstractC1514g0Y.g("EntryRequestMaster");
            if (abstractC1502e0G274 != null) {
                abstractC1502e0G274.w(new AbstractC1502e0.c() { // from class: k8.J
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.G1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G275 = abstractC1514g0Y.g("PriorityPassMasterByCategory");
            if (abstractC1502e0G275 != null) {
                abstractC1502e0G275.w(new AbstractC1502e0.c() { // from class: k8.K
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.H1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G276 = abstractC1514g0Y.g("PriorityPassMaster");
            if (abstractC1502e0G276 != null) {
                abstractC1502e0G276.w(new AbstractC1502e0.c() { // from class: k8.L
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.I1(dynamicRealmObject);
                    }
                });
            }
            if (abstractC1514g0Y.d("ApplicationGeneralMasterResponseV6")) {
                abstractC1514g0Y.s("ApplicationGeneralMasterResponseV6");
            }
            za.G g4 = za.G.a;
            if (abstractC1514g0Y.d("ApplicationGeneralMasterResponseV5")) {
                abstractC1514g0Y.s("ApplicationGeneralMasterResponseV5");
            }
            if (abstractC1514g0Y.d("PremierAccessMasterV2")) {
                abstractC1514g0Y.s("PremierAccessMasterV2");
            }
            if (abstractC1514g0Y.d("PremierAccessMasterByCategory")) {
                abstractC1514g0Y.s("PremierAccessMasterByCategory");
            }
            if (abstractC1514g0Y.d("FastPassEntitlementResponseV5")) {
                abstractC1514g0Y.s("FastPassEntitlementResponseV5");
            }
            if (abstractC1514g0Y.d("PremierAccessContentV2")) {
                abstractC1514g0Y.s("PremierAccessContentV2");
            }
            AbstractC1502e0 abstractC1502e0E60 = abstractC1514g0Y.e("PremierAccessOfferOption");
            EnumC1586p enumC1586p34 = EnumC1586p.REQUIRED;
            String str137 = str77;
            AbstractC1502e0 abstractC1502e0C48 = abstractC1514g0Y.e("PremierAccessMasterV3").c("categories", abstractC1514g0Y.e("PremierAccessMasterByCategoryV2").a("facilityCategoryValue", cls9, enumC1586p34).a(str64, cls9, new EnumC1586p[0]).a(str137, cls9, new EnumC1586p[0]).a("buttonLabel", cls9, new EnumC1586p[0]).e("checkBeforeRequest", abstractC1514g0Y.e("PremierAccessCheckBeforeRequest").a("cautionTitle", cls9, new EnumC1586p[0]).a(str137, cls9, new EnumC1586p[0]).a("representationText", cls9, new EnumC1586p[0]).a("limitText", cls9, new EnumC1586p[0]).c("offerOptions", abstractC1502e0E60.a("weight", cls7, enumC1586p34).a("message", cls9, enumC1586p34).a("premierAccessOfferOptionTypeValue", cls9, enumC1586p34))));
            AbstractC1502e0 abstractC1502e0G277 = abstractC1514g0Y.g("StandbyPassMaster");
            AbstractC1502e0 abstractC1502e0G278 = abstractC1514g0Y.g("MeasureMasterV4");
            AbstractC1502e0 abstractC1502e0G279 = abstractC1514g0Y.g("EntryRequestMaster");
            AbstractC1502e0 abstractC1502e0G280 = abstractC1514g0Y.g("PriorityPassMaster");
            AbstractC1502e0 abstractC1502e0E61 = abstractC1514g0Y.e("ApplicationGeneralMasterResponseV7");
            abstractC1502e0G277.getClass();
            AbstractC1502e0 abstractC1502e0E62 = abstractC1502e0E61.e(str94, abstractC1502e0G277);
            abstractC1502e0G278.getClass();
            AbstractC1502e0 abstractC1502e0E63 = abstractC1502e0E62.e("measure", abstractC1502e0G278);
            abstractC1502e0G279.getClass();
            str97 = str67;
            AbstractC1502e0 abstractC1502e0E64 = abstractC1502e0E63.e(str97, abstractC1502e0G279);
            abstractC1502e0C48.getClass();
            AbstractC1502e0 abstractC1502e0E65 = abstractC1502e0E64.e(str69, abstractC1502e0C48);
            abstractC1502e0G280.getClass();
            abstractC1502e0E65.e("priorityPass", abstractC1502e0G280);
            cls17 = cls13;
            AbstractC1502e0 abstractC1502e0U46 = abstractC1514g0Y.e("PremierAccessContentV3").a("startDateTime", cls16, enumC1586p34).a("endDateTime", cls16, enumC1586p34).a("bookingId", cls9, new EnumC1586p[0]).a("operationalDate", cls16, enumC1586p34).a("showStartDateTime", cls16, new EnumC1586p[0]).a("showEndDateTime", cls16, new EnumC1586p[0]).a("premierAccessShowSeatTypeValue", cls9, new EnumC1586p[0]).a("seatAmount", cls17, new EnumC1586p[0]).u("seatAmount", true).a("ticketUseSeatAmount", cls17, new EnumC1586p[0]).u("ticketUseSeatAmount", true).a("additionalSeatAmount", cls17, new EnumC1586p[0]).u("additionalSeatAmount", true);
            AbstractC1502e0 abstractC1502e0G281 = abstractC1514g0Y.g("PremierAccessEntitlementV2");
            abstractC1502e0G281.getClass();
            AbstractC1502e0 abstractC1502e0C49 = abstractC1502e0U46.c("entitlements", abstractC1502e0G281);
            AbstractC1502e0 abstractC1502e0G282 = abstractC1514g0Y.g("PremierAccessAvailableFacility");
            abstractC1502e0G282.getClass();
            str98 = str25;
            AbstractC1502e0 abstractC1502e0A149 = abstractC1502e0C49.e("availableFacility", abstractC1502e0G282).a(str137, cls9, new EnumC1586p[0]).a(str98, cls9, new EnumC1586p[0]).a("premierAccessAreaName", cls9, new EnumC1586p[0]).a("premierAccessAreaAllImageUrl", cls9, new EnumC1586p[0]).a("premierAccessAreaDetailImageUrl", cls9, new EnumC1586p[0]).a("premierAccessAreaLatitude", cls9, new EnumC1586p[0]).a("premierAccessAreaLongitude", cls9, new EnumC1586p[0]);
            AbstractC1502e0 abstractC1502e0A150 = abstractC1514g0Y.e("FastPassEntitlementResponseV6").a("currentDateTime", cls16, enumC1586p34);
            AbstractC1502e0 abstractC1502e0G283 = abstractC1514g0Y.g("FastPassStandardV2");
            abstractC1502e0G283.getClass();
            AbstractC1502e0 abstractC1502e0C50 = abstractC1502e0A150.c("standards", abstractC1502e0G283);
            AbstractC1502e0 abstractC1502e0G284 = abstractC1514g0Y.g("FastPassNonStandardV3");
            abstractC1502e0G284.getClass();
            AbstractC1502e0 abstractC1502e0C51 = abstractC1502e0C50.c("nonStandards", abstractC1502e0G284).c("premierAccesses", abstractC1502e0A149);
            AbstractC1502e0 abstractC1502e0G285 = abstractC1514g0Y.g("FSAreaPass");
            abstractC1502e0G285.getClass();
            AbstractC1502e0 abstractC1502e0C52 = abstractC1502e0C51.c("fsAreaPasses", abstractC1502e0G285);
            AbstractC1502e0 abstractC1502e0G286 = abstractC1514g0Y.g("SbpAttractionSelectionTime");
            abstractC1502e0G286.getClass();
            AbstractC1502e0 abstractC1502e0C53 = abstractC1502e0C52.c("sbpAttractionsSelectionTime", abstractC1502e0G286);
            AbstractC1502e0 abstractC1502e0G287 = abstractC1514g0Y.g("PremierAccessSelectionTime");
            abstractC1502e0G287.getClass();
            AbstractC1502e0 abstractC1502e0C54 = abstractC1502e0C53.c("premierAccessesSelectionTime", abstractC1502e0G287);
            AbstractC1502e0 abstractC1502e0G288 = abstractC1514g0Y.g("PriorityPassSelectionTime");
            abstractC1502e0G288.getClass();
            abstractC1502e0C54.c("priorityPassesSelectionTime", abstractC1502e0G288);
            j3++;
        } else {
            str97 = str67;
            cls17 = cls13;
            str98 = str25;
        }
        if (j3 == 60) {
            AbstractC1502e0 abstractC1502e0G289 = abstractC1514g0Y.g("AttractionV2");
            if (abstractC1502e0G289 != null) {
                abstractC1502e0G289.r("showAreas");
            }
            if (abstractC1514g0Y.d("ShowArea")) {
                abstractC1514g0Y.s("ShowArea");
            }
            za.G g9 = za.G.a;
            AbstractC1502e0 abstractC1502e0G290 = abstractC1514g0Y.g("RestaurantCategory");
            if (abstractC1502e0G290 != null) {
                EnumC1586p enumC1586p35 = EnumC1586p.REQUIRED;
                AbstractC1502e0 abstractC1502e0A151 = abstractC1502e0G290.a("displayFlavor", cls15, enumC1586p35);
                if (abstractC1502e0A151 != null) {
                    abstractC1502e0A151.a("isSnack", cls15, enumC1586p35);
                }
            }
            AbstractC1502e0 abstractC1502e0G291 = abstractC1514g0Y.g("LastModifiedRealmObject");
            if (abstractC1502e0G291 != null) {
                abstractC1502e0G291.w(new AbstractC1502e0.c() { // from class: k8.N
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.K1(dynamicRealmObject);
                    }
                });
            }
            j3++;
        }
        if (j3 == 61) {
            AbstractC1502e0 abstractC1502e0G292 = abstractC1514g0Y.g("Avatar");
            if (abstractC1502e0G292 != null) {
                i2 = 0;
                abstractC1502e0G292.a("animationUrl", cls9, new EnumC1586p[0]);
            } else {
                i2 = 0;
            }
            AbstractC1502e0 abstractC1502e0G293 = abstractC1514g0Y.g("UserInfoRealmObject");
            if (abstractC1502e0G293 != null) {
                abstractC1502e0G293.a("avatarAnimationUrl", cls9, new EnumC1586p[i2]);
            }
            j3++;
        }
        if (j3 == 62) {
            AbstractC1502e0 abstractC1502e0G294 = abstractC1514g0Y.g("ETagRealmObject");
            if (abstractC1502e0G294 != null) {
                abstractC1502e0G294.a("language", cls9, EnumC1586p.REQUIRED);
            }
            j3++;
        }
        if (j3 == 63) {
            AbstractC1502e0 abstractC1502e0G295 = abstractC1514g0Y.g(str87);
            if (abstractC1502e0G295 != null) {
                abstractC1502e0G295.r("products");
            }
            AbstractC1502e0 abstractC1502e0G296 = abstractC1514g0Y.g("RestaurantCategory");
            if (abstractC1502e0G296 != null) {
                abstractC1502e0G296.r("valueEnumValue");
            }
            if (abstractC1514g0Y.d("RestaurantProduct")) {
                abstractC1514g0Y.s("RestaurantProduct");
            }
            za.G g10 = za.G.a;
            j3++;
        }
        if (j3 == 64) {
            if (abstractC1514g0Y.d("PhotoImage")) {
                i = 0;
                abstractC1502e0A2 = abstractC1514g0Y.u("PhotoImage", "PhotoImageV2").a("cancelRidePhotoLink", cls15, new EnumC1586p[0]);
            } else {
                AbstractC1502e0 abstractC1502e0A152 = abstractC1514g0Y.e("PhotoImageV2").a("photoId", cls9, new EnumC1586p[0]);
                EnumC1586p enumC1586p36 = EnumC1586p.REQUIRED;
                i = 0;
                abstractC1502e0A2 = abstractC1502e0A152.a(str98, cls9, enumC1586p36).a("imageWithoutWaterMarkUrl", cls9, new EnumC1586p[0]).a("previewVideoUrl", cls9, new EnumC1586p[0]).a("width", cls17, enumC1586p36).a("height", cls17, enumC1586p36).a("shootingDateTime", cls16, enumC1586p36).a(str84, cls9, enumC1586p36).a("boughtDownLoad", cls15, new EnumC1586p[0]).u("boughtDownLoad", true).a("boughtCd", cls15, new EnumC1586p[0]).u("boughtCd", true).a("downloadUniqueId", cls9, new EnumC1586p[0]).a("downloadImageUrl", cls9, new EnumC1586p[0]).a("downloadOrderDateTime", cls16, new EnumC1586p[0]).a("ridePhotoNumber", cls9, new EnumC1586p[0]).a("expiration", cls15, new EnumC1586p[0]).a("downloadExpiration", cls15, new EnumC1586p[0]).u("downloadExpiration", true).a("expirationDate", cls16, enumC1586p36).a("downloadExpirationDate", cls16, new EnumC1586p[0]).a("cancelRidePhotoLink", cls15, enumC1586p36);
            }
            AbstractC1502e0 abstractC1502e0G297 = abstractC1514g0Y.g("PhotoFacility");
            abstractC1502e0G297.getClass();
            abstractC1502e0G297.a("facilityImage", cls9, new EnumC1586p[i]);
            abstractC1514g0Y.e("PhotoGetPhotosResponseV2").c("photos", abstractC1502e0A2).c("facilities", abstractC1502e0G297);
            abstractC1514g0Y.s("PhotoGetPhotosResponse");
            abstractC1514g0Y.s("PhotoRideDecideResponse");
            abstractC1514g0Y.s("PhotoRideConfirmResponse");
            AbstractC1502e0 abstractC1502e0G298 = abstractC1514g0Y.g("AttractionV2");
            if (abstractC1502e0G298 != null) {
                abstractC1502e0G298.a("autoRidePhotoLink", cls15, EnumC1586p.REQUIRED);
            }
            AbstractC1502e0 abstractC1502e0G299 = abstractC1514g0Y.g("LastModifiedRealmObject");
            if (abstractC1502e0G299 != null) {
                abstractC1502e0G299.w(new AbstractC1502e0.c() { // from class: k8.O
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.M1(dynamicRealmObject);
                    }
                });
            }
            j3++;
        }
        if (j3 == 65) {
            if (abstractC1514g0Y.d("PriorityPassFacilityResponse")) {
                abstractC1514g0Y.s("PriorityPassFacilityResponse");
            }
            za.G g11 = za.G.a;
            if (abstractC1514g0Y.d("PriorityPassUnavailableFacility")) {
                abstractC1514g0Y.s("PriorityPassUnavailableFacility");
            }
            if (abstractC1514g0Y.d("SbpAttractionFacilityResponse")) {
                abstractC1514g0Y.s("SbpAttractionFacilityResponse");
            }
            if (abstractC1514g0Y.d("SbpAttractionUnavailableFacility")) {
                abstractC1514g0Y.s("SbpAttractionUnavailableFacility");
            }
            j3++;
        }
        if (j3 == 66) {
            AbstractC1502e0 abstractC1502e0G300 = abstractC1514g0Y.g("FacilitiesResponseV4");
            if (abstractC1502e0G300 != null) {
                abstractC1502e0G300.r("entranceLimits");
            }
            AbstractC1502e0 abstractC1502e0G301 = abstractC1514g0Y.g("FastPassEntitlementResponseV6");
            if (abstractC1502e0G301 != null) {
                abstractC1502e0G301.r("fsAreaPasses");
            }
            AbstractC1502e0 abstractC1502e0G302 = abstractC1514g0Y.g("ParkConditionResponseV2");
            if (abstractC1502e0G302 != null) {
                abstractC1502e0G302.r("entranceLimitInfo");
            }
            AbstractC1502e0 abstractC1502e0G303 = abstractC1514g0Y.g("SbpAttractionBookOfferResponse");
            if (abstractC1502e0G303 != null) {
                abstractC1502e0G303.r("fsAreaPass");
            }
            AbstractC1502e0 abstractC1502e0G304 = abstractC1514g0Y.g("SbpAttractionOffersResponse");
            if (abstractC1502e0G304 != null && (abstractC1502e0R8 = abstractC1502e0G304.r("areaPassStartDateTime")) != null) {
                abstractC1502e0R8.r("areaPassEndDateTime");
            }
            AbstractC1502e0 abstractC1502e0G305 = abstractC1514g0Y.g("PremierAccessOfferV2");
            if (abstractC1502e0G305 != null && (abstractC1502e0R7 = abstractC1502e0G305.r("areaPassStartDateTime")) != null) {
                abstractC1502e0R7.r("areaPassEndDateTime");
            }
            AbstractC1502e0 abstractC1502e0G306 = abstractC1514g0Y.g("PremierAccessCheckoutAuthorizeResponseV3");
            if (abstractC1502e0G306 != null) {
                abstractC1502e0G306.r("fsAreaPass");
            }
            AbstractC1502e0 abstractC1502e0G307 = abstractC1514g0Y.g("PremierAccessAuthorizeResponseV4");
            if (abstractC1502e0G307 != null) {
                abstractC1502e0G307.r("fsAreaPass");
            }
            if (abstractC1514g0Y.d("EntranceLimit")) {
                abstractC1514g0Y.s("EntranceLimit");
            }
            za.G g12 = za.G.a;
            if (abstractC1514g0Y.d("EntranceLimitInfo")) {
                abstractC1514g0Y.s("EntranceLimitInfo");
            }
            if (abstractC1514g0Y.d("FSAreaPass")) {
                abstractC1514g0Y.s("FSAreaPass");
            }
            if (abstractC1514g0Y.d("FSAreaPassEntitlement")) {
                abstractC1514g0Y.s("FSAreaPassEntitlement");
            }
            j3++;
        }
        if (j3 == 67) {
            abstractC1514g0Y.u("ApplicationGeneralMasterResponseV7", "ApplicationGeneralMasterResponseV8").r(str97).e(str97, abstractC1514g0Y.u("EntryRequestMaster", "EntryRequestMasterV2").a("characterGreetingDisplayFlg", cls15, EnumC1586p.REQUIRED));
            AbstractC1502e0 abstractC1502e0G308 = abstractC1514g0Y.g("StandbyPassCategory");
            if (abstractC1502e0G308 != null) {
                abstractC1502e0G308.w(new AbstractC1502e0.c() { // from class: k8.P
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.O1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G309 = abstractC1514g0Y.g("StandbyPassMaster");
            if (abstractC1502e0G309 != null) {
                abstractC1502e0G309.w(new AbstractC1502e0.c() { // from class: k8.Q
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.P1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G310 = abstractC1514g0Y.g("MeasureMasterByCategory");
            if (abstractC1502e0G310 != null) {
                abstractC1502e0G310.w(new AbstractC1502e0.c() { // from class: k8.S
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.Q1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G311 = abstractC1514g0Y.g("MeasureMasterV4");
            if (abstractC1502e0G311 != null) {
                abstractC1502e0G311.w(new AbstractC1502e0.c() { // from class: k8.U
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.R1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G312 = abstractC1514g0Y.g("EntryRequestMasterV2");
            if (abstractC1502e0G312 != null) {
                abstractC1502e0G312.w(new AbstractC1502e0.c() { // from class: k8.V
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.S1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G313 = abstractC1514g0Y.g("PriorityPassMasterByCategory");
            if (abstractC1502e0G313 != null) {
                abstractC1502e0G313.w(new AbstractC1502e0.c() { // from class: k8.W
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.T1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G314 = abstractC1514g0Y.g("PriorityPassMaster");
            if (abstractC1502e0G314 != null) {
                abstractC1502e0G314.w(new AbstractC1502e0.c() { // from class: k8.X
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.U1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G315 = abstractC1514g0Y.g("PremierAccessOfferOption");
            if (abstractC1502e0G315 != null) {
                abstractC1502e0G315.w(new AbstractC1502e0.c() { // from class: k8.Y
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.V1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G316 = abstractC1514g0Y.g("PremierAccessCheckBeforeRequest");
            if (abstractC1502e0G316 != null) {
                abstractC1502e0G316.w(new AbstractC1502e0.c() { // from class: k8.a0
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.W1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G317 = abstractC1514g0Y.g("PremierAccessMasterByCategoryV2");
            if (abstractC1502e0G317 != null) {
                abstractC1502e0G317.w(new AbstractC1502e0.c() { // from class: k8.b0
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.X1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G318 = abstractC1514g0Y.g("PremierAccessMasterV3");
            if (abstractC1502e0G318 != null) {
                abstractC1502e0G318.w(new AbstractC1502e0.c() { // from class: k8.c0
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.Z1(dynamicRealmObject);
                    }
                });
            }
            AbstractC1502e0 abstractC1502e0G319 = abstractC1514g0Y.g("ApplicationGeneralMasterResponseV8");
            if (abstractC1502e0G319 != null) {
                abstractC1502e0G319.w(new AbstractC1502e0.c() { // from class: k8.d0
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.a2(dynamicRealmObject);
                    }
                });
            }
            j3++;
        }
        if (j3 == 68) {
            String str138 = str10;
            AbstractC1502e0 abstractC1502e0W4 = abstractC1514g0Y.u("CameramanCondition", "CameramanConditionV2").r(str101).c(str101, abstractC1514g0Y.u("CameramanOperating", "CameramanOperatingV2").r(str138).a("operatingStatusV2Value", cls9, new EnumC1586p[0]).w(new AbstractC1502e0.c() { // from class: k8.f0
                @Override // io.realm.AbstractC1502e0.c
                public final void a(DynamicRealmObject dynamicRealmObject) {
                    E0.b2(dynamicRealmObject);
                }
            })).w(new AbstractC1502e0.c() { // from class: k8.g0
                @Override // io.realm.AbstractC1502e0.c
                public final void a(DynamicRealmObject dynamicRealmObject) {
                    E0.c2(dynamicRealmObject);
                }
            });
            String str139 = str17;
            AbstractC1502e0 abstractC1502e0W5 = abstractC1514g0Y.u("AttractionConditionV6", "AttractionConditionV7").r(str101).c(str101, abstractC1514g0Y.u("AttractionConditionOperatingV4", "AttractionConditionOperatingV5").r(str138).a("operatingStatusV2Value", cls9, new EnumC1586p[0]).w(new AbstractC1502e0.c() { // from class: k8.h0
                @Override // io.realm.AbstractC1502e0.c
                public final void a(DynamicRealmObject dynamicRealmObject) {
                    E0.d2(dynamicRealmObject);
                }
            })).r(str139).e(str139, abstractC1502e0W4).w(new AbstractC1502e0.c() { // from class: k8.i0
                @Override // io.realm.AbstractC1502e0.c
                public final void a(DynamicRealmObject dynamicRealmObject) {
                    E0.e2(dynamicRealmObject);
                }
            });
            AbstractC1502e0 abstractC1502e0G320 = abstractC1514g0Y.g("AttractionV2");
            String str140 = str55;
            if (abstractC1502e0G320 != null && (abstractC1502e0R6 = abstractC1502e0G320.r(str140)) != null) {
                str101 = str56;
                abstractC1502e0R6.e(str140, abstractC1502e0W5);
            }
            str101 = str56;
            str101 = str56;
            AbstractC1502e0 abstractC1502e0W6 = abstractC1514g0Y.u("EntertainmentConditionV6", "EntertainmentConditionV7").r(str101).c(str101, abstractC1514g0Y.u("EntertainmentOperatingV6", "EntertainmentOperatingV7").r(str138).a("operatingStatusV2Value", cls9, new EnumC1586p[0]).w(new AbstractC1502e0.c() { // from class: k8.j0
                @Override // io.realm.AbstractC1502e0.c
                public final void a(DynamicRealmObject dynamicRealmObject) {
                    E0.f2(dynamicRealmObject);
                }
            })).w(new AbstractC1502e0.c() { // from class: k8.k0
                @Override // io.realm.AbstractC1502e0.c
                public final void a(DynamicRealmObject dynamicRealmObject) {
                    E0.g2(dynamicRealmObject);
                }
            });
            AbstractC1502e0 abstractC1502e0G321 = abstractC1514g0Y.g(str95);
            if (abstractC1502e0G321 != null && (abstractC1502e0R5 = abstractC1502e0G321.r(str140)) != null) {
                abstractC1502e0R5.e(str140, abstractC1502e0W6);
            }
            AbstractC1502e0 abstractC1502e0W7 = abstractC1514g0Y.u("GreetingConditionV4", "GreetingConditionV5").r(str101).c(str101, abstractC1514g0Y.u("GreetingOperatingV4", "GreetingOperatingV5").r(str138).a("operatingStatusV2Value", cls9, new EnumC1586p[0]).w(new AbstractC1502e0.c() { // from class: k8.m0
                @Override // io.realm.AbstractC1502e0.c
                public final void a(DynamicRealmObject dynamicRealmObject) {
                    E0.h2(dynamicRealmObject);
                }
            })).r(str139).e(str139, abstractC1502e0W4).w(new AbstractC1502e0.c() { // from class: k8.n0
                @Override // io.realm.AbstractC1502e0.c
                public final void a(DynamicRealmObject dynamicRealmObject) {
                    E0.i2(dynamicRealmObject);
                }
            });
            AbstractC1502e0 abstractC1502e0G322 = abstractC1514g0Y.g(str92);
            if (abstractC1502e0G322 != null && (abstractC1502e0R4 = abstractC1502e0G322.r(str140)) != null) {
                abstractC1502e0R4.e(str140, abstractC1502e0W7);
            }
            AbstractC1502e0 abstractC1502e0W8 = abstractC1514g0Y.u("RestaurantConditionV4", "RestaurantConditionV5").r(str101).c(str101, abstractC1514g0Y.u("RestaurantOperatingV4", "RestaurantOperatingV5").r(str138).a("operatingStatusV2Value", cls9, new EnumC1586p[0]).w(new AbstractC1502e0.c() { // from class: k8.o0
                @Override // io.realm.AbstractC1502e0.c
                public final void a(DynamicRealmObject dynamicRealmObject) {
                    E0.J0(dynamicRealmObject);
                }
            })).w(new AbstractC1502e0.c() { // from class: k8.q0
                @Override // io.realm.AbstractC1502e0.c
                public final void a(DynamicRealmObject dynamicRealmObject) {
                    E0.K0(dynamicRealmObject);
                }
            });
            AbstractC1502e0 abstractC1502e0G323 = abstractC1514g0Y.g(str87);
            if (abstractC1502e0G323 != null && (abstractC1502e0R3 = abstractC1502e0G323.r(str140)) != null) {
                abstractC1502e0R3.e(str140, abstractC1502e0W8);
            }
            AbstractC1502e0 abstractC1502e0W9 = abstractC1514g0Y.u("SnapPhotoConditionV4", "SnapPhotoConditionV5").r(str101).c(str101, abstractC1514g0Y.u("SnapPhotoOperatingV4", "SnapPhotoOperatingV5").r(str138).a("operatingStatusV2Value", cls9, new EnumC1586p[0]).w(new AbstractC1502e0.c() { // from class: k8.r0
                @Override // io.realm.AbstractC1502e0.c
                public final void a(DynamicRealmObject dynamicRealmObject) {
                    E0.L0(dynamicRealmObject);
                }
            })).r(str139).e(str139, abstractC1502e0W4).w(new AbstractC1502e0.c() { // from class: k8.s0
                @Override // io.realm.AbstractC1502e0.c
                public final void a(DynamicRealmObject dynamicRealmObject) {
                    E0.M0(dynamicRealmObject);
                }
            });
            String str141 = str93;
            AbstractC1502e0 abstractC1502e0G324 = abstractC1514g0Y.g(str141);
            if (abstractC1502e0G324 != null && (abstractC1502e0R2 = abstractC1502e0G324.r(str140)) != null) {
                abstractC1502e0R2.e(str140, abstractC1502e0W9);
            }
            str93 = str141;
            AbstractC1502e0 abstractC1502e0W10 = abstractC1514g0Y.u("ShopConditionV4", "ShopConditionV5").r(str101).c(str101, abstractC1514g0Y.u("ShopConditionOperatingV4", "ShopConditionOperatingV5").r(str138).a("operatingStatusV2Value", cls9, new EnumC1586p[0]).w(new AbstractC1502e0.c() { // from class: k8.t0
                @Override // io.realm.AbstractC1502e0.c
                public final void a(DynamicRealmObject dynamicRealmObject) {
                    E0.N0(dynamicRealmObject);
                }
            })).r(str139).e(str139, abstractC1502e0W4).w(new AbstractC1502e0.c() { // from class: k8.u0
                @Override // io.realm.AbstractC1502e0.c
                public final void a(DynamicRealmObject dynamicRealmObject) {
                    E0.O0(dynamicRealmObject);
                }
            });
            str99 = str91;
            AbstractC1502e0 abstractC1502e0G325 = abstractC1514g0Y.g(str99);
            if (abstractC1502e0G325 != null && (abstractC1502e0R = abstractC1502e0G325.r(str140)) != null) {
                abstractC1502e0R.e(str140, abstractC1502e0W10);
            }
            if (abstractC1514g0Y.d("FacilityConditionResponseV6")) {
                abstractC1514g0Y.s("FacilityConditionResponseV6");
            }
            za.G g13 = za.G.a;
            abstractC1514g0Y.e("FacilityConditionResponseV7").c(str96, abstractC1502e0W5).c("entertainments", abstractC1502e0W6).c("greetings", abstractC1502e0W7).c("shops", abstractC1502e0W10).c("restaurants", abstractC1502e0W8).c("snapPhotos", abstractC1502e0W9);
            AbstractC1502e0 abstractC1502e0U47 = abstractC1514g0Y.u("ParkSchedule", "ParkScheduleV2");
            EnumC1586p enumC1586p37 = EnumC1586p.REQUIRED;
            AbstractC1502e0 abstractC1502e0W11 = abstractC1502e0U47.a("earlyEntryFlg", cls15, enumC1586p37).w(new AbstractC1502e0.c() { // from class: k8.v0
                @Override // io.realm.AbstractC1502e0.c
                public final void a(DynamicRealmObject dynamicRealmObject) {
                    E0.P0(dynamicRealmObject);
                }
            });
            AbstractC1502e0 abstractC1502e0G326 = abstractC1514g0Y.g("TicketSaleCondition");
            if (abstractC1502e0G326 != null) {
                abstractC1502e0G326.w(new AbstractC1502e0.c() { // from class: k8.w0
                    @Override // io.realm.AbstractC1502e0.c
                    public final void a(DynamicRealmObject dynamicRealmObject) {
                        E0.Q0(dynamicRealmObject);
                    }
                });
            }
            abstractC1514g0Y.u("ParkConditionResponseV2", "ParkConditionResponseV3").r("schedules").c("schedules", abstractC1502e0W11).a("outsideParkOpenFlg", cls15, enumC1586p37).w(new AbstractC1502e0.c() { // from class: k8.y0
                @Override // io.realm.AbstractC1502e0.c
                public final void a(DynamicRealmObject dynamicRealmObject) {
                    E0.R0(dynamicRealmObject);
                }
            });
            j3++;
        } else {
            str99 = str91;
        }
        if (j3 == 69) {
            Class<?> cls24 = cls17;
            AbstractC1502e0 abstractC1502e0U48 = abstractC1514g0Y.e("HotelRoomGuideRouteStep").a("hotelGuideSignValue", cls9, new EnumC1586p[0]).a("description", cls9, new EnumC1586p[0]).a(str100, cls9, new EnumC1586p[0]).a("thumbnailImageUrl", cls9, new EnumC1586p[0]).a("floor", cls24, new EnumC1586p[0]).u("floor", true);
            EnumC1586p enumC1586p38 = EnumC1586p.REQUIRED;
            AbstractC1502e0 abstractC1502e0A153 = abstractC1514g0Y.e("HotelRoomGuideRoute").a("startPoint", cls9, enumC1586p38).c("routeSteps", abstractC1502e0U48.a("weight", cls24, enumC1586p38)).a("weight", cls24, enumC1586p38);
            AbstractC1502e0 abstractC1502e0G327 = abstractC1514g0Y.g("SmartKeyRealmObject");
            if (abstractC1502e0G327 != null) {
                str100 = str98;
                abstractC1502e0G327.c("hotelRoomGuideRoutes", abstractC1502e0A153);
            }
            str100 = str98;
            j3++;
        }
        if (j3 == 70) {
            AbstractC1502e0 abstractC1502e0G328 = abstractC1514g0Y.g("AttractionV2");
            String str142 = str38;
            if (abstractC1502e0G328 != null) {
                abstractC1502e0G328.r(str142);
            }
            AbstractC1502e0 abstractC1502e0G329 = abstractC1514g0Y.g(str95);
            if (abstractC1502e0G329 != null) {
                abstractC1502e0G329.r(str142);
            }
            AbstractC1502e0 abstractC1502e0G330 = abstractC1514g0Y.g(str92);
            if (abstractC1502e0G330 != null) {
                abstractC1502e0G330.r(str142);
            }
            AbstractC1502e0 abstractC1502e0G331 = abstractC1514g0Y.g(str89);
            if (abstractC1502e0G331 != null) {
                abstractC1502e0G331.r(str142);
            }
            AbstractC1502e0 abstractC1502e0G332 = abstractC1514g0Y.g(str87);
            if (abstractC1502e0G332 != null) {
                abstractC1502e0G332.r(str142);
            }
            AbstractC1502e0 abstractC1502e0G333 = abstractC1514g0Y.g(str90);
            if (abstractC1502e0G333 != null) {
                abstractC1502e0G333.r(str142);
            }
            AbstractC1502e0 abstractC1502e0G334 = abstractC1514g0Y.g(str99);
            if (abstractC1502e0G334 != null) {
                abstractC1502e0G334.r(str142);
            }
            AbstractC1502e0 abstractC1502e0G335 = abstractC1514g0Y.g(str93);
            if (abstractC1502e0G335 != null) {
                abstractC1502e0G335.r(str142);
            }
            AbstractC1502e0 abstractC1502e0G336 = abstractC1514g0Y.g("Station");
            if (abstractC1502e0G336 != null) {
                abstractC1502e0G336.r(str142);
            }
            AbstractC1502e0 abstractC1502e0G337 = abstractC1514g0Y.g("Area");
            if (abstractC1502e0G337 != null && (abstractC1502e0A = abstractC1502e0G337.a("isOutsidePark", cls15, new EnumC1586p[0])) != null) {
                abstractC1502e0A.u("isOutsidePark", true);
            }
            j3++;
        }
        if (j3 == 71) {
            AbstractC1502e0 abstractC1502e0G338 = abstractC1514g0Y.g("Accessibility");
            if (abstractC1502e0G338 != null) {
                abstractC1502e0G338.t("typeEnumValue", "accessibilityTypeValue");
            }
            AbstractC1502e0 abstractC1502e0G339 = abstractC1514g0Y.g("AvailablePark");
            if (abstractC1502e0G339 != null) {
                abstractC1502e0G339.t("availableParkTypeEnumValue", "availableParkTypeValue");
            }
            AbstractC1502e0 abstractC1502e0G340 = abstractC1514g0Y.g("EntertainmentType");
            if (abstractC1502e0G340 != null) {
                abstractC1502e0G340.t("valueEnumValue", "entertainmentTypeValueValue");
            }
            AbstractC1502e0 abstractC1502e0G341 = abstractC1514g0Y.g("EventProgramType");
            if (abstractC1502e0G341 != null) {
                abstractC1502e0G341.t("valueEnumValue", "eventProgramTypeValueValue");
            }
            AbstractC1502e0 abstractC1502e0G342 = abstractC1514g0Y.g("FacilityFilter");
            if (abstractC1502e0G342 != null) {
                abstractC1502e0G342.t("conditionEnumValue", "facilityFilterConditionTypeValue");
            }
            AbstractC1502e0 abstractC1502e0G343 = abstractC1514g0Y.g("FacilityFilterGroup");
            if (abstractC1502e0G343 != null) {
                abstractC1502e0G343.t("typeEnumValue", "facilityFilterGroupTypeValue");
            }
            AbstractC1502e0 abstractC1502e0G344 = abstractC1514g0Y.g("RestaurantType");
            if (abstractC1502e0G344 != null) {
                abstractC1502e0G344.t("valueEnumValue", "restaurantTypeValueValue");
            }
            AbstractC1502e0 abstractC1502e0G345 = abstractC1514g0Y.g("Restriction");
            if (abstractC1502e0G345 != null) {
                abstractC1502e0G345.t("typeEnumValue", "restrictionTypeValue");
            }
            AbstractC1502e0 abstractC1502e0G346 = abstractC1514g0Y.g("ServiceSpotType");
            if (abstractC1502e0G346 != null) {
                abstractC1502e0G346.t("valueEnumValue", "serviceSpotTypeValueValue");
            }
            j3++;
        }
        if (j3 == 72) {
            AbstractC1502e0 abstractC1502e0G347 = abstractC1514g0Y.g("SalesforceNewsRealmObject");
            if (abstractC1502e0G347 != null) {
                abstractC1502e0G347.t(str86, "processValue");
                abstractC1514g0Y.u("SalesforceNewsRealmObject", "PushNotificationNewsRealmObject");
            }
            if (abstractC1514g0Y.d("OlcMeasureRealmObject")) {
                abstractC1514g0Y.s("OlcMeasureRealmObject");
            }
            if (abstractC1514g0Y.d("PushNotificationNewsRealmObject")) {
                Calendar calendar = Calendar.getInstance();
                calendar.set(2026, 6, 1, 0, 0, 0);
                calendar.set(14, 0);
                realm.L0("PushNotificationNewsRealmObject").I("notifyDate", calendar.getTime()).w().a();
            }
        }
    }
}
