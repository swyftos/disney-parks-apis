package com.twilio.conversations.content;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: GetContentTemplatesCommand.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 '2\u00020\u0001:\u0002&'B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J#\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\nHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001¢\u0006\u0002\b%R\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0014¨\u0006("}, d2 = {"Lcom/twilio/conversations/content/ContentTemplatesResponse;", "", "templates", "", "Lcom/twilio/conversations/content/ContentTemplate;", "meta", "Lcom/twilio/conversations/content/ContentTemplatesMeta;", "<init>", "(Ljava/util/List;Lcom/twilio/conversations/content/ContentTemplatesMeta;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lcom/twilio/conversations/content/ContentTemplatesMeta;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTemplates$annotations", "()V", "getTemplates", "()Ljava/util/List;", "getMeta$annotations", "getMeta", "()Lcom/twilio/conversations/content/ContentTemplatesMeta;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$convo_android_release", "$serializer", "Companion", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Serializable
public final /* data */ class ContentTemplatesResponse {
    private final ContentTemplatesMeta meta;
    private final List<ContentTemplate> templates;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    private static final KSerializer<Object>[] $childSerializers = {new ArrayListSerializer<>(ContentTemplate$$serializer.INSTANCE), null};

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContentTemplatesResponse copy$default(ContentTemplatesResponse contentTemplatesResponse, List list, ContentTemplatesMeta contentTemplatesMeta, int i, Object obj) {
        if ((i & 1) != 0) {
            list = contentTemplatesResponse.templates;
        }
        if ((i & 2) != 0) {
            contentTemplatesMeta = contentTemplatesResponse.meta;
        }
        return contentTemplatesResponse.copy(list, contentTemplatesMeta);
    }

    @SerialName("meta")
    public static /* synthetic */ void getMeta$annotations() {
    }

    @SerialName("templates")
    public static /* synthetic */ void getTemplates$annotations() {
    }

    public final List<ContentTemplate> component1() {
        return this.templates;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContentTemplatesMeta getMeta() {
        return this.meta;
    }

    public final ContentTemplatesResponse copy(List<ContentTemplate> templates, ContentTemplatesMeta meta) {
        Intrinsics.checkNotNullParameter(templates, "templates");
        Intrinsics.checkNotNullParameter(meta, "meta");
        return new ContentTemplatesResponse(templates, meta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentTemplatesResponse)) {
            return false;
        }
        ContentTemplatesResponse contentTemplatesResponse = (ContentTemplatesResponse) other;
        return Intrinsics.areEqual(this.templates, contentTemplatesResponse.templates) && Intrinsics.areEqual(this.meta, contentTemplatesResponse.meta);
    }

    public int hashCode() {
        return (this.templates.hashCode() * 31) + this.meta.hashCode();
    }

    public String toString() {
        return "ContentTemplatesResponse(templates=" + this.templates + ", meta=" + this.meta + ')';
    }

    /* JADX INFO: compiled from: GetContentTemplatesCommand.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/twilio/conversations/content/ContentTemplatesResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/twilio/conversations/content/ContentTemplatesResponse;", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ContentTemplatesResponse> serializer() {
            return ContentTemplatesResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ContentTemplatesResponse(int i, List list, ContentTemplatesMeta contentTemplatesMeta, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, ContentTemplatesResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.templates = list;
        this.meta = contentTemplatesMeta;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$convo_android_release(ContentTemplatesResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeSerializableElement(serialDesc, 0, $childSerializers[0], self.templates);
        output.encodeSerializableElement(serialDesc, 1, ContentTemplatesMeta$$serializer.INSTANCE, self.meta);
    }

    public ContentTemplatesResponse(List<ContentTemplate> list, ContentTemplatesMeta contentTemplatesMeta) {
        Intrinsics.checkNotNullParameter(list, "templates");
        Intrinsics.checkNotNullParameter(contentTemplatesMeta, "meta");
        this.templates = list;
        this.meta = contentTemplatesMeta;
    }

    public final List<ContentTemplate> getTemplates() {
        return this.templates;
    }

    public final ContentTemplatesMeta getMeta() {
        return this.meta;
    }
}
