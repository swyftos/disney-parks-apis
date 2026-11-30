package com.disney.wdpro.tangram_ui.notification;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram_ui.R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0016\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u001c\u0010\u000b\u001a\u00020\f2\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/tangram_ui/notification/MarqueeViewAdapter;", "Lcom/disney/wdpro/tangram_ui/notification/MarqueeViewBaseAdapter;", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "<init>", "()V", "onItemClickListener", "Lcom/disney/wdpro/tangram_ui/notification/MarqueeViewAdapter$OnItemClickListener;", "onCreateView", "Landroid/view/View;", "parent", "Landroid/view/ViewGroup;", "onBindView", "", "view", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "setMarqueeViewOnItemClickListener", "OnItemClickListener", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MarqueeViewAdapter extends MarqueeViewBaseAdapter<BaseData> {
    private OnItemClickListener onItemClickListener;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/tangram_ui/notification/MarqueeViewAdapter$OnItemClickListener;", "", "onItemClick", "", "bean", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnItemClickListener {
        void onItemClick(Object bean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onBindView$lambda$0(MarqueeViewAdapter marqueeViewAdapter, int i, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        OnItemClickListener onItemClickListener = marqueeViewAdapter.onItemClickListener;
        if (onItemClickListener != null) {
            List<BaseData> beans = marqueeViewAdapter.getBeans();
            onItemClickListener.onItemClick(beans != null ? beans.get(i) : null);
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.disney.wdpro.tangram_ui.notification.MarqueeViewBaseAdapter
    public void onBindView(View view, final int position) {
        List<BaseData> beans = getBeans();
        BaseData baseData = beans != null ? beans.get(position) : null;
        TextView textView = view != null ? (TextView) view.findViewById(R.id.message_text_textview) : null;
        if (textView != null) {
            textView.setText(baseData != null ? baseData.getSubTitle() : null);
        }
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.tangram_ui.notification.MarqueeViewAdapter$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MarqueeViewAdapter.onBindView$lambda$0(this.f$0, position, view2);
                }
            });
        }
    }

    @Override // com.disney.wdpro.tangram_ui.notification.MarqueeViewBaseAdapter
    public View onCreateView(ViewGroup parent) {
        return LayoutInflater.from(parent != null ? parent.getContext() : null).inflate(R.layout.view_marquee_cell_item, (ViewGroup) null);
    }

    public final void setMarqueeViewOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.onItemClickListener = onItemClickListener;
    }
}
