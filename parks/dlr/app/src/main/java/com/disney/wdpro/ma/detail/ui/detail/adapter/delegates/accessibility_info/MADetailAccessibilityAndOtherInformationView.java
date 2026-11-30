package com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.accessibility_info;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.ma.detail.ui.databinding.PassDetailsAccessibilityInfoListItemBinding;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.accessibility_info.MADetailAccessibilityAndOtherInformationView;
import com.disney.wdpro.ma.detail.ui.detail.models.MAAccessibilityInfoUIModel;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.ma.support.images.peptasia.MAPeptasiaHexToPeptasiaIconMapper;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.support.util.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 &2\u00020\u0001:\u0001&B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\\\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u00182\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\"J\u0010\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\nH\u0002J\u0010\u0010%\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\nH\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/accessibility_info/MADetailAccessibilityAndOtherInformationView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/ma/detail/ui/databinding/PassDetailsAccessibilityInfoListItemBinding;", "closedIcon", "", "openIcon", "setupView", "", "imageLoader", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "peptasiaIconMapper", "Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "accessibilityOtherInfoHeaderText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "accessibilityHeaderText", "accessibilityItems", "", "Lcom/disney/wdpro/ma/detail/ui/detail/models/MAAccessibilityInfoUIModel;", "hasHealthConcerns", "", "warningHeading", "warningMessage", "headerClickListener", "Lkotlin/Function0;", "setAccessibilitySectionVisibility", "visibility", "setWarningGroupVisibility", "Companion", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MADetailAccessibilityAndOtherInformationView extends ConstraintLayout {
    private static final int DEBOUNCED_CONTAINER_CLICK_INTERVAL_IN_MILLIS = 50;

    @NotNull
    private final PassDetailsAccessibilityInfoListItemBinding binding;

    @NotNull
    private final String closedIcon;

    @NotNull
    private final String openIcon;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MADetailAccessibilityAndOtherInformationView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void setAccessibilitySectionVisibility(int visibility) {
        this.binding.accessibilityHeading.setVisibility(visibility);
        this.binding.accessibilityItemsRecyclerView.setVisibility(visibility);
    }

    private final void setWarningGroupVisibility(int visibility) {
        this.binding.accessibilityWarningIconView.setVisibility(visibility);
        this.binding.accessibilityWarningTitle.setVisibility(visibility);
        this.binding.accessibilityWarningDescription.setVisibility(visibility);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit setupView$lambda$0(Function0 function0, MADetailAccessibilityAndOtherInformationView mADetailAccessibilityAndOtherInformationView, String str, String str2, boolean z) {
        if (function0 != null) {
            function0.invoke();
        }
        if (mADetailAccessibilityAndOtherInformationView.binding.accessibilityHeading.getVisibility() == 0) {
            mADetailAccessibilityAndOtherInformationView.binding.accessibilityNorgieIconView.setText(str);
            mADetailAccessibilityAndOtherInformationView.setAccessibilitySectionVisibility(8);
            mADetailAccessibilityAndOtherInformationView.setWarningGroupVisibility(8);
        } else {
            mADetailAccessibilityAndOtherInformationView.binding.accessibilityNorgieIconView.setText(str2);
            mADetailAccessibilityAndOtherInformationView.setAccessibilitySectionVisibility(0);
            if (z) {
                mADetailAccessibilityAndOtherInformationView.setWarningGroupVisibility(0);
            } else {
                mADetailAccessibilityAndOtherInformationView.setWarningGroupVisibility(8);
            }
            if (b.r(mADetailAccessibilityAndOtherInformationView.getContext()).w()) {
                mADetailAccessibilityAndOtherInformationView.binding.accessibilityView.sendAccessibilityEvent(8);
                mADetailAccessibilityAndOtherInformationView.binding.accessibilityView.sendAccessibilityEvent(32768);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence setupView$lambda$1(MAAccessibilityInfoUIModel mAAccessibilityInfoUIModel) {
        Intrinsics.checkNotNullParameter(mAAccessibilityInfoUIModel, "it");
        return mAAccessibilityInfoUIModel.getDescription();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setupView(@NotNull MAImageLoader imageLoader, @NotNull MAPeptasiaHexToPeptasiaIconMapper peptasiaIconMapper, @NotNull TextWithAccessibility accessibilityOtherInfoHeaderText, @NotNull TextWithAccessibility accessibilityHeaderText, @NotNull List<MAAccessibilityInfoUIModel> accessibilityItems, final boolean hasHealthConcerns, @NotNull TextWithAccessibility warningHeading, @NotNull TextWithAccessibility warningMessage, @Nullable final Function0<Unit> headerClickListener) {
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        Intrinsics.checkNotNullParameter(peptasiaIconMapper, "peptasiaIconMapper");
        Intrinsics.checkNotNullParameter(accessibilityOtherInfoHeaderText, "accessibilityOtherInfoHeaderText");
        Intrinsics.checkNotNullParameter(accessibilityHeaderText, "accessibilityHeaderText");
        Intrinsics.checkNotNullParameter(accessibilityItems, "accessibilityItems");
        Intrinsics.checkNotNullParameter(warningHeading, "warningHeading");
        Intrinsics.checkNotNullParameter(warningMessage, "warningMessage");
        MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon = (MAImageAssetType.MAPeptasiaIcon) ResultKt.getData(peptasiaIconMapper.transform(this.closedIcon));
        final String peptasiaText = mAPeptasiaIcon != null ? mAPeptasiaIcon.getPeptasiaText() : null;
        MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon2 = (MAImageAssetType.MAPeptasiaIcon) ResultKt.getData(peptasiaIconMapper.transform(this.openIcon));
        final String peptasiaText2 = mAPeptasiaIcon2 != null ? mAPeptasiaIcon2.getPeptasiaText() : null;
        this.binding.accessibilityOtherInfoHeading.setText(accessibilityOtherInfoHeaderText.getText());
        this.binding.accessibilityNorgieIconView.setText(peptasiaText);
        this.binding.accessibilityWarningTitle.setText(warningHeading.getText());
        this.binding.accessibilityWarningDescription.setText(warningMessage.getText());
        setAccessibilitySectionVisibility(8);
        setWarningGroupVisibility(8);
        this.binding.accessibilityHeading.setText(accessibilityHeaderText.getText());
        MAPassDetailsAccessibilityInfoItemAdapter mAPassDetailsAccessibilityInfoItemAdapter = new MAPassDetailsAccessibilityInfoItemAdapter(accessibilityItems, imageLoader);
        this.binding.accessibilityItemsRecyclerView.setHasFixedSize(true);
        this.binding.accessibilityItemsRecyclerView.setAdapter(mAPassDetailsAccessibilityInfoItemAdapter);
        this.binding.accessibilityItemsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        mAPassDetailsAccessibilityInfoItemAdapter.notifyDataSetChanged();
        View view = this.binding.accessibilityOtherInfoHeaderContainer;
        Intrinsics.checkNotNullExpressionValue(view, "accessibilityOtherInfoHeaderContainer");
        ViewExtensionsKt.setOnDebouncedClickListener(view, DEBOUNCED_CONTAINER_CLICK_INTERVAL_IN_MILLIS, new Function0() { // from class: bz.a
            public final Object invoke() {
                return MADetailAccessibilityAndOtherInformationView.setupView$lambda$0(headerClickListener, this, peptasiaText, peptasiaText2, hasHealthConcerns);
            }
        });
        String str = accessibilityHeaderText.getAccessibilityText() + CollectionsKt.joinToString$default(accessibilityItems, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: bz.b
            public final Object invoke(Object obj) {
                return MADetailAccessibilityAndOtherInformationView.setupView$lambda$1((MAAccessibilityInfoUIModel) obj);
            }
        }, 31, (Object) null);
        if (hasHealthConcerns) {
            str = str + warningHeading.getAccessibilityText() + warningMessage.getAccessibilityText();
        }
        this.binding.accessibilityOtherInfoHeaderContainer.setContentDescription(accessibilityOtherInfoHeaderText.getAccessibilityText());
        this.binding.accessibilityView.setContentDescription(str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MADetailAccessibilityAndOtherInformationView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MADetailAccessibilityAndOtherInformationView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.closedIcon = "E316";
        this.openIcon = "E325";
        PassDetailsAccessibilityInfoListItemBinding passDetailsAccessibilityInfoListItemBindingInflate = PassDetailsAccessibilityInfoListItemBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(passDetailsAccessibilityInfoListItemBindingInflate, "inflate(...)");
        this.binding = passDetailsAccessibilityInfoListItemBindingInflate;
    }
}
