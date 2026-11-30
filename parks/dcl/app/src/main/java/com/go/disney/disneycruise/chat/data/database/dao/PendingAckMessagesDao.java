package com.go.disney.disneycruise.chat.data.database.dao;

import com.go.disney.disneycruise.chat.data.database.entities.PendingAckMessages;
import com.go.disney.disneycruise.db.dao.BaseDao;

/* JADX INFO: loaded from: classes5.dex */
public interface PendingAckMessagesDao extends BaseDao<PendingAckMessages> {
    PendingAckMessages[] getMessageByStatus(String ackStatus);

    PendingAckMessages[] getNonLoggedUserMessages(long loggedUserId, String chatId);

    void insert(PendingAckMessages... entityToInsert);

    void updateFromId(String messageId, String localPart);
}
