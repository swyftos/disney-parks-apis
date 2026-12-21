package co.ujet.android.modulemanager.common.ui.domain;

import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostSessionStyle.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lco/ujet/android/modulemanager/common/ui/domain/PostSessionStyle;", "", "backgroundColor", "", "border", "Lco/ujet/android/modulemanager/common/ui/domain/BorderStyle;", "(Ljava/lang/String;Lco/ujet/android/modulemanager/common/ui/domain/BorderStyle;)V", "getBackgroundColor", "()Ljava/lang/String;", PushTemplateConstants.MethodNames.SET_BACKGROUND_COLOR, "(Ljava/lang/String;)V", "getBorder", "()Lco/ujet/android/modulemanager/common/ui/domain/BorderStyle;", "setBorder", "(Lco/ujet/android/modulemanager/common/ui/domain/BorderStyle;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module_manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class PostSessionStyle {
    private String backgroundColor;
    private BorderStyle border;

    /* JADX WARN: Multi-variable type inference failed */
    public PostSessionStyle() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ PostSessionStyle copy$default(PostSessionStyle postSessionStyle, String str, BorderStyle borderStyle, int i, Object obj) {
        if ((i & 1) != 0) {
            str = postSessionStyle.backgroundColor;
        }
        if ((i & 2) != 0) {
            borderStyle = postSessionStyle.border;
        }
        return postSessionStyle.copy(str, borderStyle);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BorderStyle getBorder() {
        return this.border;
    }

    public final PostSessionStyle copy(String backgroundColor, BorderStyle border) {
        return new PostSessionStyle(backgroundColor, border);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostSessionStyle)) {
            return false;
        }
        PostSessionStyle postSessionStyle = (PostSessionStyle) other;
        return Intrinsics.areEqual(this.backgroundColor, postSessionStyle.backgroundColor) && Intrinsics.areEqual(this.border, postSessionStyle.border);
    }

    public int hashCode() {
        String str = this.backgroundColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        BorderStyle borderStyle = this.border;
        return iHashCode + (borderStyle != null ? borderStyle.hashCode() : 0);
    }

    public String toString() {
        return "PostSessionStyle(backgroundColor=" + this.backgroundColor + ", border=" + this.border + ")";
    }

    public PostSessionStyle(String str, BorderStyle borderStyle) {
        this.backgroundColor = str;
        this.border = borderStyle;
    }

    public /* synthetic */ PostSessionStyle(String str, BorderStyle borderStyle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : borderStyle);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public final BorderStyle getBorder() {
        return this.border;
    }

    public final void setBorder(BorderStyle borderStyle) {
        this.border = borderStyle;
    }
}
