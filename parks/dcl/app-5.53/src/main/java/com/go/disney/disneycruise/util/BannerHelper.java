package com.go.disney.disneycruise.util;

import android.R;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.analytics.AppMetricsUtils;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.data.model.ReportPrefs;
import com.go.disney.disneycruise.data.model.ResponseData;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.widget.ErrorBanner;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BannerHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \\2\u00020\u0001:\u0001\\B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014Jw\u0010\"\u001a\u00020\u00122\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u00152\u0010\b\u0002\u0010\u0019\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u000f2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#Jm\u0010%\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010$\u001a\u0004\u0018\u00010\u00012\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0019\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\u0004\b%\u0010&J\u0081\u0001\u0010%\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0001\u0010(\u001a\u00020'2\b\b\u0001\u0010)\u001a\u00020'2\b\u0010$\u001a\u0004\u0018\u00010\u00012\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0019\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\u0004\b%\u0010*J}\u0010%\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010\u00012\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0019\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\u0004\b%\u0010+J\r\u0010,\u001a\u00020\u0012¢\u0006\u0004\b,\u0010-JU\u0010.\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010$\u001a\u0004\u0018\u00010\u00012\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0019\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b.\u0010/JU\u00100\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010$\u001a\u0004\u0018\u00010\u00012\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0019\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b0\u0010/J\u001f\u00100\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010$\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b0\u00101Jk\u0010.\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u00102\u001a\u0004\u0018\u00010 2\b\u0010$\u001a\u0004\u0018\u00010\u00012\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0019\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010!\u001a\u00020 ¢\u0006\u0004\b.\u00103J\u009b\u0001\u00105\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0003\u0010(\u001a\u0004\u0018\u00010'2\n\b\u0003\u0010)\u001a\u0004\u0018\u00010'2\n\b\u0002\u00102\u001a\u0004\u0018\u00010 2\n\b\u0002\u00104\u001a\u0004\u0018\u00010 2\b\u0010$\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010 2\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0019\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010!\u001a\u00020 ¢\u0006\u0004\b5\u00106J\u008d\u0001\u00105\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u00102\u001a\u0004\u0018\u00010 2\n\b\u0002\u00104\u001a\u0004\u0018\u00010 2\b\u0010$\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010 2\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0019\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b5\u00107J\u0099\u0001\u00105\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u00102\u001a\u0004\u0018\u00010 2\n\b\u0002\u00104\u001a\u0004\u0018\u00010 2\b\u0010$\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010 2\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0019\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b5\u00108J\u00ad\u0001\u00105\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u00102\u001a\u0004\u0018\u00010 2\n\b\u0002\u00104\u001a\u0004\u0018\u00010 2\b\u0010$\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010 2\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0019\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010!\u001a\u00020 2\n\b\u0002\u00109\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b5\u0010:J\u0083\u0001\u0010;\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010 2\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0019\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b;\u0010<J\u008f\u0001\u0010;\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010 2\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0019\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b;\u0010>J\r\u0010?\u001a\u00020\u0012¢\u0006\u0004\b?\u0010-J\r\u0010@\u001a\u00020\u0012¢\u0006\u0004\b@\u0010-J\u000f\u0010B\u001a\u0004\u0018\u00010A¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\u0012¢\u0006\u0004\bD\u0010-J\u000f\u0010E\u001a\u00020\u0012H\u0016¢\u0006\u0004\bE\u0010-J\u000f\u0010F\u001a\u00020\u0012H\u0016¢\u0006\u0004\bF\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010GR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010HR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010IR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010JR$\u0010L\u001a\u00020 2\u0006\u0010K\u001a\u00020 8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bL\u0010NR$\u0010O\u001a\u00020 2\u0006\u0010K\u001a\u00020 8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bO\u0010M\u001a\u0004\bO\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010R\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR$\u0010U\u001a\u0004\u0018\u00010T8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u0011\u0010[\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b[\u0010N¨\u0006]"}, d2 = {"Lcom/go/disney/disneycruise/util/BannerHelper;", "Lcom/go/disney/disneycruise/widget/ErrorBanner$OnInteractionListener;", "Lcom/go/disney/disneycruise/analytics/AdobeAnalyticsHelper;", "adobeAnalyticsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "appMetricsHelper", "Lcom/go/disney/disneycruise/util/ApiHeaderProvider;", "apiHeaderProvider", "Lcom/go/disney/disneycruise/util/ResponseErrorHelper;", "responseErrorHelper", "<init>", "(Lcom/go/disney/disneycruise/analytics/AdobeAnalyticsHelper;Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;Lcom/go/disney/disneycruise/util/ApiHeaderProvider;Lcom/go/disney/disneycruise/util/ResponseErrorHelper;)V", "", "message", "title", "", "", "analyticsData", "", "trackError", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/util/Map;)V", "Landroid/app/Activity;", "activity", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "Landroidx/fragment/app/Fragment;", "fragment", "", "metricsData", "Lcom/go/disney/disneycruise/data/model/ReportPrefs;", "reportPrefs", "", "isServiceError", "trackAppMetrics", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Landroid/app/Activity;Ljava/lang/Exception;Landroidx/fragment/app/Fragment;Ljava/util/Map;Lcom/go/disney/disneycruise/data/model/ReportPrefs;Z)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "showNetworkErrorBanner", "(Landroid/app/Activity;Lcom/go/disney/disneycruise/widget/ErrorBanner$OnInteractionListener;Ljava/util/Map;Ljava/lang/Exception;Landroidx/fragment/app/Fragment;Ljava/util/Map;)V", "", "messageResId", "titleResId", "(Landroid/app/Activity;IILcom/go/disney/disneycruise/widget/ErrorBanner$OnInteractionListener;Ljava/util/Map;Ljava/lang/Exception;Landroidx/fragment/app/Fragment;Ljava/util/Map;)V", "(Landroid/app/Activity;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lcom/go/disney/disneycruise/widget/ErrorBanner$OnInteractionListener;Ljava/util/Map;Ljava/lang/Exception;Landroidx/fragment/app/Fragment;Ljava/util/Map;)V", "hideNetworkErrorBanner", "()V", "showGeneralServiceErrorBanner", "(Landroid/app/Activity;Lcom/go/disney/disneycruise/widget/ErrorBanner$OnInteractionListener;Ljava/util/Map;Ljava/lang/Exception;Landroidx/fragment/app/Fragment;)V", "showGeneralServiceErrorBannerModal", "(Landroid/app/Activity;Lcom/go/disney/disneycruise/widget/ErrorBanner$OnInteractionListener;)V", "withRetry", "(Landroid/app/Activity;Ljava/lang/Boolean;Lcom/go/disney/disneycruise/widget/ErrorBanner$OnInteractionListener;Ljava/util/Map;Ljava/lang/Exception;Landroidx/fragment/app/Fragment;Z)V", "withoutDismiss", "showServiceErrorBanner", "(Landroid/app/Activity;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/go/disney/disneycruise/widget/ErrorBanner$OnInteractionListener;Ljava/lang/Boolean;Ljava/util/Map;Ljava/lang/Exception;Landroidx/fragment/app/Fragment;Z)V", "(Landroid/app/Activity;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/go/disney/disneycruise/widget/ErrorBanner$OnInteractionListener;Ljava/lang/Boolean;Ljava/util/Map;Ljava/lang/Exception;Landroidx/fragment/app/Fragment;)V", "(Landroid/app/Activity;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/go/disney/disneycruise/widget/ErrorBanner$OnInteractionListener;Ljava/lang/Boolean;Ljava/util/Map;Ljava/lang/Exception;Landroidx/fragment/app/Fragment;Lcom/go/disney/disneycruise/data/model/ReportPrefs;)V", "isGJEEnabled", "(Landroid/app/Activity;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/go/disney/disneycruise/widget/ErrorBanner$OnInteractionListener;Ljava/lang/Boolean;Ljava/util/Map;Ljava/lang/Exception;Landroidx/fragment/app/Fragment;Lcom/go/disney/disneycruise/data/model/ReportPrefs;ZLjava/lang/Boolean;)V", "showServiceErrorBannerModal", "(Landroid/app/Activity;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lcom/go/disney/disneycruise/widget/ErrorBanner$OnInteractionListener;Ljava/lang/Boolean;Ljava/util/Map;Ljava/lang/Exception;Landroidx/fragment/app/Fragment;Lcom/go/disney/disneycruise/data/model/ReportPrefs;)V", "messageContentDescription", "(Landroid/app/Activity;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;Lcom/go/disney/disneycruise/widget/ErrorBanner$OnInteractionListener;Ljava/lang/Boolean;Ljava/util/Map;Ljava/lang/Exception;Landroidx/fragment/app/Fragment;Lcom/go/disney/disneycruise/data/model/ReportPrefs;)V", "hideServiceErrorBanner", "hideCurrentErrorBanner", "Lcom/go/disney/disneycruise/widget/ErrorBanner;", "getCurrentErrorBanner", "()Lcom/go/disney/disneycruise/widget/ErrorBanner;", "resetFlags", "onErrorBannerRetry", "onErrorBannerDismiss", "Lcom/go/disney/disneycruise/analytics/AdobeAnalyticsHelper;", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "Lcom/go/disney/disneycruise/util/ApiHeaderProvider;", "Lcom/go/disney/disneycruise/util/ResponseErrorHelper;", "value", "isServiceErrorBannerShowing", "Z", "()Z", "isNetworkErrorBannerShowing", "errorBanner", "Lcom/go/disney/disneycruise/widget/ErrorBanner;", "onInteractionListener", "Lcom/go/disney/disneycruise/widget/ErrorBanner$OnInteractionListener;", "Landroid/view/View;", "mView", "Landroid/view/View;", "getMView", "()Landroid/view/View;", "setMView", "(Landroid/view/View;)V", "isAnyErrorBannerShowing", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nBannerHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BannerHelper.kt\ncom/go/disney/disneycruise/util/BannerHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,506:1\n1#2:507\n216#3,2:508\n*S KotlinDebug\n*F\n+ 1 BannerHelper.kt\ncom/go/disney/disneycruise/util/BannerHelper\n*L\n439#1:508,2\n*E\n"})
public final class BannerHelper implements ErrorBanner.OnInteractionListener {
    private final AdobeAnalyticsHelper adobeAnalyticsHelper;
    private final ApiHeaderProvider apiHeaderProvider;
    private final AppMetricsHelper appMetricsHelper;
    private ErrorBanner errorBanner;
    private boolean isNetworkErrorBannerShowing;
    private boolean isServiceErrorBannerShowing;
    private View mView;
    private ErrorBanner.OnInteractionListener onInteractionListener;
    private final ResponseErrorHelper responseErrorHelper;
    public static final int $stable = 8;

