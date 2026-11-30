package com.disney.wdpro.opp.dine.review.util;

import android.content.Context;
import cn.f;
import cn.g;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/util/OppPermissionsHelperImpl;", "Lcom/disney/wdpro/opp/dine/review/util/OppPermissionsHelper;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcn/f;", "permission", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isPermissionGranted", "(Lcn/f;)Z", "Landroid/content/Context;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OppPermissionsHelperImpl implements OppPermissionsHelper {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @Inject
    public OppPermissionsHelperImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.opp.dine.review.util.OppPermissionsHelper
    public boolean isPermissionGranted(@NotNull f permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        return g.e(this.context, permission);
    }
}
