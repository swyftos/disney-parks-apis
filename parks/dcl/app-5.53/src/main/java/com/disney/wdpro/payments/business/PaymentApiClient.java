package com.disney.wdpro.payments.business;

import com.disney.wdpro.payments.models.CardBalanceDetails;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.CardToken;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.payments.models.TokenizedCard;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.SessionFilterEnum;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public interface PaymentApiClient {
    CardBalanceDetails getCardBalance(List<CardToken> list, String str) throws IOException;

    Session getSessionByToken(String str, String str2, String str3, String str4, String str5, Boolean bool, SessionFilterEnum... sessionFilterEnumArr) throws IOException;

    ProcessedCards processPaymentWithOutSession(String str, String str2, List<CardDetails> list, String str3, Long l, FraudParameter... fraudParameterArr) throws IOException;

    <T> void sendLogs(String str, int i, T t) throws IOException;

    TokenizedCard tokenizeCard(String str, CardTypeEnum cardTypeEnum, String str2) throws IOException;

    ProcessedCards unlockGiftCard(List<Map<String, Object>> list) throws IOException;
}
