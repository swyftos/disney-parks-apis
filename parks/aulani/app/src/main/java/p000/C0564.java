package p000;

import android.net.Uri;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.network.NetworkParameters;
import com.assaabloy.mobilekeys.api.network.NetworkReaderController;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖχϖχχχχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0564 implements NetworkReaderController {

    /* JADX INFO: renamed from: щ0449щ0449щщщ, reason: contains not printable characters */
    private final NetworkParameters f261804490449;

    /* JADX INFO: renamed from: щщ04490449щщщ, reason: contains not printable characters */
    private final C0591 f261904490449;

    public C0564(NetworkParameters networkParameters, C0591 c0591) {
        Intrinsics.checkParameterIsNotNull(networkParameters, C0441.m1559040F040F040F("\u0016\u000e\u001e\"\u001b\u001f\u0019q\u001f\u001f\u0018\u001c\u001b*(\u0018,\"))", (char) (C0420.m1522046D046D() ^ 831682899), (char) (C0418.m1516046D046D046D() ^ 1672317490)));
        Intrinsics.checkParameterIsNotNull(c0591, C0441.m1559040F040F040F("TfR\\_.[YHLHGVXFT", (char) (C0420.m1522046D046D() ^ 831682926), (char) (C0420.m1522046D046D() ^ 831682817)));
        this.f261804490449 = networkParameters;
        this.f261904490449 = c0591;
    }

    public NetworkParameters networkConfiguration() {
        return this.f261804490449;
    }

    public void openNetworkReader(Uri uri) {
        Intrinsics.checkParameterIsNotNull(uri, C0441.m1559040F040F040F("'%\u001d", (char) (C0419.m1520046D046D046D() ^ 402053483), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
        C0112.m724042A042A042A(new C0595(this, uri));
    }

    public boolean openNetworkReaderSynchronous(Uri uri) {
        Intrinsics.checkParameterIsNotNull(uri, C0441.m1557040F040F040F040F("\u0007Yd", (char) (C0419.m1520046D046D046D() ^ 402053451), (char) (C0419.m1520046D046D046D() ^ 402053550), (char) (C0419.m1520046D046D046D() ^ 402053596)));
        MobileKeysApi mobileKeysApi = MobileKeysApi.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(mobileKeysApi, C0441.m1559040F040F040F("A\u0011s\\AosG\u0003zLW{H\u0014m:\u001fm\r%g\t\u0004\u001d}\u001e", (char) (C0421.m1523046D046D046D046D() ^ (-2116079837)), (char) (C0418.m1516046D046D046D() ^ 1672317500)));
        MobileKeys mobileKeys = mobileKeysApi.getMobileKeys();
        Intrinsics.checkExpressionValueIsNotNull(mobileKeys, C0441.m1557040F040F040F040F("=`T\\`ZA\\ql;ke+edtJpvxftjm139y|px|v]x\u000e\t", (char) (C0419.m1520046D046D046D() ^ 402053460), (char) (C0418.m1516046D046D046D() ^ 1672317460), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
        return C0216.m104804570457(mobileKeys, new C0576(uri.getHost() + uri.getPath() + ':' + uri.getPort(), this.f261904490449), new C0517(this.f261804490449, uri, 0, 4, null), EnumC0189.f673045A045A045A045A045A);
    }
}
