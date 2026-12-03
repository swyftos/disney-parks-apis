package p032kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import Ka.a;
import java.io.ByteArrayInputStream;
import p032kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import p032kotlin.reflect.jvm.internal.impl.protobuf.Parser;

/* JADX INFO: compiled from: DeserializedMemberScope.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class DeserializedMemberScope$OptimizedImplementation$computeDescriptors$1$1 implements a {
    final /* synthetic */ ByteArrayInputStream $inputStream;
    final /* synthetic */ Parser $parser;
    final /* synthetic */ DeserializedMemberScope this$0;

    public DeserializedMemberScope$OptimizedImplementation$computeDescriptors$1$1(Parser parser, ByteArrayInputStream byteArrayInputStream, DeserializedMemberScope deserializedMemberScope) {
        this.$parser = parser;
        this.$inputStream = byteArrayInputStream;
        this.this$0 = deserializedMemberScope;
    }

    @Override // Ka.a
    public final MessageLite invoke() {
        return (MessageLite) this.$parser.parseDelimitedFrom(this.$inputStream, this.this$0.getC().getComponents().getExtensionRegistryLite());
    }
}
