package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.NotNullTypeParameter;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class NotNullTypeParameterImpl extends DelegatingSimpleType implements NotNullTypeParameter {

    @NotNull
    private final SimpleType delegate;

    public NotNullTypeParameterImpl(@NotNull SimpleType simpleType) {
        Intrinsics.checkNotNullParameter(simpleType, "delegate");
        this.delegate = simpleType;
    }

    private final SimpleType prepareReplacement(SimpleType simpleType) {
        SimpleType simpleTypeMakeNullableAsSpecified = simpleType.makeNullableAsSpecified(false);
        return !TypeUtilsKt.isTypeParameter(simpleType) ? simpleTypeMakeNullableAsSpecified : new NotNullTypeParameterImpl(simpleTypeMakeNullableAsSpecified);
    }

    @NotNull
    protected SimpleType getDelegate() {
        return this.delegate;
    }

    public boolean isMarkedNullable() {
        return false;
    }

    public boolean isTypeParameter() {
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public KotlinType substitutionResult(@NotNull KotlinType kotlinType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(kotlinType, "replacement");
        FlexibleType flexibleTypeUnwrap = kotlinType.unwrap();
        if (!TypeUtilsKt.isTypeParameter(flexibleTypeUnwrap) && !TypeUtils.isNullableType(flexibleTypeUnwrap)) {
            return flexibleTypeUnwrap;
        }
        if (flexibleTypeUnwrap instanceof SimpleType) {
            return prepareReplacement((SimpleType) flexibleTypeUnwrap);
        }
        if (!(flexibleTypeUnwrap instanceof FlexibleType)) {
            throw new NoWhenBranchMatchedException();
        }
        FlexibleType flexibleType = flexibleTypeUnwrap;
        return TypeWithEnhancementKt.wrapEnhancement(KotlinTypeFactory.flexibleType(prepareReplacement(flexibleType.getLowerBound()), prepareReplacement(flexibleType.getUpperBound())), TypeWithEnhancementKt.getEnhancement(flexibleTypeUnwrap));
    }

    @NotNull
    /* JADX INFO: renamed from: makeNullableAsSpecified, reason: merged with bridge method [inline-methods] */
    public SimpleType m313makeNullableAsSpecified(boolean z) {
        return z ? getDelegate().makeNullableAsSpecified(true) : this;
    }

    @NotNull
    /* JADX INFO: renamed from: replaceDelegate, reason: merged with bridge method [inline-methods] */
    public NotNullTypeParameterImpl m316replaceDelegate(@NotNull SimpleType simpleType) {
        Intrinsics.checkNotNullParameter(simpleType, "delegate");
        return new NotNullTypeParameterImpl(simpleType);
    }

    @NotNull
    /* JADX INFO: renamed from: replaceAttributes, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public NotNullTypeParameterImpl m315replaceAttributes(@NotNull TypeAttributes typeAttributes) {
        Intrinsics.checkNotNullParameter(typeAttributes, "newAttributes");
        return new NotNullTypeParameterImpl(getDelegate().replaceAttributes(typeAttributes));
    }
}
