package p032kotlin.reflect.jvm.internal.impl.descriptors;

import Ka.l;
import Ta.m;
import java.util.List;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.H;
import p032kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p032kotlin.reflect.jvm.internal.impl.name.ClassId;
import p032kotlin.reflect.jvm.internal.impl.name.Name;
import p032kotlin.reflect.jvm.internal.impl.resolve.ResolutionAnchorProviderKt;

/* JADX INFO: compiled from: findClassInModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class FindClassInModuleKt {
    public static final ClassDescriptor findClassAcrossModuleDependencies(ModuleDescriptor moduleDescriptor, ClassId classId) {
        C1346t.f(moduleDescriptor, "<this>");
        C1346t.f(classId, "classId");
        ClassifierDescriptor classifierDescriptorFindClassifierAcrossModuleDependencies = findClassifierAcrossModuleDependencies(moduleDescriptor, classId);
        if (classifierDescriptorFindClassifierAcrossModuleDependencies instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorFindClassifierAcrossModuleDependencies;
        }
        return null;
    }

    public static final ClassifierDescriptor findClassifierAcrossModuleDependencies(ModuleDescriptor moduleDescriptor, ClassId classId) {
        C1346t.f(moduleDescriptor, "<this>");
        C1346t.f(classId, "classId");
        ModuleDescriptor resolutionAnchorIfAny = ResolutionAnchorProviderKt.getResolutionAnchorIfAny(moduleDescriptor);
        if (resolutionAnchorIfAny == null) {
            PackageViewDescriptor packageViewDescriptor = moduleDescriptor.getPackage(classId.getPackageFqName());
            List<Name> listPathSegments = classId.getRelativeClassName().pathSegments();
            ClassifierDescriptor classifierDescriptorMo11getContributedClassifier = packageViewDescriptor.getMemberScope().mo11getContributedClassifier((Name) C1321q.l0(listPathSegments), NoLookupLocation.FROM_DESERIALIZATION);
            if (classifierDescriptorMo11getContributedClassifier == null) {
                return null;
            }
            for (Name name : listPathSegments.subList(1, listPathSegments.size())) {
                if (!(classifierDescriptorMo11getContributedClassifier instanceof ClassDescriptor)) {
                    return null;
                }
                ClassifierDescriptor classifierDescriptorMo11getContributedClassifier2 = ((ClassDescriptor) classifierDescriptorMo11getContributedClassifier).getUnsubstitutedInnerClassesScope().mo11getContributedClassifier(name, NoLookupLocation.FROM_DESERIALIZATION);
                classifierDescriptorMo11getContributedClassifier = classifierDescriptorMo11getContributedClassifier2 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo11getContributedClassifier2 : null;
                if (classifierDescriptorMo11getContributedClassifier == null) {
                    return null;
                }
            }
            return classifierDescriptorMo11getContributedClassifier;
        }
        PackageViewDescriptor packageViewDescriptor2 = resolutionAnchorIfAny.getPackage(classId.getPackageFqName());
        List<Name> listPathSegments2 = classId.getRelativeClassName().pathSegments();
        ClassifierDescriptor classifierDescriptorMo11getContributedClassifier3 = packageViewDescriptor2.getMemberScope().mo11getContributedClassifier((Name) C1321q.l0(listPathSegments2), NoLookupLocation.FROM_DESERIALIZATION);
        if (classifierDescriptorMo11getContributedClassifier3 == null) {
            classifierDescriptorMo11getContributedClassifier3 = null;
            break;
        }
        for (Name name2 : listPathSegments2.subList(1, listPathSegments2.size())) {
            if (classifierDescriptorMo11getContributedClassifier3 instanceof ClassDescriptor) {
                ClassifierDescriptor classifierDescriptorMo11getContributedClassifier4 = ((ClassDescriptor) classifierDescriptorMo11getContributedClassifier3).getUnsubstitutedInnerClassesScope().mo11getContributedClassifier(name2, NoLookupLocation.FROM_DESERIALIZATION);
                classifierDescriptorMo11getContributedClassifier3 = classifierDescriptorMo11getContributedClassifier4 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo11getContributedClassifier4 : null;
                if (classifierDescriptorMo11getContributedClassifier3 != null) {
                }
            }
            classifierDescriptorMo11getContributedClassifier3 = null;
        }
        if (classifierDescriptorMo11getContributedClassifier3 != null) {
            return classifierDescriptorMo11getContributedClassifier3;
        }
        PackageViewDescriptor packageViewDescriptor3 = moduleDescriptor.getPackage(classId.getPackageFqName());
        List<Name> listPathSegments3 = classId.getRelativeClassName().pathSegments();
        ClassifierDescriptor classifierDescriptorMo11getContributedClassifier5 = packageViewDescriptor3.getMemberScope().mo11getContributedClassifier((Name) C1321q.l0(listPathSegments3), NoLookupLocation.FROM_DESERIALIZATION);
        if (classifierDescriptorMo11getContributedClassifier5 == null) {
            return null;
        }
        for (Name name3 : listPathSegments3.subList(1, listPathSegments3.size())) {
            if (!(classifierDescriptorMo11getContributedClassifier5 instanceof ClassDescriptor)) {
                return null;
            }
            ClassifierDescriptor classifierDescriptorMo11getContributedClassifier6 = ((ClassDescriptor) classifierDescriptorMo11getContributedClassifier5).getUnsubstitutedInnerClassesScope().mo11getContributedClassifier(name3, NoLookupLocation.FROM_DESERIALIZATION);
            classifierDescriptorMo11getContributedClassifier5 = classifierDescriptorMo11getContributedClassifier6 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo11getContributedClassifier6 : null;
            if (classifierDescriptorMo11getContributedClassifier5 == null) {
                return null;
            }
        }
        return classifierDescriptorMo11getContributedClassifier5;
    }

    public static final ClassDescriptor findNonGenericClassAcrossDependencies(ModuleDescriptor moduleDescriptor, ClassId classId, NotFoundClasses notFoundClasses) {
        C1346t.f(moduleDescriptor, "<this>");
        C1346t.f(classId, "classId");
        C1346t.f(notFoundClasses, "notFoundClasses");
        ClassDescriptor classDescriptorFindClassAcrossModuleDependencies = findClassAcrossModuleDependencies(moduleDescriptor, classId);
        return classDescriptorFindClassAcrossModuleDependencies != null ? classDescriptorFindClassAcrossModuleDependencies : notFoundClasses.getClass(classId, m.Q(m.I(m.p(classId, new H() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt$findNonGenericClassAcrossDependencies$typeParametersCount$1
            @Override // p032kotlin.jvm.internal.H, Qa.o
            public Object get(Object obj) {
                return ((ClassId) obj).getOuterClassId();
            }
        }), new l() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt$$Lambda$0
            @Override // Ka.l
            public Object invoke(Object obj) {
                return Integer.valueOf(FindClassInModuleKt.findNonGenericClassAcrossDependencies$lambda$1((ClassId) obj));
            }
        })));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int findNonGenericClassAcrossDependencies$lambda$1(ClassId it) {
        C1346t.f(it, "it");
        return 0;
    }

    public static final TypeAliasDescriptor findTypeAliasAcrossModuleDependencies(ModuleDescriptor moduleDescriptor, ClassId classId) {
        C1346t.f(moduleDescriptor, "<this>");
        C1346t.f(classId, "classId");
        ClassifierDescriptor classifierDescriptorFindClassifierAcrossModuleDependencies = findClassifierAcrossModuleDependencies(moduleDescriptor, classId);
        if (classifierDescriptorFindClassifierAcrossModuleDependencies instanceof TypeAliasDescriptor) {
            return (TypeAliasDescriptor) classifierDescriptorFindClassifierAcrossModuleDependencies;
        }
        return null;
    }
}
