package co.ujet.android.app.call.regionCode;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.Keep;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.app.common.BaseFragment;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.extensions.FragmentExtensionsKt;
import co.ujet.android.internal.Configuration;
import co.ujet.android.libs.materialcamera.util.Degrees;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/app/call/regionCode/RegionCodeFragment;", "Lco/ujet/android/app/common/BaseFragment;", "Lco/ujet/android/app/call/regionCode/RegionCodeContract$View;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nRegionCodeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegionCodeFragment.kt\nco/ujet/android/app/call/regionCode/RegionCodeFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,261:1\n315#2:262\n329#2,4:263\n316#2:267\n1#3:268\n*S KotlinDebug\n*F\n+ 1 RegionCodeFragment.kt\nco/ujet/android/app/call/regionCode/RegionCodeFragment\n*L\n74#1:262\n74#1:263,4\n74#1:267\n*E\n"})
public final class RegionCodeFragment extends BaseFragment implements RegionCodeContract.View {
    public static final /* synthetic */ int j = 0;
    public RegionCodePresenter e;
    public ListView f;
    public EditText g;
    public String h;
    public int i = Integer.MIN_VALUE;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/app/call/regionCode/RegionCodeFragment$Companion;", "", "", "EXTRAS_REGION_CODE", "Ljava/lang/String;", "TAG", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Keep
    public RegionCodeFragment() {
    }

    public static final void a(RegionCodeFragment regionCodeFragment, ListView listView, int i, int i2, boolean z) {
        View childAt;
        regionCodeFragment.getClass();
        int i3 = z ? i + 1 : i - 1;
        if (i3 == -1) {
            EditText editText = regionCodeFragment.g;
            if (editText != null) {
                editText.requestFocus();
                return;
            }
            return;
        }
        if (i3 < 0 || i3 >= i2) {
            return;
        }
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int lastVisiblePosition = listView.getLastVisiblePosition();
        if (!z ? i3 > firstVisiblePosition + 1 : i3 < lastVisiblePosition - 1) {
            regionCodeFragment.a(listView, i3);
            return;
        }
        int firstVisiblePosition2 = listView.getFirstVisiblePosition();
        int lastVisiblePosition2 = listView.getLastVisiblePosition();
        int i4 = i3 - firstVisiblePosition2;
        if (i4 < 0 || i4 > lastVisiblePosition2 - firstVisiblePosition2 || (childAt = listView.getChildAt(i4)) == null) {
            return;
        }
        childAt.setFocusable(true);
        childAt.requestFocus();
    }

    public static final void b(RegionCodeFragment regionCodeFragment) {
        View childAt;
        Intrinsics.checkNotNullParameter(regionCodeFragment, "this$0");
        ListView listView = regionCodeFragment.f;
        View childAt2 = listView != null ? listView.getChildAt(0) : null;
        if (childAt2 != null) {
            childAt2.setFocusable(true);
        }
        ListView listView2 = regionCodeFragment.f;
        if (listView2 == null || (childAt = listView2.getChildAt(0)) == null) {
            return;
        }
        childAt.requestFocus();
    }

