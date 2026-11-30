package hl;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: hl.c, reason: from toString */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\t¨\u0006\u0016"}, d2 = {"Lhl/c;", ResidentOffersDataFactory.EMPTY_STRING, "Lhl/e;", "templateCustomConfiguration", ResidentOffersDataFactory.EMPTY_STRING, "template", "<init>", "(Lhl/e;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "hashCode", "()I", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "Lhl/e;", "b", "()Lhl/e;", "Ljava/lang/String;", "a", "analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductsConfiguration {

    @NotNull
    private final String template;

    @NotNull
    private final TemplateCustomConfiguration templateCustomConfiguration;

    public ProductsConfiguration(@NotNull TemplateCustomConfiguration templateCustomConfiguration, @NotNull String str) {
        Intrinsics.checkNotNullParameter(templateCustomConfiguration, "templateCustomConfiguration");
        Intrinsics.checkNotNullParameter(str, "template");
        this.templateCustomConfiguration = templateCustomConfiguration;
        this.template = str;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getTemplate() {
        return this.template;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final TemplateCustomConfiguration getTemplateCustomConfiguration() {
        return this.templateCustomConfiguration;
    }

    public boolean equals(@Nullable Object other) {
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

    @NotNull
    public String toString() {
        return "ProductsConfiguration(templateCustomConfiguration=" + this.templateCustomConfiguration + ", template=" + this.template + ")";
    }
}
