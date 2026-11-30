package com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.ix.sdk.api.avatar.model.response.AvatarInitResponse;
import com.go.disney.disneycruise.athome.vendomatic.ConfigValueConstants;
import com.go.disney.disneycruise.unity.api.onboard.avatar.remote.AvatarApiClient;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AvatarInitUseCase.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0007H\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/unity/api/onboard/avatar/domain/usecase/AvatarInitUseCase;", "", AssuranceConstants.AssuranceEventType.CLIENT, "Lcom/go/disney/disneycruise/unity/api/onboard/avatar/remote/AvatarApiClient;", "<init>", "(Lcom/go/disney/disneycruise/unity/api/onboard/avatar/remote/AvatarApiClient;)V", "invoke", "Lcom/disney/ix/sdk/api/avatar/model/response/AvatarInitResponse;", "onboard_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AvatarInitUseCase {
    private final AvatarApiClient client;

    @Inject
    public AvatarInitUseCase(AvatarApiClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.client = client;
    }

    public final AvatarInitResponse invoke() {
        return new AvatarInitResponse(this.client.getFirstName(), "stormRider", ConfigValueConstants.LANGUAGE_CODE_DEFAULT, false);
    }
}
