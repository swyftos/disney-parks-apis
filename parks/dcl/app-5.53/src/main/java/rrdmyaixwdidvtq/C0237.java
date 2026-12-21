package rrdmyaixwdidvtq;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class C0237 {

    /* JADX INFO: renamed from: П041F041F041F041FП041F, reason: contains not printable characters */
    private static int f906041F041F041F041F041F = 0;

    /* JADX INFO: renamed from: П041FП041F041FП041F, reason: contains not printable characters */
    private static List<AbstractC0241> f907041F041F041F041F = null;

    /* JADX INFO: renamed from: ПП041F041F041FП041F, reason: contains not printable characters */
    private static List<AbstractC0244> f908041F041F041F041F = null;

    /* JADX INFO: renamed from: ППП041F041FП041F, reason: contains not printable characters */
    public static boolean f909041F041F041F = true;

    /* JADX INFO: renamed from: ППППП041F041F, reason: contains not printable characters */
    private static char[] f910041F041F = null;

    /* JADX INFO: renamed from: Ѧ04660466ѦѦ04660466, reason: contains not printable characters */
    public static int f9110466046604660466 = 1;

    /* JADX INFO: renamed from: ѦѦ04660466Ѧ04660466, reason: contains not printable characters */
    public static int f9120466046604660466 = 0;

    /* JADX INFO: renamed from: ѦѦ0466ѦѦ04660466, reason: contains not printable characters */
    public static int f913046604660466 = 84;

    /* JADX INFO: renamed from: ѦѦѦ0466Ѧ04660466, reason: contains not printable characters */
    public static int f914046604660466 = 2;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζζζζπζ, reason: contains not printable characters */
    public static class C0238 extends AbstractC0241 {

        /* JADX INFO: renamed from: А04100410А0410А0410, reason: contains not printable characters */
        public static int f9150410041004100410 = 2;

        /* JADX INFO: renamed from: АА0410А0410А0410, reason: contains not printable characters */
        public static int f916041004100410 = 1;

        /* JADX INFO: renamed from: А0410А04100410А0410, reason: contains not printable characters */
        public static int m27840410041004100410() {
            return 2;
        }

        /* JADX INFO: renamed from: А0410АА0410А0410, reason: contains not printable characters */
        public static int m2785041004100410() {
            return 11;
        }

        /* JADX INFO: renamed from: ААА04100410А0410, reason: contains not printable characters */
        public static int m2786041004100410() {
            return 0;
        }

        @Override // rrdmyaixwdidvtq.C0237.AbstractC0241
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472, reason: contains not printable characters */
        public String mo2787047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0313 c0313 = new C0313(str);
            int i = 0;
            while (c0313.m31230472047204720472()) {
                if (((m2785041004100410() + f916041004100410) * m2785041004100410()) % m27840410041004100410() != m2786041004100410()) {
                    f916041004100410 = 71;
                }
                int iM3124047204720472 = c0313.m3124047204720472();
                AbstractC0312 abstractC0312M311904720472047204720472 = AbstractC0312.m311904720472047204720472(iM3124047204720472);
                iArr[i] = abstractC0312M311904720472047204720472.mo275604720472047204720472(abstractC0312M311904720472047204720472.mo275904720472(iM3124047204720472) + (c ^ i));
                i++;
            }
            String str2 = new String(iArr, 0, i);
            int iM2785041004100410 = m2785041004100410();
            if ((iM2785041004100410 * (f916041004100410 + iM2785041004100410)) % f9150410041004100410 != 0) {
                f916041004100410 = 13;
            }
            return str2;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζζζπζζ, reason: contains not printable characters */
    public static class C0239 extends AbstractC0244 {

        /* JADX INFO: renamed from: Й0419Й04190419ЙЙ, reason: contains not printable characters */
        public static int f917041904190419 = 1;

        /* JADX INFO: renamed from: ЙЙ041904190419ЙЙ, reason: contains not printable characters */
        public static int f918041904190419 = 2;

        /* JADX INFO: renamed from: ЙЙЙ04190419ЙЙ, reason: contains not printable characters */
        public static int f91904190419 = 14;

        @Override // rrdmyaixwdidvtq.C0237.AbstractC0244
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472, reason: contains not printable characters */
        public String mo27880472047204720472(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            C0313 c0313 = new C0313(str);
            int i = f91904190419;
            if ((i * (f917041904190419 + i)) % f918041904190419 != 0) {
                f91904190419 = 9;
                f917041904190419 = 85;
            }
            int i2 = 0;
            while (c0313.m31230472047204720472()) {
                int iM3124047204720472 = c0313.m3124047204720472();
                AbstractC0312 abstractC0312M311904720472047204720472 = AbstractC0312.m311904720472047204720472(iM3124047204720472);
                int iMo275904720472 = abstractC0312M311904720472047204720472.mo275904720472(iM3124047204720472);
                int i3 = f91904190419;
                if ((i3 * (f917041904190419 + i3)) % f918041904190419 != 0) {
                    f91904190419 = 62;
                    f917041904190419 = 15;
                }
                iArr[i2] = abstractC0312M311904720472047204720472.mo275604720472047204720472((iMo275904720472 + (c + i2)) - c2);
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζζζππζ, reason: contains not printable characters */
    public static class C0240 extends AbstractC0241 {

        /* JADX INFO: renamed from: А04100410АААА, reason: contains not printable characters */
        public static int f92004100410 = 1;

        /* JADX INFO: renamed from: А0410ААААА, reason: contains not printable characters */
        public static int f9210410 = 67;

        /* JADX INFO: renamed from: АА0410АААА, reason: contains not printable characters */
        public static int f9220410 = 0;

        /* JADX INFO: renamed from: ААА0410ААА, reason: contains not printable characters */
        public static int f9230410 = 2;

        /* JADX INFO: renamed from: А0410А0410ААА, reason: contains not printable characters */
        public static int m278904100410() {
            return 39;
        }

        /* JADX INFO: renamed from: АА04100410ААА, reason: contains not printable characters */
        public static int m279004100410() {
            return 0;
        }

        @Override // rrdmyaixwdidvtq.C0237.AbstractC0241
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo2787047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0313 c0313 = new C0313(str);
            int i = 0;
            while (c0313.m31230472047204720472()) {
                int iM3124047204720472 = c0313.m3124047204720472();
                AbstractC0312 abstractC0312M311904720472047204720472 = AbstractC0312.m311904720472047204720472(iM3124047204720472);
                int iMo275904720472 = abstractC0312M311904720472047204720472.mo275904720472(iM3124047204720472);
                int i2 = c + c;
                int i3 = f9210410;
                if (((f92004100410 + i3) * i3) % f9230410 != m279004100410()) {
                    f9210410 = m278904100410();
                    f9220410 = m278904100410();
                }
                iArr[i] = abstractC0312M311904720472047204720472.mo275604720472047204720472(iMo275904720472 + i2 + i);
                i++;
                int i4 = f9210410;
                if (((f92004100410 + i4) * i4) % f9230410 != f9220410) {
                    f9210410 = m278904100410();
                    f9220410 = 66;
                }
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζζπζπζ, reason: contains not printable characters */
    public static abstract class AbstractC0241 {
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public abstract String mo2787047204720472(String str, char c);
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζζππζζ, reason: contains not printable characters */
    public static class C0242 extends AbstractC0244 {

        /* JADX INFO: renamed from: А0410А0410041004100410, reason: contains not printable characters */
        public static int f92404100410041004100410 = 0;

        /* JADX INFO: renamed from: АА04100410041004100410, reason: contains not printable characters */
        public static int f92504100410041004100410 = 1;

        /* JADX INFO: renamed from: ААА0410041004100410, reason: contains not printable characters */
        public static int f9260410041004100410 = 70;

        /* JADX INFO: renamed from: Й0419ЙЙЙЙЙ, reason: contains not printable characters */
        public static int f9270419 = 2;

        /* JADX INFO: renamed from: Й04190419ЙЙЙЙ, reason: contains not printable characters */
        public static int m279104190419() {
            return 2;
        }

        /* JADX INFO: renamed from: ЙЙ0419ЙЙЙЙ, reason: contains not printable characters */
        public static int m27920419() {
            return 17;
        }

        @Override // rrdmyaixwdidvtq.C0237.AbstractC0244
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472 */
        public String mo27880472047204720472(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            C0313 c0313 = new C0313(str);
            int i = 0;
            while (c0313.m31230472047204720472()) {
                int iM3124047204720472 = c0313.m3124047204720472();
                AbstractC0312 abstractC0312M311904720472047204720472 = AbstractC0312.m311904720472047204720472(iM3124047204720472);
                int iMo275904720472 = abstractC0312M311904720472047204720472.mo275904720472(iM3124047204720472);
                int i2 = f9260410041004100410;
                if ((i2 * (f92504100410041004100410 + i2)) % m279104190419() != 0) {
                    f9260410041004100410 = 1;
                    f92404100410041004100410 = m27920419();
                }
                int i3 = C0237.m27790472047204720472()[i % C0237.m27790472047204720472().length] ^ ((c + c) + (i * c2));
                int i4 = f9260410041004100410;
                if (((f92504100410041004100410 + i4) * i4) % f9270419 != f92404100410041004100410) {
                    f9260410041004100410 = m27920419();
                    f92404100410041004100410 = m27920419();
                }
                iArr[i] = abstractC0312M311904720472047204720472.mo275604720472047204720472(iMo275904720472 + i3);
                i++;
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζπζζπζ, reason: contains not printable characters */
    public static class C0243 extends AbstractC0244 {

        /* JADX INFO: renamed from: А04100410ААА0410, reason: contains not printable characters */
        public static int f928041004100410 = 80;

        /* JADX INFO: renamed from: ААА0410АА0410, reason: contains not printable characters */
        public static int f92904100410 = 1;

        /* JADX INFO: renamed from: АААААА0410, reason: contains not printable characters */
        public static int f9300410;

        /* JADX INFO: renamed from: А04100410041004100410А, reason: contains not printable characters */
        public static int m279304100410041004100410() {
            return 3;
        }

        /* JADX INFO: renamed from: А0410АААА0410, reason: contains not printable characters */
        public static int m279404100410() {
            return 1;
        }

        /* JADX INFO: renamed from: АА0410ААА0410, reason: contains not printable characters */
        public static int m279504100410() {
            return 2;
        }

        @Override // rrdmyaixwdidvtq.C0237.AbstractC0244
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472 */
        public String mo27880472047204720472(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            C0313 c0313 = new C0313(str);
            int i = 0;
            while (c0313.m31230472047204720472()) {
                int iM3124047204720472 = c0313.m3124047204720472();
                AbstractC0312 abstractC0312M311904720472047204720472 = AbstractC0312.m311904720472047204720472(iM3124047204720472);
                int iMo275904720472 = abstractC0312M311904720472047204720472.mo275904720472(iM3124047204720472);
                int iM279304100410041004100410 = (m279304100410041004100410() + m279404100410()) * m279304100410041004100410();
                int iM279504100410 = m279504100410();
                int i2 = f928041004100410;
                if ((i2 * (f92904100410 + i2)) % m279504100410() != 0) {
                    f928041004100410 = m279304100410041004100410();
                    f9300410 = 60;
                }
                if (iM279304100410041004100410 % iM279504100410 != f9300410) {
                    f9300410 = m279304100410041004100410();
                }
                iArr[i] = abstractC0312M311904720472047204720472.mo275604720472047204720472((iMo275904720472 - (c + i)) + c2);
                i++;
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζπζπζζ, reason: contains not printable characters */
    public static abstract class AbstractC0244 {
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472 */
        public abstract String mo27880472047204720472(String str, char c, char c2);
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζππζζζ, reason: contains not printable characters */
    public static class C0245 extends AbstractC0241 {

        /* JADX INFO: renamed from: Й041904190419Й0419Й, reason: contains not printable characters */
        public static int f9310419041904190419 = 2;

        /* JADX INFO: renamed from: Й0419Й0419Й0419Й, reason: contains not printable characters */
        public static int f932041904190419 = 7;

        /* JADX INFO: renamed from: ЙЙ04190419Й0419Й, reason: contains not printable characters */
        public static int f933041904190419 = 1;

        /* JADX INFO: renamed from: Й0419ЙЙ04190419Й, reason: contains not printable characters */
        public static int m2796041904190419() {
            return 2;
        }

        /* JADX INFO: renamed from: ЙЙЙЙ04190419Й, reason: contains not printable characters */
        public static int m279704190419() {
            return 20;
        }

        @Override // rrdmyaixwdidvtq.C0237.AbstractC0241
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo2787047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0313 c0313 = new C0313(str);
            int i = 0;
            while (c0313.m31230472047204720472()) {
                int iM3124047204720472 = c0313.m3124047204720472();
                int i2 = f932041904190419;
                if ((i2 * (f933041904190419 + i2)) % f9310419041904190419 != 0) {
                    f932041904190419 = 73;
                    f933041904190419 = m279704190419();
                }
                AbstractC0312 abstractC0312M311904720472047204720472 = AbstractC0312.m311904720472047204720472(iM3124047204720472);
                iArr[i] = abstractC0312M311904720472047204720472.mo275604720472047204720472(abstractC0312M311904720472047204720472.mo275904720472(iM3124047204720472) - (c ^ i));
                i++;
            }
            String str2 = new String(iArr, 0, i);
            int i3 = f932041904190419;
            if ((i3 * (f933041904190419 + i3)) % m2796041904190419() != 0) {
                f932041904190419 = m279704190419();
                f933041904190419 = m279704190419();
            }
            return str2;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζππζπζ, reason: contains not printable characters */
    public static class C0246 extends AbstractC0244 {

        /* JADX INFO: renamed from: А0410041004100410АА, reason: contains not printable characters */
        public static int f9340410041004100410 = 0;

        /* JADX INFO: renamed from: А04100410АА0410А, reason: contains not printable characters */
        public static int f935041004100410 = 2;

        /* JADX INFO: renamed from: АА041004100410АА, reason: contains not printable characters */
        public static int f936041004100410 = 9;

        /* JADX INFO: renamed from: ААААА0410А, reason: contains not printable characters */
        public static int f9370410 = 1;

        /* JADX INFO: renamed from: А0410ААА0410А, reason: contains not printable characters */
        public static int m279804100410() {
            return 2;
        }

        /* JADX INFO: renamed from: АА0410АА0410А, reason: contains not printable characters */
        public static int m279904100410() {
            return 77;
        }

        @Override // rrdmyaixwdidvtq.C0237.AbstractC0244
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472 */
        public String mo27880472047204720472(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            C0313 c0313 = new C0313(str);
            int i = 0;
            while (c0313.m31230472047204720472()) {
                int iM3124047204720472 = c0313.m3124047204720472();
                AbstractC0312 abstractC0312M311904720472047204720472 = AbstractC0312.m311904720472047204720472(iM3124047204720472);
                iArr[i] = abstractC0312M311904720472047204720472.mo275604720472047204720472(abstractC0312M311904720472047204720472.mo275904720472(iM3124047204720472) - (C0237.m27790472047204720472()[i % C0237.m27790472047204720472().length] ^ ((i * c2) + c)));
                i++;
                int i2 = f936041004100410;
                if (((f9370410 + i2) * i2) % m279804100410() != f9340410041004100410) {
                    f936041004100410 = 17;
                    f9340410041004100410 = m279904100410();
                    int i3 = f936041004100410;
                    if ((i3 * (f9370410 + i3)) % f935041004100410 != 0) {
                        f936041004100410 = 32;
                        f9340410041004100410 = m279904100410();
                    }
                }
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζπππζζ, reason: contains not printable characters */
    public static class C0247 extends AbstractC0241 {

        /* JADX INFO: renamed from: А04100410АА04100410, reason: contains not printable characters */
        public static int f9380410041004100410 = 1;

        /* JADX INFO: renamed from: А0410А0410А04100410, reason: contains not printable characters */
        public static int f9390410041004100410 = 1;

        /* JADX INFO: renamed from: АА04100410А04100410, reason: contains not printable characters */
        public static int f9400410041004100410 = 2;

        /* JADX INFO: renamed from: ААА0410А04100410, reason: contains not printable characters */
        public static int f941041004100410;

        /* JADX INFO: renamed from: А041004100410А04100410, reason: contains not printable characters */
        public static int m280004100410041004100410() {
            return 27;
        }

        @Override // rrdmyaixwdidvtq.C0237.AbstractC0241
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo2787047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0313 c0313 = new C0313(str);
            int i = f9380410041004100410;
            if (((f9390410041004100410 + i) * i) % f9400410041004100410 != f941041004100410) {
                f9380410041004100410 = 6;
                f941041004100410 = 77;
            }
            int i2 = 0;
            while (c0313.m31230472047204720472()) {
                int iM3124047204720472 = c0313.m3124047204720472();
                AbstractC0312 abstractC0312M311904720472047204720472 = AbstractC0312.m311904720472047204720472(iM3124047204720472);
                int iMo275904720472 = abstractC0312M311904720472047204720472.mo275904720472(iM3124047204720472);
                int i3 = f9380410041004100410;
                if ((i3 * (f9390410041004100410 + i3)) % f9400410041004100410 != 0) {
                    f9380410041004100410 = m280004100410041004100410();
                    f941041004100410 = 80;
                }
                iArr[i2] = abstractC0312M311904720472047204720472.mo275604720472047204720472(iMo275904720472 + c + c + c + i2);
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$ππζζζπζ, reason: contains not printable characters */
    public static class C0248 extends AbstractC0241 {

        /* JADX INFO: renamed from: А041004100410АА0410, reason: contains not printable characters */
        public static int f9420410041004100410 = 2;

        /* JADX INFO: renamed from: А0410А0410АА0410, reason: contains not printable characters */
        public static int f943041004100410 = 97;

        /* JADX INFO: renamed from: АА04100410АА0410, reason: contains not printable characters */
        public static int f944041004100410 = 1;

        /* JADX INFO: renamed from: АААА0410А0410, reason: contains not printable characters */
        public static int m280104100410() {
            return 2;
        }

        @Override // rrdmyaixwdidvtq.C0237.AbstractC0241
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo2787047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0313 c0313 = new C0313(str);
            int i = f943041004100410;
            if ((i * (f944041004100410 + i)) % f9420410041004100410 != 0) {
                f943041004100410 = m280104100410();
                f944041004100410 = m280104100410();
                int iM280104100410 = m280104100410();
                if ((iM280104100410 * (f944041004100410 + iM280104100410)) % f9420410041004100410 != 0) {
                    f943041004100410 = 52;
                    f944041004100410 = 19;
                }
            }
            int i2 = 0;
            while (c0313.m31230472047204720472()) {
                int iM3124047204720472 = c0313.m3124047204720472();
                AbstractC0312 abstractC0312M311904720472047204720472 = AbstractC0312.m311904720472047204720472(iM3124047204720472);
                iArr[i2] = abstractC0312M311904720472047204720472.mo275604720472047204720472(abstractC0312M311904720472047204720472.mo275904720472(iM3124047204720472) - (((c + c) + c) + i2));
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$ππζζπζζ, reason: contains not printable characters */
    public static class C0249 extends AbstractC0244 {

        /* JADX INFO: renamed from: Й0419ЙЙ0419ЙЙ, reason: contains not printable characters */
        public static int f94504190419 = 1;

        /* JADX INFO: renamed from: ЙЙ0419Й0419ЙЙ, reason: contains not printable characters */
        public static int f94604190419 = 2;

        /* JADX INFO: renamed from: ЙЙЙЙ0419ЙЙ, reason: contains not printable characters */
        public static int f9470419 = 95;

        /* JADX INFO: renamed from: Й04190419Й0419ЙЙ, reason: contains not printable characters */
        public static int m2802041904190419() {
            return 16;
        }

        @Override // rrdmyaixwdidvtq.C0237.AbstractC0244
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472 */
        public String mo27880472047204720472(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            C0313 c0313 = new C0313(str);
            int i = 0;
            while (c0313.m31230472047204720472()) {
                int iM3124047204720472 = c0313.m3124047204720472();
                AbstractC0312 abstractC0312M311904720472047204720472 = AbstractC0312.m311904720472047204720472(iM3124047204720472);
                int iMo275604720472047204720472 = abstractC0312M311904720472047204720472.mo275604720472047204720472(abstractC0312M311904720472047204720472.mo275904720472(iM3124047204720472) - ((i * c2) ^ c));
                int i2 = f9470419;
                if ((i2 * (f94504190419 + i2)) % f94604190419 != 0) {
                    f9470419 = m2802041904190419();
                    f94504190419 = 67;
                }
                iArr[i] = iMo275604720472047204720472;
                i++;
                int i3 = f9470419;
                if ((i3 * (f94504190419 + i3)) % f94604190419 != 0) {
                    f9470419 = 72;
                    f94504190419 = m2802041904190419();
                }
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$ππζζππζ, reason: contains not printable characters */
    public static class C0250 extends AbstractC0241 {

        /* JADX INFO: renamed from: Ѧ0466Ѧ0466046604660466, reason: contains not printable characters */
        public static int f94804660466046604660466 = 2;

        /* JADX INFO: renamed from: ѦѦ0466Ѧ046604660466, reason: contains not printable characters */
        public static int f9490466046604660466 = 41;

        /* JADX INFO: renamed from: ѦѦѦ0466046604660466, reason: contains not printable characters */
        public static int f9500466046604660466 = 1;

        /* JADX INFO: renamed from: Ѧ04660466Ѧ046604660466, reason: contains not printable characters */
        public static int m280304660466046604660466() {
            return 0;
        }

        /* JADX INFO: renamed from: ѦѦ04660466046604660466, reason: contains not printable characters */
        public static int m280404660466046604660466() {
            return 4;
        }

        @Override // rrdmyaixwdidvtq.C0237.AbstractC0241
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo2787047204720472(String str, char c) {
            int length = str.length();
            int i = f9490466046604660466;
            if (((f9500466046604660466 + i) * i) % f94804660466046604660466 != m280304660466046604660466()) {
                f9490466046604660466 = m280404660466046604660466();
                f9500466046604660466 = 27;
            }
            int[] iArr = new int[length];
            int i2 = f9490466046604660466;
            if ((i2 * (f9500466046604660466 + i2)) % f94804660466046604660466 != 0) {
                f9490466046604660466 = m280404660466046604660466();
                f9500466046604660466 = 27;
            }
            C0313 c0313 = new C0313(str);
            int i3 = 0;
            while (c0313.m31230472047204720472()) {
                int iM3124047204720472 = c0313.m3124047204720472();
                AbstractC0312 abstractC0312M311904720472047204720472 = AbstractC0312.m311904720472047204720472(iM3124047204720472);
                iArr[i3] = abstractC0312M311904720472047204720472.mo275604720472047204720472(abstractC0312M311904720472047204720472.mo275904720472(iM3124047204720472) - (C0237.m27790472047204720472()[i3 % C0237.m27790472047204720472().length] ^ (c + i3)));
                i3++;
            }
            return new String(iArr, 0, i3);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$ππζπζπζ, reason: contains not printable characters */
    public static class C0251 extends AbstractC0244 {

        /* JADX INFO: renamed from: А041004100410А0410А, reason: contains not printable characters */
        public static int f9510410041004100410 = 2;

        /* JADX INFO: renamed from: А0410А0410А0410А, reason: contains not printable characters */
        public static int f952041004100410 = 0;

        /* JADX INFO: renamed from: АА04100410А0410А, reason: contains not printable characters */
        public static int f953041004100410 = 1;

        /* JADX INFO: renamed from: ААА0410А0410А, reason: contains not printable characters */
        public static int f95404100410 = 82;

        /* JADX INFO: renamed from: АААА04100410А, reason: contains not printable characters */
        public static int m280504100410() {
            return 48;
        }

        @Override // rrdmyaixwdidvtq.C0237.AbstractC0244
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472 */
        public String mo27880472047204720472(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            C0313 c0313 = new C0313(str);
            int i = 0;
            while (c0313.m31230472047204720472()) {
                int i2 = f95404100410;
                if (((f953041004100410 + i2) * i2) % f9510410041004100410 != f952041004100410) {
                    f95404100410 = 88;
                    f952041004100410 = m280504100410();
                }
                int iM3124047204720472 = c0313.m3124047204720472();
                AbstractC0312 abstractC0312M311904720472047204720472 = AbstractC0312.m311904720472047204720472(iM3124047204720472);
                iArr[i] = abstractC0312M311904720472047204720472.mo275604720472047204720472((abstractC0312M311904720472047204720472.mo275904720472(iM3124047204720472) - (c + i)) - c2);
                i++;
                int i3 = f95404100410;
                if ((i3 * (f953041004100410 + i3)) % f9510410041004100410 != 0) {
                    f95404100410 = m280504100410();
                    f952041004100410 = 31;
                }
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$ππζππζζ, reason: contains not printable characters */
    public static class C0252 extends AbstractC0241 {

        /* JADX INFO: renamed from: А0410АА041004100410, reason: contains not printable characters */
        public static int f9550410041004100410 = 1;

        /* JADX INFO: renamed from: АА0410А041004100410, reason: contains not printable characters */
        public static int f9560410041004100410 = 2;

        /* JADX INFO: renamed from: АААА041004100410, reason: contains not printable characters */
        public static int f957041004100410 = 56;

        /* JADX INFO: renamed from: А04100410А041004100410, reason: contains not printable characters */
        public static int m280604100410041004100410() {
            return 24;
        }

        @Override // rrdmyaixwdidvtq.C0237.AbstractC0241
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo2787047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0313 c0313 = new C0313(str);
            int i = f957041004100410;
            if ((i * (f9550410041004100410 + i)) % f9560410041004100410 != 0) {
                f957041004100410 = 51;
                f9550410041004100410 = m280604100410041004100410();
            }
            int i2 = 0;
            while (c0313.m31230472047204720472()) {
                int iM3124047204720472 = c0313.m3124047204720472();
                AbstractC0312 abstractC0312M311904720472047204720472 = AbstractC0312.m311904720472047204720472(iM3124047204720472);
                iArr[i2] = abstractC0312M311904720472047204720472.mo275604720472047204720472(abstractC0312M311904720472047204720472.mo275904720472(iM3124047204720472) - ((c + c) + i2));
                i2++;
                int i3 = f957041004100410;
                if ((i3 * (f9550410041004100410 + i3)) % f9560410041004100410 != 0) {
                    f957041004100410 = 53;
                    f9550410041004100410 = m280604100410041004100410();
                }
            }
            return new String(iArr, 0, i2);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πππζζπζ, reason: contains not printable characters */
    public static class C0253 extends AbstractC0244 {

        /* JADX INFO: renamed from: А04100410А04100410А, reason: contains not printable characters */
        public static int f9580410041004100410 = 1;

        /* JADX INFO: renamed from: А0410А041004100410А, reason: contains not printable characters */
        public static int f9590410041004100410 = 43;

        /* JADX INFO: renamed from: АА0410А04100410А, reason: contains not printable characters */
        public static int f960041004100410 = 0;

        /* JADX INFO: renamed from: ААА041004100410А, reason: contains not printable characters */
        public static int f961041004100410 = 2;

        /* JADX INFO: renamed from: А0410АА04100410А, reason: contains not printable characters */
        public static int m2807041004100410() {
            return 79;
        }

        /* JADX INFO: renamed from: АА0410041004100410А, reason: contains not printable characters */
        public static int m28080410041004100410() {
            return 0;
        }

        @Override // rrdmyaixwdidvtq.C0237.AbstractC0244
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472 */
        public String mo27880472047204720472(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            C0313 c0313 = new C0313(str);
            int i = 0;
            while (c0313.m31230472047204720472()) {
                int iM3124047204720472 = c0313.m3124047204720472();
                AbstractC0312 abstractC0312M311904720472047204720472 = AbstractC0312.m311904720472047204720472(iM3124047204720472);
                int iMo275604720472047204720472 = abstractC0312M311904720472047204720472.mo275604720472047204720472(abstractC0312M311904720472047204720472.mo275904720472(iM3124047204720472) + ((i * c2) ^ c));
                int i2 = f9590410041004100410;
                if (((f9580410041004100410 + i2) * i2) % f961041004100410 != m28080410041004100410()) {
                    f9590410041004100410 = 12;
                    f960041004100410 = m2807041004100410();
                }
                iArr[i] = iMo275604720472047204720472;
                i++;
                if (((m2807041004100410() + f9580410041004100410) * m2807041004100410()) % f961041004100410 != f960041004100410) {
                    f960041004100410 = 29;
                }
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πππζπζζ, reason: contains not printable characters */
    public static class C0254 extends AbstractC0244 {

        /* JADX INFO: renamed from: Й041904190419ЙЙЙ, reason: contains not printable characters */
        public static int f962041904190419 = 2;

        /* JADX INFO: renamed from: Й0419Й0419ЙЙЙ, reason: contains not printable characters */
        public static int f96304190419 = 0;

        /* JADX INFO: renamed from: ЙЙ04190419ЙЙЙ, reason: contains not printable characters */
        public static int f96404190419 = 1;

        /* JADX INFO: renamed from: ЙЙЙ0419ЙЙЙ, reason: contains not printable characters */
        public static int f9650419 = 27;

        @Override // rrdmyaixwdidvtq.C0237.AbstractC0244
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472 */
        public String mo27880472047204720472(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            C0313 c0313 = new C0313(str);
            int i = 0;
            while (c0313.m31230472047204720472()) {
                int iM3124047204720472 = c0313.m3124047204720472();
                int i2 = f9650419;
                if ((i2 * (f96404190419 + i2)) % f962041904190419 != 0) {
                    f9650419 = 19;
                    f96304190419 = 1;
                }
                AbstractC0312 abstractC0312M311904720472047204720472 = AbstractC0312.m311904720472047204720472(iM3124047204720472);
                iArr[i] = abstractC0312M311904720472047204720472.mo275604720472047204720472(abstractC0312M311904720472047204720472.mo275904720472(iM3124047204720472) + c + i + c2);
                i++;
                int i3 = f9650419;
                if (((f96404190419 + i3) * i3) % f962041904190419 != f96304190419) {
                    f9650419 = 55;
                    f96304190419 = 56;
                }
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$ππππζζζ, reason: contains not printable characters */
    public static class C0255 extends AbstractC0241 {

        /* JADX INFO: renamed from: Й0419041904190419ЙЙ, reason: contains not printable characters */
        public static int f9660419041904190419 = 46;

        /* JADX INFO: renamed from: Й04190419ЙЙ0419Й, reason: contains not printable characters */
        public static int f967041904190419 = 0;

        /* JADX INFO: renamed from: Й0419ЙЙЙ0419Й, reason: contains not printable characters */
        public static int f96804190419 = 2;

        /* JADX INFO: renamed from: ЙЙЙЙЙ0419Й, reason: contains not printable characters */
        public static int f9690419 = 1;

        /* JADX INFO: renamed from: ЙЙ0419ЙЙ0419Й, reason: contains not printable characters */
        public static int m280904190419() {
            return 59;
        }

        /* JADX INFO: renamed from: ЙЙЙ0419Й0419Й, reason: contains not printable characters */
        public static int m281004190419() {
            return 2;
        }

        @Override // rrdmyaixwdidvtq.C0237.AbstractC0241
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo2787047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0313 c0313 = new C0313(str);
            int i = f9660419041904190419;
            if ((i * (f9690419 + i)) % f96804190419 != 0) {
                f9660419041904190419 = 5;
                f9690419 = m280904190419();
            }
            int i2 = 0;
            while (c0313.m31230472047204720472()) {
                int iM3124047204720472 = c0313.m3124047204720472();
                AbstractC0312 abstractC0312M311904720472047204720472 = AbstractC0312.m311904720472047204720472(iM3124047204720472);
                int iMo275904720472 = abstractC0312M311904720472047204720472.mo275904720472(iM3124047204720472);
                int i3 = f9660419041904190419;
                if (((f9690419 + i3) * i3) % m281004190419() != f967041904190419) {
                    f9660419041904190419 = 85;
                    f967041904190419 = 37;
                }
                iArr[i2] = abstractC0312M311904720472047204720472.mo275604720472047204720472(iMo275904720472 + c + i2);
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$ππππζπζ, reason: contains not printable characters */
    public static class C0256 extends AbstractC0241 {

        /* JADX INFO: renamed from: А041004100410ААА, reason: contains not printable characters */
        public static int f970041004100410 = 96;

        /* JADX INFO: renamed from: А04100410А0410АА, reason: contains not printable characters */
        public static int f971041004100410 = 0;

        /* JADX INFO: renamed from: А0410АА0410АА, reason: contains not printable characters */
        public static int f97204100410 = 2;

        /* JADX INFO: renamed from: АААА0410АА, reason: contains not printable characters */
        public static int f9730410 = 1;

        /* JADX INFO: renamed from: А0410А04100410АА, reason: contains not printable characters */
        public static int m2811041004100410() {
            return 2;
        }

        /* JADX INFO: renamed from: АА0410А0410АА, reason: contains not printable characters */
        public static int m281204100410() {
            return 23;
        }

        /* JADX INFO: renamed from: ААА04100410АА, reason: contains not printable characters */
        public static int m281304100410() {
            return 1;
        }

        @Override // rrdmyaixwdidvtq.C0237.AbstractC0241
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo2787047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0313 c0313 = new C0313(str);
            int i = 0;
            while (c0313.m31230472047204720472()) {
                int iM3124047204720472 = c0313.m3124047204720472();
                AbstractC0312 abstractC0312M311904720472047204720472 = AbstractC0312.m311904720472047204720472(iM3124047204720472);
                int iMo275904720472 = abstractC0312M311904720472047204720472.mo275904720472(iM3124047204720472);
                int i2 = c + i;
                if (((f970041004100410 + m281304100410()) * f970041004100410) % m2811041004100410() != f971041004100410) {
                    f970041004100410 = m281204100410();
                    f971041004100410 = m281204100410();
                }
                iArr[i] = abstractC0312M311904720472047204720472.mo275604720472047204720472(iMo275904720472 - i2);
                i++;
                int i3 = f970041004100410;
                if ((i3 * (f9730410 + i3)) % f97204100410 != 0) {
                    f970041004100410 = 43;
                    f9730410 = m281204100410();
                }
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πππππζζ, reason: contains not printable characters */
    public static class C0257 extends AbstractC0241 {

        /* JADX INFO: renamed from: А0410041004100410А0410, reason: contains not printable characters */
        public static int f97404100410041004100410 = 1;

        /* JADX INFO: renamed from: АА041004100410А0410, reason: contains not printable characters */
        public static int f9750410041004100410 = 71;

        /* JADX INFO: renamed from: АА0410АА04100410, reason: contains not printable characters */
        public static int f976041004100410 = 0;

        /* JADX INFO: renamed from: ААААА04100410, reason: contains not printable characters */
        public static int f97704100410 = 2;

        /* JADX INFO: renamed from: А0410ААА04100410, reason: contains not printable characters */
        public static int m2814041004100410() {
            return 19;
        }

        @Override // rrdmyaixwdidvtq.C0237.AbstractC0241
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo2787047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0313 c0313 = new C0313(str);
            int i = 0;
            while (true) {
                int i2 = f9750410041004100410;
                if (((f97404100410041004100410 + i2) * i2) % f97704100410 != f976041004100410) {
                    f9750410041004100410 = 42;
                    f976041004100410 = m2814041004100410();
                }
                if (!c0313.m31230472047204720472()) {
                    return new String(iArr, 0, i);
                }
                int iM3124047204720472 = c0313.m3124047204720472();
                AbstractC0312 abstractC0312M311904720472047204720472 = AbstractC0312.m311904720472047204720472(iM3124047204720472);
                int i3 = f9750410041004100410;
                if ((i3 * (f97404100410041004100410 + i3)) % f97704100410 != 0) {
                    f9750410041004100410 = m2814041004100410();
                    f97404100410041004100410 = m2814041004100410();
                }
                iArr[i] = abstractC0312M311904720472047204720472.mo275604720472047204720472(abstractC0312M311904720472047204720472.mo275904720472(iM3124047204720472) + (C0237.m27790472047204720472()[i % C0237.m27790472047204720472().length] ^ ((c + c) + i)));
                i++;
            }
        }
    }

    static {
        if (((f913046604660466 + m27750466046604660466()) * f913046604660466) % f914046604660466 != f9120466046604660466) {
            f913046604660466 = m27740466046604660466();
            f9120466046604660466 = m27740466046604660466();
            int iM27740466046604660466 = m27740466046604660466();
            if ((iM27740466046604660466 * (f9110466046604660466 + iM27740466046604660466)) % f914046604660466 != 0) {
                f913046604660466 = m27740466046604660466();
                f9120466046604660466 = 32;
            }
        }
        f906041F041F041F041F041F = 48;
    }

    /* JADX INFO: renamed from: Ѧ046604660466Ѧ04660466, reason: contains not printable characters */
    public static int m277304660466046604660466() {
        return 2;
    }

    /* JADX INFO: renamed from: Ѧ0466Ѧ0466Ѧ04660466, reason: contains not printable characters */
    public static int m27740466046604660466() {
        return 48;
    }

    /* JADX INFO: renamed from: Ѧ0466ѦѦ046604660466, reason: contains not printable characters */
    public static int m27750466046604660466() {
        return 1;
    }

    /* JADX INFO: renamed from: ѦѦѦѦ046604660466, reason: contains not printable characters */
    public static int m2776046604660466() {
        return 0;
    }

    /* JADX INFO: renamed from: Ѳ047204720472Ѳ04720472, reason: contains not printable characters */
    private static String m277704720472047204720472(String str, char c, char c2) {
        int i = f913046604660466;
        if ((i * (f9110466046604660466 + i)) % f914046604660466 != 0) {
            f913046604660466 = 28;
            f9120466046604660466 = m27740466046604660466();
        }
        m27810472047204720472();
        try {
            AbstractC0241 abstractC0241 = f907041F041F041F041F.get(c2);
            int i2 = f913046604660466;
            if (((f9110466046604660466 + i2) * i2) % f914046604660466 != m2776046604660466()) {
                f913046604660466 = m27740466046604660466();
                f9120466046604660466 = 7;
            }
            return abstractC0241.mo2787047204720472(str, c);
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: Ѳ04720472Ѳ047204720472, reason: contains not printable characters */
    public static String m277804720472047204720472(String str, char c, char c2) {
        int i = f913046604660466;
        int i2 = f9110466046604660466;
        int i3 = f914046604660466;
        if (((i + i2) * i) % i3 != f9120466046604660466) {
            if ((i * (i2 + i)) % i3 != 0) {
                f913046604660466 = m27740466046604660466();
                f9120466046604660466 = m27740466046604660466();
            }
            f913046604660466 = m27740466046604660466();
            f9120466046604660466 = 98;
        }
        return m277704720472047204720472(str, c, c2).intern();
    }

    /* JADX INFO: renamed from: Ѳ0472ѲѲ047204720472, reason: contains not printable characters */
    public static /* synthetic */ char[] m27790472047204720472() {
        if (((m27740466046604660466() + f9110466046604660466) * m27740466046604660466()) % f914046604660466 != f9120466046604660466) {
            f913046604660466 = m27740466046604660466();
            f9120466046604660466 = m27740466046604660466();
        }
        return f910041F041F;
    }

    /* JADX INFO: renamed from: ѲѲ04720472Ѳ04720472, reason: contains not printable characters */
    public static void m27800472047204720472(int i) {
        int i2 = f913046604660466;
        if (((f9110466046604660466 + i2) * i2) % f914046604660466 != f9120466046604660466) {
            f913046604660466 = 46;
            f9120466046604660466 = m27740466046604660466();
        }
        if (i > 128 || i < 0) {
            i = 0;
        }
        f906041F041F041F041F041F = i;
        int i3 = f913046604660466;
        if ((i3 * (f9110466046604660466 + i3)) % f914046604660466 != 0) {
            f913046604660466 = m27740466046604660466();
            f9110466046604660466 = m27740466046604660466();
        }
    }

    /* JADX INFO: renamed from: ѲѲ0472Ѳ047204720472, reason: contains not printable characters */
    private static synchronized void m27810472047204720472() {
        try {
            if (f909041F041F041F) {
                f909041F041F041F = false;
                int i = f913046604660466;
                if ((i * (f9110466046604660466 + i)) % f914046604660466 != 0) {
                    f913046604660466 = 0;
                    f9120466046604660466 = 5;
                }
                f910041F041F = new char[]{0, 25237, 25127, 25031, 24443, 24359, 24203, 23671, 23593, 22993, 22871, 22769, 22691, 22573, 21683, 21589, 21517, 21407, 21319, 20183, 20113, 19267, 19181, 18541, 18451, 18367, 18269, 17419, 17341, 17231, 17123, 17029, 16937, 16843, 15803, 15733, 15643, 15551, 14249, 14143, 14011, 13907, 13829, 13723, 13669, 13553};
                f907041F041F041F041F = new ArrayList(10);
                f908041F041F041F041F = new ArrayList(8);
                f907041F041F041F041F.add(new C0256());
                f907041F041F041F041F.add(new C0252());
                f907041F041F041F041F.add(new C0248());
                f907041F041F041F041F.add(new C0255());
                f907041F041F041F041F.add(new C0240());
                int i2 = f913046604660466;
                if (((f9110466046604660466 + i2) * i2) % f914046604660466 != f9120466046604660466) {
                    f913046604660466 = 7;
                    f9120466046604660466 = 50;
                }
                f907041F041F041F041F.add(new C0247());
                f907041F041F041F041F.add(new C0238());
                f907041F041F041F041F.add(new C0245());
                f907041F041F041F041F.add(new C0250());
                f907041F041F041F041F.add(new C0257());
                f908041F041F041F041F.add(new C0243());
                f908041F041F041F041F.add(new C0239());
                f908041F041F041F041F.add(new C0251());
                List<AbstractC0244> list = f908041F041F041F041F;
                C0254 c0254 = new C0254();
                int i3 = f913046604660466;
                if (((f9110466046604660466 + i3) * i3) % f914046604660466 != f9120466046604660466) {
                    f913046604660466 = m27740466046604660466();
                    f9120466046604660466 = 31;
                }
                list.add(c0254);
                f908041F041F041F041F.add(new C0253());
                f908041F041F041F041F.add(new C0249());
                f908041F041F041F041F.add(new C0246());
                f908041F041F041F041F.add(new C0242());
                Collections.shuffle(f907041F041F041F041F, new Random(f906041F041F041F041F041F));
                Collections.shuffle(f908041F041F041F041F, new Random(f906041F041F041F041F041F));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ѲѲѲ0472047204720472, reason: contains not printable characters */
    public static String m27820472047204720472(String str, char c, char c2, char c3) {
        int i = f913046604660466;
        if (((f9110466046604660466 + i) * i) % f914046604660466 != f9120466046604660466) {
            f913046604660466 = m27740466046604660466();
            f9120466046604660466 = m27740466046604660466();
        }
        int i2 = f913046604660466;
        if ((i2 * (f9110466046604660466 + i2)) % m277304660466046604660466() != 0) {
            f913046604660466 = 11;
            f9120466046604660466 = 38;
        }
        return m2783047204720472(str, c, c2, c3).intern();
    }

    /* JADX INFO: renamed from: ѲѲѲѲ047204720472, reason: contains not printable characters */
    private static String m2783047204720472(String str, char c, char c2, char c3) {
        m27810472047204720472();
        try {
            List<AbstractC0244> list = f908041F041F041F041F;
            int i = f913046604660466;
            if (((f9110466046604660466 + i) * i) % f914046604660466 != m2776046604660466()) {
                f913046604660466 = 68;
                f9120466046604660466 = 2;
            }
            AbstractC0244 abstractC0244 = list.get(c3);
            int i2 = f913046604660466;
            if (((f9110466046604660466 + i2) * i2) % m277304660466046604660466() != f9120466046604660466) {
                f913046604660466 = 60;
                f9120466046604660466 = 85;
            }
            return abstractC0244.mo27880472047204720472(str, c, c2);
        } catch (Exception unused) {
            return "";
        }
    }
}
