package com.disney.wdpro.opp.dine.common.ext;

import com.disney.wdpro.payments.models.BaseCardDetails;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r*\u00020\u000f\u001a\f\u0010\u0010\u001a\u00020\u0001*\u0004\u0018\u00010\u000f\u001a \u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u000e0\u000e0\r*\u00020\u0013H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"PROCESSED_CARDS_PAID_AMOUNT", "", "PROCESSED_CARDS_REMAINING_AMOUNT", "PROCESSED_CARDS_ERRORS", "PROCESSED_CARDS_WALLET_VERSION_ID", "PROCESSED_CARDS_APPROVED", "PROCESSED_CARDS_DECLINED", "BASE_CARD_DETAILS_AMOUNT", "BASE_CARD_DETAILS_ISSUER", "BASE_CARD_DETAILS_FAILED_WALLET_SAVE", "BASE_CARD_DETAILS_SAVE_TO_PROFILE", "BASE_CARD_DETAILS_TYPE", "toMapBreadcrumb", "", "", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "toMapBreadcrumbToJson", "toMapBreadCrumb", "kotlin.jvm.PlatformType", "Lcom/disney/wdpro/payments/models/BaseCardDetails;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "ProcessedCardsUtils")
@Instrumented
@SourceDebugExtension({"SMAP\nProcessedCardsExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProcessedCardsExt.kt\ncom/disney/wdpro/opp/dine/common/ext/ProcessedCardsUtils\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,70:1\n126#2:71\n153#2,3:72\n126#2:75\n153#2,3:76\n*S KotlinDebug\n*F\n+ 1 ProcessedCardsExt.kt\ncom/disney/wdpro/opp/dine/common/ext/ProcessedCardsUtils\n*L\n33#1:71\n33#1:72,3\n38#1:75\n38#1:76,3\n*E\n"})
public final class ProcessedCardsUtils {

    @NotNull
    private static final String BASE_CARD_DETAILS_AMOUNT = "amount";

    @NotNull
    private static final String BASE_CARD_DETAILS_FAILED_WALLET_SAVE = "failedWalletSave";

    @NotNull
    private static final String BASE_CARD_DETAILS_ISSUER = "issuer";

    @NotNull
    private static final String BASE_CARD_DETAILS_SAVE_TO_PROFILE = "saveToProfile";

    @NotNull
    private static final String BASE_CARD_DETAILS_TYPE = "type";

    @NotNull
    private static final String PROCESSED_CARDS_APPROVED = "approved";

    @NotNull
    private static final String PROCESSED_CARDS_DECLINED = "declined";

    @NotNull
    private static final String PROCESSED_CARDS_ERRORS = "errors";

    @NotNull
    private static final String PROCESSED_CARDS_PAID_AMOUNT = "paidAmount";

    @NotNull
    private static final String PROCESSED_CARDS_REMAINING_AMOUNT = "remainingAmount";

    @NotNull
    private static final String PROCESSED_CARDS_WALLET_VERSION_ID = "walletVersionId";

    private static final Map<String, Object> toMapBreadCrumb(BaseCardDetails baseCardDetails) {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to(BASE_CARD_DETAILS_AMOUNT, baseCardDetails.getAmount()), TuplesKt.to(BASE_CARD_DETAILS_ISSUER, baseCardDetails.getIssuer()), TuplesKt.to(BASE_CARD_DETAILS_FAILED_WALLET_SAVE, Boolean.valueOf(baseCardDetails.isFailedWalletSave())), TuplesKt.to(BASE_CARD_DETAILS_SAVE_TO_PROFILE, Boolean.valueOf(baseCardDetails.isSaveToProfile())), TuplesKt.to("type", baseCardDetails.getType())});
    }

    @NotNull
    public static final Map<String, Object> toMapBreadcrumb(@NotNull ProcessedCards processedCards) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(processedCards, "<this>");
        Pair pair = TuplesKt.to(PROCESSED_CARDS_PAID_AMOUNT, processedCards.getPaidAmount());
        Pair pair2 = TuplesKt.to(PROCESSED_CARDS_REMAINING_AMOUNT, processedCards.getRemainingAmount());
        Pair pair3 = TuplesKt.to(PROCESSED_CARDS_ERRORS, processedCards.getErrors());
        Pair pair4 = TuplesKt.to(PROCESSED_CARDS_WALLET_VERSION_ID, processedCards.getWalletVersionId());
        Map approved = processedCards.getApproved();
        ArrayList arrayList2 = null;
        if (approved != null) {
            arrayList = new ArrayList(approved.size());
            for (Map.Entry entry : approved.entrySet()) {
                Object key = entry.getKey();
                BaseCardDetails baseCardDetails = (BaseCardDetails) entry.getValue();
                arrayList.add(MapsKt.mapOf(TuplesKt.to(key, baseCardDetails != null ? toMapBreadCrumb(baseCardDetails) : null)));
            }
        } else {
            arrayList = null;
        }
        Pair pair5 = TuplesKt.to(PROCESSED_CARDS_APPROVED, arrayList);
        Map declined = processedCards.getDeclined();
        if (declined != null) {
            ArrayList arrayList3 = new ArrayList(declined.size());
            for (Map.Entry entry2 : declined.entrySet()) {
                Object key2 = entry2.getKey();
                BaseCardDetails baseCardDetails2 = (BaseCardDetails) entry2.getValue();
                arrayList3.add(MapsKt.mapOf(TuplesKt.to(key2, baseCardDetails2 != null ? toMapBreadCrumb(baseCardDetails2) : null)));
            }
            arrayList2 = arrayList3;
        }
        return MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, TuplesKt.to(PROCESSED_CARDS_DECLINED, arrayList2)});
    }

    @NotNull
    public static final String toMapBreadcrumbToJson(@Nullable ProcessedCards processedCards) {
        String json;
        if (processedCards != null) {
            try {
                json = GsonInstrumentation.toJson(new Gson(), toMapBreadcrumb(processedCards));
            } catch (JsonParseException unused) {
                json = "";
            }
        } else {
            json = null;
        }
        return json == null ? "" : json;
    }
}
