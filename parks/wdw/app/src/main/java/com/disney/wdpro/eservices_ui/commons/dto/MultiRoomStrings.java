package com.disney.wdpro.eservices_ui.commons.dto;

import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0017\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0016\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/dto/MultiRoomStrings;", "", ResortConfigurationModel.DISCLAIMER_TEXT_KEY, "", ResortConfigurationModel.ROOM_CHECK_BACK_LABEL_KEY, ResortConfigurationModel.ROOM_NOT_READY_KEY, ResortConfigurationModel.ROOM_NOT_READY_ACCESSIBILITY_KEY, ResortConfigurationModel.ROOM_NUMBER_EMPTY_KEY, ResortConfigurationModel.ROOM_NUMBER_LABEL_KEY, ResortConfigurationModel.SHOW_ROOM_NUMBER_BUTTON_KEY, "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDisclaimerText", "()Ljava/lang/String;", "getRoomCheckBackLabel", "getRoomNotReady", "getRoomNotReadyAccessibility", "getRoomNumberEmpty", "getRoomNumberLabel", "getShowRoomNumberButton", "getTitle", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class MultiRoomStrings {

    @Nullable
    private final String disclaimerText;

    @Nullable
    private final String roomCheckBackLabel;

    @Nullable
    private final String roomNotReady;

    @Nullable
    private final String roomNotReadyAccessibility;

    @Nullable
    private final String roomNumberEmpty;

    @Nullable
    private final String roomNumberLabel;

    @Nullable
    private final String showRoomNumberButton;

    @Nullable
    private final String title;

    public MultiRoomStrings(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this.disclaimerText = str;
        this.roomCheckBackLabel = str2;
        this.roomNotReady = str3;
        this.roomNotReadyAccessibility = str4;
        this.roomNumberEmpty = str5;
        this.roomNumberLabel = str6;
        this.showRoomNumberButton = str7;
        this.title = str8;
    }

    @Nullable
    public String getDisclaimerText() {
        return this.disclaimerText;
    }

    @Nullable
    public String getRoomCheckBackLabel() {
        return this.roomCheckBackLabel;
    }

    @Nullable
    public String getRoomNotReady() {
        return this.roomNotReady;
    }

    @Nullable
    public String getRoomNotReadyAccessibility() {
        return this.roomNotReadyAccessibility;
    }

    @Nullable
    public String getRoomNumberEmpty() {
        return this.roomNumberEmpty;
    }

    @Nullable
    public String getRoomNumberLabel() {
        return this.roomNumberLabel;
    }

    @Nullable
    public String getShowRoomNumberButton() {
        return this.showRoomNumberButton;
    }

    @Nullable
    public String getTitle() {
        return this.title;
    }
}
