package rrdmyaixwdidvtq;

import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001:\u0002/0B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nBM\b\u0017\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0017J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0017JF\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ(\u0010&\u001a\u00020%2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#HÇ\u0001¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b*\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b+\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b.\u0010\u001a¨\u00061"}, d2 = {"Lcom/inmobile/sse/core/InitParams;", "", "", "accountGuid", "", "serverEncryptionPubKey", "serverSigningPubKey", "applicationId", "advertisingId", "<init>", "(Ljava/lang/String;[B[BLjava/lang/String;Ljava/lang/String;)V", "", "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;[B[BLjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "component1", "component2", "()[B", "component3", "component4", "component5", "copy", "(Ljava/lang/String;[B[BLjava/lang/String;Ljava/lang/String;)Lcom/inmobile/sse/core/InitParams;", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self", "(Lcom/inmobile/sse/core/InitParams;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "Ljava/lang/String;", "getAccountGuid", "getAdvertisingId", "getApplicationId", "[B", "getServerEncryptionPubKey", "getServerSigningPubKey", "$serializer", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Serializable
public final /* data */ class l0 {

    @NotNull
    public static final a f;
    public static int g = 41;
    public static int h = 2;
    public static int i = 0;
    public static int j = 1;

    @NotNull
    private final String a;

    @NotNull
    private final byte[] b;

    @NotNull
    private final byte[] c;

    @Nullable
    private final String d;

    @Nullable
    private final String e;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/inmobile/sse/core/InitParams$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/inmobile/sse/core/InitParams;", "serializer", "()Lkotlinx/serialization/KSerializer;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        public static int a = 25;
        public static int b = 1;
        public static int c = 2;

        private a() {
        }

        public static int b() {
            return 72;
        }

        public static int c() {
            return 0;
        }

        @NotNull
        public final KSerializer<l0> a() {
            b bVar = b.a;
            int i = a;
            if (((b + i) * i) % c != c()) {
                a = b();
                int iB = b();
                b = iB;
                int i2 = a;
                if ((i2 * (iB + i2)) % c != 0) {
                    a = b();
                    b = b();
                }
            }
            return bVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/inmobile/sse/core/InitParams.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/sse/core/InitParams;", "<init>", "()V", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/inmobile/sse/core/InitParams;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", ServicesConstants.VALUE, "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/inmobile/sse/core/InitParams;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class b implements GeneratedSerializer<l0> {

        @NotNull
        public static final b a;
        private static final /* synthetic */ PluginGeneratedSerialDescriptor b;
        public static int c = 87;
        public static int d = 0;
        public static int e = 1;
        public static int f = 2;

        static {
            b bVar = new b();
            a = bVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.inmobile.sse.core.InitParams", bVar, 5);
            pluginGeneratedSerialDescriptor.addElement("accountGuid", false);
            pluginGeneratedSerialDescriptor.addElement("serverEncryptionPubKey", false);
            pluginGeneratedSerialDescriptor.addElement("serverSigningPubKey", false);
            int i = c;
            if ((i * (d() + i)) % f != 0) {
                c = 47;
                d = 32;
                if ((47 * (d() + 47)) % f != 0) {
                    c = 78;
                    d = 46;
                }
            }
            pluginGeneratedSerialDescriptor.addElement("applicationId", false);
            pluginGeneratedSerialDescriptor.addElement("advertisingId", false);
            b = pluginGeneratedSerialDescriptor;
            int i2 = c;
            if ((i2 * (e + i2)) % f != 0) {
                c = 80;
                d = 30;
            }
        }

        private b() {
        }

        public static int c() {
            return 0;
        }

        public static int d() {
            return 1;
        }

        public static int e() {
            return 71;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        @NotNull
        public l0 a(@NotNull Decoder decoder) throws UnknownFieldException {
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
                objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor, 1, byteArraySerializer, (Object) null);
                objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor, 2, byteArraySerializer, (Object) null);
                StringSerializer stringSerializer = StringSerializer.INSTANCE;
                objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor, 3, stringSerializer, (Object) null);
                if (((e() + e) * e()) % f != d) {
                    c = e();
                    d = e();
                }
                objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor, 4, stringSerializer, (Object) null);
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
                        int i3 = c;
                        if ((i3 * (e + i3)) % f != 0) {
                            c = 53;
                            d = 44;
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
            l0 l0Var = new l0(i, str, (byte[]) objDecodeSerializableElement, (byte[]) objDecodeSerializableElement2, (String) objDecodeNullableSerializableElement2, (String) objDecodeNullableSerializableElement, null);
            int i4 = c;
            if (((e + i4) * i4) % f != c()) {
                c = e();
                d = 94;
            }
            return l0Var;
        }

        public void b(@NotNull Encoder encoder, @NotNull l0 l0Var) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(l0Var, ServicesConstants.VALUE);
            SerialDescriptor descriptor = getDescriptor();
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor);
            int i = c;
            if ((i * (e + i)) % f != 0) {
                c = 70;
                d = 77;
            }
            l0.d(l0Var, compositeEncoderBeginStructure, descriptor);
            compositeEncoderBeginStructure.endStructure(descriptor);
        }

        @NotNull
        public KSerializer<?>[] childSerializers() {
            int i = c;
            if (((e + i) * i) % f != d) {
                c = 13;
                d = e();
            }
            KSerializer<?> kSerializer = StringSerializer.INSTANCE;
            KSerializer<?> nullable = BuiltinSerializersKt.getNullable(kSerializer);
            int iE = e();
            if ((iE * (e + iE)) % f != 0) {
                c = e();
                d = 38;
            }
            KSerializer<?> nullable2 = BuiltinSerializersKt.getNullable(kSerializer);
            ByteArraySerializer byteArraySerializer = ByteArraySerializer.INSTANCE;
            return new KSerializer[]{kSerializer, byteArraySerializer, byteArraySerializer, nullable, nullable2};
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) throws UnknownFieldException {
            int i = c;
            int i2 = e;
            int i3 = i * (i + i2);
            int i4 = f;
            if (i3 % i4 != 0) {
                c = 47;
                d = 48;
                if (((i2 + 47) * 47) % i4 != 0) {
                    c = e();
                    d = 47;
                }
            }
            l0 l0VarA = a(decoder);
            int i5 = c;
            if (((e + i5) * i5) % f != d) {
                c = 25;
                d = 50;
            }
            return l0VarA;
        }

        @NotNull
        public SerialDescriptor getDescriptor() {
            int i = 2;
            while (true) {
                try {
                    i /= 0;
                    int i2 = c;
                    if ((i2 * (e + i2)) % f != 0) {
                        c = 35;
                        d = e();
                    }
                } catch (Exception unused) {
                    c = e();
                    while (true) {
                        try {
                            i /= 0;
                        } catch (Exception unused2) {
                            c = 85;
                            try {
                                throw null;
                            } catch (Exception unused3) {
                                c = 36;
                                try {
                                    throw null;
                                } catch (Exception unused4) {
                                    c = 34;
                                    int i3 = 0;
                                    while (true) {
                                        try {
                                            i3 /= 0;
                                        } catch (Exception unused5) {
                                            c = e();
                                            return b;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
            int i = c;
            int iD = i * (d() + i);
            int i2 = f;
            if (iD % i2 != 0) {
                c = 2;
                d = 44;
                if ((2 * (e + 2)) % i2 != 0) {
                    c = 30;
                    d = 51;
                }
            }
            b(encoder, (l0) obj);
        }

        @NotNull
        public KSerializer<?>[] typeParametersSerializers() {
            KSerializer<?>[] kSerializerArrTypeParametersSerializers = GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
            int i = c;
            int i2 = e;
            int i3 = f;
            if (((i + i2) * i) % i3 != d) {
                if ((i * (i2 + i)) % i3 != 0) {
                    c = e();
                    d = e();
                }
                c = 86;
                d = 57;
            }
            return kSerializerArrTypeParametersSerializers;
        }
    }

    static {
        a aVar = new a(null);
        if (((g + h()) * g) % h != i()) {
            g = 68;
            i = g();
            if (((g() + j) * g()) % h != i) {
                int iG = g();
                if ((iG * (j + iG)) % h != 0) {
                    g = g();
                    i = g();
                }
                g = 52;
                i = 80;
            }
        }
        f = aVar;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ l0(int i2, String str, byte[] bArr, byte[] bArr2, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i2 & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 31, b.a.getDescriptor());
        }
        this.a = str;
        this.b = bArr;
        this.c = bArr2;
        this.d = str2;
        this.e = str3;
    }

    @JvmStatic
    public static final void d(@NotNull l0 l0Var, @NotNull CompositeEncoder compositeEncoder, @NotNull SerialDescriptor serialDescriptor) {
        Intrinsics.checkNotNullParameter(l0Var, "self");
        Intrinsics.checkNotNullParameter(compositeEncoder, "output");
        Intrinsics.checkNotNullParameter(serialDescriptor, "serialDesc");
        compositeEncoder.encodeStringElement(serialDescriptor, 0, l0Var.a);
        ByteArraySerializer byteArraySerializer = ByteArraySerializer.INSTANCE;
        compositeEncoder.encodeSerializableElement(serialDescriptor, 1, byteArraySerializer, l0Var.b);
        compositeEncoder.encodeSerializableElement(serialDescriptor, 2, byteArraySerializer, l0Var.c);
        int i2 = 5;
        while (true) {
            try {
                i2 /= 0;
            } catch (Exception unused) {
                g = g();
                while (true) {
                    try {
                        int[] iArr = new int[-1];
                    } catch (Exception unused2) {
                        g = 55;
                        compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, l0Var.d);
                        compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, l0Var.e);
                        return;
                    }
                }
            }
        }
    }

    public static int g() {
        return 95;
    }

    public static int h() {
        return 1;
    }

    public static int i() {
        return 0;
    }

    public static int j() {
        return 2;
    }

    @Nullable
    public final String a() {
        int iH = g + h();
        int i2 = g;
        int i3 = iH * i2;
        int i4 = h;
        int i5 = j;
        if (((i2 + i5) * i2) % i4 != i) {
            g = 95;
            i = 26;
        }
        int i6 = g;
        if (((i5 + i6) * i6) % i4 != i) {
            g = 74;
            i = g();
        }
        if (i3 % i4 != i) {
            g = 83;
            i = g();
        }
        return this.d;
    }

    @NotNull
    public final byte[] b() {
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                g = g();
                byte[] bArr = this.c;
                if (((g + j) * g) % j() != i) {
                    g = 5;
                    int iG = g();
                    i = iG;
                    int i2 = g;
                    if (((j + i2) * i2) % h != iG) {
                        g = 10;
                        i = g();
                    }
                }
                return bArr;
            }
        }
    }

    @NotNull
    public final String c() {
        int i2 = g;
        if (((j + i2) * i2) % h != i) {
            g = 97;
            i = 56;
        }
        int i3 = 4;
        while (true) {
            try {
                i3 /= 0;
            } catch (Exception unused) {
                while (true) {
                    try {
                        i3 /= 0;
                    } catch (Exception unused2) {
                        int i4 = g;
                        if ((i4 * (h() + i4)) % h != 0) {
                            g = g();
                            h = 88;
                        }
                        return this.a;
                    }
                }
            }
        }
    }

    @Nullable
    public final String e() {
        int i2 = g;
        int i3 = j;
        int i4 = h;
        int i5 = ((i2 + i3) * i2) % i4;
        if ((i2 * (i3 + i2)) % i4 != 0) {
            g = 48;
            i = g();
        }
        if (i5 != 0) {
            int i6 = g;
            if (((j + i6) * i6) % h != i()) {
                g = g();
                i = g();
            }
            g = 84;
            i = 71;
        }
        return this.e;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(l0.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.inmobile.sse.core.InitParams");
        if (!Intrinsics.areEqual(this.a, ((l0) other).a)) {
            return false;
        }
        byte[] bArr = this.b;
        int i2 = g;
        int i3 = j;
        int i4 = (i2 + i3) * i2;
        int i5 = h;
        if (i4 % i5 != i) {
            g = 79;
            i = 39;
            if ((79 * (i3 + 79)) % i5 != 0) {
                g = g();
                i = g();
            }
        }
        if (!Arrays.equals(bArr, ((l0) other).b)) {
            return false;
        }
        byte[] bArr2 = this.c;
        byte[] bArr3 = ((l0) other).c;
        int i6 = g;
        if ((i6 * (j + i6)) % h != 0) {
            g = 88;
            i = 70;
        }
        return Arrays.equals(bArr2, bArr3) && Intrinsics.areEqual(this.d, ((l0) other).d) && Intrinsics.areEqual(this.e, ((l0) other).e);
    }

    @NotNull
    public final byte[] f() {
        int i2 = g;
        int iH = i2 * (h() + i2);
        int i3 = h;
        if (iH % i3 != 0) {
            int i4 = g;
            int i5 = j;
            if (((i4 + i5) * i4) % i3 != i) {
                g = 39;
                i = 86;
                if (((i5 + 39) * 39) % i3 != 86) {
                    g = 75;
                    i = g();
                }
            }
            g = g();
            i = g();
        }
        return this.b;
    }

    public int hashCode() {
        int iHashCode = ((((this.a.hashCode() * 31) + Arrays.hashCode(this.b)) * 31) + Arrays.hashCode(this.c)) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.e;
        int iHashCode3 = iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                g = 20;
                return iHashCode3;
            }
        }
    }

    @NotNull
    public String toString() {
        String str = this.a;
        String string = Arrays.toString(this.b);
        int i2 = g;
        int i3 = j + i2;
        int iH = (h() + i2) * g;
        int i4 = h;
        if (iH % i4 != i) {
            g = 43;
            i = 49;
        }
        if ((i3 * i2) % i4 != i) {
            g = 27;
            i = 24;
        }
        String str2 = "InitParams(accountGuid=" + str + ", serverEncryptionPubKey=" + string + ", serverSigningPubKey=" + Arrays.toString(this.c) + ", applicationId=" + this.d + ", advertisingId=" + this.e + ")";
        int i5 = g;
        if (((j + i5) * i5) % h != i) {
            g = g();
            i = g();
        }
        return str2;
    }

    public l0(@NotNull String str, @NotNull byte[] bArr, @NotNull byte[] bArr2, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(str, "accountGuid");
        Intrinsics.checkNotNullParameter(bArr, "serverEncryptionPubKey");
        Intrinsics.checkNotNullParameter(bArr2, "serverSigningPubKey");
        this.a = str;
        this.b = bArr;
        this.c = bArr2;
        this.d = str2;
        this.e = str3;
    }
}
