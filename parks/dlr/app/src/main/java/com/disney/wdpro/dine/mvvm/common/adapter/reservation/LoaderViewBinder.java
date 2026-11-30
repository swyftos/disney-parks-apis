package com.disney.wdpro.dine.mvvm.common.adapter.reservation;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredViewBinder;
import com.disney.wdpro.dine.mvvm.common.view.CacheViewHolder;
import com.disney.wdpro.dine.ui.R;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\n\u000bB\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder$LoaderRecyclerModel;", "<init>", "()V", "bind", "", "viewHolder", "Lcom/disney/wdpro/dine/mvvm/common/view/CacheViewHolder;", "recyclerModel", "Companion", "LoaderRecyclerModel", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LoaderViewBinder extends WiredViewBinder<LoaderRecyclerModel> {
    public static final int VIEW_TYPE = 505;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\u0013\b\u0016\u0012\b\b\u0003\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ.\u0010\u000f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000bJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder$LoaderRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "topMargin", "bottomMargin", "height", "<init>", "(III)V", "margins", "(I)V", "getViewType", "()I", "component1", "component2", "component3", "copy", "(III)Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder$LoaderRecyclerModel;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getTopMargin", "getBottomMargin", "getHeight", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LoaderRecyclerModel implements g {
        private final int bottomMargin;
        private final int height;
        private final int topMargin;

        public LoaderRecyclerModel() {
            this(0, 0, 0, 7, null);
        }

        public static /* synthetic */ LoaderRecyclerModel copy$default(LoaderRecyclerModel loaderRecyclerModel, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = loaderRecyclerModel.topMargin;
            }
            if ((i4 & 2) != 0) {
                i2 = loaderRecyclerModel.bottomMargin;
            }
            if ((i4 & 4) != 0) {
                i3 = loaderRecyclerModel.height;
            }
            return loaderRecyclerModel.copy(i, i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTopMargin() {
            return this.topMargin;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getBottomMargin() {
            return this.bottomMargin;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        @NotNull
        public final LoaderRecyclerModel copy(int topMargin, int bottomMargin, int height) {
            return new LoaderRecyclerModel(topMargin, bottomMargin, height);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoaderRecyclerModel)) {
                return false;
            }
            LoaderRecyclerModel loaderRecyclerModel = (LoaderRecyclerModel) other;
            return this.topMargin == loaderRecyclerModel.topMargin && this.bottomMargin == loaderRecyclerModel.bottomMargin && this.height == loaderRecyclerModel.height;
        }

        public final int getBottomMargin() {
            return this.bottomMargin;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getTopMargin() {
            return this.topMargin;
        }

        @Override // com.disney.wdpro.commons.adapter.g
        public int getViewType() {
            return 505;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.topMargin) * 31) + Integer.hashCode(this.bottomMargin)) * 31) + Integer.hashCode(this.height);
        }

        @NotNull
        public String toString() {
            return "LoaderRecyclerModel(topMargin=" + this.topMargin + ", bottomMargin=" + this.bottomMargin + ", height=" + this.height + ")";
        }

        public LoaderRecyclerModel(int i, int i2, int i3) {
            this.topMargin = i;
            this.bottomMargin = i2;
            this.height = i3;
        }

        public /* synthetic */ LoaderRecyclerModel(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? -2 : i3);
        }

        public LoaderRecyclerModel(int i) {
            this(i, i, 0, 4, null);
        }

        public /* synthetic */ LoaderRecyclerModel(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0 : i);
        }
    }

    @Inject
    public LoaderViewBinder() {
        super(R.layout.dine_ui_layout_loader_da);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.adapter.WiredViewBinder
    public void bind(@NotNull CacheViewHolder viewHolder, @NotNull LoaderRecyclerModel recyclerModel) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        super.bind(viewHolder, recyclerModel);
        ViewGroup.LayoutParams layoutParams = ((RecyclerView.g0) viewHolder).itemView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = recyclerModel.getTopMargin();
            marginLayoutParams.bottomMargin = recyclerModel.getBottomMargin();
            marginLayoutParams.height = recyclerModel.getHeight();
        }
    }
}
