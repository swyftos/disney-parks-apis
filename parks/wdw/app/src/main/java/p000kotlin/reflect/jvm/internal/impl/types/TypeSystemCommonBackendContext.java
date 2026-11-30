package p000kotlin.reflect.jvm.internal.impl.types;

import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import p000kotlin.reflect.jvm.internal.impl.name.FqName;
import p000kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import p000kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import p000kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import p000kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import p000kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import p000kotlin.reflect.jvm.internal.impl.types.model.TypeSubstitutorMarker;
import p000kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

/* JADX INFO: loaded from: classes4.dex */
public interface TypeSystemCommonBackendContext extends TypeSystemContext {
    @NotNull
    SimpleTypeMarker arrayType(@NotNull KotlinTypeMarker kotlinTypeMarker);

    @Nullable
    FqNameUnsafe getClassFqNameUnsafe(@NotNull TypeConstructorMarker typeConstructorMarker);

    @Nullable
    PrimitiveType getPrimitiveArrayType(@NotNull TypeConstructorMarker typeConstructorMarker);

    @Nullable
    PrimitiveType getPrimitiveType(@NotNull TypeConstructorMarker typeConstructorMarker);

    @NotNull
    KotlinTypeMarker getRepresentativeUpperBound(@NotNull TypeParameterMarker typeParameterMarker);

    @Nullable
    KotlinTypeMarker getUnsubstitutedUnderlyingType(@NotNull KotlinTypeMarker kotlinTypeMarker);

    boolean hasAnnotation(@NotNull KotlinTypeMarker kotlinTypeMarker, @NotNull FqName fqName);

    boolean isArrayOrNullableArray(@NotNull KotlinTypeMarker kotlinTypeMarker);

    boolean isInlineClass(@NotNull TypeConstructorMarker typeConstructorMarker);

    boolean isUnderKotlinPackage(@NotNull TypeConstructorMarker typeConstructorMarker);

    @NotNull
    KotlinTypeMarker makeNullable(@NotNull KotlinTypeMarker kotlinTypeMarker);

    @NotNull
    SimpleTypeMarker nullableAnyType();

    @NotNull
    TypeSubstitutorMarker typeSubstitutorForUnderlyingType(@NotNull Map<TypeConstructorMarker, ? extends KotlinTypeMarker> map);
}
