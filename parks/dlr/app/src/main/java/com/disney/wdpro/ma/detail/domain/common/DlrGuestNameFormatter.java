package com.disney.wdpro.ma.detail.domain.common;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSCommon;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0010\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005¢\u0006\u0004\b\u0006\u0010\u0007JE\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0002\u0010\u0011R\u0018\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/common/DlrGuestNameFormatter;", "Lcom/disney/wdpro/ma/detail/domain/common/GuestNameFormatter;", "dynamicData", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDocument;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDynamicData;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "formatFullName", "", "firstName", "lastName", "isActiveAccountHolder", "", "isPrimary", "mepSerialNumber", "id", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ZLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class DlrGuestNameFormatter implements GuestNameFormatter {

    @NotNull
    private final MagicAccessDynamicData<MADetailCMSDocument> dynamicData;

    @Inject
    public DlrGuestNameFormatter(@NotNull MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicData");
        this.dynamicData = magicAccessDynamicData;
    }

    @Override // com.disney.wdpro.ma.detail.domain.common.GuestNameFormatter
    @NotNull
    public String formatFullName(@Nullable String firstName, @Nullable String lastName, @Nullable Boolean isActiveAccountHolder, boolean isPrimary, @Nullable String mepSerialNumber, @NotNull String id) {
        String str;
        String strSubstring;
        String idEnding;
        String guestPass;
        String registeredGuestTitle;
        Intrinsics.checkNotNullParameter(id, "id");
        MADetailCMSDocument mADetailCMSDocument = (MADetailCMSDocument) this.dynamicData.getDocument();
        MADetailCMSCommon common = mADetailCMSDocument != null ? mADetailCMSDocument.getCommon() : null;
        if (isPrimary) {
            if (common == null || (registeredGuestTitle = common.getRegisteredGuestTitle()) == null) {
                registeredGuestTitle = "(Registered)";
            }
            str = " " + registeredGuestTitle;
        } else {
            str = "";
        }
        if (isValidMepSerialNumber(mepSerialNumber)) {
            if (common == null || (guestPass = common.getGuestPass()) == null) {
                guestPass = "Guest Pass";
            }
            return guestPass + " " + mepSerialNumber + str;
        }
        if (firstName != null && firstName.length() == 0) {
            if ((lastName != null ? StringsKt.toIntOrNull(lastName) : null) != null) {
                if (common == null || (idEnding = common.getIdEnding()) == null) {
                    idEnding = "ID Ending in";
                }
                return idEnding + " " + lastName + str;
            }
        }
        if (id.length() >= 4) {
            strSubstring = id.substring(id.length() - 4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = "";
        }
        if (firstName == null) {
            firstName = "";
        }
        if (lastName == null) {
            lastName = "";
        }
        return StringsKt.trim(firstName + " " + lastName + " " + strSubstring + str).toString();
    }

    @Override // com.disney.wdpro.ma.detail.domain.common.GuestNameFormatter
    public /* bridge */ boolean isValidMepSerialNumber(@Nullable String str) {
        return super.isValidMepSerialNumber(str);
    }
}
