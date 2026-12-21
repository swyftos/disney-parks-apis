package com.go.disney.disneycruise.common.utils;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.model.sdui.Template414;
import com.go.disney.disneycruise.common.model.sdui.templates.Template203;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TemplateUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0016\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"getTemplate415", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "Lcom/go/disney/disneycruise/common/model/Analytics;", "getTemplate203", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template203;", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "theme", "", "dcl-commons_release"}, k = 2, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nTemplateUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateUtils.kt\ncom/go/disney/disneycruise/common/utils/TemplateUtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,30:1\n1#2:31\n*E\n"})
public final class TemplateUtilsKt {
    public static final Template415 getTemplate415(Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "<this>");
        Template415 template415 = new Template415(analytics.getType(), analytics.getValue(), analytics.getData());
        template415.setCode(analytics.getCode());
        return template415;
    }

    public static final Template203 getTemplate203(AssemblyButtonModel assemblyButtonModel, String str) {
        Intrinsics.checkNotNullParameter(assemblyButtonModel, "<this>");
        String label = assemblyButtonModel.getLabel();
        String alt = assemblyButtonModel.getAlt();
        String type = assemblyButtonModel.getType();
        String action = assemblyButtonModel.getAction();
        Analytics mobileAnalytics = assemblyButtonModel.getMobileAnalytics();
        return new Template203(str, label, alt, new Template414("00000414", type, action, mobileAnalytics != null ? getTemplate415(mobileAnalytics) : null));
    }
}
