package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.ListItemOrdinalDescription;
import com.go.disney.disneycruise.common.model.ListItemOrdinalDescriptionWithTheme;
import com.go.disney.disneycruise.common.model.ListItemWithOrdinalViewState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ListItemWithOrdinal.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R.\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R.\u0010\u0019\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R*\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010\"\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R*\u0010%\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010!R*\u0010(\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001d\u001a\u0004\b)\u0010\u001f\"\u0004\b*\u0010!R*\u0010+\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010\u001d\u001a\u0004\b,\u0010\u001f\"\u0004\b-\u0010!R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00100¨\u00062"}, d2 = {"Lcom/go/disney/disneycruise/common/view/ListItemWithOrdinal;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "", "readAttributes", "(Landroid/util/AttributeSet;I)V", "Lcom/go/disney/disneycruise/common/model/ListItemWithOrdinalViewState;", "listItemWithOrdinalViewState", "render", "(Lcom/go/disney/disneycruise/common/model/ListItemWithOrdinalViewState;)V", "", "value", "ordinalString", "Ljava/lang/String;", "getOrdinalString", "()Ljava/lang/String;", "setOrdinalString", "(Ljava/lang/String;)V", "descriptionString", "getDescriptionString", "setDescriptionString", "ordinalPadding", "I", "getOrdinalPadding", "()I", "setOrdinalPadding", "(I)V", "marginStart", "getMarginStart", "setMarginStart", "bottomMargin", "getBottomMargin", "setBottomMargin", "marginTop", "getMarginTop", "setMarginTop", "marginEnd", "getMarginEnd", "setMarginEnd", "Landroid/widget/TextView;", "ordinal_textView", "Landroid/widget/TextView;", "description_textView", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nListItemWithOrdinal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListItemWithOrdinal.kt\ncom/go/disney/disneycruise/common/view/ListItemWithOrdinal\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,198:1\n1#2:199\n*E\n"})
public final class ListItemWithOrdinal extends ConstraintLayout {
    private int bottomMargin;
    private String descriptionString;
    private final TextView description_textView;
    private int marginEnd;
    private int marginStart;
    private int marginTop;
    private int ordinalPadding;
    private String ordinalString;
    private final TextView ordinal_textView;

    public final String getOrdinalString() {
        return this.ordinalString;
    }

