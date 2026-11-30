package p000kotlin.reflect.jvm.internal.impl.km.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p000kotlin.reflect.jvm.internal.impl.km.Attributes;
import p000kotlin.reflect.jvm.internal.impl.km.InconsistentKotlinMetadataException;
import p000kotlin.reflect.jvm.internal.impl.km.KmAnnotationArgument;
import p000kotlin.reflect.jvm.internal.impl.km.KmClassifier;
import p000kotlin.reflect.jvm.internal.impl.km.KmEffectInvocationKind;
import p000kotlin.reflect.jvm.internal.impl.km.KmEffectType;
import p000kotlin.reflect.jvm.internal.impl.km.KmFlexibleTypeUpperBound;
import p000kotlin.reflect.jvm.internal.impl.km.KmProperty;
import p000kotlin.reflect.jvm.internal.impl.km.KmPropertyAccessorAttributes;
import p000kotlin.reflect.jvm.internal.impl.km.KmType;
import p000kotlin.reflect.jvm.internal.impl.km.KmTypeParameter;
import p000kotlin.reflect.jvm.internal.impl.km.KmTypeProjection;
import p000kotlin.reflect.jvm.internal.impl.km.KmValueParameter;
import p000kotlin.reflect.jvm.internal.impl.km.KmVariance;
import p000kotlin.reflect.jvm.internal.impl.km.KmVersion;
import p000kotlin.reflect.jvm.internal.impl.km.KmVersionRequirement;
import p000kotlin.reflect.jvm.internal.impl.km.KmVersionRequirementLevel;
import p000kotlin.reflect.jvm.internal.impl.km.KmVersionRequirementVersionKind;
import p000kotlin.reflect.jvm.internal.impl.km.internal.extensions.MetadataExtensions;
import p000kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import p000kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import p000kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirement;
import p000kotlin.reflect.jvm.internal.impl.metadata.serialization.MutableVersionRequirementTable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension({"SMAP\nWriters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Writers.kt\nkotlin/metadata/internal/WritersKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,429:1\n1869#2,2:430\n1869#2,2:432\n1869#2,2:434\n1869#2,2:437\n1869#2,2:439\n1617#2,9:441\n1869#2:450\n1870#2:452\n1626#2:453\n1869#2,2:454\n1563#2:456\n1634#2,3:457\n1563#2:460\n1634#2,3:461\n1563#2:464\n1634#2,3:465\n1563#2:468\n1634#2,3:469\n1617#2,9:472\n1869#2:481\n1870#2:483\n1626#2:484\n1869#2,2:485\n1869#2,2:487\n1563#2:489\n1634#2,3:490\n1563#2:493\n1634#2,3:494\n1617#2,9:497\n1869#2:506\n1870#2:508\n1626#2:509\n1869#2,2:510\n1869#2,2:512\n1563#2:514\n1634#2,3:515\n1563#2:518\n1634#2,3:519\n1617#2,9:522\n1869#2:531\n1870#2:533\n1626#2:534\n1869#2,2:535\n1869#2,2:537\n1563#2:539\n1634#2,3:540\n1563#2:543\n1634#2,3:544\n1563#2:547\n1634#2,3:548\n1563#2:551\n1634#2,3:552\n1#3:436\n1#3:451\n1#3:482\n1#3:507\n1#3:532\n*S KotlinDebug\n*F\n+ 1 Writers.kt\nkotlin/metadata/internal/WritersKt\n*L\n39#1:430,2\n42#1:432,2\n85#1:434,2\n97#1:437,2\n112#1:439,2\n115#1:441,9\n115#1:450\n115#1:452\n115#1:453\n116#1:454,2\n130#1:456\n130#1:457,3\n133#1:460\n133#1:461,3\n134#1:464\n134#1:465,3\n135#1:468\n135#1:469,3\n137#1:472,9\n137#1:481\n137#1:483\n137#1:484\n142#1:485,2\n157#1:487,2\n162#1:489\n162#1:490,3\n163#1:493\n163#1:494,3\n167#1:497,9\n167#1:506\n167#1:508\n167#1:509\n169#1:510,2\n198#1:512,2\n212#1:514\n212#1:515,3\n215#1:518\n215#1:519,3\n216#1:522,9\n216#1:531\n216#1:533\n216#1:534\n217#1:535,2\n273#1:537,2\n282#1:539\n282#1:540,3\n292#1:543\n292#1:544,3\n327#1:547\n327#1:548,3\n328#1:551\n328#1:552,3\n115#1:451\n137#1:482\n167#1:507\n216#1:532\n*E\n"})
public final class WritersKt {

    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[KmVersionRequirementVersionKind.values().length];
            try {
                iArr[KmVersionRequirementVersionKind.LANGUAGE_VERSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KmVersionRequirementVersionKind.COMPILER_VERSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KmVersionRequirementVersionKind.API_VERSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[KmVersionRequirementVersionKind.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[KmVersionRequirementLevel.values().length];
            try {
                iArr2[KmVersionRequirementLevel.WARNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[KmVersionRequirementLevel.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[KmVersionRequirementLevel.HIDDEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[KmEffectType.values().length];
            try {
                iArr3[KmEffectType.RETURNS_CONSTANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[KmEffectType.CALLS.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[KmEffectType.RETURNS_NOT_NULL.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[KmEffectInvocationKind.values().length];
            try {
                iArr4[KmEffectInvocationKind.AT_MOST_ONCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[KmEffectInvocationKind.EXACTLY_ONCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr4[KmEffectInvocationKind.AT_LEAST_ONCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final ProtoBuf.Property.Builder writeProperty(@NotNull WriteContext writeContext, @NotNull KmProperty kmProperty) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(writeContext, "<this>");
        Intrinsics.checkNotNullParameter(kmProperty, "kmProperty");
        ProtoBuf.Property.Builder builderNewBuilder = ProtoBuf.Property.newBuilder();
        Iterator<T> it = kmProperty.getTypeParameters().iterator();
        while (it.hasNext()) {
            builderNewBuilder.addTypeParameter(writeTypeParameter(writeContext, (KmTypeParameter) it.next()).build());
        }
        KmType receiverParameterType = kmProperty.getReceiverParameterType();
        if (receiverParameterType != null) {
            builderNewBuilder.setReceiverType(writeType(writeContext, receiverParameterType).build());
        }
        List<KmValueParameter> contextParameters = kmProperty.getContextParameters();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(contextParameters, 10));
        Iterator<T> it2 = contextParameters.iterator();
        while (it2.hasNext()) {
            arrayList.add(writeValueParameter(writeContext, (KmValueParameter) it2.next()).build());
        }
        builderNewBuilder.addAllContextParameter(arrayList);
        List<KmValueParameter> contextParameters2 = kmProperty.getContextParameters();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(contextParameters2, 10));
        Iterator<T> it3 = contextParameters2.iterator();
        while (it3.hasNext()) {
            arrayList2.add(writeType(writeContext, ((KmValueParameter) it3.next()).getType()).build());
        }
        builderNewBuilder.addAllContextReceiverType(arrayList2);
        KmValueParameter setterParameter = kmProperty.getSetterParameter();
        if (setterParameter != null) {
            builderNewBuilder.setSetterValueParameter(writeValueParameter(writeContext, setterParameter).build());
        }
        builderNewBuilder.setReturnType(writeType(writeContext, kmProperty.getReturnType()).build());
        List<KmVersionRequirement> versionRequirements = kmProperty.getVersionRequirements();
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it4 = versionRequirements.iterator();
        while (it4.hasNext()) {
            Integer numWriteVersionRequirement = writeVersionRequirement(writeContext, (KmVersionRequirement) it4.next());
            if (numWriteVersionRequirement != null) {
                arrayList3.add(numWriteVersionRequirement);
            }
        }
        builderNewBuilder.addAllVersionRequirement(arrayList3);
        for (MetadataExtensions metadataExtensions : writeContext.getExtensions$kotlin_metadata()) {
            Intrinsics.checkNotNull(builderNewBuilder);
            metadataExtensions.writePropertyExtensions(kmProperty, builderNewBuilder, writeContext);
        }
        builderNewBuilder.setName(writeContext.get(kmProperty.getName()));
        int flags$kotlin_metadata = kmProperty.getFlags$kotlin_metadata();
        Flags.BooleanFlagField booleanFlagField = Flags.HAS_ANNOTATIONS;
        int flags = flags$kotlin_metadata | booleanFlagField.toFlags(Boolean.valueOf(!kmProperty.getAnnotations().isEmpty()));
        if (flags != ProtoBuf.Property.getDefaultInstance().getFlags()) {
            builderNewBuilder.setFlags(flags);
        }
        builderNewBuilder.setGetterFlags(kmProperty.getGetter().getFlags$kotlin_metadata() | booleanFlagField.toFlags(Boolean.valueOf(!kmProperty.getGetter().getAnnotations().isEmpty())));
        KmPropertyAccessorAttributes setter = kmProperty.getSetter();
        if (setter != null) {
            builderNewBuilder.setSetterFlags(booleanFlagField.toFlags(Boolean.valueOf(!setter.getAnnotations().isEmpty())) | setter.getFlags$kotlin_metadata());
        }
        Intrinsics.checkNotNull(builderNewBuilder);
        return builderNewBuilder;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final ProtoBuf.Type.Builder writeType(WriteContext writeContext, KmType kmType) throws NoWhenBranchMatchedException {
        ProtoBuf.Type.Builder builderNewBuilder = ProtoBuf.Type.newBuilder();
        KmClassifier classifier = kmType.getClassifier();
        if (classifier instanceof KmClassifier.Class) {
            builderNewBuilder.setClassName(writeContext.getClassName$kotlin_metadata(((KmClassifier.Class) classifier).getName()));
        } else if (classifier instanceof KmClassifier.TypeAlias) {
            builderNewBuilder.setTypeAliasName(writeContext.getClassName$kotlin_metadata(((KmClassifier.TypeAlias) classifier).getName()));
        } else {
            if (!(classifier instanceof KmClassifier.TypeParameter)) {
                throw new NoWhenBranchMatchedException();
            }
            builderNewBuilder.setTypeParameter(((KmClassifier.TypeParameter) classifier).getId());
        }
        Iterator<T> it = kmType.getArguments().iterator();
        while (it.hasNext()) {
            builderNewBuilder.addArgument(writeTypeProjection(writeContext, (KmTypeProjection) it.next()));
        }
        KmType abbreviatedType = kmType.getAbbreviatedType();
        if (abbreviatedType != null) {
            builderNewBuilder.setAbbreviatedType(writeType(writeContext, abbreviatedType).build());
        }
        KmType outerType = kmType.getOuterType();
        if (outerType != null) {
            builderNewBuilder.setOuterType(writeType(writeContext, outerType).build());
        }
        KmFlexibleTypeUpperBound flexibleTypeUpperBound = kmType.getFlexibleTypeUpperBound();
        if (flexibleTypeUpperBound != null) {
            ProtoBuf.Type.Builder builderWriteType = writeType(writeContext, flexibleTypeUpperBound.getType());
            String typeFlexibilityId = flexibleTypeUpperBound.getTypeFlexibilityId();
            if (typeFlexibilityId != null) {
                builderNewBuilder.setFlexibleTypeCapabilitiesId(writeContext.get(typeFlexibilityId));
            }
            builderNewBuilder.setFlexibleUpperBound(builderWriteType.build());
        }
        for (MetadataExtensions metadataExtensions : writeContext.getExtensions$kotlin_metadata()) {
            Intrinsics.checkNotNull(builderNewBuilder);
            metadataExtensions.writeTypeExtensions(kmType, builderNewBuilder, writeContext);
        }
        if (Attributes.isNullable(kmType)) {
            builderNewBuilder.setNullable(true);
        }
        int flags$kotlin_metadata = kmType.getFlags$kotlin_metadata() >> 1;
        if (flags$kotlin_metadata != ProtoBuf.Type.getDefaultInstance().getFlags()) {
            builderNewBuilder.setFlags(flags$kotlin_metadata);
        }
        Intrinsics.checkNotNull(builderNewBuilder);
        return builderNewBuilder;
    }

    private static final ProtoBuf.TypeParameter.Builder writeTypeParameter(WriteContext writeContext, KmTypeParameter kmTypeParameter) {
        ProtoBuf.TypeParameter.Builder builderNewBuilder = ProtoBuf.TypeParameter.newBuilder();
        Iterator<T> it = kmTypeParameter.getUpperBounds().iterator();
        while (it.hasNext()) {
            builderNewBuilder.addUpperBound(writeType(writeContext, (KmType) it.next()).build());
        }
        for (MetadataExtensions metadataExtensions : writeContext.getExtensions$kotlin_metadata()) {
            Intrinsics.checkNotNull(builderNewBuilder);
            metadataExtensions.writeTypeParameterExtensions(kmTypeParameter, builderNewBuilder, writeContext);
        }
        builderNewBuilder.setName(writeContext.get(kmTypeParameter.getName()));
        builderNewBuilder.setId(kmTypeParameter.getId());
        boolean zIsReified = Attributes.isReified(kmTypeParameter);
        if (zIsReified != ProtoBuf.TypeParameter.getDefaultInstance().getReified()) {
            builderNewBuilder.setReified(zIsReified);
        }
        if (kmTypeParameter.getVariance() == KmVariance.IN) {
            builderNewBuilder.setVariance(ProtoBuf.TypeParameter.Variance.IN);
        } else if (kmTypeParameter.getVariance() == KmVariance.OUT) {
            builderNewBuilder.setVariance(ProtoBuf.TypeParameter.Variance.OUT);
        }
        Intrinsics.checkNotNull(builderNewBuilder);
        return builderNewBuilder;
    }

    private static final ProtoBuf.Type.Argument.Builder writeTypeProjection(WriteContext writeContext, KmTypeProjection kmTypeProjection) {
        ProtoBuf.Type.Argument.Builder builderNewBuilder = ProtoBuf.Type.Argument.newBuilder();
        if (Intrinsics.areEqual(kmTypeProjection, KmTypeProjection.STAR)) {
            builderNewBuilder.setProjection(ProtoBuf.Type.Argument.Projection.STAR);
        } else {
            KmVariance kmVarianceComponent1 = kmTypeProjection.component1();
            KmType kmTypeComponent2 = kmTypeProjection.component2();
            if (kmVarianceComponent1 == null || kmTypeComponent2 == null) {
                throw new InconsistentKotlinMetadataException("Variance and type must be set for non-star type projection", null, 2, null);
            }
            if (kmVarianceComponent1 == KmVariance.IN) {
                builderNewBuilder.setProjection(ProtoBuf.Type.Argument.Projection.IN);
            } else if (kmVarianceComponent1 == KmVariance.OUT) {
                builderNewBuilder.setProjection(ProtoBuf.Type.Argument.Projection.OUT);
            }
            builderNewBuilder.setType(writeType(writeContext, kmTypeComponent2).build());
        }
        Intrinsics.checkNotNull(builderNewBuilder);
        return builderNewBuilder;
    }

    private static final ProtoBuf.ValueParameter.Builder writeValueParameter(WriteContext writeContext, KmValueParameter kmValueParameter) {
        ProtoBuf.ValueParameter.Builder builderNewBuilder = ProtoBuf.ValueParameter.newBuilder();
        builderNewBuilder.setType(writeType(writeContext, kmValueParameter.getType()).build());
        KmType varargElementType = kmValueParameter.getVarargElementType();
        if (varargElementType != null) {
            builderNewBuilder.setVarargElementType(writeType(writeContext, varargElementType).build());
        }
        KmAnnotationArgument annotationParameterDefaultValue = kmValueParameter.getAnnotationParameterDefaultValue();
        if (annotationParameterDefaultValue != null) {
            builderNewBuilder.setAnnotationParameterDefaultValue(WriteUtilsKt.writeAnnotationArgument(annotationParameterDefaultValue, writeContext.getStrings()).build());
        }
        for (MetadataExtensions metadataExtensions : writeContext.getExtensions$kotlin_metadata()) {
            Intrinsics.checkNotNull(builderNewBuilder);
            metadataExtensions.writeValueParameterExtensions(kmValueParameter, builderNewBuilder, writeContext);
        }
        int flags$kotlin_metadata = kmValueParameter.getFlags$kotlin_metadata() | Flags.HAS_ANNOTATIONS.toFlags(Boolean.valueOf(!kmValueParameter.getAnnotations().isEmpty()));
        if (flags$kotlin_metadata != ProtoBuf.ValueParameter.getDefaultInstance().getFlags()) {
            builderNewBuilder.setFlags(flags$kotlin_metadata);
        }
        builderNewBuilder.setName(writeContext.get(kmValueParameter.getName()));
        Intrinsics.checkNotNull(builderNewBuilder);
        return builderNewBuilder;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Integer writeVersionRequirement(WriteContext writeContext, KmVersionRequirement kmVersionRequirement) throws NoWhenBranchMatchedException {
        ProtoBuf.VersionRequirement.VersionKind versionKind;
        ProtoBuf.VersionRequirement.Level level;
        KmVersionRequirementVersionKind kind = kmVersionRequirement.getKind();
        KmVersionRequirementLevel level2 = kmVersionRequirement.getLevel();
        Integer errorCode = kmVersionRequirement.getErrorCode();
        String message = kmVersionRequirement.getMessage();
        final ProtoBuf.VersionRequirement.Builder builderNewBuilder = ProtoBuf.VersionRequirement.newBuilder();
        int i = WhenMappings.$EnumSwitchMapping$0[kind.ordinal()];
        if (i == 1) {
            versionKind = ProtoBuf.VersionRequirement.VersionKind.LANGUAGE_VERSION;
        } else if (i == 2) {
            versionKind = ProtoBuf.VersionRequirement.VersionKind.COMPILER_VERSION;
        } else {
            if (i != 3) {
                if (i == 4) {
                    return null;
                }
                throw new NoWhenBranchMatchedException();
            }
            versionKind = ProtoBuf.VersionRequirement.VersionKind.API_VERSION;
        }
        if (versionKind != builderNewBuilder.getDefaultInstanceForType().getVersionKind()) {
            builderNewBuilder.setVersionKind(versionKind);
        }
        int i2 = WhenMappings.$EnumSwitchMapping$1[level2.ordinal()];
        if (i2 == 1) {
            level = ProtoBuf.VersionRequirement.Level.WARNING;
        } else if (i2 == 2) {
            level = ProtoBuf.VersionRequirement.Level.ERROR;
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            level = ProtoBuf.VersionRequirement.Level.HIDDEN;
        }
        if (level != builderNewBuilder.getDefaultInstanceForType().getLevel()) {
            builderNewBuilder.setLevel(level);
        }
        if (errorCode != null) {
            builderNewBuilder.setErrorCode(errorCode.intValue());
        }
        if (message != null) {
            builderNewBuilder.setMessage(writeContext.get(message));
        }
        KmVersion version = kmVersionRequirement.getVersion();
        new VersionRequirement.Version(version.component1(), version.component2(), version.component3()).encode(new Function1(builderNewBuilder) { // from class: kotlin.reflect.jvm.internal.impl.km.internal.WritersKt$$Lambda$0
            private final ProtoBuf.VersionRequirement.Builder arg$0;

            {
                this.arg$0 = builderNewBuilder;
            }

            public Object invoke(Object obj) {
                return WritersKt.writeVersionRequirement$lambda$1(this.arg$0, ((Number) obj).intValue());
            }
        }, new Function1(builderNewBuilder) { // from class: kotlin.reflect.jvm.internal.impl.km.internal.WritersKt$$Lambda$1
            private final ProtoBuf.VersionRequirement.Builder arg$0;

            {
                this.arg$0 = builderNewBuilder;
            }

            public Object invoke(Object obj) {
                return WritersKt.writeVersionRequirement$lambda$2(this.arg$0, ((Number) obj).intValue());
            }
        });
        MutableVersionRequirementTable versionRequirements$kotlin_metadata = writeContext.getVersionRequirements$kotlin_metadata();
        Intrinsics.checkNotNull(builderNewBuilder);
        return Integer.valueOf(versionRequirements$kotlin_metadata.get(builderNewBuilder));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeVersionRequirement$lambda$1(ProtoBuf.VersionRequirement.Builder builder, int i) {
        Intrinsics.checkNotNull(builder);
        builder.setVersion(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeVersionRequirement$lambda$2(ProtoBuf.VersionRequirement.Builder builder, int i) {
        Intrinsics.checkNotNull(builder);
        builder.setVersionFull(i);
        return Unit.INSTANCE;
    }
}
