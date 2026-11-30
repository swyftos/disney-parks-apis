package com.coroutines.auth.webauthn;

import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000 \u00172\u00020\u0001:\u0002\u0016\u0017B3\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nB\u001b\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000bJ!\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015HÇ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0018\u0080å\b\u0004\u0080å\b\u0007"}, d2 = {"Lcom/inmobile/auth/webauthn/TokenBinding;", "", "seen1", "", SelfEncodeViewModel.ENCODE_STATUS, "", "Lcom/inmobile/auth/webauthn/TokenBindingStatus;", "id", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getStatus", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
public class TokenBinding {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: Љ04090409ЉЉ0409Љ, reason: contains not printable characters */
    public static int f700040904090409 = 51;

    /* JADX INFO: renamed from: Љ0409ЉЉ04090409Љ, reason: contains not printable characters */
    public static int f701040904090409 = 2;

    /* JADX INFO: renamed from: ЉЉ0409Љ04090409Љ, reason: contains not printable characters */
    public static int f702040904090409 = 0;

    /* JADX INFO: renamed from: ЉЉЉЉ04090409Љ, reason: contains not printable characters */
    public static int f70304090409 = 1;

    @Nullable
    private final String id;

    @NotNull
    private final String status;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/webauthn/TokenBinding$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/webauthn/TokenBinding;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: Љ04090409ЉЉЉ0409, reason: contains not printable characters */
        public static int f708040904090409 = 2;

        /* JADX INFO: renamed from: Љ0409ЉЉЉЉ0409, reason: contains not printable characters */
        public static int f70904090409 = 0;

        /* JADX INFO: renamed from: ЉЉ0409ЉЉЉ0409, reason: contains not printable characters */
        public static int f71004090409 = 1;

        /* JADX INFO: renamed from: ЉЉЉЉЉЉ0409, reason: contains not printable characters */
        public static int f7110409 = 8;

        private Companion() {
        }

        /* JADX INFO: renamed from: ЉЉЉ0409ЉЉ0409, reason: contains not printable characters */
        public static int m117404090409() {
            return 40;
        }

        @NotNull
        public final KSerializer<TokenBinding> serializer() {
            TokenBinding$$serializer tokenBinding$$serializer = TokenBinding$$serializer.INSTANCE;
            int i = f7110409;
            if ((i * (f71004090409 + i)) % f708040904090409 != 0) {
                f7110409 = 46;
                f70904090409 = m117404090409();
            }
            int i2 = f7110409;
            if (((f71004090409 + i2) * i2) % f708040904090409 != f70904090409) {
                f7110409 = m117404090409();
                f70904090409 = 80;
            }
            return tokenBinding$$serializer;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        if (((m1170040904090409() + f70304090409) * m1170040904090409()) % m1169040904090409() != f702040904090409) {
            f700040904090409 = m1170040904090409();
            f702040904090409 = 67;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ TokenBinding(int i, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, TokenBinding$$serializer.INSTANCE.getDescriptor());
        }
        this.status = str;
        this.id = str2;
    }

    @JvmStatic
    public static final void write$Self(@NotNull TokenBinding self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        int i = f700040904090409;
        int i2 = f70304090409;
        int i3 = f701040904090409;
        if (((i + i2) * i) % i3 != 0) {
            if ((i * (i2 + i)) % i3 != 0) {
                f700040904090409 = m1170040904090409();
                f70304090409 = 51;
            }
            f700040904090409 = 2;
            f70304090409 = m1170040904090409();
        }
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        output.encodeStringElement(serialDesc, 0, self.status);
        output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.id);
    }

    /* JADX INFO: renamed from: Љ040904090409Љ0409Љ, reason: contains not printable characters */
    public static int m11680409040904090409() {
        return 0;
    }

    /* JADX INFO: renamed from: Љ0409Љ0409Љ0409Љ, reason: contains not printable characters */
    public static int m1169040904090409() {
        return 2;
    }

    /* JADX INFO: renamed from: ЉЉ04090409Љ0409Љ, reason: contains not printable characters */
    public static int m1170040904090409() {
        return 83;
    }

    /* JADX INFO: renamed from: ЉЉЉ0409Љ0409Љ, reason: contains not printable characters */
    public static int m117104090409() {
        return 1;
    }

    @Nullable
    public final String getId() {
        int i = f700040904090409;
        if ((i * (f70304090409 + i)) % f701040904090409 != 0) {
            f700040904090409 = 26;
            f70304090409 = m1170040904090409();
        }
        return this.id;
    }

    @NotNull
    public final String getStatus() {
        String str = this.status;
        int i = f700040904090409;
        if ((i * (m117104090409() + i)) % m1169040904090409() != 0) {
            int iM1170040904090409 = m1170040904090409();
            f700040904090409 = iM1170040904090409;
            if (((f70304090409 + iM1170040904090409) * iM1170040904090409) % f701040904090409 != m11680409040904090409()) {
                f700040904090409 = 56;
                f70304090409 = m1170040904090409();
            }
        }
        return str;
    }

    public TokenBinding(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, SelfEncodeViewModel.ENCODE_STATUS);
        this.status = str;
        this.id = str2;
    }
}
