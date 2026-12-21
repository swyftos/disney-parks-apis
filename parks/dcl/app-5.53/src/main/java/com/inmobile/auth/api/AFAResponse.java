package com.inmobile.auth.api;

import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bq\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002\u0082\u0001\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/api/AFAResponse;", "", "Companion", "Lcom/inmobile/auth/api/AFAAuthenticationChallengeResponse;", "Lcom/inmobile/auth/api/AFARegistrationChallengeResponse;", "Lcom/inmobile/auth/api/AFAResultResponse;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
public interface AFAResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: ю044E044E044Eю044E044E, reason: contains not printable characters */
    public static final int f459044E044E044E044E044E = 74;

    /* JADX INFO: renamed from: ю044Eюю044E044E044E, reason: contains not printable characters */
    public static final int f460044E044E044E044E = 1;

    /* JADX INFO: renamed from: юю044Eю044E044E044E, reason: contains not printable characters */
    public static final int f461044E044E044E044E = 2;

    /* JADX INFO: renamed from: юююю044E044E044E, reason: contains not printable characters */
    public static final int f462044E044E044E;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/api/AFAResponse$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/api/AFAResponse;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* JADX INFO: renamed from: ю044E044Eю044E044E044E, reason: contains not printable characters */
        public static int f463044E044E044E044E044E = 18;

        /* JADX INFO: renamed from: ю044Eю044E044E044E044E, reason: contains not printable characters */
        public static int f464044E044E044E044E044E = 1;

        /* JADX INFO: renamed from: юю044E044E044E044E044E, reason: contains not printable characters */
        public static int f465044E044E044E044E044E = 2;

        /* JADX INFO: renamed from: ююю044E044E044E044E, reason: contains not printable characters */
        public static int f466044E044E044E044E;

        static {
            int i = f463044E044E044E044E044E;
            int i2 = f464044E044E044E044E044E;
            int i3 = (i + i2) * i;
            if ((i * (i2 + i)) % m5430450() != 0) {
                f463044E044E044E044E044E = m5410450();
                f466044E044E044E044E = m5410450();
            }
            if (i3 % f465044E044E044E044E044E != f466044E044E044E044E) {
                f463044E044E044E044E044E = m5410450();
                f466044E044E044E044E = 44;
            }
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: ѐ04500450ѐѐѐѐ, reason: contains not printable characters */
        public static int m54004500450() {
            return 1;
        }

        /* JADX INFO: renamed from: ѐ0450ѐѐѐѐѐ, reason: contains not printable characters */
        public static int m5410450() {
            return 32;
        }

        /* JADX INFO: renamed from: ѐѐ0450ѐѐѐѐ, reason: contains not printable characters */
        public static int m5420450() {
            return 0;
        }

        /* JADX INFO: renamed from: ѐѐѐ0450ѐѐѐ, reason: contains not printable characters */
        public static int m5430450() {
            return 2;
        }

        public final KSerializer<AFAResponse> serializer() {
            int i = f463044E044E044E044E044E;
            if (((f464044E044E044E044E044E + i) * i) % f465044E044E044E044E044E != f466044E044E044E044E) {
                f463044E044E044E044E044E = m5410450();
                f466044E044E044E044E = m5410450();
            }
            SealedClassSerializer sealedClassSerializer = new SealedClassSerializer("com.inmobile.auth.api.AFAResponse", Reflection.getOrCreateKotlinClass(AFAResponse.class), new KClass[]{Reflection.getOrCreateKotlinClass(AFAAuthenticationChallengeResponse.class), Reflection.getOrCreateKotlinClass(AFARegistrationChallengeResponse.class), Reflection.getOrCreateKotlinClass(AFAResultResponse.class)}, new KSerializer[]{AFAAuthenticationChallengeResponse$$serializer.INSTANCE, AFARegistrationChallengeResponse$$serializer.INSTANCE, AFAResultResponse$$serializer.INSTANCE}, new Annotation[0]);
            if (((f463044E044E044E044E044E + m54004500450()) * f463044E044E044E044E044E) % f465044E044E044E044E044E != m5420450()) {
                f463044E044E044E044E044E = 21;
                f466044E044E044E044E = m5410450();
            }
            return sealedClassSerializer;
        }
    }

    static {
        int i = f459044E044E044E044E044E;
        int i2 = f460044E044E044E044E;
        int i3 = f461044E044E044E044E;
        if (((i + i2) * i) % i3 != f462044E044E044E) {
            f462044E044E044E = 55;
            if (((i2 + i) * i) % i3 != 55) {
                f462044E044E044E = 61;
            }
        }
        INSTANCE = Companion.$$INSTANCE;
    }
}
