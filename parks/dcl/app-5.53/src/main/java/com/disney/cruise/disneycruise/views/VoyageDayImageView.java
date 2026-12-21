package com.disney.cruise.disneycruise.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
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
import com.go.disney.disneycruise.onboard.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class VoyageDayImageView extends RelativeLayout {
    private String dayImageUrl;
    private CharSequence description;
    private TextView descriptionTextView;
    private ImageView imageView;
    private LinearLayout textContainer;
    private CharSequence title;
    private TextView titleTextView;

    public VoyageDayImageView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public VoyageDayImageView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View.inflate(context, R$layout.view_voyage_day_image, this);
        this.imageView = (ImageView) findViewById(R$id.image);
        this.titleTextView = (TextView) findViewById(R$id.title);
        this.descriptionTextView = (TextView) findViewById(R$id.description);
        this.textContainer = (LinearLayout) findViewById(R$id.text_container);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.VoyageDayImageView, defStyleAttr, 0);
        CharSequence text = typedArrayObtainStyledAttributes.getText(R.styleable.VoyageDayImageView_titleText);
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(R.styleable.VoyageDayImageView_descriptionText);
        typedArrayObtainStyledAttributes.recycle();
        setTitle(text);
        setDescription(text2);
        setPortPlaceholderImage();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("KEY_SUPER_STATE", super.onSaveInstanceState());
        bundle.putCharSequence("KEY_TITLE", this.title);
        bundle.putCharSequence("KEY_DESCRIPTION", this.description);
        bundle.putString("KEY_IMAGE_URL", this.dayImageUrl);
        return bundle;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        if (state instanceof Bundle) {
            Bundle bundle = (Bundle) state;
            this.title = bundle.getCharSequence("KEY_TITLE");
            this.description = bundle.getCharSequence("KEY_DESCRIPTION");
            this.dayImageUrl = bundle.getString("KEY_IMAGE_URL");
            state = bundle.getParcelable("KEY_SUPER_STATE");
            setTitle(this.title);
            setDescription(this.description);
            setPortImageUrl(this.dayImageUrl);
        }
        super.onRestoreInstanceState(state);
    }

    public void setTitle(final CharSequence title) {
        this.title = title;
        this.titleTextView.setText(title);
        this.titleTextView.setContentDescription(title);
    }

    public void setDescription(final CharSequence description) {
        this.description = description;
        this.descriptionTextView.setText(description);
        this.descriptionTextView.setContentDescription(description);
    }

    private void setPortPlaceholderImage() {
        this.imageView.setImageDrawable(getContext().getDrawable(Utils.getPlaceHolderImageIdByShipName()));
    }

    public void setPortImageUrl(final String dayImageURL) {
        this.dayImageUrl = dayImageURL;
        int placeHolderImageIdByShipName = Utils.getPlaceHolderImageIdByShipName();
        Glide.with(getContext()).load(dayImageURL).placeholder(placeHolderImageIdByShipName).fallback(placeHolderImageIdByShipName).into(this.imageView);
    }
}
