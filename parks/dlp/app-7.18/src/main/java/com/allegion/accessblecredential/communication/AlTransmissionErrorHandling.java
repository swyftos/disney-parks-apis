package com.allegion.accessblecredential.communication;

import androidx.test.rule.PortForwardingRule;
import com.allegion.accessblecredential.exception.AlBleComponentException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/allegion/accessblecredential/communication/AlTransmissionErrorHandling;", "Lcom/allegion/accessblecredential/communication/AlCBORTransmissionMessage;", "()V", "rawMessage", "", "([B)V", "cbor", "getCbor", "()[B", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlTransmissionErrorHandling extends AlCBORTransmissionMessage {
    public AlTransmissionErrorHandling() throws AlBleComponentException {
    }

    @NotNull
    public final byte[] getCbor() throws AlBleComponentException {
        try {
            getGenerator().writeStartArray(4);
            getGenerator().writeNumber(2);
            getGenerator().writeNumber(getGroupNumber());
            getGenerator().writeNumber(getPacketNumber());
            getGenerator().writeNumber(PortForwardingRule.MAX_PORT);
            getGenerator().writeEndArray();
            getGenerator().close();
            byte[] byteArray = getStream().toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            return appendCrc(byteArray);
        } catch (IOException e) {
            throw new AlBleComponentException(e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlTransmissionErrorHandling(@NotNull byte[] bArr) throws AlBleComponentException {
        super(bArr);
        Intrinsics.checkNotNullParameter(bArr, "rawMessage");
    }
}
