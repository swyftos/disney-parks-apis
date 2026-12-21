package com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.childpermission.R;
import com.go.disney.disneycruise.onboard.model.minorpermission.ChildPermissionsScreen;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ChildPermissionToggleHeaderDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0011\u0012B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionToggleHeaderDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionToggleHeaderDA$ViewHolder;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionToggleHeaderRM;", "onClickPrivacyDisclosureLinkListener", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionToggleHeaderDA$OnClickPrivacyDisclosureLinkListener;", "<init>", "(Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionToggleHeaderDA$OnClickPrivacyDisclosureLinkListener;)V", "getOnClickPrivacyDisclosureLinkListener", "()Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionToggleHeaderDA$OnClickPrivacyDisclosureLinkListener;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "childPermissionToggleHeaderRM", "ViewHolder", "OnClickPrivacyDisclosureLinkListener", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nChildPermissionToggleHeaderDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChildPermissionToggleHeaderDA.kt\ncom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionToggleHeaderDA\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n1#2:83\n*E\n"})
public final class ChildPermissionToggleHeaderDA implements DelegateAdapter<ViewHolder, ChildPermissionToggleHeaderRM> {
    private final OnClickPrivacyDisclosureLinkListener onClickPrivacyDisclosureLinkListener;

