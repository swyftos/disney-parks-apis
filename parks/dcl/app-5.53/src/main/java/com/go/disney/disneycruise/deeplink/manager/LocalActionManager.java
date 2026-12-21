package com.go.disney.disneycruise.deeplink.manager;

import android.net.Uri;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.ActionEvent;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalActionManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\t"}, d2 = {"Lcom/go/disney/disneycruise/deeplink/manager/LocalActionManager;", "", "<init>", "()V", "handleAction", "Lcom/go/disney/disneycruise/deeplink/manager/LocalActionEntry;", "actionEvent", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class LocalActionManager {
    @Inject
    public LocalActionManager() {
    }

    public final LocalActionEntry handleAction(ActionEvent actionEvent) {
        String deepLink;
        String authority;
        if (actionEvent == null || (deepLink = actionEvent.getDeepLink()) == null) {
            return null;
        }
        Uri uri = Uri.parse(deepLink);
        String queryParameter = uri.getQueryParameter("url");
        if (Intrinsics.areEqual(deepLink, "dcl://magic-bands/halfstack")) {
            authority = uri.getAuthority() + uri.getPath();
        } else {
            authority = uri.getAuthority();
        }
        return new LocalActionEntry(authority, queryParameter);
    }
}
