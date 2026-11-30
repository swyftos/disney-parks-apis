package com.disney.id.android.core.utilities;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Token;
import com.disney.id.android.core.biometrics.IdentityBiometricSupport;
import com.disney.id.android.uxproxy.UXProxyConstants;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003\u001e\u001f B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bJ \u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0016H\u0002JO\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00182\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b2\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0016H\u0000¢\u0006\u0002\b\u001cR\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/disney/id/android/core/utilities/SensitiveDataObfuscator;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "obfuscate", C4Constants.LogDomain.DEFAULT, "value", "style", "Lcom/disney/id/android/core/utilities/SensitiveDataObfuscator$ObfuscationStyle;", "obfuscatePartial", "prefixLen", C4Constants.LogDomain.DEFAULT, "suffixLen", "obfuscateWithHash", "obfuscateAPIKey", "apiKey", "obfuscateToken", "token", "isSensitiveKey", C4Constants.LogDomain.DEFAULT, "key", "sensitiveKeys", C4Constants.LogDomain.DEFAULT, "sanitizeMap", C4Constants.LogDomain.DEFAULT, "map", "additionalKeys", C4Constants.LogDomain.DEFAULT, "sanitizeMap$IdentitySDK_release", "defaultSensitiveKeys", "ObfuscationStyle", "Constants", "SharedKeys", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nSensitiveDataObfuscator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SensitiveDataObfuscator.kt\ncom/disney/id/android/core/utilities/SensitiveDataObfuscator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,233:1\n1761#2,3:234\n*S KotlinDebug\n*F\n+ 1 SensitiveDataObfuscator.kt\ncom/disney/id/android/core/utilities/SensitiveDataObfuscator\n*L\n138#1:234,3\n*E\n"})
public final class SensitiveDataObfuscator {

    @NotNull
    public static final SensitiveDataObfuscator INSTANCE = new SensitiveDataObfuscator();

