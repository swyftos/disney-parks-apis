package com.disney.wdpro.async_messaging.analytics;

import com.adobe.marketing.mobile.AdobeCallback;
import com.couchbase.lite.internal.core.C4Constants;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Singleton
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/async_messaging/analytics/b;", "", "<init>", "()V", "", "c", "", "campaignId", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setCampaignId", "(Ljava/lang/String;)V", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class b {
    public static final int $stable = 8;

    @Nullable
    private String campaignId;

    @Inject
    public b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(b bVar, String str) {
        bVar.campaignId = str;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCampaignId() {
        return this.campaignId;
    }

    public final void c() {
        com.adobe.marketing.mobile.edge.identity.d.b(new AdobeCallback() { // from class: com.disney.wdpro.async_messaging.analytics.a
            public final void b(Object obj) {
                b.d(this.a, (String) obj);
            }
        });
    }
}
