package p144kotlin.reflect.jvm.internal.impl.descriptors;

import p144kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

/* JADX INFO: compiled from: ClassConstructorDescriptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public interface ClassConstructorDescriptor extends ConstructorDescriptor {
    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor, p144kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, p144kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor, p144kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    ClassConstructorDescriptor getOriginal();

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor, p144kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor, p144kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    ClassConstructorDescriptor substitute(TypeSubstitutor typeSubstitutor);
}
