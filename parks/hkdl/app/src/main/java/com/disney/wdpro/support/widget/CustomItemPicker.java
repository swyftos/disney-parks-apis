package com.disney.wdpro.support.widget;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.google.android.gms.common.api.Api;
import com.google.common.base.v;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class CustomItemPicker extends LinearLayout {
    private final int contentTextStyle;
    private final TextSwitcher contentTextView;
    private View.OnClickListener delegateClickListener;
    private String itemContentDescription;
    private final TextView itemDescription;
    private final LinearLayout itemLayout;
    private final TextView itemName;
    private int maxItemNumber;
    private int minItemNumber;
    private final Button minusButton;
    private Animation minusIn;
    private Animation minusOut;
    private int numberOfItems;
    private int pluralsRes;
    private final Button plusButton;
    private Animation plusIn;
    private Animation plusOut;

    class a extends View.AccessibilityDelegate {
        a() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() == 1) {
                String str = CustomItemPicker.this.getValue() + " " + CustomItemPicker.this.getResources().getQuantityString(CustomItemPicker.this.pluralsRes, CustomItemPicker.this.getValue()) + " " + bp.m.a(CustomItemPicker.this.getResources().getString(j70.l.for_string)) + " " + CustomItemPicker.this.itemContentDescription;
                CustomItemPicker.this.minusButton.setContentDescription(str);
                CustomItemPicker.this.contentTextView.setContentDescription(str);
            } else {
                CustomItemPicker.this.p();
            }
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }
    }

    class b extends View.AccessibilityDelegate {
        b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() == 1) {
                String str = CustomItemPicker.this.getValue() + " " + CustomItemPicker.this.getResources().getQuantityString(CustomItemPicker.this.pluralsRes, CustomItemPicker.this.getValue()) + " " + bp.m.a(CustomItemPicker.this.getResources().getString(j70.l.for_string)) + " " + CustomItemPicker.this.itemContentDescription;
                CustomItemPicker.this.plusButton.setContentDescription(str);
                CustomItemPicker.this.contentTextView.setContentDescription(str);
            } else {
                CustomItemPicker.this.p();
            }
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }
    }

    public CustomItemPicker(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.minItemNumber = 0;
        this.maxItemNumber = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.pluralsRes = j70.j.items;
        View viewInflate = LayoutInflater.from(context).inflate(j70.i.custom_items_picker, (ViewGroup) this, true);
        this.contentTextStyle = context.obtainStyledAttributes(attributeSet, j70.n.CustomItemPickerView, 0, 0).getResourceId(j70.n.CustomItemPickerView_contentTextAppearance, j70.m.TWDCFont_Light_LargeNumberPicker);
        this.minusButton = (Button) viewInflate.findViewById(j70.g.minus_button);
        this.plusButton = (Button) viewInflate.findViewById(j70.g.plus_button);
        TextSwitcher textSwitcher = (TextSwitcher) viewInflate.findViewById(j70.g.content_text_view);
        this.contentTextView = textSwitcher;
        this.itemLayout = (LinearLayout) viewInflate.findViewById(j70.g.item_layout);
        this.itemName = (TextView) viewInflate.findViewById(j70.g.item_name);
        this.itemDescription = (TextView) viewInflate.findViewById(j70.g.item_description);
        textSwitcher.setFactory(new ViewSwitcher.ViewFactory() { // from class: com.disney.wdpro.support.widget.c
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() {
                return this.a.m(context);
            }
        });
        i();
        j();
        q();
    }

    private String getItemName() {
        return v.b(this.itemContentDescription) ? this.itemName.getText().toString() : this.itemContentDescription;
    }

    private String getItemsQuantity() {
        return getResources().getQuantityString(this.pluralsRes, getValue(), Integer.valueOf(getValue()));
    }

    private void i() {
        Context context = getContext();
        this.plusIn = AnimationUtils.loadAnimation(context, j70.a.slide_in_right);
        this.plusOut = AnimationUtils.loadAnimation(context, j70.a.slide_out_left);
        this.minusIn = AnimationUtils.loadAnimation(context, R.anim.slide_in_left);
        this.minusOut = AnimationUtils.loadAnimation(context, R.anim.slide_out_right);
        this.minusIn.setDuration(150L);
        this.minusOut.setDuration(150L);
        this.plusIn.setDuration(150L);
        this.plusOut.setDuration(150L);
    }

    private void j() {
        this.minusButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.widget.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.k(view);
            }
        });
        this.plusButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.widget.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.l(view);
            }
        });
        this.minusButton.setAccessibilityDelegate(new a());
        this.plusButton.setAccessibilityDelegate(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(View view) {
        if (view.isEnabled()) {
            this.contentTextView.setInAnimation(this.minusIn);
            this.contentTextView.setOutAnimation(this.minusOut);
            this.numberOfItems--;
            q();
            this.contentTextView.setText(String.valueOf(this.numberOfItems));
            View.OnClickListener onClickListener = this.delegateClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
        this.plusButton.setAccessibilityLiveRegion(0);
        this.minusButton.setAccessibilityLiveRegion(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(View view) {
        if (view.isEnabled()) {
            this.contentTextView.setInAnimation(this.plusIn);
            this.contentTextView.setOutAnimation(this.plusOut);
            this.numberOfItems++;
            q();
            this.contentTextView.setText(String.valueOf(this.numberOfItems));
            View.OnClickListener onClickListener = this.delegateClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
        this.minusButton.setAccessibilityLiveRegion(0);
        this.plusButton.setAccessibilityLiveRegion(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ View m(Context context) {
        TextView textView = new TextView(context);
        textView.setGravity(49);
        textView.setTextAppearance(this.contentTextStyle);
        textView.setMinEms(1);
        return textView;
    }

    private void q() {
        int i = this.numberOfItems;
        int i2 = this.minItemNumber;
        if (i <= i2) {
            this.numberOfItems = i2;
            setMinusButtonEnabled(false);
        } else {
            setMinusButtonEnabled(true);
        }
        int i3 = this.numberOfItems;
        int i4 = this.maxItemNumber;
        if (i3 < i4) {
            setPlusButtonEnabled(true);
        } else {
            this.numberOfItems = i4;
            setPlusButtonEnabled(false);
        }
    }

    public String getItemContentDescription() {
        return this.itemContentDescription;
    }

    public int getMaxItemNumber() {
        return this.maxItemNumber;
    }

    public int getMinItemNumber() {
        return this.minItemNumber;
    }

    public int getPluralsRes() {
        return this.pluralsRes;
    }

    public int getValue() {
        return this.numberOfItems;
    }

    public void n() {
        String itemsQuantity = getItemsQuantity();
        String itemName = getItemName();
        this.minusButton.setContentDescription(bp.m.e(getResources().getString(j70.l.item_picker_cd_button), new Object[]{bp.m.a(getContext().getString(j70.l.item_cd_decrease)), itemName, Integer.toString(getValue()), itemsQuantity}));
    }

    public void o() {
        String itemsQuantity = getItemsQuantity();
        String itemName = getItemName();
        this.plusButton.setContentDescription(bp.m.e(getResources().getString(j70.l.item_picker_cd_button), new Object[]{bp.m.a(getContext().getString(j70.l.item_cd_increase)), itemName, Integer.toString(getValue()), itemsQuantity}));
    }

    public void p() {
        this.itemLayout.setContentDescription(this.itemContentDescription);
        this.contentTextView.setContentDescription(getValue() + " " + getResources().getQuantityString(this.pluralsRes, getValue()) + " " + bp.m.a(getResources().getString(j70.l.for_string)) + " " + this.itemContentDescription);
        o();
        n();
    }

    public void setItemContentDescription(String str) {
        this.itemContentDescription = str;
    }

    public void setItemDescription(int i) {
        setItemDescription(getContext().getString(i));
    }

    public void setItemName(int i) {
        setItemName(getContext().getString(i));
    }

    public void setMaxItemNumber(int i) {
        this.maxItemNumber = i;
    }

    public void setMinItemNumber(int i) {
        this.minItemNumber = i;
    }

    public void setMinusButtonEnabled(boolean z) {
        this.minusButton.setEnabled(z);
    }

    public void setPluralsRes(int i) {
        this.pluralsRes = i;
    }

    public void setPlusButtonEnabled(boolean z) {
        this.plusButton.setEnabled(z);
    }

    public void setItemDescription(CharSequence charSequence) {
        this.itemDescription.setText(charSequence);
        p();
    }

    public void setItemName(CharSequence charSequence) {
        this.itemName.setText(charSequence);
        p();
    }
}
