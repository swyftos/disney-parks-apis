package com.disney.wdpro.dinecheckin.walkup.search.detail.model;

import com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultDA;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/detail/model/WalkUpRestaurantDetailState;", "", "<init>", "()V", "Initialized", "JoinWalkUpListSelected", "Lcom/disney/wdpro/dinecheckin/walkup/search/detail/model/WalkUpRestaurantDetailState$Initialized;", "Lcom/disney/wdpro/dinecheckin/walkup/search/detail/model/WalkUpRestaurantDetailState$JoinWalkUpListSelected;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class WalkUpRestaurantDetailState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/detail/model/WalkUpRestaurantDetailState$Initialized;", "Lcom/disney/wdpro/dinecheckin/walkup/search/detail/model/WalkUpRestaurantDetailState;", "item", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "waitTimeValue", "", "waitTimeDescription", "partySizeDescription", "tooFarText", "tooFarTextAccessibility", "unavailableText", "unavailableTextAccessibility", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getItem", "()Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "getWaitTimeValue", "()Ljava/lang/String;", "getWaitTimeDescription", "getPartySizeDescription", "getTooFarText", "getTooFarTextAccessibility", "getUnavailableText", "getUnavailableTextAccessibility", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Initialized extends WalkUpRestaurantDetailState {
        public static final int $stable = 8;

        @NotNull
        private final WalkUpSearchResultDA.Model item;

        @Nullable
        private final String partySizeDescription;

        @NotNull
        private final String tooFarText;

        @NotNull
        private final String tooFarTextAccessibility;

        @NotNull
        private final String unavailableText;

        @NotNull
        private final String unavailableTextAccessibility;

        @Nullable
        private final String waitTimeDescription;

        @Nullable
        private final String waitTimeValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initialized(@NotNull WalkUpSearchResultDA.Model model, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7) {
            super(null);
            Intrinsics.checkNotNullParameter(model, "item");
            Intrinsics.checkNotNullParameter(str4, "tooFarText");
            Intrinsics.checkNotNullParameter(str5, "tooFarTextAccessibility");
            Intrinsics.checkNotNullParameter(str6, "unavailableText");
            Intrinsics.checkNotNullParameter(str7, "unavailableTextAccessibility");
            this.item = model;
            this.waitTimeValue = str;
            this.waitTimeDescription = str2;
            this.partySizeDescription = str3;
            this.tooFarText = str4;
            this.tooFarTextAccessibility = str5;
            this.unavailableText = str6;
            this.unavailableTextAccessibility = str7;
        }

        @NotNull
        public final WalkUpSearchResultDA.Model getItem() {
            return this.item;
        }

        @Nullable
        public final String getPartySizeDescription() {
            return this.partySizeDescription;
        }

        @NotNull
        public final String getTooFarText() {
            return this.tooFarText;
        }

        @NotNull
        public final String getTooFarTextAccessibility() {
            return this.tooFarTextAccessibility;
        }

        @NotNull
        public final String getUnavailableText() {
            return this.unavailableText;
        }

        @NotNull
        public final String getUnavailableTextAccessibility() {
            return this.unavailableTextAccessibility;
        }

        @Nullable
        public final String getWaitTimeDescription() {
            return this.waitTimeDescription;
        }

        @Nullable
        public final String getWaitTimeValue() {
            return this.waitTimeValue;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/detail/model/WalkUpRestaurantDetailState$JoinWalkUpListSelected;", "Lcom/disney/wdpro/dinecheckin/walkup/search/detail/model/WalkUpRestaurantDetailState;", "item", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;)V", "getItem", "()Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class JoinWalkUpListSelected extends WalkUpRestaurantDetailState {
        public static final int $stable = 8;

        @NotNull
        private final WalkUpSearchResultDA.Model item;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JoinWalkUpListSelected(@NotNull WalkUpSearchResultDA.Model model) {
            super(null);
            Intrinsics.checkNotNullParameter(model, "item");
            this.item = model;
        }

        @NotNull
        public final WalkUpSearchResultDA.Model getItem() {
            return this.item;
        }
    }

    public /* synthetic */ WalkUpRestaurantDetailState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private WalkUpRestaurantDetailState() {
    }
}
