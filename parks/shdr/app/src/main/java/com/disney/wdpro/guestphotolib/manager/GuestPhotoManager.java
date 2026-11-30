package com.disney.wdpro.guestphotolib.manager;

import com.disney.wdpro.commons.ResponseEvent;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.guestphotolib.model.GuestEditNickNameEvent;
import com.disney.wdpro.guestphotolib.model.GuestImageModel;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\nJ\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H'J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H'¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/guestphotolib/manager/GuestPhotoManager;", "", "updateNickName", "Lcom/disney/wdpro/guestphotolib/model/GuestEditNickNameEvent;", "id", "", "nickName", "getGuestImage", "Lcom/disney/wdpro/guestphotolib/manager/GuestPhotoManager$GuestImageDatesEvent;", FacialPassConstants.KEY_REQUEST_VISUAL_ID, "GuestImageDatesEvent", "guest-photo-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface GuestPhotoManager {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/guestphotolib/manager/GuestPhotoManager$GuestImageDatesEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/guestphotolib/model/GuestImageModel;", "<init>", "()V", "guest-photo-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class GuestImageDatesEvent extends ResponseEvent<GuestImageModel> {
    }

    @UIEvent
    GuestImageDatesEvent getGuestImage(String visualId);

    @UIEvent
    GuestEditNickNameEvent updateNickName(String id, String nickName);
}
