package com.disney.wdpro.ma.das.domain.common;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.domain.type.DasGuestAccountType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/common/DefaultDasGuestAccountTypeHelper;", "Lcom/disney/wdpro/ma/das/domain/common/DasGuestAccountTypeHelper;", "Lcom/disney/wdpro/ma/das/domain/common/DasGuestMepSerialNumberValidator;", "<init>", "()V", "getAccountType", "Lcom/disney/wdpro/ma/das/domain/type/DasGuestAccountType;", "active", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "mepSerialNumber", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Ljava/lang/Boolean;Ljava/lang/String;)Lcom/disney/wdpro/ma/das/domain/type/DasGuestAccountType;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DefaultDasGuestAccountTypeHelper implements DasGuestAccountTypeHelper, DasGuestMepSerialNumberValidator {
    @Inject
    public DefaultDasGuestAccountTypeHelper() {
    }

    @Override // com.disney.wdpro.ma.das.domain.common.DasGuestAccountTypeHelper
    @NotNull
    public DasGuestAccountType getAccountType(@Nullable Boolean active, @Nullable String mepSerialNumber) {
        if (Intrinsics.areEqual(active, Boolean.TRUE)) {
            return DasGuestAccountType.ACCOUNT_HOLDER;
        }
        return isValid(mepSerialNumber) ? DasGuestAccountType.CAST : DasGuestAccountType.MANAGED;
    }

    @Override // com.disney.wdpro.ma.das.domain.common.DasGuestMepSerialNumberValidator
    public /* bridge */ boolean isValid(@Nullable String str) {
        return super.isValid(str);
    }
}
