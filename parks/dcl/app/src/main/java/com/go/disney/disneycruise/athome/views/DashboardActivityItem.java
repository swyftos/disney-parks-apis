package com.go.disney.disneycruise.athome.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.go.disney.disneycruise.athome.R;
import com.squareup.picasso.Picasso;

/* JADX INFO: loaded from: classes5.dex */
public class DashboardActivityItem extends FrameLayout {
    private TextView activityTitle;

    public DashboardActivityItem(Context context) {
        super(context, null);
        init(context, null, 0);
    }

    public DashboardActivityItem(Context context, AttributeSet attrs) {
        super(context, attrs, 0);
        init(context, attrs, 0);
    }

    public DashboardActivityItem(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, attrs, defStyleAttr);
    }

    public void init(Context context, AttributeSet attrs, int defStyleAttr) {
        View.inflate(context, R.layout.dashboard_activity_item, this);
        this.activityTitle = (TextView) findViewById(R.id.activity_title);
        ImageView imageView = (ImageView) findViewById(R.id.illustration_image);
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.image_header_layout);
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.DashboardActivityItem);
            CharSequence text = typedArrayObtainStyledAttributes.getText(R.styleable.DashboardActivityItem_activity_title);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.DashboardActivityItem_illustration_image, 0);
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.DashboardActivityItem_layout_constraintDimensionRatio);
            typedArrayObtainStyledAttributes.recycle();
            setActivityTitle(text);
            Picasso.get().load(resourceId).into(imageView);
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(constraintLayout);
            constraintSet.setDimensionRatio(imageView.getId(), string);
            constraintSet.applyTo(constraintLayout);
        }
    }

    private void setActivityTitle(CharSequence title) {
        this.activityTitle.setText(title);
    }

    public String getActivityTitle() {
        return this.activityTitle.getText().toString();
    }
}
