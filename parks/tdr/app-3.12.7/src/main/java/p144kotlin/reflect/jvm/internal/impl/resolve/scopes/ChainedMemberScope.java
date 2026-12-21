package p144kotlin.reflect.jvm.internal.impl.resolve.scopes;

import Ka.l;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p144kotlin.collections.C4416j;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.U;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import p144kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import p144kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import p144kotlin.reflect.jvm.internal.impl.name.Name;
import p144kotlin.reflect.jvm.internal.impl.util.collectionUtils.ScopeUtilsKt;
import p144kotlin.reflect.jvm.internal.impl.utils.SmartList;

/* JADX INFO: compiled from: ChainedMemberScope.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class ChainedMemberScope implements MemberScope {
    public static final Companion Companion = new Companion(null);
    private final String debugName;
    private final MemberScope[] scopes;

    /* JADX INFO: compiled from: ChainedMemberScope.kt */
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final MemberScope create(String debugName, Iterable<? extends MemberScope> scopes) {
            C4448t.f(debugName, "debugName");
            C4448t.f(scopes, "scopes");
            SmartList smartList = new SmartList();
            for (MemberScope memberScope : scopes) {
                if (memberScope != MemberScope.Empty.INSTANCE) {
                    if (memberScope instanceof ChainedMemberScope) {
                        C4423q.C(smartList, ((ChainedMemberScope) memberScope).scopes);
                    } else {
                        smartList.add(memberScope);
                    }
                }
            }
            return createOrSingle$descriptors(debugName, smartList);
        }

        public final MemberScope createOrSingle$descriptors(String debugName, List<? extends MemberScope> scopes) {
            C4448t.f(debugName, "debugName");
            C4448t.f(scopes, "scopes");
            int size = scopes.size();
            if (size != 0) {
                return size != 1 ? new ChainedMemberScope(debugName, (MemberScope[]) scopes.toArray(new MemberScope[0]), null) : scopes.get(0);
            }
            return MemberScope.Empty.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ ChainedMemberScope(String str, MemberScope[] memberScopeArr, C4440k c4440k) {
        this(str, memberScopeArr);
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set<Name> getClassifierNames() {
        return MemberScopeKt.flatMapClassifierNamesOrNull(C4416j.t(this.scopes));
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: getContributedClassifier */
    public ClassifierDescriptor mo12getContributedClassifier(Name name, LookupLocation location) {
        C4448t.f(name, "name");
        C4448t.f(location, "location");
        ClassifierDescriptor classifierDescriptor = null;
        for (MemberScope memberScope : this.scopes) {
            ClassifierDescriptor classifierDescriptorMo12getContributedClassifier = memberScope.mo12getContributedClassifier(name, location);
            if (classifierDescriptorMo12getContributedClassifier != null) {
                if (!(classifierDescriptorMo12getContributedClassifier instanceof ClassifierDescriptorWithTypeParameters) || !((MemberDescriptor) classifierDescriptorMo12getContributedClassifier).isExpect()) {
                    return classifierDescriptorMo12getContributedClassifier;
                }
                if (classifierDescriptor == null) {
                    classifierDescriptor = classifierDescriptorMo12getContributedClassifier;
                }
            }
        }
        return classifierDescriptor;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter kindFilter, l<? super Name, Boolean> nameFilter) {
        C4448t.f(kindFilter, "kindFilter");
        C4448t.f(nameFilter, "nameFilter");
        MemberScope[] memberScopeArr = this.scopes;
        int length = memberScopeArr.length;
        if (length == 0) {
            return C4423q.k();
        }
        if (length == 1) {
            return memberScopeArr[0].getContributedDescriptors(kindFilter, nameFilter);
        }
        Collection<DeclarationDescriptor> collectionConcat = null;
        for (MemberScope memberScope : memberScopeArr) {
            collectionConcat = ScopeUtilsKt.concat(collectionConcat, memberScope.getContributedDescriptors(kindFilter, nameFilter));
        }
        return collectionConcat == null ? U.d() : collectionConcat;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope, p144kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public Collection<SimpleFunctionDescriptor> getContributedFunctions(Name name, LookupLocation location) {
        C4448t.f(name, "name");
        C4448t.f(location, "location");
        MemberScope[] memberScopeArr = this.scopes;
        int length = memberScopeArr.length;
        if (length == 0) {
            return C4423q.k();
        }
        if (length == 1) {
            return memberScopeArr[0].getContributedFunctions(name, location);
        }
        Collection<SimpleFunctionDescriptor> collectionConcat = null;
        for (MemberScope memberScope : memberScopeArr) {
            collectionConcat = ScopeUtilsKt.concat(collectionConcat, memberScope.getContributedFunctions(name, location));
        }
        return collectionConcat == null ? U.d() : collectionConcat;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Collection<PropertyDescriptor> getContributedVariables(Name name, LookupLocation location) {
        C4448t.f(name, "name");
        C4448t.f(location, "location");
        MemberScope[] memberScopeArr = this.scopes;
        int length = memberScopeArr.length;
        if (length == 0) {
            return C4423q.k();
        }
        if (length == 1) {
            return memberScopeArr[0].getContributedVariables(name, location);
        }
        Collection<PropertyDescriptor> collectionConcat = null;
        for (MemberScope memberScope : memberScopeArr) {
            collectionConcat = ScopeUtilsKt.concat(collectionConcat, memberScope.getContributedVariables(name, location));
        }
        return collectionConcat == null ? U.d() : collectionConcat;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set<Name> getFunctionNames() {
        MemberScope[] memberScopeArr = this.scopes;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MemberScope memberScope : memberScopeArr) {
            C4423q.B(linkedHashSet, memberScope.getFunctionNames());
        }
        return linkedHashSet;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set<Name> getVariableNames() {
        MemberScope[] memberScopeArr = this.scopes;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MemberScope memberScope : memberScopeArr) {
            C4423q.B(linkedHashSet, memberScope.getVariableNames());
        }
        return linkedHashSet;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: recordLookup */
    public void mo16recordLookup(Name name, LookupLocation location) {
        C4448t.f(name, "name");
        C4448t.f(location, "location");
        for (MemberScope memberScope : this.scopes) {
            memberScope.mo16recordLookup(name, location);
        }
    }

    public String toString() {
        return this.debugName;
    }

    private ChainedMemberScope(String str, MemberScope[] memberScopeArr) {
        this.debugName = str;
        this.scopes = memberScopeArr;
    }
}
