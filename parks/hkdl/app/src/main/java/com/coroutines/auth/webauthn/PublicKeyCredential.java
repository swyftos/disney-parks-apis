package com.coroutines.auth.webauthn;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.coroutines.auth.api.BytesAsBase64Serializer;
import kotlin.Metadata;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\b8&X§\u0004¢\u0006\f\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u00020\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/inmobile/auth/webauthn/PublicKeyCredential;", "Lcom/inmobile/auth/webappsec/Credential;", "getClientExtensionResults", "Lkotlinx/serialization/json/JsonObject;", "Lcom/inmobile/auth/webauthn/AuthenticationExtensionsClientOutputs;", "getGetClientExtensionResults", "()Lkotlinx/serialization/json/JsonObject;", "rawId", MMEConstants.EMPTY, "getRawId$annotations", "()V", "getRawId", "()[B", "response", "Lcom/inmobile/auth/webauthn/AuthenticatorResponse;", "getResponse", "()Lcom/inmobile/auth/webauthn/AuthenticatorResponse;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
public interface PublicKeyCredential {

    @Metadata(k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class DefaultImpls {

        /* JADX INFO: renamed from: в043204320432в0432в, reason: contains not printable characters */
        public static int f5630432043204320432 = 67;

        /* JADX INFO: renamed from: вв0432в04320432в, reason: contains not printable characters */
        public static int f564043204320432 = 2;

        /* JADX INFO: renamed from: вввв04320432в, reason: contains not printable characters */
        public static int f56504320432;

        @Serializable(with = BytesAsBase64Serializer.class)
        public static /* synthetic */ void getRawId$annotations() {
            if (((f5630432043204320432 + m633043204320432()) * f5630432043204320432) % f564043204320432 != f56504320432) {
                f5630432043204320432 = m6320432043204320432();
                f56504320432 = 26;
            }
        }

        /* JADX INFO: renamed from: в04320432в04320432в, reason: contains not printable characters */
        public static int m6320432043204320432() {
            return 3;
        }

        /* JADX INFO: renamed from: в0432вв04320432в, reason: contains not printable characters */
        public static int m633043204320432() {
            return 1;
        }
    }

    /* synthetic */ Boolean getConditionalMediationAvailable();

    JsonObject getGetClientExtensionResults();

    /* synthetic */ String getId();

    byte[] getRawId();

    AuthenticatorResponse getResponse();

    /* synthetic */ String getType();
}
