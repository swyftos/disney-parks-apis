package com.braze.models;

import com.braze.enums.CardKey;
import com.braze.enums.CardType;
import com.braze.managers.h0;
import com.braze.models.cards.CaptionedImageCard;
import com.braze.models.cards.Card;
import com.braze.models.cards.ControlCard;
import com.braze.models.cards.ImageOnlyCard;
import com.braze.models.cards.ShortNewsCard;
import com.braze.models.cards.TextAnnouncementCard;
import com.braze.storage.ICardStorageProvider;
import com.braze.storage.l;
import com.braze.support.BrazeLogger;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class h {
    public static final h a = new h();

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Card a(h0 h0Var, ICardStorageProvider iCardStorageProvider, com.braze.analytics.b bVar, final JSONArray jSONArray, final Object obj) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(obj, "it");
        try {
            return a(new JSONObject(obj.toString()), h0Var, iCardStorageProvider, bVar);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) a, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: gf.k
                public final Object invoke() {
                    return com.braze.models.h.a(obj, jSONArray);
                }
            }, 4, (Object) null);
            return null;
        }
    }

    public static final String a(Object obj, JSONArray jSONArray) {
        return "Unable to create Card JSON in array. Ignoring. Was on element: " + obj + " of json array: " + jSONArray;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Card a(JSONObject jSONObject, h0 h0Var, ICardStorageProvider iCardStorageProvider, com.braze.analytics.b bVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(jSONObject, "jsonObject");
        Intrinsics.checkNotNullParameter(h0Var, "brazeManager");
        Intrinsics.checkNotNullParameter(iCardStorageProvider, "cardStorageProvider");
        Intrinsics.checkNotNullParameter(bVar, "cardAnalyticsProvider");
        CardType cardTypeFromJson = CardKey.INSTANCE.getCardTypeFromJson(jSONObject);
        int i = cardTypeFromJson == null ? -1 : e.a[cardTypeFromJson.ordinal()];
        if (i == 1) {
            return new ImageOnlyCard(jSONObject, h0Var, iCardStorageProvider, bVar);
        }
        if (i == 2) {
            return new CaptionedImageCard(jSONObject, h0Var, iCardStorageProvider, bVar);
        }
        if (i == 3) {
            return new ShortNewsCard(jSONObject, h0Var, iCardStorageProvider, bVar);
        }
        if (i == 4) {
            return new TextAnnouncementCard(jSONObject, h0Var, iCardStorageProvider, bVar);
        }
        if (i != 5) {
            return null;
        }
        return new ControlCard(jSONObject, h0Var, iCardStorageProvider, bVar);
    }

    public static final List a(final JSONArray jSONArray, final com.braze.managers.q qVar, final l lVar, final com.braze.analytics.a aVar) {
        Intrinsics.checkNotNullParameter(jSONArray, "cardJsonStringArray");
        Intrinsics.checkNotNullParameter(qVar, "brazeManager");
        Intrinsics.checkNotNullParameter(lVar, "cardStorageProvider");
        Intrinsics.checkNotNullParameter(aVar, "cardAnalyticsProvider");
        return SequencesKt.toList(SequencesKt.mapNotNull(SequencesKt.asSequence(SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(RangesKt.until(0, jSONArray.length())), new f(jSONArray)), new g(jSONArray)).iterator()), new Function1() { // from class: gf.j
            public final Object invoke(Object obj) {
                return com.braze.models.h.a(qVar, lVar, aVar, jSONArray, obj);
            }
        }));
    }
}
