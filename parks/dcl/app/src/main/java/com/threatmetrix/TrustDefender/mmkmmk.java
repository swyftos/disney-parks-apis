package com.threatmetrix.TrustDefender;

import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes6.dex */
public class mmkmmk {

    /* JADX INFO: renamed from: b04230423У0423У0423, reason: contains not printable characters */
    public static int f2260b0423042304230423 = 71;

    /* JADX INFO: renamed from: b0423У04230423У0423, reason: contains not printable characters */
    public static int f2261b0423042304230423 = 0;

    /* JADX INFO: renamed from: b0423УУ0423У0423, reason: contains not printable characters */
    private static final String f2262b042304230423;

    /* JADX INFO: renamed from: bУ042304230423У0423, reason: contains not printable characters */
    public static int f2263b0423042304230423 = 1;

    /* JADX INFO: renamed from: bУ0423У0423У0423, reason: contains not printable characters */
    private static final int f2264b042304230423 = 10;

    /* JADX INFO: renamed from: bУУ04230423У0423, reason: contains not printable characters */
    public static int f2265b042304230423 = 2;

    /* JADX INFO: renamed from: bУУУ0423У0423, reason: contains not printable characters */
    private static final String f2266b04230423;

    static {
        String str = f2262b042304230423;
        String strM6267b043704370437 = wjjjjj.m6267b043704370437("\u0015Ͽ`cbqϺϹϸY\\[jϳ", '\f', 'A', (char) 2);
        Class cls = Character.TYPE;
        try {
            f2262b042304230423 = (String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls).invoke(null, str, (char) 173, (char) 4);
            int i = f2260b0423042304230423;
            if ((i * (f2263b0423042304230423 + i)) % f2265b042304230423 != 0) {
                f2260b0423042304230423 = m6837b044D044D();
                f2261b0423042304230423 = 76;
            }
            f2266b04230423 = kkmkkk.m6355b041D041D041D(mmkmmk.class);
            if (((f2260b0423042304230423 + m6833b044D044D044D()) * f2260b0423042304230423) % f2265b042304230423 != f2261b0423042304230423) {
                f2260b0423042304230423 = 17;
                f2261b0423042304230423 = 69;
            }
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX INFO: renamed from: b044D044D044Dэ044Dэ, reason: contains not printable characters */
    private static boolean m6832b044D044D044D044D() throws Throwable {
        FileInputStream fileInputStream;
        Throwable th;
        String line;
        int i = f2260b0423042304230423;
        if (((f2263b0423042304230423 + i) * i) % f2265b042304230423 != f2261b0423042304230423) {
            f2260b0423042304230423 = 5;
            f2261b0423042304230423 = 72;
        }
        try {
            String strM6266b043704370437 = wjjjjj.m6266b043704370437("\u001b҆jop\u0002ҋҌҍqvw\tҒ", (char) 28, (char) 1);
            Class cls = Character.TYPE;
            try {
                fileInputStream = new FileInputStream((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "\u001e^_[N\u0019OQSKX]VVFMR", (char) 144, (char) 2));
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                    do {
                        line = bufferedReader.readLine();
                        if (line == null) {
                            fileInputStream.close();
                            return false;
                        }
                        try {
                        } catch (InvocationTargetException e) {
                            throw e.getCause();
                        }
                    } while (!line.contains((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("zӥJOPaӪӫӬQVWhӱ", (char) 151, (char) 0), String.class, cls, cls).invoke(null, ",\u001f'%+37&4", (char) 28, (char) 1)));
                    fileInputStream.close();
                    return true;
                } catch (Throwable th2) {
                    th = th2;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    throw th;
                }
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        } catch (Throwable th3) {
            fileInputStream = null;
            th = th3;
        }
    }

    /* JADX INFO: renamed from: b044D044Dээ044Dэ, reason: contains not printable characters */
    public static int m6833b044D044D044D() {
        return 1;
    }

    /* JADX INFO: renamed from: b044Dэ044Dэ044Dэ, reason: contains not printable characters */
    private static String m6834b044D044D044D() throws Throwable {
        int i = f2260b0423042304230423;
        if ((i * (m6833b044D044D044D() + i)) % f2265b042304230423 != 0) {
            f2260b0423042304230423 = m6837b044D044D();
            f2265b042304230423 = 96;
        }
        FileInputStream fileInputStream = null;
        try {
            String strM6266b043704370437 = wjjjjj.m6266b043704370437("Qμλ\u001c\u001f\u001e-ζε\u0016\u0019\u0018'ΰ", (char) 144, (char) 2);
            Class cls = Character.TYPE;
            try {
                FileInputStream fileInputStream2 = new FileInputStream((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls, cls).invoke(null, "J\u000b\f\bzE\u0003\u0004\t\u0001\u0006\u0004", 'H', (char) 155, (char) 2));
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream2));
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            fileInputStream2.close();
                            return null;
                        }
                        try {
                            String[] strArrSplit = line.split((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u000e˺Y\\[j˵˴˳RUTcˮ", (char) 219, 'w', (char) 2), String.class, cls, cls).invoke(null, "'", 'x', (char) 2));
                            if (strArrSplit.length >= 3) {
                                try {
                                    if (((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u001fΊjml{΅΄\u0383cfet;", (char) 194, (char) 2), String.class, cls, cls).invoke(null, "0!'#'-/\u001c(", (char) 194, (char) 2)).equals(strArrSplit[2])) {
                                        int i2 = f2260b0423042304230423;
                                        if (((f2263b0423042304230423 + i2) * i2) % f2265b042304230423 != f2261b0423042304230423) {
                                            f2260b0423042304230423 = m6837b044D044D();
                                            f2261b0423042304230423 = 46;
                                        }
                                        String str = strArrSplit[1];
                                        fileInputStream2.close();
                                        return str;
                                    }
                                } catch (InvocationTargetException e) {
                                    throw e.getCause();
                                }
                            }
                        } catch (InvocationTargetException e2) {
                            throw e2.getCause();
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    throw th;
                }
            } catch (InvocationTargetException e3) {
                throw e3.getCause();
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: bэ044D044Dэ044Dэ, reason: contains not printable characters */
    public static ggdgdg.SelinuxMode m6835b044D044D044D() throws Exception {
        try {
            String strM6834b044D044D044D = m6834b044D044D044D();
            int i = f2260b0423042304230423;
            if (((f2263b0423042304230423 + i) * i) % f2265b042304230423 != f2261b0423042304230423) {
                f2260b0423042304230423 = m6837b044D044D();
                f2261b0423042304230423 = m6837b044D044D();
            }
            if (strM6834b044D044D044D == null) {
                return m6832b044D044D044D044D() ? ggdgdg.SelinuxMode.UNKNOWN : ggdgdg.SelinuxMode.NONE;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(strM6834b044D044D044D);
            String strM6266b043704370437 = wjjjjj.m6266b043704370437("\u001fʌʋilkzʆʅcfetʀ", (char) 224, (char) 5);
            Class cls = Character.TYPE;
            try {
                sb.append((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls, cls).invoke(null, "j\",%/3%(", 'k', (char) 175, (char) 0));
                File file = new File(sb.toString());
                ggdgdg.SelinuxMode selinuxModeM6838b044D044D = m6838b044D044D(file);
                ggdgdg.SelinuxMode selinuxMode = ggdgdg.SelinuxMode.UNKNOWN;
                if (selinuxModeM6838b044D044D == selinuxMode) {
                    try {
                        kkmkkk.mkmkkk.e(f2266b04230423, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0010Ӻ_devӿԀԁfkl}Ԇ", 'V', (char) 1), String.class, cls, cls).invoke(null, "\u007f\u001d)`-W)\u001b\u0016\u0018R\u0017\u001f\u0016\u001e \u0010\u0011J\u0010\u0012\u0014\fE !", (char) 224, (char) 5));
                        boolean zExists = file.exists();
                        int i2 = f2260b0423042304230423;
                        if ((i2 * (f2263b0423042304230423 + i2)) % f2265b042304230423 != 0) {
                            f2260b0423042304230423 = m6837b044D044D();
                            f2261b0423042304230423 = 3;
                        }
                        if (zExists) {
                            return ggdgdg.SelinuxMode.ENFORCING;
                        }
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                }
                return selinuxMode;
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        } catch (IOException unused) {
            return ggdgdg.SelinuxMode.UNKNOWN;
        }
    }

    /* JADX INFO: renamed from: bэ044Dээ044Dэ, reason: contains not printable characters */
    public static int m6836b044D044D() {
        return 2;
    }

    /* JADX INFO: renamed from: bээ044Dэ044Dэ, reason: contains not printable characters */
    public static int m6837b044D044D() {
        return 83;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: bэээ044D044Dэ, reason: contains not printable characters */
    private static ggdgdg.SelinuxMode m6838b044D044D(File file) throws Throwable {
        FileInputStream fileInputStream;
        Class cls = Character.TYPE;
        byte[] bArr = new byte[10];
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    int i = fileInputStream.read(bArr);
                    if (i >= 10) {
                        ggdgdg.SelinuxMode selinuxMode = ggdgdg.SelinuxMode.UNKNOWN;
                        try {
                            fileInputStream.close();
                        } catch (IOException unused) {
                        }
                        return selinuxMode;
                    }
                    try {
                        String str = (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u001eЊmrs\u0005ЏАБtyz\fЖ", 'k', (char) 175, (char) 0), String.class, cls, cls).invoke(null, "I", (char) 151, (char) 0);
                        String str2 = new String(Arrays.copyOf(bArr, i));
                        int i2 = f2260b0423042304230423;
                        if (((f2263b0423042304230423 + i2) * i2) % m6836b044D044D() != f2261b0423042304230423) {
                            int iM6837b044D044D = m6837b044D044D();
                            f2260b0423042304230423 = iM6837b044D044D;
                            if ((iM6837b044D044D * (f2263b0423042304230423 + iM6837b044D044D)) % f2265b042304230423 != 0) {
                                f2260b0423042304230423 = m6837b044D044D();
                                f2261b0423042304230423 = m6837b044D044D();
                            }
                            f2261b0423042304230423 = 44;
                        }
                        if (str.equalsIgnoreCase(str2)) {
                            ggdgdg.SelinuxMode selinuxMode2 = ggdgdg.SelinuxMode.ENFORCING;
                            try {
                                fileInputStream.close();
                            } catch (IOException unused2) {
                            }
                            return selinuxMode2;
                        }
                        ggdgdg.SelinuxMode selinuxMode3 = ggdgdg.SelinuxMode.PERMISSIVE;
                        try {
                            fileInputStream.close();
                        } catch (IOException unused3) {
                        }
                        return selinuxMode3;
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                } catch (IOException e2) {
                    e = e2;
                    try {
                        kkmkkk.mkmkkk.e(f2266b04230423, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("aόϋ,/.=φυ&)(7π", Matrix.MATRIX_TYPE_RANDOM_UT, '+', (char) 2), String.class, cls, cls, cls).invoke(null, "E_fh\u001bnh\u0018ffZb\u0013XZ\\T\u000ehi", Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_UT), '+', (char) 2), e.toString());
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused4) {
                            }
                        }
                        return ggdgdg.SelinuxMode.UNKNOWN;
                    } catch (InvocationTargetException e3) {
                        throw e3.getCause();
                    }
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream2 = fileInputStream;
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException unused5) {
                    }
                }
                throw th;
            }
        } catch (IOException e4) {
            e = e4;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
            throw th;
        }
    }
}
