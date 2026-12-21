package com.allegion.accessblecredential.communication;

import com.allegion.accessblecredential.enums.AlReply;
import com.allegion.accessblecredential.exception.AlBleComponentException;
import com.allegion.alsecurity.AlAes;
import com.allegion.alsecurity.enums.AlPaddingType;
import com.allegion.alsecurity.exceptions.AlSecurityException;
import com.allegion.alsecurity.interfaces.IAlAes;
import com.allegion.altranslation.AlCborUtility;
import com.allegion.altranslation.interfaces.IAlCborUtility;
import com.allegion.altranslation.utility.AlTranslationComponentException;
import com.allegion.logging.AlLog;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082D¢\u0006\u0002\n\u0000R \u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/allegion/accessblecredential/communication/AlReplyCred;", "Lcom/allegion/accessblecredential/communication/AlCBORMessage;", "cborUtility", "Lcom/allegion/altranslation/interfaces/IAlCborUtility;", "alaes", "Lcom/allegion/alsecurity/interfaces/IAlAes;", "(Lcom/allegion/altranslation/interfaces/IAlCborUtility;Lcom/allegion/alsecurity/interfaces/IAlAes;)V", AlCBORMessage.ENC_PAYLOAD, "", "getEncPayload", "()[B", "setEncPayload", "([B)V", "encryptionPayloadNonNull", "", AlCBORMessage.GEN_MSG_TYPE, "getGenMsgType", "()Ljava/lang/String;", "setGenMsgType", "(Ljava/lang/String;)V", "getResult", "Lcom/allegion/accessblecredential/enums/AlReply;", "sessionKey", "Ljavax/crypto/SecretKey;", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlReplyCred extends AlCBORMessage {

    @NotNull
    private final IAlAes alaes;

    @JsonProperty
    @Nullable
    private byte[] encPayload;

    @NotNull
    private final String encryptionPayloadNonNull;

    @JsonProperty
    @Nullable
    private String genMsgType;

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public AlReplyCred() throws AlBleComponentException {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Nullable
    public final byte[] getEncPayload() {
        return this.encPayload;
    }

    @Nullable
    public final String getGenMsgType() {
        return this.genMsgType;
    }

    @NotNull
    public final AlReply getResult(@NotNull SecretKey sessionKey) throws AlBleComponentException {
        Intrinsics.checkNotNullParameter(sessionKey, "sessionKey");
        Objects.requireNonNull(this.encPayload, this.encryptionPayloadNonNull);
        try {
            IAlAes iAlAes = this.alaes;
            byte[] bArr = this.encPayload;
            Intrinsics.checkNotNull(bArr);
            AlReplyResultPayload alReplyResultPayload = (AlReplyResultPayload) getCborUtility().fromCbor(iAlAes.decrypt(sessionKey, bArr, AlPaddingType.PKCS7_PADDING, null), AlReplyResultPayload.class);
            Intrinsics.checkNotNull(alReplyResultPayload);
            AlLog.d("Payload result %s", alReplyResultPayload.getResult());
            String result = alReplyResultPayload.getResult();
            Intrinsics.checkNotNull(result);
            AlReply alReply = AlReply.DATA_SUCCESS;
            if (!Intrinsics.areEqual(result, alReply.getLockReplyValue())) {
                alReply = AlReply.DATA_FAILURE;
                if (!Intrinsics.areEqual(result, alReply.getLockReplyValue())) {
                    alReply = AlReply.FAIL;
                    if (!Intrinsics.areEqual(result, alReply.getLockReplyValue())) {
                        alReply = AlReply.SUCCESS;
                        if (!Intrinsics.areEqual(result, alReply.getLockReplyValue())) {
                            alReply = AlReply.UNKNOWN;
                            if (!Intrinsics.areEqual(result, alReply.getLockReplyValue())) {
                                throw new AlBleComponentException("Unknown reply from lock");
                            }
                        }
                    }
                }
            }
            return alReply;
        } catch (AlSecurityException e) {
            throw new AlBleComponentException(e);
        } catch (AlTranslationComponentException e2) {
            throw new AlBleComponentException(e2);
        } catch (IllegalArgumentException e3) {
            throw new AlBleComponentException(e3);
        }
    }

    public final void setEncPayload(@Nullable byte[] bArr) {
        this.encPayload = bArr;
    }

    public final void setGenMsgType(@Nullable String str) {
        this.genMsgType = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public AlReplyCred(@NotNull IAlCborUtility iAlCborUtility) throws AlBleComponentException {
        Intrinsics.checkNotNullParameter(iAlCborUtility, "cborUtility");
        IAlAes iAlAes = null;
        this(iAlCborUtility, iAlAes, 2, iAlAes);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AlReplyCred(@NotNull IAlCborUtility iAlCborUtility, @NotNull IAlAes iAlAes) throws AlBleComponentException {
        super(iAlCborUtility);
        Intrinsics.checkNotNullParameter(iAlCborUtility, "cborUtility");
        Intrinsics.checkNotNullParameter(iAlAes, "alaes");
        this.alaes = iAlAes;
        this.encryptionPayloadNonNull = "Encryption payload should not be null";
    }

    public /* synthetic */ AlReplyCred(IAlCborUtility iAlCborUtility, IAlAes iAlAes, int i, DefaultConstructorMarker defaultConstructorMarker) throws AlBleComponentException {
        this((i & 1) != 0 ? new AlCborUtility() : iAlCborUtility, (i & 2) != 0 ? new AlAes() : iAlAes);
    }
}
