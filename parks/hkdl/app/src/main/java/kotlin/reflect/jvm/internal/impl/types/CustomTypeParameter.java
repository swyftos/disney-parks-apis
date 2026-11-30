package kotlin.reflect.jvm.internal.impl.types;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface CustomTypeParameter {
    boolean isTypeParameter();

    KotlinType substitutionResult(KotlinType kotlinType);
}
