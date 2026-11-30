package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.profile_ui.R$dimen;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.common.adapter.CommonPleaseNoteDescriptionAdapter;
import com.go.disney.disneycruise.common.model.CommonPleaseNote;
import com.go.disney.disneycruise.common.model.CommonPleaseNoteViewState;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CommonPleaseNoteView.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R.\u0010\u001b\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/go/disney/disneycruise/common/view/CommonPleaseNoteView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "", "readAttributes", "(Landroid/util/AttributeSet;I)V", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "descriptions", "setDescriptions", "(Ljava/util/List;)V", "Lcom/go/disney/disneycruise/common/model/CommonPleaseNoteViewState;", "commonPleaseNoteViewState", "render", "(Lcom/go/disney/disneycruise/common/model/CommonPleaseNoteViewState;)V", "Lcom/go/disney/disneycruise/common/adapter/CommonPleaseNoteDescriptionAdapter;", "commonPleaseNoteDescriptionAdapter", "Lcom/go/disney/disneycruise/common/adapter/CommonPleaseNoteDescriptionAdapter;", "", "value", "titleString", "Ljava/lang/String;", "getTitleString", "()Ljava/lang/String;", "setTitleString", "(Ljava/lang/String;)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCommonPleaseNoteView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonPleaseNoteView.kt\ncom/go/disney/disneycruise/common/view/CommonPleaseNoteView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,139:1\n1#2:140\n*E\n"})
public final class CommonPleaseNoteView extends ConstraintLayout {
    private final CommonPleaseNoteDescriptionAdapter commonPleaseNoteDescriptionAdapter;
    private String titleString;

    public final String getTitleString() {
        return this.titleString;
    }

