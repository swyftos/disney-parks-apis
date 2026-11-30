package com.disney.wdpro.park.adobe;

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

/* JADX INFO: loaded from: classes22.dex */
@Singleton
public class q implements o60.b {
    public static final String KEY_ACS_LIST_SUBSCRIBE = "acsSubscribedLists";
    public static final String KEY_ACTION = "action";
    public static final String KEY_CUS_SWID = "cusSWID";
    public static final String KEY_ECID = "ECID";
    public static final String KEY_LIST_SUBSCRIBE = "cusListSubscribe";
    public static final String KEY_PUSH_PLATFORM = "pushPlatform";
    public static final String KEY_SWID = "SWID";
    public static final String KEY_TRIGGER = "triggerKey";
    public static final String KEY_USER_ID = "userKey";
    public static final String KEY_VERSION = "appVersion";
    private static final String ZEROED_PUSH_TOKEN = "0000000000000000000000000000000000000000000000000000000000000000";
    private final AuthenticationManager authenticationManager;
    private Context context;
    private j firebaseTokenHelper;
    private final s mobileAdobeIdentity;
    private final com.disney.wdpro.commons.n parkAppConfiguration;
    private long previousSubscriptionHashcode;
    private final Map<String, com.disney.wdpro.ref_unify_messaging.model.c> subscriptions = new ConcurrentHashMap();

    @Inject
    public q(s sVar, AuthenticationManager authenticationManager, com.disney.wdpro.commons.n nVar, Context context, j jVar) {
        this.mobileAdobeIdentity = sVar;
        this.authenticationManager = authenticationManager;
        this.parkAppConfiguration = nVar;
        this.context = context;
        this.firebaseTokenHelper = jVar;
    }

    public static /* synthetic */ Unit i() {
        return null;
    }

    private void o() {
        this.firebaseTokenHelper.c(new Function1() { // from class: com.disney.wdpro.park.adobe.m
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
        this.mobileAdobeIdentity.a(new Function0() { // from class: com.disney.wdpro.park.adobe.o
            public final Object invoke() {
                return q.i();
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
        lVar.a(kVar, KEY_SWID);
        lVar.a(kVar2, KEY_ECID);
        com.adobe.marketing.mobile.edge.identity.d.d(lVar);
        return null;
    }

    private void x(String str) {
        String userSwid = TextUtils.isEmpty(this.authenticationManager.getUserSwid()) ? "SWIDNotPassed" : this.authenticationManager.getUserSwid();
        HashMap map = new HashMap();
        map.put(KEY_SWID, userSwid);
        map.put(KEY_ACS_LIST_SUBSCRIBE, this.subscriptions.keySet().toString());
        if (TextUtils.isEmpty(str)) {
            return;
        }
        CampaignClassic.b(str, userSwid, map);
    }

    public void A(final com.adobe.marketing.mobile.edge.identity.a aVar) {
        this.mobileAdobeIdentity.c(new Function1() { // from class: com.disney.wdpro.park.adobe.n
            public final Object invoke(Object obj) {
                return this.a.t(aVar, (String) obj);
            }
        });
    }

    public void d(List<com.disney.wdpro.ref_unify_messaging.model.c> list) {
        if (this.authenticationManager.hasSecurityExceptions()) {
            return;
        }
        for (com.disney.wdpro.ref_unify_messaging.model.c cVar : list) {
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
        map.put(KEY_USER_ID, userSwid);
        map.put(KEY_CUS_SWID, userSwid);
        map.put(KEY_PUSH_PLATFORM, "fcm");
        map.put(KEY_TRIGGER, "collectPII");
        map.put("action", "collectPII");
        map.put(KEY_LIST_SUBSCRIBE, this.subscriptions.keySet().toString());
        map.put(KEY_VERSION, this.parkAppConfiguration.f());
        MobileCore.b(map);
    }

    public void p() {
        if (TextUtils.isEmpty(this.firebaseTokenHelper.f())) {
            this.firebaseTokenHelper.c(new Function1() { // from class: com.disney.wdpro.park.adobe.p
                public final Object invoke(Object obj) {
                    return this.a.r((String) obj);
                }
            });
        }
    }

    public void u() {
        this.firebaseTokenHelper.c(new Function1() { // from class: com.disney.wdpro.park.adobe.l
            public final Object invoke(Object obj) {
                return this.a.s((String) obj);
            }
        });
        A(com.adobe.marketing.mobile.edge.identity.a.AUTHENTICATED);
    }

    public void v() {
        o();
        y(ZEROED_PUSH_TOKEN);
        A(com.adobe.marketing.mobile.edge.identity.a.LOGGED_OUT);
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

    public void z() {
        this.subscriptions.clear();
    }
}
