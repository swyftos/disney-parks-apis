package com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector.pager;

import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.dto.ParkReservationModuleDTO;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import gw.HawkeyeGuestSelectorItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tu.i;
import tu.j;
import tu.l;
import tu.n;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\n2\n\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0019R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/pager/c;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/pager/c$a;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "", "Lgw/a;", "guestItems", "", "setItems", "(Ljava/util/List;)V", "", "getItemCount", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", "d0", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/pager/c$a;", "holder", "position", "c0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/pager/c$a;I)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Ljava/util/List;", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c extends RecyclerView.h<a> {
    public static final int $stable = 8;

    @NotNull
    private List<HawkeyeGuestSelectorItem> guestItems;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/pager/c$a;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/pager/c;Landroid/view/ViewGroup;)V", "Landroid/graphics/drawable/ShapeDrawable;", "d", "()Landroid/graphics/drawable/ShapeDrawable;", "Lgw/a;", ParkReservationModuleDTO.GUEST_KEY, "", "c", "(Lgw/a;)V", "shapeDrawable", "Landroid/graphics/drawable/ShapeDrawable;", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "guestAvatarAssetView", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "Landroid/view/View;", "guestColorStripView", "Landroid/view/View;", "Landroid/widget/TextView;", "guestNameTextView", "Landroid/widget/TextView;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a extends RecyclerView.g0 {

        @Nullable
        private MAAssetView guestAvatarAssetView;

        @Nullable
        private View guestColorStripView;

        @Nullable
        private TextView guestNameTextView;

        @NotNull
        private final ShapeDrawable shapeDrawable;
        final /* synthetic */ c this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull c cVar, ViewGroup viewGroup) {
            super(ViewExtensionsKt.inflate$default(viewGroup, n.hawkeye_item_manage_screen_guest, false, 2, (Object) null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = cVar;
            this.guestAvatarAssetView = ((RecyclerView.g0) this).itemView.findViewById(l.guestAvatarAssetView);
            this.guestColorStripView = ((RecyclerView.g0) this).itemView.findViewById(l.guestColorStripView);
            this.guestNameTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(l.guestNameTextView);
            MAAssetView mAAssetView = this.guestAvatarAssetView;
            if (mAAssetView != null) {
                mAAssetView.configure(new MAAssetView.MAAssetViewConfig(cVar.rendererFactory, new MADrawable.MADrawableRes(j.avatar_placeholder), (MADrawableFactoryProvider) null, 4, (DefaultConstructorMarker) null));
            }
            ShapeDrawable shapeDrawableD = d();
            this.shapeDrawable = shapeDrawableD;
            View view = this.guestColorStripView;
            if (view != null) {
                view.setBackground(shapeDrawableD);
            }
        }

        private final ShapeDrawable d() {
            float dimension = ((RecyclerView.g0) this).itemView.getResources().getDimension(i.hawkeye_card_corner_radius);
            return new ShapeDrawable(new RoundRectShape(new float[]{dimension, dimension, dimension, dimension, dimension, dimension, dimension, dimension}, null, null));
        }

        public final void c(@NotNull HawkeyeGuestSelectorItem guest) {
            Intrinsics.checkNotNullParameter(guest, ParkReservationModuleDTO.GUEST_KEY);
            this.shapeDrawable.getPaint().setColor(-1);
            if (guest.getAvatar() != null) {
                MAAssetView mAAssetView = this.guestAvatarAssetView;
                if (mAAssetView != null) {
                    mAAssetView.setVisibility(0);
                }
                MAAssetView mAAssetView2 = this.guestAvatarAssetView;
                if (mAAssetView2 != null) {
                    mAAssetView2.drawAsset(guest.getAvatar());
                }
            } else {
                MAAssetView mAAssetView3 = this.guestAvatarAssetView;
                if (mAAssetView3 != null) {
                    mAAssetView3.setVisibility(8);
                }
            }
            TextView textView = this.guestNameTextView;
            if (textView != null) {
                textView.setText(guest.getName().getText());
            }
        }
    }

    public c(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.guestItems = CollectionsKt.emptyList();
    }

    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull a holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.c(this.guestItems.get(position));
    }

    @NotNull
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new a(this, parent);
    }

    public int getItemCount() {
        return this.guestItems.size();
    }

    public final void setItems(@NotNull List<HawkeyeGuestSelectorItem> guestItems) {
        Intrinsics.checkNotNullParameter(guestItems, "guestItems");
        this.guestItems = guestItems;
        notifyDataSetChanged();
    }
}
