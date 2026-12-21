package com.go.disney.disneycruise.unity.presentation.container;

import android.content.Context;
import com.disney.ix.container.unity.UnityContainer;
import com.disney.ix.sdk.api.core.ContainerApiManager;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.unity.api.core.DclHandlerContext;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DclUnityContainer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/go/disney/disneycruise/unity/presentation/container/DclUnityContainer;", "Lcom/disney/ix/container/unity/UnityContainer;", "Lcom/go/disney/disneycruise/unity/api/core/DclHandlerContext;", "context", "Landroid/content/Context;", "apiManager", "Lcom/disney/ix/sdk/api/core/ContainerApiManager;", "<init>", "(Landroid/content/Context;Lcom/disney/ix/sdk/api/core/ContainerApiManager;)V", "unity_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DclUnityContainer extends UnityContainer<DclHandlerContext> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DclUnityContainer(Context context, ContainerApiManager containerApiManager) {
        super(context, containerApiManager);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerApiManager, "apiManager");
    }
}
