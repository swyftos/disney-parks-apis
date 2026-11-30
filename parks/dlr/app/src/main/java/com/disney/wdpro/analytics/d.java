package com.disney.wdpro.analytics;

import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.Target;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Singleton
public class d implements a {
    private Map<String, String> defaultParameters = new HashMap();

    @Override // com.disney.wdpro.analytics.a
    public void a(String str, String str2, Map<String, String> map, final a.InterfaceC0138a interfaceC0138a) {
        map.putAll(this.defaultParameters);
        com.adobe.marketing.mobile.target.o oVarE = new com.adobe.marketing.mobile.target.o.b().g(map).e();
        Objects.requireNonNull(interfaceC0138a);
        Target.d(Collections.singletonList(new com.adobe.marketing.mobile.target.v(str, oVarE, str2, new AdobeCallback() { // from class: com.disney.wdpro.analytics.b
            public final void b(Object obj) {
                interfaceC0138a.processResponse((String) obj);
            }
        })), new com.adobe.marketing.mobile.target.o.b().e());
    }

    @Override // com.disney.wdpro.analytics.a
    public void b(final q qVar) {
        com.adobe.marketing.mobile.target.o oVarE = new com.adobe.marketing.mobile.target.o.b().f(new com.adobe.marketing.mobile.target.n(qVar.m(), qVar.n(), qVar.s())).g(qVar.o()).h(new com.adobe.marketing.mobile.target.u(qVar.q(), qVar.p())).i(qVar.r()).e();
        Target.d(Collections.singletonList(new com.adobe.marketing.mobile.target.v(qVar.l(), oVarE, qVar.k(), new AdobeCallback() { // from class: com.disney.wdpro.analytics.c
            public final void b(Object obj) {
                qVar.t().processResponse((String) obj);
            }
        })), oVarE);
    }

    @Override // com.disney.wdpro.analytics.a
    public void init(boolean z) {
        this.defaultParameters.put("mboxHost", z ? "PROD" : "QA");
    }
}
