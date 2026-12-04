package p032kotlin.reflect.jvm.internal.impl.resolve.scopes;

import Ka.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import p032kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import p032kotlin.reflect.jvm.internal.impl.name.Name;
import p032kotlin.reflect.jvm.internal.impl.resolve.OverridingUtilsKt;
import p032kotlin.reflect.jvm.internal.impl.types.KotlinType;
import p032kotlin.reflect.jvm.internal.impl.util.collectionUtils.ScopeUtilsKt;
import p032kotlin.reflect.jvm.internal.impl.utils.SmartList;
import p079za.q;

/* JADX INFO: compiled from: TypeIntersectionScope.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class TypeIntersectionScope extends AbstractScopeAdapter {
    public static final Companion Companion = new Companion(null);
    private final String debugName;
    private final MemberScope workerScope;

    /* JADX INFO: compiled from: TypeIntersectionScope.kt */
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final MemberScope create(String message, Collection<? extends KotlinType> types) {
            C1346t.f(message, "message");
            C1346t.f(types, "types");
            ArrayList arrayList = new ArrayList(C1321q.v(types, 10));
            Iterator<T> it = types.iterator();
            while (it.hasNext()) {
                arrayList.add(((KotlinType) it.next()).getMemberScope());
            }
            SmartList<MemberScope> smartListListOfNonEmptyScopes = ScopeUtilsKt.listOfNonEmptyScopes(arrayList);
            MemberScope memberScopeCreateOrSingle$descriptors = ChainedMemberScope.Companion.createOrSingle$descriptors(message, smartListListOfNonEmptyScopes);
            return smartListListOfNonEmptyScopes.size() <= 1 ? memberScopeCreateOrSingle$descriptors : new TypeIntersectionScope(message, memberScopeCreateOrSingle$descriptors, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ TypeIntersectionScope(String str, MemberScope memberScope, C1338k c1338k) {
        this(str, memberScope);
    }

    public static final MemberScope create(String str, Collection<? extends KotlinType> collection) {
        return Companion.create(str, collection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CallableDescriptor getContributedDescriptors$lambda$3(CallableDescriptor selectMostSpecificInEachOverridableGroup) {
        C1346t.f(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
        return selectMostSpecificInEachOverridableGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CallableDescriptor getContributedFunctions$lambda$0(SimpleFunctionDescriptor selectMostSpecificInEachOverridableGroup) {
        C1346t.f(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
        return selectMostSpecificInEachOverridableGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CallableDescriptor getContributedVariables$lambda$1(PropertyDescriptor selectMostSpecificInEachOverridableGroup) {
        C1346t.f(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
        return selectMostSpecificInEachOverridableGroup;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractScopeAdapter, p032kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter kindFilter, l<? super Name, Boolean> nameFilter) {
        C1346t.f(kindFilter, "kindFilter");
        C1346t.f(nameFilter, "nameFilter");
        Collection<DeclarationDescriptor> contributedDescriptors = super.getContributedDescriptors(kindFilter, nameFilter);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : contributedDescriptors) {
            if (((DeclarationDescriptor) obj) instanceof CallableDescriptor) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        q qVar = new q(arrayList, arrayList2);
        List list = (List) qVar.a();
        List list2 = (List) qVar.b();
        C1346t.d(list, "null cannot be cast to non-null type kotlin.collections.Collection<org.jetbrains.kotlin.descriptors.CallableDescriptor>");
        return C1321q.J0(OverridingUtilsKt.selectMostSpecificInEachOverridableGroup(list, new l() { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope$$Lambda$2
            @Override // Ka.l
            public Object invoke(Object obj2) {
                return TypeIntersectionScope.getContributedDescriptors$lambda$3((CallableDescriptor) obj2);
            }
        }), list2);
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractScopeAdapter, p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope, p032kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public Collection<SimpleFunctionDescriptor> getContributedFunctions(Name name, LookupLocation location) {
        C1346t.f(name, "name");
        C1346t.f(location, "location");
        return OverridingUtilsKt.selectMostSpecificInEachOverridableGroup(super.getContributedFunctions(name, location), new l() { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope$$Lambda$0
            @Override // Ka.l
            public Object invoke(Object obj) {
                return TypeIntersectionScope.getContributedFunctions$lambda$0((SimpleFunctionDescriptor) obj);
            }
        });
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractScopeAdapter, p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Collection<PropertyDescriptor> getContributedVariables(Name name, LookupLocation location) {
        C1346t.f(name, "name");
        C1346t.f(location, "location");
        return OverridingUtilsKt.selectMostSpecificInEachOverridableGroup(super.getContributedVariables(name, location), new l() { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope$$Lambda$1
            @Override // Ka.l
            public Object invoke(Object obj) {
                return TypeIntersectionScope.getContributedVariables$lambda$1((PropertyDescriptor) obj);
            }
        });
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractScopeAdapter
    protected MemberScope getWorkerScope() {
        return this.workerScope;
    }

    private TypeIntersectionScope(String str, MemberScope memberScope) {
        this.debugName = str;
        this.workerScope = memberScope;
    }
}
