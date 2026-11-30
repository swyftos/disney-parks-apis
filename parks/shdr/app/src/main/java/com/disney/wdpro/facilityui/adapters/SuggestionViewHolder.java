package com.disney.wdpro.facilityui.adapters;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import com.bumptech.glide.Glide;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.model.NavigationRecycleViewData;
import com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment;
import com.disney.wdpro.support.acp.model.navigation.NavigationLocationItem;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e0\u0012J$\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0018\u0010\n\u001a\n \b*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/facilityui/adapters/SuggestionViewHolder;", "Lcom/disney/wdpro/facilityui/adapters/ViewHolder;", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "image", "Landroidx/appcompat/widget/AppCompatImageView;", "kotlin.jvm.PlatformType", "Landroidx/appcompat/widget/AppCompatImageView;", "name", "Lcom/google/android/material/textview/MaterialTextView;", "Lcom/google/android/material/textview/MaterialTextView;", ScanFragment.SERVICE_URL_ACTION_PARAM, "", "suggestionData", "Lcom/disney/wdpro/facilityui/model/NavigationRecycleViewData$SuggestionData;", "onItemClick", "Lkotlin/Function1;", "bindSuggestionName", "nameTextView", "", "keyword", "Companion", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SuggestionViewHolder extends ViewHolder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AppCompatImageView image;
    private final MaterialTextView name;
    private final View root;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/facilityui/adapters/SuggestionViewHolder$Companion;", "", "<init>", "()V", "from", "Lcom/disney/wdpro/facilityui/adapters/SuggestionViewHolder;", "parent", "Landroid/view/ViewGroup;", "layoutId", "", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SuggestionViewHolder from(ViewGroup parent, int layoutId) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(layoutId, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new SuggestionViewHolder(viewInflate, null);
        }
    }

    private SuggestionViewHolder(View view) {
        super(view, null);
        this.root = view;
        this.image = (AppCompatImageView) view.findViewById(R.id.suggestionImage);
        this.name = (MaterialTextView) view.findViewById(R.id.suggestionName);
    }

    public /* synthetic */ SuggestionViewHolder(View view, DefaultConstructorMarker defaultConstructorMarker) {
        this(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void bind$lambda$0(Function1 function1, NavigationRecycleViewData.SuggestionData suggestionData, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        function1.invoke(suggestionData);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void bindSuggestionName(MaterialTextView nameTextView, String name, String keyword) {
        if (name == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(name);
        if (keyword != null && keyword.length() != 0 && StringsKt.contains((CharSequence) name, (CharSequence) keyword, true)) {
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) name, keyword, 0, true, 2, (Object) null);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(nameTextView.getContext().getColor(R.color.navigation_blue_color)), iIndexOf$default, keyword.length() + iIndexOf$default, 18);
        }
        nameTextView.setText(spannableStringBuilder);
    }

    public final void bind(final NavigationRecycleViewData.SuggestionData suggestionData, final Function1 onItemClick) {
        Intrinsics.checkNotNullParameter(suggestionData, "suggestionData");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        this.root.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.adapters.SuggestionViewHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SuggestionViewHolder.bind$lambda$0(onItemClick, suggestionData, view);
            }
        });
        NavigationLocationItem suggestionItem = suggestionData.getSuggestionItem();
        Glide.with(this.root.getContext()).load(suggestionItem != null ? suggestionItem.getIcon() : null).into(this.image);
        MaterialTextView name = this.name;
        Intrinsics.checkNotNullExpressionValue(name, "name");
        bindSuggestionName(name, suggestionItem != null ? suggestionItem.getName() : null, suggestionData.getKeyword());
    }
}
