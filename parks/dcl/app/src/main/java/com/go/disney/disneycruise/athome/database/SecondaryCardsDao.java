package com.go.disney.disneycruise.athome.database;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface SecondaryCardsDao {
    void deleteAll();

    void deleteConfirmationNumber(String stateroomConfirmationNumber);

    List<Integer> getCardsListByID(String confirmationID);

    void putCard(SecondaryCardEntity card);
}
