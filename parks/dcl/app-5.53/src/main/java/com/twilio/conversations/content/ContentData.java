package com.twilio.conversations.content;

import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.twilio.voice.EventKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: ContentTemplate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u000b\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\b\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/twilio/conversations/content/ContentData;", "", "rawData", "", "getRawData", "()Ljava/lang/String;", "Text", "Media", "Location", "QuickReply", "Reply", "CallToAction", "ListPicker", "ListItem", "DataCard", "Action", "ContentDataRaw", "Lcom/twilio/conversations/content/ContentData$CallToAction;", "Lcom/twilio/conversations/content/ContentData$ContentDataRaw;", "Lcom/twilio/conversations/content/ContentData$DataCard;", "Lcom/twilio/conversations/content/ContentData$ListPicker;", "Lcom/twilio/conversations/content/ContentData$Location;", "Lcom/twilio/conversations/content/ContentData$Media;", "Lcom/twilio/conversations/content/ContentData$QuickReply;", "Lcom/twilio/conversations/content/ContentData$Text;", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ContentData {
    String getRawData();

    /* JADX INFO: compiled from: ContentTemplate.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0002 !B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\bHÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J%\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0001¢\u0006\u0002\b\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\""}, d2 = {"Lcom/twilio/conversations/content/ContentData$Text;", "Lcom/twilio/conversations/content/ContentData;", "body", "", "rawData", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getBody", "()Ljava/lang/String;", "getRawData", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$convo_android_release", "$serializer", "Companion", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Serializable
    public static final /* data */ class Text implements ContentData {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String body;
        private final String rawData;

        public static /* synthetic */ Text copy$default(Text text, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = text.body;
            }
            if ((i & 2) != 0) {
                str2 = text.rawData;
            }
            return text.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRawData() {
            return this.rawData;
        }

        public final Text copy(String body, String rawData) {
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(rawData, "rawData");
            return new Text(body, rawData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Text)) {
                return false;
            }
            Text text = (Text) other;
            return Intrinsics.areEqual(this.body, text.body) && Intrinsics.areEqual(this.rawData, text.rawData);
        }

        public int hashCode() {
            return (this.body.hashCode() * 31) + this.rawData.hashCode();
        }

        public String toString() {
            return "Text(body=" + this.body + ", rawData=" + this.rawData + ')';
        }

        /* JADX INFO: compiled from: ContentTemplate.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/twilio/conversations/content/ContentData$Text$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/twilio/conversations/content/ContentData$Text;", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Text> serializer() {
                return ContentData$Text$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Text(int i, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, ContentData$Text$$serializer.INSTANCE.getDescriptor());
            }
            this.body = str;
            if ((i & 2) == 0) {
                this.rawData = "";
            } else {
                this.rawData = str2;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$convo_android_release(Text self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.body);
            if (!output.shouldEncodeElementDefault(serialDesc, 1) && Intrinsics.areEqual(self.getRawData(), "")) {
                return;
            }
            output.encodeStringElement(serialDesc, 1, self.getRawData());
        }

        public Text(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "body");
            Intrinsics.checkNotNullParameter(str2, "rawData");
            this.body = str;
            this.rawData = str2;
        }

        public final String getBody() {
            return this.body;
        }

        public /* synthetic */ Text(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? "" : str2);
        }

        @Override // com.twilio.conversations.content.ContentData
        public String getRawData() {
            return this.rawData;
        }
    }

    /* JADX INFO: compiled from: ContentTemplate.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002%&B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bB?\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J/\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\nHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006'"}, d2 = {"Lcom/twilio/conversations/content/ContentData$Media;", "Lcom/twilio/conversations/content/ContentData;", "body", "", "media", "", "rawData", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getBody", "()Ljava/lang/String;", "getMedia", "()Ljava/util/List;", "getRawData", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$convo_android_release", "$serializer", "Companion", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Serializable
    public static final /* data */ class Media implements ContentData {
        private final String body;
        private final List<String> media;
        private final String rawData;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        private static final KSerializer<Object>[] $childSerializers = {null, new ArrayListSerializer<>(StringSerializer.INSTANCE), null};

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Media copy$default(Media media, String str, List list, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = media.body;
            }
            if ((i & 2) != 0) {
                list = media.media;
            }
            if ((i & 4) != 0) {
                str2 = media.rawData;
            }
            return media.copy(str, list, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        public final List<String> component2() {
            return this.media;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getRawData() {
            return this.rawData;
        }

        public final Media copy(String body, List<String> media, String rawData) {
            Intrinsics.checkNotNullParameter(media, "media");
            Intrinsics.checkNotNullParameter(rawData, "rawData");
            return new Media(body, media, rawData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Media)) {
                return false;
            }
            Media media = (Media) other;
            return Intrinsics.areEqual(this.body, media.body) && Intrinsics.areEqual(this.media, media.media) && Intrinsics.areEqual(this.rawData, media.rawData);
        }

        public int hashCode() {
            String str = this.body;
            return ((((str == null ? 0 : str.hashCode()) * 31) + this.media.hashCode()) * 31) + this.rawData.hashCode();
        }

        public String toString() {
            return "Media(body=" + this.body + ", media=" + this.media + ", rawData=" + this.rawData + ')';
        }

        /* JADX INFO: compiled from: ContentTemplate.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/twilio/conversations/content/ContentData$Media$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/twilio/conversations/content/ContentData$Media;", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Media> serializer() {
                return ContentData$Media$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Media(int i, String str, List list, String str2, SerializationConstructorMarker serializationConstructorMarker) {
            if (2 != (i & 2)) {
                PluginExceptionsKt.throwMissingFieldException(i, 2, ContentData$Media$$serializer.INSTANCE.getDescriptor());
            }
            this.body = (i & 1) == 0 ? null : str;
            this.media = list;
            if ((i & 4) == 0) {
                this.rawData = "";
            } else {
                this.rawData = str2;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$convo_android_release(Media self, CompositeEncoder output, SerialDescriptor serialDesc) {
            SerializationStrategy[] serializationStrategyArr = $childSerializers;
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.body != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.body);
            }
            output.encodeSerializableElement(serialDesc, 1, serializationStrategyArr[1], self.media);
            if (!output.shouldEncodeElementDefault(serialDesc, 2) && Intrinsics.areEqual(self.getRawData(), "")) {
                return;
            }
            output.encodeStringElement(serialDesc, 2, self.getRawData());
        }

        public Media(String str, List<String> list, String str2) {
            Intrinsics.checkNotNullParameter(list, "media");
            Intrinsics.checkNotNullParameter(str2, "rawData");
            this.body = str;
            this.media = list;
            this.rawData = str2;
        }

        public final String getBody() {
            return this.body;
        }

        public final List<String> getMedia() {
            return this.media;
        }

        public /* synthetic */ Media(String str, List list, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, list, (i & 4) != 0 ? "" : str2);
        }

        @Override // com.twilio.conversations.content.ContentData
        public String getRawData() {
            return this.rawData;
        }
    }

    /* JADX INFO: compiled from: ContentTemplate.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB?\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J3\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013¨\u0006*"}, d2 = {"Lcom/twilio/conversations/content/ContentData$Location;", "Lcom/twilio/conversations/content/ContentData;", "longitude", "", "latitude", "label", "", "rawData", "<init>", "(DDLjava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IDDLjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getLongitude", "()D", "getLatitude", "getLabel", "()Ljava/lang/String;", "getRawData", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$convo_android_release", "$serializer", "Companion", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Serializable
    public static final /* data */ class Location implements ContentData {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String label;
        private final double latitude;
        private final double longitude;
        private final String rawData;

        public static /* synthetic */ Location copy$default(Location location, double d, double d2, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                d = location.longitude;
            }
            double d3 = d;
            if ((i & 2) != 0) {
                d2 = location.latitude;
            }
            double d4 = d2;
            if ((i & 4) != 0) {
                str = location.label;
            }
            String str3 = str;
            if ((i & 8) != 0) {
                str2 = location.rawData;
            }
            return location.copy(d3, d4, str3, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getLongitude() {
            return this.longitude;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getLatitude() {
            return this.latitude;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getRawData() {
            return this.rawData;
        }

        public final Location copy(double longitude, double latitude, String label, String rawData) {
            Intrinsics.checkNotNullParameter(rawData, "rawData");
            return new Location(longitude, latitude, label, rawData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Location)) {
                return false;
            }
            Location location = (Location) other;
            return Double.compare(this.longitude, location.longitude) == 0 && Double.compare(this.latitude, location.latitude) == 0 && Intrinsics.areEqual(this.label, location.label) && Intrinsics.areEqual(this.rawData, location.rawData);
        }

        public int hashCode() {
            int iHashCode = ((Double.hashCode(this.longitude) * 31) + Double.hashCode(this.latitude)) * 31;
            String str = this.label;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.rawData.hashCode();
        }

        public String toString() {
            return "Location(longitude=" + this.longitude + ", latitude=" + this.latitude + ", label=" + this.label + ", rawData=" + this.rawData + ')';
        }

        /* JADX INFO: compiled from: ContentTemplate.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/twilio/conversations/content/ContentData$Location$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/twilio/conversations/content/ContentData$Location;", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Location> serializer() {
                return ContentData$Location$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Location(int i, double d, double d2, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, ContentData$Location$$serializer.INSTANCE.getDescriptor());
            }
            this.longitude = d;
            this.latitude = d2;
            if ((i & 4) == 0) {
                this.label = null;
            } else {
                this.label = str;
            }
            if ((i & 8) == 0) {
                this.rawData = "";
            } else {
                this.rawData = str2;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$convo_android_release(Location self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeDoubleElement(serialDesc, 0, self.longitude);
            output.encodeDoubleElement(serialDesc, 1, self.latitude);
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.label != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.label);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 3) && Intrinsics.areEqual(self.getRawData(), "")) {
                return;
            }
            output.encodeStringElement(serialDesc, 3, self.getRawData());
        }

        public Location(double d, double d2, String str, String str2) {
            Intrinsics.checkNotNullParameter(str2, "rawData");
            this.longitude = d;
            this.latitude = d2;
            this.label = str;
            this.rawData = str2;
        }

        public final double getLongitude() {
            return this.longitude;
        }

        public final double getLatitude() {
            return this.latitude;
        }

        public final String getLabel() {
            return this.label;
        }

        public /* synthetic */ Location(double d, double d2, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(d, d2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? "" : str2);
        }

        @Override // com.twilio.conversations.content.ContentData
        public String getRawData() {
            return this.rawData;
        }
    }

    /* JADX INFO: compiled from: ContentTemplate.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tB?\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J-\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006*"}, d2 = {"Lcom/twilio/conversations/content/ContentData$QuickReply;", "Lcom/twilio/conversations/content/ContentData;", "body", "", "replies", "", "Lcom/twilio/conversations/content/ContentData$Reply;", "rawData", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getBody", "()Ljava/lang/String;", "getReplies$annotations", "()V", "getReplies", "()Ljava/util/List;", "getRawData", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$convo_android_release", "$serializer", "Companion", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Serializable
    public static final /* data */ class QuickReply implements ContentData {
        private final String body;
        private final String rawData;
        private final List<Reply> replies;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        private static final KSerializer<Object>[] $childSerializers = {null, new ArrayListSerializer<>(ContentData$Reply$$serializer.INSTANCE), null};

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ QuickReply copy$default(QuickReply quickReply, String str, List list, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = quickReply.body;
            }
            if ((i & 2) != 0) {
                list = quickReply.replies;
            }
            if ((i & 4) != 0) {
                str2 = quickReply.rawData;
            }
            return quickReply.copy(str, list, str2);
        }

        @SerialName("actions")
        public static /* synthetic */ void getReplies$annotations() {
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        public final List<Reply> component2() {
            return this.replies;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getRawData() {
            return this.rawData;
        }

        public final QuickReply copy(String body, List<Reply> replies, String rawData) {
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(replies, "replies");
            Intrinsics.checkNotNullParameter(rawData, "rawData");
            return new QuickReply(body, replies, rawData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QuickReply)) {
                return false;
            }
            QuickReply quickReply = (QuickReply) other;
            return Intrinsics.areEqual(this.body, quickReply.body) && Intrinsics.areEqual(this.replies, quickReply.replies) && Intrinsics.areEqual(this.rawData, quickReply.rawData);
        }

        public int hashCode() {
            return (((this.body.hashCode() * 31) + this.replies.hashCode()) * 31) + this.rawData.hashCode();
        }

        public String toString() {
            return "QuickReply(body=" + this.body + ", replies=" + this.replies + ", rawData=" + this.rawData + ')';
        }

        /* JADX INFO: compiled from: ContentTemplate.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/twilio/conversations/content/ContentData$QuickReply$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/twilio/conversations/content/ContentData$QuickReply;", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<QuickReply> serializer() {
                return ContentData$QuickReply$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ QuickReply(int i, String str, List list, String str2, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, ContentData$QuickReply$$serializer.INSTANCE.getDescriptor());
            }
            this.body = str;
            this.replies = list;
            if ((i & 4) == 0) {
                this.rawData = "";
            } else {
                this.rawData = str2;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$convo_android_release(QuickReply self, CompositeEncoder output, SerialDescriptor serialDesc) {
            SerializationStrategy[] serializationStrategyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.body);
            output.encodeSerializableElement(serialDesc, 1, serializationStrategyArr[1], self.replies);
            if (!output.shouldEncodeElementDefault(serialDesc, 2) && Intrinsics.areEqual(self.getRawData(), "")) {
                return;
            }
            output.encodeStringElement(serialDesc, 2, self.getRawData());
        }

        public QuickReply(String str, List<Reply> list, String str2) {
            Intrinsics.checkNotNullParameter(str, "body");
            Intrinsics.checkNotNullParameter(list, "replies");
            Intrinsics.checkNotNullParameter(str2, "rawData");
            this.body = str;
            this.replies = list;
            this.rawData = str2;
        }

        public final String getBody() {
            return this.body;
        }

        public final List<Reply> getReplies() {
            return this.replies;
        }

        public /* synthetic */ QuickReply(String str, List list, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, list, (i & 4) != 0 ? "" : str2);
        }

        @Override // com.twilio.conversations.content.ContentData
        public String getRawData() {
            return this.rawData;
        }
    }

    /* JADX INFO: compiled from: ContentTemplate.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0002\u001f B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\bHÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J%\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0001¢\u0006\u0002\b\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006!"}, d2 = {"Lcom/twilio/conversations/content/ContentData$Reply;", "", OTUXParamsKeys.OT_UX_TITLE, "", DistributedTracing.NR_ID_ATTRIBUTE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTitle", "()Ljava/lang/String;", "getId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$convo_android_release", "$serializer", "Companion", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Serializable
    public static final /* data */ class Reply {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String id;
        private final String title;

        public static /* synthetic */ Reply copy$default(Reply reply, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = reply.title;
            }
            if ((i & 2) != 0) {
                str2 = reply.id;
            }
            return reply.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final Reply copy(String title, String id) {
            Intrinsics.checkNotNullParameter(title, OTUXParamsKeys.OT_UX_TITLE);
            return new Reply(title, id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Reply)) {
                return false;
            }
            Reply reply = (Reply) other;
            return Intrinsics.areEqual(this.title, reply.title) && Intrinsics.areEqual(this.id, reply.id);
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            String str = this.id;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Reply(title=" + this.title + ", id=" + this.id + ')';
        }

        /* JADX INFO: compiled from: ContentTemplate.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/twilio/conversations/content/ContentData$Reply$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/twilio/conversations/content/ContentData$Reply;", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Reply> serializer() {
                return ContentData$Reply$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Reply(int i, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, ContentData$Reply$$serializer.INSTANCE.getDescriptor());
            }
            this.title = str;
            if ((i & 2) == 0) {
                this.id = null;
            } else {
                this.id = str2;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$convo_android_release(Reply self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.title);
            if (!output.shouldEncodeElementDefault(serialDesc, 1) && self.id == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.id);
        }

        public Reply(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, OTUXParamsKeys.OT_UX_TITLE);
            this.title = str;
            this.id = str2;
        }

        public /* synthetic */ Reply(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2);
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getId() {
            return this.id;
        }
    }

    /* JADX INFO: compiled from: ContentTemplate.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002&'B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tB?\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J-\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001¢\u0006\u0002\b%R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010¨\u0006("}, d2 = {"Lcom/twilio/conversations/content/ContentData$CallToAction;", "Lcom/twilio/conversations/content/ContentData;", "body", "", "actions", "", "Lcom/twilio/conversations/content/ContentData$Action;", "rawData", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getBody", "()Ljava/lang/String;", "getActions", "()Ljava/util/List;", "getRawData", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$convo_android_release", "$serializer", "Companion", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Serializable
    public static final /* data */ class CallToAction implements ContentData {
        private final List<Action> actions;
        private final String body;
        private final String rawData;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        private static final KSerializer<Object>[] $childSerializers = {null, new ArrayListSerializer<>(ContentActionSerializer.INSTANCE), null};

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CallToAction copy$default(CallToAction callToAction, String str, List list, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = callToAction.body;
            }
            if ((i & 2) != 0) {
                list = callToAction.actions;
            }
            if ((i & 4) != 0) {
                str2 = callToAction.rawData;
            }
            return callToAction.copy(str, list, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        public final List<Action> component2() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getRawData() {
            return this.rawData;
        }

        public final CallToAction copy(String body, List<? extends Action> actions, String rawData) {
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(actions, "actions");
            Intrinsics.checkNotNullParameter(rawData, "rawData");
            return new CallToAction(body, actions, rawData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CallToAction)) {
                return false;
            }
            CallToAction callToAction = (CallToAction) other;
            return Intrinsics.areEqual(this.body, callToAction.body) && Intrinsics.areEqual(this.actions, callToAction.actions) && Intrinsics.areEqual(this.rawData, callToAction.rawData);
        }

        public int hashCode() {
            return (((this.body.hashCode() * 31) + this.actions.hashCode()) * 31) + this.rawData.hashCode();
        }

        public String toString() {
            return "CallToAction(body=" + this.body + ", actions=" + this.actions + ", rawData=" + this.rawData + ')';
        }

        /* JADX INFO: compiled from: ContentTemplate.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/twilio/conversations/content/ContentData$CallToAction$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/twilio/conversations/content/ContentData$CallToAction;", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<CallToAction> serializer() {
                return ContentData$CallToAction$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ CallToAction(int i, String str, List list, String str2, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, ContentData$CallToAction$$serializer.INSTANCE.getDescriptor());
            }
            this.body = str;
            this.actions = list;
            if ((i & 4) == 0) {
                this.rawData = "";
            } else {
                this.rawData = str2;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$convo_android_release(CallToAction self, CompositeEncoder output, SerialDescriptor serialDesc) {
            SerializationStrategy[] serializationStrategyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.body);
            output.encodeSerializableElement(serialDesc, 1, serializationStrategyArr[1], self.actions);
            if (!output.shouldEncodeElementDefault(serialDesc, 2) && Intrinsics.areEqual(self.getRawData(), "")) {
                return;
            }
            output.encodeStringElement(serialDesc, 2, self.getRawData());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public CallToAction(String str, List<? extends Action> list, String str2) {
            Intrinsics.checkNotNullParameter(str, "body");
            Intrinsics.checkNotNullParameter(list, "actions");
            Intrinsics.checkNotNullParameter(str2, "rawData");
            this.body = str;
            this.actions = list;
            this.rawData = str2;
        }

        public final String getBody() {
            return this.body;
        }

        public final List<Action> getActions() {
            return this.actions;
        }

        public /* synthetic */ CallToAction(String str, List list, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, list, (i & 4) != 0 ? "" : str2);
        }

        @Override // com.twilio.conversations.content.ContentData
        public String getRawData() {
            return this.rawData;
        }
    }

    /* JADX INFO: compiled from: ContentTemplate.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002)*B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nBI\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J7\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001J%\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\b(R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011¨\u0006+"}, d2 = {"Lcom/twilio/conversations/content/ContentData$ListPicker;", "Lcom/twilio/conversations/content/ContentData;", "body", "", "button", "items", "", "Lcom/twilio/conversations/content/ContentData$ListItem;", "rawData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getBody", "()Ljava/lang/String;", "getButton", "getItems", "()Ljava/util/List;", "getRawData", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$convo_android_release", "$serializer", "Companion", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Serializable
    public static final /* data */ class ListPicker implements ContentData {
        private final String body;
        private final String button;
        private final List<ListItem> items;
        private final String rawData;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        private static final KSerializer<Object>[] $childSerializers = {null, null, new ArrayListSerializer<>(ContentData$ListItem$$serializer.INSTANCE), null};

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ListPicker copy$default(ListPicker listPicker, String str, String str2, List list, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = listPicker.body;
            }
            if ((i & 2) != 0) {
                str2 = listPicker.button;
            }
            if ((i & 4) != 0) {
                list = listPicker.items;
            }
            if ((i & 8) != 0) {
                str3 = listPicker.rawData;
            }
            return listPicker.copy(str, str2, list, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getButton() {
            return this.button;
        }

        public final List<ListItem> component3() {
            return this.items;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getRawData() {
            return this.rawData;
        }

        public final ListPicker copy(String body, String button, List<ListItem> items, String rawData) {
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(button, "button");
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(rawData, "rawData");
            return new ListPicker(body, button, items, rawData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ListPicker)) {
                return false;
            }
            ListPicker listPicker = (ListPicker) other;
            return Intrinsics.areEqual(this.body, listPicker.body) && Intrinsics.areEqual(this.button, listPicker.button) && Intrinsics.areEqual(this.items, listPicker.items) && Intrinsics.areEqual(this.rawData, listPicker.rawData);
        }

        public int hashCode() {
            return (((((this.body.hashCode() * 31) + this.button.hashCode()) * 31) + this.items.hashCode()) * 31) + this.rawData.hashCode();
        }

        public String toString() {
            return "ListPicker(body=" + this.body + ", button=" + this.button + ", items=" + this.items + ", rawData=" + this.rawData + ')';
        }

        /* JADX INFO: compiled from: ContentTemplate.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/twilio/conversations/content/ContentData$ListPicker$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/twilio/conversations/content/ContentData$ListPicker;", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<ListPicker> serializer() {
                return ContentData$ListPicker$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ ListPicker(int i, String str, String str2, List list, String str3, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (i & 7)) {
                PluginExceptionsKt.throwMissingFieldException(i, 7, ContentData$ListPicker$$serializer.INSTANCE.getDescriptor());
            }
            this.body = str;
            this.button = str2;
            this.items = list;
            if ((i & 8) == 0) {
                this.rawData = "";
            } else {
                this.rawData = str3;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$convo_android_release(ListPicker self, CompositeEncoder output, SerialDescriptor serialDesc) {
            SerializationStrategy[] serializationStrategyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.body);
            output.encodeStringElement(serialDesc, 1, self.button);
            output.encodeSerializableElement(serialDesc, 2, serializationStrategyArr[2], self.items);
            if (!output.shouldEncodeElementDefault(serialDesc, 3) && Intrinsics.areEqual(self.getRawData(), "")) {
                return;
            }
            output.encodeStringElement(serialDesc, 3, self.getRawData());
        }

        public ListPicker(String str, String str2, List<ListItem> list, String str3) {
            Intrinsics.checkNotNullParameter(str, "body");
            Intrinsics.checkNotNullParameter(str2, "button");
            Intrinsics.checkNotNullParameter(list, "items");
            Intrinsics.checkNotNullParameter(str3, "rawData");
            this.body = str;
            this.button = str2;
            this.items = list;
            this.rawData = str3;
        }

        public final String getBody() {
            return this.body;
        }

        public final String getButton() {
            return this.button;
        }

        public final List<ListItem> getItems() {
            return this.items;
        }

        public /* synthetic */ ListPicker(String str, String str2, List list, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, list, (i & 8) != 0 ? "" : str3);
        }

        @Override // com.twilio.conversations.content.ContentData
        public String getRawData() {
            return this.rawData;
        }
    }

    /* JADX INFO: compiled from: ContentTemplate.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\tHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006$"}, d2 = {"Lcom/twilio/conversations/content/ContentData$ListItem;", "", DistributedTracing.NR_ID_ATTRIBUTE, "", "item", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getItem", "getDescription", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$convo_android_release", "$serializer", "Companion", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Serializable
    public static final /* data */ class ListItem {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String description;
        private final String id;
        private final String item;

        public static /* synthetic */ ListItem copy$default(ListItem listItem, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = listItem.id;
            }
            if ((i & 2) != 0) {
                str2 = listItem.item;
            }
            if ((i & 4) != 0) {
                str3 = listItem.description;
            }
            return listItem.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getItem() {
            return this.item;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        public final ListItem copy(String id, String item, String description) {
            Intrinsics.checkNotNullParameter(id, DistributedTracing.NR_ID_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(item, "item");
            return new ListItem(id, item, description);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ListItem)) {
                return false;
            }
            ListItem listItem = (ListItem) other;
            return Intrinsics.areEqual(this.id, listItem.id) && Intrinsics.areEqual(this.item, listItem.item) && Intrinsics.areEqual(this.description, listItem.description);
        }

        public int hashCode() {
            int iHashCode = ((this.id.hashCode() * 31) + this.item.hashCode()) * 31;
            String str = this.description;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "ListItem(id=" + this.id + ", item=" + this.item + ", description=" + this.description + ')';
        }

        /* JADX INFO: compiled from: ContentTemplate.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/twilio/conversations/content/ContentData$ListItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/twilio/conversations/content/ContentData$ListItem;", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<ListItem> serializer() {
                return ContentData$ListItem$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ ListItem(int i, String str, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, ContentData$ListItem$$serializer.INSTANCE.getDescriptor());
            }
            this.id = str;
            this.item = str2;
            if ((i & 4) == 0) {
                this.description = null;
            } else {
                this.description = str3;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$convo_android_release(ListItem self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.id);
            output.encodeStringElement(serialDesc, 1, self.item);
            if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.description == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.description);
        }

        public ListItem(String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str, DistributedTracing.NR_ID_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(str2, "item");
            this.id = str;
            this.item = str2;
            this.description = str3;
        }

        public /* synthetic */ ListItem(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : str3);
        }

        public final String getId() {
            return this.id;
        }

        public final String getItem() {
            return this.item;
        }

        public final String getDescription() {
            return this.description;
        }
    }

    /* JADX INFO: compiled from: ContentTemplate.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002,-BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bBY\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JI\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00062\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\rHÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0014\u0010\t\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012¨\u0006."}, d2 = {"Lcom/twilio/conversations/content/ContentData$DataCard;", "Lcom/twilio/conversations/content/ContentData;", OTUXParamsKeys.OT_UX_TITLE, "", "subtitle", "media", "", "actions", "Lcom/twilio/conversations/content/ContentData$Action;", "rawData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getMedia", "()Ljava/util/List;", "getActions", "getRawData", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$convo_android_release", "$serializer", "Companion", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Serializable
    public static final /* data */ class DataCard implements ContentData {
        private final List<Action> actions;
        private final List<String> media;
        private final String rawData;
        private final String subtitle;
        private final String title;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        private static final KSerializer<Object>[] $childSerializers = {null, null, new ArrayListSerializer<>(StringSerializer.INSTANCE), new ArrayListSerializer<>(ContentActionSerializer.INSTANCE), null};

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DataCard copy$default(DataCard dataCard, String str, String str2, List list, List list2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dataCard.title;
            }
            if ((i & 2) != 0) {
                str2 = dataCard.subtitle;
            }
            if ((i & 4) != 0) {
                list = dataCard.media;
            }
            if ((i & 8) != 0) {
                list2 = dataCard.actions;
            }
            if ((i & 16) != 0) {
                str3 = dataCard.rawData;
            }
            String str4 = str3;
            List list3 = list;
            return dataCard.copy(str, str2, list3, list2, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        public final List<String> component3() {
            return this.media;
        }

        public final List<Action> component4() {
            return this.actions;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getRawData() {
            return this.rawData;
        }

        public final DataCard copy(String title, String subtitle, List<String> media, List<? extends Action> actions, String rawData) {
            Intrinsics.checkNotNullParameter(title, OTUXParamsKeys.OT_UX_TITLE);
            Intrinsics.checkNotNullParameter(media, "media");
            Intrinsics.checkNotNullParameter(actions, "actions");
            Intrinsics.checkNotNullParameter(rawData, "rawData");
            return new DataCard(title, subtitle, media, actions, rawData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DataCard)) {
                return false;
            }
            DataCard dataCard = (DataCard) other;
            return Intrinsics.areEqual(this.title, dataCard.title) && Intrinsics.areEqual(this.subtitle, dataCard.subtitle) && Intrinsics.areEqual(this.media, dataCard.media) && Intrinsics.areEqual(this.actions, dataCard.actions) && Intrinsics.areEqual(this.rawData, dataCard.rawData);
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            String str = this.subtitle;
            return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.media.hashCode()) * 31) + this.actions.hashCode()) * 31) + this.rawData.hashCode();
        }

        public String toString() {
            return "DataCard(title=" + this.title + ", subtitle=" + this.subtitle + ", media=" + this.media + ", actions=" + this.actions + ", rawData=" + this.rawData + ')';
        }

        /* JADX INFO: compiled from: ContentTemplate.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/twilio/conversations/content/ContentData$DataCard$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/twilio/conversations/content/ContentData$DataCard;", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<DataCard> serializer() {
                return ContentData$DataCard$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ DataCard(int i, String str, String str2, List list, List list2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, ContentData$DataCard$$serializer.INSTANCE.getDescriptor());
            }
            this.title = str;
            if ((i & 2) == 0) {
                this.subtitle = null;
            } else {
                this.subtitle = str2;
            }
            if ((i & 4) == 0) {
                this.media = CollectionsKt.emptyList();
            } else {
                this.media = list;
            }
            if ((i & 8) == 0) {
                this.actions = CollectionsKt.emptyList();
            } else {
                this.actions = list2;
            }
            if ((i & 16) == 0) {
                this.rawData = "";
            } else {
                this.rawData = str3;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$convo_android_release(DataCard self, CompositeEncoder output, SerialDescriptor serialDesc) {
            SerializationStrategy[] serializationStrategyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.title);
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.subtitle != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.subtitle);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.media, CollectionsKt.emptyList())) {
                output.encodeSerializableElement(serialDesc, 2, serializationStrategyArr[2], self.media);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.actions, CollectionsKt.emptyList())) {
                output.encodeSerializableElement(serialDesc, 3, serializationStrategyArr[3], self.actions);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 4) && Intrinsics.areEqual(self.getRawData(), "")) {
                return;
            }
            output.encodeStringElement(serialDesc, 4, self.getRawData());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public DataCard(String str, String str2, List<String> list, List<? extends Action> list2, String str3) {
            Intrinsics.checkNotNullParameter(str, OTUXParamsKeys.OT_UX_TITLE);
            Intrinsics.checkNotNullParameter(list, "media");
            Intrinsics.checkNotNullParameter(list2, "actions");
            Intrinsics.checkNotNullParameter(str3, "rawData");
            this.title = str;
            this.subtitle = str2;
            this.media = list;
            this.actions = list2;
            this.rawData = str3;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public /* synthetic */ DataCard(String str, String str2, List list, List list2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? CollectionsKt.emptyList() : list2, (i & 16) != 0 ? "" : str3);
        }

        public final List<String> getMedia() {
            return this.media;
        }

        public final List<Action> getActions() {
            return this.actions;
        }

        @Override // com.twilio.conversations.content.ContentData
        public String getRawData() {
            return this.rawData;
        }
    }

    /* JADX INFO: compiled from: ContentTemplate.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \n2\u00020\u0001:\u0005\u0006\u0007\b\t\nR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/twilio/conversations/content/ContentData$Action;", "", "rawData", "", "getRawData", "()Ljava/lang/String;", "Url", "Phone", "Reply", "Other", "Companion", "Lcom/twilio/conversations/content/ContentData$Action$Other;", "Lcom/twilio/conversations/content/ContentData$Action$Phone;", "Lcom/twilio/conversations/content/ContentData$Action$Reply;", "Lcom/twilio/conversations/content/ContentData$Action$Url;", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Serializable(with = ContentActionSerializer.class)
    public interface Action {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;

        String getRawData();

        /* JADX INFO: compiled from: ContentTemplate.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/twilio/conversations/content/ContentData$Action$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/twilio/conversations/content/ContentData$Action;", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final KSerializer<Action> serializer() {
                return ContentActionSerializer.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: ContentTemplate.kt */
        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002#$B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\tHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J%\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\b\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006%"}, d2 = {"Lcom/twilio/conversations/content/ContentData$Action$Url;", "Lcom/twilio/conversations/content/ContentData$Action;", OTUXParamsKeys.OT_UX_TITLE, "", EventKeys.URL, "rawData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTitle", "()Ljava/lang/String;", "getUrl", "getRawData", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$convo_android_release", "$serializer", "Companion", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @Serializable
        public static final /* data */ class Url implements Action {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String rawData;
            private final String title;
            private final String url;

            public static /* synthetic */ Url copy$default(Url url, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = url.title;
                }
                if ((i & 2) != 0) {
                    str2 = url.url;
                }
                if ((i & 4) != 0) {
                    str3 = url.rawData;
                }
                return url.copy(str, str2, str3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getRawData() {
                return this.rawData;
            }

            public final Url copy(String title, String url, String rawData) {
                Intrinsics.checkNotNullParameter(title, OTUXParamsKeys.OT_UX_TITLE);
                Intrinsics.checkNotNullParameter(url, EventKeys.URL);
                Intrinsics.checkNotNullParameter(rawData, "rawData");
                return new Url(title, url, rawData);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Url)) {
                    return false;
                }
                Url url = (Url) other;
                return Intrinsics.areEqual(this.title, url.title) && Intrinsics.areEqual(this.url, url.url) && Intrinsics.areEqual(this.rawData, url.rawData);
            }

            public int hashCode() {
                return (((this.title.hashCode() * 31) + this.url.hashCode()) * 31) + this.rawData.hashCode();
            }

            public String toString() {
                return "Url(title=" + this.title + ", url=" + this.url + ", rawData=" + this.rawData + ')';
            }

            /* JADX INFO: compiled from: ContentTemplate.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/twilio/conversations/content/ContentData$Action$Url$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/twilio/conversations/content/ContentData$Action$Url;", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<Url> serializer() {
                    return ContentData$Action$Url$$serializer.INSTANCE;
                }
            }

            public /* synthetic */ Url(int i, String str, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
                if (3 != (i & 3)) {
                    PluginExceptionsKt.throwMissingFieldException(i, 3, ContentData$Action$Url$$serializer.INSTANCE.getDescriptor());
                }
                this.title = str;
                this.url = str2;
                if ((i & 4) == 0) {
                    this.rawData = "";
                } else {
                    this.rawData = str3;
                }
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$convo_android_release(Url self, CompositeEncoder output, SerialDescriptor serialDesc) {
                output.encodeStringElement(serialDesc, 0, self.title);
                output.encodeStringElement(serialDesc, 1, self.url);
                if (!output.shouldEncodeElementDefault(serialDesc, 2) && Intrinsics.areEqual(self.getRawData(), "")) {
                    return;
                }
                output.encodeStringElement(serialDesc, 2, self.getRawData());
            }

            public Url(String str, String str2, String str3) {
                Intrinsics.checkNotNullParameter(str, OTUXParamsKeys.OT_UX_TITLE);
                Intrinsics.checkNotNullParameter(str2, EventKeys.URL);
                Intrinsics.checkNotNullParameter(str3, "rawData");
                this.title = str;
                this.url = str2;
                this.rawData = str3;
            }

            public final String getTitle() {
                return this.title;
            }

            public final String getUrl() {
                return this.url;
            }

            public /* synthetic */ Url(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i & 4) != 0 ? "" : str3);
            }

            @Override // com.twilio.conversations.content.ContentData.Action
            public String getRawData() {
                return this.rawData;
            }
        }

        /* JADX INFO: compiled from: ContentTemplate.kt */
        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002#$B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\tHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J%\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\b\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006%"}, d2 = {"Lcom/twilio/conversations/content/ContentData$Action$Phone;", "Lcom/twilio/conversations/content/ContentData$Action;", OTUXParamsKeys.OT_UX_TITLE, "", "phone", "rawData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTitle", "()Ljava/lang/String;", "getPhone", "getRawData", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$convo_android_release", "$serializer", "Companion", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @Serializable
        public static final /* data */ class Phone implements Action {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String phone;
            private final String rawData;
            private final String title;

            public static /* synthetic */ Phone copy$default(Phone phone, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = phone.title;
                }
                if ((i & 2) != 0) {
                    str2 = phone.phone;
                }
                if ((i & 4) != 0) {
                    str3 = phone.rawData;
                }
                return phone.copy(str, str2, str3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getPhone() {
                return this.phone;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getRawData() {
                return this.rawData;
            }

            public final Phone copy(String title, String phone, String rawData) {
                Intrinsics.checkNotNullParameter(title, OTUXParamsKeys.OT_UX_TITLE);
                Intrinsics.checkNotNullParameter(phone, "phone");
                Intrinsics.checkNotNullParameter(rawData, "rawData");
                return new Phone(title, phone, rawData);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Phone)) {
                    return false;
                }
                Phone phone = (Phone) other;
                return Intrinsics.areEqual(this.title, phone.title) && Intrinsics.areEqual(this.phone, phone.phone) && Intrinsics.areEqual(this.rawData, phone.rawData);
            }

            public int hashCode() {
                return (((this.title.hashCode() * 31) + this.phone.hashCode()) * 31) + this.rawData.hashCode();
            }

            public String toString() {
                return "Phone(title=" + this.title + ", phone=" + this.phone + ", rawData=" + this.rawData + ')';
            }

            /* JADX INFO: compiled from: ContentTemplate.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/twilio/conversations/content/ContentData$Action$Phone$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/twilio/conversations/content/ContentData$Action$Phone;", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<Phone> serializer() {
                    return ContentData$Action$Phone$$serializer.INSTANCE;
                }
            }

            public /* synthetic */ Phone(int i, String str, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
                if (3 != (i & 3)) {
                    PluginExceptionsKt.throwMissingFieldException(i, 3, ContentData$Action$Phone$$serializer.INSTANCE.getDescriptor());
                }
                this.title = str;
                this.phone = str2;
                if ((i & 4) == 0) {
                    this.rawData = "";
                } else {
                    this.rawData = str3;
                }
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$convo_android_release(Phone self, CompositeEncoder output, SerialDescriptor serialDesc) {
                output.encodeStringElement(serialDesc, 0, self.title);
                output.encodeStringElement(serialDesc, 1, self.phone);
                if (!output.shouldEncodeElementDefault(serialDesc, 2) && Intrinsics.areEqual(self.getRawData(), "")) {
                    return;
                }
                output.encodeStringElement(serialDesc, 2, self.getRawData());
            }

            public Phone(String str, String str2, String str3) {
                Intrinsics.checkNotNullParameter(str, OTUXParamsKeys.OT_UX_TITLE);
                Intrinsics.checkNotNullParameter(str2, "phone");
                Intrinsics.checkNotNullParameter(str3, "rawData");
                this.title = str;
                this.phone = str2;
                this.rawData = str3;
            }

            public final String getTitle() {
                return this.title;
            }

            public final String getPhone() {
                return this.phone;
            }

            public /* synthetic */ Phone(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i & 4) != 0 ? "" : str3);
            }

            @Override // com.twilio.conversations.content.ContentData.Action
            public String getRawData() {
                return this.rawData;
            }
        }

        /* JADX INFO: compiled from: ContentTemplate.kt */
        @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tBA\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J3\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006*"}, d2 = {"Lcom/twilio/conversations/content/ContentData$Action$Reply;", "Lcom/twilio/conversations/content/ContentData$Action;", OTUXParamsKeys.OT_UX_TITLE, "", DistributedTracing.NR_ID_ATTRIBUTE, "index", "", "rawData", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTitle", "()Ljava/lang/String;", "getId", "getIndex", "()J", "getRawData", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$convo_android_release", "$serializer", "Companion", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @Serializable
        public static final /* data */ class Reply implements Action {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final String id;
            private final long index;
            private final String rawData;
            private final String title;

            public static /* synthetic */ Reply copy$default(Reply reply, String str, String str2, long j, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = reply.title;
                }
                if ((i & 2) != 0) {
                    str2 = reply.id;
                }
                if ((i & 4) != 0) {
                    j = reply.index;
                }
                if ((i & 8) != 0) {
                    str3 = reply.rawData;
                }
                String str4 = str3;
                return reply.copy(str, str2, j, str4);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final long getIndex() {
                return this.index;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getRawData() {
                return this.rawData;
            }

            public final Reply copy(String title, String id, long index, String rawData) {
                Intrinsics.checkNotNullParameter(title, OTUXParamsKeys.OT_UX_TITLE);
                Intrinsics.checkNotNullParameter(rawData, "rawData");
                return new Reply(title, id, index, rawData);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Reply)) {
                    return false;
                }
                Reply reply = (Reply) other;
                return Intrinsics.areEqual(this.title, reply.title) && Intrinsics.areEqual(this.id, reply.id) && this.index == reply.index && Intrinsics.areEqual(this.rawData, reply.rawData);
            }

            public int hashCode() {
                int iHashCode = this.title.hashCode() * 31;
                String str = this.id;
                return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.index)) * 31) + this.rawData.hashCode();
            }

            public String toString() {
                return "Reply(title=" + this.title + ", id=" + this.id + ", index=" + this.index + ", rawData=" + this.rawData + ')';
            }

            /* JADX INFO: compiled from: ContentTemplate.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/twilio/conversations/content/ContentData$Action$Reply$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/twilio/conversations/content/ContentData$Action$Reply;", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KSerializer<Reply> serializer() {
                    return ContentData$Action$Reply$$serializer.INSTANCE;
                }
            }

            public /* synthetic */ Reply(int i, String str, String str2, long j, String str3, SerializationConstructorMarker serializationConstructorMarker) {
                if (5 != (i & 5)) {
                    PluginExceptionsKt.throwMissingFieldException(i, 5, ContentData$Action$Reply$$serializer.INSTANCE.getDescriptor());
                }
                this.title = str;
                if ((i & 2) == 0) {
                    this.id = null;
                } else {
                    this.id = str2;
                }
                this.index = j;
                if ((i & 8) == 0) {
                    this.rawData = "";
                } else {
                    this.rawData = str3;
                }
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$convo_android_release(Reply self, CompositeEncoder output, SerialDescriptor serialDesc) {
                output.encodeStringElement(serialDesc, 0, self.title);
                if (output.shouldEncodeElementDefault(serialDesc, 1) || self.id != null) {
                    output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.id);
                }
                output.encodeLongElement(serialDesc, 2, self.index);
                if (!output.shouldEncodeElementDefault(serialDesc, 3) && Intrinsics.areEqual(self.getRawData(), "")) {
                    return;
                }
                output.encodeStringElement(serialDesc, 3, self.getRawData());
            }

            public Reply(String str, String str2, long j, String str3) {
                Intrinsics.checkNotNullParameter(str, OTUXParamsKeys.OT_UX_TITLE);
                Intrinsics.checkNotNullParameter(str3, "rawData");
                this.title = str;
                this.id = str2;
                this.index = j;
                this.rawData = str3;
            }

            public final String getTitle() {
                return this.title;
            }

            public final String getId() {
                return this.id;
            }

            public final long getIndex() {
                return this.index;
            }

            public /* synthetic */ Reply(String str, String str2, long j, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2, j, (i & 8) != 0 ? "" : str3);
            }

            @Override // com.twilio.conversations.content.ContentData.Action
            public String getRawData() {
                return this.rawData;
            }
        }

        /* JADX INFO: compiled from: ContentTemplate.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/twilio/conversations/content/ContentData$Action$Other;", "Lcom/twilio/conversations/content/ContentData$Action;", "rawData", "", "<init>", "(Ljava/lang/String;)V", "getRawData", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Other implements Action {
            private final String rawData;

            /* JADX WARN: Illegal instructions before constructor call */
            public Other() {
                String str = null;
                this(str, 1, str);
            }

            public static /* synthetic */ Other copy$default(Other other, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = other.rawData;
                }
                return other.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getRawData() {
                return this.rawData;
            }

            public final Other copy(String rawData) {
                Intrinsics.checkNotNullParameter(rawData, "rawData");
                return new Other(rawData);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Other) && Intrinsics.areEqual(this.rawData, ((Other) other).rawData);
            }

            public int hashCode() {
                return this.rawData.hashCode();
            }

            public String toString() {
                return "Other(rawData=" + this.rawData + ')';
            }

            public Other(String str) {
                Intrinsics.checkNotNullParameter(str, "rawData");
                this.rawData = str;
            }

            public /* synthetic */ Other(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? "" : str);
            }

            @Override // com.twilio.conversations.content.ContentData.Action
            public String getRawData() {
                return this.rawData;
            }
        }
    }

    /* JADX INFO: compiled from: ContentTemplate.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/twilio/conversations/content/ContentData$ContentDataRaw;", "Lcom/twilio/conversations/content/ContentData;", "rawData", "", "<init>", "(Ljava/lang/String;)V", "getRawData", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ContentDataRaw implements ContentData {
        private final String rawData;

        public static /* synthetic */ ContentDataRaw copy$default(ContentDataRaw contentDataRaw, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = contentDataRaw.rawData;
            }
            return contentDataRaw.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRawData() {
            return this.rawData;
        }

        public final ContentDataRaw copy(String rawData) {
            Intrinsics.checkNotNullParameter(rawData, "rawData");
            return new ContentDataRaw(rawData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ContentDataRaw) && Intrinsics.areEqual(this.rawData, ((ContentDataRaw) other).rawData);
        }

        public int hashCode() {
            return this.rawData.hashCode();
        }

        public String toString() {
            return "ContentDataRaw(rawData=" + this.rawData + ')';
        }

        public ContentDataRaw(String str) {
            Intrinsics.checkNotNullParameter(str, "rawData");
            this.rawData = str;
        }

        @Override // com.twilio.conversations.content.ContentData
        public String getRawData() {
            return this.rawData;
        }
    }
}
