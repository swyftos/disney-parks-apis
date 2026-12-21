package com.go.disney.disneycruise.chat.data.database.dao;

import com.go.disney.disneycruise.chat.data.database.entities.PendingAckMessages;
import com.go.disney.disneycruise.db.dao.BaseDao;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public interface PendingAckMessagesDao extends BaseDao<PendingAckMessages> {
    PendingAckMessages[] getMessageByStatus(String ackStatus);

    PendingAckMessages[] getNonLoggedUserMessages(long loggedUserId, String chatId);

    void insert(PendingAckMessages... entityToInsert);

    void updateFromId(String messageId, String localPart);
}
