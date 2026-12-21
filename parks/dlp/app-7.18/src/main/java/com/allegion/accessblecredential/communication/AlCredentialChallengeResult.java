package com.allegion.accessblecredential.communication;

import com.fasterxml.jackson.annotation.JsonProperty;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
class AlCredentialChallengeResult {

    @JsonProperty
    public byte[] encPayload;

    @JsonProperty
    public String genMsgType;

    @JsonProperty
    public AlSignatures[] signatures;

    AlCredentialChallengeResult() {
    }
}
