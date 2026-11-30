package com.disney.wdpro.eservices_ui.olci.utils;

import android.content.Context;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.support.input.validation.d;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/utils/ValidationUtils;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", ResortConfigurationModel.ERROR_KEY, "Lcom/disney/wdpro/support/input/validation/d;", "getEmailValidator", "(Landroid/content/Context;Ljava/lang/String;)Lcom/disney/wdpro/support/input/validation/d;", "getMobileValidator", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ValidationUtils {
    public static final int $stable = 0;

    @Inject
    public ValidationUtils() {
    }

    @NotNull
    public d getEmailValidator(@NotNull Context context, @NotNull String error) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(error, ResortConfigurationModel.ERROR_KEY);
        d dVar = new d(context.getString(R.string.regex_email));
        dVar.setErrorMessage(error);
        dVar.setAccessibilityErrorMessage(error);
        return dVar;
    }

    @NotNull
    public d getMobileValidator(@NotNull Context context, @NotNull String error) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(error, ResortConfigurationModel.ERROR_KEY);
        d dVar = new d(context.getString(R.string.regex_us_phone));
        dVar.setErrorMessage(error);
        dVar.setAccessibilityErrorMessage(error);
        return dVar;
    }
}
