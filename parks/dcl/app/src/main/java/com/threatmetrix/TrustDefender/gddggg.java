package com.threatmetrix.TrustDefender;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import com.newrelic.agent.android.payload.PayloadController;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes6.dex */
public class gddggg implements LocationListener {

    /* JADX INFO: renamed from: b041204120412В0412В, reason: contains not printable characters */
    private static final int f1263b0412041204120412 = 120000;

    /* JADX INFO: renamed from: b04120412В04120412В, reason: contains not printable characters */
    public static int f1264b0412041204120412 = 1;

    /* JADX INFO: renamed from: b0412ВВ04120412В, reason: contains not printable characters */
    public static int f1265b041204120412 = 93;

    /* JADX INFO: renamed from: bВ04120412В0412В, reason: contains not printable characters */
    private static final String f1266b041204120412;

    /* JADX INFO: renamed from: bВ0412В04120412В, reason: contains not printable characters */
    public static int f1267b041204120412 = 0;

    /* JADX INFO: renamed from: bВВ041204120412В, reason: contains not printable characters */
    public static int f1268b041204120412 = 2;

    /* JADX INFO: renamed from: bВВВ04120412В, reason: contains not printable characters */
    private Location f1269b04120412 = null;

    static {
        String strM6355b041D041D041D = kkmkkk.m6355b041D041D041D(gddggg.class);
        int i = f1265b041204120412;
        if ((i * (f1264b0412041204120412 + i)) % f1268b041204120412 != 0) {
            f1265b041204120412 = 15;
            f1267b041204120412 = m6155b044B044B044B();
        }
        f1266b041204120412 = strM6355b041D041D041D;
    }

    /* JADX INFO: renamed from: b044B044Bы044Bы044Bы, reason: contains not printable characters */
    public static int m6151b044B044B044B044B() {
        return 1;
    }

    /* JADX INFO: renamed from: b044Bы044B044Bы044Bы, reason: contains not printable characters */
    private boolean m6152b044B044B044B044B(Location location, Location location2) {
        boolean z;
        if (location2 == null) {
            return true;
        }
        long time = location.getTime() - location2.getTime();
        int i = f1265b041204120412;
        if ((i * (m6151b044B044B044B044B() + i)) % f1268b041204120412 != 0) {
            f1265b041204120412 = 4;
            f1267b041204120412 = 10;
        }
        boolean z2 = time > PayloadController.PAYLOAD_REQUEUE_PERIOD_MS;
        if (time < -120000) {
            if (((m6155b044B044B044B() + f1264b0412041204120412) * m6155b044B044B044B()) % f1268b041204120412 != f1267b041204120412) {
                f1265b041204120412 = 23;
                f1267b041204120412 = 88;
            }
            z = true;
        } else {
            z = false;
        }
        boolean z3 = time > 0;
        if (z2) {
            return true;
        }
        if (z) {
            return false;
        }
        int accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        boolean z4 = accuracy > 0;
        boolean z5 = accuracy < 0;
        boolean z6 = accuracy > 200;
        boolean zM6154b044B044B044B044B = m6154b044B044B044B044B(location.getProvider(), location2.getProvider());
        if (z5) {
            return true;
        }
        if (!z3 || z4) {
            return z3 && !z6 && zM6154b044B044B044B044B;
        }
        return true;
    }

    /* JADX INFO: renamed from: b044Bыы044Bы044Bы, reason: contains not printable characters */
    public static int m6153b044B044B044B() {
        return 2;
    }

    /* JADX INFO: renamed from: bы044B044B044Bы044Bы, reason: contains not printable characters */
    private boolean m6154b044B044B044B044B(String str, String str2) {
        if (str != null) {
            return str.equals(str2);
        }
        int i = f1265b041204120412;
        if ((i * (m6151b044B044B044B044B() + i)) % f1268b041204120412 != 0) {
            f1265b041204120412 = 38;
            f1267b041204120412 = 74;
        }
        if (str2 != null) {
            return false;
        }
        if (((f1265b041204120412 + m6151b044B044B044B044B()) * f1265b041204120412) % f1268b041204120412 != f1267b041204120412) {
            f1265b041204120412 = m6155b044B044B044B();
            f1267b041204120412 = m6155b044B044B044B();
        }
        return true;
    }

    /* JADX INFO: renamed from: bы044Bы044Bы044Bы, reason: contains not printable characters */
    public static int m6155b044B044B044B() {
        return 13;
    }

