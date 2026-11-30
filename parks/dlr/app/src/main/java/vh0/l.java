package vh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.titleItem.TitleItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.richLink.LinkItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0007\u001a\u00020\u0000*\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$RichLinkFormat;", "", "entryId", "Lvh0/k;", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$RichLinkFormat;Ljava/lang/String;)Lvh0/k;", "text", "b", "(Lvh0/k;Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$RichLinkFormat;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class l {
    @NotNull
    public static final DatabaseRichLink a(@NotNull StaticContentFormat.RichLinkFormat richLinkFormat, @NotNull String str) {
        Intrinsics.checkNotNullParameter(richLinkFormat, "<this>");
        Intrinsics.checkNotNullParameter(str, "entryId");
        FileAsset.ImageAsset.RichLinkImage image = richLinkFormat.getImage();
        if (image == null) {
            image = new FileAsset.ImageAsset.RichLinkImage(null, null, null, null, null, null, 63, null);
        }
        String id = image.getId();
        String title = richLinkFormat.getLinkItem().getTitleItem().getTitle();
        String url = richLinkFormat.getLinkItem().getUrl();
        String url2 = image.getUrl();
        if (url2 == null) {
            url2 = "";
        }
        return new DatabaseRichLink(id, title, url, url2, image.getFileMimeType(), image.getDescription(), image.getName(), str);
    }

    @NotNull
    public static final StaticContentFormat.RichLinkFormat b(@NotNull DatabaseRichLink databaseRichLink, @Nullable String str) {
        Intrinsics.checkNotNullParameter(databaseRichLink, "<this>");
        return new StaticContentFormat.RichLinkFormat(new FileAsset.ImageAsset.RichLinkImage(databaseRichLink.getImageId(), databaseRichLink.getParentEntryId(), databaseRichLink.getAssetUrl(), databaseRichLink.getName(), databaseRichLink.getMimeType(), databaseRichLink.getDescription()), new LinkItem(databaseRichLink.getUrl(), new TitleItem.TitleLinkItem(databaseRichLink.getTitle(), null, 2, null)), str);
    }
}
