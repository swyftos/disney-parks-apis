package p032kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Collection;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import p032kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: compiled from: methodSignatureMapping.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class TypeMappingConfigurationImpl implements TypeMappingConfiguration<JvmType> {
    public static final TypeMappingConfigurationImpl INSTANCE = new TypeMappingConfigurationImpl();

    private TypeMappingConfigurationImpl() {
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.load.kotlin.TypeMappingConfiguration
    public KotlinType commonSupertype(Collection<? extends KotlinType> types) {
        C1346t.f(types, "types");
        throw new AssertionError("There should be no intersection type in existing descriptors, but found: " + C1321q.v0(types, null, null, null, 0, null, null, 63, null));
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.load.kotlin.TypeMappingConfiguration
    public String getPredefinedFullInternalNameForClass(ClassDescriptor classDescriptor) {
        C1346t.f(classDescriptor, "classDescriptor");
        return null;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.load.kotlin.TypeMappingConfiguration
    public String getPredefinedInternalNameForClass(ClassDescriptor classDescriptor) {
        C1346t.f(classDescriptor, "classDescriptor");
        return null;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.load.kotlin.TypeMappingConfiguration
    public JvmType getPredefinedTypeForClass(ClassDescriptor classDescriptor) {
        C1346t.f(classDescriptor, "classDescriptor");
        return null;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.load.kotlin.TypeMappingConfiguration
    public KotlinType preprocessType(KotlinType kotlinType) {
        C1346t.f(kotlinType, "kotlinType");
        return null;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.load.kotlin.TypeMappingConfiguration
    public void processErrorType(KotlinType kotlinType, ClassDescriptor descriptor) {
        C1346t.f(kotlinType, "kotlinType");
        C1346t.f(descriptor, "descriptor");
    }
}