    public final void setOrdinalString(String str) {
        int i;
        this.ordinalString = str;
        TextView textView = this.ordinal_textView;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    public final String getDescriptionString() {
        return this.descriptionString;
    }

    public final void setDescriptionString(String str) {
        int i;
        this.descriptionString = str;
        TextView textView = this.description_textView;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    public final int getOrdinalPadding() {
        return this.ordinalPadding;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setOrdinalPadding(int i) {
        this.ordinalPadding = i;
        try {
            TextView textView = this.ordinal_textView;
            if (textView != null) {
                int paddingStart = textView != null ? textView.getPaddingStart() : 0;
                TextView textView2 = this.ordinal_textView;
                int paddingTop = textView2 != null ? textView2.getPaddingTop() : 0;
                int dimensionPixelSize = getResources().getDimensionPixelSize(i);
                TextView textView3 = this.ordinal_textView;
                textView.setPadding(paddingStart, paddingTop, dimensionPixelSize, textView3 != null ? textView3.getPaddingBottom() : 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final int getMarginStart() {
        return this.marginStart;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setMarginStart(int i) {
        this.marginStart = i;
        try {
            ConstraintLayout.LayoutParams layoutParams = this.ordinal_textView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = layoutParams;
            layoutParams2.setMarginStart(getResources().getDimensionPixelSize(i));
            this.ordinal_textView.setLayoutParams(layoutParams2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final int getBottomMargin() {
        return this.bottomMargin;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setBottomMargin(int i) {
        this.bottomMargin = i;
        try {
            ConstraintLayout.LayoutParams layoutParams = this.description_textView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = layoutParams;
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = getResources().getDimensionPixelSize(i);
            this.description_textView.setLayoutParams(layoutParams2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final int getMarginTop() {
        return this.marginTop;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setMarginTop(int i) {
        this.marginTop = i;
        try {
            ConstraintLayout.LayoutParams layoutParams = this.description_textView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = layoutParams;
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = getResources().getDimensionPixelSize(i);
            this.description_textView.setLayoutParams(layoutParams2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final int getMarginEnd() {
        return this.marginEnd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setMarginEnd(int i) {
        this.marginEnd = i;
        try {
            ConstraintLayout.LayoutParams layoutParams = this.description_textView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = layoutParams;
            layoutParams2.setMarginEnd(getResources().getDimensionPixelSize(i));
            this.description_textView.setLayoutParams(layoutParams2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ListItemWithOrdinal(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        int i = R.dimen.margin_normal;
        this.ordinalPadding = i;
        this.marginStart = i;
        this.bottomMargin = i;
        this.marginTop = i;
        this.marginEnd = i;
        LayoutInflater.from(getContext()).inflate(R$layout.view_list_item_with_ordinal, (ViewGroup) this, true);
        this.ordinal_textView = (TextView) findViewById(R$id.ordinal_textView);
        this.description_textView = (TextView) findViewById(R$id.description_textView);
        readAttributes(attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void readAttributes(AttributeSet attrs, int defStyle) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.ListItemWithOrdinal, defStyle, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.ListItemWithOrdinal_listItemOrdinal);
        String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.ListItemWithOrdinal_listItemDescriptionText);
        int i = R$styleable.ListItemWithOrdinal_ordinalPadding;
        TextView textView = this.ordinal_textView;
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(i, textView != null ? textView.getPaddingEnd() : 0.0f);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.ListItemWithOrdinal_listItemOrdinalTextAppearance, R$style.Polaris_TextAvenir_B_4_N);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.ListItemWithOrdinal_listItemDescriptionTextAppearance, R$style.Polaris_TextAvenir_B_4_N);
        typedArrayObtainStyledAttributes.recycle();
        render(new ListItemOrdinalDescriptionWithTheme(string, string2, Integer.valueOf(resourceId), Integer.valueOf(resourceId2), Integer.valueOf(dimension), null, null, null, null, 480, null));
    }

    public final void render(ListItemWithOrdinalViewState listItemWithOrdinalViewState) {
        Intrinsics.checkNotNullParameter(listItemWithOrdinalViewState, "listItemWithOrdinalViewState");
        if (listItemWithOrdinalViewState instanceof ListItemOrdinalDescription) {
            ListItemOrdinalDescription listItemOrdinalDescription = (ListItemOrdinalDescription) listItemWithOrdinalViewState;
            setOrdinalString(listItemOrdinalDescription.getOrdinal());
            setDescriptionString(listItemOrdinalDescription.getDescription());
            Integer marginBottom = listItemOrdinalDescription.getMarginBottom();
            if (marginBottom != null) {
                setBottomMargin(marginBottom.intValue());
                return;
            }
            return;
        }
        if (!(listItemWithOrdinalViewState instanceof ListItemOrdinalDescriptionWithTheme)) {
            throw new NoWhenBranchMatchedException();
        }
        ListItemOrdinalDescriptionWithTheme listItemOrdinalDescriptionWithTheme = (ListItemOrdinalDescriptionWithTheme) listItemWithOrdinalViewState;
        setOrdinalString(listItemOrdinalDescriptionWithTheme.getOrdinal());
        setDescriptionString(listItemOrdinalDescriptionWithTheme.getDescription());
        Integer ordinalTextAppearance = listItemOrdinalDescriptionWithTheme.getOrdinalTextAppearance();
        if (ordinalTextAppearance != null) {
            int iIntValue = ordinalTextAppearance.intValue();
            TextView textView = this.ordinal_textView;
            if (textView != null) {
                textView.setTextAppearance(iIntValue);
            }
        }
        Integer descriptionTextAppearance = listItemOrdinalDescriptionWithTheme.getDescriptionTextAppearance();
        if (descriptionTextAppearance != null) {
            int iIntValue2 = descriptionTextAppearance.intValue();
            TextView textView2 = this.description_textView;
            if (textView2 != null) {
                textView2.setTextAppearance(iIntValue2);
            }
        }
        Integer ordinalPadding = listItemOrdinalDescriptionWithTheme.getOrdinalPadding();
        if (ordinalPadding != null) {
            setOrdinalPadding(ordinalPadding.intValue());
        }
        Integer marginStart = listItemOrdinalDescriptionWithTheme.getMarginStart();
        if (marginStart != null) {
            setMarginStart(marginStart.intValue());
        }
        Integer marginBottom2 = listItemOrdinalDescriptionWithTheme.getMarginBottom();
        if (marginBottom2 != null) {
            setBottomMargin(marginBottom2.intValue());
        }
        Integer marginTop = listItemOrdinalDescriptionWithTheme.getMarginTop();
        if (marginTop != null) {
            setMarginTop(marginTop.intValue());
        }
        Integer marginEnd = listItemOrdinalDescriptionWithTheme.getMarginEnd();
        if (marginEnd != null) {
            setMarginEnd(marginEnd.intValue());
        }
    }
}