    /* JADX INFO: renamed from: bыы044B044Bы044Bы, reason: contains not printable characters */
    public Location m6156b044B044B044B() {
        int i = 3;
        while (true) {
            try {
                i /= 0;
            } catch (Exception unused) {
                f1265b041204120412 = m6155b044B044B044B();
                if (this.f1269b04120412 != null) {
                    return new Location(this.f1269b04120412);
                }
                return null;
            }
        }
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) throws Exception {
        int i = f1265b041204120412;
        if (((f1264b0412041204120412 + i) * i) % f1268b041204120412 != f1267b041204120412) {
            f1265b041204120412 = m6155b044B044B044B();
            f1267b041204120412 = m6155b044B044B044B();
        }
        Class cls = Character.TYPE;
        try {
            if (location == null) {
                try {
                    kkmkkk.i(f1266b041204120412, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("Vֿ&+,=ׅׄ׆-23D\u05cb", Typography.registered, (char) 195, (char) 3), String.class, cls, cls).invoke(null, "#%\u0018\u0015'\u001b \u001eN\u0017 K\u0019\u001f\u0015\u0014RE\u0015\u0013\u0016\u0015\n\u0002\u000b\u0017<\f\r\t\u000f\u0001zzx3t\u000b0p.z{nu)tvifxlqo oplrd^^j", (char) 200, (char) 2));
                    return;
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            }
            String str = f1266b041204120412;
            StringBuilder sb = new StringBuilder();
            if (((m6155b044B044B044B() + f1264b0412041204120412) * m6155b044B044B044B()) % f1268b041204120412 != f1267b041204120412) {
                f1265b041204120412 = 84;
                f1267b041204120412 = 32;
            }
            try {
                sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0019΄\u0383cfet;ͽ]`_n\u0378", (char) 200, (char) 2), String.class, cls, cls, cls).invoke(null, "ccBf[ZndkkAgaoihh-/'B)", Character.valueOf(Typography.registered), (char) 195, (char) 3));
                sb.append(location.getProvider());
                try {
                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Wӂ',->ӇӈӉ.34Eӎ", 't', (char) 0), String.class, cls, cls).invoke(null, "\u0011", 'T', (char) 5));
                    sb.append(location.getLatitude());
                    try {
                        sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("9Τ\u0005\b\u0007\u0016ΟΞΝ}\u0001\u007f\u000fΘ", 'T', (char) 5), String.class, cls, cls).invoke(null, "\u0018", (char) 237, (char) 1));
                        sb.append(location.getLongitude());
                        try {
                            sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("@ب\u0010\u0015\u0016'حخد\u0017\u001c\u001d.ش", (char) 237, (char) 1), String.class, cls, cls).invoke(null, "/", 't', (char) 0));
                            sb.append(location.getAccuracy());
                            kkmkkk.i(str, sb.toString());
                            if (m6152b044B044B044B044B(location, this.f1269b04120412)) {
                                this.f1269b04120412 = location;
                            }
                        } catch (InvocationTargetException e2) {
                            throw e2.getCause();
                        }
                    } catch (InvocationTargetException e3) {
                        throw e3.getCause();
                    }
                } catch (InvocationTargetException e4) {
                    throw e4.getCause();
                }
            } catch (InvocationTargetException e5) {
                throw e5.getCause();
            }
        } catch (Exception e6) {
            throw e6;
        }
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) throws Throwable {
        String str2 = f1266b041204120412;
        StringBuilder sb = new StringBuilder();
        String strM6267b043704370437 = wjjjjj.m6267b043704370437("\u000e˺˹X[Zi˴˳RUTcˮ", (char) 149, Typography.half, (char) 2);
        Class cls = Character.TYPE;
        try {
            sb.append((String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls, cls).invoke(null, "\u001b\u0019y\u001b\u0017\u001d\u000f\t\t\u0015e\n\u0013\u007f\u007f\t\u0001~S8", (char) 149, Character.valueOf(Typography.half), (char) 2));
            sb.append(str);
            kkmkkk.i(str2, sb.toString());
            int iM6155b044B044B044B = m6155b044B044B044B();
            int i = f1264b0412041204120412;
            int i2 = iM6155b044B044B044B * (iM6155b044B044B044B + i);
            int i3 = f1268b041204120412;
            if (i2 % i3 != 0) {
                int i4 = f1265b041204120412;
                if (((i + i4) * i4) % i3 != f1267b041204120412) {
                    f1265b041204120412 = m6155b044B044B044B();
                    f1267b041204120412 = 36;
                }
                f1265b041204120412 = m6155b044B044B044B();
                f1267b041204120412 = m6155b044B044B044B();
            }
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) throws Exception {
        String str2 = f1266b041204120412;
        StringBuilder sb = new StringBuilder();
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("-Θx{z\nΓΒΑqts\u0003Ό", Typography.less, (char) 3);
        Class cls = Character.TYPE;
        try {
            String str3 = (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, ":8\u0019:6<.((4\u0006.  )!\u001fsX", Character.valueOf(Typography.less), (char) 3);
            int iM6155b044B044B044B = m6155b044B044B044B();
            if ((iM6155b044B044B044B * (f1264b0412041204120412 + iM6155b044B044B044B)) % f1268b041204120412 != 0) {
                f1265b041204120412 = m6155b044B044B044B();
                f1267b041204120412 = m6155b044B044B044B();
            }
            sb.append(str3);
            sb.append(str);
            kkmkkk.i(str2, sb.toString());
        } catch (InvocationTargetException e) {
            throw e.getCause();
        } catch (Exception e2) {
            throw e2;
        }
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i, Bundle bundle) throws Throwable {
        Object objInvoke;
        String str2;
        String str3 = f1266b041204120412;
        StringBuilder sb = new StringBuilder();
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("\u0019҄hmn\u007f҉Ҋҋotu\u0007Ґ", '6', (char) 0);
        Class cls = Character.TYPE;
        try {
            sb.append((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "&&\f.\u001c021\u0002(\"0*))\u007ff", '6', (char) 0));
            sb.append(str);
            try {
                sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437(".Ԙ}\u0003\u0004\u0015ԝԞԟ\u0005\n\u000b\u001cԤ", (char) 202, (char) 0), String.class, cls, cls).invoke(null, "k@B0DFE\rs", (char) 202, (char) 0));
                if (i == 2) {
                    try {
                        objInvoke = gdddgd.class.getMethod(wjjjjj.m6267b043704370437("4Р\u0004\t\n\u001bХЦЧ\u000b\u0010\u0011\"Ь", (char) 146, (char) 192, (char) 0), String.class, cls, cls).invoke(null, "\u007f\u0016\u0002\u000b\u000f\u0005\u0007\u0012\fG", (char) 142, (char) 1);
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                } else {
                    if (i != 1) {
                        int i2 = f1265b041204120412;
                        if (((f1264b0412041204120412 + i2) * i2) % f1268b041204120412 != f1267b041204120412) {
                            f1265b041204120412 = m6155b044B044B044B();
                            f1267b041204120412 = m6155b044B044B044B();
                        }
                        if (i == 0) {
                            try {
                                str2 = (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("bӋ.10?ӆӅӄ'*)8ҿ", 'w', (char) 246, (char) 1), String.class, cls, cls).invoke(null, "9``\r]U\u0010DWej^Y\\", (char) 232, (char) 0);
                                int i3 = f1265b041204120412;
                                if (((f1264b0412041204120412 + i3) * i3) % f1268b041204120412 != f1267b041204120412) {
                                    f1265b041204120412 = 73;
                                    f1267b041204120412 = m6155b044B044B044B();
                                }
                            } catch (InvocationTargetException e2) {
                                throw e2.getCause();
                            }
                        } else {
                            try {
                                objInvoke = gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0001ժիQVWhհձW\\]nն", (char) 142, (char) 1), String.class, cls, cls, cls).invoke(null, "GA?CENF", (char) 146, (char) 192, (char) 0);
                            } catch (InvocationTargetException e3) {
                                throw e3.getCause();
                            }
                        }
                        sb.append(str2);
                        kkmkkk.i(str3, sb.toString());
                    }
                    try {
                        objInvoke = gdddgd.class.getMethod(wjjjjj.m6266b043704370437("LԶԷ\u001d\"#4ԼԽ#():Ղ", (char) 232, (char) 0), String.class, cls, cls, cls).invoke(null, "tdkmkm[kaco\u0015iaSgQXZNNWO", 'w', (char) 246, (char) 1);
                    } catch (InvocationTargetException e4) {
                        throw e4.getCause();
                    }
                }
                str2 = (String) objInvoke;
                sb.append(str2);
                kkmkkk.i(str3, sb.toString());
            } catch (InvocationTargetException e5) {
                throw e5.getCause();
            }
        } catch (InvocationTargetException e6) {
            throw e6.getCause();
        }
    }
}
