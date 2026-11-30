package com.disney.wdpro.park.morescreen;

import com.disney.wdpro.photopasslib.gallery.ui.model.PhotoPassVPWBadge;
import com.disney.wdpro.photopasslib.ui.dashboard.PhotoPassDashboardManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/park/morescreen/f;", "Lcom/disney/wdpro/park/morescreen/e;", "Lcom/disney/wdpro/photopasslib/ui/dashboard/PhotoPassDashboardManager;", "photoPassDashboardManager", "<init>", "(Lcom/disney/wdpro/photopasslib/ui/dashboard/PhotoPassDashboardManager;)V", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/PhotoPassVPWBadge;", "a", "()Lcom/disney/wdpro/photopasslib/gallery/ui/model/PhotoPassVPWBadge;", "Lcom/disney/wdpro/photopasslib/ui/dashboard/PhotoPassDashboardManager;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f implements e {
    public static final int $stable = 8;

    @NotNull
    private final PhotoPassDashboardManager photoPassDashboardManager;

    @Inject
    public f(@NotNull PhotoPassDashboardManager photoPassDashboardManager) {
        Intrinsics.checkNotNullParameter(photoPassDashboardManager, "photoPassDashboardManager");
        this.photoPassDashboardManager = photoPassDashboardManager;
    }

    @Override // com.disney.wdpro.park.morescreen.e
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public PhotoPassVPWBadge fetchPhotoPassVPWBadge() {
        return this.photoPassDashboardManager.fetchPhotoPassVPWBadge();
    }
}
