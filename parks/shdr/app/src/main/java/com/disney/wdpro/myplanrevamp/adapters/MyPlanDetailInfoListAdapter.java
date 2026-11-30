package com.disney.wdpro.myplanrevamp.adapters;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.text.HtmlCompat;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.myplanrevamp.databinding.MyplanDetailInfoCardItemLayoutBinding;
import com.disney.wdpro.myplanrevamp.model.GeneralInfo;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.adapter.ViewBindingBaseAdapter;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.views.CustomExpandableTextView;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\"B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bJ \u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0002\u0010\u0017J\u001a\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\u0018\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001cH\u0002J\u0010\u0010!\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanDetailInfoListAdapter;", "Lcom/disney/wdpro/support/adapter/ViewBindingBaseAdapter;", "Lcom/disney/wdpro/myplanrevamp/model/GeneralInfo;", "Lcom/disney/wdpro/myplanrevamp/databinding/MyplanDetailInfoCardItemLayoutBinding;", "context", "Landroid/content/Context;", "dataList", "", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "linkClickListener", "Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanDetailInfoListAdapter$ClickLinkListener;", "setClickLinkListener", "", "listener", "bindData", "binding", MapController.ITEM_LAYER_TAG, MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "toggleExpandCollapse", "expandable", "", "(Lcom/disney/wdpro/myplanrevamp/databinding/MyplanDetailInfoCardItemLayoutBinding;Ljava/lang/Boolean;)V", "initCustomExpandableText", "expandableTv", "Lcom/disney/wdpro/support/views/CustomExpandableTextView;", "content", "", "setupConditionalLink", "textView", "Landroid/widget/TextView;", "formatHtmlText", "containsHrefTag", "ClickLinkListener", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanDetailInfoListAdapter extends ViewBindingBaseAdapter<GeneralInfo, MyplanDetailInfoCardItemLayoutBinding> {
    private final Context context;
    private ClickLinkListener linkClickListener;

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.adapters.MyPlanDetailInfoListAdapter$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, MyplanDetailInfoCardItemLayoutBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/disney/wdpro/myplanrevamp/databinding/MyplanDetailInfoCardItemLayoutBinding;", 0);
        }

        public final MyplanDetailInfoCardItemLayoutBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return MyplanDetailInfoCardItemLayoutBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanDetailInfoListAdapter$ClickLinkListener;", "", "onLinkClick", "", "url", "", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface ClickLinkListener {
        void onLinkClick(String url);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyPlanDetailInfoListAdapter(Context context, List<GeneralInfo> dataList) {
        super(context, AnonymousClass1.INSTANCE, dataList);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void bindData$lambda$1$lambda$0(GeneralInfo generalInfo, MyPlanDetailInfoListAdapter myPlanDetailInfoListAdapter, MyplanDetailInfoCardItemLayoutBinding myplanDetailInfoCardItemLayoutBinding, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        generalInfo.setExpandable(!generalInfo.getIsExpandable());
        myPlanDetailInfoListAdapter.toggleExpandCollapse(myplanDetailInfoCardItemLayoutBinding, Boolean.valueOf(generalInfo.getIsExpandable()));
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final boolean containsHrefTag(String content) {
        return new Regex("<a\\s+href=[\"']([^\"']+)[\"']>.*?</a>").containsMatchIn(content);
    }

    private final void initCustomExpandableText(final CustomExpandableTextView expandableTv, final String content) {
        if (content == null || content.length() == 0) {
            return;
        }
        expandableTv.post(new Runnable() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanDetailInfoListAdapter$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                MyPlanDetailInfoListAdapter.initCustomExpandableText$lambda$2(expandableTv, this, content);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initCustomExpandableText$lambda$2(CustomExpandableTextView customExpandableTextView, MyPlanDetailInfoListAdapter myPlanDetailInfoListAdapter, String str) {
        customExpandableTextView.initWidth(customExpandableTextView.getMeasuredWidth());
        customExpandableTextView.setMaxLines(3000);
        customExpandableTextView.setCloseInNewLine(true);
        customExpandableTextView.setOpenSuffixColor(myPlanDetailInfoListAdapter.context.getColor(R.color.shdr_mulan_activate_blue));
        customExpandableTextView.setCloseSuffixColor(myPlanDetailInfoListAdapter.context.getColor(R.color.shdr_mulan_activate_blue));
        customExpandableTextView.setTitleColor(myPlanDetailInfoListAdapter.context.getColor(R.color.shdr_mulan_gray_eighty));
        customExpandableTextView.setTextColor(myPlanDetailInfoListAdapter.context.getColor(R.color.shdr_mulan_gray_eighty));
        try {
            if (myPlanDetailInfoListAdapter.containsHrefTag(str)) {
                myPlanDetailInfoListAdapter.setupConditionalLink(customExpandableTextView, str);
            } else {
                customExpandableTextView.setTextAppearance(R.style.TextAppearance_MuLan_Body_Small_Light);
                customExpandableTextView.setOriginalText(ViewUtils.INSTANCE.buildHtmlDescription(str));
            }
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
        }
    }

    private final void setupConditionalLink(TextView textView, String formatHtmlText) {
        SpannableString spannableString = new SpannableString(HtmlCompat.fromHtml(new Regex("</?p>").replace(StringsKt.trim(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(formatHtmlText, "\n", "<br>", false, 4, (Object) null), "<ul>", "", false, 4, (Object) null), "</ul>", "", false, 4, (Object) null), "<li>", "&bull; ", false, 4, (Object) null), "</li>", "<br>", false, 4, (Object) null)).toString(), ""), 0));
        URLSpan[] uRLSpanArr = (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class);
        Intrinsics.checkNotNull(uRLSpanArr);
        for (URLSpan uRLSpan : uRLSpanArr) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            final String url = uRLSpan.getURL();
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanDetailInfoListAdapter$setupConditionalLink$1$1
                @Override // android.text.style.ClickableSpan
                @SensorsDataInstrumented
                public void onClick(View widget) {
                    NBSActionInstrumentation.onClickEventEnter(widget);
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    MyPlanDetailInfoListAdapter.ClickLinkListener clickLinkListener = this.this$0.linkClickListener;
                    if (clickLinkListener != null) {
                        String str = url;
                        Intrinsics.checkNotNull(str);
                        clickLinkListener.onLinkClick(str);
                    }
                    SensorsDataAutoTrackHelper.trackViewOnClick(widget);
                    NBSActionInstrumentation.onClickEventExit();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    ds.setColor(this.this$0.context.getColor(com.disney.wdpro.myplanrevamp.R.color.my_plan_template_selected_color));
                }
            }, spanStart, spanEnd, 33);
        }
        textView.setText(spannableString);
        textView.setTextAppearance(R.style.TextAppearance_MuLan_Body_Small_Light);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    private final void toggleExpandCollapse(MyplanDetailInfoCardItemLayoutBinding binding, Boolean expandable) {
        ImageView imageView = binding.expandableIv;
        Boolean bool = Boolean.TRUE;
        imageView.setRotation(Intrinsics.areEqual(expandable, bool) ? 0.0f : 180.0f);
        binding.contentEtv.setVisibility(Intrinsics.areEqual(expandable, bool) ? 0 : 8);
        if (Intrinsics.areEqual(expandable, bool)) {
            ViewGroup.LayoutParams layoutParams = binding.contentEtv.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.context.getResources().getDimensionPixelSize(com.disney.wdpro.facilityui.R.dimen.margin_10);
        }
    }

    @Override // com.disney.wdpro.support.adapter.ViewBindingBaseAdapter
    public void bindData(final MyplanDetailInfoCardItemLayoutBinding binding, final GeneralInfo item, int position) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(item, "item");
        Boolean expandable = item.getExpandable();
        item.setExpandable(expandable != null ? expandable.booleanValue() : true);
        MaterialTextView materialTextView = binding.subTitleTv;
        String title = item.getTitle();
        if (title == null) {
            title = "";
        }
        materialTextView.setText(title);
        toggleExpandCollapse(binding, Boolean.valueOf(item.getIsExpandable()));
        CustomExpandableTextView contentEtv = binding.contentEtv;
        Intrinsics.checkNotNullExpressionValue(contentEtv, "contentEtv");
        initCustomExpandableText(contentEtv, item.getContent());
        binding.bottomDividerView.setVisibility(position == getItemCount() - 1 ? 8 : 0);
        binding.subTitleCl.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanDetailInfoListAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanDetailInfoListAdapter.bindData$lambda$1$lambda$0(item, this, binding, view);
            }
        });
    }

    public final void setClickLinkListener(ClickLinkListener listener) {
        this.linkClickListener = listener;
    }
}
