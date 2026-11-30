package kotlin.reflect.jvm.internal.impl.descriptors;

import com.disney.wdpro.apcommerce.PassesResourceConstants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ModuleCapability<T> {

    @NotNull
    private final String name;

    public ModuleCapability(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, PassesResourceConstants.AffiliationConstants.NAME);
        this.name = str;
    }

    @NotNull
    public String toString() {
        return this.name;
    }
}
