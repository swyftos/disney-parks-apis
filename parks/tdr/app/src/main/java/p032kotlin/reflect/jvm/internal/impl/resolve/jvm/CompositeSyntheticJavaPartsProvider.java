package p032kotlin.reflect.jvm.internal.impl.resolve.jvm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import p032kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import p032kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: compiled from: SyntheticJavaPartsProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class CompositeSyntheticJavaPartsProvider implements SyntheticJavaPartsProvider {
    private final List<SyntheticJavaPartsProvider> inner;

    /* JADX WARN: Multi-variable type inference failed */
    public CompositeSyntheticJavaPartsProvider(List<? extends SyntheticJavaPartsProvider> inner) {
        C1346t.f(inner, "inner");
        this.inner = inner;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    public void generateConstructors(ClassDescriptor thisDescriptor, List<ClassConstructorDescriptor> result, LazyJavaResolverContext c) {
        C1346t.f(thisDescriptor, "thisDescriptor");
        C1346t.f(result, "result");
        C1346t.f(c, "c");
        Iterator<T> it = this.inner.iterator();
        while (it.hasNext()) {
            ((SyntheticJavaPartsProvider) it.next()).generateConstructors(thisDescriptor, result, c);
        }
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    public void generateMethods(ClassDescriptor thisDescriptor, Name name, Collection<SimpleFunctionDescriptor> result, LazyJavaResolverContext c) {
        C1346t.f(thisDescriptor, "thisDescriptor");
        C1346t.f(name, "name");
        C1346t.f(result, "result");
        C1346t.f(c, "c");
        Iterator<T> it = this.inner.iterator();
        while (it.hasNext()) {
            ((SyntheticJavaPartsProvider) it.next()).generateMethods(thisDescriptor, name, result, c);
        }
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    public void generateNestedClass(ClassDescriptor thisDescriptor, Name name, List<ClassDescriptor> result, LazyJavaResolverContext c) {
        C1346t.f(thisDescriptor, "thisDescriptor");
        C1346t.f(name, "name");
        C1346t.f(result, "result");
        C1346t.f(c, "c");
        Iterator<T> it = this.inner.iterator();
        while (it.hasNext()) {
            ((SyntheticJavaPartsProvider) it.next()).generateNestedClass(thisDescriptor, name, result, c);
        }
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    public void generateStaticFunctions(ClassDescriptor thisDescriptor, Name name, Collection<SimpleFunctionDescriptor> result, LazyJavaResolverContext c) {
        C1346t.f(thisDescriptor, "thisDescriptor");
        C1346t.f(name, "name");
        C1346t.f(result, "result");
        C1346t.f(c, "c");
        Iterator<T> it = this.inner.iterator();
        while (it.hasNext()) {
            ((SyntheticJavaPartsProvider) it.next()).generateStaticFunctions(thisDescriptor, name, result, c);
        }
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    public List<Name> getMethodNames(ClassDescriptor thisDescriptor, LazyJavaResolverContext c) {
        C1346t.f(thisDescriptor, "thisDescriptor");
        C1346t.f(c, "c");
        List<SyntheticJavaPartsProvider> list = this.inner;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C1321q.B(arrayList, ((SyntheticJavaPartsProvider) it.next()).getMethodNames(thisDescriptor, c));
        }
        return arrayList;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    public List<Name> getNestedClassNames(ClassDescriptor thisDescriptor, LazyJavaResolverContext c) {
        C1346t.f(thisDescriptor, "thisDescriptor");
        C1346t.f(c, "c");
        List<SyntheticJavaPartsProvider> list = this.inner;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C1321q.B(arrayList, ((SyntheticJavaPartsProvider) it.next()).getNestedClassNames(thisDescriptor, c));
        }
        return arrayList;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    public List<Name> getStaticFunctionNames(ClassDescriptor thisDescriptor, LazyJavaResolverContext c) {
        C1346t.f(thisDescriptor, "thisDescriptor");
        C1346t.f(c, "c");
        List<SyntheticJavaPartsProvider> list = this.inner;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C1321q.B(arrayList, ((SyntheticJavaPartsProvider) it.next()).getStaticFunctionNames(thisDescriptor, c));
        }
        return arrayList;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    public PropertyDescriptorImpl modifyField(ClassDescriptor thisDescriptor, PropertyDescriptorImpl propertyDescriptor, LazyJavaResolverContext c) {
        C1346t.f(thisDescriptor, "thisDescriptor");
        C1346t.f(propertyDescriptor, "propertyDescriptor");
        C1346t.f(c, "c");
        Iterator<T> it = this.inner.iterator();
        while (it.hasNext()) {
            propertyDescriptor = ((SyntheticJavaPartsProvider) it.next()).modifyField(thisDescriptor, propertyDescriptor, c);
        }
        return propertyDescriptor;
    }
}
