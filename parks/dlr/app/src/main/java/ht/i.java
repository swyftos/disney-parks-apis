package ht;

import android.util.Base64;
import com.disney.wdpro.hawkeye.headless.agt.directive.k;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass;
import com.google.protobuf.n0;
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
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0015\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JJ\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r\"\b\b\u0000\u0010\u0005*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00028\u00000\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\r2\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lht/i;", StringUtils.EMPTY, "<init>", "()V", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "T", StringUtils.EMPTY, "payloadByteArray", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "decodedData", "payloadExtractor", "Lwt/a;", "s", "([BLkotlin/jvm/functions/Function1;)Lwt/a;", "i", "([B)[B", "payload", "j", "([B)Lwt/a;", "b", "a", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class i {

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lht/i$a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", StringUtils.EMPTY, "directiveNameSpace", "<init>", "(Ljava/lang/String;)V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String str) {
            super("Directive couldn't be executed successfully " + str);
            Intrinsics.checkNotNullParameter(str, "directiveNameSpace");
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lht/i$b;", "Ljava/lang/Exception;", "Lkotlin/Exception;", StringUtils.EMPTY, "directiveNameSpace", "<init>", "(Ljava/lang/String;)V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String str) {
            super("Alexa Directive couldn't be parsed: " + str);
            Intrinsics.checkNotNullParameter(str, "directiveNameSpace");
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[com.disney.wdpro.hawkeye.headless.agt.directive.c.values().length];
            try {
                iArr[com.disney.wdpro.hawkeye.headless.agt.directive.c.DISCOVERY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[com.disney.wdpro.hawkeye.headless.agt.directive.e.values().length];
            try {
                iArr2[com.disney.wdpro.hawkeye.headless.agt.directive.e.APP_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.headless.agt.directive.e.BATTERY_STATUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.headless.agt.directive.e.GESTURE_DETECTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.headless.agt.directive.e.HAPTICS_STATUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.headless.agt.directive.e.IN_PARK_EXPERIENCES_STATUS.ordinal()] = 5;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.headless.agt.directive.e.DEVICE_STATUS.ordinal()] = 6;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.headless.agt.directive.e.ASSETS_VERSIONS.ordinal()] = 7;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.headless.agt.directive.e.ACK.ordinal()] = 8;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.headless.agt.directive.e.PARTY_ID.ordinal()] = 9;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.headless.agt.directive.e.BLE_TOKEN_STATUS.ordinal()] = 10;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.headless.agt.directive.e.PERSONALIZED_COLOR.ordinal()] = 11;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.headless.agt.directive.e.SET_BLE_TOKEN.ordinal()] = 12;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.headless.agt.directive.e.GESTURE_ACCESSIBILITY_STATUS.ordinal()] = 13;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.headless.agt.directive.e.SET_GESTURE_ACCESSIBILITY_ACK.ordinal()] = 14;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.headless.agt.directive.e.GET_REDUCED_BRIGHTNESS.ordinal()] = 15;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.headless.agt.directive.e.SET_REDUCED_BRIGHTNESS_ACK.ordinal()] = 16;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.headless.agt.directive.e.GET_LEDS_DISABLED_STATUS.ordinal()] = 17;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.headless.agt.directive.e.SET_DISABLE_LEDS_ACK.ordinal()] = 18;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.headless.agt.directive.e.SET_PERSONALIZED_COLOR.ordinal()] = 19;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.headless.agt.directive.e.INTERACTIVE_WAS_COMPLETED.ordinal()] = 20;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.headless.agt.directive.e.INTERACTIVE_WAS_PROMPTED.ordinal()] = 21;
            } catch (NoSuchFieldError unused22) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[k.values().length];
            try {
                iArr3[k.ALEXA.ordinal()] = 1;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr3[k.CUSTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused24) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    private final byte[] i(byte[] payloadByteArray) {
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
        byte[] bArrDecode = Base64.decode(new JSONObject(new String(payloadByteArray, charset)).optString("data"), 0);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        return bArrDecode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.headless.agt.directive.i.GestureAccessibilityStatus k(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "decodedData");
        return new com.disney.wdpro.hawkeye.headless.agt.directive.i.GestureAccessibilityStatus(Messages.GestureAccessibilityStatusEventPayload.parseFrom(bArr).getEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.headless.agt.directive.i.u l(EnvelopeOuterClass.Envelope envelope, byte[] bArr) throws a {
        Intrinsics.checkNotNullParameter(bArr, "it");
        if (Messages.AckEventPayload.parseFrom(bArr).getSuccess()) {
            return com.disney.wdpro.hawkeye.headless.agt.directive.i.u.INSTANCE;
        }
        String name = envelope.getHeader().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        throw new a(name);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.headless.agt.directive.i.GetReducedBrightnessStatus m(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "decodedData");
        return new com.disney.wdpro.hawkeye.headless.agt.directive.i.GetReducedBrightnessStatus(Messages.ReducedBrightnessEventPayload.parseFrom(bArr).getEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.headless.agt.directive.i.w n(EnvelopeOuterClass.Envelope envelope, byte[] bArr) throws a {
        Intrinsics.checkNotNullParameter(bArr, "decodedData");
        if (Messages.AckEventPayload.parseFrom(bArr).getSuccess()) {
            return com.disney.wdpro.hawkeye.headless.agt.directive.i.w.INSTANCE;
        }
        String name = envelope.getHeader().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        throw new a(name);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.headless.agt.directive.i.GetLedsDisabledStatus o(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "decodedData");
        return new com.disney.wdpro.hawkeye.headless.agt.directive.i.GetLedsDisabledStatus(Messages.DisabledLEDSEventPayload.parseFrom(bArr).getEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.headless.agt.directive.i.t p(EnvelopeOuterClass.Envelope envelope, byte[] bArr) throws a {
        Intrinsics.checkNotNullParameter(bArr, "decodedData");
        if (Messages.AckEventPayload.parseFrom(bArr).getSuccess()) {
            return com.disney.wdpro.hawkeye.headless.agt.directive.i.t.INSTANCE;
        }
        String name = envelope.getHeader().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        throw new a(name);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.headless.agt.directive.i.v q(EnvelopeOuterClass.Envelope envelope, byte[] bArr) throws a {
        Intrinsics.checkNotNullParameter(bArr, "decodedData");
        if (Messages.AckEventPayload.parseFrom(bArr).getSuccess()) {
            return com.disney.wdpro.hawkeye.headless.agt.directive.i.v.INSTANCE;
        }
        String name = envelope.getHeader().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        throw new a(name);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
    public static final com.disney.wdpro.hawkeye.headless.agt.directive.i.InteractiveWasPrompted r(byte[] bArr) throws n0 {
        Intrinsics.checkNotNullParameter(bArr, "decodedData");
        Messages.InteractiveWasPromptedEventPayload from = Messages.InteractiveWasPromptedEventPayload.parseFrom(bArr);
        Intrinsics.checkNotNullExpressionValue(from, "parseFrom(...)");
        return new com.disney.wdpro.hawkeye.headless.agt.directive.i.InteractiveWasPrompted(from);
    }

    private final <T extends com.disney.wdpro.hawkeye.headless.agt.directive.i> wt.a<com.disney.wdpro.hawkeye.headless.agt.directive.i> s(byte[] payloadByteArray, Function1<? super byte[], ? extends T> payloadExtractor) {
        try {
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
            byte[] bArrDecode = Base64.decode(new JSONObject(new String(payloadByteArray, charset)).getString("data"), 0);
            Intrinsics.checkNotNull(bArrDecode);
            return new wt.a.Success(payloadExtractor.invoke(bArrDecode));
        } catch (Exception e) {
            return new wt.a.Failure(e);
        }
    }

    @NotNull
    public final wt.a<com.disney.wdpro.hawkeye.headless.agt.directive.i> j(@NotNull byte[] payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        final EnvelopeOuterClass.Envelope from = EnvelopeOuterClass.Envelope.parseFrom(payload);
        String namespace = from.getHeader().getNamespace();
        Intrinsics.checkNotNullExpressionValue(namespace, "getNamespace(...)");
        String str = (String) CollectionsKt.firstOrNull(StringsKt.split$default(namespace, new char[]{'.'}, false, 0, 6, (Object) null));
        k kVarA = str != null ? k.INSTANCE.a(str) : null;
        String name = from.getHeader().getName();
        if (kVarA == null || name == null || name.length() == 0) {
            String namespace2 = from.getHeader().getNamespace();
            Intrinsics.checkNotNullExpressionValue(namespace2, "getNamespace(...)");
            return new wt.a.Failure(new b(namespace2));
        }
        int i = c.$EnumSwitchMapping$2[kVarA.ordinal()];
        if (i == 1) {
            com.disney.wdpro.hawkeye.headless.agt.directive.c cVarA = com.disney.wdpro.hawkeye.headless.agt.directive.c.INSTANCE.a(name);
            int i2 = cVarA == null ? -1 : c.$EnumSwitchMapping$0[cVarA.ordinal()];
            if (i2 == -1) {
                String namespace3 = from.getHeader().getNamespace();
                Intrinsics.checkNotNullExpressionValue(namespace3, "getNamespace(...)");
                return new wt.a.Failure(new b(namespace3));
            }
            if (i2 != 1) {
                throw new NoWhenBranchMatchedException();
            }
            AlexaDiscovery.DiscoverResponse from2 = AlexaDiscovery.DiscoverResponse.parseFrom(from.getPayload());
            Intrinsics.checkNotNullExpressionValue(from2, "parseFrom(...)");
            return new wt.a.Success(new com.disney.wdpro.hawkeye.headless.agt.directive.i.Discovery(from2));
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        byte[] bArrH = from.getPayload().H();
        com.disney.wdpro.hawkeye.headless.agt.directive.e eVarA = com.disney.wdpro.hawkeye.headless.agt.directive.e.INSTANCE.a(name);
        switch (eVarA != null ? c.$EnumSwitchMapping$1[eVarA.ordinal()] : -1) {
            case -1:
                String namespace4 = from.getHeader().getNamespace();
                Intrinsics.checkNotNullExpressionValue(namespace4, "getNamespace(...)");
                return new wt.a.Failure(new b(namespace4));
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                try {
                    Intrinsics.checkNotNull(bArrH);
                    Charset charset = StandardCharsets.UTF_8;
                    Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
                    Messages.AppIDEventPayload from3 = Messages.AppIDEventPayload.parseFrom(Base64.decode(new JSONObject(new String(bArrH, charset)).optString("data"), 0));
                    LogInstrumentation.d("HADP", "APP_ID directive - appId: " + from3.getAppId() + ", bytes: " + CollectionsKt.joinToString$default(ArraysKt.toList(bArrH), ", ", "[ ", " ]", 0, (CharSequence) null, (Function1) null, 56, (Object) null));
                    Intrinsics.checkNotNull(from3);
                    return new wt.a.Success(new com.disney.wdpro.hawkeye.headless.agt.directive.i.AppId(from3));
                } catch (Exception e) {
                    return new wt.a.Failure(e);
                }
            case 2:
                try {
                    Intrinsics.checkNotNull(bArrH);
                    Messages.BatteryStatusEventPayload from4 = Messages.BatteryStatusEventPayload.parseFrom(i(bArrH));
                    Intrinsics.checkNotNullExpressionValue(from4, "parseFrom(...)");
                    return new wt.a.Success(new com.disney.wdpro.hawkeye.headless.agt.directive.i.BatteryStatus(from4));
                } catch (Exception e2) {
                    return new wt.a.Failure(e2);
                }
            case 3:
                try {
                    Intrinsics.checkNotNull(bArrH);
                    Messages.GestureDetectedEventPayload from5 = Messages.GestureDetectedEventPayload.parseFrom(i(bArrH));
                    Intrinsics.checkNotNullExpressionValue(from5, "parseFrom(...)");
                    return new wt.a.Success(new com.disney.wdpro.hawkeye.headless.agt.directive.i.GestureDetected(from5));
                } catch (Exception e3) {
                    return new wt.a.Failure(e3);
                }
            case 4:
                byte[] bArrH2 = from.getPayload().H();
                try {
                    Intrinsics.checkNotNull(bArrH2);
                    Charset charset2 = StandardCharsets.UTF_8;
                    Intrinsics.checkNotNullExpressionValue(charset2, "UTF_8");
                    Messages.HapticsStatusEventPayload from6 = Messages.HapticsStatusEventPayload.parseFrom(Base64.decode(new JSONObject(new String(bArrH2, charset2)).optString("data"), 0));
                    Intrinsics.checkNotNullExpressionValue(from6, "parseFrom(...)");
                    return new wt.a.Success(new com.disney.wdpro.hawkeye.headless.agt.directive.i.HapticsStatus(from6));
                } catch (Exception e4) {
                    return new wt.a.Failure(e4);
                }
            case 5:
                byte[] bArrH3 = from.getPayload().H();
                try {
                    Intrinsics.checkNotNull(bArrH3);
                    Charset charset3 = StandardCharsets.UTF_8;
                    Intrinsics.checkNotNullExpressionValue(charset3, "UTF_8");
                    Messages.InParkExperiencesStatusEventPayload from7 = Messages.InParkExperiencesStatusEventPayload.parseFrom(Base64.decode(new JSONObject(new String(bArrH3, charset3)).optString("data"), 0));
                    Intrinsics.checkNotNullExpressionValue(from7, "parseFrom(...)");
                    return new wt.a.Success(new com.disney.wdpro.hawkeye.headless.agt.directive.i.InParkExperiencesStatus(from7));
                } catch (Exception e5) {
                    return new wt.a.Failure(e5);
                }
            case 6:
                byte[] bArrH4 = from.getPayload().H();
                try {
                    Intrinsics.checkNotNull(bArrH4);
                    Charset charset4 = StandardCharsets.UTF_8;
                    Intrinsics.checkNotNullExpressionValue(charset4, "UTF_8");
                    Messages.DeviceStatusEventPayload from8 = Messages.DeviceStatusEventPayload.parseFrom(Base64.decode(new JSONObject(new String(bArrH4, charset4)).optString("data"), 0));
                    Intrinsics.checkNotNullExpressionValue(from8, "parseFrom(...)");
                    return new wt.a.Success(new com.disney.wdpro.hawkeye.headless.agt.directive.i.DeviceStatus(from8));
                } catch (Exception e6) {
                    return new wt.a.Failure(e6);
                }
            case 7:
                try {
                    Intrinsics.checkNotNull(bArrH);
                    Charset charset5 = StandardCharsets.UTF_8;
                    Intrinsics.checkNotNullExpressionValue(charset5, "UTF_8");
                    Messages.VersionEventPayload from9 = Messages.VersionEventPayload.parseFrom(Base64.decode(new JSONObject(new String(bArrH, charset5)).getString("data"), 0));
                    Intrinsics.checkNotNullExpressionValue(from9, "parseFrom(...)");
                    return new wt.a.Success(new com.disney.wdpro.hawkeye.headless.agt.directive.i.AssetsVersion(from9));
                } catch (Exception e7) {
                    return new wt.a.Failure(e7);
                }
            case 8:
                try {
                    Intrinsics.checkNotNull(bArrH);
                    Charset charset6 = StandardCharsets.UTF_8;
                    Intrinsics.checkNotNullExpressionValue(charset6, "UTF_8");
                    Messages.AckEventPayload from10 = Messages.AckEventPayload.parseFrom(Base64.decode(new JSONObject(new String(bArrH, charset6)).getString("data"), 0));
                    Intrinsics.checkNotNullExpressionValue(from10, "parseFrom(...)");
                    return new wt.a.Success(new com.disney.wdpro.hawkeye.headless.agt.directive.i.Ack(from10));
                } catch (Exception e8) {
                    return new wt.a.Failure(e8);
                }
            case 9:
                try {
                    Intrinsics.checkNotNull(bArrH);
                    Charset charset7 = StandardCharsets.UTF_8;
                    Intrinsics.checkNotNullExpressionValue(charset7, "UTF_8");
                    Messages.PartyIDEventPayload from11 = Messages.PartyIDEventPayload.parseFrom(Base64.decode(new JSONObject(new String(bArrH, charset7)).getString("data"), 0));
                    Intrinsics.checkNotNullExpressionValue(from11, "parseFrom(...)");
                    return new wt.a.Success(new com.disney.wdpro.hawkeye.headless.agt.directive.i.PartyID(from11));
                } catch (Exception e9) {
                    return new wt.a.Failure(e9);
                }
            case 10:
                try {
                    Intrinsics.checkNotNull(bArrH);
                    Charset charset8 = StandardCharsets.UTF_8;
                    Intrinsics.checkNotNullExpressionValue(charset8, "UTF_8");
                    Messages.BLETokensStatusEventPayload from12 = Messages.BLETokensStatusEventPayload.parseFrom(Base64.decode(new JSONObject(new String(bArrH, charset8)).getString("data"), 0));
                    Intrinsics.checkNotNullExpressionValue(from12, "parseFrom(...)");
                    return new wt.a.Success(new com.disney.wdpro.hawkeye.headless.agt.directive.i.GetBleTokenStatus(from12));
                } catch (Exception e10) {
                    return new wt.a.Failure(e10);
                }
            case 11:
                try {
                    Intrinsics.checkNotNull(bArrH);
                    Charset charset9 = StandardCharsets.UTF_8;
                    Intrinsics.checkNotNullExpressionValue(charset9, "UTF_8");
                    Messages.PersonalizedColorEventPayload from13 = Messages.PersonalizedColorEventPayload.parseFrom(Base64.decode(new JSONObject(new String(bArrH, charset9)).getString("data"), 0));
                    Intrinsics.checkNotNullExpressionValue(from13, "parseFrom(...)");
                    return new wt.a.Success(new com.disney.wdpro.hawkeye.headless.agt.directive.i.PersonalizedColor(from13));
                } catch (Exception e11) {
                    return new wt.a.Failure(e11);
                }
            case 12:
                try {
                    Intrinsics.checkNotNull(bArrH);
                    Charset charset10 = StandardCharsets.UTF_8;
                    Intrinsics.checkNotNullExpressionValue(charset10, "UTF_8");
                    return new wt.a.Success(new com.disney.wdpro.hawkeye.headless.agt.directive.i.SetBleTokenAck(Messages.AckEventPayload.parseFrom(Base64.decode(new JSONObject(new String(bArrH, charset10)).getString("data"), 0)).getSuccess()));
                } catch (Exception e12) {
                    return new wt.a.Failure(e12);
                }
            case 13:
                Intrinsics.checkNotNull(bArrH);
                return s(bArrH, new Function1() { // from class: ht.a
                    public final Object invoke(Object obj) {
                        return i.k((byte[]) obj);
                    }
                });
            case 14:
                Intrinsics.checkNotNull(bArrH);
                return s(bArrH, new Function1() { // from class: ht.b
                    public final Object invoke(Object obj) {
                        return i.l(from, (byte[]) obj);
                    }
                });
            case 15:
                Intrinsics.checkNotNull(bArrH);
                return s(bArrH, new Function1() { // from class: ht.c
                    public final Object invoke(Object obj) {
                        return i.m((byte[]) obj);
                    }
                });
            case 16:
                Intrinsics.checkNotNull(bArrH);
                return s(bArrH, new Function1() { // from class: ht.d
                    public final Object invoke(Object obj) {
                        return i.n(from, (byte[]) obj);
                    }
                });
            case 17:
                Intrinsics.checkNotNull(bArrH);
                return s(bArrH, new Function1() { // from class: ht.e
                    public final Object invoke(Object obj) {
                        return i.o((byte[]) obj);
                    }
                });
            case 18:
                Intrinsics.checkNotNull(bArrH);
                return s(bArrH, new Function1() { // from class: ht.f
                    public final Object invoke(Object obj) {
                        return i.p(from, (byte[]) obj);
                    }
                });
            case TEMPERATURE_VALUE_OUT_OF_RANGE_VALUE:
                Intrinsics.checkNotNull(bArrH);
                return s(bArrH, new Function1() { // from class: ht.g
                    public final Object invoke(Object obj) {
                        return i.q(from, (byte[]) obj);
                    }
                });
            case 20:
                return new wt.a.Success(new com.disney.wdpro.hawkeye.headless.agt.directive.i.InteractiveWasCompleted(null));
            case 21:
                Intrinsics.checkNotNull(bArrH);
                return s(bArrH, new Function1() { // from class: ht.h
                    public final Object invoke(Object obj) {
                        return i.r((byte[]) obj);
                    }
                });
        }
    }
}
