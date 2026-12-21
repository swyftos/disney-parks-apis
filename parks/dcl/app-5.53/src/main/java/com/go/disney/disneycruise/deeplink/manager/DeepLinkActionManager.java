package com.go.disney.disneycruise.deeplink.manager;

import android.net.Uri;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.navigation.DclRouter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeepLinkActionManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/deeplink/manager/DeepLinkActionManager;", "", "<init>", "()V", "handleAction", "Lcom/disney/wdpro/aligator/NavigationEntry;", "actionEvent", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "dclRouter", "Lcom/go/disney/disneycruise/navigation/DclRouter;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DeepLinkActionManager {
    @Inject
    public DeepLinkActionManager() {
    }

    public final NavigationEntry<?> handleAction(ActionEvent actionEvent, DclRouter dclRouter) {
        if (dclRouter == null) {
            return null;
        }
        Uri uri = Uri.parse(actionEvent != null ? actionEvent.getDeepLink() : null);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return dclRouter.getNavigationEntry(uri);
    }
}
