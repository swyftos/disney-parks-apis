package p032kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import Ka.l;
import java.util.ArrayList;
import java.util.List;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import p032kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import p032kotlin.reflect.jvm.internal.impl.name.ClassId;
import p032kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import p032kotlin.reflect.jvm.internal.impl.types.ErasureProjectionComputer;
import p032kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import p032kotlin.reflect.jvm.internal.impl.types.KotlinType;
import p032kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import p032kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import p032kotlin.reflect.jvm.internal.impl.types.SimpleType;
import p032kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import p032kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import p032kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import p032kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import p032kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import p032kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import p032kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import p032kotlin.reflect.jvm.internal.impl.types.Variance;
import p032kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import p032kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p032kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import p079za.q;
import p079za.w;

/* JADX INFO: compiled from: RawSubstitution.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class RawSubstitution extends TypeSubstitution {
    public static final Companion Companion = new Companion(null);
    private static final JavaTypeAttributes lowerTypeAttr;
    private static final JavaTypeAttributes upperTypeAttr;
    private final RawProjectionComputer projectionComputer;
    private final TypeParameterUpperBoundEraser typeParameterUpperBoundEraser;

    /* JADX INFO: compiled from: RawSubstitution.kt */
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        private Companion() {
        }
    }

    static {
        TypeUsage typeUsage = TypeUsage.COMMON;
        lowerTypeAttr = JavaTypeAttributesKt.toAttributes$default(typeUsage, false, true, null, 5, null).withFlexibility(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND);
        upperTypeAttr = JavaTypeAttributesKt.toAttributes$default(typeUsage, false, true, null, 5, null).withFlexibility(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RawSubstitution() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final q<SimpleType, Boolean> eraseInflexibleBasedOnClassDescriptor(final SimpleType simpleType, final ClassDescriptor classDescriptor, final JavaTypeAttributes javaTypeAttributes) {
        if (simpleType.getConstructor().getParameters().isEmpty()) {
            return w.a(simpleType, Boolean.FALSE);
        }
        if (KotlinBuiltIns.isArray(simpleType)) {
            TypeProjection typeProjection = simpleType.getArguments().get(0);
            Variance projectionKind = typeProjection.getProjectionKind();
            KotlinType type = typeProjection.getType();
            C1346t.e(type, "getType(...)");
            return w.a(KotlinTypeFactory.simpleType$default(simpleType.getAttributes(), simpleType.getConstructor(), C1321q.e(new TypeProjectionImpl(projectionKind, eraseType(type, javaTypeAttributes))), simpleType.isMarkedNullable(), (KotlinTypeRefiner) null, 16, (Object) null), Boolean.FALSE);
        }
        if (KotlinTypeKt.isError(simpleType)) {
            return w.a(ErrorUtils.createErrorType(ErrorTypeKind.ERROR_RAW_TYPE, simpleType.getConstructor().toString()), Boolean.FALSE);
        }
        MemberScope memberScope = classDescriptor.getMemberScope(this);
        C1346t.e(memberScope, "getMemberScope(...)");
        TypeAttributes attributes = simpleType.getAttributes();
        TypeConstructor typeConstructor = classDescriptor.getTypeConstructor();
        C1346t.e(typeConstructor, "getTypeConstructor(...)");
        List<TypeParameterDescriptor> parameters = classDescriptor.getTypeConstructor().getParameters();
        C1346t.e(parameters, "getParameters(...)");
        ArrayList arrayList = new ArrayList(C1321q.v(parameters, 10));
        for (TypeParameterDescriptor typeParameterDescriptor : parameters) {
            RawProjectionComputer rawProjectionComputer = this.projectionComputer;
            C1346t.c(typeParameterDescriptor);
            arrayList.add(ErasureProjectionComputer.computeProjection$default(rawProjectionComputer, typeParameterDescriptor, javaTypeAttributes, this.typeParameterUpperBoundEraser, null, 8, null));
        }
        return w.a(KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(attributes, typeConstructor, arrayList, simpleType.isMarkedNullable(), memberScope, new l(classDescriptor, this, simpleType, javaTypeAttributes) { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawSubstitution$$Lambda$0
            private final ClassDescriptor arg$0;
            private final RawSubstitution arg$1;
            private final SimpleType arg$2;
            private final JavaTypeAttributes arg$3;

            {
                this.arg$0 = classDescriptor;
                this.arg$1 = this;
                this.arg$2 = simpleType;
                this.arg$3 = javaTypeAttributes;
            }

            @Override // Ka.l
            public Object invoke(Object obj) {
                return RawSubstitution.eraseInflexibleBasedOnClassDescriptor$lambda$2(this.arg$0, this.arg$1, this.arg$2, this.arg$3, (KotlinTypeRefiner) obj);
            }
        }), Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SimpleType eraseInflexibleBasedOnClassDescriptor$lambda$2(ClassDescriptor classDescriptor, RawSubstitution rawSubstitution, SimpleType simpleType, JavaTypeAttributes javaTypeAttributes, KotlinTypeRefiner kotlinTypeRefiner) {
        ClassDescriptor classDescriptorFindClassAcrossModuleDependencies;
        C1346t.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        ClassId classId = DescriptorUtilsKt.getClassId(classDescriptor);
        if (classId == null || (classDescriptorFindClassAcrossModuleDependencies = kotlinTypeRefiner.findClassAcrossModuleDependencies(classId)) == null || C1346t.a(classDescriptorFindClassAcrossModuleDependencies, classDescriptor)) {
            return null;
        }
        return rawSubstitution.eraseInflexibleBasedOnClassDescriptor(simpleType, classDescriptorFindClassAcrossModuleDependencies, javaTypeAttributes).c();
    }

    private final KotlinType eraseType(KotlinType kotlinType, JavaTypeAttributes javaTypeAttributes) {
        ClassifierDescriptor classifierDescriptorMo9getDeclarationDescriptor = kotlinType.getConstructor().mo9getDeclarationDescriptor();
        if (classifierDescriptorMo9getDeclarationDescriptor instanceof TypeParameterDescriptor) {
            return eraseType(this.typeParameterUpperBoundEraser.getErasedUpperBound((TypeParameterDescriptor) classifierDescriptorMo9getDeclarationDescriptor, javaTypeAttributes.markIsRaw(true)), javaTypeAttributes);
        }
        if (!(classifierDescriptorMo9getDeclarationDescriptor instanceof ClassDescriptor)) {
            throw new IllegalStateException(("Unexpected declaration kind: " + classifierDescriptorMo9getDeclarationDescriptor).toString());
        }
        ClassifierDescriptor classifierDescriptorMo9getDeclarationDescriptor2 = FlexibleTypesKt.upperIfFlexible(kotlinType).getConstructor().mo9getDeclarationDescriptor();
        if (classifierDescriptorMo9getDeclarationDescriptor2 instanceof ClassDescriptor) {
            q<SimpleType, Boolean> qVarEraseInflexibleBasedOnClassDescriptor = eraseInflexibleBasedOnClassDescriptor(FlexibleTypesKt.lowerIfFlexible(kotlinType), (ClassDescriptor) classifierDescriptorMo9getDeclarationDescriptor, lowerTypeAttr);
            SimpleType simpleTypeA = qVarEraseInflexibleBasedOnClassDescriptor.a();
            boolean zBooleanValue = qVarEraseInflexibleBasedOnClassDescriptor.b().booleanValue();
            q<SimpleType, Boolean> qVarEraseInflexibleBasedOnClassDescriptor2 = eraseInflexibleBasedOnClassDescriptor(FlexibleTypesKt.upperIfFlexible(kotlinType), (ClassDescriptor) classifierDescriptorMo9getDeclarationDescriptor2, upperTypeAttr);
            SimpleType simpleTypeA2 = qVarEraseInflexibleBasedOnClassDescriptor2.a();
            return (zBooleanValue || qVarEraseInflexibleBasedOnClassDescriptor2.b().booleanValue()) ? new RawTypeImpl(simpleTypeA, simpleTypeA2) : KotlinTypeFactory.flexibleType(simpleTypeA, simpleTypeA2);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + classifierDescriptorMo9getDeclarationDescriptor2 + "\" while for lower it's \"" + classifierDescriptorMo9getDeclarationDescriptor + '\"').toString());
    }

    static /* synthetic */ KotlinType eraseType$default(RawSubstitution rawSubstitution, KotlinType kotlinType, JavaTypeAttributes javaTypeAttributes, int i, Object obj) {
        if ((i & 2) != 0) {
            javaTypeAttributes = new JavaTypeAttributes(TypeUsage.COMMON, null, false, false, null, null, 62, null);
        }
        return rawSubstitution.eraseType(kotlinType, javaTypeAttributes);
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    public boolean isEmpty() {
        return false;
    }

    public RawSubstitution(TypeParameterUpperBoundEraser typeParameterUpperBoundEraser) {
        RawProjectionComputer rawProjectionComputer = new RawProjectionComputer();
        this.projectionComputer = rawProjectionComputer;
        this.typeParameterUpperBoundEraser = typeParameterUpperBoundEraser == null ? new TypeParameterUpperBoundEraser(rawProjectionComputer, null, 2, null) : typeParameterUpperBoundEraser;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    /* JADX INFO: renamed from: get */
    public TypeProjectionImpl mo14get(KotlinType key) {
        C1346t.f(key, "key");
        return new TypeProjectionImpl(eraseType$default(this, key, null, 2, null));
    }

    public /* synthetic */ RawSubstitution(TypeParameterUpperBoundEraser typeParameterUpperBoundEraser, int i, C1338k c1338k) {
        this((i & 1) != 0 ? null : typeParameterUpperBoundEraser);
    }
}
