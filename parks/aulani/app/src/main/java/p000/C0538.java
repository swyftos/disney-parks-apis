package p000;

import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysException;
import com.assaabloy.mobilekeys.api.session.ReaderSession;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.access.util.SeosConstants;
import java.io.Closeable;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕϕόόϕό, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0538 implements InterfaceC0199, InterfaceC0225, Closeable {

    /* JADX INFO: renamed from: щ0449щ0449044904490449, reason: contains not printable characters */
    private ReaderSession f252704490449044904490449;

    /* JADX INFO: renamed from: щщ04490449044904490449, reason: contains not printable characters */
    private boolean f252804490449044904490449;

    /* JADX INFO: renamed from: щщщ0449044904490449, reason: contains not printable characters */
    private final Logger f25290449044904490449;

    /* JADX INFO: renamed from: ю044Eююююю, reason: contains not printable characters */
    private final MobileKeys f2530044E;

    /* JADX INFO: renamed from: юю044Eюююю, reason: contains not printable characters */
    private final EnumC0189 f2531044E;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕϕόόϕό$όόόϕόϕό, reason: contains not printable characters */
    public static final class C0539 {

        /* JADX INFO: renamed from: ю044E044Eюююю, reason: contains not printable characters */
        private final byte[] f2532044E044E;

        /* JADX INFO: renamed from: ююю044Eююю, reason: contains not printable characters */
        private final StatusWord f2533044E;

        public C0539(byte[] bArr, StatusWord statusWord) {
            Intrinsics.checkParameterIsNotNull(bArr, C0441.m1557040F040F040F040F("\u0001q@E'", (char) (C0420.m1522046D046D() ^ 831682973), (char) (C0420.m1522046D046D() ^ 831682923), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
            Intrinsics.checkParameterIsNotNull(statusWord, C0441.m1557040F040F040F040F("6];Nx:+C!\"", (char) (C0420.m1522046D046D() ^ 831683037), (char) (C0418.m1516046D046D046D() ^ 1672317460), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))));
            this.f2532044E044E = bArr;
            this.f2533044E = statusWord;
        }

        /* JADX INFO: renamed from: Ѭ046CѬ046C046C046C046C, reason: contains not printable characters */
        public final byte[] m2097046C046C046C046C046C() {
            return this.f2532044E044E;
        }

        /* JADX INFO: renamed from: ѬѬ046C046C046C046C046C, reason: contains not printable characters */
        public final StatusWord m2098046C046C046C046C046C() {
            return this.f2533044E;
        }
    }

    public C0538(MobileKeys mobileKeys, EnumC0189 enumC0189) {
        Intrinsics.checkParameterIsNotNull(mobileKeys, C0441.m1559040F040F040F("xHKt*G\u001b j\u0013", (char) (C0421.m1523046D046D046D046D() ^ (-2116079841)), (char) (C0419.m1520046D046D046D() ^ 402053587)));
        Intrinsics.checkParameterIsNotNull(enumC0189, C0441.m1559040F040F040F("\u0006\u0013\u0012\u0013\u001c\u0016\u0012\r\f \u0016\u001d\u001dr\u0019\u0013!\"\u001a\"\u000b1)\u001f", (char) (C0419.m1520046D046D046D() ^ 402053563), (char) (C0418.m1516046D046D046D() ^ 1672317501)));
        this.f2530044E = mobileKeys;
        this.f2531044E = enumC0189;
        Logger logger = LoggerFactory.getLogger((Class<?>) C0538.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f25290449044904490449 = logger;
    }

    @Override // p000.InterfaceC0199, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m20940468();
    }

    @Override // p000.InterfaceC0199
    /* JADX INFO: renamed from: Ц042604260426Ц04260426 */
    public boolean mo100404260426042604260426() {
        ReaderSession readerSession = this.f252704490449044904490449;
        if (readerSession != null) {
            return readerSession.isSessionOpen();
        }
        return false;
    }

    @Override // p000.InterfaceC0199
    /* JADX INFO: renamed from: Ц0426Ц0426Ц04260426 */
    public int mo10050426042604260426() {
        return 0;
    }

    @Override // p000.InterfaceC0199
    /* JADX INFO: renamed from: Ц0426ЦЦ042604260426 */
    public byte[] mo10060426042604260426(byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(bArr, C0441.m1559040F040F040F("u\u0006z\r", (char) (C0421.m1523046D046D046D046D() ^ (-2116079823)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
        try {
            return m209304680468(bArr).m2097046C046C046C046C046C();
        } catch (C0504 e) {
            throw new C0192(e.getMessage());
        }
    }

    @Override // p000.InterfaceC0199
    /* JADX INFO: renamed from: ЦЦ04260426Ц04260426 */
    public boolean mo10070426042604260426() {
        return !mo100404260426042604260426() && this.f252804490449044904490449;
    }

    @Override // p000.InterfaceC0225
    /* JADX INFO: renamed from: ЦЦ0426Ц042604260426 */
    public InterfaceC0199 mo10640426042604260426() {
        return new C0538(this.f2530044E, this.f2531044E);
    }

    @Override // p000.InterfaceC0199
    /* JADX INFO: renamed from: ЦЦЦ0426Ц04260426 */
    public String mo1008042604260426() {
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MobileKeysException */
    @Override // p000.InterfaceC0199
    /* JADX INFO: renamed from: ЦЦЦЦ042604260426 */
    public byte[] mo1009042604260426() throws MobileKeysException {
        try {
            m20950468();
            return null;
        } catch (C0504 e) {
            throw new C0192(e.getMessage());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MobileKeysException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [νεββρλνλοϕγώγθθ.όόϕόόϕό] */
    /* JADX INFO: renamed from: Ѩ04680468ѨѨѨѨ, reason: contains not printable characters */
    public final C0539 m209304680468(byte[] bArr) throws MobileKeysException, TypeCastException {
        ApduResult apduResultProcess;
        Intrinsics.checkParameterIsNotNull(bArr, C0441.m1559040F040F040F("l|q\u0004", (char) (C0421.m1523046D046D046D046D() ^ (-2116079826)), (char) (C0419.m1520046D046D046D() ^ 402053593)));
        String str = C0441.m1559040F040F040F("\u0006\u0018\u0015\u0016\u0019%\u0013\u0011K\f\u001a\r\u001d`E", (char) (C0421.m1523046D046D046D046D() ^ (-2116079672)), (char) (C0420.m1522046D046D() ^ 831682820)) + HexUtils.toHex(bArr);
        ReaderSession readerSession = this.f252704490449044904490449;
        if (readerSession == null) {
            StatusWord statusWord = StatusWord.FILE_NOT_FOUND;
            Intrinsics.checkExpressionValueIsNotNull(statusWord, C0441.m1557040F040F040F040F("\u0006\r\u0019h6_*q\u0019\u001d\u0014\u0001'1\u000f Yq+^pU@ J", (char) (C0421.m1523046D046D046D046D() ^ (-2116079849)), (char) (C0419.m1520046D046D046D() ^ 402053577), (char) (C0419.m1520046D046D046D() ^ 402053592)));
            throw new C0504(C0441.m1557040F040F040F040F("%GxP<HFB~3FQV\u0004XKZ[RYY", (char) (C0418.m1516046D046D046D() ^ 1672317496), (char) (C0420.m1522046D046D() ^ 831682996), (char) (C0418.m1516046D046D046D() ^ 1672317488)), statusWord);
        }
        try {
            ApduCommand apduCommand = ApduCommand.parse(bArr);
            Intrinsics.checkExpressionValueIsNotNull(apduCommand, C0441.m1559040F040F040F("hxm\u007fN{z{p~u", (char) (C0418.m1516046D046D046D() ^ 1672317618), (char) (C0418.m1516046D046D046D() ^ 1672317494)));
            if (apduCommand.isSelectAid()) {
                byte[] data = apduCommand.getData();
                if (!C0100.m683042A042A042A(data)) {
                    HexUtils.toHex(data);
                    byte[] bytes = StatusWord.FILE_NOT_FOUND.toBytes();
                    Intrinsics.checkExpressionValueIsNotNull(bytes, C0441.m1557040F040F040F040F("\u001fsS`hF+3-\u007f,\bw\u001d\u00133J\u001eX\u001d(Y'A8G\t\u001b0\u0012R\u0013SJ!", (char) (C0420.m1522046D046D() ^ 831682891), (char) (C0421.m1523046D046D046D046D() ^ (-2116079804)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))));
                    StatusWord statusWord2 = StatusWord.FILE_NOT_FOUND;
                    Intrinsics.checkExpressionValueIsNotNull(statusWord2, C0441.m1559040F040F040F("6XFZ\\[@Y]P\u001b48<6QACIU=GNH?", (char) (C0421.m1523046D046D046D046D() ^ (-2116079633)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079828))));
                    return new C0539(bytes, statusWord2);
                }
                apduResultProcess = readerSession.process(SeosApduFactory.selectAidCommand(SeosConstants.getSeosAppletAid()));
                if (Intrinsics.areEqual(apduResultProcess.status(), StatusWord.NO_ERROR)) {
                    apduResultProcess = C0100.m684042A042A042A(data);
                }
            } else {
                apduResultProcess = readerSession.process(apduCommand);
            }
            String str2 = C0441.m1559040F040F040F("\u0019+84204%x]", (char) (C0420.m1522046D046D() ^ 831682962), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))) + apduResultProcess.toHexString();
            byte[] bytes2 = apduResultProcess.toBytes();
            Intrinsics.checkExpressionValueIsNotNull(bytes2, C0441.m1559040F040F040F("(8);\u0015)47;DzB:\u000eB><K|~", (char) (C0421.m1523046D046D046D046D() ^ (-2116079773)), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
            StatusWord statusWordStatus = apduResultProcess.status();
            Intrinsics.checkExpressionValueIsNotNull(statusWordStatus, C0441.m1557040F040F040F040F("o\u007ft\u0007dx\b\u000b\u0003\fF\r\u000f|\u0011\u0013\u0012GI", (char) (C0420.m1522046D046D() ^ 831682823), (char) (C0419.m1520046D046D046D() ^ 402053469), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
            return new C0539(bytes2, statusWordStatus);
        } catch (RuntimeException e) {
            HexUtils.toHex(bArr);
            InterfaceC0180 interfaceC0180 = this.f2530044E;
            if (interfaceC0180 == null) {
                throw new TypeCastException(C0441.m1557040F040F040F040F("&,\"!S\u0016\u0013\u001f\u001e\u001e\"L\u000e\u0010I\f\t\u001a\u001aD\u0018\u0012A\u000f\u000f\rJ\u000b\u0011\u0007\u00068\f\u0010\u0006y3u\u0001}=o\u0001\u007flkktv\u007f3qrdjldibun(Zh`$^bgWc^PZ\u001b1aOW\\4GSEJGS&@AQKMS", (char) (C0420.m1522046D046D() ^ 831682820), (char) (C0421.m1523046D046D046D046D() ^ (-2116079842)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
            }
            interfaceC0180.mo90804190419().mo1160047104710471(new C0239(this.f2531044E, e));
            byte[] bytes3 = StatusWord.WRONG_LENGTH.toBytes();
            Intrinsics.checkExpressionValueIsNotNull(bytes3, C0441.m1557040F040F040F040F(".K&\u0017Tcxzs\u0016 M<~g\u0005x?/JKx\u001b?\f&\u0016Zn\n8\u00102", (char) (C0420.m1522046D046D() ^ 831682906), (char) (C0418.m1516046D046D046D() ^ 1672317685), (char) (C0418.m1516046D046D046D() ^ 1672317495)));
            StatusWord statusWord3 = StatusWord.WRONG_LENGTH;
            Intrinsics.checkExpressionValueIsNotNull(statusWord3, C0441.m1559040F040F040F("=,\\QTw\u0002K\u0002a\u0003T\u001f\u0010\r-\u000bk.1mTp", (char) ((-2116079826) ^ C0421.m1523046D046D046D046D()), (char) (C0418.m1516046D046D046D() ^ 1672317500)));
            return new C0539(bytes3, statusWord3);
        }
    }

    /* JADX INFO: renamed from: Ѩ0468ѨѨѨѨѨ, reason: contains not printable characters */
    public final void m20940468() {
        ReaderSession readerSession = this.f252704490449044904490449;
        if (readerSession != null) {
            readerSession.close();
        }
        this.f2530044E.scheduleReadback();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MobileKeysException */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [νεββρλνλοϕγώγθθ.όόϕόόϕό] */
    /* JADX INFO: renamed from: ѨѨ0468ѨѨѨѨ, reason: contains not printable characters */
    public final void m20950468() throws MobileKeysException {
        if (this.f252804490449044904490449) {
            return;
        }
        try {
            this.f252704490449044904490449 = this.f2530044E.openReaderSession();
            this.f252804490449044904490449 = true;
        } catch (RuntimeException e) {
            StatusWord statusWord = StatusWord.UNKNOWN;
            Intrinsics.checkExpressionValueIsNotNull(statusWord, C0441.m1557040F040F040F040F("/E3;m`E\u0012\u0006lw\u0014}33-bR", (char) (C0420.m1522046D046D() ^ 831683034), (char) (C0421.m1523046D046D046D046D() ^ (-2116079697)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
            throw new C0504(C0441.m1559040F040F040F("&JDKAF?zAUADPUKRR\u0011\u0006MIRVPP\rb^\u0010`bXb\u0015h\\Y]_m\u001c>NCU!uhwxovv", (char) (C0419.m1520046D046D046D() ^ 402053427), (char) (C0419.m1520046D046D046D() ^ 402053597)), e, statusWord);
        } catch (MobileKeysException e2) {
            StatusWord statusWord2 = StatusWord.UNKNOWN;
            Intrinsics.checkExpressionValueIsNotNull(statusWord2, C0441.m1557040F040F040F040F("\r\u00197k~\u001bTIMN^<Dz\u001b;Zv", (char) (C0419.m1520046D046D046D() ^ 402053624), (char) (C0418.m1516046D046D046D() ^ 1672317684), (char) (C0419.m1520046D046D046D() ^ 402053598)));
            throw new C0504(C0441.m1557040F040F040F040F("t\u0011\u001a\u001e\u0018\u0018T*&W(* *\\0$!%'5c\u0006\u0016\u000b\u001dh=0?@7>>", (char) (C0420.m1522046D046D() ^ 831682861), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836)), (char) (C0418.m1516046D046D046D() ^ 1672317492)), e2, statusWord2);
        }
    }

    /* JADX INFO: renamed from: ѨѨѨ0468ѨѨѨ, reason: contains not printable characters */
    public final void m20960468() {
        this.f2530044E.scheduleReadback();
    }
}
