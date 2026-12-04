package com.allegion.accessblecredential.communication;

import com.fasterxml.jackson.annotation.JsonProperty;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
class AlCredentialChallengeResultPayload {

    @JsonProperty
    public byte[] devAuthKey;

    @JsonProperty
    public int genMaxSz;

    @JsonProperty
    public byte[] sNonce;

    AlCredentialChallengeResultPayload() {
    }
}
