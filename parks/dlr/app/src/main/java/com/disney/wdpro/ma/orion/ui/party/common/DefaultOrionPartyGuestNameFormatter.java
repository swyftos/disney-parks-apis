package com.disney.wdpro.ma.orion.ui.party.common;

import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.opp.dine.data.services.order.model.GuestMetadata;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 \u001b2\u00020\u00012\u00020\u0002:\u0001\u001bB\u001b\b\u0007\u0012\u0010\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u0006¢\u0006\u0004\b\u0007\u0010\bJM\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0002\u0010\u0017J\"\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0012H\u0016R\u0018\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\u0004\u0018\u00010\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/DefaultOrionPartyGuestNameFormatter;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestNameFormatter;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestMepSerialNumberValidator;", "dynamicData", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDynamicData;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "common", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent;", "getCommon", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent;", "formatFullName", "", GuestMetadata.FIRST_NAME, GuestMetadata.LAST_NAME, "isActiveAccountHolder", "", "mepSerialNumber", OrionDeepLinkConstants.ID_KEY, "usesAdmissionTypeIcons", "isDLR", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;ZZ)Ljava/lang/String;", "formatDisplayName", "displayedText", "isAccountHolder", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DefaultOrionPartyGuestNameFormatter implements OrionPartyGuestNameFormatter, OrionPartyGuestMepSerialNumberValidator {

    @NotNull
    private static final String CURRENT_USER_SUFFIX_DEFAULT = "(Me)";

    @NotNull
    private static final String GUEST_PASS_DEFAULT = "Guest Pass";

    @NotNull
    private static final String ID_ENDING_DEFAULT = "ID Ending";

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> dynamicData;
    public static final int $stable = 8;

    @Inject
    public DefaultOrionPartyGuestNameFormatter(@NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicData");
        this.dynamicData = magicAccessDynamicData;
    }

    private final CommonContent getCommon() {
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.dynamicData.getDocument();
        if (orionCMSDocument != null) {
            return orionCMSDocument.getCommon();
        }
        return null;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyGuestNameFormatter
    @NotNull
    public String formatDisplayName(@Nullable String displayedText, boolean isAccountHolder, boolean isDLR) {
        String currentUserSuffix;
        String string;
        String strReplace$default;
        CommonContent common = getCommon();
        if (common == null || (currentUserSuffix = common.getCurrentUserSuffix()) == null) {
            currentUserSuffix = CURRENT_USER_SUFFIX_DEFAULT;
        }
        String str = "";
        if (displayedText == null || (strReplace$default = StringsKt.replace$default(displayedText, " (Me)", "", false, 4, (Object) null)) == null || (string = StringsKt.trim(strReplace$default).toString()) == null) {
            string = "";
        }
        if (isAccountHolder && !isDLR) {
            str = OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + currentUserSuffix;
        }
        return string + str;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x009c  */
    /* JADX WARN: Code duplicated, block: B:49:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00af  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b3  */
    /* JADX WARN: Instruction removed from duplicated block: B:59:0x00b3, please report this as an issue */
    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyGuestNameFormatter
    @NotNull
    public String formatFullName(@Nullable String firstName, @Nullable String lastName, @Nullable Boolean isActiveAccountHolder, @Nullable String mepSerialNumber, @NotNull String id, boolean usesAdmissionTypeIcons, boolean isDLR) {
        String currentUserSuffix;
        String guestPass;
        String string;
        String str;
        boolean z;
        Intrinsics.checkNotNullParameter(id, OrionDeepLinkConstants.ID_KEY);
        CommonContent common = getCommon();
        if (common == null || (currentUserSuffix = common.getCurrentUserSuffix()) == null) {
            currentUserSuffix = CURRENT_USER_SUFFIX_DEFAULT;
        }
        CommonContent common2 = getCommon();
        if (common2 == null || (guestPass = common2.getGuestPass()) == null) {
            guestPass = GUEST_PASS_DEFAULT;
        }
        CommonContent common3 = getCommon();
        if (common3 == null || (string = common3.getIdEnding()) == null) {
            string = ID_ENDING_DEFAULT;
        }
        if (isValid(mepSerialNumber)) {
            return guestPass + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + mepSerialNumber;
        }
        String strSubstring = "";
        if (firstName == null) {
            firstName = "";
        }
        if (lastName == null) {
            lastName = "";
        }
        if (!(isActiveAccountHolder != null ? isActiveAccountHolder.booleanValue() : false) || isDLR) {
            str = "";
        } else {
            str = OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + currentUserSuffix;
        }
        if (usesAdmissionTypeIcons && id.length() >= 4) {
            strSubstring = id.substring(id.length() - 4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        if (usesAdmissionTypeIcons) {
            if (!(firstName.length() == 0) || !Intrinsics.areEqual(lastName, strSubstring)) {
                if (usesAdmissionTypeIcons) {
                    if (firstName.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        if (!(lastName.length() == 0)) {
                            string = StringsKt.trim(firstName + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + lastName).toString();
                        }
                    } else {
                        string = StringsKt.trim(firstName + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + lastName).toString();
                    }
                } else {
                    string = StringsKt.trim(firstName + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + lastName).toString();
                }
            }
        } else if (usesAdmissionTypeIcons) {
            string = StringsKt.trim(firstName + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + lastName).toString();
        } else {
            if (firstName.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                string = StringsKt.trim(firstName + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + lastName).toString();
            } else {
                if (!(lastName.length() == 0)) {
                    string = StringsKt.trim(firstName + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + lastName).toString();
                }
            }
        }
        return StringsKt.trim(string + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + strSubstring).toString() + str;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyGuestMepSerialNumberValidator
    public /* bridge */ boolean isValid(@Nullable String str) {
        return super.isValid(str);
    }
}