    @NotNull
    private static final Set<String> defaultSensitiveKeys = SetsKt.setOf(new String[]{"password", "newPassword", "oldPassword", "currentPassword", "confirmPassword", "token", "accessToken", Token.ACCESS_TOKEN, UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "refresh_token", "idToken", "id_token", SharedKeys.ASSERTION, SharedKeys.SECRET, "clientSecret", "client_secret", SharedKeys.APIKEY, SharedKeys.API_KEY, UXProxyConstants.InvisibleChallenge.SITE_KEY_KEY, "site_key", SharedKeys.EMAIL, "emailAddress", "email_address", IdentityBiometricSupport.LOGIN_VALUE, "login_value", "deviceSecret", "device_secret", "deviceHash", "device_hash", "ds_hash", "otp", SharedKeys.CODE, "verificationCode", "verification_code"});
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/id/android/core/utilities/SensitiveDataObfuscator$Constants;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "REDACTION_MARKER", C4Constants.LogDomain.DEFAULT, "HASH_PREFIX", "HASH_SUFFIX", "MIN_LENGTH_FOR_PARTIAL", C4Constants.LogDomain.DEFAULT, "HASH_LENGTH", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    private static final class Constants {
        public static final int HASH_LENGTH = 6;

        @NotNull
        public static final String HASH_PREFIX = "***[HASH:";

        @NotNull
        public static final String HASH_SUFFIX = "]***";

        @NotNull
        public static final Constants INSTANCE = new Constants();
        public static final int MIN_LENGTH_FOR_PARTIAL = 8;

        @NotNull
        public static final String REDACTION_MARKER = "***[REDACTED]***";

        private Constants() {
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/id/android/core/utilities/SensitiveDataObfuscator$ObfuscationStyle;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Partial", "HashOnly", "Full", "Lcom/disney/id/android/core/utilities/SensitiveDataObfuscator$ObfuscationStyle$Full;", "Lcom/disney/id/android/core/utilities/SensitiveDataObfuscator$ObfuscationStyle$HashOnly;", "Lcom/disney/id/android/core/utilities/SensitiveDataObfuscator$ObfuscationStyle$Partial;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static abstract class ObfuscationStyle {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/id/android/core/utilities/SensitiveDataObfuscator$ObfuscationStyle$Full;", "Lcom/disney/id/android/core/utilities/SensitiveDataObfuscator$ObfuscationStyle;", "<init>", "()V", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final class Full extends ObfuscationStyle {
            public static final int $stable = 0;

            @NotNull
            public static final Full INSTANCE = new Full();

            private Full() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/id/android/core/utilities/SensitiveDataObfuscator$ObfuscationStyle$HashOnly;", "Lcom/disney/id/android/core/utilities/SensitiveDataObfuscator$ObfuscationStyle;", "<init>", "()V", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final class HashOnly extends ObfuscationStyle {
            public static final int $stable = 0;

            @NotNull
            public static final HashOnly INSTANCE = new HashOnly();

            private HashOnly() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/id/android/core/utilities/SensitiveDataObfuscator$ObfuscationStyle$Partial;", "Lcom/disney/id/android/core/utilities/SensitiveDataObfuscator$ObfuscationStyle;", "prefix", C4Constants.LogDomain.DEFAULT, "suffix", "<init>", "(II)V", "getPrefix", "()I", "getSuffix", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class Partial extends ObfuscationStyle {
            public static final int $stable = 0;
            private final int prefix;
            private final int suffix;

            public Partial(int i, int i2) {
                super(null);
                this.prefix = i;
                this.suffix = i2;
            }

            public static /* synthetic */ Partial copy$default(Partial partial, int i, int i2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    i = partial.prefix;
                }
                if ((i3 & 2) != 0) {
                    i2 = partial.suffix;
                }
                return partial.copy(i, i2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getPrefix() {
                return this.prefix;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getSuffix() {
                return this.suffix;
            }

            @NotNull
            public final Partial copy(int prefix, int suffix) {
                return new Partial(prefix, suffix);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Partial)) {
                    return false;
                }
                Partial partial = (Partial) other;
                return this.prefix == partial.prefix && this.suffix == partial.suffix;
            }

            public final int getPrefix() {
                return this.prefix;
            }

            public final int getSuffix() {
                return this.suffix;
            }

            public int hashCode() {
                return (Integer.hashCode(this.prefix) * 31) + Integer.hashCode(this.suffix);
            }

            @NotNull
            public String toString() {
                return "Partial(prefix=" + this.prefix + ", suffix=" + this.suffix + ")";
            }
        }

        public /* synthetic */ ObfuscationStyle(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ObfuscationStyle() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/id/android/core/utilities/SensitiveDataObfuscator$SharedKeys;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "TOKEN", C4Constants.LogDomain.DEFAULT, "CODE", "SECRET", "PASSWORD", "ASSERTION", "API_KEY", "APIKEY", "EMAIL", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    private static final class SharedKeys {

        @NotNull
        public static final String APIKEY = "apikey";

        @NotNull
        public static final String API_KEY = "api_key";

        @NotNull
        public static final String ASSERTION = "assertion";

        @NotNull
        public static final String CODE = "code";

        @NotNull
        public static final String EMAIL = "email";

        @NotNull
        public static final SharedKeys INSTANCE = new SharedKeys();

        @NotNull
        public static final String PASSWORD = "password";

        @NotNull
        public static final String SECRET = "secret";

        @NotNull
        public static final String TOKEN = "token";

        private SharedKeys() {
        }
    }

    private SensitiveDataObfuscator() {
    }

    private final boolean isSensitiveKey(String key, Set<String> sensitiveKeys) {
        String lowerCase = key.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Set<String> set = sensitiveKeys;
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            String lowerCase2 = ((String) it.next()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (StringsKt.contains$default(lowerCase, lowerCase2, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ String obfuscate$default(SensitiveDataObfuscator sensitiveDataObfuscator, String str, ObfuscationStyle obfuscationStyle, int i, Object obj) {
        if ((i & 2) != 0) {
            obfuscationStyle = new ObfuscationStyle.Partial(2, 2);
        }
        return sensitiveDataObfuscator.obfuscate(str, obfuscationStyle);
    }

    private final String obfuscatePartial(String value, int prefixLen, int suffixLen) {
        int i = prefixLen + suffixLen;
        if (value.length() < 8 || i >= value.length()) {
            return Constants.REDACTION_MARKER;
        }
        return StringsKt.take(value, prefixLen) + Constants.REDACTION_MARKER + StringsKt.takeLast(value, suffixLen);
    }

    private final String obfuscateWithHash(String value) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = value.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNull(bArrDigest);
        return Constants.HASH_PREFIX + CollectionsKt.joinToString$default(ArraysKt.take(bArrDigest, 3), C4Constants.LogDomain.DEFAULT, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.id.android.core.utilities.b
            public final Object invoke(Object obj) {
                return SensitiveDataObfuscator.obfuscateWithHash$lambda$0(((Byte) obj).byteValue());
            }
        }, 30, (Object) null) + Constants.HASH_SUFFIX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence obfuscateWithHash$lambda$0(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Map sanitizeMap$IdentitySDK_release$default(SensitiveDataObfuscator sensitiveDataObfuscator, Map map, List list, Set set, int i, Object obj) {
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i & 4) != 0) {
            set = null;
        }
        return sensitiveDataObfuscator.sanitizeMap$IdentitySDK_release(map, list, set);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final String obfuscate(@Nullable String value, @NotNull ObfuscationStyle style) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(style, "style");
        if (value == null || StringsKt.isBlank(value)) {
            return Constants.REDACTION_MARKER;
        }
        if (style instanceof ObfuscationStyle.Partial) {
            if (value.length() < 8) {
                return Constants.REDACTION_MARKER;
            }
            ObfuscationStyle.Partial partial = (ObfuscationStyle.Partial) style;
            return obfuscatePartial(value, partial.getPrefix(), partial.getSuffix());
        }
        if (style instanceof ObfuscationStyle.HashOnly) {
            return obfuscateWithHash(value);
        }
        if (style instanceof ObfuscationStyle.Full) {
            return Constants.REDACTION_MARKER;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final String obfuscateAPIKey(@Nullable String apiKey) {
        return obfuscate(apiKey, new ObfuscationStyle.Partial(3, 3));
    }

    @NotNull
    public final String obfuscateToken(@Nullable String token) {
        return obfuscate(token, ObfuscationStyle.Full.INSTANCE);
    }

    @NotNull
    public final Map<String, Object> sanitizeMap$IdentitySDK_release(@NotNull Map<String, ? extends Object> map, @NotNull List<String> additionalKeys, @Nullable Set<String> sensitiveKeys) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(additionalKeys, "additionalKeys");
        if (sensitiveKeys == null) {
            sensitiveKeys = defaultSensitiveKeys;
        }
        Set<String> setPlus = SetsKt.plus(sensitiveKeys, CollectionsKt.toSet(additionalKeys));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (isSensitiveKey(key, setPlus)) {
                String lowerCase = key.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String strObfuscateToken = (StringsKt.contains$default(lowerCase, "password", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, SharedKeys.SECRET, false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "token", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, SharedKeys.ASSERTION, false, 2, (Object) null)) ? obfuscateToken(value.toString()) : StringsKt.contains$default(lowerCase, SharedKeys.EMAIL, false, 2, (Object) null) ? obfuscate$default(this, value.toString(), null, 2, null) : obfuscate$default(this, value.toString(), null, 2, null);
                linkedHashMap.put(key, strObfuscateToken);
            } else if (value instanceof Map) {
                linkedHashMap.put(key, sanitizeMap$IdentitySDK_release((Map) value, CollectionsKt.emptyList(), setPlus));
            } else {
                linkedHashMap.put(key, value);
            }
        }
        return linkedHashMap;
    }
}
