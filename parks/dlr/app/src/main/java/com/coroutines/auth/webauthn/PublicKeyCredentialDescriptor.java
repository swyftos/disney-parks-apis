package com.coroutines.auth.webauthn;

import com.coroutines.auth.api.BytesAsBase64Serializer;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import java.util.List;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000  2\u00020\u0001:\u0002\u001f BI\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0012\u0010\t\u001a\u000e\u0012\b\u0012\u00060\u0005j\u0002`\u000b\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eB/\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\b\u0012\u00060\u0005j\u0002`\u000b\u0018\u00010\n¢\u0006\u0002\u0010\u000fJ!\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eHÇ\u0001R\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\t\u001a\u000e\u0012\b\u0012\u00060\u0005j\u0002`\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006!\u0080å\b\u0004\u0080å\b\u0007\u0080å\b\t"}, d2 = {"Lcom/inmobile/auth/webauthn/PublicKeyCredentialDescriptor;", "", "seen1", "", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialType;", DistributedTracing.NR_ID_ATTRIBUTE, "", "transports", "", "Lcom/inmobile/auth/webauthn/AuthenticatorTransport;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;[BLjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;[BLjava/util/List;)V", "getId$annotations", "()V", "getId", "()[B", "getTransports", "()Ljava/util/List;", "getType", "()Ljava/lang/String;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
public class PublicKeyCredentialDescriptor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: в04320432вв04320432, reason: contains not printable characters */
    public static int f5880432043204320432 = 2;

    /* JADX INFO: renamed from: в0432в0432в04320432, reason: contains not printable characters */
    public static int f5890432043204320432 = 1;

    /* JADX INFO: renamed from: в0432ввв04320432, reason: contains not printable characters */
    public static int f590043204320432 = 0;

    /* JADX INFO: renamed from: ввввв04320432, reason: contains not printable characters */
    public static int f59104320432 = 60;

    @NotNull
    private final byte[] id;

    @Nullable
    private final List<String> transports;

    @NotNull
    private final String type;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/webauthn/PublicKeyCredentialDescriptor$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialDescriptor;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: п043Fппппп, reason: contains not printable characters */
        public static int f596043F = 46;

        /* JADX INFO: renamed from: пп043F043Fппп, reason: contains not printable characters */
        public static int f597043F043F = 1;

        /* JADX INFO: renamed from: пп043Fпппп, reason: contains not printable characters */
        public static int f598043F = 0;

        /* JADX INFO: renamed from: ппп043Fппп, reason: contains not printable characters */
        public static int f599043F = 2;

        private Companion() {
        }

        /* JADX INFO: renamed from: п043F043Fпппп, reason: contains not printable characters */
        public static int m987043F043F() {
            return 1;
        }

        /* JADX INFO: renamed from: п043Fп043Fппп, reason: contains not printable characters */
        public static int m988043F043F() {
            return 18;
        }

        @NotNull
        public final KSerializer<PublicKeyCredentialDescriptor> serializer() {
            PublicKeyCredentialDescriptor$$serializer publicKeyCredentialDescriptor$$serializer = PublicKeyCredentialDescriptor$$serializer.INSTANCE;
            int iM987043F043F = f596043F + m987043F043F();
            int i = f596043F;
            int i2 = f599043F;
            if ((iM987043F043F * i) % i2 != f598043F) {
                if ((i * (f597043F043F + i)) % i2 != 0) {
                    f596043F = 2;
                    f598043F = m988043F043F();
                }
                f596043F = 98;
                f598043F = m988043F043F();
            }
            return publicKeyCredentialDescriptor$$serializer;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Companion companion = new Companion(null);
        int i = f59104320432;
        if (((f5890432043204320432 + i) * i) % m97904320432043204320432() != m9800432043204320432()) {
            f59104320432 = m982043204320432();
            f590043204320432 = m982043204320432();
        }
        INSTANCE = companion;
        int i2 = f59104320432;
        if ((i2 * (f5890432043204320432 + i2)) % f5880432043204320432 != 0) {
            f59104320432 = 40;
            f590043204320432 = 90;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ PublicKeyCredentialDescriptor(int i, String str, @Serializable(with = BytesAsBase64Serializer.class) byte[] bArr, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, PublicKeyCredentialDescriptor$$serializer.INSTANCE.getDescriptor());
        }
        this.type = str;
        this.id = bArr;
        if ((i & 4) == 0) {
            this.transports = null;
        } else {
            this.transports = list;
        }
    }

    @Serializable(with = BytesAsBase64Serializer.class)
    public static /* synthetic */ void getId$annotations() {
    }

    @JvmStatic
    public static final void write$Self(@NotNull PublicKeyCredentialDescriptor self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        int i = f59104320432;
        if (((f5890432043204320432 + i) * i) % f5880432043204320432 != f590043204320432) {
            f59104320432 = 45;
            f590043204320432 = 34;
        }
        output.encodeStringElement(serialDesc, 0, self.type);
        output.encodeSerializableElement(serialDesc, 1, BytesAsBase64Serializer.INSTANCE, self.id);
        if (!output.shouldEncodeElementDefault(serialDesc, 2)) {
            if (self.transports == null) {
                return;
            }
            int i2 = f59104320432;
            if (((f5890432043204320432 + i2) * i2) % f5880432043204320432 != f590043204320432) {
                f59104320432 = 36;
                f590043204320432 = m982043204320432();
            }
        }
        output.encodeNullableSerializableElement(serialDesc, 2, new ArrayListSerializer(StringSerializer.INSTANCE), self.transports);
    }

    /* JADX INFO: renamed from: в043204320432в04320432, reason: contains not printable characters */
    public static int m97904320432043204320432() {
        return 2;
    }

    /* JADX INFO: renamed from: вв04320432в04320432, reason: contains not printable characters */
    public static int m9800432043204320432() {
        return 0;
    }

    /* JADX INFO: renamed from: вв0432вв04320432, reason: contains not printable characters */
    public static int m981043204320432() {
        return 1;
    }

    /* JADX INFO: renamed from: ввв0432в04320432, reason: contains not printable characters */
    public static int m982043204320432() {
        return 81;
    }

    @NotNull
    public final byte[] getId() {
        byte[] bArr = this.id;
        int i = f59104320432;
        int iM97904320432043204320432 = ((f5890432043204320432 + i) * i) % m97904320432043204320432();
        int i2 = f59104320432;
        if ((i2 * (f5890432043204320432 + i2)) % f5880432043204320432 != 0) {
            f59104320432 = m982043204320432();
            f590043204320432 = 69;
        }
        if (iM97904320432043204320432 != m9800432043204320432()) {
            f59104320432 = 62;
            f590043204320432 = m982043204320432();
        }
        return bArr;
    }

    @Nullable
    public final List<String> getTransports() {
        int i = f59104320432;
        if (((f5890432043204320432 + i) * i) % f5880432043204320432 != f590043204320432) {
            f59104320432 = 76;
            f590043204320432 = m982043204320432();
        }
        int i2 = f59104320432;
        if (((f5890432043204320432 + i2) * i2) % f5880432043204320432 != f590043204320432) {
            f59104320432 = m982043204320432();
            f590043204320432 = m982043204320432();
        }
        return this.transports;
    }

    @NotNull
    public final String getType() {
        int iM981043204320432 = f59104320432 + m981043204320432();
        int i = f59104320432;
        int i2 = f5880432043204320432;
        if ((iM981043204320432 * i) % i2 != f590043204320432) {
            if ((i * (f5890432043204320432 + i)) % i2 != 0) {
                f59104320432 = 15;
                f590043204320432 = m982043204320432();
            }
            f59104320432 = m982043204320432();
            f590043204320432 = m982043204320432();
        }
        return this.type;
    }

    public PublicKeyCredentialDescriptor(@NotNull String str, @NotNull byte[] bArr, @Nullable List<String> list) {
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(bArr, DistributedTracing.NR_ID_ATTRIBUTE);
        this.type = str;
        this.id = bArr;
        this.transports = list;
    }

    public /* synthetic */ PublicKeyCredentialDescriptor(String str, byte[] bArr, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, bArr, (i & 4) != 0 ? null : list);
    }
}
