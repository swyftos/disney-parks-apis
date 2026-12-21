package p144kotlin.reflect.jvm.internal.impl.types.error;

import Ka.l;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import p144kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import p144kotlin.reflect.jvm.internal.impl.name.Name;
import p144kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;

/* JADX INFO: compiled from: ThrowingScope.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class ThrowingScope extends ErrorScope {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThrowingScope(ErrorScopeKind kind, String... formatParams) {
        super(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
        C4448t.f(kind, "kind");
        C4448t.f(formatParams, "formatParams");
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.types.error.ErrorScope, p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set<Name> getClassifierNames() {
        throw new IllegalStateException();
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.types.error.ErrorScope, p144kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: getContributedClassifier */
    public ClassifierDescriptor mo12getContributedClassifier(Name name, LookupLocation location) {
        C4448t.f(name, "name");
        C4448t.f(location, "location");
        throw new IllegalStateException(getDebugMessage() + ", required name: " + name);
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.types.error.ErrorScope, p144kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter kindFilter, l<? super Name, Boolean> nameFilter) {
        C4448t.f(kindFilter, "kindFilter");
        C4448t.f(nameFilter, "nameFilter");
        throw new IllegalStateException(getDebugMessage());
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.types.error.ErrorScope, p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set<Name> getFunctionNames() {
        throw new IllegalStateException();
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.types.error.ErrorScope, p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set<Name> getVariableNames() {
        throw new IllegalStateException();
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.types.error.ErrorScope
    public String toString() {
        return "ThrowingScope{" + getDebugMessage() + '}';
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.types.error.ErrorScope, p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope, p144kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public Set<SimpleFunctionDescriptor> getContributedFunctions(Name name, LookupLocation location) {
        C4448t.f(name, "name");
        C4448t.f(location, "location");
        throw new IllegalStateException(getDebugMessage() + ", required name: " + name);
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.types.error.ErrorScope, p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set<PropertyDescriptor> getContributedVariables(Name name, LookupLocation location) {
        C4448t.f(name, "name");
        C4448t.f(location, "location");
        throw new IllegalStateException(getDebugMessage() + ", required name: " + name);
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.types.error.ErrorScope, p144kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: recordLookup, reason: merged with bridge method [inline-methods] */
    public Void mo16recordLookup(Name name, LookupLocation location) {
        C4448t.f(name, "name");
        C4448t.f(location, "location");
        throw new IllegalStateException();
    }
}
