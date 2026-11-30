package com.coroutines.auth.webauthn;

import com.coroutines.auth.api.BytesAsBase64Serializer;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001b\u001cB9\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bB\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\fJ!\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aHÇ\u0001R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000e¨\u0006\u001d\u0080å\b\u0004\u0080å\b\u0006\u0080å\b\b"}, d2 = {"Lcom/inmobile/auth/webauthn/PublicKeyCredentialUserEntity;", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialEntity;", "seen1", "", "name", "", DistributedTracing.NR_ID_ATTRIBUTE, "", "displayName", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;[BLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;[BLjava/lang/String;)V", "getDisplayName", "()Ljava/lang/String;", "getId$annotations", "()V", "getId", "()[B", "getName", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
public class PublicKeyCredentialUserEntity implements PublicKeyCredentialEntity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: Љ04090409ЉЉЉЉ, reason: contains not printable characters */
    public static int f65704090409 = 0;

    /* JADX INFO: renamed from: Љ0409ЉЉЉЉЉ, reason: contains not printable characters */
    public static int f6580409 = 2;

    /* JADX INFO: renamed from: г0433г0433043304330433, reason: contains not printable characters */
    public static int f65904330433043304330433 = 46;

    /* JADX INFO: renamed from: гг04330433043304330433, reason: contains not printable characters */
    public static int f66004330433043304330433 = 1;

    @NotNull
    private final String displayName;

    @NotNull
    private final byte[] id;

    @NotNull
    private final String name;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/webauthn/PublicKeyCredentialUserEntity$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialUserEntity;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: Љ0409040904090409ЉЉ, reason: contains not printable characters */
        public static int f6650409040904090409 = 1;

        /* JADX INFO: renamed from: Љ0409ЉЉЉ0409Љ, reason: contains not printable characters */
        public static int f66604090409 = 0;

        /* JADX INFO: renamed from: ЉЉ040904090409ЉЉ, reason: contains not printable characters */
        public static int f667040904090409 = 37;

        /* JADX INFO: renamed from: ЉЉЉЉЉ0409Љ, reason: contains not printable characters */
        public static int f6680409 = 2;

        private Companion() {
        }

        /* JADX INFO: renamed from: ЉЉ0409ЉЉ0409Љ, reason: contains not printable characters */
        public static int m106504090409() {
            return 1;
        }

        @NotNull
        public final KSerializer<PublicKeyCredentialUserEntity> serializer() {
            int iM106504090409 = (f667040904090409 + m106504090409()) * f667040904090409;
            int i = f6680409;
            if (iM106504090409 % i != f66604090409) {
                f667040904090409 = 90;
                f66604090409 = 88;
            }
            int i2 = f667040904090409;
            if ((i2 * (f6650409040904090409 + i2)) % i != 0) {
                f667040904090409 = 13;
                f6650409040904090409 = 95;
            }
            return PublicKeyCredentialUserEntity$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = f65904330433043304330433;
        int i2 = f66004330433043304330433;
        int i3 = f6580409;
        if (((i + i2) * i) % i3 != f65704090409) {
            if (((i2 + i) * i) % i3 != m105804090409()) {
                f65904330433043304330433 = m10590409();
                f65704090409 = m10590409();
            }
            f65904330433043304330433 = m10590409();
            f65704090409 = m10590409();
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ PublicKeyCredentialUserEntity(int i, String str, @Serializable(with = BytesAsBase64Serializer.class) byte[] bArr, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, PublicKeyCredentialUserEntity$$serializer.INSTANCE.getDescriptor());
        }
        this.name = str;
        this.id = bArr;
        this.displayName = str2;
    }

    @Serializable(with = BytesAsBase64Serializer.class)
    public static /* synthetic */ void getId$annotations() {
    }

    @JvmStatic
    public static final void write$Self(@NotNull PublicKeyCredentialUserEntity self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        int iM10590409 = m10590409();
        if ((iM10590409 * (f66004330433043304330433 + iM10590409)) % m10600409() != 0) {
            f65904330433043304330433 = 14;
            f65704090409 = m10590409();
        }
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        output.encodeStringElement(serialDesc, 0, self.getName());
        BytesAsBase64Serializer bytesAsBase64Serializer = BytesAsBase64Serializer.INSTANCE;
        int i = f65904330433043304330433;
        if ((i * (m105704090409() + i)) % f6580409 != 0) {
            f65904330433043304330433 = 73;
            f65704090409 = m10590409();
        }
        output.encodeSerializableElement(serialDesc, 1, bytesAsBase64Serializer, self.id);
        output.encodeStringElement(serialDesc, 2, self.displayName);
    }

    /* JADX INFO: renamed from: Љ0409Љ0409ЉЉЉ, reason: contains not printable characters */
    public static int m105704090409() {
        return 1;
    }

    /* JADX INFO: renamed from: ЉЉ04090409ЉЉЉ, reason: contains not printable characters */
    public static int m105804090409() {
        return 0;
    }

    /* JADX INFO: renamed from: ЉЉ0409ЉЉЉЉ, reason: contains not printable characters */
    public static int m10590409() {
        return 78;
    }

    /* JADX INFO: renamed from: ЉЉЉ0409ЉЉЉ, reason: contains not printable characters */
    public static int m10600409() {
        return 2;
    }

    @NotNull
    public final String getDisplayName() {
        int i = f65904330433043304330433;
        if (((f66004330433043304330433 + i) * i) % f6580409 != f65704090409) {
            f65904330433043304330433 = m10590409();
            f65704090409 = m10590409();
            int i2 = f65904330433043304330433;
            if ((i2 * (f66004330433043304330433 + i2)) % m10600409() != 0) {
                f65904330433043304330433 = 91;
                f65704090409 = 19;
            }
        }
        return this.displayName;
    }

    @NotNull
    public final byte[] getId() {
        byte[] bArr = this.id;
        int i = f65904330433043304330433;
        if (((f66004330433043304330433 + i) * i) % f6580409 != f65704090409) {
            int iM10590409 = m10590409();
            f65904330433043304330433 = iM10590409;
            f65704090409 = 69;
            if (((f66004330433043304330433 + iM10590409) * iM10590409) % f6580409 != 69) {
                f65904330433043304330433 = 70;
                f65704090409 = 88;
            }
        }
        return bArr;
    }

    @Override // com.coroutines.auth.webauthn.PublicKeyCredentialEntity
    @NotNull
    public String getName() {
        int i = f65904330433043304330433;
        int i2 = f66004330433043304330433;
        int i3 = f6580409;
        if (((i + i2) * i) % i3 != 0) {
            if ((i * (i2 + i)) % i3 != 0) {
                f65904330433043304330433 = m10590409();
                f66004330433043304330433 = m10590409();
            }
            f65904330433043304330433 = m10590409();
            f66004330433043304330433 = 70;
        }
        return this.name;
    }

    public PublicKeyCredentialUserEntity(@NotNull String str, @NotNull byte[] bArr, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(bArr, DistributedTracing.NR_ID_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(str2, "displayName");
        this.name = str;
        this.id = bArr;
        this.displayName = str2;
    }
}
