package com.disney.wdpro.eservices_ui.olci.utils;

import android.content.Context;
import android.text.Spannable;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.eservices_ui.commons.utils.ConversionUtilsKt;
import com.disney.wdpro.eservices_ui.commons.utils.URLSpanNoUnderline;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AdditionalInfo;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.common.ServiceYourWayListener;
import com.disney.wdpro.support.util.b;
import com.disney.wdpro.support.widget.ExpandableView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n\u001a2\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0013\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"NO_ICON", "", "URL_TAG", "", "setAdditionalInfoDesc", "Landroid/view/ViewGroup;", "additionalDetails", "additionalInfoConditions", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AdditionalInfo;", "listener", "Lcom/disney/wdpro/eservices_ui/commons/utils/URLSpanNoUnderline$OnClickUrlListener;", "configAdditionalDetailsHeader", "", "context", "Landroid/content/Context;", "additionalDetailsHeader", "Lcom/disney/wdpro/support/widget/ExpandableView;", "additionalDetailsView", "additionalInfo", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/ServiceYourWayListener;", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nServiceYourWayUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServiceYourWayUtil.kt\ncom/disney/wdpro/eservices_ui/olci/utils/ServiceYourWayUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,78:1\n1869#2,2:79\n*S KotlinDebug\n*F\n+ 1 ServiceYourWayUtil.kt\ncom/disney/wdpro/eservices_ui/olci/utils/ServiceYourWayUtilKt\n*L\n28#1:79,2\n*E\n"})
public final class ServiceYourWayUtilKt {
    public static final int NO_ICON = -1;

    @NotNull
    public static final String URL_TAG = "<a";

    public static final void configAdditionalDetailsHeader(@NotNull final Context context, @NotNull final ExpandableView expandableView, @NotNull final ViewGroup viewGroup, @Nullable final String str, @Nullable final ServiceYourWayListener serviceYourWayListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(expandableView, "additionalDetailsHeader");
        Intrinsics.checkNotNullParameter(viewGroup, "additionalDetailsView");
        expandableView.n(-1, str, R.drawable.ic_det_arrow_down_blue, R.drawable.ic_det_arrow_up_blue, androidx.core.content.a.getColor(context, R.color.disney_blue), viewGroup, R.string.syw_additional_accessibility_expandable_suffix);
        expandableView.setTitleContentDescription(context.getString(R.string.syw_additional_details_header_content_description_collapsed, str));
        expandableView.setOnExpandableViewToggleListener(new ExpandableView.b() { // from class: com.disney.wdpro.eservices_ui.olci.utils.a
            public final void a(ExpandableView expandableView2, boolean z) {
                ServiceYourWayUtilKt.configAdditionalDetailsHeader$lambda$0$0(serviceYourWayListener, viewGroup, context, expandableView, str, expandableView2, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configAdditionalDetailsHeader$lambda$0$0(ServiceYourWayListener serviceYourWayListener, ViewGroup viewGroup, Context context, ExpandableView expandableView, String str, ExpandableView expandableView2, boolean z) {
        if (serviceYourWayListener != null) {
            serviceYourWayListener.onAdditionalDetailsTap(z);
        }
        if (!z && viewGroup.getChildCount() > 0) {
            b.r(context).y(viewGroup.getChildAt(0));
        }
        expandableView.setTitleContentDescription(z ? context.getString(R.string.syw_additional_details_header_content_description_collapsed, str) : context.getString(R.string.syw_additional_details_header_content_description_expanded, str));
    }

    @NotNull
    public static final ViewGroup setAdditionalInfoDesc(@NotNull ViewGroup viewGroup, @Nullable AdditionalInfo additionalInfo, @NotNull URLSpanNoUnderline.OnClickUrlListener onClickUrlListener) {
        List<String> levelAccessConditions;
        Intrinsics.checkNotNullParameter(viewGroup, "additionalDetails");
        Intrinsics.checkNotNullParameter(onClickUrlListener, "listener");
        if (additionalInfo != null && (levelAccessConditions = additionalInfo.getLevelAccessConditions()) != null) {
            for (String str : levelAccessConditions) {
                Spanned spannedStringToHtml = ConversionUtilsKt.stringToHtml(str);
                Intrinsics.checkNotNull(spannedStringToHtml, "null cannot be cast to non-null type android.text.Spannable");
                Spannable spannable = (Spannable) spannedStringToHtml;
                Spannable spannableReplaceURLSpans = URLSpanNoUnderline.INSTANCE.replaceURLSpans(spannable, androidx.core.content.a.getColor(viewGroup.getContext(), R.color.text_blue), viewGroup.getContext().getResources().getDimension(R.dimen.font_size_B2), onClickUrlListener);
                View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.service_your_way_condition_item, viewGroup, false);
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView = (TextView) viewInflate;
                if (StringsKt.contains$default(str, URL_TAG, false, 2, (Object) null)) {
                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                }
                textView.setText(spannableReplaceURLSpans, TextView.BufferType.SPANNABLE);
                textView.setContentDescription(spannable.toString());
                viewGroup.addView(textView);
            }
        }
        return viewGroup;
    }
}
