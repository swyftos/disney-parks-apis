package com.disney.wdpro.ticketsandpasses.linking.ui.managers;

import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.linking.LinkingResourceConstants;
import com.disney.wdpro.ticketsandpasses.service.FailureReason;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&J\u001a\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H&J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017H&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceManager;", "", "getManualFieldType", "", "getAssignmentText", "key", "getFormattedCode", "code", "getCodeCaptureText", "getManualEntryPlaceholder", "alphaNumericAvailable", "", "getFindCodeIdText", "getFindCodeIdTicketsInfo", "getFindCodeIdTicketImageAccessibilityText", "getFindCodeIdPassImageAccessibilityText", "getErrorMessage", "failureReason", "Lcom/disney/wdpro/ticketsandpasses/service/FailureReason;", "getErrorTitle", "getErrorButtonText", "getErrorUrl", "getFindCodeIdSortedTicketImageResources", "", "Lcom/disney/wdpro/ticketsandpasses/linking/LinkingResourceConstants$TicketImage;", "getFindCodeIdSortedPassImageResources", "Lcom/disney/wdpro/ticketsandpasses/linking/LinkingResourceConstants$PassImage;", "getValidationRegex", "tickets-and-passes-linking_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public interface LinkResourceManager {
    @NotNull
    String getAssignmentText(@NotNull String key);

    @NotNull
    String getCodeCaptureText(@NotNull String key);

    @NotNull
    String getErrorButtonText(@NotNull FailureReason failureReason);

    @NotNull
    String getErrorButtonText(@NotNull String key);

    @NotNull
    String getErrorMessage(@NotNull FailureReason failureReason);

    @NotNull
    String getErrorMessage(@NotNull String key);

    @NotNull
    String getErrorTitle(@NotNull FailureReason failureReason);

    @NotNull
    String getErrorTitle(@NotNull String key);

    @NotNull
    String getErrorUrl(@NotNull FailureReason failureReason);

    @NotNull
    String getErrorUrl(@NotNull String key);

    @NotNull
    String getFindCodeIdPassImageAccessibilityText(@NotNull String key);

    @NotNull
    List<LinkingResourceConstants.PassImage> getFindCodeIdSortedPassImageResources();

    @NotNull
    List<LinkingResourceConstants.TicketImage> getFindCodeIdSortedTicketImageResources();

    @NotNull
    String getFindCodeIdText(@NotNull String key);

    @NotNull
    String getFindCodeIdTicketImageAccessibilityText(@NotNull String key);

    @NotNull
    String getFindCodeIdTicketsInfo();

    @NotNull
    String getFormattedCode(@NotNull String key, @Nullable String code);

    @NotNull
    String getManualEntryPlaceholder(boolean alphaNumericAvailable);

    @NotNull
    String getManualFieldType();

    @NotNull
    String getValidationRegex(@NotNull String key);
}
