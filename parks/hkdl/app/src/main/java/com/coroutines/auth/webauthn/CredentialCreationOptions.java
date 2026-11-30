package com.coroutines.auth.webauthn;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/inmobile/auth/webauthn/CredentialCreationOptions;", MMEConstants.EMPTY, "publicKey", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialCreationOptions;", "getPublicKey", "()Lcom/inmobile/auth/webauthn/PublicKeyCredentialCreationOptions;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
public interface CredentialCreationOptions {
    PublicKeyCredentialCreationOptions getPublicKey();
}
