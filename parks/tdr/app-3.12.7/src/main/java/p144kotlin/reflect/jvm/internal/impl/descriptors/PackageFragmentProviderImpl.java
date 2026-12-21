package p144kotlin.reflect.jvm.internal.impl.descriptors;

import Ka.l;
import Ta.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.reflect.jvm.internal.impl.name.FqName;
import p144kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: compiled from: PackageFragmentProviderImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class PackageFragmentProviderImpl implements PackageFragmentProviderOptimized {
    private final Collection<PackageFragmentDescriptor> packageFragments;

    /* JADX WARN: Multi-variable type inference failed */
    public PackageFragmentProviderImpl(Collection<? extends PackageFragmentDescriptor> packageFragments) {
        C4448t.f(packageFragments, "packageFragments");
        this.packageFragments = packageFragments;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FqName getSubPackagesOf$lambda$3(PackageFragmentDescriptor it) {
        C4448t.f(it, "it");
        return it.getFqName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getSubPackagesOf$lambda$4(FqName fqName, FqName it) {
        C4448t.f(it, "it");
        return !it.isRoot() && C4448t.a(it.parent(), fqName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized
    public void collectPackageFragments(FqName fqName, Collection<PackageFragmentDescriptor> packageFragments) {
        C4448t.f(fqName, "fqName");
        C4448t.f(packageFragments, "packageFragments");
        for (Object obj : this.packageFragments) {
            if (C4448t.a(((PackageFragmentDescriptor) obj).getFqName(), fqName)) {
                packageFragments.add(obj);
            }
        }
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider
    public List<PackageFragmentDescriptor> getPackageFragments(FqName fqName) {
        C4448t.f(fqName, "fqName");
        Collection<PackageFragmentDescriptor> collection = this.packageFragments;
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (C4448t.a(((PackageFragmentDescriptor) obj).getFqName(), fqName)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider
    public Collection<FqName> getSubPackagesOf(final FqName fqName, l<? super Name, Boolean> nameFilter) {
        C4448t.f(fqName, "fqName");
        C4448t.f(nameFilter, "nameFilter");
        return m.Q(m.y(m.I(C4423q.Y(this.packageFragments), new l() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderImpl$$Lambda$0
            @Override // Ka.l
            public Object invoke(Object obj) {
                return PackageFragmentProviderImpl.getSubPackagesOf$lambda$3((PackageFragmentDescriptor) obj);
            }
        }), new l(fqName) { // from class: kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderImpl$$Lambda$1
            private final FqName arg$0;

            {
                this.arg$0 = fqName;
            }

            @Override // Ka.l
            public Object invoke(Object obj) {
                return Boolean.valueOf(PackageFragmentProviderImpl.getSubPackagesOf$lambda$4(this.arg$0, (FqName) obj));
            }
        }));
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized
    public boolean isEmpty(FqName fqName) {
        C4448t.f(fqName, "fqName");
        Collection<PackageFragmentDescriptor> collection = this.packageFragments;
        if (collection != null && collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (C4448t.a(((PackageFragmentDescriptor) it.next()).getFqName(), fqName)) {
                return false;
            }
        }
        return true;
    }
}
