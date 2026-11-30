package com.assaabloy.seos.access.auth;

import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.SelectionResult;

/* JADX INFO: loaded from: classes13.dex */
public interface SymmetricAuthenticationKeyset extends AuthenticationKeyset {
    SymmetricKeyPair authenticationKeys(SelectionResult selectionResult);
}
