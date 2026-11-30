package rrdmyaixwdidvtq;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes10.dex */
public class C0054 {

    /* JADX INFO: renamed from: П041F041F041F041FП041F, reason: contains not printable characters */
    private static int f63041F041F041F041F041F = 0;

    /* JADX INFO: renamed from: П041FП041F041FП041F, reason: contains not printable characters */
    private static List<AbstractC0058> f64041F041F041F041F = null;

    /* JADX INFO: renamed from: ПП041F041F041FП041F, reason: contains not printable characters */
    private static List<AbstractC0061> f65041F041F041F041F = null;

    /* JADX INFO: renamed from: ППП041F041FП041F, reason: contains not printable characters */
    public static boolean f66041F041F041F = true;

    /* JADX INFO: renamed from: ППППП041F041F, reason: contains not printable characters */
    private static char[] f67041F041F = null;

    /* JADX INFO: renamed from: Ѧ04660466ѦѦ04660466, reason: contains not printable characters */
    public static int f680466046604660466 = 1;

    /* JADX INFO: renamed from: ѦѦ04660466Ѧ04660466, reason: contains not printable characters */
    public static int f690466046604660466 = 0;

    /* JADX INFO: renamed from: ѦѦ0466ѦѦ04660466, reason: contains not printable characters */
    public static int f70046604660466 = 84;

    /* JADX INFO: renamed from: ѦѦѦ0466Ѧ04660466, reason: contains not printable characters */
    public static int f71046604660466 = 2;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζζζζπζ, reason: contains not printable characters */
    public static class C0055 extends AbstractC0058 {

        /* JADX INFO: renamed from: А04100410А0410А0410, reason: contains not printable characters */
        public static int f720410041004100410 = 2;

        /* JADX INFO: renamed from: АА0410А0410А0410, reason: contains not printable characters */
        public static int f73041004100410 = 1;

        /* JADX INFO: renamed from: А0410А04100410А0410, reason: contains not printable characters */
        public static int m3470410041004100410() {
            return 2;
        }

        /* JADX INFO: renamed from: А0410АА0410А0410, reason: contains not printable characters */
        public static int m348041004100410() {
            return 11;
        }

        /* JADX INFO: renamed from: ААА04100410А0410, reason: contains not printable characters */
        public static int m349041004100410() {
            return 0;
        }

        @Override // rrdmyaixwdidvtq.C0054.AbstractC0058
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472, reason: contains not printable characters */
        public String mo350047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0085 c0085 = new C0085(str);
            int i = 0;
            while (c0085.m3900472047204720472()) {
                if (((m348041004100410() + f73041004100410) * m348041004100410()) % m3470410041004100410() != m349041004100410()) {
                    f73041004100410 = 71;
                }
                int iM391047204720472 = c0085.m391047204720472();
                AbstractC0084 abstractC0084M38604720472047204720472 = AbstractC0084.m38604720472047204720472(iM391047204720472);
                iArr[i] = abstractC0084M38604720472047204720472.mo33004720472047204720472(abstractC0084M38604720472047204720472.mo33304720472(iM391047204720472) + (c ^ i));
                i++;
            }
            String str2 = new String(iArr, 0, i);
            int iM348041004100410 = m348041004100410();
            if ((iM348041004100410 * (f73041004100410 + iM348041004100410)) % f720410041004100410 != 0) {
                f73041004100410 = 13;
            }
            return str2;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζζζπζζ, reason: contains not printable characters */
    public static class C0056 extends AbstractC0061 {

        /* JADX INFO: renamed from: Й0419Й04190419ЙЙ, reason: contains not printable characters */
        public static int f74041904190419 = 1;

        /* JADX INFO: renamed from: ЙЙ041904190419ЙЙ, reason: contains not printable characters */
        public static int f75041904190419 = 2;

        /* JADX INFO: renamed from: ЙЙЙ04190419ЙЙ, reason: contains not printable characters */
        public static int f7604190419 = 14;

