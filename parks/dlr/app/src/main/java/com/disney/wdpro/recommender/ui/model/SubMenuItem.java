package com.disney.wdpro.recommender.ui.model;

import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.ui.utils.SubMenuType;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.Action;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0010\u001a\u00020\u0007J\u0006\u0010\u0011\u001a\u00020\u0007J\b\u0010\u0012\u001a\u0004\u0018\u00010\nJ\b\u0010\u0013\u001a\u0004\u0018\u00010\fJ\b\u0010\u0014\u001a\u0004\u0018\u00010\u000eJ\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/recommender/ui/model/SubMenuItem;", "", "builder", "Lcom/disney/wdpro/recommender/ui/model/SubMenuItem$Builder;", "<init>", "(Lcom/disney/wdpro/recommender/ui/model/SubMenuItem$Builder;)V", "icon", "", ServicesConstants.NAME, "type", "Lcom/disney/wdpro/recommender/ui/utils/SubMenuType;", "clickAction", "Lcom/disney/wdpro/support/dashboard/Action;", "selectedItem", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "deeplink", "getIcon", "getName", "getType", "getClickAction", "getSelectedItem", "getDeeplink", "Builder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class SubMenuItem {
    public static final int $stable = 8;

    @Nullable
    private Action clickAction;

    @Nullable
    private String deeplink;

    @NotNull
    private String icon;

    @NotNull
    private String name;

    @Nullable
    private UIRecommenderItem selectedItem;

    @Nullable
    private SubMenuType type;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\"\u001a\u00020\u0000J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u0013\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0010\u0010\u0019\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u0010\u0010\u001f\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005J\u0006\u0010#\u001a\u00020$R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\t¨\u0006%"}, d2 = {"Lcom/disney/wdpro/recommender/ui/model/SubMenuItem$Builder;", "", "<init>", "()V", "icon", "", "getIcon", "()Ljava/lang/String;", "setIcon", "(Ljava/lang/String;)V", ServicesConstants.NAME, "getName", "setName", "type", "Lcom/disney/wdpro/recommender/ui/utils/SubMenuType;", "getType", "()Lcom/disney/wdpro/recommender/ui/utils/SubMenuType;", "setType", "(Lcom/disney/wdpro/recommender/ui/utils/SubMenuType;)V", "clickAction", "Lcom/disney/wdpro/support/dashboard/Action;", "getClickAction", "()Lcom/disney/wdpro/support/dashboard/Action;", "setClickAction", "(Lcom/disney/wdpro/support/dashboard/Action;)V", "selectedItem", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "getSelectedItem", "()Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "setSelectedItem", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)V", "deeplink", "getDeeplink", "setDeeplink", "self", "build", "Lcom/disney/wdpro/recommender/ui/model/SubMenuItem;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;

        @Nullable
        private Action clickAction;

        @Nullable
        private String deeplink;

        @NotNull
        private String icon = "";

        @NotNull
        private String name = "";

        @Nullable
        private UIRecommenderItem selectedItem;

        @Nullable
        private SubMenuType type;

        @NotNull
        public final SubMenuItem build() {
            return new SubMenuItem(this);
        }

        @NotNull
        public final Builder clickAction(@Nullable Action clickAction) {
            this.clickAction = clickAction;
            return this;
        }

        @NotNull
        public final Builder deeplink(@Nullable String deeplink) {
            this.deeplink = deeplink;
            return this;
        }

        @Nullable
        public final Action getClickAction() {
            return this.clickAction;
        }

        @Nullable
        public final String getDeeplink() {
            return this.deeplink;
        }

        @NotNull
        public final String getIcon() {
            return this.icon;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @Nullable
        public final UIRecommenderItem getSelectedItem() {
            return this.selectedItem;
        }

        @Nullable
        public final SubMenuType getType() {
            return this.type;
        }

        @NotNull
        public final Builder icon(@NotNull String icon) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.icon = icon;
            return this;
        }

        @NotNull
        public final Builder name(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, ServicesConstants.NAME);
            this.name = name;
            return this;
        }

        @NotNull
        public final Builder selectedItem(@Nullable UIRecommenderItem selectedItem) {
            this.selectedItem = selectedItem;
            return this;
        }

        @NotNull
        public final Builder self() {
            return this;
        }

        public final void setClickAction(@Nullable Action action) {
            this.clickAction = action;
        }

        public final void setDeeplink(@Nullable String str) {
            this.deeplink = str;
        }

        public final void setIcon(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.icon = str;
        }

        public final void setName(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.name = str;
        }

        public final void setSelectedItem(@Nullable UIRecommenderItem uIRecommenderItem) {
            this.selectedItem = uIRecommenderItem;
        }

        public final void setType(@Nullable SubMenuType subMenuType) {
            this.type = subMenuType;
        }

        @NotNull
        public final Builder type(@NotNull SubMenuType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
            return this;
        }
    }

    public SubMenuItem(@NotNull Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.icon = builder.getIcon();
        this.name = builder.getName();
        this.type = builder.getType();
        this.clickAction = builder.getClickAction();
        this.selectedItem = builder.getSelectedItem();
        this.deeplink = builder.getDeeplink();
    }

    @Nullable
    public final Action getClickAction() {
        return this.clickAction;
    }

    @Nullable
    public final String getDeeplink() {
        return this.deeplink;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final UIRecommenderItem getSelectedItem() {
        return this.selectedItem;
    }

    @Nullable
    public final SubMenuType getType() {
        return this.type;
    }
}
