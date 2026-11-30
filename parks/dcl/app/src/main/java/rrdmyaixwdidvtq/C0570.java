package rrdmyaixwdidvtq;

import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.ByteArraySerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ψξψξψξψ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001:\u0002/0B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nBM\b\u0017\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0017J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0017JF\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ(\u0010&\u001a\u00020%2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#HÇ\u0001¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b*\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b+\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b.\u0010\u001a¨\u00061"}, d2 = {"Lcom/inmobile/sse/core/InitParams;", "", "", "accountGuid", "", "serverEncryptionPubKey", "serverSigningPubKey", "applicationId", "advertisingId", "<init>", "(Ljava/lang/String;[B[BLjava/lang/String;Ljava/lang/String;)V", "", "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;[B[BLjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "component1", "component2", "()[B", "component3", "component4", "component5", "copy", "(Ljava/lang/String;[B[BLjava/lang/String;Ljava/lang/String;)Lcom/inmobile/sse/core/InitParams;", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self", "(Lcom/inmobile/sse/core/InitParams;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "Ljava/lang/String;", "getAccountGuid", "getAdvertisingId", "getApplicationId", "[B", "getServerEncryptionPubKey", "getServerSigningPubKey", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
public final /* data */ class C0570 {

    /* JADX INFO: renamed from: ъъ044Aъъ044A044A, reason: contains not printable characters */
    public static final C0571 f4015044A044A044A;

    /* JADX INFO: renamed from: Ѿ047EѾѾѾѾ047E, reason: contains not printable characters */
    public static int f4016047E047E = 1;

    /* JADX INFO: renamed from: ѾѾ047E047E047E047EѾ, reason: contains not printable characters */
    public static int f4017047E047E047E047E = 2;

    /* JADX INFO: renamed from: ѾѾѾ047E047E047EѾ, reason: contains not printable characters */
    public static int f4018047E047E047E = 41;

    /* JADX INFO: renamed from: ѾѾѾѾѾѾ047E, reason: contains not printable characters */
    public static int f4019047E;

    /* JADX INFO: renamed from: ъ044A044A044Aъ044A044A, reason: contains not printable characters */
    private final String f4020044A044A044A044A044A;

    /* JADX INFO: renamed from: ъ044A044Aъъ044A044A, reason: contains not printable characters */
    private final String f4021044A044A044A044A;

    /* JADX INFO: renamed from: ъ044Aъ044Aъ044A044A, reason: contains not printable characters */
    private final byte[] f4022044A044A044A044A;

    /* JADX INFO: renamed from: ъъ044A044Aъ044A044A, reason: contains not printable characters */
    private final String f4023044A044A044A044A;

    /* JADX INFO: renamed from: ъъъ044Aъ044A044A, reason: contains not printable characters */
    private final byte[] f4024044A044A044A;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψξψξψξψ$ψξξξψξψ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/inmobile/sse/core/InitParams$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/sse/core/InitParams;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0571 {

        /* JADX INFO: renamed from: ж0436жжжжж, reason: contains not printable characters */
        public static int f40250436 = 2;

        /* JADX INFO: renamed from: ѾѾ047E047E047E047E047E, reason: contains not printable characters */
        public static int f4026047E047E047E047E047E = 1;

        /* JADX INFO: renamed from: ѾѾѾ047E047E047E047E, reason: contains not printable characters */
        public static int f4027047E047E047E047E = 25;

        private C0571() {
        }

        public /* synthetic */ C0571(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: жж0436жжжж, reason: contains not printable characters */
        public static int m105490436() {
            return 72;
        }

        /* JADX INFO: renamed from: Ѿ047EѾ047E047E047E047E, reason: contains not printable characters */
        public static int m10550047E047E047E047E047E() {
            return 0;
        }

        /* JADX INFO: renamed from: Ї0407ЇЇЇЇ0407, reason: contains not printable characters */
        public final KSerializer<C0570> m1055104070407() {
            C0572 c0572 = C0572.f4029044A044A044A;
            int i = f4027047E047E047E047E;
            if (((f4026047E047E047E047E047E + i) * i) % f40250436 != m10550047E047E047E047E047E()) {
                f4027047E047E047E047E = m105490436();
                int iM105490436 = m105490436();
                f4026047E047E047E047E047E = iM105490436;
                int i2 = f4027047E047E047E047E;
                if ((i2 * (iM105490436 + i2)) % f40250436 != 0) {
                    f4027047E047E047E047E = m105490436();
                    f4026047E047E047E047E047E = m105490436();
                }
            }
            return c0572;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψξψξψξψ$ψψξξψξψ, reason: contains not printable characters */
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/sse/core/InitParams.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/sse/core/InitParams;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class C0572 implements GeneratedSerializer<C0570> {

        /* JADX INFO: renamed from: ъ044Aъъ044A044A044A, reason: contains not printable characters */
        private static final /* synthetic */ PluginGeneratedSerialDescriptor f4028044A044A044A044A;

        /* JADX INFO: renamed from: ъъъъ044A044A044A, reason: contains not printable characters */
        public static final C0572 f4029044A044A044A;

        /* JADX INFO: renamed from: Ѿ047E047E047E047EѾ047E, reason: contains not printable characters */
        public static int f4030047E047E047E047E047E = 0;

        /* JADX INFO: renamed from: Ѿ047EѾѾѾ047E047E, reason: contains not printable characters */
        public static int f4031047E047E047E = 2;

        /* JADX INFO: renamed from: ѾѾ047E047E047EѾ047E, reason: contains not printable characters */
        public static int f4032047E047E047E047E = 87;

        /* JADX INFO: renamed from: ѾѾѾѾѾ047E047E, reason: contains not printable characters */
        public static int f4033047E047E = 1;

        static {
            C0572 c0572 = new C0572();
            f4029044A044A044A = c0572;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.inmobile.sse.core.InitParams", c0572, 5);
            pluginGeneratedSerialDescriptor.addElement("accountGuid", false);
            pluginGeneratedSerialDescriptor.addElement("serverEncryptionPubKey", false);
            pluginGeneratedSerialDescriptor.addElement("serverSigningPubKey", false);
            int i = f4032047E047E047E047E;
            if ((i * (m10553047E047E047E047E() + i)) % f4031047E047E047E != 0) {
                f4032047E047E047E047E = 47;
                f4030047E047E047E047E047E = 32;
                if ((47 * (m10553047E047E047E047E() + 47)) % f4031047E047E047E != 0) {
                    f4032047E047E047E047E = 78;
                    f4030047E047E047E047E047E = 46;
                }
            }
            pluginGeneratedSerialDescriptor.addElement("applicationId", false);
            pluginGeneratedSerialDescriptor.addElement("advertisingId", false);
            f4028044A044A044A044A = pluginGeneratedSerialDescriptor;
            int i2 = f4032047E047E047E047E;
            if ((i2 * (f4033047E047E + i2)) % f4031047E047E047E != 0) {
                f4032047E047E047E047E = 80;
                f4030047E047E047E047E047E = 30;
            }
        }

        private C0572() {
        }

        /* JADX INFO: renamed from: Ѿ047EѾѾ047E047E047E, reason: contains not printable characters */
        public static int m10552047E047E047E047E() {
            return 0;
        }

        /* JADX INFO: renamed from: ѾѾ047EѾ047E047E047E, reason: contains not printable characters */
        public static int m10553047E047E047E047E() {
            return 1;
        }

        /* JADX INFO: renamed from: ѾѾ047EѾѾ047E047E, reason: contains not printable characters */
        public static int m10554047E047E047E() {
            return 71;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public KSerializer<?>[] childSerializers() {
            int i = f4032047E047E047E047E;
            if (((f4033047E047E + i) * i) % f4031047E047E047E != f4030047E047E047E047E047E) {
                f4032047E047E047E047E = 13;
                f4030047E047E047E047E047E = m10554047E047E047E();
            }
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            KSerializer<?> nullable = BuiltinSerializersKt.getNullable(stringSerializer);
            int iM10554047E047E047E = m10554047E047E047E();
            if ((iM10554047E047E047E * (f4033047E047E + iM10554047E047E047E)) % f4031047E047E047E != 0) {
                f4032047E047E047E047E = m10554047E047E047E();
                f4030047E047E047E047E047E = 38;
            }
            KSerializer<?> nullable2 = BuiltinSerializersKt.getNullable(stringSerializer);
            ByteArraySerializer byteArraySerializer = ByteArraySerializer.INSTANCE;
            return new KSerializer[]{stringSerializer, byteArraySerializer, byteArraySerializer, nullable, nullable2};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
            int i = f4032047E047E047E047E;
            int i2 = f4033047E047E;
            int i3 = i * (i + i2);
            int i4 = f4031047E047E047E;
            if (i3 % i4 != 0) {
                f4032047E047E047E047E = 47;
                f4030047E047E047E047E047E = 48;
                if (((i2 + 47) * 47) % i4 != 0) {
                    f4032047E047E047E047E = m10554047E047E047E();
                    f4030047E047E047E047E047E = 47;
                }
            }
            C0570 c0570M1055504070407040704070407 = m1055504070407040704070407(decoder);
            int i5 = f4032047E047E047E047E;
            if (((f4033047E047E + i5) * i5) % f4031047E047E047E != f4030047E047E047E047E047E) {
                f4032047E047E047E047E = 25;
                f4030047E047E047E047E047E = 50;
            }
            return c0570M1055504070407040704070407;
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        public SerialDescriptor getDescriptor() {
            int i = 2;
            while (true) {
                try {
                    i /= 0;
                    int i2 = f4032047E047E047E047E;
                    if ((i2 * (f4033047E047E + i2)) % f4031047E047E047E != 0) {
                        f4032047E047E047E047E = 35;
                        f4030047E047E047E047E047E = m10554047E047E047E();
                    }
                } catch (Exception unused) {
                    f4032047E047E047E047E = m10554047E047E047E();
                    while (true) {
                        try {
                            i /= 0;
                        } catch (Exception unused2) {
                            f4032047E047E047E047E = 85;
                            try {
                                throw null;
                            } catch (Exception unused3) {
                                f4032047E047E047E047E = 36;
                                try {
                                    throw null;
                                } catch (Exception unused4) {
                                    f4032047E047E047E047E = 34;
                                    int i3 = 0;
                                    while (true) {
                                        try {
                                            i3 /= 0;
                                        } catch (Exception unused5) {
                                            f4032047E047E047E047E = m10554047E047E047E();
                                            return f4028044A044A044A044A;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
            int i = f4032047E047E047E047E;
            int iM10553047E047E047E047E = i * (m10553047E047E047E047E() + i);
            int i2 = f4031047E047E047E;
            if (iM10553047E047E047E047E % i2 != 0) {
                f4032047E047E047E047E = 2;
                f4030047E047E047E047E047E = 44;
                if ((2 * (f4033047E047E + 2)) % i2 != 0) {
                    f4032047E047E047E047E = 30;
                    f4030047E047E047E047E047E = 51;
                }
            }
            m105560407(encoder, (C0570) obj);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public KSerializer<?>[] typeParametersSerializers() {
            KSerializer<?>[] kSerializerArrTypeParametersSerializers = GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
            int i = f4032047E047E047E047E;
            int i2 = f4033047E047E;
            int i3 = f4031047E047E047E;
            if (((i + i2) * i) % i3 != f4030047E047E047E047E047E) {
                if ((i * (i2 + i)) % i3 != 0) {
                    f4032047E047E047E047E = m10554047E047E047E();
                    f4030047E047E047E047E047E = m10554047E047E047E();
                }
                f4032047E047E047E047E = 86;
                f4030047E047E047E047E047E = 57;
            }
            return kSerializerArrTypeParametersSerializers;
        }

        /* JADX INFO: renamed from: Ї04070407040704070407Ї, reason: contains not printable characters */
        public C0570 m1055504070407040704070407(Decoder decoder) {
            int i;
            Object objDecodeNullableSerializableElement;
            Object objDecodeSerializableElement;
            Object objDecodeSerializableElement2;
            Object objDecodeNullableSerializableElement2;
            String str;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor descriptor = getDescriptor();
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor);
            Object objDecodeNullableSerializableElement3 = null;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor, 0);
                ByteArraySerializer byteArraySerializer = ByteArraySerializer.INSTANCE;
                objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor, 1, byteArraySerializer, null);
                objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor, 2, byteArraySerializer, null);
                StringSerializer stringSerializer = StringSerializer.INSTANCE;
                objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor, 3, stringSerializer, null);
                if (((m10554047E047E047E() + f4033047E047E) * m10554047E047E047E()) % f4031047E047E047E != f4030047E047E047E047E047E) {
                    f4032047E047E047E047E = m10554047E047E047E();
                    f4030047E047E047E047E047E = m10554047E047E047E();
                }
                objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor, 4, stringSerializer, null);
                str = strDecodeStringElement;
                i = 31;
            } else {
                boolean z = true;
                int i2 = 0;
                Object objDecodeSerializableElement3 = null;
                Object objDecodeSerializableElement4 = null;
                Object objDecodeNullableSerializableElement4 = null;
                String strDecodeStringElement2 = null;
                while (z) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor);
                    if (iDecodeElementIndex == -1) {
                        z = false;
                    } else if (iDecodeElementIndex == 0) {
                        strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(descriptor, 0);
                        i2 |= 1;
                    } else if (iDecodeElementIndex == 1) {
                        objDecodeSerializableElement3 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor, 1, ByteArraySerializer.INSTANCE, objDecodeSerializableElement3);
                        i2 |= 2;
                    } else if (iDecodeElementIndex == 2) {
                        objDecodeSerializableElement4 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor, 2, ByteArraySerializer.INSTANCE, objDecodeSerializableElement4);
                        i2 |= 4;
                        int i3 = f4032047E047E047E047E;
                        if ((i3 * (f4033047E047E + i3)) % f4031047E047E047E != 0) {
                            f4032047E047E047E047E = 53;
                            f4030047E047E047E047E047E = 44;
                        }
                    } else if (iDecodeElementIndex == 3) {
                        objDecodeNullableSerializableElement4 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor, 3, StringSerializer.INSTANCE, objDecodeNullableSerializableElement4);
                        i2 |= 8;
                    } else {
                        if (iDecodeElementIndex != 4) {
                            throw new UnknownFieldException(iDecodeElementIndex);
                        }
                        objDecodeNullableSerializableElement3 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor, 4, StringSerializer.INSTANCE, objDecodeNullableSerializableElement3);
                        i2 |= 16;
                    }
                }
                i = i2;
                objDecodeNullableSerializableElement = objDecodeNullableSerializableElement3;
                objDecodeSerializableElement = objDecodeSerializableElement3;
                objDecodeSerializableElement2 = objDecodeSerializableElement4;
                objDecodeNullableSerializableElement2 = objDecodeNullableSerializableElement4;
                str = strDecodeStringElement2;
            }
            compositeDecoderBeginStructure.endStructure(descriptor);
            C0570 c0570 = new C0570(i, str, (byte[]) objDecodeSerializableElement, (byte[]) objDecodeSerializableElement2, (String) objDecodeNullableSerializableElement2, (String) objDecodeNullableSerializableElement, null);
            int i4 = f4032047E047E047E047E;
            if (((f4033047E047E + i4) * i4) % f4031047E047E047E != m10552047E047E047E047E()) {
                f4032047E047E047E047E = m10554047E047E047E();
                f4030047E047E047E047E047E = 94;
            }
            return c0570;
        }

        /* JADX INFO: renamed from: ЇЇЇЇЇЇ0407, reason: contains not printable characters */
        public void m105560407(Encoder encoder, C0570 value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor descriptor = getDescriptor();
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor);
            int i = f4032047E047E047E047E;
            if ((i * (f4033047E047E + i)) % f4031047E047E047E != 0) {
                f4032047E047E047E047E = 70;
                f4030047E047E047E047E047E = 77;
            }
            C0570.m105390407040704070407(value, compositeEncoderBeginStructure, descriptor);
            compositeEncoderBeginStructure.endStructure(descriptor);
        }
    }

    static {
        C0571 c0571 = new C0571(null);
        if (((f4018047E047E047E + m10541047E047E047E047E()) * f4018047E047E047E) % f4017047E047E047E047E != m10542047E047E047E()) {
            f4018047E047E047E = 68;
            f4019047E = m10540047E047E047E047E047E();
            if (((m10540047E047E047E047E047E() + f4016047E047E) * m10540047E047E047E047E047E()) % f4017047E047E047E047E != f4019047E) {
                int iM10540047E047E047E047E047E = m10540047E047E047E047E047E();
                if ((iM10540047E047E047E047E047E * (f4016047E047E + iM10540047E047E047E047E047E)) % f4017047E047E047E047E != 0) {
                    f4018047E047E047E = m10540047E047E047E047E047E();
                    f4019047E = m10540047E047E047E047E047E();
                }
                f4018047E047E047E = 52;
                f4019047E = 80;
            }
        }
        f4015044A044A044A = c0571;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ C0570(int i, String str, byte[] bArr, byte[] bArr2, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i, 31, C0572.f4029044A044A044A.getDescriptor());
        }
        this.f4021044A044A044A044A = str;
        this.f4024044A044A044A = bArr;
        this.f4022044A044A044A044A = bArr2;
        this.f4023044A044A044A044A = str2;
        this.f4020044A044A044A044A044A = str3;
    }

    public C0570(String accountGuid, byte[] serverEncryptionPubKey, byte[] serverSigningPubKey, String str, String str2) {
        Intrinsics.checkNotNullParameter(accountGuid, "accountGuid");
        Intrinsics.checkNotNullParameter(serverEncryptionPubKey, "serverEncryptionPubKey");
        Intrinsics.checkNotNullParameter(serverSigningPubKey, "serverSigningPubKey");
        this.f4021044A044A044A044A = accountGuid;
        this.f4024044A044A044A = serverEncryptionPubKey;
        this.f4022044A044A044A044A = serverSigningPubKey;
        this.f4023044A044A044A044A = str;
        this.f4020044A044A044A044A044A = str2;
    }

    @JvmStatic
    /* JADX INFO: renamed from: ЇЇ040704070407Ї0407, reason: contains not printable characters */
    public static final void m105390407040704070407(C0570 self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        output.encodeStringElement(serialDesc, 0, self.f4021044A044A044A044A);
        ByteArraySerializer byteArraySerializer = ByteArraySerializer.INSTANCE;
        output.encodeSerializableElement(serialDesc, 1, byteArraySerializer, self.f4024044A044A044A);
        output.encodeSerializableElement(serialDesc, 2, byteArraySerializer, self.f4022044A044A044A044A);
        int i = 5;
        while (true) {
            try {
                i /= 0;
            } catch (Exception unused) {
                f4018047E047E047E = m10540047E047E047E047E047E();
                while (true) {
                    try {
                        int[] iArr = new int[-1];
                    } catch (Exception unused2) {
                        f4018047E047E047E = 55;
                        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.f4023044A044A044A044A);
                        output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.f4020044A044A044A044A044A);
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ѿ047E047E047E047E047EѾ, reason: contains not printable characters */
    public static int m10540047E047E047E047E047E() {
        return 95;
    }

    /* JADX INFO: renamed from: Ѿ047EѾ047E047E047EѾ, reason: contains not printable characters */
    public static int m10541047E047E047E047E() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѿ047EѾ047EѾѾ047E, reason: contains not printable characters */
    public static int m10542047E047E047E() {
        return 0;
    }

    /* JADX INFO: renamed from: ѾѾѾ047EѾѾ047E, reason: contains not printable characters */
    public static int m10543047E047E() {
        return 2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(C0570.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.inmobile.sse.core.InitParams");
        if (!Intrinsics.areEqual(this.f4021044A044A044A044A, ((C0570) other).f4021044A044A044A044A)) {
            return false;
        }
        byte[] bArr = this.f4024044A044A044A;
        int i = f4018047E047E047E;
        int i2 = f4016047E047E;
        int i3 = (i + i2) * i;
        int i4 = f4017047E047E047E047E;
        if (i3 % i4 != f4019047E) {
            f4018047E047E047E = 79;
            f4019047E = 39;
            if ((79 * (i2 + 79)) % i4 != 0) {
                f4018047E047E047E = m10540047E047E047E047E047E();
                f4019047E = m10540047E047E047E047E047E();
            }
        }
        if (!Arrays.equals(bArr, ((C0570) other).f4024044A044A044A)) {
            return false;
        }
        byte[] bArr2 = this.f4022044A044A044A044A;
        byte[] bArr3 = ((C0570) other).f4022044A044A044A044A;
        int i5 = f4018047E047E047E;
        if ((i5 * (f4016047E047E + i5)) % f4017047E047E047E047E != 0) {
            f4018047E047E047E = 88;
            f4019047E = 70;
        }
        return Arrays.equals(bArr2, bArr3) && Intrinsics.areEqual(this.f4023044A044A044A044A, ((C0570) other).f4023044A044A044A044A) && Intrinsics.areEqual(this.f4020044A044A044A044A044A, ((C0570) other).f4020044A044A044A044A044A);
    }

    public int hashCode() {
        int iHashCode = ((((this.f4021044A044A044A044A.hashCode() * 31) + Arrays.hashCode(this.f4024044A044A044A)) * 31) + Arrays.hashCode(this.f4022044A044A044A044A)) * 31;
        String str = this.f4023044A044A044A044A;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f4020044A044A044A044A044A;
        int iHashCode3 = iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                f4018047E047E047E = 20;
                return iHashCode3;
            }
        }
    }

    public String toString() {
        String str = this.f4021044A044A044A044A;
        String string = Arrays.toString(this.f4024044A044A044A);
        int i = f4018047E047E047E;
        int i2 = f4016047E047E + i;
        int iM10541047E047E047E047E = (m10541047E047E047E047E() + i) * f4018047E047E047E;
        int i3 = f4017047E047E047E047E;
        if (iM10541047E047E047E047E % i3 != f4019047E) {
            f4018047E047E047E = 43;
            f4019047E = 49;
        }
        if ((i2 * i) % i3 != f4019047E) {
            f4018047E047E047E = 27;
            f4019047E = 24;
        }
        String str2 = "InitParams(accountGuid=" + str + ", serverEncryptionPubKey=" + string + ", serverSigningPubKey=" + Arrays.toString(this.f4022044A044A044A044A) + ", applicationId=" + this.f4023044A044A044A044A + ", advertisingId=" + this.f4020044A044A044A044A044A + ")";
        int i4 = f4018047E047E047E;
        if (((f4016047E047E + i4) * i4) % f4017047E047E047E047E != f4019047E) {
            f4018047E047E047E = m10540047E047E047E047E047E();
            f4019047E = m10540047E047E047E047E047E();
        }
        return str2;
    }

    /* JADX INFO: renamed from: Ї04070407Ї0407Ї0407, reason: contains not printable characters */
    public final String m105440407040704070407() {
        int iM10541047E047E047E047E = f4018047E047E047E + m10541047E047E047E047E();
        int i = f4018047E047E047E;
        int i2 = iM10541047E047E047E047E * i;
        int i3 = f4017047E047E047E047E;
        int i4 = f4016047E047E;
        if (((i + i4) * i) % i3 != f4019047E) {
            f4018047E047E047E = 95;
            f4019047E = 26;
        }
        int i5 = f4018047E047E047E;
        if (((i4 + i5) * i5) % i3 != f4019047E) {
            f4018047E047E047E = 74;
            f4019047E = m10540047E047E047E047E047E();
        }
        if (i2 % i3 != f4019047E) {
            f4018047E047E047E = 83;
            f4019047E = m10540047E047E047E047E047E();
        }
        return this.f4023044A044A044A044A;
    }

    /* JADX INFO: renamed from: Ї0407Ї04070407Ї0407, reason: contains not printable characters */
    public final byte[] m105450407040704070407() {
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                f4018047E047E047E = m10540047E047E047E047E047E();
                byte[] bArr = this.f4022044A044A044A044A;
                if (((f4018047E047E047E + f4016047E047E) * f4018047E047E047E) % m10543047E047E() != f4019047E) {
                    f4018047E047E047E = 5;
                    int iM10540047E047E047E047E047E = m10540047E047E047E047E047E();
                    f4019047E = iM10540047E047E047E047E047E;
                    int i = f4018047E047E047E;
                    if (((f4016047E047E + i) * i) % f4017047E047E047E047E != iM10540047E047E047E047E047E) {
                        f4018047E047E047E = 10;
                        f4019047E = m10540047E047E047E047E047E();
                    }
                }
                return bArr;
            }
        }
    }

    /* JADX INFO: renamed from: Ї0407ЇЇ0407Ї0407, reason: contains not printable characters */
    public final String m10546040704070407() {
        int i = f4018047E047E047E;
        if (((f4016047E047E + i) * i) % f4017047E047E047E047E != f4019047E) {
            f4018047E047E047E = 97;
            f4019047E = 56;
        }
        int i2 = 4;
        while (true) {
            try {
                i2 /= 0;
            } catch (Exception unused) {
                while (true) {
                    try {
                        i2 /= 0;
                    } catch (Exception unused2) {
                        int i3 = f4018047E047E047E;
                        if ((i3 * (m10541047E047E047E047E() + i3)) % f4017047E047E047E047E != 0) {
                            f4018047E047E047E = m10540047E047E047E047E047E();
                            f4017047E047E047E047E = 88;
                        }
                        return this.f4021044A044A044A044A;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ЇЇ0407Ї0407Ї0407, reason: contains not printable characters */
    public final String m10547040704070407() {
        int i = f4018047E047E047E;
        int i2 = f4016047E047E;
        int i3 = f4017047E047E047E047E;
        int i4 = ((i + i2) * i) % i3;
        if ((i * (i2 + i)) % i3 != 0) {
            f4018047E047E047E = 48;
            f4019047E = m10540047E047E047E047E047E();
        }
        if (i4 != 0) {
            int i5 = f4018047E047E047E;
            if (((f4016047E047E + i5) * i5) % f4017047E047E047E047E != m10542047E047E047E()) {
                f4018047E047E047E = m10540047E047E047E047E047E();
                f4019047E = m10540047E047E047E047E047E();
            }
            f4018047E047E047E = 84;
            f4019047E = 71;
        }
        return this.f4020044A044A044A044A044A;
    }

    /* JADX INFO: renamed from: ЇЇЇ04070407Ї0407, reason: contains not printable characters */
    public final byte[] m10548040704070407() {
        int i = f4018047E047E047E;
        int iM10541047E047E047E047E = i * (m10541047E047E047E047E() + i);
        int i2 = f4017047E047E047E047E;
        if (iM10541047E047E047E047E % i2 != 0) {
            int i3 = f4018047E047E047E;
            int i4 = f4016047E047E;
            if (((i3 + i4) * i3) % i2 != f4019047E) {
                f4018047E047E047E = 39;
                f4019047E = 86;
                if (((i4 + 39) * 39) % i2 != 86) {
                    f4018047E047E047E = 75;
                    f4019047E = m10540047E047E047E047E047E();
                }
            }
            f4018047E047E047E = m10540047E047E047E047E047E();
            f4019047E = m10540047E047E047E047E047E();
        }
        return this.f4024044A044A044A;
    }
}
