package kotlin.reflect.jvm.internal.impl.km.internal;

import com.disney.wdpro.apcommerce.PassesResourceConstants;
import java.util.Iterator;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.km.ClassNameKt;
import kotlin.reflect.jvm.internal.impl.km.KmAnnotation;
import kotlin.reflect.jvm.internal.impl.km.KmAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.serialization.StringTable;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class WriteUtilsKt {
    public static final int getClassNameIndex(@NotNull StringTable stringTable, @NotNull String str) {
        Intrinsics.checkNotNullParameter(stringTable, "<this>");
        Intrinsics.checkNotNullParameter(str, PassesResourceConstants.AffiliationConstants.NAME);
        if (!ClassNameKt.isLocalClassName(str)) {
            return stringTable.getQualifiedClassNameIndex(str, false);
        }
        String strSubstring = str.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return stringTable.getQualifiedClassNameIndex(strSubstring, true);
    }

    @NotNull
    public static final ProtoBuf.Annotation.Builder writeAnnotation(@NotNull KmAnnotation kmAnnotation, @NotNull StringTable stringTable) {
        Intrinsics.checkNotNullParameter(kmAnnotation, "<this>");
        Intrinsics.checkNotNullParameter(stringTable, "strings");
        ProtoBuf.Annotation.Builder builderNewBuilder = ProtoBuf.Annotation.newBuilder();
        builderNewBuilder.setId(getClassNameIndex(stringTable, kmAnnotation.getClassName()));
        for (Map.Entry<String, KmAnnotationArgument> entry : kmAnnotation.getArguments().entrySet()) {
            String key = entry.getKey();
            KmAnnotationArgument value = entry.getValue();
            ProtoBuf.Annotation.Argument.Builder builderNewBuilder2 = ProtoBuf.Annotation.Argument.newBuilder();
            builderNewBuilder2.setNameId(stringTable.getStringIndex(key));
            builderNewBuilder2.setValue(writeAnnotationArgument(value, stringTable).build());
            builderNewBuilder.addArgument(builderNewBuilder2);
        }
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "apply(...)");
        return builderNewBuilder;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final ProtoBuf.Annotation.Argument.Value.Builder writeAnnotationArgument(@NotNull KmAnnotationArgument kmAnnotationArgument, @NotNull StringTable stringTable) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(kmAnnotationArgument, "<this>");
        Intrinsics.checkNotNullParameter(stringTable, "strings");
        ProtoBuf.Annotation.Argument.Value.Builder builderNewBuilder = ProtoBuf.Annotation.Argument.Value.newBuilder();
        if (kmAnnotationArgument instanceof KmAnnotationArgument.ByteValue) {
            builderNewBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.BYTE);
            builderNewBuilder.setIntValue(((KmAnnotationArgument.ByteValue) kmAnnotationArgument).getValue().byteValue());
        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.CharValue) {
            builderNewBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.CHAR);
            builderNewBuilder.setIntValue(((KmAnnotationArgument.CharValue) kmAnnotationArgument).getValue().charValue());
        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.ShortValue) {
            builderNewBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.SHORT);
            builderNewBuilder.setIntValue(((KmAnnotationArgument.ShortValue) kmAnnotationArgument).getValue().shortValue());
        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.IntValue) {
            builderNewBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.INT);
            builderNewBuilder.setIntValue(((KmAnnotationArgument.IntValue) kmAnnotationArgument).getValue().intValue());
        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.LongValue) {
            builderNewBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.LONG);
            builderNewBuilder.setIntValue(((KmAnnotationArgument.LongValue) kmAnnotationArgument).getValue().longValue());
        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.FloatValue) {
            builderNewBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.FLOAT);
            builderNewBuilder.setFloatValue(((KmAnnotationArgument.FloatValue) kmAnnotationArgument).getValue().floatValue());
        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.DoubleValue) {
            builderNewBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.DOUBLE);
            builderNewBuilder.setDoubleValue(((KmAnnotationArgument.DoubleValue) kmAnnotationArgument).getValue().doubleValue());
        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.BooleanValue) {
            builderNewBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.BOOLEAN);
            builderNewBuilder.setIntValue(((KmAnnotationArgument.BooleanValue) kmAnnotationArgument).getValue().booleanValue() ? 1L : 0L);
        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.UByteValue) {
            builderNewBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.BYTE);
            builderNewBuilder.setIntValue(((long) ((KmAnnotationArgument.UByteValue) kmAnnotationArgument).m299getValuew2LRezQ()) & 255);
            builderNewBuilder.setFlags(Flags.IS_UNSIGNED.toFlags(Boolean.TRUE));
        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.UShortValue) {
            builderNewBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.SHORT);
            builderNewBuilder.setIntValue(((long) ((KmAnnotationArgument.UShortValue) kmAnnotationArgument).m302getValueMh2AYeg()) & 65535);
            builderNewBuilder.setFlags(Flags.IS_UNSIGNED.toFlags(Boolean.TRUE));
        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.UIntValue) {
            builderNewBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.INT);
            builderNewBuilder.setIntValue(((long) ((KmAnnotationArgument.UIntValue) kmAnnotationArgument).m300getValuepVg5ArA()) & 4294967295L);
            builderNewBuilder.setFlags(Flags.IS_UNSIGNED.toFlags(Boolean.TRUE));
        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.ULongValue) {
            builderNewBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.LONG);
            builderNewBuilder.setIntValue(((KmAnnotationArgument.ULongValue) kmAnnotationArgument).m301getValuesVKNKU());
            builderNewBuilder.setFlags(Flags.IS_UNSIGNED.toFlags(Boolean.TRUE));
        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.StringValue) {
            builderNewBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.STRING);
            builderNewBuilder.setStringValue(stringTable.getStringIndex(((KmAnnotationArgument.StringValue) kmAnnotationArgument).getValue()));
        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.KClassValue) {
            builderNewBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.CLASS);
            builderNewBuilder.setClassId(getClassNameIndex(stringTable, ((KmAnnotationArgument.KClassValue) kmAnnotationArgument).getClassName()));
        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.ArrayKClassValue) {
            builderNewBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.CLASS);
            KmAnnotationArgument.ArrayKClassValue arrayKClassValue = (KmAnnotationArgument.ArrayKClassValue) kmAnnotationArgument;
            builderNewBuilder.setClassId(getClassNameIndex(stringTable, arrayKClassValue.getClassName()));
            builderNewBuilder.setArrayDimensionCount(arrayKClassValue.getArrayDimensionCount());
        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.EnumValue) {
            builderNewBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.ENUM);
            KmAnnotationArgument.EnumValue enumValue = (KmAnnotationArgument.EnumValue) kmAnnotationArgument;
            builderNewBuilder.setClassId(getClassNameIndex(stringTable, enumValue.getEnumClassName()));
            builderNewBuilder.setEnumValueId(stringTable.getStringIndex(enumValue.getEnumEntryName()));
        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.AnnotationValue) {
            builderNewBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.ANNOTATION);
            builderNewBuilder.setAnnotation(writeAnnotation(((KmAnnotationArgument.AnnotationValue) kmAnnotationArgument).getAnnotation(), stringTable).build());
        } else {
            if (!(kmAnnotationArgument instanceof KmAnnotationArgument.ArrayValue)) {
                throw new NoWhenBranchMatchedException();
            }
            builderNewBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.ARRAY);
            Iterator<KmAnnotationArgument> it = ((KmAnnotationArgument.ArrayValue) kmAnnotationArgument).getElements().iterator();
            while (it.hasNext()) {
                builderNewBuilder.addArrayElement(writeAnnotationArgument(it.next(), stringTable));
            }
        }
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "apply(...)");
        return builderNewBuilder;
    }
}
