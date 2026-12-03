package p032kotlin.reflect.jvm.internal.impl.resolve.scopes;

import Ka.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import p032kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import p032kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import p032kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: compiled from: InnerClassesScopeWrapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class InnerClassesScopeWrapper extends MemberScopeImpl {
    private final MemberScope workerScope;

    public InnerClassesScopeWrapper(MemberScope workerScope) {
        C1346t.f(workerScope, "workerScope");
        this.workerScope = workerScope;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set<Name> getClassifierNames() {
        return this.workerScope.getClassifierNames();
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, p032kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: getContributedClassifier */
    public ClassifierDescriptor mo11getContributedClassifier(Name name, LookupLocation location) {
        C1346t.f(name, "name");
        C1346t.f(location, "location");
        ClassifierDescriptor classifierDescriptorMo11getContributedClassifier = this.workerScope.mo11getContributedClassifier(name, location);
        if (classifierDescriptorMo11getContributedClassifier != null) {
            ClassDescriptor classDescriptor = classifierDescriptorMo11getContributedClassifier instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo11getContributedClassifier : null;
            if (classDescriptor != null) {
                return classDescriptor;
            }
            if (classifierDescriptorMo11getContributedClassifier instanceof TypeAliasDescriptor) {
                return (TypeAliasDescriptor) classifierDescriptorMo11getContributedClassifier;
            }
        }
        return null;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, p032kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public /* bridge */ /* synthetic */ Collection getContributedDescriptors(DescriptorKindFilter descriptorKindFilter, l lVar) {
        return getContributedDescriptors(descriptorKindFilter, (l<? super Name, Boolean>) lVar);
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set<Name> getFunctionNames() {
        return this.workerScope.getFunctionNames();
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set<Name> getVariableNames() {
        return this.workerScope.getVariableNames();
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, p032kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: recordLookup */
    public void mo15recordLookup(Name name, LookupLocation location) {
        C1346t.f(name, "name");
        C1346t.f(location, "location");
        this.workerScope.mo15recordLookup(name, location);
    }

    public String toString() {
        return "Classes from " + this.workerScope;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, p032kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public List<ClassifierDescriptor> getContributedDescriptors(DescriptorKindFilter kindFilter, l<? super Name, Boolean> nameFilter) {
        C1346t.f(kindFilter, "kindFilter");
        C1346t.f(nameFilter, "nameFilter");
        DescriptorKindFilter descriptorKindFilterRestrictedToKindsOrNull = kindFilter.restrictedToKindsOrNull(DescriptorKindFilter.Companion.getCLASSIFIERS_MASK());
        if (descriptorKindFilterRestrictedToKindsOrNull == null) {
            return C1321q.k();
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
