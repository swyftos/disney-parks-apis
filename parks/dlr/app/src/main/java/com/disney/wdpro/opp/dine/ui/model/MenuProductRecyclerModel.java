package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuProductCopyModel;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class MenuProductRecyclerModel extends MenuProductBaseRecyclerModel {
    private final MenuProductCopyModel copyModel;
    private final String description;
    private final boolean isDinePlanSnack;

    public static class Builder extends MenuProductBaseRecyclerModel.Builder<Builder> {
        private MenuProductCopyModel copyModel;
        private String description;
        private boolean isDinePlanSnack;

        public MenuProductRecyclerModel build() {
            return new MenuProductRecyclerModel(this);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.disney.wdpro.opp.dine.ui.model.MenuProductBaseRecyclerModel.Builder
        public Builder getClassReference() {
            return this;
        }

        public Builder setDescription(String str) {
            this.description = str;
            return this;
        }

        public Builder setDinePlanSnack(boolean z) {
            this.isDinePlanSnack = z;
            return this;
        }

        public Builder setMenuProductCopyModel(MenuProductCopyModel menuProductCopyModel) {
            this.copyModel = menuProductCopyModel;
            return this;
        }
    }

    public MenuProductCopyModel getCopyModel() {
        return this.copyModel;
    }

    public String getDescription() {
        return this.description;
    }

    @Override // com.disney.wdpro.opp.dine.ui.model.MenuProductBaseRecyclerModel
    public int getViewType() {
        return 100;
    }

    public boolean isDinePlanSnack() {
        return this.isDinePlanSnack;
    }

    private MenuProductRecyclerModel(Builder builder) {
        super(builder);
        this.description = builder.description;
        this.isDinePlanSnack = builder.isDinePlanSnack;
        this.copyModel = builder.copyModel;
    }
}
