package com.disney.wdpro.hawkeye.headless.agt.packets.deserialization.directive;

import android.util.Base64;
import com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTAlexaDirectiveResponseDescriptor;
import com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTCustomDirectiveResponseDescriptor;
import com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponse;
import com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectivesNamespacePrefix;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: HawkeyeAlexaDirectiveParser.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u0004JC\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\"\b\b\u0000\u0010\u000b*\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u0002H\u000b0\rH\u0002¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/packets/deserialization/directive/HawkeyeAlexaDirectiveParser;", "", "()V", "customDirectiveDecoding", "", "payloadByteArray", "parse", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "payload", "tryToExtractPayload", "T", "payloadExtractor", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "decodedData", "HawkeyeDirectiveSetFailedException", "HawkeyeUnableToParseDirectiveResponseException", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class HawkeyeAlexaDirectiveParser {

    /* JADX INFO: compiled from: HawkeyeAlexaDirectiveParser.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[HawkeyeAGTAlexaDirectiveResponseDescriptor.values().length];
            try {
                iArr[HawkeyeAGTAlexaDirectiveResponseDescriptor.DISCOVERY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[HawkeyeAGTCustomDirectiveResponseDescriptor.values().length];
            try {
                iArr2[HawkeyeAGTCustomDirectiveResponseDescriptor.APP_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[HawkeyeAGTCustomDirectiveResponseDescriptor.BATTERY_STATUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[HawkeyeAGTCustomDirectiveResponseDescriptor.GESTURE_DETECTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[HawkeyeAGTCustomDirectiveResponseDescriptor.HAPTICS_STATUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[HawkeyeAGTCustomDirectiveResponseDescriptor.IN_PARK_EXPERIENCES_STATUS.ordinal()] = 5;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[HawkeyeAGTCustomDirectiveResponseDescriptor.DEVICE_STATUS.ordinal()] = 6;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[HawkeyeAGTCustomDirectiveResponseDescriptor.ASSETS_VERSIONS.ordinal()] = 7;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[HawkeyeAGTCustomDirectiveResponseDescriptor.ACK.ordinal()] = 8;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[HawkeyeAGTCustomDirectiveResponseDescriptor.PARTY_ID.ordinal()] = 9;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[HawkeyeAGTCustomDirectiveResponseDescriptor.BLE_TOKEN_STATUS.ordinal()] = 10;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[HawkeyeAGTCustomDirectiveResponseDescriptor.PERSONALIZED_COLOR.ordinal()] = 11;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[HawkeyeAGTCustomDirectiveResponseDescriptor.SET_BLE_TOKEN.ordinal()] = 12;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[HawkeyeAGTCustomDirectiveResponseDescriptor.GESTURE_ACCESSIBILITY_STATUS.ordinal()] = 13;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[HawkeyeAGTCustomDirectiveResponseDescriptor.SET_GESTURE_ACCESSIBILITY_ACK.ordinal()] = 14;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[HawkeyeAGTCustomDirectiveResponseDescriptor.GET_REDUCED_BRIGHTNESS.ordinal()] = 15;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[HawkeyeAGTCustomDirectiveResponseDescriptor.SET_REDUCED_BRIGHTNESS_ACK.ordinal()] = 16;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[HawkeyeAGTCustomDirectiveResponseDescriptor.GET_LEDS_DISABLED_STATUS.ordinal()] = 17;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[HawkeyeAGTCustomDirectiveResponseDescriptor.SET_DISABLE_LEDS_ACK.ordinal()] = 18;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[HawkeyeAGTCustomDirectiveResponseDescriptor.SET_PERSONALIZED_COLOR.ordinal()] = 19;
            } catch (NoSuchFieldError unused20) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[HawkeyeAGTDirectivesNamespacePrefix.values().length];
            try {
                iArr3[HawkeyeAGTDirectivesNamespacePrefix.ALEXA.ordinal()] = 1;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr3[HawkeyeAGTDirectivesNamespacePrefix.CUSTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused22) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public final HawkeyeResult<HawkeyeAGTDirectiveResponse> parse(byte[] payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        final EnvelopeOuterClass.Envelope from = EnvelopeOuterClass.Envelope.parseFrom(payload);
        String namespace = from.getHeader().getNamespace();
        Intrinsics.checkNotNullExpressionValue(namespace, "envelope.header.namespace");
        String str = (String) CollectionsKt.firstOrNull(StringsKt.split$default(namespace, new char[]{'.'}, false, 0, 6, (Object) null));
        HawkeyeAGTDirectivesNamespacePrefix hawkeyeAGTDirectivesNamespacePrefixMatchForName = str != null ? HawkeyeAGTDirectivesNamespacePrefix.INSTANCE.matchForName(str) : null;
        String directiveName = from.getHeader().getName();
        if (hawkeyeAGTDirectivesNamespacePrefixMatchForName == null || directiveName == null || directiveName.length() == 0) {
            String namespace2 = from.getHeader().getNamespace();
            Intrinsics.checkNotNullExpressionValue(namespace2, "envelope.header.namespace");
            return new HawkeyeResult.Failure(new HawkeyeUnableToParseDirectiveResponseException(namespace2));
        }
        int i = WhenMappings.$EnumSwitchMapping$2[hawkeyeAGTDirectivesNamespacePrefixMatchForName.ordinal()];
        if (i == 1) {
            HawkeyeAGTAlexaDirectiveResponseDescriptor.Companion companion = HawkeyeAGTAlexaDirectiveResponseDescriptor.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(directiveName, "directiveName");
            HawkeyeAGTAlexaDirectiveResponseDescriptor hawkeyeAGTAlexaDirectiveResponseDescriptorMatchForName = companion.matchForName(directiveName);
            int i2 = hawkeyeAGTAlexaDirectiveResponseDescriptorMatchForName == null ? -1 : WhenMappings.$EnumSwitchMapping$0[hawkeyeAGTAlexaDirectiveResponseDescriptorMatchForName.ordinal()];
            if (i2 == -1) {
                String namespace3 = from.getHeader().getNamespace();
                Intrinsics.checkNotNullExpressionValue(namespace3, "envelope.header.namespace");
                return new HawkeyeResult.Failure(new HawkeyeUnableToParseDirectiveResponseException(namespace3));
            }
            if (i2 == 1) {
                AlexaDiscovery.DiscoverResponse from2 = AlexaDiscovery.DiscoverResponse.parseFrom(from.getPayload());
                Intrinsics.checkNotNullExpressionValue(from2, "parseFrom(envelope.payload)");
                return new HawkeyeResult.Success(new HawkeyeAGTDirectiveResponse.Discovery(from2));
            }
            throw new NoWhenBranchMatchedException();
        }
        if (i == 2) {
            byte[] payloadByteArray = from.getPayload().toByteArray();
            HawkeyeAGTCustomDirectiveResponseDescriptor.Companion companion2 = HawkeyeAGTCustomDirectiveResponseDescriptor.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(directiveName, "directiveName");
            HawkeyeAGTCustomDirectiveResponseDescriptor hawkeyeAGTCustomDirectiveResponseDescriptorMatchForName = companion2.matchForName(directiveName);
            switch (hawkeyeAGTCustomDirectiveResponseDescriptorMatchForName != null ? WhenMappings.$EnumSwitchMapping$1[hawkeyeAGTCustomDirectiveResponseDescriptorMatchForName.ordinal()] : -1) {
                case -1:
                    String namespace4 = from.getHeader().getNamespace();
                    Intrinsics.checkNotNullExpressionValue(namespace4, "envelope.header.namespace");
                    return new HawkeyeResult.Failure(new HawkeyeUnableToParseDirectiveResponseException(namespace4));
                case 0:
                default:
                    throw new NoWhenBranchMatchedException();
                case 1:
                    try {
                        Intrinsics.checkNotNullExpressionValue(payloadByteArray, "payloadByteArray");
                        Charset UTF_8 = StandardCharsets.UTF_8;
                        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                        Messages.AppIDEventPayload appIDEventPayload = Messages.AppIDEventPayload.parseFrom(Base64.decode(new JSONObject(new String(payloadByteArray, UTF_8)).optString("data"), 0));
                        LogInstrumentation.d("HADP", "APP_ID directive - appId: " + appIDEventPayload.getAppId() + ", bytes: " + CollectionsKt.joinToString$default(ArraysKt.toList(payloadByteArray), ", ", "[ ", " ]", 0, null, null, 56, null));
                        Intrinsics.checkNotNullExpressionValue(appIDEventPayload, "appIDEventPayload");
                        return new HawkeyeResult.Success(new HawkeyeAGTDirectiveResponse.AppId(appIDEventPayload));
                    } catch (Exception e) {
                        return new HawkeyeResult.Failure(e);
                    }
                case 2:
                    try {
                        Intrinsics.checkNotNullExpressionValue(payloadByteArray, "payloadByteArray");
                        Messages.BatteryStatusEventPayload from3 = Messages.BatteryStatusEventPayload.parseFrom(customDirectiveDecoding(payloadByteArray));
                        Intrinsics.checkNotNullExpressionValue(from3, "parseFrom(batteryInfoByteArray)");
                        return new HawkeyeResult.Success(new HawkeyeAGTDirectiveResponse.BatteryStatus(from3));
                    } catch (Exception e2) {
                        return new HawkeyeResult.Failure(e2);
                    }
                case 3:
                    try {
                        Intrinsics.checkNotNullExpressionValue(payloadByteArray, "payloadByteArray");
                        Messages.GestureDetectedEventPayload from4 = Messages.GestureDetectedEventPayload.parseFrom(customDirectiveDecoding(payloadByteArray));
                        Intrinsics.checkNotNullExpressionValue(from4, "parseFrom(gestureBytes)");
                        return new HawkeyeResult.Success(new HawkeyeAGTDirectiveResponse.GestureDetected(from4));
                    } catch (Exception e3) {
                        return new HawkeyeResult.Failure(e3);
                    }
                case 4:
                    byte[] payloadByteArray2 = from.getPayload().toByteArray();
                    try {
                        Intrinsics.checkNotNullExpressionValue(payloadByteArray2, "payloadByteArray");
                        Charset UTF_9 = StandardCharsets.UTF_8;
                        Intrinsics.checkNotNullExpressionValue(UTF_9, "UTF_8");
                        Messages.HapticsStatusEventPayload from5 = Messages.HapticsStatusEventPayload.parseFrom(Base64.decode(new JSONObject(new String(payloadByteArray2, UTF_9)).optString("data"), 0));
                        Intrinsics.checkNotNullExpressionValue(from5, "parseFrom(hapticsInfoByteArray)");
                        return new HawkeyeResult.Success(new HawkeyeAGTDirectiveResponse.HapticsStatus(from5));
                    } catch (Exception e4) {
                        return new HawkeyeResult.Failure(e4);
                    }
                case 5:
                    byte[] payloadByteArray3 = from.getPayload().toByteArray();
                    try {
                        Intrinsics.checkNotNullExpressionValue(payloadByteArray3, "payloadByteArray");
                        Charset UTF_10 = StandardCharsets.UTF_8;
                        Intrinsics.checkNotNullExpressionValue(UTF_10, "UTF_8");
                        Messages.InParkExperiencesStatusEventPayload from6 = Messages.InParkExperiencesStatusEventPayload.parseFrom(Base64.decode(new JSONObject(new String(payloadByteArray3, UTF_10)).optString("data"), 0));
                        Intrinsics.checkNotNullExpressionValue(from6, "parseFrom(\n             …                        )");
                        return new HawkeyeResult.Success(new HawkeyeAGTDirectiveResponse.InParkExperiencesStatus(from6));
                    } catch (Exception e5) {
                        return new HawkeyeResult.Failure(e5);
                    }
                case 6:
                    byte[] payloadByteArray4 = from.getPayload().toByteArray();
                    try {
                        Intrinsics.checkNotNullExpressionValue(payloadByteArray4, "payloadByteArray");
                        Charset UTF_11 = StandardCharsets.UTF_8;
                        Intrinsics.checkNotNullExpressionValue(UTF_11, "UTF_8");
                        Messages.DeviceStatusEventPayload from7 = Messages.DeviceStatusEventPayload.parseFrom(Base64.decode(new JSONObject(new String(payloadByteArray4, UTF_11)).optString("data"), 0));
                        Intrinsics.checkNotNullExpressionValue(from7, "parseFrom(deviceStatusByteArray)");
                        return new HawkeyeResult.Success(new HawkeyeAGTDirectiveResponse.DeviceStatus(from7));
                    } catch (Exception e6) {
                        return new HawkeyeResult.Failure(e6);
                    }
                case 7:
                    try {
                        Intrinsics.checkNotNullExpressionValue(payloadByteArray, "payloadByteArray");
                        Charset UTF_12 = StandardCharsets.UTF_8;
                        Intrinsics.checkNotNullExpressionValue(UTF_12, "UTF_8");
                        Messages.VersionEventPayload from8 = Messages.VersionEventPayload.parseFrom(Base64.decode(new JSONObject(new String(payloadByteArray, UTF_12)).getString("data"), 0));
                        Intrinsics.checkNotNullExpressionValue(from8, "parseFrom(assetsVersions)");
                        return new HawkeyeResult.Success(new HawkeyeAGTDirectiveResponse.AssetsVersion(from8));
                    } catch (Exception e7) {
                        return new HawkeyeResult.Failure(e7);
                    }
                case 8:
                    try {
                        Intrinsics.checkNotNullExpressionValue(payloadByteArray, "payloadByteArray");
                        Charset UTF_13 = StandardCharsets.UTF_8;
                        Intrinsics.checkNotNullExpressionValue(UTF_13, "UTF_8");
                        Messages.AckEventPayload from9 = Messages.AckEventPayload.parseFrom(Base64.decode(new JSONObject(new String(payloadByteArray, UTF_13)).getString("data"), 0));
                        Intrinsics.checkNotNullExpressionValue(from9, "parseFrom(ack)");
                        return new HawkeyeResult.Success(new HawkeyeAGTDirectiveResponse.Ack(from9));
                    } catch (Exception e8) {
                        return new HawkeyeResult.Failure(e8);
                    }
                case 9:
                    try {
                        Intrinsics.checkNotNullExpressionValue(payloadByteArray, "payloadByteArray");
                        Charset UTF_14 = StandardCharsets.UTF_8;
                        Intrinsics.checkNotNullExpressionValue(UTF_14, "UTF_8");
                        Messages.PartyIDEventPayload from10 = Messages.PartyIDEventPayload.parseFrom(Base64.decode(new JSONObject(new String(payloadByteArray, UTF_14)).getString("data"), 0));
                        Intrinsics.checkNotNullExpressionValue(from10, "parseFrom(partyId)");
                        return new HawkeyeResult.Success(new HawkeyeAGTDirectiveResponse.PartyID(from10));
                    } catch (Exception e9) {
                        return new HawkeyeResult.Failure(e9);
                    }
                case 10:
                    try {
                        Intrinsics.checkNotNullExpressionValue(payloadByteArray, "payloadByteArray");
                        Charset UTF_15 = StandardCharsets.UTF_8;
                        Intrinsics.checkNotNullExpressionValue(UTF_15, "UTF_8");
                        Messages.BLETokensStatusEventPayload from11 = Messages.BLETokensStatusEventPayload.parseFrom(Base64.decode(new JSONObject(new String(payloadByteArray, UTF_15)).getString("data"), 0));
                        Intrinsics.checkNotNullExpressionValue(from11, "parseFrom(bleTokenStatus)");
                        return new HawkeyeResult.Success(new HawkeyeAGTDirectiveResponse.GetBleTokenStatus(from11));
                    } catch (Exception e10) {
                        return new HawkeyeResult.Failure(e10);
                    }
                case 11:
                    try {
                        Intrinsics.checkNotNullExpressionValue(payloadByteArray, "payloadByteArray");
                        Charset UTF_16 = StandardCharsets.UTF_8;
                        Intrinsics.checkNotNullExpressionValue(UTF_16, "UTF_8");
                        Messages.PersonalizedColorEventPayload from12 = Messages.PersonalizedColorEventPayload.parseFrom(Base64.decode(new JSONObject(new String(payloadByteArray, UTF_16)).getString("data"), 0));
                        Intrinsics.checkNotNullExpressionValue(from12, "parseFrom(personalizedColor)");
                        return new HawkeyeResult.Success(new HawkeyeAGTDirectiveResponse.PersonalizedColor(from12));
                    } catch (Exception e11) {
                        return new HawkeyeResult.Failure(e11);
                    }
                case 12:
                    try {
                        Intrinsics.checkNotNullExpressionValue(payloadByteArray, "payloadByteArray");
                        Charset UTF_17 = StandardCharsets.UTF_8;
                        Intrinsics.checkNotNullExpressionValue(UTF_17, "UTF_8");
                        return new HawkeyeResult.Success(new HawkeyeAGTDirectiveResponse.SetBleTokenAck(Messages.AckEventPayload.parseFrom(Base64.decode(new JSONObject(new String(payloadByteArray, UTF_17)).getString("data"), 0)).getSuccess()));
                    } catch (Exception e12) {
                        return new HawkeyeResult.Failure(e12);
                    }
                case 13:
                    Intrinsics.checkNotNullExpressionValue(payloadByteArray, "payloadByteArray");
                    return tryToExtractPayload(payloadByteArray, new Function1<byte[], HawkeyeAGTDirectiveResponse.GestureAccessibilityStatus>() { // from class: com.disney.wdpro.hawkeye.headless.agt.packets.deserialization.directive.HawkeyeAlexaDirectiveParser.parse.1
                        @Override // kotlin.jvm.functions.Function1
                        public final HawkeyeAGTDirectiveResponse.GestureAccessibilityStatus invoke(byte[] decodedData) {
                            Intrinsics.checkNotNullParameter(decodedData, "decodedData");
                            return new HawkeyeAGTDirectiveResponse.GestureAccessibilityStatus(Messages.GestureAccessibilityStatusEventPayload.parseFrom(decodedData).getEnabled());
                        }
                    });
                case 14:
                    Intrinsics.checkNotNullExpressionValue(payloadByteArray, "payloadByteArray");
                    return tryToExtractPayload(payloadByteArray, new Function1<byte[], HawkeyeAGTDirectiveResponse.SetGestureAccessibilityAck>() { // from class: com.disney.wdpro.hawkeye.headless.agt.packets.deserialization.directive.HawkeyeAlexaDirectiveParser.parse.2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final HawkeyeAGTDirectiveResponse.SetGestureAccessibilityAck invoke(byte[] it) throws HawkeyeDirectiveSetFailedException {
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (!Messages.AckEventPayload.parseFrom(it).getSuccess()) {
                                String name = from.getHeader().getName();
                                Intrinsics.checkNotNullExpressionValue(name, "envelope.header.name");
                                throw new HawkeyeDirectiveSetFailedException(name);
                            }
                            return HawkeyeAGTDirectiveResponse.SetGestureAccessibilityAck.INSTANCE;
                        }
                    });
                case 15:
                    Intrinsics.checkNotNullExpressionValue(payloadByteArray, "payloadByteArray");
                    return tryToExtractPayload(payloadByteArray, new Function1<byte[], HawkeyeAGTDirectiveResponse.GetReducedBrightnessStatus>() { // from class: com.disney.wdpro.hawkeye.headless.agt.packets.deserialization.directive.HawkeyeAlexaDirectiveParser.parse.3
                        @Override // kotlin.jvm.functions.Function1
                        public final HawkeyeAGTDirectiveResponse.GetReducedBrightnessStatus invoke(byte[] decodedData) {
                            Intrinsics.checkNotNullParameter(decodedData, "decodedData");
                            return new HawkeyeAGTDirectiveResponse.GetReducedBrightnessStatus(Messages.ReducedBrightnessEventPayload.parseFrom(decodedData).getEnabled());
                        }
                    });
                case 16:
                    Intrinsics.checkNotNullExpressionValue(payloadByteArray, "payloadByteArray");
                    return tryToExtractPayload(payloadByteArray, new Function1<byte[], HawkeyeAGTDirectiveResponse.SetReducedBrightnessAck>() { // from class: com.disney.wdpro.hawkeye.headless.agt.packets.deserialization.directive.HawkeyeAlexaDirectiveParser.parse.4
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final HawkeyeAGTDirectiveResponse.SetReducedBrightnessAck invoke(byte[] decodedData) throws HawkeyeDirectiveSetFailedException {
                            Intrinsics.checkNotNullParameter(decodedData, "decodedData");
                            if (!Messages.AckEventPayload.parseFrom(decodedData).getSuccess()) {
                                String name = from.getHeader().getName();
                                Intrinsics.checkNotNullExpressionValue(name, "envelope.header.name");
                                throw new HawkeyeDirectiveSetFailedException(name);
                            }
                            return HawkeyeAGTDirectiveResponse.SetReducedBrightnessAck.INSTANCE;
                        }
                    });
                case 17:
                    Intrinsics.checkNotNullExpressionValue(payloadByteArray, "payloadByteArray");
                    return tryToExtractPayload(payloadByteArray, new Function1<byte[], HawkeyeAGTDirectiveResponse.GetLedsDisabledStatus>() { // from class: com.disney.wdpro.hawkeye.headless.agt.packets.deserialization.directive.HawkeyeAlexaDirectiveParser.parse.5
                        @Override // kotlin.jvm.functions.Function1
                        public final HawkeyeAGTDirectiveResponse.GetLedsDisabledStatus invoke(byte[] decodedData) {
                            Intrinsics.checkNotNullParameter(decodedData, "decodedData");
                            return new HawkeyeAGTDirectiveResponse.GetLedsDisabledStatus(Messages.DisabledLEDSEventPayload.parseFrom(decodedData).getEnabled());
                        }
                    });
                case 18:
                    Intrinsics.checkNotNullExpressionValue(payloadByteArray, "payloadByteArray");
                    return tryToExtractPayload(payloadByteArray, new Function1<byte[], HawkeyeAGTDirectiveResponse.SetDisableLedsAck>() { // from class: com.disney.wdpro.hawkeye.headless.agt.packets.deserialization.directive.HawkeyeAlexaDirectiveParser.parse.6
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final HawkeyeAGTDirectiveResponse.SetDisableLedsAck invoke(byte[] decodedData) throws HawkeyeDirectiveSetFailedException {
                            Intrinsics.checkNotNullParameter(decodedData, "decodedData");
                            if (!Messages.AckEventPayload.parseFrom(decodedData).getSuccess()) {
                                String name = from.getHeader().getName();
                                Intrinsics.checkNotNullExpressionValue(name, "envelope.header.name");
                                throw new HawkeyeDirectiveSetFailedException(name);
                            }
                            return HawkeyeAGTDirectiveResponse.SetDisableLedsAck.INSTANCE;
                        }
                    });
                case TEMPERATURE_VALUE_OUT_OF_RANGE_VALUE:
                    Intrinsics.checkNotNullExpressionValue(payloadByteArray, "payloadByteArray");
                    return tryToExtractPayload(payloadByteArray, new Function1<byte[], HawkeyeAGTDirectiveResponse.SetPersonalizedColorAck>() { // from class: com.disney.wdpro.hawkeye.headless.agt.packets.deserialization.directive.HawkeyeAlexaDirectiveParser.parse.7
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final HawkeyeAGTDirectiveResponse.SetPersonalizedColorAck invoke(byte[] decodedData) throws HawkeyeDirectiveSetFailedException {
                            Intrinsics.checkNotNullParameter(decodedData, "decodedData");
                            if (!Messages.AckEventPayload.parseFrom(decodedData).getSuccess()) {
                                String name = from.getHeader().getName();
                                Intrinsics.checkNotNullExpressionValue(name, "envelope.header.name");
                                throw new HawkeyeDirectiveSetFailedException(name);
                            }
                            return HawkeyeAGTDirectiveResponse.SetPersonalizedColorAck.INSTANCE;
                        }
                    });
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    private final <T extends HawkeyeAGTDirectiveResponse> HawkeyeResult<HawkeyeAGTDirectiveResponse> tryToExtractPayload(byte[] payloadByteArray, Function1<? super byte[], ? extends T> payloadExtractor) {
        try {
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            Object decodedByteArray = Base64.decode(new JSONObject(new String(payloadByteArray, UTF_8)).getString("data"), 0);
            Intrinsics.checkNotNullExpressionValue(decodedByteArray, "decodedByteArray");
            return new HawkeyeResult.Success(payloadExtractor.invoke(decodedByteArray));
        } catch (Exception e) {
            return new HawkeyeResult.Failure(e);
        }
    }

    private final byte[] customDirectiveDecoding(byte[] payloadByteArray) {
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        byte[] bArrDecode = Base64.decode(new JSONObject(new String(payloadByteArray, UTF_8)).optString("data"), 0);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(jsonData.optString(\"data\"), Base64.DEFAULT)");
        return bArrDecode;
    }

    /* JADX INFO: compiled from: HawkeyeAlexaDirectiveParser.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/packets/deserialization/directive/HawkeyeAlexaDirectiveParser$HawkeyeUnableToParseDirectiveResponseException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "directiveNameSpace", "", "(Ljava/lang/String;)V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class HawkeyeUnableToParseDirectiveResponseException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HawkeyeUnableToParseDirectiveResponseException(String directiveNameSpace) {
            super("Alexa Directive couldn't be parsed: " + directiveNameSpace);
            Intrinsics.checkNotNullParameter(directiveNameSpace, "directiveNameSpace");
        }
    }

    /* JADX INFO: compiled from: HawkeyeAlexaDirectiveParser.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/packets/deserialization/directive/HawkeyeAlexaDirectiveParser$HawkeyeDirectiveSetFailedException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "directiveNameSpace", "", "(Ljava/lang/String;)V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class HawkeyeDirectiveSetFailedException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HawkeyeDirectiveSetFailedException(String directiveNameSpace) {
            super("Directive couldn't be executed successfully " + directiveNameSpace);
            Intrinsics.checkNotNullParameter(directiveNameSpace, "directiveNameSpace");
        }
    }
}
