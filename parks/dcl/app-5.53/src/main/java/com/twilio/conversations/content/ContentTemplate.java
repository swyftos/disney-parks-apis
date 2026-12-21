package com.twilio.conversations.content;

import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: ContentTemplate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0002:;BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fBi\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000e\u0010\u0014J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u0015\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\fHÆ\u0003JW\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0011HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001J%\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u00002\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0001¢\u0006\u0002\b9R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001c\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001f\u0010\u001dR\"\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\"R(\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u0016\u001a\u0004\b$\u0010%¨\u0006<"}, d2 = {"Lcom/twilio/conversations/content/ContentTemplate;", "", "sid", "", "friendlyName", "dateCreated", "Ljava/util/Date;", "dateUpdated", "variables", "", "Lcom/twilio/conversations/content/ContentTemplateVariable;", "variants", "", "Lcom/twilio/conversations/content/ContentData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/util/List;Ljava/util/Map;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/util/List;Ljava/util/Map;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSid$annotations", "()V", "getSid", "()Ljava/lang/String;", "getFriendlyName$annotations", "getFriendlyName", "getDateCreated$annotations", "getDateCreated", "()Ljava/util/Date;", "getDateUpdated$annotations", "getDateUpdated", "getVariables$annotations", "getVariables", "()Ljava/util/List;", "getVariants$annotations", "getVariants", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$convo_android_release", "$serializer", "Companion", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Serializable
public final /* data */ class ContentTemplate {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Date dateCreated;
    private final Date dateUpdated;
    private final String friendlyName;
    private final String sid;
    private final List<ContentTemplateVariable> variables;
    private final Map<String, ContentData> variants;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContentTemplate copy$default(ContentTemplate contentTemplate, String str, String str2, Date date, Date date2, List list, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = contentTemplate.sid;
        }
        if ((i & 2) != 0) {
            str2 = contentTemplate.friendlyName;
        }
        if ((i & 4) != 0) {
            date = contentTemplate.dateCreated;
        }
        if ((i & 8) != 0) {
            date2 = contentTemplate.dateUpdated;
        }
        if ((i & 16) != 0) {
            list = contentTemplate.variables;
        }
        if ((i & 32) != 0) {
            map = contentTemplate.variants;
        }
        List list2 = list;
        Map map2 = map;
        return contentTemplate.copy(str, str2, date, date2, list2, map2);
    }

    @SerialName("date_created")
    @Serializable(with = DateAsTextSerializer.class)
    public static /* synthetic */ void getDateCreated$annotations() {
    }

    @SerialName("date_updated")
    @Serializable(with = DateAsTextSerializer.class)
    public static /* synthetic */ void getDateUpdated$annotations() {
    }

    @SerialName("friendly_name")
    public static /* synthetic */ void getFriendlyName$annotations() {
    }

    @SerialName("sid")
    public static /* synthetic */ void getSid$annotations() {
    }

    @SerialName("variables")
    @Serializable(with = ContentVariablesListAsTextSerializer.class)
    public static /* synthetic */ void getVariables$annotations() {
    }

    @SerialName("variants")
    @Serializable(with = ContentVariantsSerializer.class)
    public static /* synthetic */ void getVariants$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSid() {
        return this.sid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFriendlyName() {
        return this.friendlyName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Date getDateCreated() {
        return this.dateCreated;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Date getDateUpdated() {
        return this.dateUpdated;
    }

    public final List<ContentTemplateVariable> component5() {
        return this.variables;
    }

    public final Map<String, ContentData> component6() {
        return this.variants;
    }

    public final ContentTemplate copy(String sid, String friendlyName, Date dateCreated, Date dateUpdated, List<ContentTemplateVariable> variables, Map<String, ? extends ContentData> variants) {
        Intrinsics.checkNotNullParameter(sid, "sid");
        Intrinsics.checkNotNullParameter(friendlyName, "friendlyName");
        Intrinsics.checkNotNullParameter(dateCreated, "dateCreated");
        Intrinsics.checkNotNullParameter(dateUpdated, "dateUpdated");
        Intrinsics.checkNotNullParameter(variables, "variables");
        Intrinsics.checkNotNullParameter(variants, "variants");
        return new ContentTemplate(sid, friendlyName, dateCreated, dateUpdated, variables, variants);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentTemplate)) {
            return false;
        }
        ContentTemplate contentTemplate = (ContentTemplate) other;
        return Intrinsics.areEqual(this.sid, contentTemplate.sid) && Intrinsics.areEqual(this.friendlyName, contentTemplate.friendlyName) && Intrinsics.areEqual(this.dateCreated, contentTemplate.dateCreated) && Intrinsics.areEqual(this.dateUpdated, contentTemplate.dateUpdated) && Intrinsics.areEqual(this.variables, contentTemplate.variables) && Intrinsics.areEqual(this.variants, contentTemplate.variants);
    }

    public int hashCode() {
        return (((((((((this.sid.hashCode() * 31) + this.friendlyName.hashCode()) * 31) + this.dateCreated.hashCode()) * 31) + this.dateUpdated.hashCode()) * 31) + this.variables.hashCode()) * 31) + this.variants.hashCode();
    }

    public String toString() {
        return "ContentTemplate(sid=" + this.sid + ", friendlyName=" + this.friendlyName + ", dateCreated=" + this.dateCreated + ", dateUpdated=" + this.dateUpdated + ", variables=" + this.variables + ", variants=" + this.variants + ')';
    }

    /* JADX INFO: compiled from: ContentTemplate.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/twilio/conversations/content/ContentTemplate$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/twilio/conversations/content/ContentTemplate;", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ContentTemplate> serializer() {
            return ContentTemplate$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ContentTemplate(int i, String str, String str2, Date date, Date date2, List list, Map map, SerializationConstructorMarker serializationConstructorMarker) {
        if (63 != (i & 63)) {
            PluginExceptionsKt.throwMissingFieldException(i, 63, ContentTemplate$$serializer.INSTANCE.getDescriptor());
        }
        this.sid = str;
        this.friendlyName = str2;
        this.dateCreated = date;
        this.dateUpdated = date2;
        this.variables = list;
        this.variants = map;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$convo_android_release(ContentTemplate self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.sid);
        output.encodeStringElement(serialDesc, 1, self.friendlyName);
        DateAsTextSerializer dateAsTextSerializer = DateAsTextSerializer.INSTANCE;
        output.encodeSerializableElement(serialDesc, 2, dateAsTextSerializer, self.dateCreated);
        output.encodeSerializableElement(serialDesc, 3, dateAsTextSerializer, self.dateUpdated);
        output.encodeSerializableElement(serialDesc, 4, ContentVariablesListAsTextSerializer.INSTANCE, self.variables);
        output.encodeSerializableElement(serialDesc, 5, ContentVariantsSerializer.INSTANCE, self.variants);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ContentTemplate(String str, String str2, Date date, Date date2, List<ContentTemplateVariable> list, Map<String, ? extends ContentData> map) {
        Intrinsics.checkNotNullParameter(str, "sid");
        Intrinsics.checkNotNullParameter(str2, "friendlyName");
        Intrinsics.checkNotNullParameter(date, "dateCreated");
        Intrinsics.checkNotNullParameter(date2, "dateUpdated");
        Intrinsics.checkNotNullParameter(list, "variables");
        Intrinsics.checkNotNullParameter(map, "variants");
        this.sid = str;
        this.friendlyName = str2;
        this.dateCreated = date;
        this.dateUpdated = date2;
        this.variables = list;
        this.variants = map;
    }

    public final String getSid() {
        return this.sid;
    }

    public final String getFriendlyName() {
        return this.friendlyName;
    }

    public final Date getDateCreated() {
        return this.dateCreated;
    }

    public final Date getDateUpdated() {
        return this.dateUpdated;
    }

    public final List<ContentTemplateVariable> getVariables() {
        return this.variables;
    }

    public final Map<String, ContentData> getVariants() {
        return this.variants;
    }
}
