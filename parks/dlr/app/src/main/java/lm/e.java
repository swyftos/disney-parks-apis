package lm;

import android.util.Base64;
import java.security.MessageDigest;
import java.security.spec.InvalidKeySpecException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0019R#\u0010%\u001a\n  *\u0004\u0018\u00010\u001f0\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R#\u0010*\u001a\n  *\u0004\u0018\u00010&0&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010)R \u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00040.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00061"}, d2 = {"Llm/e;", "", "<init>", "()V", "", "phrase", "", "f", "(Ljava/lang/String;)[B", "d", "newKey", "", "i", "(Ljava/lang/String;)V", "data", "key", "l", "([B[B)[B", "input", "e", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "encryptedInput", "c", "", "KEY_LENGTH", "I", "ITERATIONS", "DIGEST_INSTANCE", "Ljava/lang/String;", "ALGORITHM", "MAX_CACHE_SIZE", "Ljavax/crypto/SecretKeyFactory;", "kotlin.jvm.PlatformType", "secretKeyFactory$delegate", "Lkotlin/Lazy;", "h", "()Ljavax/crypto/SecretKeyFactory;", "secretKeyFactory", "Ljava/security/MessageDigest;", "messageDigest$delegate", "g", "()Ljava/security/MessageDigest;", "messageDigest", "Ljava/util/concurrent/ConcurrentHashMap;", "derivedKeyCache", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "cacheOrder", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCryptoUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CryptoUtils.kt\ncom/disney/wdpro/commons/security/CryptoUtils\n+ 2 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,68:1\n72#2,2:69\n1#3:71\n1#3:72\n*S KotlinDebug\n*F\n+ 1 CryptoUtils.kt\ncom/disney/wdpro/commons/security/CryptoUtils\n*L\n40#1:69,2\n40#1:72\n*E\n"})
public final class e {

    @NotNull
    private static final String ALGORITHM = "PBKDF2WithHmacSHA256";

    @NotNull
    private static final String DIGEST_INSTANCE = "SHA-256";
    private static final int ITERATIONS = 10000;
    private static final int KEY_LENGTH = 256;
    private static final int MAX_CACHE_SIZE = 10;

    @NotNull
    public static final e INSTANCE = new e();

    /* JADX INFO: renamed from: secretKeyFactory$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy secretKeyFactory = LazyKt.lazy(new Function0() { // from class: lm.c
        public final Object invoke() {
            return e.k();
        }
    });

    /* JADX INFO: renamed from: messageDigest$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy messageDigest = LazyKt.lazy(new Function0() { // from class: lm.d
        public final Object invoke() {
            return e.j();
        }
    });

    @NotNull
    private static final ConcurrentHashMap<String, byte[]> derivedKeyCache = new ConcurrentHashMap<>();

    @NotNull
    private static final ConcurrentLinkedQueue<String> cacheOrder = new ConcurrentLinkedQueue<>();

    private e() {
    }

    private final byte[] d(String phrase) throws InvalidKeySpecException {
        char[] charArray = phrase.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        byte[] bArrDigest = g().digest(h().generateSecret(new PBEKeySpec(charArray, StringsKt.encodeToByteArray("com.disney.wdpro.commons"), ITERATIONS, KEY_LENGTH)).getEncoded());
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return bArrDigest;
    }

    private final byte[] f(String phrase) throws InvalidKeySpecException {
        ConcurrentHashMap<String, byte[]> concurrentHashMap = derivedKeyCache;
        byte[] bArr = concurrentHashMap.get(phrase);
        if (bArr == null) {
            e eVar = INSTANCE;
            byte[] bArrD = eVar.d(phrase);
            eVar.i(phrase);
            byte[] bArrPutIfAbsent = concurrentHashMap.putIfAbsent(phrase, bArrD);
            bArr = bArrPutIfAbsent == null ? bArrD : bArrPutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(bArr, "getOrPut(...)");
        return bArr;
    }

    private final MessageDigest g() {
        return (MessageDigest) messageDigest.getValue();
    }

    private final SecretKeyFactory h() {
        return (SecretKeyFactory) secretKeyFactory.getValue();
    }

    private final void i(String newKey) {
        String strPoll;
        ConcurrentLinkedQueue<String> concurrentLinkedQueue = cacheOrder;
        concurrentLinkedQueue.offer(newKey);
        if (concurrentLinkedQueue.size() <= 10 || (strPoll = concurrentLinkedQueue.poll()) == null) {
            return;
        }
        derivedKeyCache.remove(strPoll);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MessageDigest j() {
        return MessageDigest.getInstance(DIGEST_INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SecretKeyFactory k() {
        return SecretKeyFactory.getInstance(ALGORITHM);
    }

    private final byte[] l(byte[] data, byte[] key) {
        int length = data.length;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) (data[i] ^ key[i % key.length]);
        }
        return bArr;
    }

    @NotNull
    public final String c(@NotNull String encryptedInput, @NotNull String phrase) throws InvalidKeySpecException {
        Intrinsics.checkNotNullParameter(encryptedInput, "encryptedInput");
        Intrinsics.checkNotNullParameter(phrase, "phrase");
        byte[] bArrF = f(phrase);
        byte[] bArrDecode = Base64.decode(encryptedInput, 2);
        Intrinsics.checkNotNull(bArrDecode);
        return StringsKt.decodeToString(l(bArrDecode, bArrF));
    }

    @NotNull
    public final String e(@NotNull String input, @NotNull String phrase) throws InvalidKeySpecException {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(phrase, "phrase");
        String strEncodeToString = Base64.encodeToString(l(StringsKt.encodeToByteArray(input), f(phrase)), 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }
}
