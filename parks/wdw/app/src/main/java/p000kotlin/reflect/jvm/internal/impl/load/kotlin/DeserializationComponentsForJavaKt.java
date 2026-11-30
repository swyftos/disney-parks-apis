package p000kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.List;
import kotlin.KotlinVersion;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p000kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes;
import p000kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import p000kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import p000kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import p000kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import p000kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver;
import p000kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import p000kotlin.reflect.jvm.internal.impl.load.java.JavaClassesTracker;
import p000kotlin.reflect.jvm.internal.impl.load.java.JavaModuleAnnotationsProvider;
import p000kotlin.reflect.jvm.internal.impl.load.java.JavaTypeEnhancementState;
import p000kotlin.reflect.jvm.internal.impl.load.java.components.JavaPropertyInitializerEvaluator;
import p000kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import p000kotlin.reflect.jvm.internal.impl.load.java.components.SignaturePropagator;
import p000kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverComponents;
import p000kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverSettings;
import p000kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaPackageFragmentProvider;
import p000kotlin.reflect.jvm.internal.impl.load.java.lazy.ModuleClassResolver;
import p000kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElementFactory;
import p000kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import p000kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeEnhancement;
import p000kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement;
import p000kotlin.reflect.jvm.internal.impl.metadata.deserialization.MetadataVersion;
import p000kotlin.reflect.jvm.internal.impl.name.ClassId;
import p000kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolverImpl;
import p000kotlin.reflect.jvm.internal.impl.serialization.deserialization.ContractDeserializer;
import p000kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration;
import p000kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import p000kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import p000kotlin.reflect.jvm.internal.impl.types.DefaultTypeAttributeTranslator;
import p000kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker;
import p000kotlin.reflect.jvm.internal.impl.types.extensions.TypeAttributeTranslators;

/* JADX INFO: loaded from: classes4.dex */
public final class DeserializationComponentsForJavaKt {
    @NotNull
    public static final DeserializationComponentsForJava makeDeserializationComponentsForJava(@NotNull ModuleDescriptor moduleDescriptor, @NotNull StorageManager storageManager, @NotNull NotFoundClasses notFoundClasses, @NotNull LazyJavaPackageFragmentProvider lazyJavaPackageFragmentProvider, @NotNull KotlinClassFinder kotlinClassFinder, @NotNull DeserializedDescriptorResolver deserializedDescriptorResolver, @NotNull ErrorReporter errorReporter, @NotNull MetadataVersion metadataVersion) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "module");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(lazyJavaPackageFragmentProvider, "lazyJavaPackageFragmentProvider");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "reflectKotlinClassFinder");
        Intrinsics.checkNotNullParameter(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        return new DeserializationComponentsForJava(storageManager, moduleDescriptor, DeserializationConfiguration.Default.INSTANCE, new JavaClassDataFinder(kotlinClassFinder, deserializedDescriptorResolver), BinaryClassAnnotationAndConstantLoaderImplKt.createBinaryClassAnnotationAndConstantLoader(moduleDescriptor, notFoundClasses, storageManager, kotlinClassFinder, metadataVersion), lazyJavaPackageFragmentProvider, notFoundClasses, errorReporter, LookupTracker.DO_NOTHING.INSTANCE, ContractDeserializer.Companion.getDEFAULT(), NewKotlinTypeChecker.Companion.getDefault(), new TypeAttributeTranslators(CollectionsKt.listOf(DefaultTypeAttributeTranslator.INSTANCE)));
    }

    @NotNull
    public static final LazyJavaPackageFragmentProvider makeLazyJavaPackageFragmentProvider(@NotNull JavaClassFinder javaClassFinder, @NotNull ModuleDescriptor moduleDescriptor, @NotNull StorageManager storageManager, @NotNull NotFoundClasses notFoundClasses, @NotNull KotlinClassFinder kotlinClassFinder, @NotNull DeserializedDescriptorResolver deserializedDescriptorResolver, @NotNull ErrorReporter errorReporter, @NotNull JavaSourceElementFactory javaSourceElementFactory, @NotNull ModuleClassResolver moduleClassResolver, @NotNull PackagePartProvider packagePartProvider) {
        Intrinsics.checkNotNullParameter(javaClassFinder, "javaClassFinder");
        Intrinsics.checkNotNullParameter(moduleDescriptor, "module");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "reflectKotlinClassFinder");
        Intrinsics.checkNotNullParameter(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
        Intrinsics.checkNotNullParameter(javaSourceElementFactory, "javaSourceElementFactory");
        Intrinsics.checkNotNullParameter(moduleClassResolver, "singleModuleClassResolver");
        Intrinsics.checkNotNullParameter(packagePartProvider, "packagePartProvider");
        JavaTypeEnhancementState javaTypeEnhancementState = JavaTypeEnhancementState.Companion.getDefault(new KotlinVersion(1, 9));
        SignaturePropagator signaturePropagator = SignaturePropagator.DO_NOTHING;
        Intrinsics.checkNotNullExpressionValue(signaturePropagator, "DO_NOTHING");
        JavaResolverCache javaResolverCache = JavaResolverCache.EMPTY;
        Intrinsics.checkNotNullExpressionValue(javaResolverCache, "EMPTY");
        JavaPropertyInitializerEvaluator.DoNothing doNothing = JavaPropertyInitializerEvaluator.DoNothing.INSTANCE;
        SamConversionResolverImpl samConversionResolverImpl = new SamConversionResolverImpl(storageManager, CollectionsKt.emptyList());
        SupertypeLoopChecker.EMPTY empty = SupertypeLoopChecker.EMPTY.INSTANCE;
        LookupTracker.DO_NOTHING do_nothing = LookupTracker.DO_NOTHING.INSTANCE;
        ReflectionTypes reflectionTypes = new ReflectionTypes(moduleDescriptor, notFoundClasses);
        AnnotationTypeQualifierResolver annotationTypeQualifierResolver = new AnnotationTypeQualifierResolver(javaTypeEnhancementState);
        JavaResolverSettings.Default r2 = JavaResolverSettings.Default.INSTANCE;
        return new LazyJavaPackageFragmentProvider(new JavaResolverComponents(storageManager, javaClassFinder, kotlinClassFinder, deserializedDescriptorResolver, signaturePropagator, errorReporter, javaResolverCache, doNothing, samConversionResolverImpl, javaSourceElementFactory, moduleClassResolver, packagePartProvider, empty, do_nothing, moduleDescriptor, reflectionTypes, annotationTypeQualifierResolver, new SignatureEnhancement(new JavaTypeEnhancement(r2)), JavaClassesTracker.Default.INSTANCE, r2, NewKotlinTypeChecker.Companion.getDefault(), javaTypeEnhancementState, new JavaModuleAnnotationsProvider() { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializationComponentsForJavaKt$makeLazyJavaPackageFragmentProvider$javaResolverComponents$1
            @Override // p000kotlin.reflect.jvm.internal.impl.load.java.JavaModuleAnnotationsProvider
            public List<JavaAnnotation> getAnnotationsForModuleOwnerOfClass(ClassId classId) {
                Intrinsics.checkNotNullParameter(classId, "classId");
                return null;
            }
        }, null, 8388608, null));
    }
}
