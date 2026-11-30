package com.disney.wdpro.ma.support.list_ui.adapter.factory;

import android.content.Context;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.list_ui.R;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rJ:\u0010\u000e\u001a\u00020\u00072\b\b\u0001\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0012\u001a\u00020\u0010J8\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0012\u001a\u00020\u0010J8\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0012\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getMessage", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewType;", "text", "", "textSize", "", "viewMargins", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "getPlainTextViewType", "textDescription", "", "styleResource", "textAlignment", "displayedText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Companion", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MADisplayMessageViewTypeFactory {
    private static final float DEFAULT_TEXT_SIZE = 16.0f;

    @NotNull
    private final Context context;

    @Inject
    public MADisplayMessageViewTypeFactory(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public static /* synthetic */ MADisplayMessageDelegateAdapter.DisplayMessageViewType getMessage$default(MADisplayMessageViewTypeFactory mADisplayMessageViewTypeFactory, String str, float f, ViewMargins viewMargins, int i, Object obj) {
        if ((i & 4) != 0) {
            viewMargins = null;
        }
        return mADisplayMessageViewTypeFactory.getMessage(str, f, viewMargins);
    }

    public static /* synthetic */ MADisplayMessageDelegateAdapter.DisplayMessageViewType getPlainTextViewType$default(MADisplayMessageViewTypeFactory mADisplayMessageViewTypeFactory, int i, int i2, float f, ViewMargins viewMargins, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            f = DEFAULT_TEXT_SIZE;
        }
        float f2 = f;
        if ((i4 & 8) != 0) {
            viewMargins = null;
        }
        ViewMargins viewMargins2 = viewMargins;
        if ((i4 & 16) != 0) {
            i3 = 2;
        }
        return mADisplayMessageViewTypeFactory.getPlainTextViewType(i, i2, f2, viewMargins2, i3);
    }

    @NotNull
    public final MADisplayMessageDelegateAdapter.DisplayMessageViewType getMessage(@NotNull String text, float textSize, @Nullable ViewMargins viewMargins) {
        Intrinsics.checkNotNullParameter(text, "text");
        return getPlainTextViewType$default(this, text, textSize, R.style.TWDCFont_Light_B2_D, viewMargins, 0, 16, (Object) null);
    }

    @NotNull
    public final MADisplayMessageDelegateAdapter.DisplayMessageViewType getPlainTextViewType(int textDescription, int styleResource, float textSize, @Nullable ViewMargins viewMargins, int textAlignment) {
        String string = this.context.getString(textDescription);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new MADisplayMessageDelegateAdapter.DisplayMessageViewType(string, Float.valueOf(textSize), styleResource, textAlignment, viewMargins, MADisplayMessageDelegateAdapter.MessageType.PLAIN_STRING, "", null, null, null, null, 1792, null);
    }

    public static /* synthetic */ MADisplayMessageDelegateAdapter.DisplayMessageViewType getPlainTextViewType$default(MADisplayMessageViewTypeFactory mADisplayMessageViewTypeFactory, String str, float f, int i, ViewMargins viewMargins, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            f = DEFAULT_TEXT_SIZE;
        }
        float f2 = f;
        if ((i3 & 8) != 0) {
            viewMargins = null;
        }
        ViewMargins viewMargins2 = viewMargins;
        if ((i3 & 16) != 0) {
            i2 = 2;
        }
        return mADisplayMessageViewTypeFactory.getPlainTextViewType(str, f2, i, viewMargins2, i2);
    }

    public static /* synthetic */ MADisplayMessageDelegateAdapter.DisplayMessageViewType getPlainTextViewType$default(MADisplayMessageViewTypeFactory mADisplayMessageViewTypeFactory, TextWithAccessibility textWithAccessibility, float f, int i, ViewMargins viewMargins, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            f = DEFAULT_TEXT_SIZE;
        }
        float f2 = f;
        if ((i3 & 8) != 0) {
            viewMargins = null;
        }
        ViewMargins viewMargins2 = viewMargins;
        if ((i3 & 16) != 0) {
            i2 = 2;
        }
        return mADisplayMessageViewTypeFactory.getPlainTextViewType(textWithAccessibility, f2, i, viewMargins2, i2);
    }

    @NotNull
    public final MADisplayMessageDelegateAdapter.DisplayMessageViewType getPlainTextViewType(@NotNull String text, float textSize, int styleResource, @Nullable ViewMargins viewMargins, int textAlignment) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new MADisplayMessageDelegateAdapter.DisplayMessageViewType(text, Float.valueOf(textSize), styleResource, textAlignment, viewMargins, MADisplayMessageDelegateAdapter.MessageType.PLAIN_STRING, "", null, null, null, null, 1792, null);
    }

    @NotNull
    public final MADisplayMessageDelegateAdapter.DisplayMessageViewType getPlainTextViewType(@NotNull TextWithAccessibility displayedText, float textSize, int styleResource, @Nullable ViewMargins viewMargins, int textAlignment) {
        Intrinsics.checkNotNullParameter(displayedText, "displayedText");
        return new MADisplayMessageDelegateAdapter.DisplayMessageViewType(displayedText.getText(), Float.valueOf(textSize), styleResource, textAlignment, viewMargins, MADisplayMessageDelegateAdapter.MessageType.PLAIN_STRING, displayedText.getAccessibilityText(), null, null, null, null, 1792, null);
    }
}
