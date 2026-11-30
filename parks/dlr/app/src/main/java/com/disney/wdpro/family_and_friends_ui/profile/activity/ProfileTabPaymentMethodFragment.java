package com.disney.wdpro.family_and_friends_ui.profile.activity;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseSecondLevelFragment;
import com.disney.wdpro.profile_ui.wallet.ProfileWalletIdFragment;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.d;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\u0011\u001a\u00020\u0010X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/profile/activity/ProfileTabPaymentMethodFragment;", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileBaseSecondLevelFragment;", "<init>", "()V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "getAnalyticsPageName", "", "headerTitle", "getHeaderTitle", "()Ljava/lang/String;", "PaymentScreenPageAdapter", "PaymentTabConfigurationStrategy", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileTabPaymentMethodFragment extends ProfileBaseSecondLevelFragment {

    @NotNull
    private final String headerTitle = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.payments_screen_title, new String[0]);

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fR#\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/profile/activity/ProfileTabPaymentMethodFragment$PaymentScreenPageAdapter;", "Landroidx/viewpager2/adapter/a;", "Landroidx/fragment/app/r;", "activity", "<init>", "(Landroidx/fragment/app/r;)V", "", "getItemCount", "()I", "position", "Landroidx/fragment/app/Fragment;", "createFragment", "(I)Landroidx/fragment/app/Fragment;", "", "Lkotlin/Function0;", "fragments", "[Lkotlin/jvm/functions/Function0;", "getFragments", "()[Lkotlin/jvm/functions/Function0;", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class PaymentScreenPageAdapter extends androidx.viewpager2.adapter.a {
        private static final int TABS_COUNT = 2;

        @NotNull
        private final Function0<Fragment>[] fragments;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PaymentScreenPageAdapter(@NotNull r rVar) {
            super(rVar);
            Intrinsics.checkNotNullParameter(rVar, "activity");
            this.fragments = new Function0[]{new Function0() { // from class: com.disney.wdpro.family_and_friends_ui.profile.activity.a
                public final Object invoke() {
                    return ProfileTabPaymentMethodFragment.PaymentScreenPageAdapter.fragments$lambda$0();
                }
            }, new Function0() { // from class: com.disney.wdpro.family_and_friends_ui.profile.activity.b
                public final Object invoke() {
                    return ProfileTabPaymentMethodFragment.PaymentScreenPageAdapter.fragments$lambda$1();
                }
            }};
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Fragment fragments$lambda$0() {
            return new ProfileWalletIdFragment();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Fragment fragments$lambda$1() {
            return new ProfileTabResetPinFragment();
        }

        @NotNull
        public Fragment createFragment(int position) {
            return (Fragment) this.fragments[position].invoke();
        }

        @NotNull
        public final Function0<Fragment>[] getFragments() {
            return this.fragments;
        }

        public int getItemCount() {
            return 2;
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/profile/activity/ProfileTabPaymentMethodFragment$PaymentTabConfigurationStrategy;", "Lcom/google/android/material/tabs/d$b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "textId", "Landroid/widget/TextView;", "createCustomVew", "(I)Landroid/widget/TextView;", "Lcom/google/android/material/tabs/TabLayout$f;", "tab", "position", "", "onConfigureTab", "(Lcom/google/android/material/tabs/TabLayout$f;I)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", "tabTitles", "[Ljava/lang/Integer;", "getTabTitles", "()[Ljava/lang/Integer;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class PaymentTabConfigurationStrategy implements d.b {

        @NotNull
        private final Context context;

        @NotNull
        private final Integer[] tabTitles;

        public PaymentTabConfigurationStrategy(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
            this.tabTitles = new Integer[]{Integer.valueOf(R.string.payments_screen_title), Integer.valueOf(R.string.pin_reset_tab_title)};
        }

        private final TextView createCustomVew(int textId) {
            TextView textView = new TextView(this.context);
            textView.setText(textId);
            textView.setTextAlignment(4);
            textView.setTextAppearance(R.style.TWDCFont_Light_B2_B);
            return textView;
        }

        @NotNull
        public final Context getContext() {
            return this.context;
        }

        @NotNull
        public final Integer[] getTabTitles() {
            return this.tabTitles;
        }

        public void onConfigureTab(@NotNull TabLayout.f tab, int position) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            tab.p(createCustomVew(this.tabTitles[position].intValue()));
        }
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "tools/account/profile/paymentmethod";
    }

    @NotNull
    protected String getHeaderTitle() {
        return this.headerTitle;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super/*androidx.fragment.app.Fragment*/.onCreateView(inflater, container, savedInstanceState);
        return inflater.inflate(R.layout.fragment_payment_method_tab_view, container, false);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment*/.onViewCreated(view, savedInstanceState);
        ViewPager2 viewPager2FindViewById = view.findViewById(R.id.payment_method_pager);
        r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        viewPager2FindViewById.setAdapter(new PaymentScreenPageAdapter(rVarRequireActivity));
        TabLayout tabLayoutFindViewById = view.findViewById(R.id.payment_method_tabs);
        tabLayoutFindViewById.addOnTabSelectedListener(new TabLayout.d() { // from class: com.disney.wdpro.family_and_friends_ui.profile.activity.ProfileTabPaymentMethodFragment$onViewCreated$tabLayout$1$1
            public void onTabReselected(TabLayout.f tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
            }

            public void onTabSelected(TabLayout.f tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                View viewE = tab.e();
                Intrinsics.checkNotNull(viewE, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) viewE).setTextAppearance(R.style.TWDCFont_Heavy_B1_D_Bold);
            }

            public void onTabUnselected(TabLayout.f tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                View viewE = tab.e();
                Intrinsics.checkNotNull(viewE, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) viewE).setTextAppearance(R.style.TWDCFont_Light_B2_B);
            }
        });
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        new d(tabLayoutFindViewById, viewPager2FindViewById, new PaymentTabConfigurationStrategy(contextRequireContext)).a();
    }
}
