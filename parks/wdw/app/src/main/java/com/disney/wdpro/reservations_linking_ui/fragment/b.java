package com.disney.wdpro.reservations_linking_ui.fragment;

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
import android.widget.Filter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.r;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.friendsservices.model.SuggestedFriend;
import com.disney.wdpro.friendsservices.model.SuggestedFriendEntries;
import com.disney.wdpro.reservations_linking_ui.model.AddedFriendModel;
import com.disney.wdpro.reservations_linking_ui.view.AutoCompleteFloatLabelTextField;
import com.disney.wdpro.reservations_linking_ui.view.FloatLabelClickableText;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.widget.Loader;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.common.base.s;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.List;
import u60.p;

/* JADX INFO: loaded from: classes26.dex */
public abstract class b extends com.disney.wdpro.commons.f {
    private static final String EMPTY_AGE = "";
    private static final String ERROR_BANNER_TAG = "BannerAlertDialog";
    private static final String FRIEND_MODEL = "FRIEND_MODEL";
    private static final String SUGGESTED_FRIEND = "SUGGESTED_FRIEND";
    private static final String SUGGESTED_FRIEND_ENTRIES = "SUGGESTED_FRIEND_ENTRIES";
    protected n addAGuestActions;
    private o addGuestToolbarActions;
    private FloatLabelClickableText ageView;
    private com.disney.wdpro.reservations_linking_ui.util.a alertHelper;
    private RelativeLayout container;
    private AutoCompleteFloatLabelTextField<com.disney.wdpro.reservations_linking_ui.adapters.i> firstNameEditText;
    private androidx.fragment.app.l fragDialog;
    protected AddedFriendModel friend;
    protected com.disney.wdpro.reservations_linking_ui.manager.a friendManager;
    private AutoCompleteFloatLabelTextField<com.disney.wdpro.reservations_linking_ui.adapters.i> lastNameEditText;
    private Loader loader;
    private AccessibilityManager manager;
    private View saveChangesButton;
    private FloatLabelClickableText suffixView;
    private SuggestedFriend suggestedFriend;
    private SuggestedFriendEntries suggestedFriendEntries;

    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            b.this.suggestedFriend = (SuggestedFriend) adapterView.getAdapter().getItem(i);
            b.this.V0();
            b.this.updateUI();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.reservations_linking_ui.fragment.b$b, reason: collision with other inner class name */
    class C0011b implements com.disney.wdpro.reservations_linking_ui.fragment.d.c {
        final /* synthetic */ String[] val$ageLabels;
        final /* synthetic */ int[] val$ageValues;

        C0011b(String[] strArr, int[] iArr) {
            this.val$ageLabels = strArr;
            this.val$ageValues = iArr;
        }

        @Override // com.disney.wdpro.reservations_linking_ui.fragment.d.c
        public void a(AdapterView<?> adapterView, View view, int i, long j) {
            b.this.ageView.setText(this.val$ageLabels[i]);
            b.this.friend.g(this.val$ageValues[i]);
            b bVar = b.this;
            bVar.B0(bVar.y0());
            b.this.E0();
        }
    }

    class c implements com.disney.wdpro.reservations_linking_ui.fragment.d.c {
        final /* synthetic */ String[] val$suffixValues;

        c(String[] strArr) {
            this.val$suffixValues = strArr;
        }

        @Override // com.disney.wdpro.reservations_linking_ui.fragment.d.c
        public void a(AdapterView<?> adapterView, View view, int i, long j) {
            String str = this.val$suffixValues[i];
            b.this.suffixView.setText(str);
            b.this.friend.k(str);
            b bVar = b.this;
            bVar.B0(bVar.y0());
            b.this.E0();
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewFindViewById;
            if (b.this.getActivity() != null && (viewFindViewById = b.this.getActivity().findViewById(s60.e.img_pulldown_button)) != null) {
                viewFindViewById.sendAccessibilityEvent(8);
            }
            if (b.this.addGuestToolbarActions != null) {
                b.this.addGuestToolbarActions.getHeader().announceTitleContentDescription();
            }
        }
    }

