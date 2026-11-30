package p000;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.domain.SeosInputStream;
import com.assaabloy.seos.access.domain.SeosObject;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.internal.util.BitOperation;
import com.assaabloy.seos.access.util.SeosConstants;
import java.io.IOException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςςήήςή, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0004H\u0007J\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0004H\u0007J\u0010\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\u0014H\u0002J\u0010\u0010!\u001a\u00020\"2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u0004H\u0002J\u0018\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u000fH\u0002J\u0018\u0010)\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/assaabloy/mobilekeys/api/internal/util/ApduDescriptor;", "", "()V", "DATA", "", "EXTENDED_HEADER_TAG", "", "KEY_REF", "", "LOGGER", "Lorg/slf4j/Logger;", "OID_LIST", "", "[[B", "RANDOM_OID", "Lcom/assaabloy/seos/access/domain/Oid;", "TAG_SELECTOR_TAG", "authenticationTemplate", "Lcom/assaabloy/seos/access/internal/crypto/AuthenticationTemplate;", "unknownCommand", "Lcom/assaabloy/seos/access/apdu/ApduCommand;", "describeApduCommand", "", "apdu", "describeApduCommandInternal", "describeApduResult", "unknownResponse", "Lcom/assaabloy/seos/access/apdu/ApduResult;", "describeApduResultInternal", "describePayload", "getPayload", "Lcom/assaabloy/seos/access/domain/SeosObject;", "apduCommand", "hasBody", "", "listOfOidsToDotNotation", "commandBody", "looselyCheckIsSameCommand", "knownCommand", "oidToDotNotation", "oid", "strictlyCheckIsSameCommand", "mobilekeys-api"}, k = 1, mv = {1, 1, 16})
public final class C0103 {

    /* JADX INFO: renamed from: В041204120412В04120412, reason: contains not printable characters */
    private static final Oid f44804120412041204120412;

    /* JADX INFO: renamed from: В04120412В041204120412, reason: contains not printable characters */
    public static final C0103 f44904120412041204120412 = new C0103();

    /* JADX INFO: renamed from: В0412В0412В04120412, reason: contains not printable characters */
    private static final byte f4500412041204120412;

    /* JADX INFO: renamed from: В0412ВВ041204120412, reason: contains not printable characters */
    private static final int f4510412041204120412;

    /* JADX INFO: renamed from: ВВ04120412В04120412, reason: contains not printable characters */
    private static final byte[][] f4520412041204120412;

    /* JADX INFO: renamed from: ВВ0412В041204120412, reason: contains not printable characters */
    private static final byte[] f4530412041204120412;

    /* JADX INFO: renamed from: ВВВ0412В04120412, reason: contains not printable characters */
    private static final Logger f454041204120412;