        @Override // rrdmyaixwdidvtq.C0054.AbstractC0061
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472, reason: contains not printable characters */
        public String mo3510472047204720472(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            C0085 c0085 = new C0085(str);
            int i = f7604190419;
            if ((i * (f74041904190419 + i)) % f75041904190419 != 0) {
                f7604190419 = 9;
                f74041904190419 = 85;
            }
            int i2 = 0;
            while (c0085.m3900472047204720472()) {
                int iM391047204720472 = c0085.m391047204720472();
                AbstractC0084 abstractC0084M38604720472047204720472 = AbstractC0084.m38604720472047204720472(iM391047204720472);
                int iMo33304720472 = abstractC0084M38604720472047204720472.mo33304720472(iM391047204720472);
                int i3 = f7604190419;
                if ((i3 * (f74041904190419 + i3)) % f75041904190419 != 0) {
                    f7604190419 = 62;
                    f74041904190419 = 15;
                }
                iArr[i2] = abstractC0084M38604720472047204720472.mo33004720472047204720472((iMo33304720472 + (c + i2)) - c2);
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζζζππζ, reason: contains not printable characters */
    public static class C0057 extends AbstractC0058 {

        /* JADX INFO: renamed from: А04100410АААА, reason: contains not printable characters */
        public static int f7704100410 = 1;

        /* JADX INFO: renamed from: А0410ААААА, reason: contains not printable characters */
        public static int f780410 = 67;

        /* JADX INFO: renamed from: АА0410АААА, reason: contains not printable characters */
        public static int f790410 = 0;

        /* JADX INFO: renamed from: ААА0410ААА, reason: contains not printable characters */
        public static int f800410 = 2;

        /* JADX INFO: renamed from: А0410А0410ААА, reason: contains not printable characters */
        public static int m35204100410() {
            return 39;
        }

        /* JADX INFO: renamed from: АА04100410ААА, reason: contains not printable characters */
        public static int m35304100410() {
            return 0;
        }

        @Override // rrdmyaixwdidvtq.C0054.AbstractC0058
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo350047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0085 c0085 = new C0085(str);
            int i = 0;
            while (c0085.m3900472047204720472()) {
                int iM391047204720472 = c0085.m391047204720472();
                AbstractC0084 abstractC0084M38604720472047204720472 = AbstractC0084.m38604720472047204720472(iM391047204720472);
                int iMo33304720472 = abstractC0084M38604720472047204720472.mo33304720472(iM391047204720472);
                int i2 = c + c;
                int i3 = f780410;
                if (((f7704100410 + i3) * i3) % f800410 != m35304100410()) {
                    f780410 = m35204100410();
                    f790410 = m35204100410();
                }
                iArr[i] = abstractC0084M38604720472047204720472.mo33004720472047204720472(iMo33304720472 + i2 + i);
                i++;
                int i4 = f780410;
                if (((f7704100410 + i4) * i4) % f800410 != f790410) {
                    f780410 = m35204100410();
                    f790410 = 66;
                }
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζζπζπζ, reason: contains not printable characters */
    public static abstract class AbstractC0058 {
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public abstract String mo350047204720472(String str, char c);
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζζππζζ, reason: contains not printable characters */
    public static class C0059 extends AbstractC0061 {

        /* JADX INFO: renamed from: А0410А0410041004100410, reason: contains not printable characters */
        public static int f8104100410041004100410 = 0;

        /* JADX INFO: renamed from: АА04100410041004100410, reason: contains not printable characters */
        public static int f8204100410041004100410 = 1;

        /* JADX INFO: renamed from: ААА0410041004100410, reason: contains not printable characters */
        public static int f830410041004100410 = 70;

        /* JADX INFO: renamed from: Й0419ЙЙЙЙЙ, reason: contains not printable characters */
        public static int f840419 = 2;

        /* JADX INFO: renamed from: Й04190419ЙЙЙЙ, reason: contains not printable characters */
        public static int m35404190419() {
            return 2;
        }

        /* JADX INFO: renamed from: ЙЙ0419ЙЙЙЙ, reason: contains not printable characters */
        public static int m3550419() {
            return 17;
        }

        @Override // rrdmyaixwdidvtq.C0054.AbstractC0061
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472 */
        public String mo3510472047204720472(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            C0085 c0085 = new C0085(str);
            int i = 0;
            while (c0085.m3900472047204720472()) {
                int iM391047204720472 = c0085.m391047204720472();
                AbstractC0084 abstractC0084M38604720472047204720472 = AbstractC0084.m38604720472047204720472(iM391047204720472);
                int iMo33304720472 = abstractC0084M38604720472047204720472.mo33304720472(iM391047204720472);
                int i2 = f830410041004100410;
                if ((i2 * (f8204100410041004100410 + i2)) % m35404190419() != 0) {
                    f830410041004100410 = 1;
                    f8104100410041004100410 = m3550419();
                }
                int i3 = C0054.m3420472047204720472()[i % C0054.m3420472047204720472().length] ^ ((c + c) + (i * c2));
                int i4 = f830410041004100410;
                if (((f8204100410041004100410 + i4) * i4) % f840419 != f8104100410041004100410) {
                    f830410041004100410 = m3550419();
                    f8104100410041004100410 = m3550419();
                }
                iArr[i] = abstractC0084M38604720472047204720472.mo33004720472047204720472(iMo33304720472 + i3);
                i++;
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζπζζπζ, reason: contains not printable characters */
    public static class C0060 extends AbstractC0061 {

        /* JADX INFO: renamed from: А04100410ААА0410, reason: contains not printable characters */
        public static int f85041004100410 = 80;

        /* JADX INFO: renamed from: ААА0410АА0410, reason: contains not printable characters */
        public static int f8604100410 = 1;

        /* JADX INFO: renamed from: АААААА0410, reason: contains not printable characters */
        public static int f870410;

        /* JADX INFO: renamed from: А04100410041004100410А, reason: contains not printable characters */
        public static int m35604100410041004100410() {
            return 3;
        }

        /* JADX INFO: renamed from: А0410АААА0410, reason: contains not printable characters */
        public static int m35704100410() {
            return 1;
        }

        /* JADX INFO: renamed from: АА0410ААА0410, reason: contains not printable characters */
        public static int m35804100410() {
            return 2;
        }

        @Override // rrdmyaixwdidvtq.C0054.AbstractC0061
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472 */
        public String mo3510472047204720472(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            C0085 c0085 = new C0085(str);
            int i = 0;
            while (c0085.m3900472047204720472()) {
                int iM391047204720472 = c0085.m391047204720472();
                AbstractC0084 abstractC0084M38604720472047204720472 = AbstractC0084.m38604720472047204720472(iM391047204720472);
                int iMo33304720472 = abstractC0084M38604720472047204720472.mo33304720472(iM391047204720472);
                int iM35604100410041004100410 = (m35604100410041004100410() + m35704100410()) * m35604100410041004100410();
                int iM35804100410 = m35804100410();
                int i2 = f85041004100410;
                if ((i2 * (f8604100410 + i2)) % m35804100410() != 0) {
                    f85041004100410 = m35604100410041004100410();
                    f870410 = 60;
                }
                if (iM35604100410041004100410 % iM35804100410 != f870410) {
                    f870410 = m35604100410041004100410();
                }
                iArr[i] = abstractC0084M38604720472047204720472.mo33004720472047204720472((iMo33304720472 - (c + i)) + c2);
                i++;
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζπζπζζ, reason: contains not printable characters */
    public static abstract class AbstractC0061 {
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472 */
        public abstract String mo3510472047204720472(String str, char c, char c2);
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζππζζζ, reason: contains not printable characters */
    public static class C0062 extends AbstractC0058 {

        /* JADX INFO: renamed from: Й041904190419Й0419Й, reason: contains not printable characters */
        public static int f880419041904190419 = 2;

        /* JADX INFO: renamed from: Й0419Й0419Й0419Й, reason: contains not printable characters */
        public static int f89041904190419 = 7;

        /* JADX INFO: renamed from: ЙЙ04190419Й0419Й, reason: contains not printable characters */
        public static int f90041904190419 = 1;

        /* JADX INFO: renamed from: Й0419ЙЙ04190419Й, reason: contains not printable characters */
        public static int m359041904190419() {
            return 2;
        }

        /* JADX INFO: renamed from: ЙЙЙЙ04190419Й, reason: contains not printable characters */
        public static int m36004190419() {
            return 20;
        }

        @Override // rrdmyaixwdidvtq.C0054.AbstractC0058
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo350047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0085 c0085 = new C0085(str);
            int i = 0;
            while (c0085.m3900472047204720472()) {
                int iM391047204720472 = c0085.m391047204720472();
                int i2 = f89041904190419;
                if ((i2 * (f90041904190419 + i2)) % f880419041904190419 != 0) {
                    f89041904190419 = 73;
                    f90041904190419 = m36004190419();
                }
                AbstractC0084 abstractC0084M38604720472047204720472 = AbstractC0084.m38604720472047204720472(iM391047204720472);
                iArr[i] = abstractC0084M38604720472047204720472.mo33004720472047204720472(abstractC0084M38604720472047204720472.mo33304720472(iM391047204720472) - (c ^ i));
                i++;
            }
            String str2 = new String(iArr, 0, i);
            int i3 = f89041904190419;
            if ((i3 * (f90041904190419 + i3)) % m359041904190419() != 0) {
                f89041904190419 = m36004190419();
                f90041904190419 = m36004190419();
            }
            return str2;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζππζπζ, reason: contains not printable characters */
    public static class C0063 extends AbstractC0061 {

        /* JADX INFO: renamed from: А0410041004100410АА, reason: contains not printable characters */
        public static int f910410041004100410 = 0;

        /* JADX INFO: renamed from: А04100410АА0410А, reason: contains not printable characters */
        public static int f92041004100410 = 2;

        /* JADX INFO: renamed from: АА041004100410АА, reason: contains not printable characters */
        public static int f93041004100410 = 9;

        /* JADX INFO: renamed from: ААААА0410А, reason: contains not printable characters */
        public static int f940410 = 1;

        /* JADX INFO: renamed from: А0410ААА0410А, reason: contains not printable characters */
        public static int m36104100410() {
            return 2;
        }

        /* JADX INFO: renamed from: АА0410АА0410А, reason: contains not printable characters */
        public static int m36204100410() {
            return 77;
        }

        @Override // rrdmyaixwdidvtq.C0054.AbstractC0061
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472 */
        public String mo3510472047204720472(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            C0085 c0085 = new C0085(str);
            int i = 0;
            while (c0085.m3900472047204720472()) {
                int iM391047204720472 = c0085.m391047204720472();
                AbstractC0084 abstractC0084M38604720472047204720472 = AbstractC0084.m38604720472047204720472(iM391047204720472);
                iArr[i] = abstractC0084M38604720472047204720472.mo33004720472047204720472(abstractC0084M38604720472047204720472.mo33304720472(iM391047204720472) - (C0054.m3420472047204720472()[i % C0054.m3420472047204720472().length] ^ ((i * c2) + c)));
                i++;
                int i2 = f93041004100410;
                if (((f940410 + i2) * i2) % m36104100410() != f910410041004100410) {
                    f93041004100410 = 17;
                    f910410041004100410 = m36204100410();
                    int i3 = f93041004100410;
                    if ((i3 * (f940410 + i3)) % f92041004100410 != 0) {
                        f93041004100410 = 32;
                        f910410041004100410 = m36204100410();
                    }
                }
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζπππζζ, reason: contains not printable characters */
    public static class C0064 extends AbstractC0058 {

        /* JADX INFO: renamed from: А04100410АА04100410, reason: contains not printable characters */
        public static int f950410041004100410 = 1;

        /* JADX INFO: renamed from: А0410А0410А04100410, reason: contains not printable characters */
        public static int f960410041004100410 = 1;

        /* JADX INFO: renamed from: АА04100410А04100410, reason: contains not printable characters */
        public static int f970410041004100410 = 2;

        /* JADX INFO: renamed from: ААА0410А04100410, reason: contains not printable characters */
        public static int f98041004100410;

        /* JADX INFO: renamed from: А041004100410А04100410, reason: contains not printable characters */
        public static int m36304100410041004100410() {
            return 27;
        }

        @Override // rrdmyaixwdidvtq.C0054.AbstractC0058
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo350047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0085 c0085 = new C0085(str);
            int i = f950410041004100410;
            if (((f960410041004100410 + i) * i) % f970410041004100410 != f98041004100410) {
                f950410041004100410 = 6;
                f98041004100410 = 77;
            }
            int i2 = 0;
            while (c0085.m3900472047204720472()) {
                int iM391047204720472 = c0085.m391047204720472();
                AbstractC0084 abstractC0084M38604720472047204720472 = AbstractC0084.m38604720472047204720472(iM391047204720472);
                int iMo33304720472 = abstractC0084M38604720472047204720472.mo33304720472(iM391047204720472);
                int i3 = f950410041004100410;
                if ((i3 * (f960410041004100410 + i3)) % f970410041004100410 != 0) {
                    f950410041004100410 = m36304100410041004100410();
                    f98041004100410 = 80;
                }
                iArr[i2] = abstractC0084M38604720472047204720472.mo33004720472047204720472(iMo33304720472 + c + c + c + i2);
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$ππζζζπζ, reason: contains not printable characters */
    public static class C0065 extends AbstractC0058 {

        /* JADX INFO: renamed from: А041004100410АА0410, reason: contains not printable characters */
        public static int f990410041004100410 = 2;

        /* JADX INFO: renamed from: А0410А0410АА0410, reason: contains not printable characters */
        public static int f100041004100410 = 97;

        /* JADX INFO: renamed from: АА04100410АА0410, reason: contains not printable characters */
        public static int f101041004100410 = 1;

        /* JADX INFO: renamed from: АААА0410А0410, reason: contains not printable characters */
        public static int m36404100410() {
            return 2;
        }

        @Override // rrdmyaixwdidvtq.C0054.AbstractC0058
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo350047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0085 c0085 = new C0085(str);
            int i = f100041004100410;
            if ((i * (f101041004100410 + i)) % f990410041004100410 != 0) {
                f100041004100410 = m36404100410();
                f101041004100410 = m36404100410();
                int iM36404100410 = m36404100410();
                if ((iM36404100410 * (f101041004100410 + iM36404100410)) % f990410041004100410 != 0) {
                    f100041004100410 = 52;
                    f101041004100410 = 19;
                }
            }
            int i2 = 0;
            while (c0085.m3900472047204720472()) {
                int iM391047204720472 = c0085.m391047204720472();
                AbstractC0084 abstractC0084M38604720472047204720472 = AbstractC0084.m38604720472047204720472(iM391047204720472);
                iArr[i2] = abstractC0084M38604720472047204720472.mo33004720472047204720472(abstractC0084M38604720472047204720472.mo33304720472(iM391047204720472) - (((c + c) + c) + i2));
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$ππζζπζζ, reason: contains not printable characters */
    public static class C0066 extends AbstractC0061 {

        /* JADX INFO: renamed from: Й0419ЙЙ0419ЙЙ, reason: contains not printable characters */
        public static int f10204190419 = 1;

        /* JADX INFO: renamed from: ЙЙ0419Й0419ЙЙ, reason: contains not printable characters */
        public static int f10304190419 = 2;

        /* JADX INFO: renamed from: ЙЙЙЙ0419ЙЙ, reason: contains not printable characters */
        public static int f1040419 = 95;

        /* JADX INFO: renamed from: Й04190419Й0419ЙЙ, reason: contains not printable characters */
        public static int m365041904190419() {
            return 16;
        }

        @Override // rrdmyaixwdidvtq.C0054.AbstractC0061
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472 */
        public String mo3510472047204720472(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            C0085 c0085 = new C0085(str);
            int i = 0;
            while (c0085.m3900472047204720472()) {
                int iM391047204720472 = c0085.m391047204720472();
                AbstractC0084 abstractC0084M38604720472047204720472 = AbstractC0084.m38604720472047204720472(iM391047204720472);
                int iMo33004720472047204720472 = abstractC0084M38604720472047204720472.mo33004720472047204720472(abstractC0084M38604720472047204720472.mo33304720472(iM391047204720472) - ((i * c2) ^ c));
                int i2 = f1040419;
                if ((i2 * (f10204190419 + i2)) % f10304190419 != 0) {
                    f1040419 = m365041904190419();
                    f10204190419 = 67;
                }
                iArr[i] = iMo33004720472047204720472;
                i++;
                int i3 = f1040419;
                if ((i3 * (f10204190419 + i3)) % f10304190419 != 0) {
                    f1040419 = 72;
                    f10204190419 = m365041904190419();
                }
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$ππζζππζ, reason: contains not printable characters */
    public static class C0067 extends AbstractC0058 {

        /* JADX INFO: renamed from: Ѧ0466Ѧ0466046604660466, reason: contains not printable characters */
        public static int f10504660466046604660466 = 2;

        /* JADX INFO: renamed from: ѦѦ0466Ѧ046604660466, reason: contains not printable characters */
        public static int f1060466046604660466 = 41;

        /* JADX INFO: renamed from: ѦѦѦ0466046604660466, reason: contains not printable characters */
        public static int f1070466046604660466 = 1;

        /* JADX INFO: renamed from: Ѧ04660466Ѧ046604660466, reason: contains not printable characters */
        public static int m36604660466046604660466() {
            return 0;
        }

        /* JADX INFO: renamed from: ѦѦ04660466046604660466, reason: contains not printable characters */
        public static int m36704660466046604660466() {
            return 4;
        }

        @Override // rrdmyaixwdidvtq.C0054.AbstractC0058
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo350047204720472(String str, char c) {
            int length = str.length();
            int i = f1060466046604660466;
            if (((f1070466046604660466 + i) * i) % f10504660466046604660466 != m36604660466046604660466()) {
                f1060466046604660466 = m36704660466046604660466();
                f1070466046604660466 = 27;
            }
            int[] iArr = new int[length];
            int i2 = f1060466046604660466;
            if ((i2 * (f1070466046604660466 + i2)) % f10504660466046604660466 != 0) {
                f1060466046604660466 = m36704660466046604660466();
                f1070466046604660466 = 27;
            }
            C0085 c0085 = new C0085(str);
            int i3 = 0;
            while (c0085.m3900472047204720472()) {
                int iM391047204720472 = c0085.m391047204720472();
                AbstractC0084 abstractC0084M38604720472047204720472 = AbstractC0084.m38604720472047204720472(iM391047204720472);
                iArr[i3] = abstractC0084M38604720472047204720472.mo33004720472047204720472(abstractC0084M38604720472047204720472.mo33304720472(iM391047204720472) - (C0054.m3420472047204720472()[i3 % C0054.m3420472047204720472().length] ^ (c + i3)));
                i3++;
            }
            return new String(iArr, 0, i3);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$ππζπζπζ, reason: contains not printable characters */
    public static class C0068 extends AbstractC0061 {

        /* JADX INFO: renamed from: А041004100410А0410А, reason: contains not printable characters */
        public static int f1080410041004100410 = 2;

        /* JADX INFO: renamed from: А0410А0410А0410А, reason: contains not printable characters */
        public static int f109041004100410 = 0;

        /* JADX INFO: renamed from: АА04100410А0410А, reason: contains not printable characters */
        public static int f110041004100410 = 1;

        /* JADX INFO: renamed from: ААА0410А0410А, reason: contains not printable characters */
        public static int f11104100410 = 82;

        /* JADX INFO: renamed from: АААА04100410А, reason: contains not printable characters */
        public static int m36804100410() {
            return 48;
        }

        @Override // rrdmyaixwdidvtq.C0054.AbstractC0061
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472 */
        public String mo3510472047204720472(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            C0085 c0085 = new C0085(str);
            int i = 0;
            while (c0085.m3900472047204720472()) {
                int i2 = f11104100410;
                if (((f110041004100410 + i2) * i2) % f1080410041004100410 != f109041004100410) {
                    f11104100410 = 88;
                    f109041004100410 = m36804100410();
                }
                int iM391047204720472 = c0085.m391047204720472();
                AbstractC0084 abstractC0084M38604720472047204720472 = AbstractC0084.m38604720472047204720472(iM391047204720472);
                iArr[i] = abstractC0084M38604720472047204720472.mo33004720472047204720472((abstractC0084M38604720472047204720472.mo33304720472(iM391047204720472) - (c + i)) - c2);
                i++;
                int i3 = f11104100410;
                if ((i3 * (f110041004100410 + i3)) % f1080410041004100410 != 0) {
                    f11104100410 = m36804100410();
                    f109041004100410 = 31;
                }
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$ππζππζζ, reason: contains not printable characters */
    public static class C0069 extends AbstractC0058 {

        /* JADX INFO: renamed from: А0410АА041004100410, reason: contains not printable characters */
        public static int f1120410041004100410 = 1;

        /* JADX INFO: renamed from: АА0410А041004100410, reason: contains not printable characters */
        public static int f1130410041004100410 = 2;

        /* JADX INFO: renamed from: АААА041004100410, reason: contains not printable characters */
        public static int f114041004100410 = 56;

        /* JADX INFO: renamed from: А04100410А041004100410, reason: contains not printable characters */
        public static int m36904100410041004100410() {
            return 24;
        }

        @Override // rrdmyaixwdidvtq.C0054.AbstractC0058
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo350047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0085 c0085 = new C0085(str);
            int i = f114041004100410;
            if ((i * (f1120410041004100410 + i)) % f1130410041004100410 != 0) {
                f114041004100410 = 51;
                f1120410041004100410 = m36904100410041004100410();
            }
            int i2 = 0;
            while (c0085.m3900472047204720472()) {
                int iM391047204720472 = c0085.m391047204720472();
                AbstractC0084 abstractC0084M38604720472047204720472 = AbstractC0084.m38604720472047204720472(iM391047204720472);
                iArr[i2] = abstractC0084M38604720472047204720472.mo33004720472047204720472(abstractC0084M38604720472047204720472.mo33304720472(iM391047204720472) - ((c + c) + i2));
                i2++;
                int i3 = f114041004100410;
                if ((i3 * (f1120410041004100410 + i3)) % f1130410041004100410 != 0) {
                    f114041004100410 = 53;
                    f1120410041004100410 = m36904100410041004100410();
                }
            }
            return new String(iArr, 0, i2);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πππζζπζ, reason: contains not printable characters */
    public static class C0070 extends AbstractC0061 {

        /* JADX INFO: renamed from: А04100410А04100410А, reason: contains not printable characters */
        public static int f1150410041004100410 = 1;

        /* JADX INFO: renamed from: А0410А041004100410А, reason: contains not printable characters */
        public static int f1160410041004100410 = 43;

        /* JADX INFO: renamed from: АА0410А04100410А, reason: contains not printable characters */
        public static int f117041004100410 = 0;

        /* JADX INFO: renamed from: ААА041004100410А, reason: contains not printable characters */
        public static int f118041004100410 = 2;

        /* JADX INFO: renamed from: А0410АА04100410А, reason: contains not printable characters */
        public static int m370041004100410() {
            return 79;
        }

        /* JADX INFO: renamed from: АА0410041004100410А, reason: contains not printable characters */
        public static int m3710410041004100410() {
            return 0;
        }

        @Override // rrdmyaixwdidvtq.C0054.AbstractC0061
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472 */
        public String mo3510472047204720472(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            C0085 c0085 = new C0085(str);
            int i = 0;
            while (c0085.m3900472047204720472()) {
                int iM391047204720472 = c0085.m391047204720472();
                AbstractC0084 abstractC0084M38604720472047204720472 = AbstractC0084.m38604720472047204720472(iM391047204720472);
                int iMo33004720472047204720472 = abstractC0084M38604720472047204720472.mo33004720472047204720472(abstractC0084M38604720472047204720472.mo33304720472(iM391047204720472) + ((i * c2) ^ c));
                int i2 = f1160410041004100410;
                if (((f1150410041004100410 + i2) * i2) % f118041004100410 != m3710410041004100410()) {
                    f1160410041004100410 = 12;
                    f117041004100410 = m370041004100410();
                }
                iArr[i] = iMo33004720472047204720472;
                i++;
                if (((m370041004100410() + f1150410041004100410) * m370041004100410()) % f118041004100410 != f117041004100410) {
                    f117041004100410 = 29;
                }
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πππζπζζ, reason: contains not printable characters */
    public static class C0071 extends AbstractC0061 {

        /* JADX INFO: renamed from: Й041904190419ЙЙЙ, reason: contains not printable characters */
        public static int f119041904190419 = 2;

        /* JADX INFO: renamed from: Й0419Й0419ЙЙЙ, reason: contains not printable characters */
        public static int f12004190419 = 0;

        /* JADX INFO: renamed from: ЙЙ04190419ЙЙЙ, reason: contains not printable characters */
        public static int f12104190419 = 1;

        /* JADX INFO: renamed from: ЙЙЙ0419ЙЙЙ, reason: contains not printable characters */
        public static int f1220419 = 27;

        @Override // rrdmyaixwdidvtq.C0054.AbstractC0061
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472 */
        public String mo3510472047204720472(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            C0085 c0085 = new C0085(str);
            int i = 0;
            while (c0085.m3900472047204720472()) {
                int iM391047204720472 = c0085.m391047204720472();
                int i2 = f1220419;
                if ((i2 * (f12104190419 + i2)) % f119041904190419 != 0) {
                    f1220419 = 19;
                    f12004190419 = 1;
                }
                AbstractC0084 abstractC0084M38604720472047204720472 = AbstractC0084.m38604720472047204720472(iM391047204720472);
                iArr[i] = abstractC0084M38604720472047204720472.mo33004720472047204720472(abstractC0084M38604720472047204720472.mo33304720472(iM391047204720472) + c + i + c2);
                i++;
                int i3 = f1220419;
                if (((f12104190419 + i3) * i3) % f119041904190419 != f12004190419) {
                    f1220419 = 55;
                    f12004190419 = 56;
                }
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$ππππζζζ, reason: contains not printable characters */
    public static class C0072 extends AbstractC0058 {

        /* JADX INFO: renamed from: Й0419041904190419ЙЙ, reason: contains not printable characters */
        public static int f1230419041904190419 = 46;

        /* JADX INFO: renamed from: Й04190419ЙЙ0419Й, reason: contains not printable characters */
        public static int f124041904190419 = 0;

        /* JADX INFO: renamed from: Й0419ЙЙЙ0419Й, reason: contains not printable characters */
        public static int f12504190419 = 2;

        /* JADX INFO: renamed from: ЙЙЙЙЙ0419Й, reason: contains not printable characters */
        public static int f1260419 = 1;

        /* JADX INFO: renamed from: ЙЙ0419ЙЙ0419Й, reason: contains not printable characters */
        public static int m37204190419() {
            return 59;
        }

        /* JADX INFO: renamed from: ЙЙЙ0419Й0419Й, reason: contains not printable characters */
        public static int m37304190419() {
            return 2;
        }

        @Override // rrdmyaixwdidvtq.C0054.AbstractC0058
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo350047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0085 c0085 = new C0085(str);
            int i = f1230419041904190419;
            if ((i * (f1260419 + i)) % f12504190419 != 0) {
                f1230419041904190419 = 5;
                f1260419 = m37204190419();
            }
            int i2 = 0;
            while (c0085.m3900472047204720472()) {
                int iM391047204720472 = c0085.m391047204720472();
                AbstractC0084 abstractC0084M38604720472047204720472 = AbstractC0084.m38604720472047204720472(iM391047204720472);
                int iMo33304720472 = abstractC0084M38604720472047204720472.mo33304720472(iM391047204720472);
                int i3 = f1230419041904190419;
                if (((f1260419 + i3) * i3) % m37304190419() != f124041904190419) {
                    f1230419041904190419 = 85;
                    f124041904190419 = 37;
                }
                iArr[i2] = abstractC0084M38604720472047204720472.mo33004720472047204720472(iMo33304720472 + c + i2);
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$ππππζπζ, reason: contains not printable characters */
    public static class C0073 extends AbstractC0058 {

        /* JADX INFO: renamed from: А041004100410ААА, reason: contains not printable characters */
        public static int f127041004100410 = 96;

        /* JADX INFO: renamed from: А04100410А0410АА, reason: contains not printable characters */
        public static int f128041004100410 = 0;

        /* JADX INFO: renamed from: А0410АА0410АА, reason: contains not printable characters */
        public static int f12904100410 = 2;

        /* JADX INFO: renamed from: АААА0410АА, reason: contains not printable characters */
        public static int f1300410 = 1;

        /* JADX INFO: renamed from: А0410А04100410АА, reason: contains not printable characters */
        public static int m374041004100410() {
            return 2;
        }

        /* JADX INFO: renamed from: АА0410А0410АА, reason: contains not printable characters */
        public static int m37504100410() {
            return 23;
        }

        /* JADX INFO: renamed from: ААА04100410АА, reason: contains not printable characters */
        public static int m37604100410() {
            return 1;
        }

        @Override // rrdmyaixwdidvtq.C0054.AbstractC0058
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo350047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0085 c0085 = new C0085(str);
            int i = 0;
            while (c0085.m3900472047204720472()) {
                int iM391047204720472 = c0085.m391047204720472();
                AbstractC0084 abstractC0084M38604720472047204720472 = AbstractC0084.m38604720472047204720472(iM391047204720472);
                int iMo33304720472 = abstractC0084M38604720472047204720472.mo33304720472(iM391047204720472);
                int i2 = c + i;
                if (((f127041004100410 + m37604100410()) * f127041004100410) % m374041004100410() != f128041004100410) {
                    f127041004100410 = m37504100410();
                    f128041004100410 = m37504100410();
                }
                iArr[i] = abstractC0084M38604720472047204720472.mo33004720472047204720472(iMo33304720472 - i2);
                i++;
                int i3 = f127041004100410;
                if ((i3 * (f1300410 + i3)) % f12904100410 != 0) {
                    f127041004100410 = 43;
                    f1300410 = m37504100410();
                }
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πππππζζ, reason: contains not printable characters */
    public static class C0074 extends AbstractC0058 {

        /* JADX INFO: renamed from: А0410041004100410А0410, reason: contains not printable characters */
        public static int f13104100410041004100410 = 1;

        /* JADX INFO: renamed from: АА041004100410А0410, reason: contains not printable characters */
        public static int f1320410041004100410 = 71;

        /* JADX INFO: renamed from: АА0410АА04100410, reason: contains not printable characters */
        public static int f133041004100410 = 0;

        /* JADX INFO: renamed from: ААААА04100410, reason: contains not printable characters */
        public static int f13404100410 = 2;

        /* JADX INFO: renamed from: А0410ААА04100410, reason: contains not printable characters */
        public static int m377041004100410() {
            return 19;
        }

        @Override // rrdmyaixwdidvtq.C0054.AbstractC0058
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo350047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0085 c0085 = new C0085(str);
            int i = 0;
            while (true) {
                int i2 = f1320410041004100410;
                if (((f13104100410041004100410 + i2) * i2) % f13404100410 != f133041004100410) {
                    f1320410041004100410 = 42;
                    f133041004100410 = m377041004100410();
                }
                if (!c0085.m3900472047204720472()) {
                    return new String(iArr, 0, i);
                }
                int iM391047204720472 = c0085.m391047204720472();
                AbstractC0084 abstractC0084M38604720472047204720472 = AbstractC0084.m38604720472047204720472(iM391047204720472);
                int i3 = f1320410041004100410;
                if ((i3 * (f13104100410041004100410 + i3)) % f13404100410 != 0) {
                    f1320410041004100410 = m377041004100410();
                    f13104100410041004100410 = m377041004100410();
                }
                iArr[i] = abstractC0084M38604720472047204720472.mo33004720472047204720472(abstractC0084M38604720472047204720472.mo33304720472(iM391047204720472) + (C0054.m3420472047204720472()[i % C0054.m3420472047204720472().length] ^ ((c + c) + i)));
                i++;
            }
        }
    }

    static {
        if (((f70046604660466 + m3380466046604660466()) * f70046604660466) % f71046604660466 != f690466046604660466) {
            f70046604660466 = m3370466046604660466();
            f690466046604660466 = m3370466046604660466();
            int iM3370466046604660466 = m3370466046604660466();
            if ((iM3370466046604660466 * (f680466046604660466 + iM3370466046604660466)) % f71046604660466 != 0) {
                f70046604660466 = m3370466046604660466();
                f690466046604660466 = 32;
            }
        }
        f63041F041F041F041F041F = 48;
    }

    /* JADX INFO: renamed from: Ѧ046604660466Ѧ04660466, reason: contains not printable characters */
    public static int m33604660466046604660466() {
        return 2;
    }

    /* JADX INFO: renamed from: Ѧ0466Ѧ0466Ѧ04660466, reason: contains not printable characters */
    public static int m3370466046604660466() {
        return 48;
    }

    /* JADX INFO: renamed from: Ѧ0466ѦѦ046604660466, reason: contains not printable characters */
    public static int m3380466046604660466() {
        return 1;
    }

    /* JADX INFO: renamed from: ѦѦѦѦ046604660466, reason: contains not printable characters */
    public static int m339046604660466() {
        return 0;
    }

    /* JADX INFO: renamed from: Ѳ047204720472Ѳ04720472, reason: contains not printable characters */
    private static String m34004720472047204720472(String str, char c, char c2) {
        int i = f70046604660466;
        if ((i * (f680466046604660466 + i)) % f71046604660466 != 0) {
            f70046604660466 = 28;
            f690466046604660466 = m3370466046604660466();
        }
        m3440472047204720472();
        try {
            AbstractC0058 abstractC0058 = f64041F041F041F041F.get(c2);
            int i2 = f70046604660466;
            if (((f680466046604660466 + i2) * i2) % f71046604660466 != m339046604660466()) {
                f70046604660466 = m3370466046604660466();
                f690466046604660466 = 7;
            }
            return abstractC0058.mo350047204720472(str, c);
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: Ѳ04720472Ѳ047204720472, reason: contains not printable characters */
    public static String m34104720472047204720472(String str, char c, char c2) {
        int i = f70046604660466;
        int i2 = f680466046604660466;
        int i3 = f71046604660466;
        if (((i + i2) * i) % i3 != f690466046604660466) {
            if ((i * (i2 + i)) % i3 != 0) {
                f70046604660466 = m3370466046604660466();
                f690466046604660466 = m3370466046604660466();
            }
            f70046604660466 = m3370466046604660466();
            f690466046604660466 = 98;
        }
        return m34004720472047204720472(str, c, c2).intern();
    }

    /* JADX INFO: renamed from: Ѳ0472ѲѲ047204720472, reason: contains not printable characters */
    public static /* synthetic */ char[] m3420472047204720472() {
        if (((m3370466046604660466() + f680466046604660466) * m3370466046604660466()) % f71046604660466 != f690466046604660466) {
            f70046604660466 = m3370466046604660466();
            f690466046604660466 = m3370466046604660466();
        }
        return f67041F041F;
    }

    /* JADX INFO: renamed from: ѲѲ04720472Ѳ04720472, reason: contains not printable characters */
    public static void m3430472047204720472(int i) {
        int i2 = f70046604660466;
        if (((f680466046604660466 + i2) * i2) % f71046604660466 != f690466046604660466) {
            f70046604660466 = 46;
            f690466046604660466 = m3370466046604660466();
        }
        if (i > 128 || i < 0) {
            i = 0;
        }
        f63041F041F041F041F041F = i;
        int i3 = f70046604660466;
        if ((i3 * (f680466046604660466 + i3)) % f71046604660466 != 0) {
            f70046604660466 = m3370466046604660466();
            f680466046604660466 = m3370466046604660466();
        }
    }

    /* JADX INFO: renamed from: ѲѲ0472Ѳ047204720472, reason: contains not printable characters */
    private static synchronized void m3440472047204720472() {
        try {
            if (f66041F041F041F) {
                f66041F041F041F = false;
                int i = f70046604660466;
                if ((i * (f680466046604660466 + i)) % f71046604660466 != 0) {
                    f70046604660466 = 0;
                    f690466046604660466 = 5;
                }
                f67041F041F = new char[]{0, 25237, 25127, 25031, 24443, 24359, 24203, 23671, 23593, 22993, 22871, 22769, 22691, 22573, 21683, 21589, 21517, 21407, 21319, 20183, 20113, 19267, 19181, 18541, 18451, 18367, 18269, 17419, 17341, 17231, 17123, 17029, 16937, 16843, 15803, 15733, 15643, 15551, 14249, 14143, 14011, 13907, 13829, 13723, 13669, 13553};
                f64041F041F041F041F = new ArrayList(10);
                f65041F041F041F041F = new ArrayList(8);
                f64041F041F041F041F.add(new C0073());
                f64041F041F041F041F.add(new C0069());
                f64041F041F041F041F.add(new C0065());
                f64041F041F041F041F.add(new C0072());
                f64041F041F041F041F.add(new C0057());
                int i2 = f70046604660466;
                if (((f680466046604660466 + i2) * i2) % f71046604660466 != f690466046604660466) {
                    f70046604660466 = 7;
                    f690466046604660466 = 50;
                }
                f64041F041F041F041F.add(new C0064());
                f64041F041F041F041F.add(new C0055());
                f64041F041F041F041F.add(new C0062());
                f64041F041F041F041F.add(new C0067());
                f64041F041F041F041F.add(new C0074());
                f65041F041F041F041F.add(new C0060());
                f65041F041F041F041F.add(new C0056());
                f65041F041F041F041F.add(new C0068());
                List<AbstractC0061> list = f65041F041F041F041F;
                C0071 c0071 = new C0071();
                int i3 = f70046604660466;
                if (((f680466046604660466 + i3) * i3) % f71046604660466 != f690466046604660466) {
                    f70046604660466 = m3370466046604660466();
                    f690466046604660466 = 31;
                }
                list.add(c0071);
                f65041F041F041F041F.add(new C0070());
                f65041F041F041F041F.add(new C0066());
                f65041F041F041F041F.add(new C0063());
                f65041F041F041F041F.add(new C0059());
                Collections.shuffle(f64041F041F041F041F, new Random(f63041F041F041F041F041F));
                Collections.shuffle(f65041F041F041F041F, new Random(f63041F041F041F041F041F));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ѲѲѲ0472047204720472, reason: contains not printable characters */
    public static String m3450472047204720472(String str, char c, char c2, char c3) {
        int i = f70046604660466;
        if (((f680466046604660466 + i) * i) % f71046604660466 != f690466046604660466) {
            f70046604660466 = m3370466046604660466();
            f690466046604660466 = m3370466046604660466();
        }
        int i2 = f70046604660466;
        if ((i2 * (f680466046604660466 + i2)) % m33604660466046604660466() != 0) {
            f70046604660466 = 11;
            f690466046604660466 = 38;
        }
        return m346047204720472(str, c, c2, c3).intern();
    }

    /* JADX INFO: renamed from: ѲѲѲѲ047204720472, reason: contains not printable characters */
    private static String m346047204720472(String str, char c, char c2, char c3) {
        m3440472047204720472();
        try {
            List<AbstractC0061> list = f65041F041F041F041F;
            int i = f70046604660466;
            if (((f680466046604660466 + i) * i) % f71046604660466 != m339046604660466()) {
                f70046604660466 = 68;
                f690466046604660466 = 2;
            }
            AbstractC0061 abstractC0061 = list.get(c3);
            int i2 = f70046604660466;
            if (((f680466046604660466 + i2) * i2) % m33604660466046604660466() != f690466046604660466) {
                f70046604660466 = 60;
                f690466046604660466 = 85;
            }
            return abstractC0061.mo3510472047204720472(str, c, c2);
        } catch (Exception unused) {
            return "";
        }
    }
}
