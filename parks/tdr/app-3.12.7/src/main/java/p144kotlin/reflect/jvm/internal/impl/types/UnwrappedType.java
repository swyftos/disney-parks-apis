package p144kotlin.reflect.jvm.internal.impl.types;

import p144kotlin.jvm.internal.C4440k;
import p144kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public abstract class UnwrappedType extends KotlinType {
    public /* synthetic */ UnwrappedType(C4440k c4440k) {
        this();
    }

    public abstract UnwrappedType makeNullableAsSpecified(boolean z10);

    @Override // p144kotlin.reflect.jvm.internal.impl.types.KotlinType
    public abstract UnwrappedType refine(KotlinTypeRefiner kotlinTypeRefiner);

    public abstract UnwrappedType replaceAttributes(TypeAttributes typeAttributes);

    private UnwrappedType() {
        super(null);
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.types.KotlinType
    public final UnwrappedType unwrap() {
        return this;
    }
}
