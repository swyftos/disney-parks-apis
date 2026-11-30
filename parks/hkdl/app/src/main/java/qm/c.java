package qm;

import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.Target;
import com.adobe.marketing.mobile.target.v;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Singleton
public class c implements a {
    private Map<String, String> defaultParameters = new HashMap();

    @Override // qm.a
    public void a(boolean z) {
        this.defaultParameters.put("mboxHost", z ? "PROD" : "QA");
    }

    @Override // qm.a
    public void b(String str, String str2, Map<String, String> map, final a.InterfaceC0116a interfaceC0116a) {
        map.putAll(this.defaultParameters);
        com.adobe.marketing.mobile.target.o oVarE = new com.adobe.marketing.mobile.target.o.b().g(map).e();
        Objects.requireNonNull(interfaceC0116a);
        Target.d(Collections.singletonList(new v(str, oVarE, str2, new AdobeCallback() { // from class: qm.b
            public final void b(Object obj) {
                interfaceC0116a.a((String) obj);
            }
        })), new com.adobe.marketing.mobile.target.o.b().e());
    }
}
