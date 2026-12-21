package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ShipTimeClockView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\fR.\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/common/view/ShipTimeClockView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/widget/TextView;", "clockText", "Landroid/widget/TextView;", "Landroid/widget/LinearLayout;", "shipTimeClock", "Landroid/widget/LinearLayout;", "shipTimeErrorIcon", "", "value", "timeString", "Ljava/lang/String;", "getTimeString", "()Ljava/lang/String;", "setTimeString", "(Ljava/lang/String;)V", "", "isErrorState", "Z", "()Z", "setErrorState", "(Z)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nShipTimeClockView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShipTimeClockView.kt\ncom/go/disney/disneycruise/common/view/ShipTimeClockView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,69:1\n327#2,4:70\n327#2,4:74\n*S KotlinDebug\n*F\n+ 1 ShipTimeClockView.kt\ncom/go/disney/disneycruise/common/view/ShipTimeClockView\n*L\n59#1:70,4\n63#1:74,4\n*E\n"})
public final class ShipTimeClockView extends ConstraintLayout {
    private final TextView clockText;
    private boolean isErrorState;
    private final LinearLayout shipTimeClock;
    private final TextView shipTimeErrorIcon;
    private String timeString;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ShipTimeClockView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ShipTimeClockView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(getContext(), R$layout.layout_ship_time_clock, this);
        TextView textView = (TextView) findViewById(R$id.clockText);
        this.clockText = textView;
        this.shipTimeClock = (LinearLayout) findViewById(R$id.shipTimeClock);
        this.shipTimeErrorIcon = (TextView) findViewById(R$id.shipTimeErrorIcon);
        textView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.go.disney.disneycruise.common.view.ShipTimeClockView.1
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setClassName(Button.class.getName());
            }
        });
    }

    public /* synthetic */ ShipTimeClockView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final String getTimeString() {
        return this.timeString;
    }

    public final void setTimeString(String str) {
        List listSplit$default;
        this.timeString = str;
        TextView textView = this.clockText;
        textView.setImportantForAccessibility(2);
        textView.setText(str);
        textView.setContentDescription((str == null || (listSplit$default = StringsKt.split$default(str, new String[]{":"}, false, 0, 6, (Object) null)) == null) ? null : CollectionsKt.joinToString$default(listSplit$default, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        textView.setImportantForAccessibility(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setErrorState(boolean z) {
        this.isErrorState = z;
        ConstraintLayout.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = (int) getResources().getDimension(z ? R$dimen.ship_time_with_error_width : R$dimen.ship_time_width);
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = (int) getResources().getDimension(R$dimen.ship_time_height);
        setLayoutParams(layoutParams2);
        LinearLayout linearLayout = this.shipTimeClock;
        ViewGroup.LayoutParams layoutParams3 = linearLayout.getLayoutParams();
        if (layoutParams3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
        marginLayoutParams.setMarginStart((int) getResources().getDimension(z ? R$dimen.margin0 : R$dimen.margin12));
        linearLayout.setLayoutParams(marginLayoutParams);
        this.shipTimeErrorIcon.setVisibility(z ? 0 : 8);
    }
}
