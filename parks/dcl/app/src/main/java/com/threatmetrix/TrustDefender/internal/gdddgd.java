package com.threatmetrix.TrustDefender.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
public class gdddgd {

    /* JADX INFO: renamed from: b0431043104310431бб, reason: contains not printable characters */
    public static int f1411b0431043104310431 = 1;

    /* JADX INFO: renamed from: b04310431б0431бб, reason: contains not printable characters */
    private static int f1412b043104310431 = 0;

    /* JADX INFO: renamed from: b0431б04310431бб, reason: contains not printable characters */
    public static int f1413b043104310431 = 52;

    /* JADX INFO: renamed from: b0431бб0431бб, reason: contains not printable characters */
    private static ArrayList<dddgdd> f1414b04310431 = null;

    /* JADX INFO: renamed from: bб043104310431бб, reason: contains not printable characters */
    public static int f1415b043104310431 = 0;

    /* JADX INFO: renamed from: bб0431б0431бб, reason: contains not printable characters */
    private static ArrayList<dgggdd> f1416b04310431 = null;

    /* JADX INFO: renamed from: bбб04310431бб, reason: contains not printable characters */
    private static boolean f1417b04310431 = false;

    /* JADX INFO: renamed from: bбббб0431б, reason: contains not printable characters */
    public static int f1418b0431 = 2;

    public static class ddddgd extends dddgdd {

        /* JADX INFO: renamed from: b04310431бб0431б, reason: contains not printable characters */
        public static int f1419b043104310431 = 1;

        /* JADX INFO: renamed from: b0431ббб0431б, reason: contains not printable characters */
        public static int f1420b04310431 = 67;

        /* JADX INFO: renamed from: bб0431бб0431б, reason: contains not printable characters */
        public static int f1421b04310431 = 0;

        /* JADX INFO: renamed from: bбб0431б0431б, reason: contains not printable characters */
        public static int f1422b04310431 = 2;

