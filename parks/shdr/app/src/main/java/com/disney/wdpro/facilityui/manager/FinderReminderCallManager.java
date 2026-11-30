package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.facilityui.model.jpushModel.CreateReminderScheduleResponse;
import com.disney.wdpro.facilityui.model.jpushModel.DeleteReminderScheduleResponse;
import com.disney.wdpro.facilityui.model.jpushModel.JPushCreateReminderScheduleBody;
import com.disney.wdpro.facilityui.model.jpushModel.JPushDeleteReminderScheduleBody;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.profile_ui.manager.ResponseEvent;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\n\u000bJ\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH'¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/facilityui/manager/FinderReminderCallManager;", "", "createJPushReminderScheduleApi", "Lcom/disney/wdpro/facilityui/manager/FinderReminderCallManager$CreateJPushReminderScheduleEvent;", "createReminderScheduleBody", "Lcom/disney/wdpro/facilityui/model/jpushModel/JPushCreateReminderScheduleBody;", "deleteJPushReminderScheduleApi", "Lcom/disney/wdpro/facilityui/manager/FinderReminderCallManager$DeleteJPushReminderScheduleEvent;", "deleteReminderScheduleBody", "Lcom/disney/wdpro/facilityui/model/jpushModel/JPushDeleteReminderScheduleBody;", "CreateJPushReminderScheduleEvent", "DeleteJPushReminderScheduleEvent", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface FinderReminderCallManager {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/facilityui/manager/FinderReminderCallManager$CreateJPushReminderScheduleEvent;", "Lcom/disney/wdpro/profile_ui/manager/ResponseEvent;", "Lcom/disney/wdpro/facilityui/model/jpushModel/CreateReminderScheduleResponse;", "<init>", "()V", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CreateJPushReminderScheduleEvent extends ResponseEvent<CreateReminderScheduleResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/facilityui/manager/FinderReminderCallManager$DeleteJPushReminderScheduleEvent;", "Lcom/disney/wdpro/profile_ui/manager/ResponseEvent;", "Lcom/disney/wdpro/facilityui/model/jpushModel/DeleteReminderScheduleResponse;", "<init>", "()V", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DeleteJPushReminderScheduleEvent extends ResponseEvent<DeleteReminderScheduleResponse> {
    }

    @UIEvent
    CreateJPushReminderScheduleEvent createJPushReminderScheduleApi(JPushCreateReminderScheduleBody createReminderScheduleBody);

    @UIEvent
    DeleteJPushReminderScheduleEvent deleteJPushReminderScheduleApi(JPushDeleteReminderScheduleBody deleteReminderScheduleBody);
}
