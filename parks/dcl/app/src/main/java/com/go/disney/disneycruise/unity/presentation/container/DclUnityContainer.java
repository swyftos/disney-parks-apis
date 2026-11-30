package com.go.disney.disneycruise.unity.presentation.container;

import android.content.Context;
import com.disney.ix.container.unity.UnityContainer;
import com.disney.ix.sdk.api.core.ContainerApiManager;
import com.go.disney.disneycruise.unity.api.core.DclHandlerContext;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DclUnityContainer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/go/disney/disneycruise/unity/presentation/container/DclUnityContainer;", "Lcom/disney/ix/container/unity/UnityContainer;", "Lcom/go/disney/disneycruise/unity/api/core/DclHandlerContext;", "context", "Landroid/content/Context;", "apiManager", "Lcom/disney/ix/sdk/api/core/ContainerApiManager;", "<init>", "(Landroid/content/Context;Lcom/disney/ix/sdk/api/core/ContainerApiManager;)V", "unity_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DclUnityContainer extends UnityContainer<DclHandlerContext> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DclUnityContainer(Context context, ContainerApiManager apiManager) {
        super(context, apiManager);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
    }
}
