package apptentive.com.android.serialization;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: extensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0002\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0001*\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\n\u001a\u00020\u0003*\u00020\u00002\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\tH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a5\u0010\u0011\u001a\u00020\u0003\"\u0004\b\u0000\u0010\f*\u00020\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a-\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015\"\u0004\b\u0000\u0010\f*\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a)\u0010\u001a\u001a\u00020\u0003*\u00020\u00002\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001aS\u0010\u001a\u001a\u00020\u0003\"\b\b\u0000\u0010\u001c*\u00020\u0019\"\u0004\b\u0001\u0010\f*\u00020\u00002\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u000fH\u0007¢\u0006\u0004\b\u001a\u0010\u001e\u001a!\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018*\u00020\u0006H\u0007¢\u0006\u0004\b\u001f\u0010 \u001aK\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"\"\b\b\u0000\u0010\u001c*\u00020\u0019\"\u0004\b\u0001\u0010\f*\u00020\u00062\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013H\u0007¢\u0006\u0004\b\u001f\u0010#¨\u0006$"}, d2 = {"Lapptentive/com/android/serialization/Encoder;", "", "value", "", "encodeNullableString", "(Lapptentive/com/android/serialization/Encoder;Ljava/lang/String;)V", "Lapptentive/com/android/serialization/Decoder;", "decodeNullableString", "(Lapptentive/com/android/serialization/Decoder;)Ljava/lang/String;", "", "encodeEnum", "(Lapptentive/com/android/serialization/Encoder;Ljava/lang/Enum;)V", "Value", "", "obj", "Lapptentive/com/android/serialization/TypeEncoder;", "valueEncoder", "encodeSet", "(Lapptentive/com/android/serialization/Encoder;Ljava/util/Set;Lapptentive/com/android/serialization/TypeEncoder;)V", "Lapptentive/com/android/serialization/TypeDecoder;", "valueDecoder", "", "decodeSet", "(Lapptentive/com/android/serialization/Decoder;Lapptentive/com/android/serialization/TypeDecoder;)Ljava/util/Set;", "", "", "encodeMap", "(Lapptentive/com/android/serialization/Encoder;Ljava/util/Map;)V", "Key", "keyEncoder", "(Lapptentive/com/android/serialization/Encoder;Ljava/util/Map;Lapptentive/com/android/serialization/TypeEncoder;Lapptentive/com/android/serialization/TypeEncoder;)V", "decodeMap", "(Lapptentive/com/android/serialization/Decoder;)Ljava/util/Map;", "keyDecoder", "", "(Lapptentive/com/android/serialization/Decoder;Lapptentive/com/android/serialization/TypeDecoder;Lapptentive/com/android/serialization/TypeDecoder;)Ljava/util/Map;", "apptentive-core_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ExtensionsKt {
    public static final void encodeNullableString(Encoder encoder, String str) {
        Intrinsics.checkNotNullParameter(encoder, "<this>");
        encoder.encodeBoolean(str != null);
        if (str != null) {
            encoder.encodeString(str);
        }
    }

    public static final String decodeNullableString(Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "<this>");
        if (decoder.decodeBoolean()) {
            return decoder.decodeString();
        }
        return null;
    }

    public static final void encodeEnum(Encoder encoder, Enum<?> r2) {
        Intrinsics.checkNotNullParameter(encoder, "<this>");
        Intrinsics.checkNotNullParameter(r2, "value");
        encoder.encodeInt(r2.ordinal());
    }

    public static final <Value> void encodeSet(Encoder encoder, Set<? extends Value> set, TypeEncoder<? super Value> typeEncoder) {
        Intrinsics.checkNotNullParameter(encoder, "<this>");
        Intrinsics.checkNotNullParameter(set, "obj");
        Intrinsics.checkNotNullParameter(typeEncoder, "valueEncoder");
        encoder.encodeInt(set.size());
        Iterator<? extends Value> it = set.iterator();
        while (it.hasNext()) {
            typeEncoder.encode(encoder, it.next());
        }
    }

    public static final <Value> Set<Value> decodeSet(Decoder decoder, TypeDecoder<? extends Value> typeDecoder) {
        Intrinsics.checkNotNullParameter(decoder, "<this>");
        Intrinsics.checkNotNullParameter(typeDecoder, "valueDecoder");
        int iDecodeInt = decoder.decodeInt();
        if (iDecodeInt == 0) {
            return new LinkedHashSet();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i = 0; i < iDecodeInt; i++) {
            linkedHashSet.add(typeDecoder.decode(decoder));
        }
        return linkedHashSet;
    }

    public static final void encodeMap(Encoder encoder, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(encoder, "<this>");
        Intrinsics.checkNotNullParameter(map, "obj");
        encodeMap(encoder, map, StringSerializer.INSTANCE, BasicTypeSerializer.INSTANCE);
    }

    public static final <Key, Value> void encodeMap(Encoder encoder, Map<Key, ? extends Value> map, TypeEncoder<? super Key> typeEncoder, TypeEncoder<? super Value> typeEncoder2) {
        Intrinsics.checkNotNullParameter(encoder, "<this>");
        Intrinsics.checkNotNullParameter(map, "obj");
        Intrinsics.checkNotNullParameter(typeEncoder, "keyEncoder");
        Intrinsics.checkNotNullParameter(typeEncoder2, "valueEncoder");
        encoder.encodeInt(map.size());
        for (Map.Entry<Key, ? extends Value> entry : map.entrySet()) {
            Object key = entry.getKey();
            Value value = entry.getValue();
            typeEncoder.encode(encoder, key);
            typeEncoder2.encode(encoder, value);
        }
    }

    public static final Map<String, Object> decodeMap(Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "<this>");
        return decodeMap(decoder, StringSerializer.INSTANCE, BasicTypeSerializer.INSTANCE);
    }

    public static final <Key, Value> Map<Key, Value> decodeMap(Decoder decoder, TypeDecoder<? extends Key> typeDecoder, TypeDecoder<? extends Value> typeDecoder2) {
        Intrinsics.checkNotNullParameter(decoder, "<this>");
        Intrinsics.checkNotNullParameter(typeDecoder, "keyDecoder");
        Intrinsics.checkNotNullParameter(typeDecoder2, "valueDecoder");
        int iDecodeInt = decoder.decodeInt();
        if (iDecodeInt == 0) {
            return new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i = 0; i < iDecodeInt; i++) {
            linkedHashMap.put(typeDecoder.decode(decoder), typeDecoder2.decode(decoder));
        }
        return linkedHashMap;
    }
}
