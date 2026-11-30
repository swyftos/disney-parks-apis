package com.coroutines.auth.api;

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
@SerialName("afa_result_response")
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 \u001d2\u00020\u0001:\u0003\u001c\u001d\u001eB#\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J!\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bHÇ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/inmobile/auth/api/AFAResultResponse;", "Lcom/inmobile/auth/api/AFAResponse;", "seen1", "", "data", "Lcom/inmobile/auth/api/AFAResultResponse$Data;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/inmobile/auth/api/AFAResultResponse$Data;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Lcom/inmobile/auth/api/AFAResultResponse$Data;)V", "getData", "()Lcom/inmobile/auth/api/AFAResultResponse$Data;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "Data", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
public final /* data */ class AFAResultResponse implements AFAResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: ѐ045004500450ѐѐѐ, reason: contains not printable characters */
    public static int f508045004500450 = 1;

    /* JADX INFO: renamed from: ѐ0450ѐ0450ѐѐѐ, reason: contains not printable characters */
    public static int f50904500450 = 32;

    /* JADX INFO: renamed from: ѐѐ04500450ѐѐѐ, reason: contains not printable characters */
    public static int f51004500450 = 0;

    /* JADX INFO: renamed from: ѐѐѐѐ0450ѐѐ, reason: contains not printable characters */
    public static int f5110450 = 2;

    @NotNull
    private final Data data;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/api/AFAResultResponse$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/api/AFAResultResponse;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: ѐ045004500450ѐ0450ѐ, reason: contains not printable characters */
        public static int f5160450045004500450 = 1;

        /* JADX INFO: renamed from: ѐ0450ѐ0450ѐ0450ѐ, reason: contains not printable characters */
        public static int f517045004500450 = 47;

        /* JADX INFO: renamed from: ѐѐ0450ѐ04500450ѐ, reason: contains not printable characters */
        public static int f518045004500450 = 0;

        /* JADX INFO: renamed from: ѐѐѐѐ04500450ѐ, reason: contains not printable characters */
        public static int f51904500450 = 2;

        private Companion() {
        }

        /* JADX INFO: renamed from: ѐ0450ѐѐ04500450ѐ, reason: contains not printable characters */
        public static int m964045004500450() {
            return 79;
        }

        /* JADX INFO: renamed from: ѐѐ04500450ѐ0450ѐ, reason: contains not printable characters */
        public static int m965045004500450() {
            return 0;
        }

        @NotNull
        public final KSerializer<AFAResultResponse> serializer() {
            int i = f517045004500450;
            if (((f5160450045004500450 + i) * i) % f51904500450 != f518045004500450) {
                f517045004500450 = m964045004500450();
                f518045004500450 = 31;
            }
            AFAResultResponse$$serializer aFAResultResponse$$serializer = AFAResultResponse$$serializer.INSTANCE;
            int i2 = f517045004500450;
            if (((f5160450045004500450 + i2) * i2) % f51904500450 != m965045004500450()) {
                f517045004500450 = 19;
                f5160450045004500450 = m964045004500450();
            }
            return aFAResultResponse$$serializer;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0019\u001aB/\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nB\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bJ!\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018HÇ\u0001R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/inmobile/auth/api/AFAResultResponse$Data;", "", "seen1", "", "userAccountId", "", "username", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(I[BLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "([BLjava/lang/String;)V", "getUserAccountId$annotations", "()V", "getUserAccountId", "()[B", "getUsername", "()Ljava/lang/String;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Serializable
    public static final class Data {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: ѐ04500450ѐ04500450ѐ, reason: contains not printable characters */
        public static int f5200450045004500450 = 75;

        /* JADX INFO: renamed from: ѐѐ0450045004500450ѐ, reason: contains not printable characters */
        public static int f5210450045004500450 = 2;

        /* JADX INFO: renamed from: ѐѐѐ045004500450ѐ, reason: contains not printable characters */
        public static int f522045004500450 = 0;

        /* JADX INFO: renamed from: ѐѐѐѐѐѐ0450, reason: contains not printable characters */
        public static int f5230450 = 1;

        @NotNull
        private final byte[] userAccountId;

        @NotNull
        private final String username;

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/api/AFAResultResponse$Data$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/api/AFAResultResponse$Data;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {

            /* JADX INFO: renamed from: ѐ0450045004500450ѐ0450, reason: contains not printable characters */
            public static int f52804500450045004500450 = 1;

            /* JADX INFO: renamed from: ѐ04500450ѐ0450ѐ0450, reason: contains not printable characters */
            public static int f5290450045004500450 = 0;

            /* JADX INFO: renamed from: ѐ0450ѐ04500450ѐ0450, reason: contains not printable characters */
            public static int f5300450045004500450 = 2;

            /* JADX INFO: renamed from: ѐѐ0450ѐ0450ѐ0450, reason: contains not printable characters */
            public static int f531045004500450 = 93;

            private Companion() {
            }

            /* JADX INFO: renamed from: ѐѐ045004500450ѐ0450, reason: contains not printable characters */
            public static int m9740450045004500450() {
                return 38;
            }

            /* JADX INFO: renamed from: ѐѐѐ04500450ѐ0450, reason: contains not printable characters */
            public static int m975045004500450() {
                return 1;
            }

            @NotNull
            public final KSerializer<Data> serializer() {
                if (((f531045004500450 + m975045004500450()) * f531045004500450) % f5300450045004500450 != f5290450045004500450) {
                    f531045004500450 = m9740450045004500450();
                    f5290450045004500450 = m9740450045004500450();
                }
                AFAResultResponse$Data$$serializer aFAResultResponse$Data$$serializer = AFAResultResponse$Data$$serializer.INSTANCE;
                int i = f531045004500450;
                if ((i * (f52804500450045004500450 + i)) % f5300450045004500450 != 0) {
                    f531045004500450 = 19;
                    f5290450045004500450 = m9740450045004500450();
                }
                return aFAResultResponse$Data$$serializer;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
        public /* synthetic */ Data(int i, @Serializable(with = BytesAsBase64Serializer.class) byte[] bArr, String str, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, AFAResultResponse$Data$$serializer.INSTANCE.getDescriptor());
            }
            this.userAccountId = bArr;
            this.username = str;
        }

        @Serializable(with = BytesAsBase64Serializer.class)
        public static /* synthetic */ void getUserAccountId$annotations() {
        }

        @JvmStatic
        public static final void write$Self(@NotNull Data self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
            Intrinsics.checkNotNullParameter(self, "self");
            Intrinsics.checkNotNullParameter(output, "output");
            int i = f5200450045004500450;
            if ((i * (f5230450 + i)) % f5210450045004500450 != 0) {
                f5200450045004500450 = 27;
                f522045004500450 = 14;
            }
            Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
            output.encodeSerializableElement(serialDesc, 0, BytesAsBase64Serializer.INSTANCE, self.userAccountId);
            int iM96604500450045004500450 = m96604500450045004500450();
            if ((iM96604500450045004500450 * (f5230450 + iM96604500450045004500450)) % f5210450045004500450 != 0) {
                f5200450045004500450 = 65;
                f522045004500450 = m96604500450045004500450();
            }
            output.encodeStringElement(serialDesc, 1, self.username);
        }

        /* JADX INFO: renamed from: ѐ04500450045004500450ѐ, reason: contains not printable characters */
        public static int m96604500450045004500450() {
            return 29;
        }

        /* JADX INFO: renamed from: ѐ0450ѐ045004500450ѐ, reason: contains not printable characters */
        public static int m9670450045004500450() {
            return 1;
        }

        /* JADX INFO: renamed from: ѐ0450ѐѐѐѐ0450, reason: contains not printable characters */
        public static int m96804500450() {
            return 2;
        }

        @NotNull
        public final byte[] getUserAccountId() {
            if (((f5200450045004500450 + m9670450045004500450()) * f5200450045004500450) % f5210450045004500450 != f522045004500450) {
                f5200450045004500450 = m96604500450045004500450();
                f522045004500450 = m96604500450045004500450();
            }
            return this.userAccountId;
        }

        @NotNull
        public final String getUsername() {
            String str = this.username;
            int iM96604500450045004500450 = m96604500450045004500450();
            int i = f5230450;
            int i2 = iM96604500450045004500450 * (iM96604500450045004500450 + i);
            int i3 = f5210450045004500450;
            if (i2 % i3 != 0) {
                f5200450045004500450 = 22;
                f522045004500450 = 90;
            }
            int i4 = f5200450045004500450;
            if (((i + i4) * i4) % i3 != f522045004500450) {
                f5200450045004500450 = m96604500450045004500450();
                f522045004500450 = 26;
            }
            return str;
        }

        public Data(@NotNull byte[] bArr, @NotNull String str) {
            Intrinsics.checkNotNullParameter(bArr, "userAccountId");
            Intrinsics.checkNotNullParameter(str, "username");
            this.userAccountId = bArr;
            this.username = str;
        }
    }

    static {
        Companion companion = new Companion(null);
        int i = f50904500450;
        int i2 = f508045004500450;
        int i3 = f5110450;
        if (((i + i2) * i) % i3 != 0) {
            if ((i * (i2 + i)) % i3 != 0) {
                f50904500450 = m95604500450();
                f51004500450 = m95604500450();
            }
            f50904500450 = 93;
            f51004500450 = m95604500450();
        }
        INSTANCE = companion;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ AFAResultResponse(int i, Data data, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, AFAResultResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.data = data;
    }

    public static /* synthetic */ AFAResultResponse copy$default(AFAResultResponse aFAResultResponse, Data data, int i, Object obj) {
        if ((i & 1) != 0) {
            data = aFAResultResponse.data;
        }
        AFAResultResponse aFAResultResponseCopy = aFAResultResponse.copy(data);
        int i2 = f50904500450;
        if (((f508045004500450 + i2) * i2) % m95804500450() != m955045004500450()) {
            f50904500450 = m95604500450();
            f51004500450 = 73;
        }
        return aFAResultResponseCopy;
    }

    @JvmStatic
    public static final void write$Self(@NotNull AFAResultResponse self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        int i = f50904500450;
        if (((f508045004500450 + i) * i) % f5110450 != f51004500450) {
            f50904500450 = m95604500450();
            int iM95604500450 = m95604500450();
            f51004500450 = iM95604500450;
            int i2 = f50904500450;
            if (((f508045004500450 + i2) * i2) % f5110450 != iM95604500450) {
                f50904500450 = 15;
                f51004500450 = 61;
            }
        }
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        output.encodeSerializableElement(serialDesc, 0, AFAResultResponse$Data$$serializer.INSTANCE, self.data);
    }

    /* JADX INFO: renamed from: ѐ04500450ѐ0450ѐѐ, reason: contains not printable characters */
    public static int m955045004500450() {
        return 0;
    }

    /* JADX INFO: renamed from: ѐ0450ѐѐ0450ѐѐ, reason: contains not printable characters */
    public static int m95604500450() {
        return 56;
    }

    /* JADX INFO: renamed from: ѐѐ0450ѐ0450ѐѐ, reason: contains not printable characters */
    public static int m95704500450() {
        return 1;
    }

    /* JADX INFO: renamed from: ѐѐѐ04500450ѐѐ, reason: contains not printable characters */
    public static int m95804500450() {
        return 2;
    }

    @NotNull
    public final Data component1() {
        Data data = this.data;
        int i = f50904500450;
        int i2 = f508045004500450;
        int i3 = i + i2;
        if (((i2 + i) * i) % f5110450 != 0) {
            f50904500450 = m95604500450();
            f51004500450 = m95604500450();
        }
        if ((i3 * i) % f5110450 != f51004500450) {
            f50904500450 = m95604500450();
            f51004500450 = 54;
        }
        return data;
    }

    @NotNull
    public final AFAResultResponse copy(@NotNull Data data) {
        if (((f50904500450 + m95704500450()) * f50904500450) % f5110450 != f51004500450) {
            f50904500450 = 49;
            f51004500450 = 32;
        }
        Intrinsics.checkNotNullParameter(data, "data");
        AFAResultResponse aFAResultResponse = new AFAResultResponse(data);
        int i = f50904500450;
        if ((i * (f508045004500450 + i)) % f5110450 != 0) {
            f50904500450 = m95604500450();
            f51004500450 = m95604500450();
        }
        return aFAResultResponse;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AFAResultResponse)) {
            return false;
        }
        AFAResultResponse aFAResultResponse = (AFAResultResponse) other;
        int iM95704500450 = f50904500450 + m95704500450();
        int i = f50904500450;
        int i2 = f5110450;
        int i3 = (iM95704500450 * i) % i2;
        int i4 = f51004500450;
        if (i3 != i4) {
            if (((f508045004500450 + i) * i) % i2 != i4) {
                f50904500450 = 48;
                f51004500450 = m95604500450();
            }
            f50904500450 = m95604500450();
            f51004500450 = 71;
        }
        return Intrinsics.areEqual(this.data, aFAResultResponse.data);
    }

    @NotNull
    public final Data getData() {
        int i = f50904500450;
        if (((f508045004500450 + i) * i) % f5110450 != f51004500450) {
            f50904500450 = 26;
            f51004500450 = 35;
        }
        return this.data;
    }

    public int hashCode() {
        Data data = this.data;
        int i = f50904500450;
        int i2 = f508045004500450;
        int i3 = i * (i + i2);
        int i4 = f5110450;
        if (i3 % i4 != 0) {
            f50904500450 = 83;
            f51004500450 = 97;
            if (((i2 + 83) * 83) % i4 != 97) {
                f50904500450 = m95604500450();
                f51004500450 = m95604500450();
            }
        }
        return data.hashCode();
    }

    @NotNull
    public String toString() {
        Data data = this.data;
        if (((f50904500450 + m95704500450()) * f50904500450) % f5110450 != f51004500450) {
            f50904500450 = m95604500450();
            f51004500450 = m95604500450();
            int i = f50904500450;
            if (((f508045004500450 + i) * i) % m95804500450() != f51004500450) {
                f50904500450 = 75;
                f51004500450 = 41;
            }
        }
        return "AFAResultResponse(data=" + data + ")";
    }

    public AFAResultResponse(@NotNull Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }
}
