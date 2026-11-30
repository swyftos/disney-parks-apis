package com.coroutines.auth.api;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bq\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002\u0082\u0001\u0004\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/inmobile/auth/api/AFARequest;", MMEConstants.EMPTY, "Companion", "Lcom/inmobile/auth/api/AFAAuthenticationChallengeRequest;", "Lcom/inmobile/auth/api/AFAAuthenticationResultRequest;", "Lcom/inmobile/auth/api/AFARegistrationChallengeRequest;", "Lcom/inmobile/auth/api/AFARegistrationResultRequest;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
@Serializable
public interface AFARequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: ю044E044E044E044Eю044E, reason: contains not printable characters */
    public static final int f452044E044E044E044E044E;

    /* JADX INFO: renamed from: юю044E044E044Eю044E, reason: contains not printable characters */
    public static final int f453044E044E044E044E = 17;

    /* JADX INFO: renamed from: ююююю044E044E, reason: contains not printable characters */
    public static final int f454044E044E = 2;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/api/AFARequest$Companion;", MMEConstants.EMPTY, "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/auth/api/AFARequest;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE;

        /* JADX INFO: renamed from: ю044E044Eюю044E044E, reason: contains not printable characters */
        public static int f455044E044E044E044E = 2;

        /* JADX INFO: renamed from: ю044Eююю044E044E, reason: contains not printable characters */
        public static int f456044E044E044E = 65;

        /* JADX INFO: renamed from: юю044E044Eю044E044E, reason: contains not printable characters */
        public static int f457044E044E044E044E = 0;

        /* JADX INFO: renamed from: юю044Eюю044E044E, reason: contains not printable characters */
        public static int f458044E044E044E = 1;

        static {
            Companion companion = new Companion();
            int i = f456044E044E044E;
            if (((f458044E044E044E + i) * i) % f455044E044E044E044E != f457044E044E044E044E) {
                f456044E044E044E = m511044E044E044E044E();
                f457044E044E044E044E = m511044E044E044E044E();
                if (((m511044E044E044E044E() + f458044E044E044E) * m511044E044E044E044E()) % m512044E044E044E() != f457044E044E044E044E) {
                    f456044E044E044E = m511044E044E044E044E();
                    f457044E044E044E044E = m511044E044E044E044E();
                }
            }
            $$INSTANCE = companion;
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: ю044Eю044Eю044E044E, reason: contains not printable characters */
        public static int m511044E044E044E044E() {
            return 99;
        }

        /* JADX INFO: renamed from: ююю044Eю044E044E, reason: contains not printable characters */
        public static int m512044E044E044E() {
            return 2;
        }

        public final KSerializer<AFARequest> serializer() {
            int i = f456044E044E044E;
            if ((i * (f458044E044E044E + i)) % m512044E044E044E() != 0) {
                f456044E044E044E = m511044E044E044E044E();
                f458044E044E044E = m511044E044E044E044E();
            }
            SealedClassSerializer sealedClassSerializer = new SealedClassSerializer("com.inmobile.auth.api.AFARequest", Reflection.getOrCreateKotlinClass(AFARequest.class), new KClass[]{Reflection.getOrCreateKotlinClass(AFAAuthenticationChallengeRequest.class), Reflection.getOrCreateKotlinClass(AFAAuthenticationResultRequest.class), Reflection.getOrCreateKotlinClass(AFARegistrationChallengeRequest.class), Reflection.getOrCreateKotlinClass(AFARegistrationResultRequest.class)}, new KSerializer[]{AFAAuthenticationChallengeRequest$$serializer.INSTANCE, AFAAuthenticationResultRequest$$serializer.INSTANCE, AFARegistrationChallengeRequest$$serializer.INSTANCE, AFARegistrationResultRequest$$serializer.INSTANCE}, new Annotation[0]);
            int i2 = f456044E044E044E;
            if ((i2 * (f458044E044E044E + i2)) % f455044E044E044E044E != 0) {
                f456044E044E044E = 88;
                f458044E044E044E = 48;
            }
            return sealedClassSerializer;
        }
    }

    static {
        int i = f453044E044E044E044E;
        int i2 = (f452044E044E044E044E044E + i) * i;
        int i3 = f454044E044E;
        if (i2 % i3 != 0) {
            f452044E044E044E044E044E = 18;
        }
        Companion companion = Companion.$$INSTANCE;
        if ((i * (f452044E044E044E044E044E + i)) % i3 != 0) {
            f452044E044E044E044E044E = 95;
        }
        INSTANCE = companion;
    }
}
