package co.ujet.android.app.call.regionCode;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.Keep;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.app.common.BaseDialogFragment;
import co.ujet.android.app.common.DialogBuilderImpl;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.internal.Configuration;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/app/call/regionCode/RegionCodeDialogFragment;", "Lco/ujet/android/app/common/BaseDialogFragment;", "Lco/ujet/android/app/call/regionCode/RegionCodeContract$View;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class RegionCodeDialogFragment extends BaseDialogFragment implements RegionCodeContract.View {
    public RegionCodePresenter o;
    public ListView p;
    public String q;
    public int r = Integer.MIN_VALUE;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/app/call/regionCode/RegionCodeDialogFragment$Companion;", "", "", "EXTRAS_REGION_CODE", "Ljava/lang/String;", "TAG", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Keep
    public RegionCodeDialogFragment() {
    }

    public static final void a(RegionCodeDialogFragment regionCodeDialogFragment, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(regionCodeDialogFragment, "this$0");
        Object item = adapterView.getAdapter().getItem(i);
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type co.ujet.android.app.call.regionCode.Country");
        Country country = (Country) item;
        RegionCodePresenter regionCodePresenter = regionCodeDialogFragment.o;
        if (regionCodePresenter != null) {
            regionCodePresenter.a(country);
        }
    }

    @Override // co.ujet.android.app.call.regionCode.RegionCodeContract.View
    public final void A(String str) {
        if (isAdded()) {
            Bundle bundleBundleOf = BundleKt.bundleOf(new Pair[]{TuplesKt.to("region_code", str), TuplesKt.to("request_code", Integer.valueOf(this.r)), TuplesKt.to("result_code", -1)});
            String str2 = this.q;
            if (str2 != null) {
                getParentFragmentManager().setFragmentResult(str2, bundleBundleOf);
            }
        }
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.q = arguments.getString("args_request_key", null);
            this.r = arguments.getInt("args_request_code", Integer.MIN_VALUE);
        }
        Context context = getContext();
        if (context == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        LocalRepository localRepository = LocalRepository.getInstance(context, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        this.o = new RegionCodePresenter(localRepository, this);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        DialogBuilderImpl dialogBuilderImpl = new DialogBuilderImpl(this, O());
        dialogBuilderImpl.g = 17;
        dialogBuilderImpl.k = R.layout.ujet_dialog_region_code;
        dialogBuilderImpl.e = dialogBuilderImpl.m.getResources().getString(R.string.ujet_country_code_selection_title);
        dialogBuilderImpl.d = -1;
        dialogBuilderImpl.c = -1;
        Dialog dialogA = dialogBuilderImpl.a();
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return dialogA;
        }
        final ListView listView = (ListView) dialogA.findViewById(R.id.country_list_view);
        if (listView != null) {
            listView.setAdapter((ListAdapter) new CountryListAdapter(activity, O(), new ArrayList(), new Function1<Integer, Unit>() { // from class: co.ujet.android.app.call.regionCode.RegionCodeDialogFragment$onCreateDialog$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final Object invoke(Object obj) {
                    listView.setDividerHeight(((Number) obj).intValue() < 2 ? 1 : 2);
                    return Unit.INSTANCE;
                }
            }));
            listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: co.ujet.android.app.call.regionCode.RegionCodeDialogFragment$$ExternalSyntheticLambda0
                @Override // android.widget.AdapterView.OnItemClickListener
                public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                    RegionCodeDialogFragment.a(this.f$0, adapterView, view, i, j);
                }
            });
        } else {
            listView = null;
        }
        this.p = listView;
        EditText editText = (EditText) dialogA.findViewById(R.id.country_search);
        UjetViewStyler ujetViewStyler = UjetViewStyler.INSTANCE;
        UjetStyle ujetStyleO = O();
        Intrinsics.checkNotNullExpressionValue(editText, "searchKeywordEditText");
        ujetViewStyler.stylePrimaryEditText(ujetStyleO, editText);
        editText.addTextChangedListener(new TextWatcher() { // from class: co.ujet.android.app.call.regionCode.RegionCodeDialogFragment.onCreateDialog.2
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                Intrinsics.checkNotNullParameter(editable, "s");
                RegionCodePresenter regionCodePresenter = RegionCodeDialogFragment.this.o;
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
        return dialogA;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.p = null;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onResume() {
        super.onResume();
        RegionCodePresenter regionCodePresenter = this.o;
        if (regionCodePresenter != null) {
            regionCodePresenter.a();
        }
    }

    @Override // co.ujet.android.app.call.regionCode.RegionCodeContract.View
    public final void a(List list) {
        Intrinsics.checkNotNullParameter(list, "countries");
        ListView listView = this.p;
        ListAdapter adapter = listView != null ? listView.getAdapter() : null;
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type co.ujet.android.app.call.regionCode.CountryListAdapter");
        CountryListAdapter countryListAdapter = (CountryListAdapter) adapter;
        ListView listView2 = this.p;
        if (listView2 != null) {
            listView2.setAdapter((ListAdapter) null);
        }
        countryListAdapter.clear();
        countryListAdapter.addAll(list);
        ListView listView3 = this.p;
        if (listView3 == null) {
            return;
        }
        listView3.setAdapter((ListAdapter) countryListAdapter);
    }
}
