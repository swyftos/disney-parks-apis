package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment;

import com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.messageUpdated.AttachmentUploadResult;
import com.squareup.moshi.g;
import com.squareup.moshi.i;
import java.io.File;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ym0.a;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 #2\u00020\u0001:\u0006\u001e\u001f !\"#R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0012\u0010\f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000fX¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0005R\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\u0082\u0001\u0001$¨\u0006%"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;", "", "id", "", "getId", "()Ljava/lang/String;", "parentEntryId", "getParentEntryId", ItineraryHybridActivity.URL_PARAM, "getUrl", "name", "getName", "mimeType", "getMimeType", "file", "Ljava/io/File;", "getFile", "()Ljava/io/File;", "setFile", "(Ljava/io/File;)V", "fileMimeType", "getFileMimeType", "attachmentUploadResult", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;", "getAttachmentUploadResult", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;", "attachmentType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/AttachmentType;", "getAttachmentType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/AttachmentType;", "GenericMimeType", "GenericAsset", "PdfAsset", "ImageAsset", "UnknownAsset", "Factory", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$GenericAsset;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface FileAsset {

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        @NotNull
        public static AttachmentType getAttachmentType(@NotNull FileAsset fileAsset) {
            String strF;
            AttachmentType.Companion companion = AttachmentType.INSTANCE;
            File file = fileAsset.getFile();
            if (file == null || (strF = a.a.e(file)) == null) {
                strF = a.a.f(fileAsset.getMimeType());
            }
            return AttachmentType.Companion.enumValueOfOrDefault$default(companion, strF, null, 2, null);
        }

        @NotNull
        public static String getFileMimeType(@NotNull FileAsset fileAsset) {
            String strD;
            File file = fileAsset.getFile();
            return (file == null || (strD = a.a.d(file)) == null) ? fileAsset.getMimeType() : strD;
        }
    }

    /* JADX INFO: renamed from: com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset$Factory, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$Factory;", "", "<init>", "()V", "create", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$GenericAsset;", "file", "Ljava/io/File;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* JADX INFO: renamed from: com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset$Factory$WhenMappings */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AttachmentType.values().length];
                try {
                    iArr[AttachmentType.Image.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AttachmentType.Pdf.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AttachmentType.Video.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AttachmentType.Audio.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AttachmentType.Text.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[AttachmentType.Other.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        @NotNull
        public final GenericAsset create(@NotNull File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            switch (WhenMappings.$EnumSwitchMapping$0[AttachmentType.Companion.enumValueOfOrDefault$default(AttachmentType.INSTANCE, a.a.e(file), null, 2, null).ordinal()]) {
                case 1:
                    return new ImageAsset(file);
                case 2:
                    return new PdfAsset(file);
                case 3:
                case 4:
                case 5:
                case 6:
                    return new GenericAsset(file);
                default:
                    return new GenericAsset(file);
            }
        }
    }

    @i(generateAdapter = true)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0017\u0018\u00002\u00020\u0001BU\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u000eR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u000eR\u0014\u0010\t\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$GenericAsset;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;", "id", "", "parentEntryId", ItineraryHybridActivity.URL_PARAM, "name", "file", "Ljava/io/File;", "mimeType", "attachmentUploadResult", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/io/File;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;)V", "(Ljava/io/File;)V", "getId", "()Ljava/lang/String;", "getParentEntryId", "getUrl", "getName", "getFile", "()Ljava/io/File;", "setFile", "getMimeType", "getAttachmentUploadResult", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class GenericAsset implements FileAsset {

        @Nullable
        private final AttachmentUploadResult attachmentUploadResult;

        @Nullable
        private transient File file;

        @NotNull
        private final String id;

        @NotNull
        private final String mimeType;

        @NotNull
        private final String name;

        @Nullable
        private final transient String parentEntryId;

        @Nullable
        private final String url;

        public GenericAsset() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset
        @NotNull
        public /* bridge */ AttachmentType getAttachmentType() {
            return DefaultImpls.getAttachmentType(this);
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset
        @Nullable
        public AttachmentUploadResult getAttachmentUploadResult() {
            return this.attachmentUploadResult;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset
        @Nullable
        public File getFile() {
            return this.file;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset
        @NotNull
        public /* bridge */ String getFileMimeType() {
            return DefaultImpls.getFileMimeType(this);
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset
        @NotNull
        public String getId() {
            return this.id;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset
        @NotNull
        public String getMimeType() {
            return this.mimeType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset
        @NotNull
        public String getName() {
            return this.name;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset
        @Nullable
        public String getParentEntryId() {
            return this.parentEntryId;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset
        @Nullable
        public String getUrl() {
            return this.url;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset
        public void setFile(@Nullable File file) {
            this.file = file;
        }

        public GenericAsset(@NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull String str4, @Nullable File file, @NotNull String str5, @Nullable AttachmentUploadResult attachmentUploadResult) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(str4, "name");
            Intrinsics.checkNotNullParameter(str5, "mimeType");
            this.id = str;
            this.parentEntryId = str2;
            this.url = str3;
            this.name = str4;
            this.file = file;
            this.mimeType = str5;
            this.attachmentUploadResult = attachmentUploadResult;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ GenericAsset(String str, String str2, String str3, String str4, File file, String str5, AttachmentUploadResult attachmentUploadResult, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                str = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            }
            str2 = (i & 2) != 0 ? null : str2;
            str3 = (i & 4) != 0 ? null : str3;
            if ((i & 8) != 0) {
                str4 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(str4, "toString(...)");
            }
            file = (i & 16) != 0 ? null : file;
            if ((i & 32) != 0 && (file == null || (str5 = a.a.d(file)) == null)) {
                str5 = GenericMimeType.OCTET_STREAM.getValue();
            }
            this(str, str2, str3, str4, file, str5, (i & 64) != 0 ? null : attachmentUploadResult);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public GenericAsset(@NotNull File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            this(null, null, null, name, file, null, null, 103, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$GenericMimeType;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileMimeType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "OCTET_STREAM", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum GenericMimeType implements FileMimeType {
        OCTET_STREAM("application/octet-stream");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        GenericMimeType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<GenericMimeType> getEntries() {
            return $ENTRIES;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileMimeType
        @NotNull
        public String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0003\u0013\u0014\u0015BU\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0001¢\u0006\u0004\b\f\u0010\u0010J\u0006\u0010\u0011\u001a\u00020\u0012¨\u0006\u0016"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$ImageAsset;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$GenericAsset;", "id", "", "parentEntryId", ItineraryHybridActivity.URL_PARAM, "name", "mimeType", "attachmentUploadResult", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;", "file", "Ljava/io/File;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;Ljava/io/File;)V", "(Ljava/io/File;)V", "genericAsset", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$GenericAsset;)V", "isGif", "", "ImageMimeType", "RichLinkImage", "CarouselImage", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class ImageAsset extends GenericAsset {

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000f2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$ImageAsset$ImageMimeType;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileMimeType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "PNG", "GIF", "BMP", "JPG", "TIFF", "JPEG", "Companion", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public enum ImageMimeType implements FileMimeType {
            PNG("image/png"),
            GIF("image/gif"),
            BMP("image/bmp"),
            JPG("image/jpg"),
            TIFF("image/tiff"),
            JPEG("image/jpeg");


            @NotNull
            private final String value;
            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$ImageAsset$ImageMimeType$Companion;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileMimeType$EnumValueTypeHelper;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$ImageAsset$ImageMimeType;", "<init>", "()V", "enumValueOfOrNull", "value", "", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nFileAsset.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileAsset.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$ImageAsset$ImageMimeType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,190:1\n1#2:191\n*E\n"})
            public static final class Companion implements FileMimeType.EnumValueTypeHelper<ImageMimeType> {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileMimeType.EnumValueTypeHelper
                @Nullable
                public ImageMimeType enumValueOfOrNull(@NotNull String value) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    for (ImageMimeType imageMimeType : ImageMimeType.values()) {
                        if (Intrinsics.areEqual(imageMimeType.getValue(), value)) {
                            return imageMimeType;
                        }
                    }
                    return null;
                }
            }

            ImageMimeType(String str) {
                this.value = str;
            }

            @NotNull
            public static EnumEntries<ImageMimeType> getEntries() {
                return $ENTRIES;
            }

            @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileMimeType
            @NotNull
            public String getValue() {
                return this.value;
            }
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\t\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$ImageAsset$RichLinkImage;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$ImageAsset;", "id", "", "parentEntryId", ItineraryHybridActivity.URL_PARAM, "name", "mimeType", OTUXParamsKeys.OT_UX_DESCRIPTION, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "genericAsset", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$GenericAsset;", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$GenericAsset;)V", "getDescription", "()Ljava/lang/String;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class RichLinkImage extends ImageAsset {

            @Nullable
            private final transient String description;

            public RichLinkImage() {
                this(null, null, null, null, null, null, 63, null);
            }

            @Nullable
            public final String getDescription() {
                return this.description;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RichLinkImage(@NotNull String str, @Nullable String str2, @g(name = "assetUrl") @Nullable String str3, @NotNull String str4, @NotNull String str5, @Nullable String str6) {
                super(str, str2, str3, str4, str5, null, null, 96, null);
                Intrinsics.checkNotNullParameter(str, "id");
                Intrinsics.checkNotNullParameter(str4, "name");
                Intrinsics.checkNotNullParameter(str5, "mimeType");
                this.description = str6;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ RichLinkImage(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
                if ((i & 1) != 0) {
                    str = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
                }
                str2 = (i & 2) != 0 ? null : str2;
                str3 = (i & 4) != 0 ? null : str3;
                if ((i & 8) != 0) {
                    str4 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(str4, "toString(...)");
                }
                this(str, str2, str3, str4, (i & 16) != 0 ? GenericMimeType.OCTET_STREAM.getValue() : str5, (i & 32) != 0 ? null : str6);
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public RichLinkImage(@NotNull GenericAsset genericAsset) {
                this(genericAsset.getId(), genericAsset.getParentEntryId(), genericAsset.getUrl(), genericAsset.getName(), genericAsset.getMimeType(), null, 32, null);
                Intrinsics.checkNotNullParameter(genericAsset, "genericAsset");
            }
        }

        public ImageAsset() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        public final boolean isGif() {
            return Intrinsics.areEqual(getFileMimeType(), ImageMimeType.GIF.getValue());
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\t\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$ImageAsset$CarouselImage;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$ImageAsset;", "id", "", "parentEntryId", ItineraryHybridActivity.URL_PARAM, "name", "mimeType", OTUXParamsKeys.OT_UX_DESCRIPTION, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "genericAsset", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$GenericAsset;", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$GenericAsset;)V", "getDescription", "()Ljava/lang/String;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class CarouselImage extends ImageAsset {

            @Nullable
            private final transient String description;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CarouselImage(@NotNull String str, @Nullable String str2, @g(name = "assetUrl") @Nullable String str3, @NotNull String str4, @NotNull String str5, @Nullable String str6) {
                super(str, str2, str3, str4, str5, null, null, 96, null);
                Intrinsics.checkNotNullParameter(str, "id");
                Intrinsics.checkNotNullParameter(str4, "name");
                Intrinsics.checkNotNullParameter(str5, "mimeType");
                this.description = str6;
            }

            @Nullable
            public final String getDescription() {
                return this.description;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ CarouselImage(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
                str2 = (i & 2) != 0 ? null : str2;
                if ((i & 8) != 0) {
                    str4 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(str4, "toString(...)");
                }
                this(str, str2, str3, str4, str5, (i & 32) != 0 ? null : str6);
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public CarouselImage(@NotNull GenericAsset genericAsset) {
                this(genericAsset.getId(), genericAsset.getParentEntryId(), genericAsset.getUrl(), genericAsset.getName(), genericAsset.getMimeType(), null, 32, null);
                Intrinsics.checkNotNullParameter(genericAsset, "genericAsset");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImageAsset(@NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull String str4, @NotNull String str5, @Nullable AttachmentUploadResult attachmentUploadResult, @Nullable File file) {
            super(str, str2, str3, str4, file, str5, attachmentUploadResult);
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(str4, "name");
            Intrinsics.checkNotNullParameter(str5, "mimeType");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ ImageAsset(String str, String str2, String str3, String str4, String str5, AttachmentUploadResult attachmentUploadResult, File file, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                str = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            }
            str2 = (i & 2) != 0 ? null : str2;
            str3 = (i & 4) != 0 ? null : str3;
            if ((i & 8) != 0) {
                str4 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(str4, "toString(...)");
            }
            this(str, str2, str3, str4, (i & 16) != 0 ? ImageMimeType.JPEG.getValue() : str5, (i & 32) != 0 ? null : attachmentUploadResult, (i & 64) != 0 ? null : file);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public ImageAsset(@NotNull File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            String strD = a.a.d(file);
            this(null, null, null, name, strD == null ? GenericMimeType.OCTET_STREAM.getValue() : strD, null, file, 39, null);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ImageAsset(@NotNull GenericAsset genericAsset) {
            this(genericAsset.getId(), genericAsset.getParentEntryId(), genericAsset.getUrl(), genericAsset.getName(), genericAsset.getMimeType(), genericAsset.getAttachmentUploadResult(), genericAsset.getFile());
            Intrinsics.checkNotNullParameter(genericAsset, "genericAsset");
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0011BU\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0001¢\u0006\u0004\b\f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$PdfAsset;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$GenericAsset;", "id", "", "parentEntryId", ItineraryHybridActivity.URL_PARAM, "name", "mimeType", "attachmentUploadResult", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;", "file", "Ljava/io/File;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;Ljava/io/File;)V", "(Ljava/io/File;)V", "genericAsset", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$GenericAsset;)V", "PdfMimeType", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class PdfAsset extends GenericAsset {

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \n2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$PdfAsset$PdfMimeType;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileMimeType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "PDF", "Companion", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public enum PdfMimeType implements FileMimeType {
            PDF("application/pdf");


            @NotNull
            private final String value;
            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$PdfAsset$PdfMimeType$Companion;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileMimeType$EnumValueTypeHelper;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$PdfAsset$PdfMimeType;", "<init>", "()V", "enumValueOfOrNull", "value", "", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nFileAsset.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileAsset.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$PdfAsset$PdfMimeType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,190:1\n1#2:191\n*E\n"})
            public static final class Companion implements FileMimeType.EnumValueTypeHelper<PdfMimeType> {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileMimeType.EnumValueTypeHelper
                @Nullable
                public PdfMimeType enumValueOfOrNull(@NotNull String value) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    for (PdfMimeType pdfMimeType : PdfMimeType.values()) {
                        if (Intrinsics.areEqual(pdfMimeType.getValue(), value)) {
                            return pdfMimeType;
                        }
                    }
                    return null;
                }
            }

            PdfMimeType(String str) {
                this.value = str;
            }

            @NotNull
            public static EnumEntries<PdfMimeType> getEntries() {
                return $ENTRIES;
            }

            @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileMimeType
            @NotNull
            public String getValue() {
                return this.value;
            }
        }

        public PdfAsset() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PdfAsset(@NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull String str4, @NotNull String str5, @Nullable AttachmentUploadResult attachmentUploadResult, @Nullable File file) {
            super(str, str2, str3, str4, file, str5, attachmentUploadResult);
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(str4, "name");
            Intrinsics.checkNotNullParameter(str5, "mimeType");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ PdfAsset(String str, String str2, String str3, String str4, String str5, AttachmentUploadResult attachmentUploadResult, File file, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                str = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            }
            str2 = (i & 2) != 0 ? null : str2;
            str3 = (i & 4) != 0 ? null : str3;
            if ((i & 8) != 0) {
                str4 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(str4, "toString(...)");
            }
            this(str, str2, str3, str4, (i & 16) != 0 ? PdfMimeType.PDF.getValue() : str5, (i & 32) != 0 ? null : attachmentUploadResult, (i & 64) != 0 ? null : file);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public PdfAsset(@NotNull File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            String strD = a.a.d(file);
            this(null, null, null, name, strD == null ? GenericMimeType.OCTET_STREAM.getValue() : strD, null, file, 39, null);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public PdfAsset(@NotNull GenericAsset genericAsset) {
            this(genericAsset.getId(), genericAsset.getParentEntryId(), genericAsset.getUrl(), genericAsset.getName(), genericAsset.getMimeType(), genericAsset.getAttachmentUploadResult(), genericAsset.getFile());
            Intrinsics.checkNotNullParameter(genericAsset, "genericAsset");
        }
    }

    @i(generateAdapter = true)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B_\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$UnknownAsset;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$GenericAsset;", "id", "", "parentEntryId", ItineraryHybridActivity.URL_PARAM, "name", "mimeType", "attachmentUploadResult", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;", "file", "Ljava/io/File;", "rawMimeType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;Ljava/io/File;Ljava/lang/String;)V", "getRawMimeType", "()Ljava/lang/String;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Deprecated(message = "Use GenericAsset instead")
    public static final class UnknownAsset extends GenericAsset {

        @NotNull
        private final String rawMimeType;

        public UnknownAsset() {
            this(null, null, null, null, null, null, null, null, 255, null);
        }

        @NotNull
        public final String getRawMimeType() {
            return this.rawMimeType;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnknownAsset(@NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull String str4, @NotNull String str5, @Nullable AttachmentUploadResult attachmentUploadResult, @Nullable File file, @NotNull String str6) {
            super(str, str2, str3, str4, file, str5, attachmentUploadResult);
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(str4, "name");
            Intrinsics.checkNotNullParameter(str5, "mimeType");
            Intrinsics.checkNotNullParameter(str6, "rawMimeType");
            this.rawMimeType = str6;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ UnknownAsset(String str, String str2, String str3, String str4, String str5, AttachmentUploadResult attachmentUploadResult, File file, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
            String str7;
            String str8;
            if ((i & 1) != 0) {
                str = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            }
            str2 = (i & 2) != 0 ? null : str2;
            str3 = (i & 4) != 0 ? null : str3;
            if ((i & 8) != 0) {
                str4 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(str4, "toString(...)");
            }
            str5 = (i & 16) != 0 ? GenericMimeType.OCTET_STREAM.getValue() : str5;
            attachmentUploadResult = (i & 32) != 0 ? null : attachmentUploadResult;
            file = (i & 64) != 0 ? null : file;
            if ((i & 128) != 0) {
                str7 = str5;
                str8 = str7;
            } else {
                str7 = str6;
                str8 = str5;
            }
            this(str, str2, str3, str4, str8, attachmentUploadResult, file, str7);
        }
    }

    @NotNull
    AttachmentType getAttachmentType();

    @Nullable
    AttachmentUploadResult getAttachmentUploadResult();

    @Nullable
    File getFile();

    @NotNull
    String getFileMimeType();

    @NotNull
    String getId();

    @NotNull
    String getMimeType();

    @NotNull
    String getName();

    @Nullable
    String getParentEntryId();

    @Nullable
    String getUrl();

    void setFile(@Nullable File file);
}
