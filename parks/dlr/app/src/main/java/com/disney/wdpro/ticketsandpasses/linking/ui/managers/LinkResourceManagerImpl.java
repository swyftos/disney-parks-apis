package com.disney.wdpro.ticketsandpasses.linking.ui.managers;

import com.disney.wdpro.dash.g;
import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConfiguration;
import com.disney.wdpro.ticketsandpasses.linking.LinkingResourceConstants;
import com.disney.wdpro.ticketsandpasses.linking.couchbase.CommerceLinking;
import com.disney.wdpro.ticketsandpasses.linking.couchbase.CommerceLinkingRepository;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.FailureReason;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 $2\u00020\u0001:\u0001$B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\u001a\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\b\u0010\u0015\u001a\u00020\u000bH\u0016J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\u0010\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\u0010\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\u0010\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0016J\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001fH\u0016J\u0010\u0010#\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceManagerImpl;", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceManager;", "entitlementLinkingConfiguration", "Lcom/disney/wdpro/ticketsandpasses/linking/EntitlementLinkingConfiguration;", "commerceLinkingRepository", "Lcom/disney/wdpro/ticketsandpasses/linking/couchbase/CommerceLinkingRepository;", "linkResourceErrorKeyManager", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceErrorKeyManager;", "<init>", "(Lcom/disney/wdpro/ticketsandpasses/linking/EntitlementLinkingConfiguration;Lcom/disney/wdpro/ticketsandpasses/linking/couchbase/CommerceLinkingRepository;Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceErrorKeyManager;)V", "getManualFieldType", "", "getAssignmentText", "key", "getFormattedCode", "code", "getCodeCaptureText", "getManualEntryPlaceholder", "alphaNumericAvailable", "", "getFindCodeIdText", "getFindCodeIdTicketsInfo", "getFindCodeIdTicketImageAccessibilityText", "getFindCodeIdPassImageAccessibilityText", "getErrorMessage", "failureReason", "Lcom/disney/wdpro/ticketsandpasses/service/FailureReason;", "getErrorTitle", "getErrorButtonText", "getErrorUrl", "getFindCodeIdSortedTicketImageResources", "", "Lcom/disney/wdpro/ticketsandpasses/linking/LinkingResourceConstants$TicketImage;", "getFindCodeIdSortedPassImageResources", "Lcom/disney/wdpro/ticketsandpasses/linking/LinkingResourceConstants$PassImage;", "getValidationRegex", "Companion", "tickets-and-passes-linking_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkResourceManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkResourceManagerImpl.kt\ncom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceManagerImpl\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,231:1\n37#2,2:232\n37#2,2:236\n13805#3,2:234\n13805#3,2:238\n*S KotlinDebug\n*F\n+ 1 LinkResourceManagerImpl.kt\ncom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceManagerImpl\n*L\n191#1:232,2\n210#1:236,2\n194#1:234,2\n213#1:238,2\n*E\n"})
public final class LinkResourceManagerImpl implements LinkResourceManager {

    @NotNull
    private static final String DEFAULT_STRING = "";
    private static final int LAST_FOUR_DIGITS_OF_ENTITLEMENT_ID = 4;

    @NotNull
    private final CommerceLinkingRepository commerceLinkingRepository;

    @NotNull
    private final EntitlementLinkingConfiguration entitlementLinkingConfiguration;

    @NotNull
    private final LinkResourceErrorKeyManager linkResourceErrorKeyManager;

