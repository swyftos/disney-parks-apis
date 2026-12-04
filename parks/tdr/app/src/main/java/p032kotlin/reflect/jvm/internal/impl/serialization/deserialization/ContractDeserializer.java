package p032kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import p032kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import p032kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import p079za.q;

/* JADX INFO: compiled from: ContractDeserializer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public interface ContractDeserializer {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: ContractDeserializer.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final ContractDeserializer DEFAULT = new ContractDeserializer() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.ContractDeserializer$Companion$DEFAULT$1
            @Override // p032kotlin.reflect.jvm.internal.impl.serialization.deserialization.ContractDeserializer
            public q deserializeContractFromFunction(ProtoBuf.Function proto, FunctionDescriptor ownerFunction, TypeTable typeTable, TypeDeserializer typeDeserializer) {
                C1346t.f(proto, "proto");
                C1346t.f(ownerFunction, "ownerFunction");
                C1346t.f(typeTable, "typeTable");
                C1346t.f(typeDeserializer, "typeDeserializer");
                return null;
            }
        };

        private Companion() {
        }

        public final ContractDeserializer getDEFAULT() {
            return DEFAULT;
        }
    }

    q<CallableDescriptor.UserDataKey<?>, Object> deserializeContractFromFunction(ProtoBuf.Function function, FunctionDescriptor functionDescriptor, TypeTable typeTable, TypeDeserializer typeDeserializer);
}
