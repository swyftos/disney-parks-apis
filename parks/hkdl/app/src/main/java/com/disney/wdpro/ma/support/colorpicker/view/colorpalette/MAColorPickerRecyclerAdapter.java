package com.disney.wdpro.ma.support.colorpicker.view.colorpalette;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.support.colorpicker.R;
import com.disney.wdpro.ma.support.colorpicker.view.colorpalette.MAColorPickerRecyclerAdapter;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fBE\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u001e\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001bR,\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001a¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAColorPickerRecyclerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAColorPickerRecyclerAdapter$MAColorPickerItemViewHolder;", MMEConstants.EMPTY, "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColorGroup;", "paletteColorGroups", MMEConstants.EMPTY, "sizeOfColorCellInPixels", "colorCellMarginSizeInPixels", "Lkotlin/Function3;", "Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", MMEConstants.EMPTY, "clickListener", "<init>", "(Ljava/util/List;IILkotlin/jvm/functions/Function3;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAColorPickerRecyclerAdapter$MAColorPickerItemViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAColorPickerRecyclerAdapter$MAColorPickerItemViewHolder;I)V", "getItemCount", "()I", "Ljava/util/List;", "I", "Lkotlin/jvm/functions/Function3;", MMEConstants.EMPTY, "items", "MAColorPickerItemViewHolder", "ma-color-picker_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
@SourceDebugExtension({"SMAP\nMAColorPickerRecyclerAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAColorPickerRecyclerAdapter.kt\ncom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAColorPickerRecyclerAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,53:1\n1878#2,3:54\n*S KotlinDebug\n*F\n+ 1 MAColorPickerRecyclerAdapter.kt\ncom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAColorPickerRecyclerAdapter\n*L\n35#1:54,3\n*E\n"})
public final class MAColorPickerRecyclerAdapter extends RecyclerView.h<MAColorPickerItemViewHolder> {
    private final Function3<Integer, MAPaletteColor, Integer, Unit> clickListener;
    private final int colorCellMarginSizeInPixels;
    private final List<MAPaletteColorGroup> items;
    private final List<MAPaletteColorGroup> paletteColorGroups;
    private final int sizeOfColorCellInPixels;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAColorPickerRecyclerAdapter$MAColorPickerItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/LinearLayout;", "containerView", "Landroid/widget/LinearLayout;", "getContainerView", "()Landroid/widget/LinearLayout;", "ma-color-picker_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class MAColorPickerItemViewHolder extends RecyclerView.f0 {
        private final LinearLayout containerView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MAColorPickerItemViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.colorVariantsContainer);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.containerView = (LinearLayout) viewFindViewById;
        }

        public final LinearLayout getContainerView() {
            return this.containerView;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MAColorPickerRecyclerAdapter(List<MAPaletteColorGroup> list, int i, int i2, Function3<? super Integer, ? super MAPaletteColor, ? super Integer, Unit> function3) {
        Intrinsics.checkNotNullParameter(list, "paletteColorGroups");
        Intrinsics.checkNotNullParameter(function3, "clickListener");
        this.paletteColorGroups = list;
        this.sizeOfColorCellInPixels = i;
        this.colorCellMarginSizeInPixels = i2;
        this.clickListener = function3;
        ArrayList arrayList = new ArrayList();
        this.items = arrayList;
        arrayList.addAll(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$0$0(MAColorPickerRecyclerAdapter mAColorPickerRecyclerAdapter, int i, MAPaletteColor mAPaletteColor, int i2, View view) {
        mAColorPickerRecyclerAdapter.clickListener.invoke(Integer.valueOf(i), mAPaletteColor, Integer.valueOf(i2));
    }

    public int getItemCount() {
        return this.paletteColorGroups.size();
    }

    public void onBindViewHolder(MAColorPickerItemViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        MAPaletteColorGroup mAPaletteColorGroup = this.paletteColorGroups.get(position);
        holder.getContainerView().removeAllViews();
        final int i = 0;
        for (Object obj : mAPaletteColorGroup.getColorsGroup()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final MAPaletteColor mAPaletteColor = (MAPaletteColor) obj;
            Context context = ((RecyclerView.f0) holder).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            View mAColorCellView = new MAColorCellView(context, null, 0, mAPaletteColor, i, 6, null);
            int i3 = this.sizeOfColorCellInPixels;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i3, i3);
            layoutParams.setMargins(0, 0, 0, this.colorCellMarginSizeInPixels);
            mAColorCellView.setLayoutParams(layoutParams);
            mAColorCellView.setOnClickListener(new View.OnClickListener() { // from class: ix.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MAColorPickerRecyclerAdapter.onBindViewHolder$lambda$0$0$0(this.a, position, mAPaletteColor, i, view);
                }
            });
            holder.getContainerView().addView(mAColorCellView);
            i = i2;
        }
    }

    public MAColorPickerItemViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MAColorPickerItemViewHolder(ViewExtensionsKt.inflate$default(parent, R.layout.ma_color_palette_item_view, false, 2, null));
    }
}
