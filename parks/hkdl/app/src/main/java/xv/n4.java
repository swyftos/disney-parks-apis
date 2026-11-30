package xv;

import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProviderImpl;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class n4 implements dl0.e<ProfileConfiguration> {
    private final c2 module;
    private final dl0.j<ProfileNavEntriesBuilderProviderImpl> profileNavEntriesBuilderProvider;

    private n4(c2 c2Var, dl0.j<ProfileNavEntriesBuilderProviderImpl> jVar) {
        this.module = c2Var;
        this.profileNavEntriesBuilderProvider = jVar;
    }

    public static n4 a(c2 c2Var, dl0.j<ProfileNavEntriesBuilderProviderImpl> jVar) {
        return new n4(c2Var, jVar);
    }

    public static ProfileConfiguration c(c2 c2Var, ProfileNavEntriesBuilderProviderImpl profileNavEntriesBuilderProviderImpl) {
        return (ProfileConfiguration) dl0.i.e(c2Var.k0(profileNavEntriesBuilderProviderImpl));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProfileConfiguration get() {
        return c(this.module, (ProfileNavEntriesBuilderProviderImpl) this.profileNavEntriesBuilderProvider.get());
    }
}
