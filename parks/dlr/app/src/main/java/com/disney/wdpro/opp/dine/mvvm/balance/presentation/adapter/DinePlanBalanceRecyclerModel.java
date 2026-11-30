package com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter.model.copies.DinePlanBalanceItemModelCopy;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001eB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\fR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0015\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0017\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceRecyclerModel$Builder;", "builder", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceRecyclerModel$Builder;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getIssueCopy", "()Ljava/lang/String;", "getRedeemedCopy", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getViewType", "()I", "iconDrawableRes", "I", "getIconDrawableRes", "title", "Ljava/lang/String;", "getTitle", "balance", "getBalance", "issued", "getIssued", "redeemed", "getRedeemed", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/model/copies/DinePlanBalanceItemModelCopy;", "dinePlanBalanceItemModelCopy", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/model/copies/DinePlanBalanceItemModelCopy;", "getDinePlanBalanceItemModelCopy", "()Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/model/copies/DinePlanBalanceItemModelCopy;", "Builder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDinePlanBalanceRecyclerModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DinePlanBalanceRecyclerModel.kt\ncom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceRecyclerModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,125:1\n1#2:126\n*E\n"})
public final class DinePlanBalanceRecyclerModel implements g {
    public static final int $stable = 0;
    private final int balance;

    @Nullable
    private final DinePlanBalanceItemModelCopy dinePlanBalanceItemModelCopy;
    private final int iconDrawableRes;
    private final int issued;
    private final int redeemed;

    @Nullable
    private final String title;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u0010\u0010\n\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0005J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0005J\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001aR\u001a\u0010\u0004\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceRecyclerModel$Builder;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "iconDrawableRes", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getIconDrawableRes$opp_dine_ui_release", "()I", "setIconDrawableRes$opp_dine_ui_release", "(I)V", "title", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "balance", "getBalance", "setBalance", "issued", "getIssued", "setIssued", "redeemed", "getRedeemed", "setRedeemed", "dinePlanBalanceItemModelCopy", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/model/copies/DinePlanBalanceItemModelCopy;", "getDinePlanBalanceItemModelCopy", "()Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/model/copies/DinePlanBalanceItemModelCopy;", "setDinePlanBalanceItemModelCopy", "(Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/model/copies/DinePlanBalanceItemModelCopy;)V", "build", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        private int balance;

        @Nullable
        private DinePlanBalanceItemModelCopy dinePlanBalanceItemModelCopy;
        private int iconDrawableRes;
        private int issued;
        private int redeemed;

        @Nullable
        private String title;

        @NotNull
        public final Builder balance(int balance) {
            this.balance = balance;
            return this;
        }

        @NotNull
        public final DinePlanBalanceRecyclerModel build() {
            return new DinePlanBalanceRecyclerModel(this, null);
        }

        public final int getBalance() {
            return this.balance;
        }

        @Nullable
        public final DinePlanBalanceItemModelCopy getDinePlanBalanceItemModelCopy() {
            return this.dinePlanBalanceItemModelCopy;
        }

        /* JADX INFO: renamed from: getIconDrawableRes$opp_dine_ui_release, reason: from getter */
        public final int getIconDrawableRes() {
            return this.iconDrawableRes;
        }

        public final int getIssued() {
            return this.issued;
        }

        public final int getRedeemed() {
            return this.redeemed;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final Builder iconDrawableRes(int iconDrawableRes) {
            this.iconDrawableRes = iconDrawableRes;
            return this;
        }

        @NotNull
        public final Builder issued(int issued) {
            this.issued = issued;
            return this;
        }

        @NotNull
        public final Builder redeemed(int redeemed) {
            this.redeemed = redeemed;
            return this;
        }

        public final void setBalance(int i) {
            this.balance = i;
        }

        /* JADX INFO: renamed from: setDinePlanBalanceItemModelCopy, reason: collision with other method in class */
        public final void m36setDinePlanBalanceItemModelCopy(@Nullable DinePlanBalanceItemModelCopy dinePlanBalanceItemModelCopy) {
            this.dinePlanBalanceItemModelCopy = dinePlanBalanceItemModelCopy;
        }

        public final void setIconDrawableRes$opp_dine_ui_release(int i) {
            this.iconDrawableRes = i;
        }

        public final void setIssued(int i) {
            this.issued = i;
        }

        public final void setRedeemed(int i) {
            this.redeemed = i;
        }

        public final void setTitle(@Nullable String str) {
            this.title = str;
        }

        @NotNull
        public final Builder title(@Nullable String title) {
            this.title = title;
            return this;
        }

        @NotNull
        public final Builder setDinePlanBalanceItemModelCopy(@NotNull DinePlanBalanceItemModelCopy dinePlanBalanceItemModelCopy) {
            Intrinsics.checkNotNullParameter(dinePlanBalanceItemModelCopy, "dinePlanBalanceItemModelCopy");
            this.dinePlanBalanceItemModelCopy = dinePlanBalanceItemModelCopy;
            return this;
        }
    }

    public /* synthetic */ DinePlanBalanceRecyclerModel(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public final int getBalance() {
        return this.balance;
    }

    @Nullable
    public final DinePlanBalanceItemModelCopy getDinePlanBalanceItemModelCopy() {
        return this.dinePlanBalanceItemModelCopy;
    }

    public final int getIconDrawableRes() {
        return this.iconDrawableRes;
    }

    @Nullable
    public final String getIssueCopy() {
        Function1<Integer, String> issue;
        DinePlanBalanceItemModelCopy dinePlanBalanceItemModelCopy = this.dinePlanBalanceItemModelCopy;
        if (dinePlanBalanceItemModelCopy == null || (issue = dinePlanBalanceItemModelCopy.getIssue()) == null) {
            return null;
        }
        return (String) issue.invoke(Integer.valueOf(this.issued));
    }

    public final int getIssued() {
        return this.issued;
    }

    public final int getRedeemed() {
        return this.redeemed;
    }

    @Nullable
    public final String getRedeemedCopy() {
        Function1<Integer, String> redeemed;
        DinePlanBalanceItemModelCopy dinePlanBalanceItemModelCopy = this.dinePlanBalanceItemModelCopy;
        if (dinePlanBalanceItemModelCopy == null || (redeemed = dinePlanBalanceItemModelCopy.getRedeemed()) == null) {
            return null;
        }
        return (String) redeemed.invoke(Integer.valueOf(this.redeemed));
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int getViewType() {
        return DinePlanBalanceDA.VIEW_TYPE;
    }

    private DinePlanBalanceRecyclerModel(Builder builder) {
        this.iconDrawableRes = builder.getIconDrawableRes();
        this.title = builder.getTitle();
        this.balance = builder.getBalance();
        this.issued = builder.getIssued();
        this.redeemed = builder.getRedeemed();
        this.dinePlanBalanceItemModelCopy = builder.getDinePlanBalanceItemModelCopy();
    }
}
