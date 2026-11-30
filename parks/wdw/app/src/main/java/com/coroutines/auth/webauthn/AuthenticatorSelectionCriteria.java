package com.coroutines.auth.webauthn;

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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fBQ\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006\u0012\u000e\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u000e\u0010\u000b\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fBC\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\f¢\u0006\u0002\u0010\u0010J!\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dHÇ\u0001R\u0019\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0019\u0010\u000b\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012¨\u0006 \u0080å\b\u0004\u0080å\b\u0007\u0080å\b\t\u0080å\b\u000b"}, d2 = {"Lcom/inmobile/auth/webauthn/AuthenticatorSelectionCriteria;", "", "seen1", "", "authenticatorAttachment", "", "Lcom/inmobile/auth/webauthn/AuthenticatorAttachment;", "residentKey", "Lcom/inmobile/auth/webauthn/ResidentKeyRequirement;", "requireResidentKey", "", "userVerification", "Lcom/inmobile/auth/webauthn/UserVerificationRequirement;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getAuthenticatorAttachment", "()Ljava/lang/String;", "getRequireResidentKey", "()Z", "getResidentKey", "getUserVerification", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
public class AuthenticatorSelectionCriteria {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: Ќ040C040C040C040CЌ040C, reason: contains not printable characters */
    public static int f582040C040C040C040C040C = 0;

    /* JADX INFO: renamed from: Ќ040CЌЌЌ040C040C, reason: contains not printable characters */
    public static int f583040C040C040C = 2;

    /* JADX INFO: renamed from: ЌЌ040C040C040CЌ040C, reason: contains not printable characters */
    public static int f584040C040C040C040C = 26;

    /* JADX INFO: renamed from: ЌЌЌЌЌ040C040C, reason: contains not printable characters */
    public static int f585040C040C = 1;

    @Nullable
    private final String authenticatorAttachment;
    private final boolean requireResidentKey;

    @Nullable
    private final String residentKey;

    @Nullable
    private final String userVerification;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/webauthn/AuthenticatorSelectionCriteria$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/webauthn/AuthenticatorSelectionCriteria;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: Ќ040CЌ040C040C040C040C, reason: contains not printable characters */
        public static int f590040C040C040C040C040C = 8;

        /* JADX INFO: renamed from: ЌЌ040C040C040C040C040C, reason: contains not printable characters */
        public static int f591040C040C040C040C040C = 1;

        /* JADX INFO: renamed from: в0432ввввв, reason: contains not printable characters */
        public static int f5920432 = 2;

        private Companion() {
        }

        /* JADX INFO: renamed from: вв0432вввв, reason: contains not printable characters */
        public static int m10590432() {
            return 31;
        }

        @NotNull
        public final KSerializer<AuthenticatorSelectionCriteria> serializer() {
            AuthenticatorSelectionCriteria$$serializer authenticatorSelectionCriteria$$serializer = AuthenticatorSelectionCriteria$$serializer.INSTANCE;
            int i = f590040C040C040C040C040C;
            if ((i * (f591040C040C040C040C040C + i)) % f5920432 != 0) {
                f590040C040C040C040C040C = m10590432();
                f591040C040C040C040C040C = 14;
            }
            return authenticatorSelectionCriteria$$serializer;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = f584040C040C040C040C;
        if (((f585040C040C + i) * i) % f583040C040C040C != m1053040C040C040C()) {
            f584040C040C040C040C = 19;
            f582040C040C040C040C040C = m1052040C040C040C();
        }
        if ((i * (f585040C040C + i)) % f583040C040C040C != 0) {
            f584040C040C040C040C = m1052040C040C040C();
            f582040C040C040C040C040C = m1052040C040C040C();
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ AuthenticatorSelectionCriteria(int i, String str, String str2, boolean z, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, AuthenticatorSelectionCriteria$$serializer.INSTANCE.getDescriptor());
        }
        this.authenticatorAttachment = str;
        if ((i & 2) == 0) {
            this.residentKey = null;
        } else {
            this.residentKey = str2;
        }
        if ((i & 4) == 0) {
            String str4 = this.residentKey;
            this.requireResidentKey = str4 != null && str4.equals("required");
        } else {
            this.requireResidentKey = z;
        }
        if ((i & 8) == 0) {
            this.userVerification = "preferred";
        } else {
            this.userVerification = str3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    @JvmStatic
    public static final void write$Self(@NotNull AuthenticatorSelectionCriteria self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        boolean z = false;
        output.encodeNullableSerializableElement(serialDesc, 0, stringSerializer, self.authenticatorAttachment);
        if (output.shouldEncodeElementDefault(serialDesc, 1)) {
            output.encodeNullableSerializableElement(serialDesc, 1, stringSerializer, self.residentKey);
        } else if (self.residentKey != null) {
            int i = f584040C040C040C040C;
            if (((f585040C040C + i) * i) % f583040C040C040C != f582040C040C040C040C040C) {
                f584040C040C040C040C = m1052040C040C040C();
                f582040C040C040C040C040C = 55;
            }
            output.encodeNullableSerializableElement(serialDesc, 1, stringSerializer, self.residentKey);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2)) {
            output.encodeBooleanElement(serialDesc, 2, self.requireResidentKey);
        } else {
            boolean z2 = self.requireResidentKey;
            String str = self.residentKey;
            if (str != null && str.equals("required")) {
                z = true;
            }
            if (z2 != z) {
                output.encodeBooleanElement(serialDesc, 2, self.requireResidentKey);
            }
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && Intrinsics.areEqual(self.userVerification, "preferred")) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, stringSerializer, self.userVerification);
    }

