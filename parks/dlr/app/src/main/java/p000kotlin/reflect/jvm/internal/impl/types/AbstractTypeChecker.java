package p000kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.reflect.jvm.internal.impl.types.model.ArgumentList;
import p000kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import p000kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import p000kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import p000kotlin.reflect.jvm.internal.impl.types.model.IntersectionTypeConstructorMarker;
import p000kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import p000kotlin.reflect.jvm.internal.impl.types.model.RigidTypeMarker;
import p000kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import p000kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import p000kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import p000kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import p000kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import p000kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import p000kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContextContextualKt;
import p000kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext;
import p000kotlin.reflect.jvm.internal.impl.types.model.TypeVariableTypeConstructorMarker;
import p000kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import p000kotlin.reflect.jvm.internal.impl.utils.SmartList;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@SourceDebugExtension({"SMAP\nAbstractTypeChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/AbstractTypeChecker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/TypeCheckerState\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 TypeSystemContext.kt\norg/jetbrains/kotlin/types/model/TypeSystemContextKt\n*L\n1#1,907:1\n1#2:908\n1#2:922\n1#2:974\n1#2:1009\n141#3,13:909\n154#3,13:923\n55#3,8:947\n141#3,13:961\n154#3,13:975\n141#3,13:996\n154#3,13:1010\n1634#4,3:936\n1563#4:939\n1634#4,3:940\n1563#4:943\n1634#4,3:944\n1740#4,3:955\n1740#4,3:958\n774#4:988\n865#4:989\n866#4:995\n1374#4:1023\n1460#4,5:1024\n1761#4,3:1029\n1761#4,3:1032\n660#5,5:990\n*S KotlinDebug\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/AbstractTypeChecker\n*L\n388#1:922\n681#1:974\n760#1:1009\n388#1:909,13\n388#1:923,13\n534#1:947,8\n681#1:961,13\n681#1:975,13\n760#1:996,13\n760#1:1010,13\n431#1:936,3\n434#1:939\n434#1:940,3\n447#1:943\n447#1:944,3\n618#1:955,3\n629#1:958,3\n726#1:988\n726#1:989\n726#1:995\n769#1:1023\n769#1:1024,5\n340#1:1029,3\n348#1:1032,3\n727#1:990,5\n*E\n"})
public final class AbstractTypeChecker {

    @NotNull
    public static final AbstractTypeChecker INSTANCE = new AbstractTypeChecker();

