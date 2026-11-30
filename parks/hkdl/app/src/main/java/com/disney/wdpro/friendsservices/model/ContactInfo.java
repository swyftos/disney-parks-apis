package com.disney.wdpro.friendsservices.model;

import com.disney.id.android.Profile;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.reflect.TypeToken;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001eB3\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\u0016R(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/ContactInfo;", "Ljava/io/Serializable;", "", UXProxyConstants.FlowControl.TYPE_KEY, "", "emails", "", Profile.ADDRESSES, "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getType", "setType", "(Ljava/lang/String;)V", "Ljava/util/List;", "a", "()Ljava/util/List;", "setEmails", "(Ljava/util/List;)V", "getAddresses", "b", "ContactInfoDeserializer", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ContactInfo implements Serializable {
    private List<Object> addresses;
    private List<String> emails;
    private String type;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/ContactInfo$ContactInfoDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/disney/wdpro/friendsservices/model/ContactInfo;", "<init>", "()V", "Lcom/google/gson/JsonElement;", "json", "Ljava/lang/reflect/Type;", "typeOfT", "Lcom/google/gson/JsonDeserializationContext;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "a", "(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Lcom/disney/wdpro/friendsservices/model/ContactInfo;", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ContactInfoDeserializer implements JsonDeserializer<ContactInfo> {
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ContactInfo deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            JsonObject asJsonObject = json.getAsJsonObject();
            String asString = asJsonObject.get(UXProxyConstants.FlowControl.TYPE_KEY).getAsString();
            ContactInfo contactInfo = new ContactInfo(asString, null, null, 6, null);
            if (asJsonObject.has(UXProxyConstants.InvisibleChallenge.DETAILS_KEY)) {
                JsonArray asJsonArray = asJsonObject.get(UXProxyConstants.InvisibleChallenge.DETAILS_KEY).getAsJsonArray();
                if (Intrinsics.areEqual(asString, SensitiveDataObfuscator.SharedKeys.EMAIL)) {
                    Iterator it = asJsonArray.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        JsonElement jsonElement = (JsonElement) it.next();
                        List<String> listA = contactInfo.a();
                        String asString2 = jsonElement.getAsJsonObject().get(SensitiveDataObfuscator.SharedKeys.EMAIL).getAsString();
                        Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
                        listA.add(asString2);
                    }
                } else if (Intrinsics.areEqual(asString, "address")) {
                    Object objDeserialize = context.deserialize(asJsonArray, new TypeToken<List<Object>>() { // from class: com.disney.wdpro.friendsservices.model.ContactInfo$ContactInfoDeserializer$deserialize$addressType$1
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(objDeserialize, "deserialize(...)");
                    contactInfo.b((List) objDeserialize);
                }
            }
            return contactInfo;
        }
    }

    public ContactInfo(String str, List<String> list, List<Object> list2) {
        Intrinsics.checkNotNullParameter(list, "emails");
        Intrinsics.checkNotNullParameter(list2, Profile.ADDRESSES);
        this.type = str;
        this.emails = list;
        this.addresses = list2;
    }

    public final List<String> a() {
        return this.emails;
    }

    public final void b(List<Object> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.addresses = list;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactInfo)) {
            return false;
        }
        ContactInfo contactInfo = (ContactInfo) other;
        return Intrinsics.areEqual(this.type, contactInfo.type) && Intrinsics.areEqual(this.emails, contactInfo.emails) && Intrinsics.areEqual(this.addresses, contactInfo.addresses);
    }

    public int hashCode() {
        String str = this.type;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.emails.hashCode()) * 31) + this.addresses.hashCode();
    }

    public String toString() {
        return "ContactInfo(type=" + this.type + ", emails=" + this.emails + ", addresses=" + this.addresses + ")";
    }

    public /* synthetic */ ContactInfo(String str, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? new ArrayList() : list, (i & 4) != 0 ? new ArrayList() : list2);
    }
}
