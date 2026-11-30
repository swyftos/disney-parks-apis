package com.coroutines.auth.webauthn;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.coroutines.auth.api.BytesAsBase64Serializer;
import kotlin.Metadata;
import kotlinx.serialization.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\u00020\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/inmobile/auth/webauthn/AuthenticatorResponse;", MMEConstants.EMPTY, "clientDataJSON", MMEConstants.EMPTY, "getClientDataJSON$annotations", "()V", "getClientDataJSON", "()[B", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
public interface AuthenticatorResponse {

    @Metadata(k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class DefaultImpls {

        /* JADX INFO: renamed from: Ќ040C040CЌ040CЌ040C, reason: contains not printable characters */
        public static int f538040C040C040C040C = 2;

        /* JADX INFO: renamed from: Ќ040CЌЌ040CЌ040C, reason: contains not printable characters */
        public static int f539040C040C040C = 92;

        /* JADX INFO: renamed from: ЌЌ040CЌ040CЌ040C, reason: contains not printable characters */
        public static int f540040C040C040C = 1;

        @Serializable(with = BytesAsBase64Serializer.class)
        public static /* synthetic */ void getClientDataJSON$annotations() {
        }

        /* JADX INFO: renamed from: Ќ040CЌ040C040CЌ040C, reason: contains not printable characters */
        public static int m611040C040C040C040C() {
            return 1;
        }

        /* JADX INFO: renamed from: ЌЌЌ040C040CЌ040C, reason: contains not printable characters */
        public static int m612040C040C040C() {
            return 49;
        }
    }

    byte[] getClientDataJSON();
}
