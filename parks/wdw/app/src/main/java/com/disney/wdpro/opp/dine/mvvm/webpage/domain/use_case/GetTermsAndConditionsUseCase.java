package com.disney.wdpro.opp.dine.mvvm.webpage.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.mvvm.core.ext.FacilityExtensionsKt;
import com.disney.wdpro.opp.dine.mvvm.webpage.domain.model.TermsAndConditionsModel;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.disney.wdpro.opp.dine.util.OppDineAssetManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0015H\u0086\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/webpage/domain/use_case/GetTermsAndConditionsUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "assetManager", "Lcom/disney/wdpro/opp/dine/util/OppDineAssetManager;", "oppSession", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "oppConfiguration", "Lcom/disney/wdpro/opp/dine/common/OppConfiguration;", "copyProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "<init>", "(Lcom/disney/wdpro/opp/dine/util/OppDineAssetManager;Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/opp/dine/common/OppConfiguration;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", "getAssetManager", "()Lcom/disney/wdpro/opp/dine/util/OppDineAssetManager;", "getOppSession", "()Lcom/disney/wdpro/opp/dine/common/OppSession;", "getOppConfiguration", "()Lcom/disney/wdpro/opp/dine/common/OppConfiguration;", "getCopyProvider", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "invoke", "Lcom/disney/wdpro/opp/dine/mvvm/webpage/domain/model/TermsAndConditionsModel;", "termsAndConditionsData", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getTermsAndConditionsData", "()Ljava/lang/String;", "termsAndConditionsRestaurantFile", "getTermsAndConditionsRestaurantFile", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GetTermsAndConditionsUseCase {

    @NotNull
    private static final String ASSETS_DIRECTORY_URL = "file:///android_asset/";

    @NotNull
    private static final String OPP_TERMS_AND_CONDITIONS_FILE = "OppTermsAndConditions.html";

    @NotNull
    private static final String OPP_TERMS_AND_CONDITIONS_FILE_TAX_INCLUSIVE = "OppTermsAndConditionsTaxInclusive.html";

    @NotNull
    private static final String PLACE_HOLDER = "%tnc%";

    @NotNull
    private static final String TERMS_AND_CONDITIONS_FILE = "TermsAndConditions.html";

    @NotNull
    private final OppDineAssetManager assetManager;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final OppConfiguration oppConfiguration;

    @NotNull
    private final OppSession oppSession;
    public static final int $stable = 8;

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Facility.FacilityType.values().length];
            try {
                iArr[Facility.FacilityType.MERCHANDISE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Facility.FacilityType.RESTAURANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public GetTermsAndConditionsUseCase(@NotNull OppDineAssetManager oppDineAssetManager, @NotNull OppSession oppSession, @NotNull OppConfiguration oppConfiguration, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(oppDineAssetManager, "assetManager");
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(oppConfiguration, "oppConfiguration");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.assetManager = oppDineAssetManager;
        this.oppSession = oppSession;
        this.oppConfiguration = oppConfiguration;
        this.copyProvider = mobileOrderCopyProvider;
    }

    private final String getTermsAndConditionsData() {
        Facility.FacilityType facilityType = this.oppSession.getFacilityType();
        int i = facilityType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[facilityType.ordinal()];
        if (i != 1) {
            return i != 2 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : getTermsAndConditionsRestaurantFile();
        }
        String fileDataAsString = this.assetManager.getFileDataAsString(this.oppConfiguration.getMerchandiseTermsAndConditionsFile());
        Intrinsics.checkNotNullExpressionValue(fileDataAsString, "getFileDataAsString(...)");
        return fileDataAsString;
    }

    private final String getTermsAndConditionsRestaurantFile() {
        Facility facility = this.oppSession.getFacility();
        Intrinsics.checkNotNullExpressionValue(facility, "getFacility(...)");
        String fileDataAsString = FacilityExtensionsKt.isTaxInclusiveLocation(facility) ? this.assetManager.getFileDataAsString(OPP_TERMS_AND_CONDITIONS_FILE_TAX_INCLUSIVE) : this.assetManager.getFileDataAsString(OPP_TERMS_AND_CONDITIONS_FILE);
        Intrinsics.checkNotNull(fileDataAsString);
        return fileDataAsString;
    }

    @NotNull
    public final OppDineAssetManager getAssetManager() {
        return this.assetManager;
    }

    @NotNull
    public final MobileOrderCopyProvider getCopyProvider() {
        return this.copyProvider;
    }

    @NotNull
    public final OppConfiguration getOppConfiguration() {
        return this.oppConfiguration;
    }

    @NotNull
    public final OppSession getOppSession() {
        return this.oppSession;
    }

    @NotNull
    public final TermsAndConditionsModel invoke() {
        String fileDataAsString = this.assetManager.getFileDataAsString(TERMS_AND_CONDITIONS_FILE);
        Intrinsics.checkNotNull(fileDataAsString);
        return new TermsAndConditionsModel(this.copyProvider.getTermsAndConditionsHeader(), StringsKt.replace$default(fileDataAsString, PLACE_HOLDER, getTermsAndConditionsData(), false, 4, (Object) null), "file:///android_asset/TermsAndConditions.html");
    }
}
