package com.disney.wdpro.facility.flex;

import android.text.style.URLSpan;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/support/util/URLSpanNotifier;", "Landroid/text/style/URLSpan;", "", "url", "<init>", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/support/util/URLSpanNotifier$a;", "listener", "", "a", "(Lcom/disney/wdpro/support/util/URLSpanNotifier$a;)V", "Landroid/view/View;", "widget", "onClick", "(Landroid/view/View;)V", "Lcom/disney/wdpro/support/util/URLSpanNotifier$a;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class URLSpanNotifier extends URLSpan {
    public static final int $stable = 8;

    @Nullable
    private a listener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/util/URLSpanNotifier$a;", "", "", "URL", "", "onLinkClicked", "(Ljava/lang/String;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void onLinkClicked(@NotNull String URL);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public URLSpanNotifier(@NotNull String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "url");
    }

    public final void a(@NotNull a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(@NotNull View widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        super.onClick(widget);
        a aVar = this.listener;
        if (aVar != null) {
            String url = getURL();
            Intrinsics.checkNotNullExpressionValue(url, "getURL(...)");
            aVar.onLinkClicked(url);
        }
    }
}
