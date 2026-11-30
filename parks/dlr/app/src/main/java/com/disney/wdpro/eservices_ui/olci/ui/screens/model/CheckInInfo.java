package com.disney.wdpro.eservices_ui.olci.ui.screens.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u000b\f\r\u000e\u000f\u0010\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n\u0082\u0001\u0007\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo;", "", "<init>", "()V", "isCompleted", "", "()Ljava/lang/Boolean;", "contentType", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;", "getContentType", "()Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;", "CheckInReservationInfo", "CheckInAddressInfo", "CheckInCreditCard", "CheckInPinInfo", "CheckInMessaging", "CheckInOptionals", "CheckInArrivalTime", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInAddressInfo;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInArrivalTime;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInCreditCard;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInMessaging;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInOptionals;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInPinInfo;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInReservationInfo;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class CheckInInfo {
    public static final int $stable = 0;

    public /* synthetic */ CheckInInfo(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract CheckInInfoContentType getContentType();

    @Nullable
    public abstract Boolean isCompleted();

    private CheckInInfo() {
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J:\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0002\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInArrivalTime;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo;", "isCompleted", "", "contentType", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;", "arrivalTime", "", "showArrivalTime", "<init>", "(Ljava/lang/Boolean;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;Ljava/lang/String;Z)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getContentType", "()Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;", "getArrivalTime", "()Ljava/lang/String;", "getShowArrivalTime", "()Z", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;Ljava/lang/String;Z)Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInArrivalTime;", "equals", "other", "", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CheckInArrivalTime extends CheckInInfo {
        public static final int $stable = 0;

        @Nullable
        private final String arrivalTime;

        @NotNull
        private final CheckInInfoContentType contentType;

        @Nullable
        private final Boolean isCompleted;
        private final boolean showArrivalTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckInArrivalTime(@Nullable Boolean bool, @NotNull CheckInInfoContentType checkInInfoContentType, @Nullable String str, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(checkInInfoContentType, "contentType");
            this.isCompleted = bool;
            this.contentType = checkInInfoContentType;
            this.arrivalTime = str;
            this.showArrivalTime = z;
        }

        public static /* synthetic */ CheckInArrivalTime copy$default(CheckInArrivalTime checkInArrivalTime, Boolean bool, CheckInInfoContentType checkInInfoContentType, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = checkInArrivalTime.isCompleted;
            }
            if ((i & 2) != 0) {
                checkInInfoContentType = checkInArrivalTime.contentType;
            }
            if ((i & 4) != 0) {
                str = checkInArrivalTime.arrivalTime;
            }
            if ((i & 8) != 0) {
                z = checkInArrivalTime.showArrivalTime;
            }
            return checkInArrivalTime.copy(bool, checkInInfoContentType, str, z);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getIsCompleted() {
            return this.isCompleted;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CheckInInfoContentType getContentType() {
            return this.contentType;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getArrivalTime() {
            return this.arrivalTime;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getShowArrivalTime() {
            return this.showArrivalTime;
        }

        @NotNull
        public final CheckInArrivalTime copy(@Nullable Boolean isCompleted, @NotNull CheckInInfoContentType contentType, @Nullable String arrivalTime, boolean showArrivalTime) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            return new CheckInArrivalTime(isCompleted, contentType, arrivalTime, showArrivalTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckInArrivalTime)) {
                return false;
            }
            CheckInArrivalTime checkInArrivalTime = (CheckInArrivalTime) other;
            return Intrinsics.areEqual(this.isCompleted, checkInArrivalTime.isCompleted) && this.contentType == checkInArrivalTime.contentType && Intrinsics.areEqual(this.arrivalTime, checkInArrivalTime.arrivalTime) && this.showArrivalTime == checkInArrivalTime.showArrivalTime;
        }

        @Nullable
        public final String getArrivalTime() {
            return this.arrivalTime;
        }

        @Override // com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInInfo
        @NotNull
        public CheckInInfoContentType getContentType() {
            return this.contentType;
        }

        public final boolean getShowArrivalTime() {
            return this.showArrivalTime;
        }

        public int hashCode() {
            Boolean bool = this.isCompleted;
            int iHashCode = (((bool == null ? 0 : bool.hashCode()) * 31) + this.contentType.hashCode()) * 31;
            String str = this.arrivalTime;
            return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.showArrivalTime);
        }

        @Override // com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInInfo
        @Nullable
        public Boolean isCompleted() {
            return this.isCompleted;
        }

        @NotNull
        public String toString() {
            return "CheckInArrivalTime(isCompleted=" + this.isCompleted + ", contentType=" + this.contentType + ", arrivalTime=" + this.arrivalTime + ", showArrivalTime=" + this.showArrivalTime + ")";
        }

        public /* synthetic */ CheckInArrivalTime(Boolean bool, CheckInInfoContentType checkInInfoContentType, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(bool, (i & 2) != 0 ? CheckInInfoContentType.ArrivalTime : checkInInfoContentType, str, (i & 8) != 0 ? false : z);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J<\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0002\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInCreditCard;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo;", "isCompleted", "", "contentType", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;", "creditCardNumber", "", "creditCardType", "<init>", "(Ljava/lang/Boolean;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;Ljava/lang/String;Ljava/lang/String;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getContentType", "()Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;", "getCreditCardNumber", "()Ljava/lang/String;", "getCreditCardType", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInCreditCard;", "equals", "other", "", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CheckInCreditCard extends CheckInInfo {
        public static final int $stable = 0;

        @NotNull
        private final CheckInInfoContentType contentType;

        @Nullable
        private final String creditCardNumber;

        @Nullable
        private final String creditCardType;

        @Nullable
        private final Boolean isCompleted;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckInCreditCard(@Nullable Boolean bool, @NotNull CheckInInfoContentType checkInInfoContentType, @Nullable String str, @Nullable String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(checkInInfoContentType, "contentType");
            this.isCompleted = bool;
            this.contentType = checkInInfoContentType;
            this.creditCardNumber = str;
            this.creditCardType = str2;
        }

        public static /* synthetic */ CheckInCreditCard copy$default(CheckInCreditCard checkInCreditCard, Boolean bool, CheckInInfoContentType checkInInfoContentType, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = checkInCreditCard.isCompleted;
            }
            if ((i & 2) != 0) {
                checkInInfoContentType = checkInCreditCard.contentType;
            }
            if ((i & 4) != 0) {
                str = checkInCreditCard.creditCardNumber;
            }
            if ((i & 8) != 0) {
                str2 = checkInCreditCard.creditCardType;
            }
            return checkInCreditCard.copy(bool, checkInInfoContentType, str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getIsCompleted() {
            return this.isCompleted;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CheckInInfoContentType getContentType() {
            return this.contentType;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCreditCardNumber() {
            return this.creditCardNumber;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCreditCardType() {
            return this.creditCardType;
        }

        @NotNull
        public final CheckInCreditCard copy(@Nullable Boolean isCompleted, @NotNull CheckInInfoContentType contentType, @Nullable String creditCardNumber, @Nullable String creditCardType) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            return new CheckInCreditCard(isCompleted, contentType, creditCardNumber, creditCardType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckInCreditCard)) {
                return false;
            }
            CheckInCreditCard checkInCreditCard = (CheckInCreditCard) other;
            return Intrinsics.areEqual(this.isCompleted, checkInCreditCard.isCompleted) && this.contentType == checkInCreditCard.contentType && Intrinsics.areEqual(this.creditCardNumber, checkInCreditCard.creditCardNumber) && Intrinsics.areEqual(this.creditCardType, checkInCreditCard.creditCardType);
        }

        @Override // com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInInfo
        @NotNull
        public CheckInInfoContentType getContentType() {
            return this.contentType;
        }

        @Nullable
        public final String getCreditCardNumber() {
            return this.creditCardNumber;
        }

        @Nullable
        public final String getCreditCardType() {
            return this.creditCardType;
        }

        public int hashCode() {
            Boolean bool = this.isCompleted;
            int iHashCode = (((bool == null ? 0 : bool.hashCode()) * 31) + this.contentType.hashCode()) * 31;
            String str = this.creditCardNumber;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.creditCardType;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @Override // com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInInfo
        @Nullable
        public Boolean isCompleted() {
            return this.isCompleted;
        }

        @NotNull
        public String toString() {
            return "CheckInCreditCard(isCompleted=" + this.isCompleted + ", contentType=" + this.contentType + ", creditCardNumber=" + this.creditCardNumber + ", creditCardType=" + this.creditCardType + ")";
        }

        public /* synthetic */ CheckInCreditCard(Boolean bool, CheckInInfoContentType checkInInfoContentType, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(bool, (i & 2) != 0 ? CheckInInfoContentType.CreditCard : checkInInfoContentType, str, str2);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J8\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0002\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInMessaging;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo;", "isCompleted", "", "contentType", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;", "isEmailAuthorized", "isPhoneAuthorized", "<init>", "(Ljava/lang/Boolean;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;ZZ)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getContentType", "()Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;", "()Z", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;ZZ)Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInMessaging;", "equals", "other", "", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CheckInMessaging extends CheckInInfo {
        public static final int $stable = 0;

        @NotNull
        private final CheckInInfoContentType contentType;

        @Nullable
        private final Boolean isCompleted;
        private final boolean isEmailAuthorized;
        private final boolean isPhoneAuthorized;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckInMessaging(@Nullable Boolean bool, @NotNull CheckInInfoContentType checkInInfoContentType, boolean z, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(checkInInfoContentType, "contentType");
            this.isCompleted = bool;
            this.contentType = checkInInfoContentType;
            this.isEmailAuthorized = z;
            this.isPhoneAuthorized = z2;
        }

        public static /* synthetic */ CheckInMessaging copy$default(CheckInMessaging checkInMessaging, Boolean bool, CheckInInfoContentType checkInInfoContentType, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = checkInMessaging.isCompleted;
            }
            if ((i & 2) != 0) {
                checkInInfoContentType = checkInMessaging.contentType;
            }
            if ((i & 4) != 0) {
                z = checkInMessaging.isEmailAuthorized;
            }
            if ((i & 8) != 0) {
                z2 = checkInMessaging.isPhoneAuthorized;
            }
            return checkInMessaging.copy(bool, checkInInfoContentType, z, z2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getIsCompleted() {
            return this.isCompleted;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CheckInInfoContentType getContentType() {
            return this.contentType;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsEmailAuthorized() {
            return this.isEmailAuthorized;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsPhoneAuthorized() {
            return this.isPhoneAuthorized;
        }

        @NotNull
        public final CheckInMessaging copy(@Nullable Boolean isCompleted, @NotNull CheckInInfoContentType contentType, boolean isEmailAuthorized, boolean isPhoneAuthorized) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            return new CheckInMessaging(isCompleted, contentType, isEmailAuthorized, isPhoneAuthorized);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckInMessaging)) {
                return false;
            }
            CheckInMessaging checkInMessaging = (CheckInMessaging) other;
            return Intrinsics.areEqual(this.isCompleted, checkInMessaging.isCompleted) && this.contentType == checkInMessaging.contentType && this.isEmailAuthorized == checkInMessaging.isEmailAuthorized && this.isPhoneAuthorized == checkInMessaging.isPhoneAuthorized;
        }

        @Override // com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInInfo
        @NotNull
        public CheckInInfoContentType getContentType() {
            return this.contentType;
        }

        public int hashCode() {
            Boolean bool = this.isCompleted;
            return ((((((bool == null ? 0 : bool.hashCode()) * 31) + this.contentType.hashCode()) * 31) + Boolean.hashCode(this.isEmailAuthorized)) * 31) + Boolean.hashCode(this.isPhoneAuthorized);
        }

        @Override // com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInInfo
        @Nullable
        public Boolean isCompleted() {
            return this.isCompleted;
        }

        public final boolean isEmailAuthorized() {
            return this.isEmailAuthorized;
        }

        public final boolean isPhoneAuthorized() {
            return this.isPhoneAuthorized;
        }

        @NotNull
        public String toString() {
            return "CheckInMessaging(isCompleted=" + this.isCompleted + ", contentType=" + this.contentType + ", isEmailAuthorized=" + this.isEmailAuthorized + ", isPhoneAuthorized=" + this.isPhoneAuthorized + ")";
        }

        public /* synthetic */ CheckInMessaging(Boolean bool, CheckInInfoContentType checkInInfoContentType, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(bool, (i & 2) != 0 ? CheckInInfoContentType.Messaging : checkInInfoContentType, z, z2);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J8\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0002\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInPinInfo;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo;", "isCompleted", "", "pinsTotal", "", "pinsLeft", "contentType", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;", "<init>", "(Ljava/lang/Boolean;IILcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPinsTotal", "()I", "getPinsLeft", "getContentType", "()Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;IILcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;)Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInPinInfo;", "equals", "other", "", "hashCode", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CheckInPinInfo extends CheckInInfo {
        public static final int $stable = 0;

        @NotNull
        private final CheckInInfoContentType contentType;

        @Nullable
        private final Boolean isCompleted;
        private final int pinsLeft;
        private final int pinsTotal;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckInPinInfo(@Nullable Boolean bool, int i, int i2, @NotNull CheckInInfoContentType checkInInfoContentType) {
            super(null);
            Intrinsics.checkNotNullParameter(checkInInfoContentType, "contentType");
            this.isCompleted = bool;
            this.pinsTotal = i;
            this.pinsLeft = i2;
            this.contentType = checkInInfoContentType;
        }

        public static /* synthetic */ CheckInPinInfo copy$default(CheckInPinInfo checkInPinInfo, Boolean bool, int i, int i2, CheckInInfoContentType checkInInfoContentType, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                bool = checkInPinInfo.isCompleted;
            }
            if ((i3 & 2) != 0) {
                i = checkInPinInfo.pinsTotal;
            }
            if ((i3 & 4) != 0) {
                i2 = checkInPinInfo.pinsLeft;
            }
            if ((i3 & 8) != 0) {
                checkInInfoContentType = checkInPinInfo.contentType;
            }
            return checkInPinInfo.copy(bool, i, i2, checkInInfoContentType);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getIsCompleted() {
            return this.isCompleted;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getPinsTotal() {
            return this.pinsTotal;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getPinsLeft() {
            return this.pinsLeft;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final CheckInInfoContentType getContentType() {
            return this.contentType;
        }

        @NotNull
        public final CheckInPinInfo copy(@Nullable Boolean isCompleted, int pinsTotal, int pinsLeft, @NotNull CheckInInfoContentType contentType) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            return new CheckInPinInfo(isCompleted, pinsTotal, pinsLeft, contentType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckInPinInfo)) {
                return false;
            }
            CheckInPinInfo checkInPinInfo = (CheckInPinInfo) other;
            return Intrinsics.areEqual(this.isCompleted, checkInPinInfo.isCompleted) && this.pinsTotal == checkInPinInfo.pinsTotal && this.pinsLeft == checkInPinInfo.pinsLeft && this.contentType == checkInPinInfo.contentType;
        }

        @Override // com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInInfo
        @NotNull
        public CheckInInfoContentType getContentType() {
            return this.contentType;
        }

        public final int getPinsLeft() {
            return this.pinsLeft;
        }

        public final int getPinsTotal() {
            return this.pinsTotal;
        }

        public int hashCode() {
            Boolean bool = this.isCompleted;
            return ((((((bool == null ? 0 : bool.hashCode()) * 31) + Integer.hashCode(this.pinsTotal)) * 31) + Integer.hashCode(this.pinsLeft)) * 31) + this.contentType.hashCode();
        }

        @Override // com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInInfo
        @Nullable
        public Boolean isCompleted() {
            return this.isCompleted;
        }

        @NotNull
        public String toString() {
            return "CheckInPinInfo(isCompleted=" + this.isCompleted + ", pinsTotal=" + this.pinsTotal + ", pinsLeft=" + this.pinsLeft + ", contentType=" + this.contentType + ")";
        }

        public /* synthetic */ CheckInPinInfo(Boolean bool, int i, int i2, CheckInInfoContentType checkInInfoContentType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(bool, i, i2, (i3 & 8) != 0 ? CheckInInfoContentType.Pin : checkInInfoContentType);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003JH\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0007HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0002\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006!"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInAddressInfo;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo;", "isCompleted", "", "contentType", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;", "firstLine", "", "secondLine", "thirdLine", "<init>", "(Ljava/lang/Boolean;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getContentType", "()Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;", "getFirstLine", "()Ljava/lang/String;", "getSecondLine", "getThirdLine", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInAddressInfo;", "equals", "other", "", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CheckInAddressInfo extends CheckInInfo {
        public static final int $stable = 0;

        @NotNull
        private final CheckInInfoContentType contentType;

        @Nullable
        private final String firstLine;

        @Nullable
        private final Boolean isCompleted;

        @Nullable
        private final String secondLine;

        @Nullable
        private final String thirdLine;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckInAddressInfo(@Nullable Boolean bool, @NotNull CheckInInfoContentType checkInInfoContentType, @Nullable String str, @Nullable String str2, @Nullable String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(checkInInfoContentType, "contentType");
            this.isCompleted = bool;
            this.contentType = checkInInfoContentType;
            this.firstLine = str;
            this.secondLine = str2;
            this.thirdLine = str3;
        }

        public static /* synthetic */ CheckInAddressInfo copy$default(CheckInAddressInfo checkInAddressInfo, Boolean bool, CheckInInfoContentType checkInInfoContentType, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = checkInAddressInfo.isCompleted;
            }
            if ((i & 2) != 0) {
                checkInInfoContentType = checkInAddressInfo.contentType;
            }
            if ((i & 4) != 0) {
                str = checkInAddressInfo.firstLine;
            }
            if ((i & 8) != 0) {
                str2 = checkInAddressInfo.secondLine;
            }
            if ((i & 16) != 0) {
                str3 = checkInAddressInfo.thirdLine;
            }
            String str4 = str3;
            String str5 = str;
            return checkInAddressInfo.copy(bool, checkInInfoContentType, str5, str2, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getIsCompleted() {
            return this.isCompleted;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CheckInInfoContentType getContentType() {
            return this.contentType;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFirstLine() {
            return this.firstLine;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSecondLine() {
            return this.secondLine;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getThirdLine() {
            return this.thirdLine;
        }

        @NotNull
        public final CheckInAddressInfo copy(@Nullable Boolean isCompleted, @NotNull CheckInInfoContentType contentType, @Nullable String firstLine, @Nullable String secondLine, @Nullable String thirdLine) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            return new CheckInAddressInfo(isCompleted, contentType, firstLine, secondLine, thirdLine);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckInAddressInfo)) {
                return false;
            }
            CheckInAddressInfo checkInAddressInfo = (CheckInAddressInfo) other;
            return Intrinsics.areEqual(this.isCompleted, checkInAddressInfo.isCompleted) && this.contentType == checkInAddressInfo.contentType && Intrinsics.areEqual(this.firstLine, checkInAddressInfo.firstLine) && Intrinsics.areEqual(this.secondLine, checkInAddressInfo.secondLine) && Intrinsics.areEqual(this.thirdLine, checkInAddressInfo.thirdLine);
        }

        @Override // com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInInfo
        @NotNull
        public CheckInInfoContentType getContentType() {
            return this.contentType;
        }

        @Nullable
        public final String getFirstLine() {
            return this.firstLine;
        }

        @Nullable
        public final String getSecondLine() {
            return this.secondLine;
        }

        @Nullable
        public final String getThirdLine() {
            return this.thirdLine;
        }

        public int hashCode() {
            Boolean bool = this.isCompleted;
            int iHashCode = (((bool == null ? 0 : bool.hashCode()) * 31) + this.contentType.hashCode()) * 31;
            String str = this.firstLine;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.secondLine;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.thirdLine;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        @Override // com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInInfo
        @Nullable
        public Boolean isCompleted() {
            return this.isCompleted;
        }

        @NotNull
        public String toString() {
            return "CheckInAddressInfo(isCompleted=" + this.isCompleted + ", contentType=" + this.contentType + ", firstLine=" + this.firstLine + ", secondLine=" + this.secondLine + ", thirdLine=" + this.thirdLine + ")";
        }

        public /* synthetic */ CheckInAddressInfo(Boolean bool, CheckInInfoContentType checkInInfoContentType, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(bool, (i & 2) != 0 ? CheckInInfoContentType.User : checkInInfoContentType, str, str2, str3);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003JB\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0007HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0002\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006!"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInReservationInfo;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo;", "isCompleted", "", "contentType", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;", "facilityName", "", "reservationDate", "travelParty", "<init>", "(Ljava/lang/Boolean;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getContentType", "()Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;", "getFacilityName", "()Ljava/lang/String;", "getReservationDate", "getTravelParty", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInReservationInfo;", "equals", "other", "", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CheckInReservationInfo extends CheckInInfo {
        public static final int $stable = 0;

        @NotNull
        private final CheckInInfoContentType contentType;

        @NotNull
        private final String facilityName;

        @Nullable
        private final Boolean isCompleted;

        @NotNull
        private final String reservationDate;

        @NotNull
        private final String travelParty;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckInReservationInfo(@Nullable Boolean bool, @NotNull CheckInInfoContentType checkInInfoContentType, @NotNull String str, @NotNull String str2, @NotNull String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(checkInInfoContentType, "contentType");
            Intrinsics.checkNotNullParameter(str, "facilityName");
            Intrinsics.checkNotNullParameter(str2, "reservationDate");
            Intrinsics.checkNotNullParameter(str3, "travelParty");
            this.isCompleted = bool;
            this.contentType = checkInInfoContentType;
            this.facilityName = str;
            this.reservationDate = str2;
            this.travelParty = str3;
        }

        public static /* synthetic */ CheckInReservationInfo copy$default(CheckInReservationInfo checkInReservationInfo, Boolean bool, CheckInInfoContentType checkInInfoContentType, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = checkInReservationInfo.isCompleted;
            }
            if ((i & 2) != 0) {
                checkInInfoContentType = checkInReservationInfo.contentType;
            }
            if ((i & 4) != 0) {
                str = checkInReservationInfo.facilityName;
            }
            if ((i & 8) != 0) {
                str2 = checkInReservationInfo.reservationDate;
            }
            if ((i & 16) != 0) {
                str3 = checkInReservationInfo.travelParty;
            }
            String str4 = str3;
            String str5 = str;
            return checkInReservationInfo.copy(bool, checkInInfoContentType, str5, str2, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getIsCompleted() {
            return this.isCompleted;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CheckInInfoContentType getContentType() {
            return this.contentType;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFacilityName() {
            return this.facilityName;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getReservationDate() {
            return this.reservationDate;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getTravelParty() {
            return this.travelParty;
        }

        @NotNull
        public final CheckInReservationInfo copy(@Nullable Boolean isCompleted, @NotNull CheckInInfoContentType contentType, @NotNull String facilityName, @NotNull String reservationDate, @NotNull String travelParty) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            Intrinsics.checkNotNullParameter(facilityName, "facilityName");
            Intrinsics.checkNotNullParameter(reservationDate, "reservationDate");
            Intrinsics.checkNotNullParameter(travelParty, "travelParty");
            return new CheckInReservationInfo(isCompleted, contentType, facilityName, reservationDate, travelParty);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckInReservationInfo)) {
                return false;
            }
            CheckInReservationInfo checkInReservationInfo = (CheckInReservationInfo) other;
            return Intrinsics.areEqual(this.isCompleted, checkInReservationInfo.isCompleted) && this.contentType == checkInReservationInfo.contentType && Intrinsics.areEqual(this.facilityName, checkInReservationInfo.facilityName) && Intrinsics.areEqual(this.reservationDate, checkInReservationInfo.reservationDate) && Intrinsics.areEqual(this.travelParty, checkInReservationInfo.travelParty);
        }

        @Override // com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInInfo
        @NotNull
        public CheckInInfoContentType getContentType() {
            return this.contentType;
        }

        @NotNull
        public final String getFacilityName() {
            return this.facilityName;
        }

        @NotNull
        public final String getReservationDate() {
            return this.reservationDate;
        }

        @NotNull
        public final String getTravelParty() {
            return this.travelParty;
        }

        public int hashCode() {
            Boolean bool = this.isCompleted;
            return ((((((((bool == null ? 0 : bool.hashCode()) * 31) + this.contentType.hashCode()) * 31) + this.facilityName.hashCode()) * 31) + this.reservationDate.hashCode()) * 31) + this.travelParty.hashCode();
        }

        @Override // com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInInfo
        @Nullable
        public Boolean isCompleted() {
            return this.isCompleted;
        }

        @NotNull
        public String toString() {
            return "CheckInReservationInfo(isCompleted=" + this.isCompleted + ", contentType=" + this.contentType + ", facilityName=" + this.facilityName + ", reservationDate=" + this.reservationDate + ", travelParty=" + this.travelParty + ")";
        }

        public /* synthetic */ CheckInReservationInfo(Boolean bool, CheckInInfoContentType checkInInfoContentType, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? CheckInInfoContentType.Reservation : checkInInfoContentType, str, str2, str3);
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\\\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020\nHÖ\u0001J\t\u0010(\u001a\u00020\rHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0002\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInOptionals;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo;", "isCompleted", "", "contentType", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;", "isCompletedRoomRequest", "showPetsSection", "showRoomRequest", "petsRegistered", "", "roomRequest", "", "", "<init>", "(Ljava/lang/Boolean;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;ZZZILjava/util/List;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getContentType", "()Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;", "()Z", "getShowPetsSection", "getShowRoomRequest", "getPetsRegistered", "()I", "getRoomRequest", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Boolean;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfoContentType;ZZZILjava/util/List;)Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInOptionals;", "equals", "other", "", "hashCode", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CheckInOptionals extends CheckInInfo {
        public static final int $stable = 8;

        @NotNull
        private final CheckInInfoContentType contentType;

        @Nullable
        private final Boolean isCompleted;
        private final boolean isCompletedRoomRequest;
        private final int petsRegistered;

        @NotNull
        private final List<String> roomRequest;
        private final boolean showPetsSection;
        private final boolean showRoomRequest;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckInOptionals(@Nullable Boolean bool, @NotNull CheckInInfoContentType checkInInfoContentType, boolean z, boolean z2, boolean z3, int i, @NotNull List<String> list) {
            super(null);
            Intrinsics.checkNotNullParameter(checkInInfoContentType, "contentType");
            Intrinsics.checkNotNullParameter(list, "roomRequest");
            this.isCompleted = bool;
            this.contentType = checkInInfoContentType;
            this.isCompletedRoomRequest = z;
            this.showPetsSection = z2;
            this.showRoomRequest = z3;
            this.petsRegistered = i;
            this.roomRequest = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CheckInOptionals copy$default(CheckInOptionals checkInOptionals, Boolean bool, CheckInInfoContentType checkInInfoContentType, boolean z, boolean z2, boolean z3, int i, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                bool = checkInOptionals.isCompleted;
            }
            if ((i2 & 2) != 0) {
                checkInInfoContentType = checkInOptionals.contentType;
            }
            if ((i2 & 4) != 0) {
                z = checkInOptionals.isCompletedRoomRequest;
            }
            if ((i2 & 8) != 0) {
                z2 = checkInOptionals.showPetsSection;
            }
            if ((i2 & 16) != 0) {
                z3 = checkInOptionals.showRoomRequest;
            }
            if ((i2 & 32) != 0) {
                i = checkInOptionals.petsRegistered;
            }
            if ((i2 & 64) != 0) {
                list = checkInOptionals.roomRequest;
            }
            int i3 = i;
            List list2 = list;
            boolean z4 = z3;
            boolean z5 = z;
            return checkInOptionals.copy(bool, checkInInfoContentType, z5, z2, z4, i3, list2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getIsCompleted() {
            return this.isCompleted;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CheckInInfoContentType getContentType() {
            return this.contentType;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsCompletedRoomRequest() {
            return this.isCompletedRoomRequest;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getShowPetsSection() {
            return this.showPetsSection;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getShowRoomRequest() {
            return this.showRoomRequest;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getPetsRegistered() {
            return this.petsRegistered;
        }

        @NotNull
        public final List<String> component7() {
            return this.roomRequest;
        }

        @NotNull
        public final CheckInOptionals copy(@Nullable Boolean isCompleted, @NotNull CheckInInfoContentType contentType, boolean isCompletedRoomRequest, boolean showPetsSection, boolean showRoomRequest, int petsRegistered, @NotNull List<String> roomRequest) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            Intrinsics.checkNotNullParameter(roomRequest, "roomRequest");
            return new CheckInOptionals(isCompleted, contentType, isCompletedRoomRequest, showPetsSection, showRoomRequest, petsRegistered, roomRequest);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckInOptionals)) {
                return false;
            }
            CheckInOptionals checkInOptionals = (CheckInOptionals) other;
            return Intrinsics.areEqual(this.isCompleted, checkInOptionals.isCompleted) && this.contentType == checkInOptionals.contentType && this.isCompletedRoomRequest == checkInOptionals.isCompletedRoomRequest && this.showPetsSection == checkInOptionals.showPetsSection && this.showRoomRequest == checkInOptionals.showRoomRequest && this.petsRegistered == checkInOptionals.petsRegistered && Intrinsics.areEqual(this.roomRequest, checkInOptionals.roomRequest);
        }

        @Override // com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInInfo
        @NotNull
        public CheckInInfoContentType getContentType() {
            return this.contentType;
        }

        public final int getPetsRegistered() {
            return this.petsRegistered;
        }

        @NotNull
        public final List<String> getRoomRequest() {
            return this.roomRequest;
        }

        public final boolean getShowPetsSection() {
            return this.showPetsSection;
        }

        public final boolean getShowRoomRequest() {
            return this.showRoomRequest;
        }

        public int hashCode() {
            Boolean bool = this.isCompleted;
            return ((((((((((((bool == null ? 0 : bool.hashCode()) * 31) + this.contentType.hashCode()) * 31) + Boolean.hashCode(this.isCompletedRoomRequest)) * 31) + Boolean.hashCode(this.showPetsSection)) * 31) + Boolean.hashCode(this.showRoomRequest)) * 31) + Integer.hashCode(this.petsRegistered)) * 31) + this.roomRequest.hashCode();
        }

        @Override // com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInInfo
        @Nullable
        public Boolean isCompleted() {
            return this.isCompleted;
        }

        public final boolean isCompletedRoomRequest() {
            return this.isCompletedRoomRequest;
        }

        @NotNull
        public String toString() {
            return "CheckInOptionals(isCompleted=" + this.isCompleted + ", contentType=" + this.contentType + ", isCompletedRoomRequest=" + this.isCompletedRoomRequest + ", showPetsSection=" + this.showPetsSection + ", showRoomRequest=" + this.showRoomRequest + ", petsRegistered=" + this.petsRegistered + ", roomRequest=" + this.roomRequest + ")";
        }

        public /* synthetic */ CheckInOptionals(Boolean bool, CheckInInfoContentType checkInInfoContentType, boolean z, boolean z2, boolean z3, int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(bool, (i2 & 2) != 0 ? CheckInInfoContentType.Optional : checkInInfoContentType, (i2 & 4) != 0 ? false : z, z2, z3, i, list);
        }
    }
}
