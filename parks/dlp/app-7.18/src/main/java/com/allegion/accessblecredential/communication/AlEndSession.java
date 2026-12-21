package com.allegion.accessblecredential.communication;

import com.allegion.accessblecredential.exception.AlBleComponentException;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/allegion/accessblecredential/communication/AlEndSession;", "Lcom/allegion/accessblecredential/communication/AlCBORMessage;", "()V", "cbor", "", "getCbor", "()[B", AlCBORMessage.GEN_MSG_TYPE, "", "getGenMsgType", "()Ljava/lang/String;", "setGenMsgType", "(Ljava/lang/String;)V", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlEndSession extends AlCBORMessage {

    @JsonProperty
    @Nullable
    private String genMsgType;

    public AlEndSession() throws AlBleComponentException {
        super(null, 1, null);
    }

    @NotNull
    public final byte[] getCbor() throws AlBleComponentException {
        try {
            getGenerator().writeStartObject(1);
            getGenerator().writeStringField(AlCBORMessage.GEN_MSG_TYPE, AlCBORMessage.SESSION_END);
            getGenerator().writeEndObject();
            getGenerator().close();
            byte[] byteArray = getStream().toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            return byteArray;
        } catch (IOException e) {
            throw new AlBleComponentException(e);
        }
    }

    @Nullable
    public final String getGenMsgType() {
        return this.genMsgType;
    }

    public final void setGenMsgType(@Nullable String str) {
        this.genMsgType = str;
    }
}
