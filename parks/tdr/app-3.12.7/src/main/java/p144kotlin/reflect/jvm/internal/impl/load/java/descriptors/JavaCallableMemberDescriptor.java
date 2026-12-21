package p144kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.List;
import p144kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import p144kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p144kotlin.reflect.jvm.internal.impl.types.KotlinType;
import p337za.q;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public interface JavaCallableMemberDescriptor extends CallableMemberDescriptor {
    JavaCallableMemberDescriptor enhance(KotlinType kotlinType, List<KotlinType> list, KotlinType kotlinType2, q<CallableDescriptor.UserDataKey<?>, ?> qVar);
}
