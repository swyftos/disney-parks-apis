package p000;

import android.content.Context;
import android.os.Build;
import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.mobilekeys.api.DeviceEligibility;
import com.assaabloy.mobilekeys.api.DeviceEligibilityException;
import com.assaabloy.mobilekeys.api.ble.BleSupportHelper;
import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.assaabloy.mobilekeys.api.ble.RssiSensitivity;
import com.assaabloy.mobilekeys.api.hce.NfcSupportHelper;
import com.assaabloy.mobilekeys.api.internal.statistics.ThunderhoofStatistics;
import java.net.URI;
import java.net.URL;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖϖϖϖχχϖ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0602 implements DeviceEligibility {

    /* JADX INFO: renamed from: Ж04160416ЖЖЖ0416, reason: contains not printable characters */
    private static final String f2716041604160416 = C0441.m1559040F040F040F("\r\u001d\u001e\u001b\u0011\f\u000b\u001f\r\u0014\u0014U\u0016\u000f\u0006P\u001d01 \u0019\u001b&*-b)\u001c\u001f$^ znvzl5|ouznids/o\u000b~\u0007\u000b|E\r\u000ft\t~\n\u0004yt\u0006\u0019\u001e\u001c\u001f\u0013S]ZR", (char) (C0421.m1523046D046D046D046D() ^ (-2116079626)), (char) (C0420.m1522046D046D() ^ 831682816));

    /* JADX INFO: renamed from: Ж0416Ж0416ЖЖ0416, reason: contains not printable characters */
    private static final ThunderhoofStatistics f2717041604160416 = new ThunderhoofStatistics(Collections.emptyMap(), RssiSensitivity.NORMAL.name());

    /* JADX INFO: renamed from: ЖЖЖ0416ЖЖ0416, reason: contains not printable characters */
    private static final int f271804160416 = 1000;

    /* JADX INFO: renamed from: Ж041604160416ЖЖ0416, reason: contains not printable characters */
    private final boolean f27190416041604160416;

    /* JADX INFO: renamed from: ЖЖ04160416ЖЖ0416, reason: contains not printable characters */
    private final ThunderhoofStatistics f2720041604160416;

    /* JADX INFO: renamed from: ЖЖЖЖ0416Ж0416, reason: contains not printable characters */
    private final boolean f272104160416;

    private C0602(ThunderhoofStatistics thunderhoofStatistics, boolean z, boolean z2) {
        this.f2720041604160416 = thunderhoofStatistics;
        this.f27190416041604160416 = z;
        this.f272104160416 = z2;
    }

    /* JADX INFO: renamed from: х04450445х04450445х, reason: contains not printable characters */
    private static String m22910445044504450445() {
        return Build.MANUFACTURER + '/' + Build.MODEL + '/' + Build.VERSION.RELEASE + '/' + C0441.m1559040F040F040F("7.1082:;", (char) (C0419.m1520046D046D046D() ^ 402053541), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))) + '/';
    }

    /* JADX INFO: renamed from: х0445хх04450445х, reason: contains not printable characters */
    public static DeviceEligibility m2292044504450445(Context context) {
        return new C0602(f2717041604160416, BleSupportHelper.supportsBle(context), NfcSupportHelper.supportsNfc(context));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.DeviceEligibilityException */
    /* JADX INFO: renamed from: хх0445х04450445х, reason: contains not printable characters */
    public static DeviceEligibility m2293044504450445(Context context, InterfaceC0605 interfaceC0605, String str) throws DeviceEligibilityException {
        boolean zSupportsBle = BleSupportHelper.supportsBle(context);
        boolean zSupportsNfc = NfcSupportHelper.supportsNfc(context);
        try {
            URL url = new URL(str);
            C0578 c0578Mo2267040A040A040A = interfaceC0605.mo2267040A040A040A(new URI(url.getProtocol(), null, url.getHost(), url.getPort(), url.getPath() + m22910445044504450445(), null, null).toURL().toExternalForm(), C0441.m1557040F040F040F040F("Wv~\u000b *0S@V].\u000e\u0016\u0014m\u0019;CAYj|\u0010\u0012V$&H\\\u001enhkz\u000e\u001fvEGL`[e\u007f\u001e`0*-<O`8\u0007\u0018| \u001d7PUWw)=BTg7HTK", (char) (C0419.m1520046D046D046D() ^ 402053585), (char) (C0420.m1522046D046D() ^ 831683058), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))), null, InterfaceC0605.EnumC0606.f2727043F043F043F, null);
            if (c0578Mo2267040A040A040A.m2253046C()) {
                return new C0602(ThunderhoofStatistics.fromJson(c0578Mo2267040A040A040A.m2252046C()), zSupportsBle, zSupportsNfc);
            }
            throw new DeviceEligibilityException(GeneratedOutlineSupport.outline1(C0441.m1557040F040F040F040F("jN\u001fjk37TXQf2,w{\t\u0013l(jtw\nWX*/kG\u0011F\",r\u00020", (char) (C0419.m1520046D046D046D() ^ 402053631), (char) (C0419.m1520046D046D046D() ^ 402053523), (char) (C0418.m1516046D046D046D() ^ 1672317491))).append(c0578Mo2267040A040A040A.m2251046C046C()).append(C0441.m1557040F040F040F040F("$\u0019\\j`v8\u001f", (char) (C0419.m1520046D046D046D() ^ 402053576), (char) (C0421.m1523046D046D046D046D() ^ (-2116079810)), (char) (C0419.m1520046D046D046D() ^ 402053599))).append(c0578Mo2267040A040A040A.m2252046C()).toString());
        } catch (Exception e) {
            throw new DeviceEligibilityException(C0441.m1557040F040F040F040F("wwT\u001cT~\rW{E;(V\u0006+``\u0010_kv\u007fW\u0014\u001a\u0005", (char) (C0418.m1516046D046D046D() ^ 1672317445), (char) (C0421.m1523046D046D046D046D() ^ (-2116079860)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))), e);
        }
    }

    /* JADX INFO: renamed from: хххх04450445х, reason: contains not printable characters */
    public static DeviceEligibility m229404450445(Context context) throws DeviceEligibilityException {
        return m2293044504450445(context, new C0600(f271804160416, f271804160416, f271804160416), C0175.m9170457(context));
    }

    public boolean bleVerified() {
        return verifiedBleOpeningTypes().size() == OpeningType.values().length;
    }

    public boolean nfcVerified() {
        return this.f272104160416 && this.f2720041604160416.supportsNfc();
    }

    public RssiSensitivity recommendedRssiSensitivity() {
        return this.f2720041604160416.rssiCompensation();
    }

    public boolean supportsSeamless() {
        return verifiedBleOpeningTypes().contains(OpeningType.SEAMLESS);
    }

    public boolean supportsTap() {
        return nfcVerified() || verifiedBleOpeningTypes().contains(OpeningType.PROXIMITY);
    }

    public boolean supportsTwistAndGo() {
        return verifiedBleOpeningTypes().contains(OpeningType.MOTION);
    }

    public Set<OpeningType> verifiedBleOpeningTypes() {
        if (!this.f27190416041604160416) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet();
        for (OpeningType openingType : OpeningType.values()) {
            if (this.f2720041604160416.supportsOpeningType(openingType)) {
                hashSet.add(openingType);
            }
        }
        return hashSet;
    }
}
