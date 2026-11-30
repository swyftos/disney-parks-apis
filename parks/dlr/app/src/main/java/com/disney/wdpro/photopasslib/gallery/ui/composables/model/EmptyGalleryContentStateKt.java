package com.disney.wdpro.photopasslib.gallery.ui.composables.model;

import com.disney.wdpro.photopass.services.dto.CBLinkedText;
import com.disney.wdpro.photopass.services.dto.CBNoPhotosItem;
import com.disney.wdpro.photopass.services.dto.CBText;
import com.disney.wdpro.photopasslib.ui.NavigationType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\u000e\u0010\u0003\u001a\u0004\u0018\u00010\u0004*\u00020\u0005H\u0002¨\u0006\u0006"}, d2 = {"toEmptyGalleryBodyItem", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/EmptyGalleryBodyItem;", "Lcom/disney/wdpro/photopass/services/dto/CBNoPhotosItem;", "toEmptyGalleryLink", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/EmptyGalleryLink;", "Lcom/disney/wdpro/photopass/services/dto/CBLinkedText;", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEmptyGalleryContentState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmptyGalleryContentState.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/model/EmptyGalleryContentStateKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,93:1\n1#2:94\n1#2:105\n1617#3,9:95\n1869#3:104\n1870#3:106\n1626#3:107\n*S KotlinDebug\n*F\n+ 1 EmptyGalleryContentState.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/model/EmptyGalleryContentStateKt\n*L\n72#1:105\n72#1:95,9\n72#1:104\n72#1:106\n72#1:107\n*E\n"})
public final class EmptyGalleryContentStateKt {
    @Nullable
    public static final EmptyGalleryBodyItem toEmptyGalleryBodyItem(@NotNull CBNoPhotosItem cBNoPhotosItem) {
        String text;
        List listEmptyList;
        Intrinsics.checkNotNullParameter(cBNoPhotosItem, "<this>");
        CBText description = cBNoPhotosItem.getDescription();
        if (description != null && (text = description.getText()) != null) {
            if (StringsKt.isBlank(text)) {
                text = null;
            }
            if (text != null) {
                CBText description2 = cBNoPhotosItem.getDescription();
                String accessibility = description2 != null ? description2.getAccessibility() : null;
                List linkedTexts = cBNoPhotosItem.getLinkedTexts();
                if (linkedTexts != null) {
                    listEmptyList = new ArrayList();
                    Iterator it = linkedTexts.iterator();
                    while (it.hasNext()) {
                        EmptyGalleryLink emptyGalleryLink = toEmptyGalleryLink((CBLinkedText) it.next());
                        if (emptyGalleryLink != null) {
                            listEmptyList.add(emptyGalleryLink);
                        }
                    }
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                return new EmptyGalleryBodyItem(text, accessibility, listEmptyList);
            }
        }
        return null;
    }

    private static final EmptyGalleryLink toEmptyGalleryLink(CBLinkedText cBLinkedText) {
        String navigateTo;
        String text = cBLinkedText.getText();
        if (text == null) {
            return null;
        }
        if (StringsKt.isBlank(text)) {
            text = null;
        }
        if (text == null || (navigateTo = cBLinkedText.getNavigateTo()) == null) {
            return null;
        }
        if (StringsKt.isBlank(navigateTo)) {
            navigateTo = null;
        }
        if (navigateTo == null) {
            return null;
        }
        String type = cBLinkedText.getType();
        NavigationType navigationType = NavigationType.URL;
        if (!Intrinsics.areEqual(type, navigationType.getTypeName())) {
            navigationType = NavigationType.DEEPLINK;
            if (!Intrinsics.areEqual(type, navigationType.getTypeName())) {
                return null;
            }
        }
        return new EmptyGalleryLink(text, navigationType, navigateTo, cBLinkedText.getAnalytics());
    }
}
