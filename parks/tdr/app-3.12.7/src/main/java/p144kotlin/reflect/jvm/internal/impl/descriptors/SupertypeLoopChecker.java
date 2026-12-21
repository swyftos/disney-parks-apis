package p144kotlin.reflect.jvm.internal.impl.descriptors;

import Ka.l;
import java.util.Collection;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.reflect.jvm.internal.impl.types.KotlinType;
import p144kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import p337za.G;

/* JADX INFO: compiled from: SupertypeLoopChecker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public interface SupertypeLoopChecker {

    /* JADX INFO: compiled from: SupertypeLoopChecker.kt */
    public static final class EMPTY implements SupertypeLoopChecker {
        public static final EMPTY INSTANCE = new EMPTY();

        private EMPTY() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p144kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker
        public Collection<KotlinType> findLoopsInSupertypesAndDisconnect(TypeConstructor currentTypeConstructor, Collection<? extends KotlinType> superTypes, l<? super TypeConstructor, ? extends Iterable<? extends KotlinType>> neighbors, l<? super KotlinType, G> reportLoop) {
            C4448t.f(currentTypeConstructor, "currentTypeConstructor");
            C4448t.f(superTypes, "superTypes");
            C4448t.f(neighbors, "neighbors");
            C4448t.f(reportLoop, "reportLoop");
            return superTypes;
        }
    }

    Collection<KotlinType> findLoopsInSupertypesAndDisconnect(TypeConstructor typeConstructor, Collection<? extends KotlinType> collection, l<? super TypeConstructor, ? extends Iterable<? extends KotlinType>> lVar, l<? super KotlinType, G> lVar2);
}
