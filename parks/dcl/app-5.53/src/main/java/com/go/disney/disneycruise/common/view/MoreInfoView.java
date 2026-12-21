package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.CardTitleSubtitleViewState;
import com.go.disney.disneycruise.common.model.CardTitleSubtitleWithTextAppearance;
import com.go.disney.disneycruise.common.model.CommonPleaseNote;
import com.go.disney.disneycruise.common.model.CommonPleaseNoteViewState;
import com.go.disney.disneycruise.common.model.MoreInfoItem;
import com.go.disney.disneycruise.common.model.MoreInfoViewState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MoreInfoView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/common/view/MoreInfoView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "", "readAttributes", "(Landroid/util/AttributeSet;I)V", "Lcom/go/disney/disneycruise/common/model/MoreInfoViewState;", "moreInfoViewState", "render", "(Lcom/go/disney/disneycruise/common/model/MoreInfoViewState;)V", "Lcom/go/disney/disneycruise/common/view/CardTitleSubtitleView;", "cardTitleSubtitleView", "Lcom/go/disney/disneycruise/common/view/CardTitleSubtitleView;", "Lcom/go/disney/disneycruise/common/view/CommonPleaseNoteView;", "commonPleaseNoteView", "Lcom/go/disney/disneycruise/common/view/CommonPleaseNoteView;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class MoreInfoView extends LinearLayout {
    private final CardTitleSubtitleView cardTitleSubtitleView;
    private final CommonPleaseNoteView commonPleaseNoteView;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoreInfoView(Context context, AttributeSet attributeSet) throws NoWhenBranchMatchedException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        LayoutInflater.from(getContext()).inflate(R$layout.view_common_more_info_view, (ViewGroup) this, true);
        this.cardTitleSubtitleView = (CardTitleSubtitleView) findViewById(R$id.cardTitleSubtitleView);
        this.commonPleaseNoteView = (CommonPleaseNoteView) findViewById(R$id.commonPleaseNoteView);
        readAttributes(attributeSet, 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void readAttributes(AttributeSet attrs, int defStyle) throws NoWhenBranchMatchedException {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.MoreInfoView, defStyle, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.MoreInfoView_titleTextMoreInfo);
        String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.MoreInfoView_subtitleTextMoreInfo);
        String string3 = typedArrayObtainStyledAttributes.getString(R$styleable.MoreInfoView_middleTextMoreInfo);
        int i = R$styleable.MoreInfoView_titlePaddingMoreInfo;
        TextView subtitle_view = this.cardTitleSubtitleView.getSubtitle_view();
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(i, subtitle_view != null ? subtitle_view.getPaddingTop() : 0.0f);
        int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.MoreInfoView_titlePaddingLeftMoreInfo, 0.0f);
        int dimension3 = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.MoreInfoView_titlePaddingRightMoreInfo, 0.0f);
        int dimension4 = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.MoreInfoView_titlePaddingTopMoreInfo, 0.0f);
        int dimension5 = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.MoreInfoView_titlePaddingBottomMoreInfo, 0.0f);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MoreInfoView_titleTextAppearanceMoreInfo, R$style.Polaris_TextAvenir_S_4_A);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MoreInfoView_subtitleTextAppearanceMoreInfo, R$style.Polaris_TextAvenir_B_4_A);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MoreInfoView_middleTextAppearanceMoreInfo, R$style.Polaris_TextAvenir_B_4_A);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MoreInfoView_middleTextVisibilityMoreInfo, false);
        String string4 = typedArrayObtainStyledAttributes.getString(R$styleable.MoreInfoView_listItemOrdinalTitle);
        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MoreInfoView_listItemOrdinalTitleTextAppearance, R$style.Polaris_TextAvenir_B_3_N);
        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MoreInfoView_listItemOrdinalBackground, R.color.white);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MoreInfoView_listItemOrdinalWithDividers, false);
        typedArrayObtainStyledAttributes.recycle();
        render(new MoreInfoItem(new CardTitleSubtitleWithTextAppearance(string, string2, string3, Integer.valueOf(resourceId), Integer.valueOf(resourceId2), Integer.valueOf(resourceId3), z, Integer.valueOf(dimension), Integer.valueOf(dimension2), Integer.valueOf(dimension3), Integer.valueOf(dimension4), Integer.valueOf(dimension5), null, false, false, null, null, null, null, null, null, null, null, null, 16773120, null), new CommonPleaseNote(string4, null, Integer.valueOf(resourceId4), Integer.valueOf(resourceId5), Boolean.valueOf(z2), null, null, null, 226, null)));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void render(MoreInfoViewState moreInfoViewState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(moreInfoViewState, "moreInfoViewState");
        if (!(moreInfoViewState instanceof MoreInfoItem)) {
            throw new NoWhenBranchMatchedException();
        }
        MoreInfoItem moreInfoItem = (MoreInfoItem) moreInfoViewState;
        CardTitleSubtitleViewState titleSubtitleViewState = moreInfoItem.getTitleSubtitleViewState();
        if (titleSubtitleViewState != null) {
            this.cardTitleSubtitleView.render(titleSubtitleViewState);
        }
        CommonPleaseNoteViewState commonPleaseNoteViewState = moreInfoItem.getCommonPleaseNoteViewState();
        if (commonPleaseNoteViewState != null) {
            this.commonPleaseNoteView.render(commonPleaseNoteViewState);
        }
    }
}
