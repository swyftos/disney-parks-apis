package com.disney.wdpro.android.mdx.fragments.add_guest;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.Filter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.r;
import com.disney.wdpro.android.mdx.business.n;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.friendsservices.model.SuggestedFriend;
import com.disney.wdpro.friendsservices.model.SuggestedFriendEntries;
import com.disney.wdpro.reservations_linking_ui.model.AddedFriendModel;
import com.disney.wdpro.reservations_linking_ui.view.AutoCompleteFloatLabelTextField;
import com.disney.wdpro.reservations_linking_ui.view.FloatLabelClickableText;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.util.f0;
import com.disney.wdpro.support.widget.Loader;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.common.base.s;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes33.dex */
public abstract class l extends com.disney.wdpro.commons.f {
    private static final String EMPTY_AGE = "";
    private static final String ERROR_BANNER_TAG = "BannerAlertDialog";
    private static final String FRIEND_MODEL = "FRIEND_MODEL";
    private static final String SUGGESTED_FRIEND = "SUGGESTED_FRIEND";
    private static final String SUGGESTED_FRIEND_ENTRIES = "SUGGESTED_FRIEND_ENTRIES";
    protected e addAGuestActions;
    private f addGuestToolbarActions;
    private FloatLabelClickableText ageView;
    private xl.a alertHelper;
    private RelativeLayout container;
    private AutoCompleteFloatLabelTextField<com.disney.wdpro.android.mdx.adapters.b> firstNameEditText;
    private androidx.fragment.app.l fragDialog;
    protected AddedFriendModel friend;

    @Inject
    com.disney.wdpro.android.mdx.business.e friendManager;
    private AutoCompleteFloatLabelTextField<com.disney.wdpro.android.mdx.adapters.b> lastNameEditText;
    private Loader loader;
    private AccessibilityManager manager;

    @Inject
    com.disney.wdpro.android.mdx.views.f.a progressDialogManager;
    private View saveChangesButton;
    private FloatLabelClickableText suffixView;
    private SuggestedFriend suggestedFriend;
    private SuggestedFriendEntries suggestedFriendEntries;

    class a extends com.disney.wdpro.android.mdx.adapters.b {
        a(Context context, int i, List list, int i2, int i3, int i4, int i5) {
            super(context, i, list, i2, i3, i4, i5);
        }

        public Filter getFilter() {
            return new com.disney.wdpro.android.mdx.adapters.b.c(this, true);
        }
    }

    class b extends com.disney.wdpro.android.mdx.adapters.b {
        b(Context context, int i, List list, int i2, int i3, int i4, int i5) {
            super(context, i, list, i2, i3, i4, i5);
        }

        public Filter getFilter() {
            return new com.disney.wdpro.android.mdx.adapters.b.c(this, false);
        }
    }

