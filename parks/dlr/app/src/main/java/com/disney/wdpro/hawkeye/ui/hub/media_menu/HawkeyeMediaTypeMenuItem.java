package com.disney.wdpro.hawkeye.ui.hub.media_menu;

import com.disney.wdpro.commercecheckout.ui.mvp.presenters.CouchbaseResourceConstants;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.media_menu.g, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0018\b\u0081\b\u0018\u00002\u00020\u0001:\u0001&BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010\u0012R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b$\u0010\u0012R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/g;", "", "Lpu/b;", "productTypeId", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", CouchbaseResourceConstants.PRICING_MODAL_ICON, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "mediaTypeName", "", "mediaLinked", "mediaAccessibility", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/g$a;", "actionCtaConfig", "", "linked", "<init>", "(Lpu/b;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/g$a;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lpu/b;", "g", "()Lpu/b;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "b", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "f", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Ljava/lang/String;", "e", "d", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/g$a;", "a", "()Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/g$a;", "Z", "c", "()Z", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeMediaTypeMenuItem {
    public static final int $stable = 8;

    @NotNull
    private final ActionCtaConfig actionCtaConfig;

    @NotNull
    private final MAAssetType icon;
    private final boolean linked;

    @NotNull
    private final String mediaAccessibility;

    @Nullable
    private final String mediaLinked;

    @NotNull
    private final TextWithAccessibility mediaTypeName;

    @NotNull
    private final pu.b productTypeId;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.media_menu.g$a, reason: from toString */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR/\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/g$a;", "", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/a;", "actionType", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "actionText", "Lkotlin/Function3;", "Lpu/b;", "", "", "onActionTapped", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/a;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/a;", "b", "()Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/a;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lkotlin/jvm/functions/Function3;", "c", "()Lkotlin/jvm/functions/Function3;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ActionCtaConfig {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility actionText;

        @NotNull
        private final a actionType;

        @NotNull
        private final Function3<pu.b, a, Boolean, Unit> onActionTapped;

        public ActionCtaConfig(@NotNull a aVar, @NotNull TextWithAccessibility textWithAccessibility, @NotNull Function3<? super pu.b, ? super a, ? super Boolean, Unit> function3) {
            Intrinsics.checkNotNullParameter(aVar, "actionType");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "actionText");
            Intrinsics.checkNotNullParameter(function3, "onActionTapped");
            this.actionType = aVar;
            this.actionText = textWithAccessibility;
            this.onActionTapped = function3;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final TextWithAccessibility getActionText() {
            return this.actionText;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final a getActionType() {
            return this.actionType;
        }

        @NotNull
        public final Function3<pu.b, a, Boolean, Unit> c() {
            return this.onActionTapped;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionCtaConfig)) {
                return false;
            }
            ActionCtaConfig actionCtaConfig = (ActionCtaConfig) other;
            return this.actionType == actionCtaConfig.actionType && Intrinsics.areEqual(this.actionText, actionCtaConfig.actionText) && Intrinsics.areEqual(this.onActionTapped, actionCtaConfig.onActionTapped);
        }

        public int hashCode() {
            return (((this.actionType.hashCode() * 31) + this.actionText.hashCode()) * 31) + this.onActionTapped.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionCtaConfig(actionType=" + this.actionType + ", actionText=" + this.actionText + ", onActionTapped=" + this.onActionTapped + ")";
        }
    }

    public HawkeyeMediaTypeMenuItem(@NotNull pu.b bVar, @NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility, @Nullable String str, @NotNull String str2, @NotNull ActionCtaConfig actionCtaConfig, boolean z) {
        Intrinsics.checkNotNullParameter(bVar, "productTypeId");
        Intrinsics.checkNotNullParameter(mAAssetType, CouchbaseResourceConstants.PRICING_MODAL_ICON);
        Intrinsics.checkNotNullParameter(textWithAccessibility, "mediaTypeName");
        Intrinsics.checkNotNullParameter(str2, "mediaAccessibility");
        Intrinsics.checkNotNullParameter(actionCtaConfig, "actionCtaConfig");
        this.productTypeId = bVar;
        this.icon = mAAssetType;
        this.mediaTypeName = textWithAccessibility;
        this.mediaLinked = str;
        this.mediaAccessibility = str2;
        this.actionCtaConfig = actionCtaConfig;
        this.linked = z;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ActionCtaConfig getActionCtaConfig() {
        return this.actionCtaConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final MAAssetType getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getLinked() {
        return this.linked;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getMediaAccessibility() {
        return this.mediaAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getMediaLinked() {
        return this.mediaLinked;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeMediaTypeMenuItem)) {
            return false;
        }
        HawkeyeMediaTypeMenuItem hawkeyeMediaTypeMenuItem = (HawkeyeMediaTypeMenuItem) other;
        return this.productTypeId == hawkeyeMediaTypeMenuItem.productTypeId && Intrinsics.areEqual(this.icon, hawkeyeMediaTypeMenuItem.icon) && Intrinsics.areEqual(this.mediaTypeName, hawkeyeMediaTypeMenuItem.mediaTypeName) && Intrinsics.areEqual(this.mediaLinked, hawkeyeMediaTypeMenuItem.mediaLinked) && Intrinsics.areEqual(this.mediaAccessibility, hawkeyeMediaTypeMenuItem.mediaAccessibility) && Intrinsics.areEqual(this.actionCtaConfig, hawkeyeMediaTypeMenuItem.actionCtaConfig) && this.linked == hawkeyeMediaTypeMenuItem.linked;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final TextWithAccessibility getMediaTypeName() {
        return this.mediaTypeName;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final pu.b getProductTypeId() {
        return this.productTypeId;
    }

    public int hashCode() {
        int iHashCode = ((((this.productTypeId.hashCode() * 31) + this.icon.hashCode()) * 31) + this.mediaTypeName.hashCode()) * 31;
        String str = this.mediaLinked;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.mediaAccessibility.hashCode()) * 31) + this.actionCtaConfig.hashCode()) * 31) + Boolean.hashCode(this.linked);
    }

    @NotNull
    public String toString() {
        return "HawkeyeMediaTypeMenuItem(productTypeId=" + this.productTypeId + ", icon=" + this.icon + ", mediaTypeName=" + this.mediaTypeName + ", mediaLinked=" + this.mediaLinked + ", mediaAccessibility=" + this.mediaAccessibility + ", actionCtaConfig=" + this.actionCtaConfig + ", linked=" + this.linked + ")";
    }

    public /* synthetic */ HawkeyeMediaTypeMenuItem(pu.b bVar, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, String str, String str2, ActionCtaConfig actionCtaConfig, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, mAAssetType, textWithAccessibility, (i & 8) != 0 ? null : str, str2, actionCtaConfig, (i & 64) != 0 ? false : z);
    }
}
