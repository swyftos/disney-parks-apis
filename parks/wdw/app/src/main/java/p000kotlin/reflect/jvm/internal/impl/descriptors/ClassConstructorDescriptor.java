package p000kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

/* JADX INFO: loaded from: classes4.dex */
public interface ClassConstructorDescriptor extends ConstructorDescriptor {
    @Override // p000kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor, p000kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, p000kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor, p000kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    ClassConstructorDescriptor getOriginal();

    @Override // p000kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor, p000kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor, p000kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    @Nullable
    ClassConstructorDescriptor substitute(@NotNull TypeSubstitutor typeSubstitutor);
}
