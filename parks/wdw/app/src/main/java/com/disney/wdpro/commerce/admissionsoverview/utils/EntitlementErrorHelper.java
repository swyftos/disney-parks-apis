package com.disney.wdpro.commerce.admissionsoverview.utils;

import androidx.fragment.app.r;
import com.disney.wdpro.commerce.admissionsoverview.R;
import com.disney.wdpro.commerce.admissionsoverview.constants.AdmissionOverviewConstants;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.support.dialog.Banner;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\n\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\f\u0010\u000fJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\f\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\f\u0010\u0019R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001aR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001d¨\u0006!"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/utils/EntitlementErrorHelper;", "", "", "assistancePhoneNumber", "tag", "Landroidx/fragment/app/r;", "fragmentActivity", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroidx/fragment/app/r;)V", "Lcom/disney/wdpro/httpclient/i0;", "exception", "Lcom/disney/wdpro/support/dialog/Banner$b;", "getBuilderFromException", "(Lcom/disney/wdpro/httpclient/i0;)Lcom/disney/wdpro/support/dialog/Banner$b;", "Ljava/net/SocketTimeoutException;", "(Ljava/net/SocketTimeoutException;)Lcom/disney/wdpro/support/dialog/Banner$b;", "Ljava/net/ConnectException;", "(Ljava/net/ConnectException;)Lcom/disney/wdpro/support/dialog/Banner$b;", "", "copyResource", "getCopyWithAssistanceNumber", "(I)Ljava/lang/String;", "getCopy", "", "throwable", "(Ljava/lang/Throwable;)Lcom/disney/wdpro/support/dialog/Banner$b;", "Ljava/lang/String;", "Landroidx/fragment/app/r;", "getGenericErrorWithRetryFromThrowable", "()Lcom/disney/wdpro/support/dialog/Banner$b;", "genericErrorWithRetryFromThrowable", "getGenericErrorWithoutRetryFromThrowable", "genericErrorWithoutRetryFromThrowable", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EntitlementErrorHelper {

    @Nullable
    private final String assistancePhoneNumber;

    @Nullable
    private final r fragmentActivity;

    @Nullable
    private final String tag;

    public EntitlementErrorHelper(@Nullable String str, @Nullable String str2, @Nullable r rVar) {
        this.assistancePhoneNumber = str;
        this.tag = str2;
        this.fragmentActivity = rVar;
    }

    private final String getCopy(int copyResource) {
        String string;
        r rVar = this.fragmentActivity;
        return (rVar == null || (string = rVar.getString(copyResource)) == null) ? "" : string;
    }

    private final String getCopyWithAssistanceNumber(int copyResource) {
        r rVar = this.fragmentActivity;
        if (rVar == null) {
            return "";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = rVar.getString(copyResource);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{this.assistancePhoneNumber}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final Banner.b getGenericErrorWithRetryFromThrowable() {
        Banner.b bVarG = Banner.from(getCopy(R.string.common_error_banner_retry), this.tag, this.fragmentActivity).B().g();
        Intrinsics.checkNotNullExpressionValue(bVarG, "cancelable(...)");
        return bVarG;
    }

    private final Banner.b getGenericErrorWithoutRetryFromThrowable() {
        Banner.b bVarG = Banner.from(getCopy(R.string.common_error_banner_without_retry), this.tag, this.fragmentActivity).g();
        Intrinsics.checkNotNullExpressionValue(bVarG, "cancelable(...)");
        return bVarG;
    }

    @Nullable
    public final Banner.b getBuilderFromException(@Nullable Throwable throwable) {
        if (throwable instanceof i0) {
            return getBuilderFromException((i0) throwable);
        }
        if (throwable instanceof ConnectException) {
            return getBuilderFromException((ConnectException) throwable);
        }
        if (throwable != null && !android.text.TextUtils.isEmpty(throwable.getMessage())) {
            String message = throwable.getMessage();
            Intrinsics.checkNotNull(message);
            if (StringsKt.contains$default(message, AdmissionOverviewConstants.EMPTY_LIST, false, 2, (Object) null)) {
                return getGenericErrorWithoutRetryFromThrowable();
            }
        }
        return getGenericErrorWithRetryFromThrowable();
    }

    private final Banner.b getBuilderFromException(i0 exception) {
        return getGenericErrorWithRetryFromThrowable();
    }

    private final Banner.b getBuilderFromException(SocketTimeoutException exception) {
        Banner.b bVarB = Banner.from(getCopy(R.string.common_error_banner_retry), this.tag, this.fragmentActivity).B();
        Intrinsics.checkNotNullExpressionValue(bVarB, "withRetry(...)");
        return bVarB;
    }

    private final Banner.b getBuilderFromException(ConnectException exception) {
        Banner.b bVarW = Banner.from(getCopy(R.string.common_no_internet_connection), this.tag, this.fragmentActivity).x(Banner.c.NETWORK_ERROR).w(Banner.a.ERROR);
        Intrinsics.checkNotNullExpressionValue(bVarW, "setBannerType(...)");
        return bVarW;
    }
}
