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

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000 \u00192\u00020\u0001:\u0002\u0018\u0019B5\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006\u0012\n\u0010\u0007\u001a\u00060\u0003j\u0002`\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bB\u001d\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\n\u0010\u0007\u001a\u00060\u0003j\u0002`\b¢\u0006\u0002\u0010\fJ!\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017HÇ\u0001R\u0015\u0010\u0007\u001a\u00060\u0003j\u0002`\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a\u0080å\b\u0004\u0080å\b\u0007"}, d2 = {"Lcom/inmobile/auth/webauthn/PublicKeyCredentialParameters;", MMEConstants.EMPTY, "seen1", MMEConstants.EMPTY, "type", MMEConstants.EMPTY, "Lcom/inmobile/auth/webauthn/PublicKeyCredentialType;", "alg", "Lcom/inmobile/auth/webauthn/COSEAlgorithmIdentifier;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;I)V", "getAlg", "()I", "getType", "()Ljava/lang/String;", "write$Self", MMEConstants.EMPTY, "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
@Serializable
public class PublicKeyCredentialParameters {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: г043304330433ггг, reason: contains not printable characters */
    public static int f612043304330433 = 0;

    /* JADX INFO: renamed from: г04330433гггг, reason: contains not printable characters */
    public static int f61304330433 = 1;

    /* JADX INFO: renamed from: гг0433гггг, reason: contains not printable characters */
    public static int f6140433 = 12;

    /* JADX INFO: renamed from: ггг0433ггг, reason: contains not printable characters */
    public static int f6150433 = 2;
    private final int alg;
    private final String type;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/webauthn/PublicKeyCredentialParameters$Companion;", MMEConstants.EMPTY, "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialParameters;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: г04330433гг0433г, reason: contains not printable characters */
        public static int f620043304330433 = 2;

        /* JADX INFO: renamed from: г0433ггг0433г, reason: contains not printable characters */
        public static int f62104330433 = 0;

        /* JADX INFO: renamed from: гг0433гг0433г, reason: contains not printable characters */
        public static int f62204330433 = 1;

        /* JADX INFO: renamed from: ггг0433г0433г, reason: contains not printable characters */
        public static int f62304330433 = 58;

        private Companion() {
        }

        /* JADX INFO: renamed from: ггггг0433г, reason: contains not printable characters */
        public static int m7010433() {
            return 50;
        }

        public final KSerializer<PublicKeyCredentialParameters> serializer() {
            return PublicKeyCredentialParameters$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Companion companion = new Companion(null);
        if (((m69404330433() + f61304330433) * m69404330433()) % m69504330433() != f612043304330433) {
            int iM69404330433 = m69404330433();
            f6140433 = iM69404330433;
            f612043304330433 = 92;
            if (((iM69404330433 + m6970433()) * f6140433) % m69504330433() != f612043304330433) {
                f6140433 = 41;
                f612043304330433 = 6;
            }
        }
        INSTANCE = companion;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = MMEConstants.EMPTY, imports = {}))
    public /* synthetic */ PublicKeyCredentialParameters(int i, String str, int i2, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, PublicKeyCredentialParameters$$serializer.INSTANCE.getDescriptor());
        }
        this.type = str;
        this.alg = i2;
    }

    @JvmStatic
    public static final void write$Self(PublicKeyCredentialParameters self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        output.encodeStringElement(serialDesc, 0, self.type);
        int iM6970433 = f6140433 + m6970433();
        int i = f6140433;
        int i2 = f6150433;
        if ((iM6970433 * i) % i2 != f612043304330433) {
            if ((i * (f61304330433 + i)) % i2 != 0) {
                f6140433 = 28;
                f612043304330433 = m69404330433();
            }
            f6140433 = 73;
            f612043304330433 = 13;
        }
        output.encodeIntElement(serialDesc, 1, self.alg);
    }

    /* JADX INFO: renamed from: г0433г0433ггг, reason: contains not printable characters */
    public static int m69404330433() {
        return 31;
    }

    /* JADX INFO: renamed from: г0433гг0433гг, reason: contains not printable characters */
    public static int m69504330433() {
        return 2;
    }

    /* JADX INFO: renamed from: гг04330433ггг, reason: contains not printable characters */
    public static int m69604330433() {
        return 0;
    }

    /* JADX INFO: renamed from: гггг0433гг, reason: contains not printable characters */
    public static int m6970433() {
        return 1;
    }

    public final int getAlg() {
        int i = f6140433;
        int i2 = f61304330433;
        int i3 = f6150433;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f612043304330433;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f6140433 = m69404330433();
                f612043304330433 = m69404330433();
            }
            f6140433 = 1;
            f612043304330433 = m69404330433();
        }
        return this.alg;
    }

    public final String getType() {
        int i = f6140433;
        if ((i * (f61304330433 + i)) % f6150433 != 0) {
            f6140433 = 64;
            f61304330433 = m69404330433();
        }
        int i2 = f6140433;
        if (((f61304330433 + i2) * i2) % f6150433 != m69604330433()) {
            f6140433 = 24;
            f61304330433 = m69404330433();
        }
        return this.type;
    }

    public PublicKeyCredentialParameters(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "type");
        this.type = str;
        this.alg = i;
    }
}
