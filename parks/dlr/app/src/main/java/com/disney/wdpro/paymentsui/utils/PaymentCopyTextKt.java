package com.disney.wdpro.paymentsui.utils;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a)\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\t\"\u00020\u0005H\u0002¢\u0006\u0002\u0010\n\u001a#\u0010\u000b\u001a\u00020\u0003*\u00020\u00032\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\t\"\u00020\u0005¢\u0006\u0002\u0010\n\u001a-\u0010\f\u001a\u00020\u0003*\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\t\"\u00020\u0005¢\u0006\u0002\u0010\u000f\u001a\u0012\u0010\f\u001a\u00020\u0003*\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0003\u001a\u000e\u0010\f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003\u001a+\u0010\f\u001a\u00020\u0003*\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00032\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\t\"\u00020\u0005¢\u0006\u0002\u0010\u0011\u001a+\u0010\u0012\u001a\u00020\u0003*\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00032\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\t\"\u00020\u0005¢\u0006\u0002\u0010\u0011\u001a\u0012\u0010\f\u001a\u00020\u0003*\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u0003\u001a+\u0010\f\u001a\u00020\u0003*\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00032\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\t\"\u00020\u0005¢\u0006\u0002\u0010\u0014\u001a+\u0010\u0012\u001a\u00020\u0003*\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00032\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\t\"\u00020\u0005¢\u0006\u0002\u0010\u0014\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"TEMPLATE_ARG", "Lkotlin/text/Regex;", "formatTemplateValue", "", "v", "", "applyPaymentCopyFormatArgsImpl", com.disney.wdpro.park.analytics.a.LOB_TEMPLATE, "formatArgs", "", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "applyContentTemplateArgs", "paymentCopy", "Lcom/disney/wdpro/payments/models/SubContent/ContentCopyData;", "resName", "(Lcom/disney/wdpro/payments/models/SubContent/ContentCopyData;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "Landroid/content/Context;", "(Landroid/content/Context;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "paymentCopyAsHtml", "Landroidx/fragment/app/Fragment;", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class PaymentCopyTextKt {

    @NotNull
    private static final Regex TEMPLATE_ARG = new Regex("\\{\\{arg\\}\\}", RegexOption.IGNORE_CASE);

    @NotNull
    public static final String applyContentTemplateArgs(@NotNull String str, @NotNull Object... objArr) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(objArr, "formatArgs");
        return applyPaymentCopyFormatArgsImpl(str, Arrays.copyOf(objArr, objArr.length));
    }

    private static final String applyPaymentCopyFormatArgsImpl(String str, Object... objArr) {
        MatchResult matchResultFind$default;
        if (objArr.length == 0) {
            return str;
        }
        for (int i = 0; i < objArr.length && (matchResultFind$default = Regex.find$default(TEMPLATE_ARG, str, 0, 2, (Object) null)) != null; i++) {
            str = StringsKt.replaceRange(str, matchResultFind$default.getRange(), formatTemplateValue(objArr[i])).toString();
        }
        return str;
    }

    private static final String formatTemplateValue(Object obj) {
        if ((obj instanceof Double) || (obj instanceof Float)) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Locale locale = Locale.US;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Number");
            String str = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(((Number) obj).doubleValue())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Short) || (obj instanceof Byte)) {
            return obj.toString();
        }
        return obj instanceof String ? (String) obj : obj.toString();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    @NotNull
    public static final String paymentCopy(@Nullable ContentCopyData contentCopyData, @NotNull String str, @NotNull Object... objArr) {
        List<String> listPathsForResName;
        String mobileContentByKey;
        Intrinsics.checkNotNullParameter(str, "resName");
        Intrinsics.checkNotNullParameter(objArr, "formatArgs");
        if (!StringsKt.startsWith$default(str, "payment_", false, 2, (Object) null) || (listPathsForResName = PaymentCopyKeys.INSTANCE.pathsForResName(str)) == null || listPathsForResName.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : listPathsForResName) {
            if (StringsKt.startsWith$default(str2, "content.copy.", false, 2, (Object) null)) {
                if (contentCopyData != null) {
                    mobileContentByKey = ContentCopyHelperKt.getStringByCopyPath(contentCopyData, str2);
                } else {
                    mobileContentByKey = null;
                }
            } else if (contentCopyData != null) {
                mobileContentByKey = ContentCopyHelperKt.getMobileContentByKey(contentCopyData, str2);
            } else {
                mobileContentByKey = null;
            }
            if (mobileContentByKey == null) {
                return "";
            }
            sb.append(mobileContentByKey);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return applyPaymentCopyFormatArgsImpl(string, Arrays.copyOf(objArr, objArr.length));
    }

    @NotNull
    public static final String paymentCopyAsHtml(@NotNull Context context, @NotNull String str, @NotNull Object... objArr) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "resName");
        Intrinsics.checkNotNullParameter(objArr, "formatArgs");
        return v4.b.a(paymentCopy(context, str, Arrays.copyOf(objArr, objArr.length)), 0).toString();
    }

    @NotNull
    public static final String paymentCopyAsHtml(@NotNull Fragment fragment, @NotNull String str, @NotNull Object... objArr) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(str, "resName");
        Intrinsics.checkNotNullParameter(objArr, "formatArgs");
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return paymentCopyAsHtml(contextRequireContext, str, Arrays.copyOf(objArr, objArr.length));
    }

    @NotNull
    public static final String paymentCopy(@NotNull Context context, @NotNull String str) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "resName");
        return paymentCopy(CardValidator.INSTANCE.getContentCopyData(), str, new Object[0]);
    }

    @NotNull
    public static final String paymentCopy(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "resName");
        return paymentCopy(CardValidator.INSTANCE.getContentCopyData(), str, new Object[0]);
    }

    @NotNull
    public static final String paymentCopy(@NotNull Context context, @NotNull String str, @NotNull Object... objArr) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "resName");
        Intrinsics.checkNotNullParameter(objArr, "formatArgs");
        return paymentCopy(CardValidator.INSTANCE.getContentCopyData(), str, Arrays.copyOf(objArr, objArr.length));
    }

    @NotNull
    public static final String paymentCopy(@NotNull Fragment fragment, @NotNull String str) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(str, "resName");
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return paymentCopy(contextRequireContext, str);
    }

    @NotNull
    public static final String paymentCopy(@NotNull Fragment fragment, @NotNull String str, @NotNull Object... objArr) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(str, "resName");
        Intrinsics.checkNotNullParameter(objArr, "formatArgs");
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return paymentCopy(contextRequireContext, str, Arrays.copyOf(objArr, objArr.length));
    }
}
