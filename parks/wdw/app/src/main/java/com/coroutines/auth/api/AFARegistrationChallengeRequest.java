package com.coroutines.auth.api;

import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.receiver.LinkBandReceiver;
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

/* JADX INFO: loaded from: classes3.dex */
@SerialName("afa_registration_challenge_request")
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00142\u00020\u0001:\u0003\u0013\u0014\u0015B#\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ!\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012HÇ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/inmobile/auth/api/AFARegistrationChallengeRequest;", "Lcom/inmobile/auth/api/AFARequest;", "seen1", "", "data", "Lcom/inmobile/auth/api/AFARegistrationChallengeRequest$Data;", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/inmobile/auth/api/AFARegistrationChallengeRequest$Data;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Lcom/inmobile/auth/api/AFARegistrationChallengeRequest$Data;)V", "getData", "()Lcom/inmobile/auth/api/AFARegistrationChallengeRequest$Data;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "Data", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
public final class AFARegistrationChallengeRequest implements AFARequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: Я042F042F042FЯ042F042F, reason: contains not printable characters */
    public static int f423042F042F042F042F042F = 2;

    /* JADX INFO: renamed from: Я042FЯ042FЯ042F042F, reason: contains not printable characters */
    public static int f424042F042F042F042F = 0;

    /* JADX INFO: renamed from: ЯЯ042F042FЯ042F042F, reason: contains not printable characters */
    public static int f425042F042F042F042F = 1;

    /* JADX INFO: renamed from: ЯЯЯ042FЯ042F042F, reason: contains not printable characters */
    public static int f426042F042F042F = 87;

    @NotNull
    private final Data data;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/api/AFARegistrationChallengeRequest$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/api/AFARegistrationChallengeRequest;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: ѽ047D047D047Dѽѽѽ, reason: contains not printable characters */
        public static int f431047D047D047D = 2;

        /* JADX INFO: renamed from: ѽ047Dѽ047Dѽѽѽ, reason: contains not printable characters */
        public static int f432047D047D = 0;

        /* JADX INFO: renamed from: ѽѽ047D047Dѽѽѽ, reason: contains not printable characters */
        public static int f433047D047D = 1;

        /* JADX INFO: renamed from: ѽѽѽ047Dѽѽѽ, reason: contains not printable characters */
        public static int f434047D = 11;

        private Companion() {
        }

        /* JADX INFO: renamed from: ѽѽѽѽ047Dѽѽ, reason: contains not printable characters */
        public static int m902047D() {
            return 34;
        }

        @NotNull
        public final KSerializer<AFARegistrationChallengeRequest> serializer() {
            AFARegistrationChallengeRequest$$serializer aFARegistrationChallengeRequest$$serializer = AFARegistrationChallengeRequest$$serializer.INSTANCE;
            int i = f434047D;
            int i2 = f433047D047D;
            int i3 = f431047D047D047D;
            if (((i + i2) * i) % i3 != f432047D047D) {
                if ((i * (i2 + i)) % i3 != 0) {
                    f434047D = m902047D();
                    f432047D047D = m902047D();
                }
                f434047D = m902047D();
                f432047D047D = m902047D();
            }
            return aFARegistrationChallengeRequest$$serializer;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eBC\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fB%\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\rJ!\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cHÇ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/inmobile/auth/api/AFARegistrationChallengeRequest$Data;", "", "seen1", "", "afaToken", "", "userAccountId", "", "username", LinkBandReceiver.DISPLAY_NAME, "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;[BLjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;)V", "getAfaToken", "()Ljava/lang/String;", "getDisplayName", "getUserAccountId$annotations", "()V", "getUserAccountId", "()[B", "getUsername", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Serializable
    public static final class Data {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: ѽ047D047Dѽ047Dѽѽ, reason: contains not printable characters */
        public static int f435047D047D047D = 1;

        /* JADX INFO: renamed from: ѽ047Dѽѽ047Dѽѽ, reason: contains not printable characters */
        public static int f436047D047D = 55;

        /* JADX INFO: renamed from: ѽѽ047Dѽ047Dѽѽ, reason: contains not printable characters */
        public static int f437047D047D = 0;

        /* JADX INFO: renamed from: ѽѽѽ047D047Dѽѽ, reason: contains not printable characters */
        public static int f438047D047D = 2;

        @NotNull
        private final String afaToken;

        @NotNull
        private final String displayName;

        @NotNull
        private final byte[] userAccountId;

        @NotNull
        private final String username;

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/api/AFARegistrationChallengeRequest$Data$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/api/AFARegistrationChallengeRequest$Data;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {

            /* JADX INFO: renamed from: ѽ047D047D047Dѽ047Dѽ, reason: contains not printable characters */
            public static int f443047D047D047D047D = 1;

            /* JADX INFO: renamed from: ѽѽ047D047Dѽ047Dѽ, reason: contains not printable characters */
            public static int f444047D047D047D = 39;

            /* JADX INFO: renamed from: ѽѽѽѽ047D047Dѽ, reason: contains not printable characters */
            public static int f445047D047D = 2;

            private Companion() {
            }

            /* JADX INFO: renamed from: ѽ047Dѽѽ047D047Dѽ, reason: contains not printable characters */
            public static int m909047D047D047D() {
                return 62;
            }

            @NotNull
            public final KSerializer<Data> serializer() {
                int i = f444047D047D047D;
                if ((i * (f443047D047D047D047D + i)) % f445047D047D != 0) {
                    f444047D047D047D = m909047D047D047D();
                    int iM909047D047D047D = m909047D047D047D();
                    f443047D047D047D047D = iM909047D047D047D;
                    int i2 = f444047D047D047D;
                    if ((i2 * (iM909047D047D047D + i2)) % f445047D047D != 0) {
                        f444047D047D047D = 49;
                        f443047D047D047D047D = m909047D047D047D();
                    }
                }
                return AFARegistrationChallengeRequest$Data$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            int iM903047D047D047D = m903047D047D047D();
            if ((iM903047D047D047D * (f435047D047D047D + iM903047D047D047D)) % f438047D047D != 0) {
                f436047D047D = 12;
                f437047D047D = m903047D047D047D();
                int i = f436047D047D;
                if ((i * (f435047D047D047D + i)) % m904047D047D047D() != 0) {
                    f436047D047D = m903047D047D047D();
                    f437047D047D = 81;
                }
            }
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
        public /* synthetic */ Data(int i, String str, @Serializable(with = BytesAsBase64Serializer.class) byte[] bArr, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
            if (15 != (i & 15)) {
                PluginExceptionsKt.throwMissingFieldException(i, 15, AFARegistrationChallengeRequest$Data$$serializer.INSTANCE.getDescriptor());
            }
            this.afaToken = str;
            this.userAccountId = bArr;
            this.username = str2;
            this.displayName = str3;
        }

        @Serializable(with = BytesAsBase64Serializer.class)
        public static /* synthetic */ void getUserAccountId$annotations() {
        }

        @JvmStatic
        public static final void write$Self(@NotNull Data self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
            Intrinsics.checkNotNullParameter(self, "self");
            Intrinsics.checkNotNullParameter(output, "output");
            Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
            int i = f436047D047D;
            if (((f435047D047D047D + i) * i) % f438047D047D != f437047D047D) {
                f436047D047D = m903047D047D047D();
                f437047D047D = m903047D047D047D();
            }
            output.encodeStringElement(serialDesc, 0, self.afaToken);
            output.encodeSerializableElement(serialDesc, 1, BytesAsBase64Serializer.INSTANCE, self.userAccountId);
            int i2 = f436047D047D;
            if (((f435047D047D047D + i2) * i2) % f438047D047D != f437047D047D) {
                f436047D047D = m903047D047D047D();
                f437047D047D = 38;
            }
            output.encodeStringElement(serialDesc, 2, self.username);
            output.encodeStringElement(serialDesc, 3, self.displayName);
        }

        /* JADX INFO: renamed from: ѽ047Dѽ047D047Dѽѽ, reason: contains not printable characters */
        public static int m903047D047D047D() {
            return 74;
        }

        /* JADX INFO: renamed from: ѽѽ047D047D047Dѽѽ, reason: contains not printable characters */
        public static int m904047D047D047D() {
            return 2;
        }

        @NotNull
        public final String getAfaToken() {
            return this.afaToken;
        }

        @NotNull
        public final String getDisplayName() {
            int i = f436047D047D;
            if (((f435047D047D047D + i) * i) % f438047D047D != f437047D047D) {
                f436047D047D = 32;
                f437047D047D = 38;
            }
            return this.displayName;
        }

        @NotNull
        public final byte[] getUserAccountId() {
            int i = f436047D047D;
            if ((i * (f435047D047D047D + i)) % f438047D047D != 0) {
                f436047D047D = m903047D047D047D();
                f437047D047D = 35;
            }
            return this.userAccountId;
        }

        @NotNull
        public final String getUsername() {
            int i = f436047D047D;
            int i2 = f435047D047D047D;
            int i3 = (i + i2) * i;
            int i4 = f438047D047D;
            if (i3 % i4 != f437047D047D) {
                f436047D047D = 8;
                f437047D047D = 26;
                if ((8 * (i2 + 8)) % i4 != 0) {
                    f436047D047D = m903047D047D047D();
                    f437047D047D = 50;
                }
            }
            return this.username;
        }

        public Data(@NotNull String str, @NotNull byte[] bArr, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "afaToken");
            Intrinsics.checkNotNullParameter(bArr, "userAccountId");
            Intrinsics.checkNotNullParameter(str2, "username");
            Intrinsics.checkNotNullParameter(str3, LinkBandReceiver.DISPLAY_NAME);
            this.afaToken = str;
            this.userAccountId = bArr;
            this.username = str2;
            this.displayName = str3;
        }
    }

    static {
        Companion companion = new Companion(null);
        int i = f426042F042F042F;
        if (((f425042F042F042F042F + i) * i) % f423042F042F042F042F042F != f424042F042F042F042F) {
            f426042F042F042F = 45;
            f424042F042F042F042F = m896042F042F042F();
        }
        if ((i * (f425042F042F042F042F + i)) % f423042F042F042F042F042F != 0) {
            f426042F042F042F = m896042F042F042F();
            f424042F042F042F042F = 8;
        }
        INSTANCE = companion;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ AFARegistrationChallengeRequest(int i, Data data, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, AFARegistrationChallengeRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.data = data;
    }

    @JvmStatic
    public static final void write$Self(@NotNull AFARegistrationChallengeRequest self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        int i = f426042F042F042F;
        if ((i * (m895042F042F042F042F() + i)) % f423042F042F042F042F042F != 0) {
            f426042F042F042F = m896042F042F042F();
            f424042F042F042F042F = m896042F042F042F();
        }
        output.encodeSerializableElement(serialDesc, 0, AFARegistrationChallengeRequest$Data$$serializer.INSTANCE, self.data);
    }

    /* JADX INFO: renamed from: Я042FЯЯ042F042F042F, reason: contains not printable characters */
    public static int m895042F042F042F042F() {
        return 1;
    }

    /* JADX INFO: renamed from: ЯЯЯЯ042F042F042F, reason: contains not printable characters */
    public static int m896042F042F042F() {
        return 78;
    }

    @NotNull
    public final Data getData() {
        int i = f426042F042F042F;
        int i2 = f425042F042F042F042F;
        int i3 = f423042F042F042F042F042F;
        if (((i + i2) * i) % i3 != f424042F042F042F042F) {
            if ((i * (i2 + i)) % i3 != 0) {
                f426042F042F042F = m896042F042F042F();
                f424042F042F042F042F = m896042F042F042F();
            }
            f426042F042F042F = m896042F042F042F();
            f424042F042F042F042F = 96;
        }
        return this.data;
    }

    public AFARegistrationChallengeRequest(@NotNull Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }
}