    @Override // co.ujet.android.app.call.regionCode.RegionCodeContract.View
    public final void A(String str) {
        if (isAdded()) {
            Bundle bundleBundleOf = BundleKt.bundleOf(new Pair[]{TuplesKt.to("region_code", str), TuplesKt.to("request_code", Integer.valueOf(this.i)), TuplesKt.to("result_code", -1)});
            String str2 = this.h;
            if (str2 != null) {
                getParentFragmentManager().setFragmentResult(str2, bundleBundleOf);
            }
        }
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.h = arguments.getString("args_request_key", null);
            this.i = arguments.getInt("args_request_code", Integer.MIN_VALUE);
        }
        Context context = getContext();
        if (context == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        LocalRepository localRepository = LocalRepository.getInstance(context, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        this.e = new RegionCodePresenter(localRepository, this);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ListView listView;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        final FragmentActivity activity = getActivity();
        EditText editText = null;
        if (activity == null) {
            return null;
        }
        View viewInflate = layoutInflater.inflate(R.layout.ujet_fragment_region_code, viewGroup, false);
        UjetStyle ujetStyleP0 = p0();
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        UjetViewStyler.styleFragmentBackground(ujetStyleP0, viewInflate);
        final ListView listView2 = (ListView) viewInflate.findViewById(R.id.country_list_view);
        if (listView2 != null) {
            listView2.setAdapter((ListAdapter) new CountryListAdapter(activity, p0(), new ArrayList(), new Function1<Integer, Unit>() { // from class: co.ujet.android.app.call.regionCode.RegionCodeFragment$onCreateView$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final Object invoke(Object obj) {
                    listView2.setDividerHeight(((Number) obj).intValue() < 2 ? 1 : 2);
                    return Unit.INSTANCE;
                }
            }));
            listView2.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: co.ujet.android.app.call.regionCode.RegionCodeFragment$$ExternalSyntheticLambda0
                @Override // android.widget.AdapterView.OnItemClickListener
                public final void onItemClick(AdapterView adapterView, View view, int i, long j2) {
                    RegionCodeFragment.a(this.f$0, adapterView, view, i, j2);
                }
            });
        } else {
            listView2 = null;
        }
        this.f = listView2;
        EditText editText2 = (EditText) viewInflate.findViewById(R.id.country_search);
        if (editText2 != null) {
            UjetViewStyler.INSTANCE.stylePrimaryEditText(p0(), editText2);
            UjetViewStyler.overrideTypeface(p0(), editText2);
            editText2.addTextChangedListener(new TextWatcher() { // from class: co.ujet.android.app.call.regionCode.RegionCodeFragment$onCreateView$2$1
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    Intrinsics.checkNotNullParameter(editable, "s");
                    RegionCodePresenter regionCodePresenter = this.a.e;
                    if (regionCodePresenter != null) {
                        regionCodePresenter.a(editable.toString());
                    }
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(charSequence, "s");
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(charSequence, "s");
                }
            });
            editText = editText2;
        }
        this.g = editText;
        if (Degrees.a(Degrees.a(getContext())) && (listView = this.f) != null) {
            ViewGroup.LayoutParams layoutParams = listView.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = getResources().getDisplayMetrics().heightPixels;
            listView.setLayoutParams(layoutParams);
        }
        FragmentExtensionsKt.a(this, R.menu.ujet_menu_exit, new Function1<MenuItem, Unit>() { // from class: co.ujet.android.app.call.regionCode.RegionCodeFragment.onCreateView.4
            public final Object invoke(Object obj) {
                MenuItem menuItem = (MenuItem) obj;
                Intrinsics.checkNotNullParameter(menuItem, "menuItem");
                RegionCodeFragment regionCodeFragment = RegionCodeFragment.this;
                String strValueOf = String.valueOf(menuItem.getTitle());
                int i = RegionCodeFragment.j;
                regionCodeFragment.K(strValueOf);
                return Unit.INSTANCE;
            }
        }, new Function1<Integer, Boolean>() { // from class: co.ujet.android.app.call.regionCode.RegionCodeFragment.onCreateView.5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                int iIntValue = ((Number) obj).intValue();
                boolean z = true;
                if (iIntValue == R.id.ujet_menu_item_exit) {
                    activity.finish();
                } else if (iIntValue == 16908332) {
                    this.getParentFragmentManager().popBackStack();
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        return viewInflate;
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f = null;
        this.g = null;
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onResume() {
        super.onResume();
        RegionCodePresenter regionCodePresenter = this.e;
        if (regionCodePresenter != null) {
            regionCodePresenter.a();
        }
        ListView listView = this.f;
        if (listView != null) {
            listView.postDelayed(new Runnable() { // from class: co.ujet.android.app.call.regionCode.RegionCodeFragment$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    RegionCodeFragment.b(this.f$0);
                }
            }, 200L);
        }
        q0();
    }

    public final void q0() {
        View view = getView();
        if (view != null) {
            view.post(new Runnable() { // from class: co.ujet.android.app.call.regionCode.RegionCodeFragment$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    RegionCodeFragment.a(this.f$0);
                }
            });
        }
    }

    @Override // co.ujet.android.app.call.regionCode.RegionCodeContract.View
    public final void a() {
        AccessibilityUtil.INSTANCE.setCountryCodeClicked(true);
        getParentFragmentManager().popBackStack();
    }

    public static final void a(final RegionCodeFragment regionCodeFragment) {
        Intrinsics.checkNotNullParameter(regionCodeFragment, "this$0");
        FragmentActivity activity = regionCodeFragment.getActivity();
        Toolbar toolbar = activity != null ? (Toolbar) activity.findViewById(R.id.toolbar) : null;
        if (toolbar == null) {
            return;
        }
        ActionMenuItemView actionMenuItemViewA = BaseFragment.a(toolbar, R.id.ujet_menu_item_exit);
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        AccessibilityUtil.setupKeyboardAccessibility$default(accessibilityUtil, actionMenuItemViewA, null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.app.call.regionCode.RegionCodeFragment$handleKeyboardAccessibility$1$1
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                EditText editText = this.a.g;
                if (editText != null) {
                    editText.requestFocus();
                }
                return Boolean.TRUE;
            }
        }, null, null, null, null, 246, null);
        AccessibilityUtil.setupKeyboardAccessibility$default(accessibilityUtil, regionCodeFragment.a, null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.app.call.regionCode.RegionCodeFragment$handleKeyboardAccessibility$1$2
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                EditText editText = this.a.g;
                if (editText != null) {
                    editText.requestFocus();
                }
                return Boolean.TRUE;
            }
        }, null, null, null, null, 246, null);
        AccessibilityUtil.setupKeyboardAccessibility$default(accessibilityUtil, regionCodeFragment.g, null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.app.call.regionCode.RegionCodeFragment$handleKeyboardAccessibility$1$3
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                View childAt;
                Intrinsics.checkNotNullParameter((View) obj, "it");
                ListView listView = this.a.f;
                if (listView != null && (childAt = listView.getChildAt(0)) != null) {
                    childAt.requestFocus();
                }
                return Boolean.TRUE;
            }
        }, null, null, null, null, 246, null);
        final ListView listView = regionCodeFragment.f;
        if (listView != null) {
            regionCodeFragment.a(listView);
            listView.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: co.ujet.android.app.call.regionCode.RegionCodeFragment$setupListViewKeyNavigation$1
                @Override // android.widget.AbsListView.OnScrollListener
                public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
                    this.a.a(listView);
                }

                @Override // android.widget.AbsListView.OnScrollListener
                public final void onScrollStateChanged(AbsListView absListView, int i) {
                }
            });
        }
    }

    public static final void a(RegionCodeFragment regionCodeFragment, AdapterView adapterView, View view, int i, long j2) {
        Intrinsics.checkNotNullParameter(regionCodeFragment, "this$0");
        Object item = adapterView.getAdapter().getItem(i);
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type co.ujet.android.app.call.regionCode.Country");
        Country country = (Country) item;
        RegionCodePresenter regionCodePresenter = regionCodeFragment.e;
        if (regionCodePresenter != null) {
            regionCodePresenter.a(country);
        }
    }

    public final void a(final ListView listView, final int i) {
        listView.smoothScrollToPosition(i);
        listView.postDelayed(new Runnable() { // from class: co.ujet.android.app.call.regionCode.RegionCodeFragment$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                RegionCodeFragment.a(this.f$0, listView, i);
            }
        }, 200L);
    }

    public static final void a(RegionCodeFragment regionCodeFragment, ListView listView, int i) {
        View childAt;
        Intrinsics.checkNotNullParameter(regionCodeFragment, "this$0");
        Intrinsics.checkNotNullParameter(listView, "$listView");
        regionCodeFragment.getClass();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int lastVisiblePosition = listView.getLastVisiblePosition();
        int i2 = i - firstVisiblePosition;
        if (i2 < 0 || i2 > lastVisiblePosition - firstVisiblePosition || (childAt = listView.getChildAt(i2)) == null) {
            return;
        }
        childAt.setFocusable(true);
        childAt.requestFocus();
    }

    public final void a(final ListView listView) {
        Intrinsics.checkNotNullParameter(listView, "countryListView");
        ListAdapter adapter = listView.getAdapter();
        final int count = adapter != null ? adapter.getCount() : 0;
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int lastVisiblePosition = listView.getLastVisiblePosition();
        if (firstVisiblePosition > lastVisiblePosition) {
            return;
        }
        final int i = firstVisiblePosition;
        while (true) {
            View childAt = listView.getChildAt(i - firstVisiblePosition);
            if (childAt != null) {
                Object item = listView.getAdapter().getItem(i);
                Intrinsics.checkNotNull(item, "null cannot be cast to non-null type co.ujet.android.app.call.regionCode.Country");
                final Country country = (Country) item;
                AccessibilityUtil.setupKeyboardAccessibility$default(AccessibilityUtil.INSTANCE, childAt, null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.app.call.regionCode.RegionCodeFragment$setKeyListenerOnVisibleItems$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final Object invoke(Object obj) {
                        Intrinsics.checkNotNullParameter((View) obj, "it");
                        RegionCodeFragment.a(this.a, listView, i, count, true);
                        return Boolean.TRUE;
                    }
                }, new Function1<View, Boolean>() { // from class: co.ujet.android.app.call.regionCode.RegionCodeFragment$setKeyListenerOnVisibleItems$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final Object invoke(Object obj) {
                        Intrinsics.checkNotNullParameter((View) obj, "it");
                        RegionCodeFragment.a(this.a, listView, i, count, false);
                        return Boolean.TRUE;
                    }
                }, new Function1<View, Boolean>() { // from class: co.ujet.android.app.call.regionCode.RegionCodeFragment$setKeyListenerOnVisibleItems$1$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final Object invoke(Object obj) {
                        Intrinsics.checkNotNullParameter((View) obj, "it");
                        RegionCodePresenter regionCodePresenter = this.a.e;
                        if (regionCodePresenter != null) {
                            regionCodePresenter.a(country);
                        }
                        return Boolean.TRUE;
                    }
                }, null, null, 198, null);
                childAt.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.call.regionCode.RegionCodeFragment$$ExternalSyntheticLambda3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RegionCodeFragment.a(this.f$0, country, view);
                    }
                });
            }
            if (i == lastVisiblePosition) {
                return;
            } else {
                i++;
            }
        }
    }

    public static final void a(RegionCodeFragment regionCodeFragment, Country country, View view) {
        Intrinsics.checkNotNullParameter(regionCodeFragment, "this$0");
        Intrinsics.checkNotNullParameter(country, "$country");
        RegionCodePresenter regionCodePresenter = regionCodeFragment.e;
        if (regionCodePresenter != null) {
            regionCodePresenter.a(country);
        }
    }

    @Override // co.ujet.android.app.call.regionCode.RegionCodeContract.View
    public final void a(List list) {
        Intrinsics.checkNotNullParameter(list, "countries");
        ListView listView = this.f;
        ListAdapter adapter = listView != null ? listView.getAdapter() : null;
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type co.ujet.android.app.call.regionCode.CountryListAdapter");
        CountryListAdapter countryListAdapter = (CountryListAdapter) adapter;
        ListView listView2 = this.f;
        if (listView2 != null) {
            listView2.setAdapter((ListAdapter) null);
        }
        countryListAdapter.clear();
        countryListAdapter.addAll(list);
        ListView listView3 = this.f;
        if (listView3 == null) {
            return;
        }
        listView3.setAdapter((ListAdapter) countryListAdapter);
    }
}
