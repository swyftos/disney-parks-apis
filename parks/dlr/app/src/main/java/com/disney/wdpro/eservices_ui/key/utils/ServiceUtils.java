package com.disney.wdpro.eservices_ui.key.utils;

import android.app.ActivityManager;
import android.content.Context;
import com.disney.wdpro.eservices_ui.key.services.DigitalKeyService;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\t\u001a\u00020\u00072\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/utils/ServiceUtils;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "isDeviceRegistrationServiceRunning", "", "()Z", "isServiceRunning", "serviceClass", "Ljava/lang/Class;", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ServiceUtils {

    @NotNull
    private final Context context;

    @Inject
    public ServiceUtils(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final boolean isServiceRunning(Class<?> serviceClass) {
        Object systemService = this.context.getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        Iterator<ActivityManager.RunningServiceInfo> it = ((ActivityManager) systemService).getRunningServices(Integer.MAX_VALUE).iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(serviceClass.getName(), it.next().service.getClassName())) {
                return true;
            }
        }
        return false;
    }

    public final boolean isDeviceRegistrationServiceRunning() {
        return isServiceRunning(DigitalKeyService.class);
    }
}
