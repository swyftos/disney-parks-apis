package p000;

import android.content.SharedPreferences;
import android.security.keystore.KeyGenParameterSpec;
import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕόόϕόϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0522 extends AbstractC0513 {

    /* JADX INFO: renamed from: Є040404040404Є04040404, reason: contains not printable characters */
    public static int f243804040404040404040404 = 2;

    /* JADX INFO: renamed from: Є0404Є0404Є04040404, reason: contains not printable characters */
    public static int f24390404040404040404 = 63;

    /* JADX INFO: renamed from: Є0404ЄЄ040404040404, reason: contains not printable characters */
    public static int f24400404040404040404 = 0;

    /* JADX INFO: renamed from: ЄЄ04040404Є04040404, reason: contains not printable characters */
    public static int f24410404040404040404 = 1;

    /* JADX INFO: renamed from: ю044Eю044Eю044E044E, reason: contains not printable characters */
    private static final int f2443044E044E044E044E = 128;

    /* JADX INFO: renamed from: юю044Eюю044E044E, reason: contains not printable characters */
    private static final Lazy f2445044E044E044E;

    /* JADX INFO: renamed from: ю044E044E044Eю044E044E, reason: contains not printable characters */
    private final Logger f2447044E044E044E044E044E;

    /* JADX INFO: renamed from: ю044Eюю044E044E044E, reason: contains not printable characters */
    private final int f2448044E044E044E044E;

    /* JADX INFO: renamed from: юю044Eю044E044E044E, reason: contains not printable characters */
    private final SharedPreferences f2449044E044E044E044E;

    /* JADX INFO: renamed from: юююю044E044E044E, reason: contains not printable characters */
    private final List<C0523> f2450044E044E044E;

    /* JADX INFO: renamed from: ю044E044Eюю044E044E, reason: contains not printable characters */
    private static final String f2442044E044E044E044E = C0441.m1559040F040F040F("*XO^\\WS;VkFhdh\\", (char) (C0419.m1520046D046D046D() ^ 402053615), (char) (C0420.m1522046D046D() ^ 831682822));

    /* JADX INFO: renamed from: ююю044Eю044E044E, reason: contains not printable characters */
    private static final String f2446044E044E044E = C0441.m1559040F040F040F("hm|Ynnp]\u007f{t\u0006j\u0005\u0017\u001b\u001c\"(\"", (char) (C0419.m1520046D046D046D() ^ 402053628), (char) (C0419.m1520046D046D046D() ^ 402053593));

    /* JADX INFO: renamed from: юю044E044Eю044E044E, reason: contains not printable characters */
    public static final C0524 f2444044E044E044E044E = new C0524(null);

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕόόϕόϕ$όόϕόϕόϕ, reason: contains not printable characters */
    public static final class C0523 {

        /* JADX INFO: renamed from: Є0404Є0404040404040404, reason: contains not printable characters */
        public static int f245104040404040404040404 = 0;

        /* JADX INFO: renamed from: ЄЄЄ0404040404040404, reason: contains not printable characters */
        public static int f24520404040404040404 = 20;

        /* JADX INFO: renamed from: Љ04090409ЉЉЉЉ, reason: contains not printable characters */
        public static int f245304090409 = 1;

        /* JADX INFO: renamed from: Љ0409ЉЉЉЉЉ, reason: contains not printable characters */
        public static int f24540409 = 2;

        /* JADX INFO: renamed from: ю044E044Eю044E044E044E, reason: contains not printable characters */
        private final Function0<Boolean> f2455044E044E044E044E044E;

        /* JADX INFO: renamed from: ююю044E044E044E044E, reason: contains not printable characters */
        private final int f2456044E044E044E044E;

        public C0523(Function0<Boolean> function0, int i) {
            Intrinsics.checkParameterIsNotNull(function0, C0441.m1559040F040F040F("\u0006\u0011\u000f\u0004\b\u0012\u0006\u000b\t", (char) (C0418.m1516046D046D046D() ^ 1672317672), (char) (C0420.m1522046D046D() ^ 831682823)));
            this.f2455044E044E044E044E044E = function0;
            this.f2456044E044E044E044E = i;
        }

        /* JADX INFO: renamed from: ЄЄ04040404040404040404, reason: contains not printable characters */
        public static int m203004040404040404040404() {
            return 1;
        }

        /* JADX INFO: renamed from: Љ0409Љ0409ЉЉЉ, reason: contains not printable characters */
        public static int m203104090409() {
            return 0;
        }

        /* JADX INFO: renamed from: ЉЉ0409ЉЉЉЉ, reason: contains not printable characters */
        public static int m20320409() {
            return 19;
        }

        /* JADX INFO: renamed from: ЉЉЉ0409ЉЉЉ, reason: contains not printable characters */
        public static int m20330409() {
            return 2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: з04370437з0437зз, reason: contains not printable characters */
        public static /* synthetic */ C0523 m2034043704370437(C0523 c0523, Function0 function0, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                function0 = c0523.f2455044E044E044E044E044E;
            }
            if ((i2 & 2) != 0) {
                i = c0523.f2456044E044E044E044E;
                if (((f24520404040404040404 + m203004040404040404040404()) * f24520404040404040404) % f24540409 != f245104040404040404040404) {
                    f24520404040404040404 = m20320409();
                    f245104040404040404040404 = 83;
                }
            }
            return c0523.m203904370437(function0, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0523)) {
                return false;
            }
            C0523 c0523 = (C0523) obj;
            int i = f24520404040404040404;
            if (((f245304090409 + i) * i) % f24540409 != f245104040404040404040404) {
                f24520404040404040404 = m20320409();
                f245104040404040404040404 = m20320409();
            }
            return Intrinsics.areEqual(this.f2455044E044E044E044E044E, c0523.f2455044E044E044E044E044E) && this.f2456044E044E044E044E == c0523.f2456044E044E044E044E;
        }

        public int hashCode() {
            Function0<Boolean> function0 = this.f2455044E044E044E044E044E;
            int iHashCode = (function0 != null ? function0.hashCode() : 0) * 31;
            int i = f24520404040404040404;
            if (((f245304090409 + i) * i) % f24540409 != m203104090409()) {
                f24520404040404040404 = m20320409();
                f245104040404040404040404 = 95;
            }
            return iHashCode + this.f2456044E044E044E044E;
        }

        public String toString() {
            char cM1516046D046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317580);
            int iM1516046D046D046D = C0418.m1516046D046D046D() ^ 1672317502;
            int i = f24520404040404040404;
            if (((f245304090409 + i) * i) % f24540409 != m203104090409()) {
                f24520404040404040404 = m20320409();
                f245104040404040404040404 = m20320409();
            }
            return GeneratedOutlineSupport.outline1(C0441.m1557040F040F040F040F("O=z[C/lkT\u0019\u001d\u0013mQ-b%E]U1U<\u001e4", cM1516046D046D046D, (char) iM1516046D046D046D, (char) (C0419.m1520046D046D046D() ^ 402053598))).append(this.f2455044E044E044E044E044E).append(C0441.m1559040F040F040F("<1t\tz{{\nk\u0003\u0015\u0001Y", (char) (C0421.m1523046D046D046D046D() ^ (-2116079710)), (char) (C0419.m1520046D046D046D() ^ 402053597))).append(this.f2456044E044E044E044E).append(C0441.m1559040F040F040F("i", (char) (C0420.m1522046D046D() ^ 831682922), (char) (C0421.m1523046D046D046D046D() ^ (-2116079828)))).toString();
        }

        /* JADX INFO: renamed from: з0437з04370437зз, reason: contains not printable characters */
        public final int m2035043704370437() {
            int i = this.f2456044E044E044E044E;
            int i2 = f24520404040404040404;
            if ((i2 * (f245304090409 + i2)) % m20330409() != 0) {
                f24520404040404040404 = 6;
                f245104040404040404040404 = 17;
            }
            return i;
        }

        /* JADX INFO: renamed from: з0437зз0437зз, reason: contains not printable characters */
        public final Function0<Boolean> m203604370437() {
            return this.f2455044E044E044E044E044E;
        }

        /* JADX INFO: renamed from: зз043704370437зз, reason: contains not printable characters */
        public final Function0<Boolean> m2037043704370437() {
            return this.f2455044E044E044E044E044E;
        }

        /* JADX INFO: renamed from: зз0437з0437зз, reason: contains not printable characters */
        public final int m203804370437() {
            int i = this.f2456044E044E044E044E;
            int i2 = f24520404040404040404;
            if ((i2 * (f245304090409 + i2)) % f24540409 != 0) {
                f24520404040404040404 = 8;
                f245104040404040404040404 = m20320409();
            }
            return i;
        }

        /* JADX INFO: renamed from: ззз04370437зз, reason: contains not printable characters */
        public final C0523 m203904370437(Function0<Boolean> function0, int i) {
            int iM1520046D046D046D = C0419.m1520046D046D046D();
            int i2 = f24520404040404040404;
            if ((i2 * (f245304090409 + i2)) % f24540409 != 0) {
                f24520404040404040404 = m20320409();
                f245104040404040404040404 = m20320409();
            }
            Intrinsics.checkParameterIsNotNull(function0, C0441.m1559040F040F040F(":EC8<F:?=", (char) (iM1520046D046D046D ^ 402053484), (char) (C0419.m1520046D046D046D() ^ 402053599)));
            return new C0523(function0, i);
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕόόϕόϕ$όϕϕόϕόϕ, reason: contains not printable characters */
    public static final class C0524 {

        /* JADX INFO: renamed from: Љ040904090409ЉЉЉ, reason: contains not printable characters */
        public static int f2457040904090409 = 0;

        /* JADX INFO: renamed from: Љ0409ЉЉ0409ЉЉ, reason: contains not printable characters */
        public static int f245804090409 = 2;

        /* JADX INFO: renamed from: ЉЉ04090409ЉЉЉ, reason: contains not printable characters */
        public static int f245904090409 = 3;

        /* JADX INFO: renamed from: ЉЉЉЉ0409ЉЉ, reason: contains not printable characters */
        public static int f24600409 = 1;

        private C0524() {
        }

        public /* synthetic */ C0524(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: ЉЉ0409Љ0409ЉЉ, reason: contains not printable characters */
        public static int m204004090409() {
            return 72;
        }

        /* JADX INFO: renamed from: з0437043704370437зз, reason: contains not printable characters */
        public static final /* synthetic */ KeyStore m20410437043704370437(C0524 c0524) {
            if (((m204004090409() + f24600409) * m204004090409()) % f245804090409 != f2457040904090409) {
                f245904090409 = m204004090409();
                f2457040904090409 = m204004090409();
            }
            return c0524.m204204370437();
        }

        /* JADX INFO: renamed from: з0437ззз0437з, reason: contains not printable characters */
        private final KeyStore m204204370437() {
            Lazy lazy = C0522.f2445044E044E044E;
            C0524 c0524 = C0522.f2444044E044E044E044E;
            Object value = lazy.getValue();
            int i = f245904090409;
            if (((f24600409 + i) * i) % f245804090409 != f2457040904090409) {
                f245904090409 = m204004090409();
                f2457040904090409 = 51;
            }
            return (KeyStore) value;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
        /* JADX INFO: renamed from: зз0437зз0437з, reason: contains not printable characters */
        private final KeyStore m204304370437() throws ApiException {
            try {
                int iM1516046D046D046D = C0418.m1516046D046D046D();
                int i = f245904090409;
                if ((i * (f24600409 + i)) % f245804090409 != 0) {
                    f245904090409 = m204004090409();
                    f2457040904090409 = m204004090409();
                }
                KeyStore keyStore = KeyStore.getInstance(C0441.m1559040F040F040F("~Q7,rIV_H/\u0005\u0006K^;", (char) (iM1516046D046D046D ^ 1672317588), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827))));
                keyStore.load(null);
                Intrinsics.checkExpressionValueIsNotNull(keyStore, C0441.m1557040F040F040F040F("\ti\u0013fx4*\u0015\u001b3N\u001e\u001e1\u0011\u0014\\\u0017V3UEK&헛.q56\u001cFX\bIxA\u0014=lh@|*\u0016#b\u0019*d\u0002", (char) (C0421.m1523046D046D046D046D() ^ (-2116079739)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079804)), (char) (C0420.m1522046D046D() ^ 831682821)));
                return keyStore;
            } catch (Exception e) {
                throw new ApiException(InternalErrorCode.DATA_STORAGE_DECRYPTION_FAILED, e);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
        /* JADX INFO: renamed from: ззззз0437з, reason: contains not printable characters */
        public static final /* synthetic */ KeyStore m20440437(C0524 c0524) throws ApiException {
            KeyStore keyStoreM204304370437 = c0524.m204304370437();
            int i = f245904090409;
            if (((f24600409 + i) * i) % f245804090409 != f2457040904090409) {
                f245904090409 = m204004090409();
                f2457040904090409 = m204004090409();
            }
            return keyStoreM204304370437;
        }
    }

    static {
        C0543 c0543 = C0543.f2549044E044E;
        int i = f24390404040404040404;
        if (((f24410404040404040404 + i) * i) % f243804040404040404040404 != f24400404040404040404) {
            f24390404040404040404 = m2015040404040404();
            f24400404040404040404 = m2015040404040404();
        }
        f2445044E044E044E = LazyKt.lazy(c0543);
    }

    public C0522(SharedPreferences sharedPreferences) {
        Object next;
        Intrinsics.checkParameterIsNotNull(sharedPreferences, C0441.m1559040F040F040F("Qr\u001aM33wZ)G6_ 2*", (char) (C0421.m1523046D046D046D046D() ^ (-2116079691)), (char) (C0418.m1516046D046D046D() ^ 1672317500)));
        this.f2449044E044E044E044E = sharedPreferences;
        Logger logger = LoggerFactory.getLogger((Class<?>) C0522.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f2447044E044E044E044E044E = logger;
        List<C0523> listListOf = CollectionsKt.listOf(new C0523(C0492.f2293044E044E044E, 2048));
        this.f2450044E044E044E = listListOf;
        Iterator<T> it = listListOf.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((Boolean) ((C0523) next).m2037043704370437().invoke()).booleanValue());
        C0523 c0523 = (C0523) next;
        this.f2448044E044E044E044E = c0523 != null ? c0523.m2035043704370437() : 16384;
    }

    /* JADX INFO: renamed from: Є04040404Є040404040404, reason: contains not printable characters */
    public static int m201304040404040404040404() {
        return 0;
    }

    /* JADX INFO: renamed from: ЄЄ0404Є040404040404, reason: contains not printable characters */
    public static int m20140404040404040404() {
        return 1;
    }

    /* JADX INFO: renamed from: ЄЄЄЄ040404040404, reason: contains not printable characters */
    public static int m2015040404040404() {
        return 67;
    }

    /* JADX INFO: renamed from: з0437з043704370437з, reason: contains not printable characters */
    private final C0508 m20170437043704370437(byte[] bArr, Key key, String str) {
        String strM1557040F040F040F040F;
        try {
            Cipher cipherM2023043704370437 = m2023043704370437();
            cipherM2023043704370437.init(1, key);
            Intrinsics.checkExpressionValueIsNotNull(cipherM2023043704370437, C0441.m1559040F040F040F("RW]TP\\", (char) (C0419.m1520046D046D046D() ^ 402053451), (char) (C0419.m1520046D046D046D() ^ 402053596)));
            return new C0508(m20190437(cipherM2023043704370437, bArr), cipherM2023043704370437.getIV(), str);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InvalidKeyException e2) {
            StringBuilder sbAppend = new StringBuilder().append(C0441.m1559040F040F040F(";Y[\u0016`Yl\u0012\u001e\u00100ZVM^$", (char) (C0419.m1520046D046D046D() ^ 402053469), (char) (C0418.m1516046D046D046D() ^ 1672317491))).append(str).append(C0441.m1559040F040F040F("TG\b\u0012\f\u0013\\", (char) (C0419.m1520046D046D046D() ^ 402053425), (char) (C0419.m1520046D046D046D() ^ 402053592))).append(key.getAlgorithm()).append(C0441.m1557040F040F040F040F("\u0001\u001fvI^#,\t`", (char) (C0421.m1523046D046D046D046D() ^ (-2116079626)), (char) (C0419.m1520046D046D046D() ^ 402053621), (char) (C0420.m1522046D046D() ^ 831682823))).append(key.getFormat()).append(C0441.m1559040F040F040F("\u0016W", (char) (C0420.m1522046D046D() ^ 831682827), (char) (C0418.m1516046D046D046D() ^ 1672317500))).append(C0441.m1559040F040F040F("\u001c\u0014\u001c\u0014 \u0013c", (char) (C0421.m1523046D046D046D046D() ^ (-2116079862)), (char) (C0419.m1520046D046D046D() ^ 402053594)));
            byte[] encoded = key.getEncoded();
            if (encoded == null || (strM1557040F040F040F040F = String.valueOf(encoded.length)) == null) {
                strM1557040F040F040F040F = C0441.m1557040F040F040F040F("y", (char) (C0419.m1520046D046D046D() ^ 402053562), (char) (C0419.m1520046D046D046D() ^ 402053571), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839)));
            } else {
                int i = f24390404040404040404;
                if ((i * (f24410404040404040404 + i)) % f243804040404040404040404 != 0) {
                    f24390404040404040404 = m2015040404040404();
                    f24410404040404040404 = 92;
                }
            }
            throw new RuntimeException(sbAppend.append(strM1557040F040F040F040F).toString(), e2);
        } catch (GeneralSecurityException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: renamed from: з0437зз04370437з, reason: contains not printable characters */
    private final byte[] m2018043704370437(byte[] bArr, Key key, byte[] bArr2) throws ApiException {
        try {
            Cipher cipherM2023043704370437 = m2023043704370437();
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr2);
            int iM2015040404040404 = m2015040404040404();
            if ((iM2015040404040404 * (f24410404040404040404 + iM2015040404040404)) % f243804040404040404040404 != 0) {
                f24390404040404040404 = m2015040404040404();
                f24410404040404040404 = m2015040404040404();
            }
            cipherM2023043704370437.init(2, key, ivParameterSpec);
            Intrinsics.checkExpressionValueIsNotNull(cipherM2023043704370437, C0441.m1557040F040F040F040F("\u0006\u000b\u0011\b\u0004\u0010", (char) (C0418.m1516046D046D046D() ^ 1672317568), (char) (C0421.m1523046D046D046D046D() ^ (-2116079629)), (char) (C0419.m1520046D046D046D() ^ 402053594)));
            return m20190437(cipherM2023043704370437, bArr);
        } catch (IOException e) {
            throw new ApiException(InternalErrorCode.DATA_STORAGE_DECRYPTION_FAILED, e);
        } catch (GeneralSecurityException e2) {
            throw new ApiException(InternalErrorCode.DATA_STORAGE_DECRYPTION_FAILED, e2);
        }
    }

    /* JADX INFO: renamed from: зззззз0437, reason: contains not printable characters */
    private final byte[] m20190437(Cipher cipher, byte[] bArr) throws Throwable {
        CipherOutputStream cipherOutputStream = null;
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            CipherOutputStream cipherOutputStream2 = new CipherOutputStream(byteArrayOutputStream, cipher);
            try {
                ByteStreamsKt.copyTo(byteArrayInputStream, cipherOutputStream2, this.f2448044E044E044E044E);
                byteArrayInputStream.close();
                cipherOutputStream2.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                char cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831682875);
                int i = f24390404040404040404;
                if (((f24410404040404040404 + i) * i) % f243804040404040404040404 != f24400404040404040404) {
                    f24390404040404040404 = 17;
                    f24400404040404040404 = m2015040404040404();
                }
                Intrinsics.checkExpressionValueIsNotNull(byteArray, C0441.m1557040F040F040F040F("+\u0019/WE\r\u0011\b/\u0002\u0007g`}Y';1{0-\u0004$\u000f\u0014|", cM1522046D046D, (char) (C0418.m1516046D046D046D() ^ 1672317625), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))));
                return byteArray;
            } catch (Throwable th) {
                th = th;
                cipherOutputStream = cipherOutputStream2;
                if (cipherOutputStream != null) {
                    try {
                        cipherOutputStream.close();
                    } catch (IOException unused) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    @Override // p000.InterfaceC0530
    /* JADX INFO: renamed from: з04370437043704370437з, reason: contains not printable characters */
    public String mo202004370437043704370437(String str) throws ApiException {
        try {
            String strName = InterfaceC0530.EnumC0531.m20680471(str, InterfaceC0530.EnumC0531.f2484041E041E041E).m207004370437043704370437().name();
            m20220437043704370437(strName);
            m20240437043704370437(strName);
            return strName;
        } catch (Exception e) {
            int iM2015040404040404 = m2015040404040404();
            if ((iM2015040404040404 * (f24410404040404040404 + iM2015040404040404)) % f243804040404040404040404 != 0) {
                f24390404040404040404 = 13;
                f24400404040404040404 = 96;
            }
            throw new ApiException(InternalErrorCode.INTERNAL_ERROR, e);
        }
    }

    @Override // p000.InterfaceC0530
    /* JADX INFO: renamed from: з043704370437з0437з, reason: contains not printable characters */
    public boolean mo20210437043704370437() {
        int i = f24390404040404040404;
        if (((f24410404040404040404 + i) * i) % f243804040404040404040404 == f24400404040404040404) {
            return false;
        }
        f24390404040404040404 = 78;
        f24400404040404040404 = m2015040404040404();
        return false;
    }

    /* JADX INFO: renamed from: з04370437з04370437з, reason: contains not printable characters */
    public void m20220437043704370437(String str) {
        int iM1516046D046D046D = C0418.m1516046D046D046D();
        int iM2015040404040404 = m2015040404040404();
        if ((iM2015040404040404 * (f24410404040404040404 + iM2015040404040404)) % f243804040404040404040404 != 0) {
            f24390404040404040404 = 61;
            f24400404040404040404 = 98;
        }
        Intrinsics.checkParameterIsNotNull(str, C0441.m1559040F040F040F("s9bx!", (char) (iM1516046D046D046D ^ 1672317478), (char) (C0419.m1520046D046D046D() ^ 402053598)));
        try {
            if (m202804370437(str)) {
                C0524.m20410437043704370437(f2444044E044E044E044E).deleteEntry(str);
            }
        } catch (KeyStoreException unused) {
        }
    }

    /* JADX INFO: renamed from: з0437з0437з0437з, reason: contains not printable characters */
    public Cipher m2023043704370437() throws NoSuchPaddingException, NoSuchAlgorithmException {
        int iM1522046D046D = C0420.m1522046D046D();
        int i = f24390404040404040404;
        if (((f24410404040404040404 + i) * i) % f243804040404040404040404 != f24400404040404040404) {
            f24390404040404040404 = 99;
            f24400404040404040404 = 11;
        }
        return Cipher.getInstance(C0441.m1557040F040F040F040F("ilyTgeePpjapSk{}|\u0001\u0005|", (char) (iM1522046D046D ^ 831682976), (char) (C0418.m1516046D046D046D() ^ 1672317442), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))));
    }

    /* JADX INFO: renamed from: зз0437043704370437з, reason: contains not printable characters */
    public Key m20240437043704370437(String str) throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException {
        Intrinsics.checkParameterIsNotNull(str, C0441.m1559040F040F040F("6B@9L", (char) (C0421.m1523046D046D046D046D() ^ (-2116079857)), (char) (C0420.m1522046D046D() ^ 831682822)));
        C0524 c0524 = f2444044E044E044E044E;
        Key key = C0524.m20410437043704370437(c0524).getKey(str, null);
        if (((m2015040404040404() + f24410404040404040404) * m2015040404040404()) % f243804040404040404040404 != f24400404040404040404) {
            f24390404040404040404 = 14;
            f24400404040404040404 = m2015040404040404();
        }
        return (key == null || !C0524.m20410437043704370437(c0524).containsAlias(str)) ? m2025043704370437(str) : key;
    }

    /* JADX INFO: renamed from: зз04370437з0437з, reason: contains not printable characters */
    public Key m2025043704370437(String str) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        int i = f24390404040404040404;
        if ((i * (m20140404040404040404() + i)) % f243804040404040404040404 != 0) {
            f24390404040404040404 = 78;
            f24400404040404040404 = m2015040404040404();
        }
        Intrinsics.checkParameterIsNotNull(str, C0441.m1559040F040F040F("t\u0001~w\u000b", (char) (C0420.m1522046D046D() ^ 831683034), (char) (C0421.m1523046D046D046D046D() ^ (-2116079828))));
        KeyGenerator keyGenerator = KeyGenerator.getInstance(C0441.m1559040F040F040F("\u001e#2", (char) (C0419.m1520046D046D046D() ^ 402053511), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))), C0441.m1559040F040F040F("d\u0011\u0006\u0013\u000f\b\u0002g\u0001\u0014l\r\u0007\tz", (char) (C0418.m1516046D046D046D() ^ 1672317544), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
        keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes(C0441.m1557040F040F040F040F("\u0010\u0010\u0012", (char) (C0420.m1522046D046D() ^ 831682936), (char) (C0419.m1520046D046D046D() ^ 402053488), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839)))).setEncryptionPaddings(C0441.m1559040F040F040F("\\XQbGaswx~\u0005~", (char) (C0418.m1516046D046D046D() ^ 1672317490), (char) (C0419.m1520046D046D046D() ^ 402053597))).setUserAuthenticationRequired(false).setRandomizedEncryptionRequired(false).setKeySize(f2443044E044E044E044E).build());
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        Intrinsics.checkExpressionValueIsNotNull(secretKeyGenerateKey, C0441.m1559040F040F040F(" \u001b0~\u0016 \u0018&\u001e2.2f! *\n\u0018\b\u001c\u0006l\b\u001dTV", (char) (C0419.m1520046D046D046D() ^ 402053615), (char) (C0420.m1522046D046D() ^ 831682817)));
        return secretKeyGenerateKey;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    @Override // p000.InterfaceC0530
    /* JADX INFO: renamed from: зз0437з04370437з, reason: contains not printable characters */
    public void mo2026043704370437() throws ApiException {
        try {
            InterfaceC0530.EnumC0531[] enumC0531ArrValuesCustom = InterfaceC0530.EnumC0531.valuesCustom();
            int length = enumC0531ArrValuesCustom.length;
            int i = 0;
            while (i < length) {
                m20220437043704370437(enumC0531ArrValuesCustom[i].name());
                i++;
                int i2 = f24390404040404040404;
                if (((f24410404040404040404 + i2) * i2) % f243804040404040404040404 != f24400404040404040404) {
                    f24390404040404040404 = m2015040404040404();
                    f24400404040404040404 = m2015040404040404();
                }
            }
            this.f2449044E044E044E044E.edit().remove(C0441.m1559040F040F040F("*-:\u0011*=\u0004.*!2", (char) (C0418.m1516046D046D046D() ^ 1672317443), (char) (C0419.m1520046D046D046D() ^ 402053596))).commit();
        } catch (Exception e) {
            throw new ApiException(InternalErrorCode.INTERNAL_ERROR, e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    @Override // p000.InterfaceC0530
    /* JADX INFO: renamed from: ззз043704370437з, reason: contains not printable characters */
    public C0508 mo2027043704370437(byte[] bArr, String str) throws ApiException {
        Intrinsics.checkParameterIsNotNull(bArr, C0441.m1559040F040F040F("\u0016\u0011\u0005\f\u0010d\u0001\u0013~", (char) (C0418.m1516046D046D046D() ^ 1672317550), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
        try {
            String strName = InterfaceC0530.EnumC0531.m20680471(str, InterfaceC0530.EnumC0531.f2484041E041E041E).name();
            return m20170437043704370437(bArr, m20240437043704370437(strName), strName);
        } catch (Exception e) {
            throw new ApiException(InternalErrorCode.DATA_STORAGE_ENCRYPTION_FAILED, e);
        }
    }

    /* JADX INFO: renamed from: ззз0437з0437з, reason: contains not printable characters */
    public boolean m202804370437(String str) {
        char cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831683004);
        int i = f24390404040404040404;
        if (((f24410404040404040404 + i) * i) % f243804040404040404040404 != m201304040404040404040404()) {
            f24390404040404040404 = m2015040404040404();
            f24400404040404040404 = 56;
        }
        Intrinsics.checkParameterIsNotNull(str, C0441.m1559040F040F040F("\u001a&$\u001d0", cM1522046D046D, (char) (C0420.m1522046D046D() ^ 831682825)));
        try {
            return C0524.m20410437043704370437(f2444044E044E044E044E).containsAlias(str);
        } catch (KeyStoreException unused) {
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    @Override // p000.InterfaceC0530
    /* JADX INFO: renamed from: зззз04370437з, reason: contains not printable characters */
    public byte[] mo202904370437(C0508 c0508) throws ApiException {
        int iM1522046D046D = C0420.m1522046D046D();
        int i = f24390404040404040404;
        if (((f24410404040404040404 + i) * i) % f243804040404040404040404 != f24400404040404040404) {
            f24390404040404040404 = m2015040404040404();
            f24400404040404040404 = m2015040404040404();
        }
        Intrinsics.checkParameterIsNotNull(c0508, C0441.m1559040F040F040F("\u0006\u000e\u0002\u0010\u0016\f\u000f~|[w\nu", (char) (iM1522046D046D ^ 831682890), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
        try {
            String strM194504680468 = c0508.m194504680468();
            Intrinsics.checkExpressionValueIsNotNull(strM194504680468, C0441.m1559040F040F040F("3=/?C;<.*\u000b%9#p+&W HF;N", (char) (C0418.m1516046D046D046D() ^ 1672317573), (char) (C0420.m1522046D046D() ^ 831682816)));
            Key keyM20240437043704370437 = m20240437043704370437(strM194504680468);
            byte[] bArrM1944046804680468 = c0508.m1944046804680468();
            Intrinsics.checkExpressionValueIsNotNull(bArrM1944046804680468, C0441.m1559040F040F040F("1\u000f\u0014@m(\u000eD\u0019}\u0017N\tUy\u001atM", (char) (C0421.m1523046D046D046D046D() ^ (-2116079762)), (char) (C0420.m1522046D046D() ^ 831682821)));
            byte[] bArrM19430468046804680468 = c0508.m19430468046804680468();
            Intrinsics.checkExpressionValueIsNotNull(bArrM19430468046804680468, C0441.m1559040F040F040F("\u0010\u001a\u0010 ( %\u0017\u0017w\u0016*\u0018e\"0", (char) (C0419.m1520046D046D046D() ^ 402053490), (char) (C0419.m1520046D046D046D() ^ 402053593)));
            return m2018043704370437(bArrM1944046804680468, keyM20240437043704370437, bArrM19430468046804680468);
        } catch (Exception e) {
            throw new ApiException(InternalErrorCode.DATA_STORAGE_DECRYPTION_FAILED, e);
        }
    }
}
