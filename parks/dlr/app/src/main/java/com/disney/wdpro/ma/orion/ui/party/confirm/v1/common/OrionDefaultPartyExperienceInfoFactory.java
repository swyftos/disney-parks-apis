package com.disney.wdpro.ma.orion.ui.party.confirm.v1.common;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.facility.FacilityExtensionsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionDefaultPartyExperienceInfoFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyExperienceInfoFactory;", "Lyn/l;", "facilityRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lyn/l;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "facilityInfo", "", "heightRequirementAccessibility", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyExperienceInfoFactory$OrionExperienceInfo;", "create", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyExperienceInfoFactory$OrionExperienceInfo;", "Lyn/l;", "Lcom/disney/wdpro/analytics/o;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionDefaultPartyExperienceInfoFactory implements OrionPartyExperienceInfoFactory {

    @NotNull
    private static final String ATTRACTION = "Attraction";

    @NotNull
    private static final String ENTERTAINMENT = "Entertainment";

    @NotNull
    private static final String HEIGHT_REQUIREMENT_PLACEHOLDER = "{height}";

    @NotNull
    private final o crashHelper;

    @NotNull
    private final l facilityRepository;
    public static final int $stable = 8;

    @Inject
    public OrionDefaultPartyExperienceInfoFactory(@NotNull l lVar, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.facilityRepository = lVar;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v1.common.OrionPartyExperienceInfoFactory
    @NotNull
    public OrionPartyExperienceInfoFactory.OrionExperienceInfo create(@Nullable OrionFacilityInfo facilityInfo, @NotNull String heightRequirementAccessibility) {
        String name;
        String heightInInches;
        Intrinsics.checkNotNullParameter(heightRequirementAccessibility, "heightRequirementAccessibility");
        Facility facilityFindWithId = this.facilityRepository.findWithId(facilityInfo != null ? facilityInfo.getDbId() : null);
        if (facilityFindWithId == null || (name = facilityFindWithId.getName()) == null) {
            name = "";
        }
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(name, (String) null, 2, (DefaultConstructorMarker) null);
        String str = (facilityFindWithId == null || (heightInInches = FacilityExtensionsKt.getHeightInInches(facilityFindWithId)) == null) ? "" : heightInInches;
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(str, StringsKt.replace$default(heightRequirementAccessibility, HEIGHT_REQUIREMENT_PLACEHOLDER, str, false, 4, (Object) null));
        String type = facilityInfo != null ? facilityInfo.getType() : null;
        if (Intrinsics.areEqual(type, ATTRACTION)) {
            return new OrionPartyExperienceInfoFactory.OrionExperienceInfo(textWithAccessibility, textWithAccessibility2);
        }
        if (Intrinsics.areEqual(type, ENTERTAINMENT)) {
            return new OrionPartyExperienceInfoFactory.OrionExperienceInfo(textWithAccessibility, null, 2, null);
        }
        this.crashHelper.recordHandledException(new IllegalStateException("Facility type " + type + " NOT FOUND"));
        return new OrionPartyExperienceInfoFactory.OrionExperienceInfo(textWithAccessibility, null, 2, null);
    }
}
