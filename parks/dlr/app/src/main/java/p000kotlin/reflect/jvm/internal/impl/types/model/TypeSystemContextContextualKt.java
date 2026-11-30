package p000kotlin.reflect.jvm.internal.impl.types.model;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@SourceDebugExtension({"SMAP\nTypeSystemContextContextual.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeSystemContextContextual.kt\norg/jetbrains/kotlin/types/model/TypeSystemContextContextualKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,344:1\n1#2:345\n*E\n"})
public final class TypeSystemContextContextualKt {
    public static final int argumentsCount(@NotNull TypeSystemContext typeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
        return typeSystemContext.argumentsCount(kotlinTypeMarker);
    }

    @NotNull
    public static final TypeArgumentListMarker asArgumentList(@NotNull TypeSystemContext typeSystemContext, @NotNull RigidTypeMarker rigidTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(rigidTypeMarker, "<this>");
        return typeSystemContext.asArgumentList(rigidTypeMarker);
    }

    @Nullable
    public static final CapturedTypeMarker asCapturedTypeUnwrappingDnn(@NotNull TypeSystemContext typeSystemContext, @NotNull RigidTypeMarker rigidTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(rigidTypeMarker, "<this>");
        return typeSystemContext.asCapturedTypeUnwrappingDnn(rigidTypeMarker);
    }

    @Nullable
    public static final FlexibleTypeMarker asFlexibleType(@NotNull TypeSystemContext typeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
        return typeSystemContext.asFlexibleType(kotlinTypeMarker);
    }

    @Nullable
    public static final RigidTypeMarker asRigidType(@NotNull TypeSystemContext typeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
        return typeSystemContext.asRigidType(kotlinTypeMarker);
    }

    @NotNull
    public static final TypeArgumentMarker asTypeArgument(@NotNull TypeSystemContext typeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
        return typeSystemContext.asTypeArgument(kotlinTypeMarker);
    }

    @NotNull
    public static final CaptureStatus captureStatus(@NotNull TypeSystemContext typeSystemContext, @NotNull CapturedTypeMarker capturedTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(capturedTypeMarker, "<this>");
        return typeSystemContext.captureStatus(capturedTypeMarker);
    }

    @Nullable
    public static final List<SimpleTypeMarker> fastCorrespondingSupertypes(@NotNull TypeSystemContext typeSystemContext, @NotNull RigidTypeMarker rigidTypeMarker, @NotNull TypeConstructorMarker typeConstructorMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(rigidTypeMarker, "<this>");
        Intrinsics.checkNotNullParameter(typeConstructorMarker, "constructor");
        return typeSystemContext.fastCorrespondingSupertypes(rigidTypeMarker, typeConstructorMarker);
    }

