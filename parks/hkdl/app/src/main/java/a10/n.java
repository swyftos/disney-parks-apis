package a10;

import android.content.Context;
import android.text.TextUtils;
import com.adobe.marketing.mobile.CampaignClassic;
import com.adobe.marketing.mobile.MobileCore;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Singleton
public class n implements q60.b {
    private final AuthenticationManager authenticationManager;
    private Context context;
    private g firebaseTokenHelper;
    private final p mobileAdobeIdentity;
    private final com.disney.wdpro.commons.n parkAppConfiguration;
    private long previousSubscriptionHashcode;
    private final Map<String, s60.c> subscriptions = new ConcurrentHashMap();

    @Inject
    public n(p pVar, AuthenticationManager authenticationManager, com.disney.wdpro.commons.n nVar, Context context, g gVar) {
        this.mobileAdobeIdentity = pVar;
        this.authenticationManager = authenticationManager;
        this.parkAppConfiguration = nVar;
        this.context = context;
        this.firebaseTokenHelper = gVar;
    }

    public static /* synthetic */ Unit i() {
        return null;
    }

    private void o() {
        this.firebaseTokenHelper.c(new Function1() { // from class: a10.j
            public final Object invoke(Object obj) {
                return this.a.q((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit q(String str) {
        x(str);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit r(String str) {
        w(str);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit s(String str) {
        x(str);
        this.mobileAdobeIdentity.a(new Function0() { // from class: a10.m
            public final Object invoke() {
                return n.i();
            }
        });
        y(str);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit t(com.adobe.marketing.mobile.edge.identity.a aVar, String str) {
        if (str == null) {
            return null;
        }
        String userSwid = this.authenticationManager.getUserSwid();
        if (TextUtils.isEmpty(userSwid)) {
            userSwid = this.mobileAdobeIdentity.b();
        }
        com.adobe.marketing.mobile.edge.identity.k kVar = new com.adobe.marketing.mobile.edge.identity.k(userSwid, aVar, true);
        com.adobe.marketing.mobile.edge.identity.k kVar2 = new com.adobe.marketing.mobile.edge.identity.k(str, aVar, false);
        com.adobe.marketing.mobile.edge.identity.l lVar = new com.adobe.marketing.mobile.edge.identity.l();
        lVar.a(kVar, "SWID");
        lVar.a(kVar2, "ECID");
        com.adobe.marketing.mobile.edge.identity.d.d(lVar);
        return null;
    }

    private void x(String str) {
        String userSwid = TextUtils.isEmpty(this.authenticationManager.getUserSwid()) ? "SWIDNotPassed" : this.authenticationManager.getUserSwid();
        HashMap map = new HashMap();
        map.put("SWID", userSwid);
        map.put("acsSubscribedLists", this.subscriptions.keySet().toString());
        if (TextUtils.isEmpty(str)) {
            return;
        }
        CampaignClassic.b(str, userSwid, map);
    }

    public void d(List<s60.c> list) {
        if (this.authenticationManager.hasSecurityExceptions()) {
            return;
        }
        for (s60.c cVar : list) {
            String strA = cVar.a();
            if (cVar.b()) {
                this.subscriptions.put(strA, cVar);
            } else {
                this.subscriptions.remove(strA);
            }
        }
        long jHash = Objects.hash(this.subscriptions.keySet(), this.authenticationManager.getUserSwid());
        if (this.previousSubscriptionHashcode != jHash) {
            this.previousSubscriptionHashcode = jHash;
            n();
            o();
            Objects.toString(this.subscriptions.keySet());
        }
    }

    public void n() {
        String userSwid = TextUtils.isEmpty(this.authenticationManager.getUserSwid()) ? "" : this.authenticationManager.getUserSwid();
        HashMap map = new HashMap();
        map.put("userKey", userSwid);
        map.put("cusSWID", userSwid);
        map.put("pushPlatform", "fcm");
        map.put("triggerKey", "collectPII");
        map.put("action", "collectPII");
        map.put("cusListSubscribe", this.subscriptions.keySet().toString());
        map.put("appVersion", this.parkAppConfiguration.f());
        MobileCore.b(map);
    }

    public void p() {
        if (TextUtils.isEmpty(this.firebaseTokenHelper.f())) {
            this.firebaseTokenHelper.c(new Function1() { // from class: a10.l
                public final Object invoke(Object obj) {
                    return this.a.r((String) obj);
                }
            });
        }
    }

    public void u() {
        this.firebaseTokenHelper.c(new Function1() { // from class: a10.i
            public final Object invoke(Object obj) {
                return this.a.s((String) obj);
            }
        });
        z(com.adobe.marketing.mobile.edge.identity.a.AUTHENTICATED);
    }

    public void v() {
        o();
        y("0000000000000000000000000000000000000000000000000000000000000000");
        z(com.adobe.marketing.mobile.edge.identity.a.LOGGED_OUT);
    }

    public void w(String str) {
        y(str);
        x(str);
    }

    public void y(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        MobileCore.p(str);
    }

    public void z(final com.adobe.marketing.mobile.edge.identity.a aVar) {
        this.mobileAdobeIdentity.c(new Function1() { // from class: a10.k
            public final Object invoke(Object obj) {
                return this.a.t(aVar, (String) obj);
            }
        });
    }
}
