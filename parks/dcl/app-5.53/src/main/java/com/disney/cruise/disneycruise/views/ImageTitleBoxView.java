package com.disney.cruise.disneycruise.views;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.text.Html;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.utils.Utils;
import com.go.disney.disneycruise.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ImageTitleBoxView extends LinearLayout {
    private static final CharSequence PEPTASIA_CODE_CLOSE_ICON = Html.fromHtml("&#58174;");
    private View boxDivider;
    private TextView iconTextView;
    private TextView locationTextView;
    private ImageView titleImage;
    private RelativeLayout titleSection;
    private TextView titleTextView;
    private TextView upNavigationButton;

    public ImageTitleBoxView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public ImageTitleBoxView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View.inflate(context, R$layout.view_title_box, this);
        this.titleTextView = (TextView) findViewById(R$id.title_textView);
        this.upNavigationButton = (TextView) findViewById(R$id.upNavigationButton);
        this.locationTextView = (TextView) findViewById(R$id.location_textview);
        this.iconTextView = (TextView) findViewById(R$id.icon);
        this.titleImage = (ImageView) findViewById(R$id.title_image);
        this.titleSection = (RelativeLayout) findViewById(R$id.title_section);
        this.boxDivider = findViewById(R$id.box_divider);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.ImageTitleBoxView, defStyleAttr, 0);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.ImageTitleBoxView_iconSequence);
        CharSequence text = typedArrayObtainStyledAttributes.getText(R.styleable.ImageTitleBoxView_mainTitle);
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(R.styleable.ImageTitleBoxView_location);
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.ImageTitleBoxView_imageUrl);
        typedArrayObtainStyledAttributes.recycle();
        setImageUrl(string2);
        setIconCode(string);
        setTitle(text);
        setLocation(text2);
        setUpNavigationButtonAsCloseButton(true);
        setOrientation(1);
        setImportantForAccessibility(1);
        setFocusable(true);
        requestFocus();
    }

    public final void setIconCode(String iconCode) {
        if (TextUtils.isEmpty(iconCode)) {
            return;
        }
        this.iconTextView.setText(Html.fromHtml(iconCode));
    }

    public final void setTitle(CharSequence title) {
        this.titleTextView.setText(title);
    }

    public final void setTitleSectionVisibility(boolean visibility) {
        this.titleSection.setVisibility(visibility ? 0 : 8);
        this.boxDivider.setVisibility(visibility ? 0 : 8);
    }

    public final void setLocation(CharSequence location) {
        if (!TextUtils.isEmpty(location)) {
            this.locationTextView.setVisibility(0);
            this.locationTextView.setText(location);
        } else {
            this.locationTextView.setVisibility(8);
        }
    }

    public final void setImageUrl(String url) {
        int placeHolderImageIdByShipName = Utils.getPlaceHolderImageIdByShipName();
        Glide.with(getContext()).load(url).placeholder(placeHolderImageIdByShipName).fallback(placeHolderImageIdByShipName).into(this.titleImage);
    }

    public void setUpNavigationButtonClickListener(View.OnClickListener l) {
        this.upNavigationButton.setOnClickListener(l);
    }

    public void setUpNavigationButtonAsCloseButton(int visibility) {
        this.upNavigationButton.setVisibility(visibility);
    }

    public void setUpNavigationButtonColor(ColorStateList colors) {
        this.upNavigationButton.setTextColor(colors);
    }

    public void setUpNavigationButtonAsCloseButton(boolean asCloseButton) {
        if (asCloseButton) {
            this.upNavigationButton.setText(PEPTASIA_CODE_CLOSE_ICON);
            this.upNavigationButton.setContentDescription(getContext().getString(R.string.accessibility_dismiss_button));
        }
    }
}
