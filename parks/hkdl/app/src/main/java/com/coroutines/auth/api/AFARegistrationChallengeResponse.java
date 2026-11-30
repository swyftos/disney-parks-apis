package com.coroutines.auth.api;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.coroutines.auth.webauthn.PublicKeyCredentialCreationOptions;
import com.coroutines.auth.webauthn.PublicKeyCredentialCreationOptions$$serializer;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@SerialName("afa_registration_challenge_response")
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00142\u00020\u0001:\u0003\u0013\u0014\u0015B#\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ!\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012HÇ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/inmobile/auth/api/AFARegistrationChallengeResponse;", "Lcom/inmobile/auth/api/AFAResponse;", "seen1", MMEConstants.EMPTY, "data", "Lcom/inmobile/auth/api/AFARegistrationChallengeResponse$Data;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/inmobile/auth/api/AFARegistrationChallengeResponse$Data;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Lcom/inmobile/auth/api/AFARegistrationChallengeResponse$Data;)V", "getData", "()Lcom/inmobile/auth/api/AFARegistrationChallengeResponse$Data;", "write$Self", MMEConstants.EMPTY, "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "Data", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
@Serializable
public final class AFARegistrationChallengeResponse implements AFAResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: ѽ047D047Dѽ047D047Dѽ, reason: contains not printable characters */
    public static int f405047D047D047D047D = 0;

    /* JADX INFO: renamed from: ѽ047Dѽ047D047D047Dѽ, reason: contains not printable characters */
    public static int f406047D047D047D047D = 2;

    /* JADX INFO: renamed from: ѽѽ047Dѽ047D047Dѽ, reason: contains not printable characters */
    public static int f407047D047D047D = 74;

    /* JADX INFO: renamed from: ѽѽѽ047D047D047Dѽ, reason: contains not printable characters */
    public static int f408047D047D047D = 1;
    private final Data data;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/api/AFARegistrationChallengeResponse$Companion;", MMEConstants.EMPTY, "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/api/AFARegistrationChallengeResponse;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: ѽ047Dѽ047D047Dѽ047D, reason: contains not printable characters */
        public static int f413047D047D047D047D = 2;

        /* JADX INFO: renamed from: ѽ047Dѽѽ047Dѽ047D, reason: contains not printable characters */
        public static int f414047D047D047D = 0;

        /* JADX INFO: renamed from: ѽѽ047Dѽ047Dѽ047D, reason: contains not printable characters */
        public static int f415047D047D047D = 1;

        /* JADX INFO: renamed from: ѽѽѽѽ047Dѽ047D, reason: contains not printable characters */
        public static int f416047D047D = 4;

        private Companion() {
        }

        /* JADX INFO: renamed from: ѽ047D047Dѽ047Dѽ047D, reason: contains not printable characters */
        public static int m479047D047D047D047D() {
            return 2;
        }

        /* JADX INFO: renamed from: ѽѽѽ047D047Dѽ047D, reason: contains not printable characters */
        public static int m480047D047D047D() {
            return 36;
        }

        public final KSerializer<AFARegistrationChallengeResponse> serializer() {
            AFARegistrationChallengeResponse$$serializer aFARegistrationChallengeResponse$$serializer = AFARegistrationChallengeResponse$$serializer.INSTANCE;
            int i = f416047D047D;
            if (((f415047D047D047D + i) * i) % m479047D047D047D047D() != f414047D047D047D) {
                f416047D047D = m480047D047D047D();
                f414047D047D047D = 56;
            }
            int i2 = f416047D047D;
            if (((f415047D047D047D + i2) * i2) % f413047D047D047D047D != f414047D047D047D) {
                f416047D047D = 23;
                f414047D047D047D = m480047D047D047D();
            }
            return aFARegistrationChallengeResponse$$serializer;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0081\b\u0018\u0000  2\u00020\u0001:\u0002\u001f B-\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nB\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bJ\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J!\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eHÇ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006!"}, d2 = {"Lcom/inmobile/auth/api/AFARegistrationChallengeResponse$Data;", MMEConstants.EMPTY, "seen1", MMEConstants.EMPTY, "userAccountId", MMEConstants.EMPTY, "createCredOptions", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialCreationOptions;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/inmobile/auth/webauthn/PublicKeyCredentialCreationOptions;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;Lcom/inmobile/auth/webauthn/PublicKeyCredentialCreationOptions;)V", "getCreateCredOptions", "()Lcom/inmobile/auth/webauthn/PublicKeyCredentialCreationOptions;", "getUserAccountId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", MMEConstants.EMPTY, "other", "hashCode", "toString", "write$Self", MMEConstants.EMPTY, "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @Serializable
    public static final /* data */ class Data {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: ѽ047D047D047D047Dѽ047D, reason: contains not printable characters */
        public static int f417047D047D047D047D047D = 0;

        /* JADX INFO: renamed from: ѽ047Dѽѽѽ047D047D, reason: contains not printable characters */
        public static int f418047D047D047D = 2;

        /* JADX INFO: renamed from: ѽѽ047D047D047Dѽ047D, reason: contains not printable characters */
        public static int f419047D047D047D047D = 61;

        /* JADX INFO: renamed from: ѽѽѽѽѽ047D047D, reason: contains not printable characters */
        public static int f420047D047D = 1;
        private final PublicKeyCredentialCreationOptions createCredOptions;
        private final String userAccountId;

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/api/AFARegistrationChallengeResponse$Data$Companion;", MMEConstants.EMPTY, "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/api/AFARegistrationChallengeResponse$Data;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
        public static final class Companion {

            /* JADX INFO: renamed from: ю044Eююююю, reason: contains not printable characters */
            public static int f425044E = 0;

            /* JADX INFO: renamed from: ѽ047Dѽ047D047D047D047D, reason: contains not printable characters */
            public static int f426047D047D047D047D047D = 1;

            /* JADX INFO: renamed from: ѽѽ047D047D047D047D047D, reason: contains not printable characters */
            public static int f427047D047D047D047D047D = 2;

            /* JADX INFO: renamed from: ѽѽѽ047D047D047D047D, reason: contains not printable characters */
            public static int f428047D047D047D047D = 55;

            private Companion() {
            }

            /* JADX INFO: renamed from: ю044E044Eюююю, reason: contains not printable characters */
            public static int m488044E044E() {
                return 50;
            }

            /* JADX INFO: renamed from: юю044Eюююю, reason: contains not printable characters */
            public static int m489044E() {
                return 1;
            }

            public final KSerializer<Data> serializer() {
                if (((f428047D047D047D047D + m489044E()) * f428047D047D047D047D) % f427047D047D047D047D047D != f425044E) {
                    f428047D047D047D047D = 26;
                    f425044E = m488044E044E();
                }
                AFARegistrationChallengeResponse$Data$$serializer aFARegistrationChallengeResponse$Data$$serializer = AFARegistrationChallengeResponse$Data$$serializer.INSTANCE;
                int i = f428047D047D047D047D;
                if ((i * (f426047D047D047D047D047D + i)) % f427047D047D047D047D047D != 0) {
                    f428047D047D047D047D = 57;
                    f426047D047D047D047D047D = 60;
                }
                return aFARegistrationChallengeResponse$Data$$serializer;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            int i = f419047D047D047D047D;
            if ((i * (f420047D047D + i)) % f418047D047D047D != 0) {
                f419047D047D047D047D = m482047D047D047D();
                f417047D047D047D047D047D = m482047D047D047D();
            }
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = MMEConstants.EMPTY, imports = {}))
        public /* synthetic */ Data(int i, String str, PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, AFARegistrationChallengeResponse$Data$$serializer.INSTANCE.getDescriptor());
            }
            this.userAccountId = str;
            this.createCredOptions = publicKeyCredentialCreationOptions;
        }

        public static /* synthetic */ Data copy$default(Data data, String str, PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions, int i, Object obj) {
            int iM482047D047D047D = (m482047D047D047D() + f420047D047D) * m482047D047D047D();
            int i2 = f418047D047D047D;
            if (iM482047D047D047D % i2 != f417047D047D047D047D047D) {
                f419047D047D047D047D = 96;
                if ((96 * (f420047D047D + 96)) % i2 != 0) {
                    f419047D047D047D047D = m482047D047D047D();
                    f417047D047D047D047D047D = m482047D047D047D();
                }
                f417047D047D047D047D047D = 90;
            }
            if ((i & 1) != 0) {
                str = data.userAccountId;
            }
            if ((i & 2) != 0) {
                publicKeyCredentialCreationOptions = data.createCredOptions;
            }
            return data.copy(str, publicKeyCredentialCreationOptions);
        }

        @JvmStatic
        public static final void write$Self(Data self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Intrinsics.checkNotNullParameter(self, "self");
            Intrinsics.checkNotNullParameter(output, "output");
            Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
            output.encodeStringElement(serialDesc, 0, self.userAccountId);
            int i = f419047D047D047D047D;
            int i2 = f420047D047D;
            int i3 = f418047D047D047D;
            int i4 = ((i + i2) * i) % i3;
            int i5 = f417047D047D047D047D047D;
            if (i4 != i5) {
                if (((i2 + i) * i) % i3 != i5) {
                    f419047D047D047D047D = 62;
                    f417047D047D047D047D047D = m482047D047D047D();
                }
                f419047D047D047D047D = m482047D047D047D();
                f417047D047D047D047D047D = m482047D047D047D();
            }
            output.encodeSerializableElement(serialDesc, 1, PublicKeyCredentialCreationOptions$$serializer.INSTANCE, self.createCredOptions);
        }

        /* JADX INFO: renamed from: ѽ047D047Dѽѽ047D047D, reason: contains not printable characters */
        public static int m481047D047D047D047D() {
            return 1;
        }

        /* JADX INFO: renamed from: ѽѽ047Dѽѽ047D047D, reason: contains not printable characters */
        public static int m482047D047D047D() {
            return 85;
        }

        /* JADX INFO: renamed from: ѽѽѽ047Dѽ047D047D, reason: contains not printable characters */
        public static int m483047D047D047D() {
            return 2;
        }

        public final String component1() {
            int i = f419047D047D047D047D;
            int i2 = f420047D047D;
            int i3 = i + i2;
            int i4 = f418047D047D047D;
            if (((i2 + i) * i) % i4 != 0) {
                f419047D047D047D047D = 60;
                f417047D047D047D047D047D = 86;
            }
            if ((i3 * i) % i4 != f417047D047D047D047D047D) {
                f419047D047D047D047D = m482047D047D047D();
                f417047D047D047D047D047D = 43;
            }
            return this.userAccountId;
        }

        public final PublicKeyCredentialCreationOptions component2() {
            int i = f419047D047D047D047D;
            if (((f420047D047D + i) * i) % f418047D047D047D != f417047D047D047D047D047D) {
                f419047D047D047D047D = m482047D047D047D();
                f417047D047D047D047D047D = m482047D047D047D();
            }
            return this.createCredOptions;
        }

        public final Data copy(String userAccountId, PublicKeyCredentialCreationOptions createCredOptions) {
            Intrinsics.checkNotNullParameter(userAccountId, "userAccountId");
            Intrinsics.checkNotNullParameter(createCredOptions, "createCredOptions");
            Data data = new Data(userAccountId, createCredOptions);
            int iM482047D047D047D = m482047D047D047D();
            int i = f420047D047D;
            int i2 = iM482047D047D047D * (iM482047D047D047D + i);
            int i3 = f418047D047D047D;
            if (i2 % i3 != 0) {
                int i4 = f419047D047D047D047D;
                if ((i4 * (i + i4)) % i3 != 0) {
                    f419047D047D047D047D = m482047D047D047D();
                    f417047D047D047D047D047D = m482047D047D047D();
                }
                f419047D047D047D047D = m482047D047D047D();
                f417047D047D047D047D047D = 49;
            }
            return data;
        }

        public boolean equals(Object other) {
            if (this == other) {
                int i = f419047D047D047D047D;
                if ((i * (f420047D047D + i)) % m483047D047D047D() != 0) {
                    f419047D047D047D047D = 20;
                    f417047D047D047D047D047D = m482047D047D047D();
                }
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            if (((f419047D047D047D047D + m481047D047D047D047D()) * f419047D047D047D047D) % f418047D047D047D != f417047D047D047D047D047D) {
                f419047D047D047D047D = 94;
                f417047D047D047D047D047D = m482047D047D047D();
            }
            return Intrinsics.areEqual(this.userAccountId, data.userAccountId) && Intrinsics.areEqual(this.createCredOptions, data.createCredOptions);
        }

        public final PublicKeyCredentialCreationOptions getCreateCredOptions() {
            return this.createCredOptions;
        }

        public final String getUserAccountId() {
            int i = f419047D047D047D047D;
            if (((f420047D047D + i) * i) % f418047D047D047D != f417047D047D047D047D047D) {
                f419047D047D047D047D = m482047D047D047D();
                f417047D047D047D047D047D = 82;
            }
            return this.userAccountId;
        }

        public int hashCode() {
            int i = f419047D047D047D047D;
            if ((i * (f420047D047D + i)) % f418047D047D047D != 0) {
                f419047D047D047D047D = m482047D047D047D();
                f417047D047D047D047D047D = 65;
            }
            int iHashCode = this.userAccountId.hashCode();
            int i2 = f419047D047D047D047D;
            if ((i2 * (f420047D047D + i2)) % f418047D047D047D != 0) {
                f419047D047D047D047D = 37;
                f417047D047D047D047D047D = 7;
            }
            return (iHashCode * 31) + this.createCredOptions.hashCode();
        }

        public String toString() {
            String str = this.userAccountId;
            int i = f419047D047D047D047D;
            if ((i * (m481047D047D047D047D() + i)) % f418047D047D047D != 0) {
                f419047D047D047D047D = m482047D047D047D();
                f417047D047D047D047D047D = m482047D047D047D();
            }
            String str2 = "Data(userAccountId=" + str + ", createCredOptions=" + this.createCredOptions + ")";
            int i2 = f419047D047D047D047D;
            if (((f420047D047D + i2) * i2) % f418047D047D047D != f417047D047D047D047D047D) {
                f419047D047D047D047D = m482047D047D047D();
                f417047D047D047D047D047D = 77;
            }
            return str2;
        }

        public Data(String str, PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions) {
            Intrinsics.checkNotNullParameter(str, "userAccountId");
            Intrinsics.checkNotNullParameter(publicKeyCredentialCreationOptions, "createCredOptions");
            this.userAccountId = str;
            this.createCredOptions = publicKeyCredentialCreationOptions;
        }
    }

    static {
        int i = f407047D047D047D;
        if ((i * (f408047D047D047D + i)) % f406047D047D047D047D != 0) {
            f407047D047D047D = m473047D047D047D047D();
            f405047D047D047D047D = m473047D047D047D047D();
        }
        Companion companion = new Companion(null);
        int i2 = f407047D047D047D;
        if (((f408047D047D047D + i2) * i2) % f406047D047D047D047D != m472047D047D047D047D047D()) {
            f407047D047D047D = m473047D047D047D047D();
            f405047D047D047D047D = 95;
        }
        INSTANCE = companion;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = MMEConstants.EMPTY, imports = {}))
    public /* synthetic */ AFARegistrationChallengeResponse(int i, Data data, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, AFARegistrationChallengeResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.data = data;
    }

    @JvmStatic
    public static final void write$Self(AFARegistrationChallengeResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        int i = f407047D047D047D;
        if (((f408047D047D047D + i) * i) % f406047D047D047D047D != f405047D047D047D047D) {
            f407047D047D047D = m473047D047D047D047D();
            f405047D047D047D047D = m473047D047D047D047D();
            int i2 = f407047D047D047D;
            if (((f408047D047D047D + i2) * i2) % f406047D047D047D047D != m472047D047D047D047D047D()) {
                f407047D047D047D = m473047D047D047D047D();
                f405047D047D047D047D = m473047D047D047D047D();
            }
        }
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        output.encodeSerializableElement(serialDesc, 0, AFARegistrationChallengeResponse$Data$$serializer.INSTANCE, self.data);
    }

    /* JADX INFO: renamed from: ѽ047D047D047D047D047Dѽ, reason: contains not printable characters */
    public static int m472047D047D047D047D047D() {
        return 0;
    }

    /* JADX INFO: renamed from: ѽѽ047D047D047D047Dѽ, reason: contains not printable characters */
    public static int m473047D047D047D047D() {
        return 94;
    }

    public final Data getData() {
        int i = f407047D047D047D;
        int i2 = f408047D047D047D;
        int i3 = f406047D047D047D047D;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f405047D047D047D047D;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f407047D047D047D = 19;
                f405047D047D047D047D = m473047D047D047D047D();
            }
            f407047D047D047D = m473047D047D047D047D();
            f405047D047D047D047D = m473047D047D047D047D();
        }
        return this.data;
    }

    public AFARegistrationChallengeResponse(Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }
}
