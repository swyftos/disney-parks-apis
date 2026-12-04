package p032kotlin.reflect.jvm.internal.impl.types;

import p032kotlin.jvm.internal.C1338k;
import p032kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public abstract class UnwrappedType extends KotlinType {
    public /* synthetic */ UnwrappedType(C1338k c1338k) {
        this();
    }

    public abstract UnwrappedType makeNullableAsSpecified(boolean z);

    @Override // p032kotlin.reflect.jvm.internal.impl.types.KotlinType
    public abstract UnwrappedType refine(KotlinTypeRefiner kotlinTypeRefiner);

    public abstract UnwrappedType replaceAttributes(TypeAttributes typeAttributes);

    private UnwrappedType() {
        super(null);
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.types.KotlinType
    public final UnwrappedType unwrap() {
        return this;
    }
}
