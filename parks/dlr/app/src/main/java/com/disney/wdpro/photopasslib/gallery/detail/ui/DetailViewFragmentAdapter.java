package com.disney.wdpro.photopasslib.gallery.detail.ui;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.photopasslib.domain.EntitlementUI;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaItemUI;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/DetailViewFragmentAdapter;", "Landroidx/viewpager2/adapter/a;", "Landroidx/fragment/app/r;", "fragmentActivity", "", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;", "mediaItems", "Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", PhotoPassDetailViewActivity.KEY_ENTITLEMENTS, "<init>", "(Landroidx/fragment/app/r;Ljava/util/List;Ljava/util/List;)V", "", "position", "Landroidx/fragment/app/Fragment;", "createFragment", "(I)Landroidx/fragment/app/Fragment;", "getItemCount", "()I", "Ljava/util/List;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDetailViewFragmentAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailViewFragmentAdapter.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/DetailViewFragmentAdapter\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,29:1\n37#2,2:30\n*S KotlinDebug\n*F\n+ 1 DetailViewFragmentAdapter.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/DetailViewFragmentAdapter\n*L\n23#1:30,2\n*E\n"})
public final class DetailViewFragmentAdapter extends androidx.viewpager2.adapter.a {
    public static final int $stable = 8;

    @NotNull
    private List<EntitlementUI> entitlements;

    @NotNull
    private List<MediaItemUI> mediaItems;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailViewFragmentAdapter(@NotNull androidx.fragment.app.r rVar, @NotNull List<MediaItemUI> list, @NotNull List<EntitlementUI> list2) {
        super(rVar);
        Intrinsics.checkNotNullParameter(rVar, "fragmentActivity");
        Intrinsics.checkNotNullParameter(list, "mediaItems");
        Intrinsics.checkNotNullParameter(list2, PhotoPassDetailViewActivity.KEY_ENTITLEMENTS);
        this.mediaItems = list;
        this.entitlements = list2;
    }

    @NotNull
    public Fragment createFragment(int position) {
        Bundle bundle = new Bundle();
        bundle.putInt(PhotoPassDetailViewActivity.KEY_MEDIA_LIST_SIZE, this.mediaItems.size());
        bundle.putInt(PhotoPassDetailViewActivity.KEY_CURRENT_ITEM_POSITION, position);
        bundle.putParcelable(PhotoPassDetailViewActivity.KEY_MEDIA_ITEM, this.mediaItems.get(position));
        bundle.putParcelableArray(PhotoPassDetailViewActivity.KEY_ENTITLEMENTS, (Parcelable[]) this.entitlements.toArray(new EntitlementUI[0]));
        return PhotoPassDetailFragment.INSTANCE.newInstance(bundle);
    }

    public int getItemCount() {
        return this.mediaItems.size();
    }

    public /* synthetic */ DetailViewFragmentAdapter(androidx.fragment.app.r rVar, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(rVar, (i & 2) != 0 ? CollectionsKt.emptyList() : list, list2);
    }
}
