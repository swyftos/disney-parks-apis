package com.disney.wdpro.eservices_ui.olci.mvp.model;

import android.app.Activity;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.GeneralInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.TermsAndConditionsSection;
import com.disney.wdpro.eservices_ui.olci.utils.ParsingUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/model/TermsModel;", "Lcom/disney/wdpro/eservices_ui/olci/mvp/model/OlciModel;", "parsingUtils", "Lcom/disney/wdpro/eservices_ui/olci/utils/ParsingUtils;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/utils/ParsingUtils;)V", "getTermsAndConditions", "", "activity", "Landroid/app/Activity;", "getTermsAndConditionsSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/TermsAndConditionsSection;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class TermsModel extends OlciModel {
    public static final int $stable = 8;

    @NotNull
    private final ParsingUtils parsingUtils;

    @Inject
    public TermsModel(@NotNull ParsingUtils parsingUtils) {
        Intrinsics.checkNotNullParameter(parsingUtils, "parsingUtils");
        this.parsingUtils = parsingUtils;
    }

    @NotNull
    public CharSequence getTermsAndConditions(@Nullable Activity activity) {
        String termsConditions;
        GeneralInfo generalInfo;
        ParsingUtils parsingUtils = this.parsingUtils;
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        if (roomCheckInDetails == null || (generalInfo = roomCheckInDetails.getGeneralInfo()) == null || (termsConditions = generalInfo.getTermsConditions()) == null) {
            termsConditions = "";
        }
        CharSequence parsedString$default = ParsingUtils.getParsedString$default(parsingUtils, termsConditions, 0, 2, null);
        return parsedString$default == null ? "" : parsedString$default;
    }

    @NotNull
    public TermsAndConditionsSection getTermsAndConditionsSection(@Nullable Activity activity) {
        TermsAndConditionsSection termsAndConditionsSection;
        CheckInStaticContent olciStaticContent = getOlciStaticContent(activity);
        return (olciStaticContent == null || (termsAndConditionsSection = olciStaticContent.getTermsAndConditionsSection()) == null) ? new TermsAndConditionsSection(null, null, null, null, null, null, 63, null) : termsAndConditionsSection;
    }
}
