package com.disney.wdpro.httpclient.authentication.model;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u001f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bJ\u0006\u0010\f\u001a\u00020\tJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0007J\u000e\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0006J\u000e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0006J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0014\u001a\u00020\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/DisneyApplications;", "", "<init>", "()V", "applications", "", "", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyApplication;", "version", "", "getApplications", "", "size", "isCurrentVersion", "", "()Z", "updateApplication", "", "disneyApplication", "containsApplication", NotificationCenterActivity.NOTIFICATION_ID, "removeApplication", "getApplication", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DisneyApplications {
    private static final int MODEL_VERSION = 1;
    private final Map<String, DisneyApplication> applications = new LinkedHashMap();
    private final int version = 1;

    public final boolean containsApplication(String id) {
        Intrinsics.checkNotNullParameter(id, NotificationCenterActivity.NOTIFICATION_ID);
        return this.applications.containsKey(id);
    }

    public final DisneyApplication getApplication(String id) {
        Intrinsics.checkNotNullParameter(id, NotificationCenterActivity.NOTIFICATION_ID);
        return this.applications.get(id);
    }

    public final Collection<DisneyApplication> getApplications() {
        return this.applications.values();
    }

    public final boolean isCurrentVersion() {
        return 1 == this.version;
    }

    public final void removeApplication(String id) {
        Intrinsics.checkNotNullParameter(id, NotificationCenterActivity.NOTIFICATION_ID);
        this.applications.remove(id);
    }

    public final int size() {
        return this.applications.size();
    }

    public final void updateApplication(DisneyApplication disneyApplication) {
        Intrinsics.checkNotNullParameter(disneyApplication, "disneyApplication");
        this.applications.put(disneyApplication.getId(), disneyApplication);
    }
}
