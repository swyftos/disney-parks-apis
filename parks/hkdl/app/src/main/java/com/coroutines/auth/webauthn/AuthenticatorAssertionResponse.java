package com.coroutines.auth.webauthn;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.coroutines.auth.api.BytesAsBase64Serializer;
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

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fBI\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bB'\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\fJ!\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dHÇ\u0001R\u001c\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00058\u0016X\u0097\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u001e\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010¨\u0006 \u0080å\b\u0004\u0080å\b\u0006\u0080å\b\u0007\u0080å\b\b"}, d2 = {"Lcom/inmobile/auth/webauthn/AuthenticatorAssertionResponse;", "Lcom/inmobile/auth/webauthn/AuthenticatorResponse;", "seen1", MMEConstants.EMPTY, "clientDataJSON", MMEConstants.EMPTY, "authenticatorData", "signature", "userHandle", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(I[B[B[B[BLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "([B[B[B[B)V", "getAuthenticatorData$annotations", "()V", "getAuthenticatorData", "()[B", "getClientDataJSON$annotations", "getClientDataJSON", "getSignature$annotations", "getSignature", "getUserHandle$annotations", "getUserHandle", "write$Self", MMEConstants.EMPTY, "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
@Serializable
public class AuthenticatorAssertionResponse implements AuthenticatorResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: Ќ040C040CЌЌЌЌ, reason: contains not printable characters */
    public static int f515040C040C = 2;

    /* JADX INFO: renamed from: Ќ040CЌЌЌЌЌ, reason: contains not printable characters */
    public static int f516040C = 0;

    /* JADX INFO: renamed from: ЌЌ040CЌЌЌЌ, reason: contains not printable characters */
    public static int f517040C = 1;

    /* JADX INFO: renamed from: ѻѻ047B047B047B047B047B, reason: contains not printable characters */
    public static int f518047B047B047B047B047B = 98;
    private final byte[] authenticatorData;
    private final byte[] clientDataJSON;
    private final byte[] signature;
    private final byte[] userHandle;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/webauthn/AuthenticatorAssertionResponse$Companion;", MMEConstants.EMPTY, "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/webauthn/AuthenticatorAssertionResponse;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: Ќ040CЌ040CЌ040CЌ, reason: contains not printable characters */
        public static int f523040C040C040C = 2;

        /* JADX INFO: renamed from: Ќ040CЌЌЌ040CЌ, reason: contains not printable characters */
        public static int f524040C040C = 0;

        /* JADX INFO: renamed from: ЌЌ040CЌЌ040CЌ, reason: contains not printable characters */
        public static int f525040C040C = 1;

        /* JADX INFO: renamed from: ЌЌЌЌЌ040CЌ, reason: contains not printable characters */
        public static int f526040C = 56;

        private Companion() {
        }

        /* JADX INFO: renamed from: Ќ040C040CЌЌ040CЌ, reason: contains not printable characters */
        public static int m600040C040C040C() {
            return 2;
        }

        /* JADX INFO: renamed from: ЌЌЌ040CЌ040CЌ, reason: contains not printable characters */
        public static int m601040C040C() {
            return 33;
        }

        public final KSerializer<AuthenticatorAssertionResponse> serializer() {
            return AuthenticatorAssertionResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Companion companion = new Companion(null);
        if (((f518047B047B047B047B047B + m591040C040C040C()) * f518047B047B047B047B047B) % f515040C040C != m593040C040C()) {
            f518047B047B047B047B047B = 90;
            f516040C = 56;
            if ((90 * (f517040C + 90)) % f515040C040C != 0) {
                f518047B047B047B047B047B = m594040C();
                f516040C = 97;
            }
        }
        INSTANCE = companion;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = MMEConstants.EMPTY, imports = {}))
    public /* synthetic */ AuthenticatorAssertionResponse(int i, @Serializable(with = BytesAsBase64Serializer.class) byte[] bArr, @Serializable(with = BytesAsBase64Serializer.class) byte[] bArr2, @Serializable(with = BytesAsBase64Serializer.class) byte[] bArr3, @Serializable(with = BytesAsBase64Serializer.class) byte[] bArr4, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, AuthenticatorAssertionResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.clientDataJSON = bArr;
        this.authenticatorData = bArr2;
        this.signature = bArr3;
        this.userHandle = bArr4;
    }

    @Serializable(with = BytesAsBase64Serializer.class)
    public static /* synthetic */ void getAuthenticatorData$annotations() {
        int i = f518047B047B047B047B047B;
        if ((i * (f517040C + i)) % f515040C040C != 0) {
            f518047B047B047B047B047B = m594040C();
            f516040C = m594040C();
        }
    }

    @Serializable(with = BytesAsBase64Serializer.class)
    public static /* synthetic */ void getClientDataJSON$annotations() {
        int i = f518047B047B047B047B047B;
        if (((f517040C + i) * i) % f515040C040C != f516040C) {
            f518047B047B047B047B047B = 55;
            f516040C = m594040C();
        }
    }

    @Serializable(with = BytesAsBase64Serializer.class)
    public static /* synthetic */ void getSignature$annotations() {
    }

    @Serializable(with = BytesAsBase64Serializer.class)
    public static /* synthetic */ void getUserHandle$annotations() {
        int i = f518047B047B047B047B047B;
        if (((f517040C + i) * i) % f515040C040C != f516040C) {
            f518047B047B047B047B047B = 47;
            f516040C = 62;
        }
    }

    @JvmStatic
    public static final void write$Self(AuthenticatorAssertionResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        BytesAsBase64Serializer bytesAsBase64Serializer = BytesAsBase64Serializer.INSTANCE;
        output.encodeSerializableElement(serialDesc, 0, bytesAsBase64Serializer, self.getClientDataJSON());
        int i = f518047B047B047B047B047B;
        if (((f517040C + i) * i) % f515040C040C != f516040C) {
            f518047B047B047B047B047B = 12;
            int iM594040C = m594040C();
            f516040C = iM594040C;
            int i2 = f518047B047B047B047B047B;
            if (((f517040C + i2) * i2) % f515040C040C != iM594040C) {
                f518047B047B047B047B047B = m594040C();
                f516040C = m594040C();
            }
        }
        output.encodeSerializableElement(serialDesc, 1, bytesAsBase64Serializer, self.authenticatorData);
        output.encodeSerializableElement(serialDesc, 2, bytesAsBase64Serializer, self.signature);
        output.encodeNullableSerializableElement(serialDesc, 3, bytesAsBase64Serializer, self.userHandle);
    }

    /* JADX INFO: renamed from: Ќ040C040C040CЌЌЌ, reason: contains not printable characters */
    public static int m591040C040C040C() {
        return 1;
    }

    /* JADX INFO: renamed from: Ќ040CЌ040CЌЌЌ, reason: contains not printable characters */
    public static int m592040C040C() {
        return 2;
    }

    /* JADX INFO: renamed from: ЌЌ040C040CЌЌЌ, reason: contains not printable characters */
    public static int m593040C040C() {
        return 0;
    }

    /* JADX INFO: renamed from: ЌЌЌ040CЌЌЌ, reason: contains not printable characters */
    public static int m594040C() {
        return 93;
    }

    public final byte[] getAuthenticatorData() {
        byte[] bArr = this.authenticatorData;
        int i = f518047B047B047B047B047B;
        if (((f517040C + i) * i) % m592040C040C() != f516040C) {
            int i2 = f518047B047B047B047B047B;
            if ((i2 * (f517040C + i2)) % f515040C040C != 0) {
                f518047B047B047B047B047B = m594040C();
                f516040C = m594040C();
            }
            f518047B047B047B047B047B = m594040C();
            f516040C = 9;
        }
        return bArr;
    }

    @Override // com.coroutines.auth.webauthn.AuthenticatorResponse
    public byte[] getClientDataJSON() {
        int i = f518047B047B047B047B047B;
        int i2 = f517040C;
        int i3 = f515040C040C;
        if (((i + i2) * i) % i3 != f516040C) {
            if ((i * (i2 + i)) % i3 != 0) {
                f518047B047B047B047B047B = 18;
                f516040C = m594040C();
            }
            f518047B047B047B047B047B = m594040C();
            f516040C = 96;
        }
        return this.clientDataJSON;
    }

    public final byte[] getSignature() {
        int i = f518047B047B047B047B047B;
        if ((i * (f517040C + i)) % f515040C040C != 0) {
            f518047B047B047B047B047B = m594040C();
            f516040C = 94;
        }
        return this.signature;
    }

    public final byte[] getUserHandle() {
        return this.userHandle;
    }

    public AuthenticatorAssertionResponse(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        Intrinsics.checkNotNullParameter(bArr, "clientDataJSON");
        Intrinsics.checkNotNullParameter(bArr2, "authenticatorData");
        Intrinsics.checkNotNullParameter(bArr3, "signature");
        this.clientDataJSON = bArr;
        this.authenticatorData = bArr2;
        this.signature = bArr3;
        this.userHandle = bArr4;
    }
}
