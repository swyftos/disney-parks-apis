package p032kotlin.reflect.jvm.internal.impl.descriptors;

import p032kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import p032kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

/* JADX INFO: compiled from: Substitutable.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public interface Substitutable<T extends DeclarationDescriptorNonRoot> {
    T substitute(TypeSubstitutor typeSubstitutor);
}
