package p144kotlin.reflect.jvm.internal.impl.descriptors.impl;

import p144kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class DeclarationDescriptorVisitorEmptyBodies<R, D> implements DeclarationDescriptorVisitor<R, D> {
    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    public R visitClassDescriptor(ClassDescriptor classDescriptor, D d10) {
        return visitDeclarationDescriptor(classDescriptor, d10);
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    public R visitConstructorDescriptor(ConstructorDescriptor constructorDescriptor, D d10) {
        return visitFunctionDescriptor(constructorDescriptor, d10);
    }

    public R visitDeclarationDescriptor(DeclarationDescriptor declarationDescriptor, D d10) {
        return null;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    public R visitFunctionDescriptor(FunctionDescriptor functionDescriptor, D d10) {
        return visitDeclarationDescriptor(functionDescriptor, d10);
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    public R visitModuleDeclaration(ModuleDescriptor moduleDescriptor, D d10) {
        return visitDeclarationDescriptor(moduleDescriptor, d10);
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    public R visitPackageFragmentDescriptor(PackageFragmentDescriptor packageFragmentDescriptor, D d10) {
        return visitDeclarationDescriptor(packageFragmentDescriptor, d10);
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    public R visitPackageViewDescriptor(PackageViewDescriptor packageViewDescriptor, D d10) {
        return visitDeclarationDescriptor(packageViewDescriptor, d10);
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    public R visitPropertyDescriptor(PropertyDescriptor propertyDescriptor, D d10) {
        return visitVariableDescriptor(propertyDescriptor, d10);
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    public R visitPropertyGetterDescriptor(PropertyGetterDescriptor propertyGetterDescriptor, D d10) {
        return visitFunctionDescriptor(propertyGetterDescriptor, d10);
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    public R visitPropertySetterDescriptor(PropertySetterDescriptor propertySetterDescriptor, D d10) {
        return visitFunctionDescriptor(propertySetterDescriptor, d10);
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    public R visitReceiverParameterDescriptor(ReceiverParameterDescriptor receiverParameterDescriptor, D d10) {
        return visitDeclarationDescriptor(receiverParameterDescriptor, d10);
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    public R visitTypeAliasDescriptor(TypeAliasDescriptor typeAliasDescriptor, D d10) {
        return visitDeclarationDescriptor(typeAliasDescriptor, d10);
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    public R visitTypeParameterDescriptor(TypeParameterDescriptor typeParameterDescriptor, D d10) {
        return visitDeclarationDescriptor(typeParameterDescriptor, d10);
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    public R visitValueParameterDescriptor(ValueParameterDescriptor valueParameterDescriptor, D d10) {
        return visitVariableDescriptor(valueParameterDescriptor, d10);
    }

    public R visitVariableDescriptor(VariableDescriptor variableDescriptor, D d10) {
        return visitDeclarationDescriptor(variableDescriptor, d10);
    }
}
