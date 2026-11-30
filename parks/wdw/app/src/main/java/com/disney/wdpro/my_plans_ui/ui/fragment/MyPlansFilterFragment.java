package com.disney.wdpro.my_plans_ui.ui.fragment;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.r;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.support.filter.u;
import com.disney.wdpro.support.filter.w;
import com.google.common.collect.o;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/ui/fragment/MyPlansFilterFragment;", "Lcom/disney/wdpro/support/filter/b;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "", "getLayoutResourceId", "()I", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "getMyPlansRepository", "()Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "setMyPlansRepository", "(Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)V", "Companion", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MyPlansFilterFragment extends com.disney.wdpro.support.filter.b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String KEY_FILTERED_ITEMS = "KEY_FILTERED_ITEMS";

    @Inject
    public MyPlansRepository myPlansRepository;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b2\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ;\u0010\t\u001a\u00020\b2\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\t\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/ui/fragment/MyPlansFilterFragment$Companion;", "", "<init>", "()V", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/support/filter/u;", "Lkotlin/collections/ArrayList;", "items", "Lcom/disney/wdpro/my_plans_ui/ui/fragment/MyPlansFilterFragment;", "newInstance", "(Ljava/util/ArrayList;)Lcom/disney/wdpro/my_plans_ui/ui/fragment/MyPlansFilterFragment;", "Lcom/google/common/collect/o;", "Lcom/disney/wdpro/support/filter/w;", "selectedFilterItems", "(Ljava/util/ArrayList;Lcom/google/common/collect/o;)Lcom/disney/wdpro/my_plans_ui/ui/fragment/MyPlansFilterFragment;", "", MyPlansFilterFragment.KEY_FILTERED_ITEMS, "Ljava/lang/String;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final MyPlansFilterFragment newInstance(@NotNull ArrayList<u> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            MyPlansFilterFragment myPlansFilterFragment = new MyPlansFilterFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("FILTER_ITEMS", items);
            myPlansFilterFragment.setArguments(bundle);
            return myPlansFilterFragment;
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final MyPlansFilterFragment newInstance(@NotNull ArrayList<u> items, @NotNull o<u, w> selectedFilterItems) {
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(selectedFilterItems, "selectedFilterItems");
            MyPlansFilterFragment myPlansFilterFragment = new MyPlansFilterFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("FILTER_ITEMS", items);
            bundle.putSerializable("SELECTED_FILTER_ITEMS", selectedFilterItems);
            myPlansFilterFragment.setArguments(bundle);
            return myPlansFilterFragment;
        }
    }

    @JvmStatic
    @NotNull
    public static final MyPlansFilterFragment newInstance(@NotNull ArrayList<u> arrayList) {
        return INSTANCE.newInstance(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1$0(MyPlansFilterFragment myPlansFilterFragment, View view) {
        r activity = myPlansFilterFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    protected int getLayoutResourceId() {
        return R.layout.my_plans_filter_fragment;
    }

    @NotNull
    public final MyPlansRepository getMyPlansRepository() {
        MyPlansRepository myPlansRepository = this.myPlansRepository;
        if (myPlansRepository != null) {
            return myPlansRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlansRepository");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        try {
            com.disney.wdpro.support.accessibility.a activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.support.accessibility.AccessibilityListener");
            activity.announceScreenName(getMyPlansRepository().getString(getString(R.string.accessibility_my_plans_filter_screen)));
        } catch (ClassCastException unused) {
            throw new ClassCastException("MyPlansFilterActivity must implement AccessibilityListener interface");
        }
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*com.disney.wdpro.support.filter.t*/.onViewCreated(view, savedInstanceState);
        TextView textView = (TextView) view.findViewById(R.id.filter_clear);
        if (textView != null) {
            com.disney.wdpro.support.util.b.h(textView, new com.disney.wdpro.support.accessibility.d(getContext()).m(m.a(getString(R.string.reset))).toString());
        }
        TextView textView2 = (TextView) view.findViewById(R.id.filter_close);
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.my_plans_ui.ui.fragment.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MyPlansFilterFragment.onViewCreated$lambda$1$0(this.a, view2);
                }
            });
        }
    }

    public final void setMyPlansRepository(@NotNull MyPlansRepository myPlansRepository) {
        Intrinsics.checkNotNullParameter(myPlansRepository, "<set-?>");
        this.myPlansRepository = myPlansRepository;
    }

    @JvmStatic
    @NotNull
    public static final MyPlansFilterFragment newInstance(@NotNull ArrayList<u> arrayList, @NotNull o<u, w> oVar) {
        return INSTANCE.newInstance(arrayList, oVar);
    }
}
