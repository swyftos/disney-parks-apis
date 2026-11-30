package com.coroutines.auth.webauthn;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000 !2\u00020\u0001:\u0002 !BK\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eB/\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\u000fJ!\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fHÇ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011¨\u0006\"\u0080å\b\u0004\u0080å\b\u0006\u0080å\b\u0007\u0080å\b\b\u0080å\b\n"}, d2 = {"Lcom/inmobile/auth/webauthn/CollectedClientData;", "", "seen1", "", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "challenge", "origin", "crossOrigin", "", "tokenBinding", "Lcom/inmobile/auth/webauthn/TokenBinding;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/inmobile/auth/webauthn/TokenBinding;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/inmobile/auth/webauthn/TokenBinding;)V", "getChallenge", "()Ljava/lang/String;", "getCrossOrigin", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getOrigin", "getTokenBinding", "()Lcom/inmobile/auth/webauthn/TokenBinding;", "getType", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
public class CollectedClientData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: в04320432вввв, reason: contains not printable characters */
    public static int f56204320432 = 28;

    /* JADX INFO: renamed from: в0432в0432ввв, reason: contains not printable characters */
    public static int f56304320432 = 1;

    /* JADX INFO: renamed from: вв04320432ввв, reason: contains not printable characters */
    public static int f56404320432 = 2;

    /* JADX INFO: renamed from: ввв0432ввв, reason: contains not printable characters */
    public static int f5650432;

    @NotNull
    private final String challenge;

    @Nullable
    private final Boolean crossOrigin;

    @NotNull
    private final String origin;

    @NotNull
    private final TokenBinding tokenBinding;

    @NotNull
    private final String type;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/webauthn/CollectedClientData$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/webauthn/CollectedClientData;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: в04320432вв0432в, reason: contains not printable characters */
        public static int f570043204320432 = 1;

        /* JADX INFO: renamed from: вв0432вв0432в, reason: contains not printable characters */
        public static int f57104320432 = 30;

        /* JADX INFO: renamed from: ввв0432в0432в, reason: contains not printable characters */
        public static int f57204320432 = 2;

        private Companion() {
        }

        /* JADX INFO: renamed from: в0432в0432в0432в, reason: contains not printable characters */
        public static int m966043204320432() {
            return 30;
        }

        /* JADX INFO: renamed from: вв04320432в0432в, reason: contains not printable characters */
        public static int m967043204320432() {
            return 0;
        }

        @NotNull
        public final KSerializer<CollectedClientData> serializer() {
            int i = f57104320432;
            int i2 = f570043204320432 + i;
            if (((m966043204320432() + f570043204320432) * m966043204320432()) % f57204320432 != m967043204320432()) {
                f57104320432 = m966043204320432();
                f570043204320432 = 41;
            }
            if ((i * i2) % f57204320432 != 0) {
                f57104320432 = 81;
                f570043204320432 = 64;
            }
            return CollectedClientData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Companion companion = new Companion(null);
        int i = f56204320432;
        if (((f56304320432 + i) * i) % f56404320432 != f5650432) {
            f56204320432 = m9610432();
            f5650432 = m9610432();
        }
        INSTANCE = companion;
        if (((m9610432() + f56304320432) * m9610432()) % m96004320432() != f5650432) {
            f56204320432 = m9610432();
            f5650432 = m9610432();
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ CollectedClientData(int i, String str, String str2, String str3, Boolean bool, TokenBinding tokenBinding, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i, 31, CollectedClientData$$serializer.INSTANCE.getDescriptor());
        }
        this.type = str;
        this.challenge = str2;
        this.origin = str3;
        this.crossOrigin = bool;
        this.tokenBinding = tokenBinding;
    }

    @JvmStatic
    public static final void write$Self(@NotNull CollectedClientData self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        int i = f56204320432;
        if (((f56304320432 + i) * i) % m96004320432() != f5650432) {
            f56204320432 = m9610432();
            f5650432 = m9610432();
        }
        if (((f56204320432 + m95904320432()) * f56204320432) % f56404320432 != f5650432) {
            f56204320432 = m9610432();
            f5650432 = 53;
        }
        output.encodeStringElement(serialDesc, 0, self.type);
        output.encodeStringElement(serialDesc, 1, self.challenge);
        output.encodeStringElement(serialDesc, 2, self.origin);
        output.encodeNullableSerializableElement(serialDesc, 3, BooleanSerializer.INSTANCE, self.crossOrigin);
        output.encodeSerializableElement(serialDesc, 4, TokenBinding$$serializer.INSTANCE, self.tokenBinding);
    }

    /* JADX INFO: renamed from: в043204320432ввв, reason: contains not printable characters */
    public static int m958043204320432() {
        return 0;
    }

    /* JADX INFO: renamed from: в0432вв0432вв, reason: contains not printable characters */
    public static int m95904320432() {
        return 1;
    }

    /* JADX INFO: renamed from: вв0432в0432вв, reason: contains not printable characters */
    public static int m96004320432() {
        return 2;
    }

    /* JADX INFO: renamed from: вввв0432вв, reason: contains not printable characters */
    public static int m9610432() {
        return 18;
    }

    @NotNull
    public final String getChallenge() {
        int i = f56204320432;
        if (((f56304320432 + i) * i) % f56404320432 != m958043204320432()) {
            int i2 = f56204320432;
            if ((i2 * (m95904320432() + i2)) % f56404320432 != 0) {
                f56204320432 = m9610432();
                f5650432 = 12;
            }
            f56204320432 = m9610432();
            f5650432 = m9610432();
        }
        return this.challenge;
    }

    @Nullable
    public final Boolean getCrossOrigin() {
        Boolean bool = this.crossOrigin;
        int i = f56204320432;
        int i2 = f56304320432;
        int i3 = f56404320432;
        if (((i + i2) * i) % i3 != 0) {
            f56204320432 = 22;
            f5650432 = 19;
        }
        if (((i + i2) * f56204320432) % i3 != f5650432) {
            f56204320432 = m9610432();
            f5650432 = m9610432();
        }
        return bool;
    }

    @NotNull
    public final String getOrigin() {
        String str = this.origin;
        int i = f56204320432;
        if (((f56304320432 + i) * i) % f56404320432 != f5650432) {
            f56204320432 = 15;
            f5650432 = m9610432();
        }
        if (((f56204320432 + m95904320432()) * f56204320432) % f56404320432 != f5650432) {
            f56204320432 = m9610432();
            f5650432 = m9610432();
        }
        return str;
    }

    @NotNull
    public final TokenBinding getTokenBinding() {
        int i = f56204320432;
        if (((f56304320432 + i) * i) % f56404320432 != m958043204320432()) {
            int i2 = f56204320432;
            if ((i2 * (f56304320432 + i2)) % f56404320432 != 0) {
                f56204320432 = 82;
                f5650432 = 3;
            }
            f56204320432 = m9610432();
            f5650432 = m9610432();
        }
        return this.tokenBinding;
    }

    @NotNull
    public final String getType() {
        int i = f56204320432;
        if (((f56304320432 + i) * i) % f56404320432 != f5650432) {
            f56204320432 = 66;
            f5650432 = 7;
        }
        return this.type;
    }

    public CollectedClientData(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable Boolean bool, @NotNull TokenBinding tokenBinding) {
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(str2, "challenge");
        Intrinsics.checkNotNullParameter(str3, "origin");
        Intrinsics.checkNotNullParameter(tokenBinding, "tokenBinding");
        this.type = str;
        this.challenge = str2;
        this.origin = str3;
        this.crossOrigin = bool;
        this.tokenBinding = tokenBinding;
    }
}
