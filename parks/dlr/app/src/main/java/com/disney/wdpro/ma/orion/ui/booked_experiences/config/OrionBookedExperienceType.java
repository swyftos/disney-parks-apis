package com.disney.wdpro.ma.orion.ui.booked_experiences.config;

import android.os.Parcel;
import android.os.Parcelable;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0011\u0012\u0013B1\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0014\u0010\b\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e\u0082\u0001\u0003\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/OrionBookedExperienceType;", "Landroid/os/Parcelable;", "title", "", "subTitle", "isCurrentlyOffered", "", "canModify", "canRedeem", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZZ)V", "getTitle", "()Ljava/lang/String;", "getSubTitle", "()Z", "getCanModify", "getCanRedeem", "Flex", "IndividualLightningLane", "VirtualQueue", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/OrionBookedExperienceType$Flex;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/OrionBookedExperienceType$IndividualLightningLane;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/OrionBookedExperienceType$VirtualQueue;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionBookedExperienceType implements Parcelable {
    public static final int $stable = 0;
    private final boolean canModify;
    private final boolean canRedeem;
    private final boolean isCurrentlyOffered;

    @NotNull
    private final String subTitle;

    @NotNull
    private final String title;

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BY\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010&\u001a\u00020\u0004HÆ\u0003J\t\u0010'\u001a\u00020\u0004HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010,\u001a\u00020\rHÆ\u0003J\t\u0010-\u001a\u00020\u000fHÆ\u0003J\t\u0010.\u001a\u00020\u0011HÆ\u0003J\t\u0010/\u001a\u00020\u0013HÆ\u0003Jo\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001J\u0006\u00101\u001a\u000202J\u0013\u00103\u001a\u00020\u00072\b\u00104\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u000202HÖ\u0001J\t\u00107\u001a\u00020\u0004HÖ\u0001J\u0016\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u000202R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0019R\u0014\u0010\b\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0014\u0010\t\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u0006="}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/OrionBookedExperienceType$Flex;", "Landroid/os/Parcelable;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/OrionBookedExperienceType;", "title", "", "subTitle", "isCurrentlyOffered", "", "canModify", "canRedeem", "startDate", "Ljava/time/LocalDate;", "detailCTAData", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingDetailCTAData;", "bookCTAData", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingCTAData;", "modifyCTAData", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexModifyPlanCTAData;", "cancelCTAData", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexCancelCTAData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZZLjava/time/LocalDate;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingDetailCTAData;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingCTAData;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexModifyPlanCTAData;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexCancelCTAData;)V", "getTitle", "()Ljava/lang/String;", "getSubTitle", "()Z", "getCanModify", "getCanRedeem", "getStartDate", "()Ljava/time/LocalDate;", "getDetailCTAData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingDetailCTAData;", "getBookCTAData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingCTAData;", "getModifyCTAData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexModifyPlanCTAData;", "getCancelCTAData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexCancelCTAData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Flex extends OrionBookedExperienceType implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<Flex> CREATOR = new Creator();

        @NotNull
        private final FlexBookingCTAData bookCTAData;
        private final boolean canModify;
        private final boolean canRedeem;

        @NotNull
        private final FlexCancelCTAData cancelCTAData;

        @NotNull
        private final FlexBookingDetailCTAData detailCTAData;
        private final boolean isCurrentlyOffered;

        @NotNull
        private final FlexModifyPlanCTAData modifyCTAData;

        @Nullable
        private final LocalDate startDate;

        @NotNull
        private final String subTitle;

        @NotNull
        private final String title;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Flex> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Flex createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                boolean z = false;
                boolean z2 = true;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                if (parcel.readInt() == 0) {
                    z2 = z;
                }
                return new Flex(string, string2, z, z2, parcel.readInt() != 0, (LocalDate) parcel.readSerializable(), FlexBookingDetailCTAData.CREATOR.createFromParcel(parcel), FlexBookingCTAData.CREATOR.createFromParcel(parcel), FlexModifyPlanCTAData.CREATOR.createFromParcel(parcel), FlexCancelCTAData.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Flex[] newArray(int i) {
                return new Flex[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Flex(@NotNull String str, @NotNull String str2, boolean z, boolean z2, boolean z3, @Nullable LocalDate localDate, @NotNull FlexBookingDetailCTAData flexBookingDetailCTAData, @NotNull FlexBookingCTAData flexBookingCTAData, @NotNull FlexModifyPlanCTAData flexModifyPlanCTAData, @NotNull FlexCancelCTAData flexCancelCTAData) {
            super(str, str2, z, z2, z3, null);
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str2, "subTitle");
            Intrinsics.checkNotNullParameter(flexBookingDetailCTAData, "detailCTAData");
            Intrinsics.checkNotNullParameter(flexBookingCTAData, "bookCTAData");
            Intrinsics.checkNotNullParameter(flexModifyPlanCTAData, "modifyCTAData");
            Intrinsics.checkNotNullParameter(flexCancelCTAData, "cancelCTAData");
            this.title = str;
            this.subTitle = str2;
            this.isCurrentlyOffered = z;
            this.canModify = z2;
            this.canRedeem = z3;
            this.startDate = localDate;
            this.detailCTAData = flexBookingDetailCTAData;
            this.bookCTAData = flexBookingCTAData;
            this.modifyCTAData = flexModifyPlanCTAData;
            this.cancelCTAData = flexCancelCTAData;
        }

        public static /* synthetic */ Flex copy$default(Flex flex, String str, String str2, boolean z, boolean z2, boolean z3, LocalDate localDate, FlexBookingDetailCTAData flexBookingDetailCTAData, FlexBookingCTAData flexBookingCTAData, FlexModifyPlanCTAData flexModifyPlanCTAData, FlexCancelCTAData flexCancelCTAData, int i, Object obj) {
            if ((i & 1) != 0) {
                str = flex.title;
            }
            if ((i & 2) != 0) {
                str2 = flex.subTitle;
            }
            if ((i & 4) != 0) {
                z = flex.isCurrentlyOffered;
            }
            if ((i & 8) != 0) {
                z2 = flex.canModify;
            }
            if ((i & 16) != 0) {
                z3 = flex.canRedeem;
            }
            if ((i & 32) != 0) {
                localDate = flex.startDate;
            }
            if ((i & 64) != 0) {
                flexBookingDetailCTAData = flex.detailCTAData;
            }
            if ((i & 128) != 0) {
                flexBookingCTAData = flex.bookCTAData;
            }
            if ((i & 256) != 0) {
                flexModifyPlanCTAData = flex.modifyCTAData;
            }
            if ((i & 512) != 0) {
                flexCancelCTAData = flex.cancelCTAData;
            }
            FlexModifyPlanCTAData flexModifyPlanCTAData2 = flexModifyPlanCTAData;
            FlexCancelCTAData flexCancelCTAData2 = flexCancelCTAData;
            FlexBookingDetailCTAData flexBookingDetailCTAData2 = flexBookingDetailCTAData;
            FlexBookingCTAData flexBookingCTAData2 = flexBookingCTAData;
            boolean z4 = z3;
            LocalDate localDate2 = localDate;
            return flex.copy(str, str2, z, z2, z4, localDate2, flexBookingDetailCTAData2, flexBookingCTAData2, flexModifyPlanCTAData2, flexCancelCTAData2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final FlexCancelCTAData getCancelCTAData() {
            return this.cancelCTAData;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSubTitle() {
            return this.subTitle;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsCurrentlyOffered() {
            return this.isCurrentlyOffered;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getCanModify() {
            return this.canModify;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getCanRedeem() {
            return this.canRedeem;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final LocalDate getStartDate() {
            return this.startDate;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final FlexBookingDetailCTAData getDetailCTAData() {
            return this.detailCTAData;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final FlexBookingCTAData getBookCTAData() {
            return this.bookCTAData;
        }

        @NotNull
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final FlexModifyPlanCTAData getModifyCTAData() {
            return this.modifyCTAData;
        }

        @NotNull
        public final Flex copy(@NotNull String title, @NotNull String subTitle, boolean isCurrentlyOffered, boolean canModify, boolean canRedeem, @Nullable LocalDate startDate, @NotNull FlexBookingDetailCTAData detailCTAData, @NotNull FlexBookingCTAData bookCTAData, @NotNull FlexModifyPlanCTAData modifyCTAData, @NotNull FlexCancelCTAData cancelCTAData) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subTitle, "subTitle");
            Intrinsics.checkNotNullParameter(detailCTAData, "detailCTAData");
            Intrinsics.checkNotNullParameter(bookCTAData, "bookCTAData");
            Intrinsics.checkNotNullParameter(modifyCTAData, "modifyCTAData");
            Intrinsics.checkNotNullParameter(cancelCTAData, "cancelCTAData");
            return new Flex(title, subTitle, isCurrentlyOffered, canModify, canRedeem, startDate, detailCTAData, bookCTAData, modifyCTAData, cancelCTAData);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Flex)) {
                return false;
            }
            Flex flex = (Flex) other;
            return Intrinsics.areEqual(this.title, flex.title) && Intrinsics.areEqual(this.subTitle, flex.subTitle) && this.isCurrentlyOffered == flex.isCurrentlyOffered && this.canModify == flex.canModify && this.canRedeem == flex.canRedeem && Intrinsics.areEqual(this.startDate, flex.startDate) && Intrinsics.areEqual(this.detailCTAData, flex.detailCTAData) && Intrinsics.areEqual(this.bookCTAData, flex.bookCTAData) && Intrinsics.areEqual(this.modifyCTAData, flex.modifyCTAData) && Intrinsics.areEqual(this.cancelCTAData, flex.cancelCTAData);
        }

        @NotNull
        public final FlexBookingCTAData getBookCTAData() {
            return this.bookCTAData;
        }

        @Override // com.disney.wdpro.ma.orion.ui.booked_experiences.config.OrionBookedExperienceType
        public boolean getCanModify() {
            return this.canModify;
        }

        @Override // com.disney.wdpro.ma.orion.ui.booked_experiences.config.OrionBookedExperienceType
        public boolean getCanRedeem() {
            return this.canRedeem;
        }

        @NotNull
        public final FlexCancelCTAData getCancelCTAData() {
            return this.cancelCTAData;
        }

        @NotNull
        public final FlexBookingDetailCTAData getDetailCTAData() {
            return this.detailCTAData;
        }

        @NotNull
        public final FlexModifyPlanCTAData getModifyCTAData() {
            return this.modifyCTAData;
        }

        @Nullable
        public final LocalDate getStartDate() {
            return this.startDate;
        }

        @Override // com.disney.wdpro.ma.orion.ui.booked_experiences.config.OrionBookedExperienceType
        @NotNull
        public String getSubTitle() {
            return this.subTitle;
        }

        @Override // com.disney.wdpro.ma.orion.ui.booked_experiences.config.OrionBookedExperienceType
        @NotNull
        public String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.title.hashCode() * 31) + this.subTitle.hashCode()) * 31) + Boolean.hashCode(this.isCurrentlyOffered)) * 31) + Boolean.hashCode(this.canModify)) * 31) + Boolean.hashCode(this.canRedeem)) * 31;
            LocalDate localDate = this.startDate;
            return ((((((((iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31) + this.detailCTAData.hashCode()) * 31) + this.bookCTAData.hashCode()) * 31) + this.modifyCTAData.hashCode()) * 31) + this.cancelCTAData.hashCode();
        }

        @Override // com.disney.wdpro.ma.orion.ui.booked_experiences.config.OrionBookedExperienceType
        /* JADX INFO: renamed from: isCurrentlyOffered */
        public boolean getIsCurrentlyOffered() {
            return this.isCurrentlyOffered;
        }

        @NotNull
        public String toString() {
            return "Flex(title=" + this.title + ", subTitle=" + this.subTitle + ", isCurrentlyOffered=" + this.isCurrentlyOffered + ", canModify=" + this.canModify + ", canRedeem=" + this.canRedeem + ", startDate=" + this.startDate + ", detailCTAData=" + this.detailCTAData + ", bookCTAData=" + this.bookCTAData + ", modifyCTAData=" + this.modifyCTAData + ", cancelCTAData=" + this.cancelCTAData + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.title);
            dest.writeString(this.subTitle);
            dest.writeInt(this.isCurrentlyOffered ? 1 : 0);
            dest.writeInt(this.canModify ? 1 : 0);
            dest.writeInt(this.canRedeem ? 1 : 0);
            dest.writeSerializable(this.startDate);
            this.detailCTAData.writeToParcel(dest, flags);
            this.bookCTAData.writeToParcel(dest, flags);
            this.modifyCTAData.writeToParcel(dest, flags);
            this.cancelCTAData.writeToParcel(dest, flags);
        }
    }

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BG\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0004HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\t\u0010$\u001a\u00020\rHÆ\u0003J\t\u0010%\u001a\u00020\u000fHÆ\u0003JY\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0006\u0010'\u001a\u00020(J\u0013\u0010)\u001a\u00020\u00072\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020(HÖ\u0001J\t\u0010-\u001a\u00020\u0004HÖ\u0001J\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020(R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0015R\u0014\u0010\b\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0014\u0010\t\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/OrionBookedExperienceType$IndividualLightningLane;", "Landroid/os/Parcelable;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/OrionBookedExperienceType;", "title", "", "subTitle", "isCurrentlyOffered", "", "canModify", "canRedeem", "modifyCTAData", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneModifyPlanCTAData;", "detailCTAData", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneDetailCTAData;", "purchaseCTAData", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLanePurchaseCTAData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZZLcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneModifyPlanCTAData;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneDetailCTAData;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLanePurchaseCTAData;)V", "getTitle", "()Ljava/lang/String;", "getSubTitle", "()Z", "getCanModify", "getCanRedeem", "getModifyCTAData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneModifyPlanCTAData;", "getDetailCTAData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneDetailCTAData;", "getPurchaseCTAData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLanePurchaseCTAData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class IndividualLightningLane extends OrionBookedExperienceType implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<IndividualLightningLane> CREATOR = new Creator();
        private final boolean canModify;
        private final boolean canRedeem;

        @NotNull
        private final IndividualLightningLaneDetailCTAData detailCTAData;
        private final boolean isCurrentlyOffered;

        @NotNull
        private final IndividualLightningLaneModifyPlanCTAData modifyCTAData;

        @NotNull
        private final IndividualLightningLanePurchaseCTAData purchaseCTAData;

        @NotNull
        private final String subTitle;

        @NotNull
        private final String title;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<IndividualLightningLane> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final IndividualLightningLane createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                boolean z = false;
                boolean z2 = true;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                if (parcel.readInt() == 0) {
                    z2 = z;
                }
                return new IndividualLightningLane(string, string2, z, z2, parcel.readInt() != 0, IndividualLightningLaneModifyPlanCTAData.CREATOR.createFromParcel(parcel), IndividualLightningLaneDetailCTAData.CREATOR.createFromParcel(parcel), IndividualLightningLanePurchaseCTAData.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final IndividualLightningLane[] newArray(int i) {
                return new IndividualLightningLane[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IndividualLightningLane(@NotNull String str, @NotNull String str2, boolean z, boolean z2, boolean z3, @NotNull IndividualLightningLaneModifyPlanCTAData individualLightningLaneModifyPlanCTAData, @NotNull IndividualLightningLaneDetailCTAData individualLightningLaneDetailCTAData, @NotNull IndividualLightningLanePurchaseCTAData individualLightningLanePurchaseCTAData) {
            super(str, str2, z, z2, z3, null);
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str2, "subTitle");
            Intrinsics.checkNotNullParameter(individualLightningLaneModifyPlanCTAData, "modifyCTAData");
            Intrinsics.checkNotNullParameter(individualLightningLaneDetailCTAData, "detailCTAData");
            Intrinsics.checkNotNullParameter(individualLightningLanePurchaseCTAData, "purchaseCTAData");
            this.title = str;
            this.subTitle = str2;
            this.isCurrentlyOffered = z;
            this.canModify = z2;
            this.canRedeem = z3;
            this.modifyCTAData = individualLightningLaneModifyPlanCTAData;
            this.detailCTAData = individualLightningLaneDetailCTAData;
            this.purchaseCTAData = individualLightningLanePurchaseCTAData;
        }

        public static /* synthetic */ IndividualLightningLane copy$default(IndividualLightningLane individualLightningLane, String str, String str2, boolean z, boolean z2, boolean z3, IndividualLightningLaneModifyPlanCTAData individualLightningLaneModifyPlanCTAData, IndividualLightningLaneDetailCTAData individualLightningLaneDetailCTAData, IndividualLightningLanePurchaseCTAData individualLightningLanePurchaseCTAData, int i, Object obj) {
            if ((i & 1) != 0) {
                str = individualLightningLane.title;
            }
            if ((i & 2) != 0) {
                str2 = individualLightningLane.subTitle;
            }
            if ((i & 4) != 0) {
                z = individualLightningLane.isCurrentlyOffered;
            }
            if ((i & 8) != 0) {
                z2 = individualLightningLane.canModify;
            }
            if ((i & 16) != 0) {
                z3 = individualLightningLane.canRedeem;
            }
            if ((i & 32) != 0) {
                individualLightningLaneModifyPlanCTAData = individualLightningLane.modifyCTAData;
            }
            if ((i & 64) != 0) {
                individualLightningLaneDetailCTAData = individualLightningLane.detailCTAData;
            }
            if ((i & 128) != 0) {
                individualLightningLanePurchaseCTAData = individualLightningLane.purchaseCTAData;
            }
            IndividualLightningLaneDetailCTAData individualLightningLaneDetailCTAData2 = individualLightningLaneDetailCTAData;
            IndividualLightningLanePurchaseCTAData individualLightningLanePurchaseCTAData2 = individualLightningLanePurchaseCTAData;
            boolean z4 = z3;
            IndividualLightningLaneModifyPlanCTAData individualLightningLaneModifyPlanCTAData2 = individualLightningLaneModifyPlanCTAData;
            return individualLightningLane.copy(str, str2, z, z2, z4, individualLightningLaneModifyPlanCTAData2, individualLightningLaneDetailCTAData2, individualLightningLanePurchaseCTAData2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSubTitle() {
            return this.subTitle;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsCurrentlyOffered() {
            return this.isCurrentlyOffered;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getCanModify() {
            return this.canModify;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getCanRedeem() {
            return this.canRedeem;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final IndividualLightningLaneModifyPlanCTAData getModifyCTAData() {
            return this.modifyCTAData;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final IndividualLightningLaneDetailCTAData getDetailCTAData() {
            return this.detailCTAData;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final IndividualLightningLanePurchaseCTAData getPurchaseCTAData() {
            return this.purchaseCTAData;
        }

        @NotNull
        public final IndividualLightningLane copy(@NotNull String title, @NotNull String subTitle, boolean isCurrentlyOffered, boolean canModify, boolean canRedeem, @NotNull IndividualLightningLaneModifyPlanCTAData modifyCTAData, @NotNull IndividualLightningLaneDetailCTAData detailCTAData, @NotNull IndividualLightningLanePurchaseCTAData purchaseCTAData) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subTitle, "subTitle");
            Intrinsics.checkNotNullParameter(modifyCTAData, "modifyCTAData");
            Intrinsics.checkNotNullParameter(detailCTAData, "detailCTAData");
            Intrinsics.checkNotNullParameter(purchaseCTAData, "purchaseCTAData");
            return new IndividualLightningLane(title, subTitle, isCurrentlyOffered, canModify, canRedeem, modifyCTAData, detailCTAData, purchaseCTAData);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IndividualLightningLane)) {
                return false;
            }
            IndividualLightningLane individualLightningLane = (IndividualLightningLane) other;
            return Intrinsics.areEqual(this.title, individualLightningLane.title) && Intrinsics.areEqual(this.subTitle, individualLightningLane.subTitle) && this.isCurrentlyOffered == individualLightningLane.isCurrentlyOffered && this.canModify == individualLightningLane.canModify && this.canRedeem == individualLightningLane.canRedeem && Intrinsics.areEqual(this.modifyCTAData, individualLightningLane.modifyCTAData) && Intrinsics.areEqual(this.detailCTAData, individualLightningLane.detailCTAData) && Intrinsics.areEqual(this.purchaseCTAData, individualLightningLane.purchaseCTAData);
        }

        @Override // com.disney.wdpro.ma.orion.ui.booked_experiences.config.OrionBookedExperienceType
        public boolean getCanModify() {
            return this.canModify;
        }

        @Override // com.disney.wdpro.ma.orion.ui.booked_experiences.config.OrionBookedExperienceType
        public boolean getCanRedeem() {
            return this.canRedeem;
        }

        @NotNull
        public final IndividualLightningLaneDetailCTAData getDetailCTAData() {
            return this.detailCTAData;
        }

        @NotNull
        public final IndividualLightningLaneModifyPlanCTAData getModifyCTAData() {
            return this.modifyCTAData;
        }

        @NotNull
        public final IndividualLightningLanePurchaseCTAData getPurchaseCTAData() {
            return this.purchaseCTAData;
        }

        @Override // com.disney.wdpro.ma.orion.ui.booked_experiences.config.OrionBookedExperienceType
        @NotNull
        public String getSubTitle() {
            return this.subTitle;
        }

        @Override // com.disney.wdpro.ma.orion.ui.booked_experiences.config.OrionBookedExperienceType
        @NotNull
        public String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((((((((((((this.title.hashCode() * 31) + this.subTitle.hashCode()) * 31) + Boolean.hashCode(this.isCurrentlyOffered)) * 31) + Boolean.hashCode(this.canModify)) * 31) + Boolean.hashCode(this.canRedeem)) * 31) + this.modifyCTAData.hashCode()) * 31) + this.detailCTAData.hashCode()) * 31) + this.purchaseCTAData.hashCode();
        }

        @Override // com.disney.wdpro.ma.orion.ui.booked_experiences.config.OrionBookedExperienceType
        /* JADX INFO: renamed from: isCurrentlyOffered */
        public boolean getIsCurrentlyOffered() {
            return this.isCurrentlyOffered;
        }

        @NotNull
        public String toString() {
            return "IndividualLightningLane(title=" + this.title + ", subTitle=" + this.subTitle + ", isCurrentlyOffered=" + this.isCurrentlyOffered + ", canModify=" + this.canModify + ", canRedeem=" + this.canRedeem + ", modifyCTAData=" + this.modifyCTAData + ", detailCTAData=" + this.detailCTAData + ", purchaseCTAData=" + this.purchaseCTAData + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.title);
            dest.writeString(this.subTitle);
            dest.writeInt(this.isCurrentlyOffered ? 1 : 0);
            dest.writeInt(this.canModify ? 1 : 0);
            dest.writeInt(this.canRedeem ? 1 : 0);
            this.modifyCTAData.writeToParcel(dest, flags);
            this.detailCTAData.writeToParcel(dest, flags);
            this.purchaseCTAData.writeToParcel(dest, flags);
        }
    }

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BG\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010 \u001a\u00020\u0004HÆ\u0003J\t\u0010!\u001a\u00020\u0004HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\t\u0010%\u001a\u00020\fHÆ\u0003J\t\u0010&\u001a\u00020\u000eHÆ\u0003J\t\u0010'\u001a\u00020\u0010HÆ\u0003JY\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0006\u0010)\u001a\u00020*J\u0013\u0010+\u001a\u00020\u00072\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020*HÖ\u0001J\t\u0010/\u001a\u00020\u0004HÖ\u0001J\u0016\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020*R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00065"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/OrionBookedExperienceType$VirtualQueue;", "Landroid/os/Parcelable;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/OrionBookedExperienceType;", "title", "", "subTitle", "isCurrentlyOffered", "", "acceptingPartyCreation", "detailCTAData", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueDetailCTAData;", "leaveQueueCTAData", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueLeaveQueueCTAData;", "joinAnotherCTAData", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueJoinAnotherCTAData;", "redeemCTAData", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueRedeemCTAData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZLcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueDetailCTAData;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueLeaveQueueCTAData;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueJoinAnotherCTAData;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueRedeemCTAData;)V", "getTitle", "()Ljava/lang/String;", "getSubTitle", "()Z", "getAcceptingPartyCreation", "getDetailCTAData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueDetailCTAData;", "getLeaveQueueCTAData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueLeaveQueueCTAData;", "getJoinAnotherCTAData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueJoinAnotherCTAData;", "getRedeemCTAData", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueRedeemCTAData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class VirtualQueue extends OrionBookedExperienceType implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<VirtualQueue> CREATOR = new Creator();
        private final boolean acceptingPartyCreation;

        @NotNull
        private final VirtualQueueDetailCTAData detailCTAData;
        private final boolean isCurrentlyOffered;

        @NotNull
        private final VirtualQueueJoinAnotherCTAData joinAnotherCTAData;

        @NotNull
        private final VirtualQueueLeaveQueueCTAData leaveQueueCTAData;

        @NotNull
        private final VirtualQueueRedeemCTAData redeemCTAData;

        @NotNull
        private final String subTitle;

        @NotNull
        private final String title;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<VirtualQueue> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final VirtualQueue createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                boolean z = false;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                return new VirtualQueue(string, string2, z, parcel.readInt() != 0, VirtualQueueDetailCTAData.CREATOR.createFromParcel(parcel), VirtualQueueLeaveQueueCTAData.CREATOR.createFromParcel(parcel), VirtualQueueJoinAnotherCTAData.CREATOR.createFromParcel(parcel), VirtualQueueRedeemCTAData.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final VirtualQueue[] newArray(int i) {
                return new VirtualQueue[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VirtualQueue(@NotNull String str, @NotNull String str2, boolean z, boolean z2, @NotNull VirtualQueueDetailCTAData virtualQueueDetailCTAData, @NotNull VirtualQueueLeaveQueueCTAData virtualQueueLeaveQueueCTAData, @NotNull VirtualQueueJoinAnotherCTAData virtualQueueJoinAnotherCTAData, @NotNull VirtualQueueRedeemCTAData virtualQueueRedeemCTAData) {
            super(str, str2, z, false, false, null);
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str2, "subTitle");
            Intrinsics.checkNotNullParameter(virtualQueueDetailCTAData, "detailCTAData");
            Intrinsics.checkNotNullParameter(virtualQueueLeaveQueueCTAData, "leaveQueueCTAData");
            Intrinsics.checkNotNullParameter(virtualQueueJoinAnotherCTAData, "joinAnotherCTAData");
            Intrinsics.checkNotNullParameter(virtualQueueRedeemCTAData, "redeemCTAData");
            this.title = str;
            this.subTitle = str2;
            this.isCurrentlyOffered = z;
            this.acceptingPartyCreation = z2;
            this.detailCTAData = virtualQueueDetailCTAData;
            this.leaveQueueCTAData = virtualQueueLeaveQueueCTAData;
            this.joinAnotherCTAData = virtualQueueJoinAnotherCTAData;
            this.redeemCTAData = virtualQueueRedeemCTAData;
        }

        public static /* synthetic */ VirtualQueue copy$default(VirtualQueue virtualQueue, String str, String str2, boolean z, boolean z2, VirtualQueueDetailCTAData virtualQueueDetailCTAData, VirtualQueueLeaveQueueCTAData virtualQueueLeaveQueueCTAData, VirtualQueueJoinAnotherCTAData virtualQueueJoinAnotherCTAData, VirtualQueueRedeemCTAData virtualQueueRedeemCTAData, int i, Object obj) {
            if ((i & 1) != 0) {
                str = virtualQueue.title;
            }
            if ((i & 2) != 0) {
                str2 = virtualQueue.subTitle;
            }
            if ((i & 4) != 0) {
                z = virtualQueue.isCurrentlyOffered;
            }
            if ((i & 8) != 0) {
                z2 = virtualQueue.acceptingPartyCreation;
            }
            if ((i & 16) != 0) {
                virtualQueueDetailCTAData = virtualQueue.detailCTAData;
            }
            if ((i & 32) != 0) {
                virtualQueueLeaveQueueCTAData = virtualQueue.leaveQueueCTAData;
            }
            if ((i & 64) != 0) {
                virtualQueueJoinAnotherCTAData = virtualQueue.joinAnotherCTAData;
            }
            if ((i & 128) != 0) {
                virtualQueueRedeemCTAData = virtualQueue.redeemCTAData;
            }
            VirtualQueueJoinAnotherCTAData virtualQueueJoinAnotherCTAData2 = virtualQueueJoinAnotherCTAData;
            VirtualQueueRedeemCTAData virtualQueueRedeemCTAData2 = virtualQueueRedeemCTAData;
            VirtualQueueDetailCTAData virtualQueueDetailCTAData2 = virtualQueueDetailCTAData;
            VirtualQueueLeaveQueueCTAData virtualQueueLeaveQueueCTAData2 = virtualQueueLeaveQueueCTAData;
            return virtualQueue.copy(str, str2, z, z2, virtualQueueDetailCTAData2, virtualQueueLeaveQueueCTAData2, virtualQueueJoinAnotherCTAData2, virtualQueueRedeemCTAData2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSubTitle() {
            return this.subTitle;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsCurrentlyOffered() {
            return this.isCurrentlyOffered;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getAcceptingPartyCreation() {
            return this.acceptingPartyCreation;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final VirtualQueueDetailCTAData getDetailCTAData() {
            return this.detailCTAData;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final VirtualQueueLeaveQueueCTAData getLeaveQueueCTAData() {
            return this.leaveQueueCTAData;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final VirtualQueueJoinAnotherCTAData getJoinAnotherCTAData() {
            return this.joinAnotherCTAData;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final VirtualQueueRedeemCTAData getRedeemCTAData() {
            return this.redeemCTAData;
        }

        @NotNull
        public final VirtualQueue copy(@NotNull String title, @NotNull String subTitle, boolean isCurrentlyOffered, boolean acceptingPartyCreation, @NotNull VirtualQueueDetailCTAData detailCTAData, @NotNull VirtualQueueLeaveQueueCTAData leaveQueueCTAData, @NotNull VirtualQueueJoinAnotherCTAData joinAnotherCTAData, @NotNull VirtualQueueRedeemCTAData redeemCTAData) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subTitle, "subTitle");
            Intrinsics.checkNotNullParameter(detailCTAData, "detailCTAData");
            Intrinsics.checkNotNullParameter(leaveQueueCTAData, "leaveQueueCTAData");
            Intrinsics.checkNotNullParameter(joinAnotherCTAData, "joinAnotherCTAData");
            Intrinsics.checkNotNullParameter(redeemCTAData, "redeemCTAData");
            return new VirtualQueue(title, subTitle, isCurrentlyOffered, acceptingPartyCreation, detailCTAData, leaveQueueCTAData, joinAnotherCTAData, redeemCTAData);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VirtualQueue)) {
                return false;
            }
            VirtualQueue virtualQueue = (VirtualQueue) other;
            return Intrinsics.areEqual(this.title, virtualQueue.title) && Intrinsics.areEqual(this.subTitle, virtualQueue.subTitle) && this.isCurrentlyOffered == virtualQueue.isCurrentlyOffered && this.acceptingPartyCreation == virtualQueue.acceptingPartyCreation && Intrinsics.areEqual(this.detailCTAData, virtualQueue.detailCTAData) && Intrinsics.areEqual(this.leaveQueueCTAData, virtualQueue.leaveQueueCTAData) && Intrinsics.areEqual(this.joinAnotherCTAData, virtualQueue.joinAnotherCTAData) && Intrinsics.areEqual(this.redeemCTAData, virtualQueue.redeemCTAData);
        }

        public final boolean getAcceptingPartyCreation() {
            return this.acceptingPartyCreation;
        }

        @NotNull
        public final VirtualQueueDetailCTAData getDetailCTAData() {
            return this.detailCTAData;
        }

        @NotNull
        public final VirtualQueueJoinAnotherCTAData getJoinAnotherCTAData() {
            return this.joinAnotherCTAData;
        }

        @NotNull
        public final VirtualQueueLeaveQueueCTAData getLeaveQueueCTAData() {
            return this.leaveQueueCTAData;
        }

        @NotNull
        public final VirtualQueueRedeemCTAData getRedeemCTAData() {
            return this.redeemCTAData;
        }

        @Override // com.disney.wdpro.ma.orion.ui.booked_experiences.config.OrionBookedExperienceType
        @NotNull
        public String getSubTitle() {
            return this.subTitle;
        }

        @Override // com.disney.wdpro.ma.orion.ui.booked_experiences.config.OrionBookedExperienceType
        @NotNull
        public String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((((((((((((this.title.hashCode() * 31) + this.subTitle.hashCode()) * 31) + Boolean.hashCode(this.isCurrentlyOffered)) * 31) + Boolean.hashCode(this.acceptingPartyCreation)) * 31) + this.detailCTAData.hashCode()) * 31) + this.leaveQueueCTAData.hashCode()) * 31) + this.joinAnotherCTAData.hashCode()) * 31) + this.redeemCTAData.hashCode();
        }

        @Override // com.disney.wdpro.ma.orion.ui.booked_experiences.config.OrionBookedExperienceType
        /* JADX INFO: renamed from: isCurrentlyOffered */
        public boolean getIsCurrentlyOffered() {
            return this.isCurrentlyOffered;
        }

        @NotNull
        public String toString() {
            return "VirtualQueue(title=" + this.title + ", subTitle=" + this.subTitle + ", isCurrentlyOffered=" + this.isCurrentlyOffered + ", acceptingPartyCreation=" + this.acceptingPartyCreation + ", detailCTAData=" + this.detailCTAData + ", leaveQueueCTAData=" + this.leaveQueueCTAData + ", joinAnotherCTAData=" + this.joinAnotherCTAData + ", redeemCTAData=" + this.redeemCTAData + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.title);
            dest.writeString(this.subTitle);
            dest.writeInt(this.isCurrentlyOffered ? 1 : 0);
            dest.writeInt(this.acceptingPartyCreation ? 1 : 0);
            this.detailCTAData.writeToParcel(dest, flags);
            this.leaveQueueCTAData.writeToParcel(dest, flags);
            this.joinAnotherCTAData.writeToParcel(dest, flags);
            this.redeemCTAData.writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ OrionBookedExperienceType(String str, String str2, boolean z, boolean z2, boolean z3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z, z2, z3);
    }

    public boolean getCanModify() {
        return this.canModify;
    }

    public boolean getCanRedeem() {
        return this.canRedeem;
    }

    @NotNull
    public String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    public String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: isCurrentlyOffered, reason: from getter */
    public boolean getIsCurrentlyOffered() {
        return this.isCurrentlyOffered;
    }

    private OrionBookedExperienceType(String str, String str2, boolean z, boolean z2, boolean z3) {
        this.title = str;
        this.subTitle = str2;
        this.isCurrentlyOffered = z;
        this.canModify = z2;
        this.canRedeem = z3;
    }
}
