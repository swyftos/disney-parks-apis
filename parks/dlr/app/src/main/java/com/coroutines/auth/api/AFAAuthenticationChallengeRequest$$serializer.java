package com.coroutines.auth.api;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/api/AFAAuthenticationChallengeRequest.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/api/AFAAuthenticationChallengeRequest;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class AFAAuthenticationChallengeRequest$$serializer implements GeneratedSerializer<AFAAuthenticationChallengeRequest> {

    @NotNull
    public static final AFAAuthenticationChallengeRequest$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: Ѝ040DЍ040D040D040D040D, reason: contains not printable characters */
    public static int f325040D040D040D040D040D = 46;

    /* JADX INFO: renamed from: ЍЍ040D040D040D040D040D, reason: contains not printable characters */
    public static int f326040D040D040D040D040D = 0;

    /* JADX INFO: renamed from: ѩ0469ѩѩѩѩѩ, reason: contains not printable characters */
    public static int f3270469 = 1;

    /* JADX INFO: renamed from: ѩѩ0469ѩѩѩѩ, reason: contains not printable characters */
    public static int f3280469 = 2;

    static {
        AFAAuthenticationChallengeRequest$$serializer aFAAuthenticationChallengeRequest$$serializer = new AFAAuthenticationChallengeRequest$$serializer();
        INSTANCE = aFAAuthenticationChallengeRequest$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("afa_authentication_challenge_request", aFAAuthenticationChallengeRequest$$serializer, 1);
        pluginGeneratedSerialDescriptor.addElement("data", false);
        descriptor = pluginGeneratedSerialDescriptor;
        int i = f325040D040D040D040D040D;
        int i2 = f3270469;
        if (((i + i2) * i) % f3280469 != 0) {
            if ((i * (i2 + i)) % m7420469() != 0) {
                f325040D040D040D040D040D = 42;
                f326040D040D040D040D040D = m73904690469();
            }
            f325040D040D040D040D040D = 35;
            f326040D040D040D040D040D = 91;
        }
    }

    private AFAAuthenticationChallengeRequest$$serializer() {
    }

    /* JADX INFO: renamed from: ѩ04690469ѩѩѩѩ, reason: contains not printable characters */
    public static int m73904690469() {
        return 73;
    }

    /* JADX INFO: renamed from: ѩ0469ѩ0469ѩѩѩ, reason: contains not printable characters */
    public static int m74004690469() {
        return 0;
    }

    /* JADX INFO: renamed from: ѩѩ04690469ѩѩѩ, reason: contains not printable characters */
    public static int m74104690469() {
        return 1;
    }

    /* JADX INFO: renamed from: ѩѩѩ0469ѩѩѩ, reason: contains not printable characters */
    public static int m7420469() {
        return 2;
    }

    @NotNull
    public KSerializer<?>[] childSerializers() {
        int i = f325040D040D040D040D040D;
        if (((f3270469 + i) * i) % m7420469() != f326040D040D040D040D040D) {
            int i2 = f325040D040D040D040D040D;
            if (((f3270469 + i2) * i2) % f3280469 != m74004690469()) {
                f325040D040D040D040D040D = 19;
                f326040D040D040D040D040D = m73904690469();
            }
            f325040D040D040D040D040D = m73904690469();
            f326040D040D040D040D040D = m73904690469();
        }
        return new KSerializer[]{AFAAuthenticationChallengeRequest$Data$$serializer.INSTANCE};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    @NotNull
    public AFAAuthenticationChallengeRequest deserialize(@NotNull Decoder decoder) throws UnknownFieldException {
        Object objDecodeSerializableElement;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        int i = 1;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, AFAAuthenticationChallengeRequest$Data$$serializer.INSTANCE, (Object) null);
        } else {
            boolean z = true;
            int i2 = 0;
            objDecodeSerializableElement = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    int iM73904690469 = m73904690469();
                    if ((iM73904690469 * (f3270469 + iM73904690469)) % f3280469 != 0) {
                        f325040D040D040D040D040D = m73904690469();
                        f326040D040D040D040D040D = 20;
                    }
                    z = false;
                } else {
                    if (iDecodeElementIndex != 0) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, AFAAuthenticationChallengeRequest$Data$$serializer.INSTANCE, objDecodeSerializableElement);
                    int i3 = f325040D040D040D040D040D;
                    if ((i3 * (f3270469 + i3)) % f3280469 != 0) {
                        f325040D040D040D040D040D = m73904690469();
                        f326040D040D040D040D040D = 94;
                    }
                    i2 = 1;
                }
            }
            i = i2;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new AFAAuthenticationChallengeRequest(i, (AFAAuthenticationChallengeRequest.Data) objDecodeSerializableElement, null);
    }

    @NotNull
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public void serialize(@NotNull Encoder encoder, @NotNull AFAAuthenticationChallengeRequest value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        int i = f325040D040D040D040D040D;
        if (((f3270469 + i) * i) % f3280469 != m74004690469()) {
            f325040D040D040D040D040D = m73904690469();
            f326040D040D040D040D040D = 57;
        }
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        AFAAuthenticationChallengeRequest.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        int i2 = f325040D040D040D040D040D;
        if (((f3270469 + i2) * i2) % f3280469 != f326040D040D040D040D040D) {
            f325040D040D040D040D040D = 78;
            f326040D040D040D040D040D = m73904690469();
        }
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @NotNull
    public KSerializer<?>[] typeParametersSerializers() {
        int i = f325040D040D040D040D040D;
        if (((f3270469 + i) * i) % f3280469 != f326040D040D040D040D040D) {
            f325040D040D040D040D040D = 56;
            f326040D040D040D040D040D = 91;
        }
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }

    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m743deserialize(Decoder decoder) {
        int i = f325040D040D040D040D040D;
        if (((f3270469 + i) * i) % f3280469 != f326040D040D040D040D040D) {
            f325040D040D040D040D040D = m73904690469();
            f326040D040D040D040D040D = m73904690469();
        }
        return deserialize(decoder);
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int iM74104690469 = f325040D040D040D040D040D + m74104690469();
        int i = f325040D040D040D040D040D;
        int i2 = iM74104690469 * i;
        int i3 = f3280469;
        if (((f3270469 + i) * i) % i3 != f326040D040D040D040D040D) {
            f325040D040D040D040D040D = m73904690469();
            f326040D040D040D040D040D = m73904690469();
        }
        if (i2 % i3 != f326040D040D040D040D040D) {
            f325040D040D040D040D040D = m73904690469();
            f326040D040D040D040D040D = 35;
        }
        serialize(encoder, (AFAAuthenticationChallengeRequest) obj);
    }
}