    @JvmField
    public static boolean RUN_SLOW_ASSERTIONS;

    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TypeVariance.values().length];
            try {
                iArr[TypeVariance.INV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TypeVariance.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TypeVariance.IN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TypeCheckerState.LowerCapturedTypePolicy.values().length];
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.CHECK_ONLY_LOWER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.SKIP_LOWER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private AbstractTypeChecker() {
    }

    private final Boolean checkSubtypeForIntegerLiteralType(TypeCheckerState typeCheckerState, TypeSystemContext typeSystemContext, RigidTypeMarker rigidTypeMarker, RigidTypeMarker rigidTypeMarker2) {
        if (!TypeSystemContextContextualKt.isIntegerLiteralType(typeSystemContext, rigidTypeMarker) && !TypeSystemContextContextualKt.isIntegerLiteralType(typeSystemContext, rigidTypeMarker2)) {
            return null;
        }
        if (checkSubtypeForIntegerLiteralType$isIntegerLiteralTypeOrCapturedOne(typeSystemContext, rigidTypeMarker) && checkSubtypeForIntegerLiteralType$isIntegerLiteralTypeOrCapturedOne(typeSystemContext, rigidTypeMarker2)) {
            return Boolean.TRUE;
        }
        if (TypeSystemContextContextualKt.isIntegerLiteralType(typeSystemContext, rigidTypeMarker)) {
            if (checkSubtypeForIntegerLiteralType$isTypeInIntegerLiteralType(typeSystemContext, typeCheckerState, rigidTypeMarker, rigidTypeMarker2, false)) {
                return Boolean.TRUE;
            }
        } else if (TypeSystemContextContextualKt.isIntegerLiteralType(typeSystemContext, rigidTypeMarker2) && (checkSubtypeForIntegerLiteralType$isIntegerLiteralTypeInIntersectionComponents(typeSystemContext, rigidTypeMarker) || checkSubtypeForIntegerLiteralType$isTypeInIntegerLiteralType(typeSystemContext, typeCheckerState, rigidTypeMarker2, rigidTypeMarker, true))) {
            return Boolean.TRUE;
        }
        return null;
    }

    private static final boolean checkSubtypeForIntegerLiteralType$isCapturedIntegerLiteralType(TypeSystemContext typeSystemContext, RigidTypeMarker rigidTypeMarker) {
        KotlinTypeMarker type;
        RigidTypeMarker rigidTypeMarkerUpperBoundIfFlexible;
        return (rigidTypeMarker instanceof CapturedTypeMarker) && (type = TypeSystemContextContextualKt.getType(typeSystemContext, TypeSystemContextContextualKt.projection(typeSystemContext, TypeSystemContextContextualKt.typeConstructor(typeSystemContext, (CapturedTypeMarker) rigidTypeMarker)))) != null && (rigidTypeMarkerUpperBoundIfFlexible = TypeSystemContextContextualKt.upperBoundIfFlexible(typeSystemContext, type)) != null && TypeSystemContextContextualKt.isIntegerLiteralType(typeSystemContext, rigidTypeMarkerUpperBoundIfFlexible);
    }

    private static final boolean checkSubtypeForIntegerLiteralType$isIntegerLiteralTypeInIntersectionComponents(TypeSystemContext typeSystemContext, RigidTypeMarker rigidTypeMarker) {
        TypeConstructorMarker typeConstructorMarkerTypeConstructor = TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker);
        if (!(typeConstructorMarkerTypeConstructor instanceof IntersectionTypeConstructorMarker)) {
            return false;
        }
        Collection<KotlinTypeMarker> collectionSupertypes = TypeSystemContextContextualKt.supertypes(typeSystemContext, typeConstructorMarkerTypeConstructor);
        if ((collectionSupertypes instanceof Collection) && collectionSupertypes.isEmpty()) {
            return false;
        }
        Iterator<T> it = collectionSupertypes.iterator();
        while (it.hasNext()) {
            RigidTypeMarker rigidTypeMarkerAsRigidType = TypeSystemContextContextualKt.asRigidType(typeSystemContext, (KotlinTypeMarker) it.next());
            if (rigidTypeMarkerAsRigidType != null && TypeSystemContextContextualKt.isIntegerLiteralType(typeSystemContext, rigidTypeMarkerAsRigidType)) {
                return true;
            }
        }
        return false;
    }

    private static final boolean checkSubtypeForIntegerLiteralType$isIntegerLiteralTypeOrCapturedOne(TypeSystemContext typeSystemContext, RigidTypeMarker rigidTypeMarker) {
        return TypeSystemContextContextualKt.isIntegerLiteralType(typeSystemContext, rigidTypeMarker) || checkSubtypeForIntegerLiteralType$isCapturedIntegerLiteralType(typeSystemContext, rigidTypeMarker);
    }

    private static final boolean checkSubtypeForIntegerLiteralType$isTypeInIntegerLiteralType(TypeSystemContext typeSystemContext, TypeCheckerState typeCheckerState, RigidTypeMarker rigidTypeMarker, RigidTypeMarker rigidTypeMarker2, boolean z) {
        TypeCheckerState typeCheckerState2;
        RigidTypeMarker rigidTypeMarker3;
        Collection<KotlinTypeMarker> collectionPossibleIntegerTypes = TypeSystemContextContextualKt.possibleIntegerTypes(typeSystemContext, rigidTypeMarker);
        if ((collectionPossibleIntegerTypes instanceof Collection) && collectionPossibleIntegerTypes.isEmpty()) {
            return false;
        }
        for (KotlinTypeMarker kotlinTypeMarker : collectionPossibleIntegerTypes) {
            if (Intrinsics.areEqual(TypeSystemContextContextualKt.typeConstructor(typeSystemContext, kotlinTypeMarker), TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker2))) {
                return true;
            }
            if (z) {
                typeCheckerState2 = typeCheckerState;
                rigidTypeMarker3 = rigidTypeMarker2;
                if (isSubtypeOf$default(INSTANCE, typeCheckerState2, rigidTypeMarker3, kotlinTypeMarker, false, 8, null)) {
                    return true;
                }
            } else {
                typeCheckerState2 = typeCheckerState;
                rigidTypeMarker3 = rigidTypeMarker2;
            }
            typeCheckerState = typeCheckerState2;
            rigidTypeMarker2 = rigidTypeMarker3;
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:79:0x011c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0122  */
    private final Boolean checkSubtypeForSpecialCases(TypeCheckerState typeCheckerState, TypeSystemContext typeSystemContext, RigidTypeMarker rigidTypeMarker, RigidTypeMarker rigidTypeMarker2) throws NoWhenBranchMatchedException {
        TypeParameterMarker typeParameterForArgumentInBaseIfItEqualToTarget;
        boolean z = false;
        if (TypeSystemContextContextualKt.isError(typeSystemContext, rigidTypeMarker) || TypeSystemContextContextualKt.isError(typeSystemContext, rigidTypeMarker2)) {
            if (typeCheckerState.isErrorTypeEqualsToAnything()) {
                return Boolean.TRUE;
            }
            return (!TypeSystemContextContextualKt.isMarkedNullable(typeSystemContext, rigidTypeMarker) || TypeSystemContextContextualKt.isMarkedNullable(typeSystemContext, rigidTypeMarker2)) ? Boolean.valueOf(AbstractStrictEqualityTypeChecker.INSTANCE.strictEqualTypes(typeSystemContext, TypeSystemContextContextualKt.withNullability(typeSystemContext, rigidTypeMarker, false), TypeSystemContextContextualKt.withNullability(typeSystemContext, rigidTypeMarker2, false))) : Boolean.FALSE;
        }
        if (TypeSystemContextContextualKt.isStubTypeForBuilderInference(typeSystemContext, rigidTypeMarker) && TypeSystemContextContextualKt.isStubTypeForBuilderInference(typeSystemContext, rigidTypeMarker2)) {
            return Boolean.valueOf(isStubTypeSubtypeOfAnother(typeSystemContext, rigidTypeMarker, rigidTypeMarker2) || typeCheckerState.isStubTypeEqualsToAnything());
        }
        if (TypeSystemContextContextualKt.isStubType(typeSystemContext, rigidTypeMarker) || TypeSystemContextContextualKt.isStubType(typeSystemContext, rigidTypeMarker2)) {
            return Boolean.valueOf(typeCheckerState.isStubTypeEqualsToAnything());
        }
        CapturedTypeMarker capturedTypeMarkerAsCapturedTypeUnwrappingDnn = TypeSystemContextContextualKt.asCapturedTypeUnwrappingDnn(typeSystemContext, rigidTypeMarker2);
        KotlinTypeMarker kotlinTypeMarkerLowerType = capturedTypeMarkerAsCapturedTypeUnwrappingDnn != null ? TypeSystemContextContextualKt.lowerType(typeSystemContext, capturedTypeMarkerAsCapturedTypeUnwrappingDnn) : null;
        if (capturedTypeMarkerAsCapturedTypeUnwrappingDnn != null && kotlinTypeMarkerLowerType != null) {
            if (TypeSystemContextContextualKt.isMarkedNullable(typeSystemContext, rigidTypeMarker2)) {
                kotlinTypeMarkerLowerType = TypeSystemContextContextualKt.withNullability(typeSystemContext, kotlinTypeMarkerLowerType, true);
            } else if (TypeSystemContextContextualKt.isDefinitelyNotNullType(typeSystemContext, rigidTypeMarker2)) {
                kotlinTypeMarkerLowerType = TypeSystemContextContextualKt.makeDefinitelyNotNullOrNotNull(typeSystemContext, kotlinTypeMarkerLowerType);
            }
            int i = WhenMappings.$EnumSwitchMapping$1[typeCheckerState.getLowerCapturedTypePolicy(rigidTypeMarker, capturedTypeMarkerAsCapturedTypeUnwrappingDnn).ordinal()];
            if (i == 1) {
                return Boolean.valueOf(isSubtypeOf$default(this, typeCheckerState, rigidTypeMarker, kotlinTypeMarkerLowerType, false, 8, null));
            }
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (isSubtypeOf$default(this, typeCheckerState, rigidTypeMarker, kotlinTypeMarkerLowerType, false, 8, null)) {
                return Boolean.TRUE;
            }
        }
        TypeConstructorMarker typeConstructorMarkerTypeConstructor = TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker2);
        if (TypeSystemContextContextualKt.isIntersection(typeSystemContext, typeConstructorMarkerTypeConstructor)) {
            TypeSystemContextContextualKt.isMarkedNullable(typeSystemContext, rigidTypeMarker2);
            Collection<KotlinTypeMarker> collectionSupertypes = TypeSystemContextContextualKt.supertypes(typeSystemContext, typeConstructorMarkerTypeConstructor);
            if ((collectionSupertypes instanceof Collection) && collectionSupertypes.isEmpty()) {
                z = true;
            } else {
                Iterator<T> it = collectionSupertypes.iterator();
                while (it.hasNext()) {
                    if (!isSubtypeOf$default(INSTANCE, typeCheckerState, rigidTypeMarker, (KotlinTypeMarker) it.next(), false, 8, null)) {
                    }
                }
                z = true;
            }
            return Boolean.valueOf(z);
        }
        TypeConstructorMarker typeConstructorMarkerTypeConstructor2 = TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker);
        if (rigidTypeMarker instanceof CapturedTypeMarker) {
            typeParameterForArgumentInBaseIfItEqualToTarget = getTypeParameterForArgumentInBaseIfItEqualToTarget(typeSystemContext, rigidTypeMarker2, rigidTypeMarker);
            if (typeParameterForArgumentInBaseIfItEqualToTarget != null && TypeSystemContextContextualKt.hasRecursiveBounds(typeSystemContext, typeParameterForArgumentInBaseIfItEqualToTarget, TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker2))) {
                return Boolean.TRUE;
            }
        } else if (TypeSystemContextContextualKt.isIntersection(typeSystemContext, typeConstructorMarkerTypeConstructor2)) {
            Collection<KotlinTypeMarker> collectionSupertypes2 = TypeSystemContextContextualKt.supertypes(typeSystemContext, typeConstructorMarkerTypeConstructor2);
            if ((collectionSupertypes2 instanceof Collection) && collectionSupertypes2.isEmpty()) {
                typeParameterForArgumentInBaseIfItEqualToTarget = getTypeParameterForArgumentInBaseIfItEqualToTarget(typeSystemContext, rigidTypeMarker2, rigidTypeMarker);
                if (typeParameterForArgumentInBaseIfItEqualToTarget != null) {
                    return Boolean.TRUE;
                }
            } else {
                Iterator<T> it2 = collectionSupertypes2.iterator();
                while (it2.hasNext()) {
                    if (!(((KotlinTypeMarker) it2.next()) instanceof CapturedTypeMarker)) {
                    }
                }
                typeParameterForArgumentInBaseIfItEqualToTarget = getTypeParameterForArgumentInBaseIfItEqualToTarget(typeSystemContext, rigidTypeMarker2, rigidTypeMarker);
                if (typeParameterForArgumentInBaseIfItEqualToTarget != null) {
                    return Boolean.TRUE;
                }
            }
        }
        return null;
    }

    private final List<RigidTypeMarker> collectAllSupertypesWithGivenTypeConstructor(TypeCheckerState typeCheckerState, TypeSystemContext typeSystemContext, RigidTypeMarker rigidTypeMarker, TypeConstructorMarker typeConstructorMarker) {
        TypeCheckerState.SupertypesPolicy supertypesPolicySubstitutionSupertypePolicy;
        List<SimpleTypeMarker> listFastCorrespondingSupertypes = TypeSystemContextContextualKt.fastCorrespondingSupertypes(typeSystemContext, rigidTypeMarker, typeConstructorMarker);
        if (listFastCorrespondingSupertypes != null) {
            return listFastCorrespondingSupertypes;
        }
        if (!TypeSystemContextContextualKt.isClassTypeConstructor(typeSystemContext, typeConstructorMarker) && TypeSystemContextContextualKt.isClassType(typeSystemContext, rigidTypeMarker)) {
            return CollectionsKt.emptyList();
        }
        if (TypeSystemContextContextualKt.isCommonFinalClassConstructor(typeSystemContext, typeConstructorMarker)) {
            if (!typeSystemContext.areEqualTypeConstructors(TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker), typeConstructorMarker)) {
                return CollectionsKt.emptyList();
            }
            RigidTypeMarker rigidTypeMarkerCaptureFromArguments = typeSystemContext.captureFromArguments(rigidTypeMarker, CaptureStatus.FOR_SUBTYPING);
            if (rigidTypeMarkerCaptureFromArguments != null) {
                rigidTypeMarker = rigidTypeMarkerCaptureFromArguments;
            }
            return CollectionsKt.listOf(rigidTypeMarker);
        }
        SmartList smartList = new SmartList();
        typeCheckerState.initialize();
        ArrayDeque<RigidTypeMarker> supertypesDeque = typeCheckerState.getSupertypesDeque();
        Intrinsics.checkNotNull(supertypesDeque);
        Set<RigidTypeMarker> supertypesSet = typeCheckerState.getSupertypesSet();
        Intrinsics.checkNotNull(supertypesSet);
        supertypesDeque.push(rigidTypeMarker);
        while (!supertypesDeque.isEmpty()) {
            RigidTypeMarker rigidTypeMarkerPop = supertypesDeque.pop();
            Intrinsics.checkNotNull(rigidTypeMarkerPop);
            if (supertypesSet.add(rigidTypeMarkerPop)) {
                RigidTypeMarker rigidTypeMarkerCaptureFromArguments2 = typeSystemContext.captureFromArguments(rigidTypeMarkerPop, CaptureStatus.FOR_SUBTYPING);
                if (rigidTypeMarkerCaptureFromArguments2 == null) {
                    rigidTypeMarkerCaptureFromArguments2 = rigidTypeMarkerPop;
                }
                if (typeSystemContext.areEqualTypeConstructors(TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarkerCaptureFromArguments2), typeConstructorMarker)) {
                    smartList.add(rigidTypeMarkerCaptureFromArguments2);
                    supertypesPolicySubstitutionSupertypePolicy = TypeCheckerState.SupertypesPolicy.None.INSTANCE;
                } else {
                    supertypesPolicySubstitutionSupertypePolicy = TypeSystemContextContextualKt.argumentsCount(typeSystemContext, rigidTypeMarkerCaptureFromArguments2) == 0 ? TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE : typeCheckerState.getTypeSystemContext().substitutionSupertypePolicy(rigidTypeMarkerCaptureFromArguments2);
                }
                if (Intrinsics.areEqual(supertypesPolicySubstitutionSupertypePolicy, TypeCheckerState.SupertypesPolicy.None.INSTANCE)) {
                    supertypesPolicySubstitutionSupertypePolicy = null;
                }
                if (supertypesPolicySubstitutionSupertypePolicy != null) {
                    TypeSystemContext typeSystemContext2 = typeCheckerState.getTypeSystemContext();
                    Iterator<KotlinTypeMarker> it = typeSystemContext2.supertypes(typeSystemContext2.typeConstructor(rigidTypeMarkerPop)).iterator();
                    while (it.hasNext()) {
                        supertypesDeque.add(supertypesPolicySubstitutionSupertypePolicy.mo664transformType(typeCheckerState, it.next()));
                    }
                }
            }
        }
        typeCheckerState.clear();
        return smartList;
    }

    private final List<RigidTypeMarker> collectAndFilter(TypeCheckerState typeCheckerState, TypeSystemContext typeSystemContext, RigidTypeMarker rigidTypeMarker, TypeConstructorMarker typeConstructorMarker) {
        return selectOnlyPureKotlinSupertypes(typeSystemContext, collectAllSupertypesWithGivenTypeConstructor(typeCheckerState, typeSystemContext, rigidTypeMarker, typeConstructorMarker));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final boolean completeIsSubTypeOf(TypeCheckerState typeCheckerState, TypeSystemContext typeSystemContext, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2, boolean z) throws NoWhenBranchMatchedException {
        KotlinTypeMarker kotlinTypeMarkerPrepareType = typeCheckerState.prepareType(typeCheckerState.refineType(kotlinTypeMarker));
        KotlinTypeMarker kotlinTypeMarkerPrepareType2 = typeCheckerState.prepareType(typeCheckerState.refineType(kotlinTypeMarker2));
        if (typeCheckerState.isDnnTypesEqualToFlexible() && TypeSystemContextContextualKt.isFlexible(typeSystemContext, kotlinTypeMarkerPrepareType) && TypeSystemContextContextualKt.isDefinitelyNotNullType(typeSystemContext, kotlinTypeMarkerPrepareType2)) {
            FlexibleTypeMarker flexibleTypeMarkerAsFlexibleType = TypeSystemContextContextualKt.asFlexibleType(typeSystemContext, kotlinTypeMarkerPrepareType);
            Intrinsics.checkNotNull(flexibleTypeMarkerAsFlexibleType);
            RigidTypeMarker rigidTypeMarkerLowerBound = TypeSystemContextContextualKt.lowerBound(typeSystemContext, flexibleTypeMarkerAsFlexibleType);
            RigidTypeMarker rigidTypeMarkerAsRigidType = TypeSystemContextContextualKt.asRigidType(typeSystemContext, kotlinTypeMarkerPrepareType2);
            Intrinsics.checkNotNull(rigidTypeMarkerAsRigidType);
            return completeIsSubTypeOf(typeCheckerState, typeSystemContext, rigidTypeMarkerLowerBound, TypeSystemContextContextualKt.originalIfDefinitelyNotNullable(typeSystemContext, rigidTypeMarkerAsRigidType), z);
        }
        Boolean boolCheckSubtypeForSpecialCases = checkSubtypeForSpecialCases(typeCheckerState, typeSystemContext, TypeSystemContextContextualKt.lowerBoundIfFlexible(typeSystemContext, kotlinTypeMarkerPrepareType), TypeSystemContextContextualKt.upperBoundIfFlexible(typeSystemContext, kotlinTypeMarkerPrepareType2));
        if (boolCheckSubtypeForSpecialCases == null) {
            Boolean boolAddSubtypeConstraint = typeCheckerState.addSubtypeConstraint(kotlinTypeMarkerPrepareType, kotlinTypeMarkerPrepareType2, z);
            return boolAddSubtypeConstraint != null ? boolAddSubtypeConstraint.booleanValue() : isSubtypeOfForSingleClassifierType(typeCheckerState, typeSystemContext, TypeSystemContextContextualKt.lowerBoundIfFlexible(typeSystemContext, kotlinTypeMarkerPrepareType), TypeSystemContextContextualKt.upperBoundIfFlexible(typeSystemContext, kotlinTypeMarkerPrepareType2));
        }
        boolean zBooleanValue = boolCheckSubtypeForSpecialCases.booleanValue();
        typeCheckerState.addSubtypeConstraint(kotlinTypeMarkerPrepareType, kotlinTypeMarkerPrepareType2, z);
        return zBooleanValue;
    }

    private final TypeParameterMarker getTypeParameterForArgumentInBaseIfItEqualToTarget(TypeSystemContext typeSystemContext, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2) {
        KotlinTypeMarker type;
        int iArgumentsCount = TypeSystemContextContextualKt.argumentsCount(typeSystemContext, kotlinTypeMarker);
        int i = 0;
        while (true) {
            if (i >= iArgumentsCount) {
                return null;
            }
            TypeArgumentMarker argument = TypeSystemContextContextualKt.getArgument(typeSystemContext, kotlinTypeMarker, i);
            TypeArgumentMarker typeArgumentMarker = TypeSystemContextContextualKt.isStarProjection(typeSystemContext, argument) ? null : argument;
            if (typeArgumentMarker != null && (type = TypeSystemContextContextualKt.getType(typeSystemContext, typeArgumentMarker)) != null) {
                boolean z = TypeSystemContextContextualKt.isCapturedType(typeSystemContext, TypeSystemContextContextualKt.lowerBoundIfFlexible(typeSystemContext, type)) && TypeSystemContextContextualKt.isCapturedType(typeSystemContext, TypeSystemContextContextualKt.lowerBoundIfFlexible(typeSystemContext, kotlinTypeMarker2));
                if (Intrinsics.areEqual(type, kotlinTypeMarker2) || (z && Intrinsics.areEqual(TypeSystemContextContextualKt.typeConstructor(typeSystemContext, type), TypeSystemContextContextualKt.typeConstructor(typeSystemContext, kotlinTypeMarker2)))) {
                    return TypeSystemContextContextualKt.getParameter(typeSystemContext, TypeSystemContextContextualKt.typeConstructor(typeSystemContext, kotlinTypeMarker), i);
                }
                TypeParameterMarker typeParameterForArgumentInBaseIfItEqualToTarget = getTypeParameterForArgumentInBaseIfItEqualToTarget(typeSystemContext, type, kotlinTypeMarker2);
                if (typeParameterForArgumentInBaseIfItEqualToTarget != null) {
                    return typeParameterForArgumentInBaseIfItEqualToTarget;
                }
            }
            i++;
        }
    }

    private final boolean hasNothingSupertype(TypeCheckerState typeCheckerState, TypeSystemContext typeSystemContext, RigidTypeMarker rigidTypeMarker) {
        TypeConstructorMarker typeConstructorMarkerTypeConstructor = TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker);
        if (TypeSystemContextContextualKt.isClassTypeConstructor(typeSystemContext, typeConstructorMarkerTypeConstructor)) {
            return TypeSystemContextContextualKt.isNothingConstructor(typeSystemContext, typeConstructorMarkerTypeConstructor);
        }
        if (TypeSystemContextContextualKt.isNothingConstructor(typeSystemContext, TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker))) {
            return true;
        }
        typeCheckerState.initialize();
        ArrayDeque<RigidTypeMarker> supertypesDeque = typeCheckerState.getSupertypesDeque();
        Intrinsics.checkNotNull(supertypesDeque);
        Set<RigidTypeMarker> supertypesSet = typeCheckerState.getSupertypesSet();
        Intrinsics.checkNotNull(supertypesSet);
        supertypesDeque.push(rigidTypeMarker);
        while (!supertypesDeque.isEmpty()) {
            RigidTypeMarker rigidTypeMarkerPop = supertypesDeque.pop();
            Intrinsics.checkNotNull(rigidTypeMarkerPop);
            if (supertypesSet.add(rigidTypeMarkerPop)) {
                TypeCheckerState.SupertypesPolicy supertypesPolicy = TypeSystemContextContextualKt.isClassType(typeSystemContext, rigidTypeMarkerPop) ? TypeCheckerState.SupertypesPolicy.None.INSTANCE : TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE;
                if (Intrinsics.areEqual(supertypesPolicy, TypeCheckerState.SupertypesPolicy.None.INSTANCE)) {
                    supertypesPolicy = null;
                }
                if (supertypesPolicy == null) {
                    continue;
                } else {
                    TypeSystemContext typeSystemContext2 = typeCheckerState.getTypeSystemContext();
                    Iterator<KotlinTypeMarker> it = typeSystemContext2.supertypes(typeSystemContext2.typeConstructor(rigidTypeMarkerPop)).iterator();
                    while (it.hasNext()) {
                        RigidTypeMarker rigidTypeMarkerMo664transformType = supertypesPolicy.mo664transformType(typeCheckerState, it.next());
                        if (TypeSystemContextContextualKt.isNothingConstructor(typeSystemContext, TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarkerMo664transformType))) {
                            typeCheckerState.clear();
                            return true;
                        }
                        supertypesDeque.add(rigidTypeMarkerMo664transformType);
                    }
                }
            }
        }
        typeCheckerState.clear();
        return false;
    }

    private final boolean isCommonDenotableType(TypeSystemContext typeSystemContext, KotlinTypeMarker kotlinTypeMarker) {
        return (!TypeSystemContextContextualKt.isDenotable(typeSystemContext, TypeSystemContextContextualKt.typeConstructor(typeSystemContext, kotlinTypeMarker)) || TypeSystemContextContextualKt.isDynamic(typeSystemContext, kotlinTypeMarker) || TypeSystemContextContextualKt.isDefinitelyNotNullType(typeSystemContext, kotlinTypeMarker) || TypeSystemContextContextualKt.isNotNullTypeParameter(typeSystemContext, kotlinTypeMarker) || TypeSystemContextContextualKt.isFlexibleWithDifferentTypeConstructors(typeSystemContext, kotlinTypeMarker)) ? false : true;
    }

    private final boolean isStubTypeSubtypeOfAnother(TypeSystemContext typeSystemContext, RigidTypeMarker rigidTypeMarker, RigidTypeMarker rigidTypeMarker2) {
        if (TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker) != TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker2)) {
            return false;
        }
        if (TypeSystemContextContextualKt.isDefinitelyNotNullType(typeSystemContext, rigidTypeMarker) || !TypeSystemContextContextualKt.isDefinitelyNotNullType(typeSystemContext, rigidTypeMarker2)) {
            return !TypeSystemContextContextualKt.isMarkedNullable(typeSystemContext, rigidTypeMarker) || TypeSystemContextContextualKt.isMarkedNullable(typeSystemContext, rigidTypeMarker2);
        }
        return false;
    }

    public static /* synthetic */ boolean isSubtypeOf$default(AbstractTypeChecker abstractTypeChecker, TypeCheckerState typeCheckerState, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return abstractTypeChecker.isSubtypeOf(typeCheckerState, kotlinTypeMarker, kotlinTypeMarker2, z);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x00db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00da  */
    private final boolean isSubtypeOfForSingleClassifierType(final TypeCheckerState typeCheckerState, final TypeSystemContext typeSystemContext, RigidTypeMarker rigidTypeMarker, final RigidTypeMarker rigidTypeMarker2) {
        final Collection<RigidTypeMarker> arrayList;
        RigidTypeMarker rigidTypeMarkerAsRigidType;
        TypeConstructorMarker typeConstructorMarker;
        boolean z;
        KotlinTypeMarker type;
        if (RUN_SLOW_ASSERTIONS) {
            if (!TypeSystemContextContextualKt.isSingleClassifierType(typeSystemContext, rigidTypeMarker) && !TypeSystemContextContextualKt.isIntersection(typeSystemContext, TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker))) {
                typeCheckerState.isAllowedTypeVariable(rigidTypeMarker);
            }
            if (!TypeSystemContextContextualKt.isSingleClassifierType(typeSystemContext, rigidTypeMarker2)) {
                typeCheckerState.isAllowedTypeVariable(rigidTypeMarker2);
            }
        }
        boolean z2 = false;
        if (!AbstractNullabilityChecker.INSTANCE.isPossibleSubtype(typeCheckerState, rigidTypeMarker, rigidTypeMarker2)) {
            return false;
        }
        Boolean boolCheckSubtypeForIntegerLiteralType = checkSubtypeForIntegerLiteralType(typeCheckerState, typeSystemContext, rigidTypeMarker, rigidTypeMarker2);
        if (boolCheckSubtypeForIntegerLiteralType != null) {
            boolean zBooleanValue = boolCheckSubtypeForIntegerLiteralType.booleanValue();
            TypeCheckerState.addSubtypeConstraint$default(typeCheckerState, rigidTypeMarker, rigidTypeMarker2, false, 4, null);
            return zBooleanValue;
        }
        TypeConstructorMarker typeConstructorMarkerTypeConstructor = TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker2);
        boolean z3 = true;
        if ((typeSystemContext.areEqualTypeConstructors(TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker), typeConstructorMarkerTypeConstructor) && TypeSystemContextContextualKt.parametersCount(typeSystemContext, typeConstructorMarkerTypeConstructor) == 0) || TypeSystemContextContextualKt.isAnyConstructor(typeSystemContext, TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker2))) {
            return true;
        }
        List<RigidTypeMarker> listFindCorrespondingSupertypes = findCorrespondingSupertypes(typeCheckerState, rigidTypeMarker, typeConstructorMarkerTypeConstructor);
        int i = 10;
        if (listFindCorrespondingSupertypes.size() > 1) {
            TypeSystemContext typeSystemContext2 = typeCheckerState.getTypeSystemContext();
            TypeSystemInferenceExtensionContext typeSystemInferenceExtensionContext = typeSystemContext2 instanceof TypeSystemInferenceExtensionContext ? (TypeSystemInferenceExtensionContext) typeSystemContext2 : null;
            if (typeSystemInferenceExtensionContext == null || !typeSystemInferenceExtensionContext.isK2()) {
                List<RigidTypeMarker> list = listFindCorrespondingSupertypes;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (RigidTypeMarker rigidTypeMarker3 : list) {
                    rigidTypeMarkerAsRigidType = TypeSystemContextContextualKt.asRigidType(typeSystemContext, typeCheckerState.prepareType(rigidTypeMarker3));
                    if (rigidTypeMarkerAsRigidType == null) {
                        rigidTypeMarker3 = rigidTypeMarkerAsRigidType;
                    }
                    arrayList.add(rigidTypeMarker3);
                }
            } else {
                arrayList = new LinkedHashSet();
                for (RigidTypeMarker rigidTypeMarker4 : listFindCorrespondingSupertypes) {
                    RigidTypeMarker rigidTypeMarkerAsRigidType2 = TypeSystemContextContextualKt.asRigidType(typeSystemContext, typeCheckerState.prepareType(rigidTypeMarker4));
                    if (rigidTypeMarkerAsRigidType2 != null) {
                        rigidTypeMarker4 = rigidTypeMarkerAsRigidType2;
                    }
                    arrayList.add(rigidTypeMarker4);
                }
            }
        } else {
            List<RigidTypeMarker> list2 = listFindCorrespondingSupertypes;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            while (r7.hasNext()) {
                rigidTypeMarkerAsRigidType = TypeSystemContextContextualKt.asRigidType(typeSystemContext, typeCheckerState.prepareType(rigidTypeMarker3));
                if (rigidTypeMarkerAsRigidType == null) {
                    rigidTypeMarker3 = rigidTypeMarkerAsRigidType;
                }
                arrayList.add(rigidTypeMarker3);
            }
        }
        int size = arrayList.size();
        if (size == 0) {
            return hasNothingSupertype(typeCheckerState, typeSystemContext, rigidTypeMarker);
        }
        if (size == 1) {
            return isSubtypeForSameConstructor(typeCheckerState, typeSystemContext, TypeSystemContextContextualKt.asArgumentList(typeSystemContext, (RigidTypeMarker) CollectionsKt.first(arrayList)), rigidTypeMarker2);
        }
        ArgumentList argumentList = new ArgumentList(TypeSystemContextContextualKt.parametersCount(typeSystemContext, typeConstructorMarkerTypeConstructor));
        int iParametersCount = TypeSystemContextContextualKt.parametersCount(typeSystemContext, typeConstructorMarkerTypeConstructor);
        int i2 = 0;
        boolean z4 = false;
        while (i2 < iParametersCount) {
            z4 = (z4 || TypeSystemContextContextualKt.getVariance(typeSystemContext, TypeSystemContextContextualKt.getParameter(typeSystemContext, typeConstructorMarkerTypeConstructor, i2)) != TypeVariance.OUT) ? z3 : z2;
            if (z4) {
                typeConstructorMarker = typeConstructorMarkerTypeConstructor;
                z = z3;
            } else {
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, i));
                for (RigidTypeMarker rigidTypeMarker5 : arrayList) {
                    boolean z5 = z3;
                    TypeArgumentMarker argumentOrNull = TypeSystemContextContextualKt.getArgumentOrNull(typeSystemContext, rigidTypeMarker5, i2);
                    if (argumentOrNull != null) {
                        TypeConstructorMarker typeConstructorMarker2 = typeConstructorMarkerTypeConstructor;
                        if (TypeSystemContextContextualKt.getVariance(typeSystemContext, argumentOrNull) != TypeVariance.INV) {
                            argumentOrNull = null;
                        }
                        if (argumentOrNull != null && (type = TypeSystemContextContextualKt.getType(typeSystemContext, argumentOrNull)) != null) {
                            arrayList2.add(type);
                            z3 = z5;
                            typeConstructorMarkerTypeConstructor = typeConstructorMarker2;
                        }
                    }
                    throw new IllegalStateException(("Incorrect type: " + rigidTypeMarker5 + ", subType: " + rigidTypeMarker + ", superType: " + rigidTypeMarker2).toString());
                }
                typeConstructorMarker = typeConstructorMarkerTypeConstructor;
                z = z3;
                argumentList.add(TypeSystemContextContextualKt.asTypeArgument(typeSystemContext, typeSystemContext.intersectTypes(arrayList2)));
            }
            i2++;
            z3 = z;
            typeConstructorMarkerTypeConstructor = typeConstructorMarker;
            z2 = false;
            i = 10;
        }
        return (z4 || !isSubtypeForSameConstructor(typeCheckerState, typeSystemContext, argumentList, rigidTypeMarker2)) ? typeCheckerState.runForkingPoint(new Function1(arrayList, typeCheckerState, typeSystemContext, rigidTypeMarker2) { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker$$Lambda$0
            private final Collection arg$0;
            private final TypeCheckerState arg$1;
            private final TypeSystemContext arg$2;
            private final RigidTypeMarker arg$3;

            {
                this.arg$0 = arrayList;
                this.arg$1 = typeCheckerState;
                this.arg$2 = typeSystemContext;
                this.arg$3 = rigidTypeMarker2;
            }

            public Object invoke(Object obj) {
                return AbstractTypeChecker.isSubtypeOfForSingleClassifierType$lambda$5(this.arg$0, this.arg$1, this.arg$2, this.arg$3, (TypeCheckerState.ForkPointContext) obj);
            }
        }) : z3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit isSubtypeOfForSingleClassifierType$lambda$5(Collection collection, final TypeCheckerState typeCheckerState, final TypeSystemContext typeSystemContext, final RigidTypeMarker rigidTypeMarker, TypeCheckerState.ForkPointContext forkPointContext) {
        Intrinsics.checkNotNullParameter(forkPointContext, "$this$runForkingPoint");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            final RigidTypeMarker rigidTypeMarker2 = (RigidTypeMarker) it.next();
            forkPointContext.fork(new Function0(typeCheckerState, typeSystemContext, rigidTypeMarker2, rigidTypeMarker) { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker$$Lambda$1
                private final TypeCheckerState arg$0;
                private final TypeSystemContext arg$1;
                private final RigidTypeMarker arg$2;
                private final RigidTypeMarker arg$3;

                {
                    this.arg$0 = typeCheckerState;
                    this.arg$1 = typeSystemContext;
                    this.arg$2 = rigidTypeMarker2;
                    this.arg$3 = rigidTypeMarker;
                }

                public Object invoke() {
                    return Boolean.valueOf(AbstractTypeChecker.isSubtypeOfForSingleClassifierType$lambda$5$0(this.arg$0, this.arg$1, this.arg$2, this.arg$3));
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isSubtypeOfForSingleClassifierType$lambda$5$0(TypeCheckerState typeCheckerState, TypeSystemContext typeSystemContext, RigidTypeMarker rigidTypeMarker, RigidTypeMarker rigidTypeMarker2) {
        return INSTANCE.isSubtypeForSameConstructor(typeCheckerState, typeSystemContext, TypeSystemContextContextualKt.asArgumentList(typeSystemContext, rigidTypeMarker), rigidTypeMarker2);
    }

    private final boolean isTypeVariableAgainstStarProjectionForSelfType(TypeSystemContext typeSystemContext, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2, TypeConstructorMarker typeConstructorMarker) {
        TypeParameterMarker typeParameter;
        RigidTypeMarker rigidTypeMarkerAsRigidType = TypeSystemContextContextualKt.asRigidType(typeSystemContext, kotlinTypeMarker);
        if (rigidTypeMarkerAsRigidType instanceof CapturedTypeMarker) {
            CapturedTypeMarker capturedTypeMarker = (CapturedTypeMarker) rigidTypeMarkerAsRigidType;
            if (TypeSystemContextContextualKt.isOldCapturedType(typeSystemContext, capturedTypeMarker) || !TypeSystemContextContextualKt.isStarProjection(typeSystemContext, TypeSystemContextContextualKt.projection(typeSystemContext, TypeSystemContextContextualKt.typeConstructor(typeSystemContext, capturedTypeMarker))) || TypeSystemContextContextualKt.captureStatus(typeSystemContext, capturedTypeMarker) != CaptureStatus.FOR_SUBTYPING) {
                return false;
            }
            TypeConstructorMarker typeConstructorMarkerTypeConstructor = TypeSystemContextContextualKt.typeConstructor(typeSystemContext, kotlinTypeMarker2);
            TypeVariableTypeConstructorMarker typeVariableTypeConstructorMarker = typeConstructorMarkerTypeConstructor instanceof TypeVariableTypeConstructorMarker ? (TypeVariableTypeConstructorMarker) typeConstructorMarkerTypeConstructor : null;
            if (typeVariableTypeConstructorMarker != null && (typeParameter = TypeSystemContextContextualKt.getTypeParameter(typeSystemContext, typeVariableTypeConstructorMarker)) != null && TypeSystemContextContextualKt.hasRecursiveBounds(typeSystemContext, typeParameter, typeConstructorMarker)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<RigidTypeMarker> selectOnlyPureKotlinSupertypes(TypeSystemContext typeSystemContext, List<? extends RigidTypeMarker> list) {
        if (list.size() >= 2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                TypeArgumentListMarker typeArgumentListMarkerAsArgumentList = TypeSystemContextContextualKt.asArgumentList(typeSystemContext, (RigidTypeMarker) obj);
                int size = typeSystemContext.size(typeArgumentListMarkerAsArgumentList);
                int i = 0;
                while (true) {
                    if (i >= size) {
                        arrayList.add(obj);
                        break;
                    }
                    KotlinTypeMarker type = TypeSystemContextContextualKt.getType(typeSystemContext, typeSystemContext.get(typeArgumentListMarkerAsArgumentList, i));
                    if ((type != null ? TypeSystemContextContextualKt.asFlexibleType(typeSystemContext, type) : null) != null) {
                        break;
                    }
                    i++;
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return list;
    }

    @Nullable
    public final TypeVariance effectiveVariance(@NotNull TypeVariance typeVariance, @NotNull TypeVariance typeVariance2) {
        Intrinsics.checkNotNullParameter(typeVariance, "declared");
        Intrinsics.checkNotNullParameter(typeVariance2, "useSite");
        TypeVariance typeVariance3 = TypeVariance.INV;
        if (typeVariance == typeVariance3) {
            return typeVariance2;
        }
        if (typeVariance2 == typeVariance3 || typeVariance == typeVariance2) {
            return typeVariance;
        }
        return null;
    }

    public final boolean equalTypes(@NotNull TypeCheckerState typeCheckerState, @NotNull KotlinTypeMarker kotlinTypeMarker, @NotNull KotlinTypeMarker kotlinTypeMarker2) {
        Intrinsics.checkNotNullParameter(typeCheckerState, "state");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "a");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker2, "b");
        TypeSystemContext typeSystemContext = typeCheckerState.getTypeSystemContext();
        if (kotlinTypeMarker == kotlinTypeMarker2) {
            return true;
        }
        AbstractTypeChecker abstractTypeChecker = INSTANCE;
        if (abstractTypeChecker.isCommonDenotableType(typeSystemContext, kotlinTypeMarker) && abstractTypeChecker.isCommonDenotableType(typeSystemContext, kotlinTypeMarker2)) {
            KotlinTypeMarker kotlinTypeMarkerPrepareType = typeCheckerState.prepareType(typeCheckerState.refineType(kotlinTypeMarker));
            KotlinTypeMarker kotlinTypeMarkerPrepareType2 = typeCheckerState.prepareType(typeCheckerState.refineType(kotlinTypeMarker2));
            RigidTypeMarker rigidTypeMarkerLowerBoundIfFlexible = typeSystemContext.lowerBoundIfFlexible(kotlinTypeMarkerPrepareType);
            if (!typeSystemContext.areEqualTypeConstructors(typeSystemContext.typeConstructor(kotlinTypeMarkerPrepareType), typeSystemContext.typeConstructor(kotlinTypeMarkerPrepareType2))) {
                return false;
            }
            if (typeSystemContext.argumentsCount(rigidTypeMarkerLowerBoundIfFlexible) == 0) {
                return typeSystemContext.hasFlexibleNullability(kotlinTypeMarkerPrepareType) || typeSystemContext.hasFlexibleNullability(kotlinTypeMarkerPrepareType2) || typeSystemContext.isMarkedNullable(rigidTypeMarkerLowerBoundIfFlexible) == typeSystemContext.isMarkedNullable(typeSystemContext.lowerBoundIfFlexible(kotlinTypeMarkerPrepareType2));
            }
        }
        return isSubtypeOf$default(abstractTypeChecker, typeCheckerState, kotlinTypeMarker, kotlinTypeMarker2, false, 8, null) && isSubtypeOf$default(abstractTypeChecker, typeCheckerState, kotlinTypeMarker2, kotlinTypeMarker, false, 8, null);
    }

    @NotNull
    public final List<RigidTypeMarker> findCorrespondingSupertypes(@NotNull TypeCheckerState typeCheckerState, @NotNull RigidTypeMarker rigidTypeMarker, @NotNull TypeConstructorMarker typeConstructorMarker) {
        Intrinsics.checkNotNullParameter(typeCheckerState, "state");
        Intrinsics.checkNotNullParameter(rigidTypeMarker, "subType");
        Intrinsics.checkNotNullParameter(typeConstructorMarker, "superConstructor");
        return INSTANCE.findCorrespondingSupertypes(typeCheckerState, typeCheckerState.getTypeSystemContext(), rigidTypeMarker, typeConstructorMarker);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean isSubtypeForSameConstructor(@NotNull TypeCheckerState typeCheckerState, @NotNull TypeSystemContext typeSystemContext, @NotNull TypeArgumentListMarker typeArgumentListMarker, @NotNull RigidTypeMarker rigidTypeMarker) throws NoWhenBranchMatchedException {
        boolean zEqualTypes;
        TypeCheckerState typeCheckerState2 = typeCheckerState;
        Intrinsics.checkNotNullParameter(typeCheckerState2, "state");
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(typeArgumentListMarker, "capturedSubArguments");
        Intrinsics.checkNotNullParameter(rigidTypeMarker, "superType");
        TypeConstructorMarker typeConstructorMarkerTypeConstructor = TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker);
        int size = TypeSystemContextContextualKt.size(typeSystemContext, typeArgumentListMarker);
        int iParametersCount = TypeSystemContextContextualKt.parametersCount(typeSystemContext, typeConstructorMarkerTypeConstructor);
        if (size != iParametersCount || size != TypeSystemContextContextualKt.argumentsCount(typeSystemContext, rigidTypeMarker)) {
            return false;
        }
        for (int i = 0; i < iParametersCount; i++) {
            TypeArgumentMarker argument = TypeSystemContextContextualKt.getArgument(typeSystemContext, rigidTypeMarker, i);
            KotlinTypeMarker type = TypeSystemContextContextualKt.getType(typeSystemContext, argument);
            if (type != null) {
                TypeArgumentMarker typeArgumentMarker = TypeSystemContextContextualKt.get(typeSystemContext, typeArgumentListMarker, i);
                TypeSystemContextContextualKt.getVariance(typeSystemContext, typeArgumentMarker);
                TypeVariance typeVariance = TypeVariance.INV;
                KotlinTypeMarker type2 = TypeSystemContextContextualKt.getType(typeSystemContext, typeArgumentMarker);
                Intrinsics.checkNotNull(type2);
                TypeVariance typeVarianceEffectiveVariance = effectiveVariance(TypeSystemContextContextualKt.getVariance(typeSystemContext, TypeSystemContextContextualKt.getParameter(typeSystemContext, typeConstructorMarkerTypeConstructor, i)), TypeSystemContextContextualKt.getVariance(typeSystemContext, argument));
                if (typeVarianceEffectiveVariance == null) {
                    return typeCheckerState2.isErrorTypeEqualsToAnything();
                }
                if (typeVarianceEffectiveVariance != typeVariance || (!isTypeVariableAgainstStarProjectionForSelfType(typeSystemContext, type2, type, typeConstructorMarkerTypeConstructor) && !isTypeVariableAgainstStarProjectionForSelfType(typeSystemContext, type, type2, typeConstructorMarkerTypeConstructor))) {
                    if (typeCheckerState2.argumentsDepth > 100) {
                        throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + type2).toString());
                    }
                    typeCheckerState2.argumentsDepth++;
                    int i2 = WhenMappings.$EnumSwitchMapping$0[typeVarianceEffectiveVariance.ordinal()];
                    if (i2 == 1) {
                        zEqualTypes = INSTANCE.equalTypes(typeCheckerState2, type2, type);
                    } else if (i2 == 2) {
                        typeCheckerState2 = typeCheckerState;
                        zEqualTypes = isSubtypeOf$default(INSTANCE, typeCheckerState2, type2, type, false, 8, null);
                    } else {
                        if (i2 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        zEqualTypes = isSubtypeOf$default(INSTANCE, typeCheckerState2, type, type2, false, 8, null);
                        typeCheckerState2 = typeCheckerState;
                    }
                    typeCheckerState2.argumentsDepth--;
                    if (!zEqualTypes) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @JvmOverloads
    public final boolean isSubtypeOf(@NotNull TypeCheckerState typeCheckerState, @NotNull KotlinTypeMarker kotlinTypeMarker, @NotNull KotlinTypeMarker kotlinTypeMarker2) {
        Intrinsics.checkNotNullParameter(typeCheckerState, "state");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "subType");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker2, "superType");
        return isSubtypeOf$default(this, typeCheckerState, kotlinTypeMarker, kotlinTypeMarker2, false, 8, null);
    }

    @JvmOverloads
    public final boolean isSubtypeOf(@NotNull TypeCheckerState typeCheckerState, @NotNull KotlinTypeMarker kotlinTypeMarker, @NotNull KotlinTypeMarker kotlinTypeMarker2, boolean z) {
        Intrinsics.checkNotNullParameter(typeCheckerState, "state");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "subType");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker2, "superType");
        if (kotlinTypeMarker == kotlinTypeMarker2) {
            return true;
        }
        if (!typeCheckerState.customIsSubtypeOf(kotlinTypeMarker, kotlinTypeMarker2)) {
            return false;
        }
        return INSTANCE.completeIsSubTypeOf(typeCheckerState, typeCheckerState.getTypeSystemContext(), kotlinTypeMarker, kotlinTypeMarker2, z);
    }

    @NotNull
    public final List<RigidTypeMarker> findCorrespondingSupertypes(@NotNull TypeCheckerState typeCheckerState, @NotNull TypeSystemContext typeSystemContext, @NotNull RigidTypeMarker rigidTypeMarker, @NotNull TypeConstructorMarker typeConstructorMarker) {
        TypeCheckerState.SupertypesPolicy supertypesPolicy;
        Intrinsics.checkNotNullParameter(typeCheckerState, "state");
        Intrinsics.checkNotNullParameter(typeSystemContext, "c");
        Intrinsics.checkNotNullParameter(rigidTypeMarker, "subType");
        Intrinsics.checkNotNullParameter(typeConstructorMarker, "superConstructor");
        if (TypeSystemContextContextualKt.isClassType(typeSystemContext, rigidTypeMarker)) {
            return collectAndFilter(typeCheckerState, typeSystemContext, rigidTypeMarker, typeConstructorMarker);
        }
        if (!TypeSystemContextContextualKt.isClassTypeConstructor(typeSystemContext, typeConstructorMarker) && !TypeSystemContextContextualKt.isIntegerLiteralTypeConstructor(typeSystemContext, typeConstructorMarker)) {
            return collectAllSupertypesWithGivenTypeConstructor(typeCheckerState, typeSystemContext, rigidTypeMarker, typeConstructorMarker);
        }
        SmartList<RigidTypeMarker> smartList = new SmartList();
        typeCheckerState.initialize();
        ArrayDeque<RigidTypeMarker> supertypesDeque = typeCheckerState.getSupertypesDeque();
        Intrinsics.checkNotNull(supertypesDeque);
        Set<RigidTypeMarker> supertypesSet = typeCheckerState.getSupertypesSet();
        Intrinsics.checkNotNull(supertypesSet);
        supertypesDeque.push(rigidTypeMarker);
        while (!supertypesDeque.isEmpty()) {
            RigidTypeMarker rigidTypeMarkerPop = supertypesDeque.pop();
            Intrinsics.checkNotNull(rigidTypeMarkerPop);
            if (supertypesSet.add(rigidTypeMarkerPop)) {
                if (TypeSystemContextContextualKt.isClassType(typeSystemContext, rigidTypeMarkerPop)) {
                    smartList.add(rigidTypeMarkerPop);
                    supertypesPolicy = TypeCheckerState.SupertypesPolicy.None.INSTANCE;
                } else {
                    supertypesPolicy = TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE;
                }
                if (Intrinsics.areEqual(supertypesPolicy, TypeCheckerState.SupertypesPolicy.None.INSTANCE)) {
                    supertypesPolicy = null;
                }
                if (supertypesPolicy != null) {
                    TypeSystemContext typeSystemContext2 = typeCheckerState.getTypeSystemContext();
                    Iterator<KotlinTypeMarker> it = typeSystemContext2.supertypes(typeSystemContext2.typeConstructor(rigidTypeMarkerPop)).iterator();
                    while (it.hasNext()) {
                        supertypesDeque.add(supertypesPolicy.mo664transformType(typeCheckerState, it.next()));
                    }
                }
            }
        }
        typeCheckerState.clear();
        ArrayList arrayList = new ArrayList();
        for (RigidTypeMarker rigidTypeMarker2 : smartList) {
            AbstractTypeChecker abstractTypeChecker = INSTANCE;
            Intrinsics.checkNotNull(rigidTypeMarker2);
            CollectionsKt.addAll(arrayList, abstractTypeChecker.collectAndFilter(typeCheckerState, typeSystemContext, rigidTypeMarker2, typeConstructorMarker));
        }
        return arrayList;
    }
}
