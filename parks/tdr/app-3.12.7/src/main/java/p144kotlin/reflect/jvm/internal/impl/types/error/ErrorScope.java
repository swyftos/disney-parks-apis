package p144kotlin.reflect.jvm.internal.impl.types.error;

import Ka.l;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.U;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import p144kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import p144kotlin.reflect.jvm.internal.impl.name.Name;
import p144kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

/* JADX INFO: compiled from: ErrorScope.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class ErrorScope implements MemberScope {
    private final String debugMessage;
    private final ErrorScopeKind kind;

    public ErrorScope(ErrorScopeKind kind, String... formatParams) {
        C4448t.f(kind, "kind");
        C4448t.f(formatParams, "formatParams");
        this.kind = kind;
        String debugMessage = kind.getDebugMessage();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(debugMessage, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        C4448t.e(str, "format(...)");
        this.debugMessage = str;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set<Name> getClassifierNames() {
        return U.d();
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: getContributedClassifier */
    public ClassifierDescriptor mo12getContributedClassifier(Name name, LookupLocation location) {
        C4448t.f(name, "name");
        C4448t.f(location, "location");
        String str = String.format(ErrorEntity.ERROR_CLASS.getDebugText(), Arrays.copyOf(new Object[]{name}, 1));
        C4448t.e(str, "format(...)");
        Name nameSpecial = Name.special(str);
        C4448t.e(nameSpecial, "special(...)");
        return new ErrorClassDescriptor(nameSpecial);
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter kindFilter, l<? super Name, Boolean> nameFilter) {
        C4448t.f(kindFilter, "kindFilter");
        C4448t.f(nameFilter, "nameFilter");
        return C4423q.k();
    }

    protected final String getDebugMessage() {
        return this.debugMessage;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set<Name> getFunctionNames() {
        return U.d();
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set<Name> getVariableNames() {
        return U.d();
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: recordLookup */
    public void mo16recordLookup(Name name, LookupLocation location) {
        C4448t.f(name, "name");
        C4448t.f(location, "location");
    }

    public String toString() {
        return "ErrorScope{" + this.debugMessage + '}';
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope, p144kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public Set<SimpleFunctionDescriptor> getContributedFunctions(Name name, LookupLocation location) {
        C4448t.f(name, "name");
        C4448t.f(location, "location");
        return U.c(new ErrorFunctionDescriptor(ErrorUtils.INSTANCE.getErrorClass()));
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set<PropertyDescriptor> getContributedVariables(Name name, LookupLocation location) {
        C4448t.f(name, "name");
        C4448t.f(location, "location");
        return ErrorUtils.INSTANCE.getErrorPropertyGroup();
    }
}
