package com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.CommonPleaseNote;
import com.go.disney.disneycruise.common.model.CommonPleaseNoteViewState;
import com.go.disney.disneycruise.common.view.CommonPleaseNoteView;
import com.go.disney.disneycruise.onboard.folio.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FolioAlertMessageView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B)\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/delegate/FolioAlertMessageView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "disclaimerView", "Lcom/go/disney/disneycruise/common/view/CommonPleaseNoteView;", "bind", "", "commonPleaseNoteViewState", "Lcom/go/disney/disneycruise/common/model/CommonPleaseNoteViewState;", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class FolioAlertMessageView extends LinearLayout {
    private final CommonPleaseNoteView disclaimerView;

    @JvmOverloads
    public FolioAlertMessageView(Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public FolioAlertMessageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ FolioAlertMessageView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @JvmOverloads
    public FolioAlertMessageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View.inflate(context, R.layout.folio_view_type_messaging, this);
        this.disclaimerView = (CommonPleaseNoteView) findViewById(R.id.disclaimer_layout_with_border);
        setImportantForAccessibility(2);
    }

    public final void bind(CommonPleaseNoteViewState commonPleaseNoteViewState) {
        Intrinsics.checkNotNull(commonPleaseNoteViewState, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.CommonPleaseNote");
        List<RecyclerViewType> listItemWithOrdinalViewRMs = ((CommonPleaseNote) commonPleaseNoteViewState).getListItemWithOrdinalViewRMs();
        if (listItemWithOrdinalViewRMs != null && !listItemWithOrdinalViewRMs.isEmpty()) {
            this.disclaimerView.setVisibility(0);
            this.disclaimerView.render(commonPleaseNoteViewState);
        } else {
            this.disclaimerView.setVisibility(8);
        }
    }
}
