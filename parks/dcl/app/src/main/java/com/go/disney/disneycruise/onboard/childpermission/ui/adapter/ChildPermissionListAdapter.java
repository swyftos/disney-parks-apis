package com.go.disney.disneycruise.onboard.childpermission.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.onboard.childpermission.R;
import com.go.disney.disneycruise.onboard.model.minorpermission.ChildPermissionsScreen;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.message_markup.element.ListElement;

/* JADX INFO: compiled from: ChildPermissionListAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u001e2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0003\u001c\u001d\u001eB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u001c\u0010\u0017\u001a\u00020\u00182\n\u0010\u0019\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0016H\u0016J\b\u0010\u001b\u001a\u00020\u0016H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/ChildPermissionListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/ChildPermissionListAdapter$ViewHolder;", "updateToggleListener", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/ChildPermissionListAdapter$UpdateToggleListener;", ListElement.ELEMENT, "", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Apps$Guests;", "<init>", "(Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/ChildPermissionListAdapter$UpdateToggleListener;Ljava/util/List;)V", "getUpdateToggleListener", "()Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/ChildPermissionListAdapter$UpdateToggleListener;", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "layoutInflater", "Landroid/view/LayoutInflater;", "onCreateViewHolder", "viewGroup", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "viewHolder", "poisiton", "getItemCount", "ViewHolder", "UpdateToggleListener", "Companion", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildPermissionListAdapter extends RecyclerView.Adapter<ViewHolder> {
    public static final int POSITION_INCREMENT = 1;
    private LayoutInflater layoutInflater;
    private List<ChildPermissionsScreen.Apps.Guests> list;
    private final UpdateToggleListener updateToggleListener;

    /* JADX INFO: compiled from: ChildPermissionListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/ChildPermissionListAdapter$UpdateToggleListener;", "", "updateMainToggle", "", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface UpdateToggleListener {
        void updateMainToggle();
    }

    public final UpdateToggleListener getUpdateToggleListener() {
        return this.updateToggleListener;
    }

    public final List<ChildPermissionsScreen.Apps.Guests> getList() {
        return this.list;
    }

    public final void setList(List<ChildPermissionsScreen.Apps.Guests> list) {
        this.list = list;
    }

    public ChildPermissionListAdapter(UpdateToggleListener updateToggleListener, List<ChildPermissionsScreen.Apps.Guests> list) {
        Intrinsics.checkNotNullParameter(updateToggleListener, "updateToggleListener");
        this.updateToggleListener = updateToggleListener;
        this.list = list;
    }

    /* JADX INFO: compiled from: ChildPermissionListAdapter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/ChildPermissionListAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/ChildPermissionListAdapter;Landroid/view/View;)V", "title", "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", "setTitle", "(Landroid/widget/TextView;)V", "childSwitch", "Landroidx/appcompat/widget/SwitchCompat;", "getChildSwitch", "()Landroidx/appcompat/widget/SwitchCompat;", "setChildSwitch", "(Landroidx/appcompat/widget/SwitchCompat;)V", "divider", "getDivider", "()Landroid/view/View;", "setDivider", "(Landroid/view/View;)V", "switchContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getSwitchContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "setSwitchContainer", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private SwitchCompat childSwitch;
        private View divider;
        private ConstraintLayout switchContainer;
        final /* synthetic */ ChildPermissionListAdapter this$0;
        private TextView title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ChildPermissionListAdapter childPermissionListAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = childPermissionListAdapter;
            this.title = (TextView) itemView.findViewById(R.id.itemView);
            this.childSwitch = (SwitchCompat) itemView.findViewById(R.id.deactivation_switch);
            this.divider = itemView.findViewById(R.id.divider);
            this.switchContainer = (ConstraintLayout) itemView.findViewById(R.id.switch_container);
        }

        public final TextView getTitle() {
            return this.title;
        }

        public final void setTitle(TextView textView) {
            this.title = textView;
        }

        public final SwitchCompat getChildSwitch() {
            return this.childSwitch;
        }

        public final void setChildSwitch(SwitchCompat switchCompat) {
            this.childSwitch = switchCompat;
        }

        public final View getDivider() {
            return this.divider;
        }

        public final void setDivider(View view) {
            this.divider = view;
        }

        public final ConstraintLayout getSwitchContainer() {
            return this.switchContainer;
        }

        public final void setSwitchContainer(ConstraintLayout constraintLayout) {
            this.switchContainer = constraintLayout;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewType) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (this.layoutInflater == null) {
            this.layoutInflater = LayoutInflater.from(viewGroup.getContext());
        }
        LayoutInflater layoutInflater = this.layoutInflater;
        Intrinsics.checkNotNull(layoutInflater);
        View viewInflate = layoutInflater.inflate(R.layout.child_permissions_child_list_item, viewGroup, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final ViewHolder viewHolder, int poisiton) {
        Context context;
        Context context2;
        ChildPermissionsScreen.Apps.Guests.Capabilities capabilities;
        ChildPermissionsScreen.Apps.Guests.Guest guest;
        ChildPermissionsScreen.Apps.Guests.Guest guest2;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        List<ChildPermissionsScreen.Apps.Guests> list = this.list;
        String string = null;
        string = null;
        string = null;
        string = null;
        final ChildPermissionsScreen.Apps.Guests guests = list != null ? list.get(poisiton) : null;
        TextView title = viewHolder.getTitle();
        if (title != null) {
            title.setText(((guests == null || (guest2 = guests.getGuest()) == null) ? null : guest2.getFirstName()) + " " + ((guests == null || (guest = guests.getGuest()) == null) ? null : guest.getLastName()));
        }
        SwitchCompat childSwitch = viewHolder.getChildSwitch();
        if (childSwitch != null) {
            childSwitch.setChecked((guests == null || (capabilities = guests.getCapabilities()) == null || !capabilities.getCanAccessApp()) ? false : true);
        }
        SwitchCompat childSwitch2 = viewHolder.getChildSwitch();
        if (childSwitch2 != null) {
            childSwitch2.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.childpermission.ui.adapter.ChildPermissionListAdapter$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChildPermissionListAdapter.onBindViewHolder$lambda$0(guests, viewHolder, this, view);
                }
            });
        }
        ConstraintLayout switchContainer = viewHolder.getSwitchContainer();
        if (switchContainer != null) {
            switchContainer.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.childpermission.ui.adapter.ChildPermissionListAdapter$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChildPermissionListAdapter.onBindViewHolder$lambda$1(viewHolder, guests, this, view);
                }
            });
        }
        ConstraintLayout switchContainer2 = viewHolder.getSwitchContainer();
        if (switchContainer2 != null) {
            SwitchCompat childSwitch3 = viewHolder.getChildSwitch();
            if (childSwitch3 != null && childSwitch3.isChecked()) {
                SwitchCompat childSwitch4 = viewHolder.getChildSwitch();
                if (childSwitch4 != null && (context2 = childSwitch4.getContext()) != null) {
                    int i = R$string.accessibility_child_toggle_on;
                    TextView title2 = viewHolder.getTitle();
                    CharSequence text = title2 != null ? title2.getText() : null;
                    Integer numValueOf = Integer.valueOf(poisiton + 1);
                    List<ChildPermissionsScreen.Apps.Guests> list2 = this.list;
                    string = context2.getString(i, text, numValueOf, list2 != null ? Integer.valueOf(list2.size()) : null);
                }
            } else {
                SwitchCompat childSwitch5 = viewHolder.getChildSwitch();
                if (childSwitch5 != null && (context = childSwitch5.getContext()) != null) {
                    int i2 = R$string.accessibility_child_toggle_off;
                    TextView title3 = viewHolder.getTitle();
                    CharSequence text2 = title3 != null ? title3.getText() : null;
                    Integer numValueOf2 = Integer.valueOf(poisiton + 1);
                    List<ChildPermissionsScreen.Apps.Guests> list3 = this.list;
                    string = context.getString(i2, text2, numValueOf2, list3 != null ? Integer.valueOf(list3.size()) : null);
                }
            }
            switchContainer2.setContentDescription(string);
        }
        if (poisiton == getItemCount() - 1) {
            View divider = viewHolder.getDivider();
            if (divider != null) {
                divider.setVisibility(8);
                return;
            }
            return;
        }
        View divider2 = viewHolder.getDivider();
        if (divider2 != null) {
            divider2.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(ChildPermissionsScreen.Apps.Guests guests, ViewHolder viewHolder, ChildPermissionListAdapter childPermissionListAdapter, View view) {
        ChildPermissionsScreen.Apps.Guests.Capabilities capabilities;
        if (guests != null && (capabilities = guests.getCapabilities()) != null) {
            SwitchCompat childSwitch = viewHolder.getChildSwitch();
            boolean z = false;
            if (childSwitch != null && childSwitch.isChecked()) {
                z = true;
            }
            capabilities.setCanAccessApp(z);
        }
        childPermissionListAdapter.updateToggleListener.updateMainToggle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$1(ViewHolder viewHolder, ChildPermissionsScreen.Apps.Guests guests, ChildPermissionListAdapter childPermissionListAdapter, View view) {
        ChildPermissionsScreen.Apps.Guests.Capabilities capabilities;
        SwitchCompat childSwitch = viewHolder.getChildSwitch();
        boolean z = false;
        if (childSwitch != null) {
            SwitchCompat childSwitch2 = viewHolder.getChildSwitch();
            childSwitch.setChecked(!(childSwitch2 != null && childSwitch2.isChecked()));
        }
        if (guests != null && (capabilities = guests.getCapabilities()) != null) {
            SwitchCompat childSwitch3 = viewHolder.getChildSwitch();
            if (childSwitch3 != null && childSwitch3.isChecked()) {
                z = true;
            }
            capabilities.setCanAccessApp(z);
        }
        childPermissionListAdapter.updateToggleListener.updateMainToggle();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ChildPermissionsScreen.Apps.Guests> list = this.list;
        if (list != null) {
            return list.size();
        }
        return 0;
    }
}
