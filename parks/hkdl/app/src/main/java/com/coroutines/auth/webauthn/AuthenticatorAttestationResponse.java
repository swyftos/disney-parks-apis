package com.coroutines.auth.webauthn;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.coroutines.auth.api.BytesAsBase64Serializer;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fBE\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\b\u0012\u00060\tj\u0002`\n\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rB)\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\b\u0002\u0010\u0007\u001a\f\u0012\b\u0012\u00060\tj\u0002`\n0\b¢\u0006\u0002\u0010\u000eJ!\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dHÇ\u0001R\u001c\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u00020\u00058\u0016X\u0097\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001b\u0010\u0007\u001a\f\u0012\b\u0012\u00060\tj\u0002`\n0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006 \u0080å\b\u0004\u0080å\b\u0006\u0080å\b\u0007"}, d2 = {"Lcom/inmobile/auth/webauthn/AuthenticatorAttestationResponse;", "Lcom/inmobile/auth/webauthn/AuthenticatorResponse;", "seen1", MMEConstants.EMPTY, "clientDataJSON", MMEConstants.EMPTY, "attestationObject", "transports", MMEConstants.EMPTY, MMEConstants.EMPTY, "Lcom/inmobile/auth/webauthn/AuthenticatorTransport;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(I[B[BLjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "([B[BLjava/util/List;)V", "getAttestationObject$annotations", "()V", "getAttestationObject", "()[B", "getClientDataJSON$annotations", "getClientDataJSON", "getTransports", "()Ljava/util/List;", "write$Self", MMEConstants.EMPTY, "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
@Serializable
public class AuthenticatorAttestationResponse implements AuthenticatorResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: Ќ040C040C040CЌ040CЌ, reason: contains not printable characters */
    public static int f527040C040C040C040C = 1;

    /* JADX INFO: renamed from: Ќ040CЌЌ040C040CЌ, reason: contains not printable characters */
    public static int f528040C040C040C = 3;

    /* JADX INFO: renamed from: ЌЌ040CЌ040C040CЌ, reason: contains not printable characters */
    public static int f529040C040C040C = 0;

    /* JADX INFO: renamed from: ЌЌЌЌ040C040CЌ, reason: contains not printable characters */
    public static int f530040C040C = 2;
    private final byte[] attestationObject;
    private final byte[] clientDataJSON;
    private final List<String> transports;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/webauthn/AuthenticatorAttestationResponse$Companion;", MMEConstants.EMPTY, "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/webauthn/AuthenticatorAttestationResponse;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: Ќ040C040C040CЌЌ040C, reason: contains not printable characters */
        public static int f535040C040C040C040C = 2;

        /* JADX INFO: renamed from: Ќ040CЌ040CЌЌ040C, reason: contains not printable characters */
        public static int f536040C040C040C = 22;

        /* JADX INFO: renamed from: ЌЌ040C040CЌЌ040C, reason: contains not printable characters */
        public static int f537040C040C040C = 1;

        private Companion() {
        }

        /* JADX INFO: renamed from: ЌЌЌЌ040CЌ040C, reason: contains not printable characters */
        public static int m610040C040C() {
            return 23;
        }

        public final KSerializer<AuthenticatorAttestationResponse> serializer() {
            AuthenticatorAttestationResponse$$serializer authenticatorAttestationResponse$$serializer = AuthenticatorAttestationResponse$$serializer.INSTANCE;
            int i = f536040C040C040C;
            if ((i * (f537040C040C040C + i)) % f535040C040C040C040C != 0) {
                f536040C040C040C = m610040C040C();
                f537040C040C040C = m610040C040C();
            }
            return authenticatorAttestationResponse$$serializer;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = MMEConstants.EMPTY, imports = {}))
    public /* synthetic */ AuthenticatorAttestationResponse(int i, @Serializable(with = BytesAsBase64Serializer.class) byte[] bArr, @Serializable(with = BytesAsBase64Serializer.class) byte[] bArr2, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, AuthenticatorAttestationResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.clientDataJSON = bArr;
        this.attestationObject = bArr2;
        if ((i & 4) == 0) {
            this.transports = CollectionsKt.emptyList();
        } else {
            this.transports = list;
        }
    }

    @Serializable(with = BytesAsBase64Serializer.class)
    public static /* synthetic */ void getAttestationObject$annotations() {
    }

    @Serializable(with = BytesAsBase64Serializer.class)
    public static /* synthetic */ void getClientDataJSON$annotations() {
    }

    @JvmStatic
    public static final void write$Self(AuthenticatorAttestationResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        BytesAsBase64Serializer bytesAsBase64Serializer = BytesAsBase64Serializer.INSTANCE;
        output.encodeSerializableElement(serialDesc, 0, bytesAsBase64Serializer, self.getClientDataJSON());
        output.encodeSerializableElement(serialDesc, 1, bytesAsBase64Serializer, self.attestationObject);
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && Intrinsics.areEqual(self.transports, CollectionsKt.emptyList())) {
            return;
        }
        ArrayListSerializer arrayListSerializer = new ArrayListSerializer(StringSerializer.INSTANCE);
        int i = f528040C040C040C;
        int i2 = f527040C040C040C040C;
        int i3 = f530040C040C;
        if (((i + i2) * i) % i3 != f529040C040C040C) {
            if ((i * (i2 + i)) % i3 != 0) {
                f528040C040C040C = 51;
                f529040C040C040C = m603040C040C040C();
            }
            f528040C040C040C = m603040C040C040C();
            f529040C040C040C = m603040C040C040C();
        }
        output.encodeSerializableElement(serialDesc, 2, arrayListSerializer, self.transports);
    }

    /* JADX INFO: renamed from: Ќ040C040CЌ040C040CЌ, reason: contains not printable characters */
    public static int m602040C040C040C040C() {
        return 1;
    }

    /* JADX INFO: renamed from: ЌЌ040C040CЌ040CЌ, reason: contains not printable characters */
    public static int m603040C040C040C() {
        return 15;
    }

    /* JADX INFO: renamed from: ЌЌЌ040C040C040CЌ, reason: contains not printable characters */
    public static int m604040C040C040C() {
        return 2;
    }

    public final byte[] getAttestationObject() {
        byte[] bArr = this.attestationObject;
        int i = f528040C040C040C;
        int i2 = f527040C040C040C040C;
        int i3 = f530040C040C;
        if (((i + i2) * i) % i3 != 0) {
            if (((i2 + i) * i) % i3 != f529040C040C040C) {
                f528040C040C040C = 91;
                f529040C040C040C = m603040C040C040C();
            }
            f528040C040C040C = 47;
            f527040C040C040C040C = 15;
        }
        return bArr;
    }

    @Override // com.coroutines.auth.webauthn.AuthenticatorResponse
    public byte[] getClientDataJSON() {
        int i = f528040C040C040C;
        if ((i * (f527040C040C040C040C + i)) % f530040C040C != 0) {
            f528040C040C040C = 32;
            f527040C040C040C040C = m603040C040C040C();
        }
        return this.clientDataJSON;
    }

    public final List<String> getTransports() {
        int i = f528040C040C040C;
        if (((f527040C040C040C040C + i) * i) % m604040C040C040C() != 0) {
            f528040C040C040C = m603040C040C040C();
            f529040C040C040C = 14;
        }
        if (((i + m602040C040C040C040C()) * f528040C040C040C) % f530040C040C != f529040C040C040C) {
            f528040C040C040C = m603040C040C040C();
            f529040C040C040C = 49;
        }
        return this.transports;
    }

    public AuthenticatorAttestationResponse(byte[] bArr, byte[] bArr2, List<String> list) {
        Intrinsics.checkNotNullParameter(bArr, "clientDataJSON");
        Intrinsics.checkNotNullParameter(bArr2, "attestationObject");
        Intrinsics.checkNotNullParameter(list, "transports");
        this.clientDataJSON = bArr;
        this.attestationObject = bArr2;
        this.transports = list;
    }

    public /* synthetic */ AuthenticatorAttestationResponse(byte[] bArr, byte[] bArr2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, bArr2, (i & 4) != 0 ? CollectionsKt.emptyList() : list);
    }
}
