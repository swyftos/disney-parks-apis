package com.coroutines.auth.api;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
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
@SerialName("afa_authentication_challenge_request")
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 \u001d2\u00020\u0001:\u0003\u001c\u001d\u001eB#\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J!\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bHÇ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/inmobile/auth/api/AFAAuthenticationChallengeRequest;", "Lcom/inmobile/auth/api/AFARequest;", "seen1", MMEConstants.EMPTY, "data", "Lcom/inmobile/auth/api/AFAAuthenticationChallengeRequest$Data;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/inmobile/auth/api/AFAAuthenticationChallengeRequest$Data;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Lcom/inmobile/auth/api/AFAAuthenticationChallengeRequest$Data;)V", "getData", "()Lcom/inmobile/auth/api/AFAAuthenticationChallengeRequest$Data;", "component1", "copy", "equals", MMEConstants.EMPTY, "other", MMEConstants.EMPTY, "hashCode", "toString", MMEConstants.EMPTY, "write$Self", MMEConstants.EMPTY, "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "Data", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
@Serializable
public final /* data */ class AFAAuthenticationChallengeRequest implements AFARequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: Ѝ040D040D040DЍ040D040D, reason: contains not printable characters */
    public static int f311040D040D040D040D040D = 0;

    /* JADX INFO: renamed from: Ѝ040DЍЍ040D040D040D, reason: contains not printable characters */
    public static int f312040D040D040D040D = 2;

    /* JADX INFO: renamed from: ЍЍ040DЍ040D040D040D, reason: contains not printable characters */
    public static int f313040D040D040D040D = 17;

    /* JADX INFO: renamed from: ЍЍЍЍ040D040D040D, reason: contains not printable characters */
    public static int f314040D040D040D = 1;
    private final Data data;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/api/AFAAuthenticationChallengeRequest$Companion;", MMEConstants.EMPTY, "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/api/AFAAuthenticationChallengeRequest;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: ѩ046904690469ѩѩѩ, reason: contains not printable characters */
        public static int f319046904690469 = 35;

        /* JADX INFO: renamed from: ѩ0469ѩѩ0469ѩѩ, reason: contains not printable characters */
        public static int f32004690469 = 1;

        /* JADX INFO: renamed from: ѩѩ0469ѩ0469ѩѩ, reason: contains not printable characters */
        public static int f32104690469 = 2;

        /* JADX INFO: renamed from: ѩѩѩѩ0469ѩѩ, reason: contains not printable characters */
        public static int f3220469;

        private Companion() {
        }

        /* JADX INFO: renamed from: ѩ04690469ѩ0469ѩѩ, reason: contains not printable characters */
        public static int m408046904690469() {
            return 72;
        }

        /* JADX INFO: renamed from: ѩѩѩ04690469ѩѩ, reason: contains not printable characters */
        public static int m40904690469() {
            return 0;
        }

        public final KSerializer<AFAAuthenticationChallengeRequest> serializer() {
            AFAAuthenticationChallengeRequest$$serializer aFAAuthenticationChallengeRequest$$serializer = AFAAuthenticationChallengeRequest$$serializer.INSTANCE;
            int i = f319046904690469;
            int i2 = f32004690469;
            int i3 = f32104690469;
            if (((i + i2) * i) % i3 != f3220469) {
                if (((i2 + i) * i) % i3 != m40904690469()) {
                    f319046904690469 = 48;
                    f3220469 = m408046904690469();
                }
                f319046904690469 = 65;
                f3220469 = m408046904690469();
            }
            return aFAAuthenticationChallengeRequest$$serializer;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0019\u001aB/\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u000bJ!\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018HÇ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/inmobile/auth/api/AFAAuthenticationChallengeRequest$Data;", MMEConstants.EMPTY, "seen1", MMEConstants.EMPTY, "afaToken", MMEConstants.EMPTY, "userAccountId", MMEConstants.EMPTY, "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;[BLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;[B)V", "getAfaToken", "()Ljava/lang/String;", "getUserAccountId$annotations", "()V", "getUserAccountId", "()[B", "write$Self", MMEConstants.EMPTY, "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @Serializable
    public static final class Data {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: ѩ0469046904690469ѩѩ, reason: contains not printable characters */
        public static int f3230469046904690469 = 1;

        /* JADX INFO: renamed from: ѩ0469ѩ04690469ѩѩ, reason: contains not printable characters */
        public static int f324046904690469 = 76;

        /* JADX INFO: renamed from: ѩѩ046904690469ѩѩ, reason: contains not printable characters */
        public static int f325046904690469 = 0;

        /* JADX INFO: renamed from: ѩѩѩѩѩ0469ѩ, reason: contains not printable characters */
        public static int f3260469 = 2;
        private final String afaToken;
        private final byte[] userAccountId;

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/api/AFAAuthenticationChallengeRequest$Data$Companion;", MMEConstants.EMPTY, "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/api/AFAAuthenticationChallengeRequest$Data;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
        public static final class Companion {

            /* JADX INFO: renamed from: ѩ04690469046904690469ѩ, reason: contains not printable characters */
            public static int f33104690469046904690469 = 1;

            /* JADX INFO: renamed from: ѩ04690469ѩ04690469ѩ, reason: contains not printable characters */
            public static int f3320469046904690469 = 0;

            /* JADX INFO: renamed from: ѩ0469ѩ046904690469ѩ, reason: contains not printable characters */
            public static int f3330469046904690469 = 2;

            /* JADX INFO: renamed from: ѩѩ0469ѩ04690469ѩ, reason: contains not printable characters */
            public static int f334046904690469 = 20;

            private Companion() {
            }

            /* JADX INFO: renamed from: ѩѩ0469046904690469ѩ, reason: contains not printable characters */
            public static int m4160469046904690469() {
                return 4;
            }

            /* JADX INFO: renamed from: ѩѩѩ046904690469ѩ, reason: contains not printable characters */
            public static int m417046904690469() {
                return 1;
            }

            public final KSerializer<Data> serializer() {
                int iM417046904690469 = f334046904690469 + m417046904690469();
                int i = f334046904690469;
                int i2 = iM417046904690469 * i;
                int i3 = (f33104690469046904690469 + i) * i;
                int i4 = f3330469046904690469;
                if (i3 % i4 != f3320469046904690469) {
                    f334046904690469 = 7;
                    f3320469046904690469 = 16;
                }
                if (i2 % i4 != f3320469046904690469) {
                    f334046904690469 = m4160469046904690469();
                    f3320469046904690469 = 69;
                }
                return AFAAuthenticationChallengeRequest$Data$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            int i = f324046904690469;
            if (((f3230469046904690469 + i) * i) % f3260469 != f325046904690469) {
                f324046904690469 = m41004690469();
                f325046904690469 = 16;
            }
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = MMEConstants.EMPTY, imports = {}))
        public /* synthetic */ Data(int i, String str, @Serializable(with = BytesAsBase64Serializer.class) byte[] bArr, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, AFAAuthenticationChallengeRequest$Data$$serializer.INSTANCE.getDescriptor());
            }
            this.afaToken = str;
            this.userAccountId = bArr;
        }

        @Serializable(with = BytesAsBase64Serializer.class)
        public static /* synthetic */ void getUserAccountId$annotations() {
        }

        @JvmStatic
        public static final void write$Self(Data self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Intrinsics.checkNotNullParameter(self, "self");
            int i = f324046904690469;
            if (((f3230469046904690469 + i) * i) % m41104690469() != f325046904690469) {
                f324046904690469 = 76;
                f325046904690469 = m41004690469();
            }
            Intrinsics.checkNotNullParameter(output, "output");
            Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
            output.encodeStringElement(serialDesc, 0, self.afaToken);
            BytesAsBase64Serializer bytesAsBase64Serializer = BytesAsBase64Serializer.INSTANCE;
            int i2 = f324046904690469;
            if (((f3230469046904690469 + i2) * i2) % f3260469 != f325046904690469) {
                f324046904690469 = m41004690469();
                f325046904690469 = m41004690469();
            }
            output.encodeNullableSerializableElement(serialDesc, 1, bytesAsBase64Serializer, self.userAccountId);
        }

        /* JADX INFO: renamed from: ѩ0469ѩѩѩ0469ѩ, reason: contains not printable characters */
        public static int m41004690469() {
            return 35;
        }

        /* JADX INFO: renamed from: ѩѩ0469ѩѩ0469ѩ, reason: contains not printable characters */
        public static int m41104690469() {
            return 2;
        }

        public final String getAfaToken() {
            String str = this.afaToken;
            int i = f324046904690469;
            if (((f3230469046904690469 + i) * i) % f3260469 != f325046904690469) {
                f324046904690469 = 34;
                f325046904690469 = m41004690469();
            }
            return str;
        }

        public final byte[] getUserAccountId() {
            int i = f324046904690469;
            int i2 = f3230469046904690469;
            int i3 = (i + i2) * i;
            int i4 = f3260469;
            if (((i2 + i) * i) % i4 != f325046904690469) {
                f324046904690469 = 21;
                f325046904690469 = m41004690469();
            }
            if (i3 % i4 != f325046904690469) {
                f324046904690469 = 2;
                f325046904690469 = m41004690469();
            }
            return this.userAccountId;
        }

        public Data(String str, byte[] bArr) {
            Intrinsics.checkNotNullParameter(str, "afaToken");
            this.afaToken = str;
            this.userAccountId = bArr;
        }
    }

    static {
        int i = f313040D040D040D040D;
        int i2 = f314040D040D040D;
        int i3 = f312040D040D040D040D;
        if (((i + i2) * i) % i3 != f311040D040D040D040D040D) {
            if ((i * (i2 + i)) % i3 != 0) {
                f313040D040D040D040D = 51;
                f311040D040D040D040D040D = m401040D040D040D040D();
            }
            f313040D040D040D040D = 91;
            f311040D040D040D040D040D = m401040D040D040D040D();
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = MMEConstants.EMPTY, imports = {}))
    public /* synthetic */ AFAAuthenticationChallengeRequest(int i, Data data, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, AFAAuthenticationChallengeRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.data = data;
    }

    public static /* synthetic */ AFAAuthenticationChallengeRequest copy$default(AFAAuthenticationChallengeRequest aFAAuthenticationChallengeRequest, Data data, int i, Object obj) {
        int i2 = i & 1;
        int i3 = f313040D040D040D040D;
        if ((i3 * (f314040D040D040D + i3)) % f312040D040D040D040D != 0) {
            f313040D040D040D040D = 84;
            f311040D040D040D040D040D = 99;
        }
        if (i2 != 0) {
            data = aFAAuthenticationChallengeRequest.data;
            if (((f313040D040D040D040D + m400040D040D040D040D040D()) * f313040D040D040D040D) % m402040D040D040D040D() != f311040D040D040D040D040D) {
                f313040D040D040D040D = 55;
                f311040D040D040D040D040D = m401040D040D040D040D();
            }
        }
        return aFAAuthenticationChallengeRequest.copy(data);
    }

    @JvmStatic
    public static final void write$Self(AFAAuthenticationChallengeRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        int i = f313040D040D040D040D;
        if ((i * (f314040D040D040D + i)) % m402040D040D040D040D() != 0) {
            f313040D040D040D040D = m401040D040D040D040D();
            f311040D040D040D040D040D = m401040D040D040D040D();
        }
        int i2 = f313040D040D040D040D;
        if ((i2 * (f314040D040D040D + i2)) % m402040D040D040D040D() != 0) {
            f313040D040D040D040D = m401040D040D040D040D();
            f311040D040D040D040D040D = m401040D040D040D040D();
        }
        output.encodeSerializableElement(serialDesc, 0, AFAAuthenticationChallengeRequest$Data$$serializer.INSTANCE, self.data);
    }

    /* JADX INFO: renamed from: Ѝ040D040DЍ040D040D040D, reason: contains not printable characters */
    public static int m400040D040D040D040D040D() {
        return 1;
    }

    /* JADX INFO: renamed from: ЍЍ040D040DЍ040D040D, reason: contains not printable characters */
    public static int m401040D040D040D040D() {
        return 13;
    }

    /* JADX INFO: renamed from: ЍЍЍ040D040D040D040D, reason: contains not printable characters */
    public static int m402040D040D040D040D() {
        return 2;
    }

    public final Data component1() {
        Data data = this.data;
        int i = f313040D040D040D040D;
        if (((f314040D040D040D + i) * i) % f312040D040D040D040D != f311040D040D040D040D040D) {
            f313040D040D040D040D = m401040D040D040D040D();
            f311040D040D040D040D040D = m401040D040D040D040D();
        }
        return data;
    }

    public final AFAAuthenticationChallengeRequest copy(Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        AFAAuthenticationChallengeRequest aFAAuthenticationChallengeRequest = new AFAAuthenticationChallengeRequest(data);
        int i = f313040D040D040D040D;
        if ((i * (m400040D040D040D040D040D() + i)) % f312040D040D040D040D != 0) {
            f313040D040D040D040D = 37;
            f311040D040D040D040D040D = m401040D040D040D040D();
        }
        return aFAAuthenticationChallengeRequest;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        boolean z = other instanceof AFAAuthenticationChallengeRequest;
        int i = f313040D040D040D040D;
        int i2 = f314040D040D040D;
        int i3 = f312040D040D040D040D;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f311040D040D040D040D040D;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f313040D040D040D040D = m401040D040D040D040D();
                f311040D040D040D040D040D = m401040D040D040D040D();
            }
            f313040D040D040D040D = 70;
            f311040D040D040D040D040D = 86;
        }
        return z && Intrinsics.areEqual(this.data, ((AFAAuthenticationChallengeRequest) other).data);
    }

    public final Data getData() {
        Data data = this.data;
        int iM401040D040D040D040D = (m401040D040D040D040D() + f314040D040D040D) * m401040D040D040D040D();
        int i = f312040D040D040D040D;
        if (iM401040D040D040D040D % i != f311040D040D040D040D040D) {
            int i2 = f313040D040D040D040D;
            if ((i2 * (f314040D040D040D + i2)) % i != 0) {
                f313040D040D040D040D = 60;
                f311040D040D040D040D040D = 90;
            }
            f311040D040D040D040D040D = m401040D040D040D040D();
        }
        return data;
    }

    public int hashCode() {
        int iM401040D040D040D040D = (m401040D040D040D040D() + f314040D040D040D) * m401040D040D040D040D();
        int i = f312040D040D040D040D;
        if (iM401040D040D040D040D % i != f311040D040D040D040D040D) {
            int i2 = f313040D040D040D040D;
            if ((i2 * (f314040D040D040D + i2)) % i != 0) {
                f313040D040D040D040D = m401040D040D040D040D();
                f311040D040D040D040D040D = 22;
            }
            f313040D040D040D040D = m401040D040D040D040D();
            f311040D040D040D040D040D = m401040D040D040D040D();
        }
        return this.data.hashCode();
    }

    public String toString() {
        Data data = this.data;
        int i = f313040D040D040D040D;
        int i2 = f314040D040D040D;
        int i3 = i * (i + i2);
        int i4 = f312040D040D040D040D;
        if (i3 % i4 != 0) {
            f313040D040D040D040D = 36;
            f311040D040D040D040D040D = 68;
            if ((36 * (i2 + 36)) % i4 != 0) {
                f313040D040D040D040D = 92;
                f311040D040D040D040D040D = m401040D040D040D040D();
            }
        }
        return "AFAAuthenticationChallengeRequest(data=" + data + ")";
    }

    public AFAAuthenticationChallengeRequest(Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }
}
