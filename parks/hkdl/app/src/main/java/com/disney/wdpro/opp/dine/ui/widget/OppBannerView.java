package com.disney.wdpro.opp.dine.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import rx.k;
import rx.l;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class OppBannerView extends LinearLayout {
    private ImageView iconImageView;
    private TextView linkTextView;
    private TextView messageTextView;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            OppBannerView.a(OppBannerView.this);
        }
    }

    public interface b {
    }

    public OppBannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context, attributeSet);
    }

    static /* bridge */ /* synthetic */ b a(OppBannerView oppBannerView) {
        oppBannerView.getClass();
        return null;
    }

    private void b(Context context, AttributeSet attributeSet) {
        setOrientation(0);
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(rx.h.opp_dine_plan_banner_view, (ViewGroup) this, true);
        this.iconImageView = (ImageView) findViewById(rx.f.icon_image_view);
        this.messageTextView = (TextView) findViewById(rx.f.message_text_view);
        TextView textView = (TextView) findViewById(rx.f.link_text_view);
        this.linkTextView = textView;
        textView.setOnClickListener(getLinkClickListener());
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.OppBannerView, 0, 0);
            try {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(l.OppBannerView_bannerViewMessageStyle, k.TWDCFont_Light_B2_D);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(l.OppBannerView_bannerViewMessageFont, rx.e.twdc_font_light);
                String string = typedArrayObtainStyledAttributes.getString(l.OppBannerView_bannerViewMessage);
                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(l.OppBannerView_bannerViewLinkTextStyle, k.TWDCFont_Heavy_B1_B);
                int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(l.OppBannerView_bannerViewLinkTextFont, rx.e.twdc_font_heavy);
                String string2 = typedArrayObtainStyledAttributes.getString(l.OppBannerView_bannerViewLinkText);
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(l.OppBannerView_bannerViewIcon);
                setMessageStyle(resourceId);
                setMessageFont(resourceId2);
                setMessage(string);
                setLinkTextStyle(resourceId3);
                setLinkFont(resourceId4);
                setLinkText(string2);
                setIconDrawable(drawable);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    private View.OnClickListener getLinkClickListener() {
        return new a();
    }

    public void setIcon(int i) {
        setIconDrawable(androidx.core.content.a.getDrawable(getContext(), i));
    }

    public void setIconDrawable(Drawable drawable) {
        if (drawable != null) {
            this.iconImageView.setImageDrawable(drawable);
        }
    }

    public void setLinkFont(int i) {
        this.linkTextView.setTypeface(com.disney.wdpro.support.font.a.f(getContext(), i));
    }

    public void setLinkText(String str) {
        this.linkTextView.setText(str);
    }

    public void setLinkTextStyle(int i) {
        this.linkTextView.setTextAppearance(i);
    }

    public void setMessage(String str) {
        this.messageTextView.setText(str);
    }

    public void setMessageFont(int i) {
        this.messageTextView.setTypeface(com.disney.wdpro.support.font.a.f(getContext(), i));
    }

    public void setMessageStyle(int i) {
        this.messageTextView.setTextAppearance(i);
    }

    public void setOnLinkClickListener(b bVar) {
    }

    public void setLinkText(int i) {
        this.linkTextView.setText(i);
    }

    public void setMessage(int i) {
        this.messageTextView.setText(i);
    }
}
