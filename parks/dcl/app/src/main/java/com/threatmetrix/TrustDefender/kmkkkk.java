package com.threatmetrix.TrustDefender;

import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes6.dex */
public class kmkkkk implements ValueCallback<String> {

    /* JADX INFO: renamed from: b04220422Т0422ТТ, reason: contains not printable characters */
    public static int f1836b042204220422 = 1;

    /* JADX INFO: renamed from: b0422Т0422ТТТ, reason: contains not printable characters */
    private static final String f1837b04220422;

    /* JADX INFO: renamed from: b0422ТТ0422ТТ, reason: contains not printable characters */
    public static int f1838b04220422 = 91;

    /* JADX INFO: renamed from: bТ0422Т0422ТТ, reason: contains not printable characters */
    public static int f1839b04220422 = 0;

    /* JADX INFO: renamed from: bТТ04220422ТТ, reason: contains not printable characters */
    public static int f1840b04220422 = 2;

    /* JADX INFO: renamed from: bТТТ0422ТТ, reason: contains not printable characters */
    public String f1843b0422;

    /* JADX INFO: renamed from: bТ04220422ТТТ, reason: contains not printable characters */
    public final ArrayList<String> f1842b04220422 = new ArrayList<>();

    /* JADX INFO: renamed from: b042204220422ТТТ, reason: contains not printable characters */
    public CountDownLatch f1841b042204220422 = null;

    static {
        int i = f1838b04220422;
        int iM6557b041D041D041D = ((f1836b042204220422 + i) * i) % m6557b041D041D041D();
        int i2 = f1839b04220422;
        if (iM6557b041D041D041D != i2) {
            int i3 = f1838b04220422;
            if (((f1836b042204220422 + i3) * i3) % f1840b04220422 != i2) {
                f1838b04220422 = m6559b041D041D();
                f1839b04220422 = 45;
            }
            f1838b04220422 = m6559b041D041D();
            f1839b04220422 = 76;
        }
        f1837b04220422 = kkmkkk.m6355b041D041D041D(kmkkkk.class);
    }

    public kmkkkk(CountDownLatch countDownLatch) throws Exception {
        m6561b041D041D(countDownLatch);
    }

    /* JADX INFO: renamed from: b041D041D041DННН, reason: contains not printable characters */
    public static int m6557b041D041D041D() {
        return 2;
    }

