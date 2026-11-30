package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.text.Html;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.WhitelistSetting;
import com.disney.wdpro.support.dialog.DisneyAlertDialog;
import com.disney.wdpro.support.util.ViewUtil;
import com.disney.wdpro.support.views.CustomExpandableTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityDescriptionDelegateAdapter implements DelegateAdapter<DescriptionViewHolder, FinderDetailViewModel> {
    ACPUtils acpUtils;
    DescriptionWebNavigationEntry navigationEntry;

    public class DescriptionViewHolder extends RecyclerView.ViewHolder {
        private final View bottomDividerLine;
        Context context;
        DescriptionWebClickListener descriptionListener;
        CustomExpandableTextView descriptionTextView;
        private final View guidelineView;

        public DescriptionViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.finderitem_row_description, viewGroup, false));
            this.context = viewGroup.getContext();
            this.descriptionListener = FacilityDescriptionDelegateAdapter.this.getDescriptionListener(viewGroup.getContext());
            this.descriptionTextView = (CustomExpandableTextView) this.itemView.findViewById(R.id.expandableTextView);
            this.guidelineView = this.itemView.findViewById(R.id.guidelineView);
            this.bottomDividerLine = this.itemView.findViewById(R.id.bottomDividerLine);
        }
    }

    public interface DescriptionWebClickListener {
        void onDescriptionClicked(NavigationEntry navigationEntry);
    }

    public interface DescriptionWebNavigationEntry {
        NavigationEntry getNavigationEntry(String str);
    }

    @Inject
    public FacilityDescriptionDelegateAdapter(ACPUtils aCPUtils, DescriptionWebNavigationEntry descriptionWebNavigationEntry) {
        this.acpUtils = aCPUtils;
        this.navigationEntry = descriptionWebNavigationEntry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DescriptionWebClickListener getDescriptionListener(Context context) {
        boolean z = context instanceof DescriptionWebClickListener;
        Object baseContext = context;
        if (!z && (context instanceof ContextWrapper)) {
            baseContext = context;
            baseContext = ((ContextWrapper) context).getBaseContext();
        }
        baseContext = context;
        return (DescriptionWebClickListener) baseContext;
    }

    private SpannableStringBuilder getWebSpannableStringBuilder(String str, final DescriptionViewHolder descriptionViewHolder) {
        final Context context = descriptionViewHolder.context;
        Spannable spannableLinkifyHtml = ViewUtil.linkifyHtml(str, 1);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannableLinkifyHtml);
        spannableStringBuilder.clearSpans();
        for (final URLSpan uRLSpan : (URLSpan[]) spannableLinkifyHtml.getSpans(0, spannableLinkifyHtml.length(), URLSpan.class)) {
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityDescriptionDelegateAdapter.1
                @Override // android.text.style.ClickableSpan
                @SensorsDataInstrumented
                public void onClick(View view) {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    if (FacilityDescriptionDelegateAdapter.this.shouldShowNoticeDialog(uRLSpan.getURL())) {
                        FacilityDescriptionDelegateAdapter.this.showThirdPartyWebNoticeDialog(context, uRLSpan.getURL(), descriptionViewHolder);
                    } else {
                        descriptionViewHolder.descriptionListener.onDescriptionClicked(FacilityDescriptionDelegateAdapter.this.navigationEntry.getNavigationEntry(uRLSpan.getURL()));
                    }
                    SensorsDataAutoTrackHelper.trackViewOnClick(view);
                    NBSActionInstrumentation.onClickEventExit();
                }
            }, spannableLinkifyHtml.getSpanStart(uRLSpan), spannableLinkifyHtml.getSpanEnd(uRLSpan), 33);
        }
        return spannableStringBuilder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldShowNoticeDialog(String str) {
        WhitelistSetting whitelistSetting = this.acpUtils.getWhitelistSetting();
        List<String> whitelist = whitelistSetting.getWhitelist();
        if (whitelist != null && whitelistSetting.isEnableWhitelist()) {
            Iterator<String> it = whitelist.iterator();
            while (it.hasNext()) {
                if (str.contains(it.next())) {
                    return false;
                }
            }
        }
        return whitelistSetting.isEnableWhitelist();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showThirdPartyWebNoticeDialog(Context context, final String str, final DescriptionViewHolder descriptionViewHolder) {
        new DisneyAlertDialog.Builder(context).setTitle(R.string.finder_detail_about_leave_title).setMessage(context.getString(R.string.finder_detail_about_leave_content) + "\n" + str).setPositiveButton(R.string.confirm, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityDescriptionDelegateAdapter.2
            @Override // android.content.DialogInterface.OnClickListener
            @SensorsDataInstrumented
            public void onClick(DialogInterface dialogInterface, int i) {
                descriptionViewHolder.descriptionListener.onDescriptionClicked(FacilityDescriptionDelegateAdapter.this.navigationEntry.getNavigationEntry(str));
                SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i);
            }
        }).setNegativeButton(com.disney.wdpro.support.R.string.cancel, (DialogInterface.OnClickListener) null).show();
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(DescriptionViewHolder descriptionViewHolder, FinderDetailViewModel finderDetailViewModel) {
        FinderItem finderItem = finderDetailViewModel.getFinderItem();
        if (TextUtils.isEmpty(finderItem.getDescription())) {
            return;
        }
        Spanned spannedFromHtml = Html.fromHtml(finderItem.getDescription().trim(), 63);
        if (!TextUtils.isEmpty(spannedFromHtml)) {
            descriptionViewHolder.descriptionTextView.initWidth(FinderUtils.INSTANCE.getScreenRealWidth(descriptionViewHolder.context));
            descriptionViewHolder.descriptionTextView.setMaxLines(2);
            descriptionViewHolder.descriptionTextView.setCloseInNewLine(true);
            descriptionViewHolder.descriptionTextView.setOpenSuffixColor(descriptionViewHolder.context.getColor(com.disney.wdpro.support.R.color.shdr_mulan_activate_blue));
            descriptionViewHolder.descriptionTextView.setCloseSuffixColor(descriptionViewHolder.context.getColor(com.disney.wdpro.support.R.color.shdr_mulan_activate_blue));
            descriptionViewHolder.descriptionTextView.setOriginalText(spannedFromHtml);
        }
        descriptionViewHolder.guidelineView.setVisibility(FacilityType.FacilityTypes.GUEST_SERVICES.name().equals(finderDetailViewModel.getFinderItem().getFacilityType().name()) ? 0 : 8);
        descriptionViewHolder.bottomDividerLine.setVisibility(finderDetailViewModel.shouldShowAccessibilityAndInformation() ? 8 : 0);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public DescriptionViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new DescriptionViewHolder(viewGroup);
    }
}
