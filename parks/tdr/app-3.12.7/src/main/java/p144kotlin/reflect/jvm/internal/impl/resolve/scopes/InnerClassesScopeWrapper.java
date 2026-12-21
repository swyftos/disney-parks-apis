package p144kotlin.reflect.jvm.internal.impl.resolve.scopes;

import Ka.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import p144kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import p144kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import p144kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: compiled from: InnerClassesScopeWrapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class InnerClassesScopeWrapper extends MemberScopeImpl {
    private final MemberScope workerScope;

    public InnerClassesScopeWrapper(MemberScope workerScope) {
        C4448t.f(workerScope, "workerScope");
        this.workerScope = workerScope;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set<Name> getClassifierNames() {
        return this.workerScope.getClassifierNames();
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, p144kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: getContributedClassifier */
    public ClassifierDescriptor mo12getContributedClassifier(Name name, LookupLocation location) {
        C4448t.f(name, "name");
        C4448t.f(location, "location");
        ClassifierDescriptor classifierDescriptorMo12getContributedClassifier = this.workerScope.mo12getContributedClassifier(name, location);
        if (classifierDescriptorMo12getContributedClassifier != null) {
            ClassDescriptor classDescriptor = classifierDescriptorMo12getContributedClassifier instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo12getContributedClassifier : null;
            if (classDescriptor != null) {
                return classDescriptor;
            }
            if (classifierDescriptorMo12getContributedClassifier instanceof TypeAliasDescriptor) {
                return (TypeAliasDescriptor) classifierDescriptorMo12getContributedClassifier;
            }
        }
        return null;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, p144kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public /* bridge */ /* synthetic */ Collection getContributedDescriptors(DescriptorKindFilter descriptorKindFilter, l lVar) {
        return getContributedDescriptors(descriptorKindFilter, (l<? super Name, Boolean>) lVar);
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set<Name> getFunctionNames() {
        return this.workerScope.getFunctionNames();
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set<Name> getVariableNames() {
        return this.workerScope.getVariableNames();
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, p144kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: recordLookup */
    public void mo16recordLookup(Name name, LookupLocation location) {
        C4448t.f(name, "name");
        C4448t.f(location, "location");
        this.workerScope.mo16recordLookup(name, location);
    }

    public String toString() {
        return "Classes from " + this.workerScope;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, p144kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public List<ClassifierDescriptor> getContributedDescriptors(DescriptorKindFilter kindFilter, l<? super Name, Boolean> nameFilter) {
        C4448t.f(kindFilter, "kindFilter");
        C4448t.f(nameFilter, "nameFilter");
        DescriptorKindFilter descriptorKindFilterRestrictedToKindsOrNull = kindFilter.restrictedToKindsOrNull(DescriptorKindFilter.Companion.getCLASSIFIERS_MASK());
        if (descriptorKindFilterRestrictedToKindsOrNull == null) {
            return C4423q.k();
        }
        Collection<DeclarationDescriptor> contributedDescriptors = this.workerScope.getContributedDescriptors(descriptorKindFilterRestrictedToKindsOrNull, nameFilter);
        ArrayList arrayList = new ArrayList();
        for (Object obj : contributedDescriptors) {
            if (obj instanceof ClassifierDescriptorWithTypeParameters) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