    /* JADX INFO: compiled from: ChildPermissionToggleHeaderDA.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionToggleHeaderDA$OnClickPrivacyDisclosureLinkListener;", "", "onPrivacyDisclosureClick", "", "onMasterToggleChange", "getAppItem", "item", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Apps;", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface OnClickPrivacyDisclosureLinkListener {
        void getAppItem(ChildPermissionsScreen.Apps item);

        void onMasterToggleChange();

        void onPrivacyDisclosureClick();
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, RecyclerViewType recyclerViewType, List list) {
        super.onBindViewHolder(viewHolder, recyclerViewType, list);
    }

    public ChildPermissionToggleHeaderDA(OnClickPrivacyDisclosureLinkListener onClickPrivacyDisclosureLinkListener) {
        Intrinsics.checkNotNullParameter(onClickPrivacyDisclosureLinkListener, "onClickPrivacyDisclosureLinkListener");
        this.onClickPrivacyDisclosureLinkListener = onClickPrivacyDisclosureLinkListener;
    }

    public final OnClickPrivacyDisclosureLinkListener getOnClickPrivacyDisclosureLinkListener() {
        return this.onClickPrivacyDisclosureLinkListener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(ViewHolder holder, ChildPermissionToggleHeaderRM childPermissionToggleHeaderRM) {
        ChildPermissionsScreen.Apps item;
        if (childPermissionToggleHeaderRM == null || (item = childPermissionToggleHeaderRM.getItem()) == null || holder == null) {
            return;
        }
        holder.bind(item);
    }

    /* JADX INFO: compiled from: ChildPermissionToggleHeaderDA.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#J\u0010\u0010$\u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001a\u0010\u0011\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006%"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionToggleHeaderDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionToggleHeaderDA;Landroid/view/ViewGroup;)V", "getParent", "()Landroid/view/ViewGroup;", "toggleTitle", "Landroid/widget/TextView;", "getToggleTitle", "()Landroid/widget/TextView;", "setToggleTitle", "(Landroid/widget/TextView;)V", "toggleDescription", "getToggleDescription", "setToggleDescription", "togglePDLink", "getTogglePDLink", "setTogglePDLink", "masterToggle", "Landroidx/appcompat/widget/SwitchCompat;", "getMasterToggle", "()Landroidx/appcompat/widget/SwitchCompat;", "setMasterToggle", "(Landroidx/appcompat/widget/SwitchCompat;)V", "accessibilityContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getAccessibilityContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "setAccessibilityContainer", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "bind", "", "item", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Apps;", "updateToggleAccessibility", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nChildPermissionToggleHeaderDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChildPermissionToggleHeaderDA.kt\ncom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionToggleHeaderDA$ViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n774#2:83\n865#2,2:84\n1863#2,2:86\n*S KotlinDebug\n*F\n+ 1 ChildPermissionToggleHeaderDA.kt\ncom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionToggleHeaderDA$ViewHolder\n*L\n42#1:83\n42#1:84,2\n46#1:86,2\n*E\n"})
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private ConstraintLayout accessibilityContainer;
        private SwitchCompat masterToggle;
        private final ViewGroup parent;
        final /* synthetic */ ChildPermissionToggleHeaderDA this$0;
        private TextView toggleDescription;
        private TextView togglePDLink;
        private TextView toggleTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ChildPermissionToggleHeaderDA childPermissionToggleHeaderDA, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.child_permissions_header, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = childPermissionToggleHeaderDA;
            this.parent = viewGroup;
            View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.child_permission_toggle_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.toggleTitle = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.child_permission_toggle_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.toggleDescription = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.child_permission_toggle_pd_link);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.togglePDLink = (TextView) viewFindViewById3;
            SwitchCompat switchCompatFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.master_toggle);
            Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById, "findViewById(...)");
            this.masterToggle = switchCompatFindViewById;
            ConstraintLayout constraintLayoutFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.master_toggle_content);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
            this.accessibilityContainer = constraintLayoutFindViewById;
        }

        public final ViewGroup getParent() {
            return this.parent;
        }

        public final TextView getToggleTitle() {
            return this.toggleTitle;
        }

        public final void setToggleTitle(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.toggleTitle = textView;
        }

        public final TextView getToggleDescription() {
            return this.toggleDescription;
        }

        public final void setToggleDescription(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.toggleDescription = textView;
        }

        public final TextView getTogglePDLink() {
            return this.togglePDLink;
        }

        public final void setTogglePDLink(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.togglePDLink = textView;
        }

        public final SwitchCompat getMasterToggle() {
            return this.masterToggle;
        }

        public final void setMasterToggle(SwitchCompat switchCompat) {
            Intrinsics.checkNotNullParameter(switchCompat, "<set-?>");
            this.masterToggle = switchCompat;
        }

        public final ConstraintLayout getAccessibilityContainer() {
            return this.accessibilityContainer;
        }

        public final void setAccessibilityContainer(ConstraintLayout constraintLayout) {
            Intrinsics.checkNotNullParameter(constraintLayout, "<set-?>");
            this.accessibilityContainer = constraintLayout;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x00db  */
        public final void bind(final ChildPermissionsScreen.Apps item) {
            ArrayList arrayList;
            String str;
            Intrinsics.checkNotNullParameter(item, "item");
            this.toggleTitle.setText(item.getContent().getTitle());
            this.toggleDescription.setText(item.getContent().getSubtitle());
            this.togglePDLink.setText(item.getPrivacyDisclosureLink().getLabel());
            TextView textView = this.togglePDLink;
            final ChildPermissionToggleHeaderDA childPermissionToggleHeaderDA = this.this$0;
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates.ChildPermissionToggleHeaderDA$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChildPermissionToggleHeaderDA.ViewHolder.bind$lambda$0(childPermissionToggleHeaderDA, view);
                }
            });
            List<ChildPermissionsScreen.Apps.Guests> guests = item.getGuests();
            if (guests != null) {
                arrayList = new ArrayList();
                for (Object obj : guests) {
                    if (((ChildPermissionsScreen.Apps.Guests) obj).getCapabilities().getCanAccessApp()) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            SwitchCompat switchCompat = this.masterToggle;
            Integer numValueOf = arrayList != null ? Integer.valueOf(arrayList.size()) : null;
            List<ChildPermissionsScreen.Apps.Guests> guests2 = item.getGuests();
            switchCompat.setChecked(Intrinsics.areEqual(numValueOf, guests2 != null ? Integer.valueOf(guests2.size()) : null));
            SwitchCompat switchCompat2 = this.masterToggle;
            final ChildPermissionToggleHeaderDA childPermissionToggleHeaderDA2 = this.this$0;
            switchCompat2.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates.ChildPermissionToggleHeaderDA$ViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChildPermissionToggleHeaderDA.ViewHolder.bind$lambda$3(item, childPermissionToggleHeaderDA2, this, view);
                }
            });
            updateToggleAccessibility(item);
            ConstraintLayout constraintLayout = this.accessibilityContainer;
            String title = item.getContentAccessibility().getTitle();
            if (title != null) {
                String str2 = title + "\n";
                if (str2 != null) {
                    String subtitle = item.getContentAccessibility().getSubtitle();
                    if (subtitle == null) {
                        subtitle = item.getContent().getSubtitle();
                    }
                    str = str2 + subtitle;
                } else {
                    str = null;
                }
            } else {
                str = null;
            }
            constraintLayout.setContentDescription(str);
            TextView textView2 = this.togglePDLink;
            Context context = textView2.getContext();
            textView2.setContentDescription(context != null ? context.getString(com.disney.wdpro.R.string.accessibility_dashboard_link, item.getPrivacyDisclosureLink().getLabel()) : null);
            this.this$0.getOnClickPrivacyDisclosureLinkListener().getAppItem(item);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(ChildPermissionToggleHeaderDA childPermissionToggleHeaderDA, View view) {
            childPermissionToggleHeaderDA.getOnClickPrivacyDisclosureLinkListener().onPrivacyDisclosureClick();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$3(ChildPermissionsScreen.Apps apps, ChildPermissionToggleHeaderDA childPermissionToggleHeaderDA, ViewHolder viewHolder, View view) {
            List<ChildPermissionsScreen.Apps.Guests> guests = apps.getGuests();
            if (guests != null) {
                Iterator<T> it = guests.iterator();
                while (it.hasNext()) {
                    ((ChildPermissionsScreen.Apps.Guests) it.next()).getCapabilities().setCanAccessApp(viewHolder.masterToggle.isChecked());
                }
            }
            OnClickPrivacyDisclosureLinkListener onClickPrivacyDisclosureLinkListener = childPermissionToggleHeaderDA.getOnClickPrivacyDisclosureLinkListener();
            if (onClickPrivacyDisclosureLinkListener != null) {
                onClickPrivacyDisclosureLinkListener.onMasterToggleChange();
            }
            viewHolder.updateToggleAccessibility(apps);
        }

        private final void updateToggleAccessibility(ChildPermissionsScreen.Apps item) {
            String string;
            SwitchCompat switchCompat = this.masterToggle;
            if (switchCompat.isChecked()) {
                Context context = this.masterToggle.getContext();
                int i = R$string.accessibility_master_toggle_activate;
                String title = item.getContentAccessibility().getTitle();
                if (title == null) {
                    title = item.getContent().getTitle();
                }
                string = context.getString(i, title);
            } else {
                Context context2 = this.masterToggle.getContext();
                int i2 = R$string.accessibility_master_toggle_deactivate;
                String title2 = item.getContentAccessibility().getTitle();
                if (title2 == null) {
                    title2 = item.getContent().getTitle();
                }
                string = context2.getString(i2, title2);
            }
            switchCompat.setContentDescription(string);
        }
    }
}
