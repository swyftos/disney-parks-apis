package p032kotlin.reflect.jvm.internal.impl.descriptors;

import p032kotlin.reflect.jvm.internal.impl.types.SimpleType;
import p032kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public interface ClassifierDescriptor extends DeclarationDescriptorNonRoot {
    SimpleType getDefaultType();

    @Override // p032kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    ClassifierDescriptor getOriginal();

    TypeConstructor getTypeConstructor();
}
