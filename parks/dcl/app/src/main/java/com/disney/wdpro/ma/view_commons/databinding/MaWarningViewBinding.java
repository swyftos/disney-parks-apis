package com.disney.wdpro.ma.view_commons.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.view_commons.R$id;
import com.disney.wdpro.ma.view_commons.R$layout;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: loaded from: classes4.dex */
public final class MaWarningViewBinding implements ViewBinding {
    public final Flow flow;
    public final CardView iconContainerCardView;
    public final MAAssetView iconImageView;
    public final TextView retryText;
    private final View rootView;
    public final View warningAccessibilityView;
    public final TextView warningTextView;

    private MaWarningViewBinding(View view, Flow flow, CardView cardView, MAAssetView mAAssetView, TextView textView, View view2, TextView textView2) {
        this.rootView = view;
        this.flow = flow;
        this.iconContainerCardView = cardView;
        this.iconImageView = mAAssetView;
        this.retryText = textView;
        this.warningAccessibilityView = view2;
        this.warningTextView = textView2;
    }

    public static MaWarningViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(Message.Thread.PARENT_ATTRIBUTE_NAME);
        }
        layoutInflater.inflate(R$layout.ma_warning_view, viewGroup);
        return bind(viewGroup);
    }

    public static MaWarningViewBinding bind(View view) {
        View viewFindChildViewById;
        int i = R$id.flow;
        Flow flow = (Flow) ViewBindings.findChildViewById(view, i);
        if (flow != null) {
            i = R$id.iconContainerCardView;
            CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
            if (cardView != null) {
                i = R$id.iconImageView;
                MAAssetView mAAssetView = (MAAssetView) ViewBindings.findChildViewById(view, i);
                if (mAAssetView != null) {
                    i = R$id.retryText;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R$id.warningAccessibilityView))) != null) {
                        i = R$id.warningTextView;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            return new MaWarningViewBinding(view, flow, cardView, mAAssetView, textView, viewFindChildViewById, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
