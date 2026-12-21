package com.twilio.twilsock.client;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Required;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LinkedHashSetSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: TwilsockProtocol.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 -2\u00020\u0001:\u0002,-BM\b\u0011\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\u0010\b\u0001\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fB/\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\u0002\u0010\rJ\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\tHÆ\u0003J7\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001J&\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*HÁ\u0001¢\u0006\u0002\b+R\"\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0019\u0010\u0017¨\u0006."}, d2 = {"Lcom/twilio/twilsock/client/InitRegistration;", "", "seen1", "", "productId", "", AnalyticsAttribute.TYPE_ATTRIBUTE, "notificationProtocolVersion", "messageTypes", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;ILjava/util/Set;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/Set;)V", "getMessageTypes$annotations", "()V", "getMessageTypes", "()Ljava/util/Set;", "getNotificationProtocolVersion$annotations", "getNotificationProtocolVersion", "()I", "getProductId$annotations", "getProductId", "()Ljava/lang/String;", "getType$annotations", "getType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$twilsock_release", "$serializer", "Companion", "twilsock_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@Serializable
public final /* data */ class InitRegistration {
    private final Set<String> messageTypes;
    private final int notificationProtocolVersion;
    private final String productId;
    private final String type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    private static final KSerializer<Object>[] $childSerializers = {null, null, null, new LinkedHashSetSerializer<>(StringSerializer.INSTANCE)};

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InitRegistration copy$default(InitRegistration initRegistration, String str, String str2, int i, Set set, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = initRegistration.productId;
        }
        if ((i2 & 2) != 0) {
            str2 = initRegistration.type;
        }
        if ((i2 & 4) != 0) {
            i = initRegistration.notificationProtocolVersion;
        }
        if ((i2 & 8) != 0) {
            set = initRegistration.messageTypes;
        }
        return initRegistration.copy(str, str2, i, set);
    }

    @SerialName("message_types")
    public static /* synthetic */ void getMessageTypes$annotations() {
    }

    @SerialName("notification_protocol_version")
    @Required
    public static /* synthetic */ void getNotificationProtocolVersion$annotations() {
    }

    @SerialName("product")
    public static /* synthetic */ void getProductId$annotations() {
    }

    @SerialName(AnalyticsAttribute.TYPE_ATTRIBUTE)
    @Required
    public static /* synthetic */ void getType$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getNotificationProtocolVersion() {
        return this.notificationProtocolVersion;
    }

    public final Set<String> component4() {
        return this.messageTypes;
    }

    public final InitRegistration copy(String productId, String type, int notificationProtocolVersion, Set<String> messageTypes) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(type, AnalyticsAttribute.TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(messageTypes, "messageTypes");
        return new InitRegistration(productId, type, notificationProtocolVersion, messageTypes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InitRegistration)) {
            return false;
        }
        InitRegistration initRegistration = (InitRegistration) other;
        return Intrinsics.areEqual(this.productId, initRegistration.productId) && Intrinsics.areEqual(this.type, initRegistration.type) && this.notificationProtocolVersion == initRegistration.notificationProtocolVersion && Intrinsics.areEqual(this.messageTypes, initRegistration.messageTypes);
    }

    public int hashCode() {
        return (((((this.productId.hashCode() * 31) + this.type.hashCode()) * 31) + Integer.hashCode(this.notificationProtocolVersion)) * 31) + this.messageTypes.hashCode();
    }

    public String toString() {
        return "InitRegistration(productId=" + this.productId + ", type=" + this.type + ", notificationProtocolVersion=" + this.notificationProtocolVersion + ", messageTypes=" + this.messageTypes + ')';
    }

    /* JADX INFO: compiled from: TwilsockProtocol.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/twilio/twilsock/client/InitRegistration$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/twilio/twilsock/client/InitRegistration;", "twilsock_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<InitRegistration> serializer() {
            return InitRegistration$$serializer.INSTANCE;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ InitRegistration(int i, @SerialName("product") String str, @SerialName(AnalyticsAttribute.TYPE_ATTRIBUTE) @Required String str2, @SerialName("notification_protocol_version") @Required int i2, @SerialName("message_types") Set set, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, InitRegistration$$serializer.INSTANCE.getDescriptor());
        }
        this.productId = str;
        this.type = str2;
        this.notificationProtocolVersion = i2;
        this.messageTypes = set;
    }

    public InitRegistration(String str, String str2, int i, Set<String> set) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(str2, AnalyticsAttribute.TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(set, "messageTypes");
        this.productId = str;
        this.type = str2;
        this.notificationProtocolVersion = i;
        this.messageTypes = set;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$twilsock_release(InitRegistration self, CompositeEncoder output, SerialDescriptor serialDesc) {
        SerializationStrategy[] serializationStrategyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.productId);
        output.encodeStringElement(serialDesc, 1, self.type);
        output.encodeIntElement(serialDesc, 2, self.notificationProtocolVersion);
        output.encodeSerializableElement(serialDesc, 3, serializationStrategyArr[3], self.messageTypes);
    }

    public final String getProductId() {
        return this.productId;
    }

    public /* synthetic */ InitRegistration(String str, String str2, int i, Set set, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? "ers" : str2, (i2 & 4) != 0 ? 4 : i, set);
    }

    public final String getType() {
        return this.type;
    }

    public final int getNotificationProtocolVersion() {
        return this.notificationProtocolVersion;
    }

    public final Set<String> getMessageTypes() {
        return this.messageTypes;
    }
}