    @Inject
    public BannerHelper(AdobeAnalyticsHelper adobeAnalyticsHelper, AppMetricsHelper appMetricsHelper, ApiHeaderProvider apiHeaderProvider, ResponseErrorHelper responseErrorHelper) {
        Intrinsics.checkNotNullParameter(adobeAnalyticsHelper, "adobeAnalyticsHelper");
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        Intrinsics.checkNotNullParameter(apiHeaderProvider, "apiHeaderProvider");
        Intrinsics.checkNotNullParameter(responseErrorHelper, "responseErrorHelper");
        this.adobeAnalyticsHelper = adobeAnalyticsHelper;
        this.appMetricsHelper = appMetricsHelper;
        this.apiHeaderProvider = apiHeaderProvider;
        this.responseErrorHelper = responseErrorHelper;
    }

    /* JADX INFO: renamed from: isNetworkErrorBannerShowing, reason: from getter */
    public final boolean getIsNetworkErrorBannerShowing() {
        return this.isNetworkErrorBannerShowing;
    }

    public final void setMView(View view) {
        this.mView = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showNetworkErrorBanner$default(BannerHelper bannerHelper, Activity activity, ErrorBanner.OnInteractionListener onInteractionListener, Map map, Exception exc, Fragment fragment, Map map2, int i, Object obj) {
        if ((i & 4) != 0) {
            map = null;
        }
        if ((i & 8) != 0) {
            exc = null;
        }
        if ((i & 16) != 0) {
            fragment = null;
        }
        if ((i & 32) != 0) {
            map2 = null;
        }
        bannerHelper.showNetworkErrorBanner(activity, onInteractionListener, map, exc, fragment, map2);
    }

    public final void showNetworkErrorBanner(Activity activity, ErrorBanner.OnInteractionListener listener, Map<String, ? extends Object> metricsData, Exception exception, Fragment fragment, Map<String, String> analyticsData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        showNetworkErrorBanner(activity, R$string.banner_ship_network_error_message, R$string.banner_ship_network_error_title, listener, metricsData, exception, fragment, analyticsData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showNetworkErrorBanner$default(BannerHelper bannerHelper, Activity activity, int i, int i2, ErrorBanner.OnInteractionListener onInteractionListener, Map map, Exception exc, Fragment fragment, Map map2, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            map = null;
        }
        if ((i3 & 32) != 0) {
            exc = null;
        }
        if ((i3 & 64) != 0) {
            fragment = null;
        }
        if ((i3 & 128) != 0) {
            map2 = null;
        }
        bannerHelper.showNetworkErrorBanner(activity, i, i2, onInteractionListener, (Map<String, ? extends Object>) map, exc, fragment, (Map<String, String>) map2);
    }

    public final void showNetworkErrorBanner(Activity activity, int messageResId, int titleResId, ErrorBanner.OnInteractionListener listener, Map<String, ? extends Object> metricsData, Exception exception, Fragment fragment, Map<String, String> analyticsData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        CharSequence text = "";
        CharSequence text2 = messageResId != -1 ? activity.getText(messageResId) : "";
        Intrinsics.checkNotNull(text2);
        if (titleResId != -1) {
            text = activity.getText(titleResId);
        }
        CharSequence charSequence = text;
        Intrinsics.checkNotNull(charSequence);
        showNetworkErrorBanner(activity, text2, charSequence, listener, metricsData, exception, fragment, analyticsData);
    }

    public final void showNetworkErrorBanner(Activity activity, CharSequence message, CharSequence title, ErrorBanner.OnInteractionListener listener, Map<String, ? extends Object> metricsData, Exception exception, Fragment fragment, Map<String, String> analyticsData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(title, "title");
        if (this.isNetworkErrorBannerShowing) {
            return;
        }
        resetFlags();
        this.isNetworkErrorBannerShowing = true;
        this.onInteractionListener = listener;
        View viewFindViewById = this.mView;
        if (viewFindViewById == null) {
            viewFindViewById = activity.findViewById(R.id.content);
        }
        ErrorBanner onInteractionListener = ErrorBanner.make(viewFindViewById, message, title).setOnInteractionListener(this);
        this.errorBanner = onInteractionListener;
        if (onInteractionListener != null) {
            onInteractionListener.show();
        }
        trackError(message, title, analyticsData);
        trackAppMetrics(message, title, activity, exception, fragment, metricsData, null, false);
    }

    public final void hideNetworkErrorBanner() {
        if (this.isNetworkErrorBannerShowing) {
            hideCurrentErrorBanner();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showGeneralServiceErrorBanner$default(BannerHelper bannerHelper, Activity activity, ErrorBanner.OnInteractionListener onInteractionListener, Map map, Exception exc, Fragment fragment, int i, Object obj) {
        if ((i & 4) != 0) {
            map = null;
        }
        if ((i & 8) != 0) {
            exc = null;
        }
        if ((i & 16) != 0) {
            fragment = null;
        }
        bannerHelper.showGeneralServiceErrorBanner(activity, onInteractionListener, map, exc, fragment);
    }

    public final void showGeneralServiceErrorBanner(Activity activity, ErrorBanner.OnInteractionListener listener, Map<String, ? extends Object> metricsData, Exception exception, Fragment fragment) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        showGeneralServiceErrorBanner$default(this, activity, Boolean.FALSE, listener, metricsData, exception, fragment, false, 64, null);
    }

    public final void showGeneralServiceErrorBannerModal(Activity activity, ErrorBanner.OnInteractionListener listener, Map<String, ? extends Object> metricsData, Exception exception, Fragment fragment) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        CharSequence text = activity.getText(R$string.banner_general_service_error_message);
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        CharSequence text2 = activity.getText(R$string.banner_general_service_error_title);
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        showServiceErrorBannerModal$default(this, activity, text, text2, listener, Boolean.TRUE, metricsData, exception, fragment, null, 256, null);
    }

    public final void showGeneralServiceErrorBannerModal(Activity activity, ErrorBanner.OnInteractionListener listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        CharSequence text = activity.getText(R$string.banner_general_service_error_message);
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        CharSequence text2 = activity.getText(R$string.banner_general_service_error_title);
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        showServiceErrorBannerModal$default(this, activity, text, text2, listener, Boolean.TRUE, null, null, null, null, 480, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showGeneralServiceErrorBanner$default(BannerHelper bannerHelper, Activity activity, Boolean bool, ErrorBanner.OnInteractionListener onInteractionListener, Map map, Exception exc, Fragment fragment, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            bool = Boolean.FALSE;
        }
        bannerHelper.showGeneralServiceErrorBanner(activity, bool, onInteractionListener, (i & 8) != 0 ? null : map, (i & 16) != 0 ? null : exc, (i & 32) != 0 ? null : fragment, (i & 64) != 0 ? true : z);
    }

    public final void showGeneralServiceErrorBanner(Activity activity, Boolean withRetry, ErrorBanner.OnInteractionListener listener, Map<String, ? extends Object> metricsData, Exception exception, Fragment fragment, boolean isServiceError) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        showServiceErrorBanner(activity, Integer.valueOf(R$string.banner_general_service_error_message), Integer.valueOf(R$string.banner_general_service_error_title), withRetry, Boolean.FALSE, listener, Boolean.TRUE, metricsData, exception, fragment, isServiceError);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showServiceErrorBanner$default(BannerHelper bannerHelper, Activity activity, Integer num, Integer num2, Boolean bool, Boolean bool2, ErrorBanner.OnInteractionListener onInteractionListener, Boolean bool3, Map map, Exception exc, Fragment fragment, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            num = -1;
        }
        if ((i & 4) != 0) {
            num2 = -1;
        }
        if ((i & 8) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i & 16) != 0) {
            bool2 = Boolean.FALSE;
        }
        if ((i & 64) != 0) {
            bool3 = Boolean.FALSE;
        }
        if ((i & 128) != 0) {
            map = null;
        }
        if ((i & 256) != 0) {
            exc = null;
        }
        if ((i & 512) != 0) {
            fragment = null;
        }
        if ((i & 1024) != 0) {
            z = true;
        }
        bannerHelper.showServiceErrorBanner(activity, num, num2, bool, bool2, onInteractionListener, bool3, (Map<String, ? extends Object>) map, exc, fragment, z);
    }

    public final void showServiceErrorBanner(Activity activity, Integer messageResId, Integer titleResId, Boolean withRetry, Boolean withoutDismiss, ErrorBanner.OnInteractionListener listener, Boolean trackError, Map<String, ? extends Object> metricsData, Exception exception, Fragment fragment, boolean isServiceError) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        CharSequence text = null;
        CharSequence text2 = ((messageResId != null && messageResId.intValue() == -1) || messageResId == null) ? null : activity.getText(messageResId.intValue());
        if ((titleResId == null || titleResId.intValue() != -1) && titleResId != null) {
            text = activity.getText(titleResId.intValue());
        }
        showServiceErrorBanner$default(this, activity, text2, text, withRetry, withoutDismiss, listener, trackError, metricsData, exception, fragment, null, isServiceError, null, 4096, null);
    }

