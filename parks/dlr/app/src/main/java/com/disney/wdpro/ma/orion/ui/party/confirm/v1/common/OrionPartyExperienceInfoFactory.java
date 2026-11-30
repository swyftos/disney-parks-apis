package com.disney.wdpro.ma.orion.ui.party.confirm.v1.common;

import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\bJ\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyExperienceInfoFactory;", "", "create", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyExperienceInfoFactory$OrionExperienceInfo;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "heightRequirementAccessibility", "", "OrionExperienceInfo", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPartyExperienceInfoFactory {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyExperienceInfoFactory$OrionExperienceInfo;", "", "name", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "description", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getName", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDescription", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionExperienceInfo {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility description;

        @NotNull
        private final TextWithAccessibility name;

        public OrionExperienceInfo(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "name");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "description");
            this.name = textWithAccessibility;
            this.description = textWithAccessibility2;
        }

        public static /* synthetic */ OrionExperienceInfo copy$default(OrionExperienceInfo orionExperienceInfo, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionExperienceInfo.name;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = orionExperienceInfo.description;
            }
            return orionExperienceInfo.copy(textWithAccessibility, textWithAccessibility2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getName() {
            return this.name;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        public final OrionExperienceInfo copy(@NotNull TextWithAccessibility name, @NotNull TextWithAccessibility description) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(description, "description");
            return new OrionExperienceInfo(name, description);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionExperienceInfo)) {
                return false;
            }
            OrionExperienceInfo orionExperienceInfo = (OrionExperienceInfo) other;
            return Intrinsics.areEqual(this.name, orionExperienceInfo.name) && Intrinsics.areEqual(this.description, orionExperienceInfo.description);
        }

        @NotNull
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        public final TextWithAccessibility getName() {
            return this.name;
        }

        public int hashCode() {
            return (this.name.hashCode() * 31) + this.description.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionExperienceInfo(name=" + this.name + ", description=" + this.description + ")";
        }

        public /* synthetic */ OrionExperienceInfo(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(textWithAccessibility, (i & 2) != 0 ? new TextWithAccessibility("", (String) null, 2, (DefaultConstructorMarker) null) : textWithAccessibility2);
        }
    }

    @NotNull
    OrionExperienceInfo create(@Nullable OrionFacilityInfo facilityInfo, @NotNull String heightRequirementAccessibility);
}
