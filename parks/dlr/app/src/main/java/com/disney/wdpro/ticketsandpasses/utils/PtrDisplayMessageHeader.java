package com.disney.wdpro.ticketsandpasses.utils;

import android.content.Context;
import android.util.AttributeSet;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyHeader;
import com.disney.wdpro.ticketsandpasses.ui.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import l4.h;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class PtrDisplayMessageHeader extends PtrDisneyHeader {
    private static final String PULL_TO_REFRESH_FORMAT = "MMM d, yyyy 'at' HH:mm a";
    private Date lastUpdate;
    private SimpleDateFormat ptrDateFormat;

    public PtrDisplayMessageHeader(Context context) {
        super(context);
        this.ptrDateFormat = new SimpleDateFormat(PULL_TO_REFRESH_FORMAT, Locale.US);
    }

    protected int getPrepareRefreshMessage() {
        return R.string.ptr_pull_down_to_refresh;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String getRefreshBeginMessage() {
        return getContext().getString(R.string.ptr_last_updated_time, this.ptrDateFormat.format(this.lastUpdate));
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void initCustomAttributes() {
        this.lastUpdate = new Date();
        ((PtrDisneyHeader) this).messageTextView.setTypeface(h.h(getContext(), R.font.twdc_font_light));
    }

    protected void onRefreshComplete() {
        this.lastUpdate = new Date();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onUIRefreshPrepare(PtrBaseContainer ptrBaseContainer) {
        ((PtrDisneyHeader) this).messageTextView.setText(m.a(getContext().getString(getPrepareRefreshMessage())));
    }

    public PtrDisplayMessageHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ptrDateFormat = new SimpleDateFormat(PULL_TO_REFRESH_FORMAT, Locale.US);
    }

    public PtrDisplayMessageHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ptrDateFormat = new SimpleDateFormat(PULL_TO_REFRESH_FORMAT, Locale.US);
    }
}
