package com.braze.enums;

import com.braze.enums.CardKey;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b)\b\u0087\u0081\u0002\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001+B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*¨\u0006,"}, d2 = {"Lcom/braze/enums/CardKey;", ResidentOffersDataFactory.EMPTY_STRING, "key", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "ID", "VIEWED", "CREATED", "EXPIRES_AT", "EXTRAS", "OPEN_URI_IN_WEBVIEW", "TYPE", "DISMISSED", "REMOVED", "PINNED", "DISMISSIBLE", "IS_TEST", "READ", "CLICKED", "IMAGE_ONLY_IMAGE", "IMAGE_ONLY_ALT_IMAGE", "IMAGE_ONLY_URL", "IMAGE_ONLY_ASPECT_RATIO", "CAPTIONED_IMAGE_IMAGE", "CAPTIONED_IMAGE_ALT_IMAGE", "CAPTIONED_IMAGE_TITLE", "CAPTIONED_IMAGE_DESCRIPTION", "CAPTIONED_IMAGE_URL", "CAPTIONED_IMAGE_DOMAIN", "CAPTIONED_IMAGE_ASPECT_RATIO", "TEXT_ANNOUNCEMENT_TITLE", "TEXT_ANNOUNCEMENT_DESCRIPTION", "TEXT_ANNOUNCEMENT_URL", "TEXT_ANNOUNCEMENT_DOMAIN", "SHORT_NEWS_IMAGE", "SHORT_NEWS_ALT_IMAGE", "SHORT_NEWS_TITLE", "SHORT_NEWS_DESCRIPTION", "SHORT_NEWS_URL", "SHORT_NEWS_DOMAIN", "Companion", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum CardKey {
    ID("id"),
    VIEWED("v"),
    CREATED("ca"),
    EXPIRES_AT("ea"),
    EXTRAS("e"),
    OPEN_URI_IN_WEBVIEW("uw"),
    TYPE("tp"),
    DISMISSED("d"),
    REMOVED("r"),
    PINNED("p"),
    DISMISSIBLE("db"),
    IS_TEST("t"),
    READ("read"),
    CLICKED("cl"),
    IMAGE_ONLY_IMAGE("i"),
    IMAGE_ONLY_ALT_IMAGE("image_alt"),
    IMAGE_ONLY_URL("u"),
    IMAGE_ONLY_ASPECT_RATIO("ar"),
    CAPTIONED_IMAGE_IMAGE("i"),
    CAPTIONED_IMAGE_ALT_IMAGE("image_alt"),
    CAPTIONED_IMAGE_TITLE("tt"),
    CAPTIONED_IMAGE_DESCRIPTION("ds"),
    CAPTIONED_IMAGE_URL("u"),
    CAPTIONED_IMAGE_DOMAIN("dm"),
    CAPTIONED_IMAGE_ASPECT_RATIO("ar"),
    TEXT_ANNOUNCEMENT_TITLE("tt"),
    TEXT_ANNOUNCEMENT_DESCRIPTION("ds"),
    TEXT_ANNOUNCEMENT_URL("u"),
    TEXT_ANNOUNCEMENT_DOMAIN("dm"),
    SHORT_NEWS_IMAGE("i"),
    SHORT_NEWS_ALT_IMAGE("image_alt"),
    SHORT_NEWS_TITLE("tt"),
    SHORT_NEWS_DESCRIPTION("ds"),
    SHORT_NEWS_URL("u"),
    SHORT_NEWS_DOMAIN("dm");

    private final String key;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String IMAGE_ONLY_KEY = "banner_image";
    private static final String CAPTIONED_IMAGE_KEY = "captioned_image";
    private static final String TEXT_ANNOUNCEMENT_KEY = "text_announcement";
    private static final String SHORT_NEWS_KEY = "short_news";
    private static final String CONTROL_KEY = "control";
    private static final Map<String, CardType> cardTypeMap = MapsKt.mapOf(new Pair[]{TuplesKt.to(IMAGE_ONLY_KEY, CardType.IMAGE), TuplesKt.to(CAPTIONED_IMAGE_KEY, CardType.CAPTIONED_IMAGE), TuplesKt.to(TEXT_ANNOUNCEMENT_KEY, CardType.TEXT_ANNOUNCEMENT), TuplesKt.to(SHORT_NEWS_KEY, CardType.SHORT_NEWS), TuplesKt.to(CONTROL_KEY, CardType.CONTROL)});

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/braze/enums/CardKey$Companion;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "IMAGE_ONLY_KEY", ResidentOffersDataFactory.EMPTY_STRING, "CAPTIONED_IMAGE_KEY", "SHORT_NEWS_KEY", "TEXT_ANNOUNCEMENT_KEY", "CONTROL_KEY", "cardTypeMap", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/braze/enums/CardType;", "getCardTypeFromJson", "jsonObject", "Lorg/json/JSONObject;", "getServerKeyFromCardType", "cardType", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String getCardTypeFromJson$lambda$0(JSONObject jSONObject) {
            return "Short News card doesn't contain image url, parsing type as Text Announcement. JSON: " + jSONObject;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @JvmStatic
        public final CardType getCardTypeFromJson(final JSONObject jsonObject) throws NoWhenBranchMatchedException {
            String optionalString;
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            String optionalString2 = JsonUtils.getOptionalString(jsonObject, CardKey.TYPE.getKey());
            if (optionalString2 != null && optionalString2.length() != 0 && Intrinsics.areEqual(optionalString2, CardKey.SHORT_NEWS_KEY) && ((optionalString = JsonUtils.getOptionalString(jsonObject, CardKey.SHORT_NEWS_IMAGE.getKey())) == null || optionalString.length() == 0)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: gf.a
                    public final Object invoke() {
                        return CardKey.Companion.getCardTypeFromJson$lambda$0(jsonObject);
                    }
                }, 6, (Object) null);
                optionalString2 = CardKey.TEXT_ANNOUNCEMENT_KEY;
            }
            return CardKey.cardTypeMap.containsKey(optionalString2) ? (CardType) CardKey.cardTypeMap.get(optionalString2) : CardType.DEFAULT;
        }

        @JvmStatic
        public final String getServerKeyFromCardType(CardType cardType) {
            Intrinsics.checkNotNullParameter(cardType, "cardType");
            for (Map.Entry entry : CardKey.cardTypeMap.entrySet()) {
                String str = (String) entry.getKey();
                if (cardType == ((CardType) entry.getValue())) {
                    return str;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    CardKey(String str) {
        this.key = str;
    }

    @JvmStatic
    public static final CardType getCardTypeFromJson(JSONObject jSONObject) {
        return INSTANCE.getCardTypeFromJson(jSONObject);
    }

    public static EnumEntries<CardKey> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final String getServerKeyFromCardType(CardType cardType) {
        return INSTANCE.getServerKeyFromCardType(cardType);
    }

    public final String getKey() {
        return this.key;
    }
}
