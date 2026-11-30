package com.disney.wdpro.android.mdx.fragments.cag_mep;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.FriendEntries;
import com.disney.wdpro.profile_ui.manager.CastAsGuestManager;
import com.disney.wdpro.service.model.CastAsGuest;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.disney.wdpro.service.model.cag.AssignCastEntitlement;
import com.google.common.collect.q1;
import com.squareup.otto.Subscribe;
import com.squareup.picasso.Picasso;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes33.dex */
public class r extends com.disney.wdpro.commons.f implements bn.a {
    private static final String LIFE_CHANGE_EVENT_STATUS = "life_change_event_status";
    private b actionListener;
    private Button addFriendButton;
    private TextView addNewGuestAction;
    private xl.a alertHelper;
    private View asignPassToTitle;
    private com.disney.wdpro.android.mdx.adapters.a cagFriendsAdapter;
    private CastAsGuest castAsGuest;

    @Inject
    CastAsGuestManager castAsGuestManager;
    private Friend createdFriend;
    private ListView friendsFamilySelection;
    private ListView guestPassListView;
    private ImageView infoIcon;
    private View mAgePanelView;
    private TextView mAgeTextView;
    private int mAgeValue;
    private ImageView mAvatarImage;
    private EditText mFirstNameEditText;
    private Friend mFriend;

    @Inject
    com.disney.wdpro.android.mdx.business.e mFriendManager;
    private List<Friend> mFriendsList;
    private EditText mLastNameEditText;
    private ImageView mSecondaryAvatarImage;
    private String newFriendGuid;
    private LinearLayout newGuestLayout;
    private TextView primaryEntitlementId;
    private TextView primaryName;

    @Inject
    com.disney.wdpro.android.mdx.views.f.a progressDialogManager;
    private Button saveButton;
    private CheckBox secondaryConfirmSelection;
    private TextView secondaryConfirmWarningMsg;
    private TextView secondaryEntitlementId;
    private TextView secondaryName;
    private Button selectExistingButton;
    private Friend selectedFriend;

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            r.this.D0();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public interface b {
        com.disney.wdpro.android.mdx.business.a a();

        void f();

        void q0(Friend friend);
    }

