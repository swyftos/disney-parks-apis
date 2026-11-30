package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format;

import android.net.Uri;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitationContent;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.error.ErrorDetails;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.titleItem.TitleItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.richLink.LinkItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.webView.SurveyParameter;
import com.salesforce.android.smi.network.data.domain.webview.MutableTemplatedWebView;
import com.salesforce.android.smi.network.data.domain.webview.TemplatedWebView;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import java.net.URL;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import oo0.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat;", "formatType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$StaticContentFormatType;", "getFormatType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$StaticContentFormatType;", "StaticContentFormatType", "TextFormat", "RichLinkFormat", "AttachmentsFormat", "WebViewFormat", "ExperienceTypeFormat", "ErrorMessageFormat", "CancelActionFormat", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$AttachmentsFormat;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$CancelActionFormat;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$ErrorMessageFormat;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$ExperienceTypeFormat;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$RichLinkFormat;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$TextFormat;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$WebViewFormat;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StaticContentFormat extends MessageFormat {

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$AttachmentsFormat;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat;", "text", "", "attachments", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getText", "()Ljava/lang/String;", "getAttachments", "()Ljava/util/List;", "formatType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$StaticContentFormatType;", "getFormatType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$StaticContentFormatType;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AttachmentsFormat implements StaticContentFormat {

        @NotNull
        private final List<FileAsset> attachments;

        @NotNull
        private final StaticContentFormatType formatType;

        @Nullable
        private final String text;

        /* JADX WARN: Multi-variable type inference failed */
        public AttachmentsFormat(@Nullable String str, @NotNull List<? extends FileAsset> list) {
            Intrinsics.checkNotNullParameter(list, "attachments");
            this.text = str;
            this.attachments = list;
            this.formatType = StaticContentFormatType.Attachments;
        }

        @NotNull
        public final List<FileAsset> getAttachments() {
            return this.attachments;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat
        @NotNull
        public StaticContentFormatType getFormatType() {
            return this.formatType;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$CancelActionFormat;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat;", "sequenceId", "", "timestamp", "", "<init>", "(IJ)V", "getSequenceId", "()I", "getTimestamp", "()J", "formatType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$StaticContentFormatType;", "getFormatType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$StaticContentFormatType;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CancelActionFormat implements StaticContentFormat {

        @NotNull
        private final StaticContentFormatType formatType;
        private final int sequenceId;
        private final long timestamp;

        public CancelActionFormat() {
            this(0, 0L, 3, null);
        }

        public final int getSequenceId() {
            return this.sequenceId;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public CancelActionFormat(int i, long j) {
            this.sequenceId = i;
            this.timestamp = j;
            this.formatType = StaticContentFormatType.CancelAction;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat
        @NotNull
        public StaticContentFormatType getFormatType() {
            return this.formatType;
        }

        public /* synthetic */ CancelActionFormat(int i, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? new Date().getTime() : j);
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$ErrorMessageFormat;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat;", OTUXParamsKeys.OT_UX_TITLE, "", "errorDetails", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/error/ErrorDetails;", "<init>", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/error/ErrorDetails;)V", "getTitle", "()Ljava/lang/String;", "getErrorDetails", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/error/ErrorDetails;", "formatType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$StaticContentFormatType;", "getFormatType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$StaticContentFormatType;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ErrorMessageFormat implements StaticContentFormat {

        @NotNull
        private final ErrorDetails errorDetails;

        @NotNull
        private final StaticContentFormatType formatType;

        @NotNull
        private final String title;

        public ErrorMessageFormat(@NotNull String str, @NotNull ErrorDetails errorDetails) {
            Intrinsics.checkNotNullParameter(str, OTUXParamsKeys.OT_UX_TITLE);
            Intrinsics.checkNotNullParameter(errorDetails, "errorDetails");
            this.title = str;
            this.errorDetails = errorDetails;
            this.formatType = StaticContentFormatType.ErrorMessage;
        }

        @NotNull
        public final ErrorDetails getErrorDetails() {
            return this.errorDetails;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat
        @NotNull
        public StaticContentFormatType getFormatType() {
            return this.formatType;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001c\u0010\u0004\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006j\u0002`\b0\u0005¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR'\u0010\u0004\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006j\u0002`\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$ExperienceTypeFormat;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat;", "message", "", "values", "", "", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeValue;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getMessage", "()Ljava/lang/String;", "getValues", "()Ljava/util/List;", "formatType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$StaticContentFormatType;", "getFormatType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$StaticContentFormatType;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ExperienceTypeFormat implements StaticContentFormat {

        @NotNull
        private final StaticContentFormatType formatType;

        @NotNull
        private final String message;

        @NotNull
        private final List<Map<String, Object>> values;

        /* JADX WARN: Multi-variable type inference failed */
        public ExperienceTypeFormat(@NotNull String str, @NotNull List<? extends Map<String, ? extends Object>> list) {
            Intrinsics.checkNotNullParameter(str, "message");
            Intrinsics.checkNotNullParameter(list, "values");
            this.message = str;
            this.values = list;
            this.formatType = StaticContentFormatType.ExperienceType;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final List<Map<String, Object>> getValues() {
            return this.values;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat
        @NotNull
        public StaticContentFormatType getFormatType() {
            return this.formatType;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$RichLinkFormat;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat;", "image", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$ImageAsset$RichLinkImage;", "linkItem", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/richLink/LinkItem;", "text", "", "<init>", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$ImageAsset$RichLinkImage;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/richLink/LinkItem;Ljava/lang/String;)V", "getImage", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$ImageAsset$RichLinkImage;", "getLinkItem", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/richLink/LinkItem;", "getText", "()Ljava/lang/String;", "formatType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$StaticContentFormatType;", "getFormatType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$StaticContentFormatType;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RichLinkFormat implements StaticContentFormat {

        @NotNull
        private final StaticContentFormatType formatType;

        @Nullable
        private final FileAsset.ImageAsset.RichLinkImage image;

        @NotNull
        private final LinkItem linkItem;

        @Nullable
        private final String text;

        public RichLinkFormat(@Nullable FileAsset.ImageAsset.RichLinkImage richLinkImage, @NotNull LinkItem linkItem, @Nullable String str) {
            Intrinsics.checkNotNullParameter(linkItem, "linkItem");
            this.image = richLinkImage;
            this.linkItem = linkItem;
            this.text = str;
            this.formatType = StaticContentFormatType.RichLink;
        }

        @Nullable
        public final FileAsset.ImageAsset.RichLinkImage getImage() {
            return this.image;
        }

        @NotNull
        public final LinkItem getLinkItem() {
            return this.linkItem;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat
        @NotNull
        public StaticContentFormatType getFormatType() {
            return this.formatType;
        }

        public /* synthetic */ RichLinkFormat(FileAsset.ImageAsset.RichLinkImage richLinkImage, LinkItem linkItem, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : richLinkImage, linkItem, str);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u00102\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$StaticContentFormatType;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat$FormatType;", "", "scopedName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getScopedName", "()Ljava/lang/String;", "Text", "Attachments", "RichLink", "WebView", "CancelAction", "ExperienceType", "ErrorMessage", "Companion", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum StaticContentFormatType implements MessageFormat.FormatType {
        Text("Text"),
        Attachments("Attachments"),
        RichLink("RichLink"),
        WebView("WebView"),
        CancelAction("CancelAction"),
        ExperienceType("StaticContentExperienceType"),
        ErrorMessage("StaticContentErrorMessage");


        @NotNull
        private final String scopedName;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$StaticContentFormatType$Companion;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat$FormatType$EnumValueTypeHelper;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$StaticContentFormatType;", "<init>", "()V", "enumValueOfOrNull", "name", "", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nStaticContentFormat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StaticContentFormat.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$StaticContentFormatType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n1#2:116\n*E\n"})
        public static final class Companion implements MessageFormat.FormatType.EnumValueTypeHelper<StaticContentFormatType> {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat.FormatType.EnumValueTypeHelper
            @Nullable
            public StaticContentFormatType enumValueOfOrNull(@NotNull String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                for (StaticContentFormatType staticContentFormatType : StaticContentFormatType.values()) {
                    if (Intrinsics.areEqual(staticContentFormatType.name(), name)) {
                        return staticContentFormatType;
                    }
                }
                return null;
            }
        }

        StaticContentFormatType(String str) {
            this.scopedName = str;
        }

        @NotNull
        public static EnumEntries<StaticContentFormatType> getEntries() {
            return $ENTRIES;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat.FormatType
        @NotNull
        public String getScopedName() {
            return this.scopedName;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$TextFormat;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat;", "text", "", "citationContent", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationContent;", "<init>", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationContent;)V", "getText", "()Ljava/lang/String;", "getCitationContent", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationContent;", "formatType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$StaticContentFormatType;", "getFormatType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$StaticContentFormatType;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class TextFormat implements StaticContentFormat {

        @Nullable
        private final CitationContent citationContent;

        @NotNull
        private final StaticContentFormatType formatType;

        @NotNull
        private final String text;

        public TextFormat(@NotNull String str, @Nullable CitationContent citationContent) {
            Intrinsics.checkNotNullParameter(str, "text");
            this.text = str;
            this.citationContent = citationContent;
            this.formatType = StaticContentFormatType.Text;
        }

        @Nullable
        public final CitationContent getCitationContent() {
            return this.citationContent;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat
        @NotNull
        public StaticContentFormatType getFormatType() {
            return this.formatType;
        }

        public /* synthetic */ TextFormat(String str, CitationContent citationContent, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : citationContent);
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B5\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0014R\u001a\u0010\u001d\u001a\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u000eR\u001c\u0010 \u001a\u0004\u0018\u00010!8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\"\u0010\u001b\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020&X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$WebViewFormat;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat;", "baseUrl", "", OTUXParamsKeys.OT_UX_TITLE, "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem;", "parameters", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/webView/SurveyParameter;", "persistedUri", "Landroid/net/Uri;", "<init>", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem;Ljava/util/List;Landroid/net/Uri;)V", "getBaseUrl", "()Ljava/lang/String;", "getTitle", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem;", "getParameters", "()Ljava/util/List;", "getPersistedUri", "()Landroid/net/Uri;", "templatedWebView", "Lcom/salesforce/android/smi/network/data/domain/webview/TemplatedWebView;", "getTemplatedWebView", "()Lcom/salesforce/android/smi/network/data/domain/webview/TemplatedWebView;", "formattedUri", "getFormattedUri$annotations", "()V", "getFormattedUri", "url", "getUrl$annotations", "getUrl", "persistedUrl", "Ljava/net/URL;", "getPersistedUrl$annotations", "getPersistedUrl", "()Ljava/net/URL;", "formatType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$StaticContentFormatType;", "getFormatType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$StaticContentFormatType;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class WebViewFormat implements StaticContentFormat {

        @NotNull
        private final String baseUrl;

        @NotNull
        private final StaticContentFormatType formatType;

        @Nullable
        private final List<SurveyParameter> parameters;

        @Nullable
        private final transient Uri persistedUri;

        @NotNull
        private final transient TemplatedWebView templatedWebView;

        @NotNull
        private final TitleItem title;

        public WebViewFormat(@Json(name = "url") @NotNull String str, @NotNull TitleItem titleItem, @Nullable List<SurveyParameter> list, @Nullable Uri uri) {
            Intrinsics.checkNotNullParameter(str, "baseUrl");
            Intrinsics.checkNotNullParameter(titleItem, OTUXParamsKeys.OT_UX_TITLE);
            this.baseUrl = str;
            this.title = titleItem;
            this.parameters = list;
            this.persistedUri = uri;
            this.templatedWebView = new MutableTemplatedWebView(this);
            this.formatType = StaticContentFormatType.WebView;
        }

        @Json(ignore = true)
        public static /* synthetic */ void getFormattedUri$annotations() {
        }

        @Json(ignore = true)
        public static /* synthetic */ void getPersistedUrl$annotations() {
        }

        @Json(ignore = true)
        public static /* synthetic */ void getUrl$annotations() {
        }

        @NotNull
        public final String getBaseUrl() {
            return this.baseUrl;
        }

        @Nullable
        public final Uri getFormattedUri() {
            return this.templatedWebView.getFormattedUri();
        }

        @Nullable
        public final List<SurveyParameter> getParameters() {
            return this.parameters;
        }

        @Nullable
        public final Uri getPersistedUri() {
            return this.persistedUri;
        }

        @Nullable
        public final URL getPersistedUrl() {
            Uri uri = this.persistedUri;
            if (uri != null) {
                return l.a.e(uri);
            }
            return null;
        }

        @NotNull
        public final TemplatedWebView getTemplatedWebView() {
            return this.templatedWebView;
        }

        @NotNull
        public final TitleItem getTitle() {
            return this.title;
        }

        @NotNull
        public final String getUrl() {
            String string;
            URL url = this.templatedWebView.getUrl();
            return (url == null || (string = url.toString()) == null) ? this.baseUrl : string;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat
        @NotNull
        public StaticContentFormatType getFormatType() {
            return this.formatType;
        }

        public /* synthetic */ WebViewFormat(String str, TitleItem titleItem, List list, Uri uri, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, titleItem, list, (i & 8) != 0 ? null : uri);
        }
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat
    @NotNull
    StaticContentFormatType getFormatType();
}
