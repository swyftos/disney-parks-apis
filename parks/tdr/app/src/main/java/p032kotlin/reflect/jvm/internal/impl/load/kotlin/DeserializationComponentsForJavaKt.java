package p032kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.List;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes;
import p032kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import p032kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import p032kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import p032kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver;
import p032kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import p032kotlin.reflect.jvm.internal.impl.load.java.JavaClassesTracker;
import p032kotlin.reflect.jvm.internal.impl.load.java.JavaModuleAnnotationsProvider;
import p032kotlin.reflect.jvm.internal.impl.load.java.JavaTypeEnhancementState;
import p032kotlin.reflect.jvm.internal.impl.load.java.components.JavaPropertyInitializerEvaluator;
import p032kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import p032kotlin.reflect.jvm.internal.impl.load.java.components.SignaturePropagator;
import p032kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverComponents;
import p032kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverSettings;
import p032kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaPackageFragmentProvider;
import p032kotlin.reflect.jvm.internal.impl.load.java.lazy.ModuleClassResolver;
import p032kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElementFactory;
import p032kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import p032kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeEnhancement;
import p032kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement;
import p032kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import p032kotlin.reflect.jvm.internal.impl.name.ClassId;
import p032kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolverImpl;
import p032kotlin.reflect.jvm.internal.impl.serialization.deserialization.ContractDeserializer;
import p032kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration;
import p032kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import p032kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import p032kotlin.reflect.jvm.internal.impl.types.DefaultTypeAttributeTranslator;
import p032kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker;
import p032kotlin.reflect.jvm.internal.impl.types.extensions.TypeAttributeTranslators;

/* JADX INFO: compiled from: DeserializationComponentsForJava.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class DeserializationComponentsForJavaKt {
    public static final DeserializationComponentsForJava makeDeserializationComponentsForJava(ModuleDescriptor module, StorageManager storageManager, NotFoundClasses notFoundClasses, LazyJavaPackageFragmentProvider lazyJavaPackageFragmentProvider, KotlinClassFinder reflectKotlinClassFinder, DeserializedDescriptorResolver deserializedDescriptorResolver, ErrorReporter errorReporter, JvmMetadataVersion jvmMetadataVersion) {
        C1346t.f(module, "module");
        C1346t.f(storageManager, "storageManager");
        C1346t.f(notFoundClasses, "notFoundClasses");
        C1346t.f(lazyJavaPackageFragmentProvider, "lazyJavaPackageFragmentProvider");
        C1346t.f(reflectKotlinClassFinder, "reflectKotlinClassFinder");
        C1346t.f(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        C1346t.f(errorReporter, "errorReporter");
        C1346t.f(jvmMetadataVersion, "jvmMetadataVersion");
        return new DeserializationComponentsForJava(storageManager, module, DeserializationConfiguration.Default.INSTANCE, new JavaClassDataFinder(reflectKotlinClassFinder, deserializedDescriptorResolver), BinaryClassAnnotationAndConstantLoaderImplKt.createBinaryClassAnnotationAndConstantLoader(module, notFoundClasses, storageManager, reflectKotlinClassFinder, jvmMetadataVersion), lazyJavaPackageFragmentProvider, notFoundClasses, errorReporter, LookupTracker.DO_NOTHING.INSTANCE, ContractDeserializer.Companion.getDEFAULT(), NewKotlinTypeChecker.Companion.getDefault(), new TypeAttributeTranslators(C1321q.e(DefaultTypeAttributeTranslator.INSTANCE)));
    }

    public static final LazyJavaPackageFragmentProvider makeLazyJavaPackageFragmentProvider(JavaClassFinder javaClassFinder, ModuleDescriptor module, StorageManager storageManager, NotFoundClasses notFoundClasses, KotlinClassFinder reflectKotlinClassFinder, DeserializedDescriptorResolver deserializedDescriptorResolver, ErrorReporter errorReporter, JavaSourceElementFactory javaSourceElementFactory, ModuleClassResolver singleModuleClassResolver, PackagePartProvider packagePartProvider) {
        C1346t.f(javaClassFinder, "javaClassFinder");
        C1346t.f(module, "module");
        C1346t.f(storageManager, "storageManager");
        C1346t.f(notFoundClasses, "notFoundClasses");
        C1346t.f(reflectKotlinClassFinder, "reflectKotlinClassFinder");
        C1346t.f(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        C1346t.f(errorReporter, "errorReporter");
        C1346t.f(javaSourceElementFactory, "javaSourceElementFactory");
        C1346t.f(singleModuleClassResolver, "singleModuleClassResolver");
        C1346t.f(packagePartProvider, "packagePartProvider");
        SignaturePropagator DO_NOTHING = SignaturePropagator.DO_NOTHING;
        C1346t.e(DO_NOTHING, "DO_NOTHING");
        JavaResolverCache EMPTY = JavaResolverCache.EMPTY;
        C1346t.e(EMPTY, "EMPTY");
        JavaPropertyInitializerEvaluator.DoNothing doNothing = JavaPropertyInitializerEvaluator.DoNothing.INSTANCE;
        SamConversionResolverImpl samConversionResolverImpl = new SamConversionResolverImpl(storageManager, C1321q.k());
        SupertypeLoopChecker.EMPTY empty = SupertypeLoopChecker.EMPTY.INSTANCE;
        LookupTracker.DO_NOTHING do_nothing = LookupTracker.DO_NOTHING.INSTANCE;
        ReflectionTypes reflectionTypes = new ReflectionTypes(module, notFoundClasses);
        JavaTypeEnhancementState.Companion companion = JavaTypeEnhancementState.Companion;
        AnnotationTypeQualifierResolver annotationTypeQualifierResolver = new AnnotationTypeQualifierResolver(companion.getDEFAULT());
        JavaResolverSettings.Default r2 = JavaResolverSettings.Default.INSTANCE;
        return new LazyJavaPackageFragmentProvider(new JavaResolverComponents(storageManager, javaClassFinder, reflectKotlinClassFinder, deserializedDescriptorResolver, DO_NOTHING, errorReporter, EMPTY, doNothing, samConversionResolverImpl, javaSourceElementFactory, singleModuleClassResolver, packagePartProvider, empty, do_nothing, module, reflectionTypes, annotationTypeQualifierResolver, new SignatureEnhancement(new JavaTypeEnhancement(r2)), JavaClassesTracker.Default.INSTANCE, r2, NewKotlinTypeChecker.Companion.getDefault(), companion.getDEFAULT(), new JavaModuleAnnotationsProvider() { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializationComponentsForJavaKt$makeLazyJavaPackageFragmentProvider$javaResolverComponents$1
            @Override // p032kotlin.reflect.jvm.internal.impl.load.java.JavaModuleAnnotationsProvider
            public List<JavaAnnotation> getAnnotationsForModuleOwnerOfClass(ClassId classId) {
                C1346t.f(classId, "classId");
                return null;
            }
        }, null, 8388608, null));
    }
}
