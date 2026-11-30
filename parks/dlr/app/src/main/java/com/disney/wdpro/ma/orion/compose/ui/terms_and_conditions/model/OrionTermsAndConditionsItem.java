package com.disney.wdpro.ma.orion.compose.ui.terms_and_conditions.model;

import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.orion.compose.ui.confirm.MAConfirmationImageLottieModel;
import com.disney.wdpro.ma.orion.compose.ui.confirm.MAOrderConfirmationProductDisplayData;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/model/OrionTermsAndConditionsItem;", "", "ImageLottie", "OrderItem", "Divider", "Spacer", "Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/model/OrionTermsAndConditionsItem$Divider;", "Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/model/OrionTermsAndConditionsItem$ImageLottie;", "Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/model/OrionTermsAndConditionsItem$OrderItem;", "Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/model/OrionTermsAndConditionsItem$Spacer;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionTermsAndConditionsItem {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/model/OrionTermsAndConditionsItem$Divider;", "Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/model/OrionTermsAndConditionsItem;", "padding", "Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;", "<init>", "(Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;)V", "getPadding", "()Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Divider implements OrionTermsAndConditionsItem {
        public static final int $stable = MAPadding.$stable;

        @NotNull
        private final MAPadding padding;

        /* JADX WARN: Illegal instructions before constructor call */
        public Divider() {
            MAPadding mAPadding = null;
            this(mAPadding, 1, mAPadding);
        }

        public static /* synthetic */ Divider copy$default(Divider divider, MAPadding mAPadding, int i, Object obj) {
            if ((i & 1) != 0) {
                mAPadding = divider.padding;
            }
            return divider.copy(mAPadding);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAPadding getPadding() {
            return this.padding;
        }

        @NotNull
        public final Divider copy(@NotNull MAPadding padding) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            return new Divider(padding);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Divider) && Intrinsics.areEqual(this.padding, ((Divider) other).padding);
        }

        @NotNull
        public final MAPadding getPadding() {
            return this.padding;
        }

        public int hashCode() {
            return this.padding.hashCode();
        }

        @NotNull
        public String toString() {
            return "Divider(padding=" + this.padding + ")";
        }

        public Divider(@NotNull MAPadding mAPadding) {
            Intrinsics.checkNotNullParameter(mAPadding, "padding");
            this.padding = mAPadding;
        }

        public /* synthetic */ Divider(MAPadding mAPadding, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new MAPadding(0.0f, 0.0f, 0.0f, 0.0f, 15, (DefaultConstructorMarker) null) : mAPadding);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/model/OrionTermsAndConditionsItem$ImageLottie;", "Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/model/OrionTermsAndConditionsItem;", "imageLottie", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAConfirmationImageLottieModel;", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAConfirmationImageLottieModel;)V", "getImageLottie", "()Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAConfirmationImageLottieModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ImageLottie implements OrionTermsAndConditionsItem {
        public static final int $stable = 8;

        @NotNull
        private final MAConfirmationImageLottieModel imageLottie;

        public ImageLottie(@NotNull MAConfirmationImageLottieModel mAConfirmationImageLottieModel) {
            Intrinsics.checkNotNullParameter(mAConfirmationImageLottieModel, "imageLottie");
            this.imageLottie = mAConfirmationImageLottieModel;
        }

        public static /* synthetic */ ImageLottie copy$default(ImageLottie imageLottie, MAConfirmationImageLottieModel mAConfirmationImageLottieModel, int i, Object obj) {
            if ((i & 1) != 0) {
                mAConfirmationImageLottieModel = imageLottie.imageLottie;
            }
            return imageLottie.copy(mAConfirmationImageLottieModel);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAConfirmationImageLottieModel getImageLottie() {
            return this.imageLottie;
        }

        @NotNull
        public final ImageLottie copy(@NotNull MAConfirmationImageLottieModel imageLottie) {
            Intrinsics.checkNotNullParameter(imageLottie, "imageLottie");
            return new ImageLottie(imageLottie);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ImageLottie) && Intrinsics.areEqual(this.imageLottie, ((ImageLottie) other).imageLottie);
        }

        @NotNull
        public final MAConfirmationImageLottieModel getImageLottie() {
            return this.imageLottie;
        }

        public int hashCode() {
            return this.imageLottie.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImageLottie(imageLottie=" + this.imageLottie + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/model/OrionTermsAndConditionsItem$Spacer;", "Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/model/OrionTermsAndConditionsItem;", "Lx3/h;", ComposeSessionReplayConstants.CSS.WIDTH, "<init>", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1-D9Ej5fM", "()F", "component1", "copy-0680j_4", "(F)Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/model/OrionTermsAndConditionsItem$Spacer;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "getWidth-D9Ej5fM", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Spacer implements OrionTermsAndConditionsItem {
        public static final int $stable = 0;
        private final float width;

        public /* synthetic */ Spacer(float f, DefaultConstructorMarker defaultConstructorMarker) {
            this(f);
        }

        /* JADX INFO: renamed from: copy-0680j_4$default, reason: not valid java name */
        public static /* synthetic */ Spacer m343copy0680j_4$default(Spacer spacer, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                f = spacer.width;
            }
            return spacer.m345copy0680j_4(f);
        }

        /* JADX INFO: renamed from: component1-D9Ej5fM, reason: not valid java name and from getter */
        public final float getWidth() {
            return this.width;
        }

        @NotNull
        /* JADX INFO: renamed from: copy-0680j_4, reason: not valid java name */
        public final Spacer m345copy0680j_4(float width) {
            return new Spacer(width, null);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Spacer) && h.j(this.width, ((Spacer) other).width);
        }

        /* JADX INFO: renamed from: getWidth-D9Ej5fM, reason: not valid java name */
        public final float m346getWidthD9Ej5fM() {
            return this.width;
        }

        public int hashCode() {
            return h.k(this.width);
        }

        @NotNull
        public String toString() {
            return "Spacer(width=" + h.l(this.width) + ")";
        }

        private Spacer(float f) {
            this.width = f;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/model/OrionTermsAndConditionsItem$OrderItem;", "Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/model/OrionTermsAndConditionsItem;", "orderItem", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAOrderConfirmationProductDisplayData;", "importantDetailsClickHandler", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAOrderConfirmationProductDisplayData;Lkotlin/jvm/functions/Function0;)V", "getOrderItem", "()Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAOrderConfirmationProductDisplayData;", "getImportantDetailsClickHandler", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrderItem implements OrionTermsAndConditionsItem {
        public static final int $stable = 8;

        @Nullable
        private final Function0<Unit> importantDetailsClickHandler;

        @NotNull
        private final MAOrderConfirmationProductDisplayData orderItem;

        public OrderItem(@NotNull MAOrderConfirmationProductDisplayData mAOrderConfirmationProductDisplayData, @Nullable Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(mAOrderConfirmationProductDisplayData, "orderItem");
            this.orderItem = mAOrderConfirmationProductDisplayData;
            this.importantDetailsClickHandler = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrderItem copy$default(OrderItem orderItem, MAOrderConfirmationProductDisplayData mAOrderConfirmationProductDisplayData, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                mAOrderConfirmationProductDisplayData = orderItem.orderItem;
            }
            if ((i & 2) != 0) {
                function0 = orderItem.importantDetailsClickHandler;
            }
            return orderItem.copy(mAOrderConfirmationProductDisplayData, function0);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAOrderConfirmationProductDisplayData getOrderItem() {
            return this.orderItem;
        }

        @Nullable
        public final Function0<Unit> component2() {
            return this.importantDetailsClickHandler;
        }

        @NotNull
        public final OrderItem copy(@NotNull MAOrderConfirmationProductDisplayData orderItem, @Nullable Function0<Unit> importantDetailsClickHandler) {
            Intrinsics.checkNotNullParameter(orderItem, "orderItem");
            return new OrderItem(orderItem, importantDetailsClickHandler);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderItem)) {
                return false;
            }
            OrderItem orderItem = (OrderItem) other;
            return Intrinsics.areEqual(this.orderItem, orderItem.orderItem) && Intrinsics.areEqual(this.importantDetailsClickHandler, orderItem.importantDetailsClickHandler);
        }

        @Nullable
        public final Function0<Unit> getImportantDetailsClickHandler() {
            return this.importantDetailsClickHandler;
        }

        @NotNull
        public final MAOrderConfirmationProductDisplayData getOrderItem() {
            return this.orderItem;
        }

        public int hashCode() {
            int iHashCode = this.orderItem.hashCode() * 31;
            Function0<Unit> function0 = this.importantDetailsClickHandler;
            return iHashCode + (function0 == null ? 0 : function0.hashCode());
        }

        @NotNull
        public String toString() {
            return "OrderItem(orderItem=" + this.orderItem + ", importantDetailsClickHandler=" + this.importantDetailsClickHandler + ")";
        }

        public /* synthetic */ OrderItem(MAOrderConfirmationProductDisplayData mAOrderConfirmationProductDisplayData, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mAOrderConfirmationProductDisplayData, (i & 2) != 0 ? null : function0);
        }
    }
}
