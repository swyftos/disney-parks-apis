package com.allegion.accessblecredential.communication;

import com.allegion.accessblecredential.enums.AlProtocolVersion;
import com.allegion.accessblecredential.exception.AlBleComponentException;
import com.allegion.altranslation.AlCborUtility;
import com.allegion.altranslation.interfaces.IAlCborUtility;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.dataformat.cbor.CBORGenerator;
import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0011\b\u0005\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\r\u001a\u0004\u0018\u00010\u000e8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/allegion/accessblecredential/communication/AlCBORMessage;", "", "cborUtility", "Lcom/allegion/altranslation/interfaces/IAlCborUtility;", "(Lcom/allegion/altranslation/interfaces/IAlCborUtility;)V", "getCborUtility$AccessBleCredential_release", "()Lcom/allegion/altranslation/interfaces/IAlCborUtility;", "generator", "Lcom/fasterxml/jackson/dataformat/cbor/CBORGenerator;", "getGenerator$AccessBleCredential_release", "()Lcom/fasterxml/jackson/dataformat/cbor/CBORGenerator;", "setGenerator$AccessBleCredential_release", "(Lcom/fasterxml/jackson/dataformat/cbor/CBORGenerator;)V", "protocolVersion", "Lcom/allegion/accessblecredential/enums/AlProtocolVersion;", "getProtocolVersion$AccessBleCredential_release", "()Lcom/allegion/accessblecredential/enums/AlProtocolVersion;", "setProtocolVersion$AccessBleCredential_release", "(Lcom/allegion/accessblecredential/enums/AlProtocolVersion;)V", "stream", "Ljava/io/ByteArrayOutputStream;", "getStream$AccessBleCredential_release", "()Ljava/io/ByteArrayOutputStream;", "Companion", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class AlCBORMessage {

    @NotNull
    public static final String CHALLENGE_MSG = "challenge";

    @NotNull
    public static final String CRED_BLOB = "credBlob";

    @NotNull
    public static final String DEVICE_AUTH_KEY = "devAuthKey";

    @NotNull
    public static final String DEVICE_AUTH_SIG = "devAuthSig";

    @NotNull
    public static final String ENC_PAYLOAD = "encPayload";

    @NotNull
    public static final String GEN_MSG_TYPE = "genMsgType";

    @NotNull
    public static final String KEY_ID = "keyId";

    @NotNull
    public static final String MAX_SIZE = "genMaxSz";

    @NotNull
    public static final String MOBILE_SIG = "mobileSig";

    @NotNull
    public static final String NONCE = "nonce";

    @NotNull
    public static final String REPLY_MSG = "reply";

    @NotNull
    public static final String SESSION_END = "sessionEnd";

    @NotNull
    public static final String SESSION_NONCE = "sNonce";

    @NotNull
    public static final String SESSION_START = "sessionStart";

    @NotNull
    public static final String SIGNATURE = "signature";

    @NotNull
    public static final String SIGNATURES = "signatures";

    @NotNull
    public static final String SIGNED_CMD = "signedCmd";

    @NotNull
    public static final String TEMP_KEY = "tmpKey";

    @NotNull
    private final IAlCborUtility cborUtility;

    @NotNull
    private CBORGenerator generator;

    @JsonIgnore
    @Nullable
    private AlProtocolVersion protocolVersion;

    @NotNull
    private final ByteArrayOutputStream stream;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    protected AlCBORMessage() throws AlBleComponentException {
        IAlCborUtility iAlCborUtility = null;
        this(iAlCborUtility, 1, iAlCborUtility);
    }

    @NotNull
    /* JADX INFO: renamed from: getCborUtility$AccessBleCredential_release, reason: from getter */
    public final IAlCborUtility getCborUtility() {
        return this.cborUtility;
    }

    @NotNull
    /* JADX INFO: renamed from: getGenerator$AccessBleCredential_release, reason: from getter */
    public final CBORGenerator getGenerator() {
        return this.generator;
    }

    @Nullable
    /* JADX INFO: renamed from: getProtocolVersion$AccessBleCredential_release, reason: from getter */
    public final AlProtocolVersion getProtocolVersion() {
        return this.protocolVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: getStream$AccessBleCredential_release, reason: from getter */
    public final ByteArrayOutputStream getStream() {
        return this.stream;
    }

    public final void setGenerator$AccessBleCredential_release(@NotNull CBORGenerator cBORGenerator) {
        Intrinsics.checkNotNullParameter(cBORGenerator, "<set-?>");
        this.generator = cBORGenerator;
    }

    public final void setProtocolVersion$AccessBleCredential_release(@Nullable AlProtocolVersion alProtocolVersion) {
        this.protocolVersion = alProtocolVersion;
    }

    @JvmOverloads
    protected AlCBORMessage(@NotNull IAlCborUtility iAlCborUtility) throws AlBleComponentException {
        Intrinsics.checkNotNullParameter(iAlCborUtility, "cborUtility");
        this.cborUtility = iAlCborUtility;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.stream = byteArrayOutputStream;
        this.generator = iAlCborUtility.getCborGenerator(byteArrayOutputStream);
    }

    public /* synthetic */ AlCBORMessage(IAlCborUtility iAlCborUtility, int i, DefaultConstructorMarker defaultConstructorMarker) throws AlBleComponentException {
        this((i & 1) != 0 ? new AlCborUtility() : iAlCborUtility);
    }
}
