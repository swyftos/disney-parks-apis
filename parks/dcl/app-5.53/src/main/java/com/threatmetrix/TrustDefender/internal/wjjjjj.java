package com.threatmetrix.TrustDefender.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class wjjjjj {

    /* JADX INFO: renamed from: b04320432в04320432043204320432, reason: contains not printable characters */
    private static int f1445b0432043204320432043204320432 = 115;

    /* JADX INFO: renamed from: b0432вв04320432043204320432, reason: contains not printable characters */
    private static ArrayList<jwjjjj> f1446b043204320432043204320432 = null;

    /* JADX INFO: renamed from: bв0432в04320432043204320432, reason: contains not printable characters */
    private static ArrayList<wwjjjj> f1447b043204320432043204320432 = null;

    /* JADX INFO: renamed from: bвв043204320432043204320432, reason: contains not printable characters */
    private static boolean f1448b043204320432043204320432 = true;

    public static class jjjwjj extends jwjjjj {
        @Override // com.threatmetrix.TrustDefender.internal.wjjjjj.jwjjjj
        /* JADX INFO: renamed from: bззз04370437ззз, reason: contains not printable characters */
        public String mo1427b04370437(String str, char c) {
            int[] iArr = new int[str.length()];
            jwwwjj jwwwjjVar = new jwwwjj(str);
            int i = 0;
            while (jwwwjjVar.m1420b0437()) {
                int iM1419b04370437 = jwwwjjVar.m1419b04370437();
                wwwwjj wwwwjjVarM1430b04370437 = wwwwjj.m1430b04370437(iM1419b04370437);
                iArr[i] = wwwwjjVarM1430b04370437.mo1415b043704370437(wwwwjjVarM1430b04370437.mo1418b04370437(iM1419b04370437) + c + c + i);
                i++;
            }
            return new String(iArr, 0, i);
        }
    }

    public static class jjwjjj extends jwjjjj {
        @Override // com.threatmetrix.TrustDefender.internal.wjjjjj.jwjjjj
        /* JADX INFO: renamed from: bззз04370437ззз */
        public String mo1427b04370437(String str, char c) {
            int[] iArr = new int[str.length()];
            jwwwjj jwwwjjVar = new jwwwjj(str);
            int i = 0;
            while (jwwwjjVar.m1420b0437()) {
                int iM1419b04370437 = jwwwjjVar.m1419b04370437();
                wwwwjj wwwwjjVarM1430b04370437 = wwwwjj.m1430b04370437(iM1419b04370437);
                iArr[i] = wwwwjjVarM1430b04370437.mo1415b043704370437(wwwwjjVarM1430b04370437.mo1418b04370437(iM1419b04370437) - (c + i));
                i++;
            }
            return new String(iArr, 0, i);
        }
    }

    public static class jjwwjj extends wwjjjj {
        @Override // com.threatmetrix.TrustDefender.internal.wjjjjj.wwjjjj
        /* JADX INFO: renamed from: b0437зз04370437ззз, reason: contains not printable characters */
        public String mo1428b043704370437(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            jwwwjj jwwwjjVar = new jwwwjj(str);
            int i = 0;
            while (jwwwjjVar.m1420b0437()) {
                int iM1419b04370437 = jwwwjjVar.m1419b04370437();
                wwwwjj wwwwjjVarM1430b04370437 = wwwwjj.m1430b04370437(iM1419b04370437);
                iArr[i] = wwwwjjVarM1430b04370437.mo1415b043704370437((wwwwjjVarM1430b04370437.mo1418b04370437(iM1419b04370437) - (c + i)) - c2);
                i++;
            }
            return new String(iArr, 0, i);
        }
    }

    public static abstract class jwjjjj {
        /* JADX INFO: renamed from: bззз04370437ззз */
        public abstract String mo1427b04370437(String str, char c);
    }

    public static class jwjwjj extends wwjjjj {
        @Override // com.threatmetrix.TrustDefender.internal.wjjjjj.wwjjjj
        /* JADX INFO: renamed from: b0437зз04370437ззз */
        public String mo1428b043704370437(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            jwwwjj jwwwjjVar = new jwwwjj(str);
            int i = 0;
            while (jwwwjjVar.m1420b0437()) {
                int iM1419b04370437 = jwwwjjVar.m1419b04370437();
                wwwwjj wwwwjjVarM1430b04370437 = wwwwjj.m1430b04370437(iM1419b04370437);
                iArr[i] = wwwwjjVarM1430b04370437.mo1415b043704370437((wwwwjjVarM1430b04370437.mo1418b04370437(iM1419b04370437) - (c + i)) + c2);
                i++;
            }
            return new String(iArr, 0, i);
        }
    }

    public static class jwwjjj extends jwjjjj {
        @Override // com.threatmetrix.TrustDefender.internal.wjjjjj.jwjjjj
        /* JADX INFO: renamed from: bззз04370437ззз */
        public String mo1427b04370437(String str, char c) {
            int[] iArr = new int[str.length()];
            jwwwjj jwwwjjVar = new jwwwjj(str);
            int i = 0;
            while (jwwwjjVar.m1420b0437()) {
                int iM1419b04370437 = jwwwjjVar.m1419b04370437();
                wwwwjj wwwwjjVarM1430b04370437 = wwwwjj.m1430b04370437(iM1419b04370437);
                iArr[i] = wwwwjjVarM1430b04370437.mo1415b043704370437(wwwwjjVarM1430b04370437.mo1418b04370437(iM1419b04370437) - (((c + c) + c) + i));
                i++;
            }
            return new String(iArr, 0, i);
        }
    }

    public static class wjjwjj extends jwjjjj {
        @Override // com.threatmetrix.TrustDefender.internal.wjjjjj.jwjjjj
        /* JADX INFO: renamed from: bззз04370437ззз */
        public String mo1427b04370437(String str, char c) {
            int[] iArr = new int[str.length()];
            jwwwjj jwwwjjVar = new jwwwjj(str);
            int i = 0;
            while (jwwwjjVar.m1420b0437()) {
                int iM1419b04370437 = jwwwjjVar.m1419b04370437();
                wwwwjj wwwwjjVarM1430b04370437 = wwwwjj.m1430b04370437(iM1419b04370437);
                iArr[i] = wwwwjjVarM1430b04370437.mo1415b043704370437(wwwwjjVarM1430b04370437.mo1418b04370437(iM1419b04370437) + c + c + c + i);
                i++;
            }
            return new String(iArr, 0, i);
        }
    }

    public static class wjwjjj extends jwjjjj {
        @Override // com.threatmetrix.TrustDefender.internal.wjjjjj.jwjjjj
        /* JADX INFO: renamed from: bззз04370437ззз */
        public String mo1427b04370437(String str, char c) {
            int[] iArr = new int[str.length()];
            jwwwjj jwwwjjVar = new jwwwjj(str);
            int i = 0;
            while (jwwwjjVar.m1420b0437()) {
                int iM1419b04370437 = jwwwjjVar.m1419b04370437();
                wwwwjj wwwwjjVarM1430b04370437 = wwwwjj.m1430b04370437(iM1419b04370437);
                iArr[i] = wwwwjjVarM1430b04370437.mo1415b043704370437(wwwwjjVarM1430b04370437.mo1418b04370437(iM1419b04370437) - ((c + c) + i));
                i++;
            }
            return new String(iArr, 0, i);
        }
    }

    public static class wjwwjj extends wwjjjj {
        @Override // com.threatmetrix.TrustDefender.internal.wjjjjj.wwjjjj
        /* JADX INFO: renamed from: b0437зз04370437ззз */
        public String mo1428b043704370437(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            jwwwjj jwwwjjVar = new jwwwjj(str);
            int i = 0;
            while (jwwwjjVar.m1420b0437()) {
                int iM1419b04370437 = jwwwjjVar.m1419b04370437();
                wwwwjj wwwwjjVarM1430b04370437 = wwwwjj.m1430b04370437(iM1419b04370437);
                iArr[i] = wwwwjjVarM1430b04370437.mo1415b043704370437(wwwwjjVarM1430b04370437.mo1418b04370437(iM1419b04370437) + c + i + c2);
                i++;
            }
            return new String(iArr, 0, i);
        }
    }

    public static abstract class wwjjjj {
        /* JADX INFO: renamed from: b0437зз04370437ззз */
        public abstract String mo1428b043704370437(String str, char c, char c2);
    }

    public static class wwjwjj extends wwjjjj {
        @Override // com.threatmetrix.TrustDefender.internal.wjjjjj.wwjjjj
        /* JADX INFO: renamed from: b0437зз04370437ззз */
        public String mo1428b043704370437(String str, char c, char c2) {
            int[] iArr = new int[str.length()];
            jwwwjj jwwwjjVar = new jwwwjj(str);
            int i = 0;
            while (jwwwjjVar.m1420b0437()) {
                int iM1419b04370437 = jwwwjjVar.m1419b04370437();
                wwwwjj wwwwjjVarM1430b04370437 = wwwwjj.m1430b04370437(iM1419b04370437);
                iArr[i] = wwwwjjVarM1430b04370437.mo1415b043704370437((wwwwjjVarM1430b04370437.mo1418b04370437(iM1419b04370437) + (c + i)) - c2);
                i++;
            }
            return new String(iArr, 0, i);
        }
    }

    public static class wwwjjj extends jwjjjj {
        @Override // com.threatmetrix.TrustDefender.internal.wjjjjj.jwjjjj
        /* JADX INFO: renamed from: bззз04370437ззз */
        public String mo1427b04370437(String str, char c) {
            int[] iArr = new int[str.length()];
            jwwwjj jwwwjjVar = new jwwwjj(str);
            int i = 0;
            while (jwwwjjVar.m1420b0437()) {
                int iM1419b04370437 = jwwwjjVar.m1419b04370437();
                wwwwjj wwwwjjVarM1430b04370437 = wwwwjj.m1430b04370437(iM1419b04370437);
                iArr[i] = wwwwjjVarM1430b04370437.mo1415b043704370437(wwwwjjVarM1430b04370437.mo1418b04370437(iM1419b04370437) + c + i);
                i++;
            }
            return new String(iArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: b04370437043704370437ззз, reason: contains not printable characters */
    public static void m1421b04370437043704370437(int i) {
        if (i > 128 || i < 0) {
            i = 0;
        }
        f1445b0432043204320432043204320432 = i;
    }

    /* JADX INFO: renamed from: b04370437з04370437ззз, reason: contains not printable characters */
    public static String m1422b0437043704370437(String str, char c, char c2) {
        m1424b0437043704370437();
        try {
            return f1446b043204320432043204320432.get(c2).mo1427b04370437(str, new Character(c).charValue());
        } catch (Exception unused) {
            return new String("");
        }
    }

    /* JADX INFO: renamed from: b0437з043704370437ззз, reason: contains not printable characters */
    public static String m1423b0437043704370437(String str, char c, char c2, char c3) {
        m1424b0437043704370437();
        try {
            return f1447b043204320432043204320432.get(c3).mo1428b043704370437(str, new Character(c).charValue(), new Character(c2).charValue());
        } catch (Exception unused) {
            return new String("");
        }
    }

    /* JADX INFO: renamed from: bз0437043704370437ззз, reason: contains not printable characters */
    private static synchronized void m1424b0437043704370437() {
        if (f1448b043204320432043204320432) {
            f1448b043204320432043204320432 = false;
            f1446b043204320432043204320432 = new ArrayList<>(7);
            f1447b043204320432043204320432 = new ArrayList<>(4);
            f1446b043204320432043204320432.add(new jjwjjj());
            f1446b043204320432043204320432.add(new wjwjjj());
            f1446b043204320432043204320432.add(new jwwjjj());
            f1446b043204320432043204320432.add(new wwwjjj());
            f1446b043204320432043204320432.add(new jjjwjj());
            f1446b043204320432043204320432.add(new wjjwjj());
            f1447b043204320432043204320432.add(new jwjwjj());
            f1447b043204320432043204320432.add(new wwjwjj());
            f1447b043204320432043204320432.add(new jjwwjj());
            f1447b043204320432043204320432.add(new wjwwjj());
            Collections.shuffle(f1446b043204320432043204320432, new Random(f1445b0432043204320432043204320432));
            Collections.shuffle(f1447b043204320432043204320432, new Random(f1445b0432043204320432043204320432));
        }
    }

    /* JADX INFO: renamed from: bз0437з04370437ззз, reason: contains not printable characters */
    public static String m1425b043704370437(String str, char c, char c2) {
        return m1422b0437043704370437(str, c, c2).intern();
    }

    /* JADX INFO: renamed from: bзз043704370437ззз, reason: contains not printable characters */
    public static String m1426b043704370437(String str, char c, char c2, char c3) {
        return m1423b0437043704370437(str, c, c2, c3).intern();
    }
}
