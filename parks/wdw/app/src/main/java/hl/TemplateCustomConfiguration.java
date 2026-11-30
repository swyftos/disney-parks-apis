package hl;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: hl.e, reason: from toString */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lhl/e;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "masterKey", "productsSeparator", "dataSeparator", ResidentOffersDataFactory.EMPTY_STRING, "Lhl/a;", "dynamicDataConfiguration", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "hashCode", "()I", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "d", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TemplateCustomConfiguration {

    @NotNull
    private final String dataSeparator;

    @NotNull
    private final List<DynamicDataConfiguration> dynamicDataConfiguration;

    @NotNull
    private final String masterKey;

    @NotNull
    private final String productsSeparator;

    public TemplateCustomConfiguration(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<DynamicDataConfiguration> list) {
        Intrinsics.checkNotNullParameter(str, "masterKey");
        Intrinsics.checkNotNullParameter(str2, "productsSeparator");
        Intrinsics.checkNotNullParameter(str3, "dataSeparator");
        Intrinsics.checkNotNullParameter(list, "dynamicDataConfiguration");
        this.masterKey = str;
        this.productsSeparator = str2;
        this.dataSeparator = str3;
        this.dynamicDataConfiguration = list;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDataSeparator() {
        return this.dataSeparator;
    }

    @NotNull
    public final List<DynamicDataConfiguration> b() {
        return this.dynamicDataConfiguration;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getMasterKey() {
        return this.masterKey;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getProductsSeparator() {
        return this.productsSeparator;
    }

    public boolean equals(@Nullable Object other) {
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

    @NotNull
    public String toString() {
        return "TemplateCustomConfiguration(masterKey=" + this.masterKey + ", productsSeparator=" + this.productsSeparator + ", dataSeparator=" + this.dataSeparator + ", dynamicDataConfiguration=" + this.dynamicDataConfiguration + ")";
    }
}
