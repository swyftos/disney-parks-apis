package p000kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import p000kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import p000kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import p000kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import p000kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import p000kotlin.reflect.jvm.internal.impl.types.model.TypeSubstitutorMarker;
import p000kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@SourceDebugExtension({"SMAP\nexpandedTypeUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 expandedTypeUtils.kt\norg/jetbrains/kotlin/types/ExpandedTypeUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,103:1\n1573#2:104\n1604#2,4:105\n1563#2:109\n1634#2,3:110\n1#3:113\n*S KotlinDebug\n*F\n+ 1 expandedTypeUtils.kt\norg/jetbrains/kotlin/types/ExpandedTypeUtilsKt\n*L\n62#1:104\n62#1:105,4\n65#1:109\n65#1:110,3\n*E\n"})
public final class ExpandedTypeUtilsKt {

    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TypeVariance.values().length];
            try {
                iArr[TypeVariance.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final TypeParameterMarker asTypeParameter(TypeSystemCommonBackendContext typeSystemCommonBackendContext, KotlinTypeMarker kotlinTypeMarker) {
        return typeSystemCommonBackendContext.getTypeParameterClassifier(typeSystemCommonBackendContext.typeConstructor(kotlinTypeMarker));
    }

    private static final TypeParameterMarker asTypeParameterOrArrayThereof(TypeSystemCommonBackendContext typeSystemCommonBackendContext, KotlinTypeMarker kotlinTypeMarker) {
        KotlinTypeMarker type;
        TypeParameterMarker typeParameterMarkerAsTypeParameter = asTypeParameter(typeSystemCommonBackendContext, kotlinTypeMarker);
        if (typeParameterMarkerAsTypeParameter != null) {
            return typeParameterMarkerAsTypeParameter;
        }
        if (typeSystemCommonBackendContext.isArrayOrNullableArray(kotlinTypeMarker) && (type = typeSystemCommonBackendContext.getType((TypeArgumentMarker) CollectionsKt.single(typeSystemCommonBackendContext.getArguments(kotlinTypeMarker)))) != null) {
            return asTypeParameterOrArrayThereof(typeSystemCommonBackendContext, type);
        }
        return null;
    }

    @Nullable
    public static final KotlinTypeMarker computeExpandedTypeForInlineClass(@NotNull TypeSystemCommonBackendContext typeSystemCommonBackendContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemCommonBackendContext, "<this>");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "inlineClassType");
        return computeExpandedTypeInner(typeSystemCommonBackendContext, kotlinTypeMarker, new HashSet());
    }

    private static final KotlinTypeMarker computeExpandedTypeInner(TypeSystemCommonBackendContext typeSystemCommonBackendContext, KotlinTypeMarker kotlinTypeMarker, HashSet<TypeConstructorMarker> hashSet) {
        KotlinTypeMarker kotlinTypeMarkerComputeExpandedTypeInner;
        TypeConstructorMarker typeConstructorMarkerTypeConstructor = typeSystemCommonBackendContext.typeConstructor(kotlinTypeMarker);
        if (!hashSet.add(typeConstructorMarkerTypeConstructor)) {
            return null;
        }
        TypeParameterMarker typeParameterClassifier = typeSystemCommonBackendContext.getTypeParameterClassifier(typeConstructorMarkerTypeConstructor);
        if (typeParameterClassifier != null) {
            KotlinTypeMarker representativeUpperBound = typeSystemCommonBackendContext.getRepresentativeUpperBound(typeParameterClassifier);
            KotlinTypeMarker kotlinTypeMarkerComputeExpandedTypeInner2 = computeExpandedTypeInner(typeSystemCommonBackendContext, representativeUpperBound, hashSet);
            if (kotlinTypeMarkerComputeExpandedTypeInner2 == null) {
                return null;
            }
            boolean z = typeSystemCommonBackendContext.isInlineClass(typeSystemCommonBackendContext.typeConstructor(representativeUpperBound)) || ((representativeUpperBound instanceof SimpleTypeMarker) && typeSystemCommonBackendContext.isPrimitiveType((SimpleTypeMarker) representativeUpperBound));
            if ((kotlinTypeMarkerComputeExpandedTypeInner2 instanceof SimpleTypeMarker) && typeSystemCommonBackendContext.isPrimitiveType((SimpleTypeMarker) kotlinTypeMarkerComputeExpandedTypeInner2) && typeSystemCommonBackendContext.isNullableType(kotlinTypeMarker) && z) {
                return typeSystemCommonBackendContext.makeNullable(representativeUpperBound);
            }
            return (typeSystemCommonBackendContext.isNullableType(kotlinTypeMarkerComputeExpandedTypeInner2) || !typeSystemCommonBackendContext.isMarkedNullable(kotlinTypeMarker)) ? kotlinTypeMarkerComputeExpandedTypeInner2 : typeSystemCommonBackendContext.makeNullable(kotlinTypeMarkerComputeExpandedTypeInner2);
        }
        if (typeSystemCommonBackendContext.isInlineClass(typeConstructorMarkerTypeConstructor)) {
            KotlinTypeMarker substitutedUnderlyingType = getSubstitutedUnderlyingType(typeSystemCommonBackendContext, kotlinTypeMarker);
            if (substitutedUnderlyingType == null || (kotlinTypeMarkerComputeExpandedTypeInner = computeExpandedTypeInner(typeSystemCommonBackendContext, substitutedUnderlyingType, hashSet)) == null) {
                return null;
            }
            if (!typeSystemCommonBackendContext.isNullableType(kotlinTypeMarker)) {
                return kotlinTypeMarkerComputeExpandedTypeInner;
            }
            if (!typeSystemCommonBackendContext.isNullableType(kotlinTypeMarkerComputeExpandedTypeInner) && (!(kotlinTypeMarkerComputeExpandedTypeInner instanceof SimpleTypeMarker) || !typeSystemCommonBackendContext.isPrimitiveType((SimpleTypeMarker) kotlinTypeMarkerComputeExpandedTypeInner))) {
                return typeSystemCommonBackendContext.makeNullable(kotlinTypeMarkerComputeExpandedTypeInner);
            }
        }
        return kotlinTypeMarker;
    }

    private static final KotlinTypeMarker getSubstitutedUnderlyingType(TypeSystemCommonBackendContext typeSystemCommonBackendContext, KotlinTypeMarker kotlinTypeMarker) {
        List<TypeParameterMarker> parameters = typeSystemCommonBackendContext.getParameters(typeSystemCommonBackendContext.typeConstructor(kotlinTypeMarker));
        List<TypeArgumentMarker> arguments = typeSystemCommonBackendContext.getArguments(kotlinTypeMarker);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arguments, 10));
        int i = 0;
        for (Object obj : arguments) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            KotlinTypeMarker type = typeSystemCommonBackendContext.getType((TypeArgumentMarker) obj);
            if (type == null) {
                type = typeSystemCommonBackendContext.getRepresentativeUpperBound(parameters.get(i));
            }
            arrayList.add(type);
            i = i2;
        }
        List<TypeParameterMarker> list = parameters;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(typeSystemCommonBackendContext.getTypeConstructor((TypeParameterMarker) it.next()));
        }
        TypeSubstitutorMarker typeSubstitutorMarkerTypeSubstitutorForUnderlyingType = typeSystemCommonBackendContext.typeSubstitutorForUnderlyingType(MapsKt.toMap(CollectionsKt.zip(arrayList2, arrayList)));
        KotlinTypeMarker unsubstitutedUnderlyingType = typeSystemCommonBackendContext.getUnsubstitutedUnderlyingType(kotlinTypeMarker);
        if (unsubstitutedUnderlyingType == null) {
            return null;
        }
        TypeParameterMarker typeParameterMarkerAsTypeParameterOrArrayThereof = asTypeParameterOrArrayThereof(typeSystemCommonBackendContext, unsubstitutedUnderlyingType);
        return typeParameterMarkerAsTypeParameterOrArrayThereof == null ? typeSystemCommonBackendContext.safeSubstitute(typeSubstitutorMarkerTypeSubstitutorForUnderlyingType, unsubstitutedUnderlyingType) : substituteUpperBound(typeSystemCommonBackendContext, unsubstitutedUnderlyingType, typeSystemCommonBackendContext.safeSubstitute(typeSubstitutorMarkerTypeSubstitutorForUnderlyingType, typeSystemCommonBackendContext.getRepresentativeUpperBound(typeParameterMarkerAsTypeParameterOrArrayThereof)));
    }

    private static final KotlinTypeMarker substituteUpperBound(TypeSystemCommonBackendContext typeSystemCommonBackendContext, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2) {
        KotlinTypeMarker kotlinTypeMarkerSubstituteUpperBound;
        if (asTypeParameter(typeSystemCommonBackendContext, kotlinTypeMarker) != null) {
            return typeSystemCommonBackendContext.isNullableType(kotlinTypeMarker) ? typeSystemCommonBackendContext.makeNullable(kotlinTypeMarker2) : kotlinTypeMarker2;
        }
        TypeArgumentMarker typeArgumentMarker = (TypeArgumentMarker) CollectionsKt.single(typeSystemCommonBackendContext.getArguments(kotlinTypeMarker));
        if (WhenMappings.$EnumSwitchMapping$0[typeSystemCommonBackendContext.getVariance(typeArgumentMarker).ordinal()] == 1) {
            kotlinTypeMarkerSubstituteUpperBound = typeSystemCommonBackendContext.nullableAnyType();
        } else {
            KotlinTypeMarker type = typeSystemCommonBackendContext.getType(typeArgumentMarker);
            Intrinsics.checkNotNull(type);
            kotlinTypeMarkerSubstituteUpperBound = substituteUpperBound(typeSystemCommonBackendContext, type, kotlinTypeMarker2);
        }
        SimpleTypeMarker simpleTypeMarkerArrayType = typeSystemCommonBackendContext.arrayType(kotlinTypeMarkerSubstituteUpperBound);
        return typeSystemCommonBackendContext.isNullableType(kotlinTypeMarker) ? typeSystemCommonBackendContext.makeNullable(simpleTypeMarkerArrayType) : simpleTypeMarkerArrayType;
    }
}
