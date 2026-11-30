package com.coroutines.auth.webauthn;

import com.coroutines.auth.api.BytesAsBase64Serializer;
import com.looksery.sdk.touch.Gestures;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000 92\u00020\u0001:\u000289B\u008d\u0001\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u000e\u0010\u0013\u001a\n\u0018\u00010\u0014j\u0004\u0018\u0001`\u0015\u0012\u000e\u0010\u0016\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010\u001bBy\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0018\u00010\u0014j\u0004\u0018\u0001`\u0015\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u0018¢\u0006\u0002\u0010\u001cJ!\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u00002\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000207HÇ\u0001R\u0019\u0010\u0013\u001a\n\u0018\u00010\u0014j\u0004\u0018\u0001`\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001c\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0019\u0010\u0016\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u0018¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010&R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010.\u001a\u0004\b,\u0010-R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b/\u00100¨\u0006:\u0080å\b\u0004\u0080å\b\u0006\u0080å\b\b\u0080å\b\n\u0080å\b\r\u0080å\b\u000f\u0080å\b\u0011\u0080å\b\u0013\u0080å\b\u0016"}, d2 = {"Lcom/inmobile/auth/webauthn/PublicKeyCredentialCreationOptions;", "", "seen1", "", "rp", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialRpEntity;", "user", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialUserEntity;", "challenge", "", "pubKeyCredParams", "", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialParameters;", "timeout", "", "excludeCredentials", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialDescriptor;", "authenticatorSelection", "Lcom/inmobile/auth/webauthn/AuthenticatorSelectionCriteria;", "attestation", "", "Lcom/inmobile/auth/webauthn/AttestationConveyancePreference;", "extensions", "Lkotlinx/serialization/json/JsonObject;", "Lcom/inmobile/auth/webauthn/AuthenticationExtensionsClientInputs;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/inmobile/auth/webauthn/PublicKeyCredentialRpEntity;Lcom/inmobile/auth/webauthn/PublicKeyCredentialUserEntity;[BLjava/util/List;Ljava/lang/Long;Ljava/util/List;Lcom/inmobile/auth/webauthn/AuthenticatorSelectionCriteria;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Lcom/inmobile/auth/webauthn/PublicKeyCredentialRpEntity;Lcom/inmobile/auth/webauthn/PublicKeyCredentialUserEntity;[BLjava/util/List;Ljava/lang/Long;Ljava/util/List;Lcom/inmobile/auth/webauthn/AuthenticatorSelectionCriteria;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;)V", "getAttestation", "()Ljava/lang/String;", "getAuthenticatorSelection", "()Lcom/inmobile/auth/webauthn/AuthenticatorSelectionCriteria;", "getChallenge$annotations", "()V", "getChallenge", "()[B", "getExcludeCredentials", "()Ljava/util/List;", "getExtensions", "()Lkotlinx/serialization/json/JsonObject;", "getPubKeyCredParams", "getRp", "()Lcom/inmobile/auth/webauthn/PublicKeyCredentialRpEntity;", "getTimeout", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getUser", "()Lcom/inmobile/auth/webauthn/PublicKeyCredentialUserEntity;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
public class PublicKeyCredentialCreationOptions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: в04320432043204320432в, reason: contains not printable characters */
    public static int f60704320432043204320432 = 2;

    /* JADX INFO: renamed from: вв0432043204320432в, reason: contains not printable characters */
    public static int f6080432043204320432 = 1;

    /* JADX INFO: renamed from: вв0432ввв0432, reason: contains not printable characters */
    public static int f60904320432 = 0;

    /* JADX INFO: renamed from: ввв043204320432в, reason: contains not printable characters */
    public static int f610043204320432 = 75;

    @Nullable
    private final String attestation;

    @Nullable
    private final AuthenticatorSelectionCriteria authenticatorSelection;

    @NotNull
    private final byte[] challenge;

    @Nullable
    private final List<PublicKeyCredentialDescriptor> excludeCredentials;

    @Nullable
    private final JsonObject extensions;

    @NotNull
    private final List<PublicKeyCredentialParameters> pubKeyCredParams;

    @NotNull
    private final PublicKeyCredentialRpEntity rp;

    @Nullable
    private final Long timeout;

    @NotNull
    private final PublicKeyCredentialUserEntity user;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/webauthn/PublicKeyCredentialCreationOptions$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialCreationOptions;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: в0432043204320432в0432, reason: contains not printable characters */
        public static int f61504320432043204320432 = 2;

        /* JADX INFO: renamed from: в0432в04320432в0432, reason: contains not printable characters */
        public static int f6160432043204320432 = 0;

        /* JADX INFO: renamed from: вв043204320432в0432, reason: contains not printable characters */
        public static int f6170432043204320432 = 1;

        /* JADX INFO: renamed from: ввв04320432в0432, reason: contains not printable characters */
        public static int f618043204320432 = 43;

        private Companion() {
        }

        @NotNull
        public final KSerializer<PublicKeyCredentialCreationOptions> serializer() {
            PublicKeyCredentialCreationOptions$$serializer publicKeyCredentialCreationOptions$$serializer = PublicKeyCredentialCreationOptions$$serializer.INSTANCE;
            int i = f618043204320432;
            if (((f6170432043204320432 + i) * i) % f61504320432043204320432 != f6160432043204320432) {
                f618043204320432 = 77;
                f6160432043204320432 = 59;
            }
            return publicKeyCredentialCreationOptions$$serializer;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        if (((m10750432() + f6080432043204320432) * m10750432()) % f60704320432043204320432 != f60904320432) {
            f610043204320432 = m10750432();
            f60904320432 = m10750432();
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ PublicKeyCredentialCreationOptions(int i, PublicKeyCredentialRpEntity publicKeyCredentialRpEntity, PublicKeyCredentialUserEntity publicKeyCredentialUserEntity, @Serializable(with = BytesAsBase64Serializer.class) byte[] bArr, List list, Long l, List list2, AuthenticatorSelectionCriteria authenticatorSelectionCriteria, String str, JsonObject jsonObject, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, PublicKeyCredentialCreationOptions$$serializer.INSTANCE.getDescriptor());
        }
        this.rp = publicKeyCredentialRpEntity;
        this.user = publicKeyCredentialUserEntity;
        this.challenge = bArr;
        this.pubKeyCredParams = list;
        if ((i & 16) == 0) {
            this.timeout = null;
        } else {
            this.timeout = l;
        }
        if ((i & 32) == 0) {
            this.excludeCredentials = null;
        } else {
            this.excludeCredentials = list2;
        }
        if ((i & 64) == 0) {
            this.authenticatorSelection = null;
        } else {
            this.authenticatorSelection = authenticatorSelectionCriteria;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) == 0) {
            this.attestation = null;
        } else {
            this.attestation = str;
        }
        if ((i & 256) == 0) {
            this.extensions = null;
        } else {
            this.extensions = jsonObject;
        }
    }

    @Serializable(with = BytesAsBase64Serializer.class)
    public static /* synthetic */ void getChallenge$annotations() {
        int i = f610043204320432;
        if ((i * (m107404320432() + i)) % f60704320432043204320432 != 0) {
            f610043204320432 = 75;
            f60904320432 = m10750432();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0091  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:37:? A[RETURN, SYNTHETIC] */
    @JvmStatic
    public static final void write$Self(@NotNull PublicKeyCredentialCreationOptions self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        int i;
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        output.encodeSerializableElement(serialDesc, 0, PublicKeyCredentialRpEntity$$serializer.INSTANCE, self.rp);
        output.encodeSerializableElement(serialDesc, 1, PublicKeyCredentialUserEntity$$serializer.INSTANCE, self.user);
        output.encodeSerializableElement(serialDesc, 2, BytesAsBase64Serializer.INSTANCE, self.challenge);
        output.encodeSerializableElement(serialDesc, 3, new ArrayListSerializer(PublicKeyCredentialParameters$$serializer.INSTANCE), self.pubKeyCredParams);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.timeout != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, LongSerializer.INSTANCE, self.timeout);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 5)) {
            if (self.excludeCredentials != null) {
            }
            if (output.shouldEncodeElementDefault(serialDesc, 6) || self.authenticatorSelection != null) {
                output.encodeNullableSerializableElement(serialDesc, 6, AuthenticatorSelectionCriteria$$serializer.INSTANCE, self.authenticatorSelection);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 7) || self.attestation != null) {
                output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.attestation);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 8)) {
                i = f610043204320432;
                if (((f6080432043204320432 + i) * i) % f60704320432043204320432 != f60904320432) {
                    f610043204320432 = 54;
                    f60904320432 = 1;
                }
            } else if (self.extensions == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 8, JsonObjectSerializer.INSTANCE, self.extensions);
        }
        int i2 = f610043204320432;
        if ((i2 * (f6080432043204320432 + i2)) % f60704320432043204320432 != 0) {
            f610043204320432 = 10;
            f60904320432 = 68;
        }
        output.encodeNullableSerializableElement(serialDesc, 5, new ArrayListSerializer(PublicKeyCredentialDescriptor$$serializer.INSTANCE), self.excludeCredentials);
        if (output.shouldEncodeElementDefault(serialDesc, 6)) {
            output.encodeNullableSerializableElement(serialDesc, 6, AuthenticatorSelectionCriteria$$serializer.INSTANCE, self.authenticatorSelection);
        } else {
            output.encodeNullableSerializableElement(serialDesc, 6, AuthenticatorSelectionCriteria$$serializer.INSTANCE, self.authenticatorSelection);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7)) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.attestation);
        } else {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.attestation);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8)) {
            i = f610043204320432;
            if (((f6080432043204320432 + i) * i) % f60704320432043204320432 != f60904320432) {
                f610043204320432 = 54;
                f60904320432 = 1;
            }
        } else if (self.extensions == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 8, JsonObjectSerializer.INSTANCE, self.extensions);
    }

    /* JADX INFO: renamed from: в04320432ввв0432, reason: contains not printable characters */
    public static int m1072043204320432() {
        return 2;
    }

    /* JADX INFO: renamed from: в0432в043204320432в, reason: contains not printable characters */
    public static int m10730432043204320432() {
        return 0;
    }

    /* JADX INFO: renamed from: в0432вввв0432, reason: contains not printable characters */
    public static int m107404320432() {
        return 1;
    }

    /* JADX INFO: renamed from: вввввв0432, reason: contains not printable characters */
    public static int m10750432() {
        return 40;
    }

    @Nullable
    public final String getAttestation() {
        int i = f610043204320432;
        if (((f6080432043204320432 + i) * i) % m1072043204320432() != f60904320432) {
            f610043204320432 = m10750432();
            f60904320432 = m10750432();
        }
        int i2 = f610043204320432;
        if (((f6080432043204320432 + i2) * i2) % f60704320432043204320432 != f60904320432) {
            f610043204320432 = m10750432();
            f60904320432 = 17;
        }
        return this.attestation;
    }

    @Nullable
    public final AuthenticatorSelectionCriteria getAuthenticatorSelection() {
        int i = f610043204320432;
        int i2 = f6080432043204320432;
        int i3 = f60704320432043204320432;
        if (((i + i2) * i) % i3 != 0) {
            if (((i2 + i) * i) % i3 != f60904320432) {
                f610043204320432 = m10750432();
                f60904320432 = 15;
            }
            f610043204320432 = m10750432();
            f60904320432 = m10750432();
        }
        return this.authenticatorSelection;
    }

    @NotNull
    public final byte[] getChallenge() {
        if (((m10750432() + f6080432043204320432) * m10750432()) % f60704320432043204320432 != f60904320432) {
            f610043204320432 = m10750432();
            f60904320432 = 14;
        }
        return this.challenge;
    }

    @Nullable
    public final List<PublicKeyCredentialDescriptor> getExcludeCredentials() {
        if (((m10750432() + f6080432043204320432) * m10750432()) % f60704320432043204320432 != f60904320432) {
            f610043204320432 = m10750432();
            f60904320432 = m10750432();
        }
        return this.excludeCredentials;
    }

    @Nullable
    public final JsonObject getExtensions() {
        if (((m10750432() + f6080432043204320432) * m10750432()) % f60704320432043204320432 != f60904320432) {
            f610043204320432 = 87;
            int iM10750432 = m10750432();
            f60904320432 = iM10750432;
            int i = f610043204320432;
            if (((f6080432043204320432 + i) * i) % f60704320432043204320432 != iM10750432) {
                f610043204320432 = m10750432();
                f60904320432 = 21;
            }
        }
        return this.extensions;
    }

    @NotNull
    public final List<PublicKeyCredentialParameters> getPubKeyCredParams() {
        List<PublicKeyCredentialParameters> list = this.pubKeyCredParams;
        int i = f610043204320432;
        int i2 = f6080432043204320432;
        int i3 = (i + i2) * i;
        int i4 = f60704320432043204320432;
        if (i3 % i4 != f60904320432) {
            f610043204320432 = 72;
            f60904320432 = 47;
            if ((72 * (i2 + 72)) % i4 != 0) {
                f610043204320432 = 41;
                f60904320432 = 83;
            }
        }
        return list;
    }

    @NotNull
    public final PublicKeyCredentialRpEntity getRp() {
        int i = f610043204320432;
        if (((f6080432043204320432 + i) * i) % f60704320432043204320432 != m10730432043204320432()) {
            int i2 = f610043204320432;
            if ((i2 * (m107404320432() + i2)) % f60704320432043204320432 != 0) {
                f610043204320432 = 32;
                f6080432043204320432 = 60;
            }
            f610043204320432 = m10750432();
            f6080432043204320432 = m10750432();
        }
        return this.rp;
    }

    @Nullable
    public final Long getTimeout() {
        Long l = this.timeout;
        if (((f610043204320432 + m107404320432()) * f610043204320432) % f60704320432043204320432 != f60904320432) {
            f610043204320432 = 74;
            f60904320432 = m10750432();
        }
        return l;
    }

    @NotNull
    public final PublicKeyCredentialUserEntity getUser() {
        int iM10750432 = m10750432();
        int i = f6080432043204320432;
        int i2 = iM10750432 * (iM10750432 + i);
        int i3 = f60704320432043204320432;
        int i4 = f610043204320432;
        if ((i4 * (i + i4)) % i3 != 0) {
            f610043204320432 = 64;
            f6080432043204320432 = m10750432();
        }
        if (i2 % i3 != 0) {
            f610043204320432 = 15;
            f6080432043204320432 = 78;
        }
        return this.user;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PublicKeyCredentialCreationOptions(@NotNull PublicKeyCredentialRpEntity publicKeyCredentialRpEntity, @NotNull PublicKeyCredentialUserEntity publicKeyCredentialUserEntity, @NotNull byte[] bArr, @NotNull List<? extends PublicKeyCredentialParameters> list, @Nullable Long l, @Nullable List<? extends PublicKeyCredentialDescriptor> list2, @Nullable AuthenticatorSelectionCriteria authenticatorSelectionCriteria, @Nullable String str, @Nullable JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(publicKeyCredentialRpEntity, "rp");
        Intrinsics.checkNotNullParameter(publicKeyCredentialUserEntity, "user");
        Intrinsics.checkNotNullParameter(bArr, "challenge");
        Intrinsics.checkNotNullParameter(list, "pubKeyCredParams");
        this.rp = publicKeyCredentialRpEntity;
        this.user = publicKeyCredentialUserEntity;
        this.challenge = bArr;
        this.pubKeyCredParams = list;
        this.timeout = l;
        this.excludeCredentials = list2;
        this.authenticatorSelection = authenticatorSelectionCriteria;
        this.attestation = str;
        this.extensions = jsonObject;
    }

    public /* synthetic */ PublicKeyCredentialCreationOptions(PublicKeyCredentialRpEntity publicKeyCredentialRpEntity, PublicKeyCredentialUserEntity publicKeyCredentialUserEntity, byte[] bArr, List list, Long l, List list2, AuthenticatorSelectionCriteria authenticatorSelectionCriteria, String str, JsonObject jsonObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(publicKeyCredentialRpEntity, publicKeyCredentialUserEntity, bArr, list, (i & 16) != 0 ? null : l, (i & 32) != 0 ? null : list2, (i & 64) != 0 ? null : authenticatorSelectionCriteria, (i & Gestures.TYPE_LONG_PRESS) != 0 ? null : str, (i & 256) != 0 ? null : jsonObject);
    }
}