    public final void showServiceErrorBanner(Activity activity, CharSequence message, CharSequence title, Boolean withRetry, Boolean withoutDismiss, ErrorBanner.OnInteractionListener listener, Boolean trackError, Map<String, ? extends Object> metricsData, Exception exception, Fragment fragment) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        showServiceErrorBanner$default(this, activity, message, title, withRetry, withoutDismiss, listener, trackError, metricsData, exception, fragment, null, true, null, 4096, null);
    }

    public final void showServiceErrorBanner(Activity activity, CharSequence message, CharSequence title, Boolean withRetry, Boolean withoutDismiss, ErrorBanner.OnInteractionListener listener, Boolean trackError, Map<String, ? extends Object> metricsData, Exception exception, Fragment fragment, ReportPrefs reportPrefs) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        showServiceErrorBanner$default(this, activity, message, title, withRetry, withoutDismiss, listener, trackError, metricsData, exception, fragment, reportPrefs, true, null, 4096, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showServiceErrorBanner$default(BannerHelper bannerHelper, Activity activity, CharSequence charSequence, CharSequence charSequence2, Boolean bool, Boolean bool2, ErrorBanner.OnInteractionListener onInteractionListener, Boolean bool3, Map map, Exception exc, Fragment fragment, ReportPrefs reportPrefs, boolean z, Boolean bool4, int i, Object obj) {
        bannerHelper.showServiceErrorBanner(activity, charSequence, charSequence2, (i & 8) != 0 ? Boolean.FALSE : bool, (i & 16) != 0 ? Boolean.FALSE : bool2, onInteractionListener, (i & 64) != 0 ? Boolean.FALSE : bool3, (i & 128) != 0 ? null : map, (i & 256) != 0 ? null : exc, (i & 512) != 0 ? null : fragment, reportPrefs, (i & 2048) != 0 ? true : z, (i & 4096) != 0 ? null : bool4);
    }

    public final void showServiceErrorBanner(Activity activity, CharSequence message, CharSequence title, Boolean withRetry, Boolean withoutDismiss, ErrorBanner.OnInteractionListener listener, Boolean trackError, Map<String, ? extends Object> metricsData, Exception exception, Fragment fragment, ReportPrefs reportPrefs, boolean isServiceError, Boolean isGJEEnabled) {
        BannerHelper bannerHelper;
        ErrorBanner errorBanner;
        ErrorBanner errorBanner2;
        ErrorBanner errorBanner3;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.isNetworkErrorBannerShowing) {
            return;
        }
        resetFlags();
        this.isServiceErrorBannerShowing = true;
        this.onInteractionListener = listener;
        View viewFindViewById = this.mView;
        if (viewFindViewById == null) {
            viewFindViewById = activity.findViewById(R.id.content);
        }
        this.errorBanner = ErrorBanner.make(viewFindViewById, message, title).setOnInteractionListener(this);
        if (withRetry != null && withRetry.booleanValue() && (errorBanner3 = this.errorBanner) != null) {
            errorBanner3.withRetry();
        }
        if (withoutDismiss != null && withoutDismiss.booleanValue() && (errorBanner2 = this.errorBanner) != null) {
            errorBanner2.withoutDismiss();
        }
        if (isGJEEnabled != null && isGJEEnabled.booleanValue() && (errorBanner = this.errorBanner) != null) {
            errorBanner.setGJEStyle();
        }
        ErrorBanner errorBanner4 = this.errorBanner;
        if (errorBanner4 != null) {
            errorBanner4.show();
        }
        if (trackError == null || !trackError.booleanValue()) {
            bannerHelper = this;
        } else {
            bannerHelper = this;
            trackError$default(bannerHelper, message != null ? message : "", title != null ? title : "", null, 4, null);
        }
        bannerHelper.trackAppMetrics(message, title, activity, exception, fragment, metricsData, reportPrefs, isServiceError);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showServiceErrorBannerModal$default(BannerHelper bannerHelper, Activity activity, CharSequence charSequence, CharSequence charSequence2, ErrorBanner.OnInteractionListener onInteractionListener, Boolean bool, Map map, Exception exc, Fragment fragment, ReportPrefs reportPrefs, int i, Object obj) {
        if ((i & 4) != 0) {
            charSequence2 = null;
        }
        if ((i & 8) != 0) {
            onInteractionListener = null;
        }
        if ((i & 16) != 0) {
            bool = null;
        }
        if ((i & 32) != 0) {
            map = null;
        }
        if ((i & 64) != 0) {
            exc = null;
        }
        if ((i & 128) != 0) {
            fragment = null;
        }
        if ((i & 256) != 0) {
            reportPrefs = null;
        }
        bannerHelper.showServiceErrorBannerModal(activity, charSequence, charSequence2, onInteractionListener, bool, map, exc, fragment, reportPrefs);
    }

    public final void showServiceErrorBannerModal(Activity activity, CharSequence message, CharSequence title, ErrorBanner.OnInteractionListener listener, Boolean trackError, Map<String, ? extends Object> metricsData, Exception exception, Fragment fragment, ReportPrefs reportPrefs) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(message, "message");
        showServiceErrorBannerModal(activity, message, title, null, listener, trackError, metricsData, exception, fragment, reportPrefs);
    }

    public final void showServiceErrorBannerModal(Activity activity, CharSequence message, CharSequence title, String messageContentDescription, ErrorBanner.OnInteractionListener listener, Boolean trackError, Map<String, ? extends Object> metricsData, Exception exception, Fragment fragment, ReportPrefs reportPrefs) {
        String string;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.isNetworkErrorBannerShowing) {
            return;
        }
        resetFlags();
        this.isServiceErrorBannerShowing = true;
        this.onInteractionListener = listener;
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        Banner.Builder builderAddListener = new Banner.Builder(message, "banner", fragmentActivity).addListener(new ErrorBannerFragment.ErrorBannerListener() { // from class: com.go.disney.disneycruise.util.BannerHelper$showServiceErrorBannerModal$builder$1
            @Override // com.go.disney.disneycruise.util.ErrorBannerFragment.ErrorBannerListener
            public void onErrorBannerRetry(String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                this.this$0.onErrorBannerRetry();
            }

            @Override // com.go.disney.disneycruise.util.ErrorBannerFragment.ErrorBannerListener
            public void onErrorBannerDismiss(String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                this.this$0.onErrorBannerDismiss();
            }
        });
        if (title == null || (string = title.toString()) == null) {
            string = "";
        }
        builderAddListener.withTitle(string).withContentDescriptionMessage(messageContentDescription).modal().build().show(fragmentActivity.getSupportFragmentManager(), "banner");
        if (trackError != null && trackError.booleanValue()) {
            trackError$default(this, message, title == null ? "" : title, null, 4, null);
        }
        trackAppMetrics$default(this, message, title, activity, exception, fragment, metricsData, reportPrefs, false, 128, null);
    }

    public final void hideServiceErrorBanner() {
        if (this.isServiceErrorBannerShowing) {
            hideCurrentErrorBanner();
        }
    }

    public final boolean isAnyErrorBannerShowing() {
        return this.isNetworkErrorBannerShowing || this.isServiceErrorBannerShowing;
    }

    public final void hideCurrentErrorBanner() {
        if (this.errorBanner != null) {
            resetFlags();
            ErrorBanner errorBanner = this.errorBanner;
            Intrinsics.checkNotNull(errorBanner);
            errorBanner.dismiss();
        }
    }

    /* JADX INFO: renamed from: getCurrentErrorBanner, reason: from getter */
    public final ErrorBanner getErrorBanner() {
        return this.errorBanner;
    }

    public final void resetFlags() {
        this.isServiceErrorBannerShowing = false;
        this.isNetworkErrorBannerShowing = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void trackError$default(BannerHelper bannerHelper, CharSequence charSequence, CharSequence charSequence2, Map map, int i, Object obj) {
        if ((i & 4) != 0) {
            map = null;
        }
        bannerHelper.trackError(charSequence, charSequence2, map);
    }

    private final void trackError(CharSequence message, CharSequence title, Map<String, String> analyticsData) {
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.adobeAnalyticsHelper.newAnalytics();
        analyticsBuilderNewAnalytics.addContextData(AnalyticsConstants.ALERT_MESSAGE, message.toString());
        if (!TextUtils.isEmpty(title)) {
            analyticsBuilderNewAnalytics.addContextData("alert.title=", title.toString());
        }
        String value = AnalyticsConstants.USER_ALERT;
        if (analyticsData != null) {
            for (Map.Entry<String, String> entry : analyticsData.entrySet()) {
                if (Intrinsics.areEqual(entry.getKey(), "trackAction")) {
                    value = entry.getValue();
                } else {
                    analyticsBuilderNewAnalytics.addContextData(entry);
                }
            }
        }
        analyticsBuilderNewAnalytics.trackAction(value);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void trackAppMetrics$default(BannerHelper bannerHelper, CharSequence charSequence, CharSequence charSequence2, Activity activity, Exception exc, Fragment fragment, Map map, ReportPrefs reportPrefs, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            exc = null;
        }
        if ((i & 16) != 0) {
            fragment = null;
        }
        if ((i & 32) != 0) {
            map = null;
        }
        if ((i & 64) != 0) {
            reportPrefs = null;
        }
        if ((i & 128) != 0) {
            z = true;
        }
        bannerHelper.trackAppMetrics(charSequence, charSequence2, activity, exc, fragment, map, reportPrefs, z);
    }

    private final void trackAppMetrics(CharSequence message, CharSequence title, Activity activity, Exception exception, Fragment fragment, Map<String, ? extends Object> metricsData, ReportPrefs reportPrefs, boolean isServiceError) {
        String localClassName;
        ResponseData responseData;
        String valueOrNa;
        String errorBody;
        HashMap map = new HashMap();
        map.put("errorBannerTitle", (title == null || StringsKt.isBlank(title)) ? String.valueOf(message) : title);
        if (message == null || StringsKt.isBlank(message)) {
            message = String.valueOf(title);
        }
        map.put("errorBannerMessage", message);
        if (fragment != null) {
            localClassName = fragment.getClass().getName();
        } else {
            localClassName = activity.getLocalClassName();
            Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        }
        map.put("screenName", localClassName);
        AppMetricsUtils appMetricsUtils = AppMetricsUtils.INSTANCE;
        map.put(com.go.disney.disneycruise.athome.utils.AnalyticsConstants.WEB_FLOW_ERROR, appMetricsUtils.getValueOrNa(exception != null ? exception.getLocalizedMessage() : null));
        map.put(WebConstants.CONVERSATION_ID_KEY, appMetricsUtils.getValueOrNa(this.apiHeaderProvider.getConversationId()));
        if (this.isServiceErrorBannerShowing) {
            ResponseErrorHelper responseErrorHelper = this.responseErrorHelper;
            String lastCorrelationId = this.apiHeaderProvider.getLastCorrelationId();
            Intrinsics.checkNotNullExpressionValue(lastCorrelationId, "getLastCorrelationId(...)");
            responseData = responseErrorHelper.getResponseData(lastCorrelationId, reportPrefs);
        } else {
            responseData = null;
        }
        map.put(com.go.disney.disneycruise.athome.utils.AnalyticsConstants.WEB_FLOW_ERROR_CODE, appMetricsUtils.getValueOrNa(responseData != null ? responseData.getErrorCode() : null));
        map.put("errorBody", appMetricsUtils.getValidSizeAttributeValue(appMetricsUtils.getValueOrNa((responseData == null || (errorBody = responseData.getErrorBody()) == null) ? null : com.go.disney.disneycruise.common.ext.StringUtils.removeNewlinesTabsAndDoubleSpaces(errorBody))));
        map.put("requestUrl", appMetricsUtils.getValueOrNa(responseData != null ? responseData.getRequestUrl() : null));
        if (!isServiceError) {
            valueOrNa = "N/A";
        } else if (responseData == null || (valueOrNa = responseData.getCorrelationId()) == null) {
            valueOrNa = appMetricsUtils.getValueOrNa(this.apiHeaderProvider.getLastCorrelationId());
        }
        map.put(WebConstants.CORRELATION_ID_KEY, valueOrNa);
        if (metricsData != null) {
            map.putAll(metricsData);
        }
        this.appMetricsHelper.recordCustomEvent("ErrorBanner", "errorBanner", map);
    }

    @Override // com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerRetry() {
        ErrorBanner.OnInteractionListener onInteractionListener = this.onInteractionListener;
        if (onInteractionListener != null) {
            onInteractionListener.onErrorBannerRetry();
        }
    }

    @Override // com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerDismiss() {
        resetFlags();
        ErrorBanner.OnInteractionListener onInteractionListener = this.onInteractionListener;
        if (onInteractionListener != null) {
            onInteractionListener.onErrorBannerDismiss();
        }
    }
}
