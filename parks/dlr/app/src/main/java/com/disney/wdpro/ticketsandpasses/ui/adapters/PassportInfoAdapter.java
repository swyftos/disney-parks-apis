package com.disney.wdpro.ticketsandpasses.ui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.TextView;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.listeners.OnGroupExpandedListener;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.google.common.collect.n1;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class PassportInfoAdapter extends BaseExpandableListAdapter {
    private static final int CHILD_NUMBER_PER_HEADER = 1;
    private static final int DEFAULT_OPEN_GROUP_ITEM = 2;
    private Context context;
    private String dlrCMSLabelContentForget;
    private String dlrCMSLabelContentLegal;
    private String dlrCMSLabelContentRenew;
    private String dlrCMSLabelTitleForget;
    private String dlrCMSLabelTitleLegal;
    private String dlrCMSLabelTitleRenew;
    private List<String> expandableItemsContent;
    private List<String> expandableItemsTitle;
    private List<String> listHeaderTitles;
    private List<String> listItemContent;
    private OnGroupExpandedListener onGroupExpandedListener;

    public PassportInfoAdapter(Context context, List<String> list, List<String> list2, CouchbaseResourceManager couchbaseResourceManager) {
        this.context = context;
        this.listHeaderTitles = list;
        this.listItemContent = list2;
        this.dlrCMSLabelTitleForget = couchbaseResourceManager.getPassportdetailString("passportDetailItemTitle1");
        this.dlrCMSLabelTitleRenew = couchbaseResourceManager.getPassportdetailString("passportDetailItemTitle2");
        this.dlrCMSLabelTitleLegal = couchbaseResourceManager.getPassportdetailString("passportDetailItemTitle3");
        this.dlrCMSLabelContentForget = couchbaseResourceManager.getPassportdetailString("passportDetailItemDescription1");
        this.dlrCMSLabelContentRenew = couchbaseResourceManager.getPassportdetailString("passportDetailItemDescription2");
        this.dlrCMSLabelContentLegal = couchbaseResourceManager.getPassportdetailString("passportDetailItemDescription3");
        list2.clear();
        list2.add(this.dlrCMSLabelContentForget);
        list2.add(this.dlrCMSLabelContentRenew);
        list2.add(this.dlrCMSLabelContentLegal);
        list.clear();
        list.add(this.dlrCMSLabelTitleForget);
        list.add(this.dlrCMSLabelTitleRenew);
        list.add(this.dlrCMSLabelTitleLegal);
        copyParentsAndChildrenContent();
    }

    private void copyParentsAndChildrenContent() {
        this.expandableItemsContent = n1.i();
        this.expandableItemsTitle = n1.i();
        for (String str : this.listHeaderTitles) {
            if (!str.isEmpty()) {
                this.expandableItemsTitle.add(str);
            }
        }
        for (String str2 : this.listItemContent) {
            if (!str2.isEmpty()) {
                this.expandableItemsContent.add(str2);
            }
        }
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int i, int i2) {
        return i2;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int i, int i2, boolean z, View view, ViewGroup viewGroup) {
        View viewFindViewById;
        if (view == null) {
            view = ((LayoutInflater) this.context.getSystemService("layout_inflater")).inflate(R.layout.include_passport_item_content, (ViewGroup) null);
        }
        try {
            ((TextView) view.findViewById(R.id.txt_passport_info_content)).setText(this.listItemContent.get(i));
        } catch (NullPointerException unused) {
        }
        if (i != 2 && (viewFindViewById = view.findViewById(R.id.passport_info_bottom_gray_line)) != null) {
            viewFindViewById.setVisibility(8);
        }
        return view;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int i) {
        return 1;
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getGroup(int i) {
        return Integer.valueOf(i);
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        return this.listHeaderTitles.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int i) {
        return i;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int i, boolean z, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = ((LayoutInflater) this.context.getSystemService("layout_inflater")).inflate(R.layout.include_passport_item_header, (ViewGroup) null);
        }
        String str = this.listHeaderTitles.get(i);
        TextView textView = (TextView) view.findViewById(R.id.txt_passport_info_header);
        TextView textView2 = (TextView) view.findViewById(R.id.group_header_arrow);
        textView2.setText(textView2.getContext().getString(z ? R.string.icon_norgie_opened : R.string.icon_norgie_closed));
        textView.setText(str);
        textView.setContentDescription(str + (z ? view.getResources().getString(R.string.tickets_and_passes_header_collapse_info) : view.getResources().getString(R.string.tickets_and_passes_header_expand_info)));
        return view;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int i, int i2) {
        return false;
    }

    @Override // android.widget.BaseExpandableListAdapter, android.widget.ExpandableListAdapter
    public void onGroupExpanded(int i) {
        if (this.onGroupExpandedListener != null) {
            this.onGroupExpandedListener.onGroupExpanded(this.listHeaderTitles.get(i));
        }
    }

    public void setOnGroupExpandedListener(OnGroupExpandedListener onGroupExpandedListener) {
        this.onGroupExpandedListener = onGroupExpandedListener;
    }

    public void showPassportInfoContent(boolean z) {
        this.listHeaderTitles.clear();
        this.listItemContent.clear();
        if (z) {
            this.listHeaderTitles.addAll(this.expandableItemsTitle);
            this.listItemContent.addAll(this.expandableItemsContent);
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.ExpandableListAdapter
    public String getChild(int i, int i2) {
        return this.listItemContent.get(i);
    }
}
