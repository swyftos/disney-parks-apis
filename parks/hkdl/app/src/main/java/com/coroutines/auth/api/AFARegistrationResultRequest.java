package com.coroutines.auth.api;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.coroutines.auth.webauthn.PublicKeyCredentialForAttestation;
import com.coroutines.auth.webauthn.PublicKeyCredentialForAttestation$$serializer;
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
@SerialName("afa_registration_result_request")
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 \u001d2\u00020\u0001:\u0003\u001c\u001d\u001eB#\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J!\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bHÇ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/inmobile/auth/api/AFARegistrationResultRequest;", "Lcom/inmobile/auth/api/AFARequest;", "seen1", MMEConstants.EMPTY, "data", "Lcom/inmobile/auth/api/AFARegistrationResultRequest$Data;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/inmobile/auth/api/AFARegistrationResultRequest$Data;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Lcom/inmobile/auth/api/AFARegistrationResultRequest$Data;)V", "getData", "()Lcom/inmobile/auth/api/AFARegistrationResultRequest$Data;", "component1", "copy", "equals", MMEConstants.EMPTY, "other", MMEConstants.EMPTY, "hashCode", "toString", MMEConstants.EMPTY, "write$Self", MMEConstants.EMPTY, "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "Data", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
@Serializable
public final /* data */ class AFARegistrationResultRequest implements AFARequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ю044E044E044Eююю, reason: contains not printable characters */
    public static int f429044E044E044E = 2;

    /* JADX INFO: renamed from: ю044E044Eю044Eюю, reason: contains not printable characters */
    public static int f430044E044E044E = 0;

    /* JADX INFO: renamed from: юю044E044Eююю, reason: contains not printable characters */
    public static int f431044E044E = 1;

    /* JADX INFO: renamed from: юююю044Eюю, reason: contains not printable characters */
    public static int f432044E = 94;
    private final Data data;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/api/AFARegistrationResultRequest$Companion;", MMEConstants.EMPTY, "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/api/AFARegistrationResultRequest;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: ю044Eю044Eю044Eю, reason: contains not printable characters */
        public static int f437044E044E044E = 1;

        /* JADX INFO: renamed from: юю044E044Eю044Eю, reason: contains not printable characters */
        public static int f438044E044E044E = 2;

        /* JADX INFO: renamed from: ююю044Eю044Eю, reason: contains not printable characters */
        public static int f439044E044E = 34;

        private Companion() {
        }

        /* JADX INFO: renamed from: ю044E044E044Eю044Eю, reason: contains not printable characters */
        public static int m499044E044E044E044E() {
            return 61;
        }

        /* JADX INFO: renamed from: юююю044E044Eю, reason: contains not printable characters */
        public static int m500044E044E() {
            return 0;
        }

        public final KSerializer<AFARegistrationResultRequest> serializer() {
            AFARegistrationResultRequest$$serializer aFARegistrationResultRequest$$serializer = AFARegistrationResultRequest$$serializer.INSTANCE;
            int i = f439044E044E;
            int i2 = f437044E044E044E;
            int i3 = f438044E044E044E;
            if (((i + i2) * i) % i3 != 0) {
                if (((i2 + i) * i) % i3 != m500044E044E()) {
                    f439044E044E = 13;
                    f437044E044E044E = m499044E044E044E044E();
                }
                f439044E044E = m499044E044E044E044E();
                f437044E044E044E = 46;
            }
            return aFARegistrationResultRequest$$serializer;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB9\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fB\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\rJ!\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cHÇ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/inmobile/auth/api/AFARegistrationResultRequest$Data;", MMEConstants.EMPTY, "seen1", MMEConstants.EMPTY, "afaToken", MMEConstants.EMPTY, "userAccountId", MMEConstants.EMPTY, "createCredResult", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialForAttestation;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;[BLcom/inmobile/auth/webauthn/PublicKeyCredentialForAttestation;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;[BLcom/inmobile/auth/webauthn/PublicKeyCredentialForAttestation;)V", "getAfaToken", "()Ljava/lang/String;", "getCreateCredResult", "()Lcom/inmobile/auth/webauthn/PublicKeyCredentialForAttestation;", "getUserAccountId$annotations", "()V", "getUserAccountId", "()[B", "write$Self", MMEConstants.EMPTY, "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @Serializable
    public static final class Data {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: ю044E044E044E044E044Eю, reason: contains not printable characters */
        public static int f440044E044E044E044E044E = 0;

        /* JADX INFO: renamed from: ю044E044Eю044E044Eю, reason: contains not printable characters */
        public static int f441044E044E044E044E = 2;

        /* JADX INFO: renamed from: ю044Eюю044E044Eю, reason: contains not printable characters */
        public static int f442044E044E044E = 23;

        /* JADX INFO: renamed from: юю044Eю044E044Eю, reason: contains not printable characters */
        public static int f443044E044E044E = 1;
        private final String afaToken;
        private final PublicKeyCredentialForAttestation createCredResult;
        private final byte[] userAccountId;

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/api/AFARegistrationResultRequest$Data$Companion;", MMEConstants.EMPTY, "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/api/AFARegistrationResultRequest$Data;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
        public static final class Companion {

            /* JADX INFO: renamed from: ю044E044Eю044Eю044E, reason: contains not printable characters */
            public static int f448044E044E044E044E = 1;

            /* JADX INFO: renamed from: ю044Eюю044Eю044E, reason: contains not printable characters */
            public static int f449044E044E044E = 5;

            /* JADX INFO: renamed from: юю044Eю044Eю044E, reason: contains not printable characters */
            public static int f450044E044E044E = 0;

            /* JADX INFO: renamed from: ююю044E044Eю044E, reason: contains not printable characters */
            public static int f451044E044E044E = 2;

            private Companion() {
            }

            /* JADX INFO: renamed from: ю044Eю044E044Eю044E, reason: contains not printable characters */
            public static int m510044E044E044E044E() {
                return 59;
            }

            public final KSerializer<Data> serializer() {
                AFARegistrationResultRequest$Data$$serializer aFARegistrationResultRequest$Data$$serializer = AFARegistrationResultRequest$Data$$serializer.INSTANCE;
                int i = f449044E044E044E;
                if (((f448044E044E044E044E + i) * i) % f451044E044E044E != f450044E044E044E) {
                    f449044E044E044E = 78;
                    f450044E044E044E = m510044E044E044E044E();
                }
                return aFARegistrationResultRequest$Data$$serializer;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = MMEConstants.EMPTY, imports = {}))
        public /* synthetic */ Data(int i, String str, @Serializable(with = BytesAsBase64Serializer.class) byte[] bArr, PublicKeyCredentialForAttestation publicKeyCredentialForAttestation, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (i & 7)) {
                PluginExceptionsKt.throwMissingFieldException(i, 7, AFARegistrationResultRequest$Data$$serializer.INSTANCE.getDescriptor());
            }
            this.afaToken = str;
            this.userAccountId = bArr;
            this.createCredResult = publicKeyCredentialForAttestation;
        }

        @Serializable(with = BytesAsBase64Serializer.class)
        public static /* synthetic */ void getUserAccountId$annotations() {
            int i = f442044E044E044E;
            if (((f443044E044E044E + i) * i) % f441044E044E044E044E != m502044E044E044E044E()) {
                f442044E044E044E = 92;
                f443044E044E044E = 75;
            }
        }

        @JvmStatic
        public static final void write$Self(Data self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Intrinsics.checkNotNullParameter(self, "self");
            int i = f442044E044E044E;
            if ((i * (f443044E044E044E + i)) % f441044E044E044E044E != 0) {
                f442044E044E044E = m503044E044E044E();
                f440044E044E044E044E044E = m503044E044E044E();
            }
            Intrinsics.checkNotNullParameter(output, "output");
            Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
            output.encodeStringElement(serialDesc, 0, self.afaToken);
            output.encodeSerializableElement(serialDesc, 1, BytesAsBase64Serializer.INSTANCE, self.userAccountId);
            output.encodeSerializableElement(serialDesc, 2, PublicKeyCredentialForAttestation$$serializer.INSTANCE, self.createCredResult);
        }

        /* JADX INFO: renamed from: ю044Eю044E044E044Eю, reason: contains not printable characters */
        public static int m501044E044E044E044E() {
            return 1;
        }

        /* JADX INFO: renamed from: юю044E044E044E044Eю, reason: contains not printable characters */
        public static int m502044E044E044E044E() {
            return 0;
        }

        /* JADX INFO: renamed from: ююю044E044E044Eю, reason: contains not printable characters */
        public static int m503044E044E044E() {
            return 9;
        }

        /* JADX INFO: renamed from: юююююю044E, reason: contains not printable characters */
        public static int m504044E() {
            return 2;
        }

        public final String getAfaToken() {
            int i = f442044E044E044E;
            if ((i * (f443044E044E044E + i)) % f441044E044E044E044E != 0) {
                f442044E044E044E = 58;
                f443044E044E044E = m503044E044E044E();
            }
            String str = this.afaToken;
            int i2 = f442044E044E044E;
            if ((i2 * (f443044E044E044E + i2)) % f441044E044E044E044E != 0) {
                f442044E044E044E = m503044E044E044E();
                f443044E044E044E = 26;
            }
            return str;
        }

        public final PublicKeyCredentialForAttestation getCreateCredResult() {
            int iM503044E044E044E = m503044E044E044E();
            int i = f443044E044E044E;
            if ((iM503044E044E044E * (iM503044E044E044E + i)) % f441044E044E044E044E != 0) {
                int i2 = f442044E044E044E;
                if (((i + i2) * i2) % m504044E() != f440044E044E044E044E044E) {
                    f442044E044E044E = m503044E044E044E();
                    f440044E044E044E044E044E = m503044E044E044E();
                }
                f442044E044E044E = 25;
                f443044E044E044E = 13;
            }
            return this.createCredResult;
        }

        public final byte[] getUserAccountId() {
            byte[] bArr = this.userAccountId;
            int i = f442044E044E044E;
            int iM501044E044E044E044E = i * (m501044E044E044E044E() + i);
            int i2 = f441044E044E044E044E;
            int i3 = f442044E044E044E;
            if ((i3 * (f443044E044E044E + i3)) % i2 != 0) {
                f442044E044E044E = m503044E044E044E();
                f443044E044E044E = m503044E044E044E();
            }
            if (iM501044E044E044E044E % i2 != 0) {
                f442044E044E044E = 90;
                f443044E044E044E = 93;
            }
            return bArr;
        }

        public Data(String str, byte[] bArr, PublicKeyCredentialForAttestation publicKeyCredentialForAttestation) {
            Intrinsics.checkNotNullParameter(str, "afaToken");
            Intrinsics.checkNotNullParameter(bArr, "userAccountId");
            Intrinsics.checkNotNullParameter(publicKeyCredentialForAttestation, "createCredResult");
            this.afaToken = str;
            this.userAccountId = bArr;
            this.createCredResult = publicKeyCredentialForAttestation;
        }
    }

    static {
        int i = f432044E;
        if ((i * (f431044E044E + i)) % f429044E044E044E != 0) {
            f432044E = 63;
            f430044E044E044E = 39;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = MMEConstants.EMPTY, imports = {}))
    public /* synthetic */ AFARegistrationResultRequest(int i, Data data, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, AFARegistrationResultRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.data = data;
    }

    public static /* synthetic */ AFARegistrationResultRequest copy$default(AFARegistrationResultRequest aFARegistrationResultRequest, Data data, int i, Object obj) {
        if ((i & 1) != 0) {
            int i2 = f432044E;
            if (((f431044E044E + i2) * i2) % f429044E044E044E != f430044E044E044E) {
                int iM493044E = m493044E();
                int i3 = f432044E;
                if (((f431044E044E + i3) * i3) % f429044E044E044E != f430044E044E044E) {
                    f432044E = 18;
                    f430044E044E044E = 51;
                }
                f432044E = iM493044E;
                f430044E044E044E = 38;
            }
            data = aFARegistrationResultRequest.data;
        }
        return aFARegistrationResultRequest.copy(data);
    }

    @JvmStatic
    public static final void write$Self(AFARegistrationResultRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        int i = f432044E;
        if ((i * (f431044E044E + i)) % m492044E044E() != 0) {
            f432044E = 63;
            f430044E044E044E = 14;
        }
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        int i2 = f432044E;
        if (((f431044E044E + i2) * i2) % f429044E044E044E != f430044E044E044E) {
            f432044E = 88;
            f430044E044E044E = 50;
        }
        output.encodeSerializableElement(serialDesc, 0, AFARegistrationResultRequest$Data$$serializer.INSTANCE, self.data);
    }

    /* JADX INFO: renamed from: ю044Eю044Eююю, reason: contains not printable characters */
    public static int m490044E044E() {
        return 0;
    }

    /* JADX INFO: renamed from: ю044Eюю044Eюю, reason: contains not printable characters */
    public static int m491044E044E() {
        return 1;
    }

    /* JADX INFO: renamed from: юю044Eю044Eюю, reason: contains not printable characters */
    public static int m492044E044E() {
        return 2;
    }

    /* JADX INFO: renamed from: ююю044Eююю, reason: contains not printable characters */
    public static int m493044E() {
        return 15;
    }

    public final Data component1() {
        int iM491044E044E = f432044E + m491044E044E();
        int i = f432044E;
        int i2 = f429044E044E044E;
        if ((iM491044E044E * i) % i2 != f430044E044E044E) {
            if ((i * (f431044E044E + i)) % i2 != 0) {
                f432044E = m493044E();
                f430044E044E044E = 86;
            }
            f432044E = 96;
            f430044E044E044E = m493044E();
        }
        return this.data;
    }

    public final AFARegistrationResultRequest copy(Data data) {
        int i = f432044E;
        if (((f431044E044E + i) * i) % f429044E044E044E != m490044E044E()) {
            int i2 = f432044E;
            if ((i2 * (f431044E044E + i2)) % f429044E044E044E != 0) {
                f432044E = m493044E();
                f430044E044E044E = m493044E();
            }
            f432044E = m493044E();
            f430044E044E044E = 84;
        }
        Intrinsics.checkNotNullParameter(data, "data");
        return new AFARegistrationResultRequest(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AFARegistrationResultRequest)) {
            return false;
        }
        Data data = this.data;
        Data data2 = ((AFARegistrationResultRequest) other).data;
        int i = f432044E;
        if (((f431044E044E + i) * i) % f429044E044E044E != f430044E044E044E) {
            f432044E = 90;
            f430044E044E044E = 9;
        }
        boolean zAreEqual = Intrinsics.areEqual(data, data2);
        int i2 = f432044E;
        if (((f431044E044E + i2) * i2) % f429044E044E044E != f430044E044E044E) {
            f432044E = m493044E();
            f430044E044E044E = 45;
        }
        return zAreEqual;
    }

    public final Data getData() {
        if (((m493044E() + f431044E044E) * m493044E()) % f429044E044E044E != m490044E044E()) {
            f431044E044E = m493044E();
        }
        return this.data;
    }

    public int hashCode() {
        Data data = this.data;
        int i = f432044E;
        int i2 = f431044E044E;
        int i3 = i + i2;
        int i4 = i * (i2 + i);
        int i5 = f429044E044E044E;
        if (i4 % i5 != 0) {
            f432044E = 60;
            f430044E044E044E = 66;
        }
        if ((i3 * f432044E) % i5 != f430044E044E044E) {
            f432044E = m493044E();
            f430044E044E044E = 72;
        }
        return data.hashCode();
    }

    public String toString() {
        return "AFARegistrationResultRequest(data=" + this.data + ")";
    }

    public AFARegistrationResultRequest(Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }
}
