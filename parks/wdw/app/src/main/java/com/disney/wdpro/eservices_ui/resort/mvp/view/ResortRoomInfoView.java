package com.disney.wdpro.eservices_ui.resort.mvp.view;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0012\u0010\n\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0012\u0010\u000b\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0012\u0010\f\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\b\u0010\r\u001a\u00020\u0007H&J8\u0010\u000e\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\tH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/mvp/view/ResortRoomInfoView;", "", "parentChildCount", "", "getParentChildCount", "()I", "setConfirmation", "", "text", "", "setDetail", "setConfirmationContentDescription", "setDetailContentDescription", "hideRoomTypeParentView", "inflateAndAddRoomTypeView", "roomType", "totalAccommodations", "thisAccommodation", "labelContentDescription", "valueContentDescription", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ResortRoomInfoView {
    int getParentChildCount();

    void hideRoomTypeParentView();

    void inflateAndAddRoomTypeView(@Nullable String roomType, int totalAccommodations, @Nullable String thisAccommodation, @Nullable String labelContentDescription, @Nullable String valueContentDescription);

    void setConfirmation(@Nullable String text);

    void setConfirmationContentDescription(@Nullable String text);

    void setDetail(@Nullable String text);

    void setDetailContentDescription(@Nullable String text);
}
