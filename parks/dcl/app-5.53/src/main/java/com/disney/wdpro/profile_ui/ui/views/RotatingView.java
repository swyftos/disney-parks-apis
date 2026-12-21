package com.disney.wdpro.profile_ui.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RotatingView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/views/RotatingView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "startDegree", "I", "getStartDegree", "()I", "setStartDegree", "(I)V", "endDegree", "getEndDegree", "setEndDegree", "", "defaultContentDescription", "Ljava/lang/String;", "getDefaultContentDescription", "()Ljava/lang/String;", "setDefaultContentDescription", "(Ljava/lang/String;)V", "rotatedContentDescription", "getRotatedContentDescription", "setRotatedContentDescription", "", "isRotated", "Z", "()Z", "setRotated", "(Z)V", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class RotatingView extends AppCompatImageView {
    private String defaultContentDescription;
    private int endDegree;
    private boolean isRotated;
    private String rotatedContentDescription;
    private int startDegree;

    public final int getStartDegree() {
        return this.startDegree;
    }

    public final void setStartDegree(int i) {
        this.startDegree = i;
    }

    public final int getEndDegree() {
        return this.endDegree;
    }

    public final void setEndDegree(int i) {
        this.endDegree = i;
    }

    public final String getDefaultContentDescription() {
        return this.defaultContentDescription;
    }

    public final void setDefaultContentDescription(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.defaultContentDescription = str;
    }

    public final String getRotatedContentDescription() {
        return this.rotatedContentDescription;
    }

    public final void setRotatedContentDescription(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rotatedContentDescription = str;
    }

    public final void setRotated(boolean z) {
        this.isRotated = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RotatingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.endDegree = 45;
        this.defaultContentDescription = "Open";
        this.rotatedContentDescription = "Close";
    }
}
