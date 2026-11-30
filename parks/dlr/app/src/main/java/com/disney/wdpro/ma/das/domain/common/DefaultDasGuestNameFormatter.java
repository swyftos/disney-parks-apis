package com.disney.wdpro.ma.das.domain.common;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J]\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0002\u0010\u0012J;\u0010\u0013\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0002\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/common/DefaultDasGuestNameFormatter;", "Lcom/disney/wdpro/ma/das/domain/common/DasGuestNameFormatter;", "Lcom/disney/wdpro/ma/das/domain/common/DasGuestMepSerialNumberValidator;", "<init>", "()V", "formatFullName", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "usesAdmissionTypeIcons", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "guestId", "qualifierContent", "Lcom/disney/wdpro/ma/das/domain/common/DasGuestQualifierContent;", "firstName", "lastName", "isActiveAccountHolder", "isPrimary", "isDLR", "idEndingLabel", "(ZLjava/lang/String;Lcom/disney/wdpro/ma/das/domain/common/DasGuestQualifierContent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;ZLjava/lang/String;)Ljava/lang/String;", "formatDisplayedText", "displayedText", "hideLoggedInUserQualifier", "(Lcom/disney/wdpro/ma/das/domain/common/DasGuestQualifierContent;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Z)Ljava/lang/String;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DefaultDasGuestNameFormatter implements DasGuestNameFormatter, DasGuestMepSerialNumberValidator {
    @Inject
    public DefaultDasGuestNameFormatter() {
    }

    @Override // com.disney.wdpro.ma.das.domain.common.DasGuestDisplayedTextFormatter
    @NotNull
    public String formatDisplayedText(@NotNull DasGuestQualifierContent qualifierContent, @Nullable String displayedText, @Nullable Boolean isActiveAccountHolder, @Nullable Boolean isPrimary, boolean hideLoggedInUserQualifier) {
        String string;
        String str;
        String strReplace$default;
        Intrinsics.checkNotNullParameter(qualifierContent, "qualifierContent");
        boolean zBooleanValue = isActiveAccountHolder != null ? isActiveAccountHolder.booleanValue() : false;
        String str2 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        if (displayedText == null || (strReplace$default = StringsKt.replace$default(displayedText, " (Me)", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, false, 4, (Object) null)) == null || (string = StringsKt.trim(strReplace$default).toString()) == null) {
            string = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        }
        if (!zBooleanValue || hideLoggedInUserQualifier) {
            str = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        } else {
            str = " " + qualifierContent.getLoggedInUserQualifier();
        }
        if (isPrimary != null ? isPrimary.booleanValue() : false) {
            str2 = " " + qualifierContent.getPrimaryUserQualifier();
        }
        return string + str + str2;
    }

    @Override // com.disney.wdpro.ma.das.domain.common.DasGuestNameFormatter
    @NotNull
    public String formatFullName(boolean usesAdmissionTypeIcons, @NotNull String guestId, @NotNull DasGuestQualifierContent qualifierContent, @Nullable String firstName, @Nullable String lastName, @Nullable Boolean isActiveAccountHolder, @Nullable Boolean isPrimary, boolean isDLR, @NotNull String idEndingLabel) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(qualifierContent, "qualifierContent");
        Intrinsics.checkNotNullParameter(idEndingLabel, "idEndingLabel");
        String strSubstring = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        if (firstName == null) {
            firstName = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        }
        if (lastName == null) {
            lastName = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        }
        if (usesAdmissionTypeIcons && guestId.length() >= 4) {
            strSubstring = guestId.substring(guestId.length() - 4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        if ((!isDLR || firstName.length() != 0 || !Intrinsics.areEqual(lastName, strSubstring)) && (!isDLR || firstName.length() != 0 || lastName.length() != 0)) {
            idEndingLabel = StringsKt.trim(firstName + " " + lastName).toString();
        }
        return formatDisplayedText(qualifierContent, StringsKt.trim(idEndingLabel + " " + strSubstring).toString(), isActiveAccountHolder, isPrimary, isDLR);
    }

    @Override // com.disney.wdpro.ma.das.domain.common.DasGuestMepSerialNumberValidator
    public /* bridge */ boolean isValid(@Nullable String str) {
        return super.isValid(str);
    }
}
