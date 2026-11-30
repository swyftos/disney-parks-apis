package com.disney.wdpro.recommender.core;

import com.disney.wdpro.recommender.core.interfaces.RecommenderNavigationConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/recommender/core/RecommenderConfiguration;", "", "builder", "Lcom/disney/wdpro/recommender/core/RecommenderConfiguration$Builder;", "<init>", "(Lcom/disney/wdpro/recommender/core/RecommenderConfiguration$Builder;)V", "recommenderNavigationConfig", "Lcom/disney/wdpro/recommender/core/interfaces/RecommenderNavigationConfig;", "getRecommenderNavigationConfig", "()Lcom/disney/wdpro/recommender/core/interfaces/RecommenderNavigationConfig;", "setRecommenderNavigationConfig", "(Lcom/disney/wdpro/recommender/core/interfaces/RecommenderNavigationConfig;)V", "Builder", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderConfiguration {
    public static final int $stable = 8;

    @NotNull
    private RecommenderNavigationConfig recommenderNavigationConfig;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u0000J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0005J\u0006\u0010\f\u001a\u00020\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/recommender/core/RecommenderConfiguration$Builder;", "", "<init>", "()V", "recommenderNavigationConfig", "Lcom/disney/wdpro/recommender/core/interfaces/RecommenderNavigationConfig;", "getRecommenderNavigationConfig", "()Lcom/disney/wdpro/recommender/core/interfaces/RecommenderNavigationConfig;", "setRecommenderNavigationConfig", "(Lcom/disney/wdpro/recommender/core/interfaces/RecommenderNavigationConfig;)V", "self", "navConfig", "build", "Lcom/disney/wdpro/recommender/core/RecommenderConfiguration;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        public RecommenderNavigationConfig recommenderNavigationConfig;

        @NotNull
        public final RecommenderConfiguration build() {
            return new RecommenderConfiguration(this);
        }

        @NotNull
        public final RecommenderNavigationConfig getRecommenderNavigationConfig() {
            RecommenderNavigationConfig recommenderNavigationConfig = this.recommenderNavigationConfig;
            if (recommenderNavigationConfig != null) {
                return recommenderNavigationConfig;
            }
            Intrinsics.throwUninitializedPropertyAccessException("recommenderNavigationConfig");
            return null;
        }

        @NotNull
        public final Builder recommenderNavigationConfig(@NotNull RecommenderNavigationConfig navConfig) {
            Intrinsics.checkNotNullParameter(navConfig, "navConfig");
            setRecommenderNavigationConfig(navConfig);
            return this;
        }

        @NotNull
        public final Builder self() {
            return this;
        }

        public final void setRecommenderNavigationConfig(@NotNull RecommenderNavigationConfig recommenderNavigationConfig) {
            Intrinsics.checkNotNullParameter(recommenderNavigationConfig, "<set-?>");
            this.recommenderNavigationConfig = recommenderNavigationConfig;
        }
    }

    public RecommenderConfiguration(@NotNull Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.recommenderNavigationConfig = builder.getRecommenderNavigationConfig();
    }

    @NotNull
    public final RecommenderNavigationConfig getRecommenderNavigationConfig() {
        return this.recommenderNavigationConfig;
    }

    public final void setRecommenderNavigationConfig(@NotNull RecommenderNavigationConfig recommenderNavigationConfig) {
        Intrinsics.checkNotNullParameter(recommenderNavigationConfig, "<set-?>");
        this.recommenderNavigationConfig = recommenderNavigationConfig;
    }
}
