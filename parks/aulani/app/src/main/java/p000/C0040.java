package p000;

import android.app.Application;
import android.os.Process;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άράράάρ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0040 {

    /* JADX INFO: renamed from: Ш04280428Ш0428ШШ, reason: contains not printable characters */
    public static String[] f260042804280428 = null;

    /* JADX INFO: renamed from: ШШШ04280428ШШ, reason: contains not printable characters */
    public static Map<Integer, Boolean> f26104280428 = null;

    /* JADX INFO: renamed from: ѥ04650465ѥѥ04650465, reason: contains not printable characters */
    public static int f2620465046504650465 = 2;

    /* JADX INFO: renamed from: ѥ0465ѥ0465ѥ04650465, reason: contains not printable characters */
    public static int f2630465046504650465 = 0;

    /* JADX INFO: renamed from: ѥѥ0465ѥѥ04650465, reason: contains not printable characters */
    public static int f264046504650465 = 1;

    /* JADX INFO: renamed from: ѥѥѥ0465ѥ04650465, reason: contains not printable characters */
    public static int f265046504650465 = 87;

    static {
        if (((f265046504650465 + m3700465046504650465()) * f265046504650465) % f2620465046504650465 != f2630465046504650465) {
            f265046504650465 = 55;
            f2630465046504650465 = 16;
        }
        f26104280428 = new HashMap();
        if (((f265046504650465 + m3700465046504650465()) * f265046504650465) % f2620465046504650465 != f2630465046504650465) {
            f265046504650465 = 58;
            f2630465046504650465 = m369046504650465();
        }
    }

    /* JADX INFO: renamed from: ѥ0465ѥѥѥ04650465, reason: contains not printable characters */
    public static int m369046504650465() {
        return 95;
    }

    /* JADX INFO: renamed from: ѥѥ04650465ѥ04650465, reason: contains not printable characters */
    public static int m3700465046504650465() {
        return 1;
    }

    /* JADX INFO: renamed from: ѽ047D047Dѽ047D047D047D, reason: contains not printable characters */
    public static String m371047D047D047D047D047D() {
        int iM369046504650465 = m369046504650465();
        int i = iM369046504650465 * (f264046504650465 + iM369046504650465);
        int i2 = f2620465046504650465;
        if (i % i2 != 0) {
            f264046504650465 = 89;
            int i3 = f265046504650465;
            if ((i3 * (i3 + 89)) % i2 != 0) {
                f265046504650465 = 82;
                f264046504650465 = m369046504650465();
            }
        }
        return Application.getProcessName();
    }

    /* JADX INFO: renamed from: ѽ047Dѽ047D047D047D047D, reason: contains not printable characters */
    public static boolean m372047D047D047D047D047D() throws Exception {
        boolean z;
        try {
            try {
                try {
                    Process processExec = Runtime.getRuntime().exec(C0441.m1559040F040F040F("RV", (char) (C0419.m1520046D046D046D() ^ 402053435), (char) (C0419.m1520046D046D046D() ^ 402053593)));
                    try {
                        InputStream inputStream = processExec.getInputStream();
                        String strValueOf = String.valueOf(Process.myPid());
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                z = false;
                                break;
                            }
                            ArrayList arrayList = new ArrayList(Arrays.asList(line.split(C0441.m1559040F040F040F("\u0012", (char) (C0420.m1522046D046D() ^ 831683023), (char) (C0418.m1516046D046D046D() ^ 1672317501)))));
                            arrayList.removeAll(Collections.singleton(""));
                            if (((String) arrayList.get(0)).contains(C0441.m1557040F040F040F040F("-6", (char) (C0420.m1522046D046D() ^ 831682997), (char) (C0420.m1522046D046D() ^ 831682939), (char) (C0418.m1516046D046D046D() ^ 1672317494)))) {
                                z = true;
                                String str = (String) arrayList.get(1);
                                String str2 = (String) arrayList.get(2);
                                String str3 = (String) arrayList.get(arrayList.size() - 1);
                                if (str.equals(strValueOf) || (str2.equals(strValueOf) && str3.equals(C0441.m1557040F040F040F040F("\u0003\u0005", (char) (C0419.m1520046D046D046D() ^ 402053546), (char) (C0420.m1522046D046D() ^ 831683066), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833)))))) {
                                    break;
                                    break;
                                }
                            }
                        }
                        bufferedReader.close();
                        processExec.waitFor();
                        int i = f265046504650465;
                        if (((f264046504650465 + i) * i) % f2620465046504650465 != f2630465046504650465) {
                            int iM369046504650465 = m369046504650465();
                            int i2 = f265046504650465;
                            if (((f264046504650465 + i2) * i2) % f2620465046504650465 != f2630465046504650465) {
                                f265046504650465 = m369046504650465();
                                f2630465046504650465 = m369046504650465();
                            }
                            f265046504650465 = iM369046504650465;
                            f2630465046504650465 = 24;
                        }
                        return z;
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Exception e2) {
                    return e2.getCause().getMessage().equals(C0441.m1559040F040F040F("AUe_^gj_hf\u001b^bjhcE", (char) (C0418.m1516046D046D046D() ^ 1672317626), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))));
                }
            } catch (IOException | InterruptedException unused) {
                return false;
            }
        } catch (Exception e3) {
            throw e3;
        }
    }

    /* JADX INFO: renamed from: ѽѽѽ047D047D047D047D, reason: contains not printable characters */
    public static boolean m373047D047D047D047D() {
        Map<Integer, Boolean> map;
        Integer numValueOf;
        int iMyPid = Process.myPid();
        Boolean bool = f26104280428.get(Integer.valueOf(iMyPid));
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = false;
        if (m372047D047D047D047D047D()) {
            String strM371047D047D047D047D047D = m371047D047D047D047D047D();
            String[] strArr = f260042804280428;
            int i = f265046504650465;
            if ((i * (f264046504650465 + i)) % f2620465046504650465 != 0) {
                f265046504650465 = 8;
                int iM369046504650465 = m369046504650465();
                f2630465046504650465 = iM369046504650465;
                int i2 = f265046504650465;
                if (((f264046504650465 + i2) * i2) % f2620465046504650465 != iM369046504650465) {
                    f265046504650465 = m369046504650465();
                    f2630465046504650465 = 60;
                }
            }
            for (String str : strArr) {
                if (strM371047D047D047D047D047D.equals(str)) {
                    map = f26104280428;
                    numValueOf = Integer.valueOf(iMyPid);
                    z = true;
                }
            }
            map = f26104280428;
            numValueOf = Integer.valueOf(iMyPid);
        } else {
            map = f26104280428;
            numValueOf = Integer.valueOf(iMyPid);
        }
        map.put(numValueOf, Boolean.valueOf(z));
        return z;
    }
}
