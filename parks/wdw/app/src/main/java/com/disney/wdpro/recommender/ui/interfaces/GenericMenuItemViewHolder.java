package com.disney.wdpro.recommender.ui.interfaces;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/interfaces/GenericMenuItemViewHolder;", "", "menuItemTitle", "Landroid/widget/TextView;", "getMenuItemTitle", "()Landroid/widget/TextView;", "menuItemButton", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getMenuItemButton", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "menuItemImage", "Landroid/widget/ImageView;", "getMenuItemImage", "()Landroid/widget/ImageView;", "menuItemCheckMark", "getMenuItemCheckMark", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface GenericMenuItemViewHolder {
    @NotNull
    ConstraintLayout getMenuItemButton();

    @NotNull
    TextView getMenuItemCheckMark();

    @NotNull
    ImageView getMenuItemImage();

    @NotNull
    TextView getMenuItemTitle();
}
