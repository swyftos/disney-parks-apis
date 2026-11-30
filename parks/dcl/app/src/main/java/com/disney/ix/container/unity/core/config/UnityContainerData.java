package com.disney.ix.container.unity.core.config;

import com.disney.ix.container.unity.core.service.NotificationServiceInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: UnityContainerData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/ix/container/unity/core/config/UnityContainerData;", "", "notificationServiceInfo", "Lcom/disney/ix/container/unity/core/service/NotificationServiceInfo;", "(Lcom/disney/ix/container/unity/core/service/NotificationServiceInfo;)V", "getNotificationServiceInfo", "()Lcom/disney/ix/container/unity/core/service/NotificationServiceInfo;", "ix-container-unity-core_dclRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class UnityContainerData {
    private final NotificationServiceInfo notificationServiceInfo;

    /* JADX WARN: Multi-variable type inference failed */
    public UnityContainerData() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public UnityContainerData(NotificationServiceInfo notificationServiceInfo) {
        this.notificationServiceInfo = notificationServiceInfo;
    }

    public /* synthetic */ UnityContainerData(NotificationServiceInfo notificationServiceInfo, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : notificationServiceInfo);
    }

    public final NotificationServiceInfo getNotificationServiceInfo() {
        return this.notificationServiceInfo;
    }
}
