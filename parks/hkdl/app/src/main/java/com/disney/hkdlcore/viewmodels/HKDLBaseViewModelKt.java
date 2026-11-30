package com.disney.hkdlcore.viewmodels;

import android.content.Context;
import androidx.fragment.app.r;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.constants.NetworkConstant;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.models.bases.UDSErrorResponse;
import com.disney.hkdlcore.networks.HKDLCoreApiErrorHelper;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a.\u0010\u0000\u001a\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001*\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¨\u0006\u0004"}, d2 = {"init", "Lcom/disney/hkdlcore/viewmodels/HKDLBaseViewModel;", "fragment", "Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "hkdl-core-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class HKDLBaseViewModelKt {
    public static final HKDLBaseViewModel<?, ?, ?> init(HKDLBaseViewModel<?, ?, ?> hKDLBaseViewModel, final HKDLBaseFragment<?> hKDLBaseFragment) {
        Intrinsics.checkNotNullParameter(hKDLBaseViewModel, "<this>");
        Intrinsics.checkNotNullParameter(hKDLBaseFragment, "fragment");
        hKDLBaseViewModel.setFragment(hKDLBaseFragment);
        hKDLBaseViewModel.getError().observe(hKDLBaseFragment, new HKDLBaseViewModelKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.hkdlcore.viewmodels.j
            public final Object invoke(Object obj) {
                return HKDLBaseViewModelKt.init$lambda$0(hKDLBaseFragment, (Throwable) obj);
            }
        }));
        return hKDLBaseViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit init$lambda$0(HKDLBaseFragment hKDLBaseFragment, Throwable th) {
        try {
            UDSErrorResponse uDSErrorResponse = (UDSErrorResponse) GsonInstrumentation.fromJson(new Gson(), th.getLocalizedMessage(), UDSErrorResponse.class);
            Integer httpCode = uDSErrorResponse.getHttpCode();
            if (httpCode == null || httpCode.intValue() != 401 || !Intrinsics.areEqual(uDSErrorResponse.getErrorCode(), NetworkConstant.ERROR_DOWNSTREAM_AUTHENTICATION_FAILED)) {
                r activity = hKDLBaseFragment.getActivity();
                if (activity != null) {
                    HKDLCoreApiErrorHelper hKDLCoreApiErrorHelper = HKDLCoreApiErrorHelper.INSTANCE;
                    Intrinsics.checkNotNull(uDSErrorResponse);
                    hKDLCoreApiErrorHelper.handleApiError(activity, uDSErrorResponse);
                }
            }
        } catch (Exception unused) {
            r activity2 = hKDLBaseFragment.getActivity();
            if (activity2 != null) {
                HKDLCoreApiErrorHelper.INSTANCE.showErrorDialog(activity2, ViewKt.localize((Context) activity2, "RUNTIME_EXCEPTION"));
            }
        }
        return Unit.INSTANCE;
    }
}
