package com.coroutines.auth.webauthn;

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
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B-\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\nJ!\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014HÇ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017\u0080å\b\u0004\u0080å\b\u0006"}, d2 = {"Lcom/inmobile/auth/webauthn/PublicKeyCredentialRpEntity;", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialEntity;", "seen1", MMEConstants.EMPTY, "name", MMEConstants.EMPTY, "id", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "write$Self", MMEConstants.EMPTY, "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
@Serializable
public class PublicKeyCredentialRpEntity implements PublicKeyCredentialEntity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: г0433043304330433г0433, reason: contains not printable characters */
    public static int f63504330433043304330433 = 62;

    /* JADX INFO: renamed from: г04330433г0433г0433, reason: contains not printable characters */
    public static int f6360433043304330433 = 0;

    /* JADX INFO: renamed from: гг043304330433г0433, reason: contains not printable characters */
    public static int f6370433043304330433 = 1;

    /* JADX INFO: renamed from: ггггг04330433, reason: contains not printable characters */
    public static int f63804330433 = 2;
    private final String id;
    private final String name;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/webauthn/PublicKeyCredentialRpEntity$Companion;", MMEConstants.EMPTY, "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialRpEntity;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: г04330433г043304330433, reason: contains not printable characters */
        public static int f64304330433043304330433 = 2;

        /* JADX INFO: renamed from: г0433гг043304330433, reason: contains not printable characters */
        public static int f6440433043304330433 = 0;

        /* JADX INFO: renamed from: гг0433г043304330433, reason: contains not printable characters */
        public static int f6450433043304330433 = 1;

        /* JADX INFO: renamed from: гггг043304330433, reason: contains not printable characters */
        public static int f646043304330433 = 73;

        private Companion() {
        }

        /* JADX INFO: renamed from: ггг0433043304330433, reason: contains not printable characters */
        public static int m7200433043304330433() {
            return 6;
        }

        public final KSerializer<PublicKeyCredentialRpEntity> serializer() {
            return PublicKeyCredentialRpEntity$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = f63504330433043304330433;
        int iM715043304330433 = i * (m715043304330433() + i);
        int i2 = f63804330433;
        if (iM715043304330433 % i2 != 0) {
            int i3 = f63504330433043304330433;
            if (((f6370433043304330433 + i3) * i3) % i2 != f6360433043304330433) {
                f63504330433043304330433 = m714043304330433();
                f6360433043304330433 = 8;
            }
            f63504330433043304330433 = 27;
            f6360433043304330433 = 92;
        }
        INSTANCE = new Companion(null);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = MMEConstants.EMPTY, imports = {}))
    public /* synthetic */ PublicKeyCredentialRpEntity(int i, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, PublicKeyCredentialRpEntity$$serializer.INSTANCE.getDescriptor());
        }
        this.name = str;
        this.id = str2;
    }

    @JvmStatic
    public static final void write$Self(PublicKeyCredentialRpEntity self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        output.encodeStringElement(serialDesc, 0, self.getName());
        int i = f63504330433043304330433;
        if (((f6370433043304330433 + i) * i) % f63804330433 != f6360433043304330433) {
            f63504330433043304330433 = m714043304330433();
            f6360433043304330433 = m714043304330433();
        }
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        int i2 = f63504330433043304330433;
        if ((i2 * (f6370433043304330433 + i2)) % f63804330433 != 0) {
            f63504330433043304330433 = 34;
            f6360433043304330433 = m714043304330433();
        }
        output.encodeNullableSerializableElement(serialDesc, 1, stringSerializer, self.id);
    }

    /* JADX INFO: renamed from: г0433г04330433г0433, reason: contains not printable characters */
    public static int m7130433043304330433() {
        return 2;
    }

    /* JADX INFO: renamed from: гг0433г0433г0433, reason: contains not printable characters */
    public static int m714043304330433() {
        return 75;
    }

    /* JADX INFO: renamed from: ггг04330433г0433, reason: contains not printable characters */
    public static int m715043304330433() {
        return 1;
    }

    public final String getId() {
        int i = f63504330433043304330433;
        int i2 = f6370433043304330433;
        if (((i + i2) * i) % f63804330433 != f6360433043304330433) {
            if ((i * (i2 + i)) % m7130433043304330433() != 0) {
                f63504330433043304330433 = m714043304330433();
                f6360433043304330433 = 31;
            }
            f63504330433043304330433 = m714043304330433();
            f6360433043304330433 = 56;
        }
        return this.id;
    }

    @Override // com.coroutines.auth.webauthn.PublicKeyCredentialEntity
    public String getName() {
        if (((m714043304330433() + f6370433043304330433) * m714043304330433()) % m7130433043304330433() != f6360433043304330433) {
            f6360433043304330433 = m714043304330433();
        }
        return this.name;
    }

    public PublicKeyCredentialRpEntity(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.name = str;
        this.id = str2;
    }
}