    /* JADX INFO: renamed from: Ќ040C040CЌЌ040C040C, reason: contains not printable characters */
    public static int m1051040C040C040C040C() {
        return 1;
    }

    /* JADX INFO: renamed from: ЌЌ040CЌЌ040C040C, reason: contains not printable characters */
    public static int m1052040C040C040C() {
        return 36;
    }

    /* JADX INFO: renamed from: ЌЌЌ040CЌ040C040C, reason: contains not printable characters */
    public static int m1053040C040C040C() {
        return 0;
    }

    @Nullable
    public final String getAuthenticatorAttachment() {
        String str = this.authenticatorAttachment;
        int i = f584040C040C040C040C;
        if (((f585040C040C + i) * i) % f583040C040C040C != f582040C040C040C040C040C) {
            if ((i * (m1051040C040C040C040C() + i)) % f583040C040C040C != 0) {
                f584040C040C040C040C = m1052040C040C040C();
                f582040C040C040C040C040C = 92;
            }
            f584040C040C040C040C = m1052040C040C040C();
            f582040C040C040C040C040C = 49;
        }
        return str;
    }

    public final boolean getRequireResidentKey() {
        int iM1052040C040C040C = m1052040C040C040C();
        if ((iM1052040C040C040C * (f585040C040C + iM1052040C040C040C)) % f583040C040C040C != 0) {
            f584040C040C040C040C = m1052040C040C040C();
            f582040C040C040C040C040C = m1052040C040C040C();
            int i = f584040C040C040C040C;
            if ((i * (f585040C040C + i)) % f583040C040C040C != 0) {
                f584040C040C040C040C = m1052040C040C040C();
                f582040C040C040C040C040C = 97;
            }
        }
        return this.requireResidentKey;
    }

    @Nullable
    public final String getResidentKey() {
        return this.residentKey;
    }

    @Nullable
    public final String getUserVerification() {
        String str = this.userVerification;
        int i = f584040C040C040C040C;
        if ((i * (f585040C040C + i)) % f583040C040C040C != 0) {
            f584040C040C040C040C = m1052040C040C040C();
            f582040C040C040C040C040C = m1052040C040C040C();
        }
        int i2 = f584040C040C040C040C;
        if ((i2 * (f585040C040C + i2)) % f583040C040C040C != 0) {
            f584040C040C040C040C = 74;
            f582040C040C040C040C040C = 86;
        }
        return str;
    }

    public AuthenticatorSelectionCriteria(@Nullable String str, @Nullable String str2, boolean z, @Nullable String str3) {
        this.authenticatorAttachment = str;
        this.residentKey = str2;
        this.requireResidentKey = z;
        this.userVerification = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AuthenticatorSelectionCriteria(String str, String str2, boolean z, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        str2 = (i & 2) != 0 ? null : str2;
        if ((i & 4) != 0) {
            z = false;
            if (str2 != null && str2.equals("required")) {
                z = true;
            }
        }
        this(str, str2, z, (i & 8) != 0 ? "preferred" : str3);
    }
}
