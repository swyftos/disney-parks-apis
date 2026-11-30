package p000;

import com.assaabloy.mobilekeys.api.ReaderConnectionInfoType;
import com.assaabloy.mobilekeys.api.network.NetworkConnectionEvent;
import com.assaabloy.seos.access.apdu.StatusWord;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖϖχχχχχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0576 implements InterfaceC0181 {

    /* JADX INFO: renamed from: щ044904490449щщщ, reason: contains not printable characters */
    private final Logger f2662044904490449;

    /* JADX INFO: renamed from: щ0449щщ0449щщ, reason: contains not printable characters */
    private final C0591 f266304490449;

    /* JADX INFO: renamed from: щщщщ0449щщ, reason: contains not printable characters */
    private final String f26640449;

    public C0576(String str, C0591 c0591) {
        Intrinsics.checkParameterIsNotNull(str, C0441.m1559040F040F040F("jddlqeac^j", (char) (C0421.m1523046D046D046D046D() ^ (-2116079857)), (char) (C0420.m1522046D046D() ^ 831682820)));
        Intrinsics.checkParameterIsNotNull(c0591, C0441.m1559040F040F040F("\u007f\u0012\u0002\f\u0013a\u0013\u0011\u0004\b\b\u0007\u001a\u001c\u000e\u001c", (char) (C0420.m1522046D046D() ^ 831682829), (char) (C0420.m1522046D046D() ^ 831682822)));
        this.f26640449 = str;
        this.f266304490449 = c0591;
        Logger logger = LoggerFactory.getLogger((Class<?>) C0576.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f2662044904490449 = logger;
    }

    @Override // p000.InterfaceC0181
    /* JADX INFO: renamed from: ї0457ї0457ї0457ї */
    public Logger mo943045704570457() {
        return this.f2662044904490449;
    }

    @Override // p000.InterfaceC0181
    /* JADX INFO: renamed from: її04570457ї0457ї */
    public String mo945045704570457() {
        return this.f26640449;
    }

    @Override // p000.InterfaceC0181
    /* JADX INFO: renamed from: її0457ї04570457ї */
    public void mo946045704570457(C0060 c0060) {
        Intrinsics.checkParameterIsNotNull(c0060, C0441.m1557040F040F040F040F("VJVVZ]O]", (char) (C0419.m1520046D046D046D() ^ 402053583), (char) (C0419.m1520046D046D046D() ^ 402053397), (char) (C0419.m1520046D046D046D() ^ 402053595)));
        c0060.m550042A042A042A();
    }

    @Override // p000.InterfaceC0181
    /* JADX INFO: renamed from: їїї0457ї0457ї */
    public C0591 mo94704570457() {
        return this.f266304490449;
    }

    @Override // p000.InterfaceC0181
    /* JADX INFO: renamed from: Ѭ046C046C046C046CѬѬ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public NetworkConnectionEvent mo944045704570457() {
        return NetworkConnectionEvent.Companion.connectionOpened$mobilekeys_android_sdk_release(mo945045704570457());
    }

    @Override // p000.InterfaceC0181
    /* JADX INFO: renamed from: Ѭ046CѬ046C046CѬѬ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public NetworkConnectionEvent mo9420457045704570457() {
        return NetworkConnectionEvent.Companion.connectionClosed$mobilekeys_android_sdk_release(mo945045704570457());
    }

    @Override // p000.InterfaceC0181
    /* JADX INFO: renamed from: ѬѬ046C046C046CѬѬ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public NetworkConnectionEvent mo94804570457(StatusWord statusWord) {
        Intrinsics.checkParameterIsNotNull(statusWord, C0441.m1559040F040F040F("\b\bs\u0006\u0006\u0003e|~o", (char) (C0420.m1522046D046D() ^ 831683050), (char) (C0419.m1520046D046D046D() ^ 402053596)));
        NetworkConnectionEvent.Companion companion = NetworkConnectionEvent.Companion;
        String strMo945045704570457 = mo945045704570457();
        ReaderConnectionInfoType readerConnectionInfoTypeFromStatusWord = ReaderConnectionInfoType.fromStatusWord(statusWord);
        Intrinsics.checkExpressionValueIsNotNull(readerConnectionInfoTypeFromStatusWord, C0441.m1557040F040F040F040F("\u0016*'+-;\r::;32D:AA\u001dC<F,RJ@℀OML3UCWYX=VZM\u0012^`NbdcHaeX\u001e", (char) (C0418.m1516046D046D046D() ^ 1672317500), (char) (C0419.m1520046D046D046D() ^ 402053473), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))));
        return companion.connectionInfo$mobilekeys_android_sdk_release(strMo945045704570457, readerConnectionInfoTypeFromStatusWord);
    }
}
