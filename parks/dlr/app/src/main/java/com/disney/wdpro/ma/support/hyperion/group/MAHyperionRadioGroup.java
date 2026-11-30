package com.disney.wdpro.ma.support.hyperion.group;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.ma.accessibility.model.MAAccessibilityData;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.core.extensions.DpPxHelperExtensionsKt;
import com.disney.wdpro.ma.support.hyperion.R;
import com.disney.wdpro.ma.support.hyperion.accessibility.MAHyperionRadioGroupAccessibilityHelper;
import com.disney.wdpro.ma.support.hyperion.accessibility.MAHyperionRadioGroupAccessibilityHelperImpl;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionRadioIconButton;
import com.disney.wdpro.ma.support.hyperion.group.MAHyperionRadioGroup;
import com.disney.wdpro.ma.support.hyperion.group.selection_rules.MADefaultRadioButtonSelectionRules;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.disney.wdpro.ma.view_commons.group_manager.MARadioGroupManagerImpl;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0003234B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0007J\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u000e\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u000eJ\u0010\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001aH\u0002J\u0018\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0007H\u0002J\u0018\u0010\"\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0016H\u0002JJ\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u0010#\u001a\u00020\u00162\u0006\u00100\u001a\u000201H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "manager", "Lcom/disney/wdpro/ma/view_commons/group_manager/MARadioGroupManagerImpl;", "onCheckedChangeListener", "Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAOnCheckedChangeListener;", "radioButtonAccessibilityHelper", "Lcom/disney/wdpro/ma/support/hyperion/accessibility/MAHyperionRadioGroupAccessibilityHelper;", "setRadioGroupConfig", "", "config", "Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAHyperionRadioGroupConfig;", "customPositionalText", "", "check", "viewId", "getCheckedRadioIconButton", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton;", "setOnCheckedChangeListener", "listener", "addRadioIconButton", "radioIconButton", "moveCheckedStateForViewGroup", "previousCheckedId", "newCheckedId", "setCheckedStateForView", "isChecked", "createHyperionRadioIconButton", "id", "", "displayedTextStyleConfig", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "messageTextStyleConfig", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "maAssetViewConfig", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;", "assetSize", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "padding", "Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAHyperionRadioIconButtonConfig$Padding;", "MAOnCheckedChangeListener", "MAHyperionRadioIconButtonConfig", "MAHyperionRadioGroupConfig", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAHyperionRadioGroup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAHyperionRadioGroup.kt\ncom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,246:1\n1#2:247\n1869#3,2:248\n*S KotlinDebug\n*F\n+ 1 MAHyperionRadioGroup.kt\ncom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup\n*L\n106#1:248,2\n*E\n"})
public final class MAHyperionRadioGroup extends LinearLayout {

    @NotNull
    private final MARadioGroupManagerImpl manager;

