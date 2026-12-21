package p144kotlin.reflect.jvm.internal.impl.descriptors;

import Ka.l;
import Ta.m;
import java.util.List;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.H;
import p144kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p144kotlin.reflect.jvm.internal.impl.name.ClassId;
import p144kotlin.reflect.jvm.internal.impl.name.Name;
import p144kotlin.reflect.jvm.internal.impl.resolve.ResolutionAnchorProviderKt;

/* JADX INFO: compiled from: findClassInModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class FindClassInModuleKt {
    public static final ClassDescriptor findClassAcrossModuleDependencies(ModuleDescriptor moduleDescriptor, ClassId classId) {
        C4448t.f(moduleDescriptor, "<this>");
        C4448t.f(classId, "classId");
        ClassifierDescriptor classifierDescriptorFindClassifierAcrossModuleDependencies = findClassifierAcrossModuleDependencies(moduleDescriptor, classId);
        if (classifierDescriptorFindClassifierAcrossModuleDependencies instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorFindClassifierAcrossModuleDependencies;
        }
        return null;
    }

    public static final ClassifierDescriptor findClassifierAcrossModuleDependencies(ModuleDescriptor moduleDescriptor, ClassId classId) {
        C4448t.f(moduleDescriptor, "<this>");
        C4448t.f(classId, "classId");
        ModuleDescriptor resolutionAnchorIfAny = ResolutionAnchorProviderKt.getResolutionAnchorIfAny(moduleDescriptor);
        if (resolutionAnchorIfAny == null) {
            PackageViewDescriptor packageViewDescriptor = moduleDescriptor.getPackage(classId.getPackageFqName());
            List<Name> listPathSegments = classId.getRelativeClassName().pathSegments();
            ClassifierDescriptor classifierDescriptorMo12getContributedClassifier = packageViewDescriptor.getMemberScope().mo12getContributedClassifier((Name) C4423q.l0(listPathSegments), NoLookupLocation.FROM_DESERIALIZATION);
            if (classifierDescriptorMo12getContributedClassifier == null) {
                return null;
            }
            for (Name name : listPathSegments.subList(1, listPathSegments.size())) {
                if (!(classifierDescriptorMo12getContributedClassifier instanceof ClassDescriptor)) {
                    return null;
                }
                ClassifierDescriptor classifierDescriptorMo12getContributedClassifier2 = ((ClassDescriptor) classifierDescriptorMo12getContributedClassifier).getUnsubstitutedInnerClassesScope().mo12getContributedClassifier(name, NoLookupLocation.FROM_DESERIALIZATION);
                classifierDescriptorMo12getContributedClassifier = classifierDescriptorMo12getContributedClassifier2 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo12getContributedClassifier2 : null;
                if (classifierDescriptorMo12getContributedClassifier == null) {
                    return null;
                }
            }
            return classifierDescriptorMo12getContributedClassifier;
        }
        PackageViewDescriptor packageViewDescriptor2 = resolutionAnchorIfAny.getPackage(classId.getPackageFqName());
        List<Name> listPathSegments2 = classId.getRelativeClassName().pathSegments();
        ClassifierDescriptor classifierDescriptorMo12getContributedClassifier3 = packageViewDescriptor2.getMemberScope().mo12getContributedClassifier((Name) C4423q.l0(listPathSegments2), NoLookupLocation.FROM_DESERIALIZATION);
        if (classifierDescriptorMo12getContributedClassifier3 == null) {
            classifierDescriptorMo12getContributedClassifier3 = null;
            break;
        }
        for (Name name2 : listPathSegments2.subList(1, listPathSegments2.size())) {
            if (classifierDescriptorMo12getContributedClassifier3 instanceof ClassDescriptor) {
                ClassifierDescriptor classifierDescriptorMo12getContributedClassifier4 = ((ClassDescriptor) classifierDescriptorMo12getContributedClassifier3).getUnsubstitutedInnerClassesScope().mo12getContributedClassifier(name2, NoLookupLocation.FROM_DESERIALIZATION);
                classifierDescriptorMo12getContributedClassifier3 = classifierDescriptorMo12getContributedClassifier4 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo12getContributedClassifier4 : null;
                if (classifierDescriptorMo12getContributedClassifier3 != null) {
                }
            }
            classifierDescriptorMo12getContributedClassifier3 = null;
        }
        if (classifierDescriptorMo12getContributedClassifier3 != null) {
            return classifierDescriptorMo12getContributedClassifier3;
        }
        PackageViewDescriptor packageViewDescriptor3 = moduleDescriptor.getPackage(classId.getPackageFqName());
        List<Name> listPathSegments3 = classId.getRelativeClassName().pathSegments();
        ClassifierDescriptor classifierDescriptorMo12getContributedClassifier5 = packageViewDescriptor3.getMemberScope().mo12getContributedClassifier((Name) C4423q.l0(listPathSegments3), NoLookupLocation.FROM_DESERIALIZATION);
        if (classifierDescriptorMo12getContributedClassifier5 == null) {
            return null;
        }
        for (Name name3 : listPathSegments3.subList(1, listPathSegments3.size())) {
            if (!(classifierDescriptorMo12getContributedClassifier5 instanceof ClassDescriptor)) {
                return null;
            }
            ClassifierDescriptor classifierDescriptorMo12getContributedClassifier6 = ((ClassDescriptor) classifierDescriptorMo12getContributedClassifier5).getUnsubstitutedInnerClassesScope().mo12getContributedClassifier(name3, NoLookupLocation.FROM_DESERIALIZATION);
            classifierDescriptorMo12getContributedClassifier5 = classifierDescriptorMo12getContributedClassifier6 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo12getContributedClassifier6 : null;
            if (classifierDescriptorMo12getContributedClassifier5 == null) {
                return null;
            }
        }
        return classifierDescriptorMo12getContributedClassifier5;
    }

    public static final ClassDescriptor findNonGenericClassAcrossDependencies(ModuleDescriptor moduleDescriptor, ClassId classId, NotFoundClasses notFoundClasses) {
        C4448t.f(moduleDescriptor, "<this>");
        C4448t.f(classId, "classId");
        C4448t.f(notFoundClasses, "notFoundClasses");
        ClassDescriptor classDescriptorFindClassAcrossModuleDependencies = findClassAcrossModuleDependencies(moduleDescriptor, classId);
        return classDescriptorFindClassAcrossModuleDependencies != null ? classDescriptorFindClassAcrossModuleDependencies : notFoundClasses.getClass(classId, m.Q(m.I(m.p(classId, new H() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt$findNonGenericClassAcrossDependencies$typeParametersCount$1
            @Override // p144kotlin.jvm.internal.H, Qa.o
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
        C4448t.f(it, "it");
        return 0;
    }

    public static final TypeAliasDescriptor findTypeAliasAcrossModuleDependencies(ModuleDescriptor moduleDescriptor, ClassId classId) {
        C4448t.f(moduleDescriptor, "<this>");
        C4448t.f(classId, "classId");
        ClassifierDescriptor classifierDescriptorFindClassifierAcrossModuleDependencies = findClassifierAcrossModuleDependencies(moduleDescriptor, classId);
        if (classifierDescriptorFindClassifierAcrossModuleDependencies instanceof TypeAliasDescriptor) {
            return (TypeAliasDescriptor) classifierDescriptorFindClassifierAcrossModuleDependencies;
        }
        return null;
    }
}
