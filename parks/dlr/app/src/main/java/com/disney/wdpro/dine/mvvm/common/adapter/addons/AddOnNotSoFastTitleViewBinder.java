package com.disney.wdpro.dine.mvvm.common.adapter.addons;

import android.widget.TextView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredViewBinder;
import com.disney.wdpro.dine.mvvm.common.view.CacheViewHolder;
import com.disney.wdpro.dine.ui.R;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\n\u000bB\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnNotSoFastTitleViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnNotSoFastTitleViewBinder$Model;", "<init>", "()V", "bind", "", "viewHolder", "Lcom/disney/wdpro/dine/mvvm/common/view/CacheViewHolder;", "recyclerModel", "Model", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddOnNotSoFastTitleViewBinder extends WiredViewBinder<Model> {
    public static final int VIEW_TYPE = 830;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ$\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0010\u0010\tJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnNotSoFastTitleViewBinder$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", "text", "prefix", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnNotSoFastTitleViewBinder$Model;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "getPrefix", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements g {

        @NotNull
        private final String prefix;

        @NotNull
        private final String text;

        public Model(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "text");
            Intrinsics.checkNotNullParameter(str2, "prefix");
            this.text = str;
            this.prefix = str2;
        }

        public static /* synthetic */ Model copy$default(Model model, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = model.text;
            }
            if ((i & 2) != 0) {
                str2 = model.prefix;
            }
            return model.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPrefix() {
            return this.prefix;
        }

        @NotNull
        public final Model copy(@NotNull String text, @NotNull String prefix) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(prefix, "prefix");
            return new Model(text, prefix);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.text, model.text) && Intrinsics.areEqual(this.prefix, model.prefix);
        }

        @NotNull
        public final String getPrefix() {
            return this.prefix;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        @Override // com.disney.wdpro.commons.adapter.g
        public int getViewType() {
            return 830;
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.prefix.hashCode();
        }

        @NotNull
        public String toString() {
            return "Model(text=" + this.text + ", prefix=" + this.prefix + ")";
        }
    }

    @Inject
    public AddOnNotSoFastTitleViewBinder() {
        super(R.layout.dine_ui_add_on_not_so_fast_title_item);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.adapter.WiredViewBinder
    public void bind(@NotNull CacheViewHolder viewHolder, @NotNull Model recyclerModel) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        super.bind(viewHolder, recyclerModel);
        TextView textView = (TextView) viewHolder.findCachedViewById(R.id.dineNotSoFastTitle);
        if (textView != null) {
            textView.setText(recyclerModel.getText());
        }
    }
}
