package p000;

import android.content.Context;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άράάάάρ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0034 {

    /* JADX INFO: renamed from: ѥ0465ѥ046504650465ѥ, reason: contains not printable characters */
    public static int f2240465046504650465 = 0;

    /* JADX INFO: renamed from: ѥѥ0465046504650465ѥ, reason: contains not printable characters */
    public static int f2250465046504650465 = 1;

    /* JADX INFO: renamed from: ѥѥ0465ѥѥѥ0465, reason: contains not printable characters */
    public static int f22604650465 = 2;

    /* JADX INFO: renamed from: ѥѥѥ046504650465ѥ, reason: contains not printable characters */
    public static int f227046504650465 = 14;

    /* JADX INFO: renamed from: ѥ04650465046504650465ѥ, reason: contains not printable characters */
    public static int m33904650465046504650465() {
        return 2;
    }

    /* JADX INFO: renamed from: ѥ0465ѥѥѥѥ0465, reason: contains not printable characters */
    public static int m34004650465() {
        return 1;
    }

    /* JADX INFO: renamed from: ѥѥѥѥѥѥ0465, reason: contains not printable characters */
    public static int m3410465() {
        return 96;
    }

    /* JADX INFO: renamed from: ѽ047D047Dѽѽ047D047D, reason: contains not printable characters */
    public static File m342047D047D047D047D(Context context) {
        try {
            return new File(context.getApplicationInfo().nativeLibraryDir);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: ѽ047Dѽ047Dѽ047D047D, reason: contains not printable characters */
    public static String m343047D047D047D047D(String str) {
        String[] strArrM344047D047D047D047D = m344047D047D047D047D(str);
        if (strArrM344047D047D047D047D == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (((f227046504650465 + m34004650465()) * f227046504650465) % f22604650465 != f2240465046504650465) {
            f227046504650465 = 66;
            f2240465046504650465 = m3410465();
        }
        for (String str2 : strArrM344047D047D047D047D) {
            StringBuilder sbAppend = sb.append(str2);
            char cM1523046D046D046D046D = (char) (C0421.m1523046D046D046D046D() ^ (-2116079697));
            char cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831682872);
            int i = f227046504650465;
            if ((i * (f2250465046504650465 + i)) % f22604650465 != 0) {
                f227046504650465 = 23;
                f2240465046504650465 = 21;
            }
            sbAppend.append(C0441.m1557040F040F040F040F("F", cM1523046D046D046D046D, cM1522046D046D, (char) (C0418.m1516046D046D046D() ^ 1672317494)));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: ѽѽ047D047Dѽ047D047D, reason: contains not printable characters */
    public static String[] m344047D047D047D047D(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(str));
            int i = f227046504650465;
            if (((f2250465046504650465 + i) * i) % m33904650465046504650465() != f2240465046504650465) {
                f227046504650465 = m3410465();
                f2240465046504650465 = 90;
            }
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        return (String[]) arrayList.toArray(new String[0]);
                    }
                    arrayList.add(new String(line.getBytes(), StandardCharsets.UTF_8));
                } catch (Throwable th) {
                    int i2 = f227046504650465;
                    if ((i2 * (f2250465046504650465 + i2)) % m33904650465046504650465() != 0) {
                        f227046504650465 = m3410465();
                        f2240465046504650465 = m3410465();
                    }
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ѽѽѽ047Dѽ047D047D, reason: contains not printable characters */
    public static void m345047D047D047D(InputStream inputStream, byte[] bArr, int i) {
        int i2 = 0;
        while (i2 < i) {
            try {
                int i3 = inputStream.read(bArr, i2, i - i2);
                int i4 = f227046504650465;
                if ((i4 * (f2250465046504650465 + i4)) % f22604650465 != 0) {
                    f227046504650465 = m3410465();
                    f2240465046504650465 = 54;
                }
                if (i3 == -1) {
                    return;
                } else {
                    i2 += i3;
                }
            } catch (Throwable unused) {
                return;
            }
        }
    }
}
