package com.disney.wdpro.photopasslib.ui.linker;

import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'SCAN_ENTRY_TAB' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BI\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0015\u001a\u00020\u0003J\u0006\u0010\u0016\u001a\u00020\u0003J\u0006\u0010\u0017\u001a\u00020\u0003J\u0006\u0010\u0018\u001a\u00020\u0003J\u0006\u0010\u0019\u001a\u00020\bJ\u0006\u0010\u001a\u001a\u00020\bJ\u0006\u0010\u001b\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabType;", "", "dlrTitle", "", "wdwTitle", "dlrIcon", "wdwIcon", "dlrAnalyticsAction", "", "wdwAnalyticsAction", "linkPhotosAnalytics", "<init>", "(Ljava/lang/String;IIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "SCAN_ENTRY_TAB", "LAL_SCAN_ENTRY_TAB", "MANUAL_ENTRY_TAB", "LAL_MANUAL_ENTRY_TAB", "QR_CODE_TAB", "TICKETS_TAB", "MEMORY_MAKER_TAB", "NO_TYPE", "getDLRTitle", "getWDWTitle", "getDLRIcon", "getWDWIcon", "getDLRAnalyticsAction", "getWDWAnalyticsAction", "getLinkPhotosAnalytics", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LinkingHubTabType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LinkingHubTabType[] $VALUES;
    public static final LinkingHubTabType LAL_MANUAL_ENTRY_TAB;
    public static final LinkingHubTabType LAL_SCAN_ENTRY_TAB;
    public static final LinkingHubTabType MANUAL_ENTRY_TAB;
    public static final LinkingHubTabType MEMORY_MAKER_TAB;
    public static final LinkingHubTabType NO_TYPE;
    public static final LinkingHubTabType QR_CODE_TAB;
    public static final LinkingHubTabType SCAN_ENTRY_TAB;
    public static final LinkingHubTabType TICKETS_TAB;

    @NotNull
    private final String dlrAnalyticsAction;
    private final int dlrIcon;
    private final int dlrTitle;

    @NotNull
    private final String linkPhotosAnalytics;

    @NotNull
    private final String wdwAnalyticsAction;
    private final int wdwIcon;
    private final int wdwTitle;

    private static final /* synthetic */ LinkingHubTabType[] $values() {
        return new LinkingHubTabType[]{SCAN_ENTRY_TAB, LAL_SCAN_ENTRY_TAB, MANUAL_ENTRY_TAB, LAL_MANUAL_ENTRY_TAB, QR_CODE_TAB, TICKETS_TAB, MEMORY_MAKER_TAB, NO_TYPE};
    }

    static {
        int i = R.string.mobile_linking_scan_tab_title_dlr;
        int i2 = R.string.mobile_linking_scan_tab_title_wdw;
        int i3 = R.drawable.mobile_linking_bar_code_selector;
        SCAN_ENTRY_TAB = new LinkingHubTabType("SCAN_ENTRY_TAB", 0, i, i2, i3, i3, AnalyticsTrackActions.TRACK_SCAN_PHOTO_PASS_CARD, AnalyticsTrackActions.TRACK_SCAN_PHOTO_PASS_CARD, AnalyticsTrackActions.LINK_PHOTOS_SCAN_PHOTO_PASS_CARD);
        int i4 = R.drawable.mobile_linking_bar_code_selector;
        LAL_SCAN_ENTRY_TAB = new LinkingHubTabType("LAL_SCAN_ENTRY_TAB", 1, 0, 0, i4, i4, AnalyticsTrackActions.TRACK_SCAN_PHOTO_PASS_CARD, AnalyticsTrackActions.TRACK_SCAN_PHOTO_PASS_CARD, AnalyticsTrackActions.LINK_PHOTOS_SCAN_PHOTO_PASS_CARD);
        int i5 = R.string.mobile_linking_manual_entry_tab_title_dlr;
        int i6 = R.string.mobile_linking_manual_entry_tab_title_wdw;
        int i7 = R.drawable.mobile_linking_manual_entry_selector;
        MANUAL_ENTRY_TAB = new LinkingHubTabType("MANUAL_ENTRY_TAB", 2, i5, i6, i7, i7, AnalyticsTrackActions.TRACK_MANUAL_PHOTO_PASS_CARD_DLR, "EnterPhotoPassCard", "EnterPhotoPassCard");
        int i8 = R.drawable.mobile_linking_manual_entry_selector;
        LAL_MANUAL_ENTRY_TAB = new LinkingHubTabType("LAL_MANUAL_ENTRY_TAB", 3, 0, 0, i8, i8, AnalyticsTrackActions.TRACK_MANUAL_PHOTO_PASS_CARD_DLR, "EnterPhotoPassCard", "EnterPhotoPassCard");
        int i9 = R.string.mobile_linking_qr_tab_title_dlr;
        int i10 = R.string.mobile_linking_qr_tab_title_wdw;
        int i11 = R.drawable.pp_code_icon_selector;
        QR_CODE_TAB = new LinkingHubTabType("QR_CODE_TAB", 4, i9, i10, i11, i11, "ShowPhotoPassCode", "ShowPhotoPassCode", "ShowPhotoPassCode");
        TICKETS_TAB = new LinkingHubTabType("TICKETS_TAB", 5, R.string.mobile_linking_tickets_tab_title_dlr, R.string.mobile_linking_tickets_tab_title_wdw, R.drawable.mobile_linking_tickets_passes_selector, R.drawable.mobile_linking_tickets_selector, AnalyticsTrackActions.TRACK_TICKETS_PHOTO_PASS_DLR, AnalyticsTrackActions.TRACK_TICKETS_PHOTO_PASS_WDW, AnalyticsTrackActions.LINK_PHOTOS_LINK_TICKET);
        int i12 = R.string.mobile_linking_memory_maker_tab_title_wdw;
        int i13 = R.drawable.mobile_linking_memory_maker_selector;
        MEMORY_MAKER_TAB = new LinkingHubTabType("MEMORY_MAKER_TAB", 6, i12, i12, i13, i13, "LinkMemoryMaker", "LinkMemoryMaker", "LinkMemoryMaker");
        int i14 = R.string.mobile_linking_scan_tab_title_dlr;
        int i15 = R.string.mobile_linking_scan_tab_title_wdw;
        int i16 = R.drawable.mobile_linking_bar_code_selector;
        NO_TYPE = new LinkingHubTabType("NO_TYPE", 7, i14, i15, i16, i16, "", "", "default");
        LinkingHubTabType[] linkingHubTabTypeArr$values = $values();
        $VALUES = linkingHubTabTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(linkingHubTabTypeArr$values);
    }

    private LinkingHubTabType(String str, int i, int i2, int i3, int i4, int i5, String str2, String str3, String str4) {
        super(str, i);
        this.dlrTitle = i2;
        this.wdwTitle = i3;
        this.dlrIcon = i4;
        this.wdwIcon = i5;
        this.dlrAnalyticsAction = str2;
        this.wdwAnalyticsAction = str3;
        this.linkPhotosAnalytics = str4;
    }

    @NotNull
    public static EnumEntries<LinkingHubTabType> getEntries() {
        return $ENTRIES;
    }

    public static LinkingHubTabType valueOf(String str) {
        return (LinkingHubTabType) Enum.valueOf(LinkingHubTabType.class, str);
    }

    public static LinkingHubTabType[] values() {
        return (LinkingHubTabType[]) $VALUES.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: getDLRAnalyticsAction, reason: from getter */
    public final String getDlrAnalyticsAction() {
        return this.dlrAnalyticsAction;
    }

    /* JADX INFO: renamed from: getDLRIcon, reason: from getter */
    public final int getDlrIcon() {
        return this.dlrIcon;
    }

    /* JADX INFO: renamed from: getDLRTitle, reason: from getter */
    public final int getDlrTitle() {
        return this.dlrTitle;
    }

    @NotNull
    public final String getLinkPhotosAnalytics() {
        return this.linkPhotosAnalytics;
    }

    @NotNull
    /* JADX INFO: renamed from: getWDWAnalyticsAction, reason: from getter */
    public final String getWdwAnalyticsAction() {
        return this.wdwAnalyticsAction;
    }

    /* JADX INFO: renamed from: getWDWIcon, reason: from getter */
    public final int getWdwIcon() {
        return this.wdwIcon;
    }

    /* JADX INFO: renamed from: getWDWTitle, reason: from getter */
    public final int getWdwTitle() {
        return this.wdwTitle;
    }
}
