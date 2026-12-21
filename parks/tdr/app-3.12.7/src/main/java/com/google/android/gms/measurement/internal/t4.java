package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzcf;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class t4 extends AbstractC3186p2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String[] f30319g = {"firebase_", "google_", "ga_"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String[] f30320h = {"_err"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SecureRandom f30321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicLong f30322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f30323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f30324f;

    t4(W1 w10) {
        super(w10);
        this.f30324f = null;
        this.f30322d = new AtomicLong(0L);
    }

    static boolean W(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    static boolean X(String str) {
        C2608m.f(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    static boolean Y(Context context) {
        ActivityInfo receiverInfo;
        C2608m.l(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) == null || !receiverInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    static boolean Z(Context context, boolean z10) {
        C2608m.l(context);
        return i0(context, "com.google.android.gms.measurement.AppMeasurementJobService");
    }

    public static boolean a0(String str) {
        return !f30320h[0].equals(str);
    }

    static final boolean d0(Bundle bundle, int i10) {
        if (bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i10);
        return true;
    }

    @VisibleForTesting
    static final boolean e0(String str) {
        C2608m.l(str);
        return str.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$");
    }

    private final int f0(String str) {
        if ("_ldl".equals(str)) {
            this.f30193a.z();
            return 2048;
        }
        if ("_id".equals(str)) {
            this.f30193a.z();
            return 256;
        }
        if ("_lgclid".equals(str)) {
            this.f30193a.z();
            return 100;
        }
        this.f30193a.z();
        return 36;
    }

    private final Object g0(int i10, Object obj, boolean z10, boolean z11) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return r(obj.toString(), i10, z10);
        }
        if (!z11 || (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[]))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle bundleU0 = u0((Bundle) parcelable);
                if (!bundleU0.isEmpty()) {
                    arrayList.add(bundleU0);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    private static boolean h0(String str, String[] strArr) {
        C2608m.l(strArr);
        for (String str2 : strArr) {
            if (S4.A.a(str, str2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean i0(Context context, String str) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, str), 0)) == null || !serviceInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    @VisibleForTesting
    static long q0(byte[] bArr) {
        C2608m.l(bArr);
        int length = bArr.length;
        int i10 = 0;
        C2608m.p(length > 0);
        long j10 = 0;
        for (int i11 = length - 1; i11 >= 0 && i11 >= bArr.length - 8; i11--) {
            j10 += (((long) bArr[i11]) & 255) << i10;
            i10 += 8;
        }
        return j10;
    }

    static MessageDigest t() {
        for (int i10 = 0; i10 < 2; i10++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                if (messageDigest != null) {
                    return messageDigest;
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    public static ArrayList v(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C3120d c3120d = (C3120d) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("app_id", c3120d.f29892a);
            bundle.putString("origin", c3120d.f29893b);
            bundle.putLong("creation_timestamp", c3120d.f29895d);
            bundle.putString("name", c3120d.f29894c.f30213b);
            S4.n.b(bundle, C2608m.l(c3120d.f29894c.zza()));
            bundle.putBoolean("active", c3120d.f29896e);
            String str = c3120d.f29897f;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            C3212v c3212v = c3120d.f29898g;
            if (c3212v != null) {
                bundle.putString("timed_out_event_name", c3212v.f30335a);
                C3202t c3202t = c3212v.f30336b;
                if (c3202t != null) {
                    bundle.putBundle("timed_out_event_params", c3202t.Y());
                }
            }
            bundle.putLong("trigger_timeout", c3120d.f29899h);
            C3212v c3212v2 = c3120d.f29900i;
            if (c3212v2 != null) {
                bundle.putString("triggered_event_name", c3212v2.f30335a);
                C3202t c3202t2 = c3212v2.f30336b;
                if (c3202t2 != null) {
                    bundle.putBundle("triggered_event_params", c3202t2.Y());
                }
            }
            bundle.putLong("triggered_timestamp", c3120d.f29894c.f30214c);
            bundle.putLong("time_to_live", c3120d.f29901j);
            C3212v c3212v3 = c3120d.f29902k;
            if (c3212v3 != null) {
                bundle.putString("expired_event_name", c3212v3.f30335a);
                C3202t c3202t3 = c3212v3.f30336b;
                if (c3202t3 != null) {
                    bundle.putBundle("expired_event_params", c3202t3.Y());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static void y(Z2 z10, Bundle bundle, boolean z11) {
        if (bundle != null && z10 != null) {
            if (!bundle.containsKey("_sc") || z11) {
                String str = z10.f29844a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = z10.f29845b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", z10.f29846c);
                return;
            }
            z11 = false;
        }
        if (bundle != null && z10 == null && z11) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    final void A(C3204t1 c3204t1, int i10) {
        int i11 = 0;
        for (String str : new TreeSet(c3204t1.f30306d.keySet())) {
            if (X(str) && (i11 = i11 + 1) > i10) {
                this.f30193a.b().s().c("Event can't contain more than " + i10 + " params", this.f30193a.D().d(c3204t1.f30303a), this.f30193a.D().b(c3204t1.f30306d));
                d0(c3204t1.f30306d, 5);
                c3204t1.f30306d.remove(str);
            }
        }
    }

    final void B(s4 s4Var, String str, int i10, String str2, String str3, int i11) {
        Bundle bundle = new Bundle();
        d0(bundle, i10);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i10 == 6 || i10 == 7 || i10 == 2) {
            bundle.putLong("_el", i11);
        }
        s4Var.a(str, "_err", bundle);
    }

    final void C(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
        } else if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
        } else if (str != null) {
            this.f30193a.b().x().c("Not putting event parameter. Invalid value type. name, type", this.f30193a.D().e(str), obj != null ? obj.getClass().getSimpleName() : null);
        }
    }

    public final void D(zzcf zzcfVar, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z10);
        try {
            zzcfVar.J(bundle);
        } catch (RemoteException e10) {
            this.f30193a.b().w().b("Error returning boolean value to wrapper", e10);
        }
    }

    public final void E(zzcf zzcfVar, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            zzcfVar.J(bundle);
        } catch (RemoteException e10) {
            this.f30193a.b().w().b("Error returning bundle list to wrapper", e10);
        }
    }

    public final void F(zzcf zzcfVar, Bundle bundle) {
        try {
            zzcfVar.J(bundle);
        } catch (RemoteException e10) {
            this.f30193a.b().w().b("Error returning bundle value to wrapper", e10);
        }
    }

    public final void G(zzcf zzcfVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            zzcfVar.J(bundle);
        } catch (RemoteException e10) {
            this.f30193a.b().w().b("Error returning byte array to wrapper", e10);
        }
    }

    public final void H(zzcf zzcfVar, int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i10);
        try {
            zzcfVar.J(bundle);
        } catch (RemoteException e10) {
            this.f30193a.b().w().b("Error returning int value to wrapper", e10);
        }
    }

    public final void I(zzcf zzcfVar, long j10) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j10);
        try {
            zzcfVar.J(bundle);
        } catch (RemoteException e10) {
            this.f30193a.b().w().b("Error returning long value to wrapper", e10);
        }
    }

    public final void J(zzcf zzcfVar, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            zzcfVar.J(bundle);
        } catch (RemoteException e10) {
            this.f30193a.b().w().b("Error returning string value to wrapper", e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a2  */
    final void K(String str, String str2, String str3, Bundle bundle, List list, boolean z10) {
        int i10;
        int iO;
        if (bundle == null) {
            return;
        }
        this.f30193a.z();
        int i11 = 0;
        for (String str4 : new TreeSet(bundle.keySet())) {
            if (list == 0 || !list.contains(str4)) {
                int iM0 = !z10 ? m0(str4) : 0;
                if (iM0 == 0) {
                    iM0 = l0(str4);
                }
                i10 = iM0;
            } else {
                i10 = 0;
            }
            if (i10 != 0) {
                x(bundle, i10, str4, str4, i10 == 3 ? str4 : null);
                bundle.remove(str4);
            } else {
                Bundle bundle2 = bundle;
                if (U(bundle2.get(str4))) {
                    this.f30193a.b().x().d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str2, str3, str4);
                    iO = 22;
                } else {
                    iO = O(str, str2, str4, bundle2.get(str4), bundle2, list, z10, false);
                }
                if (iO != 0) {
                    bundle2 = bundle2;
                    if ("_ev".equals(str4)) {
                        bundle2 = bundle2;
                        if (!X(str4) && !h0(str4, S4.p.f11123d) && (i11 = i11 + 1) > 0) {
                            this.f30193a.b().s().c("Item cannot contain custom parameters", this.f30193a.D().d(str2), this.f30193a.D().b(bundle2));
                            d0(bundle2, 23);
                            bundle2.remove(str4);
                        }
                    } else {
                        x(bundle2, iO, str4, str4, bundle2.get(str4));
                        bundle2.remove(str4);
                    }
                } else {
                    bundle2 = bundle2;
                    if (!X(str4)) {
                    }
                }
            }
        }
    }

    final boolean L(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (e0(str)) {
                return true;
            }
            if (this.f30193a.q()) {
                this.f30193a.b().s().b("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", C3199s1.z(str));
            }
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            if (this.f30193a.q()) {
                this.f30193a.b().s().a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            }
            return false;
        }
        if (e0(str2)) {
            return true;
        }
        this.f30193a.b().s().b("Invalid admob_app_id. Analytics disabled.", C3199s1.z(str2));
        return false;
    }

    final boolean M(String str, int i10, String str2) {
        if (str2 == null) {
            this.f30193a.b().s().b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i10) {
            return true;
        }
        this.f30193a.b().s().d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i10), str2);
        return false;
    }

    final boolean N(String str, String[] strArr, String[] strArr2, String str2) {
        if (str2 == null) {
            this.f30193a.b().s().b("Name is required and can't be null. Type", str);
            return false;
        }
        C2608m.l(str2);
        String[] strArr3 = f30319g;
        for (int i10 = 0; i10 < 3; i10++) {
            if (str2.startsWith(strArr3[i10])) {
                this.f30193a.b().s().c("Name starts with reserved prefix. Type, name", str, str2);
                return false;
            }
        }
        if (strArr == null || !h0(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && h0(str2, strArr2)) {
            return true;
        }
        this.f30193a.b().s().c("Name is reserved. Type, name", str, str2);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a3  */
    final int O(String str, String str2, String str3, Object obj, Bundle bundle, List list, boolean z10, boolean z11) {
        int i10;
        int i11;
        int size;
        h();
        if (!U(obj)) {
            i10 = 0;
        } else {
            if (!z11) {
                return 21;
            }
            if (!h0(str3, S4.p.f11122c)) {
                return 20;
            }
            G3 g3L = this.f30193a.L();
            g3L.h();
            g3L.i();
            if (g3L.B() && g3L.f30193a.N().o0() < 200900) {
                return 25;
            }
            this.f30193a.z();
            boolean z12 = obj instanceof Parcelable[];
            if (z12) {
                size = ((Parcelable[]) obj).length;
            } else if (obj instanceof ArrayList) {
                size = ((ArrayList) obj).size();
            } else {
                i10 = 0;
            }
            if (size > 200) {
                this.f30193a.b().x().d("Parameter array is too long; discarded. Value kind, name, array length", "param", str3, Integer.valueOf(size));
                this.f30193a.z();
                i10 = 17;
                if (z12) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    if (parcelableArr.length > 200) {
                        bundle.putParcelableArray(str3, (Parcelable[]) Arrays.copyOf(parcelableArr, 200));
                    }
                } else if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() > 200) {
                        bundle.putParcelableArrayList(str3, new ArrayList<>(arrayList.subList(0, 200)));
                    }
                }
            } else {
                i10 = 0;
            }
        }
        if (W(str2) || W(str3)) {
            this.f30193a.z();
            i11 = 256;
        } else {
            this.f30193a.z();
            i11 = 100;
        }
        if (!P("param", str3, i11, obj)) {
            if (!z11) {
                return 4;
            }
            if (obj instanceof Bundle) {
                K(str, str2, str3, (Bundle) obj, list, z10);
                return i10;
            }
            if (obj instanceof Parcelable[]) {
                for (Parcelable parcelable : (Parcelable[]) obj) {
                    if (!(parcelable instanceof Bundle)) {
                        this.f30193a.b().x().c("All Parcelable[] elements must be of type Bundle. Value type, name", parcelable.getClass(), str3);
                        return 4;
                    }
                    K(str, str2, str3, (Bundle) parcelable, list, z10);
                }
            } else {
                if (!(obj instanceof ArrayList)) {
                    return 4;
                }
                ArrayList arrayList2 = (ArrayList) obj;
                int size2 = arrayList2.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    Object obj2 = arrayList2.get(i12);
                    if (!(obj2 instanceof Bundle)) {
                        this.f30193a.b().x().c("All ArrayList elements must be of type Bundle. Value type, name", obj2 != null ? obj2.getClass() : "null", str3);
                        return 4;
                    }
                    K(str, str2, str3, (Bundle) obj2, list, z10);
                }
            }
        }
        return i10;
    }

    final boolean P(String str, String str2, int i10, Object obj) {
        if (obj != null && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Boolean) && !(obj instanceof Double)) {
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                return false;
            }
            String string = obj.toString();
            if (string.codePointCount(0, string.length()) > i10) {
                this.f30193a.b().x().d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(string.length()));
                return false;
            }
        }
        return true;
    }

    final boolean Q(String str, String str2) {
        if (str2 == null) {
            this.f30193a.b().s().b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            this.f30193a.b().s().b("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            if (iCodePointAt != 95) {
                this.f30193a.b().s().c("Name must start with a letter or _ (underscore). Type, name", str, str2);
                return false;
            }
            iCodePointAt = 95;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                this.f30193a.b().s().c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    final boolean R(String str, String str2) {
        if (str2 == null) {
            this.f30193a.b().s().b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            this.f30193a.b().s().b("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            this.f30193a.b().s().c("Name must start with a letter. Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                this.f30193a.b().s().c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    final boolean S(String str) {
        h();
        if (C4.c.a(this.f30193a.f()).a(str) == 0) {
            return true;
        }
        this.f30193a.b().q().b("Permission not granted", str);
        return false;
    }

    final boolean T(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String strU = this.f30193a.z().u();
        this.f30193a.d();
        return strU.equals(str);
    }

    final boolean U(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    @VisibleForTesting
    final boolean V(Context context, String str) {
        Signature[] signatureArr;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfoE = C4.c.a(context).e(str, 64);
            if (packageInfoE == null || (signatureArr = packageInfoE.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e10) {
            this.f30193a.b().r().b("Package name not found", e10);
            return true;
        } catch (CertificateException e11) {
            this.f30193a.b().r().b("Error obtaining certificate", e11);
            return true;
        }
    }

    final boolean b0(String str, String str2, String str3, String str4) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        boolean zIsEmpty2 = TextUtils.isEmpty(str2);
        if (!zIsEmpty && !zIsEmpty2) {
            C2608m.l(str);
            return !str.equals(str2);
        }
        if (zIsEmpty && zIsEmpty2) {
            if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                return !TextUtils.isEmpty(str4);
            }
            return !str3.equals(str4);
        }
        if (zIsEmpty) {
            return TextUtils.isEmpty(str3) || !str3.equals(str4);
        }
        if (TextUtils.isEmpty(str4)) {
            return false;
        }
        return TextUtils.isEmpty(str3) || !str3.equals(str4);
    }

    final byte[] c0(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3186p2
    protected final void i() {
        h();
        SecureRandom secureRandom = new SecureRandom();
        long jNextLong = secureRandom.nextLong();
        if (jNextLong == 0) {
            jNextLong = secureRandom.nextLong();
            if (jNextLong == 0) {
                this.f30193a.b().w().a("Utils falling back to Random for random id");
            }
        }
        this.f30322d.set(jNextLong);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3186p2
    protected final boolean j() {
        return true;
    }

    final int j0(String str, Object obj) {
        return "_ldl".equals(str) ? P("user property referrer", str, f0(str), obj) : P("user property", str, f0(str), obj) ? 0 : 7;
    }

    final int k0(String str) {
        if (!Q("event", str)) {
            return 2;
        }
        if (!N("event", S4.o.f11116a, S4.o.f11117b, str)) {
            return 13;
        }
        this.f30193a.z();
        return !M("event", 40, str) ? 2 : 0;
    }

    final int l0(String str) {
        if (!Q("event param", str)) {
            return 3;
        }
        if (!N("event param", null, null, str)) {
            return 14;
        }
        this.f30193a.z();
        return !M("event param", 40, str) ? 3 : 0;
    }

    final int m0(String str) {
        if (!R("event param", str)) {
            return 3;
        }
        if (!N("event param", null, null, str)) {
            return 14;
        }
        this.f30193a.z();
        return !M("event param", 40, str) ? 3 : 0;
    }

    final int n0(String str) {
        if (!Q("user property", str)) {
            return 6;
        }
        if (!N("user property", S4.q.f11124a, null, str)) {
            return 15;
        }
        this.f30193a.z();
        return !M("user property", 24, str) ? 6 : 0;
    }

    final Object o(String str, Object obj) {
        int i10 = 256;
        if ("_ev".equals(str)) {
            this.f30193a.z();
            return g0(256, obj, true, true);
        }
        if (W(str)) {
            this.f30193a.z();
        } else {
            this.f30193a.z();
            i10 = 100;
        }
        return g0(i10, obj, false, true);
    }

    @EnsuresNonNull({"this.apkVersion"})
    public final int o0() {
        if (this.f30324f == null) {
            this.f30324f = Integer.valueOf(com.google.android.gms.common.e.f().a(this.f30193a.f()) / 1000);
        }
        return this.f30324f.intValue();
    }

    final Object p(String str, Object obj) {
        return "_ldl".equals(str) ? g0(f0(str), obj, true, false) : g0(f0(str), obj, false, false);
    }

    public final int p0(int i10) {
        return com.google.android.gms.common.e.f().h(this.f30193a.f(), 12451000);
    }

    final String q() {
        byte[] bArr = new byte[16];
        u().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    public final String r(String str, int i10, boolean z10) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i10) {
            return str;
        }
        if (z10) {
            return String.valueOf(str.substring(0, str.offsetByCodePoints(0, i10))).concat("...");
        }
        return null;
    }

    public final long r0() {
        long andIncrement;
        long j10;
        if (this.f30322d.get() != 0) {
            synchronized (this.f30322d) {
                this.f30322d.compareAndSet(-1L, 1L);
                andIncrement = this.f30322d.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (this.f30322d) {
            long jNextLong = new Random(System.nanoTime() ^ this.f30193a.c().a()).nextLong();
            int i10 = this.f30323e + 1;
            this.f30323e = i10;
            j10 = jNextLong + ((long) i10);
        }
        return j10;
    }

    public final URL s(long j10, String str, String str2, long j11) {
        try {
            C2608m.f(str2);
            C2608m.f(str);
            String strConcat = String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", String.format("v%s.%s", 68000L, Integer.valueOf(o0())), str2, str, Long.valueOf(j11));
            if (str.equals(this.f30193a.z().v())) {
                strConcat = strConcat.concat("&ddl_test=1");
            }
            return new URL(strConcat);
        } catch (IllegalArgumentException | MalformedURLException e10) {
            this.f30193a.b().r().b("Failed to create BOW URL for Deferred Deep Link. exception", e10.getMessage());
            return null;
        }
    }

    public final long s0(long j10, long j11) {
        return (j10 + (j11 * 60000)) / 86400000;
    }

    final Bundle t0(Uri uri, boolean z10, boolean z11) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        if (uri != null) {
            try {
                if (uri.isHierarchical()) {
                    queryParameter2 = uri.getQueryParameter("utm_campaign");
                    queryParameter3 = uri.getQueryParameter("utm_source");
                    queryParameter4 = uri.getQueryParameter("utm_medium");
                    queryParameter5 = uri.getQueryParameter("gclid");
                    if (z10) {
                        queryParameter6 = uri.getQueryParameter("utm_id");
                        queryParameter7 = uri.getQueryParameter("dclid");
                    } else {
                        queryParameter6 = null;
                        queryParameter7 = null;
                    }
                    queryParameter = z11 ? uri.getQueryParameter("srsltid") : null;
                } else {
                    queryParameter = null;
                    queryParameter2 = null;
                    queryParameter3 = null;
                    queryParameter4 = null;
                    queryParameter5 = null;
                    queryParameter6 = null;
                    queryParameter7 = null;
                }
                if (TextUtils.isEmpty(queryParameter2) && TextUtils.isEmpty(queryParameter3) && TextUtils.isEmpty(queryParameter4) && TextUtils.isEmpty(queryParameter5) && ((!z10 || (TextUtils.isEmpty(queryParameter6) && TextUtils.isEmpty(queryParameter7))) && (!z11 || TextUtils.isEmpty(queryParameter)))) {
                    return null;
                }
                Bundle bundle = new Bundle();
                if (!TextUtils.isEmpty(queryParameter2)) {
                    bundle.putString("campaign", queryParameter2);
                }
                if (!TextUtils.isEmpty(queryParameter3)) {
                    bundle.putString("source", queryParameter3);
                }
                if (!TextUtils.isEmpty(queryParameter4)) {
                    bundle.putString("medium", queryParameter4);
                }
                if (!TextUtils.isEmpty(queryParameter5)) {
                    bundle.putString("gclid", queryParameter5);
                }
                String queryParameter8 = uri.getQueryParameter("utm_term");
                if (!TextUtils.isEmpty(queryParameter8)) {
                    bundle.putString("term", queryParameter8);
                }
                String queryParameter9 = uri.getQueryParameter("utm_content");
                if (!TextUtils.isEmpty(queryParameter9)) {
                    bundle.putString("content", queryParameter9);
                }
                String queryParameter10 = uri.getQueryParameter("aclid");
                if (!TextUtils.isEmpty(queryParameter10)) {
                    bundle.putString("aclid", queryParameter10);
                }
                String queryParameter11 = uri.getQueryParameter("cp1");
                if (!TextUtils.isEmpty(queryParameter11)) {
                    bundle.putString("cp1", queryParameter11);
                }
                String queryParameter12 = uri.getQueryParameter("anid");
                if (!TextUtils.isEmpty(queryParameter12)) {
                    bundle.putString("anid", queryParameter12);
                }
                if (z10) {
                    if (!TextUtils.isEmpty(queryParameter6)) {
                        bundle.putString("campaign_id", queryParameter6);
                    }
                    if (!TextUtils.isEmpty(queryParameter7)) {
                        bundle.putString("dclid", queryParameter7);
                    }
                    String queryParameter13 = uri.getQueryParameter("utm_source_platform");
                    if (!TextUtils.isEmpty(queryParameter13)) {
                        bundle.putString("source_platform", queryParameter13);
                    }
                    String queryParameter14 = uri.getQueryParameter("utm_creative_format");
                    if (!TextUtils.isEmpty(queryParameter14)) {
                        bundle.putString("creative_format", queryParameter14);
                    }
                    String queryParameter15 = uri.getQueryParameter("utm_marketing_tactic");
                    if (!TextUtils.isEmpty(queryParameter15)) {
                        bundle.putString("marketing_tactic", queryParameter15);
                    }
                }
                if (z11 && !TextUtils.isEmpty(queryParameter)) {
                    bundle.putString("srsltid", queryParameter);
                }
                return bundle;
            } catch (UnsupportedOperationException e10) {
                this.f30193a.b().w().b("Install referrer url isn't a hierarchical URI", e10);
            }
        }
        return null;
    }

    @EnsuresNonNull({"this.secureRandom"})
    final SecureRandom u() {
        h();
        if (this.f30321c == null) {
            this.f30321c = new SecureRandom();
        }
        return this.f30321c;
    }

    final Bundle u0(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object objO = o(str, bundle.get(str));
                if (objO == null) {
                    this.f30193a.b().x().b("Param value can't be null", this.f30193a.D().e(str));
                } else {
                    C(bundle2, str, objO);
                }
            }
        }
        return bundle2;
    }

    final Bundle v0(String str, String str2, Bundle bundle, List list, boolean z10) {
        int iM0;
        String str3 = str2;
        boolean zH0 = h0(str3, S4.o.f11119d);
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        int iM = this.f30193a.z().m();
        int i10 = 0;
        for (String str4 : new TreeSet(bundle.keySet())) {
            if (list == 0 || !list.contains(str4)) {
                iM0 = !z10 ? m0(str4) : 0;
                if (iM0 == 0) {
                    iM0 = l0(str4);
                }
            } else {
                iM0 = 0;
            }
            if (iM0 != 0) {
                x(bundle2, iM0, str4, str4, iM0 == 3 ? str4 : null);
                bundle2.remove(str4);
            } else {
                Bundle bundle3 = bundle2;
                String str5 = str3;
                int iO = O(str, str5, str4, bundle.get(str4), bundle3, list, z10, zH0);
                str3 = str5;
                bundle2 = bundle3;
                if (iO == 17) {
                    x(bundle2, 17, str4, str4, Boolean.FALSE);
                } else if (iO != 0 && !"_ev".equals(str4)) {
                    x(bundle2, iO, iO == 21 ? str3 : str4, str4, bundle.get(str4));
                    bundle2.remove(str4);
                }
                if (X(str4) && (i10 = i10 + 1) > iM) {
                    this.f30193a.b().s().c("Event can't contain more than " + iM + " params", this.f30193a.D().d(str3), this.f30193a.D().b(bundle));
                    d0(bundle2, 5);
                    bundle2.remove(str4);
                }
            }
        }
        return bundle2;
    }

    final void w(Bundle bundle, long j10) {
        long j11 = bundle.getLong("_et");
        if (j11 != 0) {
            this.f30193a.b().w().b("Params already contained engagement", Long.valueOf(j11));
        } else {
            j11 = 0;
        }
        bundle.putLong("_et", j10 + j11);
    }

    final C3212v w0(String str, String str2, Bundle bundle, String str3, long j10, boolean z10, boolean z11) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (k0(str2) != 0) {
            this.f30193a.b().r().b("Invalid conditional property event name", this.f30193a.D().f(str2));
            throw new IllegalArgumentException();
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str3);
        Bundle bundleV0 = v0(str, str2, bundle2, A4.e.a("_o"), true);
        if (z10) {
            bundleV0 = u0(bundleV0);
        }
        C2608m.l(bundleV0);
        return new C3212v(str2, new C3202t(bundleV0), str3, j10);
    }

    final void x(Bundle bundle, int i10, String str, String str2, Object obj) {
        if (d0(bundle, i10)) {
            this.f30193a.z();
            bundle.putString("_ev", r(str, 40, true));
            if (obj != null) {
                C2608m.l(bundle);
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", obj.toString().length());
                }
            }
        }
    }

    final void z(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                this.f30193a.N().C(bundle, str, bundle2.get(str));
            }
        }
    }
}