    public LinkResourceManagerImpl(@NotNull EntitlementLinkingConfiguration entitlementLinkingConfiguration, @NotNull CommerceLinkingRepository commerceLinkingRepository, @NotNull LinkResourceErrorKeyManager linkResourceErrorKeyManager) {
        Intrinsics.checkNotNullParameter(entitlementLinkingConfiguration, "entitlementLinkingConfiguration");
        Intrinsics.checkNotNullParameter(commerceLinkingRepository, "commerceLinkingRepository");
        Intrinsics.checkNotNullParameter(linkResourceErrorKeyManager, "linkResourceErrorKeyManager");
        this.entitlementLinkingConfiguration = entitlementLinkingConfiguration;
        this.commerceLinkingRepository = commerceLinkingRepository;
        this.linkResourceErrorKeyManager = linkResourceErrorKeyManager;
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager
    @NotNull
    public String getAssignmentText(@NotNull String key) {
        g<CommerceLinking> commerceLinking;
        CommerceLinking commerceLinking2;
        CommerceLinking.Strings strings;
        Map<String, String> assignment;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceLinking> commerceLinking3 = this.commerceLinkingRepository.getCommerceLinking();
        return ((commerceLinking3 != null && commerceLinking3.isEmpty()) || (commerceLinking = this.commerceLinkingRepository.getCommerceLinking()) == null || (commerceLinking2 = (CommerceLinking) CollectionsKt.firstOrNull(commerceLinking)) == null || (strings = commerceLinking2.getStrings()) == null || (assignment = strings.getAssignment()) == null || (orDefault = assignment.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager
    @NotNull
    public String getCodeCaptureText(@NotNull String key) {
        g<CommerceLinking> commerceLinking;
        CommerceLinking commerceLinking2;
        CommerceLinking.Strings strings;
        Map<String, String> codeCapture;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceLinking> commerceLinking3 = this.commerceLinkingRepository.getCommerceLinking();
        return ((commerceLinking3 != null && commerceLinking3.isEmpty()) || (commerceLinking = this.commerceLinkingRepository.getCommerceLinking()) == null || (commerceLinking2 = (CommerceLinking) CollectionsKt.firstOrNull(commerceLinking)) == null || (strings = commerceLinking2.getStrings()) == null || (codeCapture = strings.getCodeCapture()) == null || (orDefault = codeCapture.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager
    @NotNull
    public String getErrorButtonText(@NotNull FailureReason failureReason) {
        g<CommerceLinking> commerceLinking;
        CommerceLinking commerceLinking2;
        CommerceLinking.Strings strings;
        Map<String, CommerceLinking.ErrorMessage> errorMessages;
        CommerceLinking.ErrorMessage errorMessage;
        String buttonText;
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        g<CommerceLinking> commerceLinking3 = this.commerceLinkingRepository.getCommerceLinking();
        return ((commerceLinking3 != null && commerceLinking3.isEmpty()) || (commerceLinking = this.commerceLinkingRepository.getCommerceLinking()) == null || (commerceLinking2 = (CommerceLinking) CollectionsKt.firstOrNull(commerceLinking)) == null || (strings = commerceLinking2.getStrings()) == null || (errorMessages = strings.getErrorMessages()) == null || (errorMessage = errorMessages.get(this.linkResourceErrorKeyManager.getKey(failureReason))) == null || (buttonText = errorMessage.getButtonText()) == null) ? "" : buttonText;
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager
    @NotNull
    public String getErrorMessage(@NotNull FailureReason failureReason) {
        g<CommerceLinking> commerceLinking;
        CommerceLinking commerceLinking2;
        CommerceLinking.Strings strings;
        Map<String, CommerceLinking.ErrorMessage> errorMessages;
        CommerceLinking.ErrorMessage errorMessage;
        String message;
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        g<CommerceLinking> commerceLinking3 = this.commerceLinkingRepository.getCommerceLinking();
        return ((commerceLinking3 != null && commerceLinking3.isEmpty()) || (commerceLinking = this.commerceLinkingRepository.getCommerceLinking()) == null || (commerceLinking2 = (CommerceLinking) CollectionsKt.firstOrNull(commerceLinking)) == null || (strings = commerceLinking2.getStrings()) == null || (errorMessages = strings.getErrorMessages()) == null || (errorMessage = errorMessages.get(this.linkResourceErrorKeyManager.getKey(failureReason))) == null || (message = errorMessage.getMessage()) == null) ? "" : message;
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager
    @NotNull
    public String getErrorTitle(@NotNull FailureReason failureReason) {
        g<CommerceLinking> commerceLinking;
        CommerceLinking commerceLinking2;
        CommerceLinking.Strings strings;
        Map<String, CommerceLinking.ErrorMessage> errorMessages;
        CommerceLinking.ErrorMessage errorMessage;
        String title;
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        g<CommerceLinking> commerceLinking3 = this.commerceLinkingRepository.getCommerceLinking();
        return ((commerceLinking3 != null && commerceLinking3.isEmpty()) || (commerceLinking = this.commerceLinkingRepository.getCommerceLinking()) == null || (commerceLinking2 = (CommerceLinking) CollectionsKt.firstOrNull(commerceLinking)) == null || (strings = commerceLinking2.getStrings()) == null || (errorMessages = strings.getErrorMessages()) == null || (errorMessage = errorMessages.get(this.linkResourceErrorKeyManager.getKey(failureReason))) == null || (title = errorMessage.getTitle()) == null) ? "" : title;
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager
    @NotNull
    public String getErrorUrl(@NotNull FailureReason failureReason) {
        g<CommerceLinking> commerceLinking;
        CommerceLinking commerceLinking2;
        CommerceLinking.Strings strings;
        Map<String, CommerceLinking.ErrorMessage> errorMessages;
        CommerceLinking.ErrorMessage errorMessage;
        String url;
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        g<CommerceLinking> commerceLinking3 = this.commerceLinkingRepository.getCommerceLinking();
        return ((commerceLinking3 != null && commerceLinking3.isEmpty()) || (commerceLinking = this.commerceLinkingRepository.getCommerceLinking()) == null || (commerceLinking2 = (CommerceLinking) CollectionsKt.firstOrNull(commerceLinking)) == null || (strings = commerceLinking2.getStrings()) == null || (errorMessages = strings.getErrorMessages()) == null || (errorMessage = errorMessages.get(this.linkResourceErrorKeyManager.getKey(failureReason))) == null || (url = errorMessage.getUrl()) == null) ? "" : url;
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager
    @NotNull
    public String getFindCodeIdPassImageAccessibilityText(@NotNull String key) {
        CommerceLinking commerceLinking;
        CommerceLinking.Strings strings;
        Map<String, Object> findIdCode;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceLinking> commerceLinking2 = this.commerceLinkingRepository.getCommerceLinking();
        if (commerceLinking2 != null && commerceLinking2.isEmpty()) {
            return "";
        }
        g<CommerceLinking> commerceLinking3 = this.commerceLinkingRepository.getCommerceLinking();
        Object obj = (commerceLinking3 == null || (commerceLinking = (CommerceLinking) CollectionsKt.firstOrNull(commerceLinking3)) == null || (strings = commerceLinking.getStrings()) == null || (findIdCode = strings.getFindIdCode()) == null) ? null : findIdCode.get(LinkingResourceConstants.FIND_CODE_ID_PASS_IMAGE_MAP);
        if (!(obj instanceof Map)) {
            return "";
        }
        Object obj2 = ((Map) obj).get(key);
        return (String) (obj2 != null ? obj2 : "");
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager
    @NotNull
    public List<LinkingResourceConstants.PassImage> getFindCodeIdSortedPassImageResources() {
        CommerceLinking commerceLinking;
        CommerceLinking.Strings strings;
        Map<String, Object> findIdCode;
        g<CommerceLinking> commerceLinking2 = this.commerceLinkingRepository.getCommerceLinking();
        if (commerceLinking2 != null && commerceLinking2.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        g<CommerceLinking> commerceLinking3 = this.commerceLinkingRepository.getCommerceLinking();
        Object orDefault = (commerceLinking3 == null || (commerceLinking = (CommerceLinking) CollectionsKt.firstOrNull(commerceLinking3)) == null || (strings = commerceLinking.getStrings()) == null || (findIdCode = strings.getFindIdCode()) == null) ? null : findIdCode.getOrDefault(LinkingResourceConstants.FIND_CODE_ID_PASS_IMAGE_ORDER, "");
        Intrinsics.checkNotNull(orDefault, "null cannot be cast to non-null type kotlin.String");
        String[] strArr = (String[]) StringsKt.split$default((String) orDefault, new String[]{","}, false, 0, 6, (Object) null).toArray(new String[0]);
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            LinkingResourceConstants.PassImage passImage = LinkingResourceConstants.PassImage.INSTANCE.getPassImage(str);
            if (passImage.getDrawableResId() != LinkingResourceConstants.PassImage.NotSupported.getDrawableResId()) {
                arrayList.add(passImage);
            }
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager
    @NotNull
    public List<LinkingResourceConstants.TicketImage> getFindCodeIdSortedTicketImageResources() {
        CommerceLinking commerceLinking;
        CommerceLinking.Strings strings;
        Map<String, Object> findIdCode;
        g<CommerceLinking> commerceLinking2 = this.commerceLinkingRepository.getCommerceLinking();
        if (commerceLinking2 != null && commerceLinking2.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        g<CommerceLinking> commerceLinking3 = this.commerceLinkingRepository.getCommerceLinking();
        Object orDefault = (commerceLinking3 == null || (commerceLinking = (CommerceLinking) CollectionsKt.firstOrNull(commerceLinking3)) == null || (strings = commerceLinking.getStrings()) == null || (findIdCode = strings.getFindIdCode()) == null) ? null : findIdCode.getOrDefault(LinkingResourceConstants.FIND_CODE_ID_TICKET_IMAGE_ORDER, "");
        Intrinsics.checkNotNull(orDefault, "null cannot be cast to non-null type kotlin.String");
        String[] strArr = (String[]) StringsKt.split$default((String) orDefault, new String[]{","}, false, 0, 6, (Object) null).toArray(new String[0]);
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            LinkingResourceConstants.TicketImage ticketImage = LinkingResourceConstants.TicketImage.INSTANCE.getTicketImage(str);
            if (ticketImage.getDrawableResId() != LinkingResourceConstants.TicketImage.NotSupported.getDrawableResId()) {
                arrayList.add(ticketImage);
            }
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager
    @NotNull
    public String getFindCodeIdText(@NotNull String key) {
        CommerceLinking commerceLinking;
        CommerceLinking.Strings strings;
        Map<String, Object> findIdCode;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceLinking> commerceLinking2 = this.commerceLinkingRepository.getCommerceLinking();
        if (commerceLinking2 != null && commerceLinking2.isEmpty()) {
            return "";
        }
        g<CommerceLinking> commerceLinking3 = this.commerceLinkingRepository.getCommerceLinking();
        Object orDefault = (commerceLinking3 == null || (commerceLinking = (CommerceLinking) CollectionsKt.firstOrNull(commerceLinking3)) == null || (strings = commerceLinking.getStrings()) == null || (findIdCode = strings.getFindIdCode()) == null) ? null : findIdCode.getOrDefault(key, "");
        return orDefault instanceof String ? (String) orDefault : "";
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager
    @NotNull
    public String getFindCodeIdTicketImageAccessibilityText(@NotNull String key) {
        CommerceLinking commerceLinking;
        CommerceLinking.Strings strings;
        Map<String, Object> findIdCode;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceLinking> commerceLinking2 = this.commerceLinkingRepository.getCommerceLinking();
        if (commerceLinking2 != null && commerceLinking2.isEmpty()) {
            return "";
        }
        g<CommerceLinking> commerceLinking3 = this.commerceLinkingRepository.getCommerceLinking();
        Object obj = (commerceLinking3 == null || (commerceLinking = (CommerceLinking) CollectionsKt.firstOrNull(commerceLinking3)) == null || (strings = commerceLinking.getStrings()) == null || (findIdCode = strings.getFindIdCode()) == null) ? null : findIdCode.get(LinkingResourceConstants.FIND_CODE_ID_TICKET_IMAGE_MAP);
        if (!(obj instanceof Map)) {
            return "";
        }
        Object obj2 = ((Map) obj).get(key);
        return (String) (obj2 != null ? obj2 : "");
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager
    @NotNull
    public String getFindCodeIdTicketsInfo() {
        return this.entitlementLinkingConfiguration.getThemePark() == DisneyThemePark.WDW ? getFindCodeIdText("information") : getFindCodeIdText(LinkingResourceConstants.FIND_CODE_ID_TICKET_TAB_INFORMATION);
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager
    @NotNull
    public String getFormattedCode(@NotNull String key, @Nullable String code) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (code == null || code.length() == 0) {
            return "";
        }
        int iHashCode = key.hashCode();
        if (iHashCode != -1786476905) {
            if (iHashCode != -1641888325) {
                if (iHashCode == 765930130 && key.equals(LinkingResourceConstants.KEY_ASSIGNMENT_MAGIC_BAND_LABEL)) {
                    return StringsKt.replace$default(getAssignmentText(LinkingResourceConstants.KEY_ASSIGNMENT_MAGIC_BAND_LABEL), "[code]", code, false, LAST_FOUR_DIGITS_OF_ENTITLEMENT_ID, (Object) null);
                }
            } else if (key.equals(LinkingResourceConstants.KEY_ASSIGNMENT_TICKET_ENDING_IN)) {
                String assignmentText = getAssignmentText(LinkingResourceConstants.KEY_ASSIGNMENT_TICKET_ENDING_IN);
                String strSubstring = code.substring(code.length() - 4);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return StringsKt.replace$default(assignmentText, "[digits]", strSubstring, false, LAST_FOUR_DIGITS_OF_ENTITLEMENT_ID, (Object) null);
            }
        } else if (key.equals(LinkingResourceConstants.KEY_ASSIGNMENT_MAGIC_CARD_LABEL)) {
            return StringsKt.replace$default(getAssignmentText(LinkingResourceConstants.KEY_ASSIGNMENT_MAGIC_CARD_LABEL), "[code]", code, false, LAST_FOUR_DIGITS_OF_ENTITLEMENT_ID, (Object) null);
        }
        return "";
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager
    @NotNull
    public String getManualEntryPlaceholder(boolean alphaNumericAvailable) {
        g<CommerceLinking> commerceLinking = this.commerceLinkingRepository.getCommerceLinking();
        return (commerceLinking == null || !commerceLinking.isEmpty()) ? getCodeCaptureText("manualEntryPlaceHolderText") : "";
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager
    @NotNull
    public String getManualFieldType() {
        return getCodeCaptureText("manualEntrySuperScriptLabel");
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager
    @NotNull
    public String getValidationRegex(@NotNull String key) {
        g<CommerceLinking> commerceLinking;
        CommerceLinking commerceLinking2;
        Map<String, String> validationRegexs;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceLinking> commerceLinking3 = this.commerceLinkingRepository.getCommerceLinking();
        return ((commerceLinking3 != null && commerceLinking3.isEmpty()) || (commerceLinking = this.commerceLinkingRepository.getCommerceLinking()) == null || (commerceLinking2 = (CommerceLinking) CollectionsKt.firstOrNull(commerceLinking)) == null || (validationRegexs = commerceLinking2.getValidationRegexs()) == null || (orDefault = validationRegexs.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager
    @NotNull
    public String getErrorButtonText(@NotNull String key) {
        g<CommerceLinking> commerceLinking;
        CommerceLinking commerceLinking2;
        CommerceLinking.Strings strings;
        Map<String, CommerceLinking.ErrorMessage> errorMessages;
        CommerceLinking.ErrorMessage errorMessage;
        String buttonText;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceLinking> commerceLinking3 = this.commerceLinkingRepository.getCommerceLinking();
        return ((commerceLinking3 != null && commerceLinking3.isEmpty()) || (commerceLinking = this.commerceLinkingRepository.getCommerceLinking()) == null || (commerceLinking2 = (CommerceLinking) CollectionsKt.firstOrNull(commerceLinking)) == null || (strings = commerceLinking2.getStrings()) == null || (errorMessages = strings.getErrorMessages()) == null || (errorMessage = errorMessages.get(key)) == null || (buttonText = errorMessage.getButtonText()) == null) ? "" : buttonText;
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager
    @NotNull
    public String getErrorMessage(@NotNull String key) {
        g<CommerceLinking> commerceLinking;
        CommerceLinking commerceLinking2;
        CommerceLinking.Strings strings;
        Map<String, CommerceLinking.ErrorMessage> errorMessages;
        CommerceLinking.ErrorMessage errorMessage;
        String message;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceLinking> commerceLinking3 = this.commerceLinkingRepository.getCommerceLinking();
        return ((commerceLinking3 != null && commerceLinking3.isEmpty()) || (commerceLinking = this.commerceLinkingRepository.getCommerceLinking()) == null || (commerceLinking2 = (CommerceLinking) CollectionsKt.firstOrNull(commerceLinking)) == null || (strings = commerceLinking2.getStrings()) == null || (errorMessages = strings.getErrorMessages()) == null || (errorMessage = errorMessages.get(key)) == null || (message = errorMessage.getMessage()) == null) ? "" : message;
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager
    @NotNull
    public String getErrorTitle(@NotNull String key) {
        g<CommerceLinking> commerceLinking;
        CommerceLinking commerceLinking2;
        CommerceLinking.Strings strings;
        Map<String, CommerceLinking.ErrorMessage> errorMessages;
        CommerceLinking.ErrorMessage errorMessage;
        String title;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceLinking> commerceLinking3 = this.commerceLinkingRepository.getCommerceLinking();
        return ((commerceLinking3 != null && commerceLinking3.isEmpty()) || (commerceLinking = this.commerceLinkingRepository.getCommerceLinking()) == null || (commerceLinking2 = (CommerceLinking) CollectionsKt.firstOrNull(commerceLinking)) == null || (strings = commerceLinking2.getStrings()) == null || (errorMessages = strings.getErrorMessages()) == null || (errorMessage = errorMessages.get(key)) == null || (title = errorMessage.getTitle()) == null) ? "" : title;
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager
    @NotNull
    public String getErrorUrl(@NotNull String key) {
        g<CommerceLinking> commerceLinking;
        CommerceLinking commerceLinking2;
        CommerceLinking.Strings strings;
        Map<String, CommerceLinking.ErrorMessage> errorMessages;
        CommerceLinking.ErrorMessage errorMessage;
        String url;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceLinking> commerceLinking3 = this.commerceLinkingRepository.getCommerceLinking();
        return ((commerceLinking3 != null && commerceLinking3.isEmpty()) || (commerceLinking = this.commerceLinkingRepository.getCommerceLinking()) == null || (commerceLinking2 = (CommerceLinking) CollectionsKt.firstOrNull(commerceLinking)) == null || (strings = commerceLinking2.getStrings()) == null || (errorMessages = strings.getErrorMessages()) == null || (errorMessage = errorMessages.get(key)) == null || (url = errorMessage.getUrl()) == null) ? "" : url;
    }
}
