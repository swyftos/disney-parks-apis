package p032kotlin.reflect.jvm.internal.impl.descriptors;

import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: DescriptorVisibility.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public abstract class DelegatedDescriptorVisibility extends DescriptorVisibility {
    private final Visibility delegate;

    public DelegatedDescriptorVisibility(Visibility delegate) {
        C1346t.f(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
    public Visibility getDelegate() {
        return this.delegate;
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
    public String getInternalDisplayName() {
        return getDelegate().getInternalDisplayName();
    }

    @Override // p032kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
    public DescriptorVisibility normalize() {
        DescriptorVisibility descriptorVisibility = DescriptorVisibilities.toDescriptorVisibility(getDelegate().normalize());
        C1346t.e(descriptorVisibility, "toDescriptorVisibility(...)");
        return descriptorVisibility;
    }
}
