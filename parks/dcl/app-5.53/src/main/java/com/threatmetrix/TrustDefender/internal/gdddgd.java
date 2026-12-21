package com.threatmetrix.TrustDefender.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class gdddgd {

    /* JADX INFO: renamed from: b0431043104310431бб, reason: contains not printable characters */
    public static int f1370b0431043104310431 = 1;

    /* JADX INFO: renamed from: b04310431б0431бб, reason: contains not printable characters */
    private static int f1371b043104310431 = 0;

    /* JADX INFO: renamed from: b0431б04310431бб, reason: contains not printable characters */
    public static int f1372b043104310431 = 52;

    /* JADX INFO: renamed from: b0431бб0431бб, reason: contains not printable characters */
    private static ArrayList<dddgdd> f1373b04310431 = null;

    /* JADX INFO: renamed from: bб043104310431бб, reason: contains not printable characters */
    public static int f1374b043104310431 = 0;

    /* JADX INFO: renamed from: bб0431б0431бб, reason: contains not printable characters */
    private static ArrayList<dgggdd> f1375b04310431 = null;

    /* JADX INFO: renamed from: bбб04310431бб, reason: contains not printable characters */
    private static boolean f1376b04310431 = false;

    /* JADX INFO: renamed from: bбббб0431б, reason: contains not printable characters */
    public static int f1377b0431 = 2;

    public static class ddddgd extends dddgdd {

        /* JADX INFO: renamed from: b04310431бб0431б, reason: contains not printable characters */
        public static int f1378b043104310431 = 1;

        /* JADX INFO: renamed from: b0431ббб0431б, reason: contains not printable characters */
        public static int f1379b04310431 = 67;

        /* JADX INFO: renamed from: bб0431бб0431б, reason: contains not printable characters */
        public static int f1380b04310431 = 0;

        /* JADX INFO: renamed from: bбб0431б0431б, reason: contains not printable characters */
        public static int f1381b04310431 = 2;

        @Override // com.threatmetrix.TrustDefender.internal.gdddgd.dddgdd
        /* JADX INFO: renamed from: bээээ044Dээ, reason: contains not printable characters */
        public String mo1389b044D(String str, char c) {
            int[] iArr = new int[str.length()];
            int i = f1379b04310431;
            if ((i * (f1378b043104310431 + i)) % f1381b04310431 != 0) {
                f1379b04310431 = 34;
                f1380b04310431 = 77;
            }
            ddgddd ddgdddVar = new ddgddd(str);
            int i2 = 0;
            while (ddgdddVar.m1366b044D044D044D044D()) {
                int i3 = f1379b04310431;
                if (((f1378b043104310431 + i3) * i3) % f1381b04310431 != f1380b04310431) {
                    f1379b04310431 = 51;
                    f1380b04310431 = 67;
                }
                int iM1367b044D044D044D044D = ddgdddVar.m1367b044D044D044D044D();
                ddgdgd ddgdgdVarM1371b044D = ddgdgd.m1371b044D(iM1367b044D044D044D044D);
                iArr[i2] = ddgdgdVarM1371b044D.mo1375b044D(ddgdgdVarM1371b044D.mo1374b044D(iM1367b044D044D044D044D) + c + i2);
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    public static abstract class dddgdd {
        /* JADX INFO: renamed from: bээээ044Dээ */
        public abstract String mo1389b044D(String str, char c);
    }

    public static class ddggdd extends dddgdd {

        /* JADX INFO: renamed from: b04310431043104310431б, reason: contains not printable characters */
        public static int f1382b04310431043104310431 = 2;

        /* JADX INFO: renamed from: b0431б043104310431б, reason: contains not printable characters */
        public static int f1383b0431043104310431 = 26;

        /* JADX INFO: renamed from: bб0431043104310431б, reason: contains not printable characters */
        public static int f1384b0431043104310431 = 0;

        /* JADX INFO: renamed from: bббббб0431, reason: contains not printable characters */
        public static int f1385b0431 = 1;

        /* JADX INFO: renamed from: b044D044D044Dэ044Dээ, reason: contains not printable characters */
        public static int m1390b044D044D044D044D() {
            return 77;
        }

        /* JADX INFO: renamed from: bэээ044D044Dээ, reason: contains not printable characters */
        public static int m1391b044D044D() {
            return 1;
        }

        @Override // com.threatmetrix.TrustDefender.internal.gdddgd.dddgdd
        /* JADX INFO: renamed from: bээээ044Dээ */
        public String mo1389b044D(String str, char c) {
            int[] iArr = new int[str.length()];
            ddgddd ddgdddVar = new ddgddd(str);
            int i = 0;
            while (true) {
                boolean zM1366b044D044D044D044D = ddgdddVar.m1366b044D044D044D044D();
                int i2 = f1383b0431043104310431;
                if ((i2 * (f1385b0431 + i2)) % f1382b04310431043104310431 != 0) {
                    f1383b0431043104310431 = m1390b044D044D044D044D();
                    f1384b0431043104310431 = m1390b044D044D044D044D();
                }
                if (!zM1366b044D044D044D044D) {
                    return new String(iArr, 0, i);
                }
                int iM1367b044D044D044D044D = ddgdddVar.m1367b044D044D044D044D();
                ddgdgd ddgdgdVarM1371b044D = ddgdgd.m1371b044D(iM1367b044D044D044D044D);
                if (((f1383b0431043104310431 + m1391b044D044D()) * f1383b0431043104310431) % f1382b04310431043104310431 != f1384b0431043104310431) {
                    f1383b0431043104310431 = 81;
                    f1384b0431043104310431 = m1390b044D044D044D044D();
                }
                iArr[i] = ddgdgdVarM1371b044D.mo1375b044D(ddgdgdVarM1371b044D.mo1374b044D(iM1367b044D044D044D044D) - ((c + c) + i));
                i++;
            }
        }
    }

    public static class dgdgdd extends dddgdd {

        /* JADX INFO: renamed from: b043104310431бб0431, reason: contains not printable characters */
        public static int f1386b0431043104310431 = 2;

        /* JADX INFO: renamed from: b0431б0431бб0431, reason: contains not printable characters */
        public static int f1387b043104310431 = 0;

        /* JADX INFO: renamed from: bб04310431бб0431, reason: contains not printable characters */
        public static int f1388b043104310431 = 1;

        /* JADX INFO: renamed from: bбб0431бб0431, reason: contains not printable characters */
        public static int f1389b04310431 = 20;

        /* JADX INFO: renamed from: b044D044Dэ044D044Dээ, reason: contains not printable characters */
        public static int m1392b044D044D044D044D() {
            return 14;
        }

        /* JADX INFO: renamed from: bэ044Dэ044D044Dээ, reason: contains not printable characters */
        public static int m1393b044D044D044D() {
            return 1;
        }

        /* JADX INFO: renamed from: bээ044D044D044Dээ, reason: contains not printable characters */
        public static int m1394b044D044D044D() {
            return 0;
        }

        @Override // com.threatmetrix.TrustDefender.internal.gdddgd.dddgdd
        /* JADX INFO: renamed from: bээээ044Dээ */
        public String mo1389b044D(String str, char c) {
            int[] iArr = new int[str.length()];
            ddgddd ddgdddVar = new ddgddd(str);
            int i = 0;
            while (ddgdddVar.m1366b044D044D044D044D()) {
                int iM1367b044D044D044D044D = ddgdddVar.m1367b044D044D044D044D();
                int i2 = f1389b04310431;
                if (((f1388b043104310431 + i2) * i2) % f1386b0431043104310431 != f1387b043104310431) {
                    if (((i2 + m1393b044D044D044D()) * f1389b04310431) % f1386b0431043104310431 != m1394b044D044D044D()) {
                        f1389b04310431 = m1392b044D044D044D044D();
                        f1387b043104310431 = m1392b044D044D044D044D();
                    }
                    f1389b04310431 = m1392b044D044D044D044D();
                    f1387b043104310431 = 27;
                }
                ddgdgd ddgdgdVarM1371b044D = ddgdgd.m1371b044D(iM1367b044D044D044D044D);
                iArr[i] = ddgdgdVarM1371b044D.mo1375b044D(ddgdgdVarM1371b044D.mo1374b044D(iM1367b044D044D044D044D) - (((c + c) + c) + i));
                i++;
            }
            return new String(iArr, 0, i);
        }
    }

    public static class dggddd extends dddgdd {

        /* JADX INFO: renamed from: b0431043104310431б0431, reason: contains not printable characters */
        public static int f1390b04310431043104310431 = 72;

        /* JADX INFO: renamed from: b0431ббб04310431, reason: contains not printable characters */
        public static int f1391b043104310431 = 2;

        /* JADX INFO: renamed from: bбббб04310431, reason: contains not printable characters */
        public static int f1392b04310431 = 1;

        /* JADX INFO: renamed from: b044D044D044D044D044Dээ, reason: contains not printable characters */
        public static int m1395b044D044D044D044D044D() {
            return 2;
        }

        /* JADX INFO: renamed from: bэээээ044Dэ, reason: contains not printable characters */
        public static int m1396b044D() {
            return 16;
        }

        @Override // com.threatmetrix.TrustDefender.internal.gdddgd.dddgdd
        /* JADX INFO: renamed from: bээээ044Dээ */
        public String mo1389b044D(String str, char c) {
            int[] iArr = new int[str.length()];
            ddgddd ddgdddVar = new ddgddd(str);
            int i = 0;
            while (ddgdddVar.m1366b044D044D044D044D()) {
                int iM1367b044D044D044D044D = ddgdddVar.m1367b044D044D044D044D();
                ddgdgd ddgdgdVarM1371b044D = ddgdgd.m1371b044D(iM1367b044D044D044D044D);
                int i2 = f1390b04310431043104310431;
                if ((i2 * (f1392b04310431 + i2)) % m1395b044D044D044D044D044D() != 0) {
                    f1390b04310431043104310431 = m1396b044D();
                    int iM1396b044D = m1396b044D();
                    f1392b04310431 = iM1396b044D;
                    int i3 = f1390b04310431043104310431;
                    if ((i3 * (iM1396b044D + i3)) % f1391b043104310431 != 0) {
                        f1390b04310431043104310431 = m1396b044D();
                        f1392b04310431 = 52;
                    }
                }
                iArr[i] = ddgdgdVarM1371b044D.mo1375b044D(ddgdgdVarM1371b044D.mo1374b044D(iM1367b044D044D044D044D) - (c + i));
                i++;
            }
            return new String(iArr, 0, i);
        }
    }

    public static abstract class dgggdd {
        /* JADX INFO: renamed from: b044D044Dээ044Dээ, reason: contains not printable characters */
        public abstract String mo1397b044D044D044D(String str, char c, char c2);
    }

    public static class gddgdd extends dgggdd {

        /* JADX INFO: renamed from: b0431бб0431б0431, reason: contains not printable characters */
        public static int f1393b043104310431 = 1;

        /* JADX INFO: renamed from: bб0431б0431б0431, reason: contains not printable characters */
        public static int f1394b043104310431 = 2;

        /* JADX INFO: renamed from: bббб0431б0431, reason: contains not printable characters */
        public static int f1395b04310431 = 99;

        /* JADX INFO: renamed from: b044Dэ044D044D044Dээ, reason: contains not printable characters */
        public static int m1398b044D044D044D044D() {
            return 9;
        }

        @Override // com.threatmetrix.TrustDefender.internal.gdddgd.dgggdd
        /* JADX INFO: renamed from: b044D044Dээ044Dээ */
        public String mo1397b044D044D044D(String str, char c, char c2) {
            int i = f1395b04310431;
            if ((i * (f1393b043104310431 + i)) % f1394b043104310431 != 0) {
                f1395b04310431 = 6;
                f1393b043104310431 = 36;
            }
            int[] iArr = new int[str.length()];
            ddgddd ddgdddVar = new ddgddd(str);
            int i2 = 0;
            while (ddgdddVar.m1366b044D044D044D044D()) {
                int iM1367b044D044D044D044D = ddgdddVar.m1367b044D044D044D044D();
                ddgdgd ddgdgdVarM1371b044D = ddgdgd.m1371b044D(iM1367b044D044D044D044D);
                int iMo1374b044D = ddgdgdVarM1371b044D.mo1374b044D(iM1367b044D044D044D044D) - (c + i2);
                int i3 = f1395b04310431;
                if ((i3 * (f1393b043104310431 + i3)) % f1394b043104310431 != 0) {
                    f1395b04310431 = m1398b044D044D044D044D();
                    f1393b043104310431 = 50;
                }
                iArr[i2] = ddgdgdVarM1371b044D.mo1375b044D(iMo1374b044D + c2);
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    public static class gdgddd extends dddgdd {

        /* JADX INFO: renamed from: b04310431бб04310431, reason: contains not printable characters */
        public static int f1396b0431043104310431 = 1;

        /* JADX INFO: renamed from: b0431б0431б04310431, reason: contains not printable characters */
        public static int f1397b0431043104310431 = 36;

        /* JADX INFO: renamed from: bб0431бб04310431, reason: contains not printable characters */
        public static int f1398b043104310431 = 0;

        /* JADX INFO: renamed from: bбб0431б04310431, reason: contains not printable characters */
        public static int f1399b043104310431 = 2;

        /* JADX INFO: renamed from: b044Dээээ044Dэ, reason: contains not printable characters */
        public static int m1399b044D044D() {
            return 33;
        }

        @Override // com.threatmetrix.TrustDefender.internal.gdddgd.dddgdd
        /* JADX INFO: renamed from: bээээ044Dээ */
        public String mo1389b044D(String str, char c) {
            int[] iArr = new int[str.length()];
            ddgddd ddgdddVar = new ddgddd(str);
            int i = 0;
            while (ddgdddVar.m1366b044D044D044D044D()) {
                int iM1367b044D044D044D044D = ddgdddVar.m1367b044D044D044D044D();
                ddgdgd ddgdgdVarM1371b044D = ddgdgd.m1371b044D(iM1367b044D044D044D044D);
                int iMo1375b044D = ddgdgdVarM1371b044D.mo1375b044D(ddgdgdVarM1371b044D.mo1374b044D(iM1367b044D044D044D044D) + c + c + i);
                if (((m1399b044D044D() + f1396b0431043104310431) * m1399b044D044D()) % f1399b043104310431 != f1398b043104310431) {
                    f1398b043104310431 = 78;
                }
                iArr[i] = iMo1375b044D;
                i++;
            }
            String str2 = new String(iArr, 0, i);
            int i2 = f1397b0431043104310431;
            if ((i2 * (f1396b0431043104310431 + i2)) % f1399b043104310431 != 0) {
                f1397b0431043104310431 = m1399b044D044D();
                f1398b043104310431 = 26;
            }
            return str2;
        }
    }

    public static class gdggdd extends dgggdd {

        /* JADX INFO: renamed from: b04310431б04310431б, reason: contains not printable characters */
        public static int f1400b0431043104310431 = 2;

        /* JADX INFO: renamed from: b0431бб04310431б, reason: contains not printable characters */
        public static int f1401b043104310431 = 15;

        /* JADX INFO: renamed from: bб0431б04310431б, reason: contains not printable characters */
        public static int f1402b043104310431 = 0;

        /* JADX INFO: renamed from: bбб043104310431б, reason: contains not printable characters */
        public static int f1403b043104310431 = 1;

        /* JADX INFO: renamed from: b044Dэ044Dэ044Dээ, reason: contains not printable characters */
        public static int m1400b044D044D044D() {
            return 1;
        }

        /* JADX INFO: renamed from: bэ044D044Dэ044Dээ, reason: contains not printable characters */
        public static int m1401b044D044D044D() {
            return 32;
        }

        @Override // com.threatmetrix.TrustDefender.internal.gdddgd.dgggdd
        /* JADX INFO: renamed from: b044D044Dээ044Dээ */
        public String mo1397b044D044D044D(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            ddgddd ddgdddVar = new ddgddd(str);
            int i = 0;
            while (ddgdddVar.m1366b044D044D044D044D()) {
                int iM1367b044D044D044D044D = ddgdddVar.m1367b044D044D044D044D();
                ddgdgd ddgdgdVarM1371b044D = ddgdgd.m1371b044D(iM1367b044D044D044D044D);
                iArr[i] = ddgdgdVarM1371b044D.mo1375b044D(ddgdgdVarM1371b044D.mo1374b044D(iM1367b044D044D044D044D) + c + i + c2);
                i++;
                int iM1400b044D044D044D = (f1401b043104310431 + m1400b044D044D044D()) * f1401b043104310431;
                int i2 = f1400b0431043104310431;
                if (iM1400b044D044D044D % i2 != f1402b043104310431) {
                    f1401b043104310431 = 97;
                    f1402b043104310431 = 72;
                    if ((97 * (f1403b043104310431 + 97)) % i2 != 0) {
                        f1401b043104310431 = m1401b044D044D044D();
                        f1402b043104310431 = m1401b044D044D044D();
                    }
                }
            }
            return new String(iArr, 0, i);
        }
    }

    public static class ggdgdd extends dddgdd {

        /* JADX INFO: renamed from: b04310431ббб0431, reason: contains not printable characters */
        public static int f1404b043104310431 = 2;

        /* JADX INFO: renamed from: b0431бббб0431, reason: contains not printable characters */
        public static int f1405b04310431 = 65;

        /* JADX INFO: renamed from: bб0431ббб0431, reason: contains not printable characters */
        public static int f1406b04310431 = 1;

        /* JADX INFO: renamed from: b044Dээ044D044Dээ, reason: contains not printable characters */
        public static int m1402b044D044D044D() {
            return 41;
        }

        @Override // com.threatmetrix.TrustDefender.internal.gdddgd.dddgdd
        /* JADX INFO: renamed from: bээээ044Dээ */
        public String mo1389b044D(String str, char c) {
            int[] iArr = new int[str.length()];
            ddgddd ddgdddVar = new ddgddd(str);
            int i = 0;
            while (ddgdddVar.m1366b044D044D044D044D()) {
                int iM1367b044D044D044D044D = ddgdddVar.m1367b044D044D044D044D();
                ddgdgd ddgdgdVarM1371b044D = ddgdgd.m1371b044D(iM1367b044D044D044D044D);
                int iMo1375b044D = ddgdgdVarM1371b044D.mo1375b044D(ddgdgdVarM1371b044D.mo1374b044D(iM1367b044D044D044D044D) + c + c + c + i);
                int i2 = f1405b04310431;
                if ((i2 * (f1406b04310431 + i2)) % f1404b043104310431 != 0) {
                    f1405b04310431 = 48;
                    f1406b04310431 = m1402b044D044D044D();
                }
                iArr[i] = iMo1375b044D;
                int i3 = f1405b04310431;
                if ((i3 * (f1406b04310431 + i3)) % f1404b043104310431 != 0) {
                    f1405b04310431 = m1402b044D044D044D();
                    f1406b04310431 = 74;
                }
                i++;
            }
            return new String(iArr, 0, i);
        }
    }

    public static class gggddd extends dgggdd {

        /* JADX INFO: renamed from: b04310431б0431б0431, reason: contains not printable characters */
        public static int f1407b0431043104310431 = 62;

        /* JADX INFO: renamed from: b0431б04310431б0431, reason: contains not printable characters */
        public static int f1408b0431043104310431 = 1;

        /* JADX INFO: renamed from: bб043104310431б0431, reason: contains not printable characters */
        public static int f1409b0431043104310431 = 2;

        /* JADX INFO: renamed from: bбб04310431б0431, reason: contains not printable characters */
        public static int f1410b043104310431;

        /* JADX INFO: renamed from: bэ044D044D044D044Dээ, reason: contains not printable characters */
        public static int m1403b044D044D044D044D() {
            return 35;
        }

        @Override // com.threatmetrix.TrustDefender.internal.gdddgd.dgggdd
        /* JADX INFO: renamed from: b044D044Dээ044Dээ */
        public String mo1397b044D044D044D(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            ddgddd ddgdddVar = new ddgddd(str);
            int i = 0;
            while (ddgdddVar.m1366b044D044D044D044D()) {
                int iM1367b044D044D044D044D = ddgdddVar.m1367b044D044D044D044D();
                ddgdgd ddgdgdVarM1371b044D = ddgdgd.m1371b044D(iM1367b044D044D044D044D);
                int iMo1374b044D = ddgdgdVarM1371b044D.mo1374b044D(iM1367b044D044D044D044D);
                int i2 = f1407b0431043104310431;
                if (((f1408b0431043104310431 + i2) * i2) % f1409b0431043104310431 != f1410b043104310431) {
                    f1407b0431043104310431 = m1403b044D044D044D044D();
                    f1410b043104310431 = 96;
                }
                iArr[i] = ddgdgdVarM1371b044D.mo1375b044D((iMo1374b044D - (c + i)) - c2);
                i++;
            }
            String str2 = new String(iArr, 0, i);
            int i3 = f1407b0431043104310431;
            if ((i3 * (f1408b0431043104310431 + i3)) % f1409b0431043104310431 != 0) {
                f1407b0431043104310431 = 34;
                f1410b043104310431 = m1403b044D044D044D044D();
            }
            return str2;
        }
    }

    public static class ggggdd extends dgggdd {

        /* JADX INFO: renamed from: b043104310431б0431б, reason: contains not printable characters */
        public static int f1411b0431043104310431 = 1;

        /* JADX INFO: renamed from: b0431б0431б0431б, reason: contains not printable characters */
        public static int f1412b043104310431 = 88;

        /* JADX INFO: renamed from: bб04310431б0431б, reason: contains not printable characters */
        public static int f1413b043104310431 = 0;

        /* JADX INFO: renamed from: bббб04310431б, reason: contains not printable characters */
        public static int f1414b04310431 = 2;

        /* JADX INFO: renamed from: b044Dэээ044Dээ, reason: contains not printable characters */
        public static int m1404b044D044D() {
            return 1;
        }

        /* JADX INFO: renamed from: bэ044Dээ044Dээ, reason: contains not printable characters */
        public static int m1405b044D044D() {
            return 2;
        }

        /* JADX INFO: renamed from: bээ044Dэ044Dээ, reason: contains not printable characters */
        public static int m1406b044D044D() {
            return 60;
        }

        @Override // com.threatmetrix.TrustDefender.internal.gdddgd.dgggdd
        /* JADX INFO: renamed from: b044D044Dээ044Dээ */
        public String mo1397b044D044D044D(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            ddgddd ddgdddVar = new ddgddd(str);
            int i = 0;
            while (ddgdddVar.m1366b044D044D044D044D()) {
                int iM1367b044D044D044D044D = ddgdddVar.m1367b044D044D044D044D();
                ddgdgd ddgdgdVarM1371b044D = ddgdgd.m1371b044D(iM1367b044D044D044D044D);
                int iMo1374b044D = ddgdgdVarM1371b044D.mo1374b044D(iM1367b044D044D044D044D);
                int i2 = f1412b043104310431;
                if (((f1411b0431043104310431 + i2) * i2) % m1405b044D044D() != f1413b043104310431) {
                    f1412b043104310431 = 85;
                    f1413b043104310431 = 88;
                    if (((m1406b044D044D() + m1404b044D044D()) * m1406b044D044D()) % f1414b04310431 != f1413b043104310431) {
                        f1412b043104310431 = 62;
                        f1413b043104310431 = m1406b044D044D();
                    }
                }
                iArr[i] = ddgdgdVarM1371b044D.mo1375b044D((iMo1374b044D + (c + i)) - c2);
                i++;
            }
            return new String(iArr, 0, i);
        }
    }

    static {
        int i = f1372b043104310431;
        if ((i * (f1370b0431043104310431 + i)) % f1377b0431 != 0) {
            f1372b043104310431 = m1384b044D044D044D();
            f1374b043104310431 = 73;
        }
        int i2 = f1372b043104310431;
        if (((f1370b0431043104310431 + i2) * i2) % f1377b0431 != f1374b043104310431) {
            f1372b043104310431 = 3;
            f1374b043104310431 = m1384b044D044D044D();
        }
        f1371b043104310431 = 115;
        f1376b04310431 = true;
    }

    /* JADX INFO: renamed from: b044D044D044Dээ044Dэ, reason: contains not printable characters */
    public static String m1380b044D044D044D044D(String str, char c, char c2, char c3) {
        m1381b044D044D044D();
        try {
            dgggdd dgggddVar = f1375b04310431.get(c3);
            char cCharValue = new Character(c).charValue();
            Character ch = new Character(c2);
            int i = f1372b043104310431;
            if ((i * (f1370b0431043104310431 + i)) % f1377b0431 != 0) {
                f1372b043104310431 = m1384b044D044D044D();
                f1374b043104310431 = m1384b044D044D044D();
            }
            return dgggddVar.mo1397b044D044D044D(str, cCharValue, ch.charValue());
        } catch (Exception unused) {
            return new String("");
        }
    }

    /* JADX INFO: renamed from: b044D044Dэээ044Dэ, reason: contains not printable characters */
    private static synchronized void m1381b044D044D044D() {
        try {
            if (f1376b04310431) {
                f1376b04310431 = false;
                f1373b04310431 = new ArrayList<>(7);
                f1375b04310431 = new ArrayList<>(4);
                f1373b04310431.add(new dggddd());
                f1373b04310431.add(new ddggdd());
                f1373b04310431.add(new dgdgdd());
                f1373b04310431.add(new ddddgd());
                ArrayList<dddgdd> arrayList = f1373b04310431;
                gdgddd gdgdddVar = new gdgddd();
                int i = f1372b043104310431;
                if ((i * (f1370b0431043104310431 + i)) % f1377b0431 != 0) {
                    f1372b043104310431 = 70;
                    f1374b043104310431 = 13;
                }
                arrayList.add(gdgdddVar);
                f1373b04310431.add(new ggdgdd());
                f1375b04310431.add(new gddgdd());
                try {
                    f1375b04310431.add(new ggggdd());
                    f1375b04310431.add(new gggddd());
                    f1375b04310431.add(new gdggdd());
                    Collections.shuffle(f1373b04310431, new Random(f1371b043104310431));
                    ArrayList<dgggdd> arrayList2 = f1375b04310431;
                    Random random = new Random(f1371b043104310431);
                    if (((m1384b044D044D044D() + f1370b0431043104310431) * m1384b044D044D044D()) % f1377b0431 != m1385b044D044D044D()) {
                        f1372b043104310431 = m1384b044D044D044D();
                        f1374b043104310431 = 5;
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
    public static int m1382b044D044D044D() {
        return 1;
    }

    /* JADX INFO: renamed from: b044Dээ044Dэ044Dэ, reason: contains not printable characters */
    public static String m1383b044D044D044D(String str, char c, char c2) {
        m1381b044D044D044D();
        try {
            dddgdd dddgddVar = f1373b04310431.get(c2);
            Character ch = new Character(c);
            int i = f1372b043104310431;
            int i2 = (f1370b0431043104310431 + i) * i;
            int i3 = f1377b0431;
            if ((i * (m1382b044D044D044D() + i)) % f1377b0431 != 0) {
                f1372b043104310431 = m1384b044D044D044D();
                f1374b043104310431 = 6;
            }
            if (i2 % i3 != 0) {
                f1372b043104310431 = m1384b044D044D044D();
                f1374b043104310431 = m1384b044D044D044D();
            }
            return dddgddVar.mo1389b044D(str, ch.charValue());
        } catch (Exception unused) {
            return new String("");
        }
    }

    /* JADX INFO: renamed from: bэ044D044Dээ044Dэ, reason: contains not printable characters */
    public static int m1384b044D044D044D() {
        return 62;
    }

    /* JADX INFO: renamed from: bэ044Dэ044Dэ044Dэ, reason: contains not printable characters */
    public static int m1385b044D044D044D() {
        return 0;
    }

    /* JADX INFO: renamed from: bэ044Dэээ044Dэ, reason: contains not printable characters */
    public static String m1386b044D044D(String str, char c, char c2) {
        int i = f1372b043104310431;
        int i2 = f1370b0431043104310431;
        int i3 = f1377b0431;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f1374b043104310431;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f1372b043104310431 = m1384b044D044D044D();
                f1374b043104310431 = m1384b044D044D044D();
            }
            f1372b043104310431 = m1384b044D044D044D();
            f1374b043104310431 = m1384b044D044D044D();
        }
        return m1383b044D044D044D(str, c, c2).intern();
    }

    /* JADX INFO: renamed from: bээ044Dээ044Dэ, reason: contains not printable characters */
    public static String m1387b044D044D(String str, char c, char c2, char c3) {
        int i = f1372b043104310431;
        int i2 = f1370b0431043104310431;
        int i3 = i * (i + i2);
        int i4 = f1377b0431;
        if (i3 % i4 != 0) {
            f1372b043104310431 = 19;
            f1374b043104310431 = 13;
        }
        int i5 = f1372b043104310431;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f1372b043104310431 = 67;
            f1374b043104310431 = m1384b044D044D044D();
        }
        return m1380b044D044D044D044D(str, c, c2, c3).intern();
    }

    /* JADX INFO: renamed from: bэээ044Dэ044Dэ, reason: contains not printable characters */
    public static void m1388b044D044D(int i) {
        if (i > 128 || i < 0) {
            int i2 = f1372b043104310431;
            if ((i2 * (f1370b0431043104310431 + i2)) % f1377b0431 != 0) {
                f1372b043104310431 = 50;
                f1374b043104310431 = 14;
            }
            i = 0;
        }
        int i3 = f1372b043104310431;
        if (((f1370b0431043104310431 + i3) * i3) % f1377b0431 != f1374b043104310431) {
            f1372b043104310431 = 38;
            f1374b043104310431 = 69;
        }
        f1371b043104310431 = i;
    }
}
