package com.disney.wdpro.mmdp.common.analytics.product;

import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0080\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eBC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0006\u0010\u000e\u001a\u00020\u0000H\u0086\u0002J\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00000\u000fH\u0086\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\t\u0010\u0012\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÂ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÂ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÂ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÂ\u0003JQ\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/mmdp/common/analytics/product/MmdpAnalyticsProductString;", MmdpAnalyticsProductString.EMPTY_PLACE_HOLDER, "productCategory", MmdpAnalyticsProductString.EMPTY_PLACE_HOLDER, "productCode", "numberOfUnits", MmdpAnalyticsProductString.EMPTY_PLACE_HOLDER, "price", "events", MmdpAnalyticsProductString.EMPTY_PLACE_HOLDER, "conversionVars", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;Ljava/util/List;)V", "plus", "otherAnalyticsProductString", MmdpAnalyticsProductString.EMPTY_PLACE_HOLDER, "listOfProductStrings", "toString", "component1", "component2", "component3", "component4", "component5", "component6", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", MmdpAnalyticsProductString.EMPTY_PLACE_HOLDER, "other", "hashCode", "Builder", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpAnalyticsProductString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpAnalyticsProductString.kt\ncom/disney/wdpro/mmdp/common/analytics/product/MmdpAnalyticsProductString\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,135:1\n1#2:136\n*E\n"})
public final /* data */ class MmdpAnalyticsProductString {

    @NotNull
    private static final String CONVERSION_VAR_SEPARATOR = "|";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String EMPTY_PLACE_HOLDER = "";

    @NotNull
    private static final String EVENT_SEPARATOR = "|";

    @NotNull
    private static final String PRODUCT_STRING_COLUMN_SEPARATOR = ";";

    @NotNull
    private final List<String> conversionVars;

    @NotNull
    private final List<String> events;
    private final int numberOfUnits;

    @NotNull
    private final String price;

    @NotNull
    private final String productCategory;

    @NotNull
    private final String productCode;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003J\r\u0010\u0011\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/mmdp/common/analytics/product/MmdpAnalyticsProductString$Builder;", MmdpAnalyticsProductString.EMPTY_PLACE_HOLDER, "productCategory", MmdpAnalyticsProductString.EMPTY_PLACE_HOLDER, "productCode", "numberOfUnits", MmdpAnalyticsProductString.EMPTY_PLACE_HOLDER, "price", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "events", MmdpAnalyticsProductString.EMPTY_PLACE_HOLDER, "conversionVars", "addEvent", "event", "addConversionVar", "conversionVar", "build", "Lcom/disney/wdpro/mmdp/common/analytics/product/MmdpAnalyticsProductString;", "build$mmdp_lib_release", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {

        @NotNull
        private List<String> conversionVars;

        @NotNull
        private List<String> events;
        private final int numberOfUnits;

        @NotNull
        private final String price;

        @NotNull
        private final String productCategory;

        @NotNull
        private final String productCode;

        public Builder(@NotNull String str, @NotNull String str2, int i, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "productCategory");
            Intrinsics.checkNotNullParameter(str2, "productCode");
            Intrinsics.checkNotNullParameter(str3, "price");
            this.productCategory = str;
            this.productCode = str2;
            this.numberOfUnits = i;
            this.price = str3;
            this.events = new ArrayList();
            this.conversionVars = new ArrayList();
        }

        @NotNull
        public final Builder addConversionVar(@NotNull String conversionVar) {
            Intrinsics.checkNotNullParameter(conversionVar, "conversionVar");
            this.conversionVars.add(conversionVar);
            return this;
        }

        @NotNull
        public final Builder addEvent(@NotNull String event) {
            Intrinsics.checkNotNullParameter(event, "event");
            this.events.add(event);
            return this;
        }

        @NotNull
        public final MmdpAnalyticsProductString build$mmdp_lib_release() {
            return new MmdpAnalyticsProductString(this.productCategory, this.productCode, this.numberOfUnits, this.price, this.events, this.conversionVars);
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00052\u001b\b\u0002\u0010\u0010\u001a\u0015\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0011¢\u0006\u0002\b\u0014H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/mmdp/common/analytics/product/MmdpAnalyticsProductString$Companion;", MmdpAnalyticsProductString.EMPTY_PLACE_HOLDER, "<init>", "()V", "EMPTY_PLACE_HOLDER", MmdpAnalyticsProductString.EMPTY_PLACE_HOLDER, "EVENT_SEPARATOR", "CONVERSION_VAR_SEPARATOR", "PRODUCT_STRING_COLUMN_SEPARATOR", "createProductString", "Lcom/disney/wdpro/mmdp/common/analytics/product/MmdpAnalyticsProductString;", "productCategory", "productCode", "numberOfUnits", MmdpAnalyticsProductString.EMPTY_PLACE_HOLDER, "price", "action", "Lkotlin/Function1;", "Lcom/disney/wdpro/mmdp/common/analytics/product/MmdpAnalyticsProductString$Builder;", MmdpAnalyticsProductString.EMPTY_PLACE_HOLDER, "Lkotlin/ExtensionFunctionType;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MmdpAnalyticsProductString createProductString$default(Companion companion, String str, String str2, int i, String str3, Function1 function1, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                str3 = "0.00";
            }
            String str4 = str3;
            if ((i2 & 16) != 0) {
                function1 = null;
            }
            return companion.createProductString(str, str2, i, str4, function1);
        }

        @JvmStatic
        @NotNull
        public final MmdpAnalyticsProductString createProductString(@NotNull String productCategory, @NotNull String productCode, int numberOfUnits, @NotNull String price, @Nullable Function1<? super Builder, Unit> action) {
            Intrinsics.checkNotNullParameter(productCategory, "productCategory");
            Intrinsics.checkNotNullParameter(productCode, "productCode");
            Intrinsics.checkNotNullParameter(price, "price");
            Builder builder = new Builder(productCategory, productCode, numberOfUnits, price);
            if (action != null) {
                action.invoke(builder);
            }
            return builder.build$mmdp_lib_release();
        }

        private Companion() {
        }
    }

    public MmdpAnalyticsProductString(@NotNull String str, @NotNull String str2, int i, @NotNull String str3, @NotNull List<String> list, @NotNull List<String> list2) {
        Intrinsics.checkNotNullParameter(str, "productCategory");
        Intrinsics.checkNotNullParameter(str2, "productCode");
        Intrinsics.checkNotNullParameter(str3, "price");
        Intrinsics.checkNotNullParameter(list, "events");
        Intrinsics.checkNotNullParameter(list2, "conversionVars");
        this.productCategory = str;
        this.productCode = str2;
        this.numberOfUnits = i;
        this.price = str3;
        this.events = list;
        this.conversionVars = list2;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getProductCategory() {
        return this.productCategory;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getProductCode() {
        return this.productCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final int getNumberOfUnits() {
        return this.numberOfUnits;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final String getPrice() {
        return this.price;
    }

    private final List<String> component5() {
        return this.events;
    }

    private final List<String> component6() {
        return this.conversionVars;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MmdpAnalyticsProductString copy$default(MmdpAnalyticsProductString mmdpAnalyticsProductString, String str, String str2, int i, String str3, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mmdpAnalyticsProductString.productCategory;
        }
        if ((i2 & 2) != 0) {
            str2 = mmdpAnalyticsProductString.productCode;
        }
        if ((i2 & 4) != 0) {
            i = mmdpAnalyticsProductString.numberOfUnits;
        }
        if ((i2 & 8) != 0) {
            str3 = mmdpAnalyticsProductString.price;
        }
        if ((i2 & 16) != 0) {
            list = mmdpAnalyticsProductString.events;
        }
        if ((i2 & 32) != 0) {
            list2 = mmdpAnalyticsProductString.conversionVars;
        }
        List list3 = list;
        List list4 = list2;
        return mmdpAnalyticsProductString.copy(str, str2, i, str3, list3, list4);
    }

    @JvmStatic
    @NotNull
    public static final MmdpAnalyticsProductString createProductString(@NotNull String str, @NotNull String str2, int i, @NotNull String str3, @Nullable Function1<? super Builder, Unit> function1) {
        return INSTANCE.createProductString(str, str2, i, str3, function1);
    }

    @NotNull
    public final MmdpAnalyticsProductString copy(@NotNull String productCategory, @NotNull String productCode, int numberOfUnits, @NotNull String price, @NotNull List<String> events, @NotNull List<String> conversionVars) {
        Intrinsics.checkNotNullParameter(productCategory, "productCategory");
        Intrinsics.checkNotNullParameter(productCode, "productCode");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(conversionVars, "conversionVars");
        return new MmdpAnalyticsProductString(productCategory, productCode, numberOfUnits, price, events, conversionVars);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpAnalyticsProductString)) {
            return false;
        }
        MmdpAnalyticsProductString mmdpAnalyticsProductString = (MmdpAnalyticsProductString) other;
        return Intrinsics.areEqual(this.productCategory, mmdpAnalyticsProductString.productCategory) && Intrinsics.areEqual(this.productCode, mmdpAnalyticsProductString.productCode) && this.numberOfUnits == mmdpAnalyticsProductString.numberOfUnits && Intrinsics.areEqual(this.price, mmdpAnalyticsProductString.price) && Intrinsics.areEqual(this.events, mmdpAnalyticsProductString.events) && Intrinsics.areEqual(this.conversionVars, mmdpAnalyticsProductString.conversionVars);
    }

    public int hashCode() {
        return (((((((((this.productCategory.hashCode() * 31) + this.productCode.hashCode()) * 31) + Integer.hashCode(this.numberOfUnits)) * 31) + this.price.hashCode()) * 31) + this.events.hashCode()) * 31) + this.conversionVars.hashCode();
    }

    @NotNull
    public final List<MmdpAnalyticsProductString> plus(@NotNull MmdpAnalyticsProductString otherAnalyticsProductString) {
        Intrinsics.checkNotNullParameter(otherAnalyticsProductString, "otherAnalyticsProductString");
        return CollectionsKt.mutableListOf(new MmdpAnalyticsProductString[]{this, otherAnalyticsProductString});
    }

    @NotNull
    public String toString() {
        String strJoinToString$default = CollectionsKt.joinToString$default(this.events, "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        String strJoinToString$default2 = CollectionsKt.joinToString$default(this.conversionVars, "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        List listMutableListOf = CollectionsKt.mutableListOf(new String[]{this.productCategory, this.productCode, String.valueOf(this.numberOfUnits), this.price});
        if (strJoinToString$default.length() > 0 || strJoinToString$default2.length() > 0) {
            listMutableListOf.add(EMPTY_PLACE_HOLDER);
            listMutableListOf.add(strJoinToString$default);
        }
        if (strJoinToString$default2.length() > 0) {
            listMutableListOf.add(strJoinToString$default2);
        }
        return CollectionsKt.joinToString$default(listMutableListOf, PRODUCT_STRING_COLUMN_SEPARATOR, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @NotNull
    public final List<MmdpAnalyticsProductString> plus(@NotNull List<MmdpAnalyticsProductString> listOfProductStrings) {
        Intrinsics.checkNotNullParameter(listOfProductStrings, "listOfProductStrings");
        listOfProductStrings.add(this);
        return listOfProductStrings;
    }
}
