package com.coroutines.auth.api;

import com.coroutines.auth.webauthn.PublicKeyCredentialForAssertion;
import com.coroutines.auth.webauthn.PublicKeyCredentialForAssertion$$serializer;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SerialName("afa_authentication_result_request")
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 \u001d2\u00020\u0001:\u0003\u001c\u001d\u001eB#\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J!\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bHÇ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/inmobile/auth/api/AFAAuthenticationResultRequest;", "Lcom/inmobile/auth/api/AFARequest;", "seen1", "", "data", "Lcom/inmobile/auth/api/AFAAuthenticationResultRequest$Data;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/inmobile/auth/api/AFAAuthenticationResultRequest$Data;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Lcom/inmobile/auth/api/AFAAuthenticationResultRequest$Data;)V", "getData", "()Lcom/inmobile/auth/api/AFAAuthenticationResultRequest$Data;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "Data", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
public final /* data */ class AFAAuthenticationResultRequest implements AFARequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: Я042F042FЯ042FЯЯ, reason: contains not printable characters */
    public static int f399042F042F042F = 0;

    /* JADX INFO: renamed from: ЯЯ042FЯ042FЯЯ, reason: contains not printable characters */
    public static int f400042F042F = 16;

    /* JADX INFO: renamed from: ЯЯЯ042F042FЯЯ, reason: contains not printable characters */
    public static int f401042F042F = 1;

    /* JADX INFO: renamed from: ЯЯЯЯЯ042FЯ, reason: contains not printable characters */
    public static int f402042F = 2;

    @NotNull
    private final Data data;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/api/AFAAuthenticationResultRequest$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/api/AFAAuthenticationResultRequest;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: Я042F042FЯ042F042FЯ, reason: contains not printable characters */
        public static int f407042F042F042F042F = 1;

        /* JADX INFO: renamed from: Я042FЯ042F042F042FЯ, reason: contains not printable characters */
        public static int f408042F042F042F042F = 68;

        /* JADX INFO: renamed from: ЯЯ042F042F042F042FЯ, reason: contains not printable characters */
        public static int f409042F042F042F042F = 0;

        /* JADX INFO: renamed from: ЯЯЯ042F042F042FЯ, reason: contains not printable characters */
        public static int f410042F042F042F = 2;

        private Companion() {
        }

        /* JADX INFO: renamed from: ЯЯ042FЯ042F042FЯ, reason: contains not printable characters */
        public static int m884042F042F042F() {
            return 87;
        }

        @NotNull
        public final KSerializer<AFAAuthenticationResultRequest> serializer() {
            AFAAuthenticationResultRequest$$serializer aFAAuthenticationResultRequest$$serializer = AFAAuthenticationResultRequest$$serializer.INSTANCE;
            int iM884042F042F042F = m884042F042F042F();
            if ((iM884042F042F042F * (f407042F042F042F042F + iM884042F042F042F)) % f410042F042F042F != 0) {
                f407042F042F042F042F = m884042F042F042F();
            }
            return aFAAuthenticationResultRequest$$serializer;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB9\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fB\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\rJ!\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cHÇ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/inmobile/auth/api/AFAAuthenticationResultRequest$Data;", "", "seen1", "", "afaToken", "", "userAccountId", "", "getCredResult", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialForAssertion;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;[BLcom/inmobile/auth/webauthn/PublicKeyCredentialForAssertion;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;[BLcom/inmobile/auth/webauthn/PublicKeyCredentialForAssertion;)V", "getAfaToken", "()Ljava/lang/String;", "getGetCredResult", "()Lcom/inmobile/auth/webauthn/PublicKeyCredentialForAssertion;", "getUserAccountId$annotations", "()V", "getUserAccountId", "()[B", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Serializable
    public static final class Data {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: Я042F042F042F042F042FЯ, reason: contains not printable characters */
        public static int f411042F042F042F042F042F = 50;

        /* JADX INFO: renamed from: Я042FЯЯЯЯ042F, reason: contains not printable characters */
        public static int f412042F042F = 1;

        /* JADX INFO: renamed from: ЯЯЯ042FЯЯ042F, reason: contains not printable characters */
        public static int f413042F042F = 2;

        /* JADX INFO: renamed from: ЯЯЯЯЯЯ042F, reason: contains not printable characters */
        public static int f414042F;

        @NotNull
        private final String afaToken;

        @NotNull
        private final PublicKeyCredentialForAssertion getCredResult;

        @NotNull
        private final byte[] userAccountId;

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/api/AFAAuthenticationResultRequest$Data$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/api/AFAAuthenticationResultRequest$Data;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {

            /* JADX INFO: renamed from: Я042F042F042F042FЯ042F, reason: contains not printable characters */
            public static int f419042F042F042F042F042F = 0;

            /* JADX INFO: renamed from: Я042FЯЯЯ042F042F, reason: contains not printable characters */
            public static int f420042F042F042F = 2;

            /* JADX INFO: renamed from: ЯЯ042F042F042FЯ042F, reason: contains not printable characters */
            public static int f421042F042F042F042F = 14;

            /* JADX INFO: renamed from: ЯЯЯЯЯ042F042F, reason: contains not printable characters */
            public static int f422042F042F = 1;

            private Companion() {
            }

            /* JADX INFO: renamed from: Я042F042FЯЯ042F042F, reason: contains not printable characters */
            public static int m893042F042F042F042F() {
                return 1;
            }

            /* JADX INFO: renamed from: ЯЯ042FЯЯ042F042F, reason: contains not printable characters */
            public static int m894042F042F042F() {
                return 60;
            }

            @NotNull
            public final KSerializer<Data> serializer() {
                AFAAuthenticationResultRequest$Data$$serializer aFAAuthenticationResultRequest$Data$$serializer = AFAAuthenticationResultRequest$Data$$serializer.INSTANCE;
                int i = f421042F042F042F042F;
                if (((f422042F042F + i) * i) % f420042F042F042F != f419042F042F042F042F042F) {
                    int iM894042F042F042F = m894042F042F042F();
                    f421042F042F042F042F = iM894042F042F042F;
                    f419042F042F042F042F042F = 65;
                    if ((iM894042F042F042F * (m893042F042F042F042F() + iM894042F042F042F)) % f420042F042F042F != 0) {
                        f421042F042F042F042F = 83;
                        f419042F042F042F042F042F = 53;
                    }
                }
                return aFAAuthenticationResultRequest$Data$$serializer;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            int i = f411042F042F042F042F042F;
            int i2 = f412042F042F;
            int i3 = f413042F042F;
            if (((i + i2) * i) % i3 != 0) {
                if ((i * (i2 + i)) % i3 != 0) {
                    f411042F042F042F042F042F = 77;
                    f414042F = m885042F042F042F();
                }
                f411042F042F042F042F042F = 18;
                f414042F = 43;
            }
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
        public /* synthetic */ Data(int i, String str, @Serializable(with = BytesAsBase64Serializer.class) byte[] bArr, PublicKeyCredentialForAssertion publicKeyCredentialForAssertion, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (i & 7)) {
                PluginExceptionsKt.throwMissingFieldException(i, 7, AFAAuthenticationResultRequest$Data$$serializer.INSTANCE.getDescriptor());
            }
            this.afaToken = str;
            this.userAccountId = bArr;
            this.getCredResult = publicKeyCredentialForAssertion;
        }

        @Serializable(with = BytesAsBase64Serializer.class)
        public static /* synthetic */ void getUserAccountId$annotations() {
            int i = f411042F042F042F042F042F;
            if (((f412042F042F + i) * i) % f413042F042F != f414042F) {
                f411042F042F042F042F042F = 20;
                f414042F = m885042F042F042F();
            }
        }

        @JvmStatic
        public static final void write$Self(@NotNull Data self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
            Intrinsics.checkNotNullParameter(self, "self");
            Intrinsics.checkNotNullParameter(output, "output");
            Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
            output.encodeStringElement(serialDesc, 0, self.afaToken);
            BytesAsBase64Serializer bytesAsBase64Serializer = BytesAsBase64Serializer.INSTANCE;
            int i = f411042F042F042F042F042F;
            if (((f412042F042F + i) * i) % f413042F042F != 0) {
                f411042F042F042F042F042F = m885042F042F042F();
                f414042F = m885042F042F042F();
            }
            if ((i * (f412042F042F + i)) % f413042F042F != 0) {
                f411042F042F042F042F042F = m885042F042F042F();
                f414042F = 36;
            }
            output.encodeSerializableElement(serialDesc, 1, bytesAsBase64Serializer, self.userAccountId);
            output.encodeSerializableElement(serialDesc, 2, PublicKeyCredentialForAssertion$$serializer.INSTANCE, self.getCredResult);
        }

        /* JADX INFO: renamed from: Я042F042FЯЯЯ042F, reason: contains not printable characters */
        public static int m885042F042F042F() {
            return 82;
        }

        /* JADX INFO: renamed from: Я042FЯ042FЯЯ042F, reason: contains not printable characters */
        public static int m886042F042F042F() {
            return 0;
        }

        /* JADX INFO: renamed from: ЯЯ042F042FЯЯ042F, reason: contains not printable characters */
        public static int m887042F042F042F() {
            return 1;
        }

        /* JADX INFO: renamed from: ЯЯ042FЯЯЯ042F, reason: contains not printable characters */
        public static int m888042F042F() {
            return 2;
        }

        @NotNull
        public final String getAfaToken() {
            int i = f411042F042F042F042F042F;
            if (((f412042F042F + i) * i) % f413042F042F != f414042F) {
                f411042F042F042F042F042F = m885042F042F042F();
                f414042F = 4;
            }
            int i2 = f411042F042F042F042F042F;
            if (((f412042F042F + i2) * i2) % m888042F042F() != f414042F) {
                f411042F042F042F042F042F = m885042F042F042F();
                f414042F = 24;
            }
            return this.afaToken;
        }

        @NotNull
        public final PublicKeyCredentialForAssertion getGetCredResult() {
            int i = f411042F042F042F042F042F;
            if (((f412042F042F + i) * i) % f413042F042F != f414042F) {
                f411042F042F042F042F042F = 39;
                f414042F = 6;
            }
            return this.getCredResult;
        }

        @NotNull
        public final byte[] getUserAccountId() {
            int i = f411042F042F042F042F042F;
            if (((f412042F042F + i) * i) % f413042F042F != m886042F042F042F()) {
                if (((f411042F042F042F042F042F + m887042F042F042F()) * f411042F042F042F042F042F) % f413042F042F != f414042F) {
                    f411042F042F042F042F042F = m885042F042F042F();
                    f414042F = 1;
                }
                f411042F042F042F042F042F = m885042F042F042F();
                f414042F = m885042F042F042F();
            }
            return this.userAccountId;
        }

        public Data(@NotNull String str, @NotNull byte[] bArr, @NotNull PublicKeyCredentialForAssertion publicKeyCredentialForAssertion) {
            Intrinsics.checkNotNullParameter(str, "afaToken");
            Intrinsics.checkNotNullParameter(bArr, "userAccountId");
            Intrinsics.checkNotNullParameter(publicKeyCredentialForAssertion, "getCredResult");
            this.afaToken = str;
            this.userAccountId = bArr;
            this.getCredResult = publicKeyCredentialForAssertion;
        }
    }

    static {
        int i = f400042F042F;
        int i2 = f401042F042F;
        int i3 = (i + i2) * i;
        if ((i * (i2 + i)) % f402042F != 0) {
            f400042F042F = m878042F042F042F();
            f399042F042F042F = 11;
        }
        if (i3 % f402042F != f399042F042F042F) {
            f400042F042F = m878042F042F042F();
            f399042F042F042F = 30;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ AFAAuthenticationResultRequest(int i, Data data, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, AFAAuthenticationResultRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.data = data;
    }

    public static /* synthetic */ AFAAuthenticationResultRequest copy$default(AFAAuthenticationResultRequest aFAAuthenticationResultRequest, Data data, int i, Object obj) {
        int i2 = f400042F042F;
        if (((f401042F042F + i2) * i2) % f402042F != m877042F042F()) {
            f400042F042F = m878042F042F042F();
            f399042F042F042F = 62;
        }
        if ((i & 1) != 0) {
            data = aFAAuthenticationResultRequest.data;
        }
        int i3 = f400042F042F;
        if (((f401042F042F + i3) * i3) % f402042F != f399042F042F042F) {
            f400042F042F = m878042F042F042F();
            f399042F042F042F = 79;
        }
        return aFAAuthenticationResultRequest.copy(data);
    }

    @JvmStatic
    public static final void write$Self(@NotNull AFAAuthenticationResultRequest self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        int iM875042F042F042F042F = f400042F042F + m875042F042F042F042F();
        int i = f400042F042F;
        int i2 = f402042F;
        if ((iM875042F042F042F042F * i) % i2 != f399042F042F042F) {
            if ((i * (f401042F042F + i)) % i2 != 0) {
                f400042F042F = 30;
                f399042F042F042F = 76;
            }
            f400042F042F = 76;
            f399042F042F042F = 66;
        }
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        output.encodeSerializableElement(serialDesc, 0, AFAAuthenticationResultRequest$Data$$serializer.INSTANCE, self.data);
    }

    /* JADX INFO: renamed from: Я042F042F042F042FЯЯ, reason: contains not printable characters */
    public static int m875042F042F042F042F() {
        return 1;
    }

    /* JADX INFO: renamed from: Я042FЯ042F042FЯЯ, reason: contains not printable characters */
    public static int m876042F042F042F() {
        return 2;
    }

    /* JADX INFO: renamed from: Я042FЯЯЯ042FЯ, reason: contains not printable characters */
    public static int m877042F042F() {
        return 0;
    }

    /* JADX INFO: renamed from: ЯЯ042F042F042FЯЯ, reason: contains not printable characters */
    public static int m878042F042F042F() {
        return 39;
    }

    @NotNull
    public final Data component1() {
        int i = f400042F042F;
        if (((f401042F042F + i) * i) % f402042F != f399042F042F042F) {
            f400042F042F = m878042F042F042F();
            f399042F042F042F = m878042F042F042F();
            int i2 = f400042F042F;
            if ((i2 * (f401042F042F + i2)) % f402042F != 0) {
                f400042F042F = 94;
                f399042F042F042F = 2;
            }
        }
        return this.data;
    }

    @NotNull
    public final AFAAuthenticationResultRequest copy(@NotNull Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        AFAAuthenticationResultRequest aFAAuthenticationResultRequest = new AFAAuthenticationResultRequest(data);
        int i = f400042F042F;
        int i2 = f401042F042F;
        int i3 = f402042F;
        if (((i + i2) * i) % i3 != f399042F042F042F) {
            f400042F042F = 61;
            f399042F042F042F = 67;
        }
        if (((i + i2) * f400042F042F) % i3 != f399042F042F042F) {
            f400042F042F = 31;
            f399042F042F042F = m878042F042F042F();
        }
        return aFAAuthenticationResultRequest;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AFAAuthenticationResultRequest)) {
            return false;
        }
        AFAAuthenticationResultRequest aFAAuthenticationResultRequest = (AFAAuthenticationResultRequest) other;
        int i = f400042F042F;
        if (((f401042F042F + i) * i) % f402042F != f399042F042F042F) {
            f400042F042F = m878042F042F042F();
            f399042F042F042F = 89;
        }
        Data data = this.data;
        Data data2 = aFAAuthenticationResultRequest.data;
        int i2 = f400042F042F;
        if (((f401042F042F + i2) * i2) % f402042F != f399042F042F042F) {
            f400042F042F = m878042F042F042F();
            f399042F042F042F = 13;
        }
        return Intrinsics.areEqual(data, data2);
    }

    @NotNull
    public final Data getData() {
        Data data = this.data;
        int i = f400042F042F;
        if (((f401042F042F + i) * i) % m876042F042F042F() != f399042F042F042F) {
            f400042F042F = 96;
            f399042F042F042F = m878042F042F042F();
        }
        return data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        int i = f400042F042F;
        if (((f401042F042F + i) * i) % f402042F != f399042F042F042F) {
            f400042F042F = m878042F042F042F();
            f399042F042F042F = 74;
        }
        return "AFAAuthenticationResultRequest(data=" + this.data + ")";
    }

    public AFAAuthenticationResultRequest(@NotNull Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }
}
