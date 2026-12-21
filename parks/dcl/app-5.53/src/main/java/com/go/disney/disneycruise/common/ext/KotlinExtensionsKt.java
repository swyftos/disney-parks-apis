package com.go.disney.disneycruise.common.ext;

import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.AlertMessageModel;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.model.ContentAlert;
import com.go.disney.disneycruise.common.model.ContentModel;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KotlinExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a'\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a<\u0010\u0011\u001a\u00020\u0010*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\t¢\u0006\u0004\b\u0011\u0010\u0012\u001a@\u0010\u0015\u001a\u00020\u0010*\u00020\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\t¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001d\u0010\u001a\u001a\u00020\u0018*\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"T", "Lkotlin/Function0;", "initializer", "Lkotlin/Lazy;", "lazySingleThread", "(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;", "Landroidx/fragment/app/Fragment;", "Lcom/go/disney/disneycruise/common/model/ContentAlert;", "contentAlert", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", AppMeasurementSdk.ConditionalUserProperty.NAME, "buttonId", "", "callback", "Landroidx/appcompat/app/AlertDialog;", "showAlert", "(Landroidx/fragment/app/Fragment;Lcom/go/disney/disneycruise/common/model/ContentAlert;Lkotlin/jvm/functions/Function1;)Landroidx/appcompat/app/AlertDialog;", "Lcom/go/disney/disneycruise/common/model/AlertMessageModel;", "alertMessageModel", "showAlertMessage", "(Landroidx/fragment/app/Fragment;Lcom/go/disney/disneycruise/common/model/AlertMessageModel;Lkotlin/jvm/functions/Function1;)Landroidx/appcompat/app/AlertDialog;", "", "", "default", "valueOrDefaultString", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;", "dcl-commons_release"}, k = 2, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final class KotlinExtensionsKt {
    public static final <T> Lazy<T> lazySingleThread(Function0<? extends T> function0) {
        Intrinsics.checkNotNullParameter(function0, "initializer");
        return LazyKt.lazy(LazyThreadSafetyMode.NONE, function0);
    }

    public static final AlertDialog showAlert(Fragment fragment, ContentAlert contentAlert, final Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(contentAlert, "contentAlert");
        Intrinsics.checkNotNullParameter(function1, "callback");
        AlertDialog.Builder builder = new AlertDialog.Builder(fragment.requireContext());
        String title = contentAlert.getTitle();
        if (title == null) {
            title = "";
        }
        AlertDialog.Builder title2 = builder.setTitle(title);
        String message = contentAlert.getMessage();
        AlertDialog alertDialogCreate = title2.setMessage(message != null ? message : "").setPositiveButton(R$string.yes, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.common.ext.KotlinExtensionsKt$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                KotlinExtensionsKt.showAlert$lambda$0(function1, dialogInterface, i);
            }
        }).setNegativeButton(R$string.no, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.common.ext.KotlinExtensionsKt$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                KotlinExtensionsKt.showAlert$lambda$1(function1, dialogInterface, i);
            }
        }).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        alertDialogCreate.show();
        return alertDialogCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAlert$lambda$0(Function1 function1, DialogInterface dialogInterface, int i) {
        function1.invoke(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAlert$lambda$1(Function1 function1, DialogInterface dialogInterface, int i) {
        function1.invoke(-2);
    }

    public static final AlertDialog showAlertMessage(Fragment fragment, AlertMessageModel alertMessageModel, final Function1<? super Integer, Unit> function1) {
        ContentModel content;
        String string;
        String string2;
        Map<String, AssemblyButtonModel> buttons;
        AssemblyButtonModel assemblyButtonModel;
        Map<String, AssemblyButtonModel> buttons2;
        AssemblyButtonModel assemblyButtonModel2;
        ContentModel content2;
        ContentModel content3;
        ContentModel content4;
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(function1, "callback");
        AlertDialog.Builder builder = new AlertDialog.Builder(fragment.requireContext());
        String title = null;
        String subtitle = (alertMessageModel == null || (content4 = alertMessageModel.getContent()) == null) ? null : content4.getSubtitle();
        String str = "";
        if (subtitle == null || subtitle.length() == 0) {
            if (alertMessageModel != null && (content = alertMessageModel.getContent()) != null) {
                title = content.getTitle();
            }
            if (title == null) {
                title = "";
            }
        } else {
            String title2 = (alertMessageModel == null || (content3 = alertMessageModel.getContent()) == null) ? null : content3.getTitle();
            if (title2 == null) {
                title2 = "";
            }
            if (alertMessageModel != null && (content2 = alertMessageModel.getContent()) != null) {
                title = content2.getSubtitle();
            }
            title = title != null ? title : "";
            str = title2;
        }
        builder.setTitle(str);
        builder.setMessage(title);
        if (alertMessageModel == null || (buttons2 = alertMessageModel.getButtons()) == null || (assemblyButtonModel2 = buttons2.get("ctaConfirmButton")) == null || (string = assemblyButtonModel2.getLabel()) == null) {
            string = fragment.requireContext().getString(R$string.yes);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        builder.setPositiveButton(string, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.common.ext.KotlinExtensionsKt$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                KotlinExtensionsKt.showAlertMessage$lambda$2(function1, dialogInterface, i);
            }
        });
        if (alertMessageModel == null || (buttons = alertMessageModel.getButtons()) == null || (assemblyButtonModel = buttons.get("ctaCancelButton")) == null || (string2 = assemblyButtonModel.getLabel()) == null) {
            string2 = fragment.requireContext().getString(R$string.no);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        }
        builder.setNegativeButton(string2, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.common.ext.KotlinExtensionsKt$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                KotlinExtensionsKt.showAlertMessage$lambda$3(function1, dialogInterface, i);
            }
        });
        builder.create();
        AlertDialog alertDialogShow = builder.show();
        Intrinsics.checkNotNullExpressionValue(alertDialogShow, "show(...)");
        return alertDialogShow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAlertMessage$lambda$2(Function1 function1, DialogInterface dialogInterface, int i) {
        function1.invoke(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAlertMessage$lambda$3(Function1 function1, DialogInterface dialogInterface, int i) {
        function1.invoke(-2);
    }

    public static /* synthetic */ String valueOrDefaultString$default(Object obj, String str, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = "";
        }
        return valueOrDefaultString(obj, str);
    }

    public static final String valueOrDefaultString(Object obj, String str) {
        Intrinsics.checkNotNullParameter(str, "default");
        return obj instanceof String ? (String) obj : str;
    }
}
