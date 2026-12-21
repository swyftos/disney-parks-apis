package com.go.disney.flutter.data.mappers;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.vo.SpotlightItem;
import com.go.disney.flutter.data.model.MyPlansFlutterData;
import com.go.disney.flutter.utils.FlutterUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FlutterJsonMapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u000b2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\b¢\u0006\u0004\b\u0010\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;", "", "Lcom/google/gson/Gson;", "gson", "Lcom/go/disney/flutter/utils/FlutterUtils;", "utils", "<init>", "(Lcom/google/gson/Gson;Lcom/go/disney/flutter/utils/FlutterUtils;)V", "", "Lcom/go/disney/disneycruise/onboard/content/feature/spotlight/vo/SpotlightItem;", OnBoardMetricsAnalyticsConstants.ITEMS, "", "spotlightItemToJson", "(Ljava/util/List;)Ljava/lang/String;", "Lcom/go/disney/flutter/data/model/MyPlansFlutterData;", "cards", "itineraryItemToJson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "Lcom/go/disney/flutter/utils/FlutterUtils;", "getUtils", "()Lcom/go/disney/flutter/utils/FlutterUtils;", "Companion", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
@SourceDebugExtension({"SMAP\nFlutterJsonMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlutterJsonMapper.kt\ncom/go/disney/flutter/data/mappers/FlutterJsonMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,60:1\n1557#2:61\n1628#2,3:62\n*S KotlinDebug\n*F\n+ 1 FlutterJsonMapper.kt\ncom/go/disney/flutter/data/mappers/FlutterJsonMapper\n*L\n19#1:61\n19#1:62,3\n*E\n"})
public final class FlutterJsonMapper {
    private final Gson gson;
    private final FlutterUtils utils;

    @Inject
    public FlutterJsonMapper(@Named("flutter_gson") Gson gson, FlutterUtils flutterUtils) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(flutterUtils, "utils");
        this.gson = gson;
        this.utils = flutterUtils;
    }

    public final String spotlightItemToJson(List<? extends SpotlightItem> items) {
        ArrayList arrayList;
        if (items != null) {
            List<? extends SpotlightItem> list = items;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (SpotlightItem spotlightItem : list) {
                final String name = spotlightItem.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                final String description = spotlightItem.getDescription();
                Intrinsics.checkNotNullExpressionValue(description, "getDescription(...)");
                final String name2 = spotlightItem.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                final String description2 = spotlightItem.getDescription();
                Intrinsics.checkNotNullExpressionValue(description2, "getDescription(...)");
                final String imageUrl = spotlightItem.getImageUrl();
                Intrinsics.checkNotNullExpressionValue(imageUrl, "getImageUrl(...)");
                final String str = "dcl://spotlight-at-sea/details?title=" + this.utils.encodeDeeplinkUTF8(spotlightItem.getName()) + "&description=" + this.utils.encodeDeeplinkUTF8(spotlightItem.getDescription()) + "&imageUrl=" + spotlightItem.getImageUrl() + "&presentation=stepToRight";
                arrayList.add(new Object(name, description, name2, description2, imageUrl, str) { // from class: com.go.disney.flutter.data.model.SpotlightAtSeaFlutterData$Item
                    private final String accessibilityDescription;
                    private final String accessibilityTitle;
                    private final String deeplink;
                    private final String description;
                    private final String media;
                    private final String title;

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!(other instanceof Item)) {
                            return false;
                        }
                        Item item = (Item) other;
                        return Intrinsics.areEqual(this.title, item.title) && Intrinsics.areEqual(this.description, item.description) && Intrinsics.areEqual(this.accessibilityTitle, item.accessibilityTitle) && Intrinsics.areEqual(this.accessibilityDescription, item.accessibilityDescription) && Intrinsics.areEqual(this.media, item.media) && Intrinsics.areEqual(this.deeplink, item.deeplink);
                    }

                    public int hashCode() {
                        return (((((((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.accessibilityTitle.hashCode()) * 31) + this.accessibilityDescription.hashCode()) * 31) + this.media.hashCode()) * 31) + this.deeplink.hashCode();
                    }

                    public String toString() {
                        return "Item(title=" + this.title + ", description=" + this.description + ", accessibilityTitle=" + this.accessibilityTitle + ", accessibilityDescription=" + this.accessibilityDescription + ", media=" + this.media + ", deeplink=" + this.deeplink + ")";
                    }

                    {
                        Intrinsics.checkNotNullParameter(name, "title");
                        Intrinsics.checkNotNullParameter(description, "description");
                        Intrinsics.checkNotNullParameter(name2, "accessibilityTitle");
                        Intrinsics.checkNotNullParameter(description2, "accessibilityDescription");
                        Intrinsics.checkNotNullParameter(imageUrl, OnBoardMetricsAnalyticsConstants.MEDIA);
                        Intrinsics.checkNotNullParameter(str, OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_DEEPLINK);
                        this.title = name;
                        this.description = description;
                        this.accessibilityTitle = name2;
                        this.accessibilityDescription = description2;
                        this.media = imageUrl;
                        this.deeplink = str;
                    }
                });
            }
        } else {
            arrayList = null;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.add(OnBoardMetricsAnalyticsConstants.ITEMS, this.gson.toJsonTree(arrayList));
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String itineraryItemToJson(List<MyPlansFlutterData> cards) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("cards", this.gson.toJsonTree(cards));
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
