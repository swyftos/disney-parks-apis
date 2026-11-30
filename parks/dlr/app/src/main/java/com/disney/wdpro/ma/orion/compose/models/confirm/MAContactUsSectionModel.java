package com.disney.wdpro.ma.orion.compose.models.confirm;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAContactUsSectionModel;", "", "contactUsHeader", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "phoneNumber", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "descriptionContentDescription", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getContactUsHeader", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getPhoneNumber", "()Ljava/lang/String;", "getDescription", "getDescriptionContentDescription", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAContactUsSectionModel {
    public static final int $stable = 8;

    @NotNull
    private final TextWithAccessibility contactUsHeader;

    @NotNull
    private final String description;

    @NotNull
    private final String descriptionContentDescription;

    @NotNull
    private final String phoneNumber;

    public MAContactUsSectionModel(@NotNull TextWithAccessibility textWithAccessibility, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "contactUsHeader");
        Intrinsics.checkNotNullParameter(str, "phoneNumber");
        Intrinsics.checkNotNullParameter(str2, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(str3, "descriptionContentDescription");
        this.contactUsHeader = textWithAccessibility;
        this.phoneNumber = str;
        this.description = str2;
        this.descriptionContentDescription = str3;
    }

    public static /* synthetic */ MAContactUsSectionModel copy$default(MAContactUsSectionModel mAContactUsSectionModel, TextWithAccessibility textWithAccessibility, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = mAContactUsSectionModel.contactUsHeader;
        }
        if ((i & 2) != 0) {
            str = mAContactUsSectionModel.phoneNumber;
        }
        if ((i & 4) != 0) {
            str2 = mAContactUsSectionModel.description;
        }
        if ((i & 8) != 0) {
            str3 = mAContactUsSectionModel.descriptionContentDescription;
        }
        return mAContactUsSectionModel.copy(textWithAccessibility, str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getContactUsHeader() {
        return this.contactUsHeader;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescriptionContentDescription() {
        return this.descriptionContentDescription;
    }

    @NotNull
    public final MAContactUsSectionModel copy(@NotNull TextWithAccessibility contactUsHeader, @NotNull String phoneNumber, @NotNull String description, @NotNull String descriptionContentDescription) {
        Intrinsics.checkNotNullParameter(contactUsHeader, "contactUsHeader");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(description, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(descriptionContentDescription, "descriptionContentDescription");
        return new MAContactUsSectionModel(contactUsHeader, phoneNumber, description, descriptionContentDescription);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAContactUsSectionModel)) {
            return false;
        }
        MAContactUsSectionModel mAContactUsSectionModel = (MAContactUsSectionModel) other;
        return Intrinsics.areEqual(this.contactUsHeader, mAContactUsSectionModel.contactUsHeader) && Intrinsics.areEqual(this.phoneNumber, mAContactUsSectionModel.phoneNumber) && Intrinsics.areEqual(this.description, mAContactUsSectionModel.description) && Intrinsics.areEqual(this.descriptionContentDescription, mAContactUsSectionModel.descriptionContentDescription);
    }

    @NotNull
    public final TextWithAccessibility getContactUsHeader() {
        return this.contactUsHeader;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getDescriptionContentDescription() {
        return this.descriptionContentDescription;
    }

    @NotNull
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public int hashCode() {
        return (((((this.contactUsHeader.hashCode() * 31) + this.phoneNumber.hashCode()) * 31) + this.description.hashCode()) * 31) + this.descriptionContentDescription.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAContactUsSectionModel(contactUsHeader=" + this.contactUsHeader + ", phoneNumber=" + this.phoneNumber + ", description=" + this.description + ", descriptionContentDescription=" + this.descriptionContentDescription + ")";
    }
}
