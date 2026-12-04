package p032kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import Ka.l;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1344q;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.builtins.BuiltInsLoader;
import p032kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import p032kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import p032kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import p032kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderImpl;
import p032kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import p032kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import p032kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import p032kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import p032kotlin.reflect.jvm.internal.impl.name.FqName;
import p032kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolverImpl;
import p032kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationAndConstantLoaderImpl;
import p032kotlin.reflect.jvm.internal.impl.serialization.deserialization.ContractDeserializer;
import p032kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import p032kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration;
import p032kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedClassDataFinder;
import p032kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import p032kotlin.reflect.jvm.internal.impl.serialization.deserialization.FlexibleTypeDeserializer;
import p032kotlin.reflect.jvm.internal.impl.serialization.deserialization.LocalClassifierTypeSettings;
import p032kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: compiled from: BuiltInsLoaderImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class BuiltInsLoaderImpl implements BuiltInsLoader {
    private final BuiltInsResourceLoader resourceLoader = new BuiltInsResourceLoader();

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.BuiltInsLoaderImpl$createPackageFragmentProvider$1, reason: invalid class name */
    /* JADX INFO: compiled from: BuiltInsLoaderImpl.kt */
    /* synthetic */ class AnonymousClass1 extends C1344q implements l<String, InputStream> {
        AnonymousClass1(Object obj) {
            super(1, obj, BuiltInsResourceLoader.class, "loadResource", "loadResource(Ljava/lang/String;)Ljava/io/InputStream;", 0);
        }

        @Override // Ka.l
        public final InputStream invoke(String p0) {
            C1346t.f(p0, "p0");
            return ((BuiltInsResourceLoader) this.receiver).loadResource(p0);
        }
    }

    public final PackageFragmentProvider createBuiltInPackageFragmentProvider(StorageManager storageManager, ModuleDescriptor moduleDescriptor, Set<FqName> packageFqNames, Iterable<? extends ClassDescriptorFactory> classDescriptorFactories, PlatformDependentDeclarationFilter platformDependentDeclarationFilter, AdditionalClassPartsProvider additionalClassPartsProvider, boolean z, l<? super String, ? extends InputStream> loadResource) {
        StorageManager storageManager2 = storageManager;
        ModuleDescriptor module = moduleDescriptor;
        C1346t.f(storageManager2, "storageManager");
        C1346t.f(module, "module");
        C1346t.f(packageFqNames, "packageFqNames");
        C1346t.f(classDescriptorFactories, "classDescriptorFactories");
        C1346t.f(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        C1346t.f(additionalClassPartsProvider, "additionalClassPartsProvider");
        C1346t.f(loadResource, "loadResource");
        ArrayList arrayList = new ArrayList(C1321q.v(packageFqNames, 10));
        for (FqName fqName : packageFqNames) {
            String builtInsFilePath = BuiltInSerializerProtocol.INSTANCE.getBuiltInsFilePath(fqName);
            InputStream inputStreamInvoke = loadResource.invoke(builtInsFilePath);
            if (inputStreamInvoke == null) {
                throw new IllegalStateException("Resource not found in classpath: " + builtInsFilePath);
            }
            ModuleDescriptor moduleDescriptor2 = module;
            storageManager2 = storageManager;
            module = moduleDescriptor2;
            arrayList.add(BuiltInsPackageFragmentImpl.Companion.create(fqName, storageManager, moduleDescriptor2, inputStreamInvoke, z));
        }
        PackageFragmentProviderImpl packageFragmentProviderImpl = new PackageFragmentProviderImpl(arrayList);
        NotFoundClasses notFoundClasses = new NotFoundClasses(storageManager2, module);
        DeserializationConfiguration.Default r3 = DeserializationConfiguration.Default.INSTANCE;
        DeserializedClassDataFinder deserializedClassDataFinder = new DeserializedClassDataFinder(packageFragmentProviderImpl);
        BuiltInSerializerProtocol builtInSerializerProtocol = BuiltInSerializerProtocol.INSTANCE;
        AnnotationAndConstantLoaderImpl annotationAndConstantLoaderImpl = new AnnotationAndConstantLoaderImpl(module, notFoundClasses, builtInSerializerProtocol);
        LocalClassifierTypeSettings.Default r7 = LocalClassifierTypeSettings.Default.INSTANCE;
        ErrorReporter DO_NOTHING = ErrorReporter.DO_NOTHING;
        C1346t.e(DO_NOTHING, "DO_NOTHING");
        DeserializationComponents deserializationComponents = new DeserializationComponents(storageManager2, moduleDescriptor, r3, deserializedClassDataFinder, annotationAndConstantLoaderImpl, packageFragmentProviderImpl, r7, DO_NOTHING, LookupTracker.DO_NOTHING.INSTANCE, FlexibleTypeDeserializer.ThrowException.INSTANCE, classDescriptorFactories, notFoundClasses, ContractDeserializer.Companion.getDEFAULT(), additionalClassPartsProvider, platformDependentDeclarationFilter, builtInSerializerProtocol.getExtensionRegistry(), null, new SamConversionResolverImpl(storageManager2, C1321q.k()), null, null, 851968, null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((BuiltInsPackageFragmentImpl) it.next()).initialize(deserializationComponents);
        }
        return packageFragmentProviderImpl;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.builtins.BuiltInsLoader
    public PackageFragmentProvider createPackageFragmentProvider(StorageManager storageManager, ModuleDescriptor builtInsModule, Iterable<? extends ClassDescriptorFactory> classDescriptorFactories, PlatformDependentDeclarationFilter platformDependentDeclarationFilter, AdditionalClassPartsProvider additionalClassPartsProvider, boolean z) {
        C1346t.f(storageManager, "storageManager");
        C1346t.f(builtInsModule, "builtInsModule");
        C1346t.f(classDescriptorFactories, "classDescriptorFactories");
        C1346t.f(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        C1346t.f(additionalClassPartsProvider, "additionalClassPartsProvider");
        return createBuiltInPackageFragmentProvider(storageManager, builtInsModule, StandardNames.BUILT_INS_PACKAGE_FQ_NAMES, classDescriptorFactories, platformDependentDeclarationFilter, additionalClassPartsProvider, z, new AnonymousClass1(this.resourceLoader));
    }
}
