package apptentive.com.android.serialization;

import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: extensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lapptentive/com/android/serialization/BasicTypeSerializer;", "Lapptentive/com/android/serialization/TypeSerializer;", "", "()V", "decode", "decoder", "Lapptentive/com/android/serialization/Decoder;", "encode", "", "encoder", "Lapptentive/com/android/serialization/Encoder;", "value", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BasicTypeSerializer implements TypeSerializer<Object> {
    public static final BasicTypeSerializer INSTANCE = new BasicTypeSerializer();

    /* JADX INFO: compiled from: extensions.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ValueType.values().length];
            try {
                iArr[ValueType.TYPE_BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ValueType.TYPE_BYTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ValueType.TYPE_SHORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ValueType.TYPE_INT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ValueType.TYPE_LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ValueType.TYPE_FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ValueType.TYPE_DOUBLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ValueType.TYPE_CHAR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ValueType.TYPE_STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ValueType.TYPE_NULL.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // apptentive.com.android.serialization.TypeDecoder
    public Object decode(Decoder decoder) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        switch (WhenMappings.$EnumSwitchMapping$0[ValueType.values()[decoder.decodeInt()].ordinal()]) {
            case 1:
                return Boolean.valueOf(decoder.decodeBoolean());
            case 2:
                return Byte.valueOf(decoder.decodeByte());
            case 3:
                return Short.valueOf(decoder.decodeShort());
            case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                return Integer.valueOf(decoder.decodeInt());
            case 5:
                return Long.valueOf(decoder.decodeLong());
            case 6:
                return Float.valueOf(decoder.decodeFloat());
            case 7:
                return Double.valueOf(decoder.decodeDouble());
            case 8:
                return Character.valueOf(decoder.decodeChar());
            case 9:
                return decoder.decodeString();
            case 10:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private BasicTypeSerializer() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @Override // apptentive.com.android.serialization.TypeEncoder
    public void encode(Encoder encoder, Object value) throws NotImplementedError {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        if (value instanceof Boolean) {
            ExtensionsKt.encodeEnum(encoder, ValueType.TYPE_BOOLEAN);
            encoder.encodeBoolean(((Boolean) value).booleanValue());
            return;
        }
        if (value instanceof Byte) {
            ExtensionsKt.encodeEnum(encoder, ValueType.TYPE_BYTE);
            encoder.encodeByte(((Number) value).byteValue());
            return;
        }
        if (value instanceof Short) {
            ExtensionsKt.encodeEnum(encoder, ValueType.TYPE_SHORT);
            encoder.encodeShort(((Number) value).shortValue());
            return;
        }
        if (value instanceof Integer) {
            ExtensionsKt.encodeEnum(encoder, ValueType.TYPE_INT);
            encoder.encodeInt(((Number) value).intValue());
            return;
        }
        if (value instanceof Long) {
            ExtensionsKt.encodeEnum(encoder, ValueType.TYPE_LONG);
            encoder.encodeLong(((Number) value).longValue());
            return;
        }
        if (value instanceof Float) {
            ExtensionsKt.encodeEnum(encoder, ValueType.TYPE_FLOAT);
            encoder.encodeFloat(((Number) value).floatValue());
            return;
        }
        if (value instanceof Double) {
            ExtensionsKt.encodeEnum(encoder, ValueType.TYPE_DOUBLE);
            encoder.encodeDouble(((Number) value).doubleValue());
            return;
        }
        if (value instanceof Character) {
            ExtensionsKt.encodeEnum(encoder, ValueType.TYPE_CHAR);
            encoder.encodeChar(((Character) value).charValue());
        } else if (value instanceof String) {
            ExtensionsKt.encodeEnum(encoder, ValueType.TYPE_STRING);
            encoder.encodeString((String) value);
        } else {
            if (value == null) {
                ExtensionsKt.encodeEnum(encoder, ValueType.TYPE_NULL);
                return;
            }
            throw new NotImplementedError("Unsupported value type: " + value.getClass());
        }
    }
}
