package com.disney.wdpro.ma.support.hyperion.text.entry;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.support.hyperion.R;
import com.disney.wdpro.ma.support.hyperion.databinding.MaLayoutHyperionTextFieldBinding;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.extensions.MAViewExtensions;
import com.google.android.material.card.MaterialCardView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0003CDEB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u000e\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u001cH\u0002J\b\u0010$\u001a\u00020\u0013H\u0014J\u0010\u0010%\u001a\u00020\u00132\b\b\u0001\u0010&\u001a\u00020\bJ\u0010\u0010'\u001a\u00020\u00132\b\u0010(\u001a\u0004\u0018\u00010)J\u000e\u0010/\u001a\u00020\u00132\u0006\u00100\u001a\u000201J\u000e\u00102\u001a\u00020\u00132\u0006\u00103\u001a\u00020\bJ\u000e\u00104\u001a\u00020\u00132\u0006\u00105\u001a\u000206J\u0012\u00107\u001a\u00020\u00132\b\u00108\u001a\u0004\u0018\u000109H\u0016J\u000e\u0010:\u001a\u00020\u00132\u0006\u0010;\u001a\u00020<J\u000e\u0010=\u001a\u00020\u00132\u0006\u0010>\u001a\u00020?J\u0010\u0010@\u001a\u00020\u00132\u0006\u0010A\u001a\u00020BH\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R(\u0010*\u001a\u0004\u0018\u00010)2\b\u0010\u001b\u001a\u0004\u0018\u00010)8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006F"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/text/entry/MAHyperionTextField;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewExtensions;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "hintController", "Lcom/disney/wdpro/ma/support/hyperion/text/entry/MATextHintController;", "pixelDimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "binding", "Lcom/disney/wdpro/ma/support/hyperion/databinding/MaLayoutHyperionTextFieldBinding;", "setUpContainer", "", "typedArray", "Landroid/content/res/TypedArray;", "setupInputText", "setUpHint", "configure", "config", "Lcom/disney/wdpro/ma/support/hyperion/text/entry/MAHyperionTextField$Config;", "value", "Lcom/disney/wdpro/ma/support/hyperion/text/entry/MAHyperionTextField$EditionState;", "currentEditionState", "getCurrentEditionState", "()Lcom/disney/wdpro/ma/support/hyperion/text/entry/MAHyperionTextField$EditionState;", "setCurrentEditionState", "(Lcom/disney/wdpro/ma/support/hyperion/text/entry/MAHyperionTextField$EditionState;)V", "handleEditionState", "state", "onDetachedFromWindow", "setHintTextAppearance", "hintTextStyle", "setHintText", "hintText", "", "text", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "setOutlineCornerRadius", "radiusSpec", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "setInputType", "inputType", "applyTransformation", "transformation", "Landroid/text/method/TransformationMethod;", "setContentDescription", "contentDescription", "", "setRightCtaConfig", "rightCtaConfig", "Lcom/disney/wdpro/ma/support/hyperion/text/entry/MAHyperionTextField$TextFieldRightCtaConfig;", "addOnTextChangeListener", "textWatcher", "Landroid/text/TextWatcher;", "setEnabled", "enabled", "", "Config", "EditionState", "TextFieldRightCtaConfig", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"Recycle"})
@SourceDebugExtension({"SMAP\nMAHyperionTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAHyperionTextField.kt\ncom/disney/wdpro/ma/support/hyperion/text/entry/MAHyperionTextField\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,266:1\n1#2:267\n*E\n"})
public final class MAHyperionTextField extends ConstraintLayout implements MAViewExtensions {

    @NotNull
    private MaLayoutHyperionTextFieldBinding binding;

    @NotNull
    private EditionState currentEditionState;

    @NotNull
    private final MATextHintController hintController;
    private MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> pixelDimensionTransformer;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/text/entry/MAHyperionTextField$Config;", "", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "<init>", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "getDimensionTransformer", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Config {

        @NotNull
        private final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer;

