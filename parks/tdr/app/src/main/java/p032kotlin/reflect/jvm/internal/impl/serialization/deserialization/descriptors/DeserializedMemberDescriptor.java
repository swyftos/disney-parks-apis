package p032kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import p032kotlin.reflect.jvm.internal.impl.descriptors.DeserializedDescriptor;
import p032kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import p032kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import p032kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;

/* JADX INFO: compiled from: DeserializedMemberDescriptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public interface DeserializedMemberDescriptor extends DeserializedDescriptor, DescriptorWithContainerSource {
    DeserializedContainerSource getContainerSource();

    NameResolver getNameResolver();

    MessageLite getProto();

    TypeTable getTypeTable();
}
