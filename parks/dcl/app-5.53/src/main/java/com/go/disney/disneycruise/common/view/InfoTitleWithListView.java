package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.InfoTitleWithListViewAdapter;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.util.CommonDividerItemDecoration;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: InfoTitleWithListView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0010J\u001b\u0010\u0016\u001a\u00020\n2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001c\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010#R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R.\u0010)\u001a\u0004\u0018\u00010\r2\b\u0010(\u001a\u0004\u0018\u00010\r8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010\u0010R.\u0010.\u001a\u0004\u0018\u00010\r2\b\u0010(\u001a\u0004\u0018\u00010\r8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010*\u001a\u0004\b/\u0010,\"\u0004\b0\u0010\u0010R*\u00101\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R*\u00107\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00102\u001a\u0004\b8\u00104\"\u0004\b9\u00106¨\u0006:"}, d2 = {"Lcom/go/disney/disneycruise/common/view/InfoTitleWithListView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "setConstraints", "()V", "", "ctaContentDescription", "setCtaContentDescription", "(Ljava/lang/String;)V", "headerContentDescription", "setHeaderContentDescription", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", OnBoardMetricsAnalyticsConstants.ITEMS, "setItems", "(Ljava/util/List;)V", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "delegateClickEventListener", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "button", "setCtaClickListener", "(Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;)V", "Lcom/go/disney/disneycruise/common/adapter/InfoTitleWithListViewAdapter;", "infoTitleWithListViewAdapter", "Lcom/go/disney/disneycruise/common/adapter/InfoTitleWithListViewAdapter;", "Landroid/widget/TextView;", "pay_for_title_textView", "Landroid/widget/TextView;", "info_cta_icon", "Landroidx/recyclerview/widget/RecyclerView;", "names_list_recycler_view", "Landroidx/recyclerview/widget/RecyclerView;", "value", OnBoardMetricsAnalyticsConstants.HEADER, "Ljava/lang/String;", "getHeader", "()Ljava/lang/String;", "setHeader", "cta", "getCta", "setCta", "titleViewId", "I", "getTitleViewId", "()I", "setTitleViewId", "(I)V", "ctaId", "getCtaId", "setCtaId", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nInfoTitleWithListView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfoTitleWithListView.kt\ncom/go/disney/disneycruise/common/view/InfoTitleWithListView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n1#2:162\n*E\n"})
public final class InfoTitleWithListView extends ConstraintLayout {
    private String cta;
    private int ctaId;
    private String header;
    private final InfoTitleWithListViewAdapter infoTitleWithListViewAdapter;
    private TextView info_cta_icon;
    private RecyclerView names_list_recycler_view;
    private TextView pay_for_title_textView;
    private int titleViewId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public InfoTitleWithListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ InfoTitleWithListView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public InfoTitleWithListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        InfoTitleWithListViewAdapter infoTitleWithListViewAdapter = new InfoTitleWithListViewAdapter();
        this.infoTitleWithListViewAdapter = infoTitleWithListViewAdapter;
        TextView textView = this.pay_for_title_textView;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pay_for_title_textView");
            textView = null;
        }
        this.titleViewId = textView.getId();
        TextView textView3 = this.info_cta_icon;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("info_cta_icon");
        } else {
            textView2 = textView3;
        }
        this.ctaId = textView2.getId();
        LayoutInflater.from(context).inflate(R$layout.view_info_title_with_list_view, (ViewGroup) this, true);
        this.pay_for_title_textView = (TextView) findViewById(R$id.pay_for_title_textView);
        this.info_cta_icon = (TextView) findViewById(R$id.info_cta_icon);
        this.names_list_recycler_view = findViewById(R$id.names_list_recycler_view);
        RecyclerView recyclerViewFindViewById = findViewById(R$id.names_list_recycler_view);
        if (recyclerViewFindViewById != null) {
            recyclerViewFindViewById.setAdapter(infoTitleWithListViewAdapter);
        }
        recyclerViewFindViewById.addItemDecoration(new CommonDividerItemDecoration(context));
        recyclerViewFindViewById.setHasFixedSize(true);
    }

    public final String getHeader() {
        return this.header;
    }

    public final void setHeader(String str) {
        int i;
        this.header = str;
        TextView textView = this.pay_for_title_textView;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pay_for_title_textView");
            textView = null;
        }
        if (str != null) {
            TextView textView3 = this.pay_for_title_textView;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pay_for_title_textView");
            } else {
                textView2 = textView3;
            }
            textView2.setText(str);
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
    }

    public final String getCta() {
        return this.cta;
    }

    public final void setCta(String str) {
        int i;
        this.cta = str;
        TextView textView = this.info_cta_icon;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("info_cta_icon");
            textView = null;
        }
        if (str != null) {
            TextView textView3 = this.info_cta_icon;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("info_cta_icon");
            } else {
                textView2 = textView3;
            }
            if (textView2 != null) {
                textView2.setText(str);
            }
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
    }

    public final int getTitleViewId() {
        return this.titleViewId;
    }

    public final void setTitleViewId(int i) {
        this.titleViewId = i;
        TextView textView = this.pay_for_title_textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pay_for_title_textView");
            textView = null;
        }
        textView.setId(i);
        setConstraints();
    }

    public final int getCtaId() {
        return this.ctaId;
    }

    public final void setCtaId(int i) {
        this.ctaId = i;
        TextView textView = this.info_cta_icon;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("info_cta_icon");
            textView = null;
        }
        textView.setId(i);
        setConstraints();
    }

    public final void setCtaContentDescription(String ctaContentDescription) {
        Intrinsics.checkNotNullParameter(ctaContentDescription, "ctaContentDescription");
        TextView textView = this.info_cta_icon;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("info_cta_icon");
            textView = null;
        }
        textView.setContentDescription(ctaContentDescription);
    }

    public final void setHeaderContentDescription(String headerContentDescription) {
        Intrinsics.checkNotNullParameter(headerContentDescription, "headerContentDescription");
        TextView textView = this.pay_for_title_textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pay_for_title_textView");
            textView = null;
        }
        textView.setContentDescription(headerContentDescription);
    }

    public final void setItems(List<? extends RecyclerViewType> items) {
        Intrinsics.checkNotNullParameter(items, OnBoardMetricsAnalyticsConstants.ITEMS);
        this.infoTitleWithListViewAdapter.setItemsAndNotify(items);
    }

    public final void setCtaClickListener(final DelegateClickEventListener delegateClickEventListener, final AssemblyButtonModel button) {
        TextView textView = this.info_cta_icon;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("info_cta_icon");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.view.InfoTitleWithListView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InfoTitleWithListView.setCtaClickListener$lambda$2(delegateClickEventListener, button, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCtaClickListener$lambda$2(DelegateClickEventListener delegateClickEventListener, AssemblyButtonModel assemblyButtonModel, View view) {
        if (delegateClickEventListener != null) {
            delegateClickEventListener.onClickEvent(1107, assemblyButtonModel);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setConstraints() {
        post(new Runnable() { // from class: com.go.disney.disneycruise.common.view.InfoTitleWithListView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                InfoTitleWithListView.setConstraints$lambda$3(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setConstraints$lambda$3(InfoTitleWithListView infoTitleWithListView) {
        TextView textView = infoTitleWithListView.pay_for_title_textView;
        View view = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pay_for_title_textView");
            textView = null;
        }
        int id = textView.getId();
        TextView textView2 = infoTitleWithListView.info_cta_icon;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("info_cta_icon");
            textView2 = null;
        }
        int id2 = textView2.getId();
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(infoTitleWithListView);
        constraintSet.connect(id2, 4, id, 4);
        constraintSet.connect(id2, 3, id, 3);
        constraintSet.connect(id2, 6, id, 7);
        View view2 = infoTitleWithListView.names_list_recycler_view;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("names_list_recycler_view");
        } else {
            view = view2;
        }
        constraintSet.connect(view.getId(), 3, id, 4);
        constraintSet.applyTo(infoTitleWithListView);
    }
}
