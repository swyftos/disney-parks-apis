package db;

import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ldb/a;", "Ldb/l;", "", "<init>", "()V", "Ldb/f;", "encoder", "value", "", "encode", "(Ldb/f;Ljava/lang/Object;)V", "Ldb/d;", "decoder", "decode", "(Ldb/d;)Ljava/lang/Object;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class a implements l<Object> {

    @NotNull
    public static final a a = new a();

    /* JADX INFO: renamed from: db.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class C0031a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[m.values().length];
            try {
                iArr[m.TYPE_BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m.TYPE_BYTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[m.TYPE_SHORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[m.TYPE_INT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[m.TYPE_LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[m.TYPE_FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[m.TYPE_DOUBLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[m.TYPE_CHAR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[m.TYPE_STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[m.TYPE_NULL.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            a = iArr;
        }
    }

    private a() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // db.j
    @Nullable
    public Object decode(@NotNull d decoder) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        switch (C0031a.a[m.values()[decoder.decodeInt()].ordinal()]) {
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @Override // db.k
    public void encode(@NotNull f encoder, @Nullable Object value) throws NotImplementedError {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        if (value instanceof Boolean) {
            g.f(encoder, m.TYPE_BOOLEAN);
            encoder.encodeBoolean(((Boolean) value).booleanValue());
            return;
        }
        if (value instanceof Byte) {
            g.f(encoder, m.TYPE_BYTE);
            encoder.encodeByte(((Number) value).byteValue());
            return;
        }
        if (value instanceof Short) {
            g.f(encoder, m.TYPE_SHORT);
            encoder.encodeShort(((Number) value).shortValue());
            return;
        }
        if (value instanceof Integer) {
            g.f(encoder, m.TYPE_INT);
            encoder.encodeInt(((Number) value).intValue());
            return;
        }
        if (value instanceof Long) {
            g.f(encoder, m.TYPE_LONG);
            encoder.encodeLong(((Number) value).longValue());
            return;
        }
        if (value instanceof Float) {
            g.f(encoder, m.TYPE_FLOAT);
            encoder.encodeFloat(((Number) value).floatValue());
            return;
        }
        if (value instanceof Double) {
            g.f(encoder, m.TYPE_DOUBLE);
            encoder.encodeDouble(((Number) value).doubleValue());
            return;
        }
        if (value instanceof Character) {
            g.f(encoder, m.TYPE_CHAR);
            encoder.encodeChar(((Character) value).charValue());
        } else if (value instanceof String) {
            g.f(encoder, m.TYPE_STRING);
            encoder.encodeString((String) value);
        } else {
            if (value == null) {
                g.f(encoder, m.TYPE_NULL);
                return;
            }
            throw new NotImplementedError("Unsupported value type: " + value.getClass());
        }
    }
}
