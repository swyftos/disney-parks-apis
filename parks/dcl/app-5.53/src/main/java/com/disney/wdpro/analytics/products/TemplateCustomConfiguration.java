package com.disney.wdpro.analytics.products;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EdgeProductsCustomConfig.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/analytics/products/TemplateCustomConfiguration;", "", "", "masterKey", "productsSeparator", "dataSeparator", "", "Lcom/disney/wdpro/analytics/products/DynamicDataConfiguration;", "dynamicDataConfiguration", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMasterKey", "getProductsSeparator", "getDataSeparator", "Ljava/util/List;", "getDynamicDataConfiguration", "()Ljava/util/List;", "analytics_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class TemplateCustomConfiguration {
    private final String dataSeparator;
    private final List<DynamicDataConfiguration> dynamicDataConfiguration;
    private final String masterKey;
    private final String productsSeparator;

    public TemplateCustomConfiguration() {
        this(null, null, null, null, 15, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateCustomConfiguration)) {
            return false;
        }
        TemplateCustomConfiguration templateCustomConfiguration = (TemplateCustomConfiguration) other;
        return Intrinsics.areEqual(this.masterKey, templateCustomConfiguration.masterKey) && Intrinsics.areEqual(this.productsSeparator, templateCustomConfiguration.productsSeparator) && Intrinsics.areEqual(this.dataSeparator, templateCustomConfiguration.dataSeparator) && Intrinsics.areEqual(this.dynamicDataConfiguration, templateCustomConfiguration.dynamicDataConfiguration);
    }

    public int hashCode() {
        return (((((this.masterKey.hashCode() * 31) + this.productsSeparator.hashCode()) * 31) + this.dataSeparator.hashCode()) * 31) + this.dynamicDataConfiguration.hashCode();
    }

    public String toString() {
        return "TemplateCustomConfiguration(masterKey=" + this.masterKey + ", productsSeparator=" + this.productsSeparator + ", dataSeparator=" + this.dataSeparator + ", dynamicDataConfiguration=" + this.dynamicDataConfiguration + ")";
    }

    public TemplateCustomConfiguration(String str, String str2, String str3, List<DynamicDataConfiguration> list) {
        Intrinsics.checkNotNullParameter(str, "masterKey");
        Intrinsics.checkNotNullParameter(str2, "productsSeparator");
        Intrinsics.checkNotNullParameter(str3, "dataSeparator");
        Intrinsics.checkNotNullParameter(list, "dynamicDataConfiguration");
        this.masterKey = str;
        this.productsSeparator = str2;
        this.dataSeparator = str3;
        this.dynamicDataConfiguration = list;
    }

    public /* synthetic */ TemplateCustomConfiguration(String str, String str2, String str3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final String getMasterKey() {
        return this.masterKey;
    }

    public final String getProductsSeparator() {
        return this.productsSeparator;
    }

    public final String getDataSeparator() {
        return this.dataSeparator;
    }

    public final List<DynamicDataConfiguration> getDynamicDataConfiguration() {
        return this.dynamicDataConfiguration;
    }
}