    class c implements TextWatcher {
        c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            l lVar = l.this;
            lVar.friend.h(lVar.firstNameEditText.getText());
            l lVar2 = l.this;
            lVar2.y0(lVar2.v0());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    class d implements TextWatcher {
        d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            l lVar = l.this;
            lVar.friend.j(lVar.lastNameEditText.getText());
            l lVar2 = l.this;
            lVar2.y0(lVar2.v0());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public interface e {
        void d();

        void g(AddedFriendModel addedFriendModel, List<SuggestedFriend> list);

        void m(Profile profile);
    }

    public interface f {
        SnowballHeader getHeader();

        void setTitle(CharSequence charSequence);

        void y(boolean z);
    }

    private void B0() {
        View currentFocus = requireActivity().getCurrentFocus();
        if (currentFocus != null) {
            ((InputMethodManager) requireActivity().getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    private void C0() {
        SuggestedFriendEntries suggestedFriendEntries = this.suggestedFriendEntries;
        if (suggestedFriendEntries != null) {
            List entries = suggestedFriendEntries.getEntries();
            r rVarRequireActivity = requireActivity();
            int i = vk.i.family_and_friends_list_item;
            int i2 = vk.l.TWDCFont_Light_C2_D;
            int i3 = vk.l.TWDCFont_Light_C2_G;
            this.firstNameEditText.setAdapter(new a(rVarRequireActivity, i, entries, i2, i3, i3, i3));
            r rVarRequireActivity2 = requireActivity();
            int i4 = vk.i.family_and_friends_list_item;
            int i5 = vk.l.TWDCFont_Light_C2_D;
            int i6 = vk.l.TWDCFont_Light_C2_G;
            this.lastNameEditText.setAdapter(new b(rVarRequireActivity2, i4, entries, i5, i6, i6, i6));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D0() {
        View viewFindViewById;
        if (getActivity() != null && (viewFindViewById = requireActivity().findViewById(vk.g.img_pulldown_button)) != null) {
            viewFindViewById.sendAccessibilityEvent(8);
        }
        f fVar = this.addGuestToolbarActions;
        if (fVar != null) {
            fVar.getHeader().announceTitleContentDescription();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E0(View view) {
        W0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F0(View view, boolean z) {
        if (z) {
            W0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G0(View view) {
        b1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K0(View view, boolean z) {
        if (z) {
            b1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L0(View view) {
        if (v0()) {
            T0();
            ArrayList arrayListI = q1.i();
            SuggestedFriendEntries suggestedFriendEntries = this.suggestedFriendEntries;
            if (suggestedFriendEntries != null) {
                for (SuggestedFriend suggestedFriend : suggestedFriendEntries.getEntries()) {
                    if (com.google.common.base.l.k(APCommerceConstants.BLANK_SPACE).g(suggestedFriend.getPersonName().getFirstName().trim(), suggestedFriend.getPersonName().getLastName().trim(), new Object[0]).trim().equalsIgnoreCase(com.google.common.base.l.k(APCommerceConstants.BLANK_SPACE).g(this.friend.b().trim(), this.friend.d().trim(), new Object[0]).trim())) {
                        arrayListI.add(suggestedFriend);
                    }
                }
                if (!arrayListI.isEmpty()) {
                    x0(this.friend, arrayListI);
                    return;
                }
            }
            Z0(vk.k.add_guest_adding_this_guest);
            this.friendManager.createManagedFriend(this.friend.l());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M0(AdapterView adapterView, View view, int i, long j) {
        this.suggestedFriend = (SuggestedFriend) adapterView.getAdapter().getItem(i);
        c1();
        updateUI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O0(String[] strArr, int[] iArr, AdapterView adapterView, View view, int i, long j) {
        this.ageView.setText(strArr[i]);
        this.friend.g(iArr[i]);
        y0(v0());
        B0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P0(String[] strArr, AdapterView adapterView, View view, int i, long j) {
        String str = strArr[i];
        this.suffixView.setText(str);
        this.friend.k(str);
        y0(v0());
        B0();
    }

    private void U0() {
        this.ageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.fragments.add_guest.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.E0(view);
            }
        });
        this.ageView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.android.mdx.fragments.add_guest.d
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.F0(view, z);
            }
        });
        this.suffixView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.fragments.add_guest.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.G0(view);
            }
        });
        this.suffixView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.android.mdx.fragments.add_guest.f
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.K0(view, z);
            }
        });
        this.saveChangesButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.fragments.add_guest.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.L0(view);
            }
        });
        this.firstNameEditText.g(new c());
        this.lastNameEditText.g(new d());
        AdapterView.OnItemClickListener onItemClickListener = new AdapterView.OnItemClickListener() { // from class: com.disney.wdpro.android.mdx.fragments.add_guest.h
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                this.a.M0(adapterView, view, i, j);
            }
        };
        this.firstNameEditText.setOnItemClickListener(onItemClickListener);
        this.lastNameEditText.setOnItemClickListener(onItemClickListener);
    }

    private void W0() {
        B0();
        this.firstNameEditText.clearFocus();
        this.lastNameEditText.clearFocus();
        final String[] stringArray = getResources().getStringArray(vk.b.guest_age_labels);
        for (int i = 0; i < stringArray.length; i++) {
            String str = stringArray[i];
            stringArray[i] = com.disney.wdpro.commons.utils.m.c(str, str);
        }
        final int[] intArray = getResources().getIntArray(vk.b.guest_age_values);
        X0(com.disney.wdpro.android.mdx.views.e.l0(com.disney.wdpro.commons.utils.m.c(getString(vk.k.alert_title_age), getString(vk.k.alert_title_age)), stringArray, new com.disney.wdpro.android.mdx.views.e.b() { // from class: com.disney.wdpro.android.mdx.fragments.add_guest.j
            @Override // com.disney.wdpro.android.mdx.views.e.b
            public final void a(AdapterView adapterView, View view, int i2, long j) {
                this.a.O0(stringArray, intArray, adapterView, view, i2, j);
            }
        }));
    }

    private void Z0(int i) {
        this.loader.setVisibility(0);
        this.loader.setMessage(com.disney.wdpro.commons.utils.m.a(getString(i)));
        this.container.setVisibility(8);
    }

    private void a1(View view) {
        if (view.requestFocus()) {
            ((InputMethodManager) requireActivity().getSystemService("input_method")).showSoftInput(view, 1);
        }
    }

    private void b1() {
        B0();
        this.firstNameEditText.clearFocus();
        this.lastNameEditText.clearFocus();
        final String[] stringArray = getResources().getStringArray(vk.b.guest_suffix_labels);
        for (int i = 0; i < stringArray.length; i++) {
            String str = stringArray[i];
            stringArray[i] = com.disney.wdpro.commons.utils.m.c(str, str);
        }
        X0(com.disney.wdpro.android.mdx.views.e.l0(com.disney.wdpro.commons.utils.m.c(getString(vk.k.alert_title_suffix), getString(vk.k.alert_title_suffix)), stringArray, new com.disney.wdpro.android.mdx.views.e.b() { // from class: com.disney.wdpro.android.mdx.fragments.add_guest.k
            @Override // com.disney.wdpro.android.mdx.views.e.b
            public final void a(AdapterView adapterView, View view, int i2, long j) {
                this.a.P0(stringArray, adapterView, view, i2, j);
            }
        }));
    }

    private void c1() {
        this.friend.h(this.suggestedFriend.getPersonName().getFirstName());
        this.friend.j(this.suggestedFriend.getPersonName().getLastName());
        this.friend.k(this.suggestedFriend.getPersonName().getSuffix());
        this.friend.g(z0(this.suggestedFriend.getAge()));
    }

    private void updateUI() {
        this.firstNameEditText.setText(this.friend.b());
        this.lastNameEditText.setText(this.friend.d());
        int iA = this.friend.a();
        if (iA == -1) {
            this.ageView.setText("");
        } else if (iA == 0) {
            this.ageView.setText(com.disney.wdpro.commons.utils.m.c(getString(vk.k.add_guest_infant), getString(vk.k.add_guest_infant)));
        } else if (iA >= 18) {
            this.ageView.setText(com.disney.wdpro.commons.utils.m.c(getString(vk.k.add_guest_more_than_eighteen), getString(vk.k.add_guest_more_than_eighteen)));
        } else {
            this.ageView.setText(Integer.toString(iA));
        }
        this.suffixView.setText(this.friend.e());
        y0(v0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean v0() {
        n nVar = new n(getContext());
        EditText editText = this.firstNameEditText.getEditText();
        EditText editText2 = this.lastNameEditText.getEditText();
        nVar.a(editText, com.disney.wdpro.android.mdx.business.m.e(vk.k.common_first_name_is_required));
        nVar.a(editText, com.disney.wdpro.android.mdx.business.m.b(28, vk.k.family_and_friends_less_than_28));
        nVar.a(editText, com.disney.wdpro.android.mdx.business.m.c(2, vk.k.family_and_friends_at_least_2));
        nVar.a(editText, com.disney.wdpro.android.mdx.business.m.d("^[A-Za-z-' ]*$", vk.k.family_and_friends_specialchar));
        nVar.a(editText2, com.disney.wdpro.android.mdx.business.m.e(vk.k.common_last_name_is_required));
        nVar.a(editText2, com.disney.wdpro.android.mdx.business.m.b(28, vk.k.family_and_friends_less_than_28));
        nVar.a(editText2, com.disney.wdpro.android.mdx.business.m.c(2, vk.k.family_and_friends_at_least_2));
        nVar.a(editText2, com.disney.wdpro.android.mdx.business.m.d("^[A-Za-z-' ]*$", vk.k.family_and_friends_specialchar));
        nVar.a(this.ageView.getEditText(), com.disney.wdpro.android.mdx.business.m.e(vk.k.add_a_guest_age_required));
        return nVar.c();
    }

    private void x0(AddedFriendModel addedFriendModel, List<SuggestedFriend> list) {
        this.addAGuestActions.g(addedFriendModel, list);
    }

    private int z0(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.matches("[0-9]+")) {
                return Integer.parseInt(str);
            }
            if (str.equals(com.disney.wdpro.commons.utils.m.c(getString(vk.k.add_guest_infant), getString(vk.k.add_guest_infant)))) {
                return 0;
            }
            if (str.equals(com.disney.wdpro.commons.utils.m.c(getString(vk.k.add_guest_more_than_eighteen), getString(vk.k.add_guest_more_than_eighteen)))) {
                return 18;
            }
        }
        return -1;
    }

    protected abstract CharSequence A0();

    public void Q0(com.disney.wdpro.android.mdx.business.e.b bVar) {
        if (!bVar.isSuccess()) {
            V0();
            Y0();
            return;
        }
        Friend friend = (Friend) bVar.getPayload();
        if (!this.friend.f(this.suggestedFriend)) {
            this.friend.i(friend.getGuid());
            S0();
            return;
        }
        this.friend.i(this.suggestedFriend.getGuid());
        if (!TextUtils.isEmpty(this.suggestedFriend.getSwid())) {
            friend.setSwid(this.suggestedFriend.getSwid());
            this.friendManager.inviteRegisteredGuest(friend);
        } else if (TextUtils.isEmpty(this.suggestedFriend.getGuid())) {
            V0();
            Y0();
        } else {
            bVar.b().setGuid(this.suggestedFriend.getGuid());
            this.friendManager.inviteManagedGuest(bVar.a(), bVar.b());
        }
    }

    public void R0(com.disney.wdpro.android.mdx.business.e.f fVar) {
        V0();
        if (fVar.isSuccess()) {
            this.suggestedFriendEntries = (SuggestedFriendEntries) fVar.getPayload();
            C0();
        } else {
            Banner.from(com.disney.wdpro.commons.utils.m.a(getString(vk.k.error_banner_general_message)), ERROR_BANNER_TAG, requireActivity()).y();
        }
        U0();
    }

    protected void S0() {
        this.loader.setMessage(com.disney.wdpro.commons.utils.m.a(getString(vk.k.choose_party_loading)));
    }

    protected abstract void T0();

    protected void V0() {
        this.container.setVisibility(0);
        this.loader.setVisibility(8);
        if (this.manager.isEnabled()) {
            return;
        }
        this.firstNameEditText.h();
        a1(this.firstNameEditText.getEditText());
    }

    protected void X0(androidx.fragment.app.l lVar) {
        this.fragDialog = this.alertHelper.d(lVar);
    }

    protected void Y0() {
        Banner.from(com.disney.wdpro.commons.utils.m.a(getString(vk.k.transactional_error_message)), ERROR_BANNER_TAG, requireActivity()).z().y();
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        s.z(getActivity() instanceof e, " must implement AddAGuestActions.");
        s.z(getActivity() instanceof f, "your activity must implement AddGuestToolbarActions");
        this.addAGuestActions = requireActivity();
        f fVarRequireActivity = requireActivity();
        this.addGuestToolbarActions = fVarRequireActivity;
        fVarRequireActivity.setTitle(com.disney.wdpro.commons.utils.m.a(getString(vk.k.add_a_guest_title)));
        this.addGuestToolbarActions.getHeader().getHeaderViewTitle().setContentDescription(A0());
        if (bundle == null) {
            this.friend = new AddedFriendModel();
            Z0(vk.k.choose_party_loading);
            this.friendManager.retrieveSuggestedFriendsList(((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid());
            return;
        }
        this.friend = bundle.getParcelable(FRIEND_MODEL);
        this.suggestedFriend = bundle.getSerializable(SUGGESTED_FRIEND);
        SuggestedFriendEntries serializable = bundle.getSerializable(SUGGESTED_FRIEND_ENTRIES);
        this.suggestedFriendEntries = serializable;
        if (serializable == null) {
            Z0(vk.k.choose_party_loading);
            this.friendManager.retrieveSuggestedFriendsList(((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid());
            updateUI();
        } else {
            V0();
            C0();
            U0();
            updateUI();
        }
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        this.alertHelper = new xl.a(getFragmentManager(), getContext(), this.progressDialogManager, ((com.disney.wdpro.commons.f) this).analyticsHelper);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(vk.i.add_a_guest_fragment, viewGroup, false);
    }

    public void onPause() {
        super.onPause();
        androidx.fragment.app.l lVar = this.fragDialog;
        if (lVar != null) {
            lVar.dismiss();
        }
    }

    public void onResume() {
        super.onResume();
        w0();
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        AddedFriendModel addedFriendModel = this.friend;
        if (addedFriendModel != null) {
            bundle.putParcelable(FRIEND_MODEL, addedFriendModel);
        }
        SuggestedFriend suggestedFriend = this.suggestedFriend;
        if (suggestedFriend != null) {
            bundle.putSerializable(SUGGESTED_FRIEND, suggestedFriend);
        }
        SuggestedFriendEntries suggestedFriendEntries = this.suggestedFriendEntries;
        if (suggestedFriendEntries != null) {
            bundle.putSerializable(SUGGESTED_FRIEND_ENTRIES, suggestedFriendEntries);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        this.container = (RelativeLayout) view.findViewById(vk.g.reservations_linking_add_a_guest_container);
        this.loader = view.findViewById(vk.g.reservations_linking_loader_friends_and_family);
        this.firstNameEditText = view.findViewById(vk.g.reservations_linking_first_name_input);
        this.lastNameEditText = view.findViewById(vk.g.reservations_linking_last_name_input);
        this.saveChangesButton = view.findViewById(vk.g.reservations_linking_button_save_guest);
        this.ageView = view.findViewById(vk.g.reservations_linking_age_input);
        this.suffixView = view.findViewById(vk.g.reservations_linking_suffix_input);
        ((TextView) view.findViewById(vk.g.reservations_linking_required_label)).setText(com.disney.wdpro.commons.utils.m.a(getString(vk.k.required_label)));
        this.firstNameEditText.setLabel(com.disney.wdpro.commons.utils.m.a(getString(vk.k.add_a_guest_first_name_label)));
        this.lastNameEditText.setLabel(com.disney.wdpro.commons.utils.m.a(getString(vk.k.add_a_guest_last_name_label)));
        this.ageView.setLabel(com.disney.wdpro.commons.utils.m.a(getString(vk.k.add_a_guest_age_label)));
        this.suffixView.setLabel(com.disney.wdpro.commons.utils.m.a(getString(vk.k.add_a_guest_suffix_label)));
        ((TextView) this.saveChangesButton).setText(com.disney.wdpro.commons.utils.m.a(getString(vk.k.add_a_guest_save_changes)));
        this.manager = (AccessibilityManager) requireActivity().getSystemService("accessibility");
    }

    protected void w0() {
        getView().postDelayed(new Runnable() { // from class: com.disney.wdpro.android.mdx.fragments.add_guest.i
            @Override // java.lang.Runnable
            public final void run() {
                this.a.D0();
            }
        }, f0.r(getContext()));
    }

    protected void y0(boolean z) {
        this.saveChangesButton.setEnabled(z);
    }
}
