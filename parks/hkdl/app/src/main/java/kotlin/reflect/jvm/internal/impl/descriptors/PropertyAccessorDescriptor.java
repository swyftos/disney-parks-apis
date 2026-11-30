package kotlin.reflect.jvm.internal.impl.descriptors;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface PropertyAccessorDescriptor extends VariableAccessorDescriptor {
    PropertyDescriptor getCorrespondingProperty();

    boolean isDefault();
}
