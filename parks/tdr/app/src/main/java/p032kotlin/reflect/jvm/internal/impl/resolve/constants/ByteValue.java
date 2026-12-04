package p032kotlin.reflect.jvm.internal.impl.resolve.constants;

import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import p032kotlin.reflect.jvm.internal.impl.types.SimpleType;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class ByteValue extends IntegerValueConstant<Byte> {
    public ByteValue(byte b) {
        super(Byte.valueOf(b));
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    public String toString() {
        return getValue().intValue() + ".toByte()";
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    public SimpleType getType(ModuleDescriptor module) {
        C1346t.f(module, "module");
        SimpleType byteType = module.getBuiltIns().getByteType();
        C1346t.e(byteType, "getByteType(...)");
        return byteType;
    }
}