    public final void setTitleString(String str) {
        int i;
        this.titleString = str;
        TextView textView = (TextView) findViewById(R$id.title_textView);
        if (textView != null) {
            if (str != null) {
                TextView textView2 = (TextView) findViewById(R$id.title_textView);
                if (textView2 != null) {
                    textView2.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    public final void setDescriptions(List<? extends RecyclerViewType> descriptions) {
        Intrinsics.checkNotNullParameter(descriptions, "descriptions");
        this.commonPleaseNoteDescriptionAdapter.setItemsAndNotify(descriptions);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonPleaseNoteView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        CommonPleaseNoteDescriptionAdapter commonPleaseNoteDescriptionAdapter = new CommonPleaseNoteDescriptionAdapter();
        this.commonPleaseNoteDescriptionAdapter = commonPleaseNoteDescriptionAdapter;
        LayoutInflater.from(getContext()).inflate(R$layout.view_common_please_note, (ViewGroup) this, true);
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.description_recycler_view);
        if (recyclerView != null) {
            recyclerView.setAdapter(commonPleaseNoteDescriptionAdapter);
        }
        RecyclerView recyclerView2 = (RecyclerView) findViewById(R$id.description_recycler_view);
        if (recyclerView2 != null) {
            recyclerView2.setHasFixedSize(true);
        }
        readAttributes(attrs, 0);
    }

    private final void readAttributes(AttributeSet attrs, int defStyle) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.CommonPleaseNoteView, defStyle, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.CommonPleaseNoteView_commonPleaseNoteTitle);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.CommonPleaseNoteView_commonPleaseNoteTitleTextAppearance, R$style.Polaris_TextAvenir_B_3_N);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.CommonPleaseNoteView_commonPleaseNoteBackground, R$color.polaris_background_grey);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CommonPleaseNoteView_commonPleaseNoteWithDividers, true);
        typedArrayObtainStyledAttributes.recycle();
        render(new CommonPleaseNote(string, null, Integer.valueOf(resourceId), Integer.valueOf(resourceId2), Boolean.valueOf(z), null, null, null, 226, null));
    }

    public final void render(CommonPleaseNoteViewState commonPleaseNoteViewState) {
        Intrinsics.checkNotNullParameter(commonPleaseNoteViewState, "commonPleaseNoteViewState");
        if (!(commonPleaseNoteViewState instanceof CommonPleaseNote)) {
            throw new NoWhenBranchMatchedException();
        }
        CommonPleaseNote commonPleaseNote = (CommonPleaseNote) commonPleaseNoteViewState;
        setTitleString(commonPleaseNote.getTitle());
        List<RecyclerViewType> listItemWithOrdinalViewRMs = commonPleaseNote.getListItemWithOrdinalViewRMs();
        if (listItemWithOrdinalViewRMs == null) {
            listItemWithOrdinalViewRMs = CollectionsKt.emptyList();
        }
        setDescriptions(listItemWithOrdinalViewRMs);
        Integer titleTextAppearance = commonPleaseNote.getTitleTextAppearance();
        if (titleTextAppearance != null) {
            int iIntValue = titleTextAppearance.intValue();
            TextView textView = (TextView) findViewById(R$id.title_textView);
            if (textView != null) {
                textView.setTextAppearance(iIntValue);
            }
        }
        Integer background = commonPleaseNote.getBackground();
        if (background != null) {
            int iIntValue2 = background.intValue();
            ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R$id.commonPleaseNoteLayout);
            if (constraintLayout != null) {
                constraintLayout.setBackgroundResource(iIntValue2);
            }
        }
        if (commonPleaseNote.getWithDividers() == null || Intrinsics.areEqual(commonPleaseNote.getWithDividers(), Boolean.TRUE)) {
            View viewFindViewById = findViewById(R$id.top_bar);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
            View viewFindViewById2 = findViewById(R$id.bottom_bar);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(0);
            }
        } else {
            View viewFindViewById3 = findViewById(R$id.top_bar);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(8);
            }
            View viewFindViewById4 = findViewById(R$id.bottom_bar);
            if (viewFindViewById4 != null) {
                viewFindViewById4.setVisibility(8);
            }
        }
        if (Intrinsics.areEqual(commonPleaseNote.getWithoutTopAndBottomMargins(), Boolean.TRUE)) {
            TextView textView2 = (TextView) findViewById(R$id.title_textView);
            ViewGroup.LayoutParams layoutParams = textView2 != null ? textView2.getLayoutParams() : null;
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = getContext().getResources().getDimensionPixelSize(R$dimen.zero_dimension);
            TextView textView3 = (TextView) findViewById(R$id.title_textView);
            if (textView3 != null) {
                textView3.setLayoutParams(marginLayoutParams);
            }
            RecyclerView recyclerView = (RecyclerView) findViewById(R$id.description_recycler_view);
            ViewGroup.LayoutParams layoutParams2 = recyclerView != null ? recyclerView.getLayoutParams() : null;
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.bottomMargin = getContext().getResources().getDimensionPixelSize(R$dimen.zero_dimension);
            RecyclerView recyclerView2 = (RecyclerView) findViewById(R$id.description_recycler_view);
            if (recyclerView2 != null) {
                recyclerView2.setLayoutParams(marginLayoutParams2);
            }
        }
        Integer listItemsTopMargin = commonPleaseNote.getListItemsTopMargin();
        if (listItemsTopMargin != null) {
            int iIntValue3 = listItemsTopMargin.intValue();
            RecyclerView recyclerView3 = (RecyclerView) findViewById(R$id.description_recycler_view);
            ViewGroup.LayoutParams layoutParams3 = recyclerView3 != null ? recyclerView3.getLayoutParams() : null;
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = getContext().getResources().getDimensionPixelSize(iIntValue3);
        }
        Integer listItemsMarginStart = commonPleaseNote.getListItemsMarginStart();
        if (listItemsMarginStart != null) {
            int iIntValue4 = listItemsMarginStart.intValue();
            RecyclerView recyclerView4 = (RecyclerView) findViewById(R$id.description_recycler_view);
            ViewGroup.LayoutParams layoutParams4 = recyclerView4 != null ? recyclerView4.getLayoutParams() : null;
            Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams4).setMarginStart(getContext().getResources().getDimensionPixelSize(iIntValue4));
        }
    }
}
