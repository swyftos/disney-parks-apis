package com.disney.ix.container.unity;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.disney.ix.container.core.NativeContainerConfig;
import com.disney.ix.container.unity.core.config.UnityContainerData;
import com.disney.ix.sdk.api.core.handler.HandlerContext;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NativeUnityContainerConfig.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00040\u0003B\u0015\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/ix/container/unity/NativeUnityContainerConfig;", "HC", "Lcom/disney/ix/sdk/api/core/handler/HandlerContext;", "Lcom/disney/ix/container/core/NativeContainerConfig;", "Lcom/disney/ix/container/unity/core/config/UnityContainerData;", "handlerContext", Guest.DATA, "(Lcom/disney/ix/sdk/api/core/handler/HandlerContext;Lcom/disney/ix/container/unity/core/config/UnityContainerData;)V", "ix-container-unity-android_dclWithMavenRelease"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class NativeUnityContainerConfig<HC extends HandlerContext> extends NativeContainerConfig<HC, UnityContainerData> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeUnityContainerConfig(HC hc, UnityContainerData unityContainerData) {
        super(hc, unityContainerData);
        Intrinsics.checkNotNullParameter(hc, "handlerContext");
        Intrinsics.checkNotNullParameter(unityContainerData, Guest.DATA);
    }
}
