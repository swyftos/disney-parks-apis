package com.disney.wdpro.friendsservices.model;

import com.google.android.gms.common.Scopes;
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
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.ErrorBundle;
import org.jivesoftware.smackx.address.packet.MultipleAddresses;
import org.jivesoftware.smackx.json.packet.JsonPacketExtension;

/* JADX INFO: compiled from: ContactInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001eB3\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\u0016R(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/ContactInfo;", "Ljava/io/Serializable;", "", "type", "", "emails", "", "addresses", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getType", "setType", "(Ljava/lang/String;)V", "Ljava/util/List;", "getEmails", "()Ljava/util/List;", "setEmails", "(Ljava/util/List;)V", "getAddresses", "setAddresses", "ContactInfoDeserializer", "friends-services_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ContactInfo implements Serializable {
    private List<Object> addresses;
    private List<String> emails;
    private String type;

    public ContactInfo() {
        this(null, null, null, 7, null);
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

    public ContactInfo(String str, List<String> emails, List<Object> addresses) {
        Intrinsics.checkNotNullParameter(emails, "emails");
        Intrinsics.checkNotNullParameter(addresses, "addresses");
        this.type = str;
        this.emails = emails;
        this.addresses = addresses;
    }

    public /* synthetic */ ContactInfo(String str, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? new ArrayList() : list, (i & 4) != 0 ? new ArrayList() : list2);
    }

    public final List<String> getEmails() {
        return this.emails;
    }

    public final void setAddresses(List<Object> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.addresses = list;
    }

    /* JADX INFO: compiled from: ContactInfo.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/ContactInfo$ContactInfoDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/disney/wdpro/friendsservices/model/ContactInfo;", "()V", "deserialize", JsonPacketExtension.ELEMENT, "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "friends-services_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ContactInfoDeserializer implements JsonDeserializer<ContactInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.JsonDeserializer
        public ContactInfo deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
            Intrinsics.checkNotNullParameter(context, "context");
            JsonObject asJsonObject = json.getAsJsonObject();
            String asString = asJsonObject.get("type").getAsString();
            ContactInfo contactInfo = new ContactInfo(asString, null, null, 6, null);
            if (asJsonObject.has(ErrorBundle.DETAIL_ENTRY)) {
                JsonArray asJsonArray = asJsonObject.get(ErrorBundle.DETAIL_ENTRY).getAsJsonArray();
                if (Intrinsics.areEqual(asString, Scopes.EMAIL)) {
                    for (JsonElement jsonElement : asJsonArray) {
                        List<String> emails = contactInfo.getEmails();
                        String asString2 = jsonElement.getAsJsonObject().get(Scopes.EMAIL).getAsString();
                        Intrinsics.checkNotNullExpressionValue(asString2, "jsonElement.asJsonObject[JsonKeys.EMAIL].asString");
                        emails.add(asString2);
                    }
                } else if (Intrinsics.areEqual(asString, MultipleAddresses.Address.ELEMENT)) {
                    Object objDeserialize = context.deserialize(asJsonArray, new TypeToken<List<Object>>() { // from class: com.disney.wdpro.friendsservices.model.ContactInfo$ContactInfoDeserializer$deserialize$addressType$1
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(objDeserialize, "context.deserialize(asJsonArray, addressType)");
                    contactInfo.setAddresses((List) objDeserialize);
                }
            }
            return contactInfo;
        }
    }
}
