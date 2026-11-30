package a9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.b2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KType;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lu8/b2;", "a", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lu8/b2;", "La9/e;", "c", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)La9/e;", "Lkotlin/reflect/KType;", "kType", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlin/reflect/KType;)Z", "navigation-common_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class f {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[e.values().length];
            try {
                iArr[e.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.STRING_NULLABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e.INT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[e.BOOL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[e.DOUBLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[e.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[e.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[e.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[e.INT_NULLABLE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[e.BOOL_NULLABLE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[e.DOUBLE_NULLABLE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[e.FLOAT_NULLABLE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[e.LONG_NULLABLE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[e.INT_ARRAY.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[e.BOOL_ARRAY.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[e.DOUBLE_ARRAY.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[e.FLOAT_ARRAY.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[e.LONG_ARRAY.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[e.ARRAY.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[e.LIST.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[e.ENUM_NULLABLE.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            a = iArr;
        }
    }

    @NotNull
    public static final b2<?> a(@NotNull SerialDescriptor serialDescriptor) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "<this>");
        e eVarC = c(serialDescriptor);
        int[] iArr = a.a;
        switch (iArr[eVarC.ordinal()]) {
            case 1:
                return d.a.i();
            case 2:
                return b2.q;
            case 3:
                return b2.d;
            case 4:
                return b2.n;
            case 5:
                return d.a.e();
            case 6:
                return b2.k;
            case 7:
                return b2.h;
            case 8:
                return g.b(serialDescriptor);
            case 9:
                return d.a.g();
            case 10:
                return d.a.a();
            case 11:
                return d.a.d();
            case 12:
                return d.a.f();
            case 13:
                return d.a.h();
            case 14:
                return b2.f;
            case 15:
                return b2.o;
            case 16:
                return d.a.b();
            case 17:
                return b2.l;
            case 18:
                return b2.i;
            case 19:
                int i = iArr[c(serialDescriptor.getElementDescriptor(0)).ordinal()];
                if (i != 1) {
                    return i != 2 ? p.t : d.a.j();
                }
                return b2.r;
            case 20:
                switch (iArr[c(serialDescriptor.getElementDescriptor(0)).ordinal()]) {
                    case 1:
                        return b2.s;
                    case 2:
                        return d.a.k();
                    case 3:
                        return b2.g;
                    case 4:
                        return b2.p;
                    case 5:
                        return d.a.c();
                    case 6:
                        return b2.m;
                    case 7:
                        return b2.j;
                    case 8:
                        return g.c(serialDescriptor);
                    default:
                        return p.t;
                }
            case 21:
                return g.d(serialDescriptor);
            default:
                return p.t;
        }
    }

    public static final boolean b(@NotNull SerialDescriptor serialDescriptor, @NotNull KType kType) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "<this>");
        Intrinsics.checkNotNullParameter(kType, "kType");
        if (serialDescriptor.isNullable() != kType.isMarkedNullable()) {
            return false;
        }
        KSerializer kSerializerSerializerOrNull = SerializersKt.serializerOrNull(kType);
        if (kSerializerSerializerOrNull != null) {
            return Intrinsics.areEqual(serialDescriptor, kSerializerSerializerOrNull.getDescriptor());
        }
        throw new IllegalStateException(("Cannot find KSerializer for [" + serialDescriptor.getSerialName() + "]. If applicable, custom KSerializers for custom and third-party KType is currently not supported when declared directly on a class field via @Serializable(with = ...). Please use @Serializable or @Serializable(with = ...) on the class or object declaration.").toString());
    }

    private static final e c(SerialDescriptor serialDescriptor) {
        String strReplace$default = StringsKt.replace$default(serialDescriptor.getSerialName(), "?", ResidentOffersDataFactory.EMPTY_STRING, false, 4, (Object) null);
        if (Intrinsics.areEqual(serialDescriptor.getKind(), SerialKind.ENUM.INSTANCE)) {
            return serialDescriptor.isNullable() ? e.ENUM_NULLABLE : e.ENUM;
        }
        if (Intrinsics.areEqual(strReplace$default, "kotlin.Int")) {
            return serialDescriptor.isNullable() ? e.INT_NULLABLE : e.INT;
        }
        if (Intrinsics.areEqual(strReplace$default, "kotlin.Boolean")) {
            return serialDescriptor.isNullable() ? e.BOOL_NULLABLE : e.BOOL;
        }
        if (Intrinsics.areEqual(strReplace$default, "kotlin.Double")) {
            return serialDescriptor.isNullable() ? e.DOUBLE_NULLABLE : e.DOUBLE;
        }
        if (Intrinsics.areEqual(strReplace$default, "kotlin.Float")) {
            return serialDescriptor.isNullable() ? e.FLOAT_NULLABLE : e.FLOAT;
        }
        if (Intrinsics.areEqual(strReplace$default, "kotlin.Long")) {
            return serialDescriptor.isNullable() ? e.LONG_NULLABLE : e.LONG;
        }
        if (Intrinsics.areEqual(strReplace$default, "kotlin.String")) {
            return serialDescriptor.isNullable() ? e.STRING_NULLABLE : e.STRING;
        }
        if (Intrinsics.areEqual(strReplace$default, "kotlin.IntArray")) {
            return e.INT_ARRAY;
        }
        if (Intrinsics.areEqual(strReplace$default, "kotlin.DoubleArray")) {
            return e.DOUBLE_ARRAY;
        }
        if (Intrinsics.areEqual(strReplace$default, "kotlin.BooleanArray")) {
            return e.BOOL_ARRAY;
        }
        if (Intrinsics.areEqual(strReplace$default, "kotlin.FloatArray")) {
            return e.FLOAT_ARRAY;
        }
        if (Intrinsics.areEqual(strReplace$default, "kotlin.LongArray")) {
            return e.LONG_ARRAY;
        }
        if (Intrinsics.areEqual(strReplace$default, "kotlin.Array")) {
            return e.ARRAY;
        }
        return StringsKt.startsWith$default(strReplace$default, "kotlin.collections.ArrayList", false, 2, (Object) null) ? e.LIST : e.UNKNOWN;
    }
}
