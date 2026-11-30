package p000;

import com.assaabloy.mobilekeys.common.tools.HexUtils;
import java.nio.ByteBuffer;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήήςήςής, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003\u001a\u0012\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0004\u001a\u0012\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00040\u0004*\u00020\u0001¨\u0006\u0006"}, d2 = {"toByteArray", "", "kotlin.jvm.PlatformType", "Ljava/util/UUID;", "", "toHexString", "common-utils"}, k = 2, mv = {1, 1, 16})
public final class C0079 {
    /* JADX INFO: renamed from: Ъ042A042A042AЪ042A042A, reason: contains not printable characters */
    public static final byte[] m608042A042A042A042A042A(UUID uuid) {
        Intrinsics.checkParameterIsNotNull(uuid, C0441.m1557040F040F040F040F("\u0001%X\u0019yH\u001a-16KOM@]\u007f}", (char) (C0419.m1520046D046D046D() ^ 402053376), (char) (C0419.m1520046D046D046D() ^ 402053452), (char) (C0419.m1520046D046D046D() ^ 402053592)));
        return ByteBuffer.wrap(new byte[16]).putLong(uuid.getMostSignificantBits()).putLong(uuid.getLeastSignificantBits()).array();
    }

    /* JADX INFO: renamed from: ЪЪ042A042AЪ042A042A, reason: contains not printable characters */
    public static final byte[] m609042A042A042A042A(String str) {
        Intrinsics.checkParameterIsNotNull(str, C0441.m1559040F040F040F("I\u001b\u0010\u0012\u0015F\u0018\u0014o($\u0016j\u001d\u001e\u000e/", (char) (C0420.m1522046D046D() ^ 831682980), (char) (C0420.m1522046D046D() ^ 831682817)));
        return HexUtils.toBytes(str);
    }

    /* JADX INFO: renamed from: ЪЪЪЪ042A042A042A, reason: contains not printable characters */
    public static final String m610042A042A042A(byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(bArr, C0441.m1559040F040F040F("M\u001d\u0010\u0010\u0019H\u0018\u0012i\u0006\u0018q\u0012\u000f\u0005\t\u0001", (char) (C0418.m1516046D046D046D() ^ 1672317665), (char) (C0420.m1522046D046D() ^ 831682823)));
        return HexUtils.toHex(bArr);
    }
}