        @Override // com.threatmetrix.TrustDefender.internal.gdddgd.dddgdd
        /* JADX INFO: renamed from: bээээ044Dээ, reason: contains not printable characters */
        public String mo6230b044D(String str, char c) {
            int[] iArr = new int[str.length()];
            int i = f1420b04310431;
            if ((i * (f1419b043104310431 + i)) % f1422b04310431 != 0) {
                f1420b04310431 = 34;
                f1421b04310431 = 77;
            }
            ddgddd ddgdddVar = new ddgddd(str);
            int i2 = 0;
            while (ddgdddVar.m6207b044D044D044D044D()) {
                int i3 = f1420b04310431;
                if (((f1419b043104310431 + i3) * i3) % f1422b04310431 != f1421b04310431) {
                    f1420b04310431 = 51;
                    f1421b04310431 = 67;
                }
                int iM6208b044D044D044D044D = ddgdddVar.m6208b044D044D044D044D();
                ddgdgd ddgdgdVarM6212b044D = ddgdgd.m6212b044D(iM6208b044D044D044D044D);
                iArr[i2] = ddgdgdVarM6212b044D.mo6216b044D(ddgdgdVarM6212b044D.mo6215b044D(iM6208b044D044D044D044D) + c + i2);
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    public static abstract class dddgdd {
        /* JADX INFO: renamed from: bээээ044Dээ */
        public abstract String mo6230b044D(String str, char c);
    }

    public static class ddggdd extends dddgdd {

        /* JADX INFO: renamed from: b04310431043104310431б, reason: contains not printable characters */
        public static int f1423b04310431043104310431 = 2;

        /* JADX INFO: renamed from: b0431б043104310431б, reason: contains not printable characters */
        public static int f1424b0431043104310431 = 26;

        /* JADX INFO: renamed from: bб0431043104310431б, reason: contains not printable characters */
        public static int f1425b0431043104310431 = 0;

        /* JADX INFO: renamed from: bббббб0431, reason: contains not printable characters */
        public static int f1426b0431 = 1;

        /* JADX INFO: renamed from: b044D044D044Dэ044Dээ, reason: contains not printable characters */
        public static int m6231b044D044D044D044D() {
            return 77;
        }

        /* JADX INFO: renamed from: bэээ044D044Dээ, reason: contains not printable characters */
        public static int m6232b044D044D() {
            return 1;
        }

        @Override // com.threatmetrix.TrustDefender.internal.gdddgd.dddgdd
        /* JADX INFO: renamed from: bээээ044Dээ */
        public String mo6230b044D(String str, char c) {
            int[] iArr = new int[str.length()];
            ddgddd ddgdddVar = new ddgddd(str);
            int i = 0;
            while (true) {
                boolean zM6207b044D044D044D044D = ddgdddVar.m6207b044D044D044D044D();
                int i2 = f1424b0431043104310431;
                if ((i2 * (f1426b0431 + i2)) % f1423b04310431043104310431 != 0) {
                    f1424b0431043104310431 = m6231b044D044D044D044D();
                    f1425b0431043104310431 = m6231b044D044D044D044D();
                }
                if (!zM6207b044D044D044D044D) {
                    return new String(iArr, 0, i);
                }
                int iM6208b044D044D044D044D = ddgdddVar.m6208b044D044D044D044D();
                ddgdgd ddgdgdVarM6212b044D = ddgdgd.m6212b044D(iM6208b044D044D044D044D);
                if (((f1424b0431043104310431 + m6232b044D044D()) * f1424b0431043104310431) % f1423b04310431043104310431 != f1425b0431043104310431) {
                    f1424b0431043104310431 = 81;
                    f1425b0431043104310431 = m6231b044D044D044D044D();
                }
                iArr[i] = ddgdgdVarM6212b044D.mo6216b044D(ddgdgdVarM6212b044D.mo6215b044D(iM6208b044D044D044D044D) - ((c + c) + i));
                i++;
            }
        }
    }

    public static class dgdgdd extends dddgdd {

        /* JADX INFO: renamed from: b043104310431бб0431, reason: contains not printable characters */
        public static int f1427b0431043104310431 = 2;

        /* JADX INFO: renamed from: b0431б0431бб0431, reason: contains not printable characters */
        public static int f1428b043104310431 = 0;

        /* JADX INFO: renamed from: bб04310431бб0431, reason: contains not printable characters */
        public static int f1429b043104310431 = 1;

        /* JADX INFO: renamed from: bбб0431бб0431, reason: contains not printable characters */
        public static int f1430b04310431 = 20;

        /* JADX INFO: renamed from: b044D044Dэ044D044Dээ, reason: contains not printable characters */
        public static int m6233b044D044D044D044D() {
            return 14;
        }

        /* JADX INFO: renamed from: bэ044Dэ044D044Dээ, reason: contains not printable characters */
        public static int m6234b044D044D044D() {
            return 1;
        }

        /* JADX INFO: renamed from: bээ044D044D044Dээ, reason: contains not printable characters */
        public static int m6235b044D044D044D() {
            return 0;
        }

        @Override // com.threatmetrix.TrustDefender.internal.gdddgd.dddgdd
        /* JADX INFO: renamed from: bээээ044Dээ */
        public String mo6230b044D(String str, char c) {
            int[] iArr = new int[str.length()];
            ddgddd ddgdddVar = new ddgddd(str);
            int i = 0;
            while (ddgdddVar.m6207b044D044D044D044D()) {
                int iM6208b044D044D044D044D = ddgdddVar.m6208b044D044D044D044D();
                int i2 = f1430b04310431;
                if (((f1429b043104310431 + i2) * i2) % f1427b0431043104310431 != f1428b043104310431) {
                    if (((i2 + m6234b044D044D044D()) * f1430b04310431) % f1427b0431043104310431 != m6235b044D044D044D()) {
                        f1430b04310431 = m6233b044D044D044D044D();
                        f1428b043104310431 = m6233b044D044D044D044D();
                    }
                    f1430b04310431 = m6233b044D044D044D044D();
                    f1428b043104310431 = 27;
                }
                ddgdgd ddgdgdVarM6212b044D = ddgdgd.m6212b044D(iM6208b044D044D044D044D);
                iArr[i] = ddgdgdVarM6212b044D.mo6216b044D(ddgdgdVarM6212b044D.mo6215b044D(iM6208b044D044D044D044D) - (((c + c) + c) + i));
                i++;
            }
            return new String(iArr, 0, i);
        }
    }

    public static class dggddd extends dddgdd {

        /* JADX INFO: renamed from: b0431043104310431б0431, reason: contains not printable characters */
        public static int f1431b04310431043104310431 = 72;

        /* JADX INFO: renamed from: b0431ббб04310431, reason: contains not printable characters */
        public static int f1432b043104310431 = 2;

        /* JADX INFO: renamed from: bбббб04310431, reason: contains not printable characters */
        public static int f1433b04310431 = 1;

        /* JADX INFO: renamed from: b044D044D044D044D044Dээ, reason: contains not printable characters */
        public static int m6236b044D044D044D044D044D() {
            return 2;
        }

        /* JADX INFO: renamed from: bэээээ044Dэ, reason: contains not printable characters */
        public static int m6237b044D() {
            return 16;
        }

        @Override // com.threatmetrix.TrustDefender.internal.gdddgd.dddgdd
        /* JADX INFO: renamed from: bээээ044Dээ */
        public String mo6230b044D(String str, char c) {
            int[] iArr = new int[str.length()];
            ddgddd ddgdddVar = new ddgddd(str);
            int i = 0;
            while (ddgdddVar.m6207b044D044D044D044D()) {
                int iM6208b044D044D044D044D = ddgdddVar.m6208b044D044D044D044D();
                ddgdgd ddgdgdVarM6212b044D = ddgdgd.m6212b044D(iM6208b044D044D044D044D);
                int i2 = f1431b04310431043104310431;
                if ((i2 * (f1433b04310431 + i2)) % m6236b044D044D044D044D044D() != 0) {
                    f1431b04310431043104310431 = m6237b044D();
                    int iM6237b044D = m6237b044D();
                    f1433b04310431 = iM6237b044D;
                    int i3 = f1431b04310431043104310431;
                    if ((i3 * (iM6237b044D + i3)) % f1432b043104310431 != 0) {
                        f1431b04310431043104310431 = m6237b044D();
                        f1433b04310431 = 52;
                    }
                }
                iArr[i] = ddgdgdVarM6212b044D.mo6216b044D(ddgdgdVarM6212b044D.mo6215b044D(iM6208b044D044D044D044D) - (c + i));
                i++;
            }
            return new String(iArr, 0, i);
        }
    }

    public static abstract class dgggdd {
        /* JADX INFO: renamed from: b044D044Dээ044Dээ, reason: contains not printable characters */
        public abstract String mo6238b044D044D044D(String str, char c, char c2);
    }

    public static class gddgdd extends dgggdd {

        /* JADX INFO: renamed from: b0431бб0431б0431, reason: contains not printable characters */
        public static int f1434b043104310431 = 1;

        /* JADX INFO: renamed from: bб0431б0431б0431, reason: contains not printable characters */
        public static int f1435b043104310431 = 2;

        /* JADX INFO: renamed from: bббб0431б0431, reason: contains not printable characters */
        public static int f1436b04310431 = 99;

        /* JADX INFO: renamed from: b044Dэ044D044D044Dээ, reason: contains not printable characters */
        public static int m6239b044D044D044D044D() {
            return 9;
        }

        @Override // com.threatmetrix.TrustDefender.internal.gdddgd.dgggdd
        /* JADX INFO: renamed from: b044D044Dээ044Dээ */
        public String mo6238b044D044D044D(String str, char c, char c2) {
            int i = f1436b04310431;
            if ((i * (f1434b043104310431 + i)) % f1435b043104310431 != 0) {
                f1436b04310431 = 6;
                f1434b043104310431 = 36;
            }
            int[] iArr = new int[str.length()];
            ddgddd ddgdddVar = new ddgddd(str);
            int i2 = 0;
            while (ddgdddVar.m6207b044D044D044D044D()) {
                int iM6208b044D044D044D044D = ddgdddVar.m6208b044D044D044D044D();
                ddgdgd ddgdgdVarM6212b044D = ddgdgd.m6212b044D(iM6208b044D044D044D044D);
                int iMo6215b044D = ddgdgdVarM6212b044D.mo6215b044D(iM6208b044D044D044D044D) - (c + i2);
                int i3 = f1436b04310431;
                if ((i3 * (f1434b043104310431 + i3)) % f1435b043104310431 != 0) {
                    f1436b04310431 = m6239b044D044D044D044D();
                    f1434b043104310431 = 50;
                }
                iArr[i2] = ddgdgdVarM6212b044D.mo6216b044D(iMo6215b044D + c2);
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    public static class gdgddd extends dddgdd {

        /* JADX INFO: renamed from: b04310431бб04310431, reason: contains not printable characters */
        public static int f1437b0431043104310431 = 1;

        /* JADX INFO: renamed from: b0431б0431б04310431, reason: contains not printable characters */
        public static int f1438b0431043104310431 = 36;

        /* JADX INFO: renamed from: bб0431бб04310431, reason: contains not printable characters */
        public static int f1439b043104310431 = 0;

        /* JADX INFO: renamed from: bбб0431б04310431, reason: contains not printable characters */
        public static int f1440b043104310431 = 2;

        /* JADX INFO: renamed from: b044Dээээ044Dэ, reason: contains not printable characters */
        public static int m6240b044D044D() {
            return 33;
        }

        @Override // com.threatmetrix.TrustDefender.internal.gdddgd.dddgdd
        /* JADX INFO: renamed from: bээээ044Dээ */
        public String mo6230b044D(String str, char c) {
            int[] iArr = new int[str.length()];
            ddgddd ddgdddVar = new ddgddd(str);
            int i = 0;
            while (ddgdddVar.m6207b044D044D044D044D()) {
                int iM6208b044D044D044D044D = ddgdddVar.m6208b044D044D044D044D();
                ddgdgd ddgdgdVarM6212b044D = ddgdgd.m6212b044D(iM6208b044D044D044D044D);
                int iMo6216b044D = ddgdgdVarM6212b044D.mo6216b044D(ddgdgdVarM6212b044D.mo6215b044D(iM6208b044D044D044D044D) + c + c + i);
                if (((m6240b044D044D() + f1437b0431043104310431) * m6240b044D044D()) % f1440b043104310431 != f1439b043104310431) {
                    f1439b043104310431 = 78;
                }
                iArr[i] = iMo6216b044D;
                i++;
            }
            String str2 = new String(iArr, 0, i);
            int i2 = f1438b0431043104310431;
            if ((i2 * (f1437b0431043104310431 + i2)) % f1440b043104310431 != 0) {
                f1438b0431043104310431 = m6240b044D044D();
                f1439b043104310431 = 26;
            }
            return str2;
        }
    }

    public static class gdggdd extends dgggdd {

        /* JADX INFO: renamed from: b04310431б04310431б, reason: contains not printable characters */
        public static int f1441b0431043104310431 = 2;

        /* JADX INFO: renamed from: b0431бб04310431б, reason: contains not printable characters */
        public static int f1442b043104310431 = 15;

        /* JADX INFO: renamed from: bб0431б04310431б, reason: contains not printable characters */
        public static int f1443b043104310431 = 0;

        /* JADX INFO: renamed from: bбб043104310431б, reason: contains not printable characters */
        public static int f1444b043104310431 = 1;

        /* JADX INFO: renamed from: b044Dэ044Dэ044Dээ, reason: contains not printable characters */
        public static int m6241b044D044D044D() {
            return 1;
        }

        /* JADX INFO: renamed from: bэ044D044Dэ044Dээ, reason: contains not printable characters */
        public static int m6242b044D044D044D() {
            return 32;
        }

        @Override // com.threatmetrix.TrustDefender.internal.gdddgd.dgggdd
        /* JADX INFO: renamed from: b044D044Dээ044Dээ */
        public String mo6238b044D044D044D(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            ddgddd ddgdddVar = new ddgddd(str);
            int i = 0;
            while (ddgdddVar.m6207b044D044D044D044D()) {
                int iM6208b044D044D044D044D = ddgdddVar.m6208b044D044D044D044D();
                ddgdgd ddgdgdVarM6212b044D = ddgdgd.m6212b044D(iM6208b044D044D044D044D);
                iArr[i] = ddgdgdVarM6212b044D.mo6216b044D(ddgdgdVarM6212b044D.mo6215b044D(iM6208b044D044D044D044D) + c + i + c2);
                i++;
                int iM6241b044D044D044D = (f1442b043104310431 + m6241b044D044D044D()) * f1442b043104310431;
                int i2 = f1441b0431043104310431;
                if (iM6241b044D044D044D % i2 != f1443b043104310431) {
                    f1442b043104310431 = 97;
                    f1443b043104310431 = 72;
                    if ((97 * (f1444b043104310431 + 97)) % i2 != 0) {
                        f1442b043104310431 = m6242b044D044D044D();
                        f1443b043104310431 = m6242b044D044D044D();
                    }
                }
            }
            return new String(iArr, 0, i);
        }
    }

    public static class ggdgdd extends dddgdd {

        /* JADX INFO: renamed from: b04310431ббб0431, reason: contains not printable characters */
        public static int f1445b043104310431 = 2;

        /* JADX INFO: renamed from: b0431бббб0431, reason: contains not printable characters */
        public static int f1446b04310431 = 65;

        /* JADX INFO: renamed from: bб0431ббб0431, reason: contains not printable characters */
        public static int f1447b04310431 = 1;

        /* JADX INFO: renamed from: b044Dээ044D044Dээ, reason: contains not printable characters */
        public static int m6243b044D044D044D() {
            return 41;
        }

        @Override // com.threatmetrix.TrustDefender.internal.gdddgd.dddgdd
        /* JADX INFO: renamed from: bээээ044Dээ */
        public String mo6230b044D(String str, char c) {
            int[] iArr = new int[str.length()];
            ddgddd ddgdddVar = new ddgddd(str);
            int i = 0;
            while (ddgdddVar.m6207b044D044D044D044D()) {
                int iM6208b044D044D044D044D = ddgdddVar.m6208b044D044D044D044D();
                ddgdgd ddgdgdVarM6212b044D = ddgdgd.m6212b044D(iM6208b044D044D044D044D);
                int iMo6216b044D = ddgdgdVarM6212b044D.mo6216b044D(ddgdgdVarM6212b044D.mo6215b044D(iM6208b044D044D044D044D) + c + c + c + i);
                int i2 = f1446b04310431;
                if ((i2 * (f1447b04310431 + i2)) % f1445b043104310431 != 0) {
                    f1446b04310431 = 48;
                    f1447b04310431 = m6243b044D044D044D();
                }
                iArr[i] = iMo6216b044D;
                int i3 = f1446b04310431;
                if ((i3 * (f1447b04310431 + i3)) % f1445b043104310431 != 0) {
                    f1446b04310431 = m6243b044D044D044D();
                    f1447b04310431 = 74;
                }
                i++;
            }
            return new String(iArr, 0, i);
        }
    }

    public static class gggddd extends dgggdd {

        /* JADX INFO: renamed from: b04310431б0431б0431, reason: contains not printable characters */
        public static int f1448b0431043104310431 = 62;

        /* JADX INFO: renamed from: b0431б04310431б0431, reason: contains not printable characters */
        public static int f1449b0431043104310431 = 1;

        /* JADX INFO: renamed from: bб043104310431б0431, reason: contains not printable characters */
        public static int f1450b0431043104310431 = 2;

        /* JADX INFO: renamed from: bбб04310431б0431, reason: contains not printable characters */
        public static int f1451b043104310431;

        /* JADX INFO: renamed from: bэ044D044D044D044Dээ, reason: contains not printable characters */
        public static int m6244b044D044D044D044D() {
            return 35;
        }

        @Override // com.threatmetrix.TrustDefender.internal.gdddgd.dgggdd
        /* JADX INFO: renamed from: b044D044Dээ044Dээ */
        public String mo6238b044D044D044D(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            ddgddd ddgdddVar = new ddgddd(str);
            int i = 0;
            while (ddgdddVar.m6207b044D044D044D044D()) {
                int iM6208b044D044D044D044D = ddgdddVar.m6208b044D044D044D044D();
                ddgdgd ddgdgdVarM6212b044D = ddgdgd.m6212b044D(iM6208b044D044D044D044D);
                int iMo6215b044D = ddgdgdVarM6212b044D.mo6215b044D(iM6208b044D044D044D044D);
                int i2 = f1448b0431043104310431;
                if (((f1449b0431043104310431 + i2) * i2) % f1450b0431043104310431 != f1451b043104310431) {
                    f1448b0431043104310431 = m6244b044D044D044D044D();
                    f1451b043104310431 = 96;
                }
                iArr[i] = ddgdgdVarM6212b044D.mo6216b044D((iMo6215b044D - (c + i)) - c2);
                i++;
            }
            String str2 = new String(iArr, 0, i);
            int i3 = f1448b0431043104310431;
            if ((i3 * (f1449b0431043104310431 + i3)) % f1450b0431043104310431 != 0) {
                f1448b0431043104310431 = 34;
                f1451b043104310431 = m6244b044D044D044D044D();
            }
            return str2;
        }
    }

    public static class ggggdd extends dgggdd {

        /* JADX INFO: renamed from: b043104310431б0431б, reason: contains not printable characters */
        public static int f1452b0431043104310431 = 1;

        /* JADX INFO: renamed from: b0431б0431б0431б, reason: contains not printable characters */
        public static int f1453b043104310431 = 88;

        /* JADX INFO: renamed from: bб04310431б0431б, reason: contains not printable characters */
        public static int f1454b043104310431 = 0;

        /* JADX INFO: renamed from: bббб04310431б, reason: contains not printable characters */
        public static int f1455b04310431 = 2;

        /* JADX INFO: renamed from: b044Dэээ044Dээ, reason: contains not printable characters */
        public static int m6245b044D044D() {
            return 1;
        }

        /* JADX INFO: renamed from: bэ044Dээ044Dээ, reason: contains not printable characters */
        public static int m6246b044D044D() {
            return 2;
        }

        /* JADX INFO: renamed from: bээ044Dэ044Dээ, reason: contains not printable characters */
        public static int m6247b044D044D() {
            return 60;
        }

        @Override // com.threatmetrix.TrustDefender.internal.gdddgd.dgggdd
        /* JADX INFO: renamed from: b044D044Dээ044Dээ */
        public String mo6238b044D044D044D(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            ddgddd ddgdddVar = new ddgddd(str);
            int i = 0;
            while (ddgdddVar.m6207b044D044D044D044D()) {
                int iM6208b044D044D044D044D = ddgdddVar.m6208b044D044D044D044D();
                ddgdgd ddgdgdVarM6212b044D = ddgdgd.m6212b044D(iM6208b044D044D044D044D);
                int iMo6215b044D = ddgdgdVarM6212b044D.mo6215b044D(iM6208b044D044D044D044D);
                int i2 = f1453b043104310431;
                if (((f1452b0431043104310431 + i2) * i2) % m6246b044D044D() != f1454b043104310431) {
                    f1453b043104310431 = 85;
                    f1454b043104310431 = 88;
                    if (((m6247b044D044D() + m6245b044D044D()) * m6247b044D044D()) % f1455b04310431 != f1454b043104310431) {
                        f1453b043104310431 = 62;
                        f1454b043104310431 = m6247b044D044D();
                    }
                }
                iArr[i] = ddgdgdVarM6212b044D.mo6216b044D((iMo6215b044D + (c + i)) - c2);
                i++;
            }
            return new String(iArr, 0, i);
        }
    }

    static {
        int i = f1413b043104310431;
        if ((i * (f1411b0431043104310431 + i)) % f1418b0431 != 0) {
            f1413b043104310431 = m6225b044D044D044D();
            f1415b043104310431 = 73;
        }
        int i2 = f1413b043104310431;
        if (((f1411b0431043104310431 + i2) * i2) % f1418b0431 != f1415b043104310431) {
            f1413b043104310431 = 3;
            f1415b043104310431 = m6225b044D044D044D();
        }
        f1412b043104310431 = 115;
        f1417b04310431 = true;
    }

    /* JADX INFO: renamed from: b044D044D044Dээ044Dэ, reason: contains not printable characters */
    public static String m6221b044D044D044D044D(String str, char c, char c2, char c3) {
        m6222b044D044D044D();
        try {
            dgggdd dgggddVar = f1416b04310431.get(c3);
            char cCharValue = new Character(c).charValue();
            Character ch = new Character(c2);
            int i = f1413b043104310431;
            if ((i * (f1411b0431043104310431 + i)) % f1418b0431 != 0) {
                f1413b043104310431 = m6225b044D044D044D();
                f1415b043104310431 = m6225b044D044D044D();
            }
            return dgggddVar.mo6238b044D044D044D(str, cCharValue, ch.charValue());
        } catch (Exception unused) {
            return new String("");
        }
    }

    /* JADX INFO: renamed from: b044D044Dэээ044Dэ, reason: contains not printable characters */
    private static synchronized void m6222b044D044D044D() {
        try {
            if (f1417b04310431) {
                f1417b04310431 = false;
                f1414b04310431 = new ArrayList<>(7);
                f1416b04310431 = new ArrayList<>(4);
                f1414b04310431.add(new dggddd());
                f1414b04310431.add(new ddggdd());
                f1414b04310431.add(new dgdgdd());
                f1414b04310431.add(new ddddgd());
                ArrayList<dddgdd> arrayList = f1414b04310431;
                gdgddd gdgdddVar = new gdgddd();
                int i = f1413b043104310431;
                if ((i * (f1411b0431043104310431 + i)) % f1418b0431 != 0) {
                    f1413b043104310431 = 70;
                    f1415b043104310431 = 13;
                }
                arrayList.add(gdgdddVar);
                f1414b04310431.add(new ggdgdd());
                f1416b04310431.add(new gddgdd());
                try {
                    f1416b04310431.add(new ggggdd());
                    f1416b04310431.add(new gggddd());
                    f1416b04310431.add(new gdggdd());
                    Collections.shuffle(f1414b04310431, new Random(f1412b043104310431));
                    ArrayList<dgggdd> arrayList2 = f1416b04310431;
                    Random random = new Random(f1412b043104310431);
                    if (((m6225b044D044D044D() + f1411b0431043104310431) * m6225b044D044D044D()) % f1418b0431 != m6226b044D044D044D()) {
                        f1413b043104310431 = m6225b044D044D044D();
                        f1415b043104310431 = 5;
                    }
                    Collections.shuffle(arrayList2, random);
                } catch (Exception e) {
                    throw e;
                }
            }
        } catch (Exception e2) {
            throw e2;
        }
    }

    /* JADX INFO: renamed from: b044Dэ044Dээ044Dэ, reason: contains not printable characters */
    public static int m6223b044D044D044D() {
        return 1;
    }

    /* JADX INFO: renamed from: b044Dээ044Dэ044Dэ, reason: contains not printable characters */
    public static String m6224b044D044D044D(String str, char c, char c2) {
        m6222b044D044D044D();
        try {
            dddgdd dddgddVar = f1414b04310431.get(c2);
            Character ch = new Character(c);
            int i = f1413b043104310431;
            int i2 = (f1411b0431043104310431 + i) * i;
            int i3 = f1418b0431;
            if ((i * (m6223b044D044D044D() + i)) % f1418b0431 != 0) {
                f1413b043104310431 = m6225b044D044D044D();
                f1415b043104310431 = 6;
            }
            if (i2 % i3 != 0) {
                f1413b043104310431 = m6225b044D044D044D();
                f1415b043104310431 = m6225b044D044D044D();
            }
            return dddgddVar.mo6230b044D(str, ch.charValue());
        } catch (Exception unused) {
            return new String("");
        }
    }

    /* JADX INFO: renamed from: bэ044D044Dээ044Dэ, reason: contains not printable characters */
    public static int m6225b044D044D044D() {
        return 62;
    }

    /* JADX INFO: renamed from: bэ044Dэ044Dэ044Dэ, reason: contains not printable characters */
    public static int m6226b044D044D044D() {
        return 0;
    }

    /* JADX INFO: renamed from: bэ044Dэээ044Dэ, reason: contains not printable characters */
    public static String m6227b044D044D(String str, char c, char c2) {
        int i = f1413b043104310431;
        int i2 = f1411b0431043104310431;
        int i3 = f1418b0431;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f1415b043104310431;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f1413b043104310431 = m6225b044D044D044D();
                f1415b043104310431 = m6225b044D044D044D();
            }
            f1413b043104310431 = m6225b044D044D044D();
            f1415b043104310431 = m6225b044D044D044D();
        }
        return m6224b044D044D044D(str, c, c2).intern();
    }

    /* JADX INFO: renamed from: bээ044Dээ044Dэ, reason: contains not printable characters */
    public static String m6228b044D044D(String str, char c, char c2, char c3) {
        int i = f1413b043104310431;
        int i2 = f1411b0431043104310431;
        int i3 = i * (i + i2);
        int i4 = f1418b0431;
        if (i3 % i4 != 0) {
            f1413b043104310431 = 19;
            f1415b043104310431 = 13;
        }
        int i5 = f1413b043104310431;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f1413b043104310431 = 67;
            f1415b043104310431 = m6225b044D044D044D();
        }
        return m6221b044D044D044D044D(str, c, c2, c3).intern();
    }

    /* JADX INFO: renamed from: bэээ044Dэ044Dэ, reason: contains not printable characters */
    public static void m6229b044D044D(int i) {
        if (i > 128 || i < 0) {
            int i2 = f1413b043104310431;
            if ((i2 * (f1411b0431043104310431 + i2)) % f1418b0431 != 0) {
                f1413b043104310431 = 50;
                f1415b043104310431 = 14;
            }
            i = 0;
        }
        int i3 = f1413b043104310431;
        if (((f1411b0431043104310431 + i3) * i3) % f1418b0431 != f1415b043104310431) {
            f1413b043104310431 = 38;
            f1415b043104310431 = 69;
        }
        f1412b043104310431 = i;
    }
}
