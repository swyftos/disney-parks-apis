package com.disney.wdpro.commercecheckout.ui.fragments;

import com.disney.wdpro.commercecheckout.ui.factory.ConfirmationPresenterSection;
import com.google.common.collect.n1;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class ConfirmationConfiguration implements Serializable {
    private boolean hasResetEntryPoint;
    private List<ConfirmationPresenterSection> pendingOrderSections;
    private List<ConfirmationPresenterSection> sections;

    public static class Builder {
        private boolean hasResetEntryPoint;
        private List<ConfirmationPresenterSection> sections = new ArrayList();
        private List<ConfirmationPresenterSection> pendingOrderSections = n1.i();

        public Builder addPendingOrderSection(ConfirmationPresenterSection confirmationPresenterSection) {
            this.pendingOrderSections.add(confirmationPresenterSection);
            return this;
        }

        public Builder addSection(ConfirmationPresenterSection confirmationPresenterSection) {
            this.sections.add(confirmationPresenterSection);
            return this;
        }

        public ConfirmationConfiguration build() {
            return new ConfirmationConfiguration(this);
        }

        public Builder withResetEntryPoint() {
            this.hasResetEntryPoint = true;
            return this;
        }
    }

    public List<ConfirmationPresenterSection> getPendingOrderSections() {
        return this.pendingOrderSections;
    }

    public List<ConfirmationPresenterSection> getSections() {
        return this.sections;
    }

    public boolean hasResetEntryPoint() {
        return this.hasResetEntryPoint;
    }

    private ConfirmationConfiguration(Builder builder) {
        this.hasResetEntryPoint = builder.hasResetEntryPoint;
        this.sections = builder.sections;
        this.pendingOrderSections = builder.pendingOrderSections;
    }
}
