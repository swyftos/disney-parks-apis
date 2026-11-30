package p000;

import com.assaabloy.mobilekeys.api.MobileKeysApiErrorCode;
import com.assaabloy.mobilekeys.api.MobileKeysException;
import com.assaabloy.seos.access.apdu.StatusWord;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όόϕόόϕό, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0504 extends MobileKeysException {

    /* JADX INFO: renamed from: щ04490449щ044904490449, reason: contains not printable characters */
    private final StatusWord f234104490449044904490449;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0504(String str, MobileKeysException mobileKeysException, StatusWord statusWord) {
        super(str, mobileKeysException.getErrorCode(), mobileKeysException, statusWord);
        Intrinsics.checkParameterIsNotNull(str, C0441.m1557040F040F040F040F("\\S`_LQN", (char) (C0420.m1522046D046D() ^ 831683013), (char) (C0421.m1523046D046D046D046D() ^ (-2116079636)), (char) (C0420.m1522046D046D() ^ 831682818)));
        Intrinsics.checkParameterIsNotNull(mobileKeysException, C0441.m1557040F040F040F040F("0./5\u0005$98+", (char) (C0418.m1516046D046D046D() ^ 1672317526), (char) (C0418.m1516046D046D046D() ^ 1672317550), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))));
        Intrinsics.checkParameterIsNotNull(statusWord, C0441.m1559040F040F040F("uuew{x_v|m", (char) (C0420.m1522046D046D() ^ 831682945), (char) (C0419.m1520046D046D046D() ^ 402053594)));
        this.f234104490449044904490449 = statusWord;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0504(String str, StatusWord statusWord) {
        this(str, (Throwable) null, statusWord);
        Intrinsics.checkParameterIsNotNull(str, C0441.m1557040F040F040F040F("\u0004|\f\r{\u0003\u0002", (char) (C0421.m1523046D046D046D046D() ^ (-2116079683)), (char) (C0420.m1522046D046D() ^ 831682946), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
        Intrinsics.checkParameterIsNotNull(statusWord, C0441.m1557040F040F040F040F("=?-ACB'@D7", (char) (C0418.m1516046D046D046D() ^ 1672317475), (char) (C0420.m1522046D046D() ^ 831682893), (char) (C0419.m1520046D046D046D() ^ 402053599)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0504(String str, Throwable th, StatusWord statusWord) {
        super(str, MobileKeysApiErrorCode.INTERNAL_ERROR, th, statusWord);
        Intrinsics.checkParameterIsNotNull(str, C0441.m1559040F040F040F("LCPO<A>", (char) (C0421.m1523046D046D046D046D() ^ (-2116079868)), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
        Intrinsics.checkParameterIsNotNull(statusWord, C0441.m1559040F040F040F("\u0005\u0007t\t\u000b\nn\b\f~", (char) (C0421.m1523046D046D046D046D() ^ (-2116079734)), (char) (C0418.m1516046D046D046D() ^ 1672317501)));
        this.f234104490449044904490449 = statusWord;
    }

    /* JADX INFO: renamed from: ѬѬѬ046C046C046C046C, reason: contains not printable characters */
    public final StatusWord m1920046C046C046C046C() {
        return this.f234104490449044904490449;
    }
}
