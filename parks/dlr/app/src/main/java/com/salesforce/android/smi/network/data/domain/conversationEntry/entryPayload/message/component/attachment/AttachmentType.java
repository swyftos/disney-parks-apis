package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/AttachmentType;", "", "<init>", "(Ljava/lang/String;I)V", "Image", "Video", "Audio", "Text", "Other", "Pdf", "Unknown", "Companion", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum AttachmentType {
    Image,
    Video,
    Audio,
    Text,
    Other,
    Pdf,
    Unknown;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005¨\u0006\t"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/AttachmentType$Companion;", "", "<init>", "()V", "enumValueOfOrDefault", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/AttachmentType;", "value", "", "default", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAttachmentType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttachmentType.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/AttachmentType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1#2:51\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ AttachmentType enumValueOfOrDefault$default(Companion companion, String str, AttachmentType attachmentType, int i, Object obj) {
            if ((i & 2) != 0) {
                attachmentType = AttachmentType.Other;
            }
            return companion.enumValueOfOrDefault(str, attachmentType);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x002b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:11:0x002c A[RETURN] */
        @NotNull
        public final AttachmentType enumValueOfOrDefault(@Nullable String value, @NotNull AttachmentType attachmentType) {
            Intrinsics.checkNotNullParameter(attachmentType, "default");
            for (AttachmentType attachmentType2 : AttachmentType.values()) {
                String lowerCase = attachmentType2.name().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, value)) {
                    if (attachmentType2 == null) {
                        return attachmentType;
                    }
                    return attachmentType2;
                }
            }
            attachmentType2 = null;
            if (attachmentType2 == null) {
                return attachmentType;
            }
            return attachmentType2;
        }

        private Companion() {
        }
    }

    @NotNull
    public static EnumEntries<AttachmentType> getEntries() {
        return $ENTRIES;
    }
}
