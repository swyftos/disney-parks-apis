package com.disney.wdpro.analytics.products;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EdgeProductsCustomConfig.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/analytics/products/ProductsConfiguration;", "", "Lcom/disney/wdpro/analytics/products/TemplateCustomConfiguration;", "templateCustomConfiguration", "", "template", "<init>", "(Lcom/disney/wdpro/analytics/products/TemplateCustomConfiguration;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/analytics/products/TemplateCustomConfiguration;", "getTemplateCustomConfiguration", "()Lcom/disney/wdpro/analytics/products/TemplateCustomConfiguration;", "Ljava/lang/String;", "getTemplate", "analytics_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ProductsConfiguration {
    private final String template;
    private final TemplateCustomConfiguration templateCustomConfiguration;

    /* JADX WARN: Multi-variable type inference failed */
    public ProductsConfiguration() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductsConfiguration)) {
            return false;
        }
        ProductsConfiguration productsConfiguration = (ProductsConfiguration) other;
        return Intrinsics.areEqual(this.templateCustomConfiguration, productsConfiguration.templateCustomConfiguration) && Intrinsics.areEqual(this.template, productsConfiguration.template);
    }

    public int hashCode() {
        return (this.templateCustomConfiguration.hashCode() * 31) + this.template.hashCode();
    }

    public String toString() {
        return "ProductsConfiguration(templateCustomConfiguration=" + this.templateCustomConfiguration + ", template=" + this.template + ")";
    }

    public ProductsConfiguration(TemplateCustomConfiguration templateCustomConfiguration, String str) {
        Intrinsics.checkNotNullParameter(templateCustomConfiguration, "templateCustomConfiguration");
        Intrinsics.checkNotNullParameter(str, "template");
        this.templateCustomConfiguration = templateCustomConfiguration;
        this.template = str;
    }

    public /* synthetic */ ProductsConfiguration(TemplateCustomConfiguration templateCustomConfiguration, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new TemplateCustomConfiguration(null, null, null, null, 15, null) : templateCustomConfiguration, (i & 2) != 0 ? "" : str);
    }

    public final TemplateCustomConfiguration getTemplateCustomConfiguration() {
        return this.templateCustomConfiguration;
    }

    public final String getTemplate() {
        return this.template;
    }
}
