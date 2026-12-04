package p032kotlin.reflect.jvm.internal.impl.descriptors;

import p032kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public interface ValueDescriptor extends CallableDescriptor {
    @Override // p032kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot, p032kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    DeclarationDescriptor getContainingDeclaration();

    KotlinType getType();
}
