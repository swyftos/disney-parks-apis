package com.disney.wdpro.friendsservices.model;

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
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001fB3\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J5\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011¨\u0006 "}, d2 = {"Lcom/disney/wdpro/friendsservices/model/ContactInfo;", "Ljava/io/Serializable;", "type", StringUtils.EMPTY, "emails", StringUtils.EMPTY, "addresses", "Lcom/disney/wdpro/friendsservices/model/Address;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getEmails", "()Ljava/util/List;", "setEmails", "(Ljava/util/List;)V", "getAddresses", "setAddresses", "component1", "component2", "component3", "copy", "equals", StringUtils.EMPTY, "other", StringUtils.EMPTY, "hashCode", StringUtils.EMPTY, "toString", "ContactInfoDeserializer", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ContactInfo implements Serializable {

    @NotNull
    private List<Address> addresses;

    @NotNull
    private List<String> emails;

    @Nullable
    private String type;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/ContactInfo$ContactInfoDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/disney/wdpro/friendsservices/model/ContactInfo;", "<init>", "()V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ContactInfoDeserializer implements JsonDeserializer<ContactInfo> {
        @NotNull
        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public ContactInfo m15deserialize(@NotNull JsonElement json, @NotNull Type typeOfT, @NotNull JsonDeserializationContext context) throws JsonParseException {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
            Intrinsics.checkNotNullParameter(context, "context");
            JsonObject asJsonObject = json.getAsJsonObject();
            String asString = asJsonObject.get("type").getAsString();
            ContactInfo contactInfo = new ContactInfo(asString, null, null, 6, null);
            if (asJsonObject.has("details")) {
                JsonArray asJsonArray = asJsonObject.get("details").getAsJsonArray();
                if (Intrinsics.areEqual(asString, "email")) {
                    Iterator it = asJsonArray.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        JsonElement jsonElement = (JsonElement) it.next();
                        List<String> emails = contactInfo.getEmails();
                        String asString2 = jsonElement.getAsJsonObject().get("email").getAsString();
                        Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
                        emails.add(asString2);
                    }
                } else if (Intrinsics.areEqual(asString, "address")) {
                    Object objDeserialize = context.deserialize(asJsonArray, new TypeToken<List<? extends Address>>() { // from class: com.disney.wdpro.friendsservices.model.ContactInfo$ContactInfoDeserializer$deserialize$addressType$1
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(objDeserialize, "deserialize(...)");
                    contactInfo.setAddresses((List) objDeserialize);
                }
            }
            return contactInfo;
        }
    }

    public ContactInfo() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContactInfo copy$default(ContactInfo contactInfo, String str, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = contactInfo.type;
        }
        if ((i & 2) != 0) {
            list = contactInfo.emails;
        }
        if ((i & 4) != 0) {
            list2 = contactInfo.addresses;
        }
        return contactInfo.copy(str, list, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final List<String> component2() {
        return this.emails;
    }

    @NotNull
    public final List<Address> component3() {
        return this.addresses;
    }

    @NotNull
    public final ContactInfo copy(@Nullable String type, @NotNull List<String> emails, @NotNull List<Address> addresses) {
        Intrinsics.checkNotNullParameter(emails, "emails");
        Intrinsics.checkNotNullParameter(addresses, "addresses");
        return new ContactInfo(type, emails, addresses);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactInfo)) {
            return false;
        }
        ContactInfo contactInfo = (ContactInfo) other;
        return Intrinsics.areEqual(this.type, contactInfo.type) && Intrinsics.areEqual(this.emails, contactInfo.emails) && Intrinsics.areEqual(this.addresses, contactInfo.addresses);
    }

    @NotNull
    public final List<Address> getAddresses() {
        return this.addresses;
    }

    @NotNull
    public final List<String> getEmails() {
        return this.emails;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.emails.hashCode()) * 31) + this.addresses.hashCode();
    }

    public final void setAddresses(@NotNull List<Address> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.addresses = list;
    }

    public final void setEmails(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.emails = list;
    }

    public final void setType(@Nullable String str) {
        this.type = str;
    }

    @NotNull
    public String toString() {
        return "ContactInfo(type=" + this.type + ", emails=" + this.emails + ", addresses=" + this.addresses + ")";
    }

    public ContactInfo(@Nullable String str, @NotNull List<String> list, @NotNull List<Address> list2) {
        Intrinsics.checkNotNullParameter(list, "emails");
        Intrinsics.checkNotNullParameter(list2, "addresses");
        this.type = str;
        this.emails = list;
        this.addresses = list2;
    }

    public /* synthetic */ ContactInfo(String str, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? new ArrayList() : list, (i & 4) != 0 ? new ArrayList() : list2);
    }
}
