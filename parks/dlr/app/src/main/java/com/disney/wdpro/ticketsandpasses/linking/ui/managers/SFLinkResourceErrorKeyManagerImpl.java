package com.disney.wdpro.ticketsandpasses.linking.ui.managers;

import android.content.Context;
import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConstants;
import com.disney.wdpro.ticketsandpasses.linking.R;
import com.disney.wdpro.ticketsandpasses.service.FailureReason;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/SFLinkResourceErrorKeyManagerImpl;", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceErrorKeyManager;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "getKey", "", "failureReason", "Lcom/disney/wdpro/ticketsandpasses/service/FailureReason;", "tickets-and-passes-linking_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public final class SFLinkResourceErrorKeyManagerImpl implements LinkResourceErrorKeyManager {

    @NotNull
    private final Context context;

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
                iArr[FailureReason.INVALID_INPUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FailureReason.VALIDATION_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FailureReason.TICKET_NOT_FOUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FailureReason.TOO_MANY_FAILED_ATTEMPTS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FailureReason.ENTITLEMENT_TOO_MANY_FAILED_ATTEMPTS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[FailureReason.SHARES_LIMIT_REACHED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[FailureReason.INELIGIBLE_TICKET.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[FailureReason.TICKET_LIMIT_REACHED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[FailureReason.SERVICE_ERROR.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SFLinkResourceErrorKeyManagerImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceErrorKeyManager
    @NotNull
    public String getKey(@NotNull FailureReason failureReason) {
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        switch (WhenMappings.$EnumSwitchMapping$0[failureReason.ordinal()]) {
            case 1:
                return EntitlementLinkingConstants.ALREADY_CONSUMED;
            case TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE /* 2 */:
            case 3:
            case 4:
                return EntitlementLinkingConstants.INVALID_INPUT;
            case 5:
                return EntitlementLinkingConstants.GUEST_TOO_MANY_FAILED_ATTEMPTS;
            case 6:
                return EntitlementLinkingConstants.ENTITLEMENT_TOO_MANY_FAILED_ATTEMPTS;
            case 7:
                String string = this.context.getString(R.string.tickets_and_passes_linking_share_limit_reached);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            case 8:
                return EntitlementLinkingConstants.INELIGIBLE_TICKET;
            case 9:
                return EntitlementLinkingConstants.TICKET_LIMIT_REACHED;
            case 10:
                return EntitlementLinkingConstants.SERVICE_ERROR;
            default:
                return "default";
        }
    }
}
