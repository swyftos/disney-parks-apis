package com.disney.wdpro.facilityui.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.text.Html;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.manager.FacilityTypeContainer;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.views.AnimatedImageView;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityCardView extends CardView {
    private static final int HEIGHT_RATIO = 9;
    private static final int WIDTH_RATIO = 16;
    private AnimatedImageView animatedImageView;
    private TextView cardText;
    private TextView cardTitle;
    private FacilityTypeContainer facilityTypeContainer;
    private TextView placeHolderText;
    private TextView placeHolderTextIcon;

    public FacilityCardView(Context context) {
        this(context, null, 0);
    }

    public FacilityCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FacilityCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(attributeSet);
        this.facilityTypeContainer = ((FacilityUIComponentProvider) context.getApplicationContext()).getFacilityUiComponent().getFacilityTypeContainer();
    }

    private void init(AttributeSet attributeSet) {
        ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.view_facility_card, (ViewGroup) this, true);
        setCardElevation(getResources().getDimension(R.dimen.facility_card_elevation));
        this.animatedImageView = (AnimatedImageView) findViewById(R.id.animated_image_view);
        this.cardTitle = (TextView) findViewById(R.id.facility_card_title);
        this.cardText = (TextView) findViewById(R.id.facility_card_text);
        this.placeHolderText = (TextView) findViewById(R.id.cardview_placeholder_text);
        this.placeHolderTextIcon = (TextView) findViewById(R.id.cardview_placeholder_icon);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.FacilityCardView);
            this.cardTitle.setText(typedArrayObtainStyledAttributes.getString(R.styleable.FacilityCardView_card_title));
            this.cardText.setText(typedArrayObtainStyledAttributes.getString(R.styleable.FacilityCardView_card_content));
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.FacilityCardView_card_image, -1);
            if (resourceId != -1) {
                this.animatedImageView.setImage(resourceId);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCardImageRatio() {
        this.animatedImageView.post(new Runnable() { // from class: com.disney.wdpro.facilityui.views.FacilityCardView.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                FacilityCardView.this.animatedImageView.getLayoutParams().height = (FacilityCardView.this.animatedImageView.getWidth() * 9) / 16;
                FacilityCardView.this.animatedImageView.requestLayout();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public String getTitle() {
        return this.cardTitle.getText().toString();
    }

    public void setCardImage(final String str) {
        Picasso.get().load(str).config(Bitmap.Config.RGB_565).into(this.animatedImageView.getStaticImageView(), new Callback() { // from class: com.disney.wdpro.facilityui.views.FacilityCardView.1
            @Override // com.squareup.picasso.Callback
            public void onError(Exception exc) {
                FacilityCardView facilityCardView = FacilityCardView.this;
                facilityCardView.setTag(facilityCardView.getId(), str);
            }

            @Override // com.squareup.picasso.Callback
            public void onSuccess() {
                FacilityCardView.this.placeHolderText.setVisibility(8);
                FacilityCardView.this.setCardImageRatio();
                FacilityCardView facilityCardView = FacilityCardView.this;
                facilityCardView.setTag(facilityCardView.getId(), null);
            }
        });
    }

    public void setCardImage(String str, int i) {
        Picasso.get().load(str).config(Bitmap.Config.RGB_565).placeholder(i).into(this.animatedImageView.getStaticImageView());
    }

    public void setCardText(String str) {
        this.cardText.setText(str);
    }

    public void setCardTitle(String str) {
        this.cardTitle.setText(str);
    }

    public void setFacility(Facility facility) {
        this.cardTitle.setText(Html.fromHtml(facility.getName()));
        this.placeHolderTextIcon.setText(this.facilityTypeContainer.lookupByFacility(facility).getFinderIcon());
        this.placeHolderTextIcon.setTextColor(ContextCompat.getColor(getContext(), R.color.finder_icon_default));
        this.placeHolderText.setVisibility(0);
        this.placeHolderTextIcon.setVisibility(0);
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(getContext());
        contentDescriptionBuilder.appendWithSeparator(facility.getName()).appendWithSeparator(getContext().getString(R.string.facility_card_learn_more));
        setContentDescription(contentDescriptionBuilder.toString());
        setCardImage(facility.getDetailImageUrl());
    }
}
