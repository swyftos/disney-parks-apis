package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.SuspendFunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.ExpandedTypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.ClassicTypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.checker.SimpleClassicTypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.model.ArgumentList;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DynamicTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.RigidTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSubstitutorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariableTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.FunctionsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@SourceDebugExtension({"SMAP\ndescriptorBasedTypeSignatureMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 descriptorBasedTypeSignatureMapping.kt\norg/jetbrains/kotlin/load/kotlin/DescriptorBasedTypeSignatureMappingKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,206:1\n1#2:207\n*E\n"})
public final class DescriptorBasedTypeSignatureMappingKt {
    @NotNull
    public static final String computeInternalName(@NotNull ClassDescriptor classDescriptor, @NotNull TypeMappingConfiguration<?> typeMappingConfiguration) {
        Intrinsics.checkNotNullParameter(classDescriptor, "klass");
        Intrinsics.checkNotNullParameter(typeMappingConfiguration, "typeMappingConfiguration");
        String predefinedFullInternalNameForClass = typeMappingConfiguration.getPredefinedFullInternalNameForClass(classDescriptor);
        if (predefinedFullInternalNameForClass != null) {
            return predefinedFullInternalNameForClass;
        }
        DeclarationDescriptor containingDeclaration = classDescriptor.getContainingDeclaration();
        Intrinsics.checkNotNullExpressionValue(containingDeclaration, "getContainingDeclaration(...)");
        String identifier = SpecialNames.safeIdentifier(classDescriptor.getName()).getIdentifier();
        Intrinsics.checkNotNullExpressionValue(identifier, "getIdentifier(...)");
        if (containingDeclaration instanceof PackageFragmentDescriptor) {
            FqName fqName = ((PackageFragmentDescriptor) containingDeclaration).getFqName();
            if (fqName.isRoot()) {
                return identifier;
            }
            return StringsKt.replace$default(fqName.asString(), '.', '/', false, 4, (Object) null) + '/' + identifier;
        }
        ClassDescriptor classDescriptor2 = containingDeclaration instanceof ClassDescriptor ? (ClassDescriptor) containingDeclaration : null;
        if (classDescriptor2 == null) {
            throw new IllegalArgumentException("Unexpected container: " + containingDeclaration + " for " + classDescriptor);
        }
        String predefinedInternalNameForClass = typeMappingConfiguration.getPredefinedInternalNameForClass(classDescriptor2);
        if (predefinedInternalNameForClass == null) {
            predefinedInternalNameForClass = computeInternalName(classDescriptor2, typeMappingConfiguration);
        }
        return predefinedInternalNameForClass + '$' + identifier;
    }

    public static /* synthetic */ String computeInternalName$default(ClassDescriptor classDescriptor, TypeMappingConfiguration typeMappingConfiguration, int i, Object obj) {
        if ((i & 2) != 0) {
            typeMappingConfiguration = TypeMappingConfigurationImpl.INSTANCE;
        }
        return computeInternalName(classDescriptor, typeMappingConfiguration);
    }