    /* JADX INFO: renamed from: b041DНН041DНН, reason: contains not printable characters */
    private void m6558b041D041D(String str, String str2) throws Exception {
        String str3;
        String str4;
        String str5;
        Class cls = Character.TYPE;
        try {
            try {
                CountDownLatch countDownLatch = this.f1841b042204220422;
                if (str == null) {
                    try {
                        str3 = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0002תQVWhׯװױX]^o\u05f6", (char) 206, (char) 1), String.class, cls, cls).invoke(null, "\u001f'\u001f ", (char) 143, (char) 4);
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                } else {
                    str3 = str;
                }
                long count = countDownLatch != null ? countDownLatch.getCount() : 0L;
                String str6 = f1837b04220422;
                StringBuilder sb = new StringBuilder();
                try {
                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("TԾ$)*;ՃՄՅ+01BՊ", (char) 240, (char) 0), String.class, cls, cls).invoke(null, "lr%", (char) 255, (char) 4));
                    sb.append(str2);
                    try {
                        sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Lж\u0018\u001b\u001a)баЯ\u0011\u0014\u0013\"Ъ", (char) 22, (char) 2), String.class, cls, cls).invoke(null, "\u000f", (char) 152, (char) 2));
                        sb.append(str3);
                        try {
                            sb.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0017ӿbedsӺӹӸ[^]lӳ", '8', (char) 235, (char) 1), String.class, cls, cls).invoke(null, "H@\u0005\u0012\u0019\u0013\u001aFdH", (char) 206, (char) 1));
                            sb.append(count);
                            kkmkkk.i(str6, sb.toString());
                            this.f1843b0422 = str;
                            if (str == null) {
                                ArrayList<String> arrayList = this.f1842b04220422;
                                int i = f1838b04220422;
                                if ((i * (f1836b042204220422 + i)) % f1840b04220422 != 0) {
                                    f1838b04220422 = 51;
                                    f1839b04220422 = m6559b041D041D();
                                }
                                arrayList.add("");
                            } else {
                                this.f1842b04220422.add(str);
                            }
                            if (countDownLatch == null) {
                                StringBuilder sb2 = new StringBuilder();
                                try {
                                    sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u000bѶѷ[`arѼѽafgx҂", '(', (char) 0), String.class, cls, cls, cls).invoke(null, "\u0006\f>", '4', 'g', (char) 3));
                                    sb2.append(str2);
                                    try {
                                        sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("+Ҕvyx\bҏҎҍorq\u0001҈", AbstractJsonLexerKt.BEGIN_OBJ, (char) 195, (char) 1), String.class, cls, cls).invoke(null, "PRJ\u0018\u000e\"\u0012\u0018PnoS#+#$", '(', (char) 0));
                                        kkmkkk.e(str6, sb2.toString());
                                        return;
                                    } catch (InvocationTargetException e2) {
                                        throw e2.getCause();
                                    }
                                } catch (InvocationTargetException e3) {
                                    throw e3.getCause();
                                }
                            }
                            StringBuilder sb3 = new StringBuilder();
                            try {
                                sb3.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0004ӬORQ`ӧӦӥHKJYӠ", 'O', (char) 239, (char) 1), String.class, cls, cls).invoke(null, "Wdkel]irj\u001dj`tdj=$", Character.valueOf(AbstractJsonLexerKt.BEGIN_OBJ), (char) 4));
                                sb3.append(countDownLatch.hashCode());
                                try {
                                    sb3.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("mϘϗ8;:Iϒϑ254Cό", 't', (char) 2), String.class, cls, cls, cls).invoke(null, "A\u0018\t\u0013\u0006<~\n\u000f\u0007\fP5", 'O', (char) 239, (char) 1));
                                    sb3.append(countDownLatch.getCount());
                                    kkmkkk.i(str6, sb3.toString());
                                    countDownLatch.countDown();
                                    if (str2 == null) {
                                        try {
                                            str4 = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Vֿ&+,=ׅׄ׆-23D\u05cb", AbstractJsonLexerKt.BEGIN_OBJ, (char) 4), String.class, cls, cls).invoke(null, "(0()", (char) 219, (char) 1);
                                        } catch (InvocationTargetException e4) {
                                            throw e4.getCause();
                                        }
                                    } else {
                                        str4 = str2;
                                    }
                                    StringBuilder sb4 = new StringBuilder();
                                    try {
                                        sb4.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Iֲֳ\u001a\u001f 1ָֹ %&7־", (char) 178, (char) 1), String.class, cls, cls, cls).invoke(null, "\u001e\"R", '8', (char) 235, (char) 1));
                                        sb4.append(str4);
                                        try {
                                            sb4.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("~өNSTeӮӯӰUZ[lӵ", '4', 'g', (char) 3), String.class, cls, cls).invoke(null, "\u0012\u0012\bJUZRW\u0002\u001e\u007f", (char) 22, (char) 2));
                                            sb4.append(countDownLatch.getCount());
                                            try {
                                                sb4.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("Vр\"%$3лкй\u001b\u001e\u001d,д", Typography.times, (char) 203, (char) 1), String.class, cls, cls).invoke(null, "+kwl'", 't', (char) 2));
                                                if (countDownLatch == this.f1841b042204220422) {
                                                    try {
                                                        str5 = (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u001bΆfihw\u0381\u0380Ϳ_bapͺ", '-', (char) 153, (char) 2), String.class, cls, cls).invoke(null, "SI]MS\fP]]ceSah", (char) 178, (char) 1);
                                                        int i2 = f1838b04220422;
                                                        if (((f1836b042204220422 + i2) * i2) % f1840b04220422 != f1839b04220422) {
                                                            f1838b04220422 = m6559b041D041D();
                                                            f1839b04220422 = m6559b041D041D();
                                                        }
                                                    } catch (InvocationTargetException e5) {
                                                        throw e5.getCause();
                                                    }
                                                } else {
                                                    try {
                                                        str5 = (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u000eͻ]bct\u0380\u0381\u0382dij{·", Typography.dollar, (char) 247, (char) 0), String.class, cls, cls).invoke(null, "^ThX^\u0017[a[icbb", (char) 240, (char) 0);
                                                    } catch (InvocationTargetException e6) {
                                                        throw e6.getCause();
                                                    }
                                                }
                                                sb4.append(str5);
                                                kkmkkk.i(str6, sb4.toString());
                                                return;
                                            } catch (InvocationTargetException e7) {
                                                throw e7.getCause();
                                            }
                                        } catch (InvocationTargetException e8) {
                                            throw e8.getCause();
                                        }
                                    } catch (InvocationTargetException e9) {
                                        throw e9.getCause();
                                    }
                                } catch (InvocationTargetException e10) {
                                    throw e10.getCause();
                                }
                            } catch (InvocationTargetException e11) {
                                throw e11.getCause();
                            }
                        } catch (InvocationTargetException e12) {
                            throw e12.getCause();
                        }
                    } catch (InvocationTargetException e13) {
                        throw e13.getCause();
                    }
                } catch (InvocationTargetException e14) {
                    throw e14.getCause();
                }
            } catch (Exception e15) {
                kkmkkk.mkmkkk.e(f1837b04220422, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u001c\u0604\u0605lqr\u0004؊؋rwx\nؐ", (char) 219, (char) 1), String.class, cls, cls, cls).invoke(null, "GjS]\\^eVZR$\t", Character.valueOf(Typography.times), (char) 203, (char) 1), (Throwable) e15);
                return;
            }
            kkmkkk.mkmkkk.e(f1837b04220422, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u001c\u0604\u0605lqr\u0004؊؋rwx\nؐ", (char) 219, (char) 1), String.class, cls, cls, cls).invoke(null, "GjS]\\^eVZR$\t", Character.valueOf(Typography.times), (char) 203, (char) 1), (Throwable) e15);
            return;
        } catch (InvocationTargetException e16) {
            throw e16.getCause();
        }
    }

    /* JADX INFO: renamed from: bН041D041DННН, reason: contains not printable characters */
    public static int m6559b041D041D() {
        return 11;
    }

    /* JADX INFO: renamed from: bННН041DНН, reason: contains not printable characters */
    public static int m6560b041D() {
        return 1;
    }

    /* JADX INFO: renamed from: bН041DН041DНН, reason: contains not printable characters */
    public void m6561b041D041D(CountDownLatch countDownLatch) throws Exception {
        CountDownLatch countDownLatch2 = this.f1841b042204220422;
        Class cls = Character.TYPE;
        if (countDownLatch2 != null) {
            String str = f1837b04220422;
            StringBuilder sb = new StringBuilder();
            try {
                try {
                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("|ϧHKJYϢϡϠADCRϛ", 'e', (char) 2), String.class, cls, cls).invoke(null, ");+44(,$['\u001b-\u001b\u001foT", (char) 20, (char) 3));
                    sb.append(this.f1841b042204220422.hashCode());
                    try {
                        sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0013\u05fb\u05fcchiz\u0601\u0602ino\u0001؇", (char) 143, (char) 4), String.class, cls, cls, cls).invoke(null, "@\u0017\b\u0012\u0005;}\t\u000e\u0006\u000bO4", (char) 249, (char) 27, (char) 1));
                        sb.append(this.f1841b042204220422.getCount());
                        String string = sb.toString();
                        if (((f1838b04220422 + m6560b041D()) * f1838b04220422) % f1840b04220422 != f1839b04220422) {
                            f1838b04220422 = 6;
                            f1839b04220422 = 45;
                        }
                        kkmkkk.i(str, string);
                        try {
                            try {
                                kkmkkk.i(str, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("e\u074b5:;Lݐݑݒ<ABSݗ", (char) 255, (char) 4), String.class, cls, cls).invoke(null, "\u0011\"0/#'\u001fV\"\u0016(\u0016\u001aP'\u0017\u0013\u001bK\u0017\u000b\u001d\u000b\u000fE\u0006\u0010\u0015\u0007\u0002\u0004\u0018=\u0005|\u000e9\u0007\u0007\u0005B\u0003\t~}0\u0006oy\u0002p", 'B', (char) 2));
                            } catch (InvocationTargetException e) {
                                throw e.getCause();
                            }
                        } catch (Exception e2) {
                            throw e2;
                        }
                    } catch (InvocationTargetException e3) {
                        throw e3.getCause();
                    }
                } catch (Exception e4) {
                    throw e4;
                }
            } catch (InvocationTargetException e5) {
                throw e5.getCause();
            }
        }
        this.f1841b042204220422 = countDownLatch;
        if (countDownLatch != null) {
            int i = f1838b04220422;
            if (((f1836b042204220422 + i) * i) % f1840b04220422 != f1839b04220422) {
                f1838b04220422 = m6559b041D041D();
                f1839b04220422 = 31;
            }
            String str2 = f1837b04220422;
            StringBuilder sb2 = new StringBuilder();
            try {
                sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("&Γuz{\rΘΙΚ|\u0002\u0003\u0014Ο", (char) 1, (char) 188, (char) 0), String.class, cls, cls).invoke(null, "\t~\u00107\u0003v\tvzK0", 'e', (char) 2));
                sb2.append(countDownLatch.hashCode());
                try {
                    sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Iδγ\u0014\u0017\u0016%ήέ\u000e\u0011\u0010\u001fΨ", (char) 152, (char) 2), String.class, cls, cls, cls).invoke(null, "c</;0h-:A;B\to", (char) 1, (char) 188, (char) 0));
                    sb2.append(countDownLatch.getCount());
                    kkmkkk.i(str2, sb2.toString());
                } catch (InvocationTargetException e6) {
                    throw e6.getCause();
                }
            } catch (InvocationTargetException e7) {
                throw e7.getCause();
            }
        }
    }

    @JavascriptInterface
    public void getString(String str) throws Exception {
        if (((f1838b04220422 + m6560b041D()) * f1838b04220422) % f1840b04220422 != f1839b04220422) {
            f1838b04220422 = m6559b041D041D();
            f1839b04220422 = m6559b041D041D();
        }
        int i = f1838b04220422;
        if ((i * (f1836b042204220422 + i)) % f1840b04220422 != 0) {
            f1838b04220422 = m6559b041D041D();
            f1839b04220422 = 34;
        }
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("\rѸѹ]bctѾѿchiz҄", '*', (char) 0);
        Class cls = Character.TYPE;
        try {
            m6558b041D041D(str, (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls, cls).invoke(null, " \u001d+\t)&\u001c \u0018", '-', (char) 153, (char) 2));
        } catch (InvocationTargetException e) {
            throw e.getCause();
        } catch (Exception e2) {
            throw e2;
        }
    }

    @Override // android.webkit.ValueCallback
    public /* bridge */ /* synthetic */ void onReceiveValue(String str) throws Exception {
        int i = f1838b04220422;
        int i2 = f1836b042204220422;
        int i3 = i * (i + i2);
        int i4 = f1840b04220422;
        if (i3 % i4 != 0) {
            f1838b04220422 = 35;
            f1839b04220422 = 4;
        }
        int i5 = f1838b04220422;
        if (((i2 + i5) * i5) % i4 != f1839b04220422) {
            f1838b04220422 = 77;
            f1839b04220422 = 47;
        }
        onReceiveValue2(str);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0068  */
    /* JADX WARN: Code duplicated, block: B:20:0x006e  */
    /* JADX INFO: renamed from: onReceiveValue, reason: avoid collision after fix types in other method */
    public void onReceiveValue2(String str) throws Exception {
        Class cls = Character.TYPE;
        if (str != null) {
            if (str.length() == 2) {
                try {
                    boolean zEquals = str.equals((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("xբգINO`ըթOTUfծ", AbstractJsonLexerKt.STRING_ESC, (char) 4), String.class, cls, cls, cls).invoke(null, "MN", Character.valueOf(Typography.dollar), (char) 247, (char) 0));
                    int i = f1838b04220422;
                    if (((f1836b042204220422 + i) * i) % f1840b04220422 != f1839b04220422) {
                        f1838b04220422 = m6559b041D041D();
                        f1839b04220422 = 99;
                    }
                    if (zEquals) {
                        str = "";
                    } else if (str.length() > 1) {
                        str = str.substring(1, str.length() - 1);
                    }
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                } catch (Exception e2) {
                    throw e2;
                }
            } else if (str.length() > 1) {
                str = str.substring(1, str.length() - 1);
            }
        }
        int i2 = f1838b04220422;
        if ((i2 * (f1836b042204220422 + i2)) % f1840b04220422 != 0) {
            f1838b04220422 = 93;
            f1839b04220422 = m6559b041D041D();
        }
        try {
            m6558b041D041D(str, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437(":ҥҦ\u000b\u0010\u0011\"ҫҬ\u0011\u0016\u0017(ұ", (char) 165, 'N', (char) 0), String.class, cls, cls, cls).invoke(null, "86\u0019+(),8&\u0016 *2!", Character.valueOf(AbstractJsonLexerKt.BEGIN_OBJ), (char) 195, (char) 1));
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        } catch (Exception e4) {
            throw e4;
        }
    }
}