    class e extends com.disney.wdpro.reservations_linking_ui.adapters.i {
        e(Context context, int i, List list, int i2, int i3, int i4, int i5) {
            super(context, i, list, i2, i3, i4, i5);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Filterable
        public Filter getFilter() {
            return new com.disney.wdpro.reservations_linking_ui.adapters.i.c(true);
        }
    }

    class f extends com.disney.wdpro.reservations_linking_ui.adapters.i {
        f(Context context, int i, List list, int i2, int i3, int i4, int i5) {
            super(context, i, list, i2, i3, i4, i5);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Filterable
        public Filter getFilter() {
            return new com.disney.wdpro.reservations_linking_ui.adapters.i.c(false);
        }
    }

    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.this.P0();
        }
    }

    class h implements View.OnFocusChangeListener {
        h() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            if (z) {
                b.this.P0();
            }
        }
    }

    class i implements View.OnClickListener {
        i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.this.U0();
        }
    }

    class j implements View.OnFocusChangeListener {
        j() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            if (z) {
                b.this.U0();
            }
        }
    }

    class k implements View.OnClickListener {
        k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (b.this.y0()) {
                ArrayList arrayListI = q1.i();
                if (b.this.suggestedFriendEntries != null) {
                    for (SuggestedFriend suggestedFriend : b.this.suggestedFriendEntries.getEntries()) {
                        if (com.disney.wdpro.reservations_linking_ui.util.f.b(suggestedFriend.getPersonName().getFirstName().trim(), suggestedFriend.getPersonName().getLastName().trim()).equalsIgnoreCase(com.disney.wdpro.reservations_linking_ui.util.f.b(b.this.friend.b().trim(), b.this.friend.d().trim()))) {
                            arrayListI.add(suggestedFriend);
                        }
                    }
                    if (!arrayListI.isEmpty()) {
                        b bVar = b.this;
                        bVar.A0(bVar.friend, arrayListI);
                        return;
                    }
                }
                b.this.S0(s60.h.add_guest_adding_this_guest);
                b bVar2 = b.this;
                bVar2.friendManager.createManagedFriend(bVar2.friend.l());
            }
        }
    }

    class l implements TextWatcher {
        l() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            b bVar = b.this;
            bVar.friend.h(bVar.firstNameEditText.getText());
            b bVar2 = b.this;
            bVar2.B0(bVar2.y0());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    class m implements TextWatcher {
        m() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            b bVar = b.this;
            bVar.friend.j(bVar.lastNameEditText.getText());
            b bVar2 = b.this;
            bVar2.B0(bVar2.y0());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public interface n {
        void d();

        void g(AddedFriendModel addedFriendModel, List<SuggestedFriend> list);

        void m(Profile profile);
    }

    public interface o {
        void I(boolean z);

        SnowballHeader getHeader();

        void setTitle(CharSequence charSequence);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0(AddedFriendModel addedFriendModel, List<SuggestedFriend> list) {
        this.addAGuestActions.g(addedFriendModel, list);
    }

    private int C0(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.matches("[0-9]+")) {
                return Integer.parseInt(str);
            }
            if (str.equals(com.disney.wdpro.commons.utils.m.c(getString(s60.h.add_guest_infant), getString(s60.h.add_guest_infant)))) {
                return 0;
            }
            if (str.equals(com.disney.wdpro.commons.utils.m.c(getString(s60.h.add_guest_more_than_eighteen), getString(s60.h.add_guest_more_than_eighteen)))) {
                return 18;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E0() {
        View currentFocus = getActivity().getCurrentFocus();
        if (currentFocus != null) {
            ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    private void F0() {
        String strTrim;
        SuggestedFriendEntries suggestedFriendEntries = this.suggestedFriendEntries;
        if (suggestedFriendEntries != null) {
            List entries = suggestedFriendEntries.getEntries();
            String userSwid = ((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid();
            UserMinimumProfile userMinimumProfile = (UserMinimumProfile) ((com.disney.wdpro.commons.f) this).authenticationManager.getUserData();
            if (userMinimumProfile != null) {
                strTrim = (userMinimumProfile.getFirstName() + m60.a.EMPTY_VALUE_NOTIFICATIONS_PREF + userMinimumProfile.getLastName()).trim();
            } else {
                strTrim = "";
            }
            String str = strTrim;
            r activity = getActivity();
            int i2 = s60.g.family_and_friends_list_item;
            int i3 = s60.i.TWDCFont_Light_C2_D;
            int i4 = s60.i.TWDCFont_Light_C2_G;
            e eVar = new e(activity, i2, entries, i3, i4, i4, i4);
            eVar.g(userSwid, str);
            this.firstNameEditText.setAdapter(eVar);
            r activity2 = getActivity();
            int i5 = s60.g.family_and_friends_list_item;
            int i6 = s60.i.TWDCFont_Light_C2_D;
            int i7 = s60.i.TWDCFont_Light_C2_G;
            f fVar = new f(activity2, i5, entries, i6, i7, i7, i7);
            fVar.g(userSwid, str);
            this.lastNameEditText.setAdapter(fVar);
        }
    }

    private void M0() {
        this.ageView.setOnClickListener(new g());
        this.ageView.setOnFocusChangeListener(new h());
        this.suffixView.setOnClickListener(new i());
        this.suffixView.setOnFocusChangeListener(new j());
        this.saveChangesButton.setOnClickListener(new k());
        this.firstNameEditText.g(new l());
        this.lastNameEditText.g(new m());
        a aVar = new a();
        this.firstNameEditText.setOnItemClickListener(aVar);
        this.lastNameEditText.setOnItemClickListener(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P0() {
        E0();
        this.firstNameEditText.clearFocus();
        this.lastNameEditText.clearFocus();
        String[] stringArray = getResources().getStringArray(s60.a.guest_age_labels);
        for (int i2 = 0; i2 < stringArray.length; i2++) {
            String str = stringArray[i2];
            stringArray[i2] = com.disney.wdpro.commons.utils.m.c(str, str);
        }
        Q0(com.disney.wdpro.reservations_linking_ui.fragment.d.k0(com.disney.wdpro.commons.utils.m.a(getString(s60.h.resort_reservation_age)), stringArray, new C0011b(stringArray, getResources().getIntArray(s60.a.guest_age_values))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S0(int i2) {
        this.loader.setVisibility(0);
        this.loader.setMessage(com.disney.wdpro.commons.utils.m.a(getString(i2)));
        this.container.setVisibility(8);
    }

    private void T0(View view) {
        if (view.requestFocus()) {
            ((InputMethodManager) getActivity().getSystemService("input_method")).showSoftInput(view, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U0() {
        E0();
        this.firstNameEditText.clearFocus();
        this.lastNameEditText.clearFocus();
        String[] stringArray = getResources().getStringArray(s60.a.guest_suffix_labels);
        for (int i2 = 0; i2 < stringArray.length; i2++) {
            String str = stringArray[i2];
            stringArray[i2] = com.disney.wdpro.commons.utils.m.c(str, str);
        }
        Q0(com.disney.wdpro.reservations_linking_ui.fragment.d.k0(com.disney.wdpro.commons.utils.m.c(getString(s60.h.alert_title_suffix), getString(s60.h.alert_title_suffix)), stringArray, new c(stringArray)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V0() {
        this.friend.h(this.suggestedFriend.getPersonName().getFirstName());
        this.friend.j(this.suggestedFriend.getPersonName().getLastName());
        this.friend.k(this.suggestedFriend.getPersonName().getSuffix());
        this.friend.g(C0(this.suggestedFriend.getAge()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateUI() {
        this.firstNameEditText.setText(this.friend.b());
        this.lastNameEditText.setText(this.friend.d());
        int iA = this.friend.a();
        if (iA == -1) {
            this.ageView.setText("");
        } else if (iA == 0) {
            this.ageView.setText(com.disney.wdpro.commons.utils.m.c(getString(s60.h.add_guest_infant), getString(s60.h.add_guest_infant)));
        } else if (iA >= 18) {
            this.ageView.setText(com.disney.wdpro.commons.utils.m.c(getString(s60.h.add_guest_more_than_eighteen), getString(s60.h.add_guest_more_than_eighteen)));
        } else {
            this.ageView.setText(Integer.toString(iA));
        }
        this.suffixView.setText(this.friend.e());
        B0(y0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean y0() {
        com.disney.wdpro.reservations_linking_ui.model.rules.f fVar = new com.disney.wdpro.reservations_linking_ui.model.rules.f();
        fVar.a(this.firstNameEditText.getEditText(), com.disney.wdpro.reservations_linking_ui.model.rules.e.e(com.disney.wdpro.commons.utils.m.a(getString(s60.h.common_first_name_is_required))));
        fVar.a(this.firstNameEditText.getEditText(), com.disney.wdpro.reservations_linking_ui.model.rules.e.b(28, com.disney.wdpro.commons.utils.m.a(getString(s60.h.family_and_friends_less_than_28))));
        fVar.a(this.firstNameEditText.getEditText(), com.disney.wdpro.reservations_linking_ui.model.rules.e.c(2, com.disney.wdpro.commons.utils.m.a(getString(s60.h.family_and_friends_at_least_2))));
        fVar.a(this.firstNameEditText.getEditText(), com.disney.wdpro.reservations_linking_ui.model.rules.e.d("^[A-Za-z-' ]*$", com.disney.wdpro.commons.utils.m.a(getString(s60.h.family_and_friends_specialchar))));
        fVar.a(this.lastNameEditText.getEditText(), com.disney.wdpro.reservations_linking_ui.model.rules.e.e(com.disney.wdpro.commons.utils.m.a(getString(s60.h.common_last_name_is_required))));
        fVar.a(this.lastNameEditText.getEditText(), com.disney.wdpro.reservations_linking_ui.model.rules.e.b(28, com.disney.wdpro.commons.utils.m.a(getString(s60.h.family_and_friends_less_than_28))));
        fVar.a(this.lastNameEditText.getEditText(), com.disney.wdpro.reservations_linking_ui.model.rules.e.c(2, com.disney.wdpro.commons.utils.m.a(getString(s60.h.family_and_friends_at_least_2))));
        fVar.a(this.lastNameEditText.getEditText(), com.disney.wdpro.reservations_linking_ui.model.rules.e.d("^[A-Za-z-' ]*$", com.disney.wdpro.commons.utils.m.a(getString(s60.h.family_and_friends_specialchar))));
        fVar.a(this.ageView.getEditText(), com.disney.wdpro.reservations_linking_ui.model.rules.e.e(com.disney.wdpro.commons.utils.m.a(getString(s60.h.add_a_guest_age_required))));
        return fVar.c();
    }

    protected void B0(boolean z) {
        this.saveChangesButton.setEnabled(z);
    }

    protected abstract CharSequence D0();

    public void G0(com.disney.wdpro.reservations_linking_ui.manager.a.C0012a c0012a) {
        if (!c0012a.isSuccess()) {
            O0();
            R0();
            return;
        }
        Friend friend = (Friend) c0012a.getPayload();
        if (!this.friend.f(this.suggestedFriend)) {
            this.friend.i(friend.getGuid());
            L0();
            return;
        }
        this.friend.i(this.suggestedFriend.getGuid());
        if (!TextUtils.isEmpty(this.suggestedFriend.getSwid())) {
            friend.setSwid(this.suggestedFriend.getSwid());
            this.friendManager.inviteRegisteredGuest(friend);
        } else if (TextUtils.isEmpty(this.suggestedFriend.getGuid())) {
            O0();
            R0();
        } else {
            c0012a.getTheirFriend().setGuid(this.suggestedFriend.getGuid());
            this.friendManager.inviteManagedGuest(c0012a.getMyFriend(), c0012a.getTheirFriend());
        }
    }

    public void K0(com.disney.wdpro.reservations_linking_ui.manager.a.e eVar) {
        O0();
        if (eVar.isSuccess()) {
            this.suggestedFriendEntries = (SuggestedFriendEntries) eVar.getPayload();
            F0();
        } else {
            new Banner.b(com.disney.wdpro.commons.utils.m.a(getString(s60.h.error_banner_general_message)), ERROR_BANNER_TAG, getActivity()).y();
        }
        M0();
    }

    protected void L0() {
        this.loader.setMessage(com.disney.wdpro.commons.utils.m.a(getString(s60.h.choose_party_loading)));
    }

    protected void O0() {
        this.container.setVisibility(0);
        this.loader.setVisibility(8);
        if (this.manager.isEnabled()) {
            return;
        }
        this.firstNameEditText.h();
        T0(this.firstNameEditText.getEditText());
    }

    protected void Q0(androidx.fragment.app.l lVar) {
        this.fragDialog = this.alertHelper.a(lVar);
    }

    protected void R0() {
        Banner.b bVar = new Banner.b(com.disney.wdpro.commons.utils.m.a(getString(s60.h.transactional_error_message)), ERROR_BANNER_TAG, getActivity());
        bVar.s();
        bVar.y();
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        s.z(getActivity() instanceof n, " must implement AddAGuestActions.");
        s.z(getActivity() instanceof o, "your activity must implement AddGuestToolbarActions");
        this.addAGuestActions = getActivity();
        o activity = getActivity();
        this.addGuestToolbarActions = activity;
        activity.setTitle(com.disney.wdpro.commons.utils.m.a(getString(s60.h.add_guest)));
        this.addGuestToolbarActions.getHeader().getHeaderViewTitle().setContentDescription(D0());
        if (bundle == null) {
            this.friend = new AddedFriendModel();
            S0(s60.h.choose_party_loading);
            this.friendManager.retrieveSuggestedFriendsList(((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid());
            return;
        }
        this.friend = (AddedFriendModel) bundle.getParcelable(FRIEND_MODEL);
        this.suggestedFriend = bundle.getSerializable(SUGGESTED_FRIEND);
        SuggestedFriendEntries serializable = bundle.getSerializable(SUGGESTED_FRIEND_ENTRIES);
        this.suggestedFriendEntries = serializable;
        if (serializable == null) {
            S0(s60.h.choose_party_loading);
            this.friendManager.retrieveSuggestedFriendsList(((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid());
            updateUI();
        } else {
            O0();
            F0();
            M0();
            updateUI();
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.friendManager = ((p) getActivity().getApplication()).f().getFriendManager();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.alertHelper = new com.disney.wdpro.reservations_linking_ui.util.a(getFragmentManager());
        return layoutInflater.inflate(s60.g.add_a_guest_fragment, viewGroup, false);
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
        z0();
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
        this.container = (RelativeLayout) view.findViewById(s60.e.reservations_linking_add_a_guest_container);
        this.loader = view.findViewById(s60.e.reservations_linking_loader_friends_and_family);
        this.firstNameEditText = (AutoCompleteFloatLabelTextField) view.findViewById(s60.e.reservations_linking_first_name_input);
        this.lastNameEditText = (AutoCompleteFloatLabelTextField) view.findViewById(s60.e.reservations_linking_last_name_input);
        this.saveChangesButton = view.findViewById(s60.e.reservations_linking_button_save_guest);
        this.ageView = (FloatLabelClickableText) view.findViewById(s60.e.reservations_linking_age_input);
        this.suffixView = (FloatLabelClickableText) view.findViewById(s60.e.reservations_linking_suffix_input);
        ((TextView) view.findViewById(s60.e.reservations_linking_required_label)).setText(com.disney.wdpro.commons.utils.m.a(getString(s60.h.required_label)));
        this.firstNameEditText.setLabel(com.disney.wdpro.commons.utils.m.a(getString(s60.h.add_a_guest_first_name_label)));
        this.lastNameEditText.setLabel(com.disney.wdpro.commons.utils.m.a(getString(s60.h.add_a_guest_last_name_label)));
        this.ageView.setLabel(com.disney.wdpro.commons.utils.m.a(getString(s60.h.add_a_guest_age_label)));
        this.suffixView.setLabel(com.disney.wdpro.commons.utils.m.a(getString(s60.h.add_a_guest_suffix_label)));
        ((TextView) this.saveChangesButton).setText(com.disney.wdpro.commons.utils.m.a(getString(s60.h.add_a_guest_save_changes)));
        this.manager = (AccessibilityManager) getActivity().getSystemService("accessibility");
    }

    protected void z0() {
        getView().postDelayed(new d(), com.disney.wdpro.reservations_linking_ui.util.k.i(getContext()));
    }
}
