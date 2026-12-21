package p144kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import p144kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import p144kotlin.reflect.jvm.internal.impl.types.checker.NewTypeVariableConstructor;
import p144kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import p144kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* JADX INFO: compiled from: StubTypes.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public abstract class AbstractStubType extends SimpleType {
    public static final Companion Companion = new Companion(null);
    private final boolean isMarkedNullable;
    private final MemberScope memberScope;
    private final NewTypeVariableConstructor originalTypeVariable;

    /* JADX INFO: compiled from: StubTypes.kt */
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        private Companion() {
        }
    }

    public AbstractStubType(NewTypeVariableConstructor originalTypeVariable, boolean z10) {
        C4448t.f(originalTypeVariable, "originalTypeVariable");
        this.originalTypeVariable = originalTypeVariable;
        this.isMarkedNullable = z10;
        this.memberScope = ErrorUtils.createErrorScope(ErrorScopeKind.STUB_TYPE_SCOPE, originalTypeVariable.toString());
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.types.KotlinType
    public List<TypeProjection> getArguments() {
        return C4423q.k();
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.types.KotlinType
    public TypeAttributes getAttributes() {
        return TypeAttributes.Companion.getEmpty();
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.types.KotlinType
    public MemberScope getMemberScope() {
        return this.memberScope;
    }

    public final NewTypeVariableConstructor getOriginalTypeVariable() {
        return this.originalTypeVariable;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.types.KotlinType
    public boolean isMarkedNullable() {
        return this.isMarkedNullable;
    }

    public abstract AbstractStubType materialize(boolean z10);

    @Override // p144kotlin.reflect.jvm.internal.impl.types.UnwrappedType, p144kotlin.reflect.jvm.internal.impl.types.KotlinType
    public AbstractStubType refine(KotlinTypeRefiner kotlinTypeRefiner) {
        C4448t.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    public SimpleType replaceAttributes(TypeAttributes newAttributes) {
        C4448t.f(newAttributes, "newAttributes");
        return this;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    public SimpleType makeNullableAsSpecified(boolean z10) {
        return z10 == isMarkedNullable() ? this : materialize(z10);
    }
}
