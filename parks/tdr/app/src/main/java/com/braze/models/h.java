package com.braze.models;

import Ka.l;
import com.braze.enums.CardKey;
import com.braze.enums.CardType;
import com.braze.managers.m0;
import com.braze.managers.r;
import com.braze.models.cards.CaptionedImageCard;
import com.braze.models.cards.Card;
import com.braze.models.cards.ControlCard;
import com.braze.models.cards.ImageOnlyCard;
import com.braze.models.cards.ShortNewsCard;
import com.braze.models.cards.TextAnnouncementCard;
import com.braze.storage.ICardStorageProvider;
import com.braze.support.BrazeLogger;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f14783a = new h();

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Card a(m0 m0Var, ICardStorageProvider iCardStorageProvider, com.braze.analytics.b bVar, final JSONArray jSONArray, final Object obj) throws NoWhenBranchMatchedException {
        t.f(obj, "it");
        try {
            return a(new JSONObject(obj.toString()), m0Var, iCardStorageProvider, bVar);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f14783a, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: N2.k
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
    public static final Card a(JSONObject jSONObject, m0 m0Var, ICardStorageProvider iCardStorageProvider, com.braze.analytics.b bVar) throws NoWhenBranchMatchedException {
        t.f(jSONObject, "jsonObject");
        t.f(m0Var, "brazeManager");
        t.f(iCardStorageProvider, "cardStorageProvider");
        t.f(bVar, "cardAnalyticsProvider");
        CardType cardTypeFromJson = CardKey.INSTANCE.getCardTypeFromJson(jSONObject);
        int i5 = cardTypeFromJson == null ? -1 : e.f14780a[cardTypeFromJson.ordinal()];
        if (i5 == 1) {
            return new ImageOnlyCard(jSONObject, m0Var, iCardStorageProvider, bVar);
        }
        if (i5 == 2) {
            return new CaptionedImageCard(jSONObject, m0Var, iCardStorageProvider, bVar);
        }
        if (i5 == 3) {
            return new ShortNewsCard(jSONObject, m0Var, iCardStorageProvider, bVar);
        }
        if (i5 == 4) {
            return new TextAnnouncementCard(jSONObject, m0Var, iCardStorageProvider, bVar);
        }
        if (i5 != 5) {
            return null;
        }
        return new ControlCard(jSONObject, m0Var, iCardStorageProvider, bVar);
    }

    public static final List a(final JSONArray jSONArray, final r rVar, final com.braze.storage.p pVar, final com.braze.analytics.a aVar) {
        t.f(jSONArray, "cardJsonStringArray");
        t.f(rVar, "brazeManager");
        t.f(pVar, "cardStorageProvider");
        t.f(aVar, "cardAnalyticsProvider");
        return Ta.m.Q(Ta.m.J(Ta.m.g(Ta.m.I(Ta.m.y(kotlin.collections.q.Y(Pa.f.k(0, jSONArray.length())), new f(jSONArray)), new g(jSONArray)).iterator()), new l() { // from class: N2.j
            public final Object invoke(Object obj) {
                return com.braze.models.h.a(rVar, pVar, aVar, jSONArray, obj);
            }
        }));
    }
}