    @NotNull
    public static final TypeArgumentMarker get(@NotNull TypeSystemContext typeSystemContext, @NotNull TypeArgumentListMarker typeArgumentListMarker, int i) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(typeArgumentListMarker, "<this>");
        return typeSystemContext.get(typeArgumentListMarker, i);
    }

    @NotNull
    public static final TypeArgumentMarker getArgument(@NotNull TypeSystemContext typeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker, int i) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
        return typeSystemContext.getArgument(kotlinTypeMarker, i);
    }

    @Nullable
    public static final TypeArgumentMarker getArgumentOrNull(@NotNull TypeSystemContext typeSystemContext, @NotNull RigidTypeMarker rigidTypeMarker, int i) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(rigidTypeMarker, "<this>");
        return typeSystemContext.getArgumentOrNull(rigidTypeMarker, i);
    }

    @NotNull
    public static final TypeParameterMarker getParameter(@NotNull TypeSystemContext typeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker, int i) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(typeConstructorMarker, "<this>");
        return typeSystemContext.getParameter(typeConstructorMarker, i);
    }

    @Nullable
    public static final KotlinTypeMarker getType(@NotNull TypeSystemContext typeSystemContext, @NotNull TypeArgumentMarker typeArgumentMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(typeArgumentMarker, "<this>");
        return typeSystemContext.getType(typeArgumentMarker);
    }

    @Nullable
    public static final TypeParameterMarker getTypeParameter(@NotNull TypeSystemContext typeSystemContext, @NotNull TypeVariableTypeConstructorMarker typeVariableTypeConstructorMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(typeVariableTypeConstructorMarker, "<this>");
        return typeSystemContext.getTypeParameter(typeVariableTypeConstructorMarker);
    }

    @NotNull
    public static final TypeVariance getVariance(@NotNull TypeSystemContext typeSystemContext, @NotNull TypeArgumentMarker typeArgumentMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(typeArgumentMarker, "<this>");
        return typeSystemContext.getVariance(typeArgumentMarker);
    }

    public static final boolean hasRecursiveBounds(@NotNull TypeSystemContext typeSystemContext, @NotNull TypeParameterMarker typeParameterMarker, @Nullable TypeConstructorMarker typeConstructorMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(typeParameterMarker, "<this>");
        return typeSystemContext.hasRecursiveBounds(typeParameterMarker, typeConstructorMarker);
    }

    public static final boolean isAnyConstructor(@NotNull TypeSystemContext typeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(typeConstructorMarker, "<this>");
        return typeSystemContext.isAnyConstructor(typeConstructorMarker);
    }

    public static final boolean isCapturedType(@NotNull TypeSystemContext typeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
        return typeSystemContext.isCapturedType(kotlinTypeMarker);
    }

    public static final boolean isClassType(@NotNull TypeSystemContext typeSystemContext, @NotNull RigidTypeMarker rigidTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(rigidTypeMarker, "<this>");
        return typeSystemContext.isClassType(rigidTypeMarker);
    }

    public static final boolean isClassTypeConstructor(@NotNull TypeSystemContext typeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(typeConstructorMarker, "<this>");
        return typeSystemContext.isClassTypeConstructor(typeConstructorMarker);
    }

    public static final boolean isCommonFinalClassConstructor(@NotNull TypeSystemContext typeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(typeConstructorMarker, "<this>");
        return typeSystemContext.isCommonFinalClassConstructor(typeConstructorMarker);
    }

    public static final boolean isDefinitelyNotNullType(@NotNull TypeSystemContext typeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
        return typeSystemContext.isDefinitelyNotNullType(kotlinTypeMarker);
    }

    public static final boolean isDenotable(@NotNull TypeSystemContext typeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(typeConstructorMarker, "<this>");
        return typeSystemContext.isDenotable(typeConstructorMarker);
    }

    public static final boolean isDynamic(@NotNull TypeSystemContext typeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
        return typeSystemContext.isDynamic(kotlinTypeMarker);
    }

    public static final boolean isError(@NotNull TypeSystemContext typeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
        return typeSystemContext.isError(kotlinTypeMarker);
    }

    public static final boolean isFlexible(@NotNull TypeSystemContext typeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
        return typeSystemContext.isFlexible(kotlinTypeMarker);
    }

    public static final boolean isFlexibleWithDifferentTypeConstructors(@NotNull TypeSystemContext typeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
        return typeSystemContext.isFlexibleWithDifferentTypeConstructors(kotlinTypeMarker);
    }

    public static final boolean isIntegerLiteralType(@NotNull TypeSystemContext typeSystemContext, @NotNull RigidTypeMarker rigidTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(rigidTypeMarker, "<this>");
        return typeSystemContext.isIntegerLiteralType(rigidTypeMarker);
    }

    public static final boolean isIntegerLiteralTypeConstructor(@NotNull TypeSystemContext typeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(typeConstructorMarker, "<this>");
        return typeSystemContext.isIntegerLiteralTypeConstructor(typeConstructorMarker);
    }

    public static final boolean isIntersection(@NotNull TypeSystemContext typeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(typeConstructorMarker, "<this>");
        return typeSystemContext.isIntersection(typeConstructorMarker);
    }

    public static final boolean isMarkedNullable(@NotNull TypeSystemContext typeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
        return typeSystemContext.isMarkedNullable(kotlinTypeMarker);
    }

    public static final boolean isNotNullTypeParameter(@NotNull TypeSystemContext typeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
        return typeSystemContext.isNotNullTypeParameter(kotlinTypeMarker);
    }

    public static final boolean isNothingConstructor(@NotNull TypeSystemContext typeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(typeConstructorMarker, "<this>");
        return typeSystemContext.isNothingConstructor(typeConstructorMarker);
    }

    public static final boolean isOldCapturedType(@NotNull TypeSystemContext typeSystemContext, @NotNull CapturedTypeMarker capturedTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(capturedTypeMarker, "<this>");
        return typeSystemContext.isOldCapturedType(capturedTypeMarker);
    }

    public static final boolean isSingleClassifierType(@NotNull TypeSystemContext typeSystemContext, @NotNull RigidTypeMarker rigidTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(rigidTypeMarker, "<this>");
        return typeSystemContext.isSingleClassifierType(rigidTypeMarker);
    }

    public static final boolean isStarProjection(@NotNull TypeSystemContext typeSystemContext, @NotNull TypeArgumentMarker typeArgumentMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(typeArgumentMarker, "<this>");
        return typeSystemContext.isStarProjection(typeArgumentMarker);
    }

    public static final boolean isStubType(@NotNull TypeSystemContext typeSystemContext, @NotNull RigidTypeMarker rigidTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(rigidTypeMarker, "<this>");
        return typeSystemContext.isStubType(rigidTypeMarker);
    }

    public static final boolean isStubTypeForBuilderInference(@NotNull TypeSystemContext typeSystemContext, @NotNull RigidTypeMarker rigidTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(rigidTypeMarker, "<this>");
        return typeSystemContext.isStubTypeForBuilderInference(rigidTypeMarker);
    }

    @NotNull
    public static final RigidTypeMarker lowerBound(@NotNull TypeSystemContext typeSystemContext, @NotNull FlexibleTypeMarker flexibleTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(flexibleTypeMarker, "<this>");
        return typeSystemContext.lowerBound(flexibleTypeMarker);
    }

    @NotNull
    public static final RigidTypeMarker lowerBoundIfFlexible(@NotNull TypeSystemContext typeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
        return typeSystemContext.lowerBoundIfFlexible(kotlinTypeMarker);
    }

    @Nullable
    public static final KotlinTypeMarker lowerType(@NotNull TypeSystemContext typeSystemContext, @NotNull CapturedTypeMarker capturedTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(capturedTypeMarker, "<this>");
        return typeSystemContext.lowerType(capturedTypeMarker);
    }

    @NotNull
    public static final KotlinTypeMarker makeDefinitelyNotNullOrNotNull(@NotNull TypeSystemContext typeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
        return typeSystemContext.makeDefinitelyNotNullOrNotNull(kotlinTypeMarker);
    }

    @NotNull
    public static final SimpleTypeMarker originalIfDefinitelyNotNullable(@NotNull TypeSystemContext typeSystemContext, @NotNull RigidTypeMarker rigidTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(rigidTypeMarker, "<this>");
        return typeSystemContext.originalIfDefinitelyNotNullable(rigidTypeMarker);
    }

    public static final int parametersCount(@NotNull TypeSystemContext typeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(typeConstructorMarker, "<this>");
        return typeSystemContext.parametersCount(typeConstructorMarker);
    }

    @NotNull
    public static final Collection<KotlinTypeMarker> possibleIntegerTypes(@NotNull TypeSystemContext typeSystemContext, @NotNull RigidTypeMarker rigidTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(rigidTypeMarker, "<this>");
        return typeSystemContext.possibleIntegerTypes(rigidTypeMarker);
    }

    @NotNull
    public static final TypeArgumentMarker projection(@NotNull TypeSystemContext typeSystemContext, @NotNull CapturedTypeConstructorMarker capturedTypeConstructorMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(capturedTypeConstructorMarker, "<this>");
        return typeSystemContext.projection(capturedTypeConstructorMarker);
    }

    public static final int size(@NotNull TypeSystemContext typeSystemContext, @NotNull TypeArgumentListMarker typeArgumentListMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(typeArgumentListMarker, "<this>");
        return typeSystemContext.size(typeArgumentListMarker);
    }

    @NotNull
    public static final Collection<KotlinTypeMarker> supertypes(@NotNull TypeSystemContext typeSystemContext, @NotNull TypeConstructorMarker typeConstructorMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(typeConstructorMarker, "<this>");
        return typeSystemContext.supertypes(typeConstructorMarker);
    }

    @NotNull
    public static final TypeConstructorMarker typeConstructor(@NotNull TypeSystemContext typeSystemContext, @NotNull RigidTypeMarker rigidTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(rigidTypeMarker, "<this>");
        return typeSystemContext.typeConstructor(rigidTypeMarker);
    }

    @NotNull
    public static final RigidTypeMarker upperBoundIfFlexible(@NotNull TypeSystemContext typeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
        return typeSystemContext.upperBoundIfFlexible(kotlinTypeMarker);
    }

    @NotNull
    public static final RigidTypeMarker withNullability(@NotNull TypeSystemContext typeSystemContext, @NotNull RigidTypeMarker rigidTypeMarker, boolean z) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(rigidTypeMarker, "<this>");
        return typeSystemContext.withNullability(rigidTypeMarker, z);
    }

    @NotNull
    public static final TypeVariance getVariance(@NotNull TypeSystemContext typeSystemContext, @NotNull TypeParameterMarker typeParameterMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(typeParameterMarker, "<this>");
        return typeSystemContext.getVariance(typeParameterMarker);
    }

    public static final boolean isDefinitelyNotNullType(@NotNull TypeSystemContext typeSystemContext, @NotNull RigidTypeMarker rigidTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(rigidTypeMarker, "<this>");
        return typeSystemContext.isDefinitelyNotNullType(rigidTypeMarker);
    }

    @NotNull
    public static final CapturedTypeConstructorMarker typeConstructor(@NotNull TypeSystemContext typeSystemContext, @NotNull CapturedTypeMarker capturedTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(capturedTypeMarker, "<this>");
        return typeSystemContext.typeConstructor(capturedTypeMarker);
    }

    @NotNull
    public static final KotlinTypeMarker withNullability(@NotNull TypeSystemContext typeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker, boolean z) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
        return typeSystemContext.withNullability(kotlinTypeMarker, z);
    }

    @NotNull
    public static final TypeConstructorMarker typeConstructor(@NotNull TypeSystemContext typeSystemContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
        return typeSystemContext.typeConstructor(kotlinTypeMarker);
    }
}
