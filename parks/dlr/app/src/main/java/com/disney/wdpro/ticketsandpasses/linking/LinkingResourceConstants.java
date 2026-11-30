package com.disney.wdpro.ticketsandpasses.linking;

import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b3\bÆ\u0002\u0018\u00002\u00020\u0001:\u000267B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/linking/LinkingResourceConstants;", "", "<init>", "()V", "KEY_ASSIGNMENT_CONFIRM_BUTTON", "", "KEY_ASSIGNMENT_LOADING_MESSAGE", "KEY_ASSIGNMENT_FIRST_NAME_LABEL", "KEY_ASSIGNMENT_FIRST_NAME_PROMPT", "KEY_ASSIGNMENT_LAST_NAME_LABEL", "KEY_ASSIGNMENT_LAST_NAME_PROMPT", "KEY_ASSIGNMENT_PASS_LOADING_MESSAGE", "KEY_ASSIGNMENT_TICKET_LOADING_MESSAGE", "KEY_ASSIGNMENT_DIRTY_WORD_ERROR", "KEY_ASSIGNMENT_MAGIC_BAND_LABEL", "KEY_ASSIGNMENT_MAGIC_CARD_LABEL", "KEY_ASSIGNMENT_TICKET_ENDING_IN", "KEY_ASSIGNMENT_PRIMARY_GUEST_CHECK_BOX", "KEY_ASSIGNMENT_VALIDATION_FIRST_NAME_MIN_ERROR", "KEY_ASSIGNMENT_VALIDATION_NAME_MAX_ERROR", "KEY_ASSIGNMENT_VALIDATION_LAST_NAME_MIN_ERROR", "KEY_ASSIGNMENT_NAME_MIN_CHAR_VALIDATOR", "KEY_ASSIGNMENT_NAME_MAX_CHAR_VALIDATOR", "KEY_ASSIGNMENT_NAV_TITLE", "KEY_ASSIGNMENT_NAV_TITLE_MAGIC_BAND_OR_CARD", "KEY_ASSIGNMENT_SUCCESS_MESSAGE", "KEY_ASSIGNMENT_ADD_ONS_PREFIX", "KEY_ASSIGNMENT_ADD_ONS_PREFIX_MULTI", "KEY_ASSIGNMENT_DETAILS", "KEY_CODE_CAPTURE_CAMERA_SCAN_BUTTON", "KEY_CODE_CAPTURE_CAMERA_SCAN_INSTRUCTIONS", "KEY_CODE_CAPTURE_CAMERA_SCAN_ACCESSIBILITY", "KEY_CODE_CAPTURE_CAMERA_PERMISSION", "KEY_CODE_CAPTURE_HELP_FIND_ID_BUTTON", "KEY_CODE_CAPTURE_LOADING_MESSAGE", "KEY_CODE_CAPTURE_FLASH_BUTTON", "KEY_CODE_CAPTURE_MANUAL_ENTRY_BUTTON", "KEY_CODE_CAPTURE_MANUAL_ENTRY_INSTRUCTIONS", "KEY_CODE_CAPTURE_MANUAL_ENTRY_PLACEHOLDER", "KEY_CODE_CAPTURE_MANUAL_ENTRY_SUBMIT_BUTTON", "KEY_CODE_CAPTURE_MANUAL_ENTRY_SUPER_SCRIPT_LABEL", "KEY_CODE_CAPTURE_NAV_TITLE", "KEY_CODE_CAPTURE_ROOM_WITH_TICKETS_BUTTON", "KEY_CODE_CAPTURE_TICKETS_OR_PASSES_BUTTON", "FIND_CODE_ID_CAPTION", "FIND_CODE_ID_TICKET_INFORMATION", "FIND_CODE_ID_TICKET_TAB_INFORMATION", "FIND_CODE_ID_PASS_INFORMATION", "FIND_CODE_ID_NAV_TITLE", "FIND_CODE_ID_TICKET_IMAGE_ORDER", "FIND_CODE_ID_PASS_IMAGE_ORDER", "FIND_CODE_ID_TITLE", "FIND_CODE_ID_TICKET_IMAGE_MAP", "FIND_CODE_ID_PASS_IMAGE_MAP", "TicketImage", "PassImage", "tickets-and-passes-linking_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public final class LinkingResourceConstants {

    @NotNull
    public static final String FIND_CODE_ID_CAPTION = "caption";

    @NotNull
    public static final String FIND_CODE_ID_NAV_TITLE = "navigationTitle";

    @NotNull
    public static final String FIND_CODE_ID_PASS_IMAGE_MAP = "passImageMap";

    @NotNull
    public static final String FIND_CODE_ID_PASS_IMAGE_ORDER = "passImageOrder";

    @NotNull
    public static final String FIND_CODE_ID_PASS_INFORMATION = "passInformation";

    @NotNull
    public static final String FIND_CODE_ID_TICKET_IMAGE_MAP = "ticketImageMap";

    @NotNull
    public static final String FIND_CODE_ID_TICKET_IMAGE_ORDER = "ticketImageOrder";

    @NotNull
    public static final String FIND_CODE_ID_TICKET_INFORMATION = "information";

    @NotNull
    public static final String FIND_CODE_ID_TICKET_TAB_INFORMATION = "ticketsTabInformation";

    @NotNull
    public static final String FIND_CODE_ID_TITLE = "title";

    @NotNull
    public static final LinkingResourceConstants INSTANCE = new LinkingResourceConstants();

    @NotNull
    public static final String KEY_ASSIGNMENT_ADD_ONS_PREFIX = "addonsPrefix";

    @NotNull
    public static final String KEY_ASSIGNMENT_ADD_ONS_PREFIX_MULTI = "addonsPrefixMulti";

    @NotNull
    public static final String KEY_ASSIGNMENT_CONFIRM_BUTTON = "confirmButton";

    @NotNull
    public static final String KEY_ASSIGNMENT_DETAILS = "details";

    @NotNull
    public static final String KEY_ASSIGNMENT_DIRTY_WORD_ERROR = "dirtyWordError";

    @NotNull
    public static final String KEY_ASSIGNMENT_FIRST_NAME_LABEL = "firstNameLabel";

    @NotNull
    public static final String KEY_ASSIGNMENT_FIRST_NAME_PROMPT = "firstNamePrompt";

    @NotNull
    public static final String KEY_ASSIGNMENT_LAST_NAME_LABEL = "lastNameLabel";

    @NotNull
    public static final String KEY_ASSIGNMENT_LAST_NAME_PROMPT = "lastNamePrompt";

    @NotNull
    public static final String KEY_ASSIGNMENT_LOADING_MESSAGE = "loadingMessage";

    @NotNull
    public static final String KEY_ASSIGNMENT_MAGIC_BAND_LABEL = "magicBandLabel";

    @NotNull
    public static final String KEY_ASSIGNMENT_MAGIC_CARD_LABEL = "magicCardLabel";

    @NotNull
    public static final String KEY_ASSIGNMENT_NAME_MAX_CHAR_VALIDATOR = "nameMaxCharValidator";

    @NotNull
    public static final String KEY_ASSIGNMENT_NAME_MIN_CHAR_VALIDATOR = "nameMinCharValidator";

    @NotNull
    public static final String KEY_ASSIGNMENT_NAV_TITLE = "navigationTitle";

    @NotNull
    public static final String KEY_ASSIGNMENT_NAV_TITLE_MAGIC_BAND_OR_CARD = "navTitleForMagicBandOrCard";

    @NotNull
    public static final String KEY_ASSIGNMENT_PASS_LOADING_MESSAGE = "loadingPassMessage";

    @NotNull
    public static final String KEY_ASSIGNMENT_PRIMARY_GUEST_CHECK_BOX = "primaryGuestCheckbox";

    @NotNull
    public static final String KEY_ASSIGNMENT_SUCCESS_MESSAGE = "successMessage";

    @NotNull
    public static final String KEY_ASSIGNMENT_TICKET_ENDING_IN = "endingInMessage";

    @NotNull
    public static final String KEY_ASSIGNMENT_TICKET_LOADING_MESSAGE = "loadingTicketMessage";

    @NotNull
    public static final String KEY_ASSIGNMENT_VALIDATION_FIRST_NAME_MIN_ERROR = "validationFirstNameMinError";

    @NotNull
    public static final String KEY_ASSIGNMENT_VALIDATION_LAST_NAME_MIN_ERROR = "validationLastNameMinError";

    @NotNull
    public static final String KEY_ASSIGNMENT_VALIDATION_NAME_MAX_ERROR = "validationNameMaxError";

    @NotNull
    public static final String KEY_CODE_CAPTURE_CAMERA_PERMISSION = "cameraPermission";

    @NotNull
    public static final String KEY_CODE_CAPTURE_CAMERA_SCAN_ACCESSIBILITY = "carmeraScanAccessibilityLabel";

    @NotNull
    public static final String KEY_CODE_CAPTURE_CAMERA_SCAN_BUTTON = "cameraScanButton";

    @NotNull
    public static final String KEY_CODE_CAPTURE_CAMERA_SCAN_INSTRUCTIONS = "cameraScanInstructions";

    @NotNull
    public static final String KEY_CODE_CAPTURE_FLASH_BUTTON = "flashButton";

    @NotNull
    public static final String KEY_CODE_CAPTURE_HELP_FIND_ID_BUTTON = "helpFindIdButton";

    @NotNull
    public static final String KEY_CODE_CAPTURE_LOADING_MESSAGE = "loadingMessage";

    @NotNull
    public static final String KEY_CODE_CAPTURE_MANUAL_ENTRY_BUTTON = "manualEntryButton";

    @NotNull
    public static final String KEY_CODE_CAPTURE_MANUAL_ENTRY_INSTRUCTIONS = "manualEntryInstructions";

    @NotNull
    public static final String KEY_CODE_CAPTURE_MANUAL_ENTRY_PLACEHOLDER = "manualEntryPlaceHolderText";

    @NotNull
    public static final String KEY_CODE_CAPTURE_MANUAL_ENTRY_SUBMIT_BUTTON = "manualEntrySubmitButton";

    @NotNull
    public static final String KEY_CODE_CAPTURE_MANUAL_ENTRY_SUPER_SCRIPT_LABEL = "manualEntrySuperScriptLabel";

    @NotNull
    public static final String KEY_CODE_CAPTURE_NAV_TITLE = "navigationTitle";

    @NotNull
    public static final String KEY_CODE_CAPTURE_ROOM_WITH_TICKETS_BUTTON = "roomWithTicketsButton";

    @NotNull
    public static final String KEY_CODE_CAPTURE_TICKETS_OR_PASSES_BUTTON = "ticketsOrPassesButton";

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/linking/LinkingResourceConstants$PassImage;", "", "drawableResId", "", "accessibilityStringResId", "<init>", "(Ljava/lang/String;III)V", "getDrawableResId", "()I", "getAccessibilityStringResId", "DLRPass01", "DLRPass02", "NotSupported", "Companion", "tickets-and-passes-linking_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
    public enum PassImage {
        DLRPass01(R.drawable.pass_sample_image_one, R.string.tickets_and_passes_id_finder_sample_card_18_digit_example_three_content_description),
        DLRPass02(R.drawable.pass_sample_image_two, R.string.tickets_and_passes_id_finder_sample_card_18_digit_example_four_content_description),
        NotSupported(-1, -1);

        private final int accessibilityStringResId;
        private final int drawableResId;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/linking/LinkingResourceConstants$PassImage$Companion;", "", "<init>", "()V", "getPassImage", "Lcom/disney/wdpro/ticketsandpasses/linking/LinkingResourceConstants$PassImage;", "value", "", "tickets-and-passes-linking_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
        @SourceDebugExtension({"SMAP\nLinkingResourceConstants.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkingResourceConstants.kt\ncom/disney/wdpro/ticketsandpasses/linking/LinkingResourceConstants$PassImage$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,95:1\n1400#2,2:96\n*S KotlinDebug\n*F\n+ 1 LinkingResourceConstants.kt\ncom/disney/wdpro/ticketsandpasses/linking/LinkingResourceConstants$PassImage$Companion\n*L\n90#1:96,2\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0020  */
            /* JADX WARN: Code duplicated, block: B:12:0x0023 A[RETURN] */
            @NotNull
            public final PassImage getPassImage(@NotNull String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                for (PassImage passImage : PassImage.values()) {
                    if (Intrinsics.areEqual(passImage.toString(), value)) {
                        if (passImage == null) {
                            return PassImage.NotSupported;
                        }
                        return passImage;
                    }
                }
                passImage = null;
                if (passImage == null) {
                    return PassImage.NotSupported;
                }
                return passImage;
            }

            private Companion() {
            }
        }

        PassImage(int i, int i2) {
            this.drawableResId = i;
            this.accessibilityStringResId = i2;
        }

        @NotNull
        public static EnumEntries<PassImage> getEntries() {
            return $ENTRIES;
        }

        public final int getAccessibilityStringResId() {
            return this.accessibilityStringResId;
        }

        public final int getDrawableResId() {
            return this.drawableResId;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0016B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/linking/LinkingResourceConstants$TicketImage;", "", "drawableResId", "", "accessibilityStringResId", "<init>", "(Ljava/lang/String;III)V", "getDrawableResId", "()I", "getAccessibilityStringResId", "WDWticket_12Digit", "WDWticket_12Digit_Signature", "WDWticket_17or20Digit", "WDWticket_Certificate", "WDWticket_MagicBand", "WDWticket_QRCode", "WDWticket_RFID", "WDWticket_ScratchOff", "WDWticket_WillCall", "DLRTicket01", "DLRTicket02", "NotSupported", "Companion", "tickets-and-passes-linking_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
    public enum TicketImage {
        WDWticket_12Digit(R.drawable.wdw_sample_tickets_image_five, R.string.tickets_and_passes_id_finder_sample_card_example_five_content_description),
        WDWticket_12Digit_Signature(R.drawable.wdw_sample_tickets_image_six, R.string.tickets_and_passes_id_finder_sample_card_example_six_content_description),
        WDWticket_17or20Digit(R.drawable.wdw_sample_tickets_image_three, R.string.tickets_and_passes_id_finder_sample_card_example_three_content_description),
        WDWticket_Certificate(R.drawable.wdw_sample_tickets_image_seven, R.string.tickets_and_passes_id_finder_sample_card_example_seven_content_description),
        WDWticket_MagicBand(R.drawable.wdw_sample_tickets_image_nine, R.string.tickets_and_passes_id_finder_sample_card_example_nine_content_description),
        WDWticket_QRCode(R.drawable.wdw_sample_tickets_image_one, R.string.tickets_and_passes_id_finder_sample_card_example_one_content_description),
        WDWticket_RFID(R.drawable.wdw_sample_tickets_image_eight, R.string.tickets_and_passes_id_finder_sample_card_example_eight_content_description),
        WDWticket_ScratchOff(R.drawable.wdw_sample_tickets_image_four, R.string.tickets_and_passes_id_finder_sample_card_example_four_content_description),
        WDWticket_WillCall(R.drawable.wdw_sample_tickets_image_two, R.string.tickets_and_passes_id_finder_sample_card_example_two_content_description),
        DLRTicket01(R.drawable.ticket_sample_image_one, R.string.tickets_and_passes_id_finder_sample_card_18_digit_example_one_content_description),
        DLRTicket02(R.drawable.ticket_sample_image_two, R.string.tickets_and_passes_id_finder_sample_card_18_digit_example_two_content_description),
        NotSupported(-1, -1);

        private final int accessibilityStringResId;
        private final int drawableResId;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/linking/LinkingResourceConstants$TicketImage$Companion;", "", "<init>", "()V", "getTicketImage", "Lcom/disney/wdpro/ticketsandpasses/linking/LinkingResourceConstants$TicketImage;", "value", "", "tickets-and-passes-linking_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
        @SourceDebugExtension({"SMAP\nLinkingResourceConstants.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkingResourceConstants.kt\ncom/disney/wdpro/ticketsandpasses/linking/LinkingResourceConstants$TicketImage$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,95:1\n1400#2,2:96\n*S KotlinDebug\n*F\n+ 1 LinkingResourceConstants.kt\ncom/disney/wdpro/ticketsandpasses/linking/LinkingResourceConstants$TicketImage$Companion\n*L\n78#1:96,2\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0020  */
            /* JADX WARN: Code duplicated, block: B:12:0x0023 A[RETURN] */
            @NotNull
            public final TicketImage getTicketImage(@NotNull String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                for (TicketImage ticketImage : TicketImage.values()) {
                    if (Intrinsics.areEqual(ticketImage.toString(), value)) {
                        if (ticketImage == null) {
                            return TicketImage.NotSupported;
                        }
                        return ticketImage;
                    }
                }
                ticketImage = null;
                if (ticketImage == null) {
                    return TicketImage.NotSupported;
                }
                return ticketImage;
            }

            private Companion() {
            }
        }

        TicketImage(int i, int i2) {
            this.drawableResId = i;
            this.accessibilityStringResId = i2;
        }

        @NotNull
        public static EnumEntries<TicketImage> getEntries() {
            return $ENTRIES;
        }

        public final int getAccessibilityStringResId() {
            return this.accessibilityStringResId;
        }

        public final int getDrawableResId() {
            return this.drawableResId;
        }
    }

    private LinkingResourceConstants() {
    }
}
