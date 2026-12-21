package com.google.android.gms.internal.gtm;

import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.android.gms.analytics.ecommerce.Product;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.common.internal.ShowFirstParty;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@ShowFirstParty
public final class zzw extends com.google.android.gms.analytics.zzi<zzw> {
    private ProductAction zzrx;
    private final List<Product> zzsa = new ArrayList();
    private final List<Promotion> zzrz = new ArrayList();
    private final Map<String, List<Product>> zzry = new HashMap();

    public final ProductAction zzbn() {
        return this.zzrx;
    }

    public final String toString() {
        HashMap map = new HashMap();
        if (!this.zzsa.isEmpty()) {
            map.put(OnBoardMetricsAnalyticsConstants.PRODUCTS, this.zzsa);
        }
        if (!this.zzrz.isEmpty()) {
            map.put("promotions", this.zzrz);
        }
        if (!this.zzry.isEmpty()) {
            map.put("impressions", this.zzry);
        }
        map.put("productAction", this.zzrx);
        return com.google.android.gms.analytics.zzi.zza((Object) map);
    }

    public final List<Product> zzbo() {
        return Collections.unmodifiableList(this.zzsa);
    }

    public final Map<String, List<Product>> zzbp() {
        return this.zzry;
    }

    public final List<Promotion> zzbq() {
        return Collections.unmodifiableList(this.zzrz);
    }

    @Override // com.google.android.gms.analytics.zzi
    public final /* synthetic */ void zzb(com.google.android.gms.analytics.zzi zziVar) {
        zzw zzwVar = (zzw) zziVar;
        zzwVar.zzsa.addAll(this.zzsa);
        zzwVar.zzrz.addAll(this.zzrz);
        for (Map.Entry<String, List<Product>> entry : this.zzry.entrySet()) {
            String key = entry.getKey();
            for (Product product : entry.getValue()) {
                if (product != null) {
                    String str = key == null ? "" : key;
                    if (!zzwVar.zzry.containsKey(str)) {
                        zzwVar.zzry.put(str, new ArrayList());
                    }
                    zzwVar.zzry.get(str).add(product);
                }
            }
        }
        ProductAction productAction = this.zzrx;
        if (productAction != null) {
            zzwVar.zzrx = productAction;
        }
    }
}
