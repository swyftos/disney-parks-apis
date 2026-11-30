package com.disney.wdpro.ma.orion.compose.ui.pam.jam.model;

import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.orion.compose.models.jam.pamModel.JamGuestComposableConfig;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/model/OrionPamJamPurchaseItem;", "", "Header", "OrderItem", "Divider", "Spacer", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/model/OrionPamJamPurchaseItem$Divider;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/model/OrionPamJamPurchaseItem$Header;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/model/OrionPamJamPurchaseItem$OrderItem;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/model/OrionPamJamPurchaseItem$Spacer;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPamJamPurchaseItem {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/model/OrionPamJamPurchaseItem$Divider;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/model/OrionPamJamPurchaseItem;", "padding", "Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;", "<init>", "(Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;)V", "getPadding", "()Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Divider implements OrionPamJamPurchaseItem {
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

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/model/OrionPamJamPurchaseItem$Header;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/model/OrionPamJamPurchaseItem;", "headerText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "subHeading", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getHeaderText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSubHeading", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Header implements OrionPamJamPurchaseItem {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility headerText;

        @NotNull
        private final TextWithAccessibility subHeading;

        public Header(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "headerText");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "subHeading");
            this.headerText = textWithAccessibility;
            this.subHeading = textWithAccessibility2;
        }

        public static /* synthetic */ Header copy$default(Header header, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = header.headerText;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = header.subHeading;
            }
            return header.copy(textWithAccessibility, textWithAccessibility2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getHeaderText() {
            return this.headerText;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getSubHeading() {
            return this.subHeading;
        }

        @NotNull
        public final Header copy(@NotNull TextWithAccessibility headerText, @NotNull TextWithAccessibility subHeading) {
            Intrinsics.checkNotNullParameter(headerText, "headerText");
            Intrinsics.checkNotNullParameter(subHeading, "subHeading");
            return new Header(headerText, subHeading);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.areEqual(this.headerText, header.headerText) && Intrinsics.areEqual(this.subHeading, header.subHeading);
        }

        @NotNull
        public final TextWithAccessibility getHeaderText() {
            return this.headerText;
        }

        @NotNull
        public final TextWithAccessibility getSubHeading() {
            return this.subHeading;
        }

        public int hashCode() {
            return (this.headerText.hashCode() * 31) + this.subHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "Header(headerText=" + this.headerText + ", subHeading=" + this.subHeading + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/model/OrionPamJamPurchaseItem$Spacer;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/model/OrionPamJamPurchaseItem;", "Lx3/h;", ComposeSessionReplayConstants.CSS.WIDTH, "<init>", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1-D9Ej5fM", "()F", "component1", "copy-0680j_4", "(F)Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/model/OrionPamJamPurchaseItem$Spacer;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "getWidth-D9Ej5fM", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Spacer implements OrionPamJamPurchaseItem {
        public static final int $stable = 0;
        private final float width;

        public /* synthetic */ Spacer(float f, DefaultConstructorMarker defaultConstructorMarker) {
            this(f);
        }

        /* JADX INFO: renamed from: copy-0680j_4$default, reason: not valid java name */
        public static /* synthetic */ Spacer m309copy0680j_4$default(Spacer spacer, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                f = spacer.width;
            }
            return spacer.m311copy0680j_4(f);
        }

        /* JADX INFO: renamed from: component1-D9Ej5fM, reason: not valid java name and from getter */
        public final float getWidth() {
            return this.width;
        }

        @NotNull
        /* JADX INFO: renamed from: copy-0680j_4, reason: not valid java name */
        public final Spacer m311copy0680j_4(float width) {
            return new Spacer(width, null);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Spacer) && h.j(this.width, ((Spacer) other).width);
        }

        /* JADX INFO: renamed from: getWidth-D9Ej5fM, reason: not valid java name */
        public final float m312getWidthD9Ej5fM() {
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

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u000bHÆ\u0003JA\u0010\u001a\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u000bHÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/model/OrionPamJamPurchaseItem$OrderItem;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/model/OrionPamJamPurchaseItem;", "guestList", "", "Lcom/disney/wdpro/ma/orion/compose/models/jam/pamModel/JamGuestComposableConfig;", "guestBtnText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "guestBtn", "Lkotlin/Function0;", "", "orderIdentifier", "", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", "getGuestList", "()Ljava/util/List;", "getGuestBtnText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getGuestBtn", "()Lkotlin/jvm/functions/Function0;", "getOrderIdentifier", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrderItem implements OrionPamJamPurchaseItem {
        public static final int $stable = 8;

        @NotNull
        private final Function0<Unit> guestBtn;

        @NotNull
        private final TextWithAccessibility guestBtnText;

        @Nullable
        private final List<JamGuestComposableConfig> guestList;

        @Nullable
        private final String orderIdentifier;

        public OrderItem(@Nullable List<JamGuestComposableConfig> list, @NotNull TextWithAccessibility textWithAccessibility, @NotNull Function0<Unit> function0, @Nullable String str) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "guestBtnText");
            Intrinsics.checkNotNullParameter(function0, "guestBtn");
            this.guestList = list;
            this.guestBtnText = textWithAccessibility;
            this.guestBtn = function0;
            this.orderIdentifier = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrderItem copy$default(OrderItem orderItem, List list, TextWithAccessibility textWithAccessibility, Function0 function0, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = orderItem.guestList;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = orderItem.guestBtnText;
            }
            if ((i & 4) != 0) {
                function0 = orderItem.guestBtn;
            }
            if ((i & 8) != 0) {
                str = orderItem.orderIdentifier;
            }
            return orderItem.copy(list, textWithAccessibility, function0, str);
        }

        @Nullable
        public final List<JamGuestComposableConfig> component1() {
            return this.guestList;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getGuestBtnText() {
            return this.guestBtnText;
        }

        @NotNull
        public final Function0<Unit> component3() {
            return this.guestBtn;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getOrderIdentifier() {
            return this.orderIdentifier;
        }

        @NotNull
        public final OrderItem copy(@Nullable List<JamGuestComposableConfig> guestList, @NotNull TextWithAccessibility guestBtnText, @NotNull Function0<Unit> guestBtn, @Nullable String orderIdentifier) {
            Intrinsics.checkNotNullParameter(guestBtnText, "guestBtnText");
            Intrinsics.checkNotNullParameter(guestBtn, "guestBtn");
            return new OrderItem(guestList, guestBtnText, guestBtn, orderIdentifier);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderItem)) {
                return false;
            }
            OrderItem orderItem = (OrderItem) other;
            return Intrinsics.areEqual(this.guestList, orderItem.guestList) && Intrinsics.areEqual(this.guestBtnText, orderItem.guestBtnText) && Intrinsics.areEqual(this.guestBtn, orderItem.guestBtn) && Intrinsics.areEqual(this.orderIdentifier, orderItem.orderIdentifier);
        }

        @NotNull
        public final Function0<Unit> getGuestBtn() {
            return this.guestBtn;
        }

        @NotNull
        public final TextWithAccessibility getGuestBtnText() {
            return this.guestBtnText;
        }

        @Nullable
        public final List<JamGuestComposableConfig> getGuestList() {
            return this.guestList;
        }

        @Nullable
        public final String getOrderIdentifier() {
            return this.orderIdentifier;
        }

        public int hashCode() {
            List<JamGuestComposableConfig> list = this.guestList;
            int iHashCode = (((((list == null ? 0 : list.hashCode()) * 31) + this.guestBtnText.hashCode()) * 31) + this.guestBtn.hashCode()) * 31;
            String str = this.orderIdentifier;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrderItem(guestList=" + this.guestList + ", guestBtnText=" + this.guestBtnText + ", guestBtn=" + this.guestBtn + ", orderIdentifier=" + this.orderIdentifier + ")";
        }

        public /* synthetic */ OrderItem(List list, TextWithAccessibility textWithAccessibility, Function0 function0, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, textWithAccessibility, (i & 4) != 0 ? new Function0() { // from class: zz.a
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            } : function0, (i & 8) != 0 ? null : str);
        }
    }
}