    public static final boolean hasVoidReturnType(@NotNull CallableDescriptor callableDescriptor) {
        Intrinsics.checkNotNullParameter(callableDescriptor, "descriptor");
        if (callableDescriptor instanceof ConstructorDescriptor) {
            return true;
        }
        KotlinType returnType = callableDescriptor.getReturnType();
        Intrinsics.checkNotNull(returnType);
        if (!KotlinBuiltIns.isUnit(returnType)) {
            return false;
        }
        KotlinType returnType2 = callableDescriptor.getReturnType();
        Intrinsics.checkNotNull(returnType2);
        return (TypeUtils.isNullableType(returnType2) || (callableDescriptor instanceof PropertyGetterDescriptor)) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T> T mapType(@NotNull KotlinType kotlinType, @NotNull JvmTypeFactory<T> jvmTypeFactory, @NotNull TypeMappingMode typeMappingMode, @NotNull final TypeMappingConfiguration<? extends T> typeMappingConfiguration, @Nullable JvmDescriptorTypeWriter<T> jvmDescriptorTypeWriter, @NotNull Function3<? super KotlinType, ? super T, ? super TypeMappingMode, Unit> function3) {
        T t;
        KotlinType kotlinTypeComputeExpandedTypeForInlineClass;
        Object objMapType;
        Intrinsics.checkNotNullParameter(kotlinType, "kotlinType");
        Intrinsics.checkNotNullParameter(jvmTypeFactory, "factory");
        Intrinsics.checkNotNullParameter(typeMappingMode, "mode");
        Intrinsics.checkNotNullParameter(typeMappingConfiguration, "typeMappingConfiguration");
        Intrinsics.checkNotNullParameter(function3, "writeGenericType");
        KotlinType kotlinTypePreprocessType = typeMappingConfiguration.preprocessType(kotlinType);
        if (kotlinTypePreprocessType != null) {
            return (T) mapType(kotlinTypePreprocessType, jvmTypeFactory, typeMappingMode, typeMappingConfiguration, jvmDescriptorTypeWriter, function3);
        }
        if (FunctionTypesKt.isSuspendFunctionType(kotlinType)) {
            return (T) mapType(SuspendFunctionTypesKt.transformSuspendFunctionToRuntimeFunctionType(kotlinType), jvmTypeFactory, typeMappingMode, typeMappingConfiguration, jvmDescriptorTypeWriter, function3);
        }
        Object objMapBuiltInType = TypeSignatureMappingKt.mapBuiltInType(SimpleClassicTypeSystemContext.INSTANCE, kotlinType, jvmTypeFactory, typeMappingMode);
        if (objMapBuiltInType != null) {
            T t2 = (T) TypeSignatureMappingKt.boxTypeIfNeeded(jvmTypeFactory, objMapBuiltInType, typeMappingMode.getNeedPrimitiveBoxing());
            function3.invoke(kotlinType, t2, typeMappingMode);
            return t2;
        }
        IntersectionTypeConstructor constructor = kotlinType.getConstructor();
        if (constructor instanceof IntersectionTypeConstructor) {
            IntersectionTypeConstructor intersectionTypeConstructor = constructor;
            KotlinType alternativeType = intersectionTypeConstructor.getAlternativeType();
            if (alternativeType == null) {
                alternativeType = typeMappingConfiguration.commonSupertype(intersectionTypeConstructor.getSupertypes());
            }
            return (T) mapType(TypeUtilsKt.replaceArgumentsWithStarProjections(alternativeType), jvmTypeFactory, typeMappingMode, typeMappingConfiguration, jvmDescriptorTypeWriter, function3);
        }
        ClassifierDescriptor declarationDescriptor = constructor.getDeclarationDescriptor();
        if (declarationDescriptor == null) {
            throw new UnsupportedOperationException("no descriptor for type constructor of " + kotlinType);
        }
        if (ErrorUtils.isError(declarationDescriptor)) {
            T t3 = (T) jvmTypeFactory.createObjectType("error/NonExistentClass");
            typeMappingConfiguration.processErrorType(kotlinType, (ClassDescriptor) declarationDescriptor);
            if (jvmDescriptorTypeWriter != 0) {
                jvmDescriptorTypeWriter.writeClass(t3);
            }
            return t3;
        }
        boolean z = declarationDescriptor instanceof ClassDescriptor;
        if (z && KotlinBuiltIns.isArray(kotlinType)) {
            if (kotlinType.getArguments().size() != 1) {
                throw new UnsupportedOperationException("arrays must have one type argument");
            }
            TypeProjection typeProjection = (TypeProjection) kotlinType.getArguments().get(0);
            KotlinType type = typeProjection.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            if (typeProjection.getProjectionKind() == Variance.IN_VARIANCE) {
                objMapType = jvmTypeFactory.createObjectType("java/lang/Object");
                if (jvmDescriptorTypeWriter != 0) {
                    jvmDescriptorTypeWriter.writeArrayType();
                    jvmDescriptorTypeWriter.writeClass(objMapType);
                    jvmDescriptorTypeWriter.writeArrayEnd();
                }
            } else {
                if (jvmDescriptorTypeWriter != 0) {
                    jvmDescriptorTypeWriter.writeArrayType();
                }
                Variance projectionKind = typeProjection.getProjectionKind();
                Intrinsics.checkNotNullExpressionValue(projectionKind, "getProjectionKind(...)");
                objMapType = mapType(type, jvmTypeFactory, typeMappingMode.toGenericArgumentMode(projectionKind, true), typeMappingConfiguration, jvmDescriptorTypeWriter, function3);
                if (jvmDescriptorTypeWriter != 0) {
                    jvmDescriptorTypeWriter.writeArrayEnd();
                }
            }
            return (T) jvmTypeFactory.createFromString('[' + jvmTypeFactory.toString(objMapType));
        }
        if (!z) {
            if (!(declarationDescriptor instanceof TypeParameterDescriptor)) {
                if ((declarationDescriptor instanceof TypeAliasDescriptor) && typeMappingMode.getMapTypeAliases()) {
                    return (T) mapType(((TypeAliasDescriptor) declarationDescriptor).getExpandedType(), jvmTypeFactory, typeMappingMode, typeMappingConfiguration, jvmDescriptorTypeWriter, function3);
                }
                throw new UnsupportedOperationException("Unknown type " + kotlinType);
            }
            KotlinType representativeUpperBound = TypeUtilsKt.getRepresentativeUpperBound((TypeParameterDescriptor) declarationDescriptor);
            if (kotlinType.isMarkedNullable()) {
                representativeUpperBound = TypeUtilsKt.makeNullable(representativeUpperBound);
            }
            T t4 = (T) mapType(representativeUpperBound, jvmTypeFactory, typeMappingMode, typeMappingConfiguration, null, FunctionsKt.getDO_NOTHING_3());
            if (jvmDescriptorTypeWriter != 0) {
                Name name = declarationDescriptor.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                jvmDescriptorTypeWriter.writeTypeVariable(name, t4);
            }
            return t4;
        }
        if (InlineClassesUtilsKt.isInlineClass(declarationDescriptor) && !typeMappingMode.getNeedInlineClassWrapping() && (kotlinTypeComputeExpandedTypeForInlineClass = ExpandedTypeUtilsKt.computeExpandedTypeForInlineClass(new ClassicTypeSystemContext() { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.DescriptorBasedTypeSignatureMappingKt$mapType$typeSystemContext$1
            public /* bridge */ boolean areEqualTypeConstructors(TypeConstructorMarker typeConstructorMarker, TypeConstructorMarker typeConstructorMarker2) {
                return ClassicTypeSystemContext.DefaultImpls.areEqualTypeConstructors(this, typeConstructorMarker, typeConstructorMarker2);
            }

            public /* bridge */ int argumentsCount(KotlinTypeMarker kotlinTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.argumentsCount(this, kotlinTypeMarker);
            }

            public /* bridge */ SimpleTypeMarker arrayType(KotlinTypeMarker kotlinTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.arrayType(this, kotlinTypeMarker);
            }

            public /* bridge */ TypeArgumentListMarker asArgumentList(RigidTypeMarker rigidTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.asArgumentList(this, rigidTypeMarker);
            }

            public /* bridge */ CapturedTypeMarker asCapturedType(SimpleTypeMarker simpleTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.asCapturedType(this, simpleTypeMarker);
            }

            @Nullable
            public CapturedTypeMarker asCapturedTypeUnwrappingDnn(RigidTypeMarker rigidTypeMarker) {
                Intrinsics.checkNotNullParameter(rigidTypeMarker, "<this>");
                return asCapturedType(originalIfDefinitelyNotNullable(rigidTypeMarker));
            }

            public /* bridge */ DefinitelyNotNullTypeMarker asDefinitelyNotNullType(RigidTypeMarker rigidTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.asDefinitelyNotNullType(this, rigidTypeMarker);
            }

            public /* bridge */ DynamicTypeMarker asDynamicType(FlexibleTypeMarker flexibleTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.asDynamicType(this, flexibleTypeMarker);
            }

            public /* bridge */ FlexibleTypeMarker asFlexibleType(KotlinTypeMarker kotlinTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.asFlexibleType(this, kotlinTypeMarker);
            }

            public /* bridge */ TypeArgumentMarker asTypeArgument(KotlinTypeMarker kotlinTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.asTypeArgument(this, kotlinTypeMarker);
            }

            /* JADX INFO: renamed from: captureFromArguments, reason: merged with bridge method [inline-methods] */
            public /* bridge */ SimpleType m320captureFromArguments(RigidTypeMarker rigidTypeMarker, CaptureStatus captureStatus) {
                return ClassicTypeSystemContext.DefaultImpls.captureFromArguments(this, rigidTypeMarker, captureStatus);
            }

            public /* bridge */ CaptureStatus captureStatus(CapturedTypeMarker capturedTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.captureStatus(this, capturedTypeMarker);
            }

            public /* bridge */ KotlinTypeMarker createFlexibleType(RigidTypeMarker rigidTypeMarker, RigidTypeMarker rigidTypeMarker2) {
                return ClassicTypeSystemContext.DefaultImpls.createFlexibleType(this, rigidTypeMarker, rigidTypeMarker2);
            }

            @Nullable
            public List<SimpleTypeMarker> fastCorrespondingSupertypes(RigidTypeMarker rigidTypeMarker, TypeConstructorMarker typeConstructorMarker) {
                Intrinsics.checkNotNullParameter(rigidTypeMarker, "<this>");
                Intrinsics.checkNotNullParameter(typeConstructorMarker, "constructor");
                return null;
            }

            @NotNull
            public TypeArgumentMarker get(TypeArgumentListMarker typeArgumentListMarker, int i) {
                Intrinsics.checkNotNullParameter(typeArgumentListMarker, "<this>");
                if (typeArgumentListMarker instanceof SimpleTypeMarker) {
                    return getArgument((KotlinTypeMarker) typeArgumentListMarker, i);
                }
                if (typeArgumentListMarker instanceof ArgumentList) {
                    Object obj = ((ArgumentList) typeArgumentListMarker).get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    return (TypeArgumentMarker) obj;
                }
                throw new IllegalStateException(("unknown type argument list type: " + typeArgumentListMarker + ", " + Reflection.getOrCreateKotlinClass(typeArgumentListMarker.getClass())).toString());
            }

            public /* bridge */ TypeArgumentMarker getArgument(KotlinTypeMarker kotlinTypeMarker, int i) {
                return ClassicTypeSystemContext.DefaultImpls.getArgument(this, kotlinTypeMarker, i);
            }

            @Nullable
            public TypeArgumentMarker getArgumentOrNull(RigidTypeMarker rigidTypeMarker, int i) {
                Intrinsics.checkNotNullParameter(rigidTypeMarker, "<this>");
                if (i < 0 || i >= argumentsCount(rigidTypeMarker)) {
                    return null;
                }
                return getArgument(rigidTypeMarker, i);
            }

            public /* bridge */ List<TypeArgumentMarker> getArguments(KotlinTypeMarker kotlinTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.getArguments(this, kotlinTypeMarker);
            }

            public KotlinBuiltIns getBuiltIns() {
                KotlinBuiltIns builtIns = typeMappingConfiguration.getBuiltIns();
                return builtIns == null ? ClassicTypeSystemContext.DefaultImpls.getBuiltIns(this) : builtIns;
            }

            public /* bridge */ FqNameUnsafe getClassFqNameUnsafe(TypeConstructorMarker typeConstructorMarker) {
                return ClassicTypeSystemContext.DefaultImpls.getClassFqNameUnsafe(this, typeConstructorMarker);
            }

            public /* bridge */ TypeParameterMarker getParameter(TypeConstructorMarker typeConstructorMarker, int i) {
                return ClassicTypeSystemContext.DefaultImpls.getParameter(this, typeConstructorMarker, i);
            }

            public /* bridge */ List<TypeParameterMarker> getParameters(TypeConstructorMarker typeConstructorMarker) {
                return ClassicTypeSystemContext.DefaultImpls.getParameters(this, typeConstructorMarker);
            }

            public /* bridge */ PrimitiveType getPrimitiveArrayType(TypeConstructorMarker typeConstructorMarker) {
                return ClassicTypeSystemContext.DefaultImpls.getPrimitiveArrayType(this, typeConstructorMarker);
            }

            public /* bridge */ PrimitiveType getPrimitiveType(TypeConstructorMarker typeConstructorMarker) {
                return ClassicTypeSystemContext.DefaultImpls.getPrimitiveType(this, typeConstructorMarker);
            }

            public /* bridge */ KotlinTypeMarker getRepresentativeUpperBound(TypeParameterMarker typeParameterMarker) {
                return ClassicTypeSystemContext.DefaultImpls.getRepresentativeUpperBound(this, typeParameterMarker);
            }

            public /* bridge */ KotlinTypeMarker getType(TypeArgumentMarker typeArgumentMarker) {
                return ClassicTypeSystemContext.DefaultImpls.getType(this, typeArgumentMarker);
            }

            public /* bridge */ TypeConstructorMarker getTypeConstructor(TypeParameterMarker typeParameterMarker) {
                return ClassicTypeSystemContext.DefaultImpls.getTypeConstructor(this, typeParameterMarker);
            }

            public /* bridge */ TypeParameterMarker getTypeParameter(TypeVariableTypeConstructorMarker typeVariableTypeConstructorMarker) {
                return ClassicTypeSystemContext.DefaultImpls.getTypeParameter(this, typeVariableTypeConstructorMarker);
            }

            public /* bridge */ TypeParameterMarker getTypeParameterClassifier(TypeConstructorMarker typeConstructorMarker) {
                return ClassicTypeSystemContext.DefaultImpls.getTypeParameterClassifier(this, typeConstructorMarker);
            }

            public /* bridge */ KotlinTypeMarker getUnsubstitutedUnderlyingType(KotlinTypeMarker kotlinTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.getUnsubstitutedUnderlyingType(this, kotlinTypeMarker);
            }

            public /* bridge */ List<KotlinTypeMarker> getUpperBounds(TypeParameterMarker typeParameterMarker) {
                return ClassicTypeSystemContext.DefaultImpls.getUpperBounds(this, typeParameterMarker);
            }

            public /* bridge */ TypeVariance getVariance(TypeArgumentMarker typeArgumentMarker) {
                return ClassicTypeSystemContext.DefaultImpls.getVariance(this, typeArgumentMarker);
            }

            public /* bridge */ boolean hasAnnotation(KotlinTypeMarker kotlinTypeMarker, FqName fqName) {
                return ClassicTypeSystemContext.DefaultImpls.hasAnnotation(this, kotlinTypeMarker, fqName);
            }

            public boolean hasFlexibleNullability(KotlinTypeMarker kotlinTypeMarker) {
                Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
                return isMarkedNullable(lowerBoundIfFlexible(kotlinTypeMarker)) != isMarkedNullable(upperBoundIfFlexible(kotlinTypeMarker));
            }

            public /* bridge */ boolean hasRecursiveBounds(TypeParameterMarker typeParameterMarker, TypeConstructorMarker typeConstructorMarker) {
                return ClassicTypeSystemContext.DefaultImpls.hasRecursiveBounds(this, typeParameterMarker, typeConstructorMarker);
            }

            public /* bridge */ boolean identicalArguments(RigidTypeMarker rigidTypeMarker, RigidTypeMarker rigidTypeMarker2) {
                return ClassicTypeSystemContext.DefaultImpls.identicalArguments(this, rigidTypeMarker, rigidTypeMarker2);
            }

            public /* bridge */ KotlinTypeMarker intersectTypes(Collection<? extends KotlinTypeMarker> collection) {
                return ClassicTypeSystemContext.DefaultImpls.intersectTypes(this, collection);
            }

            public /* bridge */ boolean isAnyConstructor(TypeConstructorMarker typeConstructorMarker) {
                return ClassicTypeSystemContext.DefaultImpls.isAnyConstructor(this, typeConstructorMarker);
            }

            public /* bridge */ boolean isArrayOrNullableArray(KotlinTypeMarker kotlinTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.isArrayOrNullableArray(this, kotlinTypeMarker);
            }

            public boolean isCapturedType(KotlinTypeMarker kotlinTypeMarker) {
                Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
                RigidTypeMarker rigidTypeMarkerAsRigidType = asRigidType(kotlinTypeMarker);
                return (rigidTypeMarkerAsRigidType != null ? asCapturedTypeUnwrappingDnn(rigidTypeMarkerAsRigidType) : null) != null;
            }

            public boolean isClassType(RigidTypeMarker rigidTypeMarker) {
                Intrinsics.checkNotNullParameter(rigidTypeMarker, "<this>");
                return isClassTypeConstructor(typeConstructor(rigidTypeMarker));
            }

            public /* bridge */ boolean isClassTypeConstructor(TypeConstructorMarker typeConstructorMarker) {
                return ClassicTypeSystemContext.DefaultImpls.isClassTypeConstructor(this, typeConstructorMarker);
            }

            public /* bridge */ boolean isCommonFinalClassConstructor(TypeConstructorMarker typeConstructorMarker) {
                return ClassicTypeSystemContext.DefaultImpls.isCommonFinalClassConstructor(this, typeConstructorMarker);
            }

            public boolean isDefinitelyNotNullType(KotlinTypeMarker kotlinTypeMarker) {
                Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
                RigidTypeMarker rigidTypeMarkerAsRigidType = asRigidType(kotlinTypeMarker);
                return (rigidTypeMarkerAsRigidType != null ? asDefinitelyNotNullType(rigidTypeMarkerAsRigidType) : null) != null;
            }

            public /* bridge */ boolean isDenotable(TypeConstructorMarker typeConstructorMarker) {
                return ClassicTypeSystemContext.DefaultImpls.isDenotable(this, typeConstructorMarker);
            }

            public boolean isDynamic(KotlinTypeMarker kotlinTypeMarker) {
                Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
                FlexibleTypeMarker flexibleTypeMarkerAsFlexibleType = asFlexibleType(kotlinTypeMarker);
                return (flexibleTypeMarkerAsFlexibleType != null ? asDynamicType(flexibleTypeMarkerAsFlexibleType) : null) != null;
            }

            public /* bridge */ boolean isError(KotlinTypeMarker kotlinTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.isError(this, kotlinTypeMarker);
            }

            public boolean isFlexible(KotlinTypeMarker kotlinTypeMarker) {
                Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
                return asFlexibleType(kotlinTypeMarker) != null;
            }

            public boolean isFlexibleWithDifferentTypeConstructors(KotlinTypeMarker kotlinTypeMarker) {
                Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
                return !Intrinsics.areEqual(typeConstructor(lowerBoundIfFlexible(kotlinTypeMarker)), typeConstructor(upperBoundIfFlexible(kotlinTypeMarker)));
            }

            public /* bridge */ boolean isInlineClass(TypeConstructorMarker typeConstructorMarker) {
                return ClassicTypeSystemContext.DefaultImpls.isInlineClass(this, typeConstructorMarker);
            }

            public boolean isIntegerLiteralType(RigidTypeMarker rigidTypeMarker) {
                Intrinsics.checkNotNullParameter(rigidTypeMarker, "<this>");
                return isIntegerLiteralTypeConstructor(typeConstructor(rigidTypeMarker));
            }

            public /* bridge */ boolean isIntegerLiteralTypeConstructor(TypeConstructorMarker typeConstructorMarker) {
                return ClassicTypeSystemContext.DefaultImpls.isIntegerLiteralTypeConstructor(this, typeConstructorMarker);
            }

            public /* bridge */ boolean isIntersection(TypeConstructorMarker typeConstructorMarker) {
                return ClassicTypeSystemContext.DefaultImpls.isIntersection(this, typeConstructorMarker);
            }

            public /* bridge */ boolean isK2() {
                return ClassicTypeSystemContext.DefaultImpls.isK2(this);
            }

            public /* bridge */ boolean isMarkedNullable(KotlinTypeMarker kotlinTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.isMarkedNullable(this, kotlinTypeMarker);
            }

            public /* bridge */ boolean isNotNullTypeParameter(KotlinTypeMarker kotlinTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.isNotNullTypeParameter(this, kotlinTypeMarker);
            }

            public boolean isNothing(KotlinTypeMarker kotlinTypeMarker) {
                Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
                return isNothingConstructor(typeConstructor(kotlinTypeMarker)) && !isNullableType(kotlinTypeMarker);
            }

            public /* bridge */ boolean isNothingConstructor(TypeConstructorMarker typeConstructorMarker) {
                return ClassicTypeSystemContext.DefaultImpls.isNothingConstructor(this, typeConstructorMarker);
            }

            public /* bridge */ boolean isNullableType(KotlinTypeMarker kotlinTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.isNullableType(this, kotlinTypeMarker);
            }

            public /* bridge */ boolean isOldCapturedType(CapturedTypeMarker capturedTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.isOldCapturedType(this, capturedTypeMarker);
            }

            public /* bridge */ boolean isPrimitiveType(SimpleTypeMarker simpleTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.isPrimitiveType(this, simpleTypeMarker);
            }

            public /* bridge */ boolean isProjectionNotNull(CapturedTypeMarker capturedTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.isProjectionNotNull(this, capturedTypeMarker);
            }

            public /* bridge */ boolean isRawType(KotlinTypeMarker kotlinTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.isRawType(this, kotlinTypeMarker);
            }

            public /* bridge */ boolean isSingleClassifierType(RigidTypeMarker rigidTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.isSingleClassifierType(this, rigidTypeMarker);
            }

            public /* bridge */ boolean isStarProjection(TypeArgumentMarker typeArgumentMarker) {
                return ClassicTypeSystemContext.DefaultImpls.isStarProjection(this, typeArgumentMarker);
            }

            public /* bridge */ boolean isStubType(RigidTypeMarker rigidTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.isStubType(this, rigidTypeMarker);
            }

            public /* bridge */ boolean isStubTypeForBuilderInference(RigidTypeMarker rigidTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.isStubTypeForBuilderInference(this, rigidTypeMarker);
            }

            public /* bridge */ boolean isTypeVariableType(KotlinTypeMarker kotlinTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.isTypeVariableType(this, kotlinTypeMarker);
            }

            public /* bridge */ boolean isUnderKotlinPackage(TypeConstructorMarker typeConstructorMarker) {
                return ClassicTypeSystemContext.DefaultImpls.isUnderKotlinPackage(this, typeConstructorMarker);
            }

            @NotNull
            public RigidTypeMarker lowerBoundIfFlexible(KotlinTypeMarker kotlinTypeMarker) {
                RigidTypeMarker rigidTypeMarkerLowerBound;
                Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
                FlexibleTypeMarker flexibleTypeMarkerAsFlexibleType = asFlexibleType(kotlinTypeMarker);
                if (flexibleTypeMarkerAsFlexibleType != null && (rigidTypeMarkerLowerBound = lowerBound(flexibleTypeMarkerAsFlexibleType)) != null) {
                    return rigidTypeMarkerLowerBound;
                }
                RigidTypeMarker rigidTypeMarkerAsRigidType = asRigidType(kotlinTypeMarker);
                Intrinsics.checkNotNull(rigidTypeMarkerAsRigidType);
                return rigidTypeMarkerAsRigidType;
            }

            public /* bridge */ KotlinTypeMarker lowerType(CapturedTypeMarker capturedTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.lowerType(this, capturedTypeMarker);
            }

            public /* bridge */ KotlinTypeMarker makeDefinitelyNotNullOrNotNull(KotlinTypeMarker kotlinTypeMarker, boolean z2) {
                return ClassicTypeSystemContext.DefaultImpls.makeDefinitelyNotNullOrNotNull(this, kotlinTypeMarker, z2);
            }

            @NotNull
            public KotlinTypeMarker makeNullable(KotlinTypeMarker kotlinTypeMarker) {
                RigidTypeMarker rigidTypeMarkerWithNullability;
                Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
                RigidTypeMarker rigidTypeMarkerAsRigidType = asRigidType(kotlinTypeMarker);
                return (rigidTypeMarkerAsRigidType == null || (rigidTypeMarkerWithNullability = withNullability(rigidTypeMarkerAsRigidType, true)) == null) ? kotlinTypeMarker : rigidTypeMarkerWithNullability;
            }

            public /* bridge */ TypeCheckerState newTypeCheckerState(boolean z2, boolean z3, boolean z4) {
                return ClassicTypeSystemContext.DefaultImpls.newTypeCheckerState(this, z2, z3, z4);
            }

            public /* bridge */ SimpleTypeMarker nullableAnyType() {
                return ClassicTypeSystemContext.DefaultImpls.nullableAnyType(this);
            }

            public /* bridge */ SimpleTypeMarker original(DefinitelyNotNullTypeMarker definitelyNotNullTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.original(this, definitelyNotNullTypeMarker);
            }

            @NotNull
            public SimpleTypeMarker originalIfDefinitelyNotNullable(RigidTypeMarker rigidTypeMarker) {
                SimpleTypeMarker simpleTypeMarkerOriginal;
                Intrinsics.checkNotNullParameter(rigidTypeMarker, "<this>");
                DefinitelyNotNullTypeMarker definitelyNotNullTypeMarkerAsDefinitelyNotNullType = asDefinitelyNotNullType(rigidTypeMarker);
                return (definitelyNotNullTypeMarkerAsDefinitelyNotNullType == null || (simpleTypeMarkerOriginal = original(definitelyNotNullTypeMarkerAsDefinitelyNotNullType)) == null) ? (SimpleTypeMarker) rigidTypeMarker : simpleTypeMarkerOriginal;
            }

            public /* bridge */ int parametersCount(TypeConstructorMarker typeConstructorMarker) {
                return ClassicTypeSystemContext.DefaultImpls.parametersCount(this, typeConstructorMarker);
            }

            public /* bridge */ Collection<KotlinTypeMarker> possibleIntegerTypes(RigidTypeMarker rigidTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.possibleIntegerTypes(this, rigidTypeMarker);
            }

            public /* bridge */ TypeArgumentMarker projection(CapturedTypeConstructorMarker capturedTypeConstructorMarker) {
                return ClassicTypeSystemContext.DefaultImpls.projection(this, capturedTypeConstructorMarker);
            }

            public /* bridge */ KotlinTypeMarker safeSubstitute(TypeSubstitutorMarker typeSubstitutorMarker, KotlinTypeMarker kotlinTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.safeSubstitute(this, typeSubstitutorMarker, kotlinTypeMarker);
            }

            public int size(TypeArgumentListMarker typeArgumentListMarker) {
                Intrinsics.checkNotNullParameter(typeArgumentListMarker, "<this>");
                if (typeArgumentListMarker instanceof RigidTypeMarker) {
                    return argumentsCount((KotlinTypeMarker) typeArgumentListMarker);
                }
                if (typeArgumentListMarker instanceof ArgumentList) {
                    return ((ArgumentList) typeArgumentListMarker).size();
                }
                throw new IllegalStateException(("unknown type argument list type: " + typeArgumentListMarker + ", " + Reflection.getOrCreateKotlinClass(typeArgumentListMarker.getClass())).toString());
            }

            public /* bridge */ TypeCheckerState.SupertypesPolicy substitutionSupertypePolicy(RigidTypeMarker rigidTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.substitutionSupertypePolicy(this, rigidTypeMarker);
            }

            public /* bridge */ Collection<KotlinTypeMarker> supertypes(TypeConstructorMarker typeConstructorMarker) {
                return ClassicTypeSystemContext.DefaultImpls.supertypes(this, typeConstructorMarker);
            }

            public /* bridge */ CapturedTypeConstructorMarker typeConstructor(CapturedTypeMarker capturedTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.typeConstructor(this, capturedTypeMarker);
            }

            public /* bridge */ TypeSubstitutorMarker typeSubstitutorForUnderlyingType(Map<TypeConstructorMarker, ? extends KotlinTypeMarker> map) {
                return ClassicTypeSystemContext.DefaultImpls.typeSubstitutorForUnderlyingType(this, map);
            }

            @NotNull
            public RigidTypeMarker upperBoundIfFlexible(KotlinTypeMarker kotlinTypeMarker) {
                RigidTypeMarker rigidTypeMarkerUpperBound;
                Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
                FlexibleTypeMarker flexibleTypeMarkerAsFlexibleType = asFlexibleType(kotlinTypeMarker);
                if (flexibleTypeMarkerAsFlexibleType != null && (rigidTypeMarkerUpperBound = upperBound(flexibleTypeMarkerAsFlexibleType)) != null) {
                    return rigidTypeMarkerUpperBound;
                }
                RigidTypeMarker rigidTypeMarkerAsRigidType = asRigidType(kotlinTypeMarker);
                Intrinsics.checkNotNull(rigidTypeMarkerAsRigidType);
                return rigidTypeMarkerAsRigidType;
            }

            public /* bridge */ KotlinTypeMarker withNullability(KotlinTypeMarker kotlinTypeMarker, boolean z2) {
                return ClassicTypeSystemContext.DefaultImpls.withNullability(this, kotlinTypeMarker, z2);
            }

            public /* bridge */ SimpleTypeMarker asRigidType(KotlinTypeMarker kotlinTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.asRigidType(this, kotlinTypeMarker);
            }

            public /* bridge */ TypeVariance getVariance(TypeParameterMarker typeParameterMarker) {
                return ClassicTypeSystemContext.DefaultImpls.getVariance(this, typeParameterMarker);
            }

            public boolean isDefinitelyNotNullType(RigidTypeMarker rigidTypeMarker) {
                Intrinsics.checkNotNullParameter(rigidTypeMarker, "<this>");
                return asDefinitelyNotNullType(rigidTypeMarker) != null;
            }

            public /* bridge */ SimpleTypeMarker lowerBound(FlexibleTypeMarker flexibleTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.lowerBound(this, flexibleTypeMarker);
            }

            @NotNull
            public KotlinTypeMarker makeDefinitelyNotNullOrNotNull(KotlinTypeMarker kotlinTypeMarker) {
                Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
                return makeDefinitelyNotNullOrNotNull(kotlinTypeMarker, false);
            }

            public /* bridge */ TypeConstructorMarker typeConstructor(RigidTypeMarker rigidTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.typeConstructor(this, rigidTypeMarker);
            }

            public /* bridge */ SimpleTypeMarker upperBound(FlexibleTypeMarker flexibleTypeMarker) {
                return ClassicTypeSystemContext.DefaultImpls.upperBound(this, flexibleTypeMarker);
            }

            @NotNull
            public TypeConstructorMarker typeConstructor(KotlinTypeMarker kotlinTypeMarker) {
                Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
                RigidTypeMarker rigidTypeMarkerAsRigidType = asRigidType(kotlinTypeMarker);
                if (rigidTypeMarkerAsRigidType == null) {
                    rigidTypeMarkerAsRigidType = lowerBoundIfFlexible(kotlinTypeMarker);
                }
                return typeConstructor(rigidTypeMarkerAsRigidType);
            }

            public /* bridge */ SimpleTypeMarker withNullability(RigidTypeMarker rigidTypeMarker, boolean z2) {
                return ClassicTypeSystemContext.DefaultImpls.withNullability(this, rigidTypeMarker, z2);
            }
        }, kotlinType)) != null) {
            return (T) mapType(kotlinTypeComputeExpandedTypeForInlineClass, jvmTypeFactory, typeMappingMode.wrapInlineClassesMode(), typeMappingConfiguration, jvmDescriptorTypeWriter, function3);
        }
        if (typeMappingMode.isForAnnotationParameter() && KotlinBuiltIns.isKClass((ClassDescriptor) declarationDescriptor)) {
            t = (T) jvmTypeFactory.getJavaLangClassType();
        } else {
            ClassDescriptor classDescriptor = (ClassDescriptor) declarationDescriptor;
            ClassDescriptor original = classDescriptor.getOriginal();
            Intrinsics.checkNotNullExpressionValue(original, "getOriginal(...)");
            T predefinedTypeForClass = typeMappingConfiguration.getPredefinedTypeForClass(original);
            if (predefinedTypeForClass == null) {
                if (classDescriptor.getKind() == ClassKind.ENUM_ENTRY) {
                    DeclarationDescriptor containingDeclaration = classDescriptor.getContainingDeclaration();
                    Intrinsics.checkNotNull(containingDeclaration, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    classDescriptor = (ClassDescriptor) containingDeclaration;
                }
                ClassDescriptor original2 = classDescriptor.getOriginal();
                Intrinsics.checkNotNullExpressionValue(original2, "getOriginal(...)");
                t = (T) jvmTypeFactory.createObjectType(computeInternalName(original2, typeMappingConfiguration));
            } else {
                t = predefinedTypeForClass;
            }
        }
        function3.invoke(kotlinType, t, typeMappingMode);
        return t;
    }

    public static /* synthetic */ Object mapType$default(KotlinType kotlinType, JvmTypeFactory jvmTypeFactory, TypeMappingMode typeMappingMode, TypeMappingConfiguration typeMappingConfiguration, JvmDescriptorTypeWriter jvmDescriptorTypeWriter, Function3 function3, int i, Object obj) {
        if ((i & 32) != 0) {
            function3 = FunctionsKt.getDO_NOTHING_3();
        }
        return mapType(kotlinType, jvmTypeFactory, typeMappingMode, typeMappingConfiguration, jvmDescriptorTypeWriter, function3);
    }
}
