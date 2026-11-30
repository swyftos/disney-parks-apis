package com.disney.wdpro.photopasslib.util.universaladapter;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.disney.wdpro.photopasscommons.ext.ui.universaladapter.a;
import com.disney.wdpro.photopasscommons.ext.ui.universaladapter.b;
import com.disney.wdpro.photopasscommons.ext.ui.universaladapter.c;
import com.disney.wdpro.photopasscommons.ext.ui.universaladapter.e;
import com.disney.wdpro.photopasscommons.ext.ui.universaladapter.f;
import com.disney.wdpro.photopasscommons.ext.ui.universaladapter.j;
import com.disney.wdpro.photopasslib.ui.cells.mediaitemui.MediaItemUICell;
import com.disney.wdpro.photopasslib.ui.cells.missingphotosbanner.MissingPhotosBannerCell;
import com.disney.wdpro.photopasslib.ui.cells.missingphotosbanner.MissingPhotosBannerViewHolder;
import com.disney.wdpro.photopasslib.ui.cells.storybookbanner.GalleryBannerCell;
import com.disney.wdpro.photopasslib.ui.cells.storybookbanner.GalleryBannerViewHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/photopasslib/util/universaladapter/PhotoPassAdapter;", "Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/f;", "Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/b;", "Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/c;", "clickListener", "Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/e;", "cellViewClickListener", "<init>", "(Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/c;Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/e;)V", "Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/j;", "item", "", "getCellTypeItemCount", "(Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/j;)I", "cellType", "position", "", "isCellTypeAtPosition", "(II)Z", "Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "onViewAttachedToWindow", "(Landroidx/recyclerview/widget/RecyclerView$g0;)V", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassAdapter.kt\ncom/disney/wdpro/photopasslib/util/universaladapter/PhotoPassAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,51:1\n774#2:52\n865#2,2:53\n1#3:55\n*S KotlinDebug\n*F\n+ 1 PhotoPassAdapter.kt\ncom/disney/wdpro/photopasslib/util/universaladapter/PhotoPassAdapter\n*L\n31#1:52\n31#1:53,2\n*E\n"})
public final class PhotoPassAdapter extends f implements b {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoPassAdapter(@NotNull c cVar, @NotNull e eVar) {
        super(new a[]{MediaItemUICell.INSTANCE, MissingPhotosBannerCell.INSTANCE, GalleryBannerCell.INSTANCE});
        Intrinsics.checkNotNullParameter(cVar, "clickListener");
        Intrinsics.checkNotNullParameter(eVar, "cellViewClickListener");
        super.setListeners(cVar, this, eVar);
    }

    public int getCellTypeItemCount(@NotNull j item) {
        Intrinsics.checkNotNullParameter(item, "item");
        List currentList = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : currentList) {
            if (getCellTypes().b((j) obj).type() == getCellTypes().b(item).type()) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    public boolean isCellTypeAtPosition(int cellType, int position) {
        List currentList = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        j jVar = (j) CollectionsKt.getOrNull(currentList, position);
        return jVar != null && getCellTypes().b(jVar).type() == cellType;
    }

    public void onBindViewHolder(@NotNull RecyclerView.g0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onBindViewHolder(holder, position);
    }

    public void onViewAttachedToWindow(@NotNull RecyclerView.g0 holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super/*androidx.recyclerview.widget.RecyclerView.h*/.onViewAttachedToWindow(holder);
        StaggeredGridLayoutManager.c layoutParams = holder.itemView.getLayoutParams();
        StaggeredGridLayoutManager.c cVar = layoutParams instanceof StaggeredGridLayoutManager.c ? layoutParams : null;
        if (cVar == null) {
            return;
        }
        if ((holder instanceof MissingPhotosBannerViewHolder) || (holder instanceof GalleryBannerViewHolder)) {
            cVar.h(true);
        }
    }
}
