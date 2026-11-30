package rrdmyaixwdidvtq;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ, reason: contains not printable characters */
/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class C0032 {

    /* JADX INFO: renamed from: П041F041F041F041FП041F, reason: contains not printable characters */
    private static int f82041F041F041F041F041F = 0;

    /* JADX INFO: renamed from: П041FП041F041FП041F, reason: contains not printable characters */
    private static List<AbstractC0036> f83041F041F041F041F = null;

    /* JADX INFO: renamed from: ПП041F041F041FП041F, reason: contains not printable characters */
    private static List<AbstractC0039> f84041F041F041F041F = null;

    /* JADX INFO: renamed from: ППП041F041FП041F, reason: contains not printable characters */
    public static boolean f85041F041F041F = true;

    /* JADX INFO: renamed from: ППППП041F041F, reason: contains not printable characters */
    private static char[] f86041F041F = null;

    /* JADX INFO: renamed from: Ѧ04660466ѦѦ04660466, reason: contains not printable characters */
    public static int f870466046604660466 = 1;

    /* JADX INFO: renamed from: ѦѦ04660466Ѧ04660466, reason: contains not printable characters */
    public static int f880466046604660466 = 0;

    /* JADX INFO: renamed from: ѦѦ0466ѦѦ04660466, reason: contains not printable characters */
    public static int f89046604660466 = 84;

    /* JADX INFO: renamed from: ѦѦѦ0466Ѧ04660466, reason: contains not printable characters */
    public static int f90046604660466 = 2;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζζζζπζ, reason: contains not printable characters */
    public static class C0033 extends AbstractC0036 {

        /* JADX INFO: renamed from: А04100410А0410А0410, reason: contains not printable characters */
        public static int f910410041004100410 = 2;

        /* JADX INFO: renamed from: АА0410А0410А0410, reason: contains not printable characters */
        public static int f92041004100410 = 1;

        /* JADX INFO: renamed from: А0410А04100410А0410, reason: contains not printable characters */
        public static int m13790410041004100410() {
            return 2;
        }

        /* JADX INFO: renamed from: А0410АА0410А0410, reason: contains not printable characters */
        public static int m1380041004100410() {
            return 11;
        }

        /* JADX INFO: renamed from: ААА04100410А0410, reason: contains not printable characters */
        public static int m1381041004100410() {
            return 0;
        }

        @Override // rrdmyaixwdidvtq.C0032.AbstractC0036
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472, reason: contains not printable characters */
        public String mo1382047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0063 c0063 = new C0063(str);
            int i = 0;
            while (c0063.m14220472047204720472()) {
                if (((m1380041004100410() + f92041004100410) * m1380041004100410()) % m13790410041004100410() != m1381041004100410()) {
                    f92041004100410 = 71;
                }
                int iM1423047204720472 = c0063.m1423047204720472();
                AbstractC0062 abstractC0062M141804720472047204720472 = AbstractC0062.m141804720472047204720472(iM1423047204720472);
                iArr[i] = abstractC0062M141804720472047204720472.mo136204720472047204720472(abstractC0062M141804720472047204720472.mo136504720472(iM1423047204720472) + (c ^ i));
                i++;
            }
            String str2 = new String(iArr, 0, i);
            int iM1380041004100410 = m1380041004100410();
            if ((iM1380041004100410 * (f92041004100410 + iM1380041004100410)) % f910410041004100410 != 0) {
                f92041004100410 = 13;
            }
            return str2;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζζζπζζ, reason: contains not printable characters */
    public static class C0034 extends AbstractC0039 {

        /* JADX INFO: renamed from: Й0419Й04190419ЙЙ, reason: contains not printable characters */
        public static int f93041904190419 = 1;

        /* JADX INFO: renamed from: ЙЙ041904190419ЙЙ, reason: contains not printable characters */
        public static int f94041904190419 = 2;

        /* JADX INFO: renamed from: ЙЙЙ04190419ЙЙ, reason: contains not printable characters */
        public static int f9504190419 = 14;

        @Override // rrdmyaixwdidvtq.C0032.AbstractC0039
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472, reason: contains not printable characters */
        public String mo13830472047204720472(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            C0063 c0063 = new C0063(str);
            int i = f9504190419;
            if ((i * (f93041904190419 + i)) % f94041904190419 != 0) {
                f9504190419 = 9;
                f93041904190419 = 85;
            }
            int i2 = 0;
            while (c0063.m14220472047204720472()) {
                int iM1423047204720472 = c0063.m1423047204720472();
                AbstractC0062 abstractC0062M141804720472047204720472 = AbstractC0062.m141804720472047204720472(iM1423047204720472);
                int iMo136504720472 = abstractC0062M141804720472047204720472.mo136504720472(iM1423047204720472);
                int i3 = f9504190419;
                if ((i3 * (f93041904190419 + i3)) % f94041904190419 != 0) {
                    f9504190419 = 62;
                    f93041904190419 = 15;
                }
                iArr[i2] = abstractC0062M141804720472047204720472.mo136204720472047204720472((iMo136504720472 + (c + i2)) - c2);
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζζζππζ, reason: contains not printable characters */
    public static class C0035 extends AbstractC0036 {

        /* JADX INFO: renamed from: А04100410АААА, reason: contains not printable characters */
        public static int f9604100410 = 1;

        /* JADX INFO: renamed from: А0410ААААА, reason: contains not printable characters */
        public static int f970410 = 67;

        /* JADX INFO: renamed from: АА0410АААА, reason: contains not printable characters */
        public static int f980410 = 0;

        /* JADX INFO: renamed from: ААА0410ААА, reason: contains not printable characters */
        public static int f990410 = 2;

        /* JADX INFO: renamed from: А0410А0410ААА, reason: contains not printable characters */
        public static int m138404100410() {
            return 39;
        }

        /* JADX INFO: renamed from: АА04100410ААА, reason: contains not printable characters */
        public static int m138504100410() {
            return 0;
        }

        @Override // rrdmyaixwdidvtq.C0032.AbstractC0036
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo1382047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0063 c0063 = new C0063(str);
            int i = 0;
            while (c0063.m14220472047204720472()) {
                int iM1423047204720472 = c0063.m1423047204720472();
                AbstractC0062 abstractC0062M141804720472047204720472 = AbstractC0062.m141804720472047204720472(iM1423047204720472);
                int iMo136504720472 = abstractC0062M141804720472047204720472.mo136504720472(iM1423047204720472);
                int i2 = c + c;
                int i3 = f970410;
                if (((f9604100410 + i3) * i3) % f990410 != m138504100410()) {
                    f970410 = m138404100410();
                    f980410 = m138404100410();
                }
                iArr[i] = abstractC0062M141804720472047204720472.mo136204720472047204720472(iMo136504720472 + i2 + i);
                i++;
                int i4 = f970410;
                if (((f9604100410 + i4) * i4) % f990410 != f980410) {
                    f970410 = m138404100410();
                    f980410 = 66;
                }
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζζπζπζ, reason: contains not printable characters */
    public static abstract class AbstractC0036 {
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public abstract String mo1382047204720472(String str, char c);
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζζππζζ, reason: contains not printable characters */
    public static class C0037 extends AbstractC0039 {

        /* JADX INFO: renamed from: А0410А0410041004100410, reason: contains not printable characters */
        public static int f10004100410041004100410 = 0;

        /* JADX INFO: renamed from: АА04100410041004100410, reason: contains not printable characters */
        public static int f10104100410041004100410 = 1;

        /* JADX INFO: renamed from: ААА0410041004100410, reason: contains not printable characters */
        public static int f1020410041004100410 = 70;

        /* JADX INFO: renamed from: Й0419ЙЙЙЙЙ, reason: contains not printable characters */
        public static int f1030419 = 2;

        /* JADX INFO: renamed from: Й04190419ЙЙЙЙ, reason: contains not printable characters */
        public static int m138604190419() {
            return 2;
        }

        /* JADX INFO: renamed from: ЙЙ0419ЙЙЙЙ, reason: contains not printable characters */
        public static int m13870419() {
            return 17;
        }

        @Override // rrdmyaixwdidvtq.C0032.AbstractC0039
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472 */
        public String mo13830472047204720472(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            C0063 c0063 = new C0063(str);
            int i = 0;
            while (c0063.m14220472047204720472()) {
                int iM1423047204720472 = c0063.m1423047204720472();
                AbstractC0062 abstractC0062M141804720472047204720472 = AbstractC0062.m141804720472047204720472(iM1423047204720472);
                int iMo136504720472 = abstractC0062M141804720472047204720472.mo136504720472(iM1423047204720472);
                int i2 = f1020410041004100410;
                if ((i2 * (f10104100410041004100410 + i2)) % m138604190419() != 0) {
                    f1020410041004100410 = 1;
                    f10004100410041004100410 = m13870419();
                }
                int i3 = C0032.m13740472047204720472()[i % C0032.m13740472047204720472().length] ^ ((c + c) + (i * c2));
                int i4 = f1020410041004100410;
                if (((f10104100410041004100410 + i4) * i4) % f1030419 != f10004100410041004100410) {
                    f1020410041004100410 = m13870419();
                    f10004100410041004100410 = m13870419();
                }
                iArr[i] = abstractC0062M141804720472047204720472.mo136204720472047204720472(iMo136504720472 + i3);
                i++;
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζπζζπζ, reason: contains not printable characters */
    public static class C0038 extends AbstractC0039 {

        /* JADX INFO: renamed from: А04100410ААА0410, reason: contains not printable characters */
        public static int f104041004100410 = 80;

        /* JADX INFO: renamed from: ААА0410АА0410, reason: contains not printable characters */
        public static int f10504100410 = 1;

        /* JADX INFO: renamed from: АААААА0410, reason: contains not printable characters */
        public static int f1060410;

        /* JADX INFO: renamed from: А04100410041004100410А, reason: contains not printable characters */
        public static int m138804100410041004100410() {
            return 3;
        }

        /* JADX INFO: renamed from: А0410АААА0410, reason: contains not printable characters */
        public static int m138904100410() {
            return 1;
        }

        /* JADX INFO: renamed from: АА0410ААА0410, reason: contains not printable characters */
        public static int m139004100410() {
            return 2;
        }

        @Override // rrdmyaixwdidvtq.C0032.AbstractC0039
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472 */
        public String mo13830472047204720472(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            C0063 c0063 = new C0063(str);
            int i = 0;
            while (c0063.m14220472047204720472()) {
                int iM1423047204720472 = c0063.m1423047204720472();
                AbstractC0062 abstractC0062M141804720472047204720472 = AbstractC0062.m141804720472047204720472(iM1423047204720472);
                int iMo136504720472 = abstractC0062M141804720472047204720472.mo136504720472(iM1423047204720472);
                int iM138804100410041004100410 = (m138804100410041004100410() + m138904100410()) * m138804100410041004100410();
                int iM139004100410 = m139004100410();
                int i2 = f104041004100410;
                if ((i2 * (f10504100410 + i2)) % m139004100410() != 0) {
                    f104041004100410 = m138804100410041004100410();
                    f1060410 = 60;
                }
                if (iM138804100410041004100410 % iM139004100410 != f1060410) {
                    f1060410 = m138804100410041004100410();
                }
                iArr[i] = abstractC0062M141804720472047204720472.mo136204720472047204720472((iMo136504720472 - (c + i)) + c2);
                i++;
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζπζπζζ, reason: contains not printable characters */
    public static abstract class AbstractC0039 {
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472 */
        public abstract String mo13830472047204720472(String str, char c, char c2);
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζππζζζ, reason: contains not printable characters */
    public static class C0040 extends AbstractC0036 {

        /* JADX INFO: renamed from: Й041904190419Й0419Й, reason: contains not printable characters */
        public static int f1070419041904190419 = 2;

        /* JADX INFO: renamed from: Й0419Й0419Й0419Й, reason: contains not printable characters */
        public static int f108041904190419 = 7;

        /* JADX INFO: renamed from: ЙЙ04190419Й0419Й, reason: contains not printable characters */
        public static int f109041904190419 = 1;

        /* JADX INFO: renamed from: Й0419ЙЙ04190419Й, reason: contains not printable characters */
        public static int m1391041904190419() {
            return 2;
        }

        /* JADX INFO: renamed from: ЙЙЙЙ04190419Й, reason: contains not printable characters */
        public static int m139204190419() {
            return 20;
        }

        @Override // rrdmyaixwdidvtq.C0032.AbstractC0036
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo1382047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0063 c0063 = new C0063(str);
            int i = 0;
            while (c0063.m14220472047204720472()) {
                int iM1423047204720472 = c0063.m1423047204720472();
                int i2 = f108041904190419;
                if ((i2 * (f109041904190419 + i2)) % f1070419041904190419 != 0) {
                    f108041904190419 = 73;
                    f109041904190419 = m139204190419();
                }
                AbstractC0062 abstractC0062M141804720472047204720472 = AbstractC0062.m141804720472047204720472(iM1423047204720472);
                iArr[i] = abstractC0062M141804720472047204720472.mo136204720472047204720472(abstractC0062M141804720472047204720472.mo136504720472(iM1423047204720472) - (c ^ i));
                i++;
            }
            String str2 = new String(iArr, 0, i);
            int i3 = f108041904190419;
            if ((i3 * (f109041904190419 + i3)) % m1391041904190419() != 0) {
                f108041904190419 = m139204190419();
                f109041904190419 = m139204190419();
            }
            return str2;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζππζπζ, reason: contains not printable characters */
    public static class C0041 extends AbstractC0039 {

        /* JADX INFO: renamed from: А0410041004100410АА, reason: contains not printable characters */
        public static int f1100410041004100410 = 0;

        /* JADX INFO: renamed from: А04100410АА0410А, reason: contains not printable characters */
        public static int f111041004100410 = 2;

        /* JADX INFO: renamed from: АА041004100410АА, reason: contains not printable characters */
        public static int f112041004100410 = 9;

        /* JADX INFO: renamed from: ААААА0410А, reason: contains not printable characters */
        public static int f1130410 = 1;

        /* JADX INFO: renamed from: А0410ААА0410А, reason: contains not printable characters */
        public static int m139304100410() {
            return 2;
        }

        /* JADX INFO: renamed from: АА0410АА0410А, reason: contains not printable characters */
        public static int m139404100410() {
            return 77;
        }

        @Override // rrdmyaixwdidvtq.C0032.AbstractC0039
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472 */
        public String mo13830472047204720472(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            C0063 c0063 = new C0063(str);
            int i = 0;
            while (c0063.m14220472047204720472()) {
                int iM1423047204720472 = c0063.m1423047204720472();
                AbstractC0062 abstractC0062M141804720472047204720472 = AbstractC0062.m141804720472047204720472(iM1423047204720472);
                iArr[i] = abstractC0062M141804720472047204720472.mo136204720472047204720472(abstractC0062M141804720472047204720472.mo136504720472(iM1423047204720472) - (C0032.m13740472047204720472()[i % C0032.m13740472047204720472().length] ^ ((i * c2) + c)));
                i++;
                int i2 = f112041004100410;
                if (((f1130410 + i2) * i2) % m139304100410() != f1100410041004100410) {
                    f112041004100410 = 17;
                    f1100410041004100410 = m139404100410();
                    int i3 = f112041004100410;
                    if ((i3 * (f1130410 + i3)) % f111041004100410 != 0) {
                        f112041004100410 = 32;
                        f1100410041004100410 = m139404100410();
                    }
                }
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πζπππζζ, reason: contains not printable characters */
    public static class C0042 extends AbstractC0036 {

        /* JADX INFO: renamed from: А04100410АА04100410, reason: contains not printable characters */
        public static int f1140410041004100410 = 1;

        /* JADX INFO: renamed from: А0410А0410А04100410, reason: contains not printable characters */
        public static int f1150410041004100410 = 1;

        /* JADX INFO: renamed from: АА04100410А04100410, reason: contains not printable characters */
        public static int f1160410041004100410 = 2;

        /* JADX INFO: renamed from: ААА0410А04100410, reason: contains not printable characters */
        public static int f117041004100410;

        /* JADX INFO: renamed from: А041004100410А04100410, reason: contains not printable characters */
        public static int m139504100410041004100410() {
            return 27;
        }

        @Override // rrdmyaixwdidvtq.C0032.AbstractC0036
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo1382047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0063 c0063 = new C0063(str);
            int i = f1140410041004100410;
            if (((f1150410041004100410 + i) * i) % f1160410041004100410 != f117041004100410) {
                f1140410041004100410 = 6;
                f117041004100410 = 77;
            }
            int i2 = 0;
            while (c0063.m14220472047204720472()) {
                int iM1423047204720472 = c0063.m1423047204720472();
                AbstractC0062 abstractC0062M141804720472047204720472 = AbstractC0062.m141804720472047204720472(iM1423047204720472);
                int iMo136504720472 = abstractC0062M141804720472047204720472.mo136504720472(iM1423047204720472);
                int i3 = f1140410041004100410;
                if ((i3 * (f1150410041004100410 + i3)) % f1160410041004100410 != 0) {
                    f1140410041004100410 = m139504100410041004100410();
                    f117041004100410 = 80;
                }
                iArr[i2] = abstractC0062M141804720472047204720472.mo136204720472047204720472(iMo136504720472 + c + c + c + i2);
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$ππζζζπζ, reason: contains not printable characters */
    public static class C0043 extends AbstractC0036 {

        /* JADX INFO: renamed from: А041004100410АА0410, reason: contains not printable characters */
        public static int f1180410041004100410 = 2;

        /* JADX INFO: renamed from: А0410А0410АА0410, reason: contains not printable characters */
        public static int f119041004100410 = 97;

        /* JADX INFO: renamed from: АА04100410АА0410, reason: contains not printable characters */
        public static int f120041004100410 = 1;

        /* JADX INFO: renamed from: АААА0410А0410, reason: contains not printable characters */
        public static int m139604100410() {
            return 2;
        }

        @Override // rrdmyaixwdidvtq.C0032.AbstractC0036
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo1382047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0063 c0063 = new C0063(str);
            int i = f119041004100410;
            if ((i * (f120041004100410 + i)) % f1180410041004100410 != 0) {
                f119041004100410 = m139604100410();
                f120041004100410 = m139604100410();
                int iM139604100410 = m139604100410();
                if ((iM139604100410 * (f120041004100410 + iM139604100410)) % f1180410041004100410 != 0) {
                    f119041004100410 = 52;
                    f120041004100410 = 19;
                }
            }
            int i2 = 0;
            while (c0063.m14220472047204720472()) {
                int iM1423047204720472 = c0063.m1423047204720472();
                AbstractC0062 abstractC0062M141804720472047204720472 = AbstractC0062.m141804720472047204720472(iM1423047204720472);
                iArr[i2] = abstractC0062M141804720472047204720472.mo136204720472047204720472(abstractC0062M141804720472047204720472.mo136504720472(iM1423047204720472) - (((c + c) + c) + i2));
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$ππζζπζζ, reason: contains not printable characters */
    public static class C0044 extends AbstractC0039 {

        /* JADX INFO: renamed from: Й0419ЙЙ0419ЙЙ, reason: contains not printable characters */
        public static int f12104190419 = 1;

        /* JADX INFO: renamed from: ЙЙ0419Й0419ЙЙ, reason: contains not printable characters */
        public static int f12204190419 = 2;

        /* JADX INFO: renamed from: ЙЙЙЙ0419ЙЙ, reason: contains not printable characters */
        public static int f1230419 = 95;

        /* JADX INFO: renamed from: Й04190419Й0419ЙЙ, reason: contains not printable characters */
        public static int m1397041904190419() {
            return 16;
        }

        @Override // rrdmyaixwdidvtq.C0032.AbstractC0039
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472 */
        public String mo13830472047204720472(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            C0063 c0063 = new C0063(str);
            int i = 0;
            while (c0063.m14220472047204720472()) {
                int iM1423047204720472 = c0063.m1423047204720472();
                AbstractC0062 abstractC0062M141804720472047204720472 = AbstractC0062.m141804720472047204720472(iM1423047204720472);
                int iMo136204720472047204720472 = abstractC0062M141804720472047204720472.mo136204720472047204720472(abstractC0062M141804720472047204720472.mo136504720472(iM1423047204720472) - ((i * c2) ^ c));
                int i2 = f1230419;
                if ((i2 * (f12104190419 + i2)) % f12204190419 != 0) {
                    f1230419 = m1397041904190419();
                    f12104190419 = 67;
                }
                iArr[i] = iMo136204720472047204720472;
                i++;
                int i3 = f1230419;
                if ((i3 * (f12104190419 + i3)) % f12204190419 != 0) {
                    f1230419 = 72;
                    f12104190419 = m1397041904190419();
                }
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$ππζζππζ, reason: contains not printable characters */
    public static class C0045 extends AbstractC0036 {

        /* JADX INFO: renamed from: Ѧ0466Ѧ0466046604660466, reason: contains not printable characters */
        public static int f12404660466046604660466 = 2;

        /* JADX INFO: renamed from: ѦѦ0466Ѧ046604660466, reason: contains not printable characters */
        public static int f1250466046604660466 = 41;

        /* JADX INFO: renamed from: ѦѦѦ0466046604660466, reason: contains not printable characters */
        public static int f1260466046604660466 = 1;

        /* JADX INFO: renamed from: Ѧ04660466Ѧ046604660466, reason: contains not printable characters */
        public static int m139804660466046604660466() {
            return 0;
        }

        /* JADX INFO: renamed from: ѦѦ04660466046604660466, reason: contains not printable characters */
        public static int m139904660466046604660466() {
            return 4;
        }

        @Override // rrdmyaixwdidvtq.C0032.AbstractC0036
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo1382047204720472(String str, char c) {
            int length = str.length();
            int i = f1250466046604660466;
            if (((f1260466046604660466 + i) * i) % f12404660466046604660466 != m139804660466046604660466()) {
                f1250466046604660466 = m139904660466046604660466();
                f1260466046604660466 = 27;
            }
            int[] iArr = new int[length];
            int i2 = f1250466046604660466;
            if ((i2 * (f1260466046604660466 + i2)) % f12404660466046604660466 != 0) {
                f1250466046604660466 = m139904660466046604660466();
                f1260466046604660466 = 27;
            }
            C0063 c0063 = new C0063(str);
            int i3 = 0;
            while (c0063.m14220472047204720472()) {
                int iM1423047204720472 = c0063.m1423047204720472();
                AbstractC0062 abstractC0062M141804720472047204720472 = AbstractC0062.m141804720472047204720472(iM1423047204720472);
                iArr[i3] = abstractC0062M141804720472047204720472.mo136204720472047204720472(abstractC0062M141804720472047204720472.mo136504720472(iM1423047204720472) - (C0032.m13740472047204720472()[i3 % C0032.m13740472047204720472().length] ^ (c + i3)));
                i3++;
            }
            return new String(iArr, 0, i3);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$ππζπζπζ, reason: contains not printable characters */
    public static class C0046 extends AbstractC0039 {

        /* JADX INFO: renamed from: А041004100410А0410А, reason: contains not printable characters */
        public static int f1270410041004100410 = 2;

        /* JADX INFO: renamed from: А0410А0410А0410А, reason: contains not printable characters */
        public static int f128041004100410 = 0;

        /* JADX INFO: renamed from: АА04100410А0410А, reason: contains not printable characters */
        public static int f129041004100410 = 1;

        /* JADX INFO: renamed from: ААА0410А0410А, reason: contains not printable characters */
        public static int f13004100410 = 82;

        /* JADX INFO: renamed from: АААА04100410А, reason: contains not printable characters */
        public static int m140004100410() {
            return 48;
        }

        @Override // rrdmyaixwdidvtq.C0032.AbstractC0039
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472 */
        public String mo13830472047204720472(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            C0063 c0063 = new C0063(str);
            int i = 0;
            while (c0063.m14220472047204720472()) {
                int i2 = f13004100410;
                if (((f129041004100410 + i2) * i2) % f1270410041004100410 != f128041004100410) {
                    f13004100410 = 88;
                    f128041004100410 = m140004100410();
                }
                int iM1423047204720472 = c0063.m1423047204720472();
                AbstractC0062 abstractC0062M141804720472047204720472 = AbstractC0062.m141804720472047204720472(iM1423047204720472);
                iArr[i] = abstractC0062M141804720472047204720472.mo136204720472047204720472((abstractC0062M141804720472047204720472.mo136504720472(iM1423047204720472) - (c + i)) - c2);
                i++;
                int i3 = f13004100410;
                if ((i3 * (f129041004100410 + i3)) % f1270410041004100410 != 0) {
                    f13004100410 = m140004100410();
                    f128041004100410 = 31;
                }
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$ππζππζζ, reason: contains not printable characters */
    public static class C0047 extends AbstractC0036 {

        /* JADX INFO: renamed from: А0410АА041004100410, reason: contains not printable characters */
        public static int f1310410041004100410 = 1;

        /* JADX INFO: renamed from: АА0410А041004100410, reason: contains not printable characters */
        public static int f1320410041004100410 = 2;

        /* JADX INFO: renamed from: АААА041004100410, reason: contains not printable characters */
        public static int f133041004100410 = 56;

        /* JADX INFO: renamed from: А04100410А041004100410, reason: contains not printable characters */
        public static int m140104100410041004100410() {
            return 24;
        }

        @Override // rrdmyaixwdidvtq.C0032.AbstractC0036
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo1382047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0063 c0063 = new C0063(str);
            int i = f133041004100410;
            if ((i * (f1310410041004100410 + i)) % f1320410041004100410 != 0) {
                f133041004100410 = 51;
                f1310410041004100410 = m140104100410041004100410();
            }
            int i2 = 0;
            while (c0063.m14220472047204720472()) {
                int iM1423047204720472 = c0063.m1423047204720472();
                AbstractC0062 abstractC0062M141804720472047204720472 = AbstractC0062.m141804720472047204720472(iM1423047204720472);
                iArr[i2] = abstractC0062M141804720472047204720472.mo136204720472047204720472(abstractC0062M141804720472047204720472.mo136504720472(iM1423047204720472) - ((c + c) + i2));
                i2++;
                int i3 = f133041004100410;
                if ((i3 * (f1310410041004100410 + i3)) % f1320410041004100410 != 0) {
                    f133041004100410 = 53;
                    f1310410041004100410 = m140104100410041004100410();
                }
            }
            return new String(iArr, 0, i2);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πππζζπζ, reason: contains not printable characters */
    public static class C0048 extends AbstractC0039 {

        /* JADX INFO: renamed from: А04100410А04100410А, reason: contains not printable characters */
        public static int f1340410041004100410 = 1;

        /* JADX INFO: renamed from: А0410А041004100410А, reason: contains not printable characters */
        public static int f1350410041004100410 = 43;

        /* JADX INFO: renamed from: АА0410А04100410А, reason: contains not printable characters */
        public static int f136041004100410 = 0;

        /* JADX INFO: renamed from: ААА041004100410А, reason: contains not printable characters */
        public static int f137041004100410 = 2;

        /* JADX INFO: renamed from: А0410АА04100410А, reason: contains not printable characters */
        public static int m1402041004100410() {
            return 79;
        }

        /* JADX INFO: renamed from: АА0410041004100410А, reason: contains not printable characters */
        public static int m14030410041004100410() {
            return 0;
        }

        @Override // rrdmyaixwdidvtq.C0032.AbstractC0039
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472 */
        public String mo13830472047204720472(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            C0063 c0063 = new C0063(str);
            int i = 0;
            while (c0063.m14220472047204720472()) {
                int iM1423047204720472 = c0063.m1423047204720472();
                AbstractC0062 abstractC0062M141804720472047204720472 = AbstractC0062.m141804720472047204720472(iM1423047204720472);
                int iMo136204720472047204720472 = abstractC0062M141804720472047204720472.mo136204720472047204720472(abstractC0062M141804720472047204720472.mo136504720472(iM1423047204720472) + ((i * c2) ^ c));
                int i2 = f1350410041004100410;
                if (((f1340410041004100410 + i2) * i2) % f137041004100410 != m14030410041004100410()) {
                    f1350410041004100410 = 12;
                    f136041004100410 = m1402041004100410();
                }
                iArr[i] = iMo136204720472047204720472;
                i++;
                if (((m1402041004100410() + f1340410041004100410) * m1402041004100410()) % f137041004100410 != f136041004100410) {
                    f136041004100410 = 29;
                }
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πππζπζζ, reason: contains not printable characters */
    public static class C0049 extends AbstractC0039 {

        /* JADX INFO: renamed from: Й041904190419ЙЙЙ, reason: contains not printable characters */
        public static int f138041904190419 = 2;

        /* JADX INFO: renamed from: Й0419Й0419ЙЙЙ, reason: contains not printable characters */
        public static int f13904190419 = 0;

        /* JADX INFO: renamed from: ЙЙ04190419ЙЙЙ, reason: contains not printable characters */
        public static int f14004190419 = 1;

        /* JADX INFO: renamed from: ЙЙЙ0419ЙЙЙ, reason: contains not printable characters */
        public static int f1410419 = 27;

        @Override // rrdmyaixwdidvtq.C0032.AbstractC0039
        /* JADX INFO: renamed from: Ѳ0472Ѳ0472Ѳ04720472 */
        public String mo13830472047204720472(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            C0063 c0063 = new C0063(str);
            int i = 0;
            while (c0063.m14220472047204720472()) {
                int iM1423047204720472 = c0063.m1423047204720472();
                int i2 = f1410419;
                if ((i2 * (f14004190419 + i2)) % f138041904190419 != 0) {
                    f1410419 = 19;
                    f13904190419 = 1;
                }
                AbstractC0062 abstractC0062M141804720472047204720472 = AbstractC0062.m141804720472047204720472(iM1423047204720472);
                iArr[i] = abstractC0062M141804720472047204720472.mo136204720472047204720472(abstractC0062M141804720472047204720472.mo136504720472(iM1423047204720472) + c + i + c2);
                i++;
                int i3 = f1410419;
                if (((f14004190419 + i3) * i3) % f138041904190419 != f13904190419) {
                    f1410419 = 55;
                    f13904190419 = 56;
                }
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$ππππζζζ, reason: contains not printable characters */
    public static class C0050 extends AbstractC0036 {

        /* JADX INFO: renamed from: Й0419041904190419ЙЙ, reason: contains not printable characters */
        public static int f1420419041904190419 = 46;

        /* JADX INFO: renamed from: Й04190419ЙЙ0419Й, reason: contains not printable characters */
        public static int f143041904190419 = 0;

        /* JADX INFO: renamed from: Й0419ЙЙЙ0419Й, reason: contains not printable characters */
        public static int f14404190419 = 2;

        /* JADX INFO: renamed from: ЙЙЙЙЙ0419Й, reason: contains not printable characters */
        public static int f1450419 = 1;

        /* JADX INFO: renamed from: ЙЙ0419ЙЙ0419Й, reason: contains not printable characters */
        public static int m140404190419() {
            return 59;
        }

        /* JADX INFO: renamed from: ЙЙЙ0419Й0419Й, reason: contains not printable characters */
        public static int m140504190419() {
            return 2;
        }

        @Override // rrdmyaixwdidvtq.C0032.AbstractC0036
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo1382047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0063 c0063 = new C0063(str);
            int i = f1420419041904190419;
            if ((i * (f1450419 + i)) % f14404190419 != 0) {
                f1420419041904190419 = 5;
                f1450419 = m140404190419();
            }
            int i2 = 0;
            while (c0063.m14220472047204720472()) {
                int iM1423047204720472 = c0063.m1423047204720472();
                AbstractC0062 abstractC0062M141804720472047204720472 = AbstractC0062.m141804720472047204720472(iM1423047204720472);
                int iMo136504720472 = abstractC0062M141804720472047204720472.mo136504720472(iM1423047204720472);
                int i3 = f1420419041904190419;
                if (((f1450419 + i3) * i3) % m140504190419() != f143041904190419) {
                    f1420419041904190419 = 85;
                    f143041904190419 = 37;
                }
                iArr[i2] = abstractC0062M141804720472047204720472.mo136204720472047204720472(iMo136504720472 + c + i2);
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$ππππζπζ, reason: contains not printable characters */
    public static class C0051 extends AbstractC0036 {

        /* JADX INFO: renamed from: А041004100410ААА, reason: contains not printable characters */
        public static int f146041004100410 = 96;

        /* JADX INFO: renamed from: А04100410А0410АА, reason: contains not printable characters */
        public static int f147041004100410 = 0;

        /* JADX INFO: renamed from: А0410АА0410АА, reason: contains not printable characters */
        public static int f14804100410 = 2;

        /* JADX INFO: renamed from: АААА0410АА, reason: contains not printable characters */
        public static int f1490410 = 1;

        /* JADX INFO: renamed from: А0410А04100410АА, reason: contains not printable characters */
        public static int m1406041004100410() {
            return 2;
        }

        /* JADX INFO: renamed from: АА0410А0410АА, reason: contains not printable characters */
        public static int m140704100410() {
            return 23;
        }

        /* JADX INFO: renamed from: ААА04100410АА, reason: contains not printable characters */
        public static int m140804100410() {
            return 1;
        }

        @Override // rrdmyaixwdidvtq.C0032.AbstractC0036
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo1382047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0063 c0063 = new C0063(str);
            int i = 0;
            while (c0063.m14220472047204720472()) {
                int iM1423047204720472 = c0063.m1423047204720472();
                AbstractC0062 abstractC0062M141804720472047204720472 = AbstractC0062.m141804720472047204720472(iM1423047204720472);
                int iMo136504720472 = abstractC0062M141804720472047204720472.mo136504720472(iM1423047204720472);
                int i2 = c + i;
                if (((f146041004100410 + m140804100410()) * f146041004100410) % m1406041004100410() != f147041004100410) {
                    f146041004100410 = m140704100410();
                    f147041004100410 = m140704100410();
                }
                iArr[i] = abstractC0062M141804720472047204720472.mo136204720472047204720472(iMo136504720472 - i2);
                i++;
                int i3 = f146041004100410;
                if ((i3 * (f1490410 + i3)) % f14804100410 != 0) {
                    f146041004100410 = 43;
                    f1490410 = m140704100410();
                }
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζππζ$πππππζζ, reason: contains not printable characters */
    public static class C0052 extends AbstractC0036 {

        /* JADX INFO: renamed from: А0410041004100410А0410, reason: contains not printable characters */
        public static int f15004100410041004100410 = 1;

        /* JADX INFO: renamed from: АА041004100410А0410, reason: contains not printable characters */
        public static int f1510410041004100410 = 71;

        /* JADX INFO: renamed from: АА0410АА04100410, reason: contains not printable characters */
        public static int f152041004100410 = 0;

        /* JADX INFO: renamed from: ААААА04100410, reason: contains not printable characters */
        public static int f15304100410 = 2;

        /* JADX INFO: renamed from: А0410ААА04100410, reason: contains not printable characters */
        public static int m1409041004100410() {
            return 19;
        }

        @Override // rrdmyaixwdidvtq.C0032.AbstractC0036
        /* JADX INFO: renamed from: ѲѲѲ0472Ѳ04720472 */
        public String mo1382047204720472(String str, char c) {
            int[] iArr = new int[str.length()];
            C0063 c0063 = new C0063(str);
            int i = 0;
            while (true) {
                int i2 = f1510410041004100410;
                if (((f15004100410041004100410 + i2) * i2) % f15304100410 != f152041004100410) {
                    f1510410041004100410 = 42;
                    f152041004100410 = m1409041004100410();
                }
                if (!c0063.m14220472047204720472()) {
                    return new String(iArr, 0, i);
                }
                int iM1423047204720472 = c0063.m1423047204720472();
                AbstractC0062 abstractC0062M141804720472047204720472 = AbstractC0062.m141804720472047204720472(iM1423047204720472);
                int i3 = f1510410041004100410;
                if ((i3 * (f15004100410041004100410 + i3)) % f15304100410 != 0) {
                    f1510410041004100410 = m1409041004100410();
                    f15004100410041004100410 = m1409041004100410();
                }
                iArr[i] = abstractC0062M141804720472047204720472.mo136204720472047204720472(abstractC0062M141804720472047204720472.mo136504720472(iM1423047204720472) + (C0032.m13740472047204720472()[i % C0032.m13740472047204720472().length] ^ ((c + c) + i)));
                i++;
            }
        }
    }

    static {
        if (((f89046604660466 + m13700466046604660466()) * f89046604660466) % f90046604660466 != f880466046604660466) {
            f89046604660466 = m13690466046604660466();
            f880466046604660466 = m13690466046604660466();
            int iM13690466046604660466 = m13690466046604660466();
            if ((iM13690466046604660466 * (f870466046604660466 + iM13690466046604660466)) % f90046604660466 != 0) {
                f89046604660466 = m13690466046604660466();
                f880466046604660466 = 32;
            }
        }
        f82041F041F041F041F041F = 48;
    }

    /* JADX INFO: renamed from: Ѧ046604660466Ѧ04660466, reason: contains not printable characters */
    public static int m136804660466046604660466() {
        return 2;
    }

    /* JADX INFO: renamed from: Ѧ0466Ѧ0466Ѧ04660466, reason: contains not printable characters */
    public static int m13690466046604660466() {
        return 48;
    }

    /* JADX INFO: renamed from: Ѧ0466ѦѦ046604660466, reason: contains not printable characters */
    public static int m13700466046604660466() {
        return 1;
    }

    /* JADX INFO: renamed from: ѦѦѦѦ046604660466, reason: contains not printable characters */
    public static int m1371046604660466() {
        return 0;
    }

    /* JADX INFO: renamed from: Ѳ047204720472Ѳ04720472, reason: contains not printable characters */
    private static String m137204720472047204720472(String str, char c, char c2) {
        int i = f89046604660466;
        if ((i * (f870466046604660466 + i)) % f90046604660466 != 0) {
            f89046604660466 = 28;
            f880466046604660466 = m13690466046604660466();
        }
        m13760472047204720472();
        try {
            AbstractC0036 abstractC0036 = f83041F041F041F041F.get(c2);
            int i2 = f89046604660466;
            if (((f870466046604660466 + i2) * i2) % f90046604660466 != m1371046604660466()) {
                f89046604660466 = m13690466046604660466();
                f880466046604660466 = 7;
            }
            return abstractC0036.mo1382047204720472(str, c);
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: Ѳ04720472Ѳ047204720472, reason: contains not printable characters */
    public static String m137304720472047204720472(String str, char c, char c2) {
        int i = f89046604660466;
        int i2 = f870466046604660466;
        int i3 = f90046604660466;
        if (((i + i2) * i) % i3 != f880466046604660466) {
            if ((i * (i2 + i)) % i3 != 0) {
                f89046604660466 = m13690466046604660466();
                f880466046604660466 = m13690466046604660466();
            }
            f89046604660466 = m13690466046604660466();
            f880466046604660466 = 98;
        }
        return m137204720472047204720472(str, c, c2).intern();
    }

    /* JADX INFO: renamed from: Ѳ0472ѲѲ047204720472, reason: contains not printable characters */
    public static /* synthetic */ char[] m13740472047204720472() {
        if (((m13690466046604660466() + f870466046604660466) * m13690466046604660466()) % f90046604660466 != f880466046604660466) {
            f89046604660466 = m13690466046604660466();
            f880466046604660466 = m13690466046604660466();
        }
        return f86041F041F;
    }

    /* JADX INFO: renamed from: ѲѲ04720472Ѳ04720472, reason: contains not printable characters */
    public static void m13750472047204720472(int i) {
        int i2 = f89046604660466;
        if (((f870466046604660466 + i2) * i2) % f90046604660466 != f880466046604660466) {
            f89046604660466 = 46;
            f880466046604660466 = m13690466046604660466();
        }
        if (i > 128 || i < 0) {
            i = 0;
        }
        f82041F041F041F041F041F = i;
        int i3 = f89046604660466;
        if ((i3 * (f870466046604660466 + i3)) % f90046604660466 != 0) {
            f89046604660466 = m13690466046604660466();
            f870466046604660466 = m13690466046604660466();
        }
    }

    /* JADX INFO: renamed from: ѲѲ0472Ѳ047204720472, reason: contains not printable characters */
    private static synchronized void m13760472047204720472() {
        try {
            if (f85041F041F041F) {
                f85041F041F041F = false;
                int i = f89046604660466;
                if ((i * (f870466046604660466 + i)) % f90046604660466 != 0) {
                    f89046604660466 = 0;
                    f880466046604660466 = 5;
                }
                f86041F041F = new char[]{0, 25237, 25127, 25031, 24443, 24359, 24203, 23671, 23593, 22993, 22871, 22769, 22691, 22573, 21683, 21589, 21517, 21407, 21319, 20183, 20113, 19267, 19181, 18541, 18451, 18367, 18269, 17419, 17341, 17231, 17123, 17029, 16937, 16843, 15803, 15733, 15643, 15551, 14249, 14143, 14011, 13907, 13829, 13723, 13669, 13553};
                f83041F041F041F041F = new ArrayList(10);
                f84041F041F041F041F = new ArrayList(8);
                f83041F041F041F041F.add(new C0051());
                f83041F041F041F041F.add(new C0047());
                f83041F041F041F041F.add(new C0043());
                f83041F041F041F041F.add(new C0050());
                f83041F041F041F041F.add(new C0035());
                int i2 = f89046604660466;
                if (((f870466046604660466 + i2) * i2) % f90046604660466 != f880466046604660466) {
                    f89046604660466 = 7;
                    f880466046604660466 = 50;
                }
                f83041F041F041F041F.add(new C0042());
                f83041F041F041F041F.add(new C0033());
                f83041F041F041F041F.add(new C0040());
                f83041F041F041F041F.add(new C0045());
                f83041F041F041F041F.add(new C0052());
                f84041F041F041F041F.add(new C0038());
                f84041F041F041F041F.add(new C0034());
                f84041F041F041F041F.add(new C0046());
                List<AbstractC0039> list = f84041F041F041F041F;
                C0049 c0049 = new C0049();
                int i3 = f89046604660466;
                if (((f870466046604660466 + i3) * i3) % f90046604660466 != f880466046604660466) {
                    f89046604660466 = m13690466046604660466();
                    f880466046604660466 = 31;
                }
                list.add(c0049);
                f84041F041F041F041F.add(new C0048());
                f84041F041F041F041F.add(new C0044());
                f84041F041F041F041F.add(new C0041());
                f84041F041F041F041F.add(new C0037());
                Collections.shuffle(f83041F041F041F041F, new Random(f82041F041F041F041F041F));
                Collections.shuffle(f84041F041F041F041F, new Random(f82041F041F041F041F041F));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ѲѲѲ0472047204720472, reason: contains not printable characters */
    public static String m13770472047204720472(String str, char c, char c2, char c3) {
        int i = f89046604660466;
        if (((f870466046604660466 + i) * i) % f90046604660466 != f880466046604660466) {
            f89046604660466 = m13690466046604660466();
            f880466046604660466 = m13690466046604660466();
        }
        int i2 = f89046604660466;
        if ((i2 * (f870466046604660466 + i2)) % m136804660466046604660466() != 0) {
            f89046604660466 = 11;
            f880466046604660466 = 38;
        }
        return m1378047204720472(str, c, c2, c3).intern();
    }

    /* JADX INFO: renamed from: ѲѲѲѲ047204720472, reason: contains not printable characters */
    private static String m1378047204720472(String str, char c, char c2, char c3) {
        m13760472047204720472();
        try {
            List<AbstractC0039> list = f84041F041F041F041F;
            int i = f89046604660466;
            if (((f870466046604660466 + i) * i) % f90046604660466 != m1371046604660466()) {
                f89046604660466 = 68;
                f880466046604660466 = 2;
            }
            AbstractC0039 abstractC0039 = list.get(c3);
            int i2 = f89046604660466;
            if (((f870466046604660466 + i2) * i2) % m136804660466046604660466() != f880466046604660466) {
                f89046604660466 = 60;
                f880466046604660466 = 85;
            }
            return abstractC0039.mo13830472047204720472(str, c, c2);
        } catch (Exception unused) {
            return "";
        }
    }
}
