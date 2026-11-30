package vh0;

import bi0.DatabaseAttachmentUploadResult;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.AttachmentType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.messageUpdated.AttachmentUploadResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006*\b\u0012\u0004\u0012\u00020\u00000\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;", "", "parentEntryId", "Lvh0/a;", "b", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;Ljava/lang/String;)Lvh0/a;", "", "a", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseAttachment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseAttachment.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/DatabaseAttachmentKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n58#1,38:109\n1#2:101\n1563#3:102\n1634#3,3:103\n1563#3:106\n1634#3,2:107\n1636#3:147\n*S KotlinDebug\n*F\n+ 1 DatabaseAttachment.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/DatabaseAttachmentKt\n*L\n99#1:109,38\n55#1:102\n55#1:103,3\n99#1:106\n99#1:107,2\n99#1:147\n*E\n"})
public final class b {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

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
            a = iArr;
        }
    }

    @NotNull
    public static final List<DatabaseAttachment> a(@NotNull List<? extends FileAsset> list, @NotNull String str) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(str, "parentEntryId");
        List<? extends FileAsset> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(b((FileAsset) it.next(), str));
        }
        return arrayList;
    }

    @NotNull
    public static final DatabaseAttachment b(@NotNull FileAsset fileAsset, @NotNull String str) {
        Intrinsics.checkNotNullParameter(fileAsset, "<this>");
        Intrinsics.checkNotNullParameter(str, "parentEntryId");
        String id = fileAsset.getId();
        String name = fileAsset.getName();
        String fileMimeType = fileAsset.getFileMimeType();
        String url = fileAsset.getUrl();
        AttachmentUploadResult attachmentUploadResult = fileAsset.getAttachmentUploadResult();
        return new DatabaseAttachment(id, name, fileMimeType, url, attachmentUploadResult != null ? new DatabaseAttachmentUploadResult(attachmentUploadResult) : null, str);
    }
}
