package p032kotlin.reflect.jvm.internal.impl.descriptors;

import p032kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

/* JADX INFO: compiled from: ClassConstructorDescriptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public interface ClassConstructorDescriptor extends ConstructorDescriptor {
    @Override // p032kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor, p032kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, p032kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor, p032kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    ClassConstructorDescriptor getOriginal();

    @Override // p032kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor, p032kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor, p032kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    ClassConstructorDescriptor substitute(TypeSubstitutor typeSubstitutor);
}
