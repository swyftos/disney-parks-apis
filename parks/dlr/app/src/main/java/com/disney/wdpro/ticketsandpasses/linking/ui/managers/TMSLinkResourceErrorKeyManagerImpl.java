package com.disney.wdpro.ticketsandpasses.linking.ui.managers;

import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.service.FailureReason;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/TMSLinkResourceErrorKeyManagerImpl;", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceErrorKeyManager;", "<init>", "()V", "getKey", "", "failureReason", "Lcom/disney/wdpro/ticketsandpasses/service/FailureReason;", "Companion", "tickets-and-passes-linking_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public final class TMSLinkResourceErrorKeyManagerImpl implements LinkResourceErrorKeyManager {

    @NotNull
    private static final String DEFAULT_KEY = "500";

    @Metadata(k = 3, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FailureReason.values().length];
            try {
                iArr[FailureReason.ALREADY_LINKED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FailureReason.INELIGIBLE_TICKET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FailureReason.SHARES_LIMIT_REACHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FailureReason.TOO_MANY_FAILED_ATTEMPTS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FailureReason.ENTITLEMENT_TOO_MANY_FAILED_ATTEMPTS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FailureReason.INVALID_INPUT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[FailureReason.VALIDATION_FAILED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[FailureReason.TICKET_NOT_FOUND.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[FailureReason.SERVICE_ERROR.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceErrorKeyManager
    @NotNull
    public String getKey(@NotNull FailureReason failureReason) {
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        switch (WhenMappings.$EnumSwitchMapping$0[failureReason.ordinal()]) {
            case 1:
                return "400";
            case TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE /* 2 */:
                return "410";
            case 3:
                return "409";
            case 4:
            case 5:
                return "403";
            case 6:
            case 7:
            case 8:
                return "404";
            case 9:
            default:
                return DEFAULT_KEY;
        }
    }
}
