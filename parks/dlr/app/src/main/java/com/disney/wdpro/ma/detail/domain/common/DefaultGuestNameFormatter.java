package com.disney.wdpro.ma.detail.domain.common;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSCommon;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0010\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005¢\u0006\u0004\b\u0006\u0010\u0007JE\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0002\u0010\u0011R\u0018\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/common/DefaultGuestNameFormatter;", "Lcom/disney/wdpro/ma/detail/domain/common/GuestNameFormatter;", "dynamicData", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDocument;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDynamicData;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "formatFullName", "", "firstName", "lastName", "isActiveAccountHolder", "", "isPrimary", "mepSerialNumber", "id", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ZLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class DefaultGuestNameFormatter implements GuestNameFormatter {

    @NotNull
    private final MagicAccessDynamicData<MADetailCMSDocument> dynamicData;

    @Inject
    public DefaultGuestNameFormatter(@NotNull MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicData");
        this.dynamicData = magicAccessDynamicData;
    }

    @Override // com.disney.wdpro.ma.detail.domain.common.GuestNameFormatter
    @NotNull
    public String formatFullName(@Nullable String firstName, @Nullable String lastName, @Nullable Boolean isActiveAccountHolder, boolean isPrimary, @Nullable String mepSerialNumber, @NotNull String id) {
        String str;
        String registeredGuestTitle;
        String currentUserSuffix;
        String guestPass;
        Intrinsics.checkNotNullParameter(id, "id");
        MADetailCMSDocument mADetailCMSDocument = (MADetailCMSDocument) this.dynamicData.getDocument();
        MADetailCMSCommon common = mADetailCMSDocument != null ? mADetailCMSDocument.getCommon() : null;
        if (isValidMepSerialNumber(mepSerialNumber)) {
            if (common == null || (guestPass = common.getGuestPass()) == null) {
                guestPass = "Guest Pass";
            }
            return guestPass + " " + mepSerialNumber;
        }
        String str2 = "";
        if (firstName == null) {
            firstName = "";
        }
        if (lastName == null) {
            lastName = "";
        }
        if (isActiveAccountHolder != null ? isActiveAccountHolder.booleanValue() : false) {
            if (common == null || (currentUserSuffix = common.getCurrentUserSuffix()) == null) {
                currentUserSuffix = "(Me)";
            }
            str = " " + currentUserSuffix;
        } else {
            str = "";
        }
        if (isPrimary) {
            if (common == null || (registeredGuestTitle = common.getRegisteredGuestTitle()) == null) {
                registeredGuestTitle = "(Registered)";
            }
            str2 = " " + registeredGuestTitle;
        }
        return firstName + " " + lastName + str + str2;
    }

    @Override // com.disney.wdpro.ma.detail.domain.common.GuestNameFormatter
    public /* bridge */ boolean isValidMepSerialNumber(@Nullable String str) {
        return super.isValidMepSerialNumber(str);
    }
}
