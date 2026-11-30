package com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.ix.disneyme.core.models.item.Item;
import com.disney.ix.sdk.api.avatar.model.response.AvatarGetItemInfoResponse;
import com.go.disney.disneycruise.unity.api.onboard.avatar.remote.AvatarApiClient;
import java.util.NoSuchElementException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GetInventoryItemUseCase.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/unity/api/onboard/avatar/domain/usecase/GetInventoryItemUseCase;", "", AssuranceConstants.AssuranceEventType.CLIENT, "Lcom/go/disney/disneycruise/unity/api/onboard/avatar/remote/AvatarApiClient;", "<init>", "(Lcom/go/disney/disneycruise/unity/api/onboard/avatar/remote/AvatarApiClient;)V", "invoke", "Lcom/disney/ix/sdk/api/avatar/model/response/AvatarGetItemInfoResponse;", "id", "", "onboard_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetInventoryItemUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetInventoryItemUseCase.kt\ncom/go/disney/disneycruise/unity/api/onboard/avatar/domain/usecase/GetInventoryItemUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,25:1\n230#2,2:26\n*S KotlinDebug\n*F\n+ 1 GetInventoryItemUseCase.kt\ncom/go/disney/disneycruise/unity/api/onboard/avatar/domain/usecase/GetInventoryItemUseCase\n*L\n14#1:26,2\n*E\n"})
public final class GetInventoryItemUseCase {
    private final AvatarApiClient client;

    @Inject
    public GetInventoryItemUseCase(AvatarApiClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.client = client;
    }

    public final AvatarGetItemInfoResponse invoke(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        for (Item item : this.client.getManifest$onboard_release()) {
            if (Intrinsics.areEqual(item.getId(), id)) {
                return new AvatarGetItemInfoResponse(item.getAssetName(), item.getDescription(), item.getId(), item.getIndex(), item.getName(), item.getType(), item.getAltText());
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
