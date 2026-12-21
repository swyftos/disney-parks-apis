package bo.app;

import android.content.Context;
import android.content.SharedPreferences;
import com.braze.enums.CardKey;
import com.braze.events.FeedUpdatedEvent;
import com.braze.models.cards.Card;
import com.braze.storage.ICardStorageProvider;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.StringUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
public final class p1 implements ICardStorageProvider {
    public static final b f = new b(null);
    private final z1 a;
    private final SharedPreferences b;
    private final Set c;
    private final Set d;
    private final b2 e;

    public enum a {
        READ_CARDS("read_cards_set", "read_cards_flat"),
        VIEWED_CARDS("viewed_cards_set", "viewed_cards_flat");

        private final String b;
        private final String c;

        a(String str, String str2) {
            this.b = str;
            this.c = str2;
        }

        public final String b() {
            return this.c;
        }

        public final String c() {
            return this.b;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Set a(String str) {
            Intrinsics.checkNotNullParameter(str, "input");
            HashSet hashSet = new HashSet();
            String[] strArr = (String[]) StringsKt.split$default(str, new String[]{";"}, false, 0, 6, (Object) null).toArray(new String[0]);
            Collections.addAll(hashSet, Arrays.copyOf(strArr, strArr.length));
            return hashSet;
        }

        private b() {
        }

        public final Set a(JSONArray jSONArray) throws JSONException {
            Intrinsics.checkNotNullParameter(jSONArray, "cardsArray");
            HashSet hashSet = new HashSet();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                CardKey cardKey = CardKey.ID;
                if (jSONObject.has(cardKey.getFeedKey())) {
                    String string = jSONObject.getString(cardKey.getFeedKey());
                    Intrinsics.checkNotNullExpressionValue(string, "card.getString(CardKey.ID.feedKey)");
                    hashSet.add(string);
                }
            }
            return hashSet;
        }
    }

    static final class c extends Lambda implements Function0 {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str) {
            super(0);
            this.b = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Updating offline feed for user with id: " + this.b;
        }
    }

    static final class d extends Lambda implements Function0 {
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, String str2) {
            super(0);
            this.b = str;
            this.c = str2;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "The received cards are for user " + this.b + " and the current user is " + this.c + ", the cards will be discarded and no changes will be made.";
        }
    }

    public p1(Context context, String str, z1 z1Var) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(z1Var, "brazeManager");
        this.a = z1Var;
        this.e = new o1();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.appboy.storage.feedstorageprovider" + StringUtils.getCacheFileSuffix(context, str == null ? "" : str), 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…Id, Context.MODE_PRIVATE)");
        this.b = sharedPreferences;
        this.c = a(a.VIEWED_CARDS);
        this.d = a(a.READ_CARDS);
        a(str);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public FeedUpdatedEvent getCachedCardsAsEvent() {
        return a(new JSONArray(this.b.getString("cards", "[]")), this.b.getString("uid", ""), true, this.b.getLong("cards_timestamp", -1L));
    }

    public void markCardAsClicked(String str) {
        Intrinsics.checkNotNullParameter(str, "cardId");
    }

    public void markCardAsDismissed(String str) {
        Intrinsics.checkNotNullParameter(str, "cardId");
    }

    public void markCardAsViewed(String str) {
        Intrinsics.checkNotNullParameter(str, "cardId");
        if (this.c.contains(str)) {
            return;
        }
        this.c.add(str);
        a(this.c, a.VIEWED_CARDS);
    }

    public void markCardAsVisuallyRead(String str) {
        Intrinsics.checkNotNullParameter(str, "cardId");
        if (this.d.contains(str)) {
            return;
        }
        this.d.add(str);
        a(this.d, a.READ_CARDS);
    }

    public final FeedUpdatedEvent a(JSONArray jSONArray, String str) {
        Intrinsics.checkNotNullParameter(jSONArray, "cardsArray");
        String str2 = str == null ? "" : str;
        String string = this.b.getString("uid", "");
        if (Intrinsics.areEqual(string, str2)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.I, (Throwable) null, new c(str), 2, (Object) null);
            long jNowInSeconds = DateTimeUtils.nowInSeconds();
            a(jSONArray, jNowInSeconds);
            Set set = this.c;
            b bVar = f;
            set.retainAll(bVar.a(jSONArray));
            a(this.c, a.VIEWED_CARDS);
            this.d.retainAll(bVar.a(jSONArray));
            a(this.d, a.READ_CARDS);
            return a(jSONArray, str, false, jNowInSeconds);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new d(str, string), 3, (Object) null);
        return null;
    }

    private final FeedUpdatedEvent a(JSONArray jSONArray, String str, boolean z, long j) {
        List listA;
        if (jSONArray.length() == 0) {
            listA = new ArrayList();
        } else {
            listA = u.a(jSONArray, new CardKey.Provider(false), this.a, this, this.e);
        }
        List<Card> list = listA;
        for (Card card : list) {
            if (this.c.contains(card.getId())) {
                card.setViewed(true);
                card.setIndicatorHighlighted(true);
            }
            if (this.d.contains(card.getId())) {
                card.setIndicatorHighlighted(true);
            }
        }
        return new FeedUpdatedEvent(list, str, z, j);
    }

    private final Set a(a aVar) {
        String strB = aVar.b();
        if (this.b.contains(strB)) {
            String string = this.b.getString(strB, null);
            Set setA = string != null ? f.a(string) : null;
            SharedPreferences.Editor editorEdit = this.b.edit();
            editorEdit.remove(strB);
            editorEdit.apply();
            if (setA != null) {
                a(setA, aVar);
                return setA;
            }
        }
        return new ConcurrentSkipListSet(this.b.getStringSet(aVar.c(), new HashSet()));
    }

    private final void a(JSONArray jSONArray, long j) {
        SharedPreferences.Editor editorEdit = this.b.edit();
        if (jSONArray.length() == 0) {
            editorEdit.remove("cards");
        } else {
            editorEdit.putString("cards", JSONArrayInstrumentation.toString(jSONArray));
        }
        editorEdit.putLong("cards_timestamp", j);
        editorEdit.apply();
    }

    private final void a(String str) {
        SharedPreferences.Editor editorEdit = this.b.edit();
        editorEdit.putString("uid", str);
        editorEdit.apply();
    }

    public final void a(Set set, a aVar) {
        Intrinsics.checkNotNullParameter(set, "cardIds");
        Intrinsics.checkNotNullParameter(aVar, "property");
        String strC = aVar.c();
        SharedPreferences.Editor editorEdit = this.b.edit();
        if (set.isEmpty()) {
            editorEdit.remove(strC);
        } else {
            editorEdit.putStringSet(strC, set);
        }
        editorEdit.apply();
    }
}
