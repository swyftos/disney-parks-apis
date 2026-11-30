package com.disney.wdpro.photopasslib.vpw;

import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH&¢\u0006\u0004\b\r\u0010\f¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallActions;", "", "Lcom/disney/wdpro/commons/f;", "attractionPreviewWallFragment", "Lkotlin/Pair;", "", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "clickedAttraction", "", "navigateToAttractionPreviewWallPhotos", "(Lcom/disney/wdpro/commons/f;Lkotlin/Pair;)V", "navigateToGallery", "()V", "navigateBack", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AttractionPreviewWallActions {
    void navigateBack();

    void navigateToAttractionPreviewWallPhotos(@NotNull com.disney.wdpro.commons.f attractionPreviewWallFragment, @NotNull Pair<Integer, AttractionPreviewWall> clickedAttraction);

    void navigateToGallery();
}
