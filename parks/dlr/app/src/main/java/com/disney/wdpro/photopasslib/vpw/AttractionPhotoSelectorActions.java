package com.disney.wdpro.photopasslib.vpw;

import kotlin.Metadata;
import kotlin.Triple;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPhotoSelectorActions;", "", "navigateToPhotoDetail", "", "data", "Lkotlin/Triple;", "", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "dismissSelectorScreen", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AttractionPhotoSelectorActions {
    void dismissSelectorScreen();

    void navigateToPhotoDetail(@NotNull Triple<Integer, Integer, AttractionPreviewWall> data);
}