    @Nullable
    private MAOnCheckedChangeListener onCheckedChangeListener;
    private MAHyperionRadioGroupAccessibilityHelper radioButtonAccessibilityHelper;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAOnCheckedChangeListener;", "", "onCheckChanged", "", "radioIconData", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton$RadioIconData;", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface MAOnCheckedChangeListener {
        void onCheckChanged(@Nullable MAHyperionRadioIconButton.RadioIconData radioIconData);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAHyperionRadioGroup(@NotNull Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void addRadioIconButton(final MAHyperionRadioIconButton radioIconButton) {
        radioIconButton.setId(View.generateViewId());
        this.manager.add(radioIconButton.getId());
        if (radioIconButton.isRadioBtnChecked()) {
            check(radioIconButton.getId());
        }
        ViewExtensionsKt.setOnDebouncedClickListener$default(radioIconButton, 0, new Function0() { // from class: h20.a
            public final Object invoke() {
                return MAHyperionRadioGroup.addRadioIconButton$lambda$0(this.a, radioIconButton);
            }
        }, 1, (Object) null);
        addView(radioIconButton);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit addRadioIconButton$lambda$0(MAHyperionRadioGroup mAHyperionRadioGroup, MAHyperionRadioIconButton mAHyperionRadioIconButton) {
        mAHyperionRadioGroup.check(mAHyperionRadioIconButton.getId());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, com.disney.wdpro.ma.support.hyperion.button.MAHyperionRadioIconButton] */
    private final MAHyperionRadioIconButton createHyperionRadioIconButton(String id, MATextStyleConfig displayedTextStyleConfig, MATextStyleConfig messageTextStyleConfig, MAAssetType asset, MAAssetView.MAAssetViewConfig maAssetViewConfig, MADimensionSpec assetSize, boolean isChecked, MAHyperionRadioIconButtonConfig.Padding padding) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ?? mAHyperionRadioIconButton = new MAHyperionRadioIconButton(context, null, 0, 0, 14, null);
        mAHyperionRadioIconButton.initialize(new MAHyperionRadioIconButton.RadioIconData(id), maAssetViewConfig);
        MADimensionToPixelTransformer mADimensionToPixelTransformer = new MADimensionToPixelTransformer();
        Context context2 = mAHyperionRadioIconButton.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        mAHyperionRadioIconButton.setIcon(asset, mADimensionToPixelTransformer.transform(context2, assetSize).getPx());
        mAHyperionRadioIconButton.setTextStyle(displayedTextStyleConfig);
        mAHyperionRadioIconButton.setMessageTextStyle(messageTextStyleConfig);
        mAHyperionRadioIconButton.setPaddingRelative(padding.getStart(), padding.getTop(), padding.getEnd(), padding.getBottom());
        mAHyperionRadioIconButton.setRadioBtnChecked(isChecked);
        return mAHyperionRadioIconButton;
    }

    private final void moveCheckedStateForViewGroup(int previousCheckedId, int newCheckedId) {
        setCheckedStateForView(previousCheckedId, false);
        setCheckedStateForView(newCheckedId, true);
    }

    private final void setCheckedStateForView(int viewId, boolean isChecked) {
        Object objFindViewById = findViewById(viewId);
        if (objFindViewById == null || !(objFindViewById instanceof MAHyperionRadioIconButton)) {
            return;
        }
        MAHyperionRadioIconButton mAHyperionRadioIconButton = (MAHyperionRadioIconButton) objFindViewById;
        mAHyperionRadioIconButton.setRadioBtnChecked(isChecked);
        MAHyperionRadioGroupAccessibilityHelper mAHyperionRadioGroupAccessibilityHelper = this.radioButtonAccessibilityHelper;
        MAHyperionRadioGroupAccessibilityHelper mAHyperionRadioGroupAccessibilityHelper2 = null;
        if (mAHyperionRadioGroupAccessibilityHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("radioButtonAccessibilityHelper");
            mAHyperionRadioGroupAccessibilityHelper = null;
        }
        mAHyperionRadioGroupAccessibilityHelper.setContentDescription(mAHyperionRadioIconButton);
        if (isChecked) {
            MAOnCheckedChangeListener mAOnCheckedChangeListener = this.onCheckedChangeListener;
            if (mAOnCheckedChangeListener != null) {
                mAOnCheckedChangeListener.onCheckChanged(mAHyperionRadioIconButton.getRadioIconData());
            }
            MAHyperionRadioGroupAccessibilityHelper mAHyperionRadioGroupAccessibilityHelper3 = this.radioButtonAccessibilityHelper;
            if (mAHyperionRadioGroupAccessibilityHelper3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("radioButtonAccessibilityHelper");
            } else {
                mAHyperionRadioGroupAccessibilityHelper2 = mAHyperionRadioGroupAccessibilityHelper3;
            }
            mAHyperionRadioGroupAccessibilityHelper2.announceAccessibilityMessage(mAHyperionRadioIconButton);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void setRadioGroupConfig$default(MAHyperionRadioGroup mAHyperionRadioGroup, MAHyperionRadioGroupConfig mAHyperionRadioGroupConfig, boolean z, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 2) != 0) {
            z = false;
        }
        mAHyperionRadioGroup.setRadioGroupConfig(mAHyperionRadioGroupConfig, z);
    }

    public final void check(int viewId) {
        int checkedId = this.manager.getCheckedId();
        this.manager.setChecked(viewId);
        moveCheckedStateForViewGroup(checkedId, this.manager.getCheckedId());
    }

    @Nullable
    public final MAHyperionRadioIconButton getCheckedRadioIconButton() {
        if (this.manager.getCheckedId() != -1) {
            return (MAHyperionRadioIconButton) findViewById(this.manager.getCheckedId());
        }
        return null;
    }

    public final void setOnCheckedChangeListener(@NotNull MAOnCheckedChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onCheckedChangeListener = listener;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v13, types: [android.view.View, com.disney.wdpro.ma.support.hyperion.button.MAHyperionRadioIconButton, java.lang.Object] */
    public final void setRadioGroupConfig(@NotNull MAHyperionRadioGroupConfig config, boolean customPositionalText) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(config, "config");
        removeAllViews();
        this.radioButtonAccessibilityHelper = config.getAccessibilityHelper();
        ArrayList arrayList = new ArrayList();
        ViewGroup.MarginLayoutParams marginLayoutParams = config.getMarginLayoutParams();
        if (marginLayoutParams != null) {
            setLayoutParams(marginLayoutParams);
        }
        for (MAHyperionRadioIconButtonConfig mAHyperionRadioIconButtonConfig : config.getButtonConfigList()) {
            MAHyperionRadioGroup mAHyperionRadioGroup = this;
            MAHyperionRadioIconButton mAHyperionRadioIconButtonCreateHyperionRadioIconButton = mAHyperionRadioGroup.createHyperionRadioIconButton(mAHyperionRadioIconButtonConfig.getId(), mAHyperionRadioIconButtonConfig.getDisplayedTextStyleConfig(), mAHyperionRadioIconButtonConfig.getMessageTextStyleConfig(), mAHyperionRadioIconButtonConfig.getAsset(), mAHyperionRadioIconButtonConfig.getAssetConfig(), mAHyperionRadioIconButtonConfig.getAssetSize(), mAHyperionRadioIconButtonConfig.isChecked(), mAHyperionRadioIconButtonConfig.getPadding());
            boolean z = customPositionalText;
            config.getAccessibilityHelper().addToMap(mAHyperionRadioIconButtonConfig.getId(), new MAAccessibilityData(mAHyperionRadioIconButtonConfig.getDisplayedTextStyleConfig().getTextWithAccessibility().getAccessibilityText(), mAHyperionRadioIconButtonConfig.isChecked(), config.getButtonConfigList().indexOf(mAHyperionRadioIconButtonConfig) + 1, config.getButtonConfigList().size(), z));
            config.getAccessibilityHelper().setContentDescription(mAHyperionRadioIconButtonCreateHyperionRadioIconButton);
            arrayList.add(mAHyperionRadioIconButtonCreateHyperionRadioIconButton);
            mAHyperionRadioGroup.addRadioIconButton(mAHyperionRadioIconButtonCreateHyperionRadioIconButton);
            this = mAHyperionRadioGroup;
            customPositionalText = z;
        }
        MAHyperionRadioGroup mAHyperionRadioGroup2 = this;
        MADefaultRadioButtonSelectionRules defaultSelectionRules = config.getDefaultSelectionRules();
        if (Intrinsics.areEqual(defaultSelectionRules, MADefaultRadioButtonSelectionRules.SelectNone.INSTANCE)) {
            return;
        }
        if (!(defaultSelectionRules instanceof MADefaultRadioButtonSelectionRules.SelectRadioButton)) {
            if (!Intrinsics.areEqual(defaultSelectionRules, MADefaultRadioButtonSelectionRules.SelectFirstAvailable.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            if (config.getButtonConfigList().isEmpty()) {
                return;
            }
            mAHyperionRadioGroup2.check(((MAHyperionRadioIconButton) CollectionsKt.first(arrayList)).getId());
            return;
        }
        ?? radioButton = ((MADefaultRadioButtonSelectionRules.SelectRadioButton) config.getDefaultSelectionRules()).getRadioButton();
        if (arrayList.contains(radioButton)) {
            mAHyperionRadioGroup2.check(radioButton.getId());
        } else {
            mAHyperionRadioGroup2.addRadioIconButton(radioButton);
            mAHyperionRadioGroup2.check(radioButton.getId());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAHyperionRadioGroup(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAHyperionRadioGroup(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAHyperionRadioGroup(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.manager = new MARadioGroupManagerImpl();
        LayoutInflater.from(context).inflate(R.layout.ma_layout_hyperion_radio_group, this);
        setOrientation(1);
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003J9\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAHyperionRadioGroupConfig;", "", "buttonConfigList", "", "Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAHyperionRadioIconButtonConfig;", "defaultSelectionRules", "Lcom/disney/wdpro/ma/support/hyperion/group/selection_rules/MADefaultRadioButtonSelectionRules;", "accessibilityHelper", "Lcom/disney/wdpro/ma/support/hyperion/accessibility/MAHyperionRadioGroupAccessibilityHelper;", "marginLayoutParams", "Landroid/view/ViewGroup$MarginLayoutParams;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/support/hyperion/group/selection_rules/MADefaultRadioButtonSelectionRules;Lcom/disney/wdpro/ma/support/hyperion/accessibility/MAHyperionRadioGroupAccessibilityHelper;Landroid/view/ViewGroup$MarginLayoutParams;)V", "getButtonConfigList", "()Ljava/util/List;", "getDefaultSelectionRules", "()Lcom/disney/wdpro/ma/support/hyperion/group/selection_rules/MADefaultRadioButtonSelectionRules;", "getAccessibilityHelper", "()Lcom/disney/wdpro/ma/support/hyperion/accessibility/MAHyperionRadioGroupAccessibilityHelper;", "getMarginLayoutParams", "()Landroid/view/ViewGroup$MarginLayoutParams;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAHyperionRadioGroupConfig {

        @NotNull
        private final MAHyperionRadioGroupAccessibilityHelper accessibilityHelper;

        @NotNull
        private final List<MAHyperionRadioIconButtonConfig> buttonConfigList;

        @NotNull
        private final MADefaultRadioButtonSelectionRules defaultSelectionRules;

        @Nullable
        private final ViewGroup.MarginLayoutParams marginLayoutParams;

        public MAHyperionRadioGroupConfig(@NotNull List<MAHyperionRadioIconButtonConfig> list, @NotNull MADefaultRadioButtonSelectionRules mADefaultRadioButtonSelectionRules, @NotNull MAHyperionRadioGroupAccessibilityHelper mAHyperionRadioGroupAccessibilityHelper, @Nullable ViewGroup.MarginLayoutParams marginLayoutParams) {
            Intrinsics.checkNotNullParameter(list, "buttonConfigList");
            Intrinsics.checkNotNullParameter(mADefaultRadioButtonSelectionRules, "defaultSelectionRules");
            Intrinsics.checkNotNullParameter(mAHyperionRadioGroupAccessibilityHelper, "accessibilityHelper");
            this.buttonConfigList = list;
            this.defaultSelectionRules = mADefaultRadioButtonSelectionRules;
            this.accessibilityHelper = mAHyperionRadioGroupAccessibilityHelper;
            this.marginLayoutParams = marginLayoutParams;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MAHyperionRadioGroupConfig copy$default(MAHyperionRadioGroupConfig mAHyperionRadioGroupConfig, List list, MADefaultRadioButtonSelectionRules mADefaultRadioButtonSelectionRules, MAHyperionRadioGroupAccessibilityHelper mAHyperionRadioGroupAccessibilityHelper, ViewGroup.MarginLayoutParams marginLayoutParams, int i, Object obj) {
            if ((i & 1) != 0) {
                list = mAHyperionRadioGroupConfig.buttonConfigList;
            }
            if ((i & 2) != 0) {
                mADefaultRadioButtonSelectionRules = mAHyperionRadioGroupConfig.defaultSelectionRules;
            }
            if ((i & 4) != 0) {
                mAHyperionRadioGroupAccessibilityHelper = mAHyperionRadioGroupConfig.accessibilityHelper;
            }
            if ((i & 8) != 0) {
                marginLayoutParams = mAHyperionRadioGroupConfig.marginLayoutParams;
            }
            return mAHyperionRadioGroupConfig.copy(list, mADefaultRadioButtonSelectionRules, mAHyperionRadioGroupAccessibilityHelper, marginLayoutParams);
        }

        @NotNull
        public final List<MAHyperionRadioIconButtonConfig> component1() {
            return this.buttonConfigList;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MADefaultRadioButtonSelectionRules getDefaultSelectionRules() {
            return this.defaultSelectionRules;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MAHyperionRadioGroupAccessibilityHelper getAccessibilityHelper() {
            return this.accessibilityHelper;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final ViewGroup.MarginLayoutParams getMarginLayoutParams() {
            return this.marginLayoutParams;
        }

        @NotNull
        public final MAHyperionRadioGroupConfig copy(@NotNull List<MAHyperionRadioIconButtonConfig> buttonConfigList, @NotNull MADefaultRadioButtonSelectionRules defaultSelectionRules, @NotNull MAHyperionRadioGroupAccessibilityHelper accessibilityHelper, @Nullable ViewGroup.MarginLayoutParams marginLayoutParams) {
            Intrinsics.checkNotNullParameter(buttonConfigList, "buttonConfigList");
            Intrinsics.checkNotNullParameter(defaultSelectionRules, "defaultSelectionRules");
            Intrinsics.checkNotNullParameter(accessibilityHelper, "accessibilityHelper");
            return new MAHyperionRadioGroupConfig(buttonConfigList, defaultSelectionRules, accessibilityHelper, marginLayoutParams);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAHyperionRadioGroupConfig)) {
                return false;
            }
            MAHyperionRadioGroupConfig mAHyperionRadioGroupConfig = (MAHyperionRadioGroupConfig) other;
            return Intrinsics.areEqual(this.buttonConfigList, mAHyperionRadioGroupConfig.buttonConfigList) && Intrinsics.areEqual(this.defaultSelectionRules, mAHyperionRadioGroupConfig.defaultSelectionRules) && Intrinsics.areEqual(this.accessibilityHelper, mAHyperionRadioGroupConfig.accessibilityHelper) && Intrinsics.areEqual(this.marginLayoutParams, mAHyperionRadioGroupConfig.marginLayoutParams);
        }

        @NotNull
        public final MAHyperionRadioGroupAccessibilityHelper getAccessibilityHelper() {
            return this.accessibilityHelper;
        }

        @NotNull
        public final List<MAHyperionRadioIconButtonConfig> getButtonConfigList() {
            return this.buttonConfigList;
        }

        @NotNull
        public final MADefaultRadioButtonSelectionRules getDefaultSelectionRules() {
            return this.defaultSelectionRules;
        }

        @Nullable
        public final ViewGroup.MarginLayoutParams getMarginLayoutParams() {
            return this.marginLayoutParams;
        }

        public int hashCode() {
            int iHashCode = ((((this.buttonConfigList.hashCode() * 31) + this.defaultSelectionRules.hashCode()) * 31) + this.accessibilityHelper.hashCode()) * 31;
            ViewGroup.MarginLayoutParams marginLayoutParams = this.marginLayoutParams;
            return iHashCode + (marginLayoutParams == null ? 0 : marginLayoutParams.hashCode());
        }

        @NotNull
        public String toString() {
            return "MAHyperionRadioGroupConfig(buttonConfigList=" + this.buttonConfigList + ", defaultSelectionRules=" + this.defaultSelectionRules + ", accessibilityHelper=" + this.accessibilityHelper + ", marginLayoutParams=" + this.marginLayoutParams + ")";
        }

        public /* synthetic */ MAHyperionRadioGroupConfig(List list, MADefaultRadioButtonSelectionRules mADefaultRadioButtonSelectionRules, MAHyperionRadioGroupAccessibilityHelper mAHyperionRadioGroupAccessibilityHelper, ViewGroup.MarginLayoutParams marginLayoutParams, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i & 2) != 0 ? MADefaultRadioButtonSelectionRules.SelectNone.INSTANCE : mADefaultRadioButtonSelectionRules, (i & 4) != 0 ? new MAHyperionRadioGroupAccessibilityHelperImpl() : mAHyperionRadioGroupAccessibilityHelper, (i & 8) != 0 ? null : marginLayoutParams);
        }
    }

    public /* synthetic */ MAHyperionRadioGroup(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001/BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\t\u0010&\u001a\u00020\fHÆ\u0003J\t\u0010'\u001a\u00020\u000eHÆ\u0003J\t\u0010(\u001a\u00020\u0010HÆ\u0003J[\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010*\u001a\u00020\u000e2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAHyperionRadioIconButtonConfig;", "", "id", "", "displayedTextStyleConfig", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "messageTextStyleConfig", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "assetConfig", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;", "assetSize", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "isChecked", "", "padding", "Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAHyperionRadioIconButtonConfig$Padding;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;ZLcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAHyperionRadioIconButtonConfig$Padding;)V", "getId", "()Ljava/lang/String;", "getDisplayedTextStyleConfig", "()Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "getMessageTextStyleConfig", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getAssetConfig", "()Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;", "getAssetSize", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "()Z", "getPadding", "()Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAHyperionRadioIconButtonConfig$Padding;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "Padding", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAHyperionRadioIconButtonConfig {

        @NotNull
        private final MAAssetType asset;

        @NotNull
        private final MAAssetView.MAAssetViewConfig assetConfig;

        @NotNull
        private final MADimensionSpec assetSize;

        @NotNull
        private final MATextStyleConfig displayedTextStyleConfig;

        @NotNull
        private final String id;
        private final boolean isChecked;

        @Nullable
        private final MATextStyleConfig messageTextStyleConfig;

        @NotNull
        private final Padding padding;

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAHyperionRadioIconButtonConfig$Padding;", "", "start", "", "top", "end", "bottom", "<init>", "(IIII)V", "getStart", "()I", "getTop", "getEnd", "getBottom", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Padding {
            private final int bottom;
            private final int end;
            private final int start;
            private final int top;

            public Padding(int i, int i2, int i3, int i4) {
                this.start = i;
                this.top = i2;
                this.end = i3;
                this.bottom = i4;
            }

            public static /* synthetic */ Padding copy$default(Padding padding, int i, int i2, int i3, int i4, int i5, Object obj) {
                if ((i5 & 1) != 0) {
                    i = padding.start;
                }
                if ((i5 & 2) != 0) {
                    i2 = padding.top;
                }
                if ((i5 & 4) != 0) {
                    i3 = padding.end;
                }
                if ((i5 & 8) != 0) {
                    i4 = padding.bottom;
                }
                return padding.copy(i, i2, i3, i4);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getStart() {
                return this.start;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getTop() {
                return this.top;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final int getEnd() {
                return this.end;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final int getBottom() {
                return this.bottom;
            }

            @NotNull
            public final Padding copy(int start, int top, int end, int bottom) {
                return new Padding(start, top, end, bottom);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Padding)) {
                    return false;
                }
                Padding padding = (Padding) other;
                return this.start == padding.start && this.top == padding.top && this.end == padding.end && this.bottom == padding.bottom;
            }

            public final int getBottom() {
                return this.bottom;
            }

            public final int getEnd() {
                return this.end;
            }

            public final int getStart() {
                return this.start;
            }

            public final int getTop() {
                return this.top;
            }

            public int hashCode() {
                return (((((Integer.hashCode(this.start) * 31) + Integer.hashCode(this.top)) * 31) + Integer.hashCode(this.end)) * 31) + Integer.hashCode(this.bottom);
            }

            @NotNull
            public String toString() {
                return "Padding(start=" + this.start + ", top=" + this.top + ", end=" + this.end + ", bottom=" + this.bottom + ")";
            }
        }

        public MAHyperionRadioIconButtonConfig(@NotNull String str, @NotNull MATextStyleConfig mATextStyleConfig, @Nullable MATextStyleConfig mATextStyleConfig2, @NotNull MAAssetType mAAssetType, @NotNull MAAssetView.MAAssetViewConfig mAAssetViewConfig, @NotNull MADimensionSpec mADimensionSpec, boolean z, @NotNull Padding padding) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(mATextStyleConfig, "displayedTextStyleConfig");
            Intrinsics.checkNotNullParameter(mAAssetType, "asset");
            Intrinsics.checkNotNullParameter(mAAssetViewConfig, "assetConfig");
            Intrinsics.checkNotNullParameter(mADimensionSpec, "assetSize");
            Intrinsics.checkNotNullParameter(padding, "padding");
            this.id = str;
            this.displayedTextStyleConfig = mATextStyleConfig;
            this.messageTextStyleConfig = mATextStyleConfig2;
            this.asset = mAAssetType;
            this.assetConfig = mAAssetViewConfig;
            this.assetSize = mADimensionSpec;
            this.isChecked = z;
            this.padding = padding;
        }

        public static /* synthetic */ MAHyperionRadioIconButtonConfig copy$default(MAHyperionRadioIconButtonConfig mAHyperionRadioIconButtonConfig, String str, MATextStyleConfig mATextStyleConfig, MATextStyleConfig mATextStyleConfig2, MAAssetType mAAssetType, MAAssetView.MAAssetViewConfig mAAssetViewConfig, MADimensionSpec mADimensionSpec, boolean z, Padding padding, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mAHyperionRadioIconButtonConfig.id;
            }
            if ((i & 2) != 0) {
                mATextStyleConfig = mAHyperionRadioIconButtonConfig.displayedTextStyleConfig;
            }
            if ((i & 4) != 0) {
                mATextStyleConfig2 = mAHyperionRadioIconButtonConfig.messageTextStyleConfig;
            }
            if ((i & 8) != 0) {
                mAAssetType = mAHyperionRadioIconButtonConfig.asset;
            }
            if ((i & 16) != 0) {
                mAAssetViewConfig = mAHyperionRadioIconButtonConfig.assetConfig;
            }
            if ((i & 32) != 0) {
                mADimensionSpec = mAHyperionRadioIconButtonConfig.assetSize;
            }
            if ((i & 64) != 0) {
                z = mAHyperionRadioIconButtonConfig.isChecked;
            }
            if ((i & 128) != 0) {
                padding = mAHyperionRadioIconButtonConfig.padding;
            }
            boolean z2 = z;
            Padding padding2 = padding;
            MAAssetView.MAAssetViewConfig mAAssetViewConfig2 = mAAssetViewConfig;
            MADimensionSpec mADimensionSpec2 = mADimensionSpec;
            return mAHyperionRadioIconButtonConfig.copy(str, mATextStyleConfig, mATextStyleConfig2, mAAssetType, mAAssetViewConfig2, mADimensionSpec2, z2, padding2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MATextStyleConfig getDisplayedTextStyleConfig() {
            return this.displayedTextStyleConfig;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MATextStyleConfig getMessageTextStyleConfig() {
            return this.messageTextStyleConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final MAAssetView.MAAssetViewConfig getAssetConfig() {
            return this.assetConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final MADimensionSpec getAssetSize() {
            return this.assetSize;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getIsChecked() {
            return this.isChecked;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Padding getPadding() {
            return this.padding;
        }

        @NotNull
        public final MAHyperionRadioIconButtonConfig copy(@NotNull String id, @NotNull MATextStyleConfig displayedTextStyleConfig, @Nullable MATextStyleConfig messageTextStyleConfig, @NotNull MAAssetType asset, @NotNull MAAssetView.MAAssetViewConfig assetConfig, @NotNull MADimensionSpec assetSize, boolean isChecked, @NotNull Padding padding) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(displayedTextStyleConfig, "displayedTextStyleConfig");
            Intrinsics.checkNotNullParameter(asset, "asset");
            Intrinsics.checkNotNullParameter(assetConfig, "assetConfig");
            Intrinsics.checkNotNullParameter(assetSize, "assetSize");
            Intrinsics.checkNotNullParameter(padding, "padding");
            return new MAHyperionRadioIconButtonConfig(id, displayedTextStyleConfig, messageTextStyleConfig, asset, assetConfig, assetSize, isChecked, padding);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAHyperionRadioIconButtonConfig)) {
                return false;
            }
            MAHyperionRadioIconButtonConfig mAHyperionRadioIconButtonConfig = (MAHyperionRadioIconButtonConfig) other;
            return Intrinsics.areEqual(this.id, mAHyperionRadioIconButtonConfig.id) && Intrinsics.areEqual(this.displayedTextStyleConfig, mAHyperionRadioIconButtonConfig.displayedTextStyleConfig) && Intrinsics.areEqual(this.messageTextStyleConfig, mAHyperionRadioIconButtonConfig.messageTextStyleConfig) && Intrinsics.areEqual(this.asset, mAHyperionRadioIconButtonConfig.asset) && Intrinsics.areEqual(this.assetConfig, mAHyperionRadioIconButtonConfig.assetConfig) && Intrinsics.areEqual(this.assetSize, mAHyperionRadioIconButtonConfig.assetSize) && this.isChecked == mAHyperionRadioIconButtonConfig.isChecked && Intrinsics.areEqual(this.padding, mAHyperionRadioIconButtonConfig.padding);
        }

        @NotNull
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        public final MAAssetView.MAAssetViewConfig getAssetConfig() {
            return this.assetConfig;
        }

        @NotNull
        public final MADimensionSpec getAssetSize() {
            return this.assetSize;
        }

        @NotNull
        public final MATextStyleConfig getDisplayedTextStyleConfig() {
            return this.displayedTextStyleConfig;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @Nullable
        public final MATextStyleConfig getMessageTextStyleConfig() {
            return this.messageTextStyleConfig;
        }

        @NotNull
        public final Padding getPadding() {
            return this.padding;
        }

        public int hashCode() {
            int iHashCode = ((this.id.hashCode() * 31) + this.displayedTextStyleConfig.hashCode()) * 31;
            MATextStyleConfig mATextStyleConfig = this.messageTextStyleConfig;
            return ((((((((((iHashCode + (mATextStyleConfig == null ? 0 : mATextStyleConfig.hashCode())) * 31) + this.asset.hashCode()) * 31) + this.assetConfig.hashCode()) * 31) + this.assetSize.hashCode()) * 31) + Boolean.hashCode(this.isChecked)) * 31) + this.padding.hashCode();
        }

        public final boolean isChecked() {
            return this.isChecked;
        }

        @NotNull
        public String toString() {
            return "MAHyperionRadioIconButtonConfig(id=" + this.id + ", displayedTextStyleConfig=" + this.displayedTextStyleConfig + ", messageTextStyleConfig=" + this.messageTextStyleConfig + ", asset=" + this.asset + ", assetConfig=" + this.assetConfig + ", assetSize=" + this.assetSize + ", isChecked=" + this.isChecked + ", padding=" + this.padding + ")";
        }

        public /* synthetic */ MAHyperionRadioIconButtonConfig(String str, MATextStyleConfig mATextStyleConfig, MATextStyleConfig mATextStyleConfig2, MAAssetType mAAssetType, MAAssetView.MAAssetViewConfig mAAssetViewConfig, MADimensionSpec mADimensionSpec, boolean z, Padding padding, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, mATextStyleConfig, mATextStyleConfig2, mAAssetType, mAAssetViewConfig, mADimensionSpec, z, (i & 128) != 0 ? new Padding(0, 0, 0, DpPxHelperExtensionsKt.getDp(16)) : padding);
        }
    }
}