        public Config(@NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
            Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "dimensionTransformer");
            this.dimensionTransformer = mADimensionSpecTransformer;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Config copy$default(Config config, MADimensionSpecTransformer mADimensionSpecTransformer, int i, Object obj) {
            if ((i & 1) != 0) {
                mADimensionSpecTransformer = config.dimensionTransformer;
            }
            return config.copy(mADimensionSpecTransformer);
        }

        @NotNull
        public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> component1() {
            return this.dimensionTransformer;
        }

        @NotNull
        public final Config copy(@NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer) {
            Intrinsics.checkNotNullParameter(dimensionTransformer, "dimensionTransformer");
            return new Config(dimensionTransformer);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Config) && Intrinsics.areEqual(this.dimensionTransformer, ((Config) other).dimensionTransformer);
        }

        @NotNull
        public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> getDimensionTransformer() {
            return this.dimensionTransformer;
        }

        public int hashCode() {
            return this.dimensionTransformer.hashCode();
        }

        @NotNull
        public String toString() {
            return "Config(dimensionTransformer=" + this.dimensionTransformer + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/text/entry/MAHyperionTextField$EditionState;", "", "<init>", "(Ljava/lang/String;I)V", "EDITING", "IDLE", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum EditionState {
        EDITING,
        IDLE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<EditionState> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\u0015\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bHÆ\u0003JG\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/text/entry/MAHyperionTextField$TextFieldRightCtaConfig;", "", "icon", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "iconLoader", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "iconCropStrategy", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "contentDescription", "", "onClickAction", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/hyperion/text/entry/MAHyperionTextField;", "", "<init>", "(Lcom/disney/wdpro/ma/support/images/MAImageAssetType;Lcom/disney/wdpro/ma/support/images/MAImageLoader;Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getIcon", "()Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "getIconLoader", "()Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "getIconCropStrategy", "()Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "getContentDescription", "()Ljava/lang/String;", "getOnClickAction", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TextFieldRightCtaConfig {

        @NotNull
        private final String contentDescription;

        @NotNull
        private final MAImageAssetType icon;

        @NotNull
        private final MAImageCropStrategy iconCropStrategy;

        @NotNull
        private final MAImageLoader iconLoader;

        @NotNull
        private final Function1<MAHyperionTextField, Unit> onClickAction;

        /* JADX WARN: Multi-variable type inference failed */
        public TextFieldRightCtaConfig(@NotNull MAImageAssetType mAImageAssetType, @NotNull MAImageLoader mAImageLoader, @NotNull MAImageCropStrategy mAImageCropStrategy, @NotNull String str, @NotNull Function1<? super MAHyperionTextField, Unit> function1) {
            Intrinsics.checkNotNullParameter(mAImageAssetType, "icon");
            Intrinsics.checkNotNullParameter(mAImageLoader, "iconLoader");
            Intrinsics.checkNotNullParameter(mAImageCropStrategy, "iconCropStrategy");
            Intrinsics.checkNotNullParameter(str, "contentDescription");
            Intrinsics.checkNotNullParameter(function1, "onClickAction");
            this.icon = mAImageAssetType;
            this.iconLoader = mAImageLoader;
            this.iconCropStrategy = mAImageCropStrategy;
            this.contentDescription = str;
            this.onClickAction = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TextFieldRightCtaConfig copy$default(TextFieldRightCtaConfig textFieldRightCtaConfig, MAImageAssetType mAImageAssetType, MAImageLoader mAImageLoader, MAImageCropStrategy mAImageCropStrategy, String str, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                mAImageAssetType = textFieldRightCtaConfig.icon;
            }
            if ((i & 2) != 0) {
                mAImageLoader = textFieldRightCtaConfig.iconLoader;
            }
            if ((i & 4) != 0) {
                mAImageCropStrategy = textFieldRightCtaConfig.iconCropStrategy;
            }
            if ((i & 8) != 0) {
                str = textFieldRightCtaConfig.contentDescription;
            }
            if ((i & 16) != 0) {
                function1 = textFieldRightCtaConfig.onClickAction;
            }
            Function1 function2 = function1;
            MAImageCropStrategy mAImageCropStrategy2 = mAImageCropStrategy;
            return textFieldRightCtaConfig.copy(mAImageAssetType, mAImageLoader, mAImageCropStrategy2, str, function2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAImageAssetType getIcon() {
            return this.icon;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAImageLoader getIconLoader() {
            return this.iconLoader;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MAImageCropStrategy getIconCropStrategy() {
            return this.iconCropStrategy;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        public final Function1<MAHyperionTextField, Unit> component5() {
            return this.onClickAction;
        }

        @NotNull
        public final TextFieldRightCtaConfig copy(@NotNull MAImageAssetType icon, @NotNull MAImageLoader iconLoader, @NotNull MAImageCropStrategy iconCropStrategy, @NotNull String contentDescription, @NotNull Function1<? super MAHyperionTextField, Unit> onClickAction) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(iconLoader, "iconLoader");
            Intrinsics.checkNotNullParameter(iconCropStrategy, "iconCropStrategy");
            Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
            Intrinsics.checkNotNullParameter(onClickAction, "onClickAction");
            return new TextFieldRightCtaConfig(icon, iconLoader, iconCropStrategy, contentDescription, onClickAction);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextFieldRightCtaConfig)) {
                return false;
            }
            TextFieldRightCtaConfig textFieldRightCtaConfig = (TextFieldRightCtaConfig) other;
            return Intrinsics.areEqual(this.icon, textFieldRightCtaConfig.icon) && Intrinsics.areEqual(this.iconLoader, textFieldRightCtaConfig.iconLoader) && this.iconCropStrategy == textFieldRightCtaConfig.iconCropStrategy && Intrinsics.areEqual(this.contentDescription, textFieldRightCtaConfig.contentDescription) && Intrinsics.areEqual(this.onClickAction, textFieldRightCtaConfig.onClickAction);
        }

        @NotNull
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        public final MAImageAssetType getIcon() {
            return this.icon;
        }

        @NotNull
        public final MAImageCropStrategy getIconCropStrategy() {
            return this.iconCropStrategy;
        }

        @NotNull
        public final MAImageLoader getIconLoader() {
            return this.iconLoader;
        }

        @NotNull
        public final Function1<MAHyperionTextField, Unit> getOnClickAction() {
            return this.onClickAction;
        }

        public int hashCode() {
            return (((((((this.icon.hashCode() * 31) + this.iconLoader.hashCode()) * 31) + this.iconCropStrategy.hashCode()) * 31) + this.contentDescription.hashCode()) * 31) + this.onClickAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "TextFieldRightCtaConfig(icon=" + this.icon + ", iconLoader=" + this.iconLoader + ", iconCropStrategy=" + this.iconCropStrategy + ", contentDescription=" + this.contentDescription + ", onClickAction=" + this.onClickAction + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EditionState.values().length];
            try {
                iArr[EditionState.EDITING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EditionState.IDLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAHyperionTextField(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(MAHyperionTextField mAHyperionTextField, TypedArray typedArray) {
        Intrinsics.checkNotNullParameter(typedArray, "$this$runWithSafeRecycle");
        mAHyperionTextField.setUpContainer(typedArray);
        mAHyperionTextField.setUpHint(typedArray);
        mAHyperionTextField.setupInputText(typedArray);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleEditionState(EditionState state) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            this.binding.selectionMarkerView.setVisibility(0);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.binding.selectionMarkerView.setVisibility(8);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void setCurrentEditionState(EditionState editionState) throws NoWhenBranchMatchedException {
        this.currentEditionState = editionState;
        handleEditionState(editionState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRightCtaConfig$lambda$0(TextFieldRightCtaConfig textFieldRightCtaConfig, MAHyperionTextField mAHyperionTextField, View view) {
        textFieldRightCtaConfig.getOnClickAction().invoke(mAHyperionTextField);
    }

    private final void setUpContainer(TypedArray typedArray) {
        MaterialCardView materialCardView = this.binding.textInputContainer;
        materialCardView.setRadius(typedArray.getDimension(R.styleable.MAHyperionTextField_borderCornerRadius, materialCardView.getRadius()));
    }

    private final void setUpHint(TypedArray typedArray) {
        String string = typedArray.getString(R.styleable.MAHyperionTextField_android_hint);
        if (string != null) {
            this.hintController.setHintText(string);
            this.binding.textInputEditText.setContentDescription(string);
        }
        this.hintController.setEnableHintAnimation(typedArray.getBoolean(R.styleable.MAHyperionTextField_hintAnimationEnabled, true));
        Integer numValueOf = Integer.valueOf(typedArray.getResourceId(R.styleable.MAHyperionTextField_hintTextAppearance, 0));
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            this.hintController.setHintAppearance(numValueOf.intValue());
        }
    }

    private final void setupInputText(TypedArray typedArray) {
        Integer numValueOf = Integer.valueOf(typedArray.getInt(R.styleable.MAHyperionTextField_android_inputType, 0));
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            this.binding.textInputEditText.setInputType(numValueOf.intValue());
        }
        String string = typedArray.getString(R.styleable.MAHyperionTextField_android_text);
        if (string != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                setText(string);
                this.hintController.setHintState(new MATextHintController.HintState.Collapsed(this.binding.textInputEditText.getTop(), this.binding.textInputEditText.getPaddingTop()));
            }
        }
        this.binding.textInputEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.ma.support.hyperion.text.entry.a
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) throws NoWhenBranchMatchedException {
                MAHyperionTextField.setupInputText$lambda$4(this.a, view, z);
            }
        });
        Integer numValueOf2 = Integer.valueOf(typedArray.getResourceId(R.styleable.MAHyperionTextField_inputFieldTextAppearance, 0));
        Integer num = numValueOf2.intValue() != 0 ? numValueOf2 : null;
        if (num != null) {
            this.binding.textInputEditText.setTextAppearance(num.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void setupInputText$lambda$4(MAHyperionTextField mAHyperionTextField, View view, boolean z) throws NoWhenBranchMatchedException {
        Editable text;
        mAHyperionTextField.setCurrentEditionState(z ? EditionState.EDITING : EditionState.IDLE);
        mAHyperionTextField.hintController.setHintState((z || !((text = mAHyperionTextField.binding.textInputEditText.getText()) == null || text.length() == 0)) ? new MATextHintController.HintState.Collapsed(mAHyperionTextField.binding.textInputEditText.getTop(), mAHyperionTextField.binding.textInputEditText.getPaddingTop()) : MATextHintController.HintState.Expanded.INSTANCE);
    }

    public final void addOnTextChangeListener(@NotNull TextWatcher textWatcher) {
        Intrinsics.checkNotNullParameter(textWatcher, "textWatcher");
        this.binding.textInputEditText.addTextChangedListener(textWatcher);
    }

    public /* bridge */ void applyContainerConfig(@NotNull ViewGroup viewGroup, @NotNull MAContainerConfig mAContainerConfig) {
        super/*com.disney.wdpro.ma.view_commons.extensions.MAViewGroupExtensions*/.applyContainerConfig(viewGroup, mAContainerConfig);
    }

    public final void applyTransformation(@NotNull TransformationMethod transformation) {
        Intrinsics.checkNotNullParameter(transformation, "transformation");
        this.binding.textInputEditText.setTransformationMethod(transformation);
    }

    public final void configure(@NotNull Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.pixelDimensionTransformer = config.getDimensionTransformer();
    }

    @NotNull
    public final EditionState getCurrentEditionState() {
        return this.currentEditionState;
    }

    @Nullable
    public final String getText() {
        return this.binding.textInputEditText.getText().toString();
    }

    @Nullable
    public /* bridge */ Typeface getTypeface(@NotNull TypedArray typedArray, @NotNull Context context, int i, int i2) {
        return super/*com.disney.wdpro.ma.view_commons.extensions.MATypedArrayExtensions*/.getTypeface(typedArray, context, i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDetachedFromWindow() {
        this.hintController.cancelHintAnimation();
        super/*android.view.View*/.onDetachedFromWindow();
    }

    public /* bridge */ void runWithSafeRecycle(@NotNull TypedArray typedArray, @NotNull Function1<? super TypedArray, Unit> function1) {
        super/*com.disney.wdpro.ma.view_commons.extensions.MATypedArrayExtensions*/.runWithSafeRecycle(typedArray, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setContentDescription(@Nullable CharSequence contentDescription) {
        getContentDescription();
        this.binding.textInputHint.setImportantForAccessibility(2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setEnabled(boolean enabled) {
        super/*android.view.View*/.setEnabled(enabled);
        this.binding.textInputEditText.setEnabled(enabled);
        this.binding.rightIconCta.setEnabled(enabled);
    }

    public final void setHintText(@Nullable String hintText) {
        this.hintController.setHintText(hintText);
        this.binding.textInputEditText.setContentDescription(hintText);
    }

    public final void setHintTextAppearance(int hintTextStyle) {
        this.hintController.setHintAppearance(hintTextStyle);
    }

    public final void setInputType(int inputType) {
        this.binding.textInputEditText.setInputType(inputType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setOutlineCornerRadius(@NotNull MADimensionSpec radiusSpec) {
        Intrinsics.checkNotNullParameter(radiusSpec, "radiusSpec");
        MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer = this.pixelDimensionTransformer;
        if (mADimensionSpecTransformer == null) {
            throw new IllegalStateException("Configure method hasn't been called so processing a MADimensionSpec is impossible");
        }
        MaterialCardView materialCardView = this.binding.textInputContainer;
        if (mADimensionSpecTransformer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pixelDimensionTransformer");
            mADimensionSpecTransformer = null;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        materialCardView.setRadius(((MADimensionSpec.MADimensionInPx) mADimensionSpecTransformer.transform(context, radiusSpec)).getPx());
    }

    public final void setRightCtaConfig(@NotNull final TextFieldRightCtaConfig rightCtaConfig) {
        Intrinsics.checkNotNullParameter(rightCtaConfig, "rightCtaConfig");
        MAImageLoader iconLoader = rightCtaConfig.getIconLoader();
        MAImageAssetType icon = rightCtaConfig.getIcon();
        ImageView imageView = this.binding.rightIconCta;
        Intrinsics.checkNotNullExpressionValue(imageView, "rightIconCta");
        iconLoader.load(icon, imageView, rightCtaConfig.getIconCropStrategy());
        this.binding.rightIconCta.setContentDescription(rightCtaConfig.getContentDescription());
        this.binding.rightIconCta.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ma.support.hyperion.text.entry.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MAHyperionTextField.setRightCtaConfig$lambda$0(rightCtaConfig, this, view);
            }
        });
    }

    public final void setText(@Nullable String str) {
        this.binding.textInputEditText.setText(str);
        this.hintController.setHintState(((str == null || str.length() == 0) && this.currentEditionState != EditionState.EDITING) ? MATextHintController.HintState.Expanded.INSTANCE : new MATextHintController.HintState.Collapsed(this.binding.textInputEditText.getTop(), this.binding.textInputEditText.getPaddingTop()));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAHyperionTextField(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MAHyperionTextField(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        MaLayoutHyperionTextFieldBinding maLayoutHyperionTextFieldBindingInflate = MaLayoutHyperionTextFieldBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(maLayoutHyperionTextFieldBindingInflate, "inflate(...)");
        this.binding = maLayoutHyperionTextFieldBindingInflate;
        TextView textView = this.binding.textInputHint;
        Intrinsics.checkNotNullExpressionValue(textView, "textInputHint");
        this.hintController = new MATextHintController(textView);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MAHyperionTextField, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        runWithSafeRecycle(typedArrayObtainStyledAttributes, new Function1() { // from class: com.disney.wdpro.ma.support.hyperion.text.entry.b
            public final Object invoke(Object obj) {
                return MAHyperionTextField._init_$lambda$0(this.a, (TypedArray) obj);
            }
        });
        this.currentEditionState = EditionState.EDITING;
    }

    public /* synthetic */ MAHyperionTextField(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
