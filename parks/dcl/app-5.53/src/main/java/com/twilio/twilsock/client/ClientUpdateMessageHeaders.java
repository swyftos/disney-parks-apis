package com.twilio.twilsock.client;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: TwilsockProtocol.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB%\b\u0011\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB\u000f\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J&\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bHÁ\u0001¢\u0006\u0002\b\u001cR\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/twilio/twilsock/client/ClientUpdateMessageHeaders;", "", "seen1", "", "clientUpdateType", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;)V", "getClientUpdateType$annotations", "()V", "getClientUpdateType", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$twilsock_release", "$serializer", "Companion", "twilsock_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@Serializable
public final /* data */ class ClientUpdateMessageHeaders {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String clientUpdateType;

    /* JADX WARN: Illegal instructions before constructor call */
    public ClientUpdateMessageHeaders() {
        String str = null;
        this(str, 1, (DefaultConstructorMarker) str);
    }

    public static /* synthetic */ ClientUpdateMessageHeaders copy$default(ClientUpdateMessageHeaders clientUpdateMessageHeaders, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = clientUpdateMessageHeaders.clientUpdateType;
        }
        return clientUpdateMessageHeaders.copy(str);
    }

    @SerialName("client_update_type")
    public static /* synthetic */ void getClientUpdateType$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClientUpdateType() {
        return this.clientUpdateType;
    }

    public final ClientUpdateMessageHeaders copy(String clientUpdateType) {
        Intrinsics.checkNotNullParameter(clientUpdateType, "clientUpdateType");
        return new ClientUpdateMessageHeaders(clientUpdateType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ClientUpdateMessageHeaders) && Intrinsics.areEqual(this.clientUpdateType, ((ClientUpdateMessageHeaders) other).clientUpdateType);
    }

    public int hashCode() {
        return this.clientUpdateType.hashCode();
    }

    public String toString() {
        return "ClientUpdateMessageHeaders(clientUpdateType=" + this.clientUpdateType + ')';
    }

    /* JADX INFO: compiled from: TwilsockProtocol.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/twilio/twilsock/client/ClientUpdateMessageHeaders$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/twilio/twilsock/client/ClientUpdateMessageHeaders;", "twilsock_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ClientUpdateMessageHeaders> serializer() {
            return ClientUpdateMessageHeaders$$serializer.INSTANCE;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ ClientUpdateMessageHeaders(int i, @SerialName("client_update_type") String str, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.clientUpdateType = "";
        } else {
            this.clientUpdateType = str;
        }
    }

    public ClientUpdateMessageHeaders(String str) {
        Intrinsics.checkNotNullParameter(str, "clientUpdateType");
        this.clientUpdateType = str;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$twilsock_release(ClientUpdateMessageHeaders self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (!output.shouldEncodeElementDefault(serialDesc, 0) && Intrinsics.areEqual(self.clientUpdateType, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 0, self.clientUpdateType);
    }

    public /* synthetic */ ClientUpdateMessageHeaders(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str);
    }

    public final String getClientUpdateType() {
        return this.clientUpdateType;
    }
}
