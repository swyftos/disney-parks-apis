package com.disney.wdpro.photopasslib.gallery.ui.model;

import com.disney.wdpro.photopass.services.dto.CBMedia;
import com.disney.wdpro.photopass.services.dto.CBStoryCard;
import com.disney.wdpro.photopass.services.dto.CBText;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"mapToStoryCardUI", "", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/StoryCardUI;", "Lcom/disney/wdpro/photopass/services/dto/CBStoryCard;", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGalleryUIModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryUIModel.kt\ncom/disney/wdpro/photopasslib/gallery/ui/model/GalleryUIModelKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,201:1\n1563#2:202\n1634#2,3:203\n*S KotlinDebug\n*F\n+ 1 GalleryUIModel.kt\ncom/disney/wdpro/photopasslib/gallery/ui/model/GalleryUIModelKt\n*L\n193#1:202\n193#1:203,3\n*E\n"})
public final class GalleryUIModelKt {
    @NotNull
    public static final List<StoryCardUI> mapToStoryCardUI(@NotNull List<CBStoryCard> list) {
        String src;
        String text;
        String text2;
        String accessibility;
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<CBStoryCard> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (CBStoryCard cBStoryCard : list2) {
            CBMedia storyCardIcon = cBStoryCard.getStoryCardIcon();
            String str = "";
            if (storyCardIcon == null || (src = storyCardIcon.getSrc()) == null) {
                src = "";
            }
            CBText title = cBStoryCard.getTitle();
            if (title == null || (text = title.getText()) == null) {
                text = "";
            }
            CBText description = cBStoryCard.getDescription();
            if (description == null || (text2 = description.getText()) == null) {
                text2 = "";
            }
            CBMedia storyCardIcon2 = cBStoryCard.getStoryCardIcon();
            if (storyCardIcon2 != null && (accessibility = storyCardIcon2.getAccessibility()) != null) {
                str = accessibility;
            }
            arrayList.add(new StoryCardUI(src, text, text2, str));
        }
        return arrayList;
    }
}