    private View.OnClickListener A0() {
        return new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.fragments.cag_mep.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.R0(view);
            }
        };
    }

    private View.OnClickListener B0() {
        return new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.fragments.cag_mep.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.S0(view);
            }
        };
    }

    private TextWatcher C0() {
        return new a();
    }

    private void E0() {
        if (this.mFriendsList != null) {
            f1();
        } else {
            this.alertHelper.h();
            this.mFriendManager.retrieveFriends();
        }
    }

    private boolean F0(TextView textView) {
        return !TextUtils.isEmpty(textView.getText());
    }

    private List<Friend> G0(List<Friend> list) {
        return q1.j(com.google.common.collect.u.b(list, new com.google.common.base.t() { // from class: com.disney.wdpro.android.mdx.fragments.cag_mep.i
            public final boolean apply(Object obj) {
                return r.k0((Friend) obj);
            }
        }));
    }

    private View.OnClickListener K0() {
        return new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.fragments.cag_mep.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.T0(view);
            }
        };
    }

    private boolean L0() {
        return !TextUtils.isEmpty(this.mAgeTextView.getText().toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M0(View view) {
        g1(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O0(View view) {
        g1(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P0(View view) {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.e("Affiliation_AddNewGuest", new Map.Entry[0]);
        if (this.newGuestLayout.getVisibility() == 0 && u0() && l1()) {
            this.alertHelper.h();
            j1();
            this.mFriendManager.createManagedFriendAndUpdateFriendsList(this.mFriend);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q0(AdapterView adapterView, View view, int i, long j) {
        String[] stringArray = getResources().getStringArray(vk.b.friend_age_labels);
        this.mAgeValue = getResources().getIntArray(vk.b.friend_age_values)[i];
        this.mAgeTextView.setText(stringArray[i]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R0(View view) {
        this.alertHelper.d(com.disney.wdpro.android.mdx.views.e.l0(getString(vk.k.alert_title_age), getResources().getStringArray(vk.b.friend_age_labels), new com.disney.wdpro.android.mdx.views.e.b() { // from class: com.disney.wdpro.android.mdx.fragments.cag_mep.o
            @Override // com.disney.wdpro.android.mdx.views.e.b
            public final void a(AdapterView adapterView, View view2, int i, long j) {
                this.a.Q0(adapterView, view2, i, j);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S0(View view) {
        this.selectedFriend = this.cagFriendsAdapter.c();
        if (this.secondaryName.getVisibility() != 0) {
            Friend friend = this.selectedFriend;
            if (friend != null) {
                a1(friend);
                return;
            } else {
                this.alertHelper.g();
                return;
            }
        }
        this.alertHelper.h();
        if (this.selectedFriend != null) {
            if (getArguments() == null || !getArguments().getBoolean(LIFE_CHANGE_EVENT_STATUS)) {
                v0(this.selectedFriend);
                return;
            } else {
                w0(this.selectedFriend);
                return;
            }
        }
        if (this.createdFriend != null) {
            if (getArguments().getBoolean(LIFE_CHANGE_EVENT_STATUS)) {
                w0(this.createdFriend);
            } else {
                v0(this.createdFriend);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T0(View view) {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.e("Affiliation_Spouse_Info", new Map.Entry[0]);
        this.actionListener.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U0(CompoundButton compoundButton, boolean z) {
        if (!z) {
            this.saveButton.setEnabled(false);
        } else {
            ((com.disney.wdpro.commons.f) this).analyticsHelper.e("Affiliation_ConfirmSpouse_Check", new Map.Entry[0]);
            this.saveButton.setEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V0(AdapterView adapterView, View view, int i, long j) {
        if (this.cagFriendsAdapter != null) {
            this.saveButton.setEnabled(true);
            this.cagFriendsAdapter.f(i);
        }
    }

    public static r W0(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(LIFE_CHANGE_EVENT_STATUS, z);
        r rVar = new r();
        rVar.setArguments(bundle);
        return rVar;
    }

    private void a1(Friend friend) {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.e("Affiliation_Spouse_Save", new Map.Entry[0]);
        this.addFriendButton.setVisibility(8);
        this.addNewGuestAction.setVisibility(8);
        this.newGuestLayout.setVisibility(8);
        this.infoIcon.setVisibility(8);
        this.saveButton.setVisibility(0);
        this.saveButton.setEnabled(false);
        e1(0);
        if (friend.getAvatar() != null) {
            Picasso.get().load(friend.getAvatar().getImageAvatar()).into(this.mSecondaryAvatarImage);
        }
        this.secondaryName.setText(friend.getName());
        this.secondaryConfirmSelection.setVisibility(0);
        this.secondaryConfirmWarningMsg.setVisibility(0);
        this.asignPassToTitle.setVisibility(8);
        this.friendsFamilySelection.setVisibility(8);
    }

    private void b1() {
        this.mFirstNameEditText.setText("");
        this.mLastNameEditText.setText("");
        this.mAgeValue = -1;
        this.mAgeTextView.setText("");
    }

    private CompoundButton.OnCheckedChangeListener c1() {
        return new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.android.mdx.fragments.cag_mep.n
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.U0(compoundButton, z);
            }
        };
    }

    private void d1() {
        this.mFirstNameEditText.addTextChangedListener(C0());
        this.mLastNameEditText.addTextChangedListener(C0());
        this.mAgeTextView.addTextChangedListener(C0());
        this.addNewGuestAction.setOnClickListener(y0());
        this.selectExistingButton.setOnClickListener(x0());
        this.saveButton.setOnClickListener(B0());
        this.addFriendButton.setOnClickListener(z0());
        this.secondaryConfirmSelection.setOnCheckedChangeListener(c1());
        this.infoIcon.setOnClickListener(K0());
        this.friendsFamilySelection.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.disney.wdpro.android.mdx.fragments.cag_mep.j
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                this.a.V0(adapterView, view, i, j);
            }
        });
    }

    private void e1(int i) {
        this.secondaryName.setVisibility(i);
        this.mSecondaryAvatarImage.setVisibility(i);
    }

    private void f1() {
        List<Friend> list;
        ListAdapter aVar = new com.disney.wdpro.android.mdx.adapters.a(requireActivity(), this.mFriendsList);
        this.cagFriendsAdapter = aVar;
        this.friendsFamilySelection.setAdapter(aVar);
        this.saveButton.setEnabled(false);
        if (this.newFriendGuid == null || (list = this.mFriendsList) == null || list.size() <= 0) {
            return;
        }
        for (int i = 0; i < this.mFriendsList.size(); i++) {
            Friend friend = this.mFriendsList.get(i);
            if (friend != null && this.newFriendGuid.equals(friend.getGuid())) {
                com.disney.wdpro.android.mdx.adapters.a aVar2 = this.cagFriendsAdapter;
                if (aVar2 != null) {
                    aVar2.f(aVar2.d(friend));
                }
                if (friend.getXid() != null) {
                    this.newFriendGuid = null;
                    return;
                }
                return;
            }
        }
    }

    private void g1(boolean z) {
        if (z) {
            this.saveButton.setVisibility(8);
            this.addNewGuestAction.setVisibility(8);
            this.friendsFamilySelection.setVisibility(8);
            this.newGuestLayout.setVisibility(0);
            this.selectExistingButton.setVisibility(com.disney.wdpro.commons.utils.d.a(this.mFriendsList) ? 8 : 0);
            this.addFriendButton.setVisibility(0);
            b1();
            return;
        }
        this.saveButton.setVisibility(0);
        this.addNewGuestAction.setVisibility(0);
        this.friendsFamilySelection.setVisibility(0);
        this.asignPassToTitle.setVisibility(0);
        this.newGuestLayout.setVisibility(8);
        this.selectExistingButton.setVisibility(8);
        this.addFriendButton.setVisibility(8);
    }

    private void i1() {
        UserMinimumProfile userMinimumProfile = (UserMinimumProfile) ((com.disney.wdpro.commons.f) this).authenticationManager.getUserData();
        this.primaryName.setText(com.google.common.base.l.k(APCommerceConstants.BLANK_SPACE).g(userMinimumProfile.getFirstName(), userMinimumProfile.getLastName(), new Object[0]).trim());
        Picasso.get().load(userMinimumProfile.getAvatar() != null ? userMinimumProfile.getAvatar().getImageAvatar() : null).placeholder(vk.e.mdx_default_avatar).into(this.mAvatarImage);
    }

    private void j1() {
        if (this.mFriend == null) {
            this.mFriend = new Friend();
        }
        this.mFriend.setFirstName(this.mFirstNameEditText.getText().toString());
        this.mFriend.setLastName(this.mLastNameEditText.getText().toString());
        this.mFriend.setAge(this.mAgeValue);
    }

    public static /* synthetic */ boolean k0(Friend friend) {
        return !friend.isTertiary();
    }

    private boolean l1() {
        if (L0()) {
            return true;
        }
        this.alertHelper.d(com.disney.wdpro.android.mdx.views.c.p0(getString(vk.k.family_and_friends_required_info), getString(vk.k.family_and_friends_enter_age_bday)));
        return false;
    }

    private boolean t0() {
        return F0(this.mFirstNameEditText) && F0(this.mLastNameEditText) && F0(this.mAgeTextView);
    }

    private void v0(Friend friend) {
        this.castAsGuest.setSecondaryFirstName(friend.getFirstName());
        this.castAsGuest.setSecondaryLastName(friend.getLastName());
        if (friend.getAvatar() != null) {
            this.castAsGuest.setSecondaryAvatarUrl(friend.getAvatar().getImageAvatar());
        }
        AssignCastEntitlement assignCastEntitlement = new AssignCastEntitlement();
        assignCastEntitlement.setVisualId(this.castAsGuest.getFormattedVisualId());
        assignCastEntitlement.setLastName(this.castAsGuest.getMepLastName());
        assignCastEntitlement.setAtsGuest(String.format("ats-guest/%s", this.castAsGuest.getAtsGuestId()));
        assignCastEntitlement.setActiveGuest(String.format("guest/id;swid=%s/profile", ((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid()));
        assignCastEntitlement.setPartner(String.format("assembly/guest/%s/profile", friend.getXid()));
        this.castAsGuestManager.assignCastEntitlement(assignCastEntitlement);
    }

    private void w0(Friend friend) {
        AssignCastEntitlement assignCastEntitlement = new AssignCastEntitlement();
        assignCastEntitlement.setVisualId(this.castAsGuest.getSecondaryXbandId());
        assignCastEntitlement.setLastName(this.castAsGuest.getSecondaryLastName());
        this.castAsGuest.setSecondaryFirstName(friend.getFirstName());
        this.castAsGuest.setSecondaryLastName(friend.getLastName());
        if (friend.getAvatar() != null) {
            this.castAsGuest.setSecondaryAvatarUrl(friend.getAvatar().getImageAvatar());
        }
        assignCastEntitlement.setAtsGuest(String.format("ats-guest/%s", this.castAsGuest.getAtsGuestId()));
        assignCastEntitlement.setActiveGuest(String.format("guest/id;guid=%s/profile", friend.getGuid()));
        this.castAsGuestManager.assignCastEntitlement(assignCastEntitlement);
    }

    private View.OnClickListener x0() {
        return new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.fragments.cag_mep.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.M0(view);
            }
        };
    }

    private View.OnClickListener y0() {
        return new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.fragments.cag_mep.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.O0(view);
            }
        };
    }

    private View.OnClickListener z0() {
        return new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.fragments.cag_mep.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.P0(view);
            }
        };
    }

    protected void D0() {
        this.addFriendButton.setEnabled(t0());
    }

    @Subscribe
    public void X0(CastAsGuestManager.AssignCastEntitlementEvent assignCastEntitlementEvent) {
        this.alertHelper.a();
        if (!assignCastEntitlementEvent.isSuccess()) {
            this.alertHelper.g();
            return;
        }
        ((com.disney.wdpro.commons.f) this).analyticsHelper.e("Affiliation_ConfirmSpouse_Save", new Map.Entry[0]);
        Friend friend = this.selectedFriend;
        if (friend == null) {
            friend = this.createdFriend;
        }
        this.actionListener.q0(friend);
    }

    @Subscribe
    public void Y0(com.disney.wdpro.android.mdx.business.e.a aVar) {
        this.alertHelper.a();
        if (!aVar.isSuccess()) {
            this.alertHelper.a();
            this.alertHelper.d(com.disney.wdpro.android.mdx.views.c.p0(com.disney.wdpro.commons.utils.m.a(getString(vk.k.common_we_are_sorry)), com.disney.wdpro.commons.utils.m.a(getString(vk.k.tickets_cannot_create_friend))));
            return;
        }
        ((com.disney.wdpro.commons.f) this).analyticsHelper.e("Affiliation_AddNewGuest_Save", new Map.Entry[0]);
        Friend friend = (Friend) aVar.getPayload();
        this.createdFriend = friend;
        this.newFriendGuid = friend.getGuid();
        this.mFriendsList = G0(aVar.a());
        this.selectExistingButton.setVisibility(8);
        f1();
        a1(this.createdFriend);
    }

    @Subscribe
    public void Z0(com.disney.wdpro.android.mdx.business.e.e eVar) {
        this.alertHelper.a();
        if (eVar.isSuccess()) {
            this.mFriendsList = ((FriendEntries) eVar.getPayload()).filterFamilyAndFriends();
            f1();
        }
    }

    public String getAnalyticsPageName() {
        return "tools/addaffiliation/confirmdetails";
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        this.alertHelper = new xl.a(getFragmentManager(), getContext(), this.progressDialogManager, ((com.disney.wdpro.commons.f) this).analyticsHelper);
        requireActivity().setTitle(com.disney.wdpro.commons.utils.m.a(getString(vk.k.confirm_mep_title)));
        b bVarRequireActivity = requireActivity();
        this.actionListener = bVarRequireActivity;
        this.castAsGuest = bVarRequireActivity.a().b();
        this.primaryEntitlementId.setText(com.disney.wdpro.commons.utils.m.e(getString(vk.k.mep_entitlement_id), new Object[]{this.castAsGuest.getVisualId()}));
        this.secondaryEntitlementId.setText(com.disney.wdpro.commons.utils.m.e(getString(vk.k.mep_entitlement_id), new Object[]{this.castAsGuest.getSpouseVisualId()}));
        i1();
        List filteredGuestPasses = this.castAsGuest.getFilteredGuestPasses();
        if (com.disney.wdpro.commons.utils.d.a(filteredGuestPasses)) {
            return;
        }
        com.disney.wdpro.android.mdx.adapters.c cVar = new com.disney.wdpro.android.mdx.adapters.c(requireActivity(), vk.i.fragment_mep_confirmation_guest_pass_list);
        cVar.addAll(filteredGuestPasses);
        this.guestPassListView.setAdapter((ListAdapter) cVar);
    }

    public boolean onBackPressed() {
        this.cagFriendsAdapter.b();
        if (this.newGuestLayout.getVisibility() == 0) {
            g1(false);
            return true;
        }
        if (this.secondaryConfirmSelection.getVisibility() != 0) {
            return false;
        }
        this.saveButton.setVisibility(8);
        e1(8);
        this.secondaryConfirmSelection.setVisibility(8);
        this.secondaryConfirmSelection.setSelectAllOnFocus(false);
        this.saveButton.setEnabled(false);
        this.secondaryConfirmWarningMsg.setVisibility(8);
        g1(false);
        return true;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(vk.i.fragment_mep_secondary_confirmation_pass_detail, viewGroup, false);
        this.primaryName = (TextView) viewInflate.findViewById(vk.g.primary_name);
        this.primaryEntitlementId = (TextView) viewInflate.findViewById(vk.g.primary_entitlement_id);
        this.secondaryEntitlementId = (TextView) viewInflate.findViewById(vk.g.secondary_entitlement_id);
        this.mAvatarImage = (ImageView) viewInflate.findViewById(vk.g.avatar_image);
        this.friendsFamilySelection = (ListView) viewInflate.findViewById(vk.g.cag_mep_friend_list);
        this.newGuestLayout = (LinearLayout) viewInflate.findViewById(vk.g.enter_new_user_layout);
        this.addNewGuestAction = (TextView) viewInflate.findViewById(vk.g.add_new_guest_action);
        Button button = (Button) viewInflate.findViewById(vk.g.select_existing_guest);
        this.selectExistingButton = button;
        button.setText(com.disney.wdpro.commons.utils.m.a(getString(vk.k.select_an_existing_guest)));
        EditText editText = (EditText) viewInflate.findViewById(vk.g.txt_first_name);
        this.mFirstNameEditText = editText;
        editText.setHint(com.disney.wdpro.commons.utils.m.a(getString(vk.k.common_req_firstname)));
        EditText editText2 = (EditText) viewInflate.findViewById(vk.g.txt_last_name);
        this.mLastNameEditText = editText2;
        editText2.setHint(com.disney.wdpro.commons.utils.m.a(getString(vk.k.common_req_lastname)));
        this.mAgeTextView = (TextView) viewInflate.findViewById(vk.g.txt_age);
        this.mAgePanelView = viewInflate.findViewById(vk.g.view_age_panel);
        this.addFriendButton = (Button) viewInflate.findViewById(vk.g.add_friend_button);
        this.mAgePanelView.setOnClickListener(A0());
        Button button2 = (Button) viewInflate.findViewById(vk.g.save_button);
        this.saveButton = button2;
        button2.setText(com.disney.wdpro.commons.utils.m.a(getString(vk.k.save)));
        this.secondaryName = (TextView) viewInflate.findViewById(vk.g.secondary_name);
        this.mSecondaryAvatarImage = (ImageView) viewInflate.findViewById(vk.g.secondary_avatar_image);
        this.asignPassToTitle = viewInflate.findViewById(vk.g.assign_pass_to_title);
        CheckBox checkBox = (CheckBox) viewInflate.findViewById(vk.g.select_confirmation);
        this.secondaryConfirmSelection = checkBox;
        checkBox.setText(com.disney.wdpro.commons.utils.m.a(getString(vk.k.secondary_pass_confirmation_msg)));
        this.secondaryConfirmSelection.setVisibility(8);
        TextView textView = (TextView) viewInflate.findViewById(vk.g.warning_msg);
        this.secondaryConfirmWarningMsg = textView;
        textView.setVisibility(8);
        this.infoIcon = (ImageView) viewInflate.findViewById(vk.g.informational_icon);
        this.guestPassListView = (ListView) viewInflate.findViewById(vk.g.guest_pass_list);
        d1();
        return viewInflate;
    }

    public void onResume() {
        super.onResume();
        E0();
    }

    public boolean u0() {
        com.disney.wdpro.android.mdx.business.n nVar = new com.disney.wdpro.android.mdx.business.n(getContext());
        nVar.a(this.mFirstNameEditText, com.disney.wdpro.android.mdx.business.m.e(vk.k.common_first_name_is_required));
        nVar.a(this.mFirstNameEditText, com.disney.wdpro.android.mdx.business.m.b(28, vk.k.family_and_friends_less_than_28));
        nVar.a(this.mFirstNameEditText, com.disney.wdpro.android.mdx.business.m.d("^[A-Za-z-' ]*$", vk.k.family_and_friends_specialchar));
        nVar.a(this.mLastNameEditText, com.disney.wdpro.android.mdx.business.m.e(vk.k.common_last_name_is_required));
        nVar.a(this.mLastNameEditText, com.disney.wdpro.android.mdx.business.m.b(28, vk.k.family_and_friends_less_than_28));
        nVar.a(this.mLastNameEditText, com.disney.wdpro.android.mdx.business.m.d("^[A-Za-z-' ]*$", vk.k.family_and_friends_specialchar));
        return nVar.c();
    }
}
