package p032kotlin.reflect.jvm.internal.impl.resolve.scopes;

import Ka.a;
import Ka.l;
import Qa.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.H;
import p032kotlin.jvm.internal.O;
import p032kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import p032kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import p032kotlin.reflect.jvm.internal.impl.name.Name;
import p032kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy;
import p032kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import p032kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import p032kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import p032kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import p032kotlin.reflect.jvm.internal.impl.types.KotlinType;
import p032kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import p032kotlin.reflect.jvm.internal.impl.utils.SmartList;

/* JADX INFO: compiled from: GivenFunctionsMemberScope.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public abstract class GivenFunctionsMemberScope extends MemberScopeImpl {
    static final /* synthetic */ m<Object>[] $$delegatedProperties = {O.g(new H(GivenFunctionsMemberScope.class, "allDescriptors", "getAllDescriptors()Ljava/util/List;", 0))};
    private final NotNullLazyValue allDescriptors$delegate;
    private final ClassDescriptor containingClass;

    public GivenFunctionsMemberScope(StorageManager storageManager, ClassDescriptor containingClass) {
        C1346t.f(storageManager, "storageManager");
        C1346t.f(containingClass, "containingClass");
        this.containingClass = containingClass;
        this.allDescriptors$delegate = storageManager.createLazyValue(new a(this) { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope$$Lambda$0
            private final GivenFunctionsMemberScope arg$0;

            {
                this.arg$0 = this;
            }

            @Override // Ka.a
            public Object invoke() {
                return GivenFunctionsMemberScope.allDescriptors_delegate$lambda$0(this.arg$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List allDescriptors_delegate$lambda$0(GivenFunctionsMemberScope givenFunctionsMemberScope) {
        List<FunctionDescriptor> listComputeDeclaredFunctions = givenFunctionsMemberScope.computeDeclaredFunctions();
        return C1321q.J0(listComputeDeclaredFunctions, givenFunctionsMemberScope.createFakeOverrides(listComputeDeclaredFunctions));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<DeclarationDescriptor> createFakeOverrides(List<? extends FunctionDescriptor> list) {
        Collection<? extends CallableMemberDescriptor> collectionK;
        final ArrayList arrayList = new ArrayList(3);
        Collection<KotlinType> collectionMo10getSupertypes = this.containingClass.getTypeConstructor().mo10getSupertypes();
        C1346t.e(collectionMo10getSupertypes, "getSupertypes(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = collectionMo10getSupertypes.iterator();
        while (it.hasNext()) {
            C1321q.B(arrayList2, ResolutionScope.DefaultImpls.getContributedDescriptors$default(((KotlinType) it.next()).getMemberScope(), null, null, 3, null));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (obj instanceof CallableMemberDescriptor) {
                arrayList3.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList3) {
            Name name = ((CallableMemberDescriptor) obj2).getName();
            Object arrayList4 = linkedHashMap.get(name);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                linkedHashMap.put(name, arrayList4);
            }
            ((List) arrayList4).add(obj2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            C1346t.e(key, "component1(...)");
            Name name2 = (Name) key;
            List list2 = (List) entry.getValue();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj3 : list2) {
                Boolean boolValueOf = Boolean.valueOf(((CallableMemberDescriptor) obj3) instanceof FunctionDescriptor);
                Object arrayList5 = linkedHashMap2.get(boolValueOf);
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                    linkedHashMap2.put(boolValueOf, arrayList5);
                }
                ((List) arrayList5).add(obj3);
            }
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                boolean zBooleanValue = ((Boolean) entry2.getKey()).booleanValue();
                List list3 = (List) entry2.getValue();
                OverridingUtil overridingUtil = OverridingUtil.DEFAULT;
                if (zBooleanValue) {
                    collectionK = new ArrayList<>();
                    for (Object obj4 : list) {
                        if (C1346t.a(((FunctionDescriptor) obj4).getName(), name2)) {
                            collectionK.add(obj4);
                        }
                    }
                } else {
                    collectionK = C1321q.k();
                }
                overridingUtil.generateOverridesInFunctionGroup(name2, list3, collectionK, this.containingClass, new NonReportingOverrideStrategy() { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope.createFakeOverrides.4
                    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.OverridingStrategy
                    public void addFakeOverride(CallableMemberDescriptor fakeOverride) {
                        C1346t.f(fakeOverride, "fakeOverride");
                        OverridingUtil.resolveUnknownVisibilityForMember(fakeOverride, null);
                        arrayList.add(fakeOverride);
                    }

                    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy
                    protected void conflict(CallableMemberDescriptor fromSuper, CallableMemberDescriptor fromCurrent) {
                        C1346t.f(fromSuper, "fromSuper");
                        C1346t.f(fromCurrent, "fromCurrent");
                        throw new IllegalStateException(("Conflict in scope of " + this.getContainingClass() + ": " + fromSuper + " vs " + fromCurrent).toString());
                    }
                });
            }
        }
        return CollectionsKt.compact(arrayList);
    }

    private final List<DeclarationDescriptor> getAllDescriptors() {
        return (List) StorageKt.getValue(this.allDescriptors$delegate, this, (m<?>) $$delegatedProperties[0]);
    }

    protected abstract List<FunctionDescriptor> computeDeclaredFunctions();

    protected final ClassDescriptor getContainingClass() {
        return this.containingClass;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, p032kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter kindFilter, l<? super Name, Boolean> nameFilter) {
        C1346t.f(kindFilter, "kindFilter");
        C1346t.f(nameFilter, "nameFilter");
        return !kindFilter.acceptsKinds(DescriptorKindFilter.CALLABLES.getKindMask()) ? C1321q.k() : getAllDescriptors();
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope, p032kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public Collection<SimpleFunctionDescriptor> getContributedFunctions(Name name, LookupLocation location) {
        C1346t.f(name, "name");
        C1346t.f(location, "location");
        List<DeclarationDescriptor> allDescriptors = getAllDescriptors();
        if (allDescriptors.isEmpty()) {
            return C1321q.k();
        }
        SmartList smartList = new SmartList();
        for (Object obj : allDescriptors) {
            if ((obj instanceof SimpleFunctionDescriptor) && C1346t.a(((SimpleFunctionDescriptor) obj).getName(), name)) {
                smartList.add(obj);
            }
        }
        return smartList;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, p032kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Collection<PropertyDescriptor> getContributedVariables(Name name, LookupLocation location) {
        C1346t.f(name, "name");
        C1346t.f(location, "location");
        List<DeclarationDescriptor> allDescriptors = getAllDescriptors();
        if (allDescriptors.isEmpty()) {
            return C1321q.k();
        }
        SmartList smartList = new SmartList();
        for (Object obj : allDescriptors) {
            if ((obj instanceof PropertyDescriptor) && C1346t.a(((PropertyDescriptor) obj).getName(), name)) {
                smartList.add(obj);
            }
        }
        return smartList;
    }
}
