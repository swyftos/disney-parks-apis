package p144kotlin.reflect.jvm.internal.impl.resolve.constants;

import Ka.l;
import java.util.List;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import p144kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import p144kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class ArrayValue extends ConstantValue<List<? extends ConstantValue<?>>> {
    private final l<ModuleDescriptor, KotlinType> computeType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ArrayValue(List<? extends ConstantValue<?>> value, l<? super ModuleDescriptor, ? extends KotlinType> computeType) {
        super(value);
        C4448t.f(value, "value");
        C4448t.f(computeType, "computeType");
        this.computeType = computeType;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    public KotlinType getType(ModuleDescriptor module) {
        C4448t.f(module, "module");
        KotlinType kotlinTypeInvoke = this.computeType.invoke(module);
        if (!KotlinBuiltIns.isArray(kotlinTypeInvoke) && !KotlinBuiltIns.isPrimitiveArray(kotlinTypeInvoke)) {
            KotlinBuiltIns.isUnsignedArrayType(kotlinTypeInvoke);
        }
        return kotlinTypeInvoke;
    }
}