    /* JADX INFO: renamed from: ВВВВ041204120412, reason: contains not printable characters */
    private static final int f455041204120412;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςςήήςή$ήήήςήςή, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/assaabloy/seos/access/domain/SeosObject;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    public static final class C0104 extends Lambda implements Function0<SeosObject> {

        /* JADX INFO: renamed from: ВВВ0412041204120412, reason: contains not printable characters */
        public final /* synthetic */ SeosInputStream f4560412041204120412;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0104(SeosInputStream seosInputStream) {
            super(0);
            this.f4560412041204120412 = seosInputStream;
        }

        /* JADX INFO: renamed from: ЁЁЁ0401Ё04010401, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final SeosObject invoke() {
            return this.f4560412041204120412.readObject();
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςςήήςή$ήςήςήςή, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/assaabloy/seos/access/domain/SeosObject;", "invoke"}, k = 3, mv = {1, 1, 16})
    public static final class C0105 extends Lambda implements Function1<SeosObject, String> {

        /* JADX INFO: renamed from: В0412В0412041204120412, reason: contains not printable characters */
        public static final C0105 f45704120412041204120412 = new C0105();

        public C0105() {
            super(1);
        }

        /* JADX INFO: renamed from: Ё0401Ё0401Ё04010401, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final String invoke(SeosObject seosObject) {
            Intrinsics.checkParameterIsNotNull(seosObject, C0441.m1557040F040F040F040F("=9", (char) (C0420.m1522046D046D() ^ 831683026), (char) (C0420.m1522046D046D() ^ 831682841), (char) (C0418.m1516046D046D046D() ^ 1672317495)));
            if (seosObject instanceof Oid) {
                return C0103.f44904120412041204120412.m707042A042A((Oid) seosObject);
            }
            C0103.m6990401040104010401(C0103.f44904120412041204120412);
            String str = C0441.m1559040F040F040F("a\u0001xuu2\b\u00045z|\f|\r\u0005~\u0003>n\n\u0006B\n\u0017\u0015\u0014G", (char) (C0419.m1520046D046D046D() ^ 402053406), (char) (C0419.m1520046D046D046D() ^ 402053597)) + C0094.m656047C047C047C047C(seosObject);
            return null;
        }
    }

    static {
        Logger logger = LoggerFactory.getLogger((Class<?>) C0103.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        f454041204120412 = logger;
        f4500412041204120412 = (byte) 1;
        f4520412041204120412 = new byte[0][];
        f44804120412041204120412 = new Oid(new byte[]{(byte) 43, (byte) 134, (byte) 128, (byte) 145, (byte) 46, (byte) 32});
        f455041204120412 = 92;
        f4510412041204120412 = 77;
        f4530412041204120412 = new byte[0];
    }

    private C0103() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX INFO: renamed from: Ё04010401Ё040104010401, reason: contains not printable characters */
    private final String m69504010401040104010401(ApduCommand apduCommand) throws TypeCastException {
        String strM1557040F040F040F040F;
        char cM1522046D046D;
        char cM1516046D046D046D;
        char cM1522046D046D2;
        String str;
        StringBuilder sbAppend;
        String strM1559040F040F040F;
        StringBuilder sbAppend2;
        char cM1522046D046D3;
        char cM1516046D046D046D2;
        char cM1520046D046D046D;
        String str2;
        StringBuilder sbOutline1;
        String hex;
        char cM1520046D046D046D2;
        char cM1522046D046D4;
        String str3;
        String string = "";
        if (apduCommand.usesSecureMessaging() && apduCommand.isChained()) {
            strM1557040F040F040F040F = C0441.m1559040F040F040F("b== \u0002Cfm\u007f\u0012!tz4]1e|,GBm", (char) (C0418.m1516046D046D046D() ^ 1672317526), (char) (C0420.m1522046D046D() ^ 831682824));
        } else {
            if (apduCommand.isChained()) {
                cM1522046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317634);
                cM1516046D046D046D = (char) (C0420.m1522046D046D() ^ 831682994);
                cM1522046D046D2 = (char) (C0418.m1516046D046D046D() ^ 1672317489);
                str = "8v-Oaw p\u001c{";
            } else if (apduCommand.usesSecureMessaging()) {
                cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831683031);
                cM1516046D046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317670);
                cM1522046D046D2 = (char) (C0420.m1522046D046D() ^ 831682819);
                str = "\u0001W\u00044\u0012\u0002e}/-";
            } else {
                strM1557040F040F040F040F = "";
            }
            strM1557040F040F040F040F = C0441.m1557040F040F040F040F(str, cM1522046D046D, cM1516046D046D046D, cM1522046D046D2);
        }
        ApduCommand apduCommandSelectAidCommand = SeosApduFactory.selectAidCommand(SeosConstants.getSeosAppletAid());
        Intrinsics.checkExpressionValueIsNotNull(apduCommandSelectAidCommand, C0441.m1559040F040F040F("bU]WVh6_[;hgh]kb'SfqvGttz|jx\u007f\u007f;ut\u0005dw\u0003\bV\u0007\b\u0005~\u000f\\\u0006\u0002FHI", (char) (C0420.m1522046D046D() ^ 831683022), (char) (C0418.m1516046D046D046D() ^ 1672317501)));
        if (m705042A042A(apduCommandSelectAidCommand, apduCommand)) {
            return strM1557040F040F040F040F + C0441.m1559040F040F040F("CTZRO_\nKa\u0007'.(\u0003", (char) (C0419.m1520046D046D046D() ^ 402053556), (char) (C0418.m1516046D046D046D() ^ 1672317493)) + HexUtils.toHex(apduCommand.getData());
        }
        byte b = f4500412041204120412;
        byte[][] bArr = f4520412041204120412;
        ApduCommand apduCommandSelectAdfCommand = SeosApduFactory.selectAdfCommand(b, bArr);
        Intrinsics.checkExpressionValueIsNotNull(apduCommandSelectAdfCommand, C0441.m1559040F040F040F("\u00018Sn\u0017d\u000f\u001dYd\u0011/]]\u0012en\bYi+uJO\u0001\\m9\n\u0017S0\u0012x~", (char) (C0418.m1516046D046D046D() ^ 1672317453), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827))));
        if (m705042A042A(apduCommandSelectAdfCommand, apduCommand)) {
            StringBuilder sbAppend3 = new StringBuilder().append(strM1557040F040F040F040F).append(C0441.m1559040F040F040F("}\u000f\u0015\r\n\u001aDdfg@\u0002\u0018=kd^\r8", (char) (C0418.m1516046D046D046D() ^ 1672317537), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
            byte[] data = apduCommand.getData();
            Intrinsics.checkExpressionValueIsNotNull(data, C0441.m1559040F040F040F("W)wVOz\u001a\u000ekY_-oW5I\n\u000b?", (char) (C0420.m1522046D046D() ^ 831683040), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
            return sbAppend3.append(m709042A(data)).toString();
        }
        ApduCommand apduCommandListAdfCommand = SeosApduFactory.listAdfCommand(false, false);
        Intrinsics.checkExpressionValueIsNotNull(apduCommandListAdfCommand, C0441.m1559040F040F040F("*&//z\u001d\u001ey%\"!\u0014 \u0015W\u0015\u000f\u0019\u001f\u0010UH\u000e\b\u0012\u0018\tK", (char) (C0418.m1516046D046D046D() ^ 1672317685), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
        if (m705042A042A(apduCommandListAdfCommand, apduCommand)) {
            byte b2 = apduCommand.getHeader()[3];
            if (!BitOperation.isBitSet(b2, 0) || !BitOperation.isBitSet(b2, 1)) {
                if (BitOperation.isBitSet(b2, 0)) {
                    cM1520046D046D046D2 = (char) (C0419.m1520046D046D046D() ^ 402053533);
                    cM1522046D046D4 = (char) (C0420.m1522046D046D() ^ 831682823);
                    str3 = "Y\"&\u001a\"*\u0018\u001c \u0018O\u001c\u0013!\r\u000f\u000b\u001d\t";
                } else if (BitOperation.isBitSet(b2, 1)) {
                    string = C0441.m1557040F040F040F040F("Nmoz12\u00110\u007f\u0013-\\%Q\n>O\u0016", (char) (C0419.m1520046D046D046D() ^ 402053494), (char) (C0418.m1516046D046D046D() ^ 1672317634), (char) (C0420.m1522046D046D() ^ 831682819));
                }
                return strM1557040F040F040F040F + C0441.m1557040F040F040F040F("\u001fL-\bbFHY", (char) (C0418.m1516046D046D046D() ^ 1672317538), (char) (C0421.m1523046D046D046D046D() ^ (-2116079821)), (char) (C0420.m1522046D046D() ^ 831682821)) + string;
            }
            cM1520046D046D046D2 = (char) (C0420.m1522046D046D() ^ 831682922);
            cM1522046D046D4 = (char) (C0419.m1520046D046D046D() ^ 402053598);
            str3 = "\u000b/\u007fRA}\u001f)\u0004>v$m\u0001W:\u0003\u0002Dh4srm\u0010E\n{+2_x\u000f(R6Uo\u001c";
            string = C0441.m1559040F040F040F(str3, cM1520046D046D046D2, cM1522046D046D4);
            return strM1557040F040F040F040F + C0441.m1557040F040F040F040F("\u001fL-\bbFHY", (char) (C0418.m1516046D046D046D() ^ 1672317538), (char) (C0421.m1523046D046D046D046D() ^ (-2116079821)), (char) (C0420.m1522046D046D() ^ 831682821)) + string;
        }
        ApduCommand apduCommandSelectGlobalAdfWithResponseCommand = SeosApduFactory.selectGlobalAdfWithResponseCommand(b);
        Intrinsics.checkExpressionValueIsNotNull(apduCommandSelectGlobalAdfWithResponseCommand, C0441.m1559040F040F040F("T\u0016jKI0^[&<=b\u0003,\",\u001c\u001dX:%jy|3\\kzep\r\u001cQl*\u0007o_\u0007gV@u", (char) (C0419.m1520046D046D046D() ^ 402053397), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827))));
        if (m705042A042A(apduCommandSelectGlobalAdfWithResponseCommand, apduCommand)) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str4 = String.format(C0441.m1559040F040F040F("[+\f\u001f'! 2^\u0007\u0005\bb;.:/g;/><<<B5~q\u001e9N(<>\u0013y\u007f\f\u000f6", (char) (C0419.m1520046D046D046D() ^ 402053577), (char) (C0418.m1516046D046D046D() ^ 1672317501)), Arrays.copyOf(new Object[]{strM1557040F040F040F040F, Byte.valueOf(apduCommand.getHeader()[3])}, 2));
            Intrinsics.checkExpressionValueIsNotNull(str4, C0441.m1557040F040F040F040F("\u0012:=V\u0011|_\u001b\u0002u\tXDh[\u00037!\u0018I2ST6b\u0019\n3\u0015Uz\u001d\u0015}| \u001a|", (char) (C0420.m1522046D046D() ^ 831683031), (char) (C0418.m1516046D046D046D() ^ 1672317636), (char) (C0420.m1522046D046D() ^ 831682822)));
            return str4;
        }
        ApduCommand apduCommandSelectGlobalAdfCommand = SeosApduFactory.selectGlobalAdfCommand();
        Intrinsics.checkExpressionValueIsNotNull(apduCommandSelectGlobalAdfCommand, C0441.m1557040F040F040F040F("\u001a:u;b?#8\u0002O\u0010(2q\u001d\u0001lYyP,=\u0012$", (char) (C0420.m1522046D046D() ^ 831682924), (char) (C0418.m1516046D046D046D() ^ 1672317484), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))));
        if (m705042A042A(apduCommandSelectGlobalAdfCommand, apduCommand)) {
            return GeneratedOutlineSupport.outline0(strM1557040F040F040F040F, C0441.m1557040F040F040F040F("iz\u0001xu\u00060VRS", (char) (C0421.m1523046D046D046D046D() ^ (-2116079854)), (char) (C0419.m1520046D046D046D() ^ 402053482), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))));
        }
        ApduCommand challengeCommand = SeosApduFactory.getChallengeCommand(b, new byte[0]);
        Intrinsics.checkExpressionValueIsNotNull(challengeCommand, C0441.m1559040F040F040F("NKY'KCMLDLDA\u001eIFE8D9{\u001e\u0017*/!\u0013\u0013wj,B<,\u000776$;\u0010&ffe", (char) (C0418.m1516046D046D046D() ^ 1672317560), (char) (C0420.m1522046D046D() ^ 831682819)));
        if (m705042A042A(challengeCommand, apduCommand)) {
            C0110 c0110M702040104010401 = m702040104010401(apduCommand);
            if (c0110M702040104010401 != null) {
                if (c0110M702040104010401.m1640043E043E(C0110.f4650447044704470447)) {
                    string = C0441.m1559040F040F040F("\b\u0011\u0017\u0016\u0016\u000e\u001c\u00037Vb\u000fOUKWd^d^Y!", (char) (C0420.m1522046D046D() ^ 831683046), (char) (C0419.m1520046D046D046D() ^ 402053594));
                } else if (c0110M702040104010401.m1640043E043E(C0110.f46004470447044704470447)) {
                    string = C0441.m1557040F040F040F040F("'\u0002nN4\u000e\u0002JZU7\u001biWm\u0012\tZ1\u0011|e=\u001az`8!\u0003#", (char) (C0420.m1522046D046D() ^ 831682823), (char) (C0419.m1520046D046D046D() ^ 402053380), (char) (C0418.m1516046D046D046D() ^ 1672317491));
                }
            }
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str5 = String.format(C0441.m1557040F040F040F040F("^e-&l@ap.D\nyM;\u0018\u0004bG\u0018_'d}PSh_@rx]\u0012U;\fXY\u0003\u001c?,*=\u0003H\u0001", (char) (C0421.m1523046D046D046D046D() ^ (-2116079844)), (char) (C0418.m1516046D046D046D() ^ 1672317620), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))), Arrays.copyOf(new Object[]{strM1557040F040F040F040F, string, Byte.valueOf(apduCommand.getHeader()[3]), HexUtils.toHex(apduCommand.getData())}, 4));
            Intrinsics.checkExpressionValueIsNotNull(str5, C0441.m1559040F040F040F("C;Q=\u000bJ@NH\u00106XWOUO\u0017PZ^ZOc\u0018WaeaVj#\u0018#[mcp'", (char) (C0420.m1522046D046D() ^ 831682987), (char) (C0420.m1522046D046D() ^ 831682822)));
            return str5;
        }
        ApduCommand dataCommand = SeosApduFactory.getDataCommand(f4530412041204120412);
        Intrinsics.checkExpressionValueIsNotNull(dataCommand, C0441.m1557040F040F040F040F("\u000f\f\u001ah\u0005\u0017\u0003c\u000f\f\u000b}\n~A\\XjV=", (char) (C0421.m1523046D046D046D046D() ^ (-2116079759)), (char) (C0420.m1522046D046D() ^ 831682820), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))));
        if (m705042A042A(dataCommand, apduCommand)) {
            if (m704042A042A(apduCommand)) {
                byte[] data2 = apduCommand.getData();
                byte b3 = data2[0];
                if (b3 == f455041204120412) {
                    sbOutline1 = GeneratedOutlineSupport.outline1(C0441.m1557040F040F040F040F("\u001c'# Q%\u0011\u0016M", (char) (C0420.m1522046D046D() ^ 831682979), (char) (C0419.m1520046D046D046D() ^ 402053379), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
                    hex = HexUtils.toHex(Arrays.copyOfRange(data2, 2, data2.length));
                } else if (b3 == f4510412041204120412) {
                    sbOutline1 = GeneratedOutlineSupport.outline1(C0441.m1559040F040F040F("@1;.d);6&.##![#\u001f\u001a\u001c\u001c(T \u001c%%O", (char) (C0421.m1523046D046D046D046D() ^ (-2116079806)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))));
                    hex = HexUtils.toHex(Arrays.copyOfRange(data2, 1, data2.length));
                }
                string = sbOutline1.append(hex).toString();
            }
            return strM1557040F040F040F040F + C0441.m1559040F040F040F("B_m\u0018[WiU\u0013", (char) (C0420.m1522046D046D() ^ 831682948), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))) + string;
        }
        ApduCommand apduCommandPutDataCommand = SeosApduFactory.putDataCommand();
        Intrinsics.checkExpressionValueIsNotNull(apduCommandPutDataCommand, C0441.m1559040F040F040F("TZZ+I]K.[Z[P^U\u001a\u001c", (char) (C0419.m1520046D046D046D() ^ 402053546), (char) (C0418.m1516046D046D046D() ^ 1672317490)));
        if (m705042A042A(apduCommandPutDataCommand, apduCommand)) {
            String strM706042A = m706042A(apduCommand);
            return strM1557040F040F040F040F + C0441.m1559040F040F040F("C\u0010\u0001\u00140z\u001a>", (char) (C0420.m1522046D046D() ^ 831683013), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827))) + (strM706042A.length() != 0 ? GeneratedOutlineSupport.outline0(C0441.m1557040F040F040F040F("3$xx", (char) (C0420.m1522046D046D() ^ 831682962), (char) (C0420.m1522046D046D() ^ 831682922), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))), strM706042A) : "");
        }
        ApduCommand apduCommandAmrCommand = SeosApduFactory.amrCommand();
        Intrinsics.checkExpressionValueIsNotNull(apduCommandAmrCommand, C0441.m1559040F040F040F("t\u007f\u0004S~{zmyn11", (char) (C0421.m1523046D046D046D046D() ^ (-2116079853)), (char) (C0418.m1516046D046D046D() ^ 1672317495)));
        if (m705042A042A(apduCommandAmrCommand, apduCommand)) {
            return strM1557040F040F040F040F + C0441.m1557040F040F040F040F("\u00017f_a}4R40K\u000e,Yv$\n", (char) (C0419.m1520046D046D046D() ^ 402053604), (char) (C0419.m1520046D046D046D() ^ 402053388), (char) (C0420.m1522046D046D() ^ 831682823)) + HexUtils.toHex(apduCommand.getData());
        }
        Oid oid = f44804120412041204120412;
        ApduCommand apduCommandRemoveApplicationCommand = SeosApduFactory.removeApplicationCommand(oid);
        Intrinsics.checkExpressionValueIsNotNull(apduCommandRemoveApplicationCommand, C0441.m1559040F040F040F("\u0002sz{\u0002oJxwrngdvjomAlih[g\\\u001fH6B7A>O>71\u0015", (char) (C0418.m1516046D046D046D() ^ 1672317508), (char) (C0420.m1522046D046D() ^ 831682823)));
        if (m705042A042A(apduCommandRemoveApplicationCommand, apduCommand)) {
            StringBuilder sbAppend4 = new StringBuilder().append(strM1557040F040F040F040F).append(C0441.m1559040F040F040F("]E]}+\\x`8@\u0016\u0012P[=\u0019\u000ftF\"L", (char) (C0418.m1516046D046D046D() ^ 1672317503), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))));
            byte[] data3 = apduCommand.getData();
            Intrinsics.checkExpressionValueIsNotNull(data3, C0441.m1559040F040F040F("IA=??F<\u0010;87*6+s)%7#", (char) (C0419.m1520046D046D046D() ^ 402053488), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
            return sbAppend4.append(m709042A(data3)).toString();
        }
        ApduCommand responseCommand = SeosApduFactory.getResponseCommand(StatusWord.BYTES_REMAINING);
        Intrinsics.checkExpressionValueIsNotNull(responseCommand, C0441.m1557040F040F040F040F("&U\u0016%e&T\u00011h\b\u0017t!Rw6YO,z\u0019^\r<Q\u0018Loj-u\"@\u007f>^\u0003<^\u0018Nz.Xk", (char) (C0421.m1523046D046D046D046D() ^ (-2116079643)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079766)), (char) (C0418.m1516046D046D046D() ^ 1672317490)));
        if (m705042A042A(responseCommand, apduCommand)) {
            if (apduCommand.getLe() != null) {
                StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                string = String.format(C0441.m1559040F040F040F("-\u001e?uo_l\u0018i[bU\\`Z^V(\r\u0011O", (char) (C0420.m1522046D046D() ^ 831682944), (char) (C0419.m1520046D046D046D() ^ 402053595)), Arrays.copyOf(new Object[]{apduCommand.getLe()}, 1));
                Intrinsics.checkExpressionValueIsNotNull(string, C0441.m1559040F040F040F("A9O;\tH>LF\u000e4VUMSM\u0015NX\\XMa\u0016U_c_Th!\u0016!Ykan%", (char) (C0420.m1522046D046D() ^ 831682859), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
            }
            return strM1557040F040F040F040F + C0441.m1559040F040F040F(" =KuG9FB@>B3", (char) (C0419.m1520046D046D046D() ^ 402053385), (char) (C0418.m1516046D046D046D() ^ 1672317495)) + string;
        }
        ApduCommand apduCommandActivateAdfCommand = SeosApduFactory.activateAdfCommand(oid.seosData(), false);
        Intrinsics.checkExpressionValueIsNotNull(apduCommandActivateAdfCommand, C0441.m1557040F040F040F040F("v~})$56]'P~Q,\u0010>(c_\u0011sP\u0004g)\u0015-K;b2&\u000eFP\u000fbcx-dUOD5n[y3", (char) (C0420.m1522046D046D() ^ 831682964), (char) (C0418.m1516046D046D046D() ^ 1672317498), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
        if (m703042A042A042A(apduCommandActivateAdfCommand, apduCommand)) {
            StringBuilder sbAppend5 = new StringBuilder().append(strM1557040F040F040F040F).append(C0441.m1559040F040F040F("Xy\n}\ns\u0006u?_ab;\u0012\u0003\ro&TMG<!", (char) (C0418.m1516046D046D046D() ^ 1672317532), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
            byte[] data4 = apduCommand.getData();
            Intrinsics.checkExpressionValueIsNotNull(data4, C0441.m1559040F040F040F("ysquoxpF{z{pvm8ou\nw", (char) (C0418.m1516046D046D046D() ^ 1672317519), (char) (C0420.m1522046D046D() ^ 831682816)));
            return sbAppend5.append(m709042A(data4)).toString();
        }
        ApduCommand apduCommandActivateGlobal = SeosApduFactory.activateGlobal();
        Intrinsics.checkExpressionValueIsNotNull(apduCommandActivateGlobal, C0441.m1557040F040F040F040F("-.>2>(:*\u000b/1#!+ee", (char) (C0420.m1522046D046D() ^ 831682863), (char) (C0418.m1516046D046D046D() ^ 1672317489), (char) (C0419.m1520046D046D046D() ^ 402053593)));
        if (m703042A042A042A(apduCommandActivateGlobal, apduCommand)) {
            return GeneratedOutlineSupport.outline0(strM1557040F040F040F040F, C0441.m1557040F040F040F040F("%HZP^J^P\f425", (char) (C0419.m1520046D046D046D() ^ 402053544), (char) (C0421.m1523046D046D046D046D() ^ (-2116079798)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))));
        }
        ApduCommand apduCommandActivateGlobalOneTime = SeosApduFactory.activateGlobalOneTime();
        Intrinsics.checkExpressionValueIsNotNull(apduCommandActivateGlobalOneTime, C0441.m1559040F040F040F("DGUK]IYK2XXLP\\<\\XHZ_\\ \u001e", (char) (C0419.m1520046D046D046D() ^ 402053574), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))));
        if (m703042A042A042A(apduCommandActivateGlobalOneTime, apduCommand)) {
            return GeneratedOutlineSupport.outline0(strM1557040F040F040F040F, C0441.m1559040F040F040F("S\u001d`}#Z9#\bsn\u000f\u0017`w\r{j\b$V", (char) (C0421.m1523046D046D046D046D() ^ (-2116079664)), (char) (C0420.m1522046D046D() ^ 831682824)));
        }
        ApduCommand apduCommandDeactivateAdfCommand = SeosApduFactory.deactivateAdfCommand(oid.seosData(), false);
        Intrinsics.checkExpressionValueIsNotNull(apduCommandDeactivateAdfCommand, C0441.m1559040F040F040F("6612B6B,>.\t+,\b30/\".#e\u000f|\t}\b\u0005\u0016\u0005}w`%\u0016\u001f\"q\u000e \fQQSF\f\u0006\u0010\u0016\u0007I", (char) (C0421.m1523046D046D046D046D() ^ (-2116079736)), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
        if (m703042A042A042A(apduCommandDeactivateAdfCommand, apduCommand)) {
            StringBuilder sbAppend6 = new StringBuilder().append(strM1557040F040F040F040F).append(C0441.m1557040F040F040F040F("nw<d>\u001es\u0005`9>\bQ<``\u0019\fH*\"\u0003Ff\u0015", (char) (C0418.m1516046D046D046D() ^ 1672317597), (char) (C0420.m1522046D046D() ^ 831682872), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
            byte[] data5 = apduCommand.getData();
            Intrinsics.checkExpressionValueIsNotNull(data5, C0441.m1559040F040F040F("+%#')2*\u007f-,-\"0'q)';)", (char) (C0419.m1520046D046D046D() ^ 402053472), (char) (C0418.m1516046D046D046D() ^ 1672317501)));
            return sbAppend6.append(m709042A(data5)).toString();
        }
        ApduCommand apduCommandDeactivateGlobalCommand = SeosApduFactory.deactivateGlobalCommand();
        Intrinsics.checkExpressionValueIsNotNull(apduCommandDeactivateGlobalCommand, C0441.m1559040F040F040F("\u0013\u0013\u000e\u000f\u001f\u0013\u001f\t\u001b\u000bk\u0010\u0012\u0004\u0002\fa\r\n\t{\b|??", (char) (C0419.m1520046D046D046D() ^ 402053514), (char) (C0420.m1522046D046D() ^ 831682823)));
        if (m703042A042A042A(apduCommandDeactivateGlobalCommand, apduCommand)) {
            return GeneratedOutlineSupport.outline0(strM1557040F040F040F040F, C0441.m1559040F040F040F("e\u0006\u0005\u0006\u001a\u000e\u001e\b\u001e\u000eKqqr", (char) (C0418.m1516046D046D046D() ^ 1672317546), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
        }
        ApduCommand apduCommandAkeCommand = SeosApduFactory.akeCommand(b);
        Intrinsics.checkExpressionValueIsNotNull(apduCommandAkeCommand, C0441.m1557040F040F040F040F("|\u0015U\u00024|CE\u0019]#\u0015UwD\u0002;Js", (char) (C0419.m1520046D046D046D() ^ 402053432), (char) (C0420.m1522046D046D() ^ 831682870), (char) (C0418.m1516046D046D046D() ^ 1672317490)));
        if (m705042A042A(apduCommandAkeCommand, apduCommand)) {
            C0110 c0110M702040104010402 = m702040104010401(apduCommand);
            if (c0110M702040104010402 != null && c0110M702040104010402.m1640043E043E(new SeosTag(160)) && c0110M702040104010402.m1640043E043E(C0110.f4650447044704470447)) {
                byte[] bArrM1641043E043E = c0110M702040104010402.m1641043E043E(new SeosTag(160));
                byte[] bArrM1641043E043E2 = c0110M702040104010402.m1641043E043E(C0110.f4650447044704470447);
                StringBuilder sbOutline2 = GeneratedOutlineSupport.outline1(C0441.m1559040F040F040F("k\u000e/;<0,.'$6&_", (char) (C0421.m1523046D046D046D046D() ^ (-2116079684)), (char) (C0419.m1520046D046D046D() ^ 402053592)));
                String hex2 = HexUtils.toHex(bArrM1641043E043E);
                Intrinsics.checkExpressionValueIsNotNull(hex2, C0441.m1559040F040F040F("b#ONK8\u0012=\u0006u*", (char) (C0419.m1520046D046D046D() ^ 402053586), (char) (C0419.m1520046D046D046D() ^ 402053587)));
                if (hex2 == null) {
                    throw new TypeCastException(C0441.m1557040F040F040F040F("/7/0d)(679?k/3n32EGsIEvFHH\bJRJK\u007fU[SI\u0005PH^J\u0018WM[U\u001dCed\\b\\", (char) (C0421.m1523046D046D046D046D() ^ (-2116079760)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079668)), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
                }
                String strSubstring = hex2.substring(0, 16);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring, C0441.m1557040F040F040F040F("T\"\u0017\u0019$Q\u0014'T \u0018.\u001ag'\u001d+%l\u001354,2Ⅸ/5/p=?-?B\u0018>57K\u007ft;E<\"H?AU\u0007", (char) (C0420.m1522046D046D() ^ 831682992), (char) (C0419.m1520046D046D046D() ^ 402053537), (char) (C0419.m1520046D046D046D() ^ 402053595)));
                StringBuilder sbAppend7 = sbOutline2.append(strSubstring).append(C0441.m1559040F040F040F("RQP", (char) (C0418.m1516046D046D046D() ^ 1672317656), (char) (C0420.m1522046D046D() ^ 831682819))).append(C0441.m1557040F040F040F040F(".}\u0002mvrk'qj}=\"", (char) (C0421.m1523046D046D046D046D() ^ (-2116079872)), (char) (C0418.m1516046D046D046D() ^ 1672317560), (char) (C0418.m1516046D046D046D() ^ 1672317494)));
                String hex3 = HexUtils.toHex(bArrM1641043E043E2);
                Intrinsics.checkExpressionValueIsNotNull(hex3, C0441.m1559040F040F040F("y:#f4\u0010:2|ja=p\t\u0019*", (char) (C0421.m1523046D046D046D046D() ^ (-2116079719)), (char) (C0418.m1516046D046D046D() ^ 1672317500)));
                if (hex3 == null) {
                    throw new TypeCastException(C0441.m1557040F040F040F040F("\u0006\u0019lzf\t\u0013\\7H\b\u007f^ #\u0005? 95D[Ve~LG\u0017v,8HWl>?6_^2yRK\u00118m~D\u001ej}Q\u0003", (char) (C0418.m1516046D046D046D() ^ 1672317602), (char) (C0419.m1520046D046D046D() ^ 402053486), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
                }
                String strSubstring2 = hex3.substring(0, 16);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring2, C0441.m1557040F040F040F040F("\u001cgZZc\u000fO`\fUK_I\u0015RFRJ\u00104TQGK℀DH@\u007fJJ6FG\u001b?44Fxk08-\u00115**<k", (char) (C0420.m1522046D046D() ^ 831682824), (char) (C0421.m1523046D046D046D046D() ^ (-2116079649)), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
                string = sbAppend7.append(strSubstring2).append(C0441.m1557040F040F040F040F(";<=", (char) (C0419.m1520046D046D046D() ^ 402053481), (char) (C0419.m1520046D046D046D() ^ 402053379), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835)))).toString();
            }
            StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
            String str6 = String.format(C0441.m1559040F040F040F("\u00145d`7y1\u001d\u0006z$0\u0001p_@\u0012rSU%>\u001f<r\r\u00064-<\u0015} 1\u001dBh\u001fUT?&+8QMo3fV<k\u0017A ", (char) (C0418.m1516046D046D046D() ^ 1672317530), (char) (C0418.m1516046D046D046D() ^ 1672317489)), Arrays.copyOf(new Object[]{strM1557040F040F040F040F, string, Byte.valueOf(apduCommand.getHeader()[3])}, 3));
            Intrinsics.checkExpressionValueIsNotNull(str6, C0441.m1559040F040F040F("k?`ilM,(A>c%S>UVs\u001ckT\u0010N\u0006/\u0002%H\u000e\nM/K7O\u00074-<", (char) (C0418.m1516046D046D046D() ^ 1672317493), (char) (C0419.m1520046D046D046D() ^ 402053598)));
            return str6;
        }
        ApduCommand apduCommandGeneralAuthenticateEcc = SeosApduFactory.generalAuthenticateEcc(b);
        Intrinsics.checkExpressionValueIsNotNull(apduCommandGeneralAuthenticateEcc, C0441.m1559040F040F040F("\u0001}\u0006{\bu\u007fS\u0007\u0005ws{\u0001tmj|lKhg+MFY^PBB$", (char) (C0420.m1522046D046D() ^ 831682977), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
        if (m705042A042A(apduCommandGeneralAuthenticateEcc, apduCommand)) {
            C0110 c0110M702040104010403 = m702040104010401(apduCommand);
            if (c0110M702040104010403 != null) {
                if (c0110M702040104010403.m1640043E043E(C0110.f4650447044704470447)) {
                    StringBuilder sbOutline3 = GeneratedOutlineSupport.outline1(C0441.m1557040F040F040F040F("!\u0011P\u0016n\b[j>:O6N#\u001a\ns1\u001a\u0006O[$u?\u001b\u0014\u000bk!", (char) (C0420.m1522046D046D() ^ 831682879), (char) (C0420.m1522046D046D() ^ 831683037), (char) (C0420.m1522046D046D() ^ 831682821)));
                    String hex4 = HexUtils.toHex(c0110M702040104010403.m1641043E043E(C0110.f4650447044704470447));
                    Intrinsics.checkExpressionValueIsNotNull(hex4, C0441.m1557040F040F040F040F("qmGey*wirvsi}o9sr\u0003R\u007f\u007f\u0007x\u0003\n>Z`Zfgaked\u007fucjMN", (char) (C0419.m1520046D046D046D() ^ 402053591), (char) (C0420.m1522046D046D() ^ 831683055), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
                    if (hex4 == null) {
                        throw new TypeCastException(C0441.m1559040F040F040F("\u0005\r\u0001\u00022vq\u007f\r\u000f\u0011=|\u00018|gzx%vr o}}9{\u007fwt)+1%\u001bR\u001e\u0012( m)\u001f)#f\r\u001b\u001a\u000e\u0014\n", (char) (C0419.m1520046D046D046D() ^ 402053581), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
                    }
                    String strSubstring3 = hex4.substring(0, 16);
                    Intrinsics.checkExpressionValueIsNotNull(strSubstring3, C0441.m1557040F040F040F040F("\u000eD( [A9u]Wq\u001b\u00179\u00030\u00129H\b\u000e\u0004xg훍9\u007fN%fkPaaB\u0017\t\u0004v\u0004ZRv\u000ff}\u000bu9&", (char) (C0418.m1516046D046D046D() ^ 1672317497), (char) (C0420.m1522046D046D() ^ 831682914), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))));
                    sbAppend2 = sbOutline3.append(strSubstring3);
                    cM1522046D046D3 = (char) (C0421.m1523046D046D046D046D() ^ (-2116079714));
                    cM1516046D046D046D2 = (char) (C0421.m1523046D046D046D046D() ^ (-2116079751));
                    cM1520046D046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317494);
                    str2 = "\u0015\u0014\u0013";
                } else if (c0110M702040104010403.m1640043E043E(C0110.f4620447044704470447)) {
                    StringBuilder sbOutline4 = GeneratedOutlineSupport.outline1(C0441.m1559040F040F040F("\u001e%.*,\"2\u0017;cWekadTR\rOP\\]QMOHEWG\u001b\u007f", (char) (C0421.m1523046D046D046D046D() ^ (-2116079729)), (char) (C0419.m1520046D046D046D() ^ 402053599)));
                    String hex5 = HexUtils.toHex(c0110M702040104010403.m1641043E043E(C0110.f4620447044704470447));
                    Intrinsics.checkExpressionValueIsNotNull(hex5, C0441.m1559040F040F040F("{wQo\u00044\u0002s|\u0001}s\byC}|\r\\\n\n\u0011\u0003\r\u0014Hfpfv~v{mm\nnq\u007f\u0003xvzut\tz_`", (char) (C0418.m1516046D046D046D() ^ 1672317618), (char) (C0419.m1520046D046D046D() ^ 402053593)));
                    if (hex5 == null) {
                        throw new TypeCastException(C0441.m1559040F040F040F("oOXt`F,\u001aJ{\u0007LC8\u0007h))r\u0002\u0017^1{\r$\u0005\t\u001eGo?\u0004g\u00058[}_~a\u0017\n|$-]SR-sCd", (char) (C0420.m1522046D046D() ^ 831682944), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))));
                    }
                    String strSubstring4 = hex5.substring(0, 16);
                    Intrinsics.checkExpressionValueIsNotNull(strSubstring4, C0441.m1557040F040F040F040F("L\u0018\u000b\u000b\u0014?\u007f\u0011<\u0006{\u0010yE\u0003v\u0003z@d\u0005\u0002w{ᾳtxp0zzfvwKoddv)\u001c`h]AeZZl\u001c", (char) (C0421.m1523046D046D046D046D() ^ (-2116079639)), (char) (C0419.m1520046D046D046D() ^ 402053546), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
                    sbAppend2 = sbOutline4.append(strSubstring4);
                    cM1522046D046D3 = (char) (C0420.m1522046D046D() ^ 831682984);
                    cM1516046D046D046D2 = (char) (C0418.m1516046D046D046D() ^ 1672317443);
                    cM1520046D046D046D = (char) (C0419.m1520046D046D046D() ^ 402053599);
                    str2 = " !\"";
                }
                string = sbAppend2.append(C0441.m1557040F040F040F040F(str2, cM1522046D046D3, cM1516046D046D046D2, cM1520046D046D046D)).toString();
            }
            StringCompanionObject stringCompanionObject5 = StringCompanionObject.INSTANCE;
            String str7 = String.format(C0441.m1557040F040F040F040F(" m@]e[gU_\u00122ecVRZ_SLI[K\u0005%.'\u0006S~)BU-??\u0012vz\u0005\u0006+", (char) (C0418.m1516046D046D046D() ^ 1672317656), (char) (C0419.m1520046D046D046D() ^ 402053453), (char) (C0419.m1520046D046D046D() ^ 402053593)), Arrays.copyOf(new Object[]{strM1557040F040F040F040F, string, Byte.valueOf(apduCommand.getHeader()[3])}, 3));
            Intrinsics.checkExpressionValueIsNotNull(str7, C0441.m1557040F040F040F040F(";3I5\u0003B8F@\b.POGMG\u000fHRVRG[\u0010OY]YNb\u001b\u0010\u001bSe[h\u001f", (char) (C0421.m1523046D046D046D046D() ^ (-2116079684)), (char) (C0419.m1520046D046D046D() ^ 402053613), (char) (C0419.m1520046D046D046D() ^ 402053595)));
            return str7;
        }
        ApduCommand apduCommandGeneralAuthenticateEccTerminalMode = SeosApduFactory.generalAuthenticateEccTerminalMode(b);
        Intrinsics.checkExpressionValueIsNotNull(apduCommandGeneralAuthenticateEccTerminalMode, C0441.m1557040F040F040F040F("UT^VdT`6kk`^hoe`_seFefXjxtqwkwY|rt8\\Wlsg[]A", (char) (C0421.m1523046D046D046D046D() ^ (-2116079772)), (char) (C0418.m1516046D046D046D() ^ 1672317599), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
        if (!m705042A042A(apduCommandGeneralAuthenticateEccTerminalMode, apduCommand)) {
            ApduCommand apduCommandAdminSelectAdfCommand = SeosApduFactory.adminSelectAdfCommand(bArr);
            Intrinsics.checkExpressionValueIsNotNull(apduCommandAdminSelectAdfCommand, C0441.m1557040F040F040F040F("\"9\u0015sR\u001d\u0016\b\u007f\u0017a;R)FTx7\u001c~|O`\fe\u0004Lo\u0012<(", (char) (C0420.m1522046D046D() ^ 831683038), (char) (C0419.m1520046D046D046D() ^ 402053601), (char) (C0420.m1522046D046D() ^ 831682821)));
            if (m705042A042A(apduCommandAdminSelectAdfCommand, apduCommand)) {
                StringBuilder sbAppend8 = new StringBuilder().append(strM1557040F040F040F040F).append(C0441.m1559040F040F040F("Przuy*\\mskhx#CEF\u001f`v\u001cJC=\u001fj\u0016", (char) (C0418.m1516046D046D046D() ^ 1672317645), (char) (C0419.m1520046D046D046D() ^ 402053599)));
                byte[] data6 = apduCommand.getData();
                Intrinsics.checkExpressionValueIsNotNull(data6, C0441.m1557040F040F040F040F("4@Odv\u0011\u001a\u0002@Pag\u0007\u0010k4Cgf", (char) (C0421.m1523046D046D046D046D() ^ (-2116079772)), (char) (C0419.m1520046D046D046D() ^ 402053431), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
                return sbAppend8.append(m709042A(data6)).toString();
            }
            ApduCommand apduCommandClearFileSystemCommand = SeosApduFactory.clearFileSystemCommand();
            Intrinsics.checkExpressionValueIsNotNull(apduCommandClearFileSystemCommand, C0441.m1557040F040F040F040F("c\u000b&Dwm3Xs\u007fHd\b\u001bE=\f(J`\u0010(\u000e1", (char) (C0419.m1520046D046D046D() ^ 402053413), (char) (C0421.m1523046D046D046D046D() ^ (-2116079675)), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
            if (m705042A042A(apduCommandClearFileSystemCommand, apduCommand)) {
                return GeneratedOutlineSupport.outline0(strM1557040F040F040F040F, C0441.m1557040F040F040F040F("r\u001d\u0017\u0014&T\u001c $\u001e-4/1#,", (char) (C0421.m1523046D046D046D046D() ^ (-2116079806)), (char) (C0420.m1522046D046D() ^ 831682999), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
            }
            ApduCommand apduCommandInitializeFileSystemCommand = SeosApduFactory.initializeFileSystemCommand(new byte[0]);
            Intrinsics.checkExpressionValueIsNotNull(apduCommandInitializeFileSystemCommand, C0441.m1559040F040F040F("VZT^RISO_I)KME2WPP@G\u001cGDC6B7y\u0013IC3\u000e>=+Bovnm", (char) (C0418.m1516046D046D046D() ^ 1672317551), (char) (C0419.m1520046D046D046D() ^ 402053599)));
            return m705042A042A(apduCommandInitializeFileSystemCommand, apduCommand) ? strM1557040F040F040F040F + C0441.m1557040F040F040F040F("|!\u001b%\u0019\u0010\u001a\u0016&\u0010I\u000f\u0011\u0013\u000b\u0018\u001d\u0016\u0016\u0006\rL=l|\rz\u0006|\u000bz\u0007\u0007L1", (char) (C0421.m1523046D046D046D046D() ^ (-2116079862)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079816)), (char) (C0420.m1522046D046D() ^ 831682818)) + HexUtils.toHex(apduCommand.getData()) : strM1557040F040F040F040F + C0441.m1557040F040F040F040F("~\u0017\u0013\u0015\u0015\u001c\u0012B\u0005\u0010\r\f~\u000b\u007fT9", (char) (C0418.m1516046D046D046D() ^ 1672317519), (char) (C0421.m1523046D046D046D046D() ^ (-2116079743)), (char) (C0420.m1522046D046D() ^ 831682817)) + apduCommand.toHexString();
        }
        C0110 c0110M702040104010404 = m702040104010401(apduCommand);
        if (c0110M702040104010404 != null) {
            if (Intrinsics.areEqual(C0441.m1559040F040F040F("\u001b(\u0016\u0019 \u001a\u001a\u001b", (char) (C0420.m1522046D046D() ^ 831683056), (char) (C0418.m1516046D046D046D() ^ 1672317490)), HexUtils.toHex(apduCommand.getData()))) {
                string = C0441.m1559040F040F040F("W`jinew^\u00033'$8*e,81/81?/;o<7LD6?I", (char) (C0418.m1516046D046D046D() ^ 1672317523), (char) (C0418.m1516046D046D046D() ^ 1672317501));
            } else {
                if (c0110M702040104010404.m1640043E043E(C0110.f4650447044704470447)) {
                    StringBuilder sbOutline5 = GeneratedOutlineSupport.outline1(C0441.m1557040F040F040F040F("\u000b\u0014\u001f\u001d\"\u0019+\u00126UgZ\u0017]ib`ibp`l!rxfqoj(to\u0005F-", (char) (C0418.m1516046D046D046D() ^ 1672317447), (char) (C0418.m1516046D046D046D() ^ 1672317564), (char) (C0419.m1520046D046D046D() ^ 402053599)));
                    String hex6 = HexUtils.toHex(c0110M702040104010404.m1641043E043E(C0110.f4650447044704470447));
                    Intrinsics.checkExpressionValueIsNotNull(hex6, C0441.m1559040F040F040F("Nvs2g\\\u000fQ-=Qn1\u0016|]\u0001$\u001cb%d}\r6\u0018\u0017t99\u001f~Y7U(\bRqGE", (char) (C0419.m1520046D046D046D() ^ 402053576), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827))));
                    if (hex6 == null) {
                        throw new TypeCastException(C0441.m1557040F040F040F040F(",2('Y\u001c\u0019%$$(R\u0014\u0016O\u0012\u000f  J\u001e\u0018G\u0015\u0015\u0013P\u0011\u0017\r\f>\u0012\u0016\f\u007f9\u0003x\rvB\u007fs\u007fw=a\u0002~txp", (char) (C0418.m1516046D046D046D() ^ 1672317628), (char) (C0418.m1516046D046D046D() ^ 1672317580), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))));
                    }
                    String strSubstring5 = hex6.substring(0, 16);
                    Intrinsics.checkExpressionValueIsNotNull(strSubstring5, C0441.m1559040F040F040F("n:--6a\"3^(\u001e2\u001cg%\u0019%\u001db\u0007'$\u001a\u001eὖ\u0017\u001b\u0013R\u001d\u001d\t\u0019\u001am\u0012\u0007\u0007\u0019K>\u0003\u000b\u007fc\b||\u000f>", (char) (C0421.m1523046D046D046D046D() ^ (-2116079715)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
                    sbAppend = sbOutline5.append(strSubstring5);
                    strM1559040F040F040F = C0441.m1557040F040F040F040F("}~\u007f", (char) (C0418.m1516046D046D046D() ^ 1672317671), (char) (C0418.m1516046D046D046D() ^ 1672317489), (char) (C0419.m1520046D046D046D() ^ 402053599));
                } else if (c0110M702040104010404.m1640043E043E(C0110.f4620447044704470447)) {
                    StringBuilder sbOutline6 = GeneratedOutlineSupport.outline1(C0441.m1559040F040F040F("4n,D`)\nH2ob\u0014g00\b=\u0003npFhy=0\u0015u\u0019\u007fq;\u001e\u0015hC_", (char) (C0420.m1522046D046D() ^ 831682963), (char) (C0420.m1522046D046D() ^ 831682821)));
                    String hex7 = HexUtils.toHex(c0110M702040104010404.m1641043E043E(C0110.f4620447044704470447));
                    Intrinsics.checkExpressionValueIsNotNull(hex7, C0441.m1559040F040F040F("ea;Ym\u001ek]fjg]qc-gfvFsszlv}2PZP`h`eWWsX[ilb`d_^rdIJ", (char) (C0420.m1522046D046D() ^ 831683065), (char) (C0419.m1520046D046D046D() ^ 402053586)));
                    if (hex7 == null) {
                        throw new TypeCastException(C0441.m1559040F040F040F("lrlk\u001a\\]iddl\u0017TV\u0014VO`d\u000f^X\fYUS\u0015UWMP\u0003RVPDyC=Q7\u0003D8@8\u0002&B?9=1", (char) (C0418.m1516046D046D046D() ^ 1672317513), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
                    }
                    String strSubstring6 = hex7.substring(0, 16);
                    Intrinsics.checkExpressionValueIsNotNull(strSubstring6, C0441.m1557040F040F040F040F("C6\u0017|evd]f\u0016y5|.[5\u001f>q{y^\u0002k᠒*\u001c;X\tvJ8^\",~d&>\u000f;1K\u000f\u0019{aS(", (char) (C0421.m1523046D046D046D046D() ^ (-2116079807)), (char) (C0418.m1516046D046D046D() ^ 1672317550), (char) (C0420.m1522046D046D() ^ 831682822)));
                    sbAppend = sbOutline6.append(strSubstring6);
                    strM1559040F040F040F = C0441.m1559040F040F040F("$%&", (char) (C0421.m1523046D046D046D046D() ^ (-2116079663)), (char) (C0418.m1516046D046D046D() ^ 1672317493));
                }
                string = sbAppend.append(strM1559040F040F040F).toString();
            }
        }
        StringCompanionObject stringCompanionObject6 = StringCompanionObject.INSTANCE;
        String str8 = String.format(C0441.m1557040F040F040F040F("CBL\u0007\u0018UH\nE9X+XP?l\u0011\u0006Y!k @xk^=`g(\u0007\"U\u0007\u0002+\u001bi\u0012\u001e:6z{\u001f\u001b\u0015r8I", (char) (C0420.m1522046D046D() ^ 831682846), (char) (C0418.m1516046D046D046D() ^ 1672317514), (char) (C0419.m1520046D046D046D() ^ 402053592)), Arrays.copyOf(new Object[]{strM1557040F040F040F040F, string, Byte.valueOf(apduCommand.getHeader()[3])}, 3));
        Intrinsics.checkExpressionValueIsNotNull(str8, C0441.m1559040F040F040F("yo\u0004m9vjvn4Xxukog-dlnh[m ]egaTf\u001d\u0010\u0019O_S^\u0013", (char) (C0421.m1523046D046D046D046D() ^ (-2116079670)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
        return str8;
    }

    @JvmStatic
    /* JADX INFO: renamed from: Ё0401Ё0401040104010401, reason: contains not printable characters */
    public static final String m69604010401040104010401(byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(bArr, C0441.m1559040F040F040F("(6)9", (char) (C0419.m1520046D046D046D() ^ 402053511), (char) (C0419.m1520046D046D046D() ^ 402053592)));
        try {
            return m7010401040104010401(new ApduResult(bArr));
        } catch (Exception e) {
            HexUtils.toHex(bArr);
            return C0441.m1559040F040F040F("\u0011\u000f\u0014=i&\u000eD'\u001f\u001ay", (char) (C0420.m1522046D046D() ^ 831682891), (char) (C0418.m1516046D046D046D() ^ 1672317489)) + C0094.m656047C047C047C047C(e) + C0441.m1557040F040F040F040F("/\by{\u007fy5\u0007x\u000b\r\u0004\n\u0004=", (char) (C0420.m1522046D046D() ^ 831682932), (char) (C0419.m1520046D046D046D() ^ 402053566), (char) (C0420.m1522046D046D() ^ 831682820)) + HexUtils.toHex(bArr) + C0441.m1557040F040F040F040F("t<FJxFJC", (char) (C0419.m1520046D046D046D() ^ 402053534), (char) (C0420.m1522046D046D() ^ 831682928), (char) (C0420.m1522046D046D() ^ 831682820));
        }
    }

    @JvmStatic
    /* JADX INFO: renamed from: Ё0401ЁЁ040104010401, reason: contains not printable characters */
    public static final String m6970401040104010401(ApduCommand apduCommand) {
        Intrinsics.checkParameterIsNotNull(apduCommand, C0441.m1557040F040F040F040F("umikkrh<gdcVbW", (char) (C0421.m1523046D046D046D046D() ^ (-2116079801)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079687)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))));
        try {
            return f44904120412041204120412.m69504010401040104010401(apduCommand);
        } catch (Exception e) {
            apduCommand.toHexString();
            return C0441.m1559040F040F040F(";cWbg_dT`RP\u000b", (char) (C0420.m1522046D046D() ^ 831682948), (char) (C0420.m1522046D046D() ^ 831682819)) + C0094.m656047C047C047C047C(e) + C0441.m1559040F040F040F("\u00026rQJfKIl_S5thp=\u000e6", (char) (C0420.m1522046D046D() ^ 831682913), (char) (C0420.m1522046D046D() ^ 831682821)) + apduCommand.toHexString() + C0441.m1557040F040F040F040F("%\u0017W\u0012zn)\\", (char) (C0420.m1522046D046D() ^ 831683065), (char) (C0421.m1523046D046D046D046D() ^ (-2116079725)), (char) (C0419.m1520046D046D046D() ^ 402053597));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX INFO: renamed from: ЁЁ04010401040104010401, reason: contains not printable characters */
    private final String m69804010401040104010401(ApduResult apduResult) throws TypeCastException {
        String str;
        if (apduResult.hasData()) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format(C0441.m1557040F040F040F040F("\u001a\nt|fc~.\u0018'F!FnI>G\u0005t\f", (char) (C0418.m1516046D046D046D() ^ 1672317495), (char) (C0419.m1520046D046D046D() ^ 402053404), (char) (C0418.m1516046D046D046D() ^ 1672317489)), Arrays.copyOf(new Object[]{Integer.valueOf(apduResult.data().length)}, 1));
            Intrinsics.checkExpressionValueIsNotNull(str, C0441.m1557040F040F040F040F("_WmY'f\\jd,Rtskqk3lvzvk\u007f4s}\u0002}r\u0007?4?w\n\u007f\rC", (char) (C0420.m1522046D046D() ^ 831682891), (char) (C0421.m1523046D046D046D046D() ^ (-2116079757)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))));
        } else {
            str = "";
        }
        String string = apduResult.status().toString();
        StringBuilder sb = new StringBuilder();
        Intrinsics.checkExpressionValueIsNotNull(string, C0441.m1559040F040F040F("Yc", (char) (C0420.m1522046D046D() ^ 831682959), (char) (C0420.m1522046D046D() ^ 831682823)));
        int iIndexOf$default = StringsKt.indexOf$default(string, C0441.m1559040F040F040F("o", (char) (C0421.m1523046D046D046D046D() ^ (-2116079645)), (char) (C0419.m1520046D046D046D() ^ 402053593)), 0, false, 6, (Object) null);
        int iIndexOf$default2 = StringsKt.indexOf$default(string, C0441.m1559040F040F040F("k", (char) (C0418.m1516046D046D046D() ^ 1672317685), (char) (C0420.m1522046D046D() ^ 831682821)), 0, false, 6, (Object) null);
        if (string == null) {
            throw new TypeCastException(C0441.m1559040F040F040F("8@89m21?@BHt8<w<;NP|RN\u007fOQQ\u0011S[ST\t^d\\R\u000eYQgS!`Vd^&Lnmeke", (char) (C0418.m1516046D046D046D() ^ 1672317565), (char) (C0419.m1520046D046D046D() ^ 402053593)));
        }
        String strSubstring = string.substring(iIndexOf$default, iIndexOf$default2);
        Intrinsics.checkExpressionValueIsNotNull(strSubstring, C0441.m1559040F040F040F("0LBg2\u0003,/\u000e\tXQ\fL\te8)9T9\u0015oz켉+\u0014Br\u0012tI,\u0016,\tjEU\u001d\u000b*Z@\u00190>l0\u0006", (char) (C0421.m1523046D046D046D046D() ^ (-2116079778)), (char) (C0420.m1522046D046D() ^ 831682824)));
        return GeneratedOutlineSupport.outline0(sb.append(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(strSubstring, C0441.m1557040F040F040F040F("\u0004", (char) (C0420.m1522046D046D() ^ 831682979), (char) (C0421.m1523046D046D046D046D() ^ (-2116079849)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))), "", false, 4, (Object) null), C0441.m1559040F040F040F("<", (char) (C0419.m1520046D046D046D() ^ 402053504), (char) (C0418.m1516046D046D046D() ^ 1672317501)), "", false, 4, (Object) null), C0441.m1559040F040F040F("\f,_\u0004,++-", (char) (C0418.m1516046D046D046D() ^ 1672317449), (char) (C0418.m1516046D046D046D() ^ 1672317493)), C0441.m1559040F040F040F("da", (char) (C0418.m1516046D046D046D() ^ 1672317566), (char) (C0419.m1520046D046D046D() ^ 402053597)), false, 4, (Object) null)).append(C0441.m1557040F040F040F040F("h\r", (char) (C0421.m1523046D046D046D046D() ^ (-2116079763)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079769)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834)))).append(apduResult.status().toHexString()).append(C0441.m1557040F040F040F040F("~", (char) (C0418.m1516046D046D046D() ^ 1672317670), (char) (C0419.m1520046D046D046D() ^ 402053466), (char) (C0420.m1522046D046D() ^ 831682816))).toString(), str);
    }

    /* JADX INFO: renamed from: ЁЁ04010401Ё04010401, reason: contains not printable characters */
    public static final /* synthetic */ Logger m6990401040104010401(C0103 c0103) {
        return f454041204120412;
    }

    @JvmStatic
    /* JADX INFO: renamed from: ЁЁ0401Ё040104010401, reason: contains not printable characters */
    public static final String m7000401040104010401(byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(bArr, C0441.m1559040F040F040F("\n\u0018\u000b\u001b", (char) (C0421.m1523046D046D046D046D() ^ (-2116079629)), (char) (C0419.m1520046D046D046D() ^ 402053596)));
        try {
            ApduCommand apduCommand = ApduCommand.parse(bArr);
            Intrinsics.checkExpressionValueIsNotNull(apduCommand, C0441.m1559040F040F040F("m\u001e\u0013%s! !\u0016$\u001be)\u001b-/\"e 0%7k", (char) (C0420.m1522046D046D() ^ 831682987), (char) (C0420.m1522046D046D() ^ 831682818)));
            return m6970401040104010401(apduCommand);
        } catch (Exception e) {
            HexUtils.toHex(bArr);
            return C0441.m1559040F040F040F("?i[hsmpbdXT\u0011", (char) (C0418.m1516046D046D046D() ^ 1672317617), (char) (C0420.m1522046D046D() ^ 831682816)) + C0094.m656047C047C047C047C(e) + C0441.m1559040F040F040F("ts\u0017;V\u001d'o\f\\[s(\u001bk", (char) (C0421.m1523046D046D046D046D() ^ (-2116079760)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827))) + HexUtils.toHex(bArr) + C0441.m1557040F040F040F040F(",qy{(sul", (char) (C0419.m1520046D046D046D() ^ 402053586), (char) (C0418.m1516046D046D046D() ^ 1672317600), (char) (C0420.m1522046D046D() ^ 831682817));
        }
    }

    @JvmStatic
    /* JADX INFO: renamed from: ЁЁЁ0401040104010401, reason: contains not printable characters */
    public static final String m7010401040104010401(ApduResult apduResult) {
        Intrinsics.checkParameterIsNotNull(apduResult, C0441.m1557040F040F040F040F("\u000e\b\u0006\n\f\u0015\rq\u0006\u0015\u0013\u0013\u0013\u0019\f", (char) (C0419.m1520046D046D046D() ^ 402053625), (char) (C0420.m1522046D046D() ^ 831682933), (char) (C0419.m1520046D046D046D() ^ 402053595)));
        try {
            return f44904120412041204120412.m69804010401040104010401(apduResult);
        } catch (Exception e) {
            return GeneratedOutlineSupport.outline1(C0441.m1559040F040F040F("\u00071'4;5<.<00l", (char) (C0419.m1520046D046D046D() ^ 402053380), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837)))).append(C0094.m656047C047C047C047C(e)).append(C0441.m1557040F040F040F040F("X\u0014#O2Wy\u001bQP0B\fZj4c>8_#\u00157\u0014?D`?J\u0016Oy", (char) (C0418.m1516046D046D046D() ^ 1672317654), (char) (C0419.m1520046D046D046D() ^ 402053547), (char) (C0418.m1516046D046D046D() ^ 1672317489))).toString();
        }
    }

    /* JADX INFO: renamed from: ЁЁЁЁ040104010401, reason: contains not printable characters */
    private final C0110 m702040104010401(ApduCommand apduCommand) {
        if (!m704042A042A(apduCommand)) {
            return null;
        }
        try {
            return C0110.m720047C047C047C047C(apduCommand.getData());
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: Ъ042A042A042AЪЪЪ, reason: contains not printable characters */
    private final boolean m703042A042A042A(ApduCommand apduCommand, ApduCommand apduCommand2) {
        ApduCommand apduCommandCopyWithoutData = apduCommand.copyWithoutData(apduCommand2.usesSecureMessaging(), apduCommand2.isChained());
        Intrinsics.checkExpressionValueIsNotNull(apduCommandCopyWithoutData, C0441.m1559040F040F040F("ACCJ@\u0014?<;.:/w,77?\u001c-7*053ῤ2*&((/%x$! \u0013\u001f\u0014\\\u0017 n\u0013\u000b\u0012\u0016\f\nM", (char) (C0421.m1523046D046D046D046D() ^ (-2116079829)), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
        return Arrays.equals(apduCommand2.getHeader(), apduCommandCopyWithoutData.getHeader());
    }

    /* JADX INFO: renamed from: Ъ042A042AЪЪЪЪ, reason: contains not printable characters */
    private final boolean m704042A042A(ApduCommand apduCommand) {
        if (apduCommand.getData() != null) {
            byte[] data = apduCommand.getData();
            Intrinsics.checkExpressionValueIsNotNull(data, C0441.m1559040F040F040F("0*(,.7/\u0005212'5,v.,@.", (char) (C0421.m1523046D046D046D046D() ^ (-2116079678)), (char) (C0418.m1516046D046D046D() ^ 1672317501)));
            if (!(data.length == 0)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Ъ042AЪ042AЪЪЪ, reason: contains not printable characters */
    private final boolean m705042A042A(ApduCommand apduCommand, ApduCommand apduCommand2) {
        ApduCommand apduCommandCopyWithoutData = apduCommand.copyWithoutData(apduCommand2.usesSecureMessaging(), apduCommand2.isChained());
        Intrinsics.checkExpressionValueIsNotNull(apduCommandCopyWithoutData, C0441.m1557040F040F040F040F("\u0002+.\u000b$~{ 2j\u001a&0\f*o\u000b\u000fa\u0003\u0019d|\"࿅y\u0015fk\u0013kh\u0010``7K^'\u0015b3#^\u001aF]\u001b*\u0015", (char) (C0419.m1520046D046D046D() ^ 402053554), (char) (C0421.m1523046D046D046D046D() ^ (-2116079730)), (char) (C0418.m1516046D046D046D() ^ 1672317490)));
        byte[] header = apduCommandCopyWithoutData.getHeader();
        byte[] header2 = apduCommand2.getHeader();
        if (Arrays.equals(header2, header)) {
            return true;
        }
        return Arrays.equals(new byte[]{header[0], header[1], header[2]}, new byte[]{header2[0], header2[1], header2[2]});
    }

    /* JADX INFO: renamed from: Ъ042AЪЪЪЪЪ, reason: contains not printable characters */
    private final String m706042A(ApduCommand apduCommand) {
        SeosObject seosObjectM708042A = m708042A(apduCommand);
        if (seosObjectM708042A == null) {
            return "";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(C0441.m1559040F040F040F("UAF}\u0002\f\r2x<8J6\u000ervD", (char) (C0419.m1520046D046D046D() ^ 402053524), (char) (C0419.m1520046D046D046D() ^ 402053592)), Arrays.copyOf(new Object[]{Integer.valueOf(seosObjectM708042A.seosTag().tag()), HexUtils.toHex(seosObjectM708042A.seosData())}, 2));
        Intrinsics.checkExpressionValueIsNotNull(str, C0441.m1559040F040F040F("1)?+x8.<6}$FE=C=\u0005>HLH=Q\u0006EOSODX\u0011\u0006\u0011I[Q^\u0015", (char) (C0420.m1522046D046D() ^ 831682851), (char) (C0418.m1516046D046D046D() ^ 1672317490)));
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ЪЪ042A042AЪЪЪ, reason: contains not printable characters */
    public final String m707042A042A(Oid oid) {
        ASN1ObjectIdentifier aSN1ObjectIdentifier = ASN1ObjectIdentifier.getInstance(oid.tlvEncode());
        Intrinsics.checkExpressionValueIsNotNull(aSN1ObjectIdentifier, C0441.m1557040F040F040F040F("p\u0004\u007fc\u0003\u0017 \u001c\u001b-\u0003\u001f!+2(&*'5q,+;\u00117=?-;14w@;7\u0002IBM\u001dG=J@B\u0006\b\t", (char) (C0419.m1520046D046D046D() ^ 402053413), (char) (C0419.m1520046D046D046D() ^ 402053493), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))));
        String id = aSN1ObjectIdentifier.getId();
        Intrinsics.checkExpressionValueIsNotNull(id, C0441.m1557040F040F040F040F("\u0003\u0014\u000eo\r\u001f& \u001d-\u0001\u001b\u001b#(\u001c\u0018\u001a\u0015![\u0014\u0011\u001fῐ\u001d\t\u0015\t\nK\u0012\u000b\u0005M\u0013\n\u0013`\t|\b{{==<@zt", (char) (C0419.m1520046D046D046D() ^ 402053504), (char) (C0419.m1520046D046D046D() ^ 402053574), (char) (C0420.m1522046D046D() ^ 831682817)));
        return id;
    }

    /* JADX INFO: renamed from: ЪЪ042AЪЪЪЪ, reason: contains not printable characters */
    private final SeosObject m708042A(ApduCommand apduCommand) {
        if (!m704042A042A(apduCommand)) {
            return null;
        }
        try {
            return new SeosInputStream(apduCommand.getData()).readObject();
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ЪЪЪ042AЪЪЪ, reason: contains not printable characters */
    private final String m709042A(byte[] bArr) {
        try {
            return SequencesKt.joinToString$default(SequencesKt.mapNotNull(SequencesKt.generateSequence(new C0104(new SeosInputStream(bArr))), C0105.f45704120412041204120412), C0441.m1559040F040F040F("\u0018", (char) (C0420.m1522046D046D() ^ 831682843), (char) (C0419.m1520046D046D046D() ^ 402053593)), (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        } catch (IOException unused) {
            return C0441.m1557040F040F040F040F("\u0005|nnwo)|v&ueuuf", (char) (C0419.m1520046D046D046D() ^ 402053505), (char) (C0421.m1523046D046D046D046D() ^ (-2116079821)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833)));
        }
    }
}
