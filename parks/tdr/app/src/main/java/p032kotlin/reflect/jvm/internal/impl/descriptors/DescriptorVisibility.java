package p032kotlin.reflect.jvm.internal.impl.descriptors;

import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;

/* JADX INFO: compiled from: DescriptorVisibility.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public abstract class DescriptorVisibility {
    protected DescriptorVisibility() {
    }

    public final Integer compareTo(DescriptorVisibility visibility) {
        C1346t.f(visibility, "visibility");
        return getDelegate().compareTo(visibility.getDelegate());
    }

    public abstract Visibility getDelegate();

    public abstract String getInternalDisplayName();

    public final boolean isPublicAPI() {
        return getDelegate().isPublicAPI();
    }

    public abstract boolean isVisible(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z);

    public abstract DescriptorVisibility normalize();

    public final String toString() {
        return getDelegate().toString();
    }
}
