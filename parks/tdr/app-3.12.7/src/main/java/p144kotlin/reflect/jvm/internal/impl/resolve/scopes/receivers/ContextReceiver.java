package p144kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import p144kotlin.jvm.internal.C4448t;
import p144kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import p144kotlin.reflect.jvm.internal.impl.name.Name;
import p144kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: compiled from: ContextReceiver.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class ContextReceiver extends AbstractReceiverValue implements ImplicitContextReceiver {
    private final Name customLabelName;
    private final CallableDescriptor declarationDescriptor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextReceiver(CallableDescriptor declarationDescriptor, KotlinType receiverType, Name name, ReceiverValue receiverValue) {
        super(receiverType, receiverValue);
        C4448t.f(declarationDescriptor, "declarationDescriptor");
        C4448t.f(receiverType, "receiverType");
        this.declarationDescriptor = declarationDescriptor;
        this.customLabelName = name;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ImplicitContextReceiver
    public Name getCustomLabelName() {
        return this.customLabelName;
    }

    public CallableDescriptor getDeclarationDescriptor() {
        return this.declarationDescriptor;
    }

    public String toString() {
        return "Cxt { " + getDeclarationDescriptor() + " }";
    }
}
