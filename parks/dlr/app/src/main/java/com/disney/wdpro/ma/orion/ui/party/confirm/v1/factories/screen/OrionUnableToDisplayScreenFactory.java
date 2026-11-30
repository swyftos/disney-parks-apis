package com.disney.wdpro.ma.orion.ui.party.confirm.v1.factories.screen;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAUnableToDisplayDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0004¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/factories/screen/OrionUnableToDisplayScreenFactory;", "", "<init>", "()V", "getScreen", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "screenConfig", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/factories/screen/OrionUnableToDisplayScreenFactory$ScreenConfig;", "create", "imageAssetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "text", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "ScreenConfig", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionUnableToDisplayScreenFactory {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/factories/screen/OrionUnableToDisplayScreenFactory$ScreenConfig;", "", "imageAssetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "text", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getImageAssetType", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ScreenConfig {
        public static final int $stable = 8;

        @NotNull
        private final MAAssetType imageAssetType;

        @NotNull
        private final TextWithAccessibility text;

        public ScreenConfig(@NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(mAAssetType, "imageAssetType");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "text");
            this.imageAssetType = mAAssetType;
            this.text = textWithAccessibility;
        }

        public static /* synthetic */ ScreenConfig copy$default(ScreenConfig screenConfig, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = screenConfig.imageAssetType;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = screenConfig.text;
            }
            return screenConfig.copy(mAAssetType, textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getImageAssetType() {
            return this.imageAssetType;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @NotNull
        public final ScreenConfig copy(@NotNull MAAssetType imageAssetType, @NotNull TextWithAccessibility text) {
            Intrinsics.checkNotNullParameter(imageAssetType, "imageAssetType");
            Intrinsics.checkNotNullParameter(text, "text");
            return new ScreenConfig(imageAssetType, text);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScreenConfig)) {
                return false;
            }
            ScreenConfig screenConfig = (ScreenConfig) other;
            return Intrinsics.areEqual(this.imageAssetType, screenConfig.imageAssetType) && Intrinsics.areEqual(this.text, screenConfig.text);
        }

        @NotNull
        public final MAAssetType getImageAssetType() {
            return this.imageAssetType;
        }

        @NotNull
        public final TextWithAccessibility getText() {
            return this.text;
        }

        public int hashCode() {
            return (this.imageAssetType.hashCode() * 31) + this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "ScreenConfig(imageAssetType=" + this.imageAssetType + ", text=" + this.text + ")";
        }
    }

    @NotNull
    protected final List<MADiffUtilAdapterItem> create(@NotNull MAAssetType imageAssetType, @NotNull TextWithAccessibility text) {
        Intrinsics.checkNotNullParameter(imageAssetType, "imageAssetType");
        Intrinsics.checkNotNullParameter(text, "text");
        return CollectionsKt.listOf(new MAUnableToDisplayDelegateAdapter.Model(imageAssetType, text));
    }

    @NotNull
    public abstract List<MADiffUtilAdapterItem> getScreen(@NotNull ScreenConfig screenConfig);
}
