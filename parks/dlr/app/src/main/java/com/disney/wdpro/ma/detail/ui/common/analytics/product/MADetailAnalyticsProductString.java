package com.disney.wdpro.ma.detail.ui.common.analytics.product;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0002\u0017\u0018B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\u0003H\u0016J\t\u0010\r\u001a\u00020\u0003HÂ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÂ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÂ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÂ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÂ\u0003JG\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/common/analytics/product/MADetailAnalyticsProductString;", MADetailAnalyticsProductString.EMPTY_PLACE_HOLDER, "productCategory", MADetailAnalyticsProductString.EMPTY_PLACE_HOLDER, "productCode", "numberOfUnits", MADetailAnalyticsProductString.EMPTY_PLACE_HOLDER, "events", MADetailAnalyticsProductString.EMPTY_PLACE_HOLDER, "conversionVars", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/util/List;)V", "toString", "component1", "component2", "component3", "component4", "component5", "copy", "equals", MADetailAnalyticsProductString.EMPTY_PLACE_HOLDER, MADetailCMSLabelInfo.OTHER, "hashCode", "Builder", "Companion", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class MADetailAnalyticsProductString {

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
    private final String productCategory;

    @NotNull
    private final String productCode;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003J\r\u0010\u0010\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/common/analytics/product/MADetailAnalyticsProductString$Builder;", MADetailAnalyticsProductString.EMPTY_PLACE_HOLDER, "productCategory", MADetailAnalyticsProductString.EMPTY_PLACE_HOLDER, "productCode", "numberOfUnits", MADetailAnalyticsProductString.EMPTY_PLACE_HOLDER, "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "events", MADetailAnalyticsProductString.EMPTY_PLACE_HOLDER, "conversionVars", "addEvent", "event", "addConversionVar", "conversionVar", "build", "Lcom/disney/wdpro/ma/detail/ui/common/analytics/product/MADetailAnalyticsProductString;", "build$ma_detail_ui_release", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class Builder {

        @NotNull
        private List<String> conversionVars;

        @NotNull
        private List<String> events;
        private final int numberOfUnits;

        @NotNull
        private final String productCategory;

        @NotNull
        private final String productCode;

        public Builder(@NotNull String str, @NotNull String str2, int i) {
            Intrinsics.checkNotNullParameter(str, "productCategory");
            Intrinsics.checkNotNullParameter(str2, "productCode");
            this.productCategory = str;
            this.productCode = str2;
            this.numberOfUnits = i;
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
        public final MADetailAnalyticsProductString build$ma_detail_ui_release() {
            return new MADetailAnalyticsProductString(this.productCategory, this.productCode, this.numberOfUnits, this.events, this.conversionVars);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u001b\b\u0002\u0010\u000f\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010¢\u0006\u0002\b\u0013H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/common/analytics/product/MADetailAnalyticsProductString$Companion;", MADetailAnalyticsProductString.EMPTY_PLACE_HOLDER, "<init>", "()V", "EMPTY_PLACE_HOLDER", MADetailAnalyticsProductString.EMPTY_PLACE_HOLDER, "EVENT_SEPARATOR", "CONVERSION_VAR_SEPARATOR", "PRODUCT_STRING_COLUMN_SEPARATOR", "createProductString", "Lcom/disney/wdpro/ma/detail/ui/common/analytics/product/MADetailAnalyticsProductString;", "productCategory", "productCode", "numberOfUnits", MADetailAnalyticsProductString.EMPTY_PLACE_HOLDER, "action", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/detail/ui/common/analytics/product/MADetailAnalyticsProductString$Builder;", MADetailAnalyticsProductString.EMPTY_PLACE_HOLDER, "Lkotlin/ExtensionFunctionType;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MADetailAnalyticsProductString createProductString$default(Companion companion, String str, String str2, int i, Function1 function1, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                function1 = null;
            }
            return companion.createProductString(str, str2, i, function1);
        }

        @JvmStatic
        @NotNull
        public final MADetailAnalyticsProductString createProductString(@NotNull String productCategory, @NotNull String productCode, int numberOfUnits, @Nullable Function1<? super Builder, Unit> action) {
            Intrinsics.checkNotNullParameter(productCategory, "productCategory");
            Intrinsics.checkNotNullParameter(productCode, "productCode");
            Builder builder = new Builder(productCategory, productCode, numberOfUnits);
            if (action != null) {
                action.invoke(builder);
            }
            return builder.build$ma_detail_ui_release();
        }

        private Companion() {
        }
    }

    public MADetailAnalyticsProductString(@NotNull String str, @NotNull String str2, int i, @NotNull List<String> list, @NotNull List<String> list2) {
        Intrinsics.checkNotNullParameter(str, "productCategory");
        Intrinsics.checkNotNullParameter(str2, "productCode");
        Intrinsics.checkNotNullParameter(list, "events");
        Intrinsics.checkNotNullParameter(list2, "conversionVars");
        this.productCategory = str;
        this.productCode = str2;
        this.numberOfUnits = i;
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

    private final List<String> component4() {
        return this.events;
    }

    private final List<String> component5() {
        return this.conversionVars;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MADetailAnalyticsProductString copy$default(MADetailAnalyticsProductString mADetailAnalyticsProductString, String str, String str2, int i, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mADetailAnalyticsProductString.productCategory;
        }
        if ((i2 & 2) != 0) {
            str2 = mADetailAnalyticsProductString.productCode;
        }
        if ((i2 & 4) != 0) {
            i = mADetailAnalyticsProductString.numberOfUnits;
        }
        if ((i2 & 8) != 0) {
            list = mADetailAnalyticsProductString.events;
        }
        if ((i2 & 16) != 0) {
            list2 = mADetailAnalyticsProductString.conversionVars;
        }
        List list3 = list2;
        int i3 = i;
        return mADetailAnalyticsProductString.copy(str, str2, i3, list, list3);
    }

    @JvmStatic
    @NotNull
    public static final MADetailAnalyticsProductString createProductString(@NotNull String str, @NotNull String str2, int i, @Nullable Function1<? super Builder, Unit> function1) {
        return INSTANCE.createProductString(str, str2, i, function1);
    }

    @NotNull
    public final MADetailAnalyticsProductString copy(@NotNull String productCategory, @NotNull String productCode, int numberOfUnits, @NotNull List<String> events, @NotNull List<String> conversionVars) {
        Intrinsics.checkNotNullParameter(productCategory, "productCategory");
        Intrinsics.checkNotNullParameter(productCode, "productCode");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(conversionVars, "conversionVars");
        return new MADetailAnalyticsProductString(productCategory, productCode, numberOfUnits, events, conversionVars);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MADetailAnalyticsProductString)) {
            return false;
        }
        MADetailAnalyticsProductString mADetailAnalyticsProductString = (MADetailAnalyticsProductString) other;
        return Intrinsics.areEqual(this.productCategory, mADetailAnalyticsProductString.productCategory) && Intrinsics.areEqual(this.productCode, mADetailAnalyticsProductString.productCode) && this.numberOfUnits == mADetailAnalyticsProductString.numberOfUnits && Intrinsics.areEqual(this.events, mADetailAnalyticsProductString.events) && Intrinsics.areEqual(this.conversionVars, mADetailAnalyticsProductString.conversionVars);
    }

    public int hashCode() {
        return (((((((this.productCategory.hashCode() * 31) + this.productCode.hashCode()) * 31) + Integer.hashCode(this.numberOfUnits)) * 31) + this.events.hashCode()) * 31) + this.conversionVars.hashCode();
    }

    @NotNull
    public String toString() {
        String strJoinToString$default = CollectionsKt.joinToString$default(this.events, "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        String strJoinToString$default2 = CollectionsKt.joinToString$default(this.conversionVars, "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        List listMutableListOf = CollectionsKt.mutableListOf(new String[]{this.productCategory, this.productCode, String.valueOf(this.numberOfUnits)});
        if (strJoinToString$default.length() > 0 || strJoinToString$default2.length() > 0) {
            listMutableListOf.add(EMPTY_PLACE_HOLDER);
            listMutableListOf.add(strJoinToString$default);
        }
        if (strJoinToString$default2.length() > 0) {
            listMutableListOf.add(strJoinToString$default2);
        }
        return CollectionsKt.joinToString$default(listMutableListOf, PRODUCT_STRING_COLUMN_SEPARATOR, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }
}
