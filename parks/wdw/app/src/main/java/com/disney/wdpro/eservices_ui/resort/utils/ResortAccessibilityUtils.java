package com.disney.wdpro.eservices_ui.resort.utils;

import android.content.Context;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.commons.utils.CommonAccessibilityUtils;
import com.disney.wdpro.eservices_ui.resort.domain.TravelParty;
import com.disney.wdpro.eservices_ui.resort.domain.TravelPartyMember;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeAnalyticsUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016J*\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0012J\u001a\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0012J\u0012\u0010\u0010\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\fH\u0016J\u0010\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0016J\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0016J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAccessibilityUtils;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getTravelPartyContentDescription", "", "travelParty", "Lcom/disney/wdpro/eservices_ui/resort/domain/TravelParty;", "roomNumber", "roomIndex", "", "totalRooms", "getMultiRoomAndMultiGuestContentDescription", "getMultiGuestContentDescription", "getTravelPartyCarouselContentDescription", "getTravelPartyMemberNameContentDescription", "position", "getRoomTypeTitleContentDescription", "roomTypeNumber", "getRoomTypeDescriptionContentDescription", "getTravelPartyTitleContentDescription", "getCheckInDatesContentDescription", "checkInDates", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResortAccessibilityUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortAccessibilityUtils.kt\ncom/disney/wdpro/eservices_ui/resort/utils/ResortAccessibilityUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,166:1\n1869#2,2:167\n*S KotlinDebug\n*F\n+ 1 ResortAccessibilityUtils.kt\ncom/disney/wdpro/eservices_ui/resort/utils/ResortAccessibilityUtils\n*L\n75#1:167,2\n*E\n"})
public class ResortAccessibilityUtils {

    @NotNull
    private final Context context;

    @Inject
    public ResortAccessibilityUtils(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private String getMultiGuestContentDescription(TravelParty travelParty, String roomNumber) {
        return travelParty.getNumberOfRooms() == 1 ? GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getResources().getQuantityString(R.plurals.travel_party_section_single_room_accessibility, travelParty.getPartyMembers().size()), new Object[]{CommonAccessibilityUtils.getReadableNumberMultiRoom(roomNumber), Integer.valueOf(travelParty.getPartyMembers().size())}) : GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getResources().getQuantityString(R.plurals.travel_party_section_single_room_more_than_one_room_accessibility, travelParty.getPartyMembers().size()), new Object[]{CommonAccessibilityUtils.getReadableNumberMultiRoom(roomNumber), Integer.valueOf(travelParty.getPartyMembers().size())});
    }

    private String getMultiRoomAndMultiGuestContentDescription(TravelParty travelParty, String roomNumber, int roomIndex, int totalRooms) {
        return travelParty.getNumberOfRooms() == 1 ? GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getResources().getQuantityString(R.plurals.travel_party_section_multi_room_accessibility, travelParty.getPartyMembers().size()), new Object[]{CommonAccessibilityUtils.getReadableNumberMultiRoom(roomNumber), Integer.valueOf(travelParty.getPartyMembers().size()), Integer.valueOf(roomIndex), Integer.valueOf(totalRooms)}) : GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getResources().getQuantityString(R.plurals.travel_party_section_multi_room_more_than_one_room_accessibility, travelParty.getPartyMembers().size()), new Object[]{CommonAccessibilityUtils.getReadableNumberMultiRoom(roomNumber), Integer.valueOf(travelParty.getPartyMembers().size()), Integer.valueOf(roomIndex), Integer.valueOf(totalRooms)});
    }

    @NotNull
    public String getCheckInDatesContentDescription(@NotNull String checkInDates) {
        Intrinsics.checkNotNullParameter(checkInDates, "checkInDates");
        return StringsKt.replace$default(checkInDates, SelfEncodeAnalyticsUtils.DEFAULT_EMPTY_VALUE, GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.check_in_dates_to)), false, 4, (Object) null);
    }

    @NotNull
    public String getRoomTypeDescriptionContentDescription(@NotNull String roomTypeNumber) {
        Intrinsics.checkNotNullParameter(roomTypeNumber, "roomTypeNumber");
        return GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getString(R.string.room_info_room_type_description_accessibility), new Object[]{roomTypeNumber});
    }

    @NotNull
    public String getRoomTypeTitleContentDescription(@NotNull String roomTypeNumber) {
        Intrinsics.checkNotNullParameter(roomTypeNumber, "roomTypeNumber");
        return GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getString(R.string.room_info_room_type_title_accessibility), new Object[]{roomTypeNumber});
    }

    @NotNull
    public String getTravelPartyCarouselContentDescription(@Nullable String roomNumber) {
        return GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getString(R.string.travel_party_carousel_accessibility), new Object[]{roomNumber});
    }

    @NotNull
    public String getTravelPartyContentDescription(@NotNull TravelParty travelParty, @Nullable String roomNumber, int roomIndex, int totalRooms) {
        String strAsEServicesGlueTextFormatted;
        Intrinsics.checkNotNullParameter(travelParty, "travelParty");
        StringBuilder sb = new StringBuilder();
        boolean z = totalRooms > 1;
        boolean z2 = travelParty.getPartyMembers().size() > 1;
        if (z2 && z) {
            strAsEServicesGlueTextFormatted = getMultiRoomAndMultiGuestContentDescription(travelParty, roomNumber, roomIndex, totalRooms);
        } else if (z2) {
            strAsEServicesGlueTextFormatted = getMultiGuestContentDescription(travelParty, roomNumber);
        } else if (z) {
            strAsEServicesGlueTextFormatted = travelParty.getNumberOfRooms() == 1 ? GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getResources().getQuantityString(R.plurals.travel_party_section_multi_room_accessibility, travelParty.getPartyMembers().size()), new Object[]{CommonAccessibilityUtils.getReadableNumberMultiRoom(roomNumber), Integer.valueOf(roomIndex), Integer.valueOf(totalRooms)}) : GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getResources().getQuantityString(R.plurals.travel_party_section_multi_room_more_than_one_room_accessibility, travelParty.getPartyMembers().size()), new Object[]{CommonAccessibilityUtils.getReadableNumberMultiRoom(roomNumber), Integer.valueOf(roomIndex), Integer.valueOf(totalRooms)});
        } else {
            strAsEServicesGlueTextFormatted = GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getResources().getString(R.string.travel_party_section_single_room_accessibility_one), new Object[]{CommonAccessibilityUtils.getReadableNumber(roomNumber)});
        }
        sb.append(strAsEServicesGlueTextFormatted);
        for (TravelPartyMember travelPartyMember : travelParty.getPartyMembers()) {
            sb.append(", ");
            sb.append(GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getString(R.string.travel_party_member_name), new Object[]{travelPartyMember.getFirstName(), travelPartyMember.getLastName()}));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public String getTravelPartyMemberNameContentDescription(@Nullable String roomNumber, int position) {
        return GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getString(R.string.travel_party_member_name_accessibility), new Object[]{roomNumber, Integer.valueOf(position)});
    }

    @NotNull
    public String getTravelPartyTitleContentDescription(@NotNull String roomNumber) {
        Intrinsics.checkNotNullParameter(roomNumber, "roomNumber");
        return GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getString(R.string.travel_party_guests_title_accessibility), new Object[]{roomNumber});
    }
}
