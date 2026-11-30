package aq;

import com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.Currency;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: aq.d, reason: from toString */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001fB;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Laq/d;", "", "", AnalyticsAttribute.UUID_ATTRIBUTE, "parentUuid", "", "quantity", "Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/d;", "unitPrice", "", "hasAlcohol", "Laq/d$a;", AnalyticsAttribute.TYPE_ATTRIBUTE, "<init>", "(Ljava/lang/String;Ljava/lang/String;ILcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/d;Ljava/lang/Boolean;Laq/d$a;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "f", "b", "I", "c", "Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/d;", "e", "()Lcom/disney/wdpro/fnb/commons/analytics/mobileorder/utils/d;", "Ljava/lang/Boolean;", "a", "()Ljava/lang/Boolean;", "setHasAlcohol", "(Ljava/lang/Boolean;)V", "Laq/d$a;", "d", "()Laq/d$a;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AnalyticsProduct {
    public static final int $stable = 8;

    @Nullable
    private Boolean hasAlcohol;

    @Nullable
    private final String parentUuid;
    private final int quantity;

    @NotNull
    private final a type;

    @NotNull
    private final Currency unitPrice;

    @NotNull
    private final String uuid;

    /* JADX INFO: renamed from: aq.d$a */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Laq/d$a;", "", "<init>", "(Ljava/lang/String;I)V", "Regular", "Featured", "RequiredAddOn", "CustomAddOn", "InlineUpsell", "CartUpsell", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum a {
        Regular,
        Featured,
        RequiredAddOn,
        CustomAddOn,
        InlineUpsell,
        CartUpsell;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    public AnalyticsProduct(@NotNull String str, @Nullable String str2, int i, @NotNull Currency currency, @Nullable Boolean bool, @NotNull a aVar) {
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.UUID_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(currency, "unitPrice");
        Intrinsics.checkNotNullParameter(aVar, AnalyticsAttribute.TYPE_ATTRIBUTE);
        this.uuid = str;
        this.parentUuid = str2;
        this.quantity = i;
        this.unitPrice = currency;
        this.hasAlcohol = bool;
        this.type = aVar;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getHasAlcohol() {
        return this.hasAlcohol;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getParentUuid() {
        return this.parentUuid;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final a getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final Currency getUnitPrice() {
        return this.unitPrice;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsProduct)) {
            return false;
        }
        AnalyticsProduct analyticsProduct = (AnalyticsProduct) other;
        return Intrinsics.areEqual(this.uuid, analyticsProduct.uuid) && Intrinsics.areEqual(this.parentUuid, analyticsProduct.parentUuid) && this.quantity == analyticsProduct.quantity && Intrinsics.areEqual(this.unitPrice, analyticsProduct.unitPrice) && Intrinsics.areEqual(this.hasAlcohol, analyticsProduct.hasAlcohol) && this.type == analyticsProduct.type;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        int iHashCode = this.uuid.hashCode() * 31;
        String str = this.parentUuid;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.quantity)) * 31) + this.unitPrice.hashCode()) * 31;
        Boolean bool = this.hasAlcohol;
        return ((iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "AnalyticsProduct(uuid=" + this.uuid + ", parentUuid=" + this.parentUuid + ", quantity=" + this.quantity + ", unitPrice=" + this.unitPrice + ", hasAlcohol=" + this.hasAlcohol + ", type=" + this.type + ")";
    }
}
