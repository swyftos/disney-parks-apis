package com.adobe.marketing.mobile;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bR\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/adobe/marketing/mobile/LifecycleTracker;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "", "", "additionalContextData", "<init>", "(Ljava/util/Map;)V", "Landroidx/lifecycle/e0;", "owner", "", "onResume", "(Landroidx/lifecycle/e0;)V", "onPause", "a", "Ljava/util/Map;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LifecycleTracker implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final Map<String, String> additionalContextData;

    public LifecycleTracker(@Nullable Map<String, String> map) {
        this.additionalContextData = map;
    }

    public void onPause(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        t.a("MobileCore", "MobileCoreInitializer", "Lifecycle tracking - onPause", new Object[0]);
        MobileCore.i();
    }

    public void onResume(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        t.a("MobileCore", "MobileCoreInitializer", "Lifecycle tracking - onResume", new Object[0]);
        MobileCore.j(this.additionalContextData);
    }
}
