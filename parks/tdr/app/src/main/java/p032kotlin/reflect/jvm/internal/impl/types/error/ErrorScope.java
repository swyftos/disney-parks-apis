package p032kotlin.reflect.jvm.internal.impl.types.error;

import Ka.l;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import p032kotlin.collections.C1321q;
import p032kotlin.collections.U;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import p032kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import p032kotlin.reflect.jvm.internal.impl.name.Name;
import p032kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

/* JADX INFO: compiled from: ErrorScope.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class ErrorScope implements MemberScope {
    private final String debugMessage;
    private final ErrorScopeKind kind;

    public ErrorScope(ErrorScopeKind kind, String... formatParams) {
        C1346t.f(kind, "kind");
        C1346t.f(formatParams, "formatParams");
        this.kind = kind;
        String debugMessage = kind.getDebugMessage();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(debugMessage, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        C1346t.e(str, "format(...)");
        this.debugMessage = str;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set<Name> getClassifierNames() {
        return U.d();
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: getContributedClassifier */
    public ClassifierDescriptor mo11getContributedClassifier(Name name, LookupLocation location) {
        C1346t.f(name, "name");
        C1346t.f(location, "location");
        String str = String.format(ErrorEntity.ERROR_CLASS.getDebugText(), Arrays.copyOf(new Object[]{name}, 1));
        C1346t.e(str, "format(...)");
        Name nameSpecial = Name.special(str);
        C1346t.e(nameSpecial, "special(...)");
        return new ErrorClassDescriptor(nameSpecial);
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter kindFilter, l<? super Name, Boolean> nameFilter) {
        C1346t.f(kindFilter, "kindFilter");
        C1346t.f(nameFilter, "nameFilter");
        return C1321q.k();
    }

    protected final String getDebugMessage() {
        return this.debugMessage;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set<Name> getFunctionNames() {
        return U.d();
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set<Name> getVariableNames() {
        return U.d();
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: recordLookup */
    public void mo15recordLookup(Name name, LookupLocation location) {
        C1346t.f(name, "name");
        C1346t.f(location, "location");
    }

    public String toString() {
        return "ErrorScope{" + this.debugMessage + '}';
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope, p032kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public Set<SimpleFunctionDescriptor> getContributedFunctions(Name name, LookupLocation location) {
        C1346t.f(name, "name");
        C1346t.f(location, "location");
        return U.c(new ErrorFunctionDescriptor(ErrorUtils.INSTANCE.getErrorClass()));
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set<PropertyDescriptor> getContributedVariables(Name name, LookupLocation location) {
        C1346t.f(name, "name");
        C1346t.f(location, "location");
        return ErrorUtils.INSTANCE.getErrorPropertyGroup();
    }
}
