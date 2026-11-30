package p000;

import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.util.encoders.DecoderException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όόϕϕόϕό, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public abstract class AbstractC0513 implements InterfaceC0530 {

    /* JADX INFO: renamed from: Ї04070407ЇЇ0407Ї, reason: contains not printable characters */
    public static int f2391040704070407 = 1;

    /* JADX INFO: renamed from: Ї0407ЇЇЇ0407Ї, reason: contains not printable characters */
    public static int f239204070407 = 88;

    /* JADX INFO: renamed from: ЇЇ0407ЇЇ0407Ї, reason: contains not printable characters */
    public static int f239304070407 = 0;

    /* JADX INFO: renamed from: ЇЇЇ0407Ї0407Ї, reason: contains not printable characters */
    public static int f239404070407 = 2;

    /* JADX INFO: renamed from: ю044E044E044Eююю, reason: contains not printable characters */
    private final Logger f2395044E044E044E;

    public AbstractC0513() {
        Logger logger = LoggerFactory.getLogger((Class<?>) AbstractC0513.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f2395044E044E044E = logger;
    }

    /* JADX INFO: renamed from: Ї0407Ї0407Ї0407Ї, reason: contains not printable characters */
    public static int m1968040704070407() {
        return 80;
    }

    /* JADX INFO: renamed from: ѨѨѨѨѨ0468Ѩ, reason: contains not printable characters */
    private final void m19690468(InterfaceC0309 interfaceC0309) {
        InterfaceC0305 interfaceC0305Mo90804190419;
        MobileKeysApi mobileKeysApi = MobileKeysApi.getInstance();
        char cM1516046D046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317591);
        char cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831682927);
        int iM1516046D046D046D = C0418.m1516046D046D046D();
        int i = f239204070407;
        if (((f2391040704070407 + i) * i) % f239404070407 != f239304070407) {
            f239204070407 = 77;
            f239304070407 = m1968040704070407();
        }
        Intrinsics.checkExpressionValueIsNotNull(mobileKeysApi, C0441.m1557040F040F040F040F("a\u0005x\u0001\u0005~e\u0001\u0016\u0011_\u0010\nO\n\t\u0019n\u0015\u001b\u001d\u000b\u0019\u000f\u0012UW", cM1516046D046D046D, cM1522046D046D, (char) (iM1516046D046D046D ^ 1672317492)));
        MobileKeys mobileKeys = mobileKeysApi.getMobileKeys();
        if (!(mobileKeys instanceof InterfaceC0180)) {
            mobileKeys = null;
        }
        InterfaceC0180 interfaceC0180 = (InterfaceC0180) mobileKeys;
        if (interfaceC0180 == null || (interfaceC0305Mo90804190419 = interfaceC0180.mo90804190419()) == null) {
            return;
        }
        interfaceC0305Mo90804190419.mo1160047104710471(interfaceC0309);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: renamed from: Ѩ0468046804680468ѨѨ, reason: contains not printable characters */
    public C0508 m19700468046804680468(byte[][] bArr, String str) throws ApiException {
        Intrinsics.checkParameterIsNotNull(bArr, C0441.m1557040F040F040F040F("6B", (char) (C0418.m1516046D046D046D() ^ 1672317485), (char) (C0420.m1522046D046D() ^ 831682920), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i = 2;
        boolean z = false;
        try {
            C0508 c0508Mo2027043704370437 = mo2027043704370437(C0083.m624042A042A042A042A(bArr), str);
            Intrinsics.checkExpressionValueIsNotNull(c0508Mo2027043704370437, C0441.m1559040F040F040F("I>@K\u0007?I?OWOT\tERRHG[MWK_QQAcbZ`Z5h8pl^m'\u001chcxAmkdw.", (char) (C0418.m1516046D046D046D() ^ 1672317671), (char) (C0419.m1520046D046D046D() ^ 402053593)));
            return c0508Mo2027043704370437;
        } catch (UnsupportedEncodingException e) {
            C0272 c0272 = new C0272(C0272.EnumC0273.f903043B043B043B043B043B, z, i, defaultConstructorMarker);
            int i2 = f239204070407;
            if ((i2 * (f2391040704070407 + i2)) % f239404070407 != 0) {
                f239204070407 = 6;
                f239304070407 = m1968040704070407();
            }
            m19690468(c0272);
            throw new ApiException(InternalErrorCode.DATA_STORAGE_ENCRYPTION_FAILED, e);
        } catch (ApiException e2) {
            m19690468(new C0272(C0272.EnumC0273.f903043B043B043B043B043B, z, i, defaultConstructorMarker));
            throw e2;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: renamed from: Ѩ0468Ѩ04680468ѨѨ, reason: contains not printable characters */
    public byte[][] m1971046804680468(C0508 c0508) throws ApiException {
        Intrinsics.checkParameterIsNotNull(c0508, C0441.m1559040F040F040F("Ua", (char) (C0419.m1520046D046D046D() ^ 402053492), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i = 2;
        boolean z = false;
        try {
            byte[] bArrMo202904370437 = mo202904370437(c0508);
            Intrinsics.checkExpressionValueIsNotNull(bArrMo202904370437, C0441.m1559040F040F040F("w-[\t&oE", (char) (C0418.m1516046D046D046D() ^ 1672317479), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))));
            return C0083.m627042A042A042A(bArrMo202904370437);
        } catch (DecoderException e) {
            m19690468(new C0272(C0272.EnumC0273.f906043B043B043B043B, z, i, defaultConstructorMarker));
            throw new ApiException(InternalErrorCode.DATA_STORAGE_DECRYPTION_FAILED, e);
        } catch (ApiException e2) {
            m19690468(new C0272(C0272.EnumC0273.f906043B043B043B043B, z, i, defaultConstructorMarker));
            throw e2;
        } catch (UnsupportedEncodingException e3) {
            m19690468(new C0272(C0272.EnumC0273.f906043B043B043B043B, z, i, defaultConstructorMarker));
            ApiException apiException = new ApiException(InternalErrorCode.DATA_STORAGE_DECRYPTION_FAILED, e3);
            int i2 = f239204070407;
            if (((f2391040704070407 + i2) * i2) % f239404070407 == f239304070407) {
                throw apiException;
            }
            f239204070407 = m1968040704070407();
            f239304070407 = m1968040704070407();
            throw apiException;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: renamed from: ѨѨ046804680468ѨѨ, reason: contains not printable characters */
    public byte[] m1972046804680468(C0508 c0508) throws ApiException {
        int iM1520046D046D046D = C0419.m1520046D046D046D();
        int i = f239204070407;
        if (((f2391040704070407 + i) * i) % f239404070407 != f239304070407) {
            f239204070407 = m1968040704070407();
            f239304070407 = m1968040704070407();
        }
        Intrinsics.checkParameterIsNotNull(c0508, C0441.m1559040F040F040F("$.$4<49++\f*>,", (char) (iM1520046D046D046D ^ 402053572), (char) (C0420.m1522046D046D() ^ 831682822)));
        try {
            byte[] bArrMo202904370437 = mo202904370437(c0508);
            Intrinsics.checkExpressionValueIsNotNull(bArrMo202904370437, C0441.m1559040F040F040F("HHESYOR\u0005AI=KQGJ:8\u00173E1w", (char) (C0421.m1523046D046D046D046D() ^ (-2116079749)), (char) (C0420.m1522046D046D() ^ 831682820)));
            return bArrMo202904370437;
        } catch (ApiException e) {
            if (e.getCause() instanceof InvalidKeyException) {
                m19690468(new C0269());
            }
            throw e;
        }
    }
}
