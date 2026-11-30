package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001:\u0001 B'\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0012\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u001d\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001c¨\u0006!"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/ReceiptModifierComboMealRecyclerModel;", "Lcom/disney/wdpro/fnb/commons/adapter/b;", OppStringUtils.EMPTY_STRING, "id", "title", OppStringUtils.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/ReceiptModifierRecyclerModel;", "receiptModifierRecyclerModels", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "Lcom/disney/wdpro/opp/dine/ui/model/ReceiptModifierComboMealRecyclerModel$Builder;", "builder", "(Lcom/disney/wdpro/opp/dine/ui/model/ReceiptModifierComboMealRecyclerModel$Builder;)V", OppStringUtils.EMPTY_STRING, "getViewType", "()I", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getReceiptModifierRecyclerModels", "()Ljava/util/List;", "positionAccessibility", "Ljava/lang/Integer;", "getPositionAccessibility", "()Ljava/lang/Integer;", "setPositionAccessibility", "(Ljava/lang/Integer;)V", "totalItemsAccessibility", "getTotalItemsAccessibility", "setTotalItemsAccessibility", "Builder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReceiptModifierComboMealRecyclerModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReceiptModifierComboMealRecyclerModel.kt\ncom/disney/wdpro/opp/dine/ui/model/ReceiptModifierComboMealRecyclerModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n1#2:42\n*E\n"})
public final class ReceiptModifierComboMealRecyclerModel extends com.disney.wdpro.fnb.commons.adapter.b {
    public static final int $stable = 8;

    @NotNull
    private final String id;

    @Nullable
    private Integer positionAccessibility;

    @NotNull
    private final List<ReceiptModifierRecyclerModel> receiptModifierRecyclerModels;

    @NotNull
    private final String title;

    @Nullable
    private Integer totalItemsAccessibility;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0007J\u0006\u0010\u0011\u001a\u00020\u0012R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/ReceiptModifierComboMealRecyclerModel$Builder;", OppStringUtils.EMPTY_STRING, "id", OppStringUtils.EMPTY_STRING, "title", "receiptModifierRecyclerModels", OppStringUtils.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/ReceiptModifierRecyclerModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId$opp_dine_ui_release", "()Ljava/lang/String;", "getTitle$opp_dine_ui_release", "getReceiptModifierRecyclerModels$opp_dine_ui_release", "()Ljava/util/List;", "addModifier", "modifier", "build", "Lcom/disney/wdpro/opp/dine/ui/model/ReceiptModifierComboMealRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;

        @NotNull
        private final String id;

        @NotNull
        private final List<ReceiptModifierRecyclerModel> receiptModifierRecyclerModels;

        @NotNull
        private final String title;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Builder(@NotNull String str, @NotNull String str2) {
            this(str, str2, null, 4, null);
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(str2, "title");
        }

        @NotNull
        public final Builder addModifier(@NotNull ReceiptModifierRecyclerModel modifier) {
            Intrinsics.checkNotNullParameter(modifier, "modifier");
            this.receiptModifierRecyclerModels.add(modifier);
            return this;
        }

        @NotNull
        public final ReceiptModifierComboMealRecyclerModel build() {
            return new ReceiptModifierComboMealRecyclerModel(this, null);
        }

        @NotNull
        /* JADX INFO: renamed from: getId$opp_dine_ui_release, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final List<ReceiptModifierRecyclerModel> getReceiptModifierRecyclerModels$opp_dine_ui_release() {
            return this.receiptModifierRecyclerModels;
        }

        @NotNull
        /* JADX INFO: renamed from: getTitle$opp_dine_ui_release, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @JvmOverloads
        public Builder(@NotNull String str, @NotNull String str2, @NotNull List<ReceiptModifierRecyclerModel> list) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(str2, "title");
            Intrinsics.checkNotNullParameter(list, "receiptModifierRecyclerModels");
            this.id = str;
            this.title = str2;
            this.receiptModifierRecyclerModels = list;
        }

        public /* synthetic */ Builder(String str, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? new ArrayList() : list);
        }
    }

    public /* synthetic */ ReceiptModifierComboMealRecyclerModel(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final Integer getPositionAccessibility() {
        return this.positionAccessibility;
    }

    @NotNull
    public final List<ReceiptModifierRecyclerModel> getReceiptModifierRecyclerModels() {
        return this.receiptModifierRecyclerModels;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final Integer getTotalItemsAccessibility() {
        return this.totalItemsAccessibility;
    }

    public int getViewType() {
        return 2013;
    }

    public final void setPositionAccessibility(@Nullable Integer num) {
        this.positionAccessibility = num;
    }

    public final void setTotalItemsAccessibility(@Nullable Integer num) {
        this.totalItemsAccessibility = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ReceiptModifierComboMealRecyclerModel(String str, String str2, List<? extends ReceiptModifierRecyclerModel> list) {
        super(false, 1, (DefaultConstructorMarker) null);
        this.id = str;
        this.title = str2;
        this.receiptModifierRecyclerModels = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private ReceiptModifierComboMealRecyclerModel(Builder builder) {
        String id = builder.getId();
        String title = builder.getTitle();
        List<ReceiptModifierRecyclerModel> receiptModifierRecyclerModels$opp_dine_ui_release = builder.getReceiptModifierRecyclerModels$opp_dine_ui_release();
        CollectionsKt.sort(receiptModifierRecyclerModels$opp_dine_ui_release);
        Unit unit = Unit.INSTANCE;
        this(id, title, CollectionsKt.toList(receiptModifierRecyclerModels$opp_dine_ui_release));
    }
}
