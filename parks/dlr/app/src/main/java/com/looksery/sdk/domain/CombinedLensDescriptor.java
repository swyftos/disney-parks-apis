package com.looksery.sdk.domain;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class CombinedLensDescriptor {
    private final List<LensDescriptor> lenses;

    public static final class Builder {
        private final List<LensDescriptor> lenses;

        public CombinedLensDescriptor build() {
            return new CombinedLensDescriptor(this.lenses);
        }

        public Builder withLens(String str, String str2, LensFormat lensFormat, LensConfigurator lensConfigurator) {
            LensDescriptor.Builder builderNewBuilder = LensDescriptor.newBuilder(str, str2, lensFormat);
            if (lensConfigurator != null) {
                lensConfigurator.configureLens(builderNewBuilder);
            }
            this.lenses.add(builderNewBuilder.build());
            return this;
        }

        private Builder() {
            this.lenses = new ArrayList();
        }

        public Builder withLens(String str, String str2, LensConfigurator lensConfigurator) {
            return withLens(str, str2, LensFormat.DIRECTORY, lensConfigurator);
        }

        public Builder withLens(String str, String str2, LensFormat lensFormat) {
            return withLens(str, str2, lensFormat, null);
        }

        public Builder withLens(String str, String str2) {
            return withLens(str, str2, LensFormat.DIRECTORY, null);
        }
    }

    public interface LensConfigurator {
        void configureLens(LensDescriptor.Builder builder);
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public LensDescriptor[] getLenses() {
        return (LensDescriptor[]) this.lenses.toArray(new LensDescriptor[0]);
    }

    private CombinedLensDescriptor(List<LensDescriptor> list) {
        this.lenses = list;
    }
}
