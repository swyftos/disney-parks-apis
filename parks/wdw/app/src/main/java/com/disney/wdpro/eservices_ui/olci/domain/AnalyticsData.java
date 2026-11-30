package com.disney.wdpro.eservices_ui.olci.domain;

import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0097\b\u0018\u0000 -2\u00020\u0001:\u0002,-B[\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fB\u0011\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u000e\u0010\u0012J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jo\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010(\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0007HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\b\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0016\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0016\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0016\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014¨\u0006."}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData;", "", "resortName", "", "isOlciCompleted", "", "bookingWindow", "", "lengthOfStay", "confirmationNumber", "bookingDate", "oneSourceId", "pageKey", "productKey", "<init>", "(Ljava/lang/String;ZIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "builder", "Lcom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData$Builder;", "(Lcom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData$Builder;)V", "getResortName", "()Ljava/lang/String;", "()Z", "getBookingWindow", "()I", "getLengthOfStay", "getConfirmationNumber", "getBookingDate", "getOneSourceId", "getPageKey", "getProductKey", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "Builder", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class AnalyticsData {
    public static final int $stable = 0;

    @NotNull
    private static final String ADM_CODE = "admCode";
    private static final int NUMBER_OF_RESERVATIONS = 1;

    @NotNull
    private static final String OLCI_PRICE = "0.00";

    @NotNull
    private static final String OLCI_STATUS_COMPLETED = "COMPLETED";

    @NotNull
    private static final String PACKAGE_CODE = "packageCode";

    @NotNull
    private static final String PRODUCT_KEY_START = "res";

    @NotNull
    private static final String SYMBOL_COLON = ":";

    @NotNull
    private static final String SYMBOL_SEMI_COLON = ";";

    @Nullable
    private final String bookingDate;
    private final int bookingWindow;

    @Nullable
    private final String confirmationNumber;
    private final boolean isOlciCompleted;
    private final int lengthOfStay;

    @Nullable
    private final String oneSourceId;

    @Nullable
    private final String pageKey;

    @Nullable
    private final String productKey;

    @Nullable
    private final String resortName;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010*\u001a\u00020+J\u000e\u0010,\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010-\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003J\u000e\u0010.\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0016J\r\u0010\"\u001a\u00020\u0003H\u0003¢\u0006\u0002\b/R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\r\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\rR\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010\u0010R\u001c\u0010!\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\r\"\u0004\b#\u0010\u0010R\u001a\u0010$\u001a\u00020%X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u00060"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData$Builder;", "", "resortName", "", "olciEligibilityStatus", "oneSourceId", "confirmationNumber", "facilityId", "roomTypeCode", "pageKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getResortName", "()Ljava/lang/String;", "getOneSourceId", "setOneSourceId", "(Ljava/lang/String;)V", "getConfirmationNumber", "getFacilityId", "getRoomTypeCode", "getPageKey", "bookingWindow", "", "getBookingWindow", "()I", "setBookingWindow", "(I)V", "lengthOfStay", "getLengthOfStay", "setLengthOfStay", "bookingDate", "getBookingDate", "setBookingDate", "productKey", "getProductKey", "setProductKey", "olciCompleted", "", "getOlciCompleted$resort_olci_release", "()Z", "setOlciCompleted$resort_olci_release", "(Z)V", "build", "Lcom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData;", "withBookingWindow", "withBookingDate", "withLengthOfStay", "getProductKey1", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAnalyticsData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsData.kt\ncom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData$Builder\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,95:1\n37#2,2:96\n*S KotlinDebug\n*F\n+ 1 AnalyticsData.kt\ncom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData$Builder\n*L\n47#1:96,2\n*E\n"})
    public static final class Builder {
        public static final int $stable = 8;

        @Nullable
        private String bookingDate;
        private int bookingWindow;

        @NotNull
        private final String confirmationNumber;

        @NotNull
        private final String facilityId;
        private int lengthOfStay;
        private boolean olciCompleted;

        @NotNull
        private final String olciEligibilityStatus;

        @NotNull
        private String oneSourceId;

        @Nullable
        private final String pageKey;

        @Nullable
        private String productKey;

        @NotNull
        private final String resortName;

        @Nullable
        private final String roomTypeCode;

        public Builder(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Nullable String str6, @Nullable String str7) {
            Intrinsics.checkNotNullParameter(str, "resortName");
            Intrinsics.checkNotNullParameter(str2, "olciEligibilityStatus");
            Intrinsics.checkNotNullParameter(str3, "oneSourceId");
            Intrinsics.checkNotNullParameter(str4, "confirmationNumber");
            Intrinsics.checkNotNullParameter(str5, "facilityId");
            this.resortName = str;
            this.olciEligibilityStatus = str2;
            this.oneSourceId = str3;
            this.confirmationNumber = str4;
            this.facilityId = str5;
            this.roomTypeCode = str6;
            this.pageKey = str7;
        }

        @JvmName(name = "getProductKey1")
        private final String getProductKey1() {
            String str = AnalyticsData.PRODUCT_KEY_START + AnalyticsData.SYMBOL_SEMI_COLON + AnalyticsData.PACKAGE_CODE + AnalyticsData.SYMBOL_COLON + this.facilityId + AnalyticsData.SYMBOL_COLON + this.roomTypeCode + AnalyticsData.SYMBOL_COLON + AnalyticsData.ADM_CODE + AnalyticsData.SYMBOL_SEMI_COLON + 1 + AnalyticsData.SYMBOL_SEMI_COLON + AnalyticsData.OLCI_PRICE;
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            return str;
        }

        @NotNull
        public final AnalyticsData build() {
            if (this.oneSourceId.length() > 0) {
                this.oneSourceId = ((String[]) new Regex(AnalyticsData.SYMBOL_SEMI_COLON).split(this.oneSourceId, 0).toArray(new String[0]))[0];
            }
            this.olciCompleted = Intrinsics.areEqual("COMPLETED", this.olciEligibilityStatus);
            this.productKey = getProductKey1();
            return new AnalyticsData(this);
        }

        @Nullable
        public final String getBookingDate() {
            return this.bookingDate;
        }

        public final int getBookingWindow() {
            return this.bookingWindow;
        }

        @NotNull
        public final String getConfirmationNumber() {
            return this.confirmationNumber;
        }

        @NotNull
        public final String getFacilityId() {
            return this.facilityId;
        }

        public final int getLengthOfStay() {
            return this.lengthOfStay;
        }

        /* JADX INFO: renamed from: getOlciCompleted$resort_olci_release, reason: from getter */
        public final boolean getOlciCompleted() {
            return this.olciCompleted;
        }

        @NotNull
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @Nullable
        public final String getPageKey() {
            return this.pageKey;
        }

        @Nullable
        public final String getProductKey() {
            return this.productKey;
        }

        @NotNull
        public final String getResortName() {
            return this.resortName;
        }

        @Nullable
        public final String getRoomTypeCode() {
            return this.roomTypeCode;
        }

        public final void setBookingDate(@Nullable String str) {
            this.bookingDate = str;
        }

        public final void setBookingWindow(int i) {
            this.bookingWindow = i;
        }

        public final void setLengthOfStay(int i) {
            this.lengthOfStay = i;
        }

        public final void setOlciCompleted$resort_olci_release(boolean z) {
            this.olciCompleted = z;
        }

        public final void setOneSourceId(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.oneSourceId = str;
        }

        public final void setProductKey(@Nullable String str) {
            this.productKey = str;
        }

        @NotNull
        public final Builder withBookingDate(@Nullable String bookingDate) {
            this.bookingDate = bookingDate;
            return this;
        }

        @NotNull
        public final Builder withBookingWindow(int bookingWindow) {
            this.bookingWindow = bookingWindow;
            return this;
        }

        @NotNull
        public final Builder withLengthOfStay(int lengthOfStay) {
            this.lengthOfStay = lengthOfStay;
            return this;
        }
    }

    public AnalyticsData(@Nullable String str, boolean z, int i, int i2, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this.resortName = str;
        this.isOlciCompleted = z;
        this.bookingWindow = i;
        this.lengthOfStay = i2;
        this.confirmationNumber = str2;
        this.bookingDate = str3;
        this.oneSourceId = str4;
        this.pageKey = str5;
        this.productKey = str6;
    }

    public static /* synthetic */ AnalyticsData copy$default(AnalyticsData analyticsData, String str, boolean z, int i, int i2, String str2, String str3, String str4, String str5, String str6, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i3 & 1) != 0) {
            str = analyticsData.getResortName();
        }
        if ((i3 & 2) != 0) {
            z = analyticsData.getIsOlciCompleted();
        }
        if ((i3 & 4) != 0) {
            i = analyticsData.getBookingWindow();
        }
        if ((i3 & 8) != 0) {
            i2 = analyticsData.getLengthOfStay();
        }
        if ((i3 & 16) != 0) {
            str2 = analyticsData.getConfirmationNumber();
        }
        if ((i3 & 32) != 0) {
            str3 = analyticsData.getBookingDate();
        }
        if ((i3 & 64) != 0) {
            str4 = analyticsData.getOneSourceId();
        }
        if ((i3 & Gestures.TYPE_LONG_PRESS) != 0) {
            str5 = analyticsData.getPageKey();
        }
        if ((i3 & 256) != 0) {
            str6 = analyticsData.getProductKey();
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str3;
        String str10 = str4;
        String str11 = str2;
        int i4 = i;
        return analyticsData.copy(str, z, i4, i2, str11, str9, str10, str7, str8);
    }

    @Nullable
    public final String component1() {
        return getResortName();
    }

    public final boolean component2() {
        return getIsOlciCompleted();
    }

    public final int component3() {
        return getBookingWindow();
    }

    public final int component4() {
        return getLengthOfStay();
    }

    @Nullable
    public final String component5() {
        return getConfirmationNumber();
    }

    @Nullable
    public final String component6() {
        return getBookingDate();
    }

    @Nullable
    public final String component7() {
        return getOneSourceId();
    }

    @Nullable
    public final String component8() {
        return getPageKey();
    }

    @Nullable
    public final String component9() {
        return getProductKey();
    }

    @NotNull
    public final AnalyticsData copy(@Nullable String resortName, boolean isOlciCompleted, int bookingWindow, int lengthOfStay, @Nullable String confirmationNumber, @Nullable String bookingDate, @Nullable String oneSourceId, @Nullable String pageKey, @Nullable String productKey) {
        return new AnalyticsData(resortName, isOlciCompleted, bookingWindow, lengthOfStay, confirmationNumber, bookingDate, oneSourceId, pageKey, productKey);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsData)) {
            return false;
        }
        AnalyticsData analyticsData = (AnalyticsData) other;
        return Intrinsics.areEqual(getResortName(), analyticsData.getResortName()) && getIsOlciCompleted() == analyticsData.getIsOlciCompleted() && getBookingWindow() == analyticsData.getBookingWindow() && getLengthOfStay() == analyticsData.getLengthOfStay() && Intrinsics.areEqual(getConfirmationNumber(), analyticsData.getConfirmationNumber()) && Intrinsics.areEqual(getBookingDate(), analyticsData.getBookingDate()) && Intrinsics.areEqual(getOneSourceId(), analyticsData.getOneSourceId()) && Intrinsics.areEqual(getPageKey(), analyticsData.getPageKey()) && Intrinsics.areEqual(getProductKey(), analyticsData.getProductKey());
    }

    @Nullable
    public String getBookingDate() {
        return this.bookingDate;
    }

    public int getBookingWindow() {
        return this.bookingWindow;
    }

    @Nullable
    public String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    public int getLengthOfStay() {
        return this.lengthOfStay;
    }

    @Nullable
    public String getOneSourceId() {
        return this.oneSourceId;
    }

    @Nullable
    public String getPageKey() {
        return this.pageKey;
    }

    @Nullable
    public String getProductKey() {
        return this.productKey;
    }

    @Nullable
    public String getResortName() {
        return this.resortName;
    }

    public int hashCode() {
        return ((((((((((((((((getResortName() == null ? 0 : getResortName().hashCode()) * 31) + Boolean.hashCode(getIsOlciCompleted())) * 31) + Integer.hashCode(getBookingWindow())) * 31) + Integer.hashCode(getLengthOfStay())) * 31) + (getConfirmationNumber() == null ? 0 : getConfirmationNumber().hashCode())) * 31) + (getBookingDate() == null ? 0 : getBookingDate().hashCode())) * 31) + (getOneSourceId() == null ? 0 : getOneSourceId().hashCode())) * 31) + (getPageKey() == null ? 0 : getPageKey().hashCode())) * 31) + (getProductKey() != null ? getProductKey().hashCode() : 0);
    }

    /* JADX INFO: renamed from: isOlciCompleted, reason: from getter */
    public boolean getIsOlciCompleted() {
        return this.isOlciCompleted;
    }

    @NotNull
    public String toString() {
        return "AnalyticsData(resortName=" + getResortName() + ", isOlciCompleted=" + getIsOlciCompleted() + ", bookingWindow=" + getBookingWindow() + ", lengthOfStay=" + getLengthOfStay() + ", confirmationNumber=" + getConfirmationNumber() + ", bookingDate=" + getBookingDate() + ", oneSourceId=" + getOneSourceId() + ", pageKey=" + getPageKey() + ", productKey=" + getProductKey() + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnalyticsData(@NotNull Builder builder) {
        this(builder.getResortName(), builder.getOlciCompleted(), builder.getBookingWindow(), builder.getLengthOfStay(), builder.getConfirmationNumber(), builder.getBookingDate(), builder.getOneSourceId(), builder.getPageKey(), builder.getProductKey());
        Intrinsics.checkNotNullParameter(builder, "builder");
    }
}
